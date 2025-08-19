package com.bytedance.android.shopping.store.home;

import X.AbstractC603220NeX;
import X.C0NU4;
import X.C0NYJ;
import X.C0NYL;
import X.C0NYP;
import X.C1E7K;
import X.C337620D5h;
import X.C598120NRf;
import X.C599530NWq;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.common.api.IECPendantStateListener;
import com.bytedance.android.ec.common.api.IECPendantStateService;
import com.bytedance.android.ec.core.arch.viewmodel.FragmentViewModelLazyKt;
import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import com.bytedance.android.ec.core.utils.debug.ECDebugContextRegistry;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.shopping.store.arch.ECStoreActivity;
import com.bytedance.android.shopping.store.home.module.ECShopRootModule;
import com.bytedance.android.shopping.store.home.preload.data.ECStoreDataFutureManager;
import com.bytedance.android.shopping.store.lifecycle.ShopEventListenCenter;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public abstract class ECStoreTabKitFragmentBase extends AbstractC603220NeX implements C1E7K {
    public static WeakReference<Function2<String, WindowManager, Unit>> p;
    public static WeakReference<Function1<String, Unit>> q;
    public Uri j;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7221m;
    public final Lazy h = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(ECStoreViewModel.class), new ALambdaS845S0100000_14(new ALambdaS845S0100000_14((Fragment) this, 362), (Function0<Unit>) 363), new ALambdaS845S0100000_14(this, 364));
    public final QUIManager k = new QUIManager();
    public final boolean n = true;
    public final float o = 375.0f;

    @Override // X.AbstractC603220NeX, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/shopping/store/home/ECStoreTabKitFragmentBase";
    }

    @Override // X.AbstractC603220NeX, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ECStoreTabKitFragmentBase";
    }

    @Override // X.C1E7K
    public final float getSizeInDp() {
        return this.o;
    }

    @Override // X.C1E7K
    public final boolean isBaseOnWidth() {
        return this.n;
    }

    @Override // X.AbstractC603220NeX, com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() throws JSONException {
        super.onDestroyView();
        this.k.unbind(ECShopRootModule.class);
    }

    public final ECStoreViewModel zV() {
        return (ECStoreViewModel) this.h.getValue();
    }

    @Override // X.AbstractC603220NeX, X.InterfaceC603750NfO
    public final void finish() {
        if (getActivity() instanceof ECStoreActivity) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        super.finish();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        IECPendantStateService iECPendantStateService;
        IECPendantStateListener pendantStateListener;
        super.onPause();
        Context context = getContext();
        if (context != null && (iECPendantStateService = (IECPendantStateService) ECSdk.INSTANCE.getService(IECPendantStateService.class)) != null && (pendantStateListener = iECPendantStateService.getPendantStateListener("XiguaPendant")) != null) {
            String userId = zV().f.getStoreAccountParam().getUserId();
            if (userId == null) {
                userId = "";
            }
            pendantStateListener.onHide(userId, context, "shop");
        }
    }

    public final boolean vV() {
        final boolean z;
        if (!ECAppInfoService.INSTANCE.isSaas()) {
            return true;
        }
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null && iAdapterService.isLiveServiceReady()) {
            z = true;
        } else {
            z = false;
        }
        new BaseMetricsEvent() { // from class: X.0Cwk
            @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
            public final void buildParams() {
                String str;
                if (z) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                InterfaceC330220CqH.LIZ.getClass();
                appendParam("live_plugin_has_init", str, C330200CqF.LIZIZ);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("saas_store_create_event");
            }
        }.post(null, null);
        if (z) {
            return true;
        }
        super.onCreate(null);
        finish();
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        Context context;
        IECPendantStateService iECPendantStateService;
        IECPendantStateListener pendantStateListener;
        super.onResume();
        if (C337620D5h.LIZJ(zV().f.getStoreAccountParam().getUserId()) && (context = getContext()) != null && (iECPendantStateService = (IECPendantStateService) ECSdk.INSTANCE.getService(IECPendantStateService.class)) != null && (pendantStateListener = iECPendantStateService.getPendantStateListener("XiguaPendant")) != null) {
            String userId = zV().f.getStoreAccountParam().getUserId();
            if (userId == null) {
                userId = "";
            }
            pendantStateListener.onShow(userId, context, "shop");
        }
        String str = zV().Q4;
        if (str != null) {
            zV().fl1(str);
        }
    }

    @Override // X.AbstractC603220NeX, androidx.fragment.app.Fragment
    public void onDestroy() {
        WeakReference<Function1<String, Unit>> weakReference;
        Function1<String, Unit> function1;
        IECPendantStateService iECPendantStateService;
        IECPendantStateListener pendantStateListener;
        super.onDestroy();
        Lazy<ECStoreDataFutureManager> lazy = ECStoreDataFutureManager.LJIIIIZZ;
        C599530NWq.LIZ().LIZJ();
        ECDebugContextRegistry.INSTANCE.unregister(this);
        Context context = getContext();
        if (context != null && (iECPendantStateService = (IECPendantStateService) ECSdk.INSTANCE.getService(IECPendantStateService.class)) != null && (pendantStateListener = iECPendantStateService.getPendantStateListener("XiguaPendant")) != null) {
            String userId = zV().f.getStoreAccountParam().getUserId();
            if (userId == null) {
                userId = "";
            }
            pendantStateListener.onDestroy(userId, context, "shop");
        }
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        if (!this.l && !zV().i) {
            fragmentActivityRequireActivity.overridePendingTransition(0, R.anim.__res_0x7f01012b);
        }
        if (fragmentActivityRequireActivity.isTaskRoot() && !zV().f.isCroppedStyle()) {
            ECRouterService.INSTANCE.openMainPage(fragmentActivityRequireActivity);
        }
        C0NYJ.LIZ.remove(Integer.valueOf(fragmentActivityRequireActivity.hashCode()));
        C0NYJ.LIZIZ.remove(Integer.valueOf(fragmentActivityRequireActivity.hashCode()));
        if (zV().f.getNeedShowMallBackView() && (weakReference = q) != null && (function1 = weakReference.get()) != null) {
            function1.invoke("topTabMall");
        }
        ShopEventListenCenter.LIZ.onDestroy();
    }

    @Override // X.AbstractC603220NeX
    public final void uV() {
        String str;
        C598120NRf c598120NRf = zV().W;
        if (c598120NRf != null && c598120NRf.LJII()) {
            zV().f7286X.setValue(Unit.INSTANCE);
            return;
        }
        if (!zV().i) {
            if (!this.f7221m) {
                ECStoreViewModel eCStoreViewModelZV = zV();
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                if (!C0NYL.LIZ(contextRequireContext, eCStoreViewModelZV, "slide")) {
                    this.f7221m = true;
                    return;
                }
            }
            C0NU4.LJ("click_return", "shop", "shop_window_ad", zV().ll1(), zV().F4);
            zV().p2.LIZLLL();
            ECStoreViewModel eCStoreViewModelZV2 = zV();
            Pair<String, String>[] pairArr = new Pair[4];
            pairArr[0] = TuplesKt.to("close_method", "slide");
            pairArr[1] = TuplesKt.to("btm_id", "a1.b6269.c0.d0");
            pairArr[2] = TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - zV().Q));
            if (Intrinsics.areEqual(zV().n.getValue(), Boolean.TRUE)) {
                str = Constants.PHONE_BRAND;
            } else {
                str = "0";
            }
            pairArr[3] = TuplesKt.to("shop_version", str);
            eCStoreViewModelZV2.doEventAction("close_store_page", pairArr);
            super.uV();
            return;
        }
        super.uV();
    }

    public final void wV() {
        BcmRawChain.Item item;
        BcmParams page;
        JSONObject jSONObject;
        JSONObject jSONObject2 = null;
        BcmRawChain bcmRawChainLIZ = BcmSDK.LIZ(PageFinder.via((Fragment) this), CollectionsKt__CollectionsJVMKt.listOf("live_guide_info"), 20);
        if (bcmRawChainLIZ != null && !bcmRawChainLIZ.getList().isEmpty()) {
            if (bcmRawChainLIZ.getList().size() >= 4 && Intrinsics.areEqual(xV(bcmRawChainLIZ.getList().get(1)), "a1.b8094.c0.d0") && Intrinsics.areEqual(xV(bcmRawChainLIZ.getList().get(2)), "a1.b0715.c0.d0") && Intrinsics.areEqual(xV(bcmRawChainLIZ.getList().get(3)), "a1128.b3295.c0.d0")) {
                item = bcmRawChainLIZ.getList().get(3);
            } else if (bcmRawChainLIZ.getList().size() >= 3 && Intrinsics.areEqual(xV(bcmRawChainLIZ.getList().get(1)), "a1.b8094.c0.d0") && Intrinsics.areEqual(xV(bcmRawChainLIZ.getList().get(2)), "a1128.b3295.c0.d0")) {
                item = bcmRawChainLIZ.getList().get(2);
            } else {
                return;
            }
            if (item != null) {
                try {
                    BcmRawChain.Item.Content content = item.getContent();
                    if (content != null && (page = content.getPage()) != null && (jSONObject = page.toJSONObject()) != null) {
                        FragmentActivity activity = getActivity();
                        if (activity != null) {
                            C0NYP.LIZ(activity, jSONObject);
                        }
                        jSONObject2 = jSONObject;
                    }
                    Result.m1866constructorimpl(jSONObject2);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.hom.ecs45", "gbciandaptenti", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
    }

    public static String xV(BcmRawChain.Item item) {
        if (BtmSDK.INSTANCE.removeBcmChainPageId()) {
            return BtmExtKt.getBtmABC0D0(item.getBtm());
        }
        return item.getPageId();
    }

    @Override // X.AbstractC603220NeX, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        FragmentActivity activity = getActivity();
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("entrance_info");
        } else {
            string = null;
        }
        JSONObject jSONObjectLJIJI = C337620D5h.LJIJI(string);
        if (jSONObjectLJIJI != null && activity != null) {
            C0NYJ.LIZ.put(Integer.valueOf(activity.hashCode()), jSONObjectLJIJI);
        }
    }

    public final void AV(View view, Map params) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(params, "params");
        BcmParams bcmParams = new BcmParams();
        for (Map.Entry entry : params.entrySet()) {
            bcmParams.put((String) entry.getKey(), entry.getValue());
        }
        BcmSDK.setPageParams(PageFinder.via(view), "page_show", bcmParams);
    }
}
