package com.bytedance.ies.ugc.aweme.book.book.fragment;

import X.C098S;
import X.C1075160dyZ;
import X.C853520XTn;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams;
import com.bytedance.ies.ugc.aweme.book.book.vm.LearningBookDetailViewModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes33.dex */
public abstract class BaseBookDetailDialogFragment extends DuxBasicPanel implements QViewModelOwner, Disposable {
    public final /* synthetic */ C1075160dyZ $$delegate_0 = new C1075160dyZ();
    public final Lazy bookDetailViewModel$delegate;
    public String bookId;
    public final Lazy factory$delegate;
    public Query query;
    public boolean statusDarkColor;
    public final Lazy uiManager$delegate;

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        this.$$delegate_0.dispose();
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/ies/ugc/aweme/book/book/fragment/BaseBookDetailDialogFragment";
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseBookDetailDialogFragment";
    }

    @Override // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        return this.$$delegate_0.isDisposed();
    }

    public QModel qModel() {
        return null;
    }

    public void register(Disposable disposable) {
        this.$$delegate_0.LIZ(disposable);
    }

    public abstract List<QUIModule> subModules();

    public List<Pair<Integer, QPresenter>> subPresenters() {
        return null;
    }

    public final String getBookId() {
        return this.bookId;
    }

    public final boolean getStatusDarkColor() {
        return this.statusDarkColor;
    }

    /* loaded from: classes12.dex */
    public final class RootModule extends QUIModule {
        public final View a;
        public final /* synthetic */ BaseBookDetailDialogFragment b;

        @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
        public final String moduleName() {
            return "BaseBookDetailDialogFragment$RootModule";
        }

        @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
        public final List<QUIModule> subModules() {
            return this.b.subModules();
        }

        @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
        public final QIPresenter presenter() {
            List<Pair<Integer, QPresenter>> listSubPresenters = this.b.subPresenters();
            if (listSubPresenters == null) {
                return null;
            }
            QGroupPresenter qGroupPresenter = new QGroupPresenter();
            Iterator<T> it = listSubPresenters.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                qGroupPresenter.add(((Number) pair.getFirst()).intValue(), (QPresenter) pair.getSecond());
            }
            return qGroupPresenter;
        }

        @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
        public final View onCreateView(Context context, ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(context, "context");
            return this.a;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RootModule(BaseBookDetailDialogFragment baseBookDetailDialogFragment, View root) {
            super(-1, null);
            Intrinsics.checkNotNullParameter(root, "root");
            this.b = baseBookDetailDialogFragment;
            this.a = root;
        }
    }

    public final LearningBookDetailViewModel getBookDetailViewModel() {
        return (LearningBookDetailViewModel) this.bookDetailViewModel$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public ViewModelProvider.Factory getFactory() {
        return (ViewModelProvider.Factory) this.factory$delegate.getValue();
    }

    public final Query getQuery() {
        Query query = this.query;
        if (query != null) {
            return query;
        }
        Intrinsics.throwUninitializedPropertyAccessException("query");
        return null;
    }

    public final QUIManager getUiManager() {
        return (QUIManager) this.uiManager$delegate.getValue();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() throws JSONException {
        getUiManager().unbind(RootModule.class);
        super.onDestroyView();
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanel, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Intrinsics.checkNotNullExpressionValue(requireActivity(), "requireActivity(...)");
        this.statusDarkColor = !C853520XTn.LJ(r1);
        handleStatusBarColor();
    }

    public BaseBookDetailDialogFragment() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.bookDetailViewModel$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 14));
        this.uiManager$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS336S0000000_38.get$arr$(15));
        this.factory$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(54));
    }

    private final void handleStatusBarColor() {
        Boolean boolValueOf;
        BookDetailParams bookDetailParamsZk1 = getBookDetailViewModel().Zk1();
        Window window = null;
        if (bookDetailParamsZk1 != null) {
            boolValueOf = Boolean.valueOf(bookDetailParamsZk1.getFullScreen());
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf)) {
            FragmentActivity activity = getActivity();
            Dialog dialog = getDialog();
            if (dialog != null) {
                window = dialog.getWindow();
            }
            C853520XTn.LJIILLIIL(activity, window, false);
            return;
        }
        FragmentActivity activity2 = getActivity();
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            window = dialog2.getWindow();
        }
        C853520XTn.LJIILLIIL(activity2, window, !this.statusDarkColor);
    }

    public final void setBookId(String str) {
        this.bookId = str;
    }

    public final void setStatusDarkColor(boolean z) {
        this.statusDarkColor = z;
    }

    public final void setQuery(Query query) {
        Intrinsics.checkNotNullParameter(query, "<set-?>");
        this.query = query;
    }

    public void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        C1075160dyZ c1075160dyZ = this.$$delegate_0;
        c1075160dyZ.getClass();
        c1075160dyZ.LIZ(disposable);
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        QUIManager uiManager = getUiManager();
        RootModule rootModule = new RootModule(this, view);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        uiManager.init(rootModule, contextRequireContext, this);
        setQuery(new Query(view));
        getUiManager().bind(RootModule.class, qModel());
    }
}
