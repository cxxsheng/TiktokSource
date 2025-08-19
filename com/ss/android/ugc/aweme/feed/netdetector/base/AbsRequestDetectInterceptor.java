package com.ss.android.ugc.aweme.feed.netdetector.base;

import X.C0UDL;
import X.C1017530cTc;
import X.C780970UdY;
import X.C980360bVf;
import X.C980390bVi;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.ss.android.ugc.network.observer.NetworkState;
import com.ss.android.ugc.network.observer.NetworkStateDetector;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS960S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public abstract class AbsRequestDetectInterceptor implements C0UDL {
    public Long LIZJ;
    public C1017530cTc LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public long LIZ = -1;
    public long LIZIZ = -1;
    public final Function2<NetworkState, HashMap<String, HashMap<String, Object>>, Unit> LJI = new ALambdaS960S0100000_23(this, 18);
    public final Function1<HashMap<String, Object>, Unit> LJII = new ALambdaS903S0100000_19(this, 458);

    public abstract void LIZ(EventMapBuilder eventMapBuilder);

    public abstract void LIZIZ(NetworkState networkState, HashMap<String, HashMap<String, Object>> map);

    public void LIZLLL() {
        try {
            this.LIZIZ = System.currentTimeMillis();
            ConcurrentHashMap<Long, C980360bVf> concurrentHashMap = NetworkStateDetector.LIZ;
            this.LIZ = NetworkStateDetector.LIZ(C780970UdY.LIZ(), new C980390bVi(Feed0VVManagerUtils.LIZIZ(), Feed0VVManagerUtils.LIZJ()), this.LJI, this.LJII);
            Result.m1866constructorimpl(0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.net5.ba.abs22", "rest", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.C0UDL
    public final void destroy() {
        try {
            this.LJ = true;
            this.LJFF = true;
            ConcurrentHashMap<Long, C980360bVf> concurrentHashMap = NetworkStateDetector.LIZ;
            NetworkStateDetector.LIZIZ(this.LIZ);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.net5.ba.abs22", "des", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public void LIZJ() {
        Unit unit;
        try {
            C1017530cTc c1017530cTc = this.LIZLLL;
            if (c1017530cTc != null) {
                if (c1017530cTc.LIZ == NetworkState.NO_NETWORK) {
                    EventMapBuilder eventMapBuilder = new EventMapBuilder();
                    eventMapBuilder.appendParam("network_status_detail", c1017530cTc.LIZIZ);
                    Intrinsics.checkNotNull(eventMapBuilder);
                    LIZ(eventMapBuilder);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("network_observe_false_alert", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.netdetector.base.AbsRequestDetectInterceptor", "com.ss.android.ugc.aweme.feed.netdetector.base.AbsRequestDetectInterceptor", "requestFinish", "()V", "0");
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.net5.ba.abs22", "refin1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        destroy();
    }
}
