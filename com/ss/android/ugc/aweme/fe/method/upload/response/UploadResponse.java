package com.ss.android.ugc.aweme.fe.method.upload.response;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.ModelChecker;

/* loaded from: classes5.dex */
public final class UploadResponse extends ModelChecker {

    @SerializedName("main_url")
    public String a = "";

    @SerializedName("backup_url")
    public String b = "";

    @SerializedName("poster_url")
    public String c = "";

    @SerializedName("MediaType")
    public String d = "";

    public final String LJJLIIIJLJLI() {
        return this.c;
    }

    public final String LJJLIIIJLLLLLLLZ() {
        return this.b;
    }

    public final String LJJLIIJ() {
        return this.a;
    }

    public final String getMediaType() {
        return this.d;
    }
}
