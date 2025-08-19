package com.bytedance.android.shopping.store.moments;

import X.C0NNL;
import X.C0NVU;
import X.C599500NWn;
import Y.AObjectS152S0100000_14;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.arch.viewmodel.FragmentViewModelLazyKt;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.hybrid.list.view.ECHybridListContainer;
import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater;
import com.bytedance.android.ec.store.shopping.paging.LoadStatus;
import com.bytedance.android.shopping.store.home.ECStoreModuleBinderFragment;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.hybrid.StoreTabConfig;
import com.bytedance.android.shopping.store.moments.dto.ECStoreMomentResponse;
import com.bytedance.android.shopping.store.moments.module.ECStoreMixTabModule;
import com.bytedance.android.shopping.store.moments.viewmodel.ECStoreMomentViewModel;
import com.bytedance.android.shopping.store.settings.ECShopABSettings;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import java.io.Serializable;
import java.util.Date;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes7.dex */
public final class ECStoreMixFragment extends ECStoreModuleBinderFragment implements QViewModelOwner {
    public static final /* synthetic */ int r = 0;
    public StoreTabConfig k;
    public final Lazy l = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(ECStoreMomentViewModel.class), new ALambdaS845S0100000_14(new ALambdaS845S0100000_14((Fragment) this, 483), (Function0<Unit>) 484), new ALambdaS845S0100000_14(this, 485));

    /* renamed from: m, reason: collision with root package name */
    public final QUIManager f7269m = new QUIManager();
    public View n;
    public ECStoreMomentResponse o;
    public String p;
    public ECHybridRecyclerView q;

    @Override // com.bytedance.android.shopping.store.home.ECStoreModuleBinderFragment, com.bytedance.android.shopping.store.tabkit.TabKitTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/shopping/store/moments/ECStoreMixFragment";
    }

    @Override // com.bytedance.android.shopping.store.home.ECStoreModuleBinderFragment, com.bytedance.android.shopping.store.tabkit.TabKitTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ECStoreMixFragment";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    @Override // com.bytedance.android.shopping.store.home.ECStoreModuleBinderFragment
    public final void BV() {
        this.f7269m.bind(ECStoreMixTabModule.class, null);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        String str = this.p;
        if (str != null) {
            C0NNL.LIZJ(str);
        }
    }

    @Override // com.bytedance.android.shopping.store.home.ECStoreModuleBinderFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        ECHybridRecyclerView eCHybridRecyclerView;
        super.onPause();
        ECShopABSettings.LIZ.getClass();
        if (ECShopABSettings.LJIIJJI() && (eCHybridRecyclerView = this.q) != null) {
            eCHybridRecyclerView.LJJJI();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        ECHybridRecyclerView eCHybridRecyclerView;
        super.onResume();
        ECShopABSettings.LIZ.getClass();
        if (ECShopABSettings.LJIIJJI() && AV() && (eCHybridRecyclerView = this.q) != null) {
            eCHybridRecyclerView.LJJJJL();
        }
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
        StoreTabConfig storeTabConfigLIZ;
        Serializable serializable;
        super.onCreate(bundle);
        ECStoreParam eCStoreParam = CV().f;
        C599500NWn c599500NWnLIZ = C0NVU.LIZ(Long.valueOf(eCStoreParam.getLifecycleMonitorId()));
        if (c599500NWnLIZ != null) {
            c599500NWnLIZ.LJJIFFI(this.k);
        }
        Bundle arguments = getArguments();
        ECStoreMomentResponse eCStoreMomentResponse = null;
        if (arguments != null) {
            string = arguments.getString("store_tab_config_key");
        } else {
            string = null;
        }
        this.p = string;
        if (string != null) {
            storeTabConfigLIZ = C0NNL.LIZ(string);
        } else {
            storeTabConfigLIZ = null;
        }
        this.k = storeTabConfigLIZ;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            serializable = arguments2.getSerializable("prefetch_data");
        } else {
            serializable = null;
        }
        if (serializable instanceof ECStoreMomentResponse) {
            eCStoreMomentResponse = (ECStoreMomentResponse) serializable;
        }
        this.o = eCStoreMomentResponse;
        ECStoreMomentViewModel eCStoreMomentViewModel = (ECStoreMomentViewModel) this.l.getValue();
        StoreTabConfig storeTabConfig = this.k;
        ECStoreMomentResponse eCStoreMomentResponse2 = this.o;
        eCStoreMomentViewModel.getClass();
        eCStoreMomentViewModel.c.setHybridListOpenTime(Long.valueOf(new Date().getTime()));
        eCStoreMomentViewModel.a = eCStoreParam;
        eCStoreMomentViewModel.b = storeTabConfig;
        eCStoreMomentViewModel.h = eCStoreMomentResponse2;
        eCStoreMomentViewModel.f7272m.setValue(LoadStatus.Initialize);
        eCStoreMomentViewModel.bindMonitorId(Long.valueOf(eCStoreParam.getLifecycleMonitorId()));
    }

    @Override // com.bytedance.android.shopping.store.tabkit.TabKitTabFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ECShopABSettings.LIZ.getClass();
        if (ECShopABSettings.LJIIJJI()) {
            this.q = ((ECHybridListContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.g_f_res_0x7f0a32b4)).getRecyclerView();
            uH().k.observe(getViewLifecycleOwner(), new AObjectS152S0100000_14(this, 245));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (this.n == null) {
            ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            View view$default = IAsyncInflater.DefaultImpls.getView$default(companion.get(contextRequireContext), R.layout.__res_0x7f0d0eb8, viewGroup, false, 4, null);
            if (CV().Dl1()) {
                view$default.setBackgroundColor(0);
            }
            ECStoreMixTabModule eCStoreMixTabModule = new ECStoreMixTabModule(CV(), view$default, this, this.k);
            this.f7269m.setFragment(this);
            QUIManager qUIManager = this.f7269m;
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            qUIManager.init((QUIModule) eCStoreMixTabModule, contextRequireContext2, true);
            this.n = this.f7269m.rootView();
        }
        return this.n;
    }
}
