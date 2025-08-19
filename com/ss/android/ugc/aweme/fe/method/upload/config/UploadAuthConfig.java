package com.ss.android.ugc.aweme.fe.method.upload.config;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.base.api.Required;

/* loaded from: classes5.dex */
public final class UploadAuthConfig extends ModelChecker {

    @SerializedName("code")
    @Required
    public int a;

    @SerializedName("message")
    @Required
    public String b = "";

    @SerializedName("data")
    public UploadConfig c;

    public final UploadConfig LJJLIIIJLJLI() {
        return this.c;
    }

    public final int getCode() {
        return this.a;
    }

    public final String getMessage() {
        return this.b;
    }
}
