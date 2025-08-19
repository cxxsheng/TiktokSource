package com.ss.android.ugc.aweme.commerce.sdk.feed.hybrid.model;

import X.C344090DUe;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class Tracker implements Serializable {
    public static final C344090DUe Companion = new Object() { // from class: X.0DUe
    };

    @SerializedName("click_order")
    public final String clickOrder;

    @SerializedName("ecom_from_merge")
    public final String ecomEntranceFrom;

    @SerializedName("enter_from")
    public final String enterFrom;

    @SerializedName("enter_from_merge")
    public final String enterFromMerge;

    @SerializedName("enter_method")
    public final String enterMethod;

    @SerializedName("entrance_type")
    public final String entranceType;

    @SerializedName("outflow_order")
    public final String outflowOrder;

    @SerializedName("previous_page")
    public final String previousPage;

    @SerializedName("resource_id")
    public final String resourceId;

    @SerializedName("tab_id")
    public final String tabId;

    public final String getClickOrder() {
        return this.clickOrder;
    }

    public final String getEcomEntranceFrom() {
        return this.ecomEntranceFrom;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterFromMerge() {
        return this.enterFromMerge;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getEntranceType() {
        return this.entranceType;
    }

    public final String getOutflowOrder() {
        return this.outflowOrder;
    }

    public final String getPreviousPage() {
        return this.previousPage;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public final String getTabId() {
        return this.tabId;
    }
}
