package com.bytedance.android.shopping.mall.homepage.component;

import X.C0NFK;
import X.C582510MmE;
import X.C582590MmM;
import X.C582630MmQ;
import X.C582920Mmt;
import X.C583750MoE;
import X.C583840MoN;
import X.C583850MoO;
import X.C583870MoQ;
import X.C585360Mqp;
import X.C587220Mtp;
import X.C588060MvB;
import X.C588210MvQ;
import X.C589050Mwm;
import X.C589400MxL;
import X.C589520MxX;
import X.C591460N1p;
import X.C615020NxZ;
import X.InterfaceC582360Mlz;
import X.InterfaceC582490MmC;
import X.InterfaceC582710MmY;
import X.InterfaceC582760Mmd;
import X.InterfaceC583390Mne;
import X.InterfaceC583500Mnp;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.card.event.ECEvent;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.android.ec.hybrid.service.ECAppStateManager;
import com.bytedance.android.shopping.api.mall.IECNativeHomeArgument;
import com.bytedance.android.shopping.api.mall.IECNativeHomeHost;
import com.bytedance.android.shopping.api.mall.categorytab.CategoryTabId;
import com.bytedance.android.shopping.api.mall.model.SkinConfig;
import com.bytedance.android.shopping.api.mall.model.SkinConfigPage;
import com.bytedance.android.shopping.api.mall.model.SkinConfigStyle;
import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import com.bytedance.android.shopping.mall.homepage.ECMallFragment;
import com.bytedance.android.shopping.mall.homepage.MallUtil;
import com.bytedance.android.shopping.mall.homepage.tools.ECMallFavoriteSectionHelper;
import com.bytedance.android.shopping.mall.utils.ECMallSkinManager;
import com.bytedance.android.shopping.mall.widget.ECDetectableFrameLayout;
import com.bytedance.android.shopping.mall.widget.ECTouchEventDetector;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECFMiddleware extends C582920Mmt {
    public final ECMallFragment LIZ;
    public final C582630MmQ LIZIZ;
    public IECNativeHomeHost LIZJ;
    public ECMallFeed LIZLLL;
    public ECHybridListEngine LJ;
    public final Lazy LJFF;
    public Long LJI;
    public final Lazy LJII;
    public final C582510MmE LJIIIIZZ;
    public final ECAppStateManager LJIIIZ;
    public final TransmitHandler LJIIJ;
    public final MutableLiveData<Integer> LJIIJJI;
    public final Lazy LJIIL;
    public boolean LJIILIIL;
    public long LJIILJJIL;
    public InterfaceC582360Mlz LJIILL;
    public InterfaceC582760Mmd LJIILLIIL;
    public InterfaceC583500Mnp LJIIZILJ;
    public InterfaceC582710MmY LJIJ;
    public String LJIJI;
    public ViewGroup LJIJJ;
    public ViewGroup LJIJJLI;
    public ViewGroup LJIL;
    public ViewGroup LJJ;
    public ViewGroup LJJI;
    public String LJJIFFI;
    public final ECMallSkinManager LJJII;
    public C591460N1p LJJIII;
    public final Lazy LJJIIJ;
    public final Lazy LJJIIJZLJL;
    public final Lazy LJJIIZ;
    public final Lazy LJJIIZI;
    public String LJJIJ;
    public C588060MvB LJJIJIIJI;
    public boolean LJJIJIIJIL;
    public final Lazy LJJIJIL;
    public final Lazy LJJIJL;
    public volatile InterfaceC582490MmC LJJIJLIJ;
    public final C582590MmM LJJIL;

    public final boolean LJIJ() {
        return this.LJJII.LIZ();
    }

    public final boolean LIZJ() {
        return ((Boolean) this.LJJIIZI.getValue()).booleanValue();
    }

    public final String LJI() {
        if (this.LJJII.LIZ()) {
            return "dark";
        }
        return "light";
    }

    public final IECNativeHomeArgument LJIIJJI() {
        return (IECNativeHomeArgument) this.LJFF.getValue();
    }

    public final Map<String, Object> LJIILIIL() {
        Map<String, Object> queryMap;
        IECNativeHomeHost iECNativeHomeHost = this.LIZJ;
        if (iECNativeHomeHost == null || (queryMap = iECNativeHomeHost.getQueryMap()) == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        return queryMap;
    }

    public final String LJIILLIIL() {
        return (String) this.LJIIL.getValue();
    }

    public final boolean LJIJI() {
        return ((Boolean) this.LJJIIZ.getValue()).booleanValue();
    }

    public final boolean LJIJJ() {
        return ((Boolean) this.LJJIIJZLJL.getValue()).booleanValue();
    }

    public final C588210MvQ LJIL() {
        if (this.LJJIJIIJIL) {
            return null;
        }
        return this.LJJIJIIJI.LIZ();
    }

    public final InterfaceC582710MmY LIZIZ() {
        InterfaceC582710MmY interfaceC582710MmY = null;
        if (!LJIJJ()) {
            return null;
        }
        if (this.LJIJ == null) {
            Fragment fragment = C585360Mqp.LIZ;
            if (fragment != null) {
                interfaceC582710MmY = (InterfaceC582710MmY) C615020NxZ.LIZIZ(InterfaceC582710MmY.class, fragment);
            }
            this.LJIJ = interfaceC582710MmY;
        }
        return this.LJIJ;
    }

    public final InterfaceC582760Mmd LIZLLL() {
        InterfaceC582760Mmd interfaceC582760Mmd = null;
        if (!LJIJJ()) {
            return null;
        }
        if (this.LJIILLIIL == null) {
            Fragment fragment = C585360Mqp.LIZ;
            if (fragment != null) {
                interfaceC582760Mmd = (InterfaceC582760Mmd) C615020NxZ.LIZIZ(InterfaceC582760Mmd.class, fragment);
            }
            this.LJIILLIIL = interfaceC582760Mmd;
        }
        return this.LJIILLIIL;
    }

    public final InterfaceC582360Mlz LJ() {
        InterfaceC582360Mlz interfaceC582360Mlz = null;
        if (!LJIJJ()) {
            return null;
        }
        if (this.LJIILL == null) {
            Fragment fragment = C585360Mqp.LIZ;
            if (fragment != null) {
                interfaceC582360Mlz = (InterfaceC582360Mlz) C615020NxZ.LIZIZ(InterfaceC582360Mlz.class, fragment);
            }
            this.LJIILL = interfaceC582360Mlz;
        }
        return this.LJIILL;
    }

    public final InterfaceC583500Mnp LJFF() {
        if (!LJIJJ()) {
            return null;
        }
        if (this.LJIIZILJ == null) {
            this.LJIIZILJ = C585360Mqp.LIZLLL();
        }
        return this.LJIIZILJ;
    }

    public final ViewGroup LJIILJJIL() {
        if (this.LJJI == null) {
            ViewGroup viewGroup = this.LJJ;
            if (viewGroup == null) {
                View view = this.LIZ.getView();
                if (view != null) {
                    viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.g1g);
                } else {
                    viewGroup = null;
                }
            }
            this.LJJI = viewGroup;
        }
        return this.LJJI;
    }

    public final String LIZ() {
        if (Intrinsics.areEqual(LJIIJ(), "xtab_homepage")) {
            if (LJIJI()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("xtab_homepage_");
                sb.append(LJIIZILJ());
                return StringBuilderCache.release(sb);
            }
            return null;
        }
        IECNativeHomeArgument iECNativeHomeArgumentLJIIJJI = LJIIJJI();
        if (iECNativeHomeArgumentLJIIJJI != null) {
            return iECNativeHomeArgumentLJIIJJI.getDataEngineTag();
        }
        return null;
    }

    public final String LJIIIIZZ() {
        String str;
        Map<String, Object> queryMap;
        if (this.LJJIFFI.length() == 0) {
            IECNativeHomeHost iECNativeHomeHost = this.LIZJ;
            Object obj = null;
            if (iECNativeHomeHost != null && (queryMap = iECNativeHomeHost.getQueryMap()) != null) {
                obj = queryMap.get("enter_from");
            }
            if (!(obj instanceof String) || (str = (String) obj) == null) {
                str = "";
            }
            this.LJJIFFI = str;
        }
        return this.LJJIFFI;
    }

    public final String LJIIJ() {
        String str;
        Map<String, Object> queryMap;
        if (this.LJIJI.length() == 0) {
            IECNativeHomeHost iECNativeHomeHost = this.LIZJ;
            Object obj = null;
            if (iECNativeHomeHost != null && (queryMap = iECNativeHomeHost.getQueryMap()) != null) {
                obj = queryMap.get("page_name");
            }
            if (!(obj instanceof String) || (str = (String) obj) == null) {
                str = "homepage";
            }
            this.LJIJI = str;
        }
        return this.LJIJI;
    }

    public final InterfaceC582490MmC LJIIL() {
        if (((Boolean) this.LJJIJIL.getValue()).booleanValue()) {
            Lazy lazy = ECMallLogUtil.LIZ;
            ECMallLogUtil.LIZLLL(C589400MxL.LIZIZ, "popupUseNewComponent = true, use popupLayerAbility");
            C582630MmQ c582630MmQ = this.LIZIZ;
            if (c582630MmQ.LIZJ == null) {
                c582630MmQ.LIZJ = (InterfaceC583390Mne) C615020NxZ.LIZIZ(InterfaceC583390Mne.class, c582630MmQ.LIZ);
            }
            return c582630MmQ.LIZJ;
        }
        Lazy lazy2 = ECMallLogUtil.LIZ;
        ECMallLogUtil.LIZLLL(C589400MxL.LIZIZ, "popupUseNewComponent = false, use popupManager");
        return this.LJJIJLIJ;
    }

    public final ViewGroup LJIILL() {
        ECDetectableFrameLayout eCDetectableFrameLayout;
        if (this.LJIL == null) {
            ViewGroup viewGroup = this.LJIJJLI;
            if (viewGroup == null) {
                View view = this.LIZ.getView();
                if (view != null) {
                    viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._02h_res_0x7f0aaff5);
                } else {
                    viewGroup = null;
                }
            }
            this.LJIL = viewGroup;
            if ((viewGroup instanceof ECDetectableFrameLayout) && (eCDetectableFrameLayout = (ECDetectableFrameLayout) viewGroup) != null) {
                eCDetectableFrameLayout.setTouchEventDetector(this.LJJIL);
            }
        }
        return this.LJIL;
    }

    public final String LJIIZILJ() {
        String id;
        if (this.LJJIJ.length() == 0) {
            Object obj = LJIILIIL().get("tab_id");
            if (obj == null || (id = obj.toString()) == null) {
                id = CategoryTabId.HOME.getId();
            }
            this.LJJIJ = id;
        }
        return this.LJJIJ;
    }

    public final String LJII() {
        SkinConfig skinConfig;
        SkinConfigStyle light;
        SkinConfigPage pageStyle;
        SkinConfigStyle dark;
        try {
            skinConfig = (SkinConfig) new Gson().fromJson(this.LJJII.LIZJ, SkinConfig.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.com3.ECFMiddleware", "gdou2skii", "java/lang/Exception", ProfileManager.VERSION);
            skinConfig = new SkinConfig(null, null, null);
            IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
            if (iHybridHostServiceObtainECHostService != null) {
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                iHybridHostServiceObtainECHostService.ensureNotReachHere(message);
            }
        }
        if (LJIJ()) {
            if (skinConfig == null || (dark = skinConfig.getDark()) == null || (pageStyle = dark.getPageStyle()) == null) {
                return null;
            }
        } else if (skinConfig == null || (light = skinConfig.getLight()) == null || (pageStyle = light.getPageStyle()) == null) {
            return null;
        }
        return pageStyle.getBgUrl();
    }

    public final Map<String, Object> LJIIIZ() {
        C587220Mtp c587220MtpLLIIIL;
        C583840MoN c583840MoN;
        Float f;
        String strLJI = LJI();
        HybridAppInfoService.INSTANCE.getClass();
        Map<String, Object> mapMutableMapOf = null;
        if (HybridAppInfoService.LJII()) {
            mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("appTheme", strLJI));
            IECNativeHomeHost iECNativeHomeHost = this.LIZJ;
            if (iECNativeHomeHost != null && (c587220MtpLLIIIL = iECNativeHomeHost.LLIIIL()) != null && (c583840MoN = c587220MtpLLIIIL.LIZ) != null) {
                Integer num = c583840MoN.LIZ;
                if (num != null && num.intValue() > 0) {
                    mapMutableMapOf.put("mallContainerRealWidth", num);
                }
                if (c583840MoN != null) {
                    Float f2 = c583840MoN.LIZIZ;
                    if (f2 != null) {
                        mapMutableMapOf.put("mallContainerMarginLeft", f2);
                    }
                    if (c583840MoN != null && (f = c583840MoN.LIZJ) != null) {
                        mapMutableMapOf.put("mallContainerMarginRight", f);
                    }
                }
            }
        }
        return mapMutableMapOf;
    }

    public final Map<String, String> LJIJJLI() {
        String string;
        Lazy lazy = MallUtil.LIZ;
        Long l = this.LJI;
        String pageName = LJIIJ();
        String enterFrom = LJIIIIZZ();
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (l == null || (string = l.toString()) == null) {
            string = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        return MapsKt__MapsKt.mapOf(TuplesKt.to("na_offline_version", string), TuplesKt.to("na_page_name", pageName), TuplesKt.to("enter_from", enterFrom), TuplesKt.to("mall_hybrid_monitor_vid", MallUtil.LIZ.getValue()));
    }

    /* JADX WARN: Type inference failed for: r0v31, types: [X.0MmM] */
    public ECFMiddleware(ECMallFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
        this.LIZIZ = new C582630MmQ(fragment);
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 320));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 321));
        this.LJIIIIZZ = new C582510MmE();
        this.LJIIIZ = new ECAppStateManager();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ECFMiddleware_<init>_handler");
        this.LJIIJ = transmitHandler;
        this.LJIIJJI = new MutableLiveData<>();
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 322));
        this.LJIJI = "";
        this.LJJIFFI = "";
        this.LJJII = new ECMallSkinManager(this);
        this.LJJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 317));
        this.LJJIIJZLJL = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 319));
        this.LJJIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 318));
        this.LJJIIZI = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 316));
        this.LJJIJ = "";
        this.LJJIJIIJI = new C588060MvB();
        this.LJJIJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(304));
        this.LJJIJL = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(303));
        this.LJJIL = new ECTouchEventDetector() { // from class: X.0MmM
            @Override // com.bytedance.android.shopping.mall.widget.ECTouchEventDetector
            public final void LIZ() {
                LIZLLL(false);
            }

            @Override // com.bytedance.android.shopping.mall.widget.ECTouchEventDetector
            public final void LIZIZ() {
                LIZLLL(true);
            }

            public final void LIZLLL(boolean z) {
                ECEventCenter.enqueueEvent(new ECEvent(System.currentTimeMillis(), "ec.mallFeedDidClick", this.LJII.LJIILLIIL(), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_long_click", Boolean.valueOf(z))), false, false));
            }

            @Override // com.bytedance.android.shopping.mall.widget.ECTouchEventDetector
            public final void LIZJ(int i, int i2, int i3, int i4) throws JSONException {
                ECMallFeed eCMallFeed = this.LJII.LIZLLL;
                if (eCMallFeed != null) {
                    eCMallFeed.LJJIJIIJI(i, i2, i3, i4);
                }
            }
        };
    }

    public final void LJJ(C589520MxX monitorBean) throws JSONException {
        Intrinsics.checkNotNullParameter(monitorBean, "monitorBean");
        if (monitorBean.LJIL) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "LYNX_RENDER_LOG");
        jSONObject.put("res_version", this.LJI);
        C0NFK c0nfk = C0NFK.LIZ;
        Integer reportSlardar = null;
        String strHV = this.LIZ.HV(false, null);
        c0nfk.getClass();
        C0NFK.LJ(strHV, jSONObject);
        jSONObject.put("page_name", LJIIJ());
        jSONObject.putOpt("enter_from", LJIIIIZZ());
        jSONObject.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        String str = ((ECMallFavoriteSectionHelper) this.LJJIIJ.getValue()).LJIJI;
        if (str == null) {
            str = "";
        }
        jSONObject.put("log_id", str);
        jSONObject.put("lynx_schema", monitorBean.LJFF());
        jSONObject.put("error_msg", monitorBean.LIZIZ());
        jSONObject.put("perf_dict", monitorBean.LJ());
        jSONObject.put("detail", new JSONObject(GsonProtectorUtils.toJson(new Gson(), C589520MxX.LIZ(monitorBean, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, false, 8388078))));
        C589050Mwm c589050Mwm = C589050Mwm.LIZ;
        IECNativeHomeArgument iECNativeHomeArgumentLJIIJJI = LJIIJJI();
        if (iECNativeHomeArgumentLJIIJJI != null) {
            reportSlardar = iECNativeHomeArgumentLJIIJJI.getReportSlardar();
        }
        C589050Mwm.LIZIZ(c589050Mwm, jSONObject, reportSlardar, false, 12);
    }

    public final void LJJI(String str, String str2, boolean z) {
        boolean zBooleanValue;
        SkinConfig skinConfig;
        IHybridHostService iHybridHostServiceObtainECHostService;
        ECMallSkinManager eCMallSkinManager = this.LJJII;
        eCMallSkinManager.LIZJ = str;
        Boolean boolIsDarkMode = C583850MoO.LIZ(str).isDarkMode();
        boolean zBooleanValue2 = false;
        if (boolIsDarkMode != null) {
            zBooleanValue = boolIsDarkMode.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (!Intrinsics.areEqual(eCMallSkinManager.LIZIZ().getValue(), Boolean.valueOf(zBooleanValue))) {
            eCMallSkinManager.LIZIZ().setValue(Boolean.valueOf(zBooleanValue));
        }
        if (eCMallSkinManager.LIZ.LIZJ()) {
            try {
                Object objFromJson = new Gson().fromJson(eCMallSkinManager.LIZJ, SkinConfig.class);
                Intrinsics.checkNotNull(objFromJson, "null cannot be cast to non-null type com.bytedance.android.shopping.api.mall.model.SkinConfig");
                skinConfig = (SkinConfig) objFromJson;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ut.ECMallSkinManager", "uski", "java/lang/Exception", ProfileManager.VERSION);
                skinConfig = new SkinConfig(null, null, null);
                IHybridHostService iHybridHostServiceObtainECHostService2 = ECHybrid.INSTANCE.obtainECHostService();
                if (iHybridHostServiceObtainECHostService2 != null) {
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    iHybridHostServiceObtainECHostService2.ensureNotReachHere(message);
                }
            }
            C583870MoQ c583870MoQ = new C583870MoQ(skinConfig, str, str2, z, Boolean.valueOf(zBooleanValue));
            InterfaceC582360Mlz interfaceC582360MlzLJ = eCMallSkinManager.LIZ.LJ();
            if (interfaceC582360MlzLJ != null) {
                interfaceC582360MlzLJ.z3(c583870MoQ);
            }
        }
        Context context = eCMallSkinManager.LIZ.LIZ.getContext();
        if (!z && context != null) {
            String str3 = eCMallSkinManager.LIZJ;
            String strLIZ = eCMallSkinManager.LIZ.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            if (strLIZ == null || strLIZ.length() == 0) {
                strLIZ = "default";
            }
            sb.append(strLIZ);
            sb.append("_douyin_skin");
            String strRelease = StringBuilderCache.release(sb);
            if (str3 == null) {
                if (C583750MoE.LIZLLL(context, "ec_mall_cache_storage").contains(strRelease)) {
                    C583750MoE.LIZLLL(context, "ec_mall_cache_storage").edit().remove(strRelease).apply();
                }
            } else {
                C583750MoE.LJII(context, strRelease, str3);
            }
            if (((Boolean) eCMallSkinManager.LJ.getValue()).booleanValue() && (iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService()) != null) {
                String strLJIIJ = eCMallSkinManager.LIZ.LJIIJ();
                Boolean value = eCMallSkinManager.LIZIZ().getValue();
                if (value != null) {
                    zBooleanValue2 = value.booleanValue();
                }
                iHybridHostServiceObtainECHostService.updateThemeStorage(context, strLJIIJ, zBooleanValue2);
            }
        }
    }
}
