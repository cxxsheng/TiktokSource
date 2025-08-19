package com.ss.android.ugc.aweme.search.voice.entrance;

import X.AbstractC1172890gWC;
import X.C1172970gWK;
import X.C1173360gWx;
import X.C1211300hW9;
import X.InterfaceC1172770gW0;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.voice.viewmodel.VosViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public final class ImageTextEntrance implements InterfaceC1172770gW0 {
    public final AbstractC1172890gWC LIZ;
    public final Lazy LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public final C1172970gWK LJ;

    public final VosViewModel LIZJ() {
        return this.LIZ.LJIIJJI();
    }

    @Override // X.InterfaceC1172770gW0
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public final C1173360gWx R() {
        return (C1173360gWx) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC1172770gW0
    public final void hide(boolean z) {
        R().D1(z);
    }

    public ImageTextEntrance(AbstractC1172890gWC uiModule) {
        Intrinsics.checkNotNullParameter(uiModule, "uiModule");
        this.LIZ = uiModule;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1066));
        this.LIZJ = 17;
        this.LIZLLL = 17;
        this.LJ = new C1172970gWK(this);
    }

    @Override // X.InterfaceC1172770gW0
    public final void LIZ(boolean z) {
        int i = this.LIZLLL;
        int i2 = this.LIZJ;
        if (i != i2) {
            this.LIZLLL = i2;
            int iRoundToInt = 0;
            if (i2 != 17) {
                if (i2 == 80) {
                    ViewGroup.LayoutParams layoutParams = R().getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                    layoutParams2.bottomToTop = -1;
                    layoutParams2.bottomToBottom = 0;
                    ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 50, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            } else {
                ViewGroup.LayoutParams layoutParams3 = R().getLayoutParams();
                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
                layoutParams4.bottomToTop = R.id.jpz;
                layoutParams4.bottomToBottom = -1;
                if (C1211300hW9.LIZJ()) {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin = iRoundToInt;
            }
            R().requestLayout();
        }
        R().E1(z);
    }

    @Override // X.InterfaceC1172770gW0
    public final boolean onTouch(View v, MotionEvent event) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        return this.LJ.onTouch(v, event);
    }
}
