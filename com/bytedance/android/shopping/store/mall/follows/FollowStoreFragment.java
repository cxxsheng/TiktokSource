package com.bytedance.android.shopping.store.mall.follows;

import X.C0NKF;
import X.C0NKI;
import X.C0NL9;
import X.C1254780ieH;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.BtmSDKWrapper;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageShowParams;
import com.bytedance.android.ec.core.arch.viewmodel.FragmentViewModelLazyKt;
import com.bytedance.android.ec.hybrid.card.event.ECEvent;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.store.shopping.paging.LoadStatus;
import com.bytedance.android.shopping.api.mall.multitab.IECMultiTabPage;
import com.bytedance.android.shopping.api.mall.multitab.RefreshType;
import com.bytedance.android.shopping.api.mall.multitab.SourceType;
import com.bytedance.android.shopping.store.mall.follows.apidata.FollowStoreApiDataCacheKey;
import com.bytedance.android.shopping.store.mall.follows.basic.BaseFollowStoreViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class FollowStoreFragment extends Fragment implements QViewModelOwner, IECMultiTabPage, SceneInterface {
    public static final /* synthetic */ int h = 0;
    public View e;
    public final Lazy c = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(C0NKF.class), new ALambdaS845S0100000_14(new ALambdaS845S0100000_14((Fragment) this, 471), (Function0<Unit>) 472), new ALambdaS845S0100000_14(this, 473));
    public final QUIManager d = new QUIManager();
    public boolean f = true;
    public boolean g = true;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/shopping/store/mall/follows/FollowStoreFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FollowStoreFragment";
    }

    @Override // com.bytedance.android.shopping.api.mall.multitab.IECMultiTabPage
    public final void updateMainPanelLayout(int i) {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() throws JSONException {
        super.onDestroy();
        this.d.unbind(FollowStoreModule.class);
    }

    public final C0NKF uV() {
        return (C0NKF) this.c.getValue();
    }

    public FollowStoreFragment() {
        C0NKI.LIZ();
    }

    @Override // com.bytedance.android.shopping.api.mall.multitab.IECMultiTabPage
    public final void onRefresh(RefreshType refreshType) {
        Intrinsics.checkNotNullParameter(refreshType, "refreshType");
        vV(true, false);
        BaseFollowStoreViewModel.el1(uV(), LoadStatus.Refresh, null, false, new ALambdaS898S0100000_14(this, 328), 6);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String string;
        String string2;
        String string3;
        String string4;
        Serializable serializable;
        Object objCreateFailure;
        String string5;
        super.onCreate(bundle);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Bundle arguments = getArguments();
        Long l = null;
        if (arguments != null) {
            string = arguments.getString("btm_key");
        } else {
            string = null;
        }
        String str = "";
        if (string == null) {
            string = "";
        }
        linkedHashMap.put("btm_key", string);
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string2 = arguments2.getString("previous_page")) == null) {
            string2 = "";
        }
        linkedHashMap.put("previous_page", string2);
        Bundle arguments3 = getArguments();
        if (arguments3 == null || (string3 = arguments3.getString("ecom_scene_id")) == null) {
            string3 = "";
        }
        linkedHashMap.put("ecom_scene_id", string3);
        Bundle arguments4 = getArguments();
        if (arguments4 == null || (string4 = arguments4.getString("app_theme")) == null) {
            string4 = "";
        }
        linkedHashMap.put("app_theme", string4);
        Bundle arguments5 = getArguments();
        if (arguments5 != null) {
            serializable = arguments5.getSerializable("skin_info");
        } else {
            serializable = null;
        }
        if ((serializable instanceof HashMap) && serializable != null) {
            linkedHashMap.put("skin_info", serializable);
        }
        Bundle arguments6 = getArguments();
        if (arguments6 != null) {
            long jLongValue = Long.valueOf(arguments6.getLong("multi_tab_open_time")).longValue();
            if (jLongValue > 0) {
                linkedHashMap.put("multi_tab_open_time", Long.valueOf(jLongValue));
            }
        }
        Bundle arguments7 = getArguments();
        if (arguments7 != null && (string5 = arguments7.getString("tab_id")) != null) {
            str = string5;
        }
        linkedHashMap.put("tab_id", str);
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("FollowStore");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init pageParams：");
        sb.append(linkedHashMap);
        eCLoggerTag.i(StringBuilderCache.release(sb));
        Object obj = linkedHashMap.get("btm_key");
        if (obj != null) {
            BtmSDKWrapper.INSTANCE.registerBtmPageOnCreate(this, obj.toString(), (String) null);
        }
        try {
            objCreateFailure = new JSONObject().put("page_name", "x_tab_follow_page");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.ma.fol2.fol64", "oc", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        uV().cl1(linkedHashMap, MapsKt__MapsKt.emptyMap(), (JSONObject) objCreateFailure, new FollowStoreApiDataCacheKey("first_feed_cache", "first_feed_cache_time", null));
        C0NL9 c0nl9 = uV().n;
        if (c0nl9 != null) {
            Object obj2 = linkedHashMap.get("multi_tab_open_time");
            if (obj2 instanceof Long) {
                l = (Long) obj2;
            }
            c0nl9.LIZIZ = l;
        }
    }

    public final void vV(boolean z, boolean z2) {
        String str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str2 = uV().j;
        Pair[] pairArr = new Pair[1];
        if (z) {
            str = "refresh_start";
        } else if (z2) {
            str = "refresh_success";
        } else {
            str = "refresh_failed";
        }
        pairArr[0] = TuplesKt.to("refresh_status", str);
        ECEventCenter.enqueueEvent(new ECEvent(jCurrentTimeMillis, "ec.shop.refresh", str2, MapsKt__MapsKt.mutableMapOf(pairArr), false, false));
    }

    @Override // com.bytedance.android.shopping.api.mall.multitab.IECMultiTabPage
    public final void onTabVisibilityChanged(boolean z, SourceType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (!isDetached() && getActivity() != null) {
            if (z) {
                if (this.f) {
                    C0NL9 c0nl9 = uV().n;
                    if (c0nl9 != null) {
                        c0nl9.LIZJ = Long.valueOf(System.currentTimeMillis());
                    }
                    BaseFollowStoreViewModel.el1(uV(), LoadStatus.Initialize, null, true, null, 10);
                    BtmSDK btmSDK = BtmSDK.INSTANCE;
                    PageShowParams pageShowParams = new PageShowParams();
                    pageShowParams.setReuse(true);
                    btmSDK.onPageShow((Fragment) this, (Boolean) null, pageShowParams);
                    this.f = false;
                    BtmItemBuilder btmItemBuilder = new BtmItemBuilder("", Boolean.FALSE);
                    btmItemBuilder.withBtmPage(this);
                    uV().doEventAction("xtab_follow_page_show", TuplesKt.to("entrance_location", "xtab_follow_page"), TuplesKt.to("previous_page", String.valueOf(((LinkedHashMap) uV().k).get("previous_page"))), TuplesKt.to("btm_id", btmSDK.obtainEventBtmParams(btmItemBuilder.build())));
                }
            } else if (this.g) {
                this.g = false;
                C0NL9 c0nl92 = uV().n;
                if (c0nl92 != null) {
                    c0nl92.LIZIZ();
                }
            }
            if (type == SourceType.SWITCH_BOTTOM_TAB) {
                uV().h.setValue(Boolean.valueOf(z));
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C1254780ieH.LIZIZ(this, super.onCreateView(inflater, viewGroup, bundle));
        if (this.e == null) {
            View viewInflate = LayoutInflater.from(requireContext()).inflate(R.layout.__res_0x7f0d0e51, (ViewGroup) null);
            Intrinsics.checkNotNull(viewInflate);
            FollowStoreModule followStoreModule = new FollowStoreModule(this, viewInflate);
            this.d.setFragment(this);
            QUIManager qUIManager = this.d;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            qUIManager.init((QUIModule) followStoreModule, contextRequireContext, true);
            this.e = this.d.rootView();
            this.d.bind(FollowStoreModule.class, null);
        }
        return this.e;
    }

    @Override // com.bytedance.android.shopping.api.mall.multitab.IECMultiTabPage
    public final void setMultiTabContext(Map<String, ? extends Object> params, boolean z, String str) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!isDetached() && getActivity() != null) {
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("FollowStore");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setMultiTabContext pageParams：");
            sb.append(params);
            eCLoggerTag.i(StringBuilderCache.release(sb));
            C0NKF c0nkfUV = uV();
            c0nkfUV.getClass();
            c0nkfUV.k.putAll(params);
            c0nkfUV.gl1();
            ECEventCenter.enqueueEvent(new ECEvent(System.currentTimeMillis(), "ec.shop.themeChange", uV().j, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("theme", ((LinkedHashMap) uV().k).get("app_theme")), TuplesKt.to("skin", ((LinkedHashMap) uV().k).get("skin_info"))), true, false));
            ECEventCenter.enqueueEvent(new ECEvent(System.currentTimeMillis(), "ec.updateGlobalProps", uV().j, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ec_extra", uV().Zk1())), false, false));
        }
    }
}
