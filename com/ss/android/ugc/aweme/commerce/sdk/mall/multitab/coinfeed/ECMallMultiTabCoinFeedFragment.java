package com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.coinfeed;

import X.C1690660tzJ;
import X.C1B2O;
import X.C594740NEf;
import X.InterfaceC594700NEb;
import X.InterfaceC594710NEc;
import X.InterfaceC594720NEd;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.BtmSDKWrapper;
import com.bytedance.android.shopping.api.mall.multitab.EzMallMultiTab;
import com.bytedance.android.shopping.api.mall.multitab.IECMultiTabPage;
import com.bytedance.android.shopping.api.mall.multitab.RefreshType;
import com.bytedance.android.shopping.api.mall.multitab.SourceType;
import com.bytedance.commerce.base.viewmodel.ViewModelLazy;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.coinfeed.module.MultiCoinFeedTabRootUIModule;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public final class ECMallMultiTabCoinFeedFragment extends Fragment implements IECMultiTabPage, QViewModelOwner, SceneInterface {
    public static final /* synthetic */ int e = 0;
    public final QUIManager c = new QUIManager();
    public final ViewModelLazy d = new ViewModelLazy(Reflection.getOrCreateKotlinClass(C594740NEf.class), new ALambdaS845S0100000_14(new ALambdaS845S0100000_14((Fragment) this, 894), (Function0<Unit>) 895), new ALambdaS845S0100000_14(this, 896));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/commerce/sdk/mall/multitab/coinfeed/ECMallMultiTabCoinFeedFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ECMallMultiTabCoinFeedFragment";
    }

    @Override // com.bytedance.android.shopping.api.mall.multitab.IECMultiTabPage
    public final void updateMainPanelLayout(int i) {
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    public final C594740NEf uV() {
        return (C594740NEf) this.d.getValue();
    }

    @Override // com.bytedance.android.shopping.api.mall.multitab.IECMultiTabPage
    public final void onRefresh(RefreshType refreshType) {
        Intrinsics.checkNotNullParameter(refreshType, "refreshType");
        EzMallMultiTab.INSTANCE.getClass();
        InterfaceC594710NEc interfaceC594710NEcLIZLLL = EzMallMultiTab.LIZLLL();
        if (interfaceC594710NEcLIZLLL != null) {
            interfaceC594710NEcLIZLLL.jC();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Set<String> setKeySet;
        Object obj;
        Long lValueOf;
        Bundle arguments = getArguments();
        if (arguments != null && (lValueOf = Long.valueOf(arguments.getLong("multi_tab_open_time"))) != null && (lValueOf.longValue() != 0 || (lValueOf = Long.valueOf(System.currentTimeMillis())) != null)) {
            lValueOf.longValue();
            uV().e.LIZ = lValueOf.longValue();
        }
        super.onCreate(bundle);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Bundle arguments2 = getArguments();
        if (arguments2 != null && (setKeySet = arguments2.keySet()) != null) {
            for (String str : setKeySet) {
                Bundle arguments3 = getArguments();
                if (arguments3 != null && (obj = arguments3.get(str)) != null) {
                    Intrinsics.checkNotNull(str);
                    linkedHashMap.put(str, obj);
                }
            }
        }
        C594740NEf c594740NEfUV = uV();
        c594740NEfUV.getClass();
        ((LinkedHashMap) c594740NEfUV.a).clear();
        c594740NEfUV.a.putAll(linkedHashMap);
        Object obj2 = linkedHashMap.get("btm_key");
        if (obj2 != null) {
            BtmSDKWrapper.INSTANCE.registerBtmPageOnCreate(this, obj2.toString(), (String) null);
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.multitab.IECMultiTabPage
    public final void onTabVisibilityChanged(boolean z, SourceType type) {
        boolean z2;
        C1B2O c1b2o;
        InterfaceC594720NEd interfaceC594720NEdLIZJ;
        String str;
        Map mapMutableMapOf;
        Intrinsics.checkNotNullParameter(type, "type");
        if (!isDetached() && getActivity() != null) {
            EzMallMultiTab.INSTANCE.getClass();
            InterfaceC594720NEd interfaceC594720NEdLIZJ2 = EzMallMultiTab.LIZJ();
            if (interfaceC594720NEdLIZJ2 != null) {
                interfaceC594720NEdLIZJ2.pd(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("visible", Integer.valueOf(z ? 1 : 0)), TuplesKt.to("source", "page")), "ecom.marketing.event.pageVisibilityChange");
            }
            InterfaceC594700NEb interfaceC594700NEbLIZIZ = EzMallMultiTab.LIZIZ();
            if (interfaceC594700NEbLIZIZ != null && interfaceC594700NEbLIZIZ.PA()) {
                z2 = true;
            } else {
                z2 = false;
            }
            Fragment fragmentU2 = null;
            if (z2 && (interfaceC594720NEdLIZJ = EzMallMultiTab.LIZJ()) != null) {
                if (z) {
                    str = "ecom.marketing.event.scrollStart";
                    mapMutableMapOf = null;
                } else {
                    str = "ecom.marketing.event.scrollStop";
                    mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("type", "page"));
                }
                interfaceC594720NEdLIZJ.pd(mapMutableMapOf, str);
            }
            if (type == SourceType.SWITCH_TOP_TAB_SLIDE || type == SourceType.SWITCH_TOP_TAB_TAP) {
                InterfaceC594710NEc interfaceC594710NEcLIZLLL = EzMallMultiTab.LIZLLL();
                if (interfaceC594710NEcLIZLLL != null) {
                    fragmentU2 = interfaceC594710NEcLIZLLL.u2();
                }
                if ((fragmentU2 instanceof FullScreenFeedFragment) && (c1b2o = (C1B2O) fragmentU2) != null) {
                    if (z) {
                        c1b2o.setUserVisibleHint(true);
                        c1b2o.handlePageResume(true);
                        C1690660tzJ c1690660tzJ = new C1690660tzJ(1, 2, 0);
                        boolean zPush = SceneContextTracker.push(c1b2o, "handleResumeP", "fragment");
                        c1b2o.handleResumeP(c1690660tzJ);
                        SceneContextTracker.pop(zPush);
                        return;
                    }
                    c1b2o.setUserVisibleHint(false);
                    c1b2o.handlePageStop(true);
                    C1690660tzJ c1690660tzJ2 = new C1690660tzJ(1, 2, 0);
                    boolean zPush2 = SceneContextTracker.push(c1b2o, "handlePauseP", "fragment");
                    c1b2o.handlePauseP(c1690660tzJ2);
                    SceneContextTracker.pop(zPush2);
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0742, viewGroup, false);
        QUIManager qUIManager = this.c;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        MultiCoinFeedTabRootUIModule multiCoinFeedTabRootUIModule = new MultiCoinFeedTabRootUIModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        qUIManager.init(multiCoinFeedTabRootUIModule, contextRequireContext, this, true);
        this.c.bind(MultiCoinFeedTabRootUIModule.class, null);
        return this.c.rootView();
    }

    @Override // com.bytedance.android.shopping.api.mall.multitab.IECMultiTabPage
    public final void setMultiTabContext(Map<String, ? extends Object> params, boolean z, String str) {
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(params, "params");
        if (!isDetached() && getActivity() != null) {
            C594740NEf c594740NEfUV = uV();
            c594740NEfUV.getClass();
            c594740NEfUV.a.putAll(params);
            EzMallMultiTab.INSTANCE.getClass();
            InterfaceC594700NEb interfaceC594700NEbLIZIZ = EzMallMultiTab.LIZIZ();
            if (interfaceC594700NEbLIZIZ != null) {
                C594740NEf c594740NEfUV2 = uV();
                c594740NEfUV2.getClass();
                ArrayList arrayList = new ArrayList();
                Object obj = ((LinkedHashMap) c594740NEfUV2.a).get("ecom_scene_id");
                if ((obj instanceof String) && (str3 = (String) obj) != null) {
                    Iterator it = StringsKt__StringsKt.split$default((CharSequence) str3, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next());
                    }
                }
                interfaceC594700NEbLIZIZ.cq(arrayList);
            }
            EzMallMultiTab.INSTANCE.getClass();
            InterfaceC594700NEb interfaceC594700NEbLIZIZ2 = EzMallMultiTab.LIZIZ();
            if (interfaceC594700NEbLIZIZ2 != null) {
                interfaceC594700NEbLIZIZ2.FC(uV().getPreviousPage());
            }
            if (z && Intrinsics.areEqual(str, "mall_tab_feed")) {
                Object obj2 = params.get("source_btm_token");
                if ((obj2 instanceof String) && (str2 = (String) obj2) != null) {
                    BtmSDK.INSTANCE.updateBtmPage(this, str2);
                }
                uV().d.postValue(Boolean.TRUE);
            }
        }
    }
}
