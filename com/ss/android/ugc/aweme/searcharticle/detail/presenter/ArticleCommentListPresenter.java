package com.ss.android.ugc.aweme.searcharticle.detail.presenter;

import X.AbstractC2377509De;
import X.C1068460dnl;
import X.C511180JuT;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;

/* loaded from: classes18.dex */
public final class ArticleCommentListPresenter extends AbstractC2377509De {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 708));
    public boolean c;
    public Fragment d;
    public boolean e;

    @Override // X.AbstractC2377409Dd
    public final void V() {
        EventBusWrapper.register(this);
    }

    @Override // X.AbstractC2377409Dd, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        EventBusWrapper.unregister(this);
    }

    @Override // X.AbstractC2377409Dd
    public final void U() {
        ((C1068460dnl) this.b.getValue()).f2887m.observe(getFragment(), new C511180JuT(new ALambdaS908S0100000_24(this, 622)));
        ((C1068460dnl) this.b.getValue()).a.observe(getFragment(), new C511180JuT(new ALambdaS908S0100000_24(this, 620)));
        ((C1068460dnl) this.b.getValue()).b.observe(getFragment(), new C511180JuT(new ALambdaS908S0100000_24(this, 621)));
    }
}
