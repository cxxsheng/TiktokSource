package com.ss.android.ugc.aweme.bizmodule.diamond.c2;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes17.dex */
public final class DiamondCardOperateInfo {

    @SerializedName("animation")
    public final boolean animation;

    @SerializedName("card_type")
    public final int cardType;

    @SerializedName("operate_type")
    public final String operateType;

    @SerializedName("unique_id")
    public final String uniqueId;

    public final boolean getAnimation() {
        return this.animation;
    }

    public final int getCardType() {
        return this.cardType;
    }

    public final String getOperateType() {
        return this.operateType;
    }

    public final String getUniqueId() {
        return this.uniqueId;
    }

    public DiamondCardOperateInfo() {
        this(null, -1, null, true);
    }

    public DiamondCardOperateInfo(String str, int i, String str2, boolean z) {
        this.operateType = str;
        this.cardType = i;
        this.uniqueId = str2;
        this.animation = z;
    }
}
