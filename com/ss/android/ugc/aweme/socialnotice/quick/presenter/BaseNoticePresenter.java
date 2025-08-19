package com.ss.android.ugc.aweme.socialnotice.quick.presenter;

import X.C20277214Fr;
import X.C2241141Cgv;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.presenter.lifecycle.QLifecyclePresenter;
import com.ss.android.ugc.aweme.socialnotice.quick.vm.BaseNoticeVM;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public abstract class BaseNoticePresenter<VM extends BaseNoticeVM<?>> extends QLifecyclePresenter {
    public final Lazy a;
    public C2241141Cgv b;

    public boolean U() {
        return this instanceof NoticeContentPresenter;
    }

    public void V(C2241141Cgv nContext) {
        Intrinsics.checkNotNullParameter(nContext, "nContext");
    }

    public abstract void W(C2241141Cgv c2241141Cgv);

    public final VM T() {
        return (VM) this.a.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.lifecycle.QLifecyclePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onUnBind() {
        super.onUnBind();
        if (U()) {
            EventBusWrapper.unregister(this);
        }
    }

    public BaseNoticePresenter(Class<VM> vmClass) {
        Intrinsics.checkNotNullParameter(vmClass, "vmClass");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS573S0200000_48(this, vmClass, 87));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.lifecycle.QLifecyclePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBind ");
        sb.append(getClass().getSimpleName());
        C20277214Fr.LIZJ(StringBuilderCache.release(sb));
        if (!(qModel instanceof C2241141Cgv)) {
            return;
        }
        C2241141Cgv nCtx = (C2241141Cgv) qModel;
        this.b = nCtx;
        getQContext().setFragment(getQContext().getUiManager().getFragment());
        BaseNoticeVM baseNoticeVMT = T();
        QContext qContext = getQContext();
        baseNoticeVMT.getClass();
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(nCtx, "nCtx");
        baseNoticeVMT.d = new WeakReference<>(qContext);
        baseNoticeVMT.c = nCtx;
        if (U()) {
            EventBusWrapper.register(this);
        }
        super.onBind(qModel);
        W(nCtx);
        V(nCtx);
        T().el1(getQContext(), nCtx);
    }
}
