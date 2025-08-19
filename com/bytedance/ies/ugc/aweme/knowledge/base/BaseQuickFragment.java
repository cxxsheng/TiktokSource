package com.bytedance.ies.ugc.aweme.knowledge.base;

import X.C1075160dyZ;
import Y.ACallableS19S0100100_38;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModelProvider;
import bolts.Task;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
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
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public abstract class BaseQuickFragment extends CommonPageFragment implements Disposable, QViewModelOwner {
    public final /* synthetic */ C1075160dyZ c = new C1075160dyZ();
    public final Lazy d = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS336S0000000_38.get$arr$(23));
    public long e = -1;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(89));

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.c.dispose();
    }

    public abstract int getLayoutId();

    @Override // com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/ies/ugc/aweme/knowledge/base/BaseQuickFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseQuickFragment";
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.c.isDisposed();
    }

    public abstract List<QUIModule> subModules();

    public List<Pair<Integer, QPresenter>> subPresenters() {
        return null;
    }

    public void uV(long j) {
    }

    /* loaded from: classes12.dex */
    public final class RootModule extends QUIModule {
        public final View a;
        public final /* synthetic */ BaseQuickFragment b;

        @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
        public final String moduleName() {
            return "BaseQuickFragment$RootModule";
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
        public RootModule(BaseQuickFragment baseQuickFragment, View root) {
            super(-1, null);
            Intrinsics.checkNotNullParameter(root, "root");
            this.b = baseQuickFragment;
            this.a = root;
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onDetach() {
        dispose();
        super.onDetach();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        wV();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        vV();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        return (ViewModelProvider.Factory) this.f.getValue();
    }

    public void vV() {
        if (this.e == -1) {
            this.e = System.currentTimeMillis();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        ((QUIManager) this.d.getValue()).unbind(RootModule.class);
        super.onDestroyView();
    }

    public final void wV() {
        if (this.e != -1) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.e;
            if (jCurrentTimeMillis > 0) {
                Task.callInBackground(new ACallableS19S0100100_38(this, jCurrentTimeMillis, 0));
            }
            this.e = -1L;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        new Query(view);
        ((QUIManager) this.d.getValue()).bind(RootModule.class, null);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, getLayoutId(), viewGroup, false);
        QUIManager qUIManager = (QUIManager) this.d.getValue();
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        RootModule rootModule = new RootModule(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        qUIManager.init(rootModule, contextRequireContext, this);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
