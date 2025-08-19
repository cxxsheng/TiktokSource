package com.bytedance.ies.ugc.aweme.book.book.presenter;

import X.C19255710Eu;
import X.C19256110Ey;
import X.C2276908pI;
import X.InterfaceC19255510Es;
import X.InterfaceC19256010Ex;
import Y.ACListenerS42S0100000_4;
import Y.ACListenerS50S0200000_38;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;

/* loaded from: classes33.dex */
public final class LearningBookDetailTitleBarPresenter extends LearningBookDetailBasePresenter implements InterfaceC19256010Ex {
    public final Lazy e = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS869S0100000_38(this, 26));
    public final C19255710Eu f = new AppBarLayout.OnOffsetChangedListener() { // from class: X.10Eu
        @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
        public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
            TextView titleView;
            float fAbs = Math.abs(i) / 255.0f;
            InterfaceC19255510Es interfaceC19255510Es = this.a.c;
            if (interfaceC19255510Es != null && (titleView = interfaceC19255510Es.getTitleView()) != null) {
                if (fAbs > 1.0f) {
                    fAbs = 1.0f;
                }
                titleView.setAlpha(fAbs);
            }
        }
    };

    public final C19256110Ey b0() {
        return (C19256110Ey) this.e.getValue();
    }

    @Override // X.C10FX
    public final void X() {
        a0().j.observe(getFragment(), new C2276908pI(new ALambdaS922S0100000_38(this, 43)));
    }

    @Override // X.AbstractC19254210Ef, X.C10FX, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        AppBarLayout appBar;
        super.onUnBind();
        InterfaceC19255510Es interfaceC19255510Es = this.c;
        if (interfaceC19255510Es != null && (appBar = interfaceC19255510Es.getAppBar()) != null) {
            appBar.removeOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) this.f);
        }
    }

    @Override // X.C10FX
    public final void W() {
        ImageView shareIcon;
        ImageView backIcon;
        AppBarLayout appBar;
        ImageView shareIcon2;
        ImageView shareIcon3;
        ImageView backIcon2;
        InterfaceC19255510Es interfaceC19255510Es = this.c;
        if (interfaceC19255510Es != null && (backIcon2 = interfaceC19255510Es.getBackIcon()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(backIcon2, new ACListenerS42S0100000_4(this, 70));
        }
        InterfaceC19255510Es interfaceC19255510Es2 = this.c;
        if (interfaceC19255510Es2 != null && (shareIcon3 = interfaceC19255510Es2.getShareIcon()) != null) {
            shareIcon3.setVisibility(0);
        }
        InterfaceC19255510Es interfaceC19255510Es3 = this.c;
        if (interfaceC19255510Es3 != null && (shareIcon2 = interfaceC19255510Es3.getShareIcon()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(shareIcon2, new ACListenerS50S0200000_38(shareIcon2, this, 1));
        }
        InterfaceC19255510Es interfaceC19255510Es4 = this.c;
        if (interfaceC19255510Es4 != null && (appBar = interfaceC19255510Es4.getAppBar()) != null) {
            appBar.addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) this.f);
        }
        a0().c.observe(getFragment(), new C2276908pI(new ALambdaS922S0100000_38(this, 42)));
        InterfaceC19255510Es interfaceC19255510Es5 = this.c;
        if (interfaceC19255510Es5 != null && (backIcon = interfaceC19255510Es5.getBackIcon()) != null) {
            backIcon.setImageDrawable(b0().LIZIZ(R.drawable.__res_0x7f0841c2));
        }
        InterfaceC19255510Es interfaceC19255510Es6 = this.c;
        if (interfaceC19255510Es6 != null && (shareIcon = interfaceC19255510Es6.getShareIcon()) != null) {
            shareIcon.setImageDrawable(b0().LIZIZ(R.drawable.__res_0x7f0841cb));
        }
    }

    @Override // X.InterfaceC19256010Ex
    public final void l2(int i) {
        TextView titleView;
        ImageView shareIcon;
        ImageView backIcon;
        View grabber;
        TextView titleView2;
        ImageView shareIcon2;
        ImageView backIcon2;
        View grabber2;
        if (i == 0) {
            InterfaceC19255510Es interfaceC19255510Es = this.c;
            if (interfaceC19255510Es != null && (grabber2 = interfaceC19255510Es.getGrabber()) != null) {
                grabber2.setBackground(b0().LIZLLL(R.drawable.__res_0x7f0841d2));
            }
            InterfaceC19255510Es interfaceC19255510Es2 = this.c;
            if (interfaceC19255510Es2 != null && (backIcon2 = interfaceC19255510Es2.getBackIcon()) != null) {
                backIcon2.setImageDrawable(b0().LIZLLL(R.drawable.__res_0x7f0841c2));
            }
            InterfaceC19255510Es interfaceC19255510Es3 = this.c;
            if (interfaceC19255510Es3 != null && (shareIcon2 = interfaceC19255510Es3.getShareIcon()) != null) {
                shareIcon2.setImageDrawable(b0().LIZLLL(R.drawable.__res_0x7f0841cb));
            }
            InterfaceC19255510Es interfaceC19255510Es4 = this.c;
            if (interfaceC19255510Es4 != null && (titleView2 = interfaceC19255510Es4.getTitleView()) != null) {
                titleView2.setTextColor(b0().LIZJ(R.color.TextPrimary));
                return;
            }
            return;
        }
        InterfaceC19255510Es interfaceC19255510Es5 = this.c;
        if (interfaceC19255510Es5 != null && (grabber = interfaceC19255510Es5.getGrabber()) != null) {
            grabber.setBackground(b0().LIZIZ(R.drawable.__res_0x7f0841d2));
        }
        InterfaceC19255510Es interfaceC19255510Es6 = this.c;
        if (interfaceC19255510Es6 != null && (backIcon = interfaceC19255510Es6.getBackIcon()) != null) {
            backIcon.setImageDrawable(b0().LIZIZ(R.drawable.__res_0x7f0841c2));
        }
        InterfaceC19255510Es interfaceC19255510Es7 = this.c;
        if (interfaceC19255510Es7 != null && (shareIcon = interfaceC19255510Es7.getShareIcon()) != null) {
            shareIcon.setImageDrawable(b0().LIZIZ(R.drawable.__res_0x7f0841cb));
        }
        InterfaceC19255510Es interfaceC19255510Es8 = this.c;
        if (interfaceC19255510Es8 == null || (titleView = interfaceC19255510Es8.getTitleView()) == null) {
            return;
        }
        titleView.setTextColor(b0().LIZ(R.color.TextPrimary));
    }
}
