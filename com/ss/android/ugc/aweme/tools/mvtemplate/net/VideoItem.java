package com.ss.android.ugc.aweme.tools.mvtemplate.net;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class VideoItem {
    public String content;
    public String algorithm = "";

    @SerializedName("video_conf")
    public String jsonResult = "";

    public final String getAlgorithm() {
        return this.algorithm;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getJsonResult() {
        return this.jsonResult;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setAlgorithm(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.algorithm = str;
    }

    public final void setJsonResult(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.jsonResult = str;
    }
}
