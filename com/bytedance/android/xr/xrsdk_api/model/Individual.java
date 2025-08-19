package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class Individual implements Serializable {
    public long from_im_user_id;
    public String from_sec_user_id;
    public String live_core_param;
    public String live_neptune_core_settings;
    public String rtc_app_id;
    public String rtc_ext_info;
    public String rtc_tag;
    public int status;
    public String token;

    public final Individual copy(String str, String str2, long j, int i, String from_sec_user_id, String live_core_param, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(from_sec_user_id, "from_sec_user_id");
        Intrinsics.checkNotNullParameter(live_core_param, "live_core_param");
        return new Individual(str, str2, j, i, from_sec_user_id, live_core_param, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Individual)) {
            return false;
        }
        Individual individual = (Individual) obj;
        return Intrinsics.areEqual(this.rtc_app_id, individual.rtc_app_id) && Intrinsics.areEqual(this.token, individual.token) && this.from_im_user_id == individual.from_im_user_id && this.status == individual.status && Intrinsics.areEqual(this.from_sec_user_id, individual.from_sec_user_id) && Intrinsics.areEqual(this.live_core_param, individual.live_core_param) && Intrinsics.areEqual(this.rtc_ext_info, individual.rtc_ext_info) && Intrinsics.areEqual(this.live_neptune_core_settings, individual.live_neptune_core_settings) && Intrinsics.areEqual(this.rtc_tag, individual.rtc_tag);
    }

    public int hashCode() {
        String str = this.rtc_app_id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.token;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        long j = this.from_im_user_id;
        int iHashCode3 = (((((((((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.status) * 31) + this.from_sec_user_id.hashCode()) * 31) + this.live_core_param.hashCode()) * 31;
        String str3 = this.rtc_ext_info;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.live_neptune_core_settings;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.rtc_tag;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Individual(rtc_app_id=");
        sb.append(this.rtc_app_id);
        sb.append(", token=");
        sb.append(this.token);
        sb.append(", from_im_user_id=");
        sb.append(this.from_im_user_id);
        sb.append(", status=");
        sb.append(this.status);
        sb.append(", from_sec_user_id=");
        sb.append(this.from_sec_user_id);
        sb.append(", live_core_param=");
        sb.append(this.live_core_param);
        sb.append(", rtc_ext_info=");
        sb.append(this.rtc_ext_info);
        sb.append(", live_neptune_core_settings=");
        sb.append(this.live_neptune_core_settings);
        sb.append(", rtc_tag=");
        sb.append(this.rtc_tag);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getFrom_im_user_id() {
        return this.from_im_user_id;
    }

    public final String getFrom_sec_user_id() {
        return this.from_sec_user_id;
    }

    public final String getLive_core_param() {
        return this.live_core_param;
    }

    public final String getLive_neptune_core_settings() {
        return this.live_neptune_core_settings;
    }

    public final String getRtc_app_id() {
        return this.rtc_app_id;
    }

    public final String getRtc_ext_info() {
        return this.rtc_ext_info;
    }

    public final String getRtc_tag() {
        return this.rtc_tag;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getToken() {
        return this.token;
    }

    public Individual() {
        this(null, "", 0L, 0, "", "", "", "", "");
    }

    public final void setFrom_im_user_id(long j) {
        this.from_im_user_id = j;
    }

    public final void setLive_neptune_core_settings(String str) {
        this.live_neptune_core_settings = str;
    }

    public final void setRtc_app_id(String str) {
        this.rtc_app_id = str;
    }

    public final void setRtc_ext_info(String str) {
        this.rtc_ext_info = str;
    }

    public final void setRtc_tag(String str) {
        this.rtc_tag = str;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public final void setToken(String str) {
        this.token = str;
    }

    public final void setFrom_sec_user_id(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.from_sec_user_id = str;
    }

    public final void setLive_core_param(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.live_core_param = str;
    }

    public Individual(String str, String str2, long j, int i, String from_sec_user_id, String live_core_param, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(from_sec_user_id, "from_sec_user_id");
        Intrinsics.checkNotNullParameter(live_core_param, "live_core_param");
        this.rtc_app_id = str;
        this.token = str2;
        this.from_im_user_id = j;
        this.status = i;
        this.from_sec_user_id = from_sec_user_id;
        this.live_core_param = live_core_param;
        this.rtc_ext_info = str3;
        this.live_neptune_core_settings = str4;
        this.rtc_tag = str5;
    }
}
