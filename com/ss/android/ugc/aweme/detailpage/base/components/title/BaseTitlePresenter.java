package com.ss.android.ugc.aweme.detailpage.base.components.title;

import X.AbstractC2239808jJ;
import X.C05CQ;
import X.C1307504xK;
import X.C1355705Ce;
import Y.ACListenerS40S0100000_2;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public final class BaseTitlePresenter extends AbstractC2239808jJ {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 214));

    @Override // X.AbstractC2239808jJ, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final C05CQ Y() {
        return (C05CQ) getQContext().vmOfActivity(C05CQ.class);
    }

    public final FrameLayout V() {
        return (FrameLayout) getQuery().find(R.id.iw__res_0x7f0a3d29).view();
    }

    public final RemoteImageView W() {
        return (RemoteImageView) getQuery().find(R.id.miv).view();
    }

    public final ConstraintLayout X() {
        return (ConstraintLayout) getQuery().find(R.id.dm6).view();
    }

    public final TextView Z() {
        return (TextView) getQuery().find(R.id.tv_title).view();
    }

    @Override // X.AbstractC2239808jJ
    public final void T() {
        Y().b.observe(getQContext().lifecycleOwner(), new C1307504xK(new ALambdaS886S0100000_2(this, 193)));
        ((C1355705Ce) getQContext().vmOfActivity(C1355705Ce.class)).b.observe(getQContext().lifecycleOwner(), new C1307504xK(new ALambdaS886S0100000_2(this, 194)));
        Y().h.observe(getQContext().lifecycleOwner(), new C1307504xK(new ALambdaS886S0100000_2(this, 195)));
    }

    @Override // X.AbstractC2239808jJ
    public final void U() {
        Z().setVisibility(0);
        Z().setAlpha(0.0f);
        V().setVisibility(8);
        Y().d.setValue(Boolean.FALSE);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getQuery().find(R.id.iv_back).view(), new ACListenerS40S0100000_2(this, 1833));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getQuery().find(R.id.kcj).view(), new ACListenerS40S0100000_2(this, 1834));
        TimonTransmit.android_view_View_post(X(), new Runnable() { // from class: X.05CP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.Y().c.setValue(Integer.valueOf(this.a.X().getMeasuredHeight()));
                ((C1355705Ce) this.a.getQContext().vmOfActivity(C1355705Ce.class)).c.setValue(Integer.valueOf(this.a.X().getMeasuredHeight()));
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(W(), new ACListenerS40S0100000_2(this, 1835));
    }
}
