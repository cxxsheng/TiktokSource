package com.ss.android.ugc.aweme.o.oseekbar.presenter;

import X.C09CC;
import X.C2337208z1;
import X.InterfaceC1399020mOv;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;

/* loaded from: classes45.dex */
public abstract class BaseOSeekbarPresenter extends QPresenter {
    public OISeekbarModel a;
    public C09CC b;
    public InterfaceC1399020mOv c;
    public boolean e;
    public boolean f;
    public final CompositeDisposable d = new CompositeDisposable();
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 605));

    public void U() {
    }

    public abstract void V(OISeekbarModel oISeekbarModel);

    public final C2337208z1 T() {
        return (C2337208z1) this.g.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onUnBind() {
        super.onUnBind();
        this.d.clear();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        OISeekbarModel seekbarModel;
        if (!(qModel instanceof C09CC)) {
            return;
        }
        C09CC c09cc = (C09CC) qModel;
        this.b = c09cc;
        InterfaceC1399020mOv seekbarPlayerModel = null;
        if (c09cc != null) {
            seekbarModel = c09cc.getSeekbarModel();
        } else {
            seekbarModel = null;
        }
        this.a = seekbarModel;
        C09CC c09cc2 = this.b;
        if (c09cc2 != null) {
            seekbarPlayerModel = c09cc2.getSeekbarPlayerModel();
        }
        this.c = seekbarPlayerModel;
        if (!this.f) {
            this.f = true;
        }
        V(this.a);
        if (!this.e) {
            U();
            this.e = true;
        }
    }
}
