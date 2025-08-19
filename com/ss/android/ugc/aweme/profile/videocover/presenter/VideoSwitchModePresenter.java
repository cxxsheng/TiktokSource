package com.ss.android.ugc.aweme.profile.videocover.presenter;

import X.C0Y56;
import X.C1683440tnf;
import X.InterfaceC1684060tof;
import X.InterfaceC1684230tow;
import X.InterfaceC1684290tp2;
import X.InterfaceC1685910tre;
import Y.ACListenerS59S0100000_22;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class VideoSwitchModePresenter extends OBasePlayerPresenter implements InterfaceC1685910tre {
    public View b;
    public View c;
    public View d;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 674));

    @Override // X.InterfaceC1685910tre
    public final void LLJILLL() {
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        this.a = null;
    }

    @Override // X.InterfaceC1685910tre
    public final void LLJJIJIL() {
        U(false);
        T(false, null);
        View view = this.b;
        if (view != null) {
            view.setSelected(false);
        }
    }

    @Override // X.InterfaceC1685910tre
    public final void LJJJJLI() {
        View view = this.d;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.c;
        if (view2 != null) {
            view2.setVisibility(8);
        }
    }

    @Override // X.InterfaceC1685910tre
    public final void LJL(C1683440tnf screenSize) {
        Intrinsics.checkNotNullParameter(screenSize, "screenSize");
    }

    @Override // X.InterfaceC1685910tre
    public final void LJJLIL(C1683440tnf screenSize) {
        Intrinsics.checkNotNullParameter(screenSize, "screenSize");
        U(true);
        T(true, screenSize);
        View view = this.b;
        if (view != null) {
            view.setSelected(true);
        }
    }

    @Override // X.InterfaceC1685910tre
    public final void LJJZ(C1683440tnf screenSize) {
        Intrinsics.checkNotNullParameter(screenSize, "screenSize");
        View view = this.c;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.d;
        if (view2 != null) {
            view2.setVisibility(8);
        }
    }

    public final void U(boolean z) {
        ConstraintLayout.LayoutParams layoutParams;
        View view = this.c;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.c;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (view2 != null) {
            layoutParams2 = view2.getLayoutParams();
        }
        if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams2) != null) {
            if (z) {
                layoutParams.startToStart = -1;
                layoutParams.endToEnd = 0;
                View view3 = this.c;
                if (view3 != null) {
                    view3.setRotation(90.0f);
                }
                View view4 = this.c;
                if (view4 != null) {
                    view4.setSelected(true);
                }
            } else {
                layoutParams.startToStart = 0;
                layoutParams.endToEnd = -1;
                View view5 = this.c;
                if (view5 != null) {
                    view5.setRotation(0.0f);
                }
                View view6 = this.c;
                if (view6 != null) {
                    view6.setSelected(false);
                }
            }
            View view7 = this.c;
            if (view7 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view7, layoutParams);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C0Y56 c0y56;
        InterfaceC1684060tof playModel;
        C1683440tnf c1683440tnfLIZ;
        InterfaceC1684290tp2 interfaceC1684290tp2LJFF;
        super.onBind(qModel);
        if (!(qModel instanceof C0Y56) || (c0y56 = (C0Y56) qModel) == null || (playModel = c0y56.getPlayModel()) == null || (c1683440tnfLIZ = playModel.LIZ()) == null || c1683440tnfLIZ.LIZJ < 1.0f) {
            return;
        }
        View viewViewNullable = getQuery().find(R.id.ke9).viewNullable();
        this.b = viewViewNullable;
        if (viewViewNullable != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewViewNullable, new ACListenerS59S0100000_22(this, 44));
        }
        View view = this.b;
        if (view != null) {
            view.setVisibility(0);
        }
        this.c = getQuery().find(R.id.iv_close).viewNullable();
        this.d = getQuery().find(R.id.a_x_res_0x7f0a0c61).viewNullable();
        InterfaceC1684230tow interfaceC1684230tow = this.a;
        if (interfaceC1684230tow != null && (interfaceC1684290tp2LJFF = interfaceC1684230tow.LJFF()) != null) {
            interfaceC1684290tp2LJFF.LJJZZIII(this);
        }
    }

    public final void T(boolean z, C1683440tnf c1683440tnf) {
        ConstraintLayout.LayoutParams layoutParams;
        final View view = this.d;
        if (view != null) {
            view.animate().alpha(1.0f).setDuration(200L).withStartAction(new Runnable() { // from class: X.07lo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    view.setAlpha(0.0f);
                    view.setVisibility(0);
                }
            }).start();
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams2) != null) {
                int i = -1;
                if (z) {
                    if (c1683440tnf != null) {
                        i = c1683440tnf.LIZIZ;
                    }
                    ((ViewGroup.MarginLayoutParams) layoutParams).width = i;
                    layoutParams.startToStart = 0;
                    layoutParams.topToTop = 0;
                    view.setRotation(90.0f);
                    view.setTranslationX(-((((ViewGroup.MarginLayoutParams) layoutParams).width / 2) - (view.getHeight() / 2)));
                } else {
                    ((ViewGroup.MarginLayoutParams) layoutParams).width = -1;
                    layoutParams.startToStart = -1;
                    layoutParams.topToTop = -1;
                    view.setRotation(0.0f);
                    view.setTranslationX(0.0f);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            }
        }
    }
}
