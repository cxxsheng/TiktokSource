package com.bytedance.ies.ugc.aweme.hangout.feed.c2.component;

import X.C0ME3;
import X.C0MEI;
import X.C1B8J;
import X.C20293114Lu;
import X.C8403039y;
import X.InterfaceC2187461AcX;
import Y.AObjectS182S0100000_46;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.hangout.feed.widget.CustomSwipeRefreshLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes42.dex */
public final class PageRefreshComponent extends C1B8J {
    public final Lazy b = CommonUtilsKt.LJJIIZ(new ALambdaS877S0100000_46(this, 37));
    public CustomSwipeRefreshLayout c;

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.czu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        CustomSwipeRefreshLayout customSwipeRefreshLayout = (CustomSwipeRefreshLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.c = customSwipeRefreshLayout;
        CustomSwipeRefreshLayout customSwipeRefreshLayout2 = null;
        if (customSwipeRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
            customSwipeRefreshLayout = null;
        }
        customSwipeRefreshLayout.setPageVM((C20293114Lu) this.b.getValue());
        final RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cyz);
        CustomSwipeRefreshLayout customSwipeRefreshLayout3 = this.c;
        if (customSwipeRefreshLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
            customSwipeRefreshLayout3 = null;
        }
        customSwipeRefreshLayout3.setOnChildScrollUpCallback(new InterfaceC2187461AcX() { // from class: X.1AcW
            @Override // X.InterfaceC2187461AcX
            public final boolean LIZ(View view2) {
                return recyclerView.canScrollVertically(-1);
            }
        });
        if (C8403039y.LIZIZ()) {
            CustomSwipeRefreshLayout customSwipeRefreshLayout4 = this.c;
            if (customSwipeRefreshLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
            } else {
                customSwipeRefreshLayout2 = customSwipeRefreshLayout4;
            }
            customSwipeRefreshLayout2.setDistanceToTriggerSync(DoubleBallSwipeRefreshLayout.U);
        } else {
            CustomSwipeRefreshLayout customSwipeRefreshLayout5 = this.c;
            if (customSwipeRefreshLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
            } else {
                customSwipeRefreshLayout2 = customSwipeRefreshLayout5;
            }
            customSwipeRefreshLayout2.setDistanceToTriggerSync(DoubleBallSwipeRefreshLayout.T);
        }
        C0ME3 c0me3LJIILIIL = LJIILIIL();
        c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C0MEI.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 14));
        C20293114Lu c20293114Lu = (C20293114Lu) this.b.getValue();
        Fragment owner = LJIILIIL().getFragment();
        AObjectS182S0100000_46 aObjectS182S0100000_46 = new AObjectS182S0100000_46(this, 0);
        c20293114Lu.getClass();
        Intrinsics.checkNotNullParameter(owner, "owner");
        c20293114Lu.f.observe(owner, aObjectS182S0100000_46);
    }
}
