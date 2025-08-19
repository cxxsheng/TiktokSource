package com.bytedance.android.window.shop.home.presenter;

import X.C612640Ntj;
import X.InterfaceC611070NrC;
import X.InterfaceC611160NrL;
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
import kotlin.jvm.internal.ALambdaS845S0100000_14;

/* loaded from: classes7.dex */
public abstract class AbsWindowFloatPresenter extends QPresenter {
    public Fragment a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 640));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 639));
    public Boolean d;
    public Animator e;

    public abstract boolean T();

    public abstract InterfaceC611160NrL U();

    public abstract InterfaceC611070NrC V();

    public void Y(int i) {
    }

    public final InterfaceC611070NrC W() {
        return (InterfaceC611070NrC) this.b.getValue();
    }

    public final LifecycleOwner X() {
        Fragment fragment = this.a;
        if (fragment == null) {
            return ECQuickUtilKt.lifecycleOwnerSafe(getQContext());
        }
        return fragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Z() {
        /*
            r5 = this;
            java.lang.Boolean r1 = r5.d
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lfe
            boolean r0 = r5.T()
            if (r0 == 0) goto Lfe
            X.0NrC r0 = r5.W()
            X.0Ntj r0 = r0.LJFF()
            java.lang.Object r0 = r0.getValue()
            r2 = 0
            if (r0 == 0) goto L79
            X.0NrC r0 = r5.W()
            X.0Ntj r0 = r0.LJFF()
            java.lang.Object r1 = r0.getValue()
            boolean r0 = r1 instanceof kotlin.Pair
            if (r0 == 0) goto Ldf
            r4 = r1
            kotlin.Pair r4 = (kotlin.Pair) r4
            java.lang.Object r0 = r4.getFirst()
            boolean r0 = r0 instanceof java.lang.Integer
            if (r0 == 0) goto Ldf
            java.lang.Object r0 = r4.getSecond()
            boolean r0 = r0 instanceof java.lang.Integer
            if (r0 == 0) goto Ldf
            java.lang.Object r0 = r4.getFirst()
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r3)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r1 = java.lang.Math.abs(r0)
            X.0NrC r0 = r5.W()
            int r0 = r0.LJ()
            int r1 = r1 + r0
            float r1 = (float) r1
            java.lang.Object r0 = r4.getSecond()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r3)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = java.lang.Math.abs(r0)
            float r0 = (float) r0
            float r1 = r1 / r0
        L72:
            r0 = 1064514355(0x3f733333, float:0.95)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto Lfe
        L79:
            android.view.View r0 = r5.getView()
            int r0 = r0.getVisibility()
            if (r0 == r2) goto Lcf
            android.view.View r0 = r5.getView()
            r0.setVisibility(r2)
            if (r2 != 0) goto Ld3
            android.view.View r1 = r5.getView()
            X.0NrC r0 = r5.W()
            X.0Ntj r0 = r0.LIZIZ()
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto La6
            int r0 = r0.intValue()
            if (r0 == 0) goto Ld0
        La6:
            X.0NrC r0 = r5.W()
            X.0Ntj r0 = r0.LIZIZ()
            java.lang.Object r0 = r0.getValue()
            if (r0 == 0) goto Ld0
            r0 = 1056964608(0x3f000000, float:0.5)
        Lb6:
            r1.setAlpha(r0)
            kotlin.Lazy r0 = r5.c
            java.lang.Object r0 = r0.getValue()
            X.0NrL r0 = (X.InterfaceC611160NrL) r0
            r0.LIZ()
        Lc4:
            android.view.View r0 = r5.getView()
            int r0 = r0.getVisibility()
            r5.Y(r0)
        Lcf:
            return
        Ld0:
            r0 = 1065353216(0x3f800000, float:1.0)
            goto Lb6
        Ld3:
            kotlin.Lazy r0 = r5.c
            java.lang.Object r0 = r0.getValue()
            X.0NrL r0 = (X.InterfaceC611160NrL) r0
            r0.onHidden()
            goto Lc4
        Ldf:
            boolean r0 = r1 instanceof kotlin.Triple
            if (r0 == 0) goto Lfe
            kotlin.Triple r1 = (kotlin.Triple) r1
            java.lang.Object r0 = r1.getThird()
            boolean r0 = r0 instanceof java.lang.Float
            if (r0 == 0) goto Lfe
            java.lang.Object r1 = r1.getThird()
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Float"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
            goto L72
        Lfe:
            r2 = 4
            goto L79
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.window.shop.home.presenter.AbsWindowFloatPresenter.Z():void");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onBind(QModel qModel) {
        this.d = Boolean.TRUE;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new ACListenerS41S0100000_3(this, 259));
        W().LJFF().LIZIZ(X(), new AObjectS144S0100000_4(this, 16), false);
        C612640Ntj c612640NtjLIZ = W().LIZ();
        if (c612640NtjLIZ != null) {
            c612640NtjLIZ.LIZIZ(X(), new AObjectS144S0100000_4(this, 17), false);
        }
        W().LIZIZ().LIZIZ(X(), new AObjectS144S0100000_4(this, 18), false);
    }
}
