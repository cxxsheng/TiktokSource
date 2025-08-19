package com.bytedance.locallife.groupon.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public final class DiamondCardOperateInfo {

    @SerializedName("animation")
    public final boolean animation;

    @SerializedName("card_type")
    public final int cardType;

    @SerializedName("operate_type")
    public final String operateType;

    public final boolean getAnimation() {
        return this.animation;
    }

    public final int getCardType() {
        return this.cardType;
    }

    public final String getOperateType() {
        return this.operateType;
    }

    public DiamondCardOperateInfo() {
        this(null, -1, true);
    }

    public DiamondCardOperateInfo(String str, int i, boolean z) {
        this.operateType = str;
        this.cardType = i;
        this.animation = z;
    }
}
