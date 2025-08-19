package com.ss.android.ugc.aweme.ttuploader.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.base.api.Required;

/* loaded from: classes40.dex */
public final class UploadVideoConfig extends ModelChecker {

    @SerializedName("captionAppKey")
    public String A;

    @SerializedName("captionAuthorization")
    public String B;

    @SerializedName("appKey")
    @Required
    public String a;

    @SerializedName("fileHostName")
    @Required
    public String b;

    @SerializedName("videoHostName")
    @Required
    public String c;

    @SerializedName("sliceTimeout")
    public int d;

    @SerializedName("sliceRetryCount")
    public int e;

    @SerializedName("sliceSize")
    public int f;

    @SerializedName("fileRetryCount")
    public int g;

    @SerializedName("maxFailTime")
    public int h;

    @SerializedName("authorization")
    @Required
    public String i;

    @SerializedName("authorization2")
    @Required
    public UploadAuthInfoV2 j;

    @SerializedName("enableHttps")
    public int k;

    @SerializedName("enableExternDNS")
    public int l;

    @SerializedName("enableTTNetDNS")
    public int n;

    @SerializedName("enablePostMethod")
    public int o;

    @SerializedName("uploadRegion")
    public String q;

    @SerializedName("enableExternNet")
    public int r;

    @SerializedName("enableQuic")
    public int s;

    /* renamed from: t, reason: collision with root package name */
    @SerializedName("enableMutitask")
    public int f13662t;

    @SerializedName("ttnetConfigValue")
    public int u;

    @SerializedName("enable_tt_uploader_log_callback")
    public boolean v;

    @SerializedName("is_stream_upload_enable")
    public int w;

    @SerializedName("enable_client_network_judgement")
    public boolean x;

    @SerializedName("testSpeedAppKey")
    public String y;

    @SerializedName("testSpeedAuthorization")
    public String z;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("aliveMaxFailTime")
    public int f13661m = 6;

    @SerializedName("openTimeOut")
    public long p = 5000;
}
