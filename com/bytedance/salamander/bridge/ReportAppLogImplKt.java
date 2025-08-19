package com.bytedance.salamander.bridge;

import X.C03DO;
import X.C1508310pFC;
import X.C522860KVt;
import X.C534060KqH;
import X.C950350ajG;
import X.C950500ajV;
import Y.ARunnableS340S0100000_1;
import Y.ARunnableS358S0100000_22;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.salamander.bridge.common.IdlCallbackKt$createCallback$1;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.lynx.react.bridge.JavaOnlyMap;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS296S0300000_22;
import kotlin.jvm.internal.ALambdaS526S0200000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ReportAppLogImplKt {
    public static final void LIZ(Map<String, ? extends Object> params, Function1<? super Map<String, ? extends Object>, Unit> callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            C950350ajG c950350ajG = new C950350ajG(new C1508310pFC("rts:name", new JavaOnlyMap(), ""), null);
            IdlCallbackKt$createCallback$1 idlCallbackKt$createCallback$1 = new IdlCallbackKt$createCallback$1(callback);
            Map<String, Object> mapLIZ = C950500ajV.LIZ(C534060KqH.class, params);
            TransmitHandler transmitHandler = C03DO.LIZ;
            if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                ThreadMethodProxy.start(new TransmitThread(new ARunnableS358S0100000_22(new ALambdaS296S0300000_22((C522860KVt) c950350ajG, (C522860KVt) mapLIZ, (Map<String, ? extends Object>) idlCallbackKt$createCallback$1, (IDLXBridgeMethod.Callback) 46), 4)));
            } else {
                new C534060KqH().realHandle(c950350ajG, mapLIZ, idlCallbackKt$createCallback$1);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sal1.br.ReportAppLogImplKt", "reportAppLogImpl", "java/lang/Exception", ProfileManager.VERSION);
            Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("code", 0), TuplesKt.to("msg", e.getMessage()));
            if (mapMapOf != null) {
                TransmitHandler transmitHandler2 = C03DO.LIZ;
                ALambdaS526S0200000_1 aLambdaS526S0200000_1 = new ALambdaS526S0200000_1(callback, (Function1<? super Map<String, ? extends Object>, Unit>) mapMapOf, (Map<String, ? extends Object>) 14);
                if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                    aLambdaS526S0200000_1.invoke();
                } else {
                    C03DO.LIZ.post(new ARunnableS340S0100000_1(aLambdaS526S0200000_1, 0));
                }
            }
        }
    }
}
