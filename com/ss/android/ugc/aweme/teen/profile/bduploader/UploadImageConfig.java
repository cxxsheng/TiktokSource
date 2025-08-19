package com.ss.android.ugc.aweme.teen.profile.bduploader;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.base.api.Required;

/* loaded from: classes40.dex */
public final class UploadImageConfig extends ModelChecker {

    @SerializedName("appKey")
    public String a;

    @SerializedName("fileHostName")
    public String b;

    @SerializedName("imageHostName")
    public String c;

    @SerializedName("fileRetryCount")
    public int d;

    @SerializedName("rwTimeout")
    public int e;

    @SerializedName("sliceSize")
    public int f;

    @SerializedName("sliceTimeout")
    public int g;

    @SerializedName("sliceRetryCount")
    public int h;

    @SerializedName("authorization")
    @Required
    public String i;

    @SerializedName("authorization2")
    @Required
    public STSAuthConfig j;

    public final STSAuthConfig LJJLIIIJLJLI() {
        return this.j;
    }

    public final int LJJLIIIJLLLLLLLZ() {
        return this.d;
    }

    public final String LJJLIIJ() {
        return this.c;
    }

    public final int LJJLJ() {
        return this.h;
    }

    public final int LJJLJLI() {
        return this.f;
    }

    public final int LJJLL() {
        return this.g;
    }
}
