package com.ss.android.ugc.aweme.kiwi.presenter;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public abstract class QFragmentPresenter implements QIPresenter {
    public final Fragment fragment;
    public boolean hasBind;
    public QContext qContext;
    public Query query;
    public View view;

    public abstract void onBind(QModel qModel);

    public void onUnBind() {
    }

    public final Fragment getFragment() {
        return this.fragment;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    public final boolean hasBind() {
        return this.hasBind;
    }

    public final boolean isQueryInitialized() {
        if (this.query != null) {
            return true;
        }
        return false;
    }

    public final boolean isViewInitialized() {
        if (this.view != null) {
            return true;
        }
        return false;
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
            onUnBind();
            this.hasBind = false;
        }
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

    public QFragmentPresenter(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    public final void bind(QModel qModel, View view, QUIManager qUIManager) {
        Intrinsics.checkNotNullParameter(view, "view");
        setView(view);
        setQContext(new QContext(view));
        getQContext().setFragment(this.fragment);
        if (qUIManager != null) {
            getQContext().setUiManager(qUIManager);
        }
        setQuery(new Query(view));
        onBind(qModel);
        this.hasBind = true;
    }
}
