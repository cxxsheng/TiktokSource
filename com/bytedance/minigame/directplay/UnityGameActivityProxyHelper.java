package com.bytedance.minigame.directplay;

import X.ActivityC489520J1n;
import X.C0J29;
import X.C0J2A;
import X.C0J5K;
import X.C472300IXh;
import X.C484670Iso;
import X.C485560IuF;
import X.C486830IwI;
import X.InterfaceC485580IuH;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.bdp.unitycontainer.game.impl.UnityGameAbilityServiceImpl;
import com.bytedance.minigame.bdp.unitycontainer.launch.LaunchTask;
import com.bytedance.minigame.cloudgame.UnityCloudGameAbility;
import com.bytedance.minigame.common.engine.UnityJsEngine;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.app.minigame.basic.util.TTGameStuckDetector;
import com.bytedance.minigame.mix.IUnityVarInject;
import com.bytedance.minigame.nativegame.UnityNativeGameAbility;
import com.bytedance.minigame.webglgame.UnityWebGlGameAbility;
import com.bytedance.minigame.webglgame.service.exit.ScGameEventServiceImpl;
import com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper;
import com.minigame.merge.miniapp.game.directplay.MiniGameViewService;
import com.minigame.merge.miniapp.jsbridge.TMGRuntime;
import com.minigame.merge.miniapp.launchschedule.UnityGameLaunchService;
import com.minigame.merge.miniapp.mix.IUnityMixService;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngine;
import com.minigame.merge.miniapphost.ubasicbase.ucbase.game.IUnityGameAbilityService;
import com.minigame.merge.miniapphost.ubasicbase.ucbase.service.ScGameEventService;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.tt.miniapp.container.LaunchData;
import com.tt.miniapp.debug.remote.RemoteDebugStatusView;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import java.io.File;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS331S0300000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class UnityGameActivityProxyHelper extends MiniGameActivityProxyHelper implements IUnityVarInject {
    public final String TAG;
    public long exitGameTime;
    public C472300IXh gameEngineInfo;
    public TTGameStuckDetector gameStuckDetector;
    public boolean hasReceiveFirstFrame;
    public C0J2A iGameAbility;
    public boolean isLaunched;
    public C0J2A localGamePlusAbility;
    public final C484670Iso mBdpAppContext;
    public TMGRuntime mTmgRuntime;
    public RemoteDebugStatusView remoteDebugStatusView;

    public /* bridge */ /* synthetic */ void addKeyBoardTextChangeListener(TextWatcher textWatcher) {
    }

    @Override // com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper
    public void executeGameApp() {
    }

    @Override // com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper, X.AbstractC484000Irj, X.InterfaceC489530J1o
    public void onLowMemory() {
        C0J2A c0j2a = this.iGameAbility;
        if (c0j2a != null) {
            c0j2a.onLowMemory();
        }
    }

    @Override // com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper
    public void doEnginePause() {
        TTGameStuckDetector tTGameStuckDetector = this.gameStuckDetector;
        if (tTGameStuckDetector != null) {
            tTGameStuckDetector.setPause(true);
        }
        C0J2A c0j2a = this.iGameAbility;
        if (c0j2a != null) {
            c0j2a.doPause();
        }
    }

    @Override // com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper
    public void doEngineResume() {
        TTGameStuckDetector tTGameStuckDetector = this.gameStuckDetector;
        if (tTGameStuckDetector != null) {
            tTGameStuckDetector.setPause(false);
        }
        C0J2A c0j2a = this.iGameAbility;
        if (c0j2a != null) {
            c0j2a.doResume();
        }
    }

    @Override // com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper, X.AbstractC484000Irj, X.InterfaceC489530J1o
    public ApplicationInfo getApplicationInfo() {
        C0J2A c0j2a = this.iGameAbility;
        if (c0j2a != null) {
            return c0j2a.getApplicationInfo();
        }
        return null;
    }

    @Override // com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper, X.AbstractC484000Irj, X.InterfaceC489530J1o
    public File getCacheDir() {
        C0J2A c0j2a = this.iGameAbility;
        if (c0j2a != null) {
            return c0j2a.getCacheDir();
        }
        return null;
    }

    @Override // com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper, X.AbstractC484000Irj, X.InterfaceC489530J1o
    public int getEngineCode() {
        C0J2A c0j2a = this.iGameAbility;
        if (c0j2a != null) {
            return c0j2a.getEngineCode();
        }
        return super.getEngineCode();
    }

    @Override // com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper, X.AbstractC484000Irj, X.InterfaceC489530J1o
    public File getExternalCacheDir() {
        C0J2A c0j2a = this.iGameAbility;
        if (c0j2a != null) {
            return c0j2a.getExternalCacheDir();
        }
        return null;
    }

    @Override // com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper, X.AbstractC484000Irj, X.InterfaceC489530J1o
    public File getFilesDir() {
        C0J2A c0j2a = this.iGameAbility;
        if (c0j2a != null) {
            return c0j2a.getFilesDir();
        }
        return null;
    }

    @Override // com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper, X.AbstractC484000Irj, X.InterfaceC489530J1o
    public String getPackageCodePath() {
        C0J2A c0j2a = this.iGameAbility;
        if (c0j2a != null) {
            return c0j2a.getPackageCodePath();
        }
        return null;
    }

    @Override // com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper, X.AbstractC484000Irj, X.InterfaceC489530J1o
    public void onStart() {
        super.onStart();
        C0J2A c0j2a = this.iGameAbility;
        if (c0j2a != null) {
            c0j2a.onStart();
        }
    }

    @Override // com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper, X.AbstractC484000Irj, X.InterfaceC489530J1o
    public void onStop() {
        super.onStop();
        C0J2A c0j2a = this.iGameAbility;
        if (c0j2a != null) {
            c0j2a.onStop();
        }
    }

    private final boolean consumeBackPress() {
        Iterator it = ((CopyOnWriteArrayList) C485560IuF.LIZ.LIZ).iterator();
        while (it.hasNext()) {
            if (((InterfaceC485580IuH) it.next()).onBackPressed()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper, X.AbstractC484000Irj
    public String getRenderType() {
        String renderType;
        C0J2A c0j2a = this.iGameAbility;
        if (c0j2a == null || (renderType = c0j2a.getRenderType()) == null) {
            String renderType2 = super.getRenderType();
            Intrinsics.checkNotNullExpressionValue(renderType2, "super.getRenderType()");
            return renderType2;
        }
        return renderType;
    }

    public final void setGameInfoTask() {
        ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).postOnJsc("begin fps monitor task", new ALambdaS895S0100000_11(this, 39));
    }

    private final void registerScService() {
        UnityGameAbilityServiceImpl unityGameAbilityServiceImpl = new UnityGameAbilityServiceImpl(this.mBdpAppContext);
        unityGameAbilityServiceImpl.setUnityAbility(this.iGameAbility);
        this.mBdpAppContext.registerService(IUnityGameAbilityService.class, unityGameAbilityServiceImpl);
        C484670Iso c484670Iso = this.mBdpAppContext;
        c484670Iso.registerService(ScGameEventService.class, new ScGameEventServiceImpl(c484670Iso, new ALambdaS842S0100000_11(this, 303)));
    }

    @Override // com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper, X.AbstractC484000Irj, X.InterfaceC489530J1o
    public void onDestroy() {
        super.onDestroy();
        FragmentActivity fragmentActivity = this.mActivity;
        if (fragmentActivity != null && (fragmentActivity instanceof ActivityC489520J1n)) {
            MiniGameViewService miniGameViewService = (MiniGameViewService) this.mBdpAppContext.getService(MiniGameViewService.class);
            FragmentActivity fragmentActivity2 = this.mActivity;
            Intrinsics.checkNotNull(fragmentActivity2, "null cannot be cast to non-null type com.minigame.merge.miniapphost.MiniGameContainerActivity");
            if (miniGameViewService.dispatchBdpContextDestroy(((ActivityC489520J1n) fragmentActivity2).isInHostStack())) {
                return;
            }
        }
        C0J2A c0j2a = this.iGameAbility;
        if (c0j2a != null) {
            c0j2a.onDestroy();
        }
    }

    @Override // com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper, X.AbstractC484000Irj, X.InterfaceC489530J1o
    public void onPause() throws JSONException {
        super.onPause();
        C0J2A c0j2a = this.iGameAbility;
        if (c0j2a != null) {
            c0j2a.onPause();
        }
        FragmentActivity currentActivity = this.mBdpAppContext.getCurrentActivity();
        if (currentActivity != null) {
            C486830IwI c486830IwI = C486830IwI.LIZ;
            BdpAppContext appContext = getAppContext();
            Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
            c486830IwI.LIZ(currentActivity, appContext);
        }
    }

    @Override // com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper, X.AbstractC484000Irj, X.InterfaceC489530J1o
    public void onResume() throws JSONException {
        super.onResume();
        C0J2A c0j2a = this.iGameAbility;
        if (c0j2a != null) {
            c0j2a.onResume();
        }
        FragmentActivity currentActivity = this.mBdpAppContext.getCurrentActivity();
        if (currentActivity != null) {
            C486830IwI c486830IwI = C486830IwI.LIZ;
            BdpAppContext appContext = getAppContext();
            Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
            c486830IwI.LIZIZ(currentActivity, appContext);
        }
    }

    private final void addRemoteDebugTipsView() {
        TMGRuntime tMGRuntime;
        JSONObject settingJson;
        if (((GameTimeline) getAppContext().getService(GameTimeline.class)).isPerformanceTest() || ((settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_unity_caton_check_config")) != null && settingJson.optBoolean("enable", false))) {
            JsRuntime orNull = ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).loadJsRuntime().getOrNull();
            if (orNull instanceof TMGRuntime) {
                tMGRuntime = (TMGRuntime) orNull;
            } else {
                tMGRuntime = null;
            }
            this.mTmgRuntime = tMGRuntime;
            if (tMGRuntime != null) {
                TTGameStuckDetector tTGameStuckDetector = new TTGameStuckDetector(getMiniAppContext(), tMGRuntime.LJFF);
                this.gameStuckDetector = tTGameStuckDetector;
                tMGRuntime.LJIIJ(tTGameStuckDetector);
                Chain<Object> chainCreate = Chain.Companion.create();
                chainCreate.postOnMain();
                chainCreate.waitIfAbsent(tMGRuntime.LJIJ).map((ICnCall<N, N>) new ICnCall() { // from class: com.bytedance.minigame.directplay.UnityGameActivityProxyHelper$addRemoteDebugTipsView$1$1
                    @Override // com.bytedance.bdp.appbase.chain.ICnCall
                    public /* bridge */ /* synthetic */ Object call(Object obj, Flow flow) {
                        return call(((Boolean) obj).booleanValue(), flow);
                    }

                    public final Object call(boolean z, Flow flow) {
                        if (z) {
                            UnityGameActivityProxyHelper unityGameActivityProxyHelper = this.this$0;
                            if (unityGameActivityProxyHelper.remoteDebugStatusView == null) {
                                C484670Iso miniAppContext = this.this$0.getMiniAppContext();
                                Intrinsics.checkNotNullExpressionValue(miniAppContext, "miniAppContext");
                                unityGameActivityProxyHelper.remoteDebugStatusView = new RemoteDebugStatusView(miniAppContext);
                            }
                            RemoteDebugStatusView remoteDebugStatusView = this.this$0.remoteDebugStatusView;
                            if (remoteDebugStatusView != null && remoteDebugStatusView.getParent() != null) {
                                return null;
                            }
                            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                            layoutParams.gravity = 8388611;
                            layoutParams.topMargin = LivePhotoEditExperiments.DEFAULT;
                            ((MiniGameViewService) this.this$0.getAppContext().getService(MiniGameViewService.class)).getMiniGameView().getRootLayout().addView(this.this$0.remoteDebugStatusView, layoutParams);
                        }
                        return null;
                    }
                }).start();
            }
        }
    }

    @Override // com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper, X.AbstractC484000Irj, X.InterfaceC489530J1o
    public void onTrimMemory(int i) {
        C0J2A c0j2a = this.iGameAbility;
        if (c0j2a != null) {
            c0j2a.onTrimMemory(i);
        }
    }

    @Override // com.bytedance.minigame.mix.IUnityVarInject
    public void setGameEngineInfo(C472300IXh gameEngineInfo) {
        Intrinsics.checkNotNullParameter(gameEngineInfo, "gameEngineInfo");
        this.gameEngineInfo = gameEngineInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnityGameActivityProxyHelper(C484670Iso mBdpAppContext) {
        super(mBdpAppContext);
        Intrinsics.checkNotNullParameter(mBdpAppContext, "mBdpAppContext");
        this.mBdpAppContext = mBdpAppContext;
        this.TAG = "UnityGameActivityProxyHelper";
    }

    @Override // com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper, X.AbstractC484000Irj, X.InterfaceC489530J1o
    public Boolean dispatchKeyEvent(KeyEvent keyEvent) {
        C0J2A c0j2a = this.iGameAbility;
        if (c0j2a != null) {
            return c0j2a.dispatchKeyEvent(keyEvent);
        }
        return null;
    }

    @Override // com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper, X.AbstractC484000Irj, X.InterfaceC489530J1o
    public File getExternalFilesDir(String str) {
        C0J2A c0j2a = this.iGameAbility;
        if (c0j2a != null) {
            return c0j2a.getExternalFilesDir(str);
        }
        return null;
    }

    @Override // com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper, X.AbstractC484000Irj, X.InterfaceC489530J1o
    public String getSharedPreferencesName(String str) {
        C0J2A c0j2a;
        if (str == null || (c0j2a = this.iGameAbility) == null) {
            return null;
        }
        return c0j2a.getSharedPreferencesName(str);
    }

    @Override // com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper, X.AbstractC484000Irj, X.InterfaceC489530J1o
    public Resources.Theme getTheme(Resources.Theme theme) {
        C0J2A c0j2a = this.iGameAbility;
        if (c0j2a != null) {
            return c0j2a.getTheme(theme);
        }
        return null;
    }

    @Override // com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper, X.AbstractC484000Irj, X.InterfaceC489530J1o
    public Boolean onGenericMotionEvent(MotionEvent motionEvent) {
        C0J2A c0j2a = this.iGameAbility;
        if (c0j2a != null) {
            return c0j2a.onGenericMotionEvent(motionEvent);
        }
        return null;
    }

    @Override // com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper
    public void onNewActivity(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.onNewActivity(activity);
        C0J2A c0j2a = this.iGameAbility;
        if (c0j2a != null) {
            c0j2a.onNewActivity(activity);
        }
    }

    @Override // com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper, X.AbstractC484000Irj, X.InterfaceC489530J1o
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        C0J2A c0j2a = this.iGameAbility;
        if (c0j2a != null) {
            c0j2a.onNewIntent(intent);
        }
    }

    @Override // com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper, X.AbstractC484000Irj, X.InterfaceC489530J1o
    public Boolean onTouchEvent(MotionEvent motionEvent) {
        C0J2A c0j2a = this.iGameAbility;
        if (c0j2a != null) {
            return c0j2a.onTouchEvent(motionEvent);
        }
        return null;
    }

    @Override // com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper, X.AbstractC484000Irj, X.InterfaceC489530J1o
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        C0J2A c0j2a = this.iGameAbility;
        if (c0j2a != null) {
            c0j2a.onWindowFocusChanged(z);
        }
    }

    @Override // com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper, X.AbstractC484000Irj, X.InterfaceC489530J1o
    public Boolean setRequestedOrientation(int i) {
        boolean requestedOrientation;
        C0J2A c0j2a = this.iGameAbility;
        if (c0j2a != null) {
            requestedOrientation = c0j2a.setRequestedOrientation(i);
        } else {
            requestedOrientation = false;
        }
        return Boolean.valueOf(requestedOrientation);
    }

    @Override // com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper, X.InterfaceC473960IbX
    public Bitmap getSnapshot(boolean z) {
        C0J2A c0j2a;
        if (((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).isFloatState() || (c0j2a = this.iGameAbility) == null) {
            return null;
        }
        return c0j2a.getSnapshot(z);
    }

    private final C0J2A createNativeAbility(MiniAppFileDao miniAppFileDao) {
        C0J5K rootLayout = ((MiniGameViewService) this.mBdpAppContext.getService(MiniGameViewService.class)).getMiniGameView().getRootLayout();
        C484670Iso c484670Iso = this.mBdpAppContext;
        C472300IXh c472300IXh = this.gameEngineInfo;
        Intrinsics.checkNotNull(c472300IXh);
        return new UnityNativeGameAbility(c484670Iso, miniAppFileDao, c472300IXh, rootLayout, new ALambdaS895S0100000_11(this, 34), new ALambdaS895S0100000_11(this, 35));
    }

    private final C0J2A createWebGlAbility(MiniAppFileDao miniAppFileDao) {
        C0J5K rootLayout = ((MiniGameViewService) this.mBdpAppContext.getService(MiniGameViewService.class)).getMiniGameView().getRootLayout();
        C484670Iso c484670Iso = this.mBdpAppContext;
        C472300IXh c472300IXh = this.gameEngineInfo;
        Intrinsics.checkNotNull(c472300IXh);
        return new UnityWebGlGameAbility(c484670Iso, miniAppFileDao, c472300IXh, rootLayout, new ALambdaS895S0100000_11(this, 36), new ALambdaS895S0100000_11(this, 37), new ALambdaS895S0100000_11(this, 38), new ALambdaS948S0100000_11(this, ReportExperiment.MASK_REPORT));
    }

    public final C0J2A createCloudPlusAbility(MiniAppFileDao miniAppFileDao) {
        this.localGamePlusAbility = createLocalGameAbility(miniAppFileDao);
        C0J2A c0j2aCreateCloudAbility = createCloudAbility(miniAppFileDao, 2, new ALambdaS842S0100000_11(this, 301));
        C484670Iso c484670Iso = this.mBdpAppContext;
        C472300IXh c472300IXh = this.gameEngineInfo;
        Intrinsics.checkNotNull(c472300IXh);
        C0J2A c0j2a = this.localGamePlusAbility;
        Intrinsics.checkNotNull(c0j2a);
        return new C0J29(c484670Iso, miniAppFileDao, c472300IXh, c0j2aCreateCloudAbility, c0j2a);
    }

    public final void receiveFirstFrameEvent(int i) {
        if (this.hasReceiveFirstFrame) {
            firstFramePaintKeyEvent();
            return;
        }
        this.hasReceiveFirstFrame = true;
        ((MiniGameViewService) getAppContext().getService(MiniGameViewService.class)).getMiniGameView().LIZ(i + 1);
        firstFramePaint();
    }

    @Override // com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper
    public void updateEngineStatus(boolean z) {
        C0J2A c0j2a = this.iGameAbility;
        if (c0j2a instanceof UnityWebGlGameAbility) {
            Intrinsics.checkNotNull(c0j2a, "null cannot be cast to non-null type com.bytedance.minigame.webglgame.UnityWebGlGameAbility");
            UnityWebGlGameAbility unityWebGlGameAbility = (UnityWebGlGameAbility) c0j2a;
            if (z) {
                UnityJsEngine webGlEngine = unityWebGlGameAbility.getWebGlEngine();
                if (webGlEngine != null) {
                    webGlEngine.onResume();
                    return;
                }
                return;
            }
            UnityJsEngine webGlEngine2 = unityWebGlGameAbility.getWebGlEngine();
            if (webGlEngine2 == null) {
                return;
            }
            webGlEngine2.onPause();
        }
    }

    public final C0J2A createLocalGameAbility(MiniAppFileDao miniAppFileDao) {
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createLocalGameAbility -->");
        C472300IXh c472300IXh = this.gameEngineInfo;
        Intrinsics.checkNotNull(c472300IXh);
        sb.append(c472300IXh.LIZIZ);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        C472300IXh c472300IXh2 = this.gameEngineInfo;
        Intrinsics.checkNotNull(c472300IXh2);
        if (c472300IXh2.LIZIZ != GameEngine.UnityWebGL) {
            C472300IXh c472300IXh3 = this.gameEngineInfo;
            Intrinsics.checkNotNull(c472300IXh3);
            if (c472300IXh3.LIZIZ != GameEngine.GodotWebGL) {
                return createNativeAbility(miniAppFileDao);
            }
        }
        return createWebGlAbility(miniAppFileDao);
    }

    @Override // com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper, X.AbstractC484000Irj, X.InterfaceC489530J1o
    public Boolean onKeyUp(int i, KeyEvent keyEvent) {
        C0J2A c0j2a = this.iGameAbility;
        if (c0j2a != null) {
            return c0j2a.onKeyUp(i, keyEvent);
        }
        return null;
    }

    @Override // com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper
    public void realFinishApp(int i, int i2) {
        super.realFinishApp(i, i2);
        C0J2A c0j2a = this.iGameAbility;
        if (c0j2a != null) {
            c0j2a.realFinishApp(i, i2);
        }
    }

    @Override // com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper, X.AbstractC484000Irj, X.InterfaceC489530J1o
    public boolean interceptIntentData(Intent intent, BdpAppContext bdpAppContext) {
        return ((IUnityMixService) getAppContext().getService(IUnityMixService.class)).startActivity(intent);
    }

    @Override // com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper, X.AbstractC484000Irj, X.InterfaceC489530J1o
    public void onCreate(SchemaInfo schemaEntity, LaunchData launchData) {
        Intrinsics.checkNotNullParameter(schemaEntity, "schemaEntity");
        Intrinsics.checkNotNullParameter(launchData, "launchData");
        super.onCreate(schemaEntity, launchData);
        if (this.isLaunched) {
            return;
        }
        this.isLaunched = true;
        this.mMiniGameLaunchViewService.updateGameLoadProgress(5);
        LaunchTask launchTask = LaunchTask.INSTANCE;
        launchTask.onCreateTimeline(this.mBdpAppContext);
        launchTask.initServiceMap(this.mBdpAppContext);
        launchTask.launchRegisterService(this.mBdpAppContext);
        BdpLogger.i(this.TAG, "unity activity proxy onCreate");
        registerScService();
        addRemoteDebugTipsView();
        Chain<N> map = ((UnityGameLaunchService) getAppContext().getService(UnityGameLaunchService.class)).startLaunch(this.mBdpAppContext, launchData).map(new ALambdaS948S0100000_11(this, 241));
        map.postOnMain();
        map.map(new ALambdaS331S0300000_11(this, launchData, schemaEntity, 98));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper, X.AbstractC484000Irj, X.InterfaceC489530J1o
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            if (consumeBackPress()) {
                return true;
            }
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult();
                C0J2A c0j2a = this.iGameAbility;
                if (c0j2a != null && c0j2a.onKeyDownInner(i, keyEvent)) {
                    return true;
                }
                return super.onKeyDown(i, keyEvent);
            }
            return ((Boolean) callScope.getCallResult().value).booleanValue();
        }
        C0J2A c0j2a2 = this.iGameAbility;
        if (c0j2a2 != null) {
            return c0j2a2.onKeyDownInner(i, keyEvent);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper, X.InterfaceC489530J1o
    public boolean onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        C0J2A c0j2a = this.iGameAbility;
        if (c0j2a != null) {
            return c0j2a.onActivityResult(i, i2, intent);
        }
        return false;
    }

    @Override // com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper, X.AbstractC484000Irj, X.InterfaceC489530J1o
    public void onRequestPermissionsResult(int i, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(i, permissions, grantResults);
        C0J2A c0j2a = this.iGameAbility;
        if (c0j2a != null) {
            c0j2a.onRequestPermissionsResult(i, permissions, grantResults);
        }
    }

    public final C0J2A createCloudAbility(MiniAppFileDao miniAppFileDao, int i, Function0<Unit> function0) {
        C484670Iso c484670Iso = this.mBdpAppContext;
        C472300IXh c472300IXh = this.gameEngineInfo;
        Intrinsics.checkNotNull(c472300IXh);
        return new UnityCloudGameAbility(c484670Iso, miniAppFileDao, c472300IXh, i, ((MiniGameViewService) this.mBdpAppContext.getService(MiniGameViewService.class)).getMiniGameView().getRootLayout(), new ALambdaS842S0100000_11(this, 299), new ALambdaS895S0100000_11(this, 33), function0);
    }
}
