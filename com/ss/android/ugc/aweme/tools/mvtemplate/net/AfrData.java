package com.ss.android.ugc.aweme.tools.mvtemplate.net;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class AfrData {
    public String algorithm = "";

    @SerializedName("pic_conf")
    public String jsonResult = "";
    public String pic;

    public final String getAlgorithm() {
        return this.algorithm;
    }

    public final String getJsonResult() {
        return this.jsonResult;
    }

    public final String getPic() {
        return this.pic;
    }

    public final void setPic(String str) {
        this.pic = str;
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
