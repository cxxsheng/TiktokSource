package com.ss.android.ugc.aweme.services.camera;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MomentCameraSetting {
    public int previewHeight;
    public int previewWidth;
    public int renderHeight;
    public int renderWidth;
    public MomentCameraFacing cameraFacing = MomentCameraFacing.BACK;
    public SingleMomentCaptureSetting frontSetting = new SingleMomentCaptureSetting();
    public SingleMomentCaptureSetting backSetting = new SingleMomentCaptureSetting();
    public SingleMomentCaptureSetting backWideSetting = new SingleMomentCaptureSetting();
    public int flashMode = -1;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MomentCameraFacing.values().length];
            try {
                iArr[MomentCameraFacing.FRONT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.cam1.MomentCameraSetting$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[MomentCameraFacing.BACK_WIDE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ser.cam1.MomentCameraSetting$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final SingleMomentCaptureSetting getBackSetting() {
        return this.backSetting;
    }

    public final SingleMomentCaptureSetting getBackWideSetting() {
        return this.backWideSetting;
    }

    public final MomentCameraFacing getCameraFacing() {
        return this.cameraFacing;
    }

    public final int getFlashMode() {
        return this.flashMode;
    }

    public final SingleMomentCaptureSetting getFrontSetting() {
        return this.frontSetting;
    }

    public final int getPreviewHeight() {
        return this.previewHeight;
    }

    public final int getPreviewWidth() {
        return this.previewWidth;
    }

    public final int getRenderHeight() {
        return this.renderHeight;
    }

    public final int getRenderWidth() {
        return this.renderWidth;
    }

    public final boolean isBack() {
        if (this.cameraFacing != MomentCameraFacing.FRONT) {
            return true;
        }
        return false;
    }

    public final SingleMomentCaptureSetting currentSetting() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.cameraFacing.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return this.backSetting;
            }
            return this.backWideSetting;
        }
        return this.frontSetting;
    }

    public final void setFlashMode(int i) {
        this.flashMode = i;
    }

    public final void setPreviewHeight(int i) {
        this.previewHeight = i;
    }

    public final void setPreviewWidth(int i) {
        this.previewWidth = i;
    }

    public final void setRenderHeight(int i) {
        this.renderHeight = i;
    }

    public final void setRenderWidth(int i) {
        this.renderWidth = i;
    }

    public final void setBackSetting(SingleMomentCaptureSetting singleMomentCaptureSetting) {
        Intrinsics.checkNotNullParameter(singleMomentCaptureSetting, "<set-?>");
        this.backSetting = singleMomentCaptureSetting;
    }

    public final void setBackWideSetting(SingleMomentCaptureSetting singleMomentCaptureSetting) {
        Intrinsics.checkNotNullParameter(singleMomentCaptureSetting, "<set-?>");
        this.backWideSetting = singleMomentCaptureSetting;
    }

    public final void setCameraFacing(MomentCameraFacing momentCameraFacing) {
        Intrinsics.checkNotNullParameter(momentCameraFacing, "<set-?>");
        this.cameraFacing = momentCameraFacing;
    }

    public final void setFrontSetting(SingleMomentCaptureSetting singleMomentCaptureSetting) {
        Intrinsics.checkNotNullParameter(singleMomentCaptureSetting, "<set-?>");
        this.frontSetting = singleMomentCaptureSetting;
    }
}
