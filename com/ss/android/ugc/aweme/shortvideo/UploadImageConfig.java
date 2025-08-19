package com.ss.android.ugc.aweme.shortvideo;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.ModelChecker;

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
    public String i;

    @SerializedName("authorization2")
    public STSAuthConfig j;

    @SerializedName("enableHttps")
    public int k;

    @SerializedName("socketNumber")
    public int l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("uploadRegion")
    public String f12360m;

    @SerializedName("userStoreRegion")
    public String n;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadImageConfig{authorization='");
        sb.append(this.i);
        sb.append('\'');
        sb.append(", authorization2=");
        sb.append(this.j);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
