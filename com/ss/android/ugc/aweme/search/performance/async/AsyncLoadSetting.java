package com.ss.android.ugc.aweme.search.performance.async;

import X.C891480YrP;
import X.C892560Yt9;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.android.cachalot.core.async.Mode;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class AsyncLoadSetting {

    @SerializedName("compat_prefetch_in_main_thread")
    public final boolean compatPrefetchInMainThread;

    @SerializedName("async_create_whitelist")
    public final Set<Integer> createWhitelist;

    @SerializedName("double_column_config")
    public final C891480YrP doubleColumnConfig;

    @SerializedName("async_bind")
    public final boolean enableAsyncBind;

    @SerializedName("async_create_deprecated")
    public final boolean enableAsyncCreate;

    @SerializedName("lynx_pending_js_in_async_thread")
    public final boolean lynxPendingJSInAsyncThread;

    @SerializedName("open_prefetch")
    public final boolean openPrefetch;

    @SerializedName("single_column_config")
    public final C891480YrP singleColumnConfig;

    @SerializedName("async_time_out")
    public final long timeOut;

    @SerializedName("view_holder_create_mode")
    public final String viewHolderCreateModeStr;

    @Deprecated(message = "async create废弃")
    public static /* synthetic */ void getCreateWhitelist$annotations() {
    }

    @Deprecated(message = "async create废弃")
    public static /* synthetic */ void getEnableAsyncCreate$annotations() {
    }

    @Deprecated(message = "已废弃，单双列配置使用single_column_config和double_column_config")
    public static /* synthetic */ void getTimeOut$annotations() {
    }

    public final AsyncLoadSetting copy(boolean z, boolean z2, boolean z3, boolean z4, String viewHolderCreateModeStr, Set<Integer> set, long j, boolean z5, C891480YrP singleColumnConfig, C891480YrP doubleColumnConfig) {
        Intrinsics.checkNotNullParameter(viewHolderCreateModeStr, "viewHolderCreateModeStr");
        Intrinsics.checkNotNullParameter(singleColumnConfig, "singleColumnConfig");
        Intrinsics.checkNotNullParameter(doubleColumnConfig, "doubleColumnConfig");
        return new AsyncLoadSetting(z, z2, z3, z4, viewHolderCreateModeStr, set, j, z5, singleColumnConfig, doubleColumnConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AsyncLoadSetting)) {
            return false;
        }
        AsyncLoadSetting asyncLoadSetting = (AsyncLoadSetting) obj;
        return this.enableAsyncCreate == asyncLoadSetting.enableAsyncCreate && this.enableAsyncBind == asyncLoadSetting.enableAsyncBind && this.openPrefetch == asyncLoadSetting.openPrefetch && this.compatPrefetchInMainThread == asyncLoadSetting.compatPrefetchInMainThread && Intrinsics.areEqual(this.viewHolderCreateModeStr, asyncLoadSetting.viewHolderCreateModeStr) && Intrinsics.areEqual(this.createWhitelist, asyncLoadSetting.createWhitelist) && this.timeOut == asyncLoadSetting.timeOut && this.lynxPendingJSInAsyncThread == asyncLoadSetting.lynxPendingJSInAsyncThread && Intrinsics.areEqual(this.singleColumnConfig, asyncLoadSetting.singleColumnConfig) && Intrinsics.areEqual(this.doubleColumnConfig, asyncLoadSetting.doubleColumnConfig);
    }

    public int hashCode() {
        int iHashCode = (((((((((this.enableAsyncCreate ? 1231 : 1237) * 31) + (this.enableAsyncBind ? 1231 : 1237)) * 31) + (this.openPrefetch ? 1231 : 1237)) * 31) + (this.compatPrefetchInMainThread ? 1231 : 1237)) * 31) + this.viewHolderCreateModeStr.hashCode()) * 31;
        Set<Integer> set = this.createWhitelist;
        int iHashCode2 = set == null ? 0 : set.hashCode();
        long j = this.timeOut;
        return ((((((((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (this.lynxPendingJSInAsyncThread ? 1231 : 1237)) * 31) + this.singleColumnConfig.hashCode()) * 31) + this.doubleColumnConfig.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AsyncLoadSetting(enableAsyncCreate=");
        sb.append(this.enableAsyncCreate);
        sb.append(", enableAsyncBind=");
        sb.append(this.enableAsyncBind);
        sb.append(", openPrefetch=");
        sb.append(this.openPrefetch);
        sb.append(", compatPrefetchInMainThread=");
        sb.append(this.compatPrefetchInMainThread);
        sb.append(", viewHolderCreateModeStr=");
        sb.append(this.viewHolderCreateModeStr);
        sb.append(", createWhitelist=");
        sb.append(this.createWhitelist);
        sb.append(", timeOut=");
        sb.append(this.timeOut);
        sb.append(", lynxPendingJSInAsyncThread=");
        sb.append(this.lynxPendingJSInAsyncThread);
        sb.append(", singleColumnConfig=");
        sb.append(this.singleColumnConfig);
        sb.append(", doubleColumnConfig=");
        sb.append(this.doubleColumnConfig);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getCompatPrefetchInMainThread() {
        return this.compatPrefetchInMainThread;
    }

    public final Set<Integer> getCreateWhitelist() {
        return this.createWhitelist;
    }

    public final C891480YrP getDoubleColumnConfig() {
        return this.doubleColumnConfig;
    }

    public final boolean getEnableAsyncBind() {
        return this.enableAsyncBind;
    }

    public final boolean getEnableAsyncCreate() {
        return this.enableAsyncCreate;
    }

    public final boolean getLynxPendingJSInAsyncThread() {
        return this.lynxPendingJSInAsyncThread;
    }

    public final boolean getOpenPrefetch() {
        return this.openPrefetch;
    }

    public final C891480YrP getSingleColumnConfig() {
        return this.singleColumnConfig;
    }

    public final long getTimeOut() {
        return this.timeOut;
    }

    public final String getViewHolderCreateModeStr() {
        return this.viewHolderCreateModeStr;
    }

    public final Mode getViewHolderCreateMode() {
        C892560Yt9 c892560Yt9 = Mode.Companion;
        String str = this.viewHolderCreateModeStr;
        c892560Yt9.getClass();
        return C892560Yt9.LIZ(str);
    }

    public AsyncLoadSetting() {
        this(false, true, true, true, "", null, 5L, false, new C891480YrP(true, MapsKt__MapsKt.mapOf(new Pair("140160", "main"), new Pair("997632", "main"), new Pair("2534528", "main"), new Pair("3265536", "main"), new Pair("5392000", "main"), new Pair("6462592", "main"), new Pair("6892416", "main"), new Pair("7082624", "main"), new Pair("7925760", "main"), new Pair("9308544", "main")), null, null, MapsKt__MapsKt.mapOf(new Pair("140160", "async"), new Pair("997632", "async"), new Pair("2534528", "async"), new Pair("3265536", "async"), new Pair("5392000", "async"), new Pair("6462592", "async"), new Pair("6892416", "async"), new Pair("7082624", "async"), new Pair("7925760", "async"), new Pair("9308544", "async")), 50L, 3, 3, 0L), new C891480YrP(true, MapsKt__MapsKt.mapOf(new Pair("140160", "main"), new Pair("997632", "main"), new Pair("2534528", "main"), new Pair("3265536", "main"), new Pair("5392000", "main"), new Pair("6462592", "main"), new Pair("6892416", "main"), new Pair("7082624", "main"), new Pair("7925760", "main"), new Pair("9308544", "main")), null, null, MapsKt__MapsKt.mapOf(new Pair("140160", "async"), new Pair("997632", "async"), new Pair("2534528", "async"), new Pair("3265536", "async"), new Pair("5392000", "async"), new Pair("6462592", "async"), new Pair("6892416", "async"), new Pair("7082624", "async"), new Pair("7925760", "async"), new Pair("9308544", "async")), 50L, 3, 3, 0L));
    }

    public AsyncLoadSetting(boolean z, boolean z2, boolean z3, boolean z4, String viewHolderCreateModeStr, Set<Integer> set, long j, boolean z5, C891480YrP singleColumnConfig, C891480YrP doubleColumnConfig) {
        Intrinsics.checkNotNullParameter(viewHolderCreateModeStr, "viewHolderCreateModeStr");
        Intrinsics.checkNotNullParameter(singleColumnConfig, "singleColumnConfig");
        Intrinsics.checkNotNullParameter(doubleColumnConfig, "doubleColumnConfig");
        this.enableAsyncCreate = z;
        this.enableAsyncBind = z2;
        this.openPrefetch = z3;
        this.compatPrefetchInMainThread = z4;
        this.viewHolderCreateModeStr = viewHolderCreateModeStr;
        this.createWhitelist = set;
        this.timeOut = j;
        this.lynxPendingJSInAsyncThread = z5;
        this.singleColumnConfig = singleColumnConfig;
        this.doubleColumnConfig = doubleColumnConfig;
    }
}
