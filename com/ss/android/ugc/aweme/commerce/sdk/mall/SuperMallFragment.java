package com.ss.android.ugc.aweme.commerce.sdk.mall;

import X.C01ZB;
import X.C03WC;
import X.C0NFK;
import X.C0NFZ;
import X.C0O4A;
import X.C1027220cjF;
import X.C1027390cjW;
import X.C1B2O;
import X.C582970Mmy;
import X.C583840MoN;
import X.C587220Mtp;
import X.C594460NDd;
import X.C595190NFy;
import X.InterfaceC2210001BUt;
import Y.ACallableS401S0100000_14;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageShowParams;
import com.bytedance.android.btm.api.viewpager.BtmViewPagerUtils;
import com.bytedance.android.btm.api.viewpager.IBtmFragment;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.core.BPEATransmit;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.commerce.sdk.bubble.MallBubbleManager;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.p020enum.MallNeedGrassParams;
import com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.preload.ECMallColdStartResourcePreloadHelper;
import com.ss.android.ugc.aweme.commerce.sdk.mall.entrance.helper.MallRecommendInfoHelper;
import com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.MallTabAbility;
import com.ss.android.ugc.aweme.commerce.sdk.mall.message.handler.MallTabMessageHandler;
import com.ss.android.ugc.aweme.commerce.sdk.mall.trafficsupport.backview.MallBackViewComponent;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.legou.biz.api.quality.LegouExperimentServiceDefault;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public abstract class SuperMallFragment extends C1B2O implements InterfaceC2210001BUt, IBtmFragment {
    public String A;
    public String B;
    public Uri D;
    public Uri E;
    public MallBackViewComponent F;
    public boolean G;
    public C594460NDd o;
    public Map<String, ? extends Object> p;
    public String r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public long f9091t;
    public long u;
    public String v;
    public String w;
    public String x;
    public Map<String, Object> l = new LinkedHashMap();

    /* renamed from: m, reason: collision with root package name */
    public String f9090m = "";
    public final C587220Mtp n = new C587220Mtp(new C583840MoN(0));
    public String q = "";
    public String y = C0O4A.LIZLLL;
    public String z = "";
    public final List<String> C = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"slide", "click", "click_ecom_tab", "click_button_icon", "click_trans_tab", ""});
    public final Lazy H = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 859));
    public final Lazy I = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(530));

    /* renamed from: J, reason: collision with root package name */
    public final CompositeDisposable f9089J = new CompositeDisposable();
    public final MutableLiveData<Boolean> K = new MutableLiveData<>();
    public final Lazy L = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 860));

    public void AQ(Bundle bundle, boolean z) {
    }

    public boolean GV() {
        return false;
    }

    public Fragment JV() {
        return this;
    }

    public Fragment KV() {
        return null;
    }

    public void OK(Bundle bundle) {
    }

    public Map<String, Object> PV() {
        return null;
    }

    public boolean Rc() {
        return false;
    }

    public void WV(String str, String str2) {
    }

    public void aW() {
    }

    public void ak(boolean z) {
    }

    public void cW(User oldUser, User newUser) {
        Intrinsics.checkNotNullParameter(oldUser, "oldUser");
        Intrinsics.checkNotNullParameter(newUser, "newUser");
    }

    public void dC(String str, String str2, boolean z) {
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/commerce/sdk/mall/SuperMallFragment";
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SuperMallFragment";
    }

    public void gf() {
    }

    public boolean lS() {
        return false;
    }

    @Override // X.InterfaceC2210001BUt
    public void ro(String str) {
    }

    public void s7(Map<String, ? extends Object> map, Set<String> set) {
    }

    public boolean sr() {
        return false;
    }

    @Override // X.C1B2O
    public void vV(long j) {
    }

    public Map<String, Object> NV() {
        return this.l;
    }

    @Override // com.bytedance.android.btm.api.viewpager.IBtmFragment
    public final Boolean disableUserVisibleHint() {
        return Boolean.TRUE;
    }

    public HashMap<String, String> CV() {
        return new HashMap<>();
    }

    public final MallRecommendInfoHelper RV() {
        return (MallRecommendInfoHelper) this.H.getValue();
    }

    public final IAccountUserService SV() {
        Object value = this.I.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (IAccountUserService) value;
    }

    public void ZV() {
        MallBubbleManager.LIZ.getClass();
        MallBubbleManager.LJ = null;
        MallTabMessageHandler.LIZLLL = null;
        MallTabAbility.LIZLLL = null;
    }

    public final void fW() {
        MallTabMessageHandler.LIZIZ();
        MallBubbleManager.LIZ.getClass();
        MallBubbleManager.LIZJ = null;
        UV(true);
    }

    public String OV() {
        C0NFK c0nfk = C0NFK.LIZ;
        View view = getView();
        c0nfk.getClass();
        return C0NFK.LIZ("c0951.d1186", false, view, null);
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        SV().removeUserChangeListener((C0NFZ) this.L.getValue());
        this.f9089J.dispose();
        MallTabAbility.LIZJ = null;
    }

    public final void TV() {
        MallBubbleManager.LIZ.getClass();
        String strLIZLLL = MallBubbleManager.LIZLLL();
        if (strLIZLLL == null) {
            strLIZLLL = MallTabMessageHandler.LJII();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        linkedHashMap.put("current_xtab_toast_info", strLIZLLL);
        s7(linkedHashMap, null);
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onPause() {
        Intrinsics.checkNotNullExpressionValue(getClass().getSimpleName(), "getSimpleName(...)");
        C582970Mmy.LIZ.getClass();
        Npth.addTags(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("native_mall_scene", null)));
        super.onPause();
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onResume() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        C582970Mmy.LIZ.getClass();
        Npth.addTags(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("native_mall_scene", simpleName)));
        super.onResume();
    }

    public final void EV() {
        Map<String, Object> map = this.l;
        IPadCommonServiceDelegate iPadCommonServiceDelegate = IPadCommonServiceDelegate.INSTANCE;
        map.put("is_android_pad", Integer.valueOf(iPadCommonServiceDelegate.isPad() ? 1 : 0));
        Map<String, Object> map2 = this.l;
        IFoldCommonServiceDelegate iFoldCommonServiceDelegate = IFoldCommonServiceDelegate.INSTANCE;
        map2.put("is_android_fold", Integer.valueOf(iFoldCommonServiceDelegate.isFoldDevice() ? 1 : 0));
        this.l.put("is_andriod_pad", Integer.valueOf(iPadCommonServiceDelegate.isPad() ? 1 : 0));
        this.l.put("is_andriod_fold", Integer.valueOf(iFoldCommonServiceDelegate.isFoldDevice() ? 1 : 0));
    }

    public final void eW(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f9090m = str;
    }

    @Override // X.C1B2O
    public final void handlePageStop(boolean z) {
        super.handlePageStop(z);
        BtmSDK.INSTANCE.onPageHide((Fragment) this, (Boolean) null);
    }

    public static boolean HV(SuperMallFragment superMallFragment) {
        superMallFragment.getClass();
        ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
        String str = superMallFragment.r;
        if (str == null) {
            str = "";
        }
        return iCommerceServiceLIZIZ.isMallNeedGetGrassParams(str);
    }

    public static void dW(SuperMallFragment superMallFragment) {
        superMallFragment.getClass();
        boolean zTransmitTokenInfo = BPEATransmit.transmitTokenInfo("bpea-mall_request_location", "pvwc");
        try {
            superMallFragment.IV(false);
        } finally {
            if (zTransmitTokenInfo) {
                BPEATransmit.restore();
            }
        }
    }

    @Override // X.C1B2O
    public final void handlePageResume(boolean z) {
        super.handlePageResume(z);
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageShowParams pageShowParams = new PageShowParams();
        pageShowParams.setReuse(true);
        btmSDK.onPageShow((Fragment) this, (Boolean) null, pageShowParams);
    }

    @Override // X.C1B2O, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        BtmViewPagerUtils btmViewPagerUtils = BtmViewPagerUtils.INSTANCE;
        PageShowParams pageShowParams = new PageShowParams();
        pageShowParams.setReuse(true);
        btmViewPagerUtils.setUserVisibleHint(this, z, pageShowParams);
    }

    public final String MV(String str) {
        String str2;
        if (C01ZB.LIZ) {
            ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
            C595190NFy.LIZ.getClass();
            String strLIZ = C595190NFy.LIZ(str);
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            String str3 = iCommerceServiceLIZIZ.getGrassParams(strLIZ, str2).get(MallNeedGrassParams.FEED_TOMALL_STYLE.getValue());
            if (HV(this) && !TextUtils.isEmpty(str3)) {
                return str3;
            }
        }
        return str;
    }

    public final void IV(boolean z) {
        if (z) {
            C03WC.LIZ(Single.fromCallable(new ACallableS401S0100000_14(this, 11)).subscribeOn(Schedulers.single()).observeOn(AndroidSchedulers.mainThread()).subscribe(), this.f9089J);
            return;
        }
        if (!Intrinsics.areEqual(this.K.getValue(), Boolean.TRUE) || !C01ZB.LJ) {
            return;
        }
        LegouExperimentServiceDefault.LJIJJ().LJIIZILJ();
        SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
        if (!companion.isLocationEnabled()) {
            return;
        }
        SimpleLocationHelper instance = companion.getINSTANCE();
        TokenCert tokenCertWith = TokenCert.Companion.with("bpea-mall_request_location");
        tokenCertWith.auth("pvwc");
        instance.tryToLocate(tokenCertWith, null);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        C582970Mmy.LIZ.getClass();
        Npth.addTags(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("native_mall_scene", simpleName)));
        this.K.setValue(Boolean.valueOf(SV().isLogin()));
        SV().addUserChangeListener((C0NFZ) this.L.getValue());
        super.onCreate(bundle);
        ECMallColdStartResourcePreloadHelper.LJJIJIIJI = Long.valueOf(System.currentTimeMillis());
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void FV(java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r0 = "pageName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.Boolean r0 = X.C594980NFd.LIZ
            r4 = 0
            r2 = 1
            if (r0 != 0) goto L1d
            com.bytedance.ies.abmock.ABManager r3 = com.bytedance.ies.abmock.ABManager.getInstance()
            r1 = 31744(0x7c00, float:4.4483E-41)
            java.lang.String r0 = "iesec_mall_ohr_hande_enable"
            boolean r0 = r3.getBooleanValue(r2, r0, r1, r4)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            X.C594980NFd.LIZ = r0
        L1d:
            java.lang.Boolean r1 = X.C594980NFd.LIZ
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L7c
            X.0CWu r0 = X.C320400CaR.LIZ()
            java.util.List r0 = r0.LIZIZ()
            if (r0 == 0) goto L7c
            boolean r0 = r0.contains(r7)
            if (r0 != r2) goto L7c
            X.0CWu r0 = X.C320400CaR.LIZ()
            java.lang.String r3 = r0.LIZ()
            java.util.Map<java.lang.String, java.lang.Object> r1 = r6.l
            r5 = 0
            if (r3 == 0) goto L4b
            int r0 = r3.hashCode()
            switch(r0) {
                case -1925790184: goto L89;
                case -1164565767: goto L98;
                case 254408752: goto La7;
                case 559346804: goto Lb6;
                default: goto L4b;
            }
        L4b:
            java.lang.String r4 = ""
            if (r5 == 0) goto L87
            int r0 = r5.intValue()
            if (r0 != r2) goto L7d
            java.lang.String r2 = "left"
        L57:
            java.lang.String r0 = "ohr_hand_result"
            r1.put(r0, r2)
            java.util.Map<java.lang.String, java.lang.Object> r1 = r6.l
            if (r3 != 0) goto L61
            r3 = r4
        L61:
            java.lang.String r0 = "ohr_hande_strategy"
            r1.put(r0, r3)
            java.util.Map<java.lang.String, java.lang.Object> r2 = r6.l
            X.0CWu r0 = X.C320400CaR.LIZ()
            java.util.List r1 = r0.LIZIZ()
            if (r1 != 0) goto L77
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        L77:
            java.lang.String r0 = "ohr_page_name"
            r2.put(r0, r1)
        L7c:
            return
        L7d:
            int r2 = r5.intValue()
            r0 = 2
            if (r2 != r0) goto L87
            java.lang.String r2 = "right"
            goto L57
        L87:
            r2 = r4
            goto L57
        L89:
            java.lang.String r0 = "session_preferred"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L4b
            com.ss.android.ugc.aweme.ml.api.SmartOHRService r0 = X.C1212510hY6.LIZ
            X.0b2S r0 = r0.LIZJ(r2)
            goto Lc4
        L98:
            java.lang.String r0 = "most_used"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L4b
            com.ss.android.ugc.aweme.ml.api.SmartOHRService r0 = X.C1212510hY6.LIZ
            X.0b2S r0 = r0.mostUsedHand(r2)
            goto Lc4
        La7:
            java.lang.String r0 = "last_predict"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L4b
            com.ss.android.ugc.aweme.ml.api.SmartOHRService r0 = X.C1212510hY6.LIZ
            X.0b2S r0 = r0.LIZ()
            goto Lc4
        Lb6:
            java.lang.String r0 = "recently_used"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L4b
            com.ss.android.ugc.aweme.ml.api.SmartOHRService r0 = X.C1212510hY6.LIZ
            X.0NFw r0 = r0.getRecentlyUsedHand()
        Lc4:
            if (r0 == 0) goto L4b
            int r0 = r0.LIZ()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            goto L4b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment.FV(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void UV(boolean r7) {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.commerce.sdk.bubble.MallBubbleManager r0 = com.ss.android.ugc.aweme.commerce.sdk.bubble.MallBubbleManager.LIZ
            r0.getClass()
            java.lang.String r5 = com.ss.android.ugc.aweme.commerce.sdk.bubble.MallBubbleManager.LIZLLL()
            if (r5 != 0) goto Lf
            java.lang.String r5 = com.ss.android.ugc.aweme.commerce.sdk.mall.message.handler.MallTabMessageHandler.LJII()
        Lf:
            java.lang.String r0 = com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.MallTabAbility.LIZJ
            if (r0 == 0) goto L86
            int r0 = r0.length()
            if (r0 <= 0) goto L86
            r0 = 1
        L1a:
            java.lang.String r4 = "current_xtab_toast_info"
            r3 = 0
            if (r0 != 0) goto L27
            if (r5 == 0) goto L69
            int r0 = r5.length()
            if (r0 <= 0) goto L69
        L27:
            boolean r0 = r6.G
            if (r0 == 0) goto L64
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            java.lang.String r1 = ""
            if (r5 != 0) goto L67
            r0 = r1
        L35:
            r2.put(r4, r0)
            java.util.Map<java.lang.String, java.lang.Object> r0 = r6.l
            if (r5 == 0) goto L3d
            r1 = r5
        L3d:
            r0.put(r4, r1)
            r6.s7(r2, r3)
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            java.util.Map r1 = r6.NV()
            if (r1 == 0) goto L53
            java.lang.String r0 = "ec_extra"
            r2.put(r0, r1)
        L53:
            com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.MallTabAbility.LIZJ = r5
            androidx.fragment.app.Fragment r1 = r6.KV()
            boolean r0 = r1 instanceof com.bytedance.android.shopping.api.mall.IECNativeHomeContainer
            if (r0 == 0) goto L64
            com.bytedance.android.shopping.api.mall.IECNativeHomeContainer r1 = (com.bytedance.android.shopping.api.mall.IECNativeHomeContainer) r1
            if (r1 == 0) goto L64
            r1.HB(r2)
        L64:
            com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.MallTabAbility.LIZJ = r5
            return
        L67:
            r0 = r5
            goto L35
        L69:
            java.util.Map r0 = r6.NV()
            if (r0 == 0) goto L84
            java.lang.Object r1 = r0.get(r4)
        L73:
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto L64
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L64
            int r0 = r1.length()
            if (r0 <= 0) goto L64
            if (r7 == 0) goto L64
            goto L27
        L84:
            r1 = r3
            goto L73
        L86:
            r0 = 0
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment.UV(boolean):void");
    }

    public void LLLLLLLLLL(String type, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    public void notifyMallBlockPopups(boolean z, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
    }

    public static String VV(String str, String str2) {
        boolean z;
        JSONObject jSONObjectPut;
        boolean z2 = false;
        if (str2 != null && str2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            if (str == null || str.length() == 0) {
                z2 = true;
            }
            if (!z2) {
                try {
                    JSONObject jSONObjectLJ = C1027390cjW.LJ(str);
                    if (jSONObjectLJ != null && (jSONObjectPut = jSONObjectLJ.put("enter_method", str2)) != null) {
                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPut);
                    }
                    return null;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.sup1", "insenmettjstr", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ec  */
    /* JADX WARN: Type inference failed for: r0v62, types: [T, kotlin.Unit] */
    @Override // X.InterfaceC2210001BUt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.String> LJLL(com.ss.android.ugc.aweme.homepage.api.constant.MainPageMobEvent r23, X.C1BKW r24) {
        /*
            Method dump skipped, instructions count: 662
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment.LJLL(com.ss.android.ugc.aweme.homepage.api.constant.MainPageMobEvent, X.1BKW):java.util.Map");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e7  */
    @Override // X.InterfaceC2210001BUt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo(java.lang.String r17, java.lang.String r18, java.lang.String r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment.mo(java.lang.String, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void XV(java.lang.String r36, java.lang.String r37, java.lang.String r38, java.lang.String r39, java.lang.String r40, java.util.HashMap<java.lang.String, java.lang.String> r41, java.util.Map<java.lang.String, ? extends java.lang.Object> r42) {
        /*
            Method dump skipped, instructions count: 896
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment.XV(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.HashMap, java.util.Map):void");
    }

    public static void BV(boolean z, String bubbleComponentID, String bubbleIcon, String bubbleText, int i, int i2, int i3, Function0 onSuccess, Function1 onFail) {
        Intrinsics.checkNotNullParameter(bubbleComponentID, "bubbleComponentID");
        Intrinsics.checkNotNullParameter(bubbleIcon, "bubbleIcon");
        Intrinsics.checkNotNullParameter(bubbleText, "bubbleText");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        MallTabAbility.LIZ(z, bubbleComponentID, bubbleIcon, bubbleText, i, onSuccess, onFail);
    }
}
