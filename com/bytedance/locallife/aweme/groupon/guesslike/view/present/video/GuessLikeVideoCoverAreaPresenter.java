package com.bytedance.locallife.aweme.groupon.guesslike.view.present.video;

import X.AbstractC997640bxX;
import X.C977190bQY;
import X.C991430bnW;
import X.C997570bxQ;
import X.InterfaceC997560bxP;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GuessLikeVideoCoverAreaPresenter extends AbstractC997640bxX {
    public SmartImageView e;
    public int f;
    public InterfaceC997560bxP g;
    public InterfaceC997560bxP h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuessLikeVideoCoverAreaPresenter(C991430bnW context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.AbstractC997640bxX
    public final void initView(View view) {
        C997570bxQ c997570bxQLIZIZ;
        View view2;
        View view3;
        Intrinsics.checkNotNullParameter(view, "view");
        this.e = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r02);
        this.g = (InterfaceC997560bxP) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j_1_res_0x7f0a4616);
        this.h = (InterfaceC997560bxP) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j_2_res_0x7f0a4617);
        InterfaceC997560bxP interfaceC997560bxP = this.g;
        if (interfaceC997560bxP != null && (view3 = interfaceC997560bxP.getView()) != null) {
            ViewExtensionsKt.LJIIIIZZ(view3);
        }
        InterfaceC997560bxP interfaceC997560bxP2 = this.h;
        if (interfaceC997560bxP2 != null && (view2 = interfaceC997560bxP2.getView()) != null) {
            ViewExtensionsKt.LJIIIIZZ(view2);
        }
        C977190bQY c977190bQY = this.a.u;
        if (c977190bQY != null && (c997570bxQLIZIZ = c977190bQY.LIZIZ()) != null && c997570bxQLIZIZ.LIZIZ.LIZJ() == 1) {
            InterfaceC997560bxP interfaceC997560bxP3 = this.h;
            if (interfaceC997560bxP3 != null) {
                interfaceC997560bxP3.setPreloadTextViewProvider(new ALambdaS907S0100000_23(this, 175));
            }
            InterfaceC997560bxP interfaceC997560bxP4 = this.g;
            if (interfaceC997560bxP4 != null) {
                interfaceC997560bxP4.setPreloadTextViewProvider(new ALambdaS907S0100000_23(this, 176));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x01b2  */
    @Override // X.AbstractC997640bxX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void T(X.C996410bvY r20) {
        /*
            Method dump skipped, instructions count: 464
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.guesslike.view.present.video.GuessLikeVideoCoverAreaPresenter.T(X.0bvY):void");
    }
}
