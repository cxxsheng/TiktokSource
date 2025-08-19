package com.bytedance.caijing.sdk.infra.base.impl.alog;

import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.agilelogger.ALogConfig;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes35.dex */
public final class ALogServiceImpl implements ALogService {
    public final LinkedBlockingDeque<Pair<String, String>> a = new LinkedBlockingDeque<>();
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(217));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS337S0000000_39.get$arr$(218));

    public final ALog.LogInstance LIZIZ() {
        return (ALog.LogInstance) this.c.getValue();
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.alog.ALogService
    public final void asyncFlush() {
        ALog.LogInstance logInstanceLIZIZ = LIZIZ();
        if (logInstanceLIZIZ != null) {
            logInstanceLIZIZ.LIZ.LIZ();
        } else {
            ALog.asyncFlush();
        }
    }

    public final boolean isLocalTest() {
        return ((Boolean) this.b.getValue()).booleanValue();
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.alog.ALogService
    public final boolean isReady() {
        if (LIZIZ() == null && !ALog.isInitSuccess()) {
            return false;
        }
        return true;
    }

    public final boolean LIZ() {
        boolean zIsReady = isReady();
        if (zIsReady && !this.a.isEmpty()) {
            Iterator<Pair<String, String>> it = this.a.iterator();
            while (it.hasNext()) {
                Pair<String, String> next = it.next();
                String first = next.getFirst();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fix_log: ");
                sb.append(next.getSecond());
                ALog.i(first, StringBuilderCache.release(sb));
            }
            this.a.clear();
        }
        return zIsReady;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.alog.ALogService
    public final String getLogDirPath() {
        ALog.LogInstance logInstanceLIZIZ = LIZIZ();
        if (logInstanceLIZIZ != null) {
            long j = 1000;
            String str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) logInstanceLIZIZ.LIZ((System.currentTimeMillis() / j) - 60, System.currentTimeMillis() / j));
            if (str != null) {
                int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, '/', 0, false, 6, (Object) null);
                if (iLastIndexOf$default != -1) {
                    String strSubstring = str.substring(0, iLastIndexOf$default);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    return strSubstring;
                }
                return "";
            }
        }
        ALogConfig aLogConfig = ALog.sConfig;
        if (aLogConfig == null) {
            return null;
        }
        return aLogConfig.getLogDirPath();
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.alog.ALogService
    public final void d(String str, String str2) {
        if (LIZIZ() != null) {
            ALog.LogInstance logInstanceLIZIZ = LIZIZ();
            if (logInstanceLIZIZ != null) {
                logInstanceLIZIZ.d(str, str2);
                return;
            }
            return;
        }
        if (LIZ()) {
            ALog.d(str, str2);
        } else {
            isLocalTest();
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.alog.ALogService
    public final void e(String str, String str2) {
        if (LIZIZ() != null) {
            ALog.LogInstance logInstanceLIZIZ = LIZIZ();
            if (logInstanceLIZIZ != null) {
                logInstanceLIZIZ.e(str, str2);
                return;
            }
            return;
        }
        if (LIZ()) {
            ALog.e(str, str2);
        } else {
            isLocalTest();
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.alog.ALogService
    public final void i(String str, String str2) {
        if (LIZIZ() != null) {
            ALog.LogInstance logInstanceLIZIZ = LIZIZ();
            if (logInstanceLIZIZ != null) {
                logInstanceLIZIZ.i(str, str2);
                return;
            }
            return;
        }
        if (LIZ()) {
            ALog.i(str, str2);
        } else {
            isLocalTest();
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.alog.ALogService
    public final void w(String str, String str2) {
        if (LIZIZ() != null) {
            ALog.LogInstance logInstanceLIZIZ = LIZIZ();
            if (logInstanceLIZIZ != null) {
                logInstanceLIZIZ.w(str, str2);
                return;
            }
            return;
        }
        if (LIZ()) {
            ALog.w(str, str2);
        } else {
            isLocalTest();
        }
    }
}
