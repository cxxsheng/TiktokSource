package com.bytedance.ies.ugc.aweme.commercialize.splash.core.state;

import X.C1269750j2Q;
import X.C18NE;
import X.C18U5;
import X.C18UI;
import X.C18UR;
import X.C18UT;
import X.C18VE;
import X.C21288018Cl;
import android.os.Handler;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.TopViewInsertFrameOpt;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.TopViewInsertFrameOptV2;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.SplashStateMachine;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.ALambdaS41S0000100_44;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class SyncInsertState extends BaseInsertState {
    public final AtomicBoolean LJIIL;
    public final C18UR LJIILIIL;

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState
    public final String LJIILIIL() {
        return "SyncInsertState";
    }

    public final void LJIJJLI() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C18UT c18utLIZ = C18U5.LIZ(new ALambdaS875S0100000_44(this, 27));
        c18utLIZ.LIZJ = new ALambdaS41S0000100_44(jCurrentTimeMillis, 1);
        boolean zBooleanValue = ((Boolean) c18utLIZ.LIZ()).booleanValue();
        C18NE.LIZ(new C21288018Cl("bir", Integer.valueOf(zBooleanValue ? 1 : 0)));
        if (!zBooleanValue) {
            this.LJ.LIZ(7);
        }
        if (this.LIZLLL.LIZIZ) {
            C1269750j2Q.LIZ(zBooleanValue);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.18UR] */
    public SyncInsertState(C18VE provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LJIIL = new AtomicBoolean(false);
        this.LJIILIIL = new Runnable() { // from class: X.18UR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.LJIIL.compareAndSet(false, true)) {
                    this.a.LJIJJLI();
                    SplashAdLogger.INSERT.i("SyncInsertState", "Insert TopView at next frame");
                }
            }
        };
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState
    public final void LJIILL(C18UI bundle) {
        boolean z;
        long j;
        boolean z2;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if ((this.LIZLLL.LIZIZ && (TopViewInsertFrameOpt.LIZ().getBoolean("key_topview_insert_frame_enable_on_cold", TopViewInsertFrameOpt.LIZ.LIZIZ()) || TopViewInsertFrameOptV2.LIZ())) || (!this.LIZLLL.LIZIZ && (TopViewInsertFrameOpt.LIZ().getBoolean("key_topview_insert_frame_enable_on_non_cold", TopViewInsertFrameOpt.LIZ.LIZJ()) || TopViewInsertFrameOptV2.LIZIZ().getBoolean("key_topview_insert_frame_enable_on_non_cold_v2", TopViewInsertFrameOptV2.LIZ.LIZJ())))) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Handler mainThreadHandler = ThreadUtils.getMainThreadHandler();
            Runnable runnable = new Runnable() { // from class: X.18UQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (!this.a.LJIIL.get()) {
                        QmiHandler.removeCallbacks2(ThreadUtils.getMainThreadHandler(), this.a.LJIILIIL);
                        this.a.LJIJJLI();
                        SplashAdLogger.INSERT.i("SyncInsertState", "Insert TopView at the same frame for fallback of timeout");
                        return;
                    }
                    this.a.LJIIL.set(false);
                }
            };
            if (!TopViewInsertFrameOptV2.LIZ() && !TopViewInsertFrameOptV2.LIZIZ().getBoolean("key_topview_insert_frame_enable_on_non_cold_v2", TopViewInsertFrameOptV2.LIZ.LIZJ())) {
                j = TopViewInsertFrameOpt.LIZ().getLong("key_topview_insert_frame_timeout", TopViewInsertFrameOpt.LIZ.LJ());
            } else {
                j = TopViewInsertFrameOptV2.LIZIZ().getLong("key_topview_insert_frame_timeout_v2", TopViewInsertFrameOptV2.LIZ.LJ());
            }
            mainThreadHandler.postDelayed(runnable, j);
            if (!TopViewInsertFrameOptV2.LIZ() && !TopViewInsertFrameOptV2.LIZIZ().getBoolean("key_topview_insert_frame_enable_on_non_cold_v2", TopViewInsertFrameOptV2.LIZ.LIZJ())) {
                z2 = TopViewInsertFrameOpt.LIZ().getBoolean("key_topview_insert_frame_at_front", TopViewInsertFrameOpt.LIZ.LIZ());
            } else {
                z2 = TopViewInsertFrameOptV2.LIZIZ().getBoolean("key_topview_insert_frame_at_front_v2", TopViewInsertFrameOptV2.LIZ.LIZ());
            }
            if (z2) {
                AsyncStackHandler.postAtFrontOfQueue(mainThreadHandler, this.LJIILIIL);
                SplashAdLogger.INSERT.i("SyncInsertState", "Post insert action at front of queue");
            } else {
                mainThreadHandler.post(this.LJIILIIL);
                SplashAdLogger.INSERT.i("SyncInsertState", "Post insert action at end of queue");
            }
            SplashAdLogger.INSERT.i("SyncInsertState", "Enable TopView insert frame opt");
            return;
        }
        LJIJJLI();
        SplashAdLogger.INSERT.i("SyncInsertState", "Insert TopView at the same frame");
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState
    public final void LJIILLIIL(SplashStateMachine.SplashState toStateName, long j) {
        Intrinsics.checkNotNullParameter(toStateName, "toStateName");
    }
}
