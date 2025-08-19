package com.ss.android.videoshop.fullscreen;

import X.C21600619Yr;
import X.C21600719Ys;
import X.C2276341Dwb;
import X.C2330251G3g;
import X.C2349651GrY;
import X.C2361981HRh;
import X.C2361991HRi;
import X.C2405321Iz9;
import X.InterfaceC2362001HRj;
import X.InterfaceC2362071HRq;
import X.InterfaceC2362081HRr;
import android.app.Activity;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Message;
import android.provider.Settings;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.android.videoshop.fullscreen.FullScreenOperator;
import com.ss.android.videoshop.log.tracer.LogTracer;
import com.ss.android.videoshop.log.tracer.PathID;
import com.ss.android.videoshop.mediaview.LayerHostMediaLayout;
import com.ss.android.videoshop.settings.PlaySettings;
import com.ss.android.videoshop.utils.GlobalHandler;
import com.ss.ttm.player.MediaPlayer;

/* loaded from: classes48.dex */
public class FullScreenOperator implements WeakHandler.IHandler, InterfaceC2362001HRj {
    public static boolean sFullScreenOrientation = true;
    public int actOrientation;
    public boolean autoChangeOrientation;
    public boolean autoUpdateUiFlags;
    public boolean banMultiRotate;
    public boolean byBack;
    public boolean byGravity;
    public boolean changeLayoutInDisplayCutoutMode;
    public int configurationOrientation;
    public Context context;
    public int currentOrientation;
    public boolean fixedOrientation;
    public InterfaceC2362071HRq fullScreenListener;
    public int fullScreenMsgInterval;
    public int halfScreenLayoutInDisplayCutoutMode;
    public int halfScreenUiFlags;
    public WeakHandler handler;
    public boolean hasFullFlag;
    public PlaySettings playSettings;
    public boolean portrait;
    public boolean rotateToFullScreenEnable;
    public InterfaceC2362081HRr screenOrientationChangeListener;
    public C2361981HRh screenOrientationHelper;
    public int targetOrientation;
    public boolean trackOrientationForce;
    public boolean transferByMsg;
    public VideoContext videoContext;
    public int videoScreenState;
    public final int MSG_VIDEO_SENSOR_ROTATE_FIXED = 1;
    public final int MSG_VIDEO_ENTERING_FULLSCREEN = 2;
    public final int MSG_VIDEO_EXITING_FULLSCREEN = 3;

    public C2361981HRh getScreenOrientationHelper() {
        return this.screenOrientationHelper;
    }

    public boolean isPortrait() {
        return this.portrait;
    }

    public boolean isRotateToFullScreenEnable() {
        return this.rotateToFullScreenEnable;
    }

    public boolean isEnteringFullScreen() {
        if (this.videoScreenState == 1) {
            return true;
        }
        return false;
    }

    public boolean isHalfScreen() {
        if (this.videoScreenState == 0) {
            return true;
        }
        return false;
    }

    private void exitingFullScreen() {
        InterfaceC2362071HRq interfaceC2362071HRq = this.fullScreenListener;
        if (interfaceC2362071HRq != null) {
            interfaceC2362071HRq.onFullScreen(false, this.targetOrientation, this.byGravity, this.byBack);
        }
    }

