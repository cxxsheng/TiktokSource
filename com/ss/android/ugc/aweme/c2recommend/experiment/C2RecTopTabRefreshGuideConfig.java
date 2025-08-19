package com.ss.android.ugc.aweme.c2recommend.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class C2RecTopTabRefreshGuideConfig {

    @SerializedName("enable")
    public final boolean enable;

    @SerializedName("guide_bubble_id")
    public final String guideBubbleId;

    @SerializedName("guide_text")
    public final String guideText;

    public final C2RecTopTabRefreshGuideConfig copy(boolean z, String str, String str2) {
        return new C2RecTopTabRefreshGuideConfig(z, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2RecTopTabRefreshGuideConfig)) {
            return false;
        }
        C2RecTopTabRefreshGuideConfig c2RecTopTabRefreshGuideConfig = (C2RecTopTabRefreshGuideConfig) obj;
        return this.enable == c2RecTopTabRefreshGuideConfig.enable && Intrinsics.areEqual(this.guideBubbleId, c2RecTopTabRefreshGuideConfig.guideBubbleId) && Intrinsics.areEqual(this.guideText, c2RecTopTabRefreshGuideConfig.guideText);
    }

    public int hashCode() {
        int i = (this.enable ? 1231 : 1237) * 31;
        String str = this.guideBubbleId;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.guideText;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("C2RecTopTabRefreshGuideConfig(enable=");
        sb.append(this.enable);
        sb.append(", guideBubbleId=");
        sb.append(this.guideBubbleId);
        sb.append(", guideText=");
        sb.append(this.guideText);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final String getGuideBubbleId() {
        return this.guideBubbleId;
    }

    public final String getGuideText() {
        return this.guideText;
    }

    public C2RecTopTabRefreshGuideConfig() {
        this(false, "hot_refresh_guide_bubble", "点击推荐「刷新」内容");
    }

    public C2RecTopTabRefreshGuideConfig(boolean z, String str, String str2) {
        this.enable = z;
        this.guideBubbleId = str;
        this.guideText = str2;
    }
}
