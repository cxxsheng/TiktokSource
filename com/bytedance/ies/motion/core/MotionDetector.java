package com.bytedance.ies.motion.core;

import X.C14T9;
import X.C14TA;
import X.C1HR0;
import X.C1HR4;
import X.C1HR5;
import X.C2361671HQc;
import X.C2361691HQe;
import X.C2361731HQi;
import X.C2361771HQm;
import X.C2361801HQp;
import X.C2361831HQs;
import X.C2361841HQt;
import X.C2361851HQu;
import X.C783120Uh1;
import X.C789730Urg;
import android.content.Context;
import android.hardware.SensorManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.bytedance.ies.motion.MotionConfig;
import com.bytedance.ies.motion.core.MotionDetector;
import com.bytedance.ies.motion.utils.UtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class MotionDetector implements C1HR5 {
    public C1HR0 LIZ;
    public final C2361841HQt LIZIZ;
    public C1HR4 LIZJ;
    public final RealSensor LIZLLL;
    public final C2361731HQi LJ;
    public C14T9 LJFF;
    public C14T9 LJI;
    public final C2361831HQs LJII;
    public final MotionConfig LJIIIIZZ;

    @Override // com.bytedance.ies.motion.IMotionDetector
    public final void stop() {
        Lifecycle lifecycle;
        C14T9 c14t9 = this.LJFF;
        if (c14t9 != null) {
            this.LJ.LIZIZ("remove auto life observer");
            LifecycleOwner lifecycleOwner = this.LJIIIIZZ.getLifecycleOwner();
            if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                UtilsKt.LIZIZ(lifecycle, c14t9);
            }
        }
        this.LJFF = null;
        LJFF("out");
    }

    @Override // X.C1HR5
    public final boolean LIZIZ() {
        C1HR4 c1hr4;
        if (!this.LJIIIIZZ.isAllowAtBackground()) {
            LifecycleOwner lifecycleOwner = ProcessLifecycleOwner.get();
            Intrinsics.checkNotNullExpressionValue(lifecycleOwner, "ProcessLifecycleOwner.get()");
            Lifecycle lifecycle = lifecycleOwner.getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "ProcessLifecycleOwner.get().lifecycle");
            if (!lifecycle.getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                return false;
            }
        }
        LifecycleOwner lifecycleOwner2 = this.LJIIIIZZ.getLifecycleOwner();
        if (lifecycleOwner2 != null) {
            Lifecycle lifecycle2 = lifecycleOwner2.getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle2, "it.lifecycle");
            if (!lifecycle2.getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                return false;
            }
        }
        C2361851HQu.LIZLLL.getClass();
        if (!C2361851HQu.LIZIZ.LIZ(this.LJIIIIZZ.getIdentity()) || (c1hr4 = this.LIZJ) == null || !c1hr4.LIZIZ()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.ies.motion.IMotionDetector
    public final void LIZJ(C1HR4 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZJ = listener;
    }

    @Override // com.bytedance.ies.motion.IMotionDetector
    public final void LIZLLL(C2361691HQe c2361691HQe) {
        c2361691HQe.LIZ(this.LJII);
        this.LIZ = c2361691HQe;
    }

    @Override // com.bytedance.ies.motion.IMotionDetector
    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LifecycleOwner lifecycleOwner = this.LJIIIIZZ.getLifecycleOwner();
        if (this.LJI == null && lifecycleOwner != null) {
            C14T9 c14t9 = new C14T9(lifecycleOwner, new C14TA() { // from class: X.1HQl
                @Override // X.C14TA
                public final void onCreate(LifecycleOwner owner) {
                    Intrinsics.checkNotNullParameter(owner, "owner");
                }

                @Override // X.C14TA
                public final void onStart(LifecycleOwner owner) {
                    Intrinsics.checkNotNullParameter(owner, "owner");
                }

                @Override // X.C14TA
                public final void onStop(LifecycleOwner owner) {
                    Intrinsics.checkNotNullParameter(owner, "owner");
                }

                @Override // X.C14TA
                public final void onDestroy(LifecycleOwner owner) {
                    Intrinsics.checkNotNullParameter(owner, "owner");
                    MotionDetector motionDetector = this.LIZ;
                    if (motionDetector.LIZLLL.LJII != 0) {
                        motionDetector.LJFF("page onDestroy");
                    }
                }
            });
            this.LJI = c14t9;
            Lifecycle lifecycle = lifecycleOwner.getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "lifecycleOwner.lifecycle");
            UtilsKt.LIZ(lifecycle, c14t9);
        }
        LJ(context, "out");
    }

    public MotionDetector(MotionConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LJIIIIZZ = config;
        this.LIZIZ = new C2361841HQt(this, config);
        this.LIZLLL = new RealSensor(config, new ALambdaS935S0100000_51(this, 136));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("id:");
        sb.append(config.getIdentity());
        sb.append(", ");
        this.LJ = new C2361731HQi(StringBuilderCache.release(sb));
        C2361671HQc eventCenter$motionkit_release = config.getEventCenter$motionkit_release();
        Runnable runnable = new Runnable() { // from class: X.1HQw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1HR0 c1hr0 = this.a.LIZ;
                if (c1hr0 != null) {
                    c1hr0.onClear();
                }
            }
        };
        eventCenter$motionkit_release.getClass();
        eventCenter$motionkit_release.LIZ.add(runnable);
        this.LJII = new C2361831HQs(config, new MotionDetector$iMotionSource$1(this));
    }

    public final void LJFF(String str) {
        C2361731HQi c2361731HQi = this.LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stop detector, ");
        sb.append(str);
        c2361731HQi.LIZIZ(StringBuilderCache.release(sb));
        RealSensor realSensor = this.LIZLLL;
        realSensor.LJII = 0;
        C2361771HQm c2361771HQm = realSensor.LIZJ;
        SensorManager sensorManager = realSensor.LIZIZ;
        c2361771HQm.getClass();
        C2361801HQp c2361801HQp = C2361801HQp.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SensorProxy stop ");
        sb2.append(c2361771HQm.LIZIZ.getName());
        sb2.append(", sensorCount=");
        sb2.append(c2361771HQm.LIZ);
        String strRelease = StringBuilderCache.release(sb2);
        c2361801HQp.getClass();
        C2361801HQp.LIZ(strRelease, 2);
        if (c2361771HQm.LIZ > 0 && sensorManager != null) {
            sensorManager.unregisterListener(c2361771HQm.LIZIZ);
        }
        c2361771HQm.LIZ = 0;
        c2361771HQm.LIZIZ.reset();
        realSensor.LIZIZ = null;
        C789730Urg c789730Urg = realSensor.LIZLLL;
        if (c789730Urg != null) {
            c789730Urg.LIZ.quitSafely();
        }
        realSensor.LIZLLL = null;
        List<C2361841HQt> list = C783120Uh1.LIZ;
        C2361841HQt detector = this.LIZIZ;
        Intrinsics.checkNotNullParameter(detector, "detector");
        C783120Uh1.LIZ.remove(detector);
    }

    @Override // com.bytedance.ies.motion.IMotionDetector
    public final void startWithLifeCycle(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.LJIIIIZZ.getLifecycleOwner() == null) {
            C2361731HQi c2361731HQi = this.LJ;
            c2361731HQi.getClass();
            C2361801HQp c2361801HQp = C2361801HQp.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c2361731HQi.LIZ);
            sb.append(' ');
            sb.append("start failed, lifecycle is null");
            String strRelease = StringBuilderCache.release(sb);
            c2361801HQp.getClass();
            C2361801HQp.LIZ(strRelease, 4);
            return;
        }
        if (this.LJFF != null) {
            this.LJ.LIZIZ("start failed, lifecycle already bind");
            return;
        }
        C14T9 c14t9 = new C14T9(this.LJIIIIZZ.getLifecycleOwner(), new C14TA() { // from class: X.1HQn
            @Override // X.C14TA
            public final void onCreate(LifecycleOwner owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
            }

            @Override // X.C14TA
            public final void onDestroy(LifecycleOwner owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
            }

            @Override // X.C14TA
            public final void onStart(LifecycleOwner owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                this.LIZ.LJ(context, "page onStart");
            }

            @Override // X.C14TA
            public final void onStop(LifecycleOwner owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                this.LIZ.LJFF("page onStop");
            }
        });
        this.LJFF = c14t9;
        Lifecycle lifecycle = this.LJIIIIZZ.getLifecycleOwner().getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "config.lifecycleOwner.lifecycle");
        UtilsKt.LIZ(lifecycle, c14t9);
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x01b5  */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(android.content.Context r26, java.lang.String r27) {
        /*
            Method dump skipped, instructions count: 548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.motion.core.MotionDetector.LJ(android.content.Context, java.lang.String):void");
    }
}
