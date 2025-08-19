package com.ss.android.ugc.aweme.im.service.utils;

import X.C0WXH;
import X.InterfaceC1750510vXq;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.im.core.utils.IIMModuleTag;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public final class IMLog2 {
    public static final IMLog2 INSTANCE = new IMLog2();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(143));
    public static final InterfaceC1750510vXq LIZIZ = PlatformAbility.LIZIZ.getLogger();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(715));

    public static boolean LJIIIZ() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }

    public final IMLog2Delegate getDelegate() {
        return (IMLog2Delegate) LIZ.getValue();
    }

    @JvmStatic
    public static final void LJI(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        INSTANCE.getClass();
        if (LJIIIZ()) {
            InterfaceC1750510vXq interfaceC1750510vXq = LIZIZ;
            String stackTraceString = Log.getStackTraceString(t2);
            Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
            interfaceC1750510vXq.log(6, "ImLog", stackTraceString);
        }
    }

    public static String LJIIIIZZ(String str) {
        StringBuilder sb = new StringBuilder("ImLog");
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            sb.append("_");
            sb.append(str);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @JvmStatic
    public static final void LIZJ(IIMModuleTag moduleTag, String msg) {
        Intrinsics.checkNotNullParameter(moduleTag, "moduleTag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        IMLog2 iMLog2 = INSTANCE;
        String tag = moduleTag.getTag();
        iMLog2.getClass();
        String strLJIIIIZZ = LJIIIIZZ(tag);
        TraceLog.LJI.getClass();
        String strLIZ = TraceLog.Companion.LIZ(msg);
        if (LJIIIZ()) {
            LIZIZ.log(6, strLJIIIIZZ, strLIZ);
        }
    }

    @JvmStatic
    public static final void LJFF(IMModuleTag moduleTag, Throwable t2) {
        Intrinsics.checkNotNullParameter(moduleTag, "moduleTag");
        Intrinsics.checkNotNullParameter(t2, "t");
        IMLog2 iMLog2 = INSTANCE;
        String tag = moduleTag.getTag();
        iMLog2.getClass();
        String strLJIIIIZZ = LJIIIIZZ(tag);
        if (LJIIIZ()) {
            InterfaceC1750510vXq interfaceC1750510vXq = LIZIZ;
            String stackTraceString = Log.getStackTraceString(t2);
            Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
            interfaceC1750510vXq.log(6, strLJIIIIZZ, stackTraceString);
        }
    }

    @JvmStatic
    public static final void LJIIL(IMModuleTag moduleTag, String msg) {
        Intrinsics.checkNotNullParameter(moduleTag, "moduleTag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        IMLog2 iMLog2 = INSTANCE;
        String tag = moduleTag.getTag();
        iMLog2.getClass();
        String strLJIIIIZZ = LJIIIIZZ(tag);
        TraceLog.LJI.getClass();
        String strLIZ = TraceLog.Companion.LIZ(msg);
        if (LJIIIZ()) {
            LIZIZ.log(5, strLJIIIIZZ, strLIZ);
        }
    }

    @JvmStatic
    public static final void LIZ(IIMModuleTag moduleTag, String msg, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(moduleTag, "moduleTag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        IMLog2 iMLog2 = INSTANCE;
        String tag = moduleTag.getTag();
        iMLog2.getClass();
        LJIIIIZZ(tag);
        TraceLog.Companion companion = TraceLog.LJI;
        if (map != null) {
            msg = LJII(moduleTag, msg, map);
        }
        companion.getClass();
        TraceLog.Companion.LIZ(msg);
    }

    @JvmStatic
    public static final void LIZLLL(IIMModuleTag moduleTag, String msg, Throwable t2) {
        Intrinsics.checkNotNullParameter(moduleTag, "moduleTag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(t2, "t");
        IMLog2 iMLog2 = INSTANCE;
        String tag = moduleTag.getTag();
        iMLog2.getClass();
        String strLJIIIIZZ = LJIIIIZZ(tag);
        if (LJIIIZ()) {
            InterfaceC1750510vXq interfaceC1750510vXq = LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(msg);
            sb.append(": ");
            sb.append(Log.getStackTraceString(t2));
            interfaceC1750510vXq.log(6, strLJIIIIZZ, StringBuilderCache.release(sb));
        }
    }

    @JvmStatic
    public static final void LJ(IIMModuleTag moduleTag, String msg, Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(moduleTag, "moduleTag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(params, "params");
        IMLog2 iMLog2 = INSTANCE;
        String tag = moduleTag.getTag();
        iMLog2.getClass();
        String strLJIIIIZZ = LJIIIIZZ(tag);
        TraceLog.Companion companion = TraceLog.LJI;
        String strLJII = LJII(moduleTag, msg, params);
        companion.getClass();
        String strLIZ = TraceLog.Companion.LIZ(strLJII);
        if (LJIIIZ()) {
            LIZIZ.log(6, strLJIIIIZZ, strLIZ);
        }
    }

    @JvmStatic
    public static final void LJIIJ(IIMModuleTag moduleTag, String msg, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(moduleTag, "moduleTag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        IMLog2 iMLog2 = INSTANCE;
        String tag = moduleTag.getTag();
        iMLog2.getClass();
        String strLJIIIIZZ = LJIIIIZZ(tag);
        TraceLog.Companion companion = TraceLog.LJI;
        if (map != null) {
            msg = LJII(moduleTag, msg, map);
        }
        companion.getClass();
        String strLIZ = TraceLog.Companion.LIZ(msg);
        if (LJIIIZ()) {
            LIZIZ.log(4, strLJIIIIZZ, strLIZ);
        }
    }

    public static String LJII(IIMModuleTag iIMModuleTag, String str, Map map) {
        boolean z;
        if (map != null && !map.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return str;
        }
        StringBuffer stringBuffer = new StringBuffer(str);
        try {
            if (!map.isEmpty()) {
                if (Intrinsics.areEqual(iIMModuleTag.getTag(), IMModuleTag.SESSION_LIST.getTag())) {
                    stringBuffer.append("=>");
                    stringBuffer.append(C0WXH.LIZJ(map));
                } else {
                    stringBuffer.append("=>");
                    stringBuffer.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map)));
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.se.ut.iml4", "forme", "org/json/JSONException", ProfileManager.VERSION);
            LIZJ(IMModuleTag.ERROR, "KotlinJavaInvokeExceptionRule");
        }
        String string = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
