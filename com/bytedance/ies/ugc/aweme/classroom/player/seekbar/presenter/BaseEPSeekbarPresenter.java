package com.bytedance.ies.ugc.aweme.classroom.player.seekbar.presenter;

import X.C843040WvT;
import X.InterfaceC843090WvY;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;

/* loaded from: classes14.dex */
public abstract class BaseEPSeekbarPresenter extends QPresenter {
    public InterfaceC843090WvY a;
    public final CompositeDisposable b = new CompositeDisposable();
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 185));

    public abstract void U(InterfaceC843090WvY interfaceC843090WvY);

    public final C843040WvT T() {
        return (C843040WvT) this.c.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        this.b.clear();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        if (!(qModel instanceof InterfaceC843090WvY)) {
            return;
        }
        InterfaceC843090WvY interfaceC843090WvY = (InterfaceC843090WvY) qModel;
        this.a = interfaceC843090WvY;
        U(interfaceC843090WvY);
    }
}
