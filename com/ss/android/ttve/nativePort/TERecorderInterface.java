package com.ss.android.ttve.nativePort;

import X.C1759740vmj;
import X.C1765120vvP;
import X.InterfaceC1756390vhK;
import android.graphics.Bitmap;
import android.view.Surface;
import com.ss.android.medialib.qr.TEHMScanUtil;
import com.ss.android.ttvecamera.TECameraFrameSetting;
import com.ss.android.vesdk.EventTrace;
import com.ss.android.vesdk.FluencyTrackingCallback;
import com.ss.android.vesdk.TEMemMonitor;
import com.ss.android.vesdk.TERecorderContext;
import com.ss.android.vesdk.VEAudioEncodeSettings;
import com.ss.android.vesdk.VECameraFrameTime;
import com.ss.android.vesdk.VEGetFrameSettings;
import com.ss.android.vesdk.VEMulticamMode;
import com.ss.android.vesdk.VEPreviewSettings;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import com.ss.android.vesdk.VEWatermarkParam;
import com.ss.android.vesdk.listener.VERetCallback;
import com.ss.android.vesdk.model.VERecordPerformanceData;
import com.ss.android.vesdk.runtime.VERuntime;
import java.util.HashMap;

/* loaded from: classes30.dex */
public class TERecorderInterface extends TENativeServiceBase {
    public long LIZ;
    public final TEEffectInterface LIZIZ;
    public VEGetFrameSettings LIZJ;

    private native void forceVEPermanceRunOnceNow(long j, boolean z);

    private native int nativeAlignTo(long j, int i, int i2, int i3, int i4);

    private native int nativeChangeRenderSize(long j);

    private native int nativeChangeVideoOutputSize(long j, int i, int i2);

    private native int nativeClearAllFrags(long j, boolean z);

    private native void nativeClearDisplayColor(long j, float f, float f2, float f3, float f4);

    private native long nativeCreate();

    private native void nativeCustomInitEffect(long j);

    private native int nativeDeleteFrag(long j, int i);

    private native int nativeDeleteLastFrag(long j, boolean z);

    private native int nativeEnableEngineMonitorReport(long j, boolean z);

    private native boolean nativeGetBool(long j, String str);

    private native int nativeGetBundle(long j, String str, long j2);

    private native long nativeGetCameraClient(long j);

    private native VECameraFrameTime nativeGetCameraFrameTime(long j);

    private native double nativeGetDouble(long j, String str);

    private native long nativeGetEffectInterface(long j);

    private native HashMap<String, EventTrace> nativeGetEventTraceByScene(long j, String str);

    private native float nativeGetFloat(long j, String str);

    private native int nativeGetInt(long j, String str);

    private native VERecordPerformanceData nativeGetLastPerformanceData(long j);

    private native int nativeGetPreviewFrame(long j);

    private native int nativeGetPreviewFrameWithBitmap(long j, Bitmap bitmap);

    private native long nativeGetSecondaryCameraClient(long j);

    private native String nativeGetString(long j, String str);

    private native String[] nativeGetStringArray(long j, String str);

    private native long nativeGetVideoDataClient(long j);

    private native int nativeInit(long j, Object obj);

    private native boolean nativeIsRecording(long j);

    private native void nativeNotifyFollowShotSurfaceChanged(long j, Surface surface, int i, int i2, boolean z);

    private native void nativeNotifySurfaceChanged(long j, int i, int i2, int i3, boolean z);

    private native int nativePausePrePlay(long j);

    private native int nativePauseRender(long j);

    private native int nativePostOnRenderThread(long j, int i, int i2, float f);

    private native void nativePreloadEffectWithFakeFrame(long j, int i, boolean z);

    private native int nativeRelease(long j);

    private native int nativeReleaseGPUResources(long j, boolean z);

    private native int nativeRenderFrame(long j, TECameraFrameSetting tECameraFrameSetting);

