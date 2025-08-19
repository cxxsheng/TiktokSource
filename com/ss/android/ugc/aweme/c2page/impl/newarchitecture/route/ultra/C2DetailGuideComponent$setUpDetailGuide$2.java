package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.route.ultra;

import X.C21623119d4;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes6.dex */
public final /* synthetic */ class C2DetailGuideComponent$setUpDetailGuide$2 extends FunctionReferenceImpl implements Function0<Boolean> {
    public C2DetailGuideComponent$setUpDetailGuide$2(Object obj) {
        super(0, obj, C21623119d4.class, "checkShowGuide", "checkShowGuide()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        boolean z;
        C21623119d4 c21623119d4 = (C21623119d4) this.receiver;
        VerticalViewPager verticalViewPagerLJIL = c21623119d4.LJIILL().kV().LJIL();
        if (verticalViewPagerLJIL != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(verticalViewPagerLJIL, R.id.cw7) != null && !c21623119d4.b) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
