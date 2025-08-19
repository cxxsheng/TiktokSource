package com.ss.android.ugc.aweme.shortvideo;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.ModelChecker;

/* loaded from: classes40.dex */
public class UploadAudioConfig extends ModelChecker {

    @SerializedName("imageHostName")
    public String a;

    @SerializedName("fileRetryCount")
    public int b;

    @SerializedName("socketNumber")
    public int c;

    @SerializedName("maxFailTimeEnabled")
    public boolean d;

    @SerializedName("appKey")
    public String e;

    @SerializedName("fileHostName")
    public String f;

    @SerializedName("authorization2")
    public STSAuthConfig g;

    @SerializedName("rwTimeout")
    public int h;

    @SerializedName("maxFailTime")
    public int i;

    @SerializedName("vc_authorization")
    public String j;

    @SerializedName("vc_authorization2")
    public STSAuthConfig k;

    @SerializedName("vc_appkey")
    public String l;
}