    private native void nativeResetCameraFrameTime(long j);

    private native void nativeSetBackground(long j, float f, float f2, float f3, float f4);

    private native int nativeSetBool(long j, String str, boolean z);

    private native int nativeSetBundle(long j, String str, long j2);

    private native int nativeSetDisplaySettings(long j);

    private native int nativeSetDisplaySurface(long j, Surface surface, int i, int i2, VERetCallback vERetCallback);

    private native int nativeSetDisplaySurfaceSync(long j, Surface surface);

    private native int nativeSetDisplaySurfaceSync2(long j, Surface surface, int i, int i2);

    private native int nativeSetDouble(long j, String str, double d);

    private native int nativeSetExtendedSurface(long j, Surface surface);

    private native int nativeSetFloat(long j, String str, float f);

    private native void nativeSetFollowingShotWindowsBackground(long j, float f, float f2, float f3, float f4);

    private native int nativeSetInt(long j, String str, int i);

    private native int nativeSetLandscape(long j);

    private native int nativeSetLong(long j, String str, long j2);

    private native int nativeSetMessageAndCallbackClient(long j, TEMessageClient tEMessageClient, TECallbackClient tECallbackClient);

    private native void nativeSetMockCapture(long j, boolean z);

    private native int nativeSetMultiCamMode(long j, int i, boolean z);

    private native int nativeSetPerformanceMonitorCallbackClient(long j, TEMemMonitor tEMemMonitor);

    private native int nativeSetPlayTrackStatus(long j, int i, int i2, int i3, long j2, boolean z);

    private native int nativeSetString(long j, String str, String str2);

    private native int nativeSetSubSurface(long j, Surface surface, int i, int i2);

    private native void nativeSetWaterMark(long j, Bitmap bitmap, int i, int i2, int i3, int i4, int i5, int i6);

    private native boolean nativeStartFluencyTracking(long j, String str, boolean z);

    private native int nativeStartFollowingShotPreview(long j);

    private native int nativeStartPrePlay(long j);

    private native int nativeStartPreview(long j, Surface surface);

    private native int nativeStartRecord(long j, float f);

    private native int nativeStartRender(long j);

    private native boolean nativeStopFluencyTracking(long j, String str, FluencyTrackingCallback fluencyTrackingCallback);

    private native void nativeStopFollowShowRender(long j, boolean z);

    private native int nativeStopFollowingShotPreview(long j);

    private native int nativeStopPrePlay(long j);

    private native int nativeStopPreview(long j, long j2);

    private native int nativeStopPreviewParallel(long j);

    private native int nativeStopRecord(long j);

    private native void nativeStopRender(long j, boolean z);

    private native int nativeTryRestore(long j);

    private native void nativeUpdateVideoDecodeChainByTimeline(long j);

    static {
        TENativeLibsLoader.loadRecorder();
    }

    public final int LIZIZ() {
        return nativeClearAllFrags(this.LIZ, false);
    }

    public final VECameraFrameTime LJIIIZ() {
        return nativeGetCameraFrameTime(this.LIZ);
    }

    public final long LJIIJ() {
        return nativeGetCameraClient(this.LIZ);
    }

    public final VERecordPerformanceData LJIILJJIL() {
        return nativeGetLastPerformanceData(this.LIZ);
    }

    public final long LJIILLIIL() {
        return nativeGetSecondaryCameraClient(this.LIZ);
    }

    public final long LJIJI() {
        return nativeGetVideoDataClient(this.LIZ);
    }

    public final int LJJI() {
        return nativePausePrePlay(this.LIZ);
    }

    public final int LJJIFFI() {
        return nativePauseRender(this.LIZ);
    }

    public final void LJJIIZI() {
        nativeResetCameraFrameTime(this.LIZ);
    }

    public final int LJJJLIIL() {
        return nativeStartPrePlay(this.LIZ);
    }

