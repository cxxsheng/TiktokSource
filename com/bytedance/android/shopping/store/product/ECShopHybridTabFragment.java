package com.bytedance.android.shopping.store.product;

import X.C0NNL;
import X.C0NO8;
import X.C0NOA;
import X.C0NOK;
import X.C0NU4;
import X.C0NVU;
import X.C0NYP;
import X.C599500NWn;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.android.ec.core.arch.viewmodel.FragmentViewModelLazyKt;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater;
import com.bytedance.android.ec.store.product.holder.LayoutTypes;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductListResponseVO;
import com.bytedance.android.shopping.store.home.ECStoreModuleBinderFragment;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.hybrid.StoreTabConfig;
import com.bytedance.android.shopping.store.hybridproduct.ECShopHybridProductViewModel;
import com.bytedance.android.shopping.store.hybridproduct.ECShopHybridTabModule;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class ECShopHybridTabFragment extends ECStoreModuleBinderFragment implements QViewModelOwner {
    public static final /* synthetic */ int q = 0;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7273m;
    public StoreV2ProductListResponseVO n;
    public String p;
    public final Lazy k = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(ECShopHybridProductViewModel.class), new ALambdaS845S0100000_14(new ALambdaS845S0100000_14((Fragment) this, 490), (Function0<Unit>) 491), new ALambdaS845S0100000_14(this, 489));
    public final QUIManager l = new QUIManager();
    public final C0NOA o = new C0NOA();

    @Override // com.bytedance.android.shopping.store.home.ECStoreModuleBinderFragment, com.bytedance.android.shopping.store.tabkit.TabKitTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/shopping/store/product/ECShopHybridTabFragment";
    }

    @Override // com.bytedance.android.shopping.store.home.ECStoreModuleBinderFragment, com.bytedance.android.shopping.store.tabkit.TabKitTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ECShopHybridTabFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    @Override // com.bytedance.android.shopping.store.home.ECStoreModuleBinderFragment
    public final void BV() {
        this.l.bind(ECShopHybridTabModule.class, null);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() throws JSONException {
        super.onDestroy();
        this.l.unbind(ECShopHybridTabModule.class);
        String str = this.p;
        if (str != null) {
            C0NNL.LIZJ(str);
        }
    }

    @Override // com.bytedance.android.shopping.store.home.ECStoreModuleBinderFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        Map<String, Integer> map = CV().b2;
        this.k.getValue().getClass();
        map.put("products_hybrid", 0);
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
    public final void onCreate(Bundle bundle) throws JSONException {
        String string;
        String string2;
        StoreTabConfig storeTabConfigLIZ;
        Integer layoutType;
        Integer forceProductLayout;
        String str;
        super.onCreate(bundle);
        if (getContext() == null) {
            return;
        }
        ECStoreParam eCStoreParam = CV().f;
        Bundle arguments = getArguments();
        String strLJ = null;
        if (arguments != null) {
            string = arguments.getString("ecom_entrance_form");
        } else {
            string = null;
        }
        if (!StringUtilsKt.isNonNullOrEmpty(string)) {
            string = null;
        }
        if (string != null) {
            ECShopHybridProductViewModel eCShopHybridProductViewModel = (ECShopHybridProductViewModel) this.k.getValue();
            eCShopHybridProductViewModel.getClass();
            eCShopHybridProductViewModel.f7258t = string;
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string2 = arguments2.getString("store_tab_config_key");
        } else {
            string2 = null;
        }
        this.p = string2;
        if (string2 != null) {
            storeTabConfigLIZ = C0NNL.LIZ(string2);
        } else {
            storeTabConfigLIZ = null;
        }
        CV().h.LIZLLL = storeTabConfigLIZ;
        C599500NWn c599500NWnLIZ = C0NVU.LIZ(Long.valueOf(eCStoreParam.getLifecycleMonitorId()));
        if (c599500NWnLIZ != null) {
            c599500NWnLIZ.LJJIFFI(storeTabConfigLIZ);
        }
        if (this.o != null) {
            C0NOK c0nok = CV().h;
            StoreV2ProductListResponseVO storeV2ProductListResponseVO = this.n;
            if (storeV2ProductListResponseVO != null) {
                layoutType = storeV2ProductListResponseVO.getLayoutType();
            } else {
                layoutType = null;
            }
            StoreV2ProductListResponseVO storeV2ProductListResponseVO2 = this.n;
            if (storeV2ProductListResponseVO2 != null) {
                forceProductLayout = storeV2ProductListResponseVO2.getForceProductLayout();
            } else {
                forceProductLayout = null;
            }
            LayoutTypes layoutTypesLIZJ = C0NU4.LIZJ(layoutType, forceProductLayout);
            c0nok.getClass();
            Intrinsics.checkNotNullParameter(layoutTypesLIZJ, "<set-?>");
            c0nok.LJFF = layoutTypesLIZJ;
            ECShopHybridProductViewModel eCShopHybridProductViewModel2 = (ECShopHybridProductViewModel) this.k.getValue();
            StoreV2ProductListResponseVO storeV2ProductListResponseVO3 = this.n;
            FragmentActivity activity = getActivity();
            if (activity != null) {
                strLJ = C0NYP.LJ(activity);
            }
            if (Intrinsics.areEqual(CV().n.getValue(), Boolean.TRUE)) {
                str = Constants.PHONE_BRAND;
            } else {
                str = "0";
            }
            eCShopHybridProductViewModel2.cl1(eCStoreParam, storeV2ProductListResponseVO3, storeTabConfigLIZ, strLJ, str, getContext());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (!this.f7273m) {
            ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            View view$default = IAsyncInflater.DefaultImpls.getView$default(companion.get(contextRequireContext), R.layout.__res_0x7f0d342d, viewGroup, false, 4, null);
            Intrinsics.checkNotNull(view$default, "null cannot be cast to non-null type android.view.ViewGroup");
            QUIManager qUIManager = this.l;
            ECShopHybridTabModule eCShopHybridTabModule = new ECShopHybridTabModule(CV(), (ViewGroup) view$default, this);
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            C0NO8.LIZ(qUIManager, eCShopHybridTabModule, contextRequireContext2, this);
            this.f7273m = true;
        }
        return this.l.rootView();
    }
}
