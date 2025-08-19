package com.ss.android.ugc.aweme.feed.danmaku.presenter;

import X.C0XAH;
import X.C0XAI;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.experiment.QContextLifecycleLeakFix;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuQModelCovert;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes14.dex */
public final class DanProxyPresenter extends QPresenter {
    public static final Lazy<Map<Class<? extends QModel>, IDanmakuQModelCovert<? super QModel>>> d = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(300));
    public final Function0<List<QUIModule>> a;
    public final Function0<QIPresenter> b;
    public final Lazy c;

    public static final class RootModule extends QUIModule {
        public final View a;
        public final List<QUIModule> b;
        public final QIPresenter c;

        @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
        public final String moduleName() {
            return "DanProxyPresenter$RootModule";
        }

        @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
        public final QIPresenter presenter() {
            return this.c;
        }

        @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
        public final List<QUIModule> subModules() {
            return this.b;
        }

        @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
        public final View onCreateView(Context context, ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(context, "context");
            return this.a;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RootModule(View mParent, List<? extends QUIModule> list, QIPresenter qIPresenter) {
            super(-1, null);
            Intrinsics.checkNotNullParameter(mParent, "mParent");
            this.a = mParent;
            this.b = list;
            this.c = qIPresenter;
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() throws JSONException {
        ((QUIManager) this.c.getValue()).unbind(RootModule.class);
    }

    public DanProxyPresenter(Function0 subModuleProvider) {
        Intrinsics.checkNotNullParameter(subModuleProvider, "subModuleProvider");
        this.a = subModuleProvider;
        this.b = null;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 330));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        IDanmakuQModelCovert<? super QModel> iDanmakuQModelCovert;
        C0XAI c0xaiLIZ;
        if (getQContext().getFragment() == null) {
            getQContext().setFragment(getQContext().getUiManager().getFragment());
        }
        if (qModel != null && (iDanmakuQModelCovert = d.getValue().get(qModel.getClass())) != null && (c0xaiLIZ = iDanmakuQModelCovert.LIZ(getQContext(), qModel)) != null) {
            Lazy lazy = QContextLifecycleLeakFix.LIZ;
            if ((((Number) lazy.getValue()).intValue() == 1 || ((Number) lazy.getValue()).intValue() == 2) && c0xaiLIZ.LJJLIL() != null) {
                ((QUIManager) this.c.getValue()).setFragment(c0xaiLIZ.LJJLIL());
            }
            ((QUIManager) this.c.getValue()).bind(RootModule.class, new C0XAH(c0xaiLIZ));
        }
    }
}
