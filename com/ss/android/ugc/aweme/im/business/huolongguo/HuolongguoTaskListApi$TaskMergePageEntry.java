package com.ss.android.ugc.aweme.im.business.huolongguo;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;

/* loaded from: classes.dex */
public final class HuolongguoTaskListApi$TaskMergePageEntry {

    @SerializedName("action_des")
    public final String actionDesc;

    @SerializedName("award_point")
    public final String awardPoint;

    @SerializedName("award_point_android")
    public final String awardPointAndroid;

    @SerializedName("simple_award_point")
    public final String simpleAwardPoint;

    @SerializedName("simple_award_point_android")
    public final String simpleAwardPointAndroid;

    @SerializedName("support_desc")
    public final String supportDesc;

    public final String getActionDesc() {
        return this.actionDesc;
    }

    public final String getAwardPoint() {
        return this.awardPoint;
    }

    public final String getAwardPointAndroid() {
        return this.awardPointAndroid;
    }

    public final String getSimpleAwardPoint() {
        return this.simpleAwardPoint;
    }

    public final String getSimpleAwardPointAndroid() {
        return this.simpleAwardPointAndroid;
    }

    public final String getSupportDesc() {
        return this.supportDesc;
    }

    public String toString() {
        return FormatExtensionKtKt.toJSONString(this);
    }
}