    public final int LJJJZ() {
        return nativeStartRender(this.LIZ);
    }

    public final int LJJLIIIJ() {
        return nativeStopPrePlay(this.LIZ);
    }

    public final int LJJLIIIJJIZ() {
        return nativeStopRecord(this.LIZ);
    }

    public final int LJJLIIIJLJLI() {
        return nativeTryRestore(this.LIZ);
    }

    public final String LJIIZILJ() {
        return nativeGetString(this.LIZ, "Rect4PixelCopy");
    }

    public final String[] LJIJ() {
        return nativeGetStringArray(this.LIZ, "VideoPaths");
    }

    public final int LJJIJIL() {
        long j = this.LIZ;
        if (j == 0) {
            return -112;
        }
        return nativeSetDisplaySettings(j);
    }

    public final int LJJJJZI() {
        long j = this.LIZ;
        if (j == 0) {
            return -112;
        }
        return nativeStartFollowingShotPreview(j);
    }

    public final void LJJLIIIIJ() {
        long j = this.LIZ;
        if (j == 0) {
            return;
        }
        nativeStopFollowingShotPreview(j);
    }

    public final void LJJLIIIJLLLLLLLZ() {
        long j = this.LIZ;
        if (j == 0) {
            return;
        }
        nativeUpdateVideoDecodeChainByTimeline(j);
    }

    public final void LIZLLL() {
        long j = this.LIZ;
        if (j == 0) {
            C1765120vvP.LIZJ("TERecorderInterface", "customInitEffect mHandle is null");
        } else {
            nativeCustomInitEffect(j);
        }
    }

    public final int LJI() {
        long j = this.LIZ;
        if (j == 0) {
            C1765120vvP.LIZJ("TERecorderInterface", "enableEngineMonitorReport mHandle is null");
            return -1;
        }
        return nativeEnableEngineMonitorReport(j, true);
    }

    public final boolean LJIJJLI() {
        long j = this.LIZ;
        if (j == 0) {
            C1765120vvP.LIZJ("TERecorderInterface", "isRecording mHandle is null");
            return false;
        }
        return nativeIsRecording(j);
    }

    public final int LJJLIIIJJI() {
        long j = this.LIZ;
        if (j == 0) {
            C1765120vvP.LIZJ("TERecorderInterface", "stopPreviewParallel mHandle is null");
            return -112;
        }
        return nativeStopPreviewParallel(j);
    }

    public TERecorderInterface() {
        int i;
        if (VERuntime.getInstance().isGLES3Enabled()) {
            i = 3;
        } else {
            i = 2;
        }
        TEGLGlobalContext.nativeSetGLVersion(i);
        long jNativeCreate = nativeCreate();
        this.LIZ = jNativeCreate;
        this.LIZIZ = new TEEffectInterface(nativeGetEffectInterface(jNativeCreate));
    }

    public final int LJ(int i) {
        return nativeDeleteFrag(this.LIZ, i);
    }

    public final int LJFF(boolean z) {
        return nativeDeleteLastFrag(this.LIZ, z);
    }

    public final HashMap<String, EventTrace> LJIIJJI(String str) {
        return nativeGetEventTraceByScene(this.LIZ, str);
    }

    public final float LJIIL(String str) {
        return nativeGetFloat(this.LIZ, str);
    }

    public final int LJIILIIL(String str) {
        return nativeGetInt(this.LIZ, str);
    }

    public final int LJJIIJZLJL(boolean z) {
        return nativeReleaseGPUResources(this.LIZ, z);
    }

    public final int LJJIL(Surface surface) {
        return nativeSetExtendedSurface(this.LIZ, surface);
    }

    public final int LJJJLL(Surface surface) {
        return nativeStartPreview(this.LIZ, surface);
    }

    public final int LJJJLZIJ(float f) {
        return nativeStartRecord(this.LIZ, f);
    }

