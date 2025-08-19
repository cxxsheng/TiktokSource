package com.ss.android.ugc.aweme.im.tickle;

import X.C1171404bN;
import X.C1725560utb;
import X.C1727590uws;
import X.InterfaceC770902sy;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class IMTickleSettingPageController {
    public final InterfaceC770902sy LIZ;
    public CommonItemView LIZIZ;

    public IMTickleSettingPageController() {
        InterfaceC770902sy tickleService = IMProxy.get().getTickleService();
        Intrinsics.checkNotNullExpressionValue(tickleService, "getTickleService(...)");
        this.LIZ = tickleService;
    }

    public final void LIZ(FragmentActivity context, CommonItemView commonItemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZIZ = commonItemView;
        if (commonItemView != null) {
            ViewExtensionsKt.LJIIIIZZ(commonItemView);
        }
        CommonItemView commonItemView2 = this.LIZIZ;
        if (commonItemView2 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, commonItemView2, new ALambdaS932S0100000_48(this, 236));
        }
        this.LIZ.getClass();
        C1725560utb c1725560utb = C1727590uws.LIZIZ;
        c1725560utb.getClass();
        C1725560utb.LIZIZ.observe(context, new C1171404bN(new ALambdaS932S0100000_48(this, 237)));
        this.LIZ.getClass();
        c1725560utb.LIZ(true);
    }
}
