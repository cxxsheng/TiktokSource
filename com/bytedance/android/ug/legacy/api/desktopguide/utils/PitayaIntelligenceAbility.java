package com.bytedance.android.ug.legacy.api.desktopguide.utils;

import X.C01AL;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.api.desktopguide.SceneStrategyData;
import com.bytedance.android.ug.legacy.desktopguide.requestmethod.DesktopAppServiceImpl;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS601S0200000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes19.dex */
public final class PitayaIntelligenceAbility {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(71));

    public static boolean LIZIZ(DesktopRequestData desktopRequestData, String str, Function3 function3) {
        Intrinsics.checkNotNullParameter(desktopRequestData, "desktopRequestData");
        if (!(!C01AL.LIZ)) {
            ALog.i("PitayaIntelligenceAbility", "frameworkIsActive is false");
            if (function3 != null) {
                function3.invoke(Boolean.FALSE, desktopRequestData, null);
            }
            return false;
        }
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("desktop_");
        sb.append(desktopRequestData.LIZ);
        sb.append('_');
        sb.append(desktopRequestData.getEnterFrom());
        sb.append("_libra_result");
        boolean z = ((Keva) value).getBoolean(StringBuilderCache.release(sb), false);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("cacheLibraResult: ");
        sb2.append(z);
        ALog.i("PitayaIntelligenceAbility", StringBuilderCache.release(sb2));
        LIZJ(desktopRequestData, "request_check_frequency_control", str, new ALambdaS601S0200000_25(desktopRequestData, (DesktopRequestData) function3, (Function3<? super Boolean, ? super DesktopRequestData, ? super SceneStrategyData, Unit>) 3));
        return z;
    }

    public static void LIZJ(DesktopRequestData desktopRequestData, String actionName, String str, Function2 function2) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(desktopRequestData, "desktopRequestData");
        DesktopAppServiceImpl.LJIIZILJ().LJIIIIZZ(desktopRequestData, actionName, str, function2);
    }

    public static void LIZ(DesktopRequestData desktopRequestData, String str, boolean z, Long l, Function2 function2) {
        Intrinsics.checkNotNullParameter(desktopRequestData, "desktopRequestData");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new PitayaIntelligenceAbility$checkCanShowDesktopGuide$1(desktopRequestData, function2, str, z, l, null), 3, null);
    }
}
