package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.home;

import X.C0N3M;
import X.C0N6K;
import X.C0N6Q;
import X.C0N6T;
import X.C0N7R;
import X.C0N89;
import X.C0N8N;
import X.C0N94;
import X.C0N9H;
import X.C0NDB;
import X.C0NE6;
import X.C0NEH;
import X.C0NF3;
import X.C0NF7;
import X.C0NF8;
import X.C0NG0;
import X.C0NG4;
import X.C0NGJ;
import X.C0NIQ;
import X.C0O4F;
import X.C0OCF;
import X.C11J8;
import X.C1281390jLC;
import X.C19772012Hj;
import X.C2236081CXb;
import X.C2250271Cve;
import X.C409220FuP;
import X.C584710Mpm;
import X.C585360Mqp;
import X.C587220Mtp;
import X.C593520N9n;
import X.C594540NDl;
import X.C615020NxZ;
import X.C616680O0p;
import X.C930390aD4;
import X.InterfaceC564930Lyy;
import X.InterfaceC593120N7z;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.BtmSDKWrapper;
import com.bytedance.android.btm.api.FragmentPageInstance;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.btm.api.model.PageShowParams;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.api.mall.IECNativeDataEngine;
import com.bytedance.android.shopping.api.mall.IECNativeHomeContainer;
import com.bytedance.android.shopping.api.mall.IECNativeHomeHost;
import com.bytedance.android.shopping.api.mall.model.MallCategoryTab;
import com.bytedance.android.shopping.api.mall.multitab.RefreshResult;
import com.bytedance.android.shopping.api.mall.multitab.RefreshType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.opt.doframe.DoFrameBalancer;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ab.MallBoostAB;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallPageState;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.MallCategoryTabFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFMiddleware;
import com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.MallTabAbility;
import com.ss.android.ugc.aweme.commerce.sdk.mall.trafficsupport.backview.MallBackViewComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.trafficsupport.livewindow.MallLiveWindowComponent;
import com.ss.android.ugc.aweme.commerce.service.models.TransConfig;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.ug.report.FrameTabReporter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS237S0300000_14;
import kotlin.jvm.internal.ALambdaS288S0300000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class MallHomeFragment extends Fragment implements IECNativeHomeHost, IVideoFloatManager.AutoFloatEnable, InterfaceC593120N7z, SceneInterface {
    public C0O4F d;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 872));
    public final C19772012Hj e = new C19772012Hj();

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final FrameLayout E7() {
        return null;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void Jo() {
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void Jv() {
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void L1() {
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost, X.InterfaceC594940NEz
    public final C587220Mtp LLIIIL() {
        return null;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void Lm() {
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void RE() {
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void Vs() {
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void Zv(int i) {
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
    public final void finish() {
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
    public final String getRequestPage() {
        return "xtab_homepage";
    }

    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/commerce/sdk/mall/categotytab/channel/home/MallHomeFragment";
    }

    public String getSceneSimpleName() {
        return "MallHomeFragment";
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
    public final boolean isAutoFloatEnable() {
        return true;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void j3(int i) {
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void notifySearchCardHeight(int i) {
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final boolean oO() {
        return false;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void onNAStraightOutRenderEnd() {
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final boolean JB() {
        return C0NEH.LIZ;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void Qg() {
    }

    @Override // X.InterfaceC593120N7z
    public final Fragment vs() {
        return uV().LJIIIZ;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void xh() {
        C2250271Cve.LIZIZ.LJJIII();
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final String DS() {
        MallLiveWindowComponent mallLiveWindowComponent = uV().LIZJ;
        if (mallLiveWindowComponent == null || !mallLiveWindowComponent.LIZLLL) {
            return null;
        }
        return mallLiveWindowComponent.LJIIIIZZ;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final Map<String, Object> G9() {
        TransConfig transConfigLJFF = C616680O0p.LJFF();
        if (transConfigLJFF != null) {
            return transConfigLJFF.getTransMap();
        }
        return null;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void Jw() {
        FrameTabReporter.LJI(37, "failed", "", "", null);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final View LLLLII() {
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            return bottomTabAbility.getTabView("homepage_mall");
        }
        return null;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void Uh() {
        C0NE6.d4.getClass();
        C0NE6 c0ne6LIZ = C0NGJ.LIZ();
        if (c0ne6LIZ != null) {
            c0ne6LIZ.NR0();
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost, X.InterfaceC594940NEz
    public final Map<String, Object> getPageInfo() {
        return uV().LIZJ();
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final Map<String, Object> getQueryMap() {
        return uV().LIZLLL();
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final C0OCF ks() {
        return new C0OCF(getContext());
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void showLoading() {
        uV().LJFF.setValue("loading");
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void showNormal() {
        uV().LJFF.setValue(LiveAudienceAvatarConfig.DEFAULT);
    }

    public final MHFMiddleware uV() {
        return (MHFMiddleware) this.c.getValue();
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void v5() {
        FrameTabReporter.LJI(37, "success", "", "", null);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final boolean w2() {
        return uV().LJIIIIZZ();
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final boolean gD() {
        uV().getClass();
        C0NIQ.LIZ.getClass();
        return C0NIQ.LIZIZ();
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final InterfaceC564930Lyy j6() {
        Context context;
        View view = getView();
        if (view != null && (context = view.getContext()) != null) {
            return new C0NG0(context);
        }
        return null;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void mn() {
        IECNativeHomeContainer iECNativeHomeContainer;
        ActivityResultCaller activityResultCaller = uV().LJIIIZ;
        if ((activityResultCaller instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCaller) != null) {
            iECNativeHomeContainer.uk(new LinkedHashMap(), true, false, false, false, null);
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void pg() {
        C409220FuP.LIZ.getClass();
        if (Intrinsics.areEqual(C409220FuP.LIZ().LIZ(), Boolean.TRUE)) {
            C0NF7.LIZ("1111868");
        }
    }

    public void vV() {
        this.d = new C0O4F(CollectionsKt__CollectionsKt.mutableListOf(new C0N9H(this, uV())));
    }

    public String getLogTag() {
        String title;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallHomeFragment@");
        sb.append(hashCode());
        sb.append('_');
        MallCategoryTab value = uV().LJII.getValue();
        if (value != null) {
            title = value.getTitle();
        } else {
            title = null;
        }
        sb.append(title);
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final boolean isDarkMode() {
        IECNativeHomeContainer iECNativeHomeContainer;
        if (C593520N9n.LIZ()) {
            ActivityResultCaller activityResultCaller = uV().LJIIIZ;
            if ((activityResultCaller instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCaller) != null) {
                return iECNativeHomeContainer.kc();
            }
            return C0NF8.LIZ("xtab_homepage");
        }
        return gD();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C0O4F c0o4f = this.d;
        if (c0o4f != null) {
            c0o4f.LIZIZ(MallPageState.ON_DESTROY, null, null);
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getLogTag());
        sb.append("#onDestroy()");
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        C0O4F c0o4f = this.d;
        if (c0o4f != null) {
            c0o4f.LIZIZ(MallPageState.ON_PAUSE, null, null);
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getLogTag());
        sb.append("#onPause()");
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        C0NG4.LJIIIIZZ("MallHomeFragment");
        super.onResume();
        C0O4F c0o4f = this.d;
        if (c0o4f != null) {
            c0o4f.LIZIZ(MallPageState.ON_RESUME, null, null);
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getLogTag());
        sb.append("#onResume()");
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
        C0NG4.LJII("MallHomeFragment");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        C0O4F c0o4f = this.d;
        if (c0o4f != null) {
            c0o4f.LIZIZ(MallPageState.ON_START, null, null);
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getLogTag());
        sb.append("#onStart()");
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        C0O4F c0o4f = this.d;
        if (c0o4f != null) {
            c0o4f.LIZIZ(MallPageState.ON_STOP, null, null);
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getLogTag());
        sb.append("#onStop()");
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void ue() {
        FrameTabReporter.LJI(37, "start", "", "", null);
        C409220FuP.LIZ.getClass();
        if (Intrinsics.areEqual(C409220FuP.LIZ().LIZ(), Boolean.TRUE)) {
            C0NF7.LIZ("1111868");
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void firstScreenInteractive() {
        String str;
        String str2;
        Fragment fragment;
        C0NDB c0ndb;
        MallCategoryTabFragment mallCategoryTabFragment;
        MallCategoryTabFragment mallCategoryTabFragment2;
        MCTFMiddleware mCTFMiddleware = uV().LJIIIIZZ;
        if (mCTFMiddleware == null || (mallCategoryTabFragment2 = mCTFMiddleware.LIZ) == null || (str = mallCategoryTabFragment2.r) == null) {
            str = "";
        }
        MCTFMiddleware mCTFMiddleware2 = uV().LJIIIIZZ;
        if (mCTFMiddleware2 != null && (mallCategoryTabFragment = mCTFMiddleware2.LIZ) != null) {
            str2 = mallCategoryTabFragment.v;
        } else {
            str2 = null;
        }
        C1281390jLC c1281390jLC = new C1281390jLC(str, str2, null);
        C594540NDl.LIZ.getClass();
        C594540NDl.LIZ(c1281390jLC);
        if (uV().LJI() && (fragment = C585360Mqp.LIZ) != null && (c0ndb = (C0NDB) C615020NxZ.LIZIZ(C0NDB.class, fragment)) != null) {
            c0ndb.LF();
        }
        ProfileServiceImpl.LIZ().preloadEcomMyProfile(AFLambdaS368S0000000_14.get$arr$(254));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C0O4F c0o4f = this.d;
        if (c0o4f != null) {
            c0o4f.LIZIZ(MallPageState.ON_DESTROY_VIEW, null, null);
        }
        if (MallBoostAB.LIZ() && ((Boolean) MallBoostAB.LJIIIIZZ.getValue()).booleanValue()) {
            DoFrameBalancer.LJ("mall_home_enter");
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getLogTag());
        sb.append("#onDestroyView()");
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void LLJJIJIL(Object obj) {
        this.e.LIZIZ(this, obj);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void O2(Object obj) {
        this.e.LIZ(obj);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final Map<String, Object> p0(String apiKey) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        return null;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void MC(Function1<? super Boolean, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C0NIQ.LIZ.getClass();
        C0NIQ.LIZ(listener);
    }

    @Override // X.C0N8K
    public final void YC(MallCategoryTab mallCategoryTab) {
        Intrinsics.checkNotNullParameter(mallCategoryTab, "mallCategoryTab");
        uV().LJII.setValue(mallCategoryTab);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void aN(Function1<? super Boolean, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C0NIQ.LIZ.getClass();
        C0NIQ.LJ(listener);
    }

    @Override // X.C0N8K
    public final void lR(MCTFMiddleware context) {
        Intrinsics.checkNotNullParameter(context, "context");
        uV().LJIIIIZZ = context;
    }

    @Override // X.C0N8K
    public final void zn(C0N6Q model) {
        Intrinsics.checkNotNullParameter(model, "model");
        uV().LJI = model;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void CB(String config) {
        Intrinsics.checkNotNullParameter(config, "config");
        uV().getClass();
        C0NIQ.LIZ.getClass();
        C0NIQ.LJIIIIZZ(config);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void LLLZI(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        MallBackViewComponent mallBackViewComponent = uV().LIZLLL;
        if (mallBackViewComponent != null) {
            mallBackViewComponent.LJJI.LIZ(id);
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void showError(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        uV().LJFF.setValue("error");
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void O3(boolean z) {
        ImmersionBar immersionBarWith;
        C0N7R c0n7r;
        C0N6T c0n6tLIZIZ;
        MCTFMiddleware mCTFMiddleware = uV().LJIIIIZZ;
        if (mCTFMiddleware != null && (c0n7r = mCTFMiddleware.LIZIZ) != null && (c0n6tLIZIZ = c0n7r.LIZIZ()) != null) {
            c0n6tLIZIZ.O3(z);
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (immersionBarWith = ImmersionBar.with(activity)) != null) {
            immersionBarWith.statusBarDarkFont(!z);
            immersionBarWith.init();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String btmCode;
        String str;
        MallCategoryTabFragment mallCategoryTabFragment;
        MallCategoryTabFragment mallCategoryTabFragment2;
        MallCategoryTabFragment mallCategoryTabFragment3;
        C0NG4.LJ("MallHomeFragment");
        super.onCreate(bundle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("a1.");
        MallCategoryTab value = uV().LJII.getValue();
        if (value == null || (btmCode = value.getBtmCode()) == null) {
            btmCode = "b250658";
        }
        sb.append(btmCode);
        String strRelease = StringBuilderCache.release(sb);
        String str2 = null;
        BtmSDKWrapper.INSTANCE.registerBtmPageOnCreate(new FragmentPageInstance(this, strRelease, true, false, true, null));
        BcmSDK bcmSDK = BcmSDK.LIZIZ;
        PageFinder pageFinderVia = PageFinder.via((Fragment) this);
        BcmParams bcmParams = new BcmParams();
        bcmParams.put("tab_position", "bottom");
        bcmSDK.getClass();
        boolean z = true;
        BcmSDK.LIZIZ(pageFinderVia, bcmParams, true);
        vV();
        C0O4F c0o4f = this.d;
        if (c0o4f != null) {
            c0o4f.LIZ(this, getLogTag());
        }
        C0O4F c0o4f2 = this.d;
        String str3 = null;
        if (c0o4f2 != null) {
            c0o4f2.LIZIZ(MallPageState.ON_CREATE, bundle, null);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        uV().LJIILJJIL = SystemClock.elapsedRealtime();
        uV().getClass();
        uV().LJIILL.put("initPageTime", Long.valueOf(jCurrentTimeMillis));
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(getLogTag());
        sb2.append("#onCreate(), btm=");
        sb2.append(strRelease);
        sb2.append(", has savedInstanceState=");
        if (bundle == null) {
            z = false;
        }
        sb2.append(z);
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb2));
        C0NG4.LIZLLL("MallHomeFragment");
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia2 = PageFinder.via((Fragment) this);
        BcmParams bcmParams2 = new BcmParams();
        MCTFMiddleware mCTFMiddleware = uV().LJIIIIZZ;
        if (mCTFMiddleware != null && (mallCategoryTabFragment3 = mCTFMiddleware.LIZ) != null) {
            str = mallCategoryTabFragment3.r;
        } else {
            str = null;
        }
        bcmParams2.put("previous_page", str);
        MCTFMiddleware mCTFMiddleware2 = uV().LJIIIIZZ;
        if (mCTFMiddleware2 != null && (mallCategoryTabFragment2 = mCTFMiddleware2.LIZ) != null) {
            str2 = mallCategoryTabFragment2.q;
        }
        bcmParams2.put("enter_from", str2);
        MCTFMiddleware mCTFMiddleware3 = uV().LJIIIIZZ;
        if (mCTFMiddleware3 != null && (mallCategoryTabFragment = mCTFMiddleware3.LIZ) != null) {
            str3 = mallCategoryTabFragment.B;
        }
        bcmParams2.put("delivery_unique_id", str3);
        btmSDK.setBcmPageParams(pageFinderVia2, bcmParams2, false);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void s7(Map<String, ? extends Object> map, Set<String> set) {
        MHFMiddleware mHFMiddlewareUV = uV();
        mHFMiddlewareUV.getClass();
        C0N3M.LIZJ(new ALambdaS288S0300000_14((Set) set, (Set<String>) map, (Map<String, ? extends Object>) mHFMiddlewareUV, (MHFMiddleware) 41));
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final View J0(String str, String str2) {
        IHomeBottomTabAbility bottomTabAbility;
        if (Intrinsics.areEqual(str2, "top")) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility == null) {
                return null;
            }
            return topTabAbility.getTabView(str);
        }
        if (!Intrinsics.areEqual(str2, "bottom") || (bottomTabAbility = EzHomePage.getBottomTabAbility()) == null) {
            return null;
        }
        return bottomTabAbility.getTabView(str);
    }

    @Override // X.C0N8K
    public final void rD(RefreshType refreshType, Function1<? super RefreshResult, Unit> function1) {
        IECNativeHomeContainer iECNativeHomeContainer;
        boolean z;
        Intrinsics.checkNotNullParameter(refreshType, "refreshType");
        ActivityResultCaller activityResultCaller = uV().LJIIIZ;
        if ((activityResultCaller instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCaller) != null) {
            if (refreshType != RefreshType.BOTTOM_TAP && refreshType != RefreshType.PULL) {
                z = false;
            } else {
                z = true;
            }
            iECNativeHomeContainer.uk(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("refresh_source", "bottom_tab")), true, false, false, z, new ALambdaS237S0300000_14(this, (MallHomeFragment) refreshType, (RefreshType) function1, (Function1<? super RefreshResult, Unit>) 51));
        }
    }

    @Override // X.C0N8K
    public final void Rs(boolean z, C0N94 source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if ((source instanceof C0N89) || (source instanceof C0N8N)) {
            if (z) {
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                PageShowParams pageShowParams = new PageShowParams();
                pageShowParams.setReuse(true);
                btmSDK.onPageShow((Fragment) this, (Boolean) null, pageShowParams);
            } else {
                BtmSDK.INSTANCE.onPageHide((Fragment) this, (Boolean) null);
            }
        }
        C0O4F c0o4f = this.d;
        if (c0o4f != null) {
            c0o4f.LIZIZ(MallPageState.VISIBILITY_CHANGED, null, new C0N6K(z, source));
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getLogTag());
        sb.append("#onTabVisibilityChanged, visible=");
        sb.append(z);
        sb.append(", type=");
        sb.append(source.getType());
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        C0NG4.LJIIJ("MallHomeFragment");
        super.onViewCreated(view, bundle);
        C0O4F c0o4f = this.d;
        if (c0o4f != null) {
            c0o4f.LIZIZ(MallPageState.ON_VIEW_CREATED, bundle, null);
        }
        IECNativeDataEngine iECNativeDataEngine = uV().LJIIJ;
        if (iECNativeDataEngine != null) {
            iECNativeDataEngine.LJ(System.currentTimeMillis());
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getLogTag());
        sb.append("#onViewCreated()");
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
        C0NG4.LJIIIZ("MallHomeFragment");
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void p3(String id, Boolean bool, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(id, "id");
        MallBackViewComponent mallBackViewComponent = uV().LIZLLL;
        if (mallBackViewComponent != null) {
            mallBackViewComponent.LJJ.LIZ(id, bool, jSONObject);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C11J8.LIZ();
        C0NG4.LJI("MallHomeFragment");
        IECNativeDataEngine iECNativeDataEngine = uV().LJIIJ;
        if (iECNativeDataEngine != null) {
            iECNativeDataEngine.LJIIJ(System.currentTimeMillis());
        }
        View viewLJIIIZ = C2236081CXb.LIZIZ.LJIIIZ(R.layout.__res_0x7f0d073b, getContext(), "homepage_mall");
        if (viewLJIIIZ == null) {
            viewLJIIIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d073b, viewGroup, false);
        }
        C0O4F c0o4f = this.d;
        if (c0o4f != null) {
            Intrinsics.checkNotNull(viewLJIIIZ);
            c0o4f.LIZLLL(viewLJIIIZ);
        }
        C0O4F c0o4f2 = this.d;
        if (c0o4f2 != null) {
            c0o4f2.LIZIZ(MallPageState.ON_CREATE_VIEW, bundle, null);
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getLogTag());
        sb.append("#onCreateView()");
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
        C0NG4.LJFF("MallHomeFragment");
        return viewLJIIIZ;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final Pair<Boolean, String> LLLZIL(String str, Object obj, Map<String, ? extends Object> map, Map<String, Object> map2) {
        C584710Mpm.LIZ(str, obj, map, map2);
        return null;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void LJJLIIIIJ(String trackLabel, List<String> list, Long l, String str, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(trackLabel, "trackLabel");
        ISendTrackService.LIZ.getClass();
        C930390aD4.LIZ().track(trackLabel, list, l, str, jSONObject);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void LJJJJZ(String tag, String label, String str, String creativeId, String str2, String str3, String str4, Map map) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(creativeId, "creativeId");
        IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class);
        if (iEShoppingHostService != null) {
            iEShoppingHostService.postAdEvent(tag, label, str, creativeId, str2, map, str3, str4);
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void f2(boolean z, String bubbleComponentID, String bubbleIcon, String bubbleText, int i, int i2, int i3, Function0<Unit> onSuccess, Function1<? super String, Unit> onFail) {
        Intrinsics.checkNotNullParameter(bubbleComponentID, "bubbleComponentID");
        Intrinsics.checkNotNullParameter(bubbleIcon, "bubbleIcon");
        Intrinsics.checkNotNullParameter(bubbleText, "bubbleText");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        MallTabAbility.LIZ(z, bubbleComponentID, bubbleIcon, bubbleText, i, onSuccess, onFail);
    }
}
