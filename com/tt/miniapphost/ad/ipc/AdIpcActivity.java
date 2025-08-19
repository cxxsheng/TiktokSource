package com.tt.miniapphost.ad.ipc;

import X.C11HT;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1558200qXf;
import X.C1570330qrE;
import X.C18YF;
import X.C18YM;
import X.C18YO;
import X.C18YP;
import X.C21490018wh;
import X.InterfaceC21490418wl;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteOpenListener;
import com.bytedance.bdp.serviceapi.hostimpl.ad.entity.AdSiteOpenModel;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.coremedia.iso.boxes.UserBox;
import com.ss.android.agilelogger.ALog;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.ExcitingDownloadAdEventModel;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.mannor_data.route.AdRouterParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.container.ImmersedStatusBarHelper;
import com.tt.miniapp.manager.HostActivityManager;
import com.tt.miniapp.manager.SnapshotManager;
import com.tt.miniapp.thread.ThreadUtil;
import com.tt.miniapp.util.ActivityUtil;
import com.tt.miniapphost.ad.ipc.AdIpcActivity;
import com.tt.miniapphost.ad.ipc.wrapper.AdIpcOpenWebListener;
import com.tt.miniapphost.ad.ipc.wrapper.AdIpcSiteOpenHandler;
import com.tt.miniapphost.ad.ipc.wrapper.AdIpcVideoListener;
import com.tt.miniapphost.ad.mannor.BdpMannorAdService;
import com.tt.miniapphost.ad.splash.BdpSplashAdService;
import com.tt.miniapphost.ad.util.TTAdUtils;
import com.tt.miniapphost.process.callback.IpcCallback;
import com.tt.miniapphost.process.helper.AsyncIpcHandler;
import com.tt.miniapphost.util.ProcessIpcUtil;
import java.io.File;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class AdIpcActivity extends Activity {
    public String mFromAppId;
    public final Object mWaitSnapshotLock = new Object();
    public volatile boolean mGotSnapshot = false;
    public boolean mFirstResume = true;

    public boolean com_tt_miniapphost_ad_ipc_AdIpcActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_tt_miniapphost_ad_ipc_AdIpcActivity__onStart$___twin___() {
        super.onStart();
    }

    public void com_tt_miniapphost_ad_ipc_AdIpcActivity__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_tt_miniapphost_ad_ipc_AdIpcActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // android.app.Activity
    public void onResume() {
        com_tt_miniapphost_ad_ipc_AdIpcActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // android.app.Activity
    public void onStart() {
        com_tt_miniapphost_ad_ipc_AdIpcActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // android.app.Activity
    public void onStop() {
        com_tt_miniapphost_ad_ipc_AdIpcActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    public void com_tt_miniapphost_ad_ipc_AdIpcActivity__onResume$___twin___() {
        super.onResume();
        if (this.mFirstResume) {
            this.mFirstResume = false;
        } else if (!isFinishing()) {
            finish();
        }
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        BdpLogger.i("AdIpcActivity", "finish, fromAppId", this.mFromAppId, Log.getStackTraceString(new Throwable()));
        if (!TextUtils.isEmpty(this.mFromAppId)) {
            HostActivityManager.tryMoveMiniAppActivityTaskToFront(this.mFromAppId);
            this.mFromAppId = null;
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).setIsCanShowShareFlow(true);
        if (!TextUtils.isEmpty(this.mFromAppId)) {
            HostActivityManager.tryMoveMiniAppActivityTaskToFront(this.mFromAppId);
            this.mFromAppId = null;
        }
    }

    private void configWindow() {
        final String stringExtra = getIntent().getStringExtra("snapshot_file_path");
        if (stringExtra != null) {
            ImmersedStatusBarHelper immersedStatusBarHelper = new ImmersedStatusBarHelper(this, new ImmersedStatusBarHelper.ImmersedStatusBarConfig());
            immersedStatusBarHelper.setup(true);
            immersedStatusBarHelper.setUseLightStatusBarInternal(true);
            setTheme(R.style.__res_0x7f120233);
            FrameLayout frameLayout = new FrameLayout(this);
            final View view = new View(this);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, frameLayout);
            frameLayout.addView(view);
            BdpLogger.i("AdIpcActivity", "use snapshotFilePath from intent");
            BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapphost.ad.ipc.AdIpcActivity.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    AdIpcActivity.this.generateSnapShotView(view, stringExtra);
                }
            });
            waitForSnapshot();
            return;
        }
        overridePendingTransition(0, 0);
        Window window = getWindow();
        window.setGravity(8388659);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.x = 0;
        attributes.y = 0;
        attributes.height = 20;
        attributes.width = 20;
        window.setAttributes(attributes);
    }

    private void waitForSnapshot() {
        BdpLogger.i("AdIpcActivity", "waitForSnapshot");
        synchronized (this.mWaitSnapshotLock) {
            if (!this.mGotSnapshot) {
                BdpLogger.i("AdIpcActivity", "waitForSnapshot begin wait");
                try {
                    this.mWaitSnapshotLock.wait(1000L);
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.tt.min1.ad.ip.adi", "wafosn", "java/lang/InterruptedException", ProfileManager.VERSION);
                    BdpLogger.e("AdIpcActivity", "waitForSnapshot", e);
                }
                BdpLogger.i("AdIpcActivity", "waitForSnapshot end wait");
            }
        }
    }

    public static String toAdModelString(BaseAd baseAd) {
        JSONObject adJsonObject = baseAd.getAdJsonObject();
        if (adJsonObject == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(adJsonObject);
    }

    private <T extends BaseAd> Class<T> buildAdClass(String str) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str);
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.ad.ip.adi", "buadcla", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            return null;
        }
    }

    public static ExcitingDownloadAdEventModel buildAdEventModel(String str) {
        try {
            return ExcitingDownloadAdEventModel.fromJson(new JSONObject(str));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.ad.ip.adi", "buademod", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static void com_tt_miniapphost_ad_ipc_AdIpcActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(AdIpcActivity adIpcActivity) {
        com_tt_miniapphost_ad_ipc_AdIpcActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(adIpcActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(adIpcActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.min1.ad.ip.adi", "com_tt_miniapphost_ad_ipc_AdIpcActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_tt_miniapphost_ad_ipc_AdIpcActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(AdIpcActivity adIpcActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(adIpcActivity);
        adIpcActivity.com_tt_miniapphost_ad_ipc_AdIpcActivity__onResume$___twin___();
    }

    public static void com_tt_miniapphost_ad_ipc_AdIpcActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(AdIpcActivity adIpcActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(adIpcActivity);
        adIpcActivity.com_tt_miniapphost_ad_ipc_AdIpcActivity__onStart$___twin___();
    }

    public static String toAdEventModelString(BaseAd baseAd) {
        JSONObject json;
        if (baseAd == null || baseAd.getDownloadEvent() == null || (json = baseAd.getDownloadEvent().toJson()) == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(json);
    }

    public static void com_tt_miniapphost_ad_ipc_AdIpcActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(AdIpcActivity adIpcActivity) {
        adIpcActivity.com_tt_miniapphost_ad_ipc_AdIpcActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(adIpcActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.tt.min1.ad.ip.adi", "com_tt_miniapphost_ad_ipc_AdIpcActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    private void doOpenVideoDetail(Intent intent) {
        Class clsBuildAdClass = buildAdClass(intent.getStringExtra("key.ad.class.name"));
        if (clsBuildAdClass == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("key.ad.model");
        String stringExtra2 = intent.getStringExtra("key.ad.event.model");
        VideoAd videoAd = (VideoAd) buildAdModel(clsBuildAdClass, stringExtra);
        if (videoAd == null) {
            return;
        }
        videoAd.setDownloadEvent(buildAdEventModel(stringExtra2));
        AdIpcVideoListener.mainProxy().openVideoDetail(this, videoAd);
    }

    private void doSplashAdJump(Intent intent) {
        ((BdpSplashAdService) BdpManager.getInst().getService(BdpSplashAdService.class)).splashAdJump(this, getSplashAdInfoFromIntent(intent));
        AsyncIpcHandler asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(intent);
        if (asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("key.result", true);
            asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent.callback(bundle);
        }
    }

    private void doMannorAdJump(Intent intent) {
        String stringExtra = intent.getStringExtra("type");
        if (stringExtra == null) {
            return;
        }
        String stringExtra2 = intent.getStringExtra(UserBox.TYPE);
        String str = "";
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        String stringExtra3 = intent.getStringExtra("i_loki_return_uuid");
        if (stringExtra3 != null) {
            str = stringExtra3;
        }
        try {
            ((BdpMannorAdService) BdpManager.getInst().getService(BdpMannorAdService.class)).mannorAdJump(this, this.mFromAppId, stringExtra2, intent.getStringExtra("mannor_method_type"), stringExtra, new JSONObject(intent.getStringExtra("key.data")), str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.ad.ip.adi", "doMannorAdJump", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("AdIpcActivity", e);
        }
    }

    private void doOpenAdLandPage(Intent intent) {
        boolean zOpenAdLandPage;
        try {
            zOpenAdLandPage = AdIpcSiteOpenHandler.mainProxy().openAdLandPage(this, AdSiteOpenModel.fromJson(new JSONObject(intent.getStringExtra("key.data"))));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.ad.ip.adi", "doOpenAdLandPage", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("AdIpcActivity", e);
            zOpenAdLandPage = false;
        }
        AsyncIpcHandler asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(intent);
        if (asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("key.result", zOpenAdLandPage);
            asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent.callback(bundle);
        }
    }

    private void doOpenAdWebUrl(Intent intent) {
        String stringExtra = intent.getStringExtra("key.open.url");
        String stringExtra2 = intent.getStringExtra("key.web.url");
        String stringExtra3 = intent.getStringExtra("key.micro.app.url");
        String stringExtra4 = intent.getStringExtra("key.quick.app.url");
        Class clsBuildAdClass = buildAdClass(intent.getStringExtra("key.ad.class.name"));
        if (clsBuildAdClass == null) {
            return;
        }
        String stringExtra5 = intent.getStringExtra("key.ad.model");
        String stringExtra6 = intent.getStringExtra("key.ad.event.model");
        BaseAd baseAdBuildAdModel = buildAdModel(clsBuildAdClass, stringExtra5);
        if (baseAdBuildAdModel == null) {
            return;
        }
        baseAdBuildAdModel.setDownloadEvent(buildAdEventModel(stringExtra6));
        AdIpcOpenWebListener.mainProxy().openWebUrl(this, stringExtra, stringExtra2, stringExtra3, stringExtra4, baseAdBuildAdModel);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).setIsCanShowShareFlow(false);
        INVOKESPECIAL_com_tt_miniapphost_ad_ipc_AdIpcActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(this, bundle);
        Intent intent = getIntent();
        if (intent == null) {
            finish();
            return;
        }
        this.mFromAppId = getIntent().getStringExtra("micro_app_id");
        int intExtra = intent.getIntExtra("key.action", -1);
        if (intExtra != 1) {
            if (intExtra != 2) {
                if (intExtra != 3) {
                    if (intExtra != 4) {
                        if (intExtra == 5) {
                            doSplashAdJump(intent);
                            return;
                        }
                        return;
                    } else {
                        try {
                            configWindow();
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.tt.min1.ad.ip.adi", "oc", "java/lang/Throwable", ProfileManager.VERSION);
                            BdpLogger.e("AdIpcActivity", th);
                        }
                        doMannorAdJump(intent);
                        return;
                    }
                }
                doOpenVideoDetail(intent);
                return;
            }
            doOpenAdWebUrl(intent);
            return;
        }
        doOpenAdLandPage(intent);
    }

    public static AdRouterParams toAdRouterParams(JSONObject jSONObject) {
        Object objCreateFailure;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Object obj = null;
        try {
            C1558200qXf c1558200qXf = new C1558200qXf();
            c1558200qXf.LIZ.getLynxData().LIZIZ = jSONObject.optString("lynxSchema");
            c1558200qXf.LIZ.getLynxData().LIZLLL = jSONObject.optString("siteId");
            c1558200qXf.LIZ.getLynxData().LJ = jSONObject.optString("appData");
            Object objOpt = jSONObject.opt("geckoChannel");
            if (objOpt instanceof ArrayList) {
                arrayList = (ArrayList) objOpt;
            } else {
                arrayList = null;
            }
            c1558200qXf.LJI(arrayList);
            c1558200qXf.LIZ.getLynxData().LIZJ = jSONObject.optString("nativeSiteAdInfo");
            c1558200qXf.LIZ.getCommonData().LIZ = jSONObject.optLong("creativeId");
            c1558200qXf.LJII(jSONObject.optString("logExtra"));
            c1558200qXf.LJIIJJI(jSONObject.optString("webUrl"));
            c1558200qXf.LJIIIIZZ(jSONObject.optString("openUrl"));
            c1558200qXf.LJIIJ(jSONObject.optString("webTitle"));
            c1558200qXf.LIZIZ(jSONObject.optString("adType"));
            c1558200qXf.LIZLLL(jSONObject.optString("appName"));
            c1558200qXf.LJIIIZ(jSONObject.optString("packageName"));
            c1558200qXf.LJFF(jSONObject.optString("downloadUrl"));
            c1558200qXf.LIZJ(jSONObject.optString("appIcon"));
            c1558200qXf.LIZ.getDownloadData().LJII = jSONObject.optInt("downloadMode");
            c1558200qXf.LIZ.getCommonData().LIZIZ = jSONObject.optLong("adId");
            objCreateFailure = c1558200qXf.LIZ;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.man1.api.ip.lan6.AdRouterParamsExtKt", "toAdRouterParams", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (AdRouterParams) obj;
    }

    public static JSONObject buildAdRouterParamsJSON(AdRouterParams adRouterParams) {
        Object obj;
        if (adRouterParams != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("lynxSchema", adRouterParams.getLynxData().getLynxSchema());
                jSONObject.put("siteId", adRouterParams.getLynxData().getSiteId());
                jSONObject.put("appData", adRouterParams.getLynxData().getAppData());
                jSONObject.put("geckoChannel", adRouterParams.getLynxData().getGeckoChannel());
                jSONObject.put("nativeSiteAdInfo", adRouterParams.getLynxData().getNativeSiteAdInfo());
                jSONObject.put("creativeId", adRouterParams.getCommonData().getCreativeId());
                jSONObject.put("logExtra", adRouterParams.getCommonData().getLogExtra());
                jSONObject.put("webUrl", adRouterParams.getWebUrlData().getWebUrl());
                jSONObject.put("openUrl", adRouterParams.LIZJ.LIZ);
                jSONObject.put("webTitle", adRouterParams.getWebUrlData().getWebTitle());
                jSONObject.put("adType", adRouterParams.getCommonData().getAdType());
                jSONObject.put("appName", adRouterParams.getDownloadData().getAppName());
                jSONObject.put("packageName", adRouterParams.getDownloadData().getPackageName());
                jSONObject.put("downloadUrl", adRouterParams.getDownloadData().getDownloadUrl());
                jSONObject.put("appIcon", adRouterParams.getDownloadData().getAppIcon());
                jSONObject.put("downloadMode", adRouterParams.getDownloadData().LJII);
                jSONObject.put("adId", adRouterParams.getCommonData().getAdId());
                Result.m1866constructorimpl(jSONObject);
                obj = jSONObject;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.man1.api.ip.lan6.AdRouterParamsExtKt", "buildJSONObject", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                obj = objCreateFailure;
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
            Object jSONObject2 = obj;
            if (thM1869exceptionOrNullimpl != null) {
                jSONObject2 = new JSONObject();
            }
            return (JSONObject) jSONObject2;
        }
        return new JSONObject();
    }

    public static C18YM getSplashAdInfoFromIntent(Intent intent) {
        C18YF c18yf = new C18YF();
        long longExtra = intent.getLongExtra("splash_ad_id", 0L);
        if (longExtra != 0) {
            c18yf.LIZ = longExtra;
        }
        String stringExtra = intent.getStringExtra("splash_log_extra");
        if (stringExtra != null) {
            c18yf.LIZIZ = stringExtra;
        }
        String stringExtra2 = intent.getStringExtra("splash_wev_title");
        if (stringExtra2 != null) {
            c18yf.LIZJ = stringExtra2;
        }
        int intExtra = intent.getIntExtra("splash_orientation", -1);
        if (intExtra != -1) {
            c18yf.LIZLLL = intExtra;
        }
        int intExtra2 = intent.getIntExtra("splash_intercepted_flag", -1);
        if (intExtra2 != -1) {
            c18yf.LJ = intExtra2;
        }
        int intExtra3 = intent.getIntExtra("splash_ad_landing_page_style", -1);
        if (intExtra3 != -1) {
            c18yf.LJFF = intExtra3;
        }
        Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(intent, "splash_extra_data");
        if (bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra != null) {
            c18yf.LJIIIZ = bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra;
        }
        String stringExtra3 = intent.getStringExtra("splash_native_site_config");
        if (stringExtra3 != null) {
            c18yf.LJIIJ = stringExtra3;
        }
        String stringExtra4 = intent.getStringExtra("splash_native_site_ad_info");
        if (stringExtra4 != null) {
            c18yf.LJIIJJI = stringExtra4;
        }
        String stringExtra5 = intent.getStringExtra("splash_lynx_app_data");
        if (stringExtra5 != null) {
            c18yf.LJIIL = stringExtra5;
        }
        c18yf.LJIILIIL = intent.getBooleanExtra("splash_use_goods_data", false);
        try {
            String stringExtra6 = intent.getStringExtra("splash_raw_live_data");
            if (stringExtra6 != null) {
                c18yf.LJIILJJIL = new JSONObject(stringExtra6);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.ad.ip.adi", "getSplashAdInfoFromIntent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        String stringExtra7 = intent.getStringExtra("splash_coupon_info");
        if (stringExtra7 != null) {
            c18yf.LJIILL = stringExtra7;
        }
        try {
            String stringExtra8 = intent.getStringExtra("splash_share_ad_info_title");
            String stringExtra9 = intent.getStringExtra("splash_share_ad_info_description");
            String stringExtra10 = intent.getStringExtra("splash_share_ad_info_image_url");
            String stringExtra11 = intent.getStringExtra("splash_share_ad_info_share_url");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("{\"share_title\":\"");
            sb.append(stringExtra8);
            sb.append("\",\"share_desc\":\"");
            sb.append(stringExtra9);
            sb.append("\",\"share_icon\":\"");
            sb.append(stringExtra10);
            sb.append("\",\"share_url\":\"");
            sb.append(stringExtra11);
            sb.append("\"}");
            c18yf.LJI = new C21490018wh(new JSONObject(StringBuilderCache.release(sb)));
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.tt.min1.ad.ip.adi", "getSplashAdInfoFromIntent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        String stringExtra12 = intent.getStringExtra("splash_splash_canvas_info_site_id");
        if (stringExtra12 != null) {
            C11HT c11ht = new C11HT();
            c11ht.LIZ = stringExtra12;
            c18yf.LJII = c11ht;
        }
        final String stringExtra13 = intent.getStringExtra("splash_creative_ad_info_type");
        final String stringExtra14 = intent.getStringExtra("splash_creative_ad_info_download_url");
        final String stringExtra15 = intent.getStringExtra("splash_creative_ad_info_type_app_name");
        final String stringExtra16 = intent.getStringExtra("splash_creative_ad_info_type_package_name");
        final String stringExtra17 = intent.getStringExtra("splash_creative_ad_info_type_avatar_url");
        c18yf.LJIIIIZZ = new InterfaceC21490418wl() { // from class: com.tt.miniapphost.ad.ipc.AdIpcActivity.4
            @Override // X.InterfaceC21490418wl
            public String getAppName() {
                return stringExtra15;
            }

            @Override // X.InterfaceC21490418wl
            public String getAvatarUrl() {
                return stringExtra17;
            }

            @Override // X.InterfaceC21490418wl
            public String getDownloadUrl() {
                return stringExtra14;
            }

            @Override // X.InterfaceC21490418wl
            public String getPackageName() {
                return stringExtra16;
            }

            @Override // X.InterfaceC21490418wl
            public String getType() {
                return stringExtra13;
            }
        };
        C18YM c18ym = new C18YM(c18yf);
        C18YP c18yp = new C18YP();
        String stringExtra18 = intent.getStringExtra("splash_ad_url_info_open_url");
        int intExtra4 = intent.getIntExtra("splash_ad_url_info_open_type", -1);
        if (stringExtra18 != null && intExtra4 != -1) {
            c18yp.LIZ = new C1570330qrE(stringExtra18, intExtra4);
        }
        String stringExtra19 = intent.getStringExtra("splash_ad_url_info_app_open_url");
        int intExtra5 = intent.getIntExtra("splash_ad_url_info_app_open_type", -1);
        if (stringExtra19 != null && intExtra5 != -1) {
            c18yp.LIZIZ = new C1570330qrE(stringExtra19, intExtra5);
        }
        String stringExtra20 = intent.getStringExtra("splash_ad_url_info_micro_app_open_url");
        int intExtra6 = intent.getIntExtra("splash_ad_url_info_micro_app_open_type", -1);
        if (stringExtra20 != null && intExtra6 != -1) {
            c18yp.LIZJ = new C1570330qrE(stringExtra20, intExtra6);
        }
        String stringExtra21 = intent.getStringExtra("splash_ad_url_info_web_url");
        int intExtra7 = intent.getIntExtra("splash_ad_url_info_web_type", -1);
        if (stringExtra21 != null && intExtra7 != -1) {
            c18yp.LIZLLL = new C1570330qrE(stringExtra21, intExtra7);
        }
        String stringExtra22 = intent.getStringExtra("splash_ad_url_info_wechat_micro_url");
        int intExtra8 = intent.getIntExtra("splash_ad_url_info_wechat_micro_type", -1);
        if (stringExtra22 != null && intExtra8 != -1) {
            c18yp.LJ = new C1570330qrE(stringExtra22, intExtra8);
        }
        String stringExtra23 = intent.getStringExtra("splash_ad_url_info_live_room_url");
        int intExtra9 = intent.getIntExtra("splash_ad_url_info_live_room_type", -1);
        if (stringExtra23 != null && intExtra9 != -1) {
            c18yp.LJFF = new C1570330qrE(stringExtra23, intExtra9);
        }
        intent.getStringExtra("splash_ad_url_info_web_title");
        c18ym.LJIIIZ = new C18YO(c18yp);
        return c18ym;
    }

    public static /* synthetic */ void lambda$mannorAdJumpWithSnapshot$0(Activity activity, Intent intent) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
        ActivityUtil.changeToSilentHideActivityAnimation(activity);
    }

    public static void openMannorSchemaWithSnapshot(BdpAppContext bdpAppContext, AdRouterParams adRouterParams) {
        mannorAdJumpWithSnapshot(bdpAppContext, "", MannorType.OpenSchemaInner, null, buildAdRouterParamsJSON(adRouterParams), "");
    }

    public static void INVOKESPECIAL_com_tt_miniapphost_ad_ipc_AdIpcActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(Activity activity, Bundle bundle) {
        super.onCreate(bundle);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return;
        }
        try {
            PadCommonServiceImpl.LIZJ().setOrientationForBehind(activity, activity.getResources().getConfiguration());
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.ad.ip.adi", "INVOKESPECIAL_com_tt_miniapphost_ad_ipc_AdIpcActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate", "java/lang/ClassCastException", ProfileManager.VERSION);
            ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
        }
    }

    public static <T extends BaseAd> T buildAdModel(Class<T> cls, String str) {
        try {
            return cls.getConstructor(JSONObject.class).newInstance(new JSONObject(str));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.ad.ip.adi", "buadmod", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static void openVideoDetail(Context context, VideoAd videoAd) {
        if (videoAd != null && videoAd.isValid()) {
            Context activityOrContext = TTAdUtils.getActivityOrContext(context);
            Intent intent = new Intent(activityOrContext, (Class<?>) AdIpcActivity.class);
            if (!(activityOrContext instanceof Activity)) {
                intent.addFlags(268435456);
            }
            intent.putExtra("key.action", 3);
            intent.putExtra("key.ad.class.name", videoAd.getClass().getName());
            intent.putExtra("key.ad.model", toAdModelString(videoAd));
            intent.putExtra("key.ad.event.model", toAdEventModelString(videoAd));
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activityOrContext, intent);
        }
    }

    public void generateSnapShotView(final View view, String str) {
        try {
            BdpLogger.i("AdIpcActivity", "generateSnapShotView");
            final Bitmap bitmapFromFile = SnapshotManager.getBitmapFromFile(str, true);
            if (bitmapFromFile != null) {
                final BitmapDrawable bitmapDrawable = new BitmapDrawable(getResources(), bitmapFromFile);
                BdpLogger.i("AdIpcActivity", "generate snapshot");
                ThreadUtil.runOnUIThreadAtFront(new Runnable() { // from class: com.tt.miniapphost.ad.ipc.AdIpcActivity.3
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        BdpLogger.i("AdIpcActivity", "set snapshot view");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(bitmapFromFile.getWidth(), bitmapFromFile.getHeight()));
                        view.setBackground(bitmapDrawable);
                    }
                });
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.min1.ad.ip.adi", "gesnasho6v", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("AdIpcActivity", "generateSnapShotView", th);
        }
        synchronized (this.mWaitSnapshotLock) {
            this.mGotSnapshot = true;
            this.mWaitSnapshotLock.notifyAll();
        }
    }

    public static void saveSplashAdInfoToIntent(Intent intent, C18YM c18ym) {
        intent.putExtra("splash_ad_id", c18ym.LIZ);
        intent.putExtra("splash_log_extra", c18ym.LJ);
        intent.putExtra("splash_wev_title", c18ym.LJFF);
        intent.putExtra("splash_orientation", c18ym.LJI);
        intent.putExtra("splash_intercepted_flag", c18ym.LIZIZ);
        intent.putExtra("splash_ad_landing_page_style", c18ym.LIZJ);
        intent.putExtra("splash_extra_data", c18ym.LJIIJ);
        intent.putExtra("splash_native_site_config", c18ym.LJIIL);
        intent.putExtra("splash_native_site_ad_info", c18ym.LJIILIIL);
        intent.putExtra("splash_lynx_app_data", c18ym.LJIILJJIL);
        intent.putExtra("splash_use_goods_data", c18ym.LJIIJJI);
        JSONObject jSONObject = c18ym.LJIILL;
        if (jSONObject != null) {
            intent.putExtra("splash_raw_live_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
        intent.putExtra("splash_coupon_info", c18ym.LJIILLIIL);
        C21490018wh c21490018wh = c18ym.LJII;
        if (c21490018wh != null) {
            intent.putExtra("splash_share_ad_info_title", c21490018wh.LIZ);
            intent.putExtra("splash_share_ad_info_description", c21490018wh.LIZIZ);
            intent.putExtra("splash_share_ad_info_image_url", c21490018wh.LIZJ);
            intent.putExtra("splash_share_ad_info_share_url", c21490018wh.LIZLLL);
        }
        C11HT c11ht = c18ym.LIZLLL;
        if (c11ht != null) {
            intent.putExtra("splash_splash_canvas_info_site_id", c11ht.LIZ);
        }
        InterfaceC21490418wl interfaceC21490418wl = c18ym.LJIIIIZZ;
        if (interfaceC21490418wl != null) {
            intent.putExtra("splash_creative_ad_info_type", interfaceC21490418wl.getType());
            intent.putExtra("splash_creative_ad_info_download_url", interfaceC21490418wl.getDownloadUrl());
            intent.putExtra("splash_creative_ad_info_type_app_name", interfaceC21490418wl.getAppName());
            intent.putExtra("splash_creative_ad_info_type_package_name", interfaceC21490418wl.getPackageName());
            intent.putExtra("splash_creative_ad_info_type_avatar_url", interfaceC21490418wl.getAvatarUrl());
        }
        C18YO c18yo = c18ym.LJIIIZ;
        if (c18yo != null) {
            C1570330qrE c1570330qrE = c18yo.LIZ;
            if (c1570330qrE != null) {
                intent.putExtra("splash_ad_url_info_open_url", c1570330qrE.LIZ);
                intent.putExtra("splash_ad_url_info_open_type", c1570330qrE.LIZIZ);
            }
            C1570330qrE c1570330qrE2 = c18yo.LIZIZ;
            if (c1570330qrE2 != null) {
                intent.putExtra("splash_ad_url_info_app_open_url", c1570330qrE2.LIZ);
                intent.putExtra("splash_ad_url_info_app_open_type", c1570330qrE2.LIZIZ);
            }
            C1570330qrE c1570330qrE3 = c18yo.LIZJ;
            if (c1570330qrE3 != null) {
                intent.putExtra("splash_ad_url_info_micro_app_open_url", c1570330qrE3.LIZ);
                intent.putExtra("splash_ad_url_info_micro_app_open_type", c1570330qrE3.LIZIZ);
            }
            C1570330qrE c1570330qrE4 = c18yo.LIZLLL;
            if (c1570330qrE4 != null) {
                intent.putExtra("splash_ad_url_info_web_url", c1570330qrE4.LIZ);
                intent.putExtra("splash_ad_url_info_web_type", c1570330qrE4.LIZIZ);
            }
            C1570330qrE c1570330qrE5 = c18yo.LJ;
            if (c1570330qrE5 != null) {
                intent.putExtra("splash_ad_url_info_wechat_micro_url", c1570330qrE5.LIZ);
                intent.putExtra("splash_ad_url_info_wechat_micro_type", c1570330qrE5.LIZIZ);
            }
            C1570330qrE c1570330qrE6 = c18yo.LJFF;
            if (c1570330qrE6 != null) {
                intent.putExtra("splash_ad_url_info_live_room_url", c1570330qrE6.LIZ);
                intent.putExtra("splash_ad_url_info_live_room_type", c1570330qrE6.LIZIZ);
            }
        }
    }

    public enum MannorType {
        FeedLearnMoreButtonClick("FeedLearnMoreButtonClick"),
        ButtonClick("ButtonClick"),
        CardClick("CardClick"),
        OpenSchema("OpenSchema"),
        OpenSchemaInner("OpenSchemaInner");

        public final String value;

        MannorType(String str) {
            this.value = str;
        }
    }

    public static void openAdLandPage(Context context, AdSiteOpenModel adSiteOpenModel, final AdSiteOpenListener adSiteOpenListener) {
        start(context, 1, adSiteOpenModel.toJson(), new IpcCallback() { // from class: com.tt.miniapphost.ad.ipc.AdIpcActivity.1
            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public void onIpcCallback(Bundle bundle) {
                if (adSiteOpenListener != null) {
                    if (bundle != null && bundle.getBoolean("key.result")) {
                        adSiteOpenListener.onSuccess();
                    } else {
                        adSiteOpenListener.onFailure();
                    }
                }
            }
        });
    }

    public static void splashAdJump(BdpAppContext bdpAppContext, C18YM c18ym, IpcCallback ipcCallback) {
        Activity currentActivity = bdpAppContext.getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        Intent intent = new Intent(currentActivity, (Class<?>) AdIpcActivity.class);
        intent.putExtra("key.action", 5);
        saveSplashAdInfoToIntent(intent, c18ym);
        ProcessIpcUtil.fillCrossProcessCallbackIntent(intent, ipcCallback);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(currentActivity, intent);
    }

    public static boolean com_tt_miniapphost_ad_ipc_AdIpcActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(AdIpcActivity adIpcActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), adIpcActivity.getClass().getName(), null);
        }
        return adIpcActivity.com_tt_miniapphost_ad_ipc_AdIpcActivity__onKeyDown$___twin___(i, keyEvent);
    }

    public static void start(Context context, int i, JSONObject jSONObject, IpcCallback ipcCallback) {
        Context activityOrContext = TTAdUtils.getActivityOrContext(context);
        Intent intent = new Intent(activityOrContext, (Class<?>) AdIpcActivity.class);
        if (!(activityOrContext instanceof Activity)) {
            intent.addFlags(268435456);
        }
        intent.putExtra("key.action", i);
        intent.putExtra("key.data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        ProcessIpcUtil.fillCrossProcessCallbackIntent(intent, ipcCallback);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activityOrContext, intent);
    }

    public static /* synthetic */ void lambda$mannorAdJumpWithSnapshot$2(final Activity activity, final Intent intent, final String str, final String str2, final JSONObject jSONObject) {
        final Bitmap snapshot = SnapshotManager.getSnapshot(activity, true);
        BdpPool.execute(new Runnable() { // from class: X.18wi
            @Override // java.lang.Runnable
            public final void run() {
                AdIpcActivity.lambda$mannorAdJumpWithSnapshot$1(activity, snapshot, intent, str, str2, jSONObject);
            }
        });
    }

    public static /* synthetic */ void lambda$mannorAdJumpWithSnapshot$1(final Activity activity, Bitmap bitmap, final Intent intent, String str, String str2, JSONObject jSONObject) {
        File fileSaveSnapshotFile = SnapshotManager.saveSnapshotFile(activity, SnapshotManager.compressSnapshot(bitmap));
        if (fileSaveSnapshotFile != null) {
            intent.putExtra("snapshot_file_path", fileSaveSnapshotFile.getAbsolutePath());
        }
        intent.addFlags(268435456);
        intent.putExtra("key.action", 4);
        intent.putExtra(UserBox.TYPE, str);
        intent.putExtra("i_loki_return_uuid", str2);
        intent.putExtra("key.data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        BdpPool.runOnMain(new Runnable() { // from class: X.18wk
            @Override // java.lang.Runnable
            public final void run() {
                AdIpcActivity.lambda$mannorAdJumpWithSnapshot$0(activity, intent);
            }
        });
    }

    public static void mannorAdJumpWithSnapshot(BdpAppContext bdpAppContext, final String str, MannorType mannorType, String str2, final JSONObject jSONObject, final String str3) {
        final Activity currentActivity = bdpAppContext.getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        final Intent intent = new Intent(currentActivity, (Class<?>) AdIpcActivity.class);
        intent.putExtra("mannor_method_type", mannorType.value);
        intent.putExtra("type", str2);
        intent.putExtra("micro_app_id", bdpAppContext.getAppInfo().getAppId());
        BdpPool.runOnMain(new Runnable() { // from class: X.18wj
            @Override // java.lang.Runnable
            public final void run() {
                AdIpcActivity.lambda$mannorAdJumpWithSnapshot$2(currentActivity, intent, str, str3, jSONObject);
            }
        });
    }

    public static void openWebUrl(Context context, String str, String str2, String str3, String str4, BaseAd baseAd) {
        if (baseAd != null && baseAd.isValid()) {
            Context activityOrContext = TTAdUtils.getActivityOrContext(context);
            Intent intent = new Intent(activityOrContext, (Class<?>) AdIpcActivity.class);
            if (!(activityOrContext instanceof Activity)) {
                intent.addFlags(268435456);
            }
            intent.putExtra("key.action", 2);
            intent.putExtra("key.open.url", str);
            intent.putExtra("key.web.url", str2);
            intent.putExtra("key.micro.app.url", str3);
            intent.putExtra("key.quick.app.url", str4);
            intent.putExtra("key.ad.class.name", baseAd.getClass().getName());
            intent.putExtra("key.ad.model", toAdModelString(baseAd));
            intent.putExtra("key.ad.event.model", toAdEventModelString(baseAd));
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activityOrContext, intent);
        }
    }
}
