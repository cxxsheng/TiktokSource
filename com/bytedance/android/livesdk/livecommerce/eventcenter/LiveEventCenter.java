package com.bytedance.android.livesdk.livecommerce.eventcenter;

import X.C0OTO;
import X.C0OTT;
import X.C0OTX;
import X.C11GX;
import X.C2214451Bey;
import X.C2214471Bf0;
import X.C2214481Bf1;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class LiveEventCenter implements C0OTT {
    public static final Lazy<C0OTT> LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS345S0000000_47.get$arr$(9));
    public final CopyOnWriteArrayList<C0OTX> LIZ = new CopyOnWriteArrayList<>();

    @Override // X.C0OTT
    public final synchronized void LIZ(C0OTO listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.LIZ.contains(listener)) {
            this.LIZ.add(listener);
        }
    }

    @Override // X.C0OTT
    public final void sendEvent(String eventName, Object obj) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (!C11GX.LIZ.contains(eventName)) {
            C2214481Bf1.LIZ.getClass();
            C2214471Bf0 c2214471Bf0LIZ = C2214481Bf1.LIZ("Live");
            C2214451Bey c2214451Bey = new C2214451Bey();
            c2214451Bey.LIZIZ = "LiveEventCenter";
            c2214451Bey.LIZJ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("eventName", eventName), TuplesKt.to("params", obj));
            c2214471Bf0LIZ.LJ(3, c2214451Bey.LIZ());
        }
        Iterator it = CollectionsKt___CollectionsKt.toMutableList((Collection) this.LIZ).iterator();
        while (it.hasNext()) {
            try {
                ((C0OTX) it.next()).onEvent(eventName, obj);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.eve.LiveEventCenter", "sene", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
        }
    }
}
