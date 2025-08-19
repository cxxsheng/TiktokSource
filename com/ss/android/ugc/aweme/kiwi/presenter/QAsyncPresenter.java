package com.ss.android.ugc.aweme.kiwi.presenter;

import X.C1672190tVW;
import X.C818080VwJ;
import X.InterfaceC791860Uv7;
import X.InterfaceC818090VwK;
import android.view.View;
import com.ss.android.ugc.aweme.kiwi.flux.FluxComponentLifecycle;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.kiwi.util.QBindState;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public abstract class QAsyncPresenter implements QIPresenter, InterfaceC791860Uv7 {
    public QContext a;
    public AsyncQuery b;
    public View c;
    public boolean d;
    public QModel e;
    public InterfaceC818090VwK f;

    public abstract void LJJII(View view, QModel qModel);

    public abstract void LJJIII();

    public abstract QModel LJJIIJZLJL(QModel qModel);

    public void LJJIIZ(QModel qModel) {
    }

    public void LJJIIZI() {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    public final boolean hasBind() {
        return this.d;
    }

    /* renamed from: com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter$onLifecycleEvent$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Unit> {
        public AnonymousClass2(Object obj) {
            super(0, obj, QAsyncPresenter.class, "unbind", "unbind()V", 0);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((QAsyncPresenter) this.receiver).unbind();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }
    }

    public final boolean isQContextInitialized() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    public final boolean isViewInitialized() {
        if (this.c != null) {
            return true;
        }
        return false;
    }

    public QAsyncPresenter() {
        new AtomicLong(0L);
    }

    public final QContext getQContext() {
        QContext qContext = this.a;
        if (qContext != null) {
            return qContext;
        }
        Intrinsics.throwUninitializedPropertyAccessException("qContext");
        return null;
    }

    public final AsyncQuery getQuery() {
        AsyncQuery asyncQuery = this.b;
        if (asyncQuery != null) {
            return asyncQuery;
        }
        Intrinsics.throwUninitializedPropertyAccessException("query");
        return null;
    }

    public final View getView() {
        View view = this.c;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("view");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    public final void unbind() {
        QUIManager uiManagerSafely;
        if (!this.d) {
            return;
        }
        this.d = false;
        if (isQContextInitialized()) {
            uiManagerSafely = getQContext().getUiManagerSafely();
        } else {
            uiManagerSafely = null;
        }
        if (!C1672190tVW.LIZ(this, uiManagerSafely, this.f, QBindState.SYNC_UNBIND)) {
            return;
        }
        LJJIIZI();
        QExecutor.INSTANCE.LIZIZ().post(new Runnable() { // from class: X.0tVV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                QUIManager uiManagerSafely2;
                QAsyncPresenter qAsyncPresenter = this.a;
                if (qAsyncPresenter.isQContextInitialized()) {
                    uiManagerSafely2 = qAsyncPresenter.getQContext().getUiManagerSafely();
                } else {
                    uiManagerSafely2 = null;
                }
                if (!C1672190tVW.LIZ(qAsyncPresenter, uiManagerSafely2, this.a.f, QBindState.ASYNC_UNBIND)) {
                    return;
                }
                this.a.LJJIII();
            }
        });
    }

    @Override // X.InterfaceC791860Uv7
    public final void initializeContext(InterfaceC818090VwK context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = context;
    }

    public void onLifecycleEvent(FluxComponentLifecycle.Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C818080VwJ.LIZ(this, this.f, event, new AnonymousClass1(this), new AnonymousClass2(this));
    }

    /* renamed from: com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter$onLifecycleEvent$1, reason: invalid class name */
    /* loaded from: classes15.dex */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<QModel, View, QUIManager, Unit> {
        public AnonymousClass1(Object obj) {
            super(3, obj, QAsyncPresenter.class, "bind", "bind(Lcom/ss/android/ugc/aweme/kiwi/model/QModel;Landroid/view/View;Lcom/ss/android/ugc/aweme/kiwi/ui/QUIManager;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(QModel qModel, View view, QUIManager qUIManager) {
            invoke2(qModel, view, qUIManager);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(QModel qModel, View p1, QUIManager qUIManager) {
            Intrinsics.checkNotNullParameter(p1, "p1");
            ((QAsyncPresenter) this.receiver).bind(qModel, p1, qUIManager);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    public final void bind(QModel qModel, final View view, final QUIManager qUIManager) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (!C1672190tVW.LIZ(this, qUIManager, this.f, QBindState.SYNC_BIND)) {
            return;
        }
        this.c = view;
        this.a = new QContext(view);
        if (qUIManager != null) {
            getQContext().setUiManager(qUIManager);
            if (qUIManager.getQContextLifecycleLeakFix() && qUIManager.getFragment() != null) {
                getQContext().setFragment(qUIManager.getFragment());
            }
        }
        this.b = new AsyncQuery(view);
        this.e = qModel;
        final QModel qModelLJJIIJZLJL = LJJIIJZLJL(qModel);
        LJJIIZ(qModelLJJIIJZLJL);
        QExecutor.INSTANCE.LIZIZ().post(new Runnable() { // from class: X.0tVY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                QAsyncPresenter qAsyncPresenter = this.a;
                if (!C1672190tVW.LIZ(qAsyncPresenter, qUIManager, qAsyncPresenter.f, QBindState.ASYNC_BIND)) {
                    return;
                }
                this.a.LJJII(view, qModelLJJIIJZLJL);
            }
        });
        this.d = true;
    }
}
