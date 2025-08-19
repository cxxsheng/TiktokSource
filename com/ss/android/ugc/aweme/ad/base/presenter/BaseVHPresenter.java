package com.ss.android.ugc.aweme.ad.base.presenter;

import X.C1673740tY1;
import Y.AObjectS168S0100000_31;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;

/* loaded from: classes26.dex */
public abstract class BaseVHPresenter<T> extends QPresenter {
    public QModel b;
    public boolean c;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 260));
    public final AObjectS168S0100000_31 d = new AObjectS168S0100000_31(this, 5);
    public final AObjectS168S0100000_31 e = new AObjectS168S0100000_31(this, 7);
    public final AObjectS168S0100000_31 f = new AObjectS168S0100000_31(this, 6);
    public final AObjectS168S0100000_31 g = new AObjectS168S0100000_31(this, 8);

    public void T() {
    }

    public void U() {
    }

    public void V() {
    }

    public void W() {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onUnBind() {
        if (this.c) {
            V();
            this.c = false;
        }
        C1673740tY1 c1673740tY1 = (C1673740tY1) this.a.getValue();
        if (c1673740tY1 != null) {
            c1673740tY1.b.removeObserver(this.d);
            c1673740tY1.d.removeObserver(this.e);
            c1673740tY1.h.removeObserver(this.f);
            c1673740tY1.g.removeObserver(this.g);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onBind(QModel qModel) {
        Fragment fragment;
        this.b = qModel;
        QUIManager uiManager = getQContext().getUiManager();
        if (uiManager != null && (fragment = uiManager.getFragment()) != null) {
            getQContext().setFragment(fragment);
        }
        if (this.b != null) {
            if (!this.c) {
                T();
                this.c = true;
            }
            C1673740tY1 c1673740tY1 = (C1673740tY1) this.a.getValue();
            if (c1673740tY1 != null) {
                c1673740tY1.b.observe(getQContext().lifecycleOwner(), this.d, false);
                c1673740tY1.d.observe(getQContext().lifecycleOwner(), this.e, false);
                c1673740tY1.h.observe(getQContext().lifecycleOwner(), this.f, false);
                c1673740tY1.g.observe(getQContext().lifecycleOwner(), this.g, false);
            }
        }
    }
}
