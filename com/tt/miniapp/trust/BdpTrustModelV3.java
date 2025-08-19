package com.tt.miniapp.trust;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class BdpTrustModelV3 {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("included")
    public boolean included;

    @SerializedName("subTitle")
    public String subTitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("code")
    public String code = "";

    @SerializedName("enableValues")
    public Set<String> enableValue = new HashSet();

    public final String getCode() {
        return this.code;
    }

    public final String getContent() {
        return this.content;
    }

    public final Set<String> getEnableValue() {
        return this.enableValue;
    }

    public final boolean getIncluded() {
        return this.included;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setIncluded(boolean z) {
        this.included = z;
    }

    public final void setSubTitle(String str) {
        this.subTitle = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.code = str;
    }

    public final void setEnableValue(Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.enableValue = set;
    }
}
