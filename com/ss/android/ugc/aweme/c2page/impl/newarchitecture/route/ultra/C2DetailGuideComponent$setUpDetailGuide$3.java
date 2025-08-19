package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.route.ultra;

import X.C0LOB;
import X.C21623119d4;
import X.C21623519d8;
import X.InterpolatorC836940Wld;
import android.view.View;
import android.view.animation.AlphaAnimation;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedC2InternalGuideModule;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes40.dex */
public final /* synthetic */ class C2DetailGuideComponent$setUpDetailGuide$3 extends FunctionReferenceImpl implements Function0<Unit> {
    public C2DetailGuideComponent$setUpDetailGuide$3(Object obj) {
        super(0, obj, C21623119d4.class, "onGuideShow", "onGuideShow()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C0LOB c0lob = (C0LOB) this.receiver;
        c0lob.getClass();
        C21623519d8 c21623519d8 = FeedC2InternalGuideModule.a;
        c21623519d8.getClass();
        FeedC2InternalGuideModule.b.LIZIZ(c21623519d8, C21623519d8.LIZ[0], Boolean.TRUE);
        VerticalViewPager verticalViewPagerLJIL = c0lob.LJIILL().kV().LJIL();
        if (verticalViewPagerLJIL != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(verticalViewPagerLJIL, R.id.cw__res_0x7f0a1736)) != null) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(100L);
            alphaAnimation.setInterpolator(new InterpolatorC836940Wld(0.65f, 0.0f, 0.35f, 1.0f));
            alphaAnimation.setStartOffset(200L);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.startAnimation(alphaAnimation);
        }
    }
}
