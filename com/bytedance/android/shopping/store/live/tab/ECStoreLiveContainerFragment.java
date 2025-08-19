package com.bytedance.android.shopping.store.live.tab;

import X.C0NNL;
import X.C0NVU;
import X.C599500NWn;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.android.ec.core.arch.viewmodel.FragmentViewModelLazyKt;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater;
import com.bytedance.android.shopping.store.home.ECStoreModuleBinderFragment;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.hybrid.StoreTabConfig;
import com.bytedance.android.shopping.store.live.viewmodel.ECShopLiveTabViewModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class ECStoreLiveContainerFragment extends ECStoreModuleBinderFragment implements QViewModelOwner {
    public static final /* synthetic */ int q = 0;
    public StoreTabConfig k;
    public final Lazy l = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(ECShopLiveTabViewModel.class), new ALambdaS845S0100000_14(new ALambdaS845S0100000_14((Fragment) this, 467), (Function0<Unit>) 468), new ALambdaS845S0100000_14(this, 469));

    /* renamed from: m, reason: collision with root package name */
    public final QUIManager f7267m = new QUIManager();
    public View n;
    public int o;
    public String p;

    @Override // com.bytedance.android.shopping.store.home.ECStoreModuleBinderFragment, com.bytedance.android.shopping.store.tabkit.TabKitTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/shopping/store/live/tab/ECStoreLiveContainerFragment";
    }

    @Override // com.bytedance.android.shopping.store.home.ECStoreModuleBinderFragment, com.bytedance.android.shopping.store.tabkit.TabKitTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ECStoreLiveContainerFragment";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    @Override // com.bytedance.android.shopping.store.home.ECStoreModuleBinderFragment
    public final void BV() {
        this.f7267m.bind(ECStoreLiveTabModule.class, null);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        String str = this.p;
        if (str != null) {
            C0NNL.LIZJ(str);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() throws JSONException {
        super.onDestroyView();
        this.f7267m.unbind(ECStoreLiveTabModule.class);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Bundle arguments = getArguments();
        if (arguments != null && !arguments.getBoolean("auto_bind_module", true)) {
            return;
        }
        bindModule();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        ECStoreParam eCStoreParam = CV().f;
        C599500NWn c599500NWnLIZ = C0NVU.LIZ(Long.valueOf(eCStoreParam.getLifecycleMonitorId()));
        if (c599500NWnLIZ != null) {
            c599500NWnLIZ.LJJIFFI(this.k);
        }
        Bundle arguments = getArguments();
        StoreTabConfig storeTabConfigLIZ = null;
        if (arguments != null) {
            string = arguments.getString("store_tab_config_key");
        } else {
            string = null;
        }
        this.p = string;
        if (string != null) {
            storeTabConfigLIZ = C0NNL.LIZ(string);
        }
        this.k = storeTabConfigLIZ;
        Bundle arguments2 = getArguments();
        int i = 0;
        if (arguments2 != null) {
            i = arguments2.getInt("tab_param_bottom_bar_height", 0);
        }
        this.o = i;
        ((ECShopLiveTabViewModel) this.l.getValue()).al1(eCStoreParam, eCStoreParam.getEntranceInfo(), this.k);
        ((ECShopLiveTabViewModel) this.l.getValue()).i = this.o;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (this.n == null) {
            ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            View view$default = IAsyncInflater.DefaultImpls.getView$default(companion.get(contextRequireContext), R.layout.__res_0x7f0d0eb6, viewGroup, false, 4, null);
            if (CV().Dl1()) {
                view$default.setBackgroundColor(0);
            }
            ECStoreLiveTabModule eCStoreLiveTabModule = new ECStoreLiveTabModule(CV(), (ECShopLiveTabViewModel) this.l.getValue(), view$default, this, this.k);
            this.f7267m.setFragment(this);
            QUIManager qUIManager = this.f7267m;
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            qUIManager.init((QUIModule) eCStoreLiveTabModule, contextRequireContext2, true);
            this.n = this.f7267m.rootView();
        }
        return this.n;
    }
}
