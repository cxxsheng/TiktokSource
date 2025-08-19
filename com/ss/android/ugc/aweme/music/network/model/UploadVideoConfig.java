package com.ss.android.ugc.aweme.music.network.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.base.api.Required;

/* loaded from: classes40.dex */
public class UploadVideoConfig extends ModelChecker {

    @SerializedName("captionAppKey")
    public String A;

    @SerializedName("captionAuthorization")
    public String B;

    @SerializedName("userStoreRegion")
    public String C;

    @SerializedName("aiCutAuthorization")
    public String D;

    @SerializedName("aiCutAppKey")
    public String E;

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

    @SerializedName("maxFailTime")
    public int h;

    @SerializedName("authorization")
    @Required
    public String i;

    @SerializedName("enableHttps")
    public int j;

    @SerializedName("enableExternDNS")
    public int k;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("enableTTNetDNS")
    public int f11378m;

    @SerializedName("enablePostMethod")
    public int n;

    @SerializedName("uploadRegion")
    public String p;

    @SerializedName("enableExternNet")
    public int q;

    @SerializedName("enableQuic")
    public int r;

    @SerializedName("enableMutitask")
    public int s;

    /* renamed from: t, reason: collision with root package name */
    @SerializedName("ttnetConfigValue")
    public int f11379t;

    @SerializedName("enable_tt_uploader_log_callback")
    public boolean u;

    @SerializedName("is_stream_upload_enable")
    public int v;

    @SerializedName("enable_client_network_judgement")
    public boolean w;

    @SerializedName("enable_tt_uploader_ev_state")
    public boolean x;

    @SerializedName("testSpeedAppKey")
    public String y;

    @SerializedName("testSpeedAuthorization")
    public String z;

    @SerializedName("fileRetryCount")
    public int g = 1;

    @SerializedName("aliveMaxFailTime")
    public int l = 6;

    @SerializedName("openTimeOut")
    public int o = 5000;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadVideoConfig{appKey='");
        sb.append(this.a);
        sb.append('\'');
        sb.append(", fileHostName='");
        sb.append(this.b);
        sb.append('\'');
        sb.append(", videoHostName='");
        sb.append(this.c);
        sb.append('\'');
        sb.append(", sliceTimeout=");
        sb.append(this.d);
        sb.append(", sliceRetryCount=");
        sb.append(this.e);
        sb.append(", sliceSize=");
        sb.append(this.f);
        sb.append(", fileRetryCount=");
        sb.append(this.g);
        sb.append(", maxFailTime=");
        sb.append(this.h);
        sb.append(", authorization='");
        sb.append(this.i);
        sb.append('\'');
        sb.append(", enableHttps=");
        sb.append(this.j);
        sb.append(", enableExternDNS=");
        sb.append(this.k);
        sb.append(", aliveMaxFailTime=");
        sb.append(this.l);
        sb.append(", enableTTNetDNS=");
        sb.append(this.f11378m);
        sb.append(", enablePostMethod=");
        sb.append(this.n);
        sb.append(", openTimeOut=");
        sb.append(this.o);
        sb.append(", uploadRegion='");
        sb.append(this.p);
        sb.append('\'');
        sb.append(", enableExternNet=");
        sb.append(this.q);
        sb.append(", enableQuic=");
        sb.append(this.r);
        sb.append(", enableMutitask=");
        sb.append(this.s);
        sb.append(", ttnetConfigValue=");
        sb.append(this.f11379t);
        sb.append(", enableTTUploaderLogCallback=");
        sb.append(this.u);
        sb.append(", isStreamUploadEnable=");
        sb.append(this.v);
        sb.append(", enableClientNetworkJudgement=");
        sb.append(this.w);
        sb.append(", testSpeedAppKey='");
        sb.append(this.y);
        sb.append('\'');
        sb.append(", testSpeedAuthorization='");
        sb.append(this.z);
        sb.append('\'');
        sb.append(", captionAppKey='");
        sb.append(this.A);
        sb.append('\'');
        sb.append(", captionAuthorization='");
        sb.append(this.B);
        sb.append('\'');
        sb.append(", aiCutAuthorization='");
        sb.append(this.D);
        sb.append('\'');
        sb.append(", aiCutAppKey='");
        sb.append(this.E);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
