package com.ss.android.ugc.aweme.shortvideo;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.base.api.Required;

/* loaded from: classes40.dex */
public class UploadVideoConfig extends ModelChecker {

    @SerializedName("testSpeedAppKey")
    public String A;

    @SerializedName("testSpeedAuthorization")
    public String B;

    @SerializedName("testSpeedAuthorization2")
    public STSAuthConfig C;

    @SerializedName("captionAppKey")
    public String D;

    @SerializedName("captionAuthorization")
    public String E;

    @SerializedName("captionAuthorization2")
    public STSAuthConfig F;

    @SerializedName("aiCutAuthorization")
    public String G;

    @SerializedName("aiCutAppKey")
    public String H;

    @SerializedName("aiCutAuthorization2")
    public STSAuthConfig I;

    /* renamed from: J, reason: collision with root package name */
    @SerializedName("redPacketAppKey")
    public String f12363J;

    @SerializedName("redPacketAuthorization")
    public String K;

    @SerializedName("redPacketAuthorization2")
    public STSAuthConfig L;

    @SerializedName("fileHostName")
    public String M;

    @SerializedName("appKey")
    @Required
    public String a;

    @SerializedName("authorization")
    @Required
    public String b;

    @SerializedName("authorization2")
    @Required
    public STSAuthConfig c;

    @SerializedName("videoHostName")
    @Required
    public String d;

    @SerializedName("uploadRegion")
    public String e;

    @SerializedName("userStoreRegion")
    public String f;

    @SerializedName("enableHttps")
    public int g;

    @SerializedName("sliceTimeout")
    public int h;

    @SerializedName("sliceRetryCount")
    public int i;

    @SerializedName("sliceSize")
    public int j;

    @SerializedName("maxFailTime")
    public int l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("enableExternDNS")
    public int f12364m;

    @SerializedName("enableTTNetDNS")
    public int o;

    @SerializedName("enablePostMethod")
    public int p;

    @SerializedName("enableExternNet")
    public int r;

    @SerializedName("enableQuic")
    public int s;

    /* renamed from: t, reason: collision with root package name */
    @SerializedName("enableMutitask")
    public int f12365t;

    @SerializedName("ttnetConfigValue")
    public int u;

    @SerializedName("enable_tt_uploader_log_callback")
    public boolean v;

    @SerializedName("is_stream_upload_enable")
    public int w;

    @SerializedName("enable_client_network_judgement")
    public boolean x;

    @SerializedName("enable_tt_uploader_ev_state")
    public boolean y;

    @SerializedName("socketNumber")
    public int z;

    @SerializedName("fileRetryCount")
    public int k = 1;

    @SerializedName("aliveMaxFailTime")
    public int n = 6;

    @SerializedName("openTimeOut")
    public int q = 5000;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadVideoConfig{appKey='");
        sb.append(this.a);
        sb.append('\'');
        sb.append(", fileHostName='");
        sb.append(this.M);
        sb.append('\'');
        sb.append(", videoHostName='");
        sb.append(this.d);
        sb.append('\'');
        sb.append(", sliceTimeout=");
        sb.append(this.h);
        sb.append(", sliceRetryCount=");
        sb.append(this.i);
        sb.append(", sliceSize=");
        sb.append(this.j);
        sb.append(", fileRetryCount=");
        sb.append(this.k);
        sb.append(", maxFailTime=");
        sb.append(this.l);
        sb.append(", authorization='");
        sb.append(this.b);
        sb.append('\'');
        sb.append(", enableHttps=");
        sb.append(this.g);
        sb.append(", enableExternDNS=");
        sb.append(this.f12364m);
        sb.append(", aliveMaxFailTime=");
        sb.append(this.n);
        sb.append(", enableTTNetDNS=");
        sb.append(this.o);
        sb.append(", enablePostMethod=");
        sb.append(this.p);
        sb.append(", openTimeOut=");
        sb.append(this.q);
        sb.append(", uploadRegion='");
        sb.append(this.e);
        sb.append('\'');
        sb.append(", enableExternNet=");
        sb.append(this.r);
        sb.append(", enableQuic=");
        sb.append(this.s);
        sb.append(", enableMutitask=");
        sb.append(this.f12365t);
        sb.append(", ttnetConfigValue=");
        sb.append(this.u);
        sb.append(", enableTTUploaderLogCallback=");
        sb.append(this.v);
        sb.append(", isStreamUploadEnable=");
        sb.append(this.w);
        sb.append(", enableClientNetworkJudgement=");
        sb.append(this.x);
        sb.append(", testSpeedAppKey='");
        sb.append(this.A);
        sb.append('\'');
        sb.append(", testSpeedAuthorization='");
        sb.append(this.B);
        sb.append('\'');
        sb.append(", testSpeedAuthorizationV2='");
        sb.append(this.C);
        sb.append('\'');
        sb.append(", captionAppKey='");
        sb.append(this.D);
        sb.append('\'');
        sb.append(", captionAuthorization='");
        sb.append(this.E);
        sb.append('\'');
        sb.append(", captionAuthorizationV2='");
        sb.append(this.F);
        sb.append('\'');
        sb.append(", aiCutAppKey='");
        sb.append(this.H);
        sb.append('\'');
        sb.append(", aiCutAuthorization='");
        sb.append(this.G);
        sb.append('\'');
        sb.append(", aiCutAuthorizationV2='");
        sb.append(this.I);
        sb.append('\'');
        sb.append(", redPacketAppKey='");
        sb.append(this.f12363J);
        sb.append('\'');
        sb.append(", redPacketAuth='");
        sb.append(this.K);
        sb.append('\'');
        sb.append(", redPacketAuthorizationV2='");
        sb.append(this.L);
        sb.append('\'');
        sb.append(", authorization2='");
        sb.append(this.c);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
