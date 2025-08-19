package com.ss.android.ugc.aweme.teen.host.utils;

import X.C1307760k1j;
import X.C405450FoK;
import X.InterfaceC539630KzG;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS999S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class TeenPluginManager {
    public static volatile String LIZ = "";
    public static final TransmitHandler LIZIZ;
    public static volatile int LIZJ;
    public static volatile long LIZLLL;
    public static volatile long LJ;
    public static volatile long LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Boolean] */
    static {
        int i;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TeenPluginManager_<clinit>_handler");
        LIZIZ = transmitHandler;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        ((Boolean) callScope.getCallResult().value).booleanValue();
        Hive.INSTANCE.getClass();
        if (Hive.LIZJ("com.ss.android.ugc.aweme.teen")) {
            i = 2;
        } else {
            i = 0;
        }
        LIZJ = i;
        LIZLLL = System.currentTimeMillis();
        LJ = System.currentTimeMillis();
        LJFF = System.currentTimeMillis();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZLLL(FragmentActivity activity) {
        InterfaceC539630KzG interfaceC539630KzG;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if ((activity instanceof InterfaceC539630KzG) && (interfaceC539630KzG = (InterfaceC539630KzG) activity) != null) {
            interfaceC539630KzG.e0();
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - LJFF;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_fallback_exit", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.host.utils.TeenHostMobHelper", "com.ss.android.ugc.aweme.teen.host.utils.TeenHostMobHelper", "mobExitFallback", "(J)V", "0");
    }

    public static void LIZIZ(Context context, final Function3 function3) {
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy lazy = TeenPluginUtils.LIZ;
        TeenPluginUtils.LIZJ(new TeenPluginUtils$installTeenPlugin$1(context, new Function3<Boolean, Integer, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.teen.host.utils.TeenPluginManager$installTeenPluginInInitTask$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Integer num, Boolean bool2) {
                boolean zBooleanValue = bool.booleanValue();
                int iIntValue = num.intValue();
                boolean zBooleanValue2 = bool2.booleanValue();
                Function3<Boolean, Integer, Boolean, Unit> function32 = function3;
                if (function32 != null) {
                    function32.invoke(Boolean.valueOf(zBooleanValue), Integer.valueOf(iIntValue), Boolean.valueOf(zBooleanValue2));
                }
                return Unit.INSTANCE;
            }
        }, 0L, true, true));
    }

    public static void LIZ(FragmentActivity context, Function1 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LIZ = "fallback_click_retry";
        LJ = System.currentTimeMillis();
        C1307760k1j.LIZJ();
        Lazy lazy = TeenPluginUtils.LIZ;
        TeenPluginUtils.LIZIZ(context, new ALambdaS999S0100000_12(callback, (Function1<? super Boolean, Unit>) 16), 0L, 28);
    }

    public static void LIZJ(Function2 callback, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkTeenPluginState not init ：pluginState = ");
        sb.append(LIZJ);
        C405450FoK.LIZ(4, "TeenPluginManager", StringBuilderCache.release(sb));
        Lazy lazy = TeenPluginUtils.LIZ;
        TeenPluginUtils.LIZJ(new ALambdaS485S0200000_12(callback, (Function2<? super Boolean, ? super Boolean, Unit>) activity, (FragmentActivity) 325));
    }
}
