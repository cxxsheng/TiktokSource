package com.ss.android.ugc.aweme.fe.method.upload.config;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.base.api.Required;

/* loaded from: classes5.dex */
public final class UploadConfig extends ModelChecker {

    @SerializedName("appKey")
    @Required
    public String a = "";

    @SerializedName("authorization")
    @Required
    public String b = "";

    @SerializedName("videoHostName")
    @Required
    public String c = "";

    @SerializedName("imageHostName")
    @Required
    public String d = "";

    @SerializedName("sliceTimeout")
    public int e;

    @SerializedName("sliceRetryCount")
    public int f;

    @SerializedName("sliceSize")
    public int g;

    @SerializedName("socketNumber")
    public int h;

    @SerializedName("fileRetryCount")
    public int i;

    @SerializedName("maxFailTime")
    public int j;

    @SerializedName("maxFileSize")
    public int k;

    @SerializedName("enableHttps")
    public int l;

    public final int LJJLIIIJLJLI() {
        return this.l;
    }

    public final int LJJLIIIJLLLLLLLZ() {
        return this.i;
    }

    public final int LJJLIIJ() {
        return this.j;
    }

    public final int LJJLJ() {
        return this.k;
    }

    public final int LJJLJLI() {
        return this.f;
    }

    public final int LJJLL() {
        return this.g;
    }

    public final int LJJZ() {
        return this.e;
    }

    public final int LJJZZI() {
        return this.h;
    }

    public final String LJJZZIII() {
        return this.c;
    }
}
