package com.bytedance.android.shopping.store.search.fragment;

import X.C598380NSf;
import X.InterfaceC598110NRe;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.android.ec.core.arch.viewmodel.FragmentViewModelLazyKt;
import com.bytedance.android.ec.core.data.Action;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.shopping.store.search.module.ShopSearchResultGroupModule;
import com.bytedance.android.shopping.store.search.router.ECShopSearchParam;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class ShopSearchResultListFragment extends Fragment implements QViewModelOwner, InterfaceC598110NRe, SceneInterface {
    public static final /* synthetic */ int f = 0;
    public final Lazy c = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(C598380NSf.class), new ALambdaS845S0100000_14(new ALambdaS845S0100000_14((Fragment) this, 506), (Function0<Unit>) 507), new ALambdaS845S0100000_14(this, 508));
    public final QUIManager d = new QUIManager();
    public boolean e;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/shopping/store/search/fragment/ShopSearchResultListFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ShopSearchResultListFragment";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() throws JSONException {
        super.onDestroy();
        this.d.unbind(ShopSearchResultGroupModule.class);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        uV().getClass();
    }

    public final C598380NSf uV() {
        return (C598380NSf) this.c.getValue();
    }

    @Override // X.InterfaceC598110NRe
    public final void bindModule() {
        if (this.e) {
            return;
        }
        this.e = true;
        this.d.bind(ShopSearchResultGroupModule.class, null);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (!isDetached() && getContext() != null && this.e) {
            uV().g.setValue(new Action<>(Boolean.TRUE));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Serializable serializable;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            serializable = arguments.getSerializable("store_param");
        } else {
            serializable = null;
        }
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.bytedance.android.shopping.store.search.router.ECShopSearchParam");
        ECShopSearchParam eCShopSearchParam = (ECShopSearchParam) serializable;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            arguments2.getBoolean("show_sort_bar", true);
        }
        uV().al1(eCShopSearchParam);
        uV().l = null;
        uV().getClass();
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (!isDetached() && getContext() != null && this.e) {
            uV().g.setValue(new Action<>(Boolean.valueOf(z)));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        bindModule();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        QUIManager qUIManager = this.d;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        View viewInflate = PluginResourcesKt.inflate(contextRequireContext, R.layout.__res_0x7f0d342e, viewGroup, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ShopSearchResultGroupModule shopSearchResultGroupModule = new ShopSearchResultGroupModule((ViewGroup) viewInflate);
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        qUIManager.init(shopSearchResultGroupModule, contextRequireContext2, this);
        return this.d.rootView();
    }
}
