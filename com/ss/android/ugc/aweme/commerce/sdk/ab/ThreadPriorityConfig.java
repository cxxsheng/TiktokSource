package com.ss.android.ugc.aweme.commerce.sdk.ab;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ThreadPriorityConfig {

    @SerializedName("enable")
    public final Integer enable;

    @SerializedName("enable_event")
    public final Integer enableEvent;

    @SerializedName("enable_priority_level")
    public final Integer enablePriorityLevel;

    @SerializedName("whitelist_host_match")
    public final List<String> whitelistHost;

    @SerializedName("whitelist_path")
    public final List<String> whitelistPath;

    public final ThreadPriorityConfig copy(Integer num, Integer num2, Integer num3, List<String> list, List<String> list2) {
        return new ThreadPriorityConfig(num, num2, num3, list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ThreadPriorityConfig)) {
            return false;
        }
        ThreadPriorityConfig threadPriorityConfig = (ThreadPriorityConfig) obj;
        return Intrinsics.areEqual(this.enable, threadPriorityConfig.enable) && Intrinsics.areEqual(this.enablePriorityLevel, threadPriorityConfig.enablePriorityLevel) && Intrinsics.areEqual(this.enableEvent, threadPriorityConfig.enableEvent) && Intrinsics.areEqual(this.whitelistPath, threadPriorityConfig.whitelistPath) && Intrinsics.areEqual(this.whitelistHost, threadPriorityConfig.whitelistHost);
    }

    public int hashCode() {
        Integer num = this.enable;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.enablePriorityLevel;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.enableEvent;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        List<String> list = this.whitelistPath;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.whitelistHost;
        return iHashCode4 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ThreadPriorityConfig(enable=");
        sb.append(this.enable);
        sb.append(", enablePriorityLevel=");
        sb.append(this.enablePriorityLevel);
        sb.append(", enableEvent=");
        sb.append(this.enableEvent);
        sb.append(", whitelistPath=");
        sb.append(this.whitelistPath);
        sb.append(", whitelistHost=");
        sb.append(this.whitelistHost);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getEnable() {
        return this.enable;
    }

    public final Integer getEnableEvent() {
        return this.enableEvent;
    }

    public final Integer getEnablePriorityLevel() {
        return this.enablePriorityLevel;
    }

    public final List<String> getWhitelistHost() {
        return this.whitelistHost;
    }

    public final List<String> getWhitelistPath() {
        return this.whitelistPath;
    }

    public ThreadPriorityConfig() {
        this(null, null, null, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    public ThreadPriorityConfig(Integer num, Integer num2, Integer num3, List<String> list, List<String> list2) {
        this.enable = num;
        this.enablePriorityLevel = num2;
        this.enableEvent = num3;
        this.whitelistPath = list;
        this.whitelistHost = list2;
    }
}
