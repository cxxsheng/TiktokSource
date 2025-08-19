package com.ss.android.ugc.aweme.shortvideo;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.ModelChecker;

/* loaded from: classes24.dex */
public class UploadStickerConfig extends ModelChecker {

    @SerializedName("session_token")
    public String a;

    @SerializedName("access_key")
    public String b;

    @SerializedName("secret_key")
    public String c;

    @SerializedName("expired_time")
    public int d;

    @SerializedName("current_time")
    public int e;

    @SerializedName("space_name")
    public String f;

    @SerializedName("upload_domain")
    public String g;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadStickerConfig{ sessionToken='");
        sb.append(this.a);
        sb.append('\'');
        sb.append(", accessKey=");
        sb.append(this.b);
        sb.append(", secretKey=");
        sb.append(this.c);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