    public final int LJJLIIIJILLIZJL(long j) {
        return nativeStopPreview(this.LIZ, j);
    }

    public final void LJII(boolean z) {
        long j = this.LIZ;
        if (j == 0) {
            return;
        }
        forceVEPermanceRunOnceNow(j, z);
    }

    public final void LJJJJI(boolean z) {
        long j = this.LIZ;
        if (j == 0) {
            return;
        }
        nativeSetMockCapture(j, z);
    }

    public final void LJJJJJ(TEMemMonitor tEMemMonitor) {
        long j = this.LIZ;
        if (j == 0) {
            return;
        }
        nativeSetPerformanceMonitorCallbackClient(j, tEMemMonitor);
    }

    public final void LJJLI(boolean z) {
        long j = this.LIZ;
        if (j == 0) {
            return;
        }
        nativeStopFollowShowRender(j, z);
    }

    public final void LJJLIIIJL(boolean z) {
        long j = this.LIZ;
        if (j == 0) {
            return;
        }
        nativeStopRender(j, z);
    }

    public final void LJJJJLL(VEWatermarkParam vEWatermarkParam) {
        long j = this.LIZ;
        if (j == 0) {
            return;
        }
        nativeSetWaterMark(j, vEWatermarkParam.waterMarkBitmap, vEWatermarkParam.width, vEWatermarkParam.height, vEWatermarkParam.xOffset, vEWatermarkParam.yOffset, vEWatermarkParam.position.ordinal(), vEWatermarkParam.rotation);
    }

    public final int LJIILL(VEGetFrameSettings vEGetFrameSettings) {
        if (this.LIZ == 0) {
            return -112;
        }
        if (!vEGetFrameSettings.equals(this.LIZJ)) {
            LJJIJIIJIL("GetFrameSettings", C1759740vmj.LIZLLL(vEGetFrameSettings));
            this.LIZJ = vEGetFrameSettings;
        }
        Bitmap bitmap = vEGetFrameSettings.LJJ;
        if (bitmap != null) {
            return nativeGetPreviewFrameWithBitmap(this.LIZ, bitmap);
        }
        return nativeGetPreviewFrame(this.LIZ);
    }

    public final int LJJIIJ(boolean z) {
        int iNativeRelease;
        if (this.LIZ == 0) {
            return -112;
        }
        TEEffectInterface tEEffectInterface = this.LIZIZ;
        if (tEEffectInterface != null) {
            tEEffectInterface.release();
        }
        if (z) {
            synchronized (this) {
                iNativeRelease = nativeRelease(this.LIZ);
                this.LIZ = 0L;
            }
        } else {
            iNativeRelease = nativeRelease(this.LIZ);
            this.LIZ = 0L;
        }
        TEBundle.cleanAll();
        this.LIZJ = null;
        return iNativeRelease;
    }

    public final void LJJIII(int i, boolean z) {
        nativePreloadEffectWithFakeFrame(this.LIZ, i, z);
    }

    public final int LJJIJIIJI(String str, boolean z) {
        return nativeSetBool(this.LIZ, str, z);
    }

    public final void LJJIZ(String str, float f) {
        nativeSetFloat(this.LIZ, str, f);
    }

    public final int LJJJI(String str, int i) {
        return nativeSetInt(this.LIZ, str, i);
    }

    public final int LJJJJL(String str, String str2) {
        return nativeSetString(this.LIZ, str, str2);
    }

    public final boolean LJJJJZ(String str, boolean z) {
        return nativeStartFluencyTracking(this.LIZ, str, z);
    }

    public final boolean LJJL(String str, FluencyTrackingCallback fluencyTrackingCallback) {
        return nativeStopFluencyTracking(this.LIZ, str, fluencyTrackingCallback);
    }

    public final void LJIIIIZZ(String str, TEBundle tEBundle) {
        nativeGetBundle(this.LIZ, str, tEBundle.getHandle());
    }

