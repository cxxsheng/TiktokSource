package com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.view;

import X.AbstractC21647719h2;
import X.C01ZB;
import X.C0CZN;
import X.C0NE6;
import X.C0NE9;
import X.C0NEC;
import X.C0NEH;
import X.C0NFK;
import X.C0NFX;
import X.C0NFY;
import X.C0NGH;
import X.C0NGJ;
import X.C0NIQ;
import X.C0O4A;
import X.C1008700cFN;
import X.C1027220cjF;
import X.C1027390cjW;
import X.C1690660tzJ;
import X.C1B2O;
import X.C1BSV;
import X.C555301zI;
import X.C565630M0g;
import X.C587220Mtp;
import X.C592080N3z;
import X.C592400N5f;
import X.C592500N5p;
import X.C594480NDf;
import X.C618510O7q;
import X.C853490XTk;
import X.InterfaceC2210001BUt;
import X.InterfaceC588280MvX;
import X.InterfaceC592420N5h;
import X.InterfaceC594710NEc;
import X.InterfaceC594940NEz;
import Y.AConsumerS101S0100000_14;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.hybrid.ECHybridExtensionsKt;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.android.shopping.api.mall.multitab.EzMallMultiTab;
import com.bytedance.android.shopping.api.mall.multitab.RefreshType;
import com.bytedance.android.shopping.api.mall.multitab.ability.IMultiTabRefreshAbility;
import com.bytedance.android.shopping.api.mall.multitab.ability.IMultiTabScrollAbility;
import com.bytedance.commerce.base.viewmodel.ViewModelLazy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.entrance.helper.EntranceLynxEnvHelper;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.coinfeed.ECMallMultiTabCoinFeedFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.event.ECEventActionImpl;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.module.MultiTabRootUIModule;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.view.ECMallMultiTabFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.preload.MixedMallPreloadUtil;
import com.ss.android.ugc.aweme.commerce.sdk.mall.trafficsupport.backview.MallBackViewComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.util.MallPopupPageStraightOutHandler;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECMallMultiTabFragment extends SuperMallFragment implements LazyFragmentPagerAdapter.Laziable, QViewModelOwner, C1BSV, C0NEC, InterfaceC594940NEz {

    /* renamed from: O, reason: collision with root package name */
    public String f9110O;
    public boolean P;
    public Disposable R;
    public boolean S;
    public ECMallSubChannelFragment T;
    public boolean U;
    public final QUIManager M = new QUIManager();
    public final ViewModelLazy N = new ViewModelLazy(Reflection.getOrCreateKotlinClass(C592500N5p.class), new ALambdaS845S0100000_14(new ALambdaS845S0100000_14((Fragment) this, 900), (Function0<Unit>) 901), new ALambdaS845S0100000_14(this, 902));
    public boolean Q = true;
    public String V = "";
    public final AConsumerS101S0100000_14 W = new AConsumerS101S0100000_14(this, 120);

    @Override // X.InterfaceC594940NEz
    public final Fragment H4() {
        return this;
    }

    @Override // X.InterfaceC594940NEz
    public final C587220Mtp LLIIIL() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.InterfaceC2210001BUt
    public final void dC(String str, String str2, boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/commerce/sdk/mall/multitab/view/ECMallMultiTabFragment";
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ECMallMultiTabFragment";
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.InterfaceC2210001BUt
    public final boolean Rc() {
        return this.G;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment
    public final void aW() throws JSONException {
        kW();
    }

    @Override // X.InterfaceC594940NEz
    public final boolean eq() {
        return this.S;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment
    public final boolean GV() {
        return lS();
    }

    @Override // X.InterfaceC594940NEz
    public final Fragment ft() {
        return getFragment();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        System.currentTimeMillis();
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment
    public final Fragment KV() {
        ECMallSubChannelFragment eCMallSubChannelFragment = this.T;
        if (eCMallSubChannelFragment != null) {
            return eCMallSubChannelFragment.M;
        }
        return null;
    }

    @Override // X.InterfaceC594940NEz
    public final View LLLLIIL() {
        ECMallSubChannelFragment eCMallSubChannelFragment = this.T;
        if (eCMallSubChannelFragment != null) {
            return eCMallSubChannelFragment.LLLLIIL();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment
    public final Map<String, Object> NV() {
        ECMallSubChannelFragment eCMallSubChannelFragment = this.T;
        if (eCMallSubChannelFragment != null) {
            return eCMallSubChannelFragment.l;
        }
        return null;
    }

    @Override // X.InterfaceC594940NEz
    public final Map<String, Object> getPageInfo() {
        ECMallSubChannelFragment eCMallSubChannelFragment = this.T;
        if (eCMallSubChannelFragment != null) {
            return eCMallSubChannelFragment.getPageInfo();
        }
        return null;
    }

    @Override // X.InterfaceC594940NEz
    public final Fragment hD() {
        ECMallSubChannelFragment eCMallSubChannelFragment = this.T;
        if (eCMallSubChannelFragment != null) {
            return eCMallSubChannelFragment.M;
        }
        return null;
    }

    public final C592500N5p jW() {
        return (C592500N5p) this.N.getValue();
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        MallBackViewComponent mallBackViewComponent = this.F;
        if (mallBackViewComponent != null) {
            mallBackViewComponent.LJIIJ();
        }
    }

    public final Fragment getFragment() {
        Fragment fragmentL;
        EzMallMultiTab.INSTANCE.getClass();
        InterfaceC592420N5h interfaceC592420N5hLJ = EzMallMultiTab.LJ();
        if (interfaceC592420N5hLJ != null && (fragmentL = interfaceC592420N5hLJ.L()) != null) {
            return fragmentL;
        }
        EnsureManager.ensureNotReachHere("ECMallMultiTabFragment:getPageBtmId get current page fail.");
        return this;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.InterfaceC594940NEz
    public final boolean lS() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return false;
        }
        AbstractC21647719h2.w.getClass();
        return Intrinsics.areEqual(C565630M0g.LIZ(activity).j, "MALL");
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (this.P && lS()) {
            jW().s.onNext(Boolean.TRUE);
        }
        this.P = true;
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        if (lS()) {
            jW().s.onNext(Boolean.FALSE);
        }
        MallBackViewComponent mallBackViewComponent = this.F;
        if (mallBackViewComponent != null) {
            mallBackViewComponent.LJIILIIL();
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment
    public final HashMap<String, String> CV() {
        String string;
        MixedMallPreloadUtil.LIZ.getClass();
        Long l = MixedMallPreloadUtil.LJIIJJI;
        if (l == null || (string = l.toString()) == null) {
            string = "";
        }
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to("res_version", string), TuplesKt.to("is_native_mall", ProfileManager.VERSION), TuplesKt.to("is_mall_multi_tab", ProfileManager.VERSION));
    }

    public final void mW() {
        if (isAdded() && !isDetached()) {
            jW().a.LIZ.LIZIZ = RV().LIZ(this.r, this.v, true);
        }
    }

    public ECMallMultiTabFragment() {
        lW();
        Object obj = this.l.get("enter_from");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.q = str;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment
    public final String OV() {
        Fragment fragmentL;
        EzMallMultiTab.INSTANCE.getClass();
        InterfaceC592420N5h interfaceC592420N5hLJ = EzMallMultiTab.LJ();
        if (interfaceC592420N5hLJ != null && (fragmentL = interfaceC592420N5hLJ.L()) != null) {
            C0NFK.LIZ.getClass();
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder("c0951.d1186", Boolean.FALSE);
            btmItemBuilder.withPageFinder(PageFinder.via(fragmentL));
            return btmSDK.createBtmId(btmItemBuilder.build());
        }
        if (SV().isLogin()) {
            EnsureManager.ensureNotReachHere("ECMallMultiTabFragment:getPageBtmId get current page fail.");
        }
        return super.OV();
    }

    public final void lW() {
        Map<String, Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from", C0NFX.LIZ()), TuplesKt.to("page_name", "xtab_homepage"));
        Intrinsics.checkNotNullParameter(mapMutableMapOf, "<set-?>");
        this.l = mapMutableMapOf;
        String str = this.V;
        if (str != null && !TextUtils.isEmpty(str)) {
            Map<String, Object> map = this.l;
            String str2 = this.V;
            Intrinsics.checkNotNull(str2);
            map.put("origin_enter_from", str2);
        }
        Float fLIZ = C555301zI.LIZ();
        if (fLIZ != null) {
            this.l.put("ec_device_score", String.valueOf(fLIZ.floatValue()));
        }
        this.l.put("is_andriod_pad", Integer.valueOf(IPadCommonServiceDelegate.INSTANCE.isPad() ? 1 : 0));
        this.l.put("is_andriod_fold", Integer.valueOf(IFoldCommonServiceDelegate.INSTANCE.isFoldDevice() ? 1 : 0));
        TV();
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() throws JSONException {
        Object second;
        super.onDestroy();
        C618510O7q c618510O7q = C618510O7q.LIZ;
        Pair<? extends MutableLiveData<Boolean>, ? extends Object> pair = jW().d;
        if (pair != null) {
            second = pair.getSecond();
        } else {
            second = null;
        }
        c618510O7q.removeUserChangeLister(second);
        jW().c.LIZ.clear();
        MallBackViewComponent mallBackViewComponent = this.F;
        if (mallBackViewComponent != null) {
            mallBackViewComponent.onDestroy();
        }
        Disposable disposable = this.R;
        if (disposable != null) {
            disposable.dispose();
        }
        this.M.unbind(MultiTabRootUIModule.class);
        EventBusWrapper.unregister(this);
        ((LinkedHashMap) C0CZN.LIZ).clear();
        EzMallMultiTab ezMallMultiTab = EzMallMultiTab.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        ezMallMultiTab.getClass();
        if (Intrinsics.areEqual(fragmentActivityRequireActivity, EzMallMultiTab.LIZ)) {
            EzMallMultiTab.LIZ = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment
    public final void ZV() {
        String str;
        String str2;
        String str3;
        super.ZV();
        long j = this.u - this.f9091t;
        Object obj = this.l.get("enter_with_toast");
        String str4 = null;
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        String str5 = "0";
        if (str == null) {
            str = "0";
        }
        Object obj2 = this.l.get("is_toast_showing");
        if ((obj2 instanceof String) && (str3 = (String) obj2) != null) {
            str5 = str3;
        }
        if (this.l.containsKey("xtab_toast_info")) {
            Object obj3 = this.l.get("xtab_toast_info");
            if (obj3 instanceof String) {
                str4 = (String) obj3;
            }
        }
        String str6 = this.r;
        if (TextUtils.equals(this.v, "click_ecom_tab")) {
            str2 = "click";
        } else {
            str2 = this.v;
        }
        String str7 = this.A;
        String str8 = this.y;
        if (str8 == null) {
            str8 = "";
        }
        String str9 = this.z;
        String str10 = this.w;
        if (C01ZB.LIZ) {
            str4 = this.x;
        }
        C0NFX.LIZIZ(str6, j, str2, str7, str8, str9, str, str5, new C0NFY(null, null, null, null, null, null, str10, null, null, str4, null, null, null, null, 63231), OV(), CV(), null, 2048);
        if (C01ZB.LJ) {
            this.l.remove("xtab_toast_info");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x02d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void kW() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 776
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.view.ECMallMultiTabFragment.kW():void");
    }

    @Override // X.C0NEC
    public final void LLLZI(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        MallBackViewComponent mallBackViewComponent = this.F;
        if (mallBackViewComponent != null) {
            mallBackViewComponent.LJJI.LIZ(id);
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.InterfaceC2210001BUt
    public final void OK(Bundle bundle) {
        this.U = C1027390cjW.LIZ(bundle.getString("schema", ""));
    }

    @Override // X.InterfaceC594940NEz
    public final void Yd(String dialogKey) {
        Intrinsics.checkNotNullParameter(dialogKey, "dialogKey");
        ECMallSubChannelFragment eCMallSubChannelFragment = this.T;
        if (eCMallSubChannelFragment != null) {
            eCMallSubChannelFragment.Yd(dialogKey);
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.InterfaceC2210001BUt
    public final void ro(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.V = str;
        }
    }

    public final String gW(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.q);
        sb.append('.');
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    @Override // X.C1BSV
    public final void Dk(boolean z) {
        Fragment fragmentL;
        setUserVisibleHint(z);
        EzMallMultiTab.INSTANCE.getClass();
        InterfaceC592420N5h interfaceC592420N5hLJ = EzMallMultiTab.LJ();
        Fragment fragmentU2 = null;
        if (interfaceC592420N5hLJ != null) {
            fragmentL = interfaceC592420N5hLJ.L();
        } else {
            fragmentL = null;
        }
        if ((fragmentL instanceof ECMallMultiTabCoinFeedFragment) && fragmentL != null) {
            InterfaceC594710NEc interfaceC594710NEcLIZLLL = EzMallMultiTab.LIZLLL();
            if (interfaceC594710NEcLIZLLL != null) {
                fragmentU2 = interfaceC594710NEcLIZLLL.u2();
            }
            if ((fragmentU2 instanceof FullScreenFeedFragment) && fragmentU2 != null) {
                fragmentU2.setUserVisibleHint(z);
            }
        }
    }

    @Override // X.C1BSV
    public final void W5(boolean z) {
        Fragment fragmentL;
        C1B2O c1b2o;
        handlePageResume(z);
        EzMallMultiTab.INSTANCE.getClass();
        InterfaceC592420N5h interfaceC592420N5hLJ = EzMallMultiTab.LJ();
        Fragment fragmentU2 = null;
        if (interfaceC592420N5hLJ != null) {
            fragmentL = interfaceC592420N5hLJ.L();
        } else {
            fragmentL = null;
        }
        if ((fragmentL instanceof ECMallMultiTabCoinFeedFragment) && fragmentL != null) {
            InterfaceC594710NEc interfaceC594710NEcLIZLLL = EzMallMultiTab.LIZLLL();
            if (interfaceC594710NEcLIZLLL != null) {
                fragmentU2 = interfaceC594710NEcLIZLLL.u2();
            }
            if ((fragmentU2 instanceof FullScreenFeedFragment) && (c1b2o = (C1B2O) fragmentU2) != null) {
                c1b2o.handlePageResume(z);
            }
        }
    }

    @Override // X.C1B2O
    public final boolean nf(boolean z) {
        String strNP;
        EzMallMultiTab.INSTANCE.getClass();
        InterfaceC592420N5h interfaceC592420N5hLJ = EzMallMultiTab.LJ();
        Boolean boolValueOf = null;
        if (interfaceC592420N5hLJ != null) {
            strNP = interfaceC592420N5hLJ.nP();
        } else {
            strNP = null;
        }
        IMultiTabRefreshAbility iMultiTabRefreshAbilityLJFF = EzMallMultiTab.LJFF();
        if (iMultiTabRefreshAbilityLJFF != null) {
            boolValueOf = Boolean.valueOf(iMultiTabRefreshAbilityLJFF.Za(strNP, RefreshType.BOTTOM_TAP));
        }
        if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            C0NE6.d4.getClass();
            C0NE6 c0ne6LIZ = C0NGJ.LIZ();
            if (c0ne6LIZ != null) {
                c0ne6LIZ.Kp();
                return false;
            }
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
        jW().c.LIZJ(eCDensityUtil.getDp(Integer.valueOf(newConfig.screenWidthDp)), eCDensityUtil.getDp(Integer.valueOf(newConfig.screenHeightDp)));
    }

    @Override // X.InterfaceC594940NEz
    public final void t9(Map<String, Object> data) {
        String string;
        MallPopupPageStraightOutHandler mallPopupPageStraightOutHandler;
        Intrinsics.checkNotNullParameter(data, "data");
        Object obj = data.get("schema");
        if (obj != null) {
            string = obj.toString();
        } else {
            string = null;
        }
        C592400N5f.LIZIZ("mall.closePopupPage", jW().e, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("schema", string)), false);
        ECMallSubChannelFragment eCMallSubChannelFragment = this.T;
        if (eCMallSubChannelFragment != null && (mallPopupPageStraightOutHandler = eCMallSubChannelFragment.g1) != null) {
            mallPopupPageStraightOutHandler.LJIIIIZZ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void hW(String paramString) {
        Intrinsics.checkNotNullParameter(paramString, "paramString");
        Map<String, Object> map = this.l;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (Intrinsics.areEqual(entry.getKey(), "enter_from")) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        lW();
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            this.l.put(entry2.getKey(), entry2.getValue());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("schema://mall/xtab?");
        sb.append(paramString);
        this.f9110O = Uri.parse(StringBuilderCache.release(sb)).getQueryParameter("mall_tab_id");
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) throws JSONException {
        super.onCreate(bundle);
        EzMallMultiTab ezMallMultiTab = EzMallMultiTab.INSTANCE;
        FragmentActivity activity = getActivity();
        ezMallMultiTab.getClass();
        if (activity == null) {
            EnsureManager.ensureNotReachHere("MallMultiTab:setHostActivityLifecycleOwner, lifecycleOwner cannot be null.");
            if (HybridAppInfoService.INSTANCE.isLocalTest()) {
                throw new IllegalStateException("lifecycleOwner cannot be null.");
            }
        } else {
            EzMallMultiTab.LIZ = activity;
        }
        C0NGH.LIZ.getClass();
        C0NGH.LIZ();
        EntranceLynxEnvHelper.LIZ.getClass();
        EntranceLynxEnvHelper.LIZIZ();
        jW().f = System.currentTimeMillis();
        this.F = new MallBackViewComponent(this, "bottom");
        jW().d = C618510O7q.LIZ.observeCurrentUserLoginStatus();
        if (Intrinsics.areEqual(this.K.getValue(), Boolean.TRUE)) {
            kW();
        }
        EventBusWrapper.register(this);
        EzMallMultiTab.LIZ(C0NEC.class, this);
    }

    @Override // X.C1BSV
    public final void qO(C1690660tzJ params) {
        Fragment fragmentL;
        C1B2O c1b2o;
        SceneContextTracker.pop(SceneContextTracker.push(this, "handleResumeP", "fragment"));
        EzMallMultiTab.INSTANCE.getClass();
        InterfaceC592420N5h interfaceC592420N5hLJ = EzMallMultiTab.LJ();
        Fragment fragmentU2 = null;
        if (interfaceC592420N5hLJ != null) {
            fragmentL = interfaceC592420N5hLJ.L();
        } else {
            fragmentL = null;
        }
        if ((fragmentL instanceof ECMallMultiTabCoinFeedFragment) && fragmentL != null) {
            Intrinsics.checkNotNullParameter(params, "params");
            InterfaceC594710NEc interfaceC594710NEcLIZLLL = EzMallMultiTab.LIZLLL();
            if (interfaceC594710NEcLIZLLL != null) {
                fragmentU2 = interfaceC594710NEcLIZLLL.u2();
            }
            if ((fragmentU2 instanceof FullScreenFeedFragment) && (c1b2o = (C1B2O) fragmentU2) != null) {
                boolean zPush = SceneContextTracker.push(c1b2o, "handleResumeP", "fragment");
                c1b2o.handleResumeP(params);
                SceneContextTracker.pop(zPush);
            }
        }
    }

    @Subscribe
    public final void onBottomTabChanged(C1008700cFN event) {
        Fragment fragmentL;
        Fragment fragmentL2;
        C1B2O c1b2o;
        Fragment fragmentU2;
        C1B2O c1b2o2;
        InterfaceC588280MvX interfaceC588280MvXLIZIZ;
        Activity activityFindActivity;
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!TextUtils.equals(event.LIZ, "MALL") && TextUtils.equals(event.LIZIZ, "MALL")) {
            this.f9091t = System.currentTimeMillis();
            jW().r.postValue(Boolean.TRUE);
            this.Q = true;
            this.y = C0O4A.LIZLLL;
            String strLIZJ = C594480NDf.LIZJ(event.LIZ);
            this.r = strLIZJ;
            this.v = "click_button_icon";
            if (!TextUtils.isEmpty(strLIZJ)) {
                ECEventActionImpl eCEventActionImpl = jW().a.LIZ;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String str = this.r;
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                linkedHashMap.put("enter_from", str);
                eCEventActionImpl.LIZ(linkedHashMap);
                C592500N5p c592500N5pJW = jW();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                String str3 = this.r;
                if (str3 != null) {
                    str2 = str3;
                }
                linkedHashMap2.put("enter_from", gW(str2));
                c592500N5pJW.hl1(linkedHashMap2);
            }
            mW();
            Fragment fragment = getFragment();
            Context context = fragment.getContext();
            if (context != null && (activityFindActivity = ECHybridExtensionsKt.findActivity(context)) != null) {
                if (!(fragment instanceof ECMallMultiTabCoinFeedFragment) && !C1027220cjF.LIZIZ().getTabMallTheme()) {
                    z = true;
                } else {
                    z = false;
                }
                C853490XTk.LIZIZ(activityFindActivity, activityFindActivity.getWindow(), z);
            }
            Dk(true);
            W5(true);
            qO(new C1690660tzJ(4, 2, 0));
        }
        if (TextUtils.equals(event.LIZ, "MALL") && !TextUtils.equals(event.LIZIZ, "MALL")) {
            RV().LIZLLL = false;
            Map mapLIZ = RV().LIZ(this.r, this.v, false);
            if (mapLIZ != null && (interfaceC588280MvXLIZIZ = C592080N3z.LIZIZ(jW().e)) != null) {
                interfaceC588280MvXLIZIZ.LIZJ(mapLIZ);
            }
            this.u = System.currentTimeMillis();
            jW().r.postValue(Boolean.FALSE);
            this.Q = false;
            C0NIQ.LIZ.getClass();
            C0NIQ.LJII();
            this.y = C0O4A.LIZLLL;
            String strLIZJ2 = C594480NDf.LIZJ(event.LIZIZ);
            Intrinsics.checkNotNullParameter(strLIZJ2, "<set-?>");
            this.z = strLIZJ2;
            ZV();
            Dk(false);
            handlePageStop(true);
            EzMallMultiTab.INSTANCE.getClass();
            InterfaceC592420N5h interfaceC592420N5hLJ = EzMallMultiTab.LJ();
            Fragment fragmentU22 = null;
            if (interfaceC592420N5hLJ != null) {
                fragmentL = interfaceC592420N5hLJ.L();
            } else {
                fragmentL = null;
            }
            if ((fragmentL instanceof ECMallMultiTabCoinFeedFragment) && fragmentL != null) {
                InterfaceC594710NEc interfaceC594710NEcLIZLLL = EzMallMultiTab.LIZLLL();
                if (interfaceC594710NEcLIZLLL != null) {
                    fragmentU2 = interfaceC594710NEcLIZLLL.u2();
                } else {
                    fragmentU2 = null;
                }
                if ((fragmentU2 instanceof FullScreenFeedFragment) && (c1b2o2 = (C1B2O) fragmentU2) != null) {
                    c1b2o2.handlePageStop(true);
                }
            }
            C1690660tzJ c1690660tzJ = new C1690660tzJ(4, 2, 0);
            SceneContextTracker.pop(SceneContextTracker.push(this, "handlePauseP", "fragment"));
            InterfaceC592420N5h interfaceC592420N5hLJ2 = EzMallMultiTab.LJ();
            if (interfaceC592420N5hLJ2 != null) {
                fragmentL2 = interfaceC592420N5hLJ2.L();
            } else {
                fragmentL2 = null;
            }
            if ((fragmentL2 instanceof ECMallMultiTabCoinFeedFragment) && fragmentL2 != null) {
                InterfaceC594710NEc interfaceC594710NEcLIZLLL2 = EzMallMultiTab.LIZLLL();
                if (interfaceC594710NEcLIZLLL2 != null) {
                    fragmentU22 = interfaceC594710NEcLIZLLL2.u2();
                }
                if ((fragmentU22 instanceof FullScreenFeedFragment) && (c1b2o = (C1B2O) fragmentU22) != null) {
                    boolean zPush = SceneContextTracker.push(c1b2o, "handlePauseP", "fragment");
                    c1b2o.handlePauseP(c1690660tzJ);
                    SceneContextTracker.pop(zPush);
                }
            }
            MallBackViewComponent mallBackViewComponent = this.F;
            if ((mallBackViewComponent instanceof C0NE9) && mallBackViewComponent != null) {
                mallBackViewComponent.LJIIIIZZ(false);
            }
            fW();
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void s7(Map<String, ? extends Object> map, Set<String> set) {
        ECMallSubChannelFragment eCMallSubChannelFragment = this.T;
        if (eCMallSubChannelFragment != null) {
            eCMallSubChannelFragment.s7(map, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.InterfaceC2210001BUt
    public final void LLLLLLLLLL(String type, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        C0NEH.LIZ = z;
        ECMallSubChannelFragment eCMallSubChannelFragment = this.T;
        if ((eCMallSubChannelFragment instanceof InterfaceC2210001BUt) && eCMallSubChannelFragment != null) {
            eCMallSubChannelFragment.LLLLLLLLLL(type, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment
    public final void cW(User oldUser, User newUser) {
        Intrinsics.checkNotNullParameter(oldUser, "oldUser");
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        super.cW(oldUser, newUser);
        C594480NDf.LIZ = true;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.InterfaceC2210001BUt
    public final void notifyMallBlockPopups(boolean z, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        ECMallSubChannelFragment eCMallSubChannelFragment = this.T;
        if ((eCMallSubChannelFragment instanceof InterfaceC2210001BUt) && eCMallSubChannelFragment != null) {
            eCMallSubChannelFragment.notifyMallBlockPopups(z, scene);
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        EzMallMultiTab ezMallMultiTab = EzMallMultiTab.INSTANCE;
        IMultiTabScrollAbility iMultiTabScrollAbility = new IMultiTabScrollAbility() { // from class: X.0NDy
            @Override // com.bytedance.android.shopping.api.mall.multitab.ability.IMultiTabScrollAbility
            public final void zB() {
                ECMallMultiTabFragment eCMallMultiTabFragment = this.a;
                eCMallMultiTabFragment.S = true;
                MallBackViewComponent mallBackViewComponent = eCMallMultiTabFragment.F;
                if (mallBackViewComponent != null) {
                    mallBackViewComponent.LJIILIIL();
                }
            }

            @Override // com.bytedance.android.shopping.api.mall.multitab.ability.IMultiTabScrollAbility
            public final void onScrolled(int i) {
                MallBackViewComponent mallBackViewComponent = this.a.F;
                if (mallBackViewComponent != null) {
                    mallBackViewComponent.LJIIL(i);
                }
            }
        };
        ezMallMultiTab.getClass();
        EzMallMultiTab.LIZ(IMultiTabScrollAbility.class, iMultiTabScrollAbility);
        MallBackViewComponent mallBackViewComponent = this.F;
        if ((mallBackViewComponent instanceof C0NE9) && mallBackViewComponent != null) {
            mallBackViewComponent.LJIILL();
        }
        this.R = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(this.W);
        this.G = true;
        mW();
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment
    public final void WV(String str, String str2) {
        String str3;
        String str4 = str;
        String str5 = str2;
        if (!C1027390cjW.LIZ(str4)) {
            str4 = this.r;
        }
        if (!C1027390cjW.LIZ(str5)) {
            Object obj = this.l.get("enter_method");
            if (!(obj instanceof String) || (str5 = (String) obj) == null) {
                str5 = "";
            }
        }
        Object obj2 = this.l.get("enter_from");
        if (!(obj2 instanceof String) || (str3 = (String) obj2) == null) {
            str3 = C0O4A.LIZLLL;
        }
        this.r = str4;
        this.y = str3;
        this.v = str5;
        XV(str4, str5, str3, "0", "0", CV(), null);
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.InterfaceC2210001BUt
    public final void AQ(Bundle bundle, boolean z) {
        String string;
        String string2;
        String str;
        this.U = false;
        this.S = false;
        C592500N5p c592500N5pJW = jW();
        if (bundle != null) {
            string = bundle.getString("routerParams", "");
        } else {
            string = null;
        }
        String strGl1 = c592500N5pJW.gl1(string);
        if (bundle != null) {
            string2 = bundle.getString("enter_from");
        } else {
            string2 = null;
        }
        if (Intrinsics.areEqual(string2, "video_feed_tomall")) {
            str = "click_trans_tab";
        } else if (StringsKt__StringsKt.contains$default((CharSequence) strGl1, (CharSequence) "xtab_toast_info", false, 2, (Object) null)) {
            str = "click_ecom_tab_toast";
        } else {
            str = "landing";
        }
        if ((!TextUtils.equals(strGl1, this.f9090m) || StringsKt__StringsKt.contains$default((CharSequence) strGl1, (CharSequence) "force_refresh=1", false, 2, (Object) null)) && z) {
            MallBackViewComponent mallBackViewComponent = this.F;
            if ((mallBackViewComponent instanceof C0NE9) && mallBackViewComponent != null) {
                mallBackViewComponent.LJIIJJI(z);
            }
            hW(strGl1);
            if (C1027390cjW.LIZ(string2)) {
                Map<String, Object> map = this.l;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.q);
                sb.append('.');
                sb.append(string2);
                map.put("enter_from", StringBuilderCache.release(sb));
            } else {
                this.l.put("enter_from", C0NFX.LIZ());
            }
            jW().fl1(this.l, this.f9110O, bundle, true);
            Intrinsics.checkNotNullParameter(strGl1, "<set-?>");
            this.f9090m = strGl1;
            WV(string2, str);
            return;
        }
        WV(string2, str);
    }

    @Override // X.C0NEC
    public final void p3(String id, Boolean bool, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(id, "id");
        MallBackViewComponent mallBackViewComponent = this.F;
        if (mallBackViewComponent != null) {
            mallBackViewComponent.LJJ.LIZ(id, bool, jSONObject);
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        View viewByAsyncInflater = iCommerceServiceLIZIZ.getViewByAsyncInflater(contextRequireContext, R.layout.__res_0x7f0d0743, viewGroup, false);
        if (viewByAsyncInflater == null) {
            viewByAsyncInflater = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0743, viewGroup, false);
        }
        QUIManager qUIManager = this.M;
        Intrinsics.checkNotNull(viewByAsyncInflater);
        MultiTabRootUIModule multiTabRootUIModule = new MultiTabRootUIModule(viewByAsyncInflater);
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        qUIManager.init(multiTabRootUIModule, contextRequireContext2, this, true);
        this.M.bind(MultiTabRootUIModule.class, null);
        return this.M.rootView();
    }
}
