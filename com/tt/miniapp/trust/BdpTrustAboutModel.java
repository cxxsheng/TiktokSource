package com.tt.miniapp.trust;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BdpTrustAboutModel {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title = "";

    @SerializedName("satisfied_content")
    public String satisfiedContent = "";

    @SerializedName("dissatisfied_content")
    public String dissatisfiedContent = "";

    public final String getDissatisfiedContent() {
        return this.dissatisfiedContent;
    }

    public final String getSatisfiedContent() {
        return this.satisfiedContent;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setDissatisfiedContent(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dissatisfiedContent = str;
    }

    public final void setSatisfiedContent(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.satisfiedContent = str;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }
}
