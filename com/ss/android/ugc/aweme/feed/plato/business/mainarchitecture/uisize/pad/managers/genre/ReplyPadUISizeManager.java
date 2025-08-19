package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.pad.managers.genre;

import X.AbstractC814770Vqy;
import X.C805640VcF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.pad.managers.PadUISizeChangeFrom;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.utils.UiSizeChangeExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public final class ReplyPadUISizeManager extends AbstractC814770Vqy {
    public static final /* synthetic */ int LIZ = 0;

    public static final class Companion {
        @JvmStatic
        public static int LIZ() {
            Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = 13;
            C805640VcF.LIZ(new ALambdaS850S0100000_19(intRef, 443), null, null, null);
            return intRef.element;
        }
    }

    @Override // X.AbstractC814770Vqy
    public final void LJIIIZ(final View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        TimonTransmit.android_view_View_post(root, new Runnable() { // from class: X.0VqS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id.v2w, root);
                Float fValueOf = Float.valueOf(61.0f);
                UiSizeChangeExtKt.LJIIJJI(viewLJIIZILJ, fValueOf, null, 2);
                Float fValueOf2 = Float.valueOf(0.0f);
                UiSizeChangeExtKt.LJ(viewLJIIZILJ, fValueOf2, fValueOf2, fValueOf2, fValueOf2);
                UiSizeChangeExtKt.LJIIIIZZ(viewLJIIZILJ, fValueOf2, fValueOf2, fValueOf2, fValueOf2);
                View viewLJIIZILJ2 = UiSizeChangeExtKt.LJIIZILJ(R.id.v1q, root);
                UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ2, fValueOf, Float.valueOf(50.0f), 1.0f);
                UiSizeChangeExtKt.LJIILL(viewLJIIZILJ2);
                View viewLJIIZILJ3 = UiSizeChangeExtKt.LJIIZILJ(R.id.v2b, root);
                Float fValueOf3 = Float.valueOf(36.0f);
                UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ3, fValueOf3, fValueOf3, 1.0f);
                UiSizeChangeExtKt.LJIILL(viewLJIIZILJ3);
                View viewLJIIZILJ4 = UiSizeChangeExtKt.LJIIZILJ(R.id.v1x, root);
                UiSizeChangeExtKt.LJIIIIZZ(viewLJIIZILJ4, fValueOf2, fValueOf2, fValueOf2, Float.valueOf(7.0f));
                UiSizeChangeExtKt.LJ(viewLJIIZILJ4, fValueOf2, Float.valueOf(-3.0f), fValueOf2, fValueOf2);
            }
        });
    }

    @Override // X.AbstractC814770Vqy
    public final void LJIIJ(final View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        TimonTransmit.android_view_View_post(root, new Runnable() { // from class: X.0VqT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id.v2w, root);
                Float fValueOf = Float.valueOf(61.0f);
                UiSizeChangeExtKt.LJIIJJI(viewLJIIZILJ, fValueOf, null, 2);
                Float fValueOf2 = Float.valueOf(0.0f);
                UiSizeChangeExtKt.LJ(viewLJIIZILJ, fValueOf2, fValueOf2, fValueOf2, fValueOf2);
                UiSizeChangeExtKt.LJIIIIZZ(viewLJIIZILJ, fValueOf2, fValueOf2, fValueOf2, fValueOf2);
                View viewLJIIZILJ2 = UiSizeChangeExtKt.LJIIZILJ(R.id.v1q, root);
                UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ2, fValueOf, Float.valueOf(46.0f), 1.0f);
                UiSizeChangeExtKt.LJIILL(viewLJIIZILJ2);
                View viewLJIIZILJ3 = UiSizeChangeExtKt.LJIIZILJ(R.id.v2b, root);
                Float fValueOf3 = Float.valueOf(36.0f);
                UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ3, fValueOf3, fValueOf3, 1.0f);
                UiSizeChangeExtKt.LJIILL(viewLJIIZILJ3);
                View viewLJIIZILJ4 = UiSizeChangeExtKt.LJIIZILJ(R.id.v1x, root);
                UiSizeChangeExtKt.LJIIIIZZ(viewLJIIZILJ4, fValueOf2, fValueOf2, fValueOf2, Float.valueOf(5.0f));
                UiSizeChangeExtKt.LJ(viewLJIIZILJ4, fValueOf2, Float.valueOf(-2.0f), fValueOf2, fValueOf2);
            }
        });
    }

    @Override // X.AbstractC814770Vqy
    public final void LIZLLL(PadUISizeChangeFrom from, View root) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(root, "root");
        if (from == PadUISizeChangeFrom.VIEW_CREATED) {
            View viewLJIJ = UiSizeChangeExtKt.LJIJ(UiSizeChangeExtKt.LJIIZILJ(R.id.v2e, root));
            UiSizeChangeExtKt.LJIILL(viewLJIJ);
            UiSizeChangeExtKt.LIZ(viewLJIJ);
            View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id.v2w, root);
            if (viewLJIIZILJ != null) {
                ViewGroup.LayoutParams layoutParams = viewLJIIZILJ.getLayoutParams();
                if (layoutParams instanceof FrameLayout.LayoutParams) {
                    ((FrameLayout.LayoutParams) layoutParams).gravity = 1;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJIIZILJ, layoutParams);
                }
            }
        }
    }
}
