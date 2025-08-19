package com.bytedance.locallife.aweme.groupon.guesslike.view.present.live;

import X.AbstractC997640bxX;
import X.C507270JoA;
import X.C977190bQY;
import X.C991430bnW;
import X.C992170boi;
import X.C996410bvY;
import X.C997250bwu;
import X.C997570bxQ;
import X.C997690bxc;
import X.InterfaceC997560bxP;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes17.dex */
public final class GuessLikeLiveCoverAreaPresenter extends AbstractC997640bxX {
    public FrameLayout e;
    public SmartImageView f;
    public DuxImageView g;
    public int h;
    public InterfaceC997560bxP i;
    public InterfaceC997560bxP j;

    @Override // X.AbstractC997640bxX, X.InterfaceC997660bxZ
    public final void onViewAttachedToWindow() {
        InterfaceC997560bxP interfaceC997560bxP = this.i;
        if (interfaceC997560bxP != null) {
            interfaceC997560bxP.startAnimation();
        }
        InterfaceC997560bxP interfaceC997560bxP2 = this.j;
        if (interfaceC997560bxP2 != null) {
            interfaceC997560bxP2.startAnimation();
        }
    }

    @Override // X.AbstractC997640bxX, X.InterfaceC997660bxZ
    public final void onViewDetachedFromWindow() {
        InterfaceC997560bxP interfaceC997560bxP = this.i;
        if (interfaceC997560bxP != null) {
            interfaceC997560bxP.stopAnimation();
        }
        InterfaceC997560bxP interfaceC997560bxP2 = this.j;
        if (interfaceC997560bxP2 != null) {
            interfaceC997560bxP2.stopAnimation();
        }
    }

    @Override // X.AbstractC997640bxX, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        InterfaceC997560bxP interfaceC997560bxP = this.i;
        if (interfaceC997560bxP != null) {
            interfaceC997560bxP.stopAnimation();
        }
        InterfaceC997560bxP interfaceC997560bxP2 = this.j;
        if (interfaceC997560bxP2 != null) {
            interfaceC997560bxP2.stopAnimation();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuessLikeLiveCoverAreaPresenter(C991430bnW context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x01a1  */
    @Override // X.AbstractC997640bxX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void T(X.C996410bvY r20) {
        /*
            Method dump skipped, instructions count: 431
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.guesslike.view.present.live.GuessLikeLiveCoverAreaPresenter.T(X.0bvY):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC997640bxX
    public final void initView(View view) {
        int cardHorizontalMargin;
        C997570bxQ c997570bxQLIZIZ;
        View view2;
        View view3;
        C992170boi c992170boi;
        BaseComponentView<? super C992170boi> baseComponentView;
        Intrinsics.checkNotNullParameter(view, "view");
        int iLIZ = this.a.LIZ();
        C996410bvY c996410bvY = this.b;
        if (c996410bvY != null && (c992170boi = c996410bvY.a) != null && (baseComponentView = c992170boi.LIZJ) != null) {
            cardHorizontalMargin = baseComponentView.getCardHorizontalMargin();
        } else {
            cardHorizontalMargin = 0;
        }
        this.h = iLIZ - cardHorizontalMargin;
        this.e = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e5__res_0x7f0a257a);
        this.f = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fcb);
        this.g = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h6h);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j_1_res_0x7f0a4616);
        if (C997250bwu.LIZIZ(this.d)) {
            float f = 8;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        this.i = (InterfaceC997560bxP) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.j = (InterfaceC997560bxP) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j_2_res_0x7f0a4617);
        InterfaceC997560bxP interfaceC997560bxP = this.i;
        if (interfaceC997560bxP != null && (view3 = interfaceC997560bxP.getView()) != null) {
            ViewExtensionsKt.LJIIIIZZ(view3);
        }
        InterfaceC997560bxP interfaceC997560bxP2 = this.j;
        if (interfaceC997560bxP2 != null && (view2 = interfaceC997560bxP2.getView()) != null) {
            ViewExtensionsKt.LJIIIIZZ(view2);
        }
        C977190bQY c977190bQY = this.a.u;
        if (c977190bQY != null && (c997570bxQLIZIZ = c977190bQY.LIZIZ()) != null && c997570bxQLIZIZ.LIZIZ.LIZJ() == 1) {
            InterfaceC997560bxP interfaceC997560bxP3 = this.j;
            if (interfaceC997560bxP3 != null) {
                interfaceC997560bxP3.setPreloadTextViewProvider(new ALambdaS907S0100000_23(this, 172));
            }
            InterfaceC997560bxP interfaceC997560bxP4 = this.i;
            if (interfaceC997560bxP4 != null) {
                interfaceC997560bxP4.setPreloadTextViewProvider(new ALambdaS907S0100000_23(this, 173));
            }
        }
        C997690bxc c997690bxc = (C997690bxc) new ViewModelProvider(this.a.a).get(C997690bxc.class);
        if (c997690bxc != null) {
            c997690bxc.g.observe(this.a.a.getLifeCycleOwner(), new C507270JoA(new ALambdaS907S0100000_23(this, 174)));
        }
    }
}
