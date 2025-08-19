package com.ss.android.ugc.aweme.live.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes48.dex */
public final class GroupPurchaseMinusSale implements Serializable {

    @SerializedName("minus_sale_price")
    public long minusSalePrice;

    @SerializedName("minus_sale_id")
    public String saleId = "";

    @SerializedName("left_quantity_tag")
    public String leftQuantity = "";

    @SerializedName("minus_sale_ticket_tag")
    public String saleTag = "";

    @SerializedName("actual_amount_tag")
    public String actualAmount = "";

    @SerializedName("minus_type")
    public String minusSaleTag = "";

    @SerializedName("minus_rule")
    public String minusSaleRule = "";

    @SerializedName("alliance_task_id")
    public String taskId = "";

    @SerializedName("minus_activity_id")
    public String minusActivityId = "";

    public final String getActualAmount() {
        return this.actualAmount;
    }

    public final String getLeftQuantity() {
        return this.leftQuantity;
    }

    public final String getMinusActivityId() {
        return this.minusActivityId;
    }

    public final long getMinusSalePrice() {
        return this.minusSalePrice;
    }

    public final String getMinusSaleRule() {
        return this.minusSaleRule;
    }

    public final String getMinusSaleTag() {
        return this.minusSaleTag;
    }

    public final String getSaleId() {
        return this.saleId;
    }

    public final String getSaleTag() {
        return this.saleTag;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final void setActualAmount(String str) {
        this.actualAmount = str;
    }

    public final void setLeftQuantity(String str) {
        this.leftQuantity = str;
    }

    public final void setMinusActivityId(String str) {
        this.minusActivityId = str;
    }

    public final void setMinusSalePrice(long j) {
        this.minusSalePrice = j;
    }

    public final void setMinusSaleRule(String str) {
        this.minusSaleRule = str;
    }

    public final void setMinusSaleTag(String str) {
        this.minusSaleTag = str;
    }

    public final void setSaleId(String str) {
        this.saleId = str;
    }

    public final void setSaleTag(String str) {
        this.saleTag = str;
    }

    public final void setTaskId(String str) {
        this.taskId = str;
    }
}
