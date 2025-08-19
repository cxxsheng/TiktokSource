package com.bytedance.crash;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes21.dex */
public enum CrashType {
    LAUNCH("launch"),
    JAVA("java"),
    NATIVE("native"),
    ASAN("asan"),
    TSAN("tsan"),
    ANR("anr"),
    NATIVE_CUSTOMIZE("ensure_zip"),
    BLOCK("block"),
    ENSURE("ensure"),
    DART("dart"),
    GAME("game"),
    CUSTOM_JAVA("custom_java"),
    OOM("oom"),
    CJAVA("cjava"),
    COREDUMP("coredump"),
    EVENT("event"),
    ALL("all"),
    UNKNOWN("unknown");

    public final String mName;

    public String getName() {
        return this.mName;
    }

    @Override // java.lang.Enum
    public String toString() {
        return getName();
    }

    public static CrashType getType(String str) {
        try {
            return valueOf(str.toUpperCase());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.CrashType", "gty", "java/lang/Throwable", ProfileManager.VERSION);
            return UNKNOWN;
        }
    }

    CrashType(String str) {
        this.mName = str;
    }
}
