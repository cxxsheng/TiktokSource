package com.bytedance.android.shopping.anchorv4.components;

import X.C0D0O;
import X.C0H3X;
import X.C2347641GoJ;
import X.C2347651GoK;
import X.C2347661GoL;
import X.C326810Ckm;
import X.C332270Cta;
import X.C334320Cwt;
import X.C343870DTi;
import X.InterfaceC2347681GoN;
import X.InterfaceC441840HEd;
import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECScreenCaptureHelper;
import com.bytedance.android.ec.core.utils.ECUrlUtil;
import com.bytedance.android.ec.core.utils.OnECScreenCaptureListener;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.host.api.core.api.IECMonitorService;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.host.api.share.IECSaveQrCodeService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import com.bytedance.android.shopping.anchorv4.components.ScreenCaptureManager;
import com.bytedance.android.shopping.anchorv4.data.AnchorV4DataManager;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.helper.shot.ECScreenshotWatcher;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS246S1100000_51;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class ScreenCaptureManager {
    public static final /* synthetic */ int LJII = 0;
    public final Context LIZ;
    public final AnchorV4VM LIZIZ;
    public final PageFinder LIZJ;
    public final InterfaceC2347681GoN LIZLLL;
    public final Lazy LJ;
    public final ScreenCaptureManager$screenShotListener$1 LJFF;
    public final C2347641GoJ LJI;

    public final String LIZLLL() {
        String screenShotParams;
        String strOptString;
        CommonMeta commonMetaBl1 = this.LIZIZ.bl1();
        if (commonMetaBl1 != null) {
            screenShotParams = commonMetaBl1.getScreenShotParams();
        } else {
            screenShotParams = null;
        }
        JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(screenShotParams);
        if (jSONObjectOrNull == null || (strOptString = jSONObjectOrNull.optString("product_id")) == null) {
            return null;
        }
        return strOptString;
    }

    public final boolean LIZ() {
        Boolean boolValueOf;
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VM = this.LIZIZ;
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
        if (anchorV4TrackerImplLIZIZ != null) {
            anchorV4TrackerImplLIZIZ.LIZ("product_detail_capture", true, "", false, null);
        }
        CommonMeta commonMetaBl1 = this.LIZIZ.bl1();
        Boolean boolValueOf2 = null;
        if (commonMetaBl1 != null) {
            boolValueOf = Boolean.valueOf(commonMetaBl1.isScreenShotPaused());
        } else {
            boolValueOf = null;
        }
        if (this.LIZLLL.LIZIZ()) {
            return Intrinsics.areEqual(boolValueOf, Boolean.FALSE);
        }
        CommonMeta commonMetaBl12 = this.LIZIZ.bl1();
        if (commonMetaBl12 != null) {
            boolValueOf2 = Boolean.valueOf(commonMetaBl12.isGalleryOpen());
        }
        boolean z = this.LIZIZ.pl1().LJFF;
        Boolean bool = Boolean.FALSE;
        if (Intrinsics.areEqual(boolValueOf2, bool) && Intrinsics.areEqual(boolValueOf, bool) && z) {
            return true;
        }
        return false;
    }

    public final Bundle LIZIZ() {
        String screenShotParams;
        CommonMeta commonMetaBl1 = this.LIZIZ.bl1();
        if (commonMetaBl1 != null) {
            screenShotParams = commonMetaBl1.getScreenShotParams();
        } else {
            screenShotParams = null;
        }
        Bundle bundle = new Bundle();
        JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(screenShotParams);
        if (jSONObjectOrNull != null) {
            String strOptString = jSONObjectOrNull.optString("product_id");
            String str = "";
            if (strOptString == null) {
                strOptString = "";
            }
            bundle.putString("product_id", strOptString);
            String strOptString2 = jSONObjectOrNull.optString("shop_id");
            if (strOptString2 != null) {
                str = strOptString2;
            }
            bundle.putString("shop_id", str);
            if (this.LIZLLL.LIZIZ()) {
                bundle.putString("is_from_pdp_gallery", ProfileManager.VERSION);
            }
        }
        return bundle;
    }

    public final void LJFF() {
        C2347651GoK c2347651GoK;
        ContentResolver contentResolver;
        C2347661GoL c2347661GoL;
        if (C334320Cwt.LJIIIIZZ && (c2347651GoK = (C2347651GoK) this.LJ.getValue()) != null) {
            if (Build.VERSION.SDK_INT >= 34 && (c2347661GoL = c2347651GoK.LIZJ) != null) {
                try {
                    c2347661GoL.LIZ.unregisterScreenCaptureCallback(c2347661GoL.LIZJ);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.h.shot.ECScreenshotWatcher34", "unr1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            if (c2347651GoK.LIZ()) {
                ECScreenshotWatcher eCScreenshotWatcher = (ECScreenshotWatcher) c2347651GoK.LIZLLL.getValue();
                eCScreenshotWatcher.getClass();
                try {
                    Context applicationContext = eCScreenshotWatcher.LIZ.getApplicationContext();
                    if (applicationContext != null && (contentResolver = applicationContext.getContentResolver()) != null) {
                        ECScreenshotWatcher.LIZIZ(contentResolver, (C0H3X) eCScreenshotWatcher.LIZLLL.getValue());
                        ECScreenshotWatcher.LIZIZ(contentResolver, (C0H3X) eCScreenshotWatcher.LJ.getValue());
                    }
                    eCScreenshotWatcher.LJFF = -1L;
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.sh.anc1.h.shot.ECScreenshotWatcher", "unr1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
            }
        }
        ECScreenCaptureHelper eCScreenCaptureHelper = ECScreenCaptureHelper.INSTANCE;
        ECScreenCaptureHelper.observers.remove(this.LIZ);
        eCScreenCaptureHelper.unRegisterScreenCaptureObserver(this.LIZ);
    }

    public final void LJI() {
        boolean z;
        Object objCreateFailure;
        if (C334320Cwt.LJIIIIZZ) {
            C2347651GoK c2347651GoK = (C2347651GoK) this.LJ.getValue();
            if (c2347651GoK != null) {
                if (Build.VERSION.SDK_INT >= 34) {
                    if (c2347651GoK.LIZJ == null) {
                        c2347651GoK.LIZJ = new C2347661GoL(c2347651GoK.LIZ, c2347651GoK.LIZIZ);
                    }
                    C2347661GoL c2347661GoL = c2347651GoK.LIZJ;
                    if (c2347661GoL != null) {
                        try {
                            Activity activity = c2347661GoL.LIZ;
                            activity.registerScreenCaptureCallback(activity.getMainExecutor(), c2347661GoL.LIZJ);
                            objCreateFailure = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.h.shot.ECScreenshotWatcher34", "reg", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (thM1869exceptionOrNullimpl != null) {
                            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl, "ScreenshotWatcher34Error");
                        }
                    }
                }
                if (c2347651GoK.LIZ()) {
                    ECScreenshotWatcher eCScreenshotWatcher = (ECScreenshotWatcher) c2347651GoK.LIZLLL.getValue();
                    eCScreenshotWatcher.getClass();
                    try {
                        if (Build.VERSION.SDK_INT > 28) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ECScreenshotWatcher.LIZ(eCScreenshotWatcher.LIZ.getApplicationContext().getContentResolver(), MediaStore.Images.Media.INTERNAL_CONTENT_URI, z, (C0H3X) eCScreenshotWatcher.LIZLLL.getValue());
                        ECScreenshotWatcher.LIZ(eCScreenshotWatcher.LIZ.getApplicationContext().getContentResolver(), MediaStore.Images.Media.EXTERNAL_CONTENT_URI, z, (C0H3X) eCScreenshotWatcher.LJ.getValue());
                        eCScreenshotWatcher.LJFF = System.currentTimeMillis();
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.sh.anc1.h.shot.ECScreenshotWatcher", "reg", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    }
                }
            }
            if (this.LJ.getValue() == null) {
                ECScreenCaptureHelper eCScreenCaptureHelper = ECScreenCaptureHelper.INSTANCE;
                ECScreenCaptureHelper.observers.put(this.LIZ, this.LJFF);
                eCScreenCaptureHelper.registerScreenCaptureObserver(this.LIZ);
                return;
            }
            return;
        }
        ECScreenCaptureHelper eCScreenCaptureHelper2 = ECScreenCaptureHelper.INSTANCE;
        ECScreenCaptureHelper.observers.put(this.LIZ, this.LJFF);
        eCScreenCaptureHelper2.registerScreenCaptureObserver(this.LIZ);
    }

    public final String LIZJ(String str) throws JSONException {
        String screenShotParams;
        CommonMeta commonMetaBl1 = this.LIZIZ.bl1();
        String sourcePage = null;
        if (commonMetaBl1 != null) {
            screenShotParams = commonMetaBl1.getScreenShotParams();
        } else {
            screenShotParams = null;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(screenShotParams);
        if (jSONObjectOrNull != null) {
            String strOptString = jSONObjectOrNull.optString("product_id");
            String str2 = "";
            if (strOptString == null) {
                strOptString = "";
            }
            jSONObject.put("product_id", strOptString);
            String strOptString2 = jSONObjectOrNull.optString("shop_id");
            if (strOptString2 != null) {
                str2 = strOptString2;
            }
            jSONObject.put("shop_id", str2);
            jSONObject.put("is_ec_shopping", ProfileManager.VERSION);
            jSONObject.put("share_action_type", "screenshot");
            CommonMeta commonMetaBl12 = this.LIZIZ.bl1();
            if (commonMetaBl12 != null) {
                sourcePage = commonMetaBl12.getSourcePage();
            }
            jSONObject.put("enter_from", sourcePage);
            jSONObject.put("share_id", str);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJ(String str) {
        String shopId;
        int iAreEqual;
        String str2;
        if (((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).isSearchScreenshotBubbleMobOpen()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("EVENT_ORIGIN_FEATURE", "TEMAI");
                jSONObject.put("screenshot_source", "commodity");
                jSONObject.put("product_id", LIZLLL());
                jSONObject.put("bubble_identifier_key", str);
                CommonMeta commonMetaBl1 = this.LIZIZ.bl1();
                if (commonMetaBl1 != null) {
                    shopId = commonMetaBl1.getShopId();
                } else {
                    shopId = null;
                }
                jSONObject.put("shop_id", shopId);
                CommonMeta commonMetaBl12 = this.LIZIZ.bl1();
                if (commonMetaBl12 != null) {
                    iAreEqual = Intrinsics.areEqual(commonMetaBl12.getOnSale(), Boolean.TRUE);
                } else {
                    iAreEqual = 0;
                }
                jSONObject.put("is_sale", iAreEqual);
                if (this.LIZLLL.LIZIZ()) {
                    jSONObject.put("from_entrance", "gallery");
                }
                Boolean boolLIZ = this.LIZLLL.LIZ();
                if (boolLIZ != null) {
                    if (boolLIZ.booleanValue()) {
                        str2 = UGCMonitor.TYPE_VIDEO;
                    } else {
                        str2 = "image";
                    }
                    jSONObject.put("media_type", str2);
                }
                jSONObject.put("timestamp", System.currentTimeMillis());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.com7.scr28", "mobPhotoBubbleEvent", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
            IECMonitorService iECMonitorService = (IECMonitorService) ECSdk.INSTANCE.getService(IECMonitorService.class);
            if (iECMonitorService != null) {
                iECMonitorService.monitorEvent("screenshot_photo_search_bubble", jSONObject, null, null);
            }
        }
    }

    public final void LJII(String str, String str2, boolean z) throws JSONException {
        Boolean boolValueOf;
        String strLIZJ = this.LIZLLL.LIZJ();
        if (strLIZJ != null) {
            Uri.Builder builderBuildUpon = Uri.parse(strLIZJ).buildUpon();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("image_url", str);
            AnchorV4DataManager.LIZ.getClass();
            jSONObject.put("identifier", AnchorV4DataManager.LJ);
            IECSaveQrCodeService iECSaveQrCodeService = ((IECHostService) ECServiceManager.INSTANCE.getService(IECHostService.class)).getIECSaveQrCodeService();
            if (iECSaveQrCodeService != null) {
                boolValueOf = Boolean.valueOf(iECSaveQrCodeService.checkIsWechatInstalled(this.LIZ));
            } else {
                boolValueOf = null;
            }
            jSONObject.put("isWechatInstalled", boolValueOf);
            jSONObject.put("isOpt", z);
            jSONObject.put("ecParams", LIZJ(str2));
            Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("mega_object", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).appendQueryParameter("trans_status_bar", "0").appendQueryParameter("click_lynx_time_stamp", String.valueOf(System.currentTimeMillis()));
            Context contextPluginContext = PluginResourcesKt.pluginContext(this.LIZ, true);
            String string = builderAppendQueryParameter.build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ECLiveHybridUtil.LIZLLL(contextPluginContext, C0D0O.LJFF(string, this.LIZJ, "a1.b8094.c86220.d87487"), null, false, false);
        }
    }

    public final boolean LJIIIIZZ(String str, String str2, String str3) throws JSONException {
        String strLIZLLL;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        FragmentActivity fragmentActivity2;
        FragmentManager supportFragmentManager2;
        IECHostService iECHostService = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
        if ((iECHostService != null && !iECHostService.getRecommendStatus()) || (strLIZLLL = this.LIZLLL.LIZLLL()) == null || StringsKt__StringsKt.isBlank(strLIZLLL)) {
            return false;
        }
        try {
            Context context = this.LIZ;
            if ((context instanceof FragmentActivity) && (fragmentActivity2 = (FragmentActivity) context) != null && (supportFragmentManager2 = fragmentActivity2.getSupportFragmentManager()) != null && supportFragmentManager2.findFragmentByTag("ec_photo_search_dialog_container_fragment") != null) {
                return true;
            }
            Context context2 = this.LIZ;
            if ((context2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context2) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null && supportFragmentManager.findFragmentByTag("photo_search_share_dialog") != null) {
                return true;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ecom_share_track_params", LIZJ(str2));
            jSONObject.put("screen_shot_with_qr", str3);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(ECUrlUtil.INSTANCE.replaceOrAppendUriParameter(strLIZLLL, "client_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
            sb.append("&shot_file_path=");
            sb.append(str);
            ECRouterService.INSTANCE.openSchema(this.LIZ, StringBuilderCache.release(sb));
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.com7.scr28", "shoopphsea", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [com.bytedance.android.shopping.anchorv4.components.ScreenCaptureManager$screenShotListener$1] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.1GoJ] */
    public ScreenCaptureManager(Context context, AnchorV4VM anchorV4VM, PageFinder pageFinder, InterfaceC2347681GoN callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        Intrinsics.checkNotNullParameter(pageFinder, "pageFinder");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = context;
        this.LIZIZ = anchorV4VM;
        this.LIZJ = pageFinder;
        this.LIZLLL = callback;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 158));
        this.LJFF = new OnECScreenCaptureListener() { // from class: com.bytedance.android.shopping.anchorv4.components.ScreenCaptureManager$screenShotListener$1
            @Override // com.bytedance.android.ec.core.utils.OnECScreenCaptureListener
            public final void onChange(String filePath) throws JSONException, Resources.NotFoundException {
                String sourcePage;
                String screenShotWithQr;
                String screenShotParams;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                String screenShotParams2;
                JSONObject jSONObjectOrNull;
                String strOptString;
                String screenShotParams3;
                JSONObject jSONObjectOrNull2;
                JSONObject json;
                CommonMeta commonMetaBl1;
                Intrinsics.checkNotNullParameter(filePath, "filePath");
                if (!this.LIZ.LIZ()) {
                    return;
                }
                C343870DTi c343870DTi = C343870DTi.LIZIZ;
                Bundle bundleLIZIZ = this.LIZ.LIZIZ();
                CommonMeta commonMetaBl12 = this.LIZ.LIZIZ.bl1();
                String strOptString2 = null;
                if (commonMetaBl12 != null) {
                    sourcePage = commonMetaBl12.getSourcePage();
                } else {
                    sourcePage = null;
                }
                c343870DTi.reportECShareClick(bundleLIZIZ, "screenshot", sourcePage);
                this.LIZ.LJ(filePath);
                try {
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(filePath);
                    if (!this.LIZ.LIZLLL.LIZIZ()) {
                        AnchorV4VM anchorV4VM2 = this.LIZ.LIZIZ;
                        if (anchorV4VM2 != null && (commonMetaBl1 = anchorV4VM2.bl1()) != null) {
                            screenShotWithQr = commonMetaBl1.getScreenShotWithQr();
                        } else {
                            screenShotWithQr = null;
                        }
                        if (Intrinsics.areEqual(screenShotWithQr, ProfileManager.VERSION) && bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile != null) {
                            this.LIZ.LIZ.getResources().getDimensionPixelSize(R.dimen.__res_0x7f0702c4);
                            int dimensionPixelSize = this.LIZ.LIZ.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070286);
                            int statusBarHeight = ScreenUtils.getStatusBarHeight();
                            C332270Cta c332270Cta = C332270Cta.LIZ;
                            Context context2 = this.LIZ.LIZ;
                            c332270Cta.getClass();
                            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, 0, statusBarHeight, ScreenUtils.getScreenWidth(this.LIZ.LIZ), (((ScreenUtils.getScreenHeight(this.LIZ.LIZ) - statusBarHeight) - dimensionPixelSize) - ScreenUtils.getNavigationBarHeight(this.LIZ.LIZ)) - ScreenUtils.getNavigationBarBgHeight(C332270Cta.LIZ(context2)));
                            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                            BcmRawChain bcmChainByFinder = BtmSDK.INSTANCE.getBcmChainByFinder(this.LIZ.LIZJ, 20, false);
                            Context context3 = this.LIZ.LIZ;
                            Bundle bundle = new Bundle();
                            ScreenCaptureManager screenCaptureManager = this.LIZ;
                            bundle.putInt("request_page", 1);
                            bundle.putString(Scene.SCENE_SERVICE, "screen_shot");
                            bundle.putInt("item_type", 2);
                            bundle.putString("item_id", screenCaptureManager.LIZLLL());
                            CommonMeta commonMetaBl13 = screenCaptureManager.LIZIZ.bl1();
                            if (commonMetaBl13 != null) {
                                screenShotParams = commonMetaBl13.getScreenShotParams();
                            } else {
                                screenShotParams = null;
                            }
                            bundle.putString("before_share_extra", screenShotParams);
                            if (bcmChainByFinder != null && (json = bcmChainByFinder.toJSON()) != null) {
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(json);
                            } else {
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                            }
                            bundle.putString("bcm_chain", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                            CommonMeta commonMetaBl14 = screenCaptureManager.LIZIZ.bl1();
                            if (commonMetaBl14 == null || (screenShotParams2 = commonMetaBl14.getScreenShotParams()) == null || (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(screenShotParams2)) == null) {
                                strOptString = null;
                            } else {
                                strOptString = jSONObjectOrNull.optString("channel_id");
                            }
                            bundle.putString("channel_id", strOptString);
                            CommonMeta commonMetaBl15 = screenCaptureManager.LIZIZ.bl1();
                            if (commonMetaBl15 != null && (screenShotParams3 = commonMetaBl15.getScreenShotParams()) != null && (jSONObjectOrNull2 = StringExtensionsKt.toJSONObjectOrNull(screenShotParams3)) != null) {
                                strOptString2 = jSONObjectOrNull2.optString("channel_type");
                            }
                            bundle.putString("channel_type", strOptString2);
                            c343870DTi.getGoodQrScreenShotBitmap(context3, bundle, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, new ALambdaS246S1100000_51(this.LIZ, filePath, 1));
                            return;
                        }
                    }
                    if (this.LIZ.LJIIIIZZ(filePath, "", "0")) {
                        return;
                    }
                    this.LIZ.LJII(filePath, "", false);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.com7.ScreenCaptureManager$screenShotListener$1", "ocha", "java/lang/Exception", ProfileManager.VERSION);
                    this.LIZ.LJII(filePath, "", false);
                }
            }
        };
        this.LJI = new InterfaceC441840HEd() { // from class: X.1GoJ
            @Override // X.InterfaceC441840HEd
            public final void onChange() {
                String strLIZLLL;
                FragmentActivity fragmentActivity;
                FragmentManager supportFragmentManager;
                FragmentActivity fragmentActivity2;
                FragmentManager supportFragmentManager2;
                if (!this.LIZ.LIZ()) {
                    return;
                }
                C343870DTi c343870DTi = C343870DTi.LIZIZ;
                Bundle bundleLIZIZ = this.LIZ.LIZIZ();
                CommonMeta commonMetaBl1 = this.LIZ.LIZIZ.bl1();
                String sourcePage = null;
                if (commonMetaBl1 != null) {
                    sourcePage = commonMetaBl1.getSourcePage();
                }
                c343870DTi.reportECShareClick(bundleLIZIZ, "screenshot", sourcePage);
                ScreenCaptureManager screenCaptureManager = this.LIZ;
                screenCaptureManager.getClass();
                IECHostService iECHostService = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
                if ((iECHostService != null && !iECHostService.getRecommendStatus()) || (strLIZLLL = screenCaptureManager.LIZLLL.LIZLLL()) == null || StringsKt__StringsKt.isBlank(strLIZLLL)) {
                    return;
                }
                try {
                    Context context2 = screenCaptureManager.LIZ;
                    if (!(context2 instanceof FragmentActivity) || (fragmentActivity2 = (FragmentActivity) context2) == null || (supportFragmentManager2 = fragmentActivity2.getSupportFragmentManager()) == null || supportFragmentManager2.findFragmentByTag("ec_photo_search_dialog_container_fragment") == null) {
                        Context context3 = screenCaptureManager.LIZ;
                        if ((context3 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context3) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                            supportFragmentManager.findFragmentByTag("photo_search_share_dialog");
                        }
                    }
                    ScreenCaptureManager screenCaptureManager2 = this.LIZ;
                    String strLIZLLL2 = screenCaptureManager2.LIZLLL.LIZLLL();
                    if (strLIZLLL2 == null || !AnchorV3ParamKt.isNotNullOrEmpty(strLIZLLL2)) {
                        return;
                    }
                    ECRouterService.INSTANCE.openSchema(screenCaptureManager2.LIZ, strLIZLLL2);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.com7.scr28", "shoopphsea", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            @Override // X.InterfaceC441840HEd
            public final void LIZ(String str) throws Resources.NotFoundException {
                FragmentActivity fragmentActivity;
                String screenShotWithQr;
                String screenShotParams;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                String screenShotParams2;
                JSONObject jSONObjectOrNull;
                String strOptString;
                String screenShotParams3;
                JSONObject jSONObjectOrNull2;
                String strOptString2;
                JSONObject json;
                CommonMeta commonMetaBl1;
                this.LIZ.LJ(str);
                ScreenCaptureManager screenCaptureManager = this.LIZ;
                screenCaptureManager.getClass();
                if (str != null) {
                    FragmentActivity fragmentActivity2 = null;
                    try {
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str);
                        if (!screenCaptureManager.LIZLLL.LIZIZ()) {
                            AnchorV4VM anchorV4VM2 = screenCaptureManager.LIZIZ;
                            if (anchorV4VM2 != null && (commonMetaBl1 = anchorV4VM2.bl1()) != null) {
                                screenShotWithQr = commonMetaBl1.getScreenShotWithQr();
                            } else {
                                screenShotWithQr = null;
                            }
                            if (Intrinsics.areEqual(screenShotWithQr, ProfileManager.VERSION) && bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile != null) {
                                screenCaptureManager.LIZ.getResources().getDimensionPixelSize(R.dimen.__res_0x7f0702c4);
                                int dimensionPixelSize = screenCaptureManager.LIZ.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070286);
                                int statusBarHeight = ScreenUtils.getStatusBarHeight();
                                C332270Cta c332270Cta = C332270Cta.LIZ;
                                Context context2 = screenCaptureManager.LIZ;
                                c332270Cta.getClass();
                                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, 0, statusBarHeight, ScreenUtils.getScreenWidth(screenCaptureManager.LIZ), (((ScreenUtils.getScreenHeight(screenCaptureManager.LIZ) - statusBarHeight) - dimensionPixelSize) - ScreenUtils.getNavigationBarHeight(screenCaptureManager.LIZ)) - ScreenUtils.getNavigationBarBgHeight(C332270Cta.LIZ(context2)));
                                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                                BcmRawChain bcmChainByFinder = BtmSDK.INSTANCE.getBcmChainByFinder(screenCaptureManager.LIZJ, 20, false);
                                C343870DTi c343870DTi = C343870DTi.LIZIZ;
                                Context context3 = screenCaptureManager.LIZ;
                                Bundle bundle = new Bundle();
                                bundle.putInt("request_page", 1);
                                bundle.putString(Scene.SCENE_SERVICE, "screen_shot");
                                bundle.putInt("item_type", 2);
                                bundle.putString("item_id", screenCaptureManager.LIZLLL());
                                CommonMeta commonMetaBl12 = screenCaptureManager.LIZIZ.bl1();
                                if (commonMetaBl12 != null) {
                                    screenShotParams = commonMetaBl12.getScreenShotParams();
                                } else {
                                    screenShotParams = null;
                                }
                                bundle.putString("before_share_extra", screenShotParams);
                                if (bcmChainByFinder != null && (json = bcmChainByFinder.toJSON()) != null) {
                                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(json);
                                } else {
                                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                                }
                                bundle.putString("bcm_chain", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                CommonMeta commonMetaBl13 = screenCaptureManager.LIZIZ.bl1();
                                if (commonMetaBl13 == null || (screenShotParams2 = commonMetaBl13.getScreenShotParams()) == null || (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(screenShotParams2)) == null) {
                                    strOptString = null;
                                } else {
                                    strOptString = jSONObjectOrNull.optString("channel_id");
                                }
                                bundle.putString("channel_id", strOptString);
                                CommonMeta commonMetaBl14 = screenCaptureManager.LIZIZ.bl1();
                                if (commonMetaBl14 == null || (screenShotParams3 = commonMetaBl14.getScreenShotParams()) == null || (jSONObjectOrNull2 = StringExtensionsKt.toJSONObjectOrNull(screenShotParams3)) == null) {
                                    strOptString2 = null;
                                } else {
                                    strOptString2 = jSONObjectOrNull2.optString("channel_type");
                                }
                                bundle.putString("channel_type", strOptString2);
                                c343870DTi.getGoodQrScreenShotBitmap(context3, bundle, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, new ALambdaS246S1100000_51(screenCaptureManager, str, 0));
                                return;
                            }
                        }
                        IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class);
                        Context context4 = screenCaptureManager.LIZ;
                        if (context4 instanceof FragmentActivity) {
                            fragmentActivity = (FragmentActivity) context4;
                        } else {
                            fragmentActivity = null;
                        }
                        IEShoppingHostService.DefaultImpls.productDetailShotFilePathNotify$default(iEShoppingHostService, fragmentActivity, str, null, null, 12, null);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.com7.scr28", "handleBitmap", "java/lang/Exception", ProfileManager.VERSION);
                        IEShoppingHostService iEShoppingHostService2 = (IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class);
                        Context context5 = screenCaptureManager.LIZ;
                        if (context5 instanceof FragmentActivity) {
                            fragmentActivity2 = (FragmentActivity) context5;
                        }
                        IEShoppingHostService.DefaultImpls.productDetailShotFilePathNotify$default(iEShoppingHostService2, fragmentActivity2, str, null, null, 12, null);
                    }
                }
            }
        };
    }
}
