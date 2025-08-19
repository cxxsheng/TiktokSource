package com.ss.android.ugc.aweme.searcharticle.detail.presenter.anim;

import X.AbstractC2377509De;
import X.C1068460dnl;
import X.C511220JuX;
import X.C846190X1i;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.searcharticle.detail.fragment.ArticleDetailFragment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public abstract class BaseArticleAnimPresenter extends AbstractC2377509De {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 685));
    public final C846190X1i c = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0X1i
        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentViewCreated(FragmentManager fm, Fragment f, View v, Bundle bundle) {
            boolean z;
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(f, "f");
            Intrinsics.checkNotNullParameter(v, "v");
            if (bundle != null) {
                z = bundle.getBoolean("is_recreate");
            } else {
                z = false;
            }
            if ((f instanceof ArticleDetailFragment) && !z) {
                this.a.b0(v);
                this.a.X();
            }
        }
    };

    public void X() {
    }

    public void Y(String method) {
        Intrinsics.checkNotNullParameter(method, "method");
    }

    public void b0(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    public final C1068460dnl a0() {
        return (C1068460dnl) this.b.getValue();
    }

    @Override // X.AbstractC2377409Dd
    public void V() {
        FragmentManager childFragmentManager;
        Fragment fragment = getQContext().getFragment();
        if (fragment != null && (childFragmentManager = fragment.getChildFragmentManager()) != null) {
            childFragmentManager.registerFragmentLifecycleCallbacks(this.c, false);
        }
        a0().n.LIZLLL(QPresenterKt.getActivity(this), new C511220JuX(new ALambdaS904S0100000_20(this, 291)));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Z(int r4) {
        /*
            r3 = this;
            if (r4 == 0) goto L25
            r0 = 1
            r2 = 0
            if (r4 == r0) goto L21
            r0 = 2
            if (r4 != r0) goto L25
            r1 = 0
        La:
            com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r3.getQContext()
            androidx.fragment.app.FragmentActivity r0 = r0.activity()
            r0.finish()
            com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r3.getQContext()
            androidx.fragment.app.FragmentActivity r0 = r0.activity()
            r0.overridePendingTransition(r2, r1)
            return
        L21:
            r1 = 2130773172(0x7f0104b4, float:1.7149483E38)
            goto La
        L25:
            r2 = 2130772672(0x7f0102c0, float:1.714847E38)
            r1 = 2130772683(0x7f0102cb, float:1.7148491E38)
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.searcharticle.detail.presenter.anim.BaseArticleAnimPresenter.Z(int):void");
    }
}
