package com.ss.android.ugc.aweme.goldbooster_api.popup;

import X.C1144960fn9;
import X.C1145040fnH;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PopupAction {
    public static final C1145040fnH Companion = new Object() { // from class: X.0fnH
    };

    @SerializedName("fail_action")
    public final String failAction;

    @SerializedName("key")
    public final String key;

    @SerializedName("params")
    public final C1144960fn9 params;

    @SerializedName("success_action")
    public final String successAction;

    @SerializedName("type")
    public final int type;

    public final String getFailAction() {
        return this.failAction;
    }

    public final String getKey() {
        return this.key;
    }

    public final C1144960fn9 getParams() {
        return this.params;
    }

    public final String getSuccessAction() {
        return this.successAction;
    }

    public final int getType() {
        return this.type;
    }

    public PopupAction(int i, String str, String str2, String str3, C1144960fn9 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.type = i;
        this.key = str;
        this.successAction = str2;
        this.failAction = str3;
        this.params = params;
    }
}
