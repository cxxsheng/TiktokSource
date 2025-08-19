package com.ss.android.ugc.aweme.commercialize.pythia;

import X.AnonymousClass1342;
import X.AnonymousClass1373;
import X.C137I;
import X.C13CA;
import X.C199997136y;
import X.C20038613Lx;
import X.C774430UJi;
import Y.AContinuationS100S0101000_40;
import android.os.Looper;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ml.ab.SmartPerfLevelConfig;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FeedAdPythiaImpl implements IFeedAdPythiaService {
    public static volatile FeedAdPythiaImpl LIZLLL;
    public final AtomicBoolean LIZ = new AtomicBoolean(false);
    public final Map<Integer, C20038613Lx> LIZIZ = new LinkedHashMap();
    public final C13CA LIZJ = new C137I() { // from class: X.13CA
        @Override // X.C137I
        public final void LIZIZ(C987680bhT profile) {
            Object objCreateFailure;
            Intrinsics.checkNotNullParameter(profile, "profile");
            try {
                this.a.LJ();
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.pyt.FeedAdPythiaImpl$profileUpdateObserver$1", "onProfileUpdated", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1869exceptionOrNullimpl(objCreateFailure);
        }
    };

    public static FeedAdPythiaImpl LIZJ() {
        if (LIZLLL == null) {
            synchronized (FeedAdPythiaImpl.class) {
                if (LIZLLL == null) {
                    LIZLLL = new FeedAdPythiaImpl();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.pythia.IFeedAdPythiaService
    public final void init() {
        if (this.LIZ.compareAndSet(false, true)) {
            AnonymousClass1373.LIZJ(this.LIZJ);
        }
    }

    public final void LJ() {
        Iterator it = ((LinkedHashMap) this.LIZIZ).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (((C20038613Lx) entry.getValue()).LJIIIIZZ.get() == TaskStatus.INIT.getStatus() || ((C20038613Lx) entry.getValue()).LJIIIIZZ.get() == TaskStatus.PENDING.getStatus()) {
                if (((C20038613Lx) entry.getValue()).LJI < System.currentTimeMillis() - ((C20038613Lx) entry.getValue()).LJFF) {
                    LJFF(((Number) entry.getKey()).intValue(), (C20038613Lx) entry.getValue());
                    it.remove();
                } else {
                    ((Number) entry.getKey()).intValue();
                    if (LIZLLL(((C20038613Lx) entry.getValue()).LIZIZ, ((C20038613Lx) entry.getValue()).LIZJ, ((C20038613Lx) entry.getValue()).LIZLLL, false, ((C20038613Lx) entry.getValue()).LJIIIZ)) {
                        ((C20038613Lx) entry.getValue()).LJIIIIZZ.set(TaskStatus.DONE.getStatus());
                        it.remove();
                    }
                }
            }
        }
    }

    public static void LIZIZ(FeedAdPythiaImpl feedAdPythiaImpl, final Function0 function0) {
        feedAdPythiaImpl.getClass();
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            Task.delay(0L).continueWith(new Continuation() { // from class: X.02gX
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    function0.invoke();
                    return Unit.INSTANCE;
                }
            }, Task.BACKGROUND_EXECUTOR);
        } else {
            Task.delay(0L).continueWith(new Continuation() { // from class: X.02gY
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    function0.invoke();
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public final void LJFF(int i, C20038613Lx c20038613Lx) {
        AtomicInteger atomicInteger = c20038613Lx.LJIIIIZZ;
        int status = TaskStatus.INIT.getStatus();
        TaskStatus taskStatus = TaskStatus.RUNNING;
        if (atomicInteger.compareAndSet(status, taskStatus.getStatus()) || c20038613Lx.LJIIIIZZ.compareAndSet(TaskStatus.PENDING.getStatus(), taskStatus.getStatus())) {
            if (LIZLLL(c20038613Lx.LIZIZ, c20038613Lx.LIZJ, c20038613Lx.LIZLLL, false, c20038613Lx.LJIIIZ)) {
                c20038613Lx.LJIIIIZZ.compareAndSet(taskStatus.getStatus(), TaskStatus.DONE.getStatus());
                return;
            }
            int i2 = C774430UJi.LIZ[c20038613Lx.LJII.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    return;
                }
                if (LIZLLL(c20038613Lx.LIZIZ, c20038613Lx.LIZJ, c20038613Lx.LIZLLL, true, c20038613Lx.LJIIIZ)) {
                    c20038613Lx.LJIIIIZZ.compareAndSet(taskStatus.getStatus(), TaskStatus.DONE.getStatus());
                    return;
                } else {
                    c20038613Lx.LJIIIIZZ.set(TaskStatus.FAILED.getStatus());
                    return;
                }
            }
            c20038613Lx.LJIIIIZZ.compareAndSet(taskStatus.getStatus(), TaskStatus.CANCEL.getStatus());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL(float r4, float r5, com.ss.android.ugc.aweme.commercialize.pythia.FeedAdPythiaPerfLevel r6, boolean r7, kotlin.jvm.functions.Function0 r8) {
        /*
            r3 = this;
            r2 = 1
            if (r7 == 0) goto Le
            kotlin.jvm.internal.ALambdaS871S0100000_40 r1 = new kotlin.jvm.internal.ALambdaS871S0100000_40
            r0 = 95
            r1.<init>(r8, r0)
            LIZIZ(r3, r1)
            return r2
        Le:
            int[] r1 = X.C774430UJi.LIZIZ
            int r0 = r6.ordinal()
            r1 = r1[r0]
            if (r1 == r2) goto L5a
            r0 = 2
            if (r1 == r0) goto L49
            X.0jHR r0 = X.AnonymousClass1373.LIZ()
            if (r0 == 0) goto L6d
            X.0bhT r0 = (X.C987680bhT) r0
            X.0cMX r0 = r0.LIZ
            if (r0 == 0) goto L6d
            float r1 = r0.LIZ()
        L2b:
            r0 = 0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L6d
            r0 = 1120403456(0x42c80000, float:100.0)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 > 0) goto L6d
            int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r0 <= 0) goto L6b
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 > 0) goto L6b
            kotlin.jvm.internal.ALambdaS871S0100000_40 r1 = new kotlin.jvm.internal.ALambdaS871S0100000_40
            r0 = 97
            r1.<init>(r8, r0)
            LIZIZ(r3, r1)
            return r2
        L49:
            X.0jHR r0 = X.AnonymousClass1373.LIZ()
            if (r0 == 0) goto L6d
            X.0bhT r0 = (X.C987680bhT) r0
            X.0cMX r0 = r0.LIZ
            if (r0 == 0) goto L6d
            float r1 = r0.LIZIZ()
            goto L2b
        L5a:
            X.0jHR r0 = X.AnonymousClass1373.LIZ()
            if (r0 == 0) goto L6d
            X.0bhT r0 = (X.C987680bhT) r0
            X.0cMX r0 = r0.LIZ
            if (r0 == 0) goto L6d
            float r1 = r0.LIZJ()
            goto L2b
        L6b:
            r0 = 0
            return r0
        L6d:
            kotlin.jvm.internal.ALambdaS871S0100000_40 r1 = new kotlin.jvm.internal.ALambdaS871S0100000_40
            r0 = 96
            r1.<init>(r8, r0)
            LIZIZ(r3, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.pythia.FeedAdPythiaImpl.LIZLLL(float, float, com.ss.android.ugc.aweme.commercialize.pythia.FeedAdPythiaPerfLevel, boolean, kotlin.jvm.functions.Function0):boolean");
    }

    @Override // com.ss.android.ugc.aweme.commercialize.pythia.IFeedAdPythiaService
    public final int LIZ(final float f, final float f2, final FeedAdPythiaPerfLevel level, final boolean z, final long j, FeedAdPythiaTimeoutStrategy timeoutStrategy, final Function0 action) {
        final String str = "source_homepage_hot_ad";
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(timeoutStrategy, "timeoutStrategy");
        Intrinsics.checkNotNullParameter(action, "action");
        init();
        final C20038613Lx c20038613Lx = new C20038613Lx(f, f2, level, z, System.currentTimeMillis(), j, timeoutStrategy, new AtomicInteger(TaskStatus.INIT.getStatus()), action);
        final int iHashCode = c20038613Lx.hashCode();
        LIZIZ(this, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.commercialize.pythia.FeedAdPythiaImpl$exec$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                Object objCreateFailure;
                SmartPerfLevelConfig smartPerfLevelConfigLIZ;
                FeedAdPythiaImpl feedAdPythiaImpl = this.this$0;
                int i = iHashCode;
                float f3 = f;
                float f4 = f2;
                FeedAdPythiaPerfLevel feedAdPythiaPerfLevel = level;
                Function0<Unit> function0 = action;
                C20038613Lx c20038613Lx2 = c20038613Lx;
                long j2 = j;
                boolean z2 = z;
                String str2 = str;
                try {
                    if (!feedAdPythiaImpl.LIZLLL(f3, f4, feedAdPythiaPerfLevel, false, function0) && c20038613Lx2.LJIIIIZZ.compareAndSet(TaskStatus.INIT.getStatus(), TaskStatus.PENDING.getStatus())) {
                        feedAdPythiaImpl.LIZIZ.put(Integer.valueOf(i), c20038613Lx2);
                        if (j2 > 0) {
                            Task.delay(j2).continueWith(new AContinuationS100S0101000_40(feedAdPythiaImpl, i, 0));
                        }
                        if (z2 && (smartPerfLevelConfigLIZ = AnonymousClass1342.LIZ()) != null && smartPerfLevelConfigLIZ.allowUpdateSource(str2)) {
                            C199997136y.LJ(str2);
                        }
                    }
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.pyt.FeedAdPythiaImpl$exec$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                C20038613Lx c20038613Lx3 = c20038613Lx;
                FeedAdPythiaImpl feedAdPythiaImpl2 = this.this$0;
                int i2 = iHashCode;
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                    c20038613Lx3.LJIIIIZZ.set(TaskStatus.FAILED.getStatus());
                    feedAdPythiaImpl2.LIZIZ.remove(Integer.valueOf(i2));
                }
                return Unit.INSTANCE;
            }
        });
        return iHashCode;
    }
}
