package com.bytedance.android.shopping.store.home.presenter;

import X.C602430NdG;
import X.InterfaceC602060Ncf;
import X.InterfaceC602070Ncg;
import Y.ACListenerS41S0100000_3;
import Y.AObjectS144S0100000_4;
import android.animation.Animator;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS845S0100000_14;

/* loaded from: classes7.dex */
public abstract class ECShopAbsFloatPresenter extends QPresenter {
    public final Fragment a;
    public final Lazy b;
    public final Lazy c;
    public Boolean d;
    public Animator e;
    public final Lazy f;

    public abstract boolean T();

    public abstract InterfaceC602060Ncf U();

    public abstract InterfaceC602070Ncg V();

    public void Z(int i) {
    }

    public final InterfaceC602070Ncg W() {
        return (InterfaceC602070Ncg) this.b.getValue();
    }

    public final LifecycleOwner X() {
        Fragment fragment = this.a;
        if (fragment == null) {
            return ECQuickUtilKt.lifecycleOwnerSafe(getQContext());
        }
        return fragment;
    }

    public ECShopAbsFloatPresenter() {
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 377));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 375));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 376));
    }

    public final void Y() {
        C602430NdG<Float> c602430NdGLIZLLL = W().LIZLLL();
        if (c602430NdGLIZLLL != null) {
            c602430NdGLIZLLL.LIZIZ(X(), new AObjectS144S0100000_4(this, 12), false);
        }
        C602430NdG<Pair<Integer, Integer>> c602430NdGLIZ = W().LIZ();
        if (c602430NdGLIZ != null) {
            c602430NdGLIZ.LIZIZ(X(), new AObjectS144S0100000_4(this, 13), false);
        }
        W().LIZIZ().LIZIZ(X(), new AObjectS144S0100000_4(this, 14), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a0() {
        /*
            r3 = this;
            java.lang.Boolean r1 = r3.d
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto La6
            boolean r0 = r3.T()
            if (r0 == 0) goto La6
            X.0Ncg r0 = r3.W()
            X.0NdG r1 = r0.LIZLLL()
            r0 = 0
            if (r1 == 0) goto La3
            java.lang.Object r1 = r1.getValue()
        L1f:
            r2 = 0
            if (r1 == 0) goto L3d
            X.0Ncg r1 = r3.W()
            X.0NdG r1 = r1.LIZLLL()
            if (r1 == 0) goto L32
            java.lang.Object r0 = r1.getValue()
            java.lang.Float r0 = (java.lang.Float) r0
        L32:
            float r1 = X.C337620D5h.LJ(r0)
            r0 = 1064514355(0x3f733333, float:0.95)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto La6
        L3d:
            android.view.View r0 = r3.getView()
            int r0 = r0.getVisibility()
            if (r0 == r2) goto L93
            android.view.View r0 = r3.getView()
            r0.setVisibility(r2)
            if (r2 != 0) goto L97
            android.view.View r1 = r3.getView()
            X.0Ncg r0 = r3.W()
            X.0NdG r0 = r0.LIZIZ()
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L6a
            int r0 = r0.intValue()
            if (r0 == 0) goto L94
        L6a:
            X.0Ncg r0 = r3.W()
            X.0NdG r0 = r0.LIZIZ()
            java.lang.Object r0 = r0.getValue()
            if (r0 == 0) goto L94
            r0 = 1056964608(0x3f000000, float:0.5)
        L7a:
            r1.setAlpha(r0)
            kotlin.Lazy r0 = r3.c
            java.lang.Object r0 = r0.getValue()
            X.0Ncf r0 = (X.InterfaceC602060Ncf) r0
            r0.LIZ()
        L88:
            android.view.View r0 = r3.getView()
            int r0 = r0.getVisibility()
            r3.Z(r0)
        L93:
            return
        L94:
            r0 = 1065353216(0x3f800000, float:1.0)
            goto L7a
        L97:
            kotlin.Lazy r0 = r3.c
            java.lang.Object r0 = r0.getValue()
            X.0Ncf r0 = (X.InterfaceC602060Ncf) r0
            r0.onHidden()
            goto L88
        La3:
            r1 = r0
            goto L1f
        La6:
            r2 = 4
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.home.presenter.ECShopAbsFloatPresenter.a0():void");
    }

    public ECShopAbsFloatPresenter(Fragment fragment) {
        this();
        this.a = fragment;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onBind(QModel qModel) {
        this.d = Boolean.TRUE;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new ACListenerS41S0100000_3(this, 251));
        Y();
    }
}
