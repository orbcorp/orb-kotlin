// File generated from our OpenAPI spec by Stainless.

package com.withorb.api.services.async

import com.google.errorprone.annotations.MustBeClosed
import com.withorb.api.core.ClientOptions
import com.withorb.api.core.RequestOptions
import com.withorb.api.core.http.HttpResponse
import com.withorb.api.core.http.HttpResponseFor
import com.withorb.api.models.Alert
import com.withorb.api.models.AlertCreateForCustomerParams
import com.withorb.api.models.AlertCreateForExternalCustomerParams
import com.withorb.api.models.AlertCreateForPlanParams
import com.withorb.api.models.AlertCreateForSubscriptionParams
import com.withorb.api.models.AlertDeleteParams
import com.withorb.api.models.AlertDisableParams
import com.withorb.api.models.AlertEnableParams
import com.withorb.api.models.AlertListPageAsync
import com.withorb.api.models.AlertListParams
import com.withorb.api.models.AlertRetrieveParams
import com.withorb.api.models.AlertUpdateParams

/**
 * [Alerts within Orb](/product-catalog/configuring-alerts) monitor spending, usage, or credit
 * balance and trigger webhooks when a threshold is exceeded.
 *
 * Alerts created through the API can be scoped to either customers or subscriptions.
 */
