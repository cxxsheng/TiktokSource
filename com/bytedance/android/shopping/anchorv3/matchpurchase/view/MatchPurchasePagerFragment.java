package com.bytedance.android.shopping.anchorv3.matchpurchase.view;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.android.ec.core.arch.viewmodel.FragmentViewModelLazyKt;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.shopping.anchorv3.matchpurchase.model.MatchPurchaseParams;
import com.bytedance.android.shopping.anchorv3.matchpurchase.module.MatchPurchaseGroupModule;
import com.bytedance.android.shopping.anchorv3.matchpurchase.viewmodel.MatchPurchaseGroupViewModel;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;

/* loaded from: classes53.dex */
public final class MatchPurchasePagerFragment extends AbsFragment implements QViewModelOwner {
    public static final /* synthetic */ int e = 0;
    public final Lazy c = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(MatchPurchaseGroupViewModel.class), new ALambdaS838S0100000_7((Function0) new ALambdaS838S0100000_7((Fragment) this, 196), 197), new ALambdaS838S0100000_7(this, 198));
    public final QUIManager d = new QUIManager();

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/shopping/anchorv3/matchpurchase/view/MatchPurchasePagerFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MatchPurchasePagerFragment";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() throws JSONException {
        this.d.unbind(MatchPurchaseGroupModule.class);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        Serializable serializable;
        super.onActivityCreated(bundle);
        MatchPurchaseParams matchPurchaseParams = null;
        this.d.bind(MatchPurchaseGroupModule.class, null);
        MatchPurchaseGroupViewModel matchPurchaseGroupViewModel = (MatchPurchaseGroupViewModel) this.c.getValue();
        Bundle arguments = getArguments();
        if (arguments != null) {
            serializable = arguments.getSerializable("match_purchase_param");
        } else {
            serializable = null;
        }
        if (serializable instanceof MatchPurchaseParams) {
            matchPurchaseParams = (MatchPurchaseParams) serializable;
        }
        matchPurchaseGroupViewModel.cl1(matchPurchaseParams);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Context contextPluginContext = PluginResourcesKt.pluginContext(contextRequireContext, true);
        View viewInflate = PluginResourcesKt.inflate(contextPluginContext, R.layout.__res_0x7f0d34d2, viewGroup, false);
        QUIManager qUIManager = this.d;
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        qUIManager.init(new MatchPurchaseGroupModule((ViewGroup) viewInflate, R.id.i1v), contextPluginContext, this);
        return this.d.rootView();
    }
}
