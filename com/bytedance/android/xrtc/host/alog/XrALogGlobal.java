package com.bytedance.android.xrtc.host.alog;

import X.InterfaceC1750510vXq;
import com.bytedance.android.xrsdk.api.host.alog.IXQAlogApi;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.agilelogger.ALog;
import com.ss.android.agilelogger.utils.StackTraceUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

/* loaded from: classes31.dex */
public final class XrALogGlobal implements IXQAlogApi {
    public static final XrALogGlobal LIZ = new XrALogGlobal();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(217));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(216));

    public static boolean LIZIZ() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }

    @Override // com.bytedance.android.xrsdk.api.host.alog.IXQAlogApi
    public final void LJII(String str, String str2) {
        if (((Boolean) LIZJ.getValue()).booleanValue()) {
            LJ(str, str2, true);
        }
    }

    public static Pair LIZ(String str, String str2, boolean z) {
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('_');
            sb.append(str2);
            return new Pair("XrRtcLogger", StringBuilderCache.release(sb));
        }
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        return new Pair(str, str2);
    }

    @Override // com.bytedance.android.xrsdk.api.host.alog.IXQAlogApi
    public final void LJ(String str, String str2, boolean z) {
        Pair pairLIZ = LIZ(str, str2, z);
        if (LIZIZ()) {
            PlatformAbility.LIZIZ.getLogger().log(4, (String) pairLIZ.getFirst(), (String) pairLIZ.getSecond());
        } else {
            ALog.i((String) pairLIZ.getFirst(), (String) pairLIZ.getSecond());
        }
    }

    @Override // com.bytedance.android.xrsdk.api.host.alog.IXQAlogApi
    public final void LJFF(String str, String str2, boolean z) {
        Pair pairLIZ = LIZ(str, str2, z);
        if (LIZIZ()) {
            PlatformAbility.LIZIZ.getLogger().log(3, (String) pairLIZ.getFirst(), (String) pairLIZ.getSecond());
        } else {
            ALog.d((String) pairLIZ.getFirst(), (String) pairLIZ.getSecond());
        }
    }

    @Override // com.bytedance.android.xrsdk.api.host.alog.IXQAlogApi
    public final void LJI(String str, String str2, boolean z) {
        Pair pairLIZ = LIZ(str, str2, z);
        if (LIZIZ()) {
            PlatformAbility.LIZIZ.getLogger().log(6, (String) pairLIZ.getFirst(), (String) pairLIZ.getSecond());
        } else {
            ALog.e((String) pairLIZ.getFirst(), (String) pairLIZ.getSecond());
        }
    }

    @Override // com.bytedance.android.xrsdk.api.host.alog.IXQAlogApi
    public final void LJIIIIZZ(String str, String str2, boolean z) {
        Pair pairLIZ = LIZ(str, str2, z);
        if (LIZIZ()) {
            InterfaceC1750510vXq logger = PlatformAbility.LIZIZ.getLogger();
            String str3 = (String) pairLIZ.getFirst();
            StringBuilder sb = StringBuilderCache.get();
            sb.append((String) pairLIZ.getSecond());
            sb.append(StackTraceUtils.getStackTraceString(null));
            logger.log(5, str3, StringBuilderCache.release(sb));
            return;
        }
        ALog.w((String) pairLIZ.getFirst(), (String) pairLIZ.getSecond(), null);
    }

    @Override // com.bytedance.android.xrsdk.api.host.alog.IXQAlogApi
    public final void LJIIIZ(String str, String str2, Throwable th, boolean z) {
        Pair pairLIZ = LIZ(str, str2, z);
        if (LIZIZ()) {
            InterfaceC1750510vXq logger = PlatformAbility.LIZIZ.getLogger();
            String str3 = (String) pairLIZ.getFirst();
            StringBuilder sb = StringBuilderCache.get();
            sb.append((String) pairLIZ.getSecond());
            sb.append(StackTraceUtils.getStackTraceString(th));
            logger.log(6, str3, StringBuilderCache.release(sb));
            return;
        }
        ALog.e((String) pairLIZ.getFirst(), (String) pairLIZ.getSecond(), th);
    }
}
