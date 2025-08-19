package com.ss.android.ugc.aweme.playlet.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class PlayletPushLandingParam implements Serializable {

    @SerializedName("area")
    public final String area;

    @SerializedName("btn_name")
    public final String btnName;

    @SerializedName("playlet_id")
    public final String playletId;

    @SerializedName("progress")
    public final long progress;

    @SerializedName("push_body")
    public final String pushBodyOrigin;

    @SerializedName("template_type")
    public final String templateType;

    public final PlayletPushLandingParam copy(String str, String str2, String str3, String str4, long j, String str5) {
        return new PlayletPushLandingParam(str, str2, str3, str4, j, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlayletPushLandingParam)) {
            return false;
        }
        PlayletPushLandingParam playletPushLandingParam = (PlayletPushLandingParam) obj;
        return Intrinsics.areEqual(this.playletId, playletPushLandingParam.playletId) && Intrinsics.areEqual(this.templateType, playletPushLandingParam.templateType) && Intrinsics.areEqual(this.btnName, playletPushLandingParam.btnName) && Intrinsics.areEqual(this.area, playletPushLandingParam.area) && this.progress == playletPushLandingParam.progress && Intrinsics.areEqual(this.pushBodyOrigin, playletPushLandingParam.pushBodyOrigin);
    }

    public int hashCode() {
        String str = this.playletId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.templateType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.btnName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.area;
        int iHashCode4 = str4 == null ? 0 : str4.hashCode();
        long j = this.progress;
        int i = (((iHashCode3 + iHashCode4) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str5 = this.pushBodyOrigin;
        return i + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayletPushLandingParam(playletId=");
        sb.append(this.playletId);
        sb.append(", templateType=");
        sb.append(this.templateType);
        sb.append(", btnName=");
        sb.append(this.btnName);
        sb.append(", area=");
        sb.append(this.area);
        sb.append(", progress=");
        sb.append(this.progress);
        sb.append(", pushBodyOrigin=");
        sb.append(this.pushBodyOrigin);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getArea() {
        return this.area;
    }

    public final String getBtnName() {
        return this.btnName;
    }

    public final String getPlayletId() {
        return this.playletId;
    }

    public final long getProgress() {
        return this.progress;
    }

    public final String getPushBodyOrigin() {
        return this.pushBodyOrigin;
    }

    public final String getTemplateType() {
        return this.templateType;
    }

    public PlayletPushLandingParam(String str, String str2, String str3, String str4, long j, String str5) {
        this.playletId = str;
        this.templateType = str2;
        this.btnName = str3;
        this.area = str4;
        this.progress = j;
        this.pushBodyOrigin = str5;
    }
}
