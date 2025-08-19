package com.minigame.merge.miniapp.game.cloudgame;

import X.C0J2A;
import X.C0J3R;
import X.C0J3U;
import X.C0J5K;
import X.C0JFA;
import X.C0JFL;
import X.C0JGA;
import X.C473260IaP;
import X.C482310Ip0;
import X.C482950Iq2;
import X.C489900J2z;
import X.InterfaceC484190Is2;
import Y.ACListenerS40S0100000_2;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.Choreographer;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.cloudgame.CloudMiniGameUIService;
import com.minigame.merge.launch.ui.MiniGameLaunchViewService;
import com.minigame.merge.miniapp.cloudminigame.base.IBatManManger;
import com.minigame.merge.miniapp.cloudminigame.view.CloudMiniGameTipDialog;
import com.minigame.merge.miniapp.debug.PerformanceService;
import com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper;
import com.minigame.merge.miniapp.game.directplay.MiniGameViewService;
import com.minigame.merge.miniapp.monitor.GameInfoTask;
import com.minigame.merge.miniapp.pkg.PkgSources;
import com.tt.miniapp.container.LaunchData;
import java.io.File;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes4.dex */
public final class MiniGameCloudAbilityV2 implements C0J2A {
    public final BdpAppContext LIZ;
    public final C0J3U LIZIZ;
    public MiniAppFileDao LIZJ;
    public C0J5K LIZLLL;
    public final boolean LJ;

