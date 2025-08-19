package com.ss.android.ugc.aweme.apibean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes35.dex */
public final class LunaDownloadInfoResponse extends BaseResponse {

    @SerializedName("android_download_url")
    public String a;

    @SerializedName("android_download_backup_urls")
    public List<String> b;

    @SerializedName("compliance_info")
    public LunaComplianceInfo c;

    @SerializedName("request_cache_time")
    public Long d;

    public final LunaComplianceInfo LJJLIIIJLJLI() {
        return this.c;
    }

    public final List<String> LJJLIIIJLLLLLLLZ() {
        return this.b;
    }

    public final String LJJLIIJ() {
        return this.a;
    }
}