    public final int LJJIJIIJIL(String str, TEBundle tEBundle) {
        int iNativeSetBundle = nativeSetBundle(this.LIZ, str, tEBundle.getHandle());
        tEBundle.recycle();
        return iNativeSetBundle;
    }

    public final int LJJJIL(String str, long j) {
        return nativeSetLong(this.LIZ, str, j);
    }

    public final void LJJJJ(TEMessageClient tEMessageClient, TECallbackClient tECallbackClient) {
        long j = this.LIZ;
        if (j == 0) {
            return;
        }
        nativeSetMessageAndCallbackClient(j, tEMessageClient, tECallbackClient);
    }

    public final int LJJII(int i, int i2) {
        long j = this.LIZ;
        if (j == 0) {
            C1765120vvP.LIZJ("TERecorderInterface", "postOnRenderThread mHandle is null");
            return -112;
        }
        return nativePostOnRenderThread(j, i, i2, 0.0f);
    }

    public final int LJJJJIZL(VEMulticamMode vEMulticamMode, boolean z) {
        long j = this.LIZ;
        if (j == 0) {
            return -112;
        }
        return nativeSetMultiCamMode(j, vEMulticamMode.ordinal(), z);
    }

    public final int LJJIJLIJ(Surface surface, int i, int i2) {
        return nativeSetDisplaySurfaceSync2(this.LIZ, surface, i, i2);
    }

    public final void LJJJJLI(Surface surface, int i, int i2) {
        nativeSetSubSurface(this.LIZ, surface, i, i2);
    }

    public final void LJJIIZ(TECameraFrameSetting tECameraFrameSetting, VEGetFrameSettings vEGetFrameSettings, boolean z) {
        if (this.LIZ == 0) {
            return;
        }
        if (!vEGetFrameSettings.equals(this.LIZJ)) {
            LJJIJIIJIL("GetFrameSettings", C1759740vmj.LIZLLL(vEGetFrameSettings));
            this.LIZJ = vEGetFrameSettings;
        }
        if (z) {
            synchronized (this) {
                long j = this.LIZ;
                if (j != 0) {
                    nativeRenderFrame(j, tECameraFrameSetting);
                    return;
                }
                InterfaceC1756390vhK interfaceC1756390vhK = vEGetFrameSettings.LJII;
                if (interfaceC1756390vhK != null) {
                    interfaceC1756390vhK.LIZ(null, -112);
                    return;
                }
                return;
            }
        }
        nativeRenderFrame(this.LIZ, tECameraFrameSetting);
    }

    public final int LIZ(int i, int i2, int i3, int i4) {
        return nativeAlignTo(this.LIZ, i, i2, i3, i4);
    }

    public final int LJJIJL(Surface surface, int i, int i2, VERetCallback vERetCallback) {
        return nativeSetDisplaySurface(this.LIZ, surface, i, i2, vERetCallback);
    }

    public final void LIZJ(float f, float f2, float f3, float f4) {
        long j = this.LIZ;
        if (j == 0) {
            return;
        }
        nativeClearDisplayColor(j, f, f2, f3, f4);
    }

    public final void LJIL(Surface surface, int i, int i2, boolean z) {
        long j = this.LIZ;
        if (j == 0) {
            return;
        }
        nativeNotifyFollowShotSurfaceChanged(j, surface, i, i2, z);
    }

    public final void LJJ(int i, int i2, int i3, boolean z) {
        long j = this.LIZ;
        if (j == 0) {
            return;
        }
        nativeNotifySurfaceChanged(j, i, i2, i3, z);
    }

    public final void LJJIJ(float f, float f2, float f3, float f4) {
        long j = this.LIZ;
        if (j == 0) {
            return;
        }
        nativeSetBackground(j, f, f2, f3, f4);
    }

