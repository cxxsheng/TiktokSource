package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab;

import X.C01ZB;
import X.C039G;
import X.C0N68;
import X.C0N7R;
import X.C0NDB;
import X.C0NEH;
import X.C0NET;
import X.C0NFX;
import X.C0NFY;
import X.C0NG4;
import X.C0O4A;
import X.C0O4F;
import X.C1182030gkw;
import X.C2236081CXb;
import X.C2372081Hmd;
import X.C582920Mmt;
import X.C585360Mqp;
import X.C592960N7j;
import X.C594920NEx;
import X.InterfaceC583500Mnp;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.shopping.api.mall.IECNativeHomeContainer;
import com.bytedance.commerce.base.viewmodel.ViewModelLazy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponentGroup;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallPageState;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.home.MallHomeFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFAnchorPendantComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFDataComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFHomeComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFMiddleware;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFPageComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFSkinComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFStatusViewComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFTabComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFViewPagerComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFrameLayerViewComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.preload.MixedMallPreloadUtil;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes7.dex */
public final class MallCategoryTabFragment extends SuperMallFragment implements LazyFragmentPagerAdapter.Laziable, C0NDB {
    public final ViewModelLazy M = new ViewModelLazy(Reflection.getOrCreateKotlinClass(C592960N7j.class), new ALambdaS845S0100000_14(new ALambdaS845S0100000_14((Fragment) this, 862), (Function0<Unit>) 863), AFLambdaS311S0000000_14.get$arr$(533));
    public final MCTFMiddleware N;

