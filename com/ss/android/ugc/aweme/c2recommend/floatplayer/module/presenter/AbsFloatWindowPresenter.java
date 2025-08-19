package com.ss.android.ugc.aweme.c2recommend.floatplayer.module.presenter;

import X.C1682640tmN;
import X.C1686290tsG;
import X.C1BI0;
import X.C507880Jp9;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;

/* loaded from: classes28.dex */
public abstract class AbsFloatWindowPresenter extends QPresenter {
    public C1682640tmN a;
    public Aweme b;
    public boolean c;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 168));

    public abstract void V();

    public abstract void X(C1682640tmN c1682640tmN);

    public final FragmentActivity T() {
        return (FragmentActivity) getQContext().activityNullable();
    }

    public final C1BI0 U() {
        return (C1BI0) this.d.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onUnBind() {
        super.onUnBind();
        this.a = null;
        this.b = null;
    }

    public void W() {
        U().c.observe(getQContext().lifecycleOwner(), new C507880Jp9(new ALambdaS917S0100000_33(this, 161)));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        if (!(qModel instanceof C1686290tsG)) {
            return;
        }
        C1686290tsG c1686290tsG = (C1686290tsG) qModel;
        C1682640tmN c1682640tmN = c1686290tsG.a;
        this.a = c1682640tmN;
        this.b = c1682640tmN.LIZ;
        if (!this.c) {
            V();
            W();
            this.c = true;
        }
        X(c1686290tsG.a);
    }
}
