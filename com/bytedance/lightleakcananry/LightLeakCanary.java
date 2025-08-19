package com.bytedance.lightleakcananry;

import X.C1263630isY;
import X.C1263660isb;
import X.C1263710isg;
import X.C1263740isj;
import X.C1263770ism;
import X.C1263830iss;
import X.ComponentCallbacksC1263790iso;
import X.InterfaceC1263650isa;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Debug;
import android.os.Handler;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.lightleakcananry.LightLeakCanary;
import com.bytedance.lightleakcananry.leakcanary.internal.InternalAppWatcher;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* loaded from: classes21.dex */
public final class LightLeakCanary {
    public static volatile boolean LIZ;
    public static final LightLeakCanary LJ = new LightLeakCanary();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(209));
    public static final ComponentCallbacksC1263790iso LIZJ = new ComponentCallbacks() { // from class: X.0iso
        @Override // android.content.ComponentCallbacks
        public final void onConfigurationChanged(Configuration configuration) {
        }

        @Override // android.content.ComponentCallbacks
        public final void onLowMemory() {
            boolean z = LightLeakCanary.LIZ;
        }
    };
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((LightLeakCanary$handler$2) new Function0<Handler>() { // from class: com.bytedance.lightleakcananry.LightLeakCanary$handler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "LightLeakCanary$handler$2_invoke");
            return transmitHandler;
        }
    });

    public static long LIZIZ() {
        String runtimeStat = Debug.getRuntimeStat("art.gc.blocking-gc-count");
        Intrinsics.checkExpressionValueIsNotNull(runtimeStat, "Debug.getRuntimeStat(\"art.gc.blocking-gc-count\")");
        return Long.parseLong(runtimeStat);
    }

    public static long LIZJ() {
        String runtimeStat = Debug.getRuntimeStat("art.gc.blocking-gc-time");
        Intrinsics.checkExpressionValueIsNotNull(runtimeStat, "Debug.getRuntimeStat(\"art.gc.blocking-gc-time\")");
        return Long.parseLong(runtimeStat);
    }

    public static float LJFF() {
        return (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) / Runtime.getRuntime().maxMemory();
    }

    public final synchronized int LIZ() {
        if (!LIZ) {
            return -1;
        }
        C1263710isg c1263710isg = C1263740isj.LIZ;
        return InternalAppWatcher.LIZLLL.LJ;
    }

    public final synchronized int LIZLLL() {
        if (!LIZ) {
            return -1;
        }
        C1263710isg c1263710isg = C1263740isj.LIZ;
        Iterator<Object> it = InternalAppWatcher.LIZLLL.LIZIZ().iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next() instanceof Activity) {
                i++;
            }
        }
        return i;
    }

    public final synchronized int LJ() {
        if (!LIZ) {
            return -1;
        }
        C1263710isg c1263710isg = C1263740isj.LIZ;
        Iterator<Object> it = InternalAppWatcher.LIZLLL.LIZIZ().iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next() instanceof Fragment) {
                i++;
            }
        }
        return i;
    }

    public static List LJI() {
        int size;
        if (!LIZ) {
            return null;
        }
        C1263710isg c1263710isg = C1263740isj.LIZ;
        C1263630isY c1263630isY = InternalAppWatcher.LIZLLL;
        synchronized (c1263630isY) {
            c1263630isY.LIZJ();
            InterfaceC1263650isa interfaceC1263650isa = C1263660isb.LIZ;
            if (interfaceC1263650isa != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("count size ");
                sb.append(c1263630isY.LIZIZ.size());
                sb.append(" count ");
                StringBuilderCache.release(sb);
                interfaceC1263650isa.d();
            }
            size = c1263630isY.LIZIZ.size();
        }
        if (size <= 0) {
            return null;
        }
        return c1263630isY.LIZIZ();
    }

    public static void LJII(Context context) {
        if (LIZ) {
            return;
        }
        C1263660isb.LIZ = new InterfaceC1263650isa() { // from class: X.0isd
            public static final Regex LIZ = new Regex("\n");

            @Override // X.InterfaceC1263650isa
            public final void d() {
            }

            @Override // X.InterfaceC1263650isa
            public final void d(String str) {
                if (str.length() >= 4000) {
                    Iterator<T> it = LIZ.split(str, 0).iterator();
                    while (it.hasNext()) {
                        it.next();
                    }
                }
            }
        };
        if (InternalAppWatcher.LIZIZ != null) {
            InterfaceC1263650isa interfaceC1263650isa = C1263660isb.LIZ;
            if (interfaceC1263650isa != null) {
                interfaceC1263650isa.d("LeakCanary has been installed");
            }
            C1263770ism.LJFF.getClass();
            C1263770ism c1263770ism = C1263770ism.LJ;
            if (c1263770ism != null) {
                c1263770ism.LIZ = true;
            }
            C1263830iss.LIZ = true;
        } else {
            if (context == null) {
                Intrinsics.throwNpe();
            }
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                InternalAppWatcher.LIZ((Application) applicationContext);
                InterfaceC1263650isa interfaceC1263650isa2 = C1263660isb.LIZ;
                if (interfaceC1263650isa2 != null) {
                    interfaceC1263650isa2.d("LeakCanary install success");
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type android.app.Application");
            }
        }
        LIZ = true;
        ((Application) context).registerComponentCallbacks(LIZJ);
    }
}
