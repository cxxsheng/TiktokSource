package com.ss.android.ugc.aweme.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class VideoCutPageSettingData implements Serializable {

    @SerializedName("non_template_id_list")
    public final String[] ids;

    @SerializedName("non_template_zlink")
    public final String notTemplateDownloadUrl;

    @SerializedName("template_zlink")
    public final String templateDownloadUrl;

    @SerializedName("default_topic_id")
    public final String topicId;

    @SerializedName("video_cut_version")
    public final String videoCutVersion;

    public final VideoCutPageSettingData copy(String[] strArr, String str, String str2, String str3, String str4) {
        return new VideoCutPageSettingData(strArr, str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoCutPageSettingData)) {
            return false;
        }
        VideoCutPageSettingData videoCutPageSettingData = (VideoCutPageSettingData) obj;
        return Intrinsics.areEqual(this.ids, videoCutPageSettingData.ids) && Intrinsics.areEqual(this.templateDownloadUrl, videoCutPageSettingData.templateDownloadUrl) && Intrinsics.areEqual(this.notTemplateDownloadUrl, videoCutPageSettingData.notTemplateDownloadUrl) && Intrinsics.areEqual(this.videoCutVersion, videoCutPageSettingData.videoCutVersion) && Intrinsics.areEqual(this.topicId, videoCutPageSettingData.topicId);
    }

    public int hashCode() {
        String[] strArr = this.ids;
        int iHashCode = (strArr == null ? 0 : Arrays.hashCode(strArr)) * 31;
        String str = this.templateDownloadUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.notTemplateDownloadUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.videoCutVersion;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.topicId;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoCutPageSettingData(ids=");
        sb.append(Arrays.toString(this.ids));
        sb.append(", templateDownloadUrl=");
        sb.append(this.templateDownloadUrl);
        sb.append(", notTemplateDownloadUrl=");
        sb.append(this.notTemplateDownloadUrl);
        sb.append(", videoCutVersion=");
        sb.append(this.videoCutVersion);
        sb.append(", topicId=");
        sb.append(this.topicId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String[] getIds() {
        return this.ids;
    }

    public final String getNotTemplateDownloadUrl() {
        return this.notTemplateDownloadUrl;
    }

    public final String getTemplateDownloadUrl() {
        return this.templateDownloadUrl;
    }

    public final String getTopicId() {
        return this.topicId;
    }

    public final String getVideoCutVersion() {
        return this.videoCutVersion;
    }

    public VideoCutPageSettingData(String[] strArr, String str, String str2, String str3, String str4) {
        this.ids = strArr;
        this.templateDownloadUrl = str;
        this.notTemplateDownloadUrl = str2;
        this.videoCutVersion = str3;
        this.topicId = str4;
    }
}
