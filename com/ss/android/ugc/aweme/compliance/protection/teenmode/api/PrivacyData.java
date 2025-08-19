package com.ss.android.ugc.aweme.compliance.protection.teenmode.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class PrivacyData {

    @SerializedName("setting_type")
    public final int settingType;

    @SerializedName("setting_value")
    public final String settingValue;

    public final PrivacyData copy(String str, int i) {
        return new PrivacyData(str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PrivacyData)) {
            return false;
        }
        PrivacyData privacyData = (PrivacyData) obj;
        return Intrinsics.areEqual(this.settingValue, privacyData.settingValue) && this.settingType == privacyData.settingType;
    }

    public int hashCode() {
        String str = this.settingValue;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.settingType;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrivacyData(settingValue=");
        sb.append(this.settingValue);
        sb.append(", settingType=");
        sb.append(this.settingType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getSettingType() {
        return this.settingType;
    }

    public final String getSettingValue() {
        return this.settingValue;
    }

    public PrivacyData() {
        this(null, 0);
    }

    public PrivacyData(String str, int i) {
        this.settingValue = str;
        this.settingType = i;
    }
}
