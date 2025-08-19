package com.ss.android.ugc.aweme.setting.ab;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class EnterPriseTitleConfig {

    @SerializedName("nonfriend_active_status")
    public final TitleConfig activeConfig;

    @SerializedName("recent_consulted_count")
    public final TitleConfig recentConfig;

    public final EnterPriseTitleConfig copy(TitleConfig titleConfig, TitleConfig titleConfig2) {
        return new EnterPriseTitleConfig(titleConfig, titleConfig2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnterPriseTitleConfig)) {
            return false;
        }
        EnterPriseTitleConfig enterPriseTitleConfig = (EnterPriseTitleConfig) obj;
        return Intrinsics.areEqual(this.activeConfig, enterPriseTitleConfig.activeConfig) && Intrinsics.areEqual(this.recentConfig, enterPriseTitleConfig.recentConfig);
    }

    public int hashCode() {
        TitleConfig titleConfig = this.activeConfig;
        int iHashCode = (titleConfig == null ? 0 : titleConfig.hashCode()) * 31;
        TitleConfig titleConfig2 = this.recentConfig;
        return iHashCode + (titleConfig2 != null ? titleConfig2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterPriseTitleConfig(activeConfig=");
        sb.append(this.activeConfig);
        sb.append(", recentConfig=");
        sb.append(this.recentConfig);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final TitleConfig getActiveConfig() {
        return this.activeConfig;
    }

    public final TitleConfig getRecentConfig() {
        return this.recentConfig;
    }

    public EnterPriseTitleConfig() {
        this(new TitleConfig("对非朋友展示在线状态", "关闭后，非互关好友无法在私信页看到企业号的在线状态。此功能可体现当前企业号的活跃度，提升用户开口留资意愿"), new TitleConfig("展示近期咨询人数", "关闭后，用户无法在私信页看到过去 7 天咨询的新用户数，此功能可体现当前企业号的咨询热度，提升用户开口留资意愿"));
    }

    public EnterPriseTitleConfig(TitleConfig titleConfig, TitleConfig titleConfig2) {
        this.activeConfig = titleConfig;
        this.recentConfig = titleConfig2;
    }
}