    public void enterFullScreen() {
        if (this.videoScreenState != 0) {
            return;
        }
        this.videoContext.doTransferSurfaceTaskAfterCheck(new Runnable() { // from class: X.1HRn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.enterFullScreen(false);
            }
        });
    }

    public void exitFullScreen() {
        exitFullScreen(false, false);
    }

    public boolean isExitingFullScreen() {
        if (this.videoScreenState == 3) {
            return true;
        }
        return false;
    }

    public boolean isFullScreen() {
        if (this.videoScreenState == 2) {
            return true;
        }
        return false;
    }

    public boolean isFullScreening() {
        int i = this.videoScreenState;
        if (i == 1 || i == 3) {
            return true;
        }
        return false;
    }

    public boolean isPortraitAnimationEnable() {
        PlaySettings playSettings = this.playSettings;
        if (playSettings != null && playSettings.isPortraitAnimationEnable()) {
            return true;
        }
        return false;
    }

    public void startTrackOrientationNow() {
        this.screenOrientationHelper.LIZ();
        this.trackOrientationForce = true;
    }

    public int changeOrientationIfNeed() {
        if (!this.autoChangeOrientation) {
            return -1;
        }
        if (isFullScreen()) {
            return changeOrientationIfNeed(true);
        }
        if (!isHalfScreen()) {
            return -1;
        }
        return changeOrientationIfNeed(false);
    }

    public int getCurrentOrientation() {
        if (this.currentOrientation < 0 || this.configurationOrientation == 2 || this.transferByMsg) {
            this.currentOrientation = C21600719Ys.LIZJ(this.context);
        }
        return this.currentOrientation;
    }

    public void startTrackOrientation() {
        if (this.rotateToFullScreenEnable && this.fixedOrientation) {
            this.screenOrientationHelper.LIZIZ.remove(this);
            this.screenOrientationHelper.LIZIZ.add(this);
            this.screenOrientationHelper.LIZ();
        }
    }

    public void stopTrackOrientation() {
        C2361991HRi c2361991HRi;
        if (!this.trackOrientationForce) {
            C2361981HRh c2361981HRh = this.screenOrientationHelper;
            if (c2361981HRh.LJ && (c2361991HRi = c2361981HRh.LIZJ) != null) {
                c2361991HRi.disable();
                c2361981HRh.LJ = false;
            }
        }
        this.screenOrientationHelper.LIZIZ.remove(this);
    }

    public void stopTrackOrientationNow() {
        C2361991HRi c2361991HRi;
        C2361981HRh c2361981HRh = this.screenOrientationHelper;
        if (c2361981HRh.LJ && (c2361991HRi = c2361981HRh.LIZJ) != null) {
            c2361991HRi.disable();
            c2361981HRh.LJ = false;
        }
        this.trackOrientationForce = false;
    }

    private boolean isFixedOrientation() throws PackageManager.NameNotFoundException {
        Activity activityLIZ = C21600619Yr.LIZ(this.context);
        if (activityLIZ != null) {
            try {
                ActivityInfo activityInfo = activityLIZ.getPackageManager().getActivityInfo(activityLIZ.getComponentName(), 0);
                if (activityInfo != null) {
                    int i = activityInfo.screenOrientation;
                    this.actOrientation = i;
                    if (C21600719Ys.LJFF(i)) {
                        return true;
                    }
                    if (C21600719Ys.LJI(i) || i == 14) {
                        return true;
                    }
                    return false;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.videoshop.ful5.FullScreenOperator", "isFixedOrientation", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return true;
    }

    private boolean shouldSetLayoutInDisplayCutoutMode() {
        String str = Build.MODEL;
        if (!str.equals("IN2010") && !str.equals("IN2020") && !str.equals("KB2000") && !str.equals("SM-G9910") && !str.equals("SM-G9980") && !str.equals("SM-G9960")) {
            return false;
        }
        return true;
    }

    public void resetLayoutInDisplayCutoutMode() {
        Activity activityLIZ = C21600619Yr.LIZ(this.context);
        if (Build.VERSION.SDK_INT >= 28 && activityLIZ != null && activityLIZ.getWindow() != null && shouldSetLayoutInDisplayCutoutMode()) {
            Window window = activityLIZ.getWindow();
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.layoutInDisplayCutoutMode = this.halfScreenLayoutInDisplayCutoutMode;
            window.setAttributes(attributes);
        }
    }

    public void enterFullScreenHideNavigation() {
        C2349651GrY fullscreenConfig;
        Window window;
        int i = 0;
        LogTracer.INS.addTrace(this.videoContext.getPlayEntity(), C2330251G3g.LIZIZ("EnterFullScreenHideNavigation", PathID.ENTER_FULLSCREEN, 0));
        PlaySettings playSettings = this.playSettings;
        if (playSettings != null) {
            fullscreenConfig = playSettings.getFullscreenConfig();
        } else {
            fullscreenConfig = null;
        }
        Activity activityLIZ = C21600619Yr.LIZ(this.context);
        if (activityLIZ != null && (window = activityLIZ.getWindow()) != null) {
            if (fullscreenConfig == null || fullscreenConfig.LIZ) {
                i = MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE;
            }
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null) {
                if (C2276341Dwb.LIZ(window)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
                }
                int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
                int i2 = 5124;
                if (i != 0) {
                    i2 = 5124 | i;
                }
                if (iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility != i2) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, i2);
                }
            }
        }
    }

    public void exitFullScreenMode() {
        Window window;
        Activity activityLIZ = C21600619Yr.LIZ(this.context);
        if (activityLIZ == null || (window = activityLIZ.getWindow()) == null) {
            return;
        }
        LogTracer.INS.addTrace(this.videoContext.getPlayEntity(), C2330251G3g.LIZIZ("FOExitFullScreenMode", PathID.EXIT_FULLSCREEN, 0));
        if (!this.hasFullFlag && C2276341Dwb.LIZ(window)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
        }
        if (this.autoUpdateUiFlags) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), this.halfScreenUiFlags);
        }
    }

    private void doTextureViewEnterFullscreen(boolean z) {
        enteringFullScreen(z);
    }

    private void doTextureViewExitFullscreen(Runnable runnable) {
        runnable.run();
    }

    public void setCanAutoUpdateUiFlags(boolean z) {
        this.autoUpdateUiFlags = z;
    }

    public void setCanChangeOrientation(boolean z) {
        this.autoChangeOrientation = z;
    }

    public void setFullScreenListener(InterfaceC2362071HRq interfaceC2362071HRq) {
        this.fullScreenListener = interfaceC2362071HRq;
    }

    public void setFullScreenMsgInterval(int i) {
        this.fullScreenMsgInterval = i;
    }

    public void setPlaySettings(PlaySettings playSettings) {
        this.playSettings = playSettings;
    }

    public void setPortrait(boolean z) {
        this.portrait = z;
    }

    public void setScreenOrientationChangeListener(InterfaceC2362081HRr interfaceC2362081HRr) {
        this.screenOrientationChangeListener = interfaceC2362081HRr;
    }

    public void setVideoContext(VideoContext videoContext) {
        this.videoContext = videoContext;
    }

    public void setVideoScreenState(int i) {
        this.videoScreenState = i;
    }

    private void doSurfaceViewExitFullscreen(Runnable runnable) {
        this.handler.post(runnable);
    }

    public void dispatchScreenOrientationChange(int i) {
        dispatchScreenOrientationChangeDelayed(i, 0L);
    }

    public void exitFullScreen(boolean z) {
        exitFullScreen(false, z);
    }

    public void setOrientationMaxOffsetDegree(int i) {
        this.screenOrientationHelper.LIZ = i;
    }

    private int changeOrientationIfNeed(boolean z) {
        int targetOrientation = getTargetOrientation(z);
        if (needRequestOrientation(targetOrientation)) {
            requestOrientation(targetOrientation);
        }
        return targetOrientation;
    }

    public void addOnScreenOrientationChangedListener(InterfaceC2362001HRj interfaceC2362001HRj) {
        C2361981HRh c2361981HRh = this.screenOrientationHelper;
        if (interfaceC2362001HRj != null) {
            c2361981HRh.LIZIZ.add(interfaceC2362001HRj);
        } else {
            c2361981HRh.getClass();
        }
    }

    public void removeOnScreenOrientationChangedListener(InterfaceC2362001HRj interfaceC2362001HRj) {
        C2361981HRh c2361981HRh = this.screenOrientationHelper;
        if (interfaceC2362001HRj != null) {
            c2361981HRh.LIZIZ.remove(interfaceC2362001HRj);
        } else {
            c2361981HRh.getClass();
        }
    }

    private void doSurfaceViewEnterFullscreen(boolean z) {
        this.handler.sendMessageDelayed(Message.obtain(this.handler, 2, Boolean.valueOf(z)), this.fullScreenMsgInterval);
        this.transferByMsg = false;
    }

    private boolean needRequestOrientation(int i) {
        int currentOrientation;
        if (sFullScreenOrientation) {
            currentOrientation = C21600719Ys.LIZJ(this.context);
        } else {
            currentOrientation = getCurrentOrientation();
        }
        if (i != -1 && i != currentOrientation) {
            return true;
        }
        return false;
    }

    public void setScreenOrientation(int i) {
        boolean z;
        this.actOrientation = i;
        if (!C21600719Ys.LJFF(i) && !C21600719Ys.LJI(i) && i != 14) {
            z = false;
        } else {
            z = true;
        }
        this.fixedOrientation = z;
    }

    private void enteringFullScreen(boolean z) {
        LogTracer.INS.addTrace(this.videoContext.getPlayEntity(), C2330251G3g.LIZIZ("FOEnteringFullScreen", PathID.ENTER_FULLSCREEN, 0));
        if (this.changeLayoutInDisplayCutoutMode) {
            GlobalHandler.getMainHandler().post(new Runnable() { // from class: X.1HRo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.enterFullScreenHideNavigation();
                }
            });
        } else {
            enterFullScreenHideNavigation();
        }
        InterfaceC2362071HRq interfaceC2362071HRq = this.fullScreenListener;
        if (interfaceC2362071HRq != null) {
            interfaceC2362071HRq.onFullScreen(true, this.targetOrientation, z, false);
        }
        this.videoContext.dismissSurfaceCoverFrameIfUseSurfaceView(true);
    }

    public void setRotateEnabled(boolean z) {
        this.rotateToFullScreenEnable = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRotateEnabled enabled:");
        sb.append(z);
        StringBuilderCache.release(sb);
        if (!z) {
            WeakHandler weakHandler = this.handler;
            if (weakHandler != null) {
                QmiHandler.removeMessages2(weakHandler, 1);
            }
            stopTrackOrientation();
            return;
        }
        startTrackOrientation();
    }

    public FullScreenOperator(Context context) {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "FullScreenOperator_<init>_handler");
        this.handler = weakHandler;
        this.videoScreenState = 0;
        this.configurationOrientation = -1;
        this.actOrientation = -1;
        this.targetOrientation = -1;
        this.halfScreenLayoutInDisplayCutoutMode = 0;
        this.fullScreenMsgInterval = CameraPositionSearchWaitTime.DEFAULT;
        this.autoChangeOrientation = true;
        this.autoUpdateUiFlags = true;
        this.trackOrientationForce = false;
        this.changeLayoutInDisplayCutoutMode = false;
        this.currentOrientation = -1;
        this.screenOrientationChangeListener = new InterfaceC2362081HRr() { // from class: X.1HRl
            @Override // X.InterfaceC2362081HRr
            public final void onScreenOrientationChange(VideoContext videoContext, FullScreenOperator fullScreenOperator, int i, int i2, boolean z) {
                if (!fullScreenOperator.isPortrait() && z) {
                    fullScreenOperator.dispatchScreenOrientationChangeDelayed(i, 300L);
                }
            }
        };
        if (C21600619Yr.LIZ(context) != null) {
            this.context = context;
            this.fixedOrientation = isFixedOrientation();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fixedOrientation:");
            sb.append(this.fixedOrientation);
            StringBuilderCache.release(sb);
            this.screenOrientationHelper = new C2361981HRh(context);
            return;
        }
        throw new RuntimeException("FullScreenOperator context must be activity");
    }

    private void requestOrientation(int i) {
        this.banMultiRotate = true;
        this.handler.postDelayed(new Runnable() { // from class: X.1HRp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.banMultiRotate = false;
            }
        }, 300L);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(C21600619Yr.LIZ(this.context), i);
            C2405321Iz9.LIZ(i);
            PathID pathID = PathID.ENTER_FULLSCREEN;
            if (isExitingFullScreen()) {
                pathID = PathID.EXIT_FULLSCREEN;
            }
            C2330251G3g c2330251G3gLIZIZ = C2330251G3g.LIZIZ("FORequestOrientation", pathID, 6);
            if (c2330251G3gLIZIZ != null) {
                c2330251G3gLIZIZ.LIZ("orientation", "" + i);
                LogTracer.INS.addTrace(this.videoContext.getPlayEntity(), c2330251G3gLIZIZ);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.videoshop.ful5.FullScreenOperator", "reori2", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC2362001HRj
    public void onScreenOrientationChanged(int i) {
        InterfaceC2362081HRr interfaceC2362081HRr;
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onScreenOrientationChanged orientation:");
        sb.append(C2405321Iz9.LIZ(i));
        StringBuilderCache.release(sb);
        if (isRotateToFullScreenEnable() && !this.banMultiRotate && (interfaceC2362081HRr = this.screenOrientationChangeListener) != null) {
            VideoContext videoContext = this.videoContext;
            int currentOrientation = getCurrentOrientation();
            C2361981HRh c2361981HRh = this.screenOrientationHelper;
            if (c2361981HRh != null) {
                c2361981HRh.getClass();
                try {
                    if (Settings.System.getInt(c2361981HRh.LIZLLL.getContentResolver(), "accelerometer_rotation", 0) == 1) {
                        z = true;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.videoshop.ful5.scr34", "isSystemAutoRotateEnabled", "java/lang/Exception", ProfileManager.VERSION);
                }
                z = false;
            } else {
                z = true;
            }
            interfaceC2362081HRr.onScreenOrientationChange(videoContext, this, i, currentOrientation, z);
        }
    }

    private int getTargetOrientation(boolean z) {
        int i;
        int i2;
        if (z) {
            if (this.videoContext.isEnablePortraitFullScreen()) {
                C2361991HRi c2361991HRi = this.screenOrientationHelper.LIZJ;
                if (c2361991HRi != null && (i2 = c2361991HRi.LIZ) != -1) {
                    if (i2 == 8 || i2 == 0) {
                        return i2;
                    }
                } else {
                    int i3 = this.actOrientation;
                    if (i3 == 8 || i3 == 0) {
                        return i3;
                    }
                }
                return this.actOrientation;
            }
            if (this.portrait) {
                if (C21600719Ys.LJI(this.actOrientation) || !C21600719Ys.LJFF(this.actOrientation)) {
                    return 1;
                }
                return this.actOrientation;
            }
            C2361991HRi c2361991HRi2 = this.screenOrientationHelper.LIZJ;
            if (c2361991HRi2 != null && (i = c2361991HRi2.LIZ) != -1) {
                if (i == 9) {
                    Activity activityLIZ = C21600619Yr.LIZ(this.context);
                    if (activityLIZ != null) {
                        int iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activityLIZ);
                        if (iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation == 8 || iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation == 0) {
                            return iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation;
                        }
                        return 0;
                    }
                    return 0;
                }
                if (8 == i) {
                    return 8;
                }
                return 0;
            }
            int i4 = this.actOrientation;
            if (i4 == 8 || i4 == 0) {
                return i4;
            }
            return 0;
        }
        if (this.videoContext.isEnablePortraitFullScreen()) {
            return this.actOrientation;
        }
        if (C21600719Ys.LJI(this.actOrientation) || !C21600719Ys.LJFF(this.actOrientation)) {
            return 1;
        }
        return this.actOrientation;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
        int i = message.what;
        if (i != 1) {
            if (i == 2 && this.videoScreenState == 1) {
                enteringFullScreen(((Boolean) message.obj).booleanValue());
                this.videoScreenState = 2;
                this.transferByMsg = true;
                return;
            }
            return;
        }
        int i2 = message.arg1;
        if (isRotateToFullScreenEnable() && i2 != getCurrentOrientation() && i2 != -1 && i2 != 9) {
            if (i2 == 1 && (!this.videoContext.isEnablePortraitFullScreen() || (this.videoContext.isEnablePortraitFullScreen() && this.byGravity))) {
                if (!isFullScreen()) {
                    return;
                }
                InterfaceC2362071HRq interfaceC2362071HRq = this.fullScreenListener;
                if ((interfaceC2362071HRq != null && interfaceC2362071HRq.onInterceptFullScreen(false, i2, true)) || this.portrait) {
                    return;
                }
                exitFullScreen(true, false);
                return;
            }
            if (isFullScreen()) {
                if (needRequestOrientation(i2)) {
                    requestOrientation(i2);
                }
                enterFullScreenHideNavigation();
                return;
            } else {
                InterfaceC2362071HRq interfaceC2362071HRq2 = this.fullScreenListener;
                if ((interfaceC2362071HRq2 != null && interfaceC2362071HRq2.onInterceptFullScreen(true, i2, true)) || this.portrait) {
                    return;
                }
                this.videoContext.doTransferSurfaceTaskAfterCheck(new Runnable() { // from class: X.1HRm
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.enterFullScreen(true);
                    }
                });
                return;
            }
        }
        InterfaceC2362071HRq interfaceC2362071HRq3 = this.fullScreenListener;
        if (interfaceC2362071HRq3 == null) {
            return;
        }
        interfaceC2362071HRq3.handleOtherSensorRotateAnyway(this.rotateToFullScreenEnable, i2);
    }

    public void onConfigurationChanged(Configuration configuration) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onConfigurationChanged newConfig.orientation:");
        sb.append(configuration.orientation);
        StringBuilderCache.release(sb);
        PathID pathID = PathID.ENTER_FULLSCREEN;
        if (isExitingFullScreen()) {
            pathID = PathID.EXIT_FULLSCREEN;
        }
        C2330251G3g c2330251G3gLIZIZ = C2330251G3g.LIZIZ("FOOnConfigurationChanged", pathID, 6);
        if (c2330251G3gLIZIZ != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" ");
            sb2.append(configuration.orientation);
            c2330251G3gLIZIZ.LIZ("orientation", StringBuilderCache.release(sb2));
            LogTracer.INS.addTrace(this.videoContext.getPlayEntity(), c2330251G3gLIZIZ);
        }
        int i = this.configurationOrientation;
        int i2 = configuration.orientation;
        if (i != i2) {
            this.configurationOrientation = i2;
            Activity activityLIZ = C21600619Yr.LIZ(this.context);
            if (activityLIZ != null) {
                int iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activityLIZ);
                int i3 = this.configurationOrientation;
                if (i3 == 1) {
                    if (iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation == 1) {
                        this.currentOrientation = iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation;
                    } else {
                        this.currentOrientation = -1;
                    }
                } else if (i3 == 2) {
                    if (iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation != 0 && iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation != 8) {
                        this.currentOrientation = -1;
                    } else {
                        this.currentOrientation = iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation;
                    }
                } else {
                    this.currentOrientation = -1;
                }
            }
            if (this.fixedOrientation && this.videoScreenState == 1) {
                QmiHandler.removeMessages2(this.handler, 2);
                enteringFullScreen(this.byGravity);
                this.videoScreenState = 2;
            }
            this.transferByMsg = false;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onConfigurationChanged currentOrientation:");
            sb3.append(this.currentOrientation);
            StringBuilderCache.release(sb3);
        }
    }

    public void enterFullScreen(boolean z) {
        int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterfullscreen videoScreenState:");
        sb.append(this.videoScreenState);
        StringBuilderCache.release(sb);
        if (this.videoScreenState != 0) {
            return;
        }
        LogTracer.INS.addTrace(this.videoContext.getPlayEntity(), C2330251G3g.LIZIZ("FOEnterFullScreen", PathID.ENTER_FULLSCREEN, 6));
        this.videoScreenState = 1;
        Activity activityLIZ = C21600619Yr.LIZ(this.context);
        if (activityLIZ != null) {
            this.hasFullFlag = C2276341Dwb.LIZ(activityLIZ.getWindow());
            if (Build.VERSION.SDK_INT >= 28 && activityLIZ.getWindow() != null && shouldSetLayoutInDisplayCutoutMode()) {
                Window window2 = activityLIZ.getWindow();
                WindowManager.LayoutParams attributes = window2.getAttributes();
                this.halfScreenLayoutInDisplayCutoutMode = attributes.layoutInDisplayCutoutMode;
                attributes.layoutInDisplayCutoutMode = 1;
                window2.setAttributes(attributes);
                this.changeLayoutInDisplayCutoutMode = true;
            } else {
                this.changeLayoutInDisplayCutoutMode = false;
            }
        } else {
            this.hasFullFlag = false;
        }
        Activity activityLIZ2 = C21600619Yr.LIZ(this.context);
        if (activityLIZ2 != null && (window = activityLIZ2.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
        } else {
            iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = -1;
        }
        this.halfScreenUiFlags = iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility;
        this.byGravity = z;
        this.byBack = false;
        int targetOrientation = getTargetOrientation(true);
        this.targetOrientation = targetOrientation;
        InterfaceC2362071HRq interfaceC2362071HRq = this.fullScreenListener;
        if (interfaceC2362071HRq != null) {
            interfaceC2362071HRq.onPreFullScreen(true, targetOrientation, z, false);
        }
        if (needRequestOrientation(this.targetOrientation)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("enterfullscreen needRequestOrientation targetOrientation:");
            sb2.append(C2405321Iz9.LIZ(this.targetOrientation));
            sb2.append(" halfScreenUiFlags:");
            sb2.append(this.halfScreenUiFlags);
            StringBuilderCache.release(sb2);
            requestOrientation(this.targetOrientation);
            this.handler.sendMessageDelayed(Message.obtain(this.handler, 2, Boolean.valueOf(z)), this.fullScreenMsgInterval);
            this.transferByMsg = false;
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("enterfullscreen do not needRequestOrientation targetOrientation:");
        sb3.append(C2405321Iz9.LIZ(this.targetOrientation));
        sb3.append(" halfScreenUiFlags:");
        sb3.append(this.halfScreenUiFlags);
        StringBuilderCache.release(sb3);
        LayerHostMediaLayout layerHostMediaLayout = this.videoContext.getLayerHostMediaLayout();
        if (layerHostMediaLayout != null && layerHostMediaLayout.isUseSurfaceView() && layerHostMediaLayout.isPlaying()) {
            doSurfaceViewEnterFullscreen(z);
            return;
        }
        doTextureViewEnterFullscreen(z);
        if (isPortraitAnimationEnable()) {
            return;
        }
        this.videoScreenState = 2;
    }

    public void dispatchScreenOrientationChangeDelayed(int i, long j) {
        QmiHandler.removeMessages2(this.handler, 1);
        WeakHandler weakHandler = this.handler;
        weakHandler.sendMessageDelayed(Message.obtain(weakHandler, 1, i, 0), j);
    }

    private void exitFullScreen(final boolean z, final boolean z2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("exitfullscreen videoScreenState:");
        sb.append(this.videoScreenState);
        StringBuilderCache.release(sb);
        if (this.videoScreenState != 2) {
            return;
        }
        final C2330251G3g c2330251G3gLIZIZ = C2330251G3g.LIZIZ("FOExitFullScreen", PathID.EXIT_FULLSCREEN, 6);
        LogTracer.INS.addTrace(this.videoContext.getPlayEntity(), c2330251G3gLIZIZ);
        this.videoScreenState = 3;
        int targetOrientation = getTargetOrientation(false);
        this.targetOrientation = targetOrientation;
        this.byGravity = z;
        this.byBack = z2;
        InterfaceC2362071HRq interfaceC2362071HRq = this.fullScreenListener;
        if (interfaceC2362071HRq != null) {
            interfaceC2362071HRq.onPreFullScreen(false, targetOrientation, z, z2);
        }
        requestOrientation(this.targetOrientation);
        Runnable runnable = new Runnable() { // from class: X.1HRk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.d.isPortrait()) {
                    C2330251G3g c2330251G3g = c2330251G3gLIZIZ;
                    if (c2330251G3g != null) {
                        c2330251G3g.LIZ("portrait", "true");
                    }
                    FullScreenOperator fullScreenOperator = this.d;
                    InterfaceC2362071HRq interfaceC2362071HRq2 = fullScreenOperator.fullScreenListener;
                    if (interfaceC2362071HRq2 != null) {
                        interfaceC2362071HRq2.onFullScreen(false, fullScreenOperator.targetOrientation, z, z2);
                    }
                    if (!this.d.isPortraitAnimationEnable()) {
                        this.d.exitFullScreenMode();
                        FullScreenOperator fullScreenOperator2 = this.d;
                        fullScreenOperator2.videoScreenState = 0;
                        fullScreenOperator2.resetLayoutInDisplayCutoutMode();
                        return;
                    }
                    return;
                }
                C2330251G3g c2330251G3g2 = c2330251G3gLIZIZ;
                if (c2330251G3g2 != null) {
                    c2330251G3g2.LIZ("portrait", "false");
                }
                FullScreenOperator fullScreenOperator3 = this.d;
                InterfaceC2362071HRq interfaceC2362071HRq3 = fullScreenOperator3.fullScreenListener;
                if (interfaceC2362071HRq3 != null) {
                    interfaceC2362071HRq3.onFullScreen(false, fullScreenOperator3.targetOrientation, z, z2);
                }
                this.d.exitFullScreenMode();
                FullScreenOperator fullScreenOperator4 = this.d;
                fullScreenOperator4.videoScreenState = 0;
                fullScreenOperator4.resetLayoutInDisplayCutoutMode();
                this.d.videoContext.dismissSurfaceCoverFrameIfUseSurfaceView(true);
            }
        };
        LayerHostMediaLayout layerHostMediaLayout = this.videoContext.getLayerHostMediaLayout();
        if (layerHostMediaLayout != null && layerHostMediaLayout.isUseSurfaceView()) {
            doSurfaceViewExitFullscreen(runnable);
        } else {
            doTextureViewExitFullscreen(runnable);
        }
    }
}
