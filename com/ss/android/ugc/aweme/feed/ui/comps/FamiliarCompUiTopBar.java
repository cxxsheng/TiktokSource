package com.ss.android.ugc.aweme.feed.ui.comps;

import X.C0ZMO;
import X.C1025110cfq;
import X.C1025630cgg;
import X.C1690660tzJ;
import X.C20612315eQ;
import X.C20637215iR;
import X.C788130Up6;
import X.InterfaceC1025070cfm;
import X.InterfaceC1659530tB6;
import X.InterfaceC20637815iX;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.innerview.titlebar.FamiliarTitleBarType;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.ui.FeedFamiliarFragment;
import com.ss.android.ugc.aweme.main.BaseMainPageExperimentHelper;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.ALambdaS567S0200000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class FamiliarCompUiTopBar extends FamiliarAbsComp implements InterfaceC1025070cfm {
    public InterfaceC20637815iX o;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FamiliarCompUiTopBar";
    }

    @Override // X.InterfaceC1025070cfm
    public final InterfaceC20637815iX UH0() {
        return this.o;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.comps.FamiliarAbsComp, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        InterfaceC20637815iX interfaceC20637815iX = this.o;
        if (interfaceC20637815iX != null) {
            interfaceC20637815iX.onDestroyView();
        }
        this.o = null;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.comps.FamiliarAbsComp, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onResume() {
        super.onResume();
        InterfaceC20637815iX interfaceC20637815iX = this.o;
        if (interfaceC20637815iX != null) {
            interfaceC20637815iX.onResume();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FamiliarCompUiTopBar(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.comps.FamiliarAbsComp, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        InterfaceC20637815iX interfaceC20637815iX = this.o;
        if (interfaceC20637815iX != null) {
            interfaceC20637815iX.setUserVisibleHint(this.h);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.comps.FamiliarAbsComp, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        InterfaceC20637815iX interfaceC20637815iX = this.o;
        if (interfaceC20637815iX != null) {
            interfaceC20637815iX.setUserVisibleHint(this.h);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.comps.FamiliarAbsComp, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int i;
        View viewLJIIIZ;
        super.onViewCreated(view, bundle);
        if (view == null) {
            return;
        }
        LifecycleOwner lifecycleOwner = C1025110cfq.LIZIZ;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            C788130Up6.LIZ(InterfaceC1025070cfm.class, this, lifecycleOwner);
        }
        if (getFragment() instanceof FeedFamiliarFragment) {
            C20637215iR c20637215iR = C20637215iR.LIZ;
            FamiliarTitleBarType familiarTitleBarTypeLIZIZ = C20637215iR.LIZIZ();
            InterfaceC20637815iX interfaceC20637815iXLIZ = null;
            if (familiarTitleBarTypeLIZIZ != FamiliarTitleBarType.MULTI_TAB) {
                if (familiarTitleBarTypeLIZIZ == FamiliarTitleBarType.IM) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0o__res_0x7f0aadcb);
                    i = R.layout.__res_0x7f0d106a;
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0o__res_0x7f0aadca);
                    i = R.layout.__res_0x7f0d1069;
                }
                Context context = getContext();
                if (context != null) {
                    viewLJIIIZ = FamiliarTabService.INSTANCE.cachePreloadService().LJIIIZ(i, context);
                } else {
                    viewLJIIIZ = null;
                }
                ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                if (viewGroup != null) {
                    viewGroup.addView(viewLJIIIZ);
                    C0ZMO.LIZ(viewGroup);
                    viewGroup.setVisibility(0);
                }
            }
            if (!C1025630cgg.LIZ() && !BaseMainPageExperimentHelper.LIZ()) {
                Fragment fragment = getFragment();
                if (fragment != null) {
                    Context context2 = getContext();
                    Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    C20612315eQ c20612315eQ = new C20612315eQ(view, fragment, (FragmentActivity) context2);
                    C20637215iR.LIZIZ = new WeakReference<>(C20637215iR.LIZJ(c20612315eQ));
                    C20637215iR.LIZJ = new WeakReference<>(c20612315eQ);
                    interfaceC20637815iXLIZ = c20637215iR.LIZ();
                }
                this.o = interfaceC20637815iXLIZ;
                MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS567S0200000_42(view, this, 27));
            }
        }
    }
}
