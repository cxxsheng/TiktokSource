package com.ss.android.ugc.aweme.music.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MusicActivityResourceInfo {

    @SerializedName("configuration_id")
    public final String configurationId;

    @SerializedName("configuration_type")
    public final String configurationType;

    @SerializedName("icon")
    public final String icon;

    @SerializedName("link")
    public final String link;

    @SerializedName("skip_frequency_control")
    public final boolean skipFrequencyControl;

    public final MusicActivityResourceInfo copy(String str, String str2, String str3, String str4, boolean z) {
        return new MusicActivityResourceInfo(str, str2, str3, str4, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MusicActivityResourceInfo)) {
            return false;
        }
        MusicActivityResourceInfo musicActivityResourceInfo = (MusicActivityResourceInfo) obj;
        return Intrinsics.areEqual(this.icon, musicActivityResourceInfo.icon) && Intrinsics.areEqual(this.link, musicActivityResourceInfo.link) && Intrinsics.areEqual(this.configurationId, musicActivityResourceInfo.configurationId) && Intrinsics.areEqual(this.configurationType, musicActivityResourceInfo.configurationType) && this.skipFrequencyControl == musicActivityResourceInfo.skipFrequencyControl;
    }

    public int hashCode() {
        String str = this.icon;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.link;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.configurationId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.configurationType;
        return ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + (this.skipFrequencyControl ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicActivityResourceInfo(icon=");
        sb.append(this.icon);
        sb.append(", link=");
        sb.append(this.link);
        sb.append(", configurationId=");
        sb.append(this.configurationId);
        sb.append(", configurationType=");
        sb.append(this.configurationType);
        sb.append(", skipFrequencyControl=");
        sb.append(this.skipFrequencyControl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getConfigurationId() {
        return this.configurationId;
    }

    public final String getConfigurationType() {
        return this.configurationType;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getLink() {
        return this.link;
    }

    public final boolean getSkipFrequencyControl() {
        return this.skipFrequencyControl;
    }

    public MusicActivityResourceInfo(String str, String str2, String str3, String str4, boolean z) {
        this.icon = str;
        this.link = str2;
        this.configurationId = str3;
        this.configurationType = str4;
        this.skipFrequencyControl = z;
    }
}
