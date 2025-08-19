package com.ss.android.ugc.aweme.helper;

import X.RunnableC1185760gqx;
import android.animation.AnimatorSet;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.search.utils.SearchDensityTool;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchRefreshHintHelper {
    public static final int LJIIJ = (SearchDensityTool.LIZJ((int) ((26 * SearchDensityTool.LIZ.getResources().getDisplayMetrics().scaledDensity) + 0.5d)) + 12) / 2;
    public final FragmentActivity LIZ;
    public final DmtTextView LIZIZ;
    public Boolean LIZJ;
    public boolean LIZLLL;
    public final TransmitHandler LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final RunnableC1185760gqx LJIIIZ;

    public final void LIZIZ() {
        this.LIZLLL = false;
        QmiHandler.removeCallbacks2(this.LJ, this.LJIIIZ);
        ((AnimatorSet) this.LJII.getValue()).cancel();
        ((AnimatorSet) this.LJIIIIZZ.getValue()).cancel();
        this.LIZIZ.setVisibility(8);
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0gqx] */
    public SearchRefreshHintHelper(FragmentActivity activity, DmtTextView refreshHintTextView) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(refreshHintTextView, "refreshHintTextView");
        this.LIZ = activity;
        this.LIZIZ = refreshHintTextView;
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "SearchRefreshHintHelper_<init>_handler");
        this.LJ = transmitHandler;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.LJFF = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS857S0100000_26(this, 305));
        this.LJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS857S0100000_26(this, 303));
        LazyThreadSafetyMode lazyThreadSafetyMode2 = LazyThreadSafetyMode.NONE;
        this.LJII = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode2, (Function0) new ALambdaS857S0100000_26(this, 302));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode2, (Function0) new ALambdaS857S0100000_26(this, 304));
        this.LJIIIZ = new Runnable() { // from class: X.0gqx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((AnimatorSet) this.a.LJIIIIZZ.getValue()).start();
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(final com.ss.android.ugc.aweme.helper.SearchRefreshHintHelper r13, java.lang.Boolean r14) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.helper.SearchRefreshHintHelper.LIZ(com.ss.android.ugc.aweme.helper.SearchRefreshHintHelper, java.lang.Boolean):void");
    }
}
