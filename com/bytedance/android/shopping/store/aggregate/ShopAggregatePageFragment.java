package com.bytedance.android.shopping.store.aggregate;

import X.C0NYP;
import X.InterfaceC598110NRe;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.android.btm.api.BtmSDKWrapper;
import com.bytedance.android.ec.core.arch.viewmodel.FragmentViewModelLazyKt;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.shopping.store.aggregate.module.StoreAggregatePageProductGroupModule;
import com.bytedance.android.shopping.store.aggregate.viewmodel.ShopAggregatePageProductViewModel;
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
public final class ShopAggregatePageFragment extends Fragment implements QViewModelOwner, InterfaceC598110NRe, SceneInterface {
    public static final /* synthetic */ int f = 0;
    public final Lazy c = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(ShopAggregatePageProductViewModel.class), new ALambdaS845S0100000_14(new ALambdaS845S0100000_14((Fragment) this, 350), (Function0<Unit>) 351), new ALambdaS845S0100000_14(this, 352));
    public final QUIManager d;
    public boolean e;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/shopping/store/aggregate/ShopAggregatePageFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ShopAggregatePageFragment";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() throws JSONException {
        super.onDestroy();
        this.d.unbind(StoreAggregatePageProductGroupModule.class);
    }

    @Override // X.InterfaceC598110NRe
    public final void bindModule() {
        if (this.e) {
            return;
        }
        this.e = true;
        this.d.bind(StoreAggregatePageProductGroupModule.class, null);
    }

    public ShopAggregatePageFragment() {
        BtmSDKWrapper.INSTANCE.registerPageClass(ShopAggregatePageFragment.class, "a1.b80255", true);
        this.d = new QUIManager();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Serializable serializable;
        ShopAggregateParam shopAggregateParam;
        String str;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String strLJ = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("store_param");
        } else {
            serializable = null;
        }
        if ((serializable instanceof ShopAggregateParam) && (shopAggregateParam = (ShopAggregateParam) serializable) != null) {
            BtmSDKWrapper btmSDKWrapper = BtmSDKWrapper.INSTANCE;
            String pageType = shopAggregateParam.getPageType();
            if (Intrinsics.areEqual(pageType, AggregatePageTypes.LIVE_STORE.getType())) {
                str = "a1.b80255";
            } else if (Intrinsics.areEqual(pageType, AggregatePageTypes.CLASSIFICATION.getType())) {
                str = "a1.b56317";
            } else {
                Intrinsics.areEqual(pageType, AggregatePageTypes.FULL_DISCOUNT.getType());
                str = "a1.b741019";
            }
            btmSDKWrapper.registerBtmPageOnCreate(this, str, shopAggregateParam.getSourceBtmToken());
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                arguments2.getBoolean("show_sort_bar", true);
            }
            ShopAggregatePageProductViewModel shopAggregatePageProductViewModel = (ShopAggregatePageProductViewModel) this.c.getValue();
            FragmentActivity activity = getActivity();
            if (activity != null) {
                strLJ = C0NYP.LJ(activity);
            }
            shopAggregatePageProductViewModel.al1(shopAggregateParam, strLJ);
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
        View viewInflate = PluginResourcesKt.inflate(contextRequireContext, R.layout.__res_0x7f0d0f40, viewGroup, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        StoreAggregatePageProductGroupModule storeAggregatePageProductGroupModule = new StoreAggregatePageProductGroupModule((ViewGroup) viewInflate, ((ShopAggregatePageProductViewModel) this.c.getValue()).Zk1().getPageType());
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        qUIManager.init(storeAggregatePageProductGroupModule, contextRequireContext2, this);
        return this.d.rootView();
    }
}