    /* renamed from: O, reason: collision with root package name */
    public final C0O4F f9092O;

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/commerce/sdk/mall/categotytab/MallCategoryTabFragment";
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MallCategoryTabFragment";
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.InterfaceC2210001BUt
    public final boolean Rc() {
        return this.G;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment
    public final boolean GV() {
        return this.N.LJ();
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.InterfaceC594940NEz
    public final boolean lS() {
        return this.N.LJ();
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment
    public final Fragment JV() {
        C0N68 c0n68LIZJ = C585360Mqp.LIZJ();
        if (c0n68LIZJ != null) {
            return c0n68LIZJ.uI();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment
    public final Fragment KV() {
        C0N68 c0n68LIZJ = C585360Mqp.LIZJ();
        if (c0n68LIZJ != null) {
            return c0n68LIZJ.xi();
        }
        return null;
    }

    @Override // X.C0NDB
    public final void LF() {
        this.f9092O.LIZIZ(MallPageState.ON_FIRST_SCREEN, null, null);
    }

    @Override // X.C0NDB
    public final void VD() {
        this.f9092O.LIZIZ(MallPageState.ON_MALL_SHOW_NORMAL, null, null);
    }

    @Override // X.C0NDB
    public final void dV() {
        this.f9092O.LIZIZ(MallPageState.ON_MALL_SHOW_LOADING, null, null);
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.f9092O.LIZIZ(MallPageState.ON_DESTROY_VIEW, null, null);
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.f9092O.LIZIZ(MallPageState.ON_PAUSE, null, null);
        C2372081Hmd.LIZJ();
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        this.f9092O.LIZIZ(MallPageState.ON_STOP, null, null);
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment
    public final Map<String, Object> NV() {
        MallHomeFragment mallHomeFragmentUI;
        C0N68 c0n68LIZJ = C585360Mqp.LIZJ();
        if (c0n68LIZJ != null) {
            mallHomeFragmentUI = c0n68LIZJ.uI();
        } else {
            mallHomeFragmentUI = null;
        }
        if (!(mallHomeFragmentUI instanceof MallHomeFragment) || mallHomeFragmentUI == null) {
            return null;
        }
        return mallHomeFragmentUI.getQueryMap();
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment
    public final Map<String, Object> PV() {
        InterfaceC583500Mnp interfaceC583500MnpLIZLLL = C585360Mqp.LIZLLL();
        if (interfaceC583500MnpLIZLLL != null) {
            return interfaceC583500MnpLIZLLL.k0(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("btm", "c0951.d1186")), false);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        C0NG4.LJIIIIZZ("MallCategoryTabFragment");
        super.onResume();
        this.f9092O.LIZIZ(MallPageState.ON_RESUME, null, null);
        C0NG4.LJII("MallCategoryTabFragment");
        C2372081Hmd.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment
    public final HashMap<String, String> CV() {
        if (!isDetached() && isAdded()) {
            C592960N7j c592960N7j = (C592960N7j) this.M.getValue();
            MixedMallPreloadUtil.LIZ.getClass();
            long j = MixedMallPreloadUtil.LJIIJJI;
            if (j == null) {
                j = -1L;
            }
            c592960N7j.i = j;
            return ((C592960N7j) this.M.getValue()).Yk1();
        }
        return new HashMap<>();
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.f9092O.LIZIZ(MallPageState.ON_DESTROY, null, null);
        this.f9092O.LJ();
        C0N7R c0n7r = this.N.LIZIZ;
        c0n7r.LIZIZ = null;
        c0n7r.LIZJ = null;
        c0n7r.LIZLLL = null;
        c0n7r.LJ = null;
        c0n7r.LJFF = null;
        if (Intrinsics.areEqual(this, C585360Mqp.LIZ)) {
            C585360Mqp.LIZ = null;
        }
        EventBusWrapper.unregister(this);
    }

    public MallCategoryTabFragment() {
        final MCTFMiddleware mCTFMiddleware = new MCTFMiddleware(this);
        this.N = mCTFMiddleware;
        this.f9092O = new C0O4F(CollectionsKt__CollectionsKt.mutableListOf(new MallBaseComponentGroup<C592960N7j, C582920Mmt>(this, mCTFMiddleware) { // from class: X.0N7T
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this, mCTFMiddleware);
                Intrinsics.checkNotNullParameter(this, "fragment");
                Intrinsics.checkNotNullParameter(mCTFMiddleware, "middleware");
                LIZ(new MCTFDataComponent());
                LIZ(new MCTFPageComponent());
                LIZ(new MCTFViewPagerComponent());
                LIZ(new MCTFSkinComponent());
                LIZ(new MCTFTabComponent());
                LIZ(new MCTFrameLayerViewComponent());
                LIZ(new MCTFHomeComponent());
                LIZ(new MCTFAnchorPendantComponent());
                LIZ(new MCTFStatusViewComponent());
            }
        }));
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
        HashMap<String, String> mapCV = CV();
        String str6 = this.N.LIZ.B;
        if (str6 == null) {
            str6 = "";
        }
        mapCV.put("delivery_unique_id", str6);
        String str7 = this.r;
        if (Intrinsics.areEqual(this.v, "click_ecom_tab")) {
            str2 = "click";
        } else {
            str2 = this.v;
        }
        String str8 = this.A;
        String str9 = this.y;
        if (str9 == null) {
            str9 = "";
        }
        String str10 = this.z;
        String str11 = this.w;
        if (C01ZB.LIZ) {
            str4 = this.x;
        }
        C0NFX.LIZIZ(str7, j, str2, str8, str9, str10, str, str5, new C0NFY(null, null, null, null, null, null, str11, null, null, str4, null, null, null, null, 63231), null, mapCV, PV(), 512);
        if (C01ZB.LJ) {
            this.l.remove("xtab_toast_info");
        }
    }

    @Override // X.C1B2O
    public final boolean nf(final boolean z) {
        this.f9092O.LIZIZ(MallPageState.ON_REFRESH, null, new C039G(z) { // from class: X.039J
            public final boolean LIZ;

            public final Object[] LIZ() {
                return new Object[]{Boolean.valueOf(this.LIZ)};
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof C039J) {
                    return CheckNpe.checkEqual(((C039J) obj).LIZ(), LIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("RefreshModel:%s", LIZ());
            }

            {
                this.LIZ = z;
            }
        });
        return true;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.InterfaceC2210001BUt
    public final void OK(Bundle bundle) {
        boolean z;
        String string = bundle.getString("schema", "");
        MCTFMiddleware mCTFMiddleware = this.N;
        if (string != null && string.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        mCTFMiddleware.LIZJ = !z;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.InterfaceC2210001BUt
    public final void ak(boolean z) {
        IECNativeHomeContainer iECNativeHomeContainer;
        C0N68 c0n68LIZJ = C585360Mqp.LIZJ();
        ActivityResultCaller activityResultCallerXi = null;
        if (c0n68LIZJ != null) {
            activityResultCallerXi = c0n68LIZJ.xi();
        }
        if ((activityResultCallerXi instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCallerXi) != null) {
            iECNativeHomeContainer.EC(z);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
        this.N.LJIIIIZZ.LIZJ(eCDensityUtil.getDp(Integer.valueOf(newConfig.screenWidthDp)), eCDensityUtil.getDp(Integer.valueOf(newConfig.screenHeightDp)));
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        C0NG4.LJ("MallCategoryTabFragment");
        super.onCreate(bundle);
        this.f9091t = System.currentTimeMillis();
        C585360Mqp.LIZ = this;
        C585360Mqp.LIZ(C0NDB.class, this);
        this.f9092O.LIZ(this, "MallCategoryTabFragment");
        this.f9092O.LIZIZ(MallPageState.ON_CREATE, bundle, null);
        EventBusWrapper.register(this);
        C0NG4.LIZLLL("MallCategoryTabFragment");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSearchRenderFinishEvent(C1182030gkw event) {
        ActivityResultCaller activityResultCallerXi;
        Activity activity;
        Intent intent;
        Bundle extras;
        IECNativeHomeContainer iECNativeHomeContainer;
        Intrinsics.checkNotNullParameter(event, "event");
        C0N68 c0n68LIZJ = C585360Mqp.LIZJ();
        String string = null;
        if (c0n68LIZJ != null) {
            activityResultCallerXi = c0n68LIZJ.xi();
        } else {
            activityResultCallerXi = null;
        }
        if ((activityResultCallerXi instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCallerXi) != null) {
            iECNativeHomeContainer.LLZZZIL();
        }
        Context context = getContext();
        if ((context instanceof Activity) && (activity = (Activity) context) != null && (intent = activity.getIntent()) != null && (extras = intent.getExtras()) != null) {
            string = extras.getString("schema");
        }
        if (C594920NEx.LIZIZ(string)) {
            VD();
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.InterfaceC2210001BUt
    public final void AQ(Bundle bundle, boolean z) {
        this.f9092O.LIZIZ(MallPageState.ENTER_BY_SCHEMA, bundle, new C0NET(null, bundle, Boolean.valueOf(z), 1));
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.InterfaceC2210001BUt
    public final void LLLLLLLLLL(String type, boolean z) {
        IECNativeHomeContainer iECNativeHomeContainer;
        Intrinsics.checkNotNullParameter(type, "type");
        C0NEH.LIZ = z;
        C0N68 c0n68LIZJ = C585360Mqp.LIZJ();
        ActivityResultCaller activityResultCallerXi = null;
        if (c0n68LIZJ != null) {
            activityResultCallerXi = c0n68LIZJ.xi();
        }
        if ((activityResultCallerXi instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCallerXi) != null) {
            iECNativeHomeContainer.LLLLLLLLLL(type, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.InterfaceC2210001BUt
    public final void notifyMallBlockPopups(boolean z, String scene) {
        IECNativeHomeContainer iECNativeHomeContainer;
        Intrinsics.checkNotNullParameter(scene, "scene");
        C0N68 c0n68LIZJ = C585360Mqp.LIZJ();
        ActivityResultCaller activityResultCallerXi = null;
        if (c0n68LIZJ != null) {
            activityResultCallerXi = c0n68LIZJ.xi();
        }
        if ((activityResultCallerXi instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCallerXi) != null) {
            iECNativeHomeContainer.notifyMallBlockPopups(z, scene);
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        C0NG4.LJIIJ("MallCategoryTabFragment");
        super.onViewCreated(view, bundle);
        this.f9092O.LIZIZ(MallPageState.ON_VIEW_CREATED, bundle, null);
        this.G = true;
        C0NG4.LJIIIZ("MallCategoryTabFragment");
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void s7(Map<String, ? extends Object> map, Set<String> set) {
        MallHomeFragment mallHomeFragmentUI;
        C0N68 c0n68LIZJ = C585360Mqp.LIZJ();
        if (c0n68LIZJ != null) {
            mallHomeFragmentUI = c0n68LIZJ.uI();
        } else {
            mallHomeFragmentUI = null;
        }
        if ((mallHomeFragmentUI instanceof MallHomeFragment) && mallHomeFragmentUI != null) {
            mallHomeFragmentUI.s7(map, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment
    public final void WV(String str, String str2) {
        String str3;
        String str4;
        String str5;
        String str6 = str2;
        String str7 = str;
        boolean z = true;
        if (str7 == null || str7.length() == 0) {
            str7 = this.r;
        }
        if (str6 != null && str6.length() != 0) {
            z = false;
        }
        String str8 = "";
        MallHomeFragment mallHomeFragmentUI = null;
        if (z) {
            Object obj = this.l.get("enter_method");
            if (!(obj instanceof String) || (str6 = (String) obj) == null) {
                str6 = "";
            }
        }
        Object obj2 = this.l.get("enter_from");
        if (!(obj2 instanceof String) || (str3 = (String) obj2) == null) {
            str3 = C0O4A.LIZLLL;
        }
        Object obj3 = this.l.get("enter_with_toast");
        if (obj3 instanceof String) {
            str4 = (String) obj3;
        } else {
            str4 = null;
        }
        String str9 = "0";
        if (str4 == null) {
            str4 = "0";
        }
        Object obj4 = this.l.get("is_toast_showing");
        if ((obj4 instanceof String) && (str5 = (String) obj4) != null) {
            str9 = str5;
        }
        String str10 = this.N.LIZ.B;
        if (str10 != null) {
            str8 = str10;
        }
        this.l.put("delivery_unique_id", str8);
        this.r = str7;
        this.y = str3;
        this.v = str6;
        XV(str7, str6, str3, str4, str9, CV(), PV());
        C0N68 c0n68LIZJ = C585360Mqp.LIZJ();
        if (c0n68LIZJ != null) {
            mallHomeFragmentUI = c0n68LIZJ.uI();
        }
        if ((mallHomeFragmentUI instanceof MallHomeFragment) && mallHomeFragmentUI != null) {
            BcmSDK bcmSDK = BcmSDK.LIZIZ;
            PageFinder pageFinderVia = PageFinder.via((Fragment) mallHomeFragmentUI);
            BcmParams bcmParams = new BcmParams();
            bcmParams.put("previous_page", str3);
            bcmParams.put("enter_from", str7);
            bcmParams.put("delivery_unique_id", str8);
            bcmSDK.getClass();
            BcmSDK.LIZIZ(pageFinderVia, bcmParams, false);
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C0NG4.LJI("MallCategoryTabFragment");
        View viewLJIIIZ = C2236081CXb.LIZIZ.LJIIIZ(R.layout.__res_0x7f0d073e, getContext(), "homepage_mall");
        if (viewLJIIIZ == null) {
            viewLJIIIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d073e, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewLJIIIZ, "inflate(...)");
        }
        this.f9092O.LIZLLL(viewLJIIIZ);
        this.f9092O.LIZIZ(MallPageState.ON_CREATE_VIEW, bundle, null);
        C0NG4.LJFF("MallCategoryTabFragment");
        return viewLJIIIZ;
    }
}
