package com.ss.android.ugc.aweme.feedliveshare.lifecycle;

import X.C10KT;
import X.C1234090i6u;
import X.C19265110Ik;
import X.C19273110Lm;
import X.C19273310Lo;
import X.C19273410Lp;
import android.os.Handler;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams;
import com.ss.android.ugc.aweme.feedliveshare.api.viewmodel.IFeedShareViewModel;
import com.ss.android.ugc.aweme.feedliveshare.impl.FeedVoipShareServiceImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FeedShareActionManager implements IFeedShareViewModel {
    public static final C19273310Lo LIZLLL = new C19273310Lo();
    public static FeedShareActionManager LJ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.feedliveshare.lifecycle.FeedShareActionManager$mainHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "FeedShareActionManager$mainHandler$2_invoke");
            return transmitHandler;
        }
    });
    public final C1234090i6u LIZIZ = new C1234090i6u();
    public final C19273110Lm LIZJ = new C10KT() { // from class: X.10Lm
        @Override // X.C10KT
        public final void showLoading() {
        }

        @Override // X.C10KT
        public final void LIZ() {
            this.LIZ.LIZIZ.LIZ();
        }

        @Override // X.C10KT
        public final void LIZJ() {
            AnonymousClass1477.a.LJIILIIL(AFLambdaS336S0000000_38.get$arr$(310), false);
        }

        @Override // X.C10KT
        public final void LIZIZ(C10LS c10ls) {
            FeedVoipShareServiceImpl feedVoipShareServiceImpl = FeedVoipShareServiceImpl.LIZ;
            if (!FeedVoipShareServiceImpl.LJIJJLI() && !FeedVoipShareServiceImpl.LJIL()) {
                C10LD c10ld = FeedVoipShareServiceImpl.LIZLLL;
                if (c10ld != null) {
                    c10ld.LIZJ(c10ls);
                    return;
                }
                return;
            }
            AnonymousClass1477.a.LJIIL(c10ls);
        }
    };

    public final void LIZ(AwemeListPanelParams awemeListPanelParams) {
        LJ(new ALambdaS563S0200000_38(awemeListPanelParams, this, 48));
    }

    public final void LIZIZ(C19265110Ik c19265110Ik) {
        LJ(new ALambdaS563S0200000_38(c19265110Ik, this, 49));
    }

    public final void LIZJ(C19273410Lp c19273410Lp) {
        LJ(new ALambdaS563S0200000_38(c19273410Lp, this, 50));
    }

    public final void LIZLLL(AwemeListPanelParams awemeListPanelParams) {
        LJ(new ALambdaS563S0200000_38(awemeListPanelParams, this, 51));
    }

    public final void LJ(final Function0<Unit> f) {
        Intrinsics.checkNotNullParameter(f, "f");
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            f.invoke();
        } else {
            ((Handler) this.LIZ.getValue()).post(new Runnable(f) { // from class: X.10Ln
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(f, "function");
                    this.a = f;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            });
        }
    }
}
