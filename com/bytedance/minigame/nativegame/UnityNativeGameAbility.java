package com.bytedance.minigame.nativegame;

import X.AbstractC481060Imz;
import X.AbstractC484120Irv;
import X.ActivityC489520J1n;
import X.C0J1Y;
import X.C0JFO;
import X.C0JNS;
import X.C0JTV;
import X.C472300IXh;
import X.C472370IXo;
import X.C472400IXr;
import X.C472780IZd;
import X.C473420Iaf;
import X.C473750IbC;
import X.C481050Imy;
import X.C482810Ipo;
import X.C484130Irw;
import X.C484140Irx;
import X.C484160Irz;
import X.C484170Is0;
import X.C484180Is1;
import X.C484220Is5;
import X.C489900J2z;
import X.C550901ya;
import X.InterfaceC484190Is2;
import X.InterfaceC484200Is3;
import X.InterfaceC492940JEr;
import Y.ARunnableS39S1000000_11;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.host.IMglHostAppService;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.monitor.BdpAppMonitor;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.ReflectUtil;
import com.bytedance.bdp.serviceapi.defaults.event.LoadFailedType;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.bdp.unitycontainer.launch.LaunchTask;
import com.bytedance.minigame.bdp.unitycontainer.loading.LoadingErrorCode;
import com.bytedance.minigame.bdp.unitycontainer.utils.BitmapUtils;
import com.bytedance.minigame.bdp.unitycontainer.utils.UnityReflectionUtils;
import com.bytedance.minigame.common.GameReStartUtil;
import com.bytedance.minigame.common.engine.UnityJsEngine;
import com.bytedance.minigame.common.pkg.UnityGamePkgReader;
import com.bytedance.minigame.merge.app.miniapp.base.helper.MiniAppVersionHelper;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.launchoption.contextservice.LaunchInfoService;
import com.bytedance.minigame.merge.appbase.launchoption.contextservice.entity.ColdLaunchOptionEntity;
import com.bytedance.minigame.nativegame.UnityNativeEngine;
import com.bytedance.minigame.nativegame.download.SCMainProcessService;
import com.bytedance.minigame.nativegame.pipeline.StarkLocations;
import com.bytedance.minigame.nativegame.pipeline.UnityNativeAssertManager;
import com.bytedance.minigame.stark.container.UCPermissionManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.stark.container.APKProtectorUtils;
import com.bytedance.unbridge.UNBridge;
import com.minigame.merge.launch.ui.MiniGameLaunchViewService;
import com.minigame.merge.miniapp.ad.GameAdManagerService;
import com.minigame.merge.miniapp.cloudminigame.base.IBatManManger;
import com.minigame.merge.miniapp.game.depend.BdpMiniGameDependService;
import com.minigame.merge.miniapp.game.directplay.FeedDirectPlayCardService;
import com.minigame.merge.miniapp.game.directplay.FeedDirectPlayController;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngine;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.SCAdFree;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.GameRecorderModule;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.MiscModule;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.NavigateGameModule;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.NetworkModule;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.VersionsModule;
import com.minigame.merge.miniapphost.ubasicbase.ucbase.service.monitor.UcMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tt.miniapp.container.LaunchData;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapphost.AppbrandHostConstants;
import com.tt.miniapphost.util.TimeMeter;
import com.unity3d.player.UnityPlayer;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class UnityNativeGameAbility extends AbstractC484120Irv {
    public Activity activity;
    public InterfaceC484190Is2 activityResultHandler;
    public String apkPath;
    public final BdpAppContext appContext;
    public UnityNativeAssertManager assertManager;
    public final MiniAppFileDao fileDao;
    public final Function1<Integer, Unit> firstFrameCallback;
    public final C472300IXh gameEngineInfo;
    public boolean isResume;
    public final AbsentValue<Pair<Boolean, JsRuntime>> jsConfigResult;
    public final Function1<TimeMeter, Unit> jsLoadSucceedCallback;
    public ApplicationInfo mAppInfo;
    public File mCacheDir;
    public String mCachePath;
    public File mExtCacheDir;
    public File mExtFilesDir;
    public String mExternalCachePath;
    public String mExternalFilesPath;
    public File mFilesDir;
    public String mFilesPath;
    public String mLibPath;
    public String mPackageName;
    public long mStartForegroundTime;
    public String mVersionType;
    public String renderType;
    public FrameLayout rootView;
    public UnityJsEngine unityJsEngine;
    public UnityPlayer unityPlayer;

    @Override // X.AbstractC484120Irv
    public BdpAppContext getAppContext() {
        return this.appContext;
    }

    @Override // X.AbstractC484120Irv
    public MiniAppFileDao getFileDao() {
        return this.fileDao;
    }

    @Override // X.AbstractC484120Irv
    public C472300IXh getGameEngineInfo() {
        return this.gameEngineInfo;
    }

    @Override // X.C0J2A
    public String getRenderType() {
        return this.renderType;
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public ApplicationInfo getApplicationInfo() {
        ApplicationInfo applicationInfo = this.mAppInfo;
        if (applicationInfo == null) {
            return null;
        }
        return applicationInfo;
    }

    private final void initBlindAdDataAsync() {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.bytedance.minigame.nativegame.UnityNativeGameAbility.initBlindAdDataAsync.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                JSONObject jSONObjectOptJSONObject;
                JSONObject jSONObjectOptJSONObject2;
                try {
                    SchemaInfo schemeInfo = UnityNativeGameAbility.this.getAppContext().getAppInfo().getSchemeInfo();
                    Intrinsics.checkNotNull(schemeInfo);
                    String orit = schemeInfo.getOrit();
                    SchemaInfo schemeInfo2 = UnityNativeGameAbility.this.getAppContext().getAppInfo().getSchemeInfo();
                    Intrinsics.checkNotNull(schemeInfo2);
                    String rit = schemeInfo2.getRit();
                    if (!TextUtils.isEmpty(orit) && !TextUtils.isEmpty(rit) && !Intrinsics.areEqual(rit, orit)) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add("mg_blind_ad");
                        JSONObject jSONObject = new JSONObject(C0JFO.LJI(UnityNativeGameAbility.this.getAppContext()).getAppbrandSettingsSync(arrayList, "sdk"));
                        if (Intrinsics.areEqual(JSONObjectProtectorUtils.getString(jSONObject, "result"), "success")) {
                            JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "data");
                            if (!jSONObject2.optBoolean("open_blind_ad_mode", false) || (jSONObjectOptJSONObject = jSONObject2.optJSONObject("rit_option")) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(rit)) == null) {
                                return;
                            }
                            String mockAppName = jSONObjectOptJSONObject2.optString("mock_app_name");
                            int iOptInt = jSONObjectOptJSONObject2.optInt("mock_aid");
                            String mockScene = jSONObjectOptJSONObject2.optString("mock_scene");
                            String mockAppVersion = C550901ya.LIZ(MiniAppVersionHelper.INSTANCE.getMiniAppSdkVersion(), jSONObjectOptJSONObject2.optJSONObject("mock_app_version_option"));
                            Intrinsics.checkNotNullExpressionValue(mockScene, "mockScene");
                            Intrinsics.checkNotNullExpressionValue(mockAppName, "mockAppName");
                            Intrinsics.checkNotNullParameter(mockAppVersion, "mockAppVersion");
                            C484220Is5.LJFF = new C484220Is5(mockScene, mockAppName, iOptInt, mockAppVersion);
                        }
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.mi.nat.UnityNativeGameAbility$initBlindAdDataAsync$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        });
    }

    public int getScreenOrientation() {
        return !getAppContext().getAppInfo().isLandScape() ? 1 : 0;
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public void onLowMemory() {
        super.onLowMemory();
        UnityPlayer unityPlayer = this.unityPlayer;
        if (unityPlayer != null) {
            unityPlayer.lowMemory();
        }
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public void onStart() {
        super.onStart();
        this.mStartForegroundTime = System.currentTimeMillis();
    }

    public final void showNewLinkTag() {
        BdpPool.postMain(new ALambdaS837S0100000_6(this, 258));
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public void doPause() {
        super.doPause();
        UnityPlayer unityPlayer = this.unityPlayer;
        if (unityPlayer != null) {
            unityPlayer.pause();
        }
        UnityJsEngine unityJsEngine = this.unityJsEngine;
        if (unityJsEngine != null) {
            unityJsEngine.onPause();
        }
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public void doResume() {
        super.doResume();
        UnityJsEngine unityJsEngine = this.unityJsEngine;
        if (unityJsEngine != null) {
            unityJsEngine.onResume();
        }
        UnityPlayer unityPlayer = this.unityPlayer;
        if (unityPlayer != null) {
            Intrinsics.checkNotNull(unityPlayer);
            unityPlayer.resume();
            BdpPool.postMain(150L, new Runnable() { // from class: com.bytedance.minigame.nativegame.UnityNativeGameAbility.doResume.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    UnityPlayer unityPlayer2 = UnityNativeGameAbility.this.unityPlayer;
                    Intrinsics.checkNotNull(unityPlayer2);
                    if (!unityPlayer2.hasWindowFocus()) {
                        AbstractC484120Irv.Companion.getClass();
                        BdpLogger.i(AbstractC484120Irv.TAG, "force set window focus changed");
                        UnityPlayer unityPlayer3 = UnityNativeGameAbility.this.unityPlayer;
                        Intrinsics.checkNotNull(unityPlayer3);
                        unityPlayer3.windowFocusChanged(true);
                    }
                }
            });
        }
    }

    public int getCurScreenOrientation() {
        int iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation;
        Activity activity = this.activity;
        if (activity == null || ((iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity)) != 0 && iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation != 6)) {
            return 1;
        }
        return 0;
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public void onStop() {
        super.onStop();
        UnityJsEngine unityJsEngine = this.unityJsEngine;
        if (unityJsEngine != null) {
            unityJsEngine.onStop();
        }
        BdpAppMonitor.flush();
        if (UcMonitor.LIZ != null) {
            UcMonitor.LIZ.flushBuffer();
        }
        BdpLogger.flush();
    }

    private final boolean isCallFromUnityPlayer() {
        StackTraceElement[] stackTrace = ThreadMethodProxy.currentThread().getStackTrace();
        if (stackTrace.length > 7) {
            String className = stackTrace[7].getClassName();
            Intrinsics.checkNotNullExpressionValue(className, "stackTrace[7].className");
            return StringsKt__StringsKt.contains((CharSequence) className, (CharSequence) "UnityPlayer", true);
        }
        return false;
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public File getCacheDir() {
        C484140Irx c484140Irx = AbstractC484120Irv.Companion;
        c484140Irx.getClass();
        String str = AbstractC484120Irv.TAG;
        BdpLogger.d(str, "UC getCacheDir");
        if (TextUtils.isEmpty(this.mCachePath)) {
            c484140Irx.getClass();
            BdpLogger.e(str, "UC getCacheDir fallback to super");
            return null;
        }
        if (this.mCacheDir == null) {
            this.mCacheDir = new File(this.mCachePath);
        }
        return this.mCacheDir;
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public File getExternalCacheDir() {
        C484140Irx c484140Irx = AbstractC484120Irv.Companion;
        c484140Irx.getClass();
        String str = AbstractC484120Irv.TAG;
        BdpLogger.d(str, "UC getExternalCacheDir");
        if (this.mExternalCachePath.length() == 0) {
            c484140Irx.getClass();
            BdpLogger.e(str, "UC getExternalCacheDir fallback to super");
            return null;
        }
        if (this.mExtCacheDir == null) {
            this.mExtCacheDir = new File(this.mExternalCachePath);
        }
        return this.mExtCacheDir;
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public File getFilesDir() {
        C484140Irx c484140Irx = AbstractC484120Irv.Companion;
        c484140Irx.getClass();
        String str = AbstractC484120Irv.TAG;
        BdpLogger.d(str, "UC getFilesDir");
        if (TextUtils.isEmpty(this.mFilesPath)) {
            c484140Irx.getClass();
            BdpLogger.e(str, "UC getFilesDir fallback to super");
            return null;
        }
        if (this.mFilesDir == null) {
            this.mFilesDir = new File(this.mFilesPath);
        }
        return this.mFilesDir;
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public String getPackageCodePath() {
        C484140Irx c484140Irx = AbstractC484120Irv.Companion;
        c484140Irx.getClass();
        String str = AbstractC484120Irv.TAG;
        BdpLogger.i(str, "UC getPackageCodePath");
        String str2 = this.apkPath;
        if (str2.length() == 0) {
            c484140Irx.getClass();
            BdpLogger.e(str, "UC getPackageCodePath fallback to super");
            return null;
        }
        return str2;
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public void onResume() {
        String schema;
        super.onResume();
        UnityNativeEngine.INSTANCE.changeDisplayOverride(false);
        C472400IXr.LIZ(true);
        NavigateGameModule navigateGameModule = C0JFO.LJJIIJ;
        if (navigateGameModule != null) {
            SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
            if (schemeInfo == null || (schema = schemeInfo.toSchema()) == null) {
                schema = "";
            }
            navigateGameModule.onResume(schema);
        }
        doResume();
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public void onDestroy() {
        super.onDestroy();
        try {
            UnityJsEngine unityJsEngine = this.unityJsEngine;
            if (unityJsEngine != null) {
                unityJsEngine.onDestroy();
            }
            setNpthParams(6665);
            GameRecorderModule gameRecorderModule = C0JFO.LJFF;
            if (gameRecorderModule != null) {
                gameRecorderModule.onUnityCloseEvent();
            }
            NetworkModule networkModule = C0JFO.LJIIL;
            if (networkModule != null) {
                networkModule.onDestroy();
            }
            BdpLogger.d("UCUnityLifecycle", "onDestroy");
            APKProtectorUtils.setAPKPath(null);
            this.assertManager = null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.nat.uni5", "odes", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        try {
            UnityPlayer unityPlayer = this.unityPlayer;
            if (unityPlayer != null) {
                Intrinsics.checkNotNull(unityPlayer);
                unityPlayer.destroy();
            }
            this.unityPlayer = null;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.mi.nat.uni5", "odes", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            String localizedMessage = e2.getLocalizedMessage();
            if (localizedMessage != null) {
                BdpLogger.e("UnityPlayerActivity", localizedMessage);
            }
        }
    }

    public final void startLoadNativeGameAsset() {
        UnityNativeAssertManager unityNativeAssertManager;
        boolean z;
        WeakReference<UnityNativeAssertManager> assertManager = UnityGamePkgReader.INSTANCE.getAssertManager();
        if (assertManager != null) {
            unityNativeAssertManager = assertManager.get();
        } else {
            unityNativeAssertManager = null;
        }
        this.assertManager = unityNativeAssertManager;
        if (unityNativeAssertManager == null) {
            this.assertManager = new UnityNativeAssertManager(getAppContext(), getLaunchData(), getFileDao());
            z = true;
        } else {
            z = false;
        }
        UnityNativeAssertManager unityNativeAssertManager2 = this.assertManager;
        if (unityNativeAssertManager2 != null) {
            unityNativeAssertManager2.bindAbility(this);
        }
        if (z) {
            AbstractC484120Irv.Companion.getClass();
            BdpLogger.i(AbstractC484120Irv.TAG, "needStart");
            UnityNativeAssertManager unityNativeAssertManager3 = this.assertManager;
            if (unityNativeAssertManager3 != null) {
                unityNativeAssertManager3.start(getGameEngineInfo());
                return;
            }
            return;
        }
        AbstractC484120Irv.Companion.getClass();
        BdpLogger.i(AbstractC484120Irv.TAG, "not needStart");
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public void onPause() {
        Surface surface;
        super.onPause();
        if (((FeedDirectPlayCardService) getAppContext().getService(FeedDirectPlayCardService.class)).interceptLifecycle()) {
            ConcurrentHashMap<String, Bundle> concurrentHashMap = FeedDirectPlayController.LIZ;
            Bundle bundle = FeedDirectPlayController.LIZ.get(getAppContext().getAppInfo().getAppId());
            if (bundle != null && (surface = (Surface) bundle.getParcelable("feed_surface")) != null) {
                AbstractC484120Irv.Companion.getClass();
                BdpLogger.i(AbstractC484120Irv.TAG, "bind surface before return Feed");
                UnityNativeEngine unityNativeEngine = UnityNativeEngine.INSTANCE;
                unityNativeEngine.bindSurface(surface, bundle.getInt("feed_surface_width"), bundle.getInt("feed_surface_height"), bundle.getInt("feed_surface_x"), bundle.getInt("feed_surface_y"));
                unityNativeEngine.changeDisplayOverride(true);
                return;
            }
            return;
        }
        HashMap map = new HashMap();
        map.put("onHide", Boolean.TRUE);
        AbstractC484120Irv.Companion.getClass();
        String str = AbstractC484120Irv.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnAppHideEvent-->");
        sb.append(map);
        BdpLogger.d(str, StringBuilderCache.release(sb));
        UNBridge.call("OnAppHideEvent", map);
        C472400IXr.LIZ(false);
        doPause();
    }

    public final void openWindow$unity_basic_release() {
        String schema;
        SchemaInfo schemaInfo = getFileDao().schema;
        if (schemaInfo != null && (schema = schemaInfo.toSchema()) != null) {
            AbstractC484120Irv.Companion.getClass();
            BdpLogger.i(AbstractC484120Irv.TAG, "openWindow");
            SchemaInfo schemaInfo2 = SchemaInfo.Companion.parse(schema);
            if (schemaInfo2 != null) {
                JSONObject query = schemaInfo2.getQuery();
                if (query == null) {
                    query = new JSONObject();
                }
                query.put("mp_unity_silent_download_finish_click", true);
                SchemaInfo.Builder builder = new SchemaInfo.Builder(schema);
                builder.query(query);
                String strValueOf = String.valueOf(builder.build());
                Application hostApplication = HostAppInfoUtil.getHostApplication();
                Intent intent = new Intent(hostApplication, (Class<?>) SCMainProcessService.class);
                intent.putExtra("open_schema", strValueOf);
                intent.putExtra("appName", getFileDao().metaInfo.appName);
                intent.putExtra("imageUrl", getFileDao().metaInfo.icon);
                intent.putExtra("engine_code", getGameEngineInfo().LIZ);
                intent.addFlags(268435456);
                hostApplication.startService(intent);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("mp_id", getFileDao().metaInfo.appId);
                jSONObject.put("mp_name", getFileDao().metaInfo.appName);
                C473750IbC.LIZ(getAppContext(), "mp_unity_silent_download_finish_show", getGameEngineInfo().LIZ, jSONObject);
            }
        }
    }

    private final boolean checkEnvironment() {
        String str = null;
        if (!((Boolean) C472370IXo.LIZ("init", Boolean.FALSE)).booleanValue()) {
            AbstractC484120Irv.Companion.getClass();
            BdpLogger.e(AbstractC484120Irv.TAG, "UCConfigCenter not initialized, restart");
            UnityNativeAssertManager unityNativeAssertManager = this.assertManager;
            if (unityNativeAssertManager != null) {
                LoadingErrorCode loadingErrorCode = LoadingErrorCode.GAME_SETUP_ERROR;
                LaunchData launchData = getLaunchData();
                if (launchData != null) {
                    str = launchData.routeId;
                }
                unityNativeAssertManager.showReStartGameBtn(loadingErrorCode, str, "UCConfigCenter not initialized, restart");
            }
            return false;
        }
        AbstractC484120Irv.Companion.getClass();
        String str2 = AbstractC484120Irv.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkEnvironment: ");
        sb.append(this.apkPath);
        BdpLogger.i(str2, StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(this.apkPath) && !TextUtils.isEmpty(this.mLibPath) && !TextUtils.isEmpty(this.mExternalFilesPath) && !TextUtils.isEmpty(this.mExternalCachePath) && !TextUtils.isEmpty(this.mFilesPath) && !TextUtils.isEmpty(this.mCachePath) && !TextUtils.isEmpty(this.mVersionType)) {
            if (!new File(this.apkPath).exists()) {
                BdpLogger.e(str2, "UC apk file is empty, stop the process");
                UnityNativeAssertManager unityNativeAssertManager2 = this.assertManager;
                if (unityNativeAssertManager2 != null) {
                    LoadingErrorCode loadingErrorCode2 = LoadingErrorCode.GAME_SETUP_ERROR;
                    LaunchData launchData2 = getLaunchData();
                    if (launchData2 != null) {
                        str = launchData2.routeId;
                    }
                    unityNativeAssertManager2.showReStartGameBtn(loadingErrorCode2, str, "UC apk file is empty, stop the process");
                }
                return false;
            }
            Map<String, AbstractC481060Imz> map = C481050Imy.LIZ;
            File file = new File(C481050Imy.LJ(this.mLibPath)[0]);
            String[] list = file.list();
            if (file.exists() && list != null && list.length != 0) {
                return true;
            }
            BdpLogger.e(str2, "UC lib folder is empty, stop the process");
            UnityNativeAssertManager unityNativeAssertManager3 = this.assertManager;
            if (unityNativeAssertManager3 != null) {
                LoadingErrorCode loadingErrorCode3 = LoadingErrorCode.GAME_SETUP_ERROR;
                LaunchData launchData3 = getLaunchData();
                if (launchData3 != null) {
                    str = launchData3.routeId;
                }
                unityNativeAssertManager3.showReStartGameBtn(loadingErrorCode3, str, "UC lib folder is empty, stop the process");
            }
            return false;
        }
        BdpLogger.e(str2, "UC env not setup right!");
        UnityNativeAssertManager unityNativeAssertManager4 = this.assertManager;
        if (unityNativeAssertManager4 != null) {
            LoadingErrorCode loadingErrorCode4 = LoadingErrorCode.GAME_SETUP_ERROR;
            LaunchData launchData4 = getLaunchData();
            if (launchData4 != null) {
                str = launchData4.routeId;
            }
            unityNativeAssertManager4.showReStartGameBtn(loadingErrorCode4, str, "UC env not setup right!");
        }
        return false;
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public void setActivityResultHandler(InterfaceC484190Is2 handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.activityResultHandler = handler;
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public Resources.Theme getTheme(Resources.Theme theme) {
        if (theme == null) {
            return null;
        }
        theme.applyStyle(R.style.__res_0x7f12098c, true);
        return theme;
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public Boolean onGenericMotionEvent(MotionEvent motionEvent) {
        UnityPlayer unityPlayer = this.unityPlayer;
        if (unityPlayer != null) {
            return Boolean.valueOf(unityPlayer.injectEvent(motionEvent));
        }
        return null;
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public Boolean onTouchEvent(MotionEvent motionEvent) {
        UnityPlayer unityPlayer = this.unityPlayer;
        if (unityPlayer != null) {
            return Boolean.valueOf(unityPlayer.injectEvent(motionEvent));
        }
        return Boolean.TRUE;
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public void onTrimMemory(int i) {
        UnityPlayer unityPlayer;
        super.onTrimMemory(i);
        if (i == 15 && (unityPlayer = this.unityPlayer) != null) {
            unityPlayer.lowMemory();
        }
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public Boolean dispatchKeyEvent(KeyEvent keyEvent) {
        UnityPlayer unityPlayer = this.unityPlayer;
        if (unityPlayer != null && keyEvent != null && keyEvent.getAction() == 2) {
            return Boolean.valueOf(unityPlayer.injectEvent(keyEvent));
        }
        return null;
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public void onWindowFocusChanged(boolean z) {
        UnityPlayer unityPlayer;
        super.onWindowFocusChanged(z);
        if ((z || !((FeedDirectPlayCardService) getAppContext().getService(FeedDirectPlayCardService.class)).interceptLifecycle()) && (unityPlayer = this.unityPlayer) != null) {
            unityPlayer.windowFocusChanged(z);
        }
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public File getExternalFilesDir(String str) {
        C484140Irx c484140Irx = AbstractC484120Irv.Companion;
        c484140Irx.getClass();
        String str2 = AbstractC484120Irv.TAG;
        BdpLogger.d(str2, "UC getExternalFilesDir");
        if (this.mExternalFilesPath.length() == 0) {
            c484140Irx.getClass();
            BdpLogger.e(str2, "UC getExternalFilesDir fallback to super");
            return null;
        }
        if (this.mExtFilesDir == null) {
            this.mExtFilesDir = new File(this.mExternalFilesPath);
        }
        return this.mExtFilesDir;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC484120Irv, X.C0J2A
    public Bitmap getSnapshot(boolean z) throws InterruptedException {
        UnityPlayer unityPlayer = this.unityPlayer;
        if (unityPlayer == null) {
            return null;
        }
        UnityReflectionUtils unityReflectionUtils = UnityReflectionUtils.INSTANCE;
        Intrinsics.checkNotNull(unityPlayer);
        SurfaceView unitySurfaceView2 = unityReflectionUtils.getUnitySurfaceView2(unityPlayer);
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        BitmapUtils.INSTANCE.getSnapshotBySurfaceView(unitySurfaceView2, new BitmapUtils.BitmapListener() { // from class: com.bytedance.minigame.nativegame.UnityNativeGameAbility.getSnapshot.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.minigame.bdp.unitycontainer.utils.BitmapUtils.BitmapListener
            public void callback(Bitmap bitmap) {
                objectRef.element = bitmap;
                countDownLatch.countDown();
            }
        });
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.nat.uni5", "gsn", "java/lang/InterruptedException", ProfileManager.VERSION);
        }
        return (Bitmap) objectRef.element;
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public void onNewActivity(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            ReflectUtil.setFieldOrThrow(UnityNativeEngine.INSTANCE.getUnityPlayer(), "mContext", activity);
            C0JNS.LIZ = activity;
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.nat.uni5", "onNewActivity", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public void onNewIntent(Intent intent) {
        Activity activity = this.activity;
        if (activity != null) {
            activity.setIntent(intent);
        }
        if (this.unityPlayer != null) {
            try {
                if (UnityPlayer.class.getMethod("newIntent", Intent.class) != null) {
                    UnityPlayer unityPlayer = this.unityPlayer;
                    Intrinsics.checkNotNull(unityPlayer);
                    unityPlayer.newIntent(intent);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.nat.uni5", "oneint2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public boolean setRequestedOrientation(int i) {
        if (isCallFromUnityPlayer()) {
            AbstractC484120Irv.Companion.getClass();
            BdpLogger.i(AbstractC484120Irv.TAG, "call setRequestedOrientation from UnityPlayer");
            return true;
        }
        boolean zIsShowingVideoAd = ((GameAdManagerService) getAppContext().getService(GameAdManagerService.class)).isShowingVideoAd();
        if (getCurScreenOrientation() != getScreenOrientation() && zIsShowingVideoAd) {
            return true;
        }
        return super.setRequestedOrientation(i);
    }

    public final void configJsEnv$unity_basic_release(StarkLocations starkLocations) {
        boolean zOptBoolean = false;
        if (this.jsConfigResult.getValue() != null) {
            AbstractC484120Irv.Companion.getClass();
            BdpLogger.i(AbstractC484120Irv.TAG, "#configJsEnv has result");
            return;
        }
        Chain.Companion companion = Chain.Companion;
        JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ("mgl_unity_native_jscall_flag");
        if (jSONObjectLIZIZ != null) {
            zOptBoolean = jSONObjectLIZIZ.optBoolean("nativeCallJsFlag", false);
        }
        Chain chainSimple = companion.simple(Boolean.valueOf(zOptBoolean));
        chainSimple.postOnIO();
        Chain chainJoin = chainSimple.map(new ALambdaS587S0200000_11(this, starkLocations, 136)).waitIfAbsent(this.jsConfigResult).join(AFLambdaS424S0000000_11.get$arr$(123));
        chainJoin.postOnMain();
        chainJoin.map(new ALambdaS587S0200000_11(this, starkLocations, 137)).start();
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public String getSharedPreferencesName(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        AbstractC484120Irv.Companion.getClass();
        BdpLogger.i(AbstractC484120Irv.TAG, "UC getSharedPreferences");
        String str = this.mPackageName;
        if (str.length() == 0) {
            return null;
        }
        if (this.mVersionType.length() != 0 && !Intrinsics.areEqual(this.mVersionType, "current")) {
            String str2 = String.format("_uc_%s_%s_%s", Arrays.copyOf(new Object[]{str, this.mVersionType, name}, 3));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("_uc_");
        sb.append(str);
        sb.append(name);
        return StringBuilderCache.release(sb);
    }

    private final void addLaunchOptionFromSchema(Map<String, Object> map) throws JSONException {
        try {
            IAppInfo appInfo = getAppContext().getAppInfo();
            ColdLaunchOptionEntity coldLaunchOption = ((LaunchInfoService) getAppContext().getService(LaunchInfoService.class)).getColdLaunchOption();
            SchemaInfo schemeInfo = appInfo.getSchemeInfo();
            Intrinsics.checkNotNull(schemeInfo);
            map.put("refererInfo", schemeInfo.getRefererInfo());
            SchemaInfo schemeInfo2 = appInfo.getSchemeInfo();
            Intrinsics.checkNotNull(schemeInfo2);
            map.put("query", schemeInfo2.getQuery());
            String extraJson = appInfo.getExtraJson();
            if (extraJson != null) {
                map.put(MiPushMessage.KEY_EXTRA, new JSONObject(extraJson));
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, coldLaunchOption.path);
            jSONObject.put(Scene.SCENE_SERVICE, coldLaunchOption.scene);
            jSONObject.put("subScene", coldLaunchOption.subScene);
            jSONObject.put("shareTicket", coldLaunchOption.shareTicket);
            jSONObject.put("groupId", coldLaunchOption.groupId);
            jSONObject.put("isSticky", coldLaunchOption.isSticky);
            map.put("otherLaunchOption", jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.nat.uni5", "alauopt2fsc", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    private final void initIntent(StarkLocations starkLocations) {
        Bundle bundle;
        Activity currentActivity = getAppContext().getCurrentActivity();
        this.activity = currentActivity;
        if (currentActivity != null) {
            Intent intent = currentActivity.getIntent();
            if (intent == null || (bundle = intent.getExtras()) == null) {
                bundle = new Bundle();
            }
            bundle.putString("apk_path", starkLocations.apkPath);
            bundle.putString("resident_lib_path", starkLocations.libraryPath);
            bundle.putString("resident_external_cache", starkLocations.extCachePath);
            bundle.putString("resident_external_files", starkLocations.extFilePath);
            bundle.putString("resident_files", starkLocations.filePath);
            bundle.putString("resident_cache", starkLocations.cachePath);
            bundle.putString("resident_package_name", starkLocations.packageName);
            bundle.putString("version_type", starkLocations.versionType);
            bundle.putString("engine_folder", starkLocations.engineFolder);
            if (getGameEngineInfo().LIZIZ == GameEngine.UnityInstantGame) {
                String appId = getAppContext().getAppInfo().getAppId();
                String string = bundle.getString("engine_folder");
                AbstractC484120Irv.Companion.getClass();
                String str = AbstractC484120Irv.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IG id:");
                sb.append(appId);
                sb.append(" engine:");
                sb.append(string);
                BdpLogger.i(str, StringBuilderCache.release(sb));
                bundle.putString("instantGame", appId);
                bundle.putString("engineFolder", string);
            }
            currentActivity.getIntent().putExtras(bundle);
        }
    }

    public final void onStarkUnitySDKInitFinishEvent(String config) throws JSONException {
        String gameVersion;
        String unitySDKVersion;
        String unityVersion;
        String lastNavigateMsg;
        C484220Is5 c484220Is5;
        String schema;
        Intrinsics.checkNotNullParameter(config, "config");
        try {
            AbstractC484120Irv.Companion.getClass();
            String str = AbstractC484120Irv.TAG;
            BdpLogger.i(str, "OnStarkUnitySDKInitFinishEvent");
            VersionsModule versionsModule = C0JFO.LJI;
            if (versionsModule != null) {
                gameVersion = versionsModule.getGameVersion();
            } else {
                gameVersion = "";
            }
            Intrinsics.checkNotNullExpressionValue(gameVersion, "getGameVersion()");
            VersionsModule versionsModule2 = C0JFO.LJI;
            if (versionsModule2 != null) {
                unitySDKVersion = versionsModule2.getUnitySDKVersion();
            } else {
                unitySDKVersion = "";
            }
            Intrinsics.checkNotNullExpressionValue(unitySDKVersion, "getUnitySDKVersion()");
            VersionsModule versionsModule3 = C0JFO.LJI;
            if (versionsModule3 != null) {
                unityVersion = versionsModule3.getUnityVersion();
            } else {
                unityVersion = "";
            }
            Intrinsics.checkNotNullExpressionValue(unityVersion, "getUnityEngineVersion()");
            C484130Irw.LIZ(gameVersion, unitySDKVersion, unityVersion);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            NavigateGameModule navigateGameModule = C0JFO.LJJIIJ;
            if (navigateGameModule != null) {
                SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
                if (schemeInfo == null || (schema = schemeInfo.toSchema()) == null) {
                    schema = "";
                }
                navigateGameModule.attachRefererInfoToMap(schema, linkedHashMap);
            }
            NavigateGameModule navigateGameModule2 = C0JFO.LJJIIJ;
            if (navigateGameModule2 != null) {
                lastNavigateMsg = navigateGameModule2.getLastNavigateMsg();
            } else {
                lastNavigateMsg = null;
            }
            if (!TextUtils.isEmpty(lastNavigateMsg)) {
                linkedHashMap.put("navigate_msg", lastNavigateMsg);
            }
            linkedHashMap.put("host_AppId", HostAppInfoUtil.getHostInfo().getAppId());
            linkedHashMap.put("host_AppName", HostAppInfoUtil.getHostInfo().getAppName());
            BdpHostInfo hostInfo = HostAppInfoUtil.getHostInfo();
            String appId = getAppContext().getAppInfo().getAppId();
            if (appId == null) {
                appId = "";
            }
            linkedHashMap.put("device_id", hostInfo.getDeviceId(appId));
            linkedHashMap.put("launch_from", getAppContext().getAppInfo().getScene());
            linkedHashMap.put("uc_runtime", C472370IXo.LIZ("launchfrom", 1));
            linkedHashMap.put("version_type", getAppContext().getAppInfo().getVersionType().name());
            addLaunchOptionFromSchema(linkedHashMap);
            synchronized (C484220Is5.LJ) {
                c484220Is5 = C484220Is5.LJFF;
            }
            if (c484220Is5 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c484220Is5.LIZJ);
                sb.append("");
                linkedHashMap.put("host_AppId", StringBuilderCache.release(sb));
                linkedHashMap.put("launch_from", c484220Is5.LIZ);
                JSONObject jSONObject = (JSONObject) linkedHashMap.get("otherLaunchOption");
                if (jSONObject != null) {
                    jSONObject.put(Scene.SCENE_SERVICE, c484220Is5.LIZ);
                }
            }
            if (MiscModule.LJFF == MiscModule.eContainerType.Unity) {
                BdpLogger.i(str, "call OnStarkContainerInit");
                UNBridge.call("OnStarkContainerInit", linkedHashMap);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("OnStarkUnitySDKInitFinishEvent : ");
            sb2.append(linkedHashMap);
            BdpLogger.d(str, StringBuilderCache.release(sb2));
            setNpthParams(6669);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.nat.uni5", "onStarkUnitySDKInitFinishEvent", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x01ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void initUnityPlayerEnv(com.bytedance.minigame.nativegame.pipeline.StarkLocations r21) {
        /*
            Method dump skipped, instructions count: 578
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.nativegame.UnityNativeGameAbility.initUnityPlayerEnv(com.bytedance.minigame.nativegame.pipeline.StarkLocations):void");
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public boolean onKeyDownInner(int i, KeyEvent keyEvent) {
        UnityPlayer unityPlayer = this.unityPlayer;
        if (unityPlayer != null) {
            return unityPlayer.onKeyDown(i, keyEvent);
        }
        return true;
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public Boolean onKeyUp(int i, KeyEvent keyEvent) {
        UnityPlayer unityPlayer = this.unityPlayer;
        if (unityPlayer != null) {
            return Boolean.valueOf(unityPlayer.injectEvent(keyEvent));
        }
        return Boolean.TRUE;
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public void realFinishApp(int i, final int i2) {
        UnityPlayer unityPlayer;
        if ((!C0J1Y.LJFF(i2) && !C0JTV.LIZIZ()) || (unityPlayer = this.unityPlayer) == null) {
            return;
        }
        UnityReflectionUtils unityReflectionUtils = UnityReflectionUtils.INSTANCE;
        Intrinsics.checkNotNull(unityPlayer);
        SurfaceView unitySurfaceView2 = unityReflectionUtils.getUnitySurfaceView2(unityPlayer);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        BitmapUtils.INSTANCE.getSnapshotBySurfaceView(unitySurfaceView2, new BitmapUtils.BitmapListener() { // from class: com.bytedance.minigame.nativegame.UnityNativeGameAbility.realFinishApp.1
            @Override // com.bytedance.minigame.bdp.unitycontainer.utils.BitmapUtils.BitmapListener
            public void callback(Bitmap bitmap) {
                if (!C0J1Y.LJFF(i2) && !C0JTV.LIZIZ()) {
                    return;
                }
                BitmapUtils.detectBlank(this.getAppContext(), bitmap, jCurrentTimeMillis);
            }
        });
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public void onCreate(SchemaInfo schemaInfo, LaunchData launchData) {
        C484180Is1 c484180Is1LIZIZ;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        Intrinsics.checkNotNullParameter(launchData, "launchData");
        super.onCreate(schemaInfo, launchData);
        AbstractC484120Irv.Companion.getClass();
        BdpLogger.i(AbstractC484120Irv.TAG, "onCreate");
        getMiniGameLoadingService().updateGameLoadProgress(NativeGameLoadingState.META_READY.getProgress());
        setNpthParams(6669);
        ((SCAdFree) getAppContext().getService(SCAdFree.class)).requestAdFreeOnAppLaunch();
        if (C484170Is0.LIZJ() && (c484180Is1LIZIZ = C484170Is0.LIZIZ(getFileDao())) != null && c484180Is1LIZIZ.LIZLLL() > 0) {
            C484180Is1 c484180Is1LIZIZ2 = C484170Is0.LIZIZ(getFileDao());
            if (c484180Is1LIZIZ2 != null) {
                numValueOf = Integer.valueOf(c484180Is1LIZIZ2.LIZLLL());
            } else {
                numValueOf = null;
            }
            Intrinsics.checkNotNull(numValueOf);
            BdpPool.postMain(numValueOf.intValue(), new ALambdaS842S0100000_11(this, 346));
        } else {
            startLoadNativeGameAsset();
        }
        if (C482810Ipo.LJ()) {
            String packageCodePath = ((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getHostApplication().getPackageCodePath();
            if (!TextUtils.isEmpty(packageCodePath)) {
                BdpPool.execute(new ARunnableS39S1000000_11(packageCodePath, 1));
            }
        }
    }

    private final void renderUnityPlayer(Activity activity, long j) throws JSONException {
        IBatManManger iBatManMangerLIZ;
        boolean z;
        boolean z2;
        UnityNativeEngine.InitUnityResult initUnityResultInitUnityPlayer;
        String str;
        ActivityC489520J1n activityC489520J1n;
        AbstractC484120Irv.Companion.getClass();
        String str2 = AbstractC484120Irv.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderUp ->");
        sb.append(activity);
        BdpLogger.i(str2, StringBuilderCache.release(sb));
        getMiniGameLoadingService().updateGameLoadProgress(NativeGameLoadingState.CHECK_UNITY_PLAYER_ENV_SUCCESS.getProgress());
        if (this.unityPlayer == null) {
            getMiniGameLoadingService().updateGameLoadProgress(NativeGameLoadingState.BIND_UNITY_PLAYER_START.getProgress());
            BdpLogger.d(str2, "InjectionUtils start injection");
            Map<String, AbstractC481060Imz> map = C481050Imy.LIZ;
            String[] strArrLJ = C481050Imy.LJ(this.mLibPath);
            ((LoadStateManager) getAppContext().getService(LoadStateManager.class)).setLoadState("rendering");
            ((LoadStateManager) getAppContext().getService(LoadStateManager.class)).startRenderTime();
            ApplicationInfo applicationInfo = new ApplicationInfo(getAppContext().getApplicationContext().getApplicationInfo());
            this.mAppInfo = applicationInfo;
            applicationInfo.nativeLibraryDir = strArrLJ[0];
            if (!((BdpMiniGameDependService) BdpManager.getInst().getService(BdpMiniGameDependService.class)).enableHostStackHotLaunch() && !((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).getMiniAppLaunchConfig().isLaunchWithFloatStyle()) {
                z = false;
            } else {
                z = true;
            }
            if ((activity instanceof ActivityC489520J1n) && (activityC489520J1n = (ActivityC489520J1n) activity) != null && activityC489520J1n.isInHostStack() && z) {
                z2 = true;
                Application applicationContext = getAppContext().getApplicationContext();
                UnityNativeEngine unityNativeEngine = UnityNativeEngine.INSTANCE;
                initUnityResultInitUnityPlayer = unityNativeEngine.initUnityPlayer(new UnityDelegateActivity(applicationContext, unityNativeEngine.getPrepareData()), getAppContext().getApplicationContext());
            } else {
                z2 = false;
                initUnityResultInitUnityPlayer = UnityNativeEngine.INSTANCE.initUnityPlayer(activity, getAppContext().getApplicationContext());
            }
            if (!initUnityResultInitUnityPlayer.isSuccess()) {
                BdpLogger.e(str2, "create UnityPlayer error");
                MiniGameLaunchViewService miniGameLoadingService = getMiniGameLoadingService();
                LoadingErrorCode loadingErrorCode = LoadingErrorCode.GAME_SETUP_ERROR;
                miniGameLoadingService.showGameLoadingFail(String.valueOf(loadingErrorCode.getValue()), "游戏启动失败，无法进入游戏", "重试", new InterfaceC492940JEr() { // from class: com.bytedance.minigame.nativegame.UnityNativeGameAbility.renderUnityPlayer.1
                    @Override // X.InterfaceC492940JEr
                    public void btnClick() {
                        GameReStartUtil.Companion.reStartGame(UnityNativeGameAbility.this.getAppContext());
                    }
                });
                GameTimeline gameTimeline = (GameTimeline) getAppContext().getService(GameTimeline.class);
                LaunchData launchData = getLaunchData();
                if (launchData == null || (str = launchData.routeId) == null) {
                    str = "";
                }
                gameTimeline.loadFailed(str, LoadFailedType.MiniGameInitError.INSTANCE, "game launch failed", loadingErrorCode.getValue());
                return;
            }
            ((GameTimeline) getAppContext().getService(GameTimeline.class)).recordNativeDurationWhenGameJsReady(SystemClock.elapsedRealtime() - j);
            UnityPlayer unityPlayer = UnityNativeEngine.INSTANCE.getUnityPlayer();
            this.unityPlayer = unityPlayer;
            if (z2) {
                try {
                    ReflectUtil.setFieldOrThrow(unityPlayer, "mContext", activity);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.mi.nat.uni5", "renderUnityPlayer", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            FrameLayout frameLayout = this.rootView;
            Intrinsics.checkNotNull(frameLayout);
            frameLayout.addView((View) this.unityPlayer, 0);
            UnityPlayer unityPlayer2 = this.unityPlayer;
            Intrinsics.checkNotNull(unityPlayer2);
            unityPlayer2.requestFocus();
            ((MpTimeLineReporterService) getAppContext().getService(MpTimeLineReporterService.class)).addPoint("game_first_frame_show");
            ((LoadStateManager) getAppContext().getService(LoadStateManager.class)).setLoadStartTime(TimeMeter.newAndStart());
            C473420Iaf c473420IafLIZ = C473420Iaf.LJIIIZ.LIZ();
            if (c473420IafLIZ != null) {
                c473420IafLIZ.LJFF("load_success");
            }
        } else {
            BdpLogger.e(str2, "player already rendered!!!");
        }
        AbstractC484120Irv.Companion.getClass();
        String str3 = AbstractC484120Irv.TAG;
        BdpLogger.i(str3, "native unity env ready");
        UnityPlayer unityPlayer3 = this.unityPlayer;
        if (unityPlayer3 != null) {
            Intrinsics.checkNotNull(unityPlayer3);
            unityPlayer3.resume();
            BdpPool.postMain(150L, new Runnable() { // from class: com.bytedance.minigame.nativegame.UnityNativeGameAbility.renderUnityPlayer.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    UnityPlayer unityPlayer4 = UnityNativeGameAbility.this.unityPlayer;
                    Intrinsics.checkNotNull(unityPlayer4);
                    unityPlayer4.windowFocusChanged(true);
                    UnityPlayer unityPlayer5 = UnityNativeGameAbility.this.unityPlayer;
                    Intrinsics.checkNotNull(unityPlayer5);
                    if (!unityPlayer5.hasWindowFocus()) {
                        AbstractC484120Irv.Companion.getClass();
                        BdpLogger.i(AbstractC484120Irv.TAG, "force set window focus changed");
                        UnityPlayer unityPlayer6 = UnityNativeGameAbility.this.unityPlayer;
                        Intrinsics.checkNotNull(unityPlayer6);
                        unityPlayer6.windowFocusChanged(true);
                    }
                    if (((MiniAppStatusService) UnityNativeGameAbility.this.getAppContext().getService(MiniAppStatusService.class)).getMiniAppLaunchConfig().isLaunchWithFloatStyle()) {
                        UnityReflectionUtils unityReflectionUtils = UnityReflectionUtils.INSTANCE;
                        UnityPlayer unityPlayer7 = UnityNativeGameAbility.this.unityPlayer;
                        Intrinsics.checkNotNull(unityPlayer7);
                        SurfaceView unitySurfaceView2 = unityReflectionUtils.getUnitySurfaceView2(unityPlayer7);
                        if (unitySurfaceView2 != null) {
                            unitySurfaceView2.getHolder().setFormat(-1);
                            unitySurfaceView2.setZOrderOnTop(false);
                        }
                    }
                }
            });
            IBatManManger iBatManMangerLIZ2 = C489900J2z.LIZ();
            if (iBatManMangerLIZ2 != null && iBatManMangerLIZ2.LJFF() && (iBatManMangerLIZ = C489900J2z.LIZ()) != null) {
                iBatManMangerLIZ.muteAudio(true);
            }
        }
        getMiniGameLoadingService().updateGameLoadProgress(NativeGameLoadingState.BIND_UNITY_PLAYER_SUCCESS.getProgress());
        LaunchTask.reportDuration(getAppContext());
        BdpLogger.i(str3, "receive OnStarkUnitySDKInitFinishEvent");
        this.firstFrameCallback.invoke(0);
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public void onRequestPermissionsResult(int i, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        Object objLIZ = C472370IXo.LIZ("enable_permission_check", Boolean.TRUE);
        Intrinsics.checkNotNullExpressionValue(objLIZ, "get(\n                UCD…CHECK, true\n            )");
        if (((Boolean) objLIZ).booleanValue()) {
            Activity currentActivity = getAppContext().getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity);
            UCPermissionManager.notifyPermissionsChange(currentActivity, permissions, grantResults);
        }
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public boolean onActivityResult(int i, int i2, Intent intent) {
        AuthorizationService authorizationService;
        AuthorizeManager authorizeManager;
        InterfaceC484190Is2 interfaceC484190Is2 = this.activityResultHandler;
        if (interfaceC484190Is2 != null && interfaceC484190Is2.LIZ(i, i2, intent)) {
            return true;
        }
        BdpAppContext appContext = getAppContext();
        if (i == 5 && i2 == 51 && intent != null) {
            Serializable serializableExtra = intent.getSerializableExtra("extra_change_permission_map");
            Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.Int, kotlin.Boolean>");
            Map map = (Map) serializableExtra;
            if (appContext != null && (authorizationService = (AuthorizationService) appContext.getService(AuthorizationService.class)) != null && (authorizeManager = authorizationService.getAuthorizeManager()) != null) {
                for (Map.Entry entry : map.entrySet()) {
                    int iIntValue = ((Number) entry.getKey()).intValue();
                    boolean zBooleanValue = ((Boolean) entry.getValue()).booleanValue();
                    authorizeManager.setGranted(iIntValue, zBooleanValue);
                    authorizeManager.syncAuthorizeToServer(iIntValue, zBooleanValue);
                    BdpLogger.d("UcSettings", "change permission ", Integer.valueOf(iIntValue), " ", Boolean.valueOf(zBooleanValue));
                }
                return true;
            }
        }
        List<InterfaceC484200Is3> list = C484160Irz.LIZ.LIZ;
        Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.List<com.minigame.merge.miniapphost.ubasicbase.ucbase.service.ctrl.UcBaseCtrl>");
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            ((InterfaceC484200Is3) it.next()).LIZ();
        }
        ((ArrayList) C484160Irz.LIZ.LIZ).clear();
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public UnityNativeGameAbility(BdpAppContext appContext, MiniAppFileDao fileDao, C472300IXh gameEngineInfo, FrameLayout frameLayout, Function1<? super TimeMeter, Unit> jsLoadSucceedCallback, Function1<? super Integer, Unit> firstFrameCallback) {
        super(appContext, fileDao, gameEngineInfo);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(gameEngineInfo, "gameEngineInfo");
        Intrinsics.checkNotNullParameter(jsLoadSucceedCallback, "jsLoadSucceedCallback");
        Intrinsics.checkNotNullParameter(firstFrameCallback, "firstFrameCallback");
        this.appContext = appContext;
        this.fileDao = fileDao;
        this.gameEngineInfo = gameEngineInfo;
        this.rootView = frameLayout;
        this.jsLoadSucceedCallback = jsLoadSucceedCallback;
        this.firstFrameCallback = firstFrameCallback;
        this.apkPath = "";
        this.mPackageName = "";
        this.mFilesPath = "";
        this.mCachePath = "";
        this.mExternalFilesPath = "";
        this.mExternalCachePath = "";
        this.mLibPath = "";
        this.mVersionType = "";
        this.renderType = "";
        this.jsConfigResult = new AbsentValue<>();
    }
}
