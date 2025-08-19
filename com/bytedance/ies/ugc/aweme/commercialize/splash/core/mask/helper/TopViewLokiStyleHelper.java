package com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper;

import X.AbstractC21338218Vt;
import X.C08OV;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C18Y5;
import X.C19818112Zc;
import X.RunnableC1673540tXh;
import android.os.Handler;
import androidx.lifecycle.Observer;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.InnerService;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewLokiStyleHelper;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.settings.TopViewLynxTimeoutSettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.videoshop.utils.GlobalHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class TopViewLokiStyleHelper extends AbstractC21338218Vt {
    public C1673740tY1 LIZLLL;
    public C18Y5 LJ;
    public RunnableC1673540tXh LJFF;
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 19));
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 18));

    @Override // X.AbstractC21338218Vt
    public final String LIZJ() {
        return "TopViewLokiStyleHelper";
    }

    @Override // X.AbstractC21338218Vt
    public final int LIZLLL() {
        return 505;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0tXh] */
    @Override // X.AbstractC21338218Vt
    public final void LJFF() {
        final Aweme aweme;
        C1673830tYA<Integer> c1673830tYA;
        Integer value;
        C1673830tYA<Integer> c1673830tYA2;
        Integer value2;
        C18Y5 c18y5 = this.LJ;
        if (c18y5 != null) {
            aweme = c18y5.LIZIZ;
        } else {
            aweme = null;
        }
        C1673740tY1 c1673740tY1 = this.LIZLLL;
        if (c1673740tY1 != null && (c1673830tYA2 = c1673740tY1.n) != null && (value2 = c1673830tYA2.getValue()) != null && value2.intValue() == 1) {
            return;
        }
        C1673740tY1 c1673740tY12 = this.LIZLLL;
        if (c1673740tY12 != null && (c1673830tYA = c1673740tY12.n) != null && (value = c1673830tYA.getValue()) != null && value.intValue() == -1) {
            return;
        }
        this.LJFF = new Runnable() { // from class: X.0tXh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AwemeRawAd awemeRawAdLIZIZ;
                Integer value3;
                TopViewLokiStyleHelper topViewLokiStyleHelper = this.a;
                C1673740tY1 c1673740tY13 = topViewLokiStyleHelper.LIZLLL;
                if (c1673740tY13 != null && ((value3 = c1673740tY13.n.getValue()) == null || value3.intValue() != -1)) {
                    c1673740tY13.n.setValue(-1);
                    c1673740tY13.n.removeObserver((Observer) topViewLokiStyleHelper.LJI.getValue());
                    c1673740tY13.o.removeObserver((Observer) topViewLokiStyleHelper.LJII.getValue());
                }
                IAdLogService iAdLogServiceLJI = AdLogService.LJI();
                Aweme aweme2 = aweme;
                if (aweme2 != null) {
                    awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2);
                } else {
                    awemeRawAdLIZIZ = null;
                }
                C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ, "show_failed", null);
                c19818112ZcLJ.LIZJ(10000, "fail_reason");
                c19818112ZcLJ.LJIIIZ();
            }
        };
        Handler mainHandler = GlobalHandler.getMainHandler();
        RunnableC1673540tXh runnableC1673540tXh = this.LJFF;
        Intrinsics.checkNotNull(runnableC1673540tXh);
        mainHandler.postDelayed(runnableC1673540tXh, ((Number) TopViewLynxTimeoutSettings.LIZ.getValue()).longValue());
    }

    @Override // X.AbstractC21338218Vt
    public final void LJ(C18Y5 styleContext) {
        C1673830tYA<Object> c1673830tYA;
        C1673830tYA<Integer> c1673830tYA2;
        C1673830tYA<Integer> c1673830tYA3;
        Integer value;
        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
        C1673740tY1 c1673740tY1LIZ = C08OV.LIZ(styleContext.LJ, 6);
        this.LIZLLL = c1673740tY1LIZ;
        this.LJ = styleContext;
        if (c1673740tY1LIZ != null && (c1673830tYA3 = c1673740tY1LIZ.n) != null && (value = c1673830tYA3.getValue()) != null && value.intValue() == -1) {
            LIZIZ(styleContext, 21511);
            return;
        }
        C1673740tY1 c1673740tY1 = this.LIZLLL;
        if (c1673740tY1 != null && (c1673830tYA2 = c1673740tY1.n) != null) {
            c1673830tYA2.observe(styleContext.LJ, (Observer) this.LJI.getValue(), false);
        }
        C1673740tY1 c1673740tY12 = this.LIZLLL;
        if (c1673740tY12 == null || (c1673830tYA = c1673740tY12.o) == null) {
            return;
        }
        c1673830tYA.observe(styleContext.LJ, (Observer) this.LJII.getValue(), false);
    }

    public static void LJIIJ(Aweme aweme, boolean z) {
        C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", AwemeRawAdExtensions.LIZIZ(aweme), "topview_splash_lynx_show", null);
        c19818112ZcLJ.LIZLLL(Integer.valueOf(z ? 1 : 0), "result");
        c19818112ZcLJ.LIZLLL(Integer.valueOf(InnerService.LIZIZ.LIZ().LIZIZ ? 1 : 0), "is_cold_launch");
        c19818112ZcLJ.LJIIIZ();
    }

    @Override // X.AbstractC21338218Vt
    public final void LJII(C18Y5 styleContext, boolean z) {
        C1673830tYA<Object> c1673830tYA;
        C1673830tYA<Integer> c1673830tYA2;
        C1673830tYA<Integer> c1673830tYA3;
        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
        C1673740tY1 c1673740tY1 = this.LIZLLL;
        if (c1673740tY1 != null && (c1673830tYA3 = c1673740tY1.n) != null) {
            c1673830tYA3.removeObserver((Observer) this.LJI.getValue());
        }
        C1673740tY1 c1673740tY12 = this.LIZLLL;
        if (c1673740tY12 != null && (c1673830tYA2 = c1673740tY12.n) != null) {
            c1673830tYA2.setValue(0);
        }
        C1673740tY1 c1673740tY13 = this.LIZLLL;
        if (c1673740tY13 != null && (c1673830tYA = c1673740tY13.o) != null) {
            c1673830tYA.removeObserver((Observer) this.LJII.getValue());
        }
        if (this.LJFF != null) {
            Handler mainHandler = GlobalHandler.getMainHandler();
            RunnableC1673540tXh runnableC1673540tXh = this.LJFF;
            Intrinsics.checkNotNull(runnableC1673540tXh);
            QmiHandler.removeCallbacks2(mainHandler, runnableC1673540tXh);
            this.LJFF = null;
        }
    }
}
