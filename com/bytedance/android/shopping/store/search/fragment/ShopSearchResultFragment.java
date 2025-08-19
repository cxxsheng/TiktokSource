package com.bytedance.android.shopping.store.search.fragment;

import X.C0E4T;
import X.C0NO8;
import X.C598790NTu;
import X.C851740XMr;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.android.btm.api.BtmSDKWrapper;
import com.bytedance.android.ec.core.arch.viewmodel.FragmentViewModelLazyKt;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.shopping.store.search.module.ShopSearchResultContentModule;
import com.bytedance.android.shopping.store.search.router.ECShopSearchParam;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.vivo.push.BuildConfig;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class ShopSearchResultFragment extends Fragment implements QViewModelOwner, SceneInterface {
    public static final /* synthetic */ int e = 0;
    public final QUIManager c = new QUIManager();
    public final Lazy d = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(C598790NTu.class), new ALambdaS845S0100000_14(new ALambdaS845S0100000_14((Fragment) this, 503), (Function0<Unit>) BuildConfig.VERSION_CODE), new ALambdaS845S0100000_14(this, 505));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/shopping/store/search/fragment/ShopSearchResultFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ShopSearchResultFragment";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() throws JSONException {
        super.onDestroy();
        this.c.unbind(ShopSearchResultContentModule.class);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        this.d.getValue().getClass();
        SystemClock.elapsedRealtime();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.app.Activity");
        C851740XMr.LJI(activity);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        this.d.getValue().getClass();
        C598790NTu c598790NTu = (C598790NTu) this.d.getValue();
        c598790NTu.getClass();
        c598790NTu.b = SystemClock.elapsedRealtime();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        BtmSDKWrapper btmSDKWrapper = BtmSDKWrapper.INSTANCE;
        Bundle arguments = getArguments();
        Serializable serializable = null;
        if (arguments != null) {
            string = arguments.getString("source_btm_token");
        } else {
            string = null;
        }
        btmSDKWrapper.registerBtmPageOnCreate(this, "a1.b7881", string);
        C598790NTu c598790NTu = (C598790NTu) this.d.getValue();
        Bundle arguments2 = getArguments();
        c598790NTu.getClass();
        if (arguments2 != null) {
            serializable = arguments2.getSerializable("search_param");
        }
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.bytedance.android.shopping.store.search.router.ECShopSearchParam");
        ECShopSearchParam eCShopSearchParam = (ECShopSearchParam) serializable;
        Intrinsics.checkNotNullParameter(eCShopSearchParam, "<set-?>");
        c598790NTu.a = eCShopSearchParam;
        c598790NTu.d = arguments2.getBoolean("is_from_search_activity");
        String string2 = arguments2.getString("uri");
        if (string2 == null) {
            string2 = "";
        }
        c598790NTu.e = Uri.parse(string2);
        C0E4T.LIZIZ("ec_perf_duration_shop_search_result");
        C0E4T.LIZ(System.currentTimeMillis(), "ec_perf_duration_shop_search_result", "initial");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.c.bind(ShopSearchResultContentModule.class, null);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        View viewInflate = PluginResourcesKt.inflate(contextRequireContext, R.layout.__res_0x7f0d0f3c, null, false);
        QUIManager qUIManager = this.c;
        ShopSearchResultContentModule shopSearchResultContentModule = new ShopSearchResultContentModule(this, viewInflate);
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        C0NO8.LIZ(qUIManager, shopSearchResultContentModule, contextRequireContext2, this);
        return this.c.rootView();
    }
}
