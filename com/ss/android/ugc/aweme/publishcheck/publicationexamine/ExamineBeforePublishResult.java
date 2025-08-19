package com.ss.android.ugc.aweme.publishcheck.publicationexamine;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ExamineBeforePublishResult extends BaseResponse {

    @SerializedName("remain_count")
    public int remainCount;

    @SerializedName("show_type")
    public int showType;

    @SerializedName("token")
    public String token = "";

    @SerializedName("fail_toast")
    public String failToast = "";

    @SerializedName("subtitle")
    public String subtitle = "";

    public final String getFailToast() {
        return this.failToast;
    }

    public final int getRemainCount() {
        return this.remainCount;
    }

    public final int getShowType() {
        return this.showType;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getToken() {
        return this.token;
    }

    public final boolean isExamineSuccess() {
        if (this.failToast.length() == 0) {
            return true;
        }
        return false;
    }

    public final void setRemainCount(int i) {
        this.remainCount = i;
    }

    public final void setShowType(int i) {
        this.showType = i;
    }

    public final void setFailToast(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.failToast = str;
    }

    public final void setSubtitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.subtitle = str;
    }

    public final void setToken(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.token = str;
    }
}
