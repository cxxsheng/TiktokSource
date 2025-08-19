package com.ss.android.ugc.aweme.music.network.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.base.api.Required;

/* loaded from: classes40.dex */
public class UploadImageConfig extends ModelChecker {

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

    @SerializedName("enableHttps")
    public int j;

    @SerializedName("userStoreRegion")
    public String k;
}
