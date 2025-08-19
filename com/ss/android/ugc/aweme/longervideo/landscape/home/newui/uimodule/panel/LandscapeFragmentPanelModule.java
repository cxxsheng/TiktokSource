package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel;

import X.C1865690yXc;
import X.C2297408sb;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.transition.ChangeBounds;
import androidx.transition.Transition;
import androidx.transition.TransitionListenerAdapter;
import androidx.transition.TransitionManager;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapeFragmentPanelModule extends QUIModule {
    public C2297408sb a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapeFragmentPanelModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        return 8;
    }

    public LandscapeFragmentPanelModule() {
        super(-1, null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        Fragment fragment = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        C2297408sb c2297408sb = new C2297408sb(fragment);
        this.a = c2297408sb;
        return c2297408sb;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        final ConstraintLayout constraintLayout;
        final C2297408sb c2297408sb;
        final ConstraintLayout constraintLayout2;
        if (i != 0) {
            if (i == 8 && (c2297408sb = this.a) != null && (constraintLayout2 = c2297408sb.u) != null) {
                c2297408sb.v.applyTo(constraintLayout2);
                ChangeBounds changeBounds = new ChangeBounds();
                changeBounds.setDuration(300L);
                changeBounds.addListener(new TransitionListenerAdapter() { // from class: X.08zj
                    @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
                    public final void onTransitionCancel(Transition transition) {
                        Intrinsics.checkNotNullParameter(transition, "transition");
                        super.onTransitionCancel(transition);
                        AhaUtil.Companion.getClass();
                        C1865690yXc.LIZJ(constraintLayout2, 8);
                        InterfaceC2302008tL interfaceC2302008tL = c2297408sb.x;
                        if (interfaceC2302008tL != null) {
                            interfaceC2302008tL.onHidden();
                        }
                    }

                    @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
                    public final void onTransitionEnd(Transition transition) {
                        Intrinsics.checkNotNullParameter(transition, "transition");
                        super.onTransitionEnd(transition);
                        AhaUtil.Companion.getClass();
                        C1865690yXc.LIZJ(constraintLayout2, 8);
                        InterfaceC2302008tL interfaceC2302008tL = c2297408sb.x;
                        if (interfaceC2302008tL != null) {
                            interfaceC2302008tL.onHidden();
                        }
                    }
                });
                TransitionManager.beginDelayedTransition(constraintLayout2, changeBounds);
                return true;
            }
            return true;
        }
        final C2297408sb c2297408sb2 = this.a;
        if (c2297408sb2 == null || (constraintLayout = c2297408sb2.u) == null) {
            return true;
        }
        AhaUtil.Companion.getClass();
        C1865690yXc.LIZJ(constraintLayout, 0);
        c2297408sb2.LLLFF().post(new Runnable() { // from class: X.08zi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ConstraintLayout constraintLayout3 = constraintLayout;
                ChangeBounds changeBounds2 = new ChangeBounds();
                changeBounds2.setDuration(300L);
                TransitionManager.beginDelayedTransition(constraintLayout3, changeBounds2);
                c2297408sb2.w.applyTo(constraintLayout);
            }
        });
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2310, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
