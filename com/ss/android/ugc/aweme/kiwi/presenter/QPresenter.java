package com.ss.android.ugc.aweme.kiwi.presenter;

import X.C1672190tVW;
import X.C818080VwJ;
import X.InterfaceC791860Uv7;
import X.InterfaceC818090VwK;
import android.view.View;
import com.ss.android.ugc.aweme.kiwi.flux.FluxComponentLifecycle;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.util.QBindState;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public abstract class QPresenter implements QIPresenter, InterfaceC791860Uv7 {
    public InterfaceC818090VwK componentContext;
    public boolean hasBind;
    public QContext qContext;
    public Query query;
    public View view;

    public abstract void onBind(QModel qModel);

    public void onUnBind() {
    }

    public final InterfaceC818090VwK getComponentContext() {
        return this.componentContext;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    public final boolean hasBind() {
        return this.hasBind;
    }

    /* renamed from: com.ss.android.ugc.aweme.kiwi.presenter.QPresenter$onLifecycleEvent$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Unit> {
        public AnonymousClass2(Object obj) {
            super(0, obj, QPresenter.class, "unbind", "unbind()V", 0);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((QPresenter) this.receiver).unbind();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }
    }

    public final boolean isViewInitialized() {
        if (this.view != null) {
            return true;
        }
        return false;
    }

    private final QUIManager uiManager() {
        if (this.qContext != null) {
            return getQContext().getUiManagerSafely();
        }
        return null;
    }

    public final QContext getQContext() {
        QContext qContext = this.qContext;
        if (qContext != null) {
            return qContext;
        }
        Intrinsics.throwUninitializedPropertyAccessException("qContext");
        return null;
    }

    public final Query getQuery() {
        Query query = this.query;
        if (query != null) {
            return query;
        }
        Intrinsics.throwUninitializedPropertyAccessException("query");
        return null;
    }

    public final View getView() {
        View view = this.view;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("view");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    public final void unbind() {
        if (this.hasBind) {
            if (!C1672190tVW.LIZ(this, uiManager(), this.componentContext, QBindState.SYNC_UNBIND)) {
                this.hasBind = false;
            } else {
                onUnBind();
                this.hasBind = false;
            }
        }
    }

    @Override // X.InterfaceC791860Uv7
    public void initializeContext(InterfaceC818090VwK context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.componentContext = context;
    }

    public final void setQContext(QContext qContext) {
        Intrinsics.checkNotNullParameter(qContext, "<set-?>");
        this.qContext = qContext;
    }

    public final void setQuery(Query query) {
        Intrinsics.checkNotNullParameter(query, "<set-?>");
        this.query = query;
    }

    public final void setView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.view = view;
    }

    public void onLifecycleEvent(FluxComponentLifecycle.Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C818080VwJ.LIZ(this, this.componentContext, event, new AnonymousClass1(this), new AnonymousClass2(this));
    }

    /* renamed from: com.ss.android.ugc.aweme.kiwi.presenter.QPresenter$onLifecycleEvent$1, reason: invalid class name */
    /* loaded from: classes15.dex */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<QModel, View, QUIManager, Unit> {
        public AnonymousClass1(Object obj) {
            super(3, obj, QPresenter.class, "bind", "bind(Lcom/ss/android/ugc/aweme/kiwi/model/QModel;Landroid/view/View;Lcom/ss/android/ugc/aweme/kiwi/ui/QUIManager;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(QModel qModel, View view, QUIManager qUIManager) {
            invoke2(qModel, view, qUIManager);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(QModel qModel, View p1, QUIManager qUIManager) {
            Intrinsics.checkNotNullParameter(p1, "p1");
            ((QPresenter) this.receiver).bind(qModel, p1, qUIManager);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    public final void bind(QModel qModel, View view, QUIManager qUIManager) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (!C1672190tVW.LIZ(this, qUIManager, this.componentContext, QBindState.SYNC_BIND)) {
            return;
        }
        setView(view);
        setQContext(new QContext(view));
        if (qUIManager != null) {
            getQContext().setUiManager(qUIManager);
            if (qUIManager.getQContextLifecycleLeakFix() && qUIManager.getFragment() != null) {
                getQContext().setFragment(qUIManager.getFragment());
            }
        }
        setQuery(new Query(view));
        getQuery().setQContext(getQContext());
        onBind(qModel);
        this.hasBind = true;
    }
}