    @Override // X.C0J2A
    public final Boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return null;
    }

    @Override // X.C0J2A
    public final ApplicationInfo getApplicationInfo() {
        return null;
    }

    @Override // X.C0J2A
    public final File getCacheDir() {
        return null;
    }

    @Override // X.C0J2A
    public final int getEngineCode() {
        return 0;
    }

    @Override // X.C0J2A
    public final File getExternalCacheDir() {
        return null;
    }

    @Override // X.C0J2A
    public final File getExternalFilesDir(String str) {
        return null;
    }

    @Override // X.C0J2A
    public final File getFilesDir() {
        return null;
    }

    @Override // X.C0J2A
    public final String getPackageCodePath() {
        return null;
    }

    @Override // X.C0J2A
    public final String getRenderType() {
        return "cloud";
    }

    @Override // X.C0J2A
    public final Bitmap getSnapshot(boolean z) {
        return null;
    }

    @Override // X.C0J2A
    public final Resources.Theme getTheme(Resources.Theme theme) {
        return null;
    }

    @Override // X.C0J2A
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        return false;
    }

    @Override // X.C0J2A
    public final Boolean onGenericMotionEvent(MotionEvent motionEvent) {
        return null;
    }

    @Override // X.C0J2A
    public final boolean onKeyDownInner(int i, KeyEvent keyEvent) {
        return false;
    }

    @Override // X.C0J2A
    public final Boolean onKeyUp(int i, KeyEvent keyEvent) {
        return null;
    }

    @Override // X.C0J2A
    public final void onLowMemory() {
    }

    @Override // X.C0J2A
    public final void onNewIntent(Intent intent) {
    }

    @Override // X.C0J2A
    public final Boolean onTouchEvent(MotionEvent motionEvent) {
        return null;
    }

    @Override // X.C0J2A
    public final void onTrimMemory(int i) {
    }

    @Override // X.C0J2A
    public final void realFinishApp(int i, int i2) {
    }

    @Override // X.C0J2A
    public final boolean setRequestedOrientation(int i) {
        return false;
    }

    @Override // X.C0J2A
    public final boolean startActivity(Intent intent, BdpAppContext bdpAppContext) {
        return false;
    }

    @Override // X.C0J2A
    public final void onStart() {
        BdpLogger.i("MiniGameCloudAbilityV2", "onStart");
    }

    @Override // X.C0J2A
    public final void onStop() {
        BdpLogger.i("MiniGameCloudAbilityV2", "cloud onStop...");
    }

    @Override // X.C0J2A
    public final void doPause() {
        BdpLogger.i("MiniGameCloudAbilityV2", "cloud doEnginePause...");
        C489900J2z.LIZ().doPause();
    }

    @Override // X.C0J2A
    public final void doResume() {
        BdpLogger.i("MiniGameCloudAbilityV2", "cloud doEngineResume...");
        C489900J2z.LIZ().doResume();
    }

    @Override // X.C0J2A
    public final void onDestroy() {
        BdpLogger.i("MiniGameCloudAbilityV2", "cloud onDestroy...");
        C489900J2z.LIZ().onDestroy();
    }

    @Override // X.C0J2A
    public final void onPause() {
        BdpLogger.i("MiniGameCloudAbilityV2", "onPause");
        C489900J2z.LIZ().onPause();
    }

    @Override // X.C0J2A
    public final void onResume() {
        BdpLogger.i("MiniGameCloudAbilityV2", "cloud onResume...");
        C489900J2z.LIZ().onResume();
    }

    public final void LIZ() {
        if (this.LIZJ == null) {
            ((PkgSources) this.LIZ.getService(PkgSources.class)).loadMiniGameFileDao().map(new ALambdaS948S0100000_11(this, 367)).start();
        } else {
            BdpLogger.i("MiniGameCloudAbilityV2", "checkXplayPluginAndInitCloudGame start");
            BdpPool.runOnMain(new ALambdaS842S0100000_11(this, 393));
        }
    }

    public final void LIZIZ() {
        BdpLogger.i("MiniGameCloudAbilityV2", "initCloudGame...");
        final IBatManManger iBatManMangerLIZ = C489900J2z.LIZ();
        BdpAppContext bdpAppContext = this.LIZ;
        MiniAppFileDao miniAppFileDao = this.LIZJ;
        C0J5K c0j5k = null;
        if (miniAppFileDao == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fileDao");
            miniAppFileDao = null;
        }
        C0J5K c0j5k2 = this.LIZLLL;
        if (c0j5k2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootLayout");
        } else {
            c0j5k = c0j5k2;
        }
        iBatManMangerLIZ.LJIJJ(bdpAppContext, miniAppFileDao, c0j5k, 1, new C0JFL() { // from class: com.minigame.merge.miniapp.game.cloudgame.MiniGameCloudAbilityV2$initCloudGame$1
            @Override // X.C0JFL
            public final void onPlaySuccess() {
                BdpLogger.i("MiniGameCloudAbilityV2", "initCloudGame, Play succeeded");
                MiniGameCloudAbilityV2 miniGameCloudAbilityV2 = this;
                if (!miniGameCloudAbilityV2.LJ) {
                    ((C0J3R) miniGameCloudAbilityV2.LIZIZ).LIZ.removeLoadingLayout();
                }
            }

            @Override // X.C0JFL
            public final void onFirstFrame() throws JSONException {
                BdpLogger.i("MiniGameCloudAbilityV2", "initCloudGame, First frame received");
                ((MiniGameLaunchViewService) this.LIZ.getService(MiniGameLaunchViewService.class)).updateGameLoadProgress(100);
                MiniGameCloudAbilityV2 miniGameCloudAbilityV2 = this;
                if (miniGameCloudAbilityV2.LJ) {
                    ((C0J3R) miniGameCloudAbilityV2.LIZIZ).LIZ.removeLoadingLayout();
                }
                MiniGameCloudAbilityV2 miniGameCloudAbilityV22 = this;
                PerformanceService performanceService = (PerformanceService) miniGameCloudAbilityV22.LIZ.getService(PerformanceService.class);
                performanceService.setFpsMonitorTask(new C0JGA(miniGameCloudAbilityV22.LIZ, Choreographer.getInstance()));
                if (performanceService.isReportPerformance()) {
                    ((PerformanceService) miniGameCloudAbilityV22.LIZ.getService(PerformanceService.class)).setGameInfoTask(new GameInfoTask(miniGameCloudAbilityV22.LIZ));
                }
                MiniGameCloudAbilityV2 miniGameCloudAbilityV23 = this;
                CloudMiniGameUIService cloudMiniGameUIService = (CloudMiniGameUIService) miniGameCloudAbilityV23.LIZ.getService(CloudMiniGameUIService.class);
                cloudMiniGameUIService.showTitleBarAnimation();
                C0J5K c0j5k3 = miniGameCloudAbilityV23.LIZLLL;
                if (c0j5k3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRootLayout");
                    c0j5k3 = null;
                }
                cloudMiniGameUIService.showNetworkLatencyView(c0j5k3);
                C0J3R c0j3r = (C0J3R) this.LIZIZ;
                MiniGameActivityProxyHelper miniGameActivityProxyHelper = c0j3r.LIZ;
                if (miniGameActivityProxyHelper.hasReceiveFirstFrame) {
                    miniGameActivityProxyHelper.firstFramePaintKeyEvent();
                    return;
                }
                miniGameActivityProxyHelper.hasReceiveFirstFrame = true;
                ((MiniGameViewService) miniGameActivityProxyHelper.getAppContext().getService(MiniGameViewService.class)).getMiniGameView().LIZ(1);
                c0j3r.LIZ.firstFramePaint();
            }

            @Override // X.C0JFL
            public final void LIZ(String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("initCloudGame, Initialization failed: ");
                sb.append(str);
                BdpLogger.e("MiniGameCloudAbilityV2", StringBuilderCache.release(sb));
                BdpPool.runOnMain(new ALambdaS536S0200000_11(iBatManMangerLIZ, this, 81));
            }

            @Override // X.C0JFL
            public final void LIZIZ(String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("initCloudGame, Play failed: ");
                sb.append(str);
                BdpLogger.i("MiniGameCloudAbilityV2", StringBuilderCache.release(sb));
                BdpPool.runOnMain(new ALambdaS536S0200000_11(iBatManMangerLIZ, this, 82));
            }
        });
    }

    @Override // X.C0J2A
    public final String getSharedPreferencesName(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return null;
    }

    @Override // X.C0J2A
    public final void setActivityResultHandler(InterfaceC484190Is2 handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
    }

    @Override // X.C0J2A
    public final void onNewActivity(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        BdpLogger.i("MiniGameCloudAbilityV2", "onNewActivity");
    }

    @Override // X.C0J2A
    public final void onWindowFocusChanged(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onWindowFocusChanged: ");
        sb.append(z);
        BdpLogger.i("MiniGameCloudAbilityV2", StringBuilderCache.release(sb));
    }

    public MiniGameCloudAbilityV2(BdpAppContext mAppContext, C0J3R firstFrameCallback) {
        Intrinsics.checkNotNullParameter(mAppContext, "mAppContext");
        Intrinsics.checkNotNullParameter(firstFrameCallback, "firstFrameCallback");
        this.LIZ = mAppContext;
        this.LIZIZ = firstFrameCallback;
        this.LJ = true;
        int i = C482310Ip0.LIZIZ;
        C473260IaP c473260IaP = new C473260IaP("mp_cloud_minigame", mAppContext, null, null);
        c473260IaP.LIZ.kv("minigame_type", 1);
        c473260IaP.LIZ();
    }

    @Override // X.C0J2A
    public final void onCreate(SchemaInfo schemaInfo, LaunchData launchData) {
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        Intrinsics.checkNotNullParameter(launchData, "launchData");
        String strLIZJ = C482950Iq2.LIZJ(this.LIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("libVersion is: ");
        sb.append(strLIZJ);
        BdpLogger.i("MiniGameCloudAbilityV2", StringBuilderCache.release(sb));
        if (strLIZJ.compareTo("3.76.0.0") < 0) {
            BdpLogger.e("MiniGameCloudAbilityV2", "libVersion is lower than 3.76.0.0, return");
            CloudMiniGameTipDialog cloudMiniGameTipDialogCreateTipDialog = ((CloudMiniGameUIService) this.LIZ.getService(CloudMiniGameUIService.class)).createTipDialog(new C0JFA("暂不支持", "小游戏预热中，请稍后重启抖音再试试吧~", "", "退出游戏"));
            if (cloudMiniGameTipDialogCreateTipDialog != null) {
                BdpLogger.e("MiniGameCloudAbilityV2", "tipDialog is not null");
                cloudMiniGameTipDialogCreateTipDialog.setNegativeBtnClickListener(new ACListenerS40S0100000_2(cloudMiniGameTipDialogCreateTipDialog, 1220));
                cloudMiniGameTipDialogCreateTipDialog.show();
                return;
            }
            return;
        }
        this.LIZLLL = ((MiniGameViewService) this.LIZ.getService(MiniGameViewService.class)).getMiniGameView().getRootLayout();
        Object[] objArr = new Object[1];
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("mRootLayout: ");
        C0J5K c0j5k = this.LIZLLL;
        if (c0j5k == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootLayout");
            c0j5k = null;
        }
        sb2.append(c0j5k);
        objArr[0] = StringBuilderCache.release(sb2);
        BdpLogger.d("MiniGameCloudAbilityV2", objArr);
        BdpLogger.i("MiniGameCloudAbilityV2", "onCreate...");
        BdpPool.runOnMain(new ALambdaS842S0100000_11(this, 394));
    }

    @Override // X.C0J2A
    public final void onRequestPermissionsResult(int i, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
    }
}
