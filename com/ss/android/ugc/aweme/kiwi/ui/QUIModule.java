package com.ss.android.ugc.aweme.kiwi.ui;

import X.C1672170tVU;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public abstract class QUIModule {
    public boolean isChildOnly;
    public QModel model;
    public final ViewGroup.LayoutParams params;
    public QUIModule parent;
    public final int parentId;
    public boolean pendingBind;
    public QIPresenter presenter;
    public List<? extends QUIModule> subModules;
    public QUIManager uiManager;
    public final Lazy uiModuleKey$delegate;
    public View view;
    public boolean viewCreated;
    public int visibility;

    public boolean asyncUIOperated() {
        return false;
    }

    public String groupId() {
        return "";
    }

    public boolean handleVisibility(int i) {
        return false;
    }

    public void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public boolean isOnly(QModel qModel) {
        return false;
    }

    public abstract View onCreateView(Context context, ViewGroup viewGroup);

    public void onViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public abstract QIPresenter presenter();

    public List<QUIModule> subModules() {
        return null;
    }

    public int visibility(QModel qModel) {
        return 0;
    }

    public final QModel getModel$kiwi_release() {
        return this.model;
    }

    public final ViewGroup.LayoutParams getParams$kiwi_release() {
        return this.params;
    }

    public final QUIModule getParent() {
        return this.parent;
    }

    public final int getParentId$kiwi_release() {
        return this.parentId;
    }

    public final boolean getPendingBind$kiwi_release() {
        return this.pendingBind;
    }

    public final QIPresenter getPresenter$kiwi_release() {
        return this.presenter;
    }

    public final List<QUIModule> getSubModules() {
        return this.subModules;
    }

    public final View getView() {
        return this.view;
    }

    public final boolean getViewCreated$kiwi_release() {
        return this.viewCreated;
    }

    public final int getVisibility$kiwi_release() {
        return this.visibility;
    }

    public final boolean isChildOnly$kiwi_release() {
        return this.isChildOnly;
    }

    public String getModuleKey() {
        return getUiModuleKey();
    }

    private final String getUiModuleKey() {
        return (String) this.uiModuleKey$delegate.getValue();
    }

    public final QUIManager getUiManager() {
        QUIManager qUIManager = this.uiManager;
        if (qUIManager != null) {
            return qUIManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("uiManager");
        return null;
    }

    public String moduleName() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public QUIModule() {
        this(-1, null);
    }

    public final void setChildOnly$kiwi_release(boolean z) {
        this.isChildOnly = z;
    }

    public final void setModel$kiwi_release(QModel qModel) {
        this.model = qModel;
    }

    public final void setParent(QUIModule qUIModule) {
        this.parent = qUIModule;
    }

    public final void setPendingBind$kiwi_release(boolean z) {
        this.pendingBind = z;
    }

    public final void setPresenter$kiwi_release(QIPresenter qIPresenter) {
        this.presenter = qIPresenter;
    }

    public final void setSubModules(List<? extends QUIModule> list) {
        this.subModules = list;
    }

    public final void setView(View view) {
        this.view = view;
    }

    public final void setViewCreated$kiwi_release(boolean z) {
        this.viewCreated = z;
    }

    public final void setVisibility$kiwi_release(int i) {
        this.visibility = i;
    }

    public QUIModule(int i) {
        this(i, null);
    }

    public final void setUiManager(QUIManager qUIManager) {
        Intrinsics.checkNotNullParameter(qUIManager, "<set-?>");
        this.uiManager = qUIManager;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public QUIModule(ViewGroup.LayoutParams params) {
        this(-1, params);
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public QUIAction handleConflict(ArrayList<QUIModule> conflictModule, QModel qModel) {
        Intrinsics.checkNotNullParameter(conflictModule, "conflictModule");
        return QUIAction.NONE;
    }

    public QUIModule(int i, ViewGroup.LayoutParams layoutParams) {
        this.parentId = i;
        this.params = layoutParams;
        this.uiModuleKey$delegate = LazyKt__LazyJVMKt.lazy(new Function0<String>() { // from class: com.ss.android.ugc.aweme.kiwi.ui.QUIModule$uiModuleKey$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.this$0.getClass().getSimpleName());
                sb.append('_');
                sb.append(this.this$0.hashCode());
                return StringBuilderCache.release(sb);
            }
        });
    }

    public final void init(Context context, QUIManager uiManager, QUIModule qUIModule) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        C1672170tVU.LIZJ(new ALambdaS558S0200000_33(uiManager, this, 47));
        setUiManager(uiManager);
        this.parent = qUIModule;
        init(context);
        this.presenter = presenter();
        this.subModules = subModules();
    }

    public static /* synthetic */ int visibility$default(QUIModule qUIModule, QModel qModel, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                qModel = null;
            }
            return qUIModule.visibility(qModel);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: visibility");
    }
}
