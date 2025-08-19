package com.bytedance.ies.ugc.aweme.knowledge.base;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.dux.panel.BottomSheetDialog;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public abstract class BaseDialogFragment extends AppCompatDialogFragment implements QViewModelOwner, SceneInterface {
    public final Lazy uiManager$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS318S0000000_20.get$arr$(88));
    public final Lazy factory$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(87));

    public abstract int getLayoutId();

    public String getSceneFullName() {
        return "com/bytedance/ies/ugc/aweme/knowledge/base/BaseDialogFragment";
    }

    public String getSceneSimpleName() {
        return "BaseDialogFragment";
    }

    public int getStyle() {
        return R.style.__res_0x7f12033a;
    }

    public QModel qModel() {
        return null;
    }

    public abstract List<QUIModule> subModules();

    public List<Pair<Integer, QPresenter>> subPresenters() {
        return null;
    }

    /* loaded from: classes12.dex */
    public final class RootModule extends QUIModule {
        public final View a;
        public final /* synthetic */ BaseDialogFragment b;

        @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
        public final String moduleName() {
            return "BaseDialogFragment$RootModule";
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
        public RootModule(BaseDialogFragment baseDialogFragment, View root) {
            super(-1, null);
            Intrinsics.checkNotNullParameter(root, "root");
            this.b = baseDialogFragment;
            this.a = root;
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public ViewModelProvider.Factory getFactory() {
        return (ViewModelProvider.Factory) this.factory$delegate.getValue();
    }

    public final QUIManager getUiManager() {
        return (QUIManager) this.uiManager$delegate.getValue();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        getUiManager().unbind(RootModule.class);
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        return new BottomSheetDialog(requireContext(), getStyle());
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        getUiManager().bind(RootModule.class, qModel());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, getLayoutId(), viewGroup, false);
        QUIManager uiManager = getUiManager();
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        RootModule rootModule = new RootModule(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        uiManager.init(rootModule, contextRequireContext, this);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