interface AlertServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: (ClientOptions.Builder) -> Unit): AlertServiceAsync

    /** This endpoint retrieves an alert by its ID. */
    suspend fun retrieve(
        alertId: String,
        params: AlertRetrieveParams = AlertRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Alert = retrieve(params.toBuilder().alertId(alertId).build(), requestOptions)

    /** @see retrieve */
    suspend fun retrieve(
        params: AlertRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Alert

    /** @see retrieve */
    suspend fun retrieve(alertId: String, requestOptions: RequestOptions): Alert =
        retrieve(alertId, AlertRetrieveParams.none(), requestOptions)

    /**
     * This endpoint updates the thresholds of an alert. On cost alerts it also updates
     * `price_filters`, and on subscription-scoped grouped cost alerts `threshold_overrides`;
     * omitting either leaves it unchanged, and an empty list clears it.
     */
    suspend fun update(
        alertConfigurationId: String,
        params: AlertUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Alert =
        update(
            params.toBuilder().alertConfigurationId(alertConfigurationId).build(),
            requestOptions,
        )

    /** @see update */
    suspend fun update(
        params: AlertUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Alert

    /**
     * This endpoint returns a list of alerts within Orb.
     *
     * The request must specify one of `customer_id`, `external_customer_id`, or `subscription_id`.
     *
     * If querying by subscription_id, the endpoint will return the subscription level alerts as
     * well as the plan level alerts associated with the subscription.
     *
     * The list of alerts is ordered starting from the most recently created alert. This endpoint
     * follows Orb's [standardized pagination format](/api-reference/pagination).
     */
    suspend fun list(
        params: AlertListParams = AlertListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): AlertListPageAsync

    /** @see list */
    suspend fun list(requestOptions: RequestOptions): AlertListPageAsync =
        list(AlertListParams.none(), requestOptions)

    /**
     * This endpoint deletes a subscription or customer-scoped alert. The alert is soft-deleted: it
     * stops firing immediately and no longer appears in fetch or list responses, while the
     * underlying record is retained internally for audit.
     *
     * Plan-level alerts cannot be deleted via the API — disable them instead (`POST
     * /v1/alerts/{alert_configuration_id}/disable`). Their removal would need to be unwound from
     * every subscription the alert was propagated to, which isn't supported yet.
     */
    suspend fun delete(
        alertConfigurationId: String,
        params: AlertDeleteParams = AlertDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ) =
        delete(
            params.toBuilder().alertConfigurationId(alertConfigurationId).build(),
            requestOptions,
        )

    /** @see delete */
    suspend fun delete(
        params: AlertDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    )

    /** @see delete */
    suspend fun delete(alertConfigurationId: String, requestOptions: RequestOptions) =
        delete(alertConfigurationId, AlertDeleteParams.none(), requestOptions)

    /**
     * This endpoint creates a new alert to monitor a customer's credit balance. There are three
     * types of alerts that can be scoped to customers: `credit_balance_depleted`,
     * `credit_balance_dropped`, and `credit_balance_recovered`. Customers can have a maximum of one
     * of each type of alert per [credit balance currency](/product-catalog/prepurchase).
     * `credit_balance_dropped` alerts require a list of thresholds to be provided while
     * `credit_balance_depleted` and `credit_balance_recovered` alerts do not require thresholds.
     *
     * The first credit balance alert for a customer and currency records the customer's current
     * balance, which later evaluations compare against to detect a drop, depletion or recovery. By
     * default Orb computes that balance from live usage, which adds latency proportional to the
     * customer's usage queries. Pass the `Orb-Cache-Control: cache` header to use the usage Orb has
     * already processed instead. This is most useful when creating alerts for a customer you just
     * created: they have no processed usage yet, so their starting balance is their credit grants,
     * and Orb skips the usage queries. See
     * [cached usage responses](/api-reference/cached-responses).
     */
    suspend fun createForCustomer(
        customerId: String,
        params: AlertCreateForCustomerParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Alert = createForCustomer(params.toBuilder().customerId(customerId).build(), requestOptions)

    /** @see createForCustomer */
    suspend fun createForCustomer(
        params: AlertCreateForCustomerParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Alert

    /**
     * This endpoint creates a new alert to monitor a customer's credit balance. There are three
     * types of alerts that can be scoped to customers: `credit_balance_depleted`,
     * `credit_balance_dropped`, and `credit_balance_recovered`. Customers can have a maximum of one
     * of each type of alert per [credit balance currency](/product-catalog/prepurchase).
     * `credit_balance_dropped` alerts require a list of thresholds to be provided while
     * `credit_balance_depleted` and `credit_balance_recovered` alerts do not require thresholds.
     *
     * The first credit balance alert for a customer and currency records the customer's current
     * balance, which later evaluations compare against to detect a drop, depletion or recovery. By
     * default Orb computes that balance from live usage, which adds latency proportional to the
     * customer's usage queries. Pass the `Orb-Cache-Control: cache` header to use the usage Orb has
     * already processed instead. This is most useful when creating alerts for a customer you just
     * created: they have no processed usage yet, so their starting balance is their credit grants,
     * and Orb skips the usage queries. See
     * [cached usage responses](/api-reference/cached-responses).
     */
    suspend fun createForExternalCustomer(
        externalCustomerId: String,
        params: AlertCreateForExternalCustomerParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Alert =
        createForExternalCustomer(
            params.toBuilder().externalCustomerId(externalCustomerId).build(),
            requestOptions,
        )

    /** @see createForExternalCustomer */
    suspend fun createForExternalCustomer(
        params: AlertCreateForExternalCustomerParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Alert

    /**
     * This endpoint is used to create alerts at the plan level. Plan level alerts are automatically
     * propagated to all subscriptions associated with the plan. These alerts are scoped to a
     * specific plan version; if no version is specified, the active plan version is used.
     *
     * Plan level alerts can be of three types: `usage_exceeded`, `cost_exceeded`, or
     * `spend_exceeded`. A `usage_exceeded` alert is scoped to a particular metric and is triggered
     * when the usage of that metric exceeds predefined thresholds during the current billing cycle.
     * A `cost_exceeded` alert is triggered when the total amount due during the current billing
     * cycle surpasses predefined thresholds. `cost_exceeded` alerts do not include burndown of
     * pre-purchase credits. A `spend_exceeded` alert is triggered when the rated spend (the pricing
     * subtotal, before invoice-level adjustments and credits) denominated in the alert's currency
     * exceeds predefined thresholds during the current billing cycle; `price_filters` can scope
     * which prices contribute. Each plan can have one `cost_exceeded` alert, one `usage_exceeded`
     * alert per metric that is a part of the plan, and up to 50 `spend_exceeded` alerts, one per
     * combination of currency and `price_filters`, so separate products can each have their own
     * spend alert.
     */
    suspend fun createForPlan(
        planId: String,
        params: AlertCreateForPlanParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Alert = createForPlan(params.toBuilder().planId(planId).build(), requestOptions)

    /** @see createForPlan */
    suspend fun createForPlan(
        params: AlertCreateForPlanParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Alert

    /**
     * This endpoint is used to create alerts at the subscription level.
     *
     * Subscription level alerts can be one of three types: `usage_exceeded`, `cost_exceeded`, or
     * `spend_exceeded`. A `usage_exceeded` alert is scoped to a particular metric and is triggered
     * when the usage of that metric exceeds predefined thresholds during the current billing cycle.
     * A `cost_exceeded` alert is triggered when the total amount due during the current billing
     * cycle surpasses predefined thresholds. `cost_exceeded` alerts do not include burndown of
     * pre-purchase credits. A `spend_exceeded` alert is triggered when the rated spend (the pricing
     * subtotal, before invoice-level adjustments and credits) denominated in the alert's currency
     * exceeds predefined thresholds during the current billing cycle; `price_filters` can scope
     * which prices contribute. Each subscription can have one `cost_exceeded` alert, one
     * `usage_exceeded` alert per metric that is a part of the subscription, and up to 50
     * `spend_exceeded` alerts, one per combination of currency and `price_filters`, so separate
     * products can each have their own spend alert.
     */
    suspend fun createForSubscription(
        subscriptionId: String,
        params: AlertCreateForSubscriptionParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Alert =
        createForSubscription(
            params.toBuilder().subscriptionId(subscriptionId).build(),
            requestOptions,
        )

    /** @see createForSubscription */
    suspend fun createForSubscription(
        params: AlertCreateForSubscriptionParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Alert

    /**
     * This endpoint allows you to disable an alert. To disable a plan-level alert for a specific
     * subscription, you must include the `subscription_id`. The `subscription_id` is not required
     * for customer or subscription level alerts.
     */
    suspend fun disable(
        alertConfigurationId: String,
        params: AlertDisableParams = AlertDisableParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Alert =
        disable(
            params.toBuilder().alertConfigurationId(alertConfigurationId).build(),
            requestOptions,
        )

    /** @see disable */
    suspend fun disable(
        params: AlertDisableParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Alert

    /** @see disable */
    suspend fun disable(alertConfigurationId: String, requestOptions: RequestOptions): Alert =
        disable(alertConfigurationId, AlertDisableParams.none(), requestOptions)

    /**
     * This endpoint allows you to enable an alert. To enable a plan-level alert for a specific
     * subscription, you must include the `subscription_id`. The `subscription_id` is not required
     * for customer or subscription level alerts.
     */
    suspend fun enable(
        alertConfigurationId: String,
        params: AlertEnableParams = AlertEnableParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Alert =
        enable(
            params.toBuilder().alertConfigurationId(alertConfigurationId).build(),
            requestOptions,
        )

    /** @see enable */
    suspend fun enable(
        params: AlertEnableParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Alert

    /** @see enable */
    suspend fun enable(alertConfigurationId: String, requestOptions: RequestOptions): Alert =
        enable(alertConfigurationId, AlertEnableParams.none(), requestOptions)

    /** A view of [AlertServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: (ClientOptions.Builder) -> Unit
        ): AlertServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /alerts/{alert_id}`, but is otherwise the same as
         * [AlertServiceAsync.retrieve].
         */
        @MustBeClosed
        suspend fun retrieve(
            alertId: String,
            params: AlertRetrieveParams = AlertRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Alert> =
            retrieve(params.toBuilder().alertId(alertId).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        suspend fun retrieve(
            params: AlertRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Alert>

        /** @see retrieve */
        @MustBeClosed
        suspend fun retrieve(
            alertId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<Alert> = retrieve(alertId, AlertRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `put /alerts/{alert_configuration_id}`, but is otherwise
         * the same as [AlertServiceAsync.update].
         */
        @MustBeClosed
        suspend fun update(
            alertConfigurationId: String,
            params: AlertUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Alert> =
            update(
                params.toBuilder().alertConfigurationId(alertConfigurationId).build(),
                requestOptions,
            )

        /** @see update */
        @MustBeClosed
        suspend fun update(
            params: AlertUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Alert>

        /**
         * Returns a raw HTTP response for `get /alerts`, but is otherwise the same as
         * [AlertServiceAsync.list].
         */
        @MustBeClosed
        suspend fun list(
            params: AlertListParams = AlertListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<AlertListPageAsync>

        /** @see list */
        @MustBeClosed
        suspend fun list(requestOptions: RequestOptions): HttpResponseFor<AlertListPageAsync> =
            list(AlertListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /alerts/{alert_configuration_id}`, but is
         * otherwise the same as [AlertServiceAsync.delete].
         */
        @MustBeClosed
        suspend fun delete(
            alertConfigurationId: String,
            params: AlertDeleteParams = AlertDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse =
            delete(
                params.toBuilder().alertConfigurationId(alertConfigurationId).build(),
                requestOptions,
            )

        /** @see delete */
        @MustBeClosed
        suspend fun delete(
            params: AlertDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse

        /** @see delete */
        @MustBeClosed
        suspend fun delete(
            alertConfigurationId: String,
            requestOptions: RequestOptions,
        ): HttpResponse = delete(alertConfigurationId, AlertDeleteParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /alerts/customer_id/{customer_id}`, but is
         * otherwise the same as [AlertServiceAsync.createForCustomer].
         */
        @MustBeClosed
        suspend fun createForCustomer(
            customerId: String,
            params: AlertCreateForCustomerParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Alert> =
            createForCustomer(params.toBuilder().customerId(customerId).build(), requestOptions)

        /** @see createForCustomer */
        @MustBeClosed
        suspend fun createForCustomer(
            params: AlertCreateForCustomerParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Alert>

        /**
         * Returns a raw HTTP response for `post
         * /alerts/external_customer_id/{external_customer_id}`, but is otherwise the same as
         * [AlertServiceAsync.createForExternalCustomer].
         */
        @MustBeClosed
        suspend fun createForExternalCustomer(
            externalCustomerId: String,
            params: AlertCreateForExternalCustomerParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Alert> =
            createForExternalCustomer(
                params.toBuilder().externalCustomerId(externalCustomerId).build(),
                requestOptions,
            )

        /** @see createForExternalCustomer */
        @MustBeClosed
        suspend fun createForExternalCustomer(
            params: AlertCreateForExternalCustomerParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Alert>

        /**
         * Returns a raw HTTP response for `post /alerts/plan_id/{plan_id}`, but is otherwise the
         * same as [AlertServiceAsync.createForPlan].
         */
        @MustBeClosed
        suspend fun createForPlan(
            planId: String,
            params: AlertCreateForPlanParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Alert> =
            createForPlan(params.toBuilder().planId(planId).build(), requestOptions)

        /** @see createForPlan */
        @MustBeClosed
        suspend fun createForPlan(
            params: AlertCreateForPlanParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Alert>

        /**
         * Returns a raw HTTP response for `post /alerts/subscription_id/{subscription_id}`, but is
         * otherwise the same as [AlertServiceAsync.createForSubscription].
         */
        @MustBeClosed
        suspend fun createForSubscription(
            subscriptionId: String,
            params: AlertCreateForSubscriptionParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Alert> =
            createForSubscription(
                params.toBuilder().subscriptionId(subscriptionId).build(),
                requestOptions,
            )

        /** @see createForSubscription */
        @MustBeClosed
        suspend fun createForSubscription(
            params: AlertCreateForSubscriptionParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Alert>

        /**
         * Returns a raw HTTP response for `post /alerts/{alert_configuration_id}/disable`, but is
         * otherwise the same as [AlertServiceAsync.disable].
         */
        @MustBeClosed
        suspend fun disable(
            alertConfigurationId: String,
            params: AlertDisableParams = AlertDisableParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Alert> =
            disable(
                params.toBuilder().alertConfigurationId(alertConfigurationId).build(),
                requestOptions,
            )

        /** @see disable */
        @MustBeClosed
        suspend fun disable(
            params: AlertDisableParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Alert>

        /** @see disable */
        @MustBeClosed
        suspend fun disable(
            alertConfigurationId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<Alert> =
            disable(alertConfigurationId, AlertDisableParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /alerts/{alert_configuration_id}/enable`, but is
         * otherwise the same as [AlertServiceAsync.enable].
         */
        @MustBeClosed
        suspend fun enable(
            alertConfigurationId: String,
            params: AlertEnableParams = AlertEnableParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Alert> =
            enable(
                params.toBuilder().alertConfigurationId(alertConfigurationId).build(),
                requestOptions,
            )

        /** @see enable */
        @MustBeClosed
        suspend fun enable(
            params: AlertEnableParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Alert>

        /** @see enable */
        @MustBeClosed
        suspend fun enable(
            alertConfigurationId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<Alert> =
            enable(alertConfigurationId, AlertEnableParams.none(), requestOptions)
    }
}
