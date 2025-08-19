package com.bytedance.ies.ugc.aweme.learning.base;

import X.C10FU;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public abstract class BaseFeedQuickFragment extends C10FU implements QViewModelOwner {

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7723m = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS336S0000000_38.get$arr$(24));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(90));

    public abstract int getLayoutId();

    @Override // X.C10FU, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/ies/ugc/aweme/learning/base/BaseFeedQuickFragment";
    }

    @Override // X.C10FU, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseFeedQuickFragment";
    }

    @Override // X.C1B2O
    public boolean nf(boolean z) {
        return false;
    }

    public abstract List<QUIModule> subModules();

    public List<Pair<Integer, QPresenter>> subPresenters() {
        return null;
    }

    /* loaded from: classes12.dex */
    public final class RootModule extends QUIModule {
        public final View a;
        public final /* synthetic */ BaseFeedQuickFragment b;

        @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
        public final String moduleName() {
            return "BaseFeedQuickFragment$RootModule";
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
        public RootModule(BaseFeedQuickFragment baseFeedQuickFragment, View root) {
            super(-1, null);
            Intrinsics.checkNotNullParameter(root, "root");
            this.b = baseFeedQuickFragment;
            this.a = root;
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        return (ViewModelProvider.Factory) this.n.getValue();
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        ((QUIManager) this.f7723m.getValue()).unbind(RootModule.class);
        super.onDestroyView();
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        new Query(view);
        ((QUIManager) this.f7723m.getValue()).bind(RootModule.class, null);
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, getLayoutId(), viewGroup, false);
        QUIManager qUIManager = (QUIManager) this.f7723m.getValue();
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        RootModule rootModule = new RootModule(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        qUIManager.init(rootModule, contextRequireContext, this);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
