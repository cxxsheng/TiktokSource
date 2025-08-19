package com.ss.android.ugc.effectmanager.common.logger;

import X.InterfaceC2318041Fhf;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class EPLog implements InterfaceC2318041Fhf {
    public static final EPLog INSTANCE = new EPLog();
    public static ILogger sLogger = DefaultLogger.INSTANCE;
    public static boolean sEnableLog = true;
    public static boolean enabled = true;
    public static String sdkTag = "EffectPlatform";

    @Override // X.InterfaceC2318041Fhf
    public boolean getEnabled() {
        return enabled;
    }

    public final boolean getSEnableLog() {
        return sEnableLog;
    }

    public final void setEnableLog(boolean z) {
        sEnableLog = z;
    }

    public void setEnabled(boolean z) {
        enabled = z;
    }

    public final void setSEnableLog(boolean z) {
        sEnableLog = z;
    }

    public final void setLogger(ILogger logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        sLogger = logger;
    }

    private final String getSDKTag(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(str);
        sb.append("]:");
        return StringBuilderCache.release(sb);
    }

    public final void addSDKTagString(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(sdkTag);
        sb.append('-');
        sb.append((Object) str);
        sdkTag = StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC2318041Fhf
    public void d(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ILogger iLogger = sLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getSDKTag(tag));
        sb.append("  ");
        sb.append(msg);
        iLogger.d(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC2318041Fhf
    public void e(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ILogger iLogger = sLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getSDKTag(tag));
        sb.append("  ");
        sb.append(msg);
        iLogger.e(StringBuilderCache.release(sb), null);
    }

    @Override // X.InterfaceC2318041Fhf
    public void i(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ILogger iLogger = sLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getSDKTag(tag));
        sb.append("  ");
        sb.append(msg);
        iLogger.i(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC2318041Fhf
    public void w(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ILogger iLogger = sLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getSDKTag(tag));
        sb.append("  ");
        sb.append(msg);
        iLogger.w(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC2318041Fhf
    public void e(String tag, String msg, Throwable t2) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(t2, "t");
        ILogger iLogger = sLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getSDKTag(tag));
        sb.append("  ");
        sb.append(msg);
        iLogger.e(StringBuilderCache.release(sb), t2);
    }
}
