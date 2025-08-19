package com.bytedance.android.shopping.infeed.data.idl;

import X.C1210360hUd;
import X.C20619115fW;
import X.C20621115fq;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes38.dex */
public final class InFeedProductV2 implements Serializable {
    public transient C20619115fW a;

    @SerializedName("card_name")
    public final String cardName;

    @SerializedName("card_subtype")
    public final String cardSubtype;

    @SerializedName("card_type")
    public final String cardType;

    @SerializedName("custom")
    public C20621115fq custom;

    @SerializedName("filter_data")
    public final C1210360hUd filterData;
    public boolean isCacheData;

    @SerializedName("pack_data")
    public InFeedProductPackData packData;

    public final String getCardName() {
        return this.cardName;
    }

    public final String getCardSubtype() {
        return this.cardSubtype;
    }

    public final String getCardType() {
        return this.cardType;
    }

    public final C20621115fq getCustom() {
        return this.custom;
    }

    public final C1210360hUd getFilterData() {
        return this.filterData;
    }

    public final InFeedProductPackData getPackData() {
        return this.packData;
    }

    public final C20619115fW getRespExtra() {
        return this.a;
    }

    public final boolean isCacheData() {
        return this.isCacheData;
    }

    public final void setCacheData(boolean z) {
        this.isCacheData = z;
    }

    public final void setCustom(C20621115fq c20621115fq) {
        this.custom = c20621115fq;
    }

    public final void setPackData(InFeedProductPackData inFeedProductPackData) {
        this.packData = inFeedProductPackData;
    }

    public final void setRespExtra(C20619115fW c20619115fW) {
        this.a = c20619115fW;
    }
}
