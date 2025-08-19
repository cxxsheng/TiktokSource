package com.ss.android.ugc.aweme.basic.experiment.setting;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class PreTipSettingData {

    @SerializedName("text")
    public final String text;

    @SerializedName("toast_type")
    public final String type;

    public final PreTipSettingData copy(String str, String str2) {
        return new PreTipSettingData(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PreTipSettingData)) {
            return false;
        }
        PreTipSettingData preTipSettingData = (PreTipSettingData) obj;
        return Intrinsics.areEqual(this.type, preTipSettingData.type) && Intrinsics.areEqual(this.text, preTipSettingData.text);
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreTipSettingData(type=");
        sb.append(this.type);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getText() {
        return this.text;
    }

    public final String getType() {
        return this.type;
    }

    public PreTipSettingData() {
        this("", "");
    }

    public PreTipSettingData(String str, String str2) {
        this.type = str;
        this.text = str2;
    }
}
