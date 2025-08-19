package com.ss.android.ugc.aweme.goldbooster_api.popup;

import X.C1143330fkW;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes19.dex */
public final class ToastInfo implements Serializable {
    public static final C1143330fkW Companion = new Object() { // from class: X.0fkW
    };

    @SerializedName("fail_info")
    public final String failInfo;

    @SerializedName("style")
    public final int style;

    @SerializedName("success_info")
    public final String successInfo;

    public final String getFailInfo() {
        return this.failInfo;
    }

    public final int getStyle() {
        return this.style;
    }

    public final String getSuccessInfo() {
        return this.successInfo;
    }

    public ToastInfo() {
        this(null, "网络出错\n请稍后重试", 0);
    }

    public ToastInfo(String str, String str2, int i) {
        this.successInfo = str;
        this.failInfo = str2;
        this.style = i;
    }
}
