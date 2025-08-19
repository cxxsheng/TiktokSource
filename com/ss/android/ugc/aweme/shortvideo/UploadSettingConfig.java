package com.ss.android.ugc.aweme.shortvideo;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.ModelChecker;

/* loaded from: classes24.dex */
public class UploadSettingConfig extends ModelChecker {

    @SerializedName("enable_pre_upload")
    public int b;

    @SerializedName("pre_upload_encryption_mode")
    public int c;

    @SerializedName("dns_main_type")
    public int g;

    @SerializedName("dns_back_type")
    public int h;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("last_preview_time")
    public long f12361m;

    @SerializedName("has_live")
    public boolean n;

    @SerializedName("preview_sticker_data")
    public PreviewStickerInfo o;

    @SerializedName("tc_error_downgrade_toast")
    public String p;

    @SerializedName("upload_main_network_type")
    public int q;

    @SerializedName("upload_backup_network_type")
    public int r;

    @SerializedName("publish_close_client_watermark")
    public int a = 1;

    @SerializedName("sw_encode_score")
    public float d = -1.0f;

    @SerializedName("hw_encode_score")
    public float e = -1.0f;

    @SerializedName("dns_version")
    public int f = -1;

    @SerializedName("dns_backup_used_delay_time")
    public int i = 2;

    @SerializedName("dns_expired_time")
    public int j = 60;

    @SerializedName("dns_own_server")
    public String k = "";

    @SerializedName("dns_google_server")
    public String l = "dns.google.com";

    @SerializedName("socket_number")
    public int s = 1;

    /* renamed from: t, reason: collision with root package name */
    @SerializedName("hd_publish_strategy_publish_without_interruption")
    public int f12362t = -1;

    @SerializedName("hd_publish_strategy_2")
    public int u = -1;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadSettingConfig{publishCloseClientWatermark=");
        sb.append(this.a);
        sb.append(", enablePreUpload=");
        sb.append(this.b);
        sb.append(", preUploadEncryptionMode=");
        sb.append(this.c);
        sb.append(", swEncodeScore=");
        sb.append(this.d);
        sb.append(", hwEncodeScore=");
        sb.append(this.e);
        sb.append(", dnsVersion=");
        sb.append(this.f);
        sb.append(", dnsMainType=");
        sb.append(this.g);
        sb.append(", dnsBackType=");
        sb.append(this.h);
        sb.append(", dnsBackupUsedDelayTime=");
        sb.append(this.i);
        sb.append(", dnsExpiredTime=");
        sb.append(this.j);
        sb.append(", dnsOwnServer='");
        sb.append(this.k);
        sb.append('\'');
        sb.append(", dnsGoogleServer='");
        sb.append(this.l);
        sb.append('\'');
        sb.append(", lastPreviewTime='");
        sb.append(this.f12361m);
        sb.append('\'');
        sb.append(", mainNetworkType='");
        sb.append(this.q);
        sb.append('\'');
        sb.append(", backupNetworkType='");
        sb.append(this.r);
        sb.append('\'');
        sb.append(", hd_publish_strategy_publish_without_interruption='");
        sb.append(this.f12362t);
        sb.append('\'');
        sb.append(", hd_publish_strategy_2='");
        sb.append(this.u);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
