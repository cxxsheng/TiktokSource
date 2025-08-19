package com.bytedance.android.xferrari.network.utils;

import X.C1814570xDA;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XQExceptionMonitor {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Module {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Module[] $VALUES;
        public static final Module ILLEGAL_PARAM;
        public static final Module NETWORK;
        public static final Module QUERY_USER_INFO;
        public static final Module RING_PLAYER;
        public final String VALUE;

        public static EnumEntries<Module> getEntries() {
            return $ENTRIES;
        }

        public final String getVALUE() {
            return this.VALUE;
        }

        public static Module[] values() {
            return (Module[]) $VALUES.clone();
        }

        static {
            Module module = new Module("NETWORK", 0, "network");
            NETWORK = module;
            Module module2 = new Module("RING_PLAYER", 1, "ring_player");
            RING_PLAYER = module2;
            Module module3 = new Module("ILLEGAL_PARAM", 2, "illegal_param");
            ILLEGAL_PARAM = module3;
            Module module4 = new Module("QUERY_USER_INFO", 3, "query_user_info");
            QUERY_USER_INFO = module4;
            Module[] moduleArr = {module, module2, module3, module4};
            $VALUES = moduleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(moduleArr);
        }

        public static Module valueOf(String str) {
            return (Module) Enum.valueOf(Module.class, str);
        }

        public Module(String str, int i, String str2) {
            this.VALUE = str2;
        }
    }

    public static void LIZIZ(String msg, XQNetException xQNetException) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xrtc_");
        sb.append(Module.NETWORK.getVALUE());
        sb.append('_');
        sb.append(msg);
        ExceptionMonitor.ensureNotReachHere(xQNetException, StringBuilderCache.release(sb));
    }

    public static void LIZJ(String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xrtc_");
        sb.append(Module.RING_PLAYER.getVALUE());
        sb.append('_');
        sb.append(msg);
        String strRelease = StringBuilderCache.release(sb);
        if (th != null) {
            ExceptionMonitor.ensureNotReachHere(th, strRelease);
        } else {
            ExceptionMonitor.ensureNotReachHere(strRelease);
        }
    }

    public static void LIZ(String msg, Module moduleName, Throwable th) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xrtc_");
        sb.append(moduleName.getVALUE());
        sb.append('_');
        sb.append(msg);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ensureNotReachHere, ");
        sb2.append(strRelease);
        C1814570xDA.LIZJ("XQExceptionMonitor", StringBuilderCache.release(sb2));
        ExceptionMonitor.ensureNotReachHere(th, strRelease);
    }
}