    public final void LJJJ(float f, float f2, float f3, float f4) {
        long j = this.LIZ;
        if (j == 0) {
            C1765120vvP.LIZJ("TERecorderInterface", "setFollowingShotWindowsBackground mHandle is null");
        } else {
            nativeSetFollowingShotWindowsBackground(j, f, f2, f3, f4);
        }
    }

    public final int LJIJJ(TERecorderContext tERecorderContext, VEVideoEncodeSettings vEVideoEncodeSettings, VEAudioEncodeSettings vEAudioEncodeSettings, VEPreviewSettings vEPreviewSettings) {
        if (this.LIZ == 0) {
            return -112;
        }
        LJJIJIIJIL("RecordContext", C1759740vmj.LIZIZ(tERecorderContext));
        LJJIJIIJIL("VideoEncode", C1759740vmj.LJ(vEVideoEncodeSettings));
        LJJIJIIJIL("AudioEncode", C1759740vmj.LIZJ(vEAudioEncodeSettings));
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setBool("enable3buffer", vEPreviewSettings.is3bufferEnable());
        tEBundleObtain.setBool("enablePreloadEffectRes", vEPreviewSettings.isPreloadEffectResEnabled());
        tEBundleObtain.setHandle("effectAlgorithmRequirement", vEPreviewSettings.getEffectAlgorithmRequirement());
        tEBundleObtain.setBool("detectionMode", vEPreviewSettings.isAsyncDetection());
        tEBundleObtain.setBool("sharedTextureStatus", vEPreviewSettings.isEGLImageEnable());
        tEBundleObtain.setBool("enableEffectRT", vEPreviewSettings.isEffectRTEnable());
        tEBundleObtain.setBool("enableMakeUpBackground", vEPreviewSettings.isMakeUpBackgroundEnable());
        tEBundleObtain.setInt("captureRenderMaxWidth", vEPreviewSettings.getCaptureRenderMaxWidth());
        tEBundleObtain.setInt("captureRenderFinalWidth", vEPreviewSettings.getCaptureRenderFinalWidth());
        tEBundleObtain.setBool("cameraFirstFrameOptimize", vEPreviewSettings.isOptFirstFrame());
        tEBundleObtain.setBool("cameraUpdateIndependentThread", vEPreviewSettings.isEnableCameraFrameUpdateIndependentThread());
        tEBundleObtain.setBool("enableNewEffectAlgorithmAsync", vEPreviewSettings.isEnableNewEffectAlgorithmAsync());
        tEBundleObtain.setInt("graphType", vEPreviewSettings.getGraphType().ordinal());
        tEBundleObtain.setBool("enableTitanAutoTestLog", vEPreviewSettings.isEnableTitanAutoTestLog());
        tEBundleObtain.setBool("enableDestroyEffectInStopPreview", vEPreviewSettings.isEnableDestroyEffectInStopPreview());
        tEBundleObtain.setInt("MaxCountOfEncBufCache", vEPreviewSettings.getMaxCountOfBufCache());
        tEBundleObtain.setBool("disEnableEffectWhenNoUsed", vEPreviewSettings.getDisEnableEffectWhenNoUsed());
        tEBundleObtain.setInt("firstNFrameIntervalsAverageCnt", vEPreviewSettings.getFirstNFrameIntervalsAverageCnt());
        tEBundleObtain.setBool("isNeedEffect", vEPreviewSettings.isNeedEffect());
        tEBundleObtain.setBool("customInitEffect", vEPreviewSettings.isCustomInitEffect());
        tEBundleObtain.setInt("effectInitMode", vEPreviewSettings.getEffectInitMode());
        LJJIJIIJIL("PreviewSetting", tEBundleObtain);
        return nativeInit(this.LIZ, TEHMScanUtil.getInstance());
    }

    public final int LJJJJJL(int i, int i2, int i3, long j, boolean z) {
        return nativeSetPlayTrackStatus(this.LIZ, i, i2, i3, j, z);
    }
}
