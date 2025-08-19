package com.ss.android.ugc.aweme.c2recommend.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class C2RecReturnFeedBottomGuideConfig {

    @SerializedName("enable")
    public final boolean enable;

    @SerializedName("guide_bubble_id")
    public final String guideBubbleId;

    @SerializedName("guide_show_after_times")
    public final int guideShowAfterTime;

    @SerializedName("guide_text")
    public final String guideText;

    public final C2RecReturnFeedBottomGuideConfig copy(boolean z, int i, String str, String str2) {
        return new C2RecReturnFeedBottomGuideConfig(z, i, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2RecReturnFeedBottomGuideConfig)) {
            return false;
        }
        C2RecReturnFeedBottomGuideConfig c2RecReturnFeedBottomGuideConfig = (C2RecReturnFeedBottomGuideConfig) obj;
        return this.enable == c2RecReturnFeedBottomGuideConfig.enable && this.guideShowAfterTime == c2RecReturnFeedBottomGuideConfig.guideShowAfterTime && Intrinsics.areEqual(this.guideBubbleId, c2RecReturnFeedBottomGuideConfig.guideBubbleId) && Intrinsics.areEqual(this.guideText, c2RecReturnFeedBottomGuideConfig.guideText);
    }

    public int hashCode() {
        int i = (((this.enable ? 1231 : 1237) * 31) + this.guideShowAfterTime) * 31;
        String str = this.guideBubbleId;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.guideText;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("C2RecReturnFeedBottomGuideConfig(enable=");
        sb.append(this.enable);
        sb.append(", guideShowAfterTime=");
        sb.append(this.guideShowAfterTime);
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

    public final int getGuideShowAfterTime() {
        return this.guideShowAfterTime;
    }

    public final String getGuideText() {
        return this.guideText;
    }

    public C2RecReturnFeedBottomGuideConfig() {
        this(false, 3, "home_c2_return_feed_guide_bubble", "点击首页「返回单列」");
    }

    public C2RecReturnFeedBottomGuideConfig(boolean z, int i, String str, String str2) {
        this.enable = z;
        this.guideShowAfterTime = i;
        this.guideBubbleId = str;
        this.guideText = str2;
    }
}
