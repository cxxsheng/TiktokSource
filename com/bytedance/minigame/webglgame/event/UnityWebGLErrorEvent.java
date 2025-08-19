package com.bytedance.minigame.webglgame.event;

import androidx.core.view.MotionEventCompat;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.bdp.unitycontainer.launch.LaunchSchedulerListener;
import com.bytedance.minigame.bdp.unitycontainer.loading.LoadingErrorCode;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class UnityWebGLErrorEvent extends Event {
    public static final Companion Companion = new Companion();
    public final String errMsg;
    public final LaunchSchedulerListener.UCResult result;

    public final String getErrMsg() {
        return this.errMsg;
    }

    public final LaunchSchedulerListener.UCResult getResult() {
        return this.result;
    }

    /* loaded from: classes50.dex */
    public static final class Companion {

        /* loaded from: classes4.dex */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[LaunchSchedulerListener.UCResult.values().length];
                try {
                    iArr[LaunchSchedulerListener.UCResult.MD5Failed.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                    CatcherTrace.reportThrowable(e, "c.b.mi.web4.ev.UnityWebGLErrorEvent$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[LaunchSchedulerListener.UCResult.UnzipFileEmpty.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.mi.web4.ev.UnityWebGLErrorEvent$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[LaunchSchedulerListener.UCResult.UnzipCloseException.ordinal()] = 3;
                } catch (NoSuchFieldError e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.mi.web4.ev.UnityWebGLErrorEvent$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[LaunchSchedulerListener.UCResult.UnzipException.ordinal()] = 4;
                } catch (NoSuchFieldError e4) {
                    CatcherTrace.reportThrowable(e4, "c.b.mi.web4.ev.UnityWebGLErrorEvent$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[LaunchSchedulerListener.UCResult.SetupFailed.ordinal()] = 5;
                } catch (NoSuchFieldError e5) {
                    CatcherTrace.reportThrowable(e5, "c.b.mi.web4.ev.UnityWebGLErrorEvent$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[LaunchSchedulerListener.UCResult.OpenGameError.ordinal()] = 6;
                } catch (NoSuchFieldError e6) {
                    CatcherTrace.reportThrowable(e6, "c.b.mi.web4.ev.UnityWebGLErrorEvent$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[LaunchSchedulerListener.UCResult.ExternalStorageNotAvailable.ordinal()] = 7;
                } catch (NoSuchFieldError e7) {
                    CatcherTrace.reportThrowable(e7, "c.b.mi.web4.ev.UnityWebGLErrorEvent$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[LaunchSchedulerListener.UCResult.SoftLinkFailed.ordinal()] = 8;
                } catch (NoSuchFieldError e8) {
                    CatcherTrace.reportThrowable(e8, "c.b.mi.web4.ev.UnityWebGLErrorEvent$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[LaunchSchedulerListener.UCResult.JsonConfigInvalid.ordinal()] = 9;
                } catch (NoSuchFieldError e9) {
                    CatcherTrace.reportThrowable(e9, "c.b.mi.web4.ev.UnityWebGLErrorEvent$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[LaunchSchedulerListener.UCResult.JsonConfigDownloadFailed.ordinal()] = 10;
                } catch (NoSuchFieldError e10) {
                    CatcherTrace.reportThrowable(e10, "c.b.mi.web4.ev.UnityWebGLErrorEvent$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[LaunchSchedulerListener.UCResult.JsonConfigLinkInvalid.ordinal()] = 11;
                } catch (NoSuchFieldError e11) {
                    CatcherTrace.reportThrowable(e11, "c.b.mi.web4.ev.UnityWebGLErrorEvent$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[LaunchSchedulerListener.UCResult.EngineCodeInvalid.ordinal()] = 12;
                } catch (NoSuchFieldError e12) {
                    CatcherTrace.reportThrowable(e12, "c.b.mi.web4.ev.UnityWebGLErrorEvent$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[LaunchSchedulerListener.UCResult.PluginNeedsUpdate.ordinal()] = 13;
                } catch (NoSuchFieldError e13) {
                    CatcherTrace.reportThrowable(e13, "c.b.mi.web4.ev.UnityWebGLErrorEvent$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[LaunchSchedulerListener.UCResult.HardwareNotSupport.ordinal()] = 14;
                } catch (NoSuchFieldError e14) {
                    CatcherTrace.reportThrowable(e14, "c.b.mi.web4.ev.UnityWebGLErrorEvent$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[LaunchSchedulerListener.UCResult.AndroidOSBelow21.ordinal()] = 15;
                } catch (NoSuchFieldError e15) {
                    CatcherTrace.reportThrowable(e15, "c.b.mi.web4.ev.UnityWebGLErrorEvent$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[LaunchSchedulerListener.UCResult.WebGLPackageInvalid.ordinal()] = 16;
                } catch (NoSuchFieldError e16) {
                    CatcherTrace.reportThrowable(e16, "c.b.mi.web4.ev.UnityWebGLErrorEvent$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[LaunchSchedulerListener.UCResult.WebGLRuntimeLibsInvalid.ordinal()] = 17;
                } catch (NoSuchFieldError e17) {
                    CatcherTrace.reportThrowable(e17, "c.b.mi.web4.ev.UnityWebGLErrorEvent$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[LaunchSchedulerListener.UCResult.WebGLRuntimeLibsPrepareFailed.ordinal()] = 18;
                } catch (NoSuchFieldError e18) {
                    CatcherTrace.reportThrowable(e18, "c.b.mi.web4.ev.UnityWebGLErrorEvent$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[LaunchSchedulerListener.UCResult.WebGLPackageUnzipFailed.ordinal()] = 19;
                } catch (NoSuchFieldError e19) {
                    CatcherTrace.reportThrowable(e19, "c.b.mi.web4.ev.UnityWebGLErrorEvent$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[LaunchSchedulerListener.UCResult.WebGLPackageDownloadFailed.ordinal()] = 20;
                } catch (NoSuchFieldError e20) {
                    CatcherTrace.reportThrowable(e20, "c.b.mi.web4.ev.UnityWebGLErrorEvent$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[LaunchSchedulerListener.UCResult.WebGLPackageIndexNotExists.ordinal()] = 21;
                } catch (NoSuchFieldError e21) {
                    CatcherTrace.reportThrowable(e21, "c.b.mi.web4.ev.UnityWebGLErrorEvent$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[LaunchSchedulerListener.UCResult.UnzipFileBroken.ordinal()] = 22;
                } catch (NoSuchFieldError e22) {
                    CatcherTrace.reportThrowable(e22, "c.b.mi.web4.ev.UnityWebGLErrorEvent$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[LaunchSchedulerListener.UCResult.OSArchNotSupport.ordinal()] = 23;
                } catch (NoSuchFieldError e23) {
                    CatcherTrace.reportThrowable(e23, "c.b.mi.web4.ev.UnityWebGLErrorEvent$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public final LoadingErrorCode getErrorMsg(LaunchSchedulerListener.UCResult uCResult) {
            if (uCResult != null) {
                switch (WhenMappings.$EnumSwitchMapping$0[uCResult.ordinal()]) {
                    case 1:
                        return LoadingErrorCode.PKG_MD5_INVALID;
                    case 2:
                        return LoadingErrorCode.PKG_UNZIP_EMPTY;
                    case 3:
                        return LoadingErrorCode.PKG_UNZIP_CLOSE_EXCEPTION;
                    case 4:
                        return LoadingErrorCode.PKG_UNZIP_EXCEPTION;
                    case 5:
                        return LoadingErrorCode.GAME_SETUP_ERROR;
                    case 6:
                        return LoadingErrorCode.GAME_SETUP_ERROR;
                    case 7:
                        return LoadingErrorCode.EXTERNAL_STORAGE_NA;
                    case 8:
                        return LoadingErrorCode.PKG_LINK_ERROR;
                    case 9:
                        return LoadingErrorCode.JSON_CONFIG_INVALID;
                    case 10:
                        return LoadingErrorCode.JSON_CONFIG_DOWNLOAD_FAILED;
                    case 11:
                        return LoadingErrorCode.JSON_CONFIG_LINK_INVALID;
                    case 12:
                        return LoadingErrorCode.ENGINE_CODE_INVALID;
                    case 13:
                        return LoadingErrorCode.PLUGIN_NEEDS_UPDATE;
                    case 14:
                        return LoadingErrorCode.HARDWARE_NOT_SUPPORT;
                    case 15:
                        return LoadingErrorCode.ANDROID_OS_BELOW_21;
                    case 16:
                        return LoadingErrorCode.WEBGL_PACKAGE_INVALID;
                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                        return LoadingErrorCode.WEBGL_RUNTIME_LIBS_INVALID;
                    case 18:
                        return LoadingErrorCode.WEBGL_RUNTIME_LIBS_PREPARE_FAILED;
                    case 19:
                        return LoadingErrorCode.WEBGL_PACKAGE_UNZIP_FAILED;
                    case 20:
                        return LoadingErrorCode.WEBGL_PACKAGE_DOWNLOAD_FAILED;
                    case 21:
                        return LoadingErrorCode.WEBGL_PACKAGE_INDEX_NOT_EXISTS;
                    case MotionEventCompat.AXIS_GAS /* 22 */:
                        return LoadingErrorCode.PKG_UNZIP_FILE_BROKEN;
                    case MotionEventCompat.AXIS_BRAKE /* 23 */:
                        return LoadingErrorCode.ANDROID_32BIT_NOT_SUPPORT;
                }
            }
            return LoadingErrorCode.PKG_PREPARE_ERROR;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnityWebGLErrorEvent(String errMsg, LaunchSchedulerListener.UCResult result) {
        super(Companion.getErrorMsg(result).toString());
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        Intrinsics.checkNotNullParameter(result, "result");
        this.errMsg = errMsg;
        this.result = result;
    }
}
