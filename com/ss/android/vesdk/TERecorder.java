package com.ss.android.vesdk;

import O.O;
import X.AbstractC1757240vih;
import X.AbstractC1762040vqR;
import X.C0R95;
import X.C0RM2;
import X.C1759690vme;
import X.C1759740vmj;
import X.C1759760vml;
import X.C1759780vmn;
import X.C1760510vny;
import X.C1761480vpX;
import X.C1761490vpY;
import X.C1761810vq4;
import X.C1761820vq5;
import X.C1761830vq6;
import X.C1761840vq7;
import X.C1761940vqH;
import X.C1761950vqI;
import X.C1761960vqJ;
import X.C1761970vqK;
import X.C1761980vqL;
import X.C1762100vqX;
import X.C1762130vqa;
import X.C1762190vqg;
import X.C1762290vqq;
import X.C1762550vrG;
import X.C1762560vrH;
import X.C1762570vrI;
import X.C1762580vrJ;
import X.C1762610vrM;
import X.C1762650vrQ;
import X.C1762760vrb;
import X.C1762800vrf;
import X.C1762850vrk;
import X.C1762920vrr;
import X.C1762930vrs;
import X.C1762960vrv;
import X.C1763160vsF;
import X.C1763250vsO;
import X.C1763370vsa;
import X.C1763580vsv;
import X.C1763700vt7;
import X.C1763720vt9;
import X.C1763750vtC;
import X.C1763970vtY;
import X.C1764030vte;
import X.C1765120vvP;
import X.C1765520vw3;
import X.C1766350vxO;
import X.C1768290w0W;
import X.C629780OgH;
import X.C697890RIy;
import X.C698840RMp;
import X.C702790Rak;
import X.InterfaceC1755570vg0;
import X.InterfaceC1755810vgO;
import X.InterfaceC1756310vhC;
import X.InterfaceC1756340vhF;
import X.InterfaceC1756390vhK;
import X.InterfaceC1761380vpN;
import X.InterfaceC1761390vpO;
import X.InterfaceC1761460vpV;
import X.InterfaceC1761520vpb;
import X.InterfaceC1761560vpf;
import X.InterfaceC1761570vpg;
import X.InterfaceC1761580vph;
import X.InterfaceC1761590vpi;
import X.InterfaceC1761600vpj;
import X.InterfaceC1761610vpk;
import X.InterfaceC1761620vpl;
import X.InterfaceC1761630vpm;
import X.InterfaceC1761640vpn;
import X.InterfaceC1762730vrY;
import X.InterfaceC1762840vrj;
import X.InterfaceC1762970vrw;
import X.InterfaceC1763130vsC;
import X.InterfaceC1763150vsE;
import X.InterfaceC1763440vsh;
import X.InterfaceC1763450vsi;
import X.InterfaceC1763560vst;
import X.InterfaceC1763600vsx;
import X.InterfaceC1763640vt1;
import X.InterfaceC1763730vtA;
import X.InterfaceC1763740vtB;
import X.InterfaceC1764150vtq;
import X.InterfaceC699400ROt;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.ss.com.vboost.CapabilityScheduler;
import android.text.TextUtils;
import android.util.Pair;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bef.effectsdk.message.MessageCenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.medialib.camera.ImageFrame;
import com.ss.android.medialib.model.EnigmaResult;
import com.ss.android.medialib.presenter.IStickerRequestCallback;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ttve.model.VERenderContext;
import com.ss.android.ttve.model.VETrackParams;
import com.ss.android.ttve.nativePort.NativeCallbacks;
import com.ss.android.ttve.nativePort.TEAudioDataInterface;
import com.ss.android.ttve.nativePort.TEBundle;
import com.ss.android.ttve.nativePort.TECallbackClient;
import com.ss.android.ttve.nativePort.TEEffectInterface;
import com.ss.android.ttve.nativePort.TEImageFactory;
import com.ss.android.ttve.nativePort.TEMessageClient;
import com.ss.android.ttve.nativePort.TERecorderInterface;
import com.ss.android.ttve.nativePort.TEVideoUtils;
import com.ss.android.ttvecamera.TECameraFrameSetting;
import com.ss.android.ttvecamera.TECameraSettings;
import com.ss.android.ttvecamera.systemresmanager.TESystemResManager;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.vesdk.TERecorder;
import com.ss.android.vesdk.TERecorderContext;
import com.ss.android.vesdk.VEAudioCaptureSettings;
import com.ss.android.vesdk.VECameraSettings;
import com.ss.android.vesdk.VECameraSettings$PictureCallback$CC;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VEConfigCenter;
import com.ss.android.vesdk.VEDisplaySettings;
import com.ss.android.vesdk.VEEffect;
import com.ss.android.vesdk.VEFocusSettings;
import com.ss.android.vesdk.VEGetFrameSettings;
import com.ss.android.vesdk.VEInfo;
import com.ss.android.vesdk.VEListener;
import com.ss.android.vesdk.VEPreviewRadio;
import com.ss.android.vesdk.VEPreviewSettings;
import com.ss.android.vesdk.VERecorder;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import com.ss.android.vesdk.algorithm.VEBachAlgorithmParam;
import com.ss.android.vesdk.algorithm.VEBachObjectScanParam;
import com.ss.android.vesdk.algorithm.VEBachQRCodeParam;
import com.ss.android.vesdk.algorithm.VEBaseAlgorithmParam;
import com.ss.android.vesdk.algorithm.VEFaceBeautifyDetectExtParam;
import com.ss.android.vesdk.audio.VEAudioCaptureListener;
import com.ss.android.vesdk.audio.VEAudioSample;
import com.ss.android.vesdk.camera.ICameraCapture;
import com.ss.android.vesdk.camera.ICameraPreview;
import com.ss.android.vesdk.camera.TECamera;
import com.ss.android.vesdk.clipparam.VEClipTimelineParam;
import com.ss.android.vesdk.effect.IEffect;
import com.ss.android.vesdk.faceinfo.VEFaceAttributeInfo;
import com.ss.android.vesdk.faceinfo.VEFaceDetectInfo;
import com.ss.android.vesdk.filterparam.VEAudioAECFilterParam;
import com.ss.android.vesdk.filterparam.VEAudioSpeedFilterParam;
import com.ss.android.vesdk.filterparam.VEBaseFilterParam;
import com.ss.android.vesdk.filterparam.VEBeautyFilterParam;
import com.ss.android.vesdk.filterparam.VEBlurFilterParam;
import com.ss.android.vesdk.filterparam.VEColorFilterParam;
import com.ss.android.vesdk.filterparam.VEEffectFilterParam;
import com.ss.android.vesdk.filterparam.VEExposureFilterParam;
import com.ss.android.vesdk.filterparam.VEFocusRunEffectFilter;
import com.ss.android.vesdk.filterparam.VEMIMOFilterParam;
import com.ss.android.vesdk.filterparam.VEMakeUpFilterParam;
import com.ss.android.vesdk.filterparam.VEReshapeFilterParam;
import com.ss.android.vesdk.gesture.VEGesture;
import com.ss.android.vesdk.lens.VEBaseRecorderLensParams;
import com.ss.android.vesdk.listener.VERetCallback;
import com.ss.android.vesdk.model.VEPrePlayParams;
import com.ss.android.vesdk.model.VERecordPerformanceData;
import com.ss.android.vesdk.runtime.VERuntime;
import com.ss.android.vesdk.utils.TEArrayUtils;
import com.ss.android.vesdk.utils.TEFrameUtils;
import com.ss.android.vesdk.video.TEVideoDataInterface;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class TERecorder extends AbstractC1762040vqR implements InterfaceC1763450vsi {
    public final C1762960vrv LIZ;
    public final TERecorderInterface LIZIZ;
    public final TECamera LIZJ;
    public TEVideoDataInterface LIZLLL;
    public final TERecorderContext LJ;
    public final Object LJFF;
    public ICameraCapture LJI;
    public ICameraPreview LJII;
    public VEPreviewSettings LJIIIIZZ;
    public TECameraFrameSetting LJIIIZ;
    public final TECallbackClient LJIIJ;
    public boolean LJIIJJI;
    public VECommonCallback LJIIL;
    public final List<VECommonCallback> LJIILIIL;
    public final Object LJIILJJIL;
    public VECommonCallback LJIILL;
    public VECommonCallback LJIILLIIL;
    public VEListener.VECallListener LJIIZILJ;
    public VEListener.VECallListener LJIJ;
    public VEListener.VECallListener LJIJI;
    public VEListener.VECallListener LJIJJ;
    public VEListener.VECallListener LJIJJLI;
    public VEListener.VECallListener LJIL;
    public VEListener.VECallListener LJJ;
    public VEListener.VECallListener LJJI;
    public VEListener.VECallListener LJJIFFI;
    public VEListener.VECallListener LJJII;
    public int LJJIII;
    public final Map<Integer, Pair<VEBaseFilterParam, Integer>> LJJIIJ;
    public ExecutorService LJJIIJZLJL;
    public int LJJIIZ;
    public int LJJIIZI;
    public int LJJIJ;
    public int LJJIJIIJI;
    public final Object LJJIJIIJIL;
    public final AtomicBoolean LJJIJIL;
    public boolean LJJIJL;
    public boolean LJJIJLIJ;
    public InterfaceC1762730vrY LJJIL;
    public final Object LJJIZ;
    public int LJJJ;
    public CamWithVideoType LJJJI;
    public TEAudioDataInterface LJJJIL;
    public VEAudioCaptureSettings LJJJJ;
    public final TransmitHandler LJJJJI;
    public boolean LJJJJIZL;
    public boolean LJJJJJ;
    public boolean LJJJJJL;
    public int LJJJJL;
    public VESize LJJJJLI;
    public String LJJJJLL;
    public boolean LJJJJZ;
    public boolean LJJJJZI;
    public VEDisplaySettings LJJJLIIL;
    public int LJJJLL;
    public boolean LJJJLZIJ;
    public boolean LJJJZ;
    public int LJJL;
    public final C1763160vsF LJJLI;
    public final Lock LJJLIIIIJ;
    public final Condition LJJLIIIJ;
    public final Lock LJJLIIIJILLIZJL;
    public final Condition LJJLIIIJJI;
    public final Lock LJJLIIIJJIZ;
    public final Condition LJJLIIIJL;
    public final Lock LJJLIIIJLJLI;
    public final Condition LJJLIIIJLLLLLLLZ;
    public boolean LJJLIIJ;
    public Surface LJJLIL;
    public int LJJLJ;
    public final VESize LJJLJLI;
    public final float LJJLL;
    public int LJJZ;
    public VESize LJJZZI;
    public int LJJZZIII;
    public int LJL;
    public IVERecorderBusiness LJLI;
    public boolean LJLIIIL;
    public boolean LJLIIL;
    public boolean LJLIL;
    public volatile boolean LJLILLLLZI;
    public VEAudioCaptureListener LJLJI;
    public C1763580vsv LJLJJI;
    public final TECamera LJLJJL;
    public final C1763750vtC<C1764030vte> LJLJJLL;
    public final Queue<Pair<Integer, Long>> LJLJL;
    public final String LJLJLJ;
    public boolean LJLJLLL;
    public Object LJLL;
    public int LJLLI;
    public boolean LJLLILLLL;
    public int LJLLJ;
    public C1762290vqq LJLLL;
    public VEFocusSettings LJLLLL;

    public enum CamWithVideoType {
        CAM_WITH_VIDEO_TYPE_NORMAL,
        CAM_WITH_VIDEO_TYPE_DUET,
        CAM_WITH_VIDEO_TYPE_REACTION,
        CAM_WITH_VIDEO_TYPE_VIDEO_BG,
        CAM_WITH_VIDEO_TYPE_KARAOKE,
        CAM_WITH_VIDEO_TYPE_KARAOKE_PURE_AUDIO,
        CAM_WITH_VIDEO_TYPE_VIDEO_GIF_BG
    }

    /* loaded from: classes13.dex */
    public enum RecordStatus {
        IDLE,
        INTED,
        RUNNING,
        RECORDING
    }

    @Override // X.AbstractC1762040vqR
    public final void addSticker(Bitmap bitmap, int i, int i2) {
    }

    @Override // X.AbstractC1762040vqR
    public final void clearSticker() {
    }

    @Override // X.AbstractC1762040vqR
    public final boolean drawEffectToBitmap(Bitmap bitmap) {
        return false;
    }

    @Override // X.AbstractC1762040vqR
    public final Object getStyleAudioProxy() {
        return null;
    }

    @Override // X.AbstractC1762040vqR
    public final void onPause() {
    }

    @Override // X.AbstractC1762040vqR
    public final boolean previewDuetVideo() {
        return false;
    }

    @Override // X.AbstractC1762040vqR
    public final int setBeautyIntensity(int i, float f) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public final void setCaptureMirror(boolean z) {
    }

    @Override // X.AbstractC1762040vqR
    public final void setDropFrame(int i) {
    }

    @Override // X.AbstractC1762040vqR
    public final void setPreviewDuetVideoPaused(boolean z) {
    }

    @Override // X.AbstractC1762040vqR
    public final void setPreviewRotation(int i) {
    }

    @Override // X.AbstractC1762040vqR
    public final void setReactPosMarginInVideoRecordPixel(int i, int i2, int i3, int i4) {
    }

    @Override // X.AbstractC1762040vqR
    public final void setReactionBorderParam(int i, int i2) {
    }

    @Override // X.AbstractC1762040vqR
    public final void setSwapDuetRegion(boolean z) {
    }

    @Override // X.AbstractC1762040vqR
    public final int stopRecord(boolean z) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public final int getBGMTrackIndex() {
        return this.LJJIII;
    }

    @Override // X.AbstractC1762040vqR
    public final ICameraCapture getCurrentCameraCapture() {
        return this.LJI;
    }

    @Override // X.AbstractC1762040vqR
    public final VEDisplaySettings getDisplaySettings() {
        return this.LJJJLIIL;
    }

    @Override // X.AbstractC1762040vqR
    public final IEffect getEffect() {
        return this.LIZ;
    }

    @Override // X.AbstractC1762040vqR
    public final int getLastRecordFrameNum() {
        return this.LJJIIZ;
    }

    @Override // X.AbstractC1762040vqR
    public final int shotScreen(VEShotScreenSettings vEShotScreenSettings) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shotScreen settings = ");
        sb.append(vEShotScreenSettings);
        C1765120vvP.LJI("TERecorder", StringBuilderCache.release(sb));
        this.LJJJJJ = vEShotScreenSettings.LJIIIZ;
        this.LJJJJJL = vEShotScreenSettings.LJIIJ;
        this.LJJJJLL = vEShotScreenSettings.LJIIJJI;
        this.LJJJJZ = vEShotScreenSettings.LJIILIIL;
        this.LJJJJZI = VEConfigCenter.getInstance().getValue("ve_titan_shot_screen_opt", 0) != 0;
        int i = vEShotScreenSettings.LJIILJJIL;
        this.LJJJJL = i;
        if (i < 0) {
            this.LJJJJL = 0;
        }
        this.LJJJJLI = vEShotScreenSettings.LIZIZ;
        VESize vESize = vEShotScreenSettings.LIZ;
        if (vESize == null) {
            C1765120vvP.LJIIIIZZ("TERecorder", "size is null, can not shotscreen");
            return -100;
        }
        VERecorder.IBitmapShotScreenCallback iBitmapShotScreenCallback = vEShotScreenSettings.LJIIZILJ;
        if (iBitmapShotScreenCallback != null) {
            VERecorder.IVEFrameShotScreenCallback iVEFrameShotScreenCallback = vEShotScreenSettings.LJIJ;
            if (iVEFrameShotScreenCallback != null) {
                return shotScreen(vESize.width, vESize.height, vEShotScreenSettings.LIZJ, iBitmapShotScreenCallback, vEShotScreenSettings.LJI, iVEFrameShotScreenCallback, vEShotScreenSettings.LJIIL, false);
            }
            return shotScreen(vESize.width, vESize.height, vEShotScreenSettings.LJ, vEShotScreenSettings.LIZJ, iBitmapShotScreenCallback);
        }
        InterfaceC1756310vhC interfaceC1756310vhC = vEShotScreenSettings.LJIILL;
        if (interfaceC1756310vhC != null) {
            return shotScreen(vEShotScreenSettings.LIZLLL, vESize.width, vESize.height, vEShotScreenSettings.LJ, vEShotScreenSettings.LIZJ, vEShotScreenSettings.LJFF, interfaceC1756310vhC);
        }
        VERecorder.IVEFrameShotScreenCallback iVEFrameShotScreenCallback2 = vEShotScreenSettings.LJIJ;
        if (iVEFrameShotScreenCallback2 != null) {
            return shotScreen(vESize.width, vESize.height, vEShotScreenSettings.LIZJ, vEShotScreenSettings.LJI, iVEFrameShotScreenCallback2, vEShotScreenSettings.LJIIL);
        }
        C1765120vvP.LJIIIIZZ("TERecorder", "All screenshot callback are null");
        return -1;
    }

    @Override // X.AbstractC1762040vqR
    public final void clearAllFrags() {
        this.LIZIZ.LIZIZ();
    }

    @Override // X.AbstractC1762040vqR
    public final void customInitEffect() {
        this.LIZIZ.LIZLLL();
    }

    @Override // X.AbstractC1762040vqR
    public final ICameraCapture detachCameraCapture() {
        ICameraCapture iCameraCapture = this.LJI;
        this.LJI = null;
        return iCameraCapture;
    }

    @Override // X.AbstractC1762040vqR
    public final float getCameraFps() {
        return this.LIZJ.getCameraFrameRate();
    }

    @Override // X.AbstractC1762040vqR
    public final VECameraFrameTime getCameraFrameTime() {
        return this.LIZIZ.LJIIIZ();
    }

    @Override // X.AbstractC1762040vqR
    public final VERecordPerformanceData getLastPerformanceData() {
        return this.LIZIZ.LJIILJJIL();
    }

    @Override // X.AbstractC1762040vqR
    public final String[] getRecordedVideoPaths() {
        return this.LIZIZ.LJIJ();
    }

    @Override // X.AbstractC1762040vqR
    public final long getSegmentAudioUS() {
        return getSegmentFrameTimeUS();
    }

    @Override // X.AbstractC1762040vqR
    public final int pausePrePlay() {
        return this.LIZIZ.LJJI();
    }

    @Override // X.AbstractC1762040vqR
    public final void releaseGPUResources() {
        this.LIZIZ.LJJIIJZLJL(false);
    }

    @Override // X.AbstractC1762040vqR
    public final void resetCameraFrameTime() {
        this.LIZIZ.LJJIIZI();
    }

    @Override // X.AbstractC1762040vqR
    public final void startAudioRecorder() {
        startAudioRecorder(null);
    }

    @Override // X.AbstractC1762040vqR
    public final int startFollowingShotPreview() {
        return this.LIZIZ.LJJJJZI();
    }

    @Override // X.AbstractC1762040vqR
    public final void stopAudioRecorder() {
        stopAudioRecorder(null);
    }

    @Override // X.AbstractC1762040vqR
    public final void stopFollowingShotPreview() {
        this.LIZIZ.LJJLIIIIJ();
    }

    @Override // X.AbstractC1762040vqR
    public final void stopPreview() {
        stopPreview(false);
    }

    @Override // X.AbstractC1762040vqR
    public final int stopPreviewParallel() {
        return this.LIZIZ.LJJLIIIJJI();
    }

    @Override // X.AbstractC1762040vqR
    public final void unregEffectAlgorithmCallback() {
        LJFF();
    }

    @Override // X.AbstractC1762040vqR
    public final void updateVideoDecodeChainByTimeline() {
        this.LIZIZ.LJJLIIIJLLLLLLLZ();
    }

    @Override // X.AbstractC1762040vqR
    public final void changeCamera() {
        ICameraCapture iCameraCapture = this.LJI;
        if (iCameraCapture != null) {
            iCameraCapture.switchCamera();
        } else {
            C1765120vvP.LJIIIIZZ("TERecorder", "No Camera capture to changeCamera");
        }
    }

    @Override // X.AbstractC1762040vqR
    public final void clearLandMarkDetectListener() {
        ((CopyOnWriteArrayList) this.LIZ.i).clear();
    }

    @Override // X.AbstractC1762040vqR
    public final void downExposureCompensation() {
        ICameraCapture iCameraCapture = this.LJI;
        if (iCameraCapture == null) {
            return;
        }
        iCameraCapture.LJI();
    }

    @Override // X.AbstractC1762040vqR
    public final float[] getAECSuggestVolume() {
        return new float[]{0.0f, 0.0f};
    }

    @Override // X.AbstractC1762040vqR
    public final VEAudioCaptureListener getAudioConsumer() {
        if (this.LJJJIL == null) {
            this.LJJJIL = new TEAudioDataInterface();
        }
        return this.LJJJIL;
    }

    @Override // X.AbstractC1762040vqR
    public final int getCurrentDuration() {
        return this.LIZIZ.LJIILIIL("getCurrentDuration");
    }

    @Override // X.AbstractC1762040vqR
    public final int getMicState() {
        VEAudioCapture vEAudioCapture = this.mVEAudioCapture;
        if (vEAudioCapture == null) {
            return super.getMicState();
        }
        return vEAudioCapture.getMicState();
    }

    @Override // X.AbstractC1762040vqR
    public final long getPrePlayTimeStamp() {
        return this.LIZIZ.LJIILIIL("PrePlayTimeStamp");
    }

    @Override // X.AbstractC1762040vqR
    public final float getPreviewAvgRenderFps() {
        return this.LIZIZ.LJIIL("PreviewAvgRenderFps");
    }

    @Override // X.AbstractC1762040vqR
    public final float getReactionWindowRotation() {
        C1765120vvP.LJI("TERecorder", "getReactionWindowRotation");
        return 0.0f;
    }

    @Override // X.AbstractC1762040vqR
    public final long getRealSegmentFrameTimeUS() {
        return this.LIZIZ.LJIILIIL("RealSegmentFrameTime");
    }

    @Override // X.AbstractC1762040vqR
    public final float getRecordAvgRenderFps() {
        return this.LIZIZ.LJIIL("RecordAvgRenderFps");
    }

    @Override // X.AbstractC1762040vqR
    public final int getRecordCount() {
        int iLJIILIIL = this.LIZIZ.LJIILIIL("ClipCount");
        this.recordCount = iLJIILIIL;
        return iLJIILIIL;
    }

    @Override // X.AbstractC1762040vqR
    public final long getSegmentAudioPlayBackTimestamp() {
        return this.LIZIZ.LJIILIIL("PlayBackTimeStamp");
    }

    @Override // X.AbstractC1762040vqR
    public final long getSegmentFrameTimeUS() {
        return this.LIZIZ.LJIILIIL("SegmentFrameTime");
    }

    @Override // X.AbstractC1762040vqR
    public final boolean isSupportedExposureCompensation() {
        ICameraCapture iCameraCapture = this.LJI;
        if (iCameraCapture != null && iCameraCapture.LIZIZ()) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1762040vqR
    public final float queryShaderStep() {
        ICameraCapture iCameraCapture = this.LJI;
        if (iCameraCapture == null) {
            return 0.0f;
        }
        return iCameraCapture.LIZJ();
    }

    @Override // X.AbstractC1762040vqR
    public final int queryZoomAbility() {
        ICameraCapture iCameraCapture = this.LJI;
        if (iCameraCapture == null) {
            return -1;
        }
        return iCameraCapture.LIZLLL();
    }

    @Override // X.AbstractC1762040vqR
    public final int refreshMotionPhoto() {
        return this.LIZIZ.LJJIJIIJI("refreshMotionPhoto", true);
    }

    @Override // X.AbstractC1762040vqR
    public final void setFocusWithFaceDetect() {
        final int[] iArr = {3};
        regFaceInfoCallback(new InterfaceC1762840vrj() { // from class: X.0vqn
            @Override // X.InterfaceC1762840vrj
            public final void LIZ(VEFaceAttributeInfo vEFaceAttributeInfo, VEFaceDetectInfo vEFaceDetectInfo) {
                int[] iArr2 = iArr;
                int i = iArr2[0];
                if (i != 0) {
                    iArr2[0] = i - 1;
                    return;
                }
                if (vEFaceDetectInfo != null && vEFaceDetectInfo.getInfo() != null) {
                    int iCenterX = vEFaceDetectInfo.getInfo()[0].LIZ.centerX();
                    int iCenterY = vEFaceDetectInfo.getInfo()[0].LIZ.centerY();
                    float f = (float) ((iCenterX * 1.0d) / r4.LJJZZI.width);
                    this.LIZIZ.getRenderView().getClass();
                    float f2 = 0;
                    this.LIZIZ.getRenderView().getClass();
                    VEFocusSettings vEFocusSettingsBuild = new VEFocusSettings.Builder((int) (f * f2), (int) (((float) ((iCenterY * 1.0d) / r4.LJJZZI.height)) * f2), 0, 0, this.LIZIZ.mContext.getResources().getDisplayMetrics().density).build();
                    vEFocusSettingsBuild.setFromUser(false);
                    this.LIZIZ.setFocus(vEFocusSettingsBuild);
                } else {
                    TERecorder tERecorder = this.LIZIZ;
                    tERecorder.getRenderView().getClass();
                    float f3 = 0 / 2.0f;
                    this.LIZIZ.getRenderView().getClass();
                    tERecorder.setFocus(f3, f3);
                }
                this.LIZIZ.removeFaceInfoCallback(this);
            }
        });
    }

    @Override // X.AbstractC1762040vqR
    public final void stopZoom() {
        ICameraCapture iCameraCapture = this.LJI;
        if (iCameraCapture == null) {
            return;
        }
        iCameraCapture.LJIIJ();
    }

    @Override // X.AbstractC1762040vqR
    public final void unRegFaceInfoCallback() {
        super.unRegFaceInfoCallback();
        LJI();
    }

    @Override // X.AbstractC1762040vqR
    public final void upExposureCompensation() {
        ICameraCapture iCameraCapture = this.LJI;
        if (iCameraCapture == null) {
            return;
        }
        iCameraCapture.LJIIL();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [X.0vsH] */
    @Override // X.AbstractC1762040vqR
    public final void updateCameraOrientation() {
        ICameraCapture iCameraCapture = this.LJI;
        if (iCameraCapture != 0) {
            iCameraCapture.LJ(new Object() { // from class: X.0vsH
            });
        }
    }

    public final List<VECommonCallback> LJIIJ() {
        ArrayList arrayList;
        synchronized (this.LJIILJJIL) {
            arrayList = new ArrayList(this.LJIILIIL);
            VECommonCallback vECommonCallback = this.LJIIL;
            if (vECommonCallback != null) {
                arrayList.add(vECommonCallback);
            }
        }
        return arrayList;
    }

    public final boolean LJIILIIL() {
        VERecordMode vERecordMode = this.mVERecordMode;
        if (vERecordMode != VERecordMode.KARAOKE && vERecordMode != VERecordMode.KARAOKE_PURE_AUDIO && vERecordMode != VERecordMode.DUET_KARAOKE) {
            return false;
        }
        return true;
    }

    public final boolean LJIILJJIL() {
        boolean z;
        synchronized (this.LJJIZ) {
            InterfaceC1762730vrY interfaceC1762730vrY = this.LJJIL;
            if (interfaceC1762730vrY != null && (interfaceC1762730vrY instanceof C1761980vqL)) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    @Override // X.AbstractC1762040vqR
    public final void deleteLastFrag() {
        int iLJFF = this.LIZIZ.LJFF(false);
        synchronized (this.LJJIZ) {
            if (iLJFF == 0) {
                InterfaceC1762730vrY interfaceC1762730vrY = this.LJJIL;
                if (interfaceC1762730vrY != null) {
                    interfaceC1762730vrY.LJFF();
                }
            }
        }
    }

    @Override // X.AbstractC1762040vqR
    public final C1763580vsv getAudioPlayGlitchInfo() {
        if (this.LJLJJI == null) {
            C1765120vvP.LIZJ("TERecorder", "can not get glitch info, please enable glitch metrics");
            return null;
        }
        System.currentTimeMillis();
        C1763580vsv c1763580vsv = this.LJLJJI;
        c1763580vsv.getClass();
        return c1763580vsv;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0vsa] */
    @Override // X.AbstractC1762040vqR
    public final C1763370vsa getCameraECInfo() {
        ICameraCapture iCameraCapture = this.LJI;
        if (iCameraCapture != null && iCameraCapture.getCameraECInfo() != null) {
            return new Object() { // from class: X.0vsa
            };
        }
        return null;
    }

    @Override // X.AbstractC1762040vqR
    public final VECameraSettings.CAMERA_FACING_ID getCameraFacing() {
        ICameraCapture iCameraCapture = this.LJI;
        if (iCameraCapture != null) {
            return iCameraCapture.getCameraFacing();
        }
        throw new IllegalStateException("No Camera capture to getCameraFacing");
    }

    @Override // X.AbstractC1762040vqR
    public final VERenderContext getCurVERenderContext() {
        EGLContext eGLContextEglGetCurrentContext = EGL14.eglGetCurrentContext();
        C1762760vrb c1762760vrb = new C1762760vrb();
        VERenderContext.RenderEnvType renderEnvType = VERenderContext.RenderEnvType.VE_RENDER_ENV_OPENGL;
        VERenderContext vERenderContext = c1762760vrb.LIZ;
        vERenderContext.envType = renderEnvType;
        vERenderContext.eglContext = eGLContextEglGetCurrentContext;
        return vERenderContext;
    }

    @Override // X.AbstractC1762040vqR
    public final String getDuetAudioPath() {
        if (VERecordMode.DUET == getCurRecordMode()) {
            return this.mVEDuetSettings.getDuetAudioPath();
        }
        return null;
    }

    @Override // X.AbstractC1762040vqR
    public final long getEndFrameTime() {
        int iLJIILIIL;
        if (this.LJIIIIZZ.isEnableRenderLayer()) {
            iLJIILIIL = this.LIZIZ.LJIILIIL("CurMediaTime");
        } else {
            iLJIILIIL = this.LIZIZ.LJIILIIL("CurMediaTime") / 1000;
        }
        return iLJIILIIL;
    }

    @Override // X.AbstractC1762040vqR
    public final String getReactAudioPath() {
        if (VERecordMode.REACTION == getCurRecordMode()) {
            return this.mVEReactSettings.getReactAudioPath();
        }
        return null;
    }

    @Override // X.AbstractC1762040vqR
    public final int[] getReactionPosMarginInViewPixel() {
        C1765120vvP.LJI("TERecorder", "getReactionPosMarginInViewPixel");
        return new int[]{0, 0, 0, 0};
    }

    @Override // X.AbstractC1762040vqR
    public final int getRecordStatus() {
        TERecorderInterface tERecorderInterface = this.LIZIZ;
        if (tERecorderInterface.LIZ != 0) {
            return tERecorderInterface.LJIILIIL("RecordStatus");
        }
        C1765120vvP.LIZJ("TERecorder", "getRecordStatus failed");
        return -1;
    }

    @Override // X.AbstractC1762040vqR
    public final InterfaceC1761380vpN getRecorderModelControl() {
        IVERecorderBusiness iVERecorderBusiness;
        synchronized (this) {
            if (this.LJLI == null) {
                LJIIL();
            }
            iVERecorderBusiness = this.LJLI;
        }
        if (iVERecorderBusiness == null) {
            return null;
        }
        return iVERecorderBusiness.getModelControl();
    }

    @Override // X.AbstractC1762040vqR
    public final InterfaceC1761390vpO getRecorderPrePlayControl() {
        IVERecorderBusiness iVERecorderBusiness;
        synchronized (this) {
            if (this.LJLI == null) {
                LJIIL();
            }
            iVERecorderBusiness = this.LJLI;
        }
        if (iVERecorderBusiness == null) {
            return null;
        }
        return iVERecorderBusiness.getPlayControl();
    }

    @Override // X.AbstractC1762040vqR
    public final InterfaceC699400ROt getVideoController() {
        synchronized (this.LJJIZ) {
            InterfaceC1762730vrY interfaceC1762730vrY = this.LJJIL;
            if (interfaceC1762730vrY != null && (interfaceC1762730vrY instanceof InterfaceC699400ROt)) {
                final InterfaceC699400ROt interfaceC699400ROt = (InterfaceC699400ROt) interfaceC1762730vrY;
                return new InterfaceC699400ROt(interfaceC699400ROt) { // from class: X.0RP2
                    public final InterfaceC699400ROt LIZ;

                    @Override // X.InterfaceC699400ROt
                    public final void pause() {
                        this.LIZ.pause();
                    }

                    @Override // X.InterfaceC699400ROt
                    public final void start() {
                        this.LIZ.start();
                    }

                    {
                        this.LIZ = interfaceC699400ROt;
                    }

                    @Override // X.InterfaceC699400ROt
                    public final void LIZ(boolean z) {
                        this.LIZ.LIZ(z);
                    }

                    @Override // X.InterfaceC699400ROt
                    public final void LJI(C697420RHd c697420RHd) {
                        this.LIZ.LJI(c697420RHd);
                    }
                };
            }
            return new InterfaceC699400ROt() { // from class: X.0vqN
                @Override // X.InterfaceC699400ROt
                public final void LIZ(boolean z) {
                }

                @Override // X.InterfaceC699400ROt
                public final void LJI(C697420RHd c697420RHd) {
                }

                @Override // X.InterfaceC699400ROt
                public final void pause() {
                }

                @Override // X.InterfaceC699400ROt
                public final void start() {
                }
            };
        }
    }

    @Override // X.AbstractC1762040vqR
    public final int pauseRender() {
        VEConfigCenter.getInstance().getValue("ve_titan_release_gpu_resource", false).booleanValue();
        return this.LIZIZ.LJJIFFI();
    }

    @Override // X.AbstractC1762040vqR
    public final void resetEffectFrameCostStatistics() {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 54);
        c1762960vrv.a.callEffectInterface(tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final int startRender() {
        VEConfigCenter.getInstance().getValue("ve_titan_release_gpu_resource", false).booleanValue();
        return this.LIZIZ.LJJJZ();
    }

    @Override // X.AbstractC1762040vqR
    public final void stopCameraPreview() {
        if (this.LJI != null) {
            C1765120vvP.LJI("TERecorder", "stopCameraPreview");
            this.LJI.stopPreview();
        } else {
            C1765120vvP.LJIIIIZZ("TERecorder", "No Camera capture to stopCameraPreview");
        }
    }

    @Override // X.AbstractC1762040vqR
    public final String getComposerNodePaths() {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 21);
        tEBundleObtain.setInt("effectEngineType", VEEffect.TEEffectEngineType.normal.ordinal());
        TEBundle tEBundleObtain2 = TEBundle.obtain();
        if (c1762960vrv.a.callEffectInterfaceWithResult(tEBundleObtain, tEBundleObtain2) != 0) {
            return "";
        }
        String string = tEBundleObtain2.getString("Result");
        tEBundleObtain2.recycle();
        return string;
    }

    @Override // X.AbstractC1762040vqR
    public final VERecordMode getCurRecordMode() {
        synchronized (this.LJJIZ) {
            InterfaceC1762730vrY interfaceC1762730vrY = this.LJJIL;
            if (interfaceC1762730vrY == null) {
                return this.mVERecordMode;
            }
            if (interfaceC1762730vrY instanceof C1761940vqH) {
                return VERecordMode.REACTION;
            }
            if (interfaceC1762730vrY instanceof C1761960vqJ) {
                return VERecordMode.DUET;
            }
            if (interfaceC1762730vrY instanceof C1761980vqL) {
                return VERecordMode.CUSTOM_VIDEO_BG;
            }
            return VERecordMode.DEFAULT;
        }
    }

    @Override // X.AbstractC1762040vqR
    public final long getEffectHandler() {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 35);
        tEBundleObtain.setInt("effectEngineType", VEEffect.TEEffectEngineType.normal.ordinal());
        TEBundle tEBundleObtain2 = TEBundle.obtain();
        c1762960vrv.a.callEffectInterfaceWithResult(tEBundleObtain, tEBundleObtain2);
        long j = tEBundleObtain2.getLong("EffectHandler");
        tEBundleObtain2.recycle();
        return j;
    }

    @Override // X.AbstractC1762040vqR
    public final EnigmaResult getEnigmaResult() {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 104);
        tEBundleObtain.setInt("effectEngineType", VEEffect.TEEffectEngineType.normal.ordinal());
        Object objCallEffectInterfaceWithResult = c1762960vrv.a.callEffectInterfaceWithResult(tEBundleObtain);
        if (objCallEffectInterfaceWithResult != null) {
            return (EnigmaResult) objCallEffectInterfaceWithResult;
        }
        return null;
    }

    @Override // X.AbstractC1762040vqR
    public final int[] getReactRegionInRecordVideoPixel() {
        C1765120vvP.LJI("TERecorder", "getReactRegionInRecordVideoPixel");
        VESize videoRes = this.mVideoEncodeSettings.getVideoRes();
        return new int[]{0, 0, videoRes.width, videoRes.height};
    }

    @Override // X.AbstractC1762040vqR
    public final int[] getReactRegionInViewPixel() {
        C1765120vvP.LJI("TERecorder", "getReactRegionInViewPixel");
        VESize videoRes = this.mVideoEncodeSettings.getVideoRes();
        return new int[]{0, 0, videoRes.width, videoRes.height};
    }

    @Override // X.AbstractC1762040vqR
    public final void unRegSkeletonDetectCallback() {
        super.unRegSkeletonDetectCallback();
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 10);
        tEBundleObtain.setInt("FlagType", VEEffect.TEFlagType.skeletonDetectFlag.ordinal());
        tEBundleObtain.setInt("flag", 0);
        c1762960vrv.a.callEffectInterface(tEBundleObtain);
        c1762960vrv.a.setSkeletonDetectCallback(null);
    }

    @Override // X.AbstractC1762040vqR
    public final void unRegSmartBeautyCallback() {
        super.unRegSmartBeautyCallback();
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 10);
        tEBundleObtain.setInt("FlagType", VEEffect.TEFlagType.smartBeautyFlag.ordinal());
        tEBundleObtain.setInt("flag", 0);
        c1762960vrv.a.callEffectInterface(tEBundleObtain);
        c1762960vrv.a.setSmartBeautyCallback(null);
    }

    public final int LJIIJJI() {
        boolean z = false;
        boolean zBooleanValue = VEConfigCenter.getInstance().getValue("ve_enable_sys_karaoke", false).booleanValue();
        if (this.mVEAudioCapture != null) {
            VEAudioCaptureSettings.Builder builder = new VEAudioCaptureSettings.Builder();
            builder.setAudioDataStore(1);
            builder.setAudioCaptureLowLatency(LJIILIIL());
            if (zBooleanValue && this.mEnableEarBack) {
                z = true;
            }
            builder.enableSysKaraoke(z);
            VEAudioCaptureSettings vEAudioCaptureSettingsBuild = builder.build();
            this.LJJJJ = vEAudioCaptureSettingsBuild;
            int iInit = this.mVEAudioCapture.init(vEAudioCaptureSettingsBuild);
            if (iInit != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("audio capture init failed %d");
                sb.append(iInit);
                C1765120vvP.LIZJ("TERecorder", StringBuilderCache.release(sb));
            }
            return iInit;
        }
        C1765120vvP.LIZJ("TERecorder", "audio capture is null");
        return -1;
    }

    public final void LJIIL() {
        if (!this.LJLIIIL) {
            this.LJLIIIL = true;
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.vesdk.internal.apiimpl.VERecorderBusiness");
                this.LJLI = (IVERecorderBusiness) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("newInternalInstance", Long.TYPE), null, new Object[]{Long.valueOf(this.LIZIZ.LIZ)});
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("init", new Class[0]), this.LJLI, new Object[0]);
            } catch (ClassNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ve.ter", "inrec9bus", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            } catch (IllegalAccessException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.ve.ter", "inrec9bus", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            } catch (NoSuchMethodException e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.ve.ter", "inrec9bus", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            } catch (InvocationTargetException e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.ve.ter", "inrec9bus", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
            } catch (Exception e5) {
                CatcherTrace.reportThrowable(e5, "c.s.a.ve.ter", "inrec9bus", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
            }
        }
    }

    @Override // X.AbstractC1762040vqR
    public final C702790Rak getEffectFrameCostStatistics() {
        C702790Rak c702790Rak;
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 55);
        TEBundle tEBundleObtain2 = TEBundle.obtain();
        if (c1762960vrv.a.callEffectInterfaceWithResult(tEBundleObtain, tEBundleObtain2) == 0) {
            c702790Rak = new C702790Rak();
            c702790Rak.LIZ = tEBundleObtain2.getFloat("processTextureTime");
            c702790Rak.LIZIZ = tEBundleObtain2.getFloat("pureRenderTime");
            c702790Rak.LIZJ = tEBundleObtain2.getFloat("waitAlgorithmTime");
            c702790Rak.LIZLLL = tEBundleObtain2.getFloat("pureAlgorithmTime");
            String str = VEEffect.k;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getFrameCostStatistics processTextureTime = ");
            sb.append(c702790Rak.LIZ);
            sb.append(", pureRenderTime = ");
            sb.append(c702790Rak.LIZIZ);
            sb.append(", waitAlgorithmTime = ");
            sb.append(c702790Rak.LIZJ);
            sb.append(", pureAlgorithmTime = ");
            sb.append(c702790Rak.LIZLLL);
            C1765120vvP.LJI(str, StringBuilderCache.release(sb));
        } else {
            c702790Rak = null;
        }
        tEBundleObtain2.recycle();
        return c702790Rak;
    }

    @Override // X.AbstractC1762040vqR
    public final VEAudioCaptureSettings getSuggestionSettingsForKaraoke() {
        C1765120vvP.LJI("TERecorder", "getSuggestionSettingsForKaraoke");
        if (this.mAttachAudioFromOther) {
            C1765120vvP.LJI("TERecorder", "get suggestion settings for karaoke");
            boolean z = false;
            boolean zBooleanValue = VEConfigCenter.getInstance().getValue("ve_enable_sys_karaoke", false).booleanValue();
            VEAudioCaptureSettings.Builder builder = new VEAudioCaptureSettings.Builder();
            builder.setAudioDataStore(1);
            builder.setAudioCaptureLowLatency(true);
            if (zBooleanValue && this.mEnableEarBack) {
                z = true;
            }
            builder.enableSysKaraoke(z);
            VEAudioCaptureSettings vEAudioCaptureSettingsBuild = builder.build();
            this.LJJJJ = vEAudioCaptureSettingsBuild;
            return vEAudioCaptureSettingsBuild;
        }
        C1765120vvP.LIZJ("TERecorder", "get suggestion settings for karaoke error, current is old audio capture");
        return null;
    }

    @Override // X.AbstractC1762040vqR
    public final int stopRecord() {
        int iLJJLIIIJJIZ;
        VEAudioCapture vEAudioCapture;
        if (this.mIsEnableVBoost) {
            this.mSystemResManager.LIZ(new C1762800vrf(TESystemResManager.ActionType.BOOST_CPU, getVBoostTimeout()));
            iLJJLIIIJJIZ = this.LIZIZ.LJJLIIIJJIZ();
            this.mSystemResManager.LIZ(new C1762800vrf(TESystemResManager.ActionType.RESTORE_CPU));
        } else {
            iLJJLIIIJJIZ = this.LIZIZ.LJJLIIIJJIZ();
        }
        if (!this.LJ.LJIILL && (vEAudioCapture = this.mVEAudioCapture) != null) {
            vEAudioCapture.stop(this.LJLL);
        }
        synchronized (this.LJJIZ) {
            if (iLJJLIIIJJIZ == 0) {
                InterfaceC1762730vrY interfaceC1762730vrY = this.LJJIL;
                if (interfaceC1762730vrY != null) {
                    interfaceC1762730vrY.stopRecord();
                }
            }
        }
        C1763970vtY.LJFF(0, this.mVERecordMode.ordinal(), "te_record_mode");
        LJI(true);
        return iLJJLIIIJJIZ;
    }

    @Override // X.AbstractC1762040vqR
    public final C697890RIy getEffectStickerLagInfo() {
        C697890RIy c697890RIy;
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 56);
        TEBundle tEBundleObtain2 = TEBundle.obtain();
        if (c1762960vrv.a.callEffectInterfaceWithResult(tEBundleObtain, tEBundleObtain2) == 0) {
            c697890RIy = new C697890RIy();
            int[] intArray = tEBundleObtain2.getIntArray("stickerLagInfo");
            String str = VEEffect.k;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getStickerLagInfo, bundle handle = ");
            sb.append(tEBundleObtain2.getHandle());
            C1765120vvP.LJI(str, StringBuilderCache.release(sb));
            if (intArray.length == 3) {
                c697890RIy.LIZ = intArray[0];
                c697890RIy.LIZIZ = intArray[1];
                c697890RIy.LIZJ = intArray[2];
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getStickerLagInfo lagCount = ");
                sb2.append(c697890RIy.LIZ);
                sb2.append(", lagTotalDuration = ");
                sb2.append(c697890RIy.LIZIZ);
                sb2.append(", stickerDuration = ");
                sb2.append(c697890RIy.LIZJ);
                C1765120vvP.LJI(str, StringBuilderCache.release(sb2));
            }
        } else {
            c697890RIy = null;
        }
        tEBundleObtain2.recycle();
        return c697890RIy;
    }

    @Override // X.AbstractC1762040vqR
    public final int[] getPreviewRenderRect() {
        boolean z;
        int i;
        int i2;
        if (!this.mIsBindingViewMode || !this.LJJLJLI.isValid()) {
            return null;
        }
        VESize vESize = this.LJJLJLI;
        int i3 = vESize.width;
        int i4 = vESize.height;
        if (this.LJJLJ != VEPreviewRadio.RADIO_1_1.ordinal() && this.LJJLJ != VEPreviewRadio.RADIO_ROUND.ordinal()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            VESize vESize2 = this.LJJLJLI;
            i4 = vESize2.width;
            i2 = (int) (((i4 * 4.0f) / 3.0f) * (this.mViewportPaddingBottomInRadio34 - this.LJJLL));
            i = ((vESize2.height - i4) / 2) - i2;
        } else {
            i = 0;
            i2 = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPreviewRenderRect, surface size: ");
        sb.append(this.LJJLJLI);
        sb.append(", ratio mode: ");
        sb.append(this.LJJLJ);
        sb.append(", translateY: ");
        sb.append(i2);
        C1765120vvP.LJI("TERecorder", StringBuilderCache.release(sb));
        return new int[]{0, i, i3, i4};
    }

    @Override // X.AbstractC1762040vqR
    public final void onDestroy() {
        removeFaceInfoCallback(this.LJLLL);
        this.LJLLL = null;
        this.LIZJ.destroy();
        this.LJLJJL.destroy();
        if (this.LJLI != null && getRecorderModelControl() != null) {
            getRecorderModelControl().LIZ();
        }
        synchronized (this.LJFF) {
            if (this.LJ.LJFF != 0) {
                this.LJ.LJFF = 0;
                int iLJJIIJ = this.LIZIZ.LJJIIJ(this.LJLIIL);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("releaseInternalRecorder ret: ");
                sb.append(iLJJIIJ);
                sb.append(", enableFixRenderFrameAsync=");
                sb.append(this.LJLIIL);
                C1765120vvP.LJI("TERecorder", StringBuilderCache.release(sb));
            }
        }
        IVERecorderBusiness iVERecorderBusiness = this.LJLI;
        if (iVERecorderBusiness != null) {
            iVERecorderBusiness.release();
        }
        this.LJIILL = null;
        this.LJIIL = null;
        this.LJIILLIIL = null;
        this.LJIJ = null;
        C1762960vrv c1762960vrv = this.LIZ;
        if (c1762960vrv != null) {
            MessageCenter.removeListener(c1762960vrv);
            List<InterfaceC1762840vrj> list = c1762960vrv.c;
            if (list != null) {
                ((CopyOnWriteArrayList) list).clear();
            }
            List<InterfaceC1763560vst> list2 = c1762960vrv.i;
            if (list2 != null) {
                ((CopyOnWriteArrayList) list2).clear();
            }
        }
        VEAudioCapture vEAudioCapture = this.mVEAudioCapture;
        if (vEAudioCapture != null) {
            vEAudioCapture.clean();
        }
        TEAudioDataInterface tEAudioDataInterface = this.LJJJIL;
        if (tEAudioDataInterface != null) {
            tEAudioDataInterface.release();
        }
        TECallbackClient tECallbackClient = this.LJIIJ;
        if (tECallbackClient != null) {
            tECallbackClient.setLensCallback(null);
        }
        InterfaceC1763600vsx interfaceC1763600vsx = this.recordScanControl;
        if (interfaceC1763600vsx != null) {
            ((C1762130vqa) interfaceC1763600vsx).LIZIZ(null);
        }
        super.onDestroy();
        C1763970vtY.LJIIIZ(0);
    }

    @Override // X.AbstractC1762040vqR
    public final C0R95 getRecordDraft() {
        C0R95 c0r95;
        TEBundle tEBundleObtain = TEBundle.obtain();
        this.LIZIZ.LJIIIIZZ("GetVideoClips", tEBundleObtain);
        long j = tEBundleObtain.getLong("Count");
        if (j > 0) {
            c0r95 = new C0R95();
            int[] intArray = tEBundleObtain.getIntArray("Durations");
            c0r95.LIZ = Arrays.asList(tEBundleObtain.getStringArray("Paths"));
            c0r95.LIZJ = new LinkedList();
            for (int i : intArray) {
                c0r95.LIZJ.add(Integer.valueOf(i));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getRecordDraft: video duration = ");
                sb.append(i);
                C1765120vvP.LJI("TERecorder", StringBuilderCache.release(sb));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getRecordDraft: videoPaths = ");
            sb2.append(c0r95.LIZ.toString());
            C1765120vvP.LJI("TERecorder", StringBuilderCache.release(sb2));
        } else {
            c0r95 = null;
        }
        TEBundle tEBundleObtain2 = TEBundle.obtain();
        this.LIZIZ.LJIIIIZZ("GetAudioClips", tEBundleObtain2);
        long j2 = tEBundleObtain2.getLong("Count");
        if (j2 > 0) {
            if (j > 0 && j2 != j) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("invalid count: audio count = ");
                sb3.append(j2);
                sb3.append(", video count = ");
                sb3.append(j);
                C1765120vvP.LJIIIIZZ("TERecorder", StringBuilderCache.release(sb3));
                return c0r95;
            }
            if (c0r95 == null) {
                c0r95 = new C0R95();
                for (int i2 : tEBundleObtain.getIntArray("Durations")) {
                    c0r95.LIZJ.add(Integer.valueOf(i2));
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("getRecordDraft: audio duration = ");
                    sb4.append(i2);
                    C1765120vvP.LJI("TERecorder", StringBuilderCache.release(sb4));
                }
            }
            c0r95.LIZIZ = Arrays.asList(tEBundleObtain2.getStringArray("Paths"));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("getRecordDraft: audioPaths = ");
            sb5.append(c0r95.LIZIZ);
            C1765120vvP.LJI("TERecorder", StringBuilderCache.release(sb5));
        }
        tEBundleObtain2.recycle();
        tEBundleObtain.recycle();
        return c0r95;
    }

    @Override // X.AbstractC1762040vqR
    public final void enableDuetMicRecord(boolean z) {
        enableAudio(z);
    }

    @Override // X.AbstractC1762040vqR
    public final void setCaptureMirror(int i) {
        this.LJJZZIII = i;
    }

    @Override // X.AbstractC1762040vqR
    public final void stopRecordAsync(VEListener.VECallListener vECallListener) {
        stopRecord(vECallListener);
    }

    @Override // X.AbstractC1762040vqR
    public final void useMusic(boolean z) {
        this.LJIIJJI = z;
    }

    @Override // X.AbstractC1762040vqR
    public final int changeSurface(Surface surface) {
        return changeSurface(surface, 0, 0);
    }

    @Override // X.AbstractC1762040vqR
    public final void disableRender(boolean z) {
        if (z) {
            changeSurface(null);
        }
    }

    @Override // X.AbstractC1762040vqR
    public final void enableAudioRecorder(boolean z) {
        enableAudioRecorder(z, null);
    }

    @Override // X.AbstractC1762040vqR
    public final void enableFirstFrameBypassEffectFrame(boolean z) {
        this.LIZIZ.LJJIJIIJI("EnableFirstFrameBypassEffect", z);
    }

    @Override // X.AbstractC1762040vqR
    public final void enableFollowingShotWindowLoopPlayWhenRecord(boolean z) {
        this.LIZIZ.LJJIJIIJI("enableFollowingShotWindowLoopPlayWhenRecord", z);
    }

    @Override // X.AbstractC1762040vqR
    public final void enableTimestampCallback(boolean z) {
        this.LIZIZ.LJJIJIIJI("EnableTimestampCallback", z);
    }

    @Override // X.AbstractC1762040vqR
    public final HashMap<String, EventTrace> getEventTraceByScene(String str) {
        return this.LIZIZ.LJIIJJI(str);
    }

    @Override // X.AbstractC1762040vqR
    public final void initReact(VEReactSettings vEReactSettings) {
        super.initReact(vEReactSettings);
        setCameraFirstFrameOptimize(false);
    }

    @Override // X.AbstractC1762040vqR
    public final void regEffectAlgorithmCallback(InterfaceC1761630vpm interfaceC1761630vpm) {
        LJFF();
    }

    @Override // X.AbstractC1762040vqR
    public final void runTask(Runnable runnable) {
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // X.AbstractC1762040vqR
    public final void setDeviceRotation(float[] fArr) {
        setDeviceRotation(fArr, -1.0d);
    }

    @Override // X.AbstractC1762040vqR
    public final void setDisplayParamsListener(InterfaceC1763740vtB interfaceC1763740vtB) {
        this.LJIIJ.setDisplayParamsListener(null);
    }

    @Override // X.AbstractC1762040vqR
    public final void setEnableDuetV2(boolean z) {
        C1765120vvP.LIZJ("TERecorder", "setEnableDuetV2 is not supported");
    }

    @Override // X.AbstractC1762040vqR
    public final int setFaceMakeUp(String str) {
        return setFaceMakeUp(str, -1.0f, -1.0f);
    }

    @Override // X.AbstractC1762040vqR
    public final void setOnPreviewDataCallbackListener(InterfaceC1761610vpk interfaceC1761610vpk) {
        super.setOnPreviewDataCallbackListener(null);
    }

    @Override // X.AbstractC1762040vqR
    public final void setRecordMaxDuration(long j) {
        this.LIZIZ.LJJJIL("RecordMaxDuration", j);
    }

    @Override // X.AbstractC1762040vqR
    public final void setRecordMode(int i) {
        this.LIZIZ.LJJJI("RecordMode", i);
    }

    @Override // X.AbstractC1762040vqR
    public final void setSpeed(float f) {
        this.LIZIZ.LJJIZ("Speed", f);
    }

    @Override // X.AbstractC1762040vqR
    public final void setSwapReactionRegion(boolean z) {
        C1765120vvP.LJI("TERecorder", "setSwapReactionRegion");
    }

    @Override // X.AbstractC1762040vqR
    public final void startCameraPreview(ICameraPreview iCameraPreview) {
        startCameraPreview(iCameraPreview, true);
    }

    @Override // X.AbstractC1762040vqR
    public final void startShaderZoom(float f) {
        this.LIZIZ.LJJIZ("setShaderZoom", f);
    }

    @Override // X.AbstractC1762040vqR
    public final void stopFollowShowRender(boolean z) {
        this.LIZIZ.LJJLI(z);
    }

    @Override // X.AbstractC1762040vqR
    public final void stopPreviewAsync(VEListener.VECallListener vECallListener) {
        this.LJIJJ = vECallListener;
        stopPreview(true);
    }

    @Override // X.AbstractC1762040vqR
    public final void stopRender(boolean z) {
        this.LIZIZ.LJJLIIIJL(z);
    }

    @Override // X.AbstractC1762040vqR
    public final boolean changePreviewSize(VESize vESize) {
        ICameraCapture iCameraCapture = this.LJI;
        if (iCameraCapture == null) {
            return false;
        }
        return iCameraCapture.LLILL(vESize);
    }

    @Override // X.AbstractC1762040vqR
    public final void enablePreviewPureColorFakeFrame(boolean z) {
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setBool("camera_preview_pure_color_fake_frame", z);
        this.LIZIZ.LJJIJIIJIL("camera_preview_pure_color_fake_frame", tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final void enableRecordBGMToMp4(boolean z) {
        this.LJ.LJJIII = z;
        this.LIZIZ.LJJIJIIJI("EnableRecordBGM", z);
    }

    @Override // X.AbstractC1762040vqR
    public final void enableSceneRecognition(boolean z) {
        getClass();
        C1765120vvP.LIZ("VEEffect", "Not supported yet.");
    }

    @Override // X.AbstractC1762040vqR
    public final void enableSkeletonDetect(boolean z) {
        getClass();
        C1765120vvP.LIZ("VEEffect", "Not supported yet.");
    }

    @Override // X.AbstractC1762040vqR
    public final void enableStickerRecognition(boolean z) {
        getClass();
        C1765120vvP.LIZ("VEEffect", "Not supported yet.");
    }

    @Override // X.AbstractC1762040vqR
    public final int flush(int i) {
        return this.LIZIZ.LJJJI("flushMotionPhoto", i);
    }

    @Override // X.AbstractC1762040vqR
    public final void forceVEPermanceRunOnceNow(Boolean bool) {
        this.LIZIZ.LJII(bool.booleanValue());
    }

    @Override // X.AbstractC1762040vqR
    public final void handleEffectAudioPlay(boolean z) {
        getClass();
        C1765120vvP.LIZ("VEEffect", "Not supported yet.");
    }

    @Override // X.AbstractC1762040vqR
    public final void initHDRNetDetectExtParam(C1761820vq5 c1761820vq5) {
        getClass();
        C1765120vvP.LIZ("VEEffect", "Not supported yet.");
    }

    @Override // X.AbstractC1762040vqR
    public final void initHandDetectExtParam(C1761830vq6 c1761830vq6) {
        getClass();
        C1765120vvP.LIZ("VEEffect", "Not supported yet.");
    }

    @Override // X.AbstractC1762040vqR
    public final void recoverCherEffect(VECherEffectParam vECherEffectParam) {
        getClass();
        C1765120vvP.LIZ("VEEffect", "Not supported yet.");
    }

    @Override // X.AbstractC1762040vqR
    public final void releaseGPUResourcesAsync(VEListener.VECallListener vECallListener) {
        this.LJJII = vECallListener;
        int iLJJIIJZLJL = this.LIZIZ.LJJIIJZLJL(true);
        if (iLJJIIJZLJL != 0) {
            vECallListener.onDone(iLJJIIJZLJL);
        }
    }

    @Override // X.AbstractC1762040vqR
    public final float rotateReactionWindow(float f) {
        C1765120vvP.LJI("TERecorder", "rotateReactionWindow");
        return 0.0f;
    }

    @Override // X.AbstractC1762040vqR
    public final void setCameraStateListener(VEListener.VECameraStateExtListener vECameraStateExtListener) {
        super.setCameraStateListener(vECameraStateExtListener);
        ICameraCapture iCameraCapture = this.LJI;
        if (iCameraCapture != null) {
            iCameraCapture.setCameraStateListener(vECameraStateExtListener);
        }
    }

    @Override // X.AbstractC1762040vqR
    public final void setCameraZoomListener(VERecorder.VECameraZoomListener vECameraZoomListener) {
        super.setCameraZoomListener(vECameraZoomListener);
        ICameraCapture iCameraCapture = this.LJI;
        if (iCameraCapture != null) {
            iCameraCapture.setZoomListener(vECameraZoomListener);
        }
    }

    @Override // X.AbstractC1762040vqR
    public final void setDLEEnable(boolean z) {
        getClass();
        C1765120vvP.LIZ("VEEffect", "Not supported yet.");
    }

    @Override // X.AbstractC1762040vqR
    public final int setEffectMaxMemoryCache(int i) {
        getClass();
        C1765120vvP.LIZ("VEEffect", "Not supported yet.");
        return -200;
    }

    @Override // X.AbstractC1762040vqR
    public final void setEffectMessageListener(MessageCenter.Listener listener) {
        this.LIZ.b = listener;
        C1765120vvP.LIZ("VEEffect", "Not supported yet.");
    }

    @Override // X.AbstractC1762040vqR
    public final int setEnableEarBack(boolean z) {
        this.mEnableEarBack = z;
        return this.LIZIZ.LJJIJIIJI("EarBack", z);
    }

    @Override // X.AbstractC1762040vqR
    public final void setExposureCompensation(int i) {
        ICameraCapture iCameraCapture = this.LJI;
        if (iCameraCapture == null) {
            return;
        }
        iCameraCapture.setExposureCompensation(i);
    }

    @Override // X.AbstractC1762040vqR
    public final boolean setExtPreviewDataSurface(Surface surface) {
        if (this.LIZIZ.LJJIL(surface) == 0) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1762040vqR
    public final void setFocus(VEFocusSettings vEFocusSettings) {
        ICameraCapture iCameraCapture = this.LJI;
        if (iCameraCapture != null) {
            iCameraCapture.focusAtPoint(vEFocusSettings);
        } else {
            C1765120vvP.LJIIIIZZ("TERecorder", "no Camera capture to setFocus");
        }
    }

    @Override // X.AbstractC1762040vqR
    public final void setFrameEffectCallback(InterfaceC1761640vpn interfaceC1761640vpn) {
        this.LJIIJ.setFrameEffectCallback(new NativeCallbacks.IFrameEffectCallback() { // from class: X.0vsQ
            @Override // com.ss.android.ttve.nativePort.NativeCallbacks.IFrameEffectCallback
            public final void onResult(long j) {
                throw null;
            }
        });
    }

    @Override // X.AbstractC1762040vqR
    public final int setMultiCamMode(VEMulticamMode vEMulticamMode) {
        this.mMulticamEffectMode = vEMulticamMode;
        return this.LIZIZ.LJJJJIZL(vEMulticamMode, false);
    }

    @Override // X.AbstractC1762040vqR
    public final int setMultiCamModeAsync(VEMulticamMode vEMulticamMode) {
        this.mMulticamEffectMode = vEMulticamMode;
        return this.LIZIZ.LJJJJIZL(vEMulticamMode, true);
    }

    @Override // X.AbstractC1762040vqR
    public final void setOnErrorListener(VECommonCallback vECommonCallback) {
        C1765120vvP.LJI("TERecorder", "setOnErrorListener...");
        this.LJIILL = vECommonCallback;
    }

    @Override // X.AbstractC1762040vqR
    public final int setRecordPrepareTime(long j) {
        return this.LIZIZ.LJJJIL("RecordPrepareTime", j);
    }

    @Override // X.AbstractC1762040vqR
    public final void setSATZoomListener(C0RM2 c0rm2) {
        super.setSATZoomListener(c0rm2);
        ICameraCapture iCameraCapture = this.LJI;
        if (iCameraCapture != null) {
            iCameraCapture.LLIIZ(c0rm2);
        }
    }

    @Override // X.AbstractC1762040vqR
    public final void setShaderZoomListener(InterfaceC1761560vpf interfaceC1761560vpf) {
        super.setShaderZoomListener(null);
        ICameraCapture iCameraCapture = this.LJI;
        if (iCameraCapture != null) {
            iCameraCapture.LJIIJJI();
        }
    }

    @Override // X.AbstractC1762040vqR
    public final boolean setSharedTextureStatus(boolean z) {
        getClass();
        C1765120vvP.LIZ("VEEffect", "Not supported yet.");
        return false;
    }

    @Override // X.AbstractC1762040vqR
    public final void setWaterMark(VEWatermarkParam vEWatermarkParam) {
        super.setWaterMark(vEWatermarkParam);
        this.LIZIZ.LJJJJLL(vEWatermarkParam);
    }

    @Override // X.AbstractC1762040vqR
    public final int startRecord(float f) {
        return LJIJI("", f, "", false);
    }

    @Override // X.AbstractC1762040vqR
    public final void startZoom(float f) {
        ICameraCapture iCameraCapture = this.LJI;
        if (iCameraCapture == null) {
            return;
        }
        iCameraCapture.startZoom(f);
    }

    @Override // X.AbstractC1762040vqR
    public final int switchCameraMode(int i) {
        ICameraCapture iCameraCapture = this.LJI;
        if (iCameraCapture == null) {
            return -1;
        }
        return iCameraCapture.LJII(i);
    }

    @Override // X.AbstractC1762040vqR
    public final void switchFlashMode(VECameraSettings.CAMERA_FLASH_MODE camera_flash_mode) {
        ICameraCapture iCameraCapture = this.LJI;
        if (iCameraCapture != null) {
            iCameraCapture.LJIIIZ(camera_flash_mode);
        } else {
            C1765120vvP.LJIIIIZZ("TERecorder", "No Camera capture to switchFlashMode");
        }
    }

    @Override // X.AbstractC1762040vqR
    public final void switchTorch(boolean z) {
        ICameraCapture iCameraCapture = this.LJI;
        if (iCameraCapture != null) {
            iCameraCapture.switchTorch(z);
        } else {
            C1765120vvP.LJIIIIZZ("TERecorder", "No Camera capture to switchTorch");
        }
    }

    public final void LJIJ(Surface surface) {
        if (this.mIsBindingViewMode) {
            ((ReentrantLock) this.LJJLIIIJJIZ).lock();
            this.LJJLIL = surface;
            this.LJJLIIIJL.signalAll();
            ((ReentrantLock) this.LJJLIIIJJIZ).unlock();
            return;
        }
        this.LJJLIL = surface;
    }

    @Override // X.AbstractC1762040vqR
    public final void addDataSource(VEDataSource vEDataSource) {
        if (vEDataSource instanceof C629780OgH) {
            if (this.LIZLLL == null) {
                this.LIZLLL = new TEVideoDataInterface(this.LIZIZ.LJIJI());
            }
            vEDataSource.getClass();
            throw null;
        }
    }

    @Override // X.AbstractC1762040vqR
    public final void attachCameraCapture(ICameraCapture iCameraCapture) {
        if (this.mIsBindingViewMode) {
            ((ReentrantLock) this.LJJLIIIIJ).lock();
            this.LJI = iCameraCapture;
            this.LJJLIIIJ.signalAll();
            ((ReentrantLock) this.LJJLIIIIJ).unlock();
            return;
        }
        this.LJI = iCameraCapture;
    }

    @Override // X.AbstractC1762040vqR
    public final void changeVideoEncodeSettings(VEVideoEncodeSettings vEVideoEncodeSettings) {
        this.mVideoEncodeSettings = vEVideoEncodeSettings;
        LIZ(vEVideoEncodeSettings);
        TERecorderInterface tERecorderInterface = this.LIZIZ;
        tERecorderInterface.getClass();
        tERecorderInterface.LJJIJIIJIL("VideoEncode", C1759740vmj.LJ(vEVideoEncodeSettings));
    }

    @Override // X.AbstractC1762040vqR
    public final void enable34To916RatioForEffectRender(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enable34To916RatioForEffectRender : ");
        sb.append(z);
        C1765120vvP.LJI("TERecorder", StringBuilderCache.release(sb));
        this.LIZIZ.LJJIJIIJI("Enable34To916RatioForEffectRender", z);
    }

    @Override // X.AbstractC1762040vqR
    public final void enableAudio(boolean z) {
        TERecorderContext.MicConfig micConfig;
        TERecorderContext tERecorderContext = this.LJ;
        if (z) {
            micConfig = TERecorderContext.MicConfig.ENABLE;
        } else {
            micConfig = TERecorderContext.MicConfig.DISABLE;
        }
        tERecorderContext.LJJIIJZLJL = micConfig;
        this.LIZIZ.LJJJI("RecordMicConfig", micConfig.ordinal());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0vsv] */
    @Override // X.AbstractC1762040vqR
    public final void enableAudioPlayGlitchMetrics(boolean z) {
        this.LJLJJI = new Object() { // from class: X.0vsv
        };
        System.currentTimeMillis();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setBool("enableAudioGlitchMetrics", z);
        this.LIZIZ.LJJIJIIJIL("enableAudioGlitchMetrics", tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final void enableEffectAmazing(boolean z) {
        super.enableEffectAmazing(z);
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 30);
        tEBundleObtain.setBool("useAmazing", z);
        c1762960vrv.a.callEffectInterface(tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final void enableFaceBeautifyDetect(int i) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 43);
        tEBundleObtain.setInt("position", i);
        c1762960vrv.a.callEffectInterface(tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final void enableRecordingMp4(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableRecordingMp4... value is ");
        sb.append(z);
        C1765120vvP.LJI("TERecorder", StringBuilderCache.release(sb));
        this.LIZIZ.LJJIJIIJI("RecordingMp4", z);
    }

    @Override // X.AbstractC1762040vqR
    public final void enableWaterMark(boolean z) {
        super.enableWaterMark(z);
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setBool("EnableWaterMark", z);
        this.LIZIZ.LJJIJIIJIL("EnableWaterMark", tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final int exportResource(String str) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 53);
        tEBundleObtain.setString("Path", str);
        return c1762960vrv.a.callEffectInterface(tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final void initFaceBeautifyDetectExtParam(VEFaceBeautifyDetectExtParam vEFaceBeautifyDetectExtParam) {
        getClass();
        TEBundle.obtain().setInt("effectInterfaceName", 44);
        throw null;
    }

    @Override // X.AbstractC1762040vqR
    public final void initFaceBeautyDetectExtParam(C1761810vq4 c1761810vq4) {
        getClass();
        TEBundle.obtain().setInt("effectInterfaceName", 64);
        throw null;
    }

    @Override // X.AbstractC1762040vqR
    public final void initFaceDetectExtParam(C1759760vml c1759760vml) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        c1759760vml.setAlgorithmType(0);
        c1759760vml.setForInit(true);
        c1762960vrv.LIZ(c1759760vml, -1, -1, 0);
    }

    @Override // X.AbstractC1762040vqR
    public final void pauseEffectAudio(boolean z) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 27);
        tEBundleObtain.setBool("effectaudio", z);
        c1762960vrv.a.callEffectInterface(tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final void pauseRenderAsync(VEListener.VECallListener vECallListener) {
        VEConfigCenter.getInstance().getValue("ve_titan_release_gpu_resource", false).booleanValue();
        this.LJJI = vECallListener;
        int iLJJIFFI = this.LIZIZ.LJJIFFI();
        if (iLJJIFFI != 0 && vECallListener != null) {
            vECallListener.onDone(iLJJIFFI);
        }
    }

    @Override // X.AbstractC1762040vqR
    public final void renderFrame(String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options);
        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile == null) {
            C1766350vxO.LIZIZ("TERecorder", "error picture");
        } else {
            renderFrame(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, options.outWidth, options.outHeight, false, null);
        }
    }

    @Override // X.AbstractC1762040vqR
    public final void resetEffectETData(int i) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 57);
        tEBundleObtain.setInt("etType", i);
        c1762960vrv.a.callEffectInterface(tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final int setAgeMakeupState(boolean z) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 63);
        tEBundleObtain.setBool("AgeMakeupState", z);
        return c1762960vrv.a.callEffectInterface(tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final void setBgmMute(boolean z) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 41);
        tEBundleObtain.setBool("setBgmMute", z);
        c1762960vrv.a.callEffectInterface(tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final void setClientState(int i) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 65);
        tEBundleObtain.setInt("ClientState", i);
        c1762960vrv.a.callEffectInterface(tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final void setCommonCallback(VECommonCallback vECommonCallback) {
        C1765120vvP.LJI("TERecorder", "setCommonCallback...");
        synchronized (this.LJIILJJIL) {
            this.LJIIL = vECommonCallback;
        }
    }

    @Override // X.AbstractC1762040vqR
    public final void setDeviceRotation(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current device rotation : ");
        sb.append(i);
        C1765120vvP.LJI("TERecorder", StringBuilderCache.release(sb));
        this.LIZIZ.LJJJI("currentDeviceRotation", i);
    }

    @Override // X.AbstractC1762040vqR
    public final void setDisplayBlendFrameParam(C1763720vt9 c1763720vt9) {
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setBool("enableDisplayBlendFrame", false);
        this.LIZIZ.LJJIJIIJIL("setDisplayBlendFrameParam", tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final void setDuetVideoCompleteCallback(Runnable runnable) {
        synchronized (this.LJJIZ) {
            InterfaceC1762730vrY interfaceC1762730vrY = this.LJJIL;
            if (interfaceC1762730vrY != null && (interfaceC1762730vrY instanceof C1761960vqJ)) {
                ((C1761960vqJ) interfaceC1762730vrY).LJIIJ(runnable);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0vqq, X.0vrj] */
    @Override // X.AbstractC1762040vqR
    public final void setFocusWithFaceDetect(VEFocusSettings vEFocusSettings) {
        this.LJLLILLLL = true;
        this.LJLLJ = 3;
        this.LJLLLL = vEFocusSettings;
        if (this.LJLLL == null) {
            ?? r0 = new InterfaceC1762840vrj() { // from class: X.0vqq
                @Override // X.InterfaceC1762840vrj
                public final void LIZ(VEFaceAttributeInfo vEFaceAttributeInfo, VEFaceDetectInfo vEFaceDetectInfo) {
                    TERecorder tERecorder = this.LIZ;
                    if (!tERecorder.LJLLILLLL) {
                        return;
                    }
                    int i = tERecorder.LJLLJ;
                    if (i != 0) {
                        tERecorder.LJLLJ = i - 1;
                        return;
                    }
                    if (vEFaceDetectInfo != null && vEFaceDetectInfo.getInfo() != null) {
                        int iCenterX = vEFaceDetectInfo.getInfo()[0].LIZ.centerX();
                        int iCenterY = vEFaceDetectInfo.getInfo()[0].LIZ.centerY();
                        this.LIZ.getRenderView().getClass();
                        float f = 0;
                        double d = iCenterY * 1.0d;
                        this.LIZ.getRenderView().getClass();
                        this.LIZ.LJLLLL.setX((int) (((float) ((iCenterX * 1.0d) / r5.LJJZZI.width)) * f));
                        this.LIZ.LJLLLL.setY((int) (((float) (d / r6.LJJZZI.height)) * f));
                        this.LIZ.LJLLLL.setFromUser(false);
                        TERecorder tERecorder2 = this.LIZ;
                        tERecorder2.setFocus(tERecorder2.LJLLLL);
                        this.LIZ.LJLLLL.getCameraFaceFocusPoint();
                    } else {
                        this.LIZ.getRenderView().getClass();
                        this.LIZ.getRenderView().getClass();
                        int i2 = (int) (0 / 2.0f);
                        this.LIZ.LJLLLL.setX(i2);
                        this.LIZ.LJLLLL.setY(i2);
                        this.LIZ.LJLLLL.setFromUser(false);
                        TERecorder tERecorder3 = this.LIZ;
                        tERecorder3.setFocus(tERecorder3.LJLLLL);
                        this.LIZ.LJLLLL.getCameraFaceFocusPoint();
                    }
                    this.LIZ.LJLLILLLL = false;
                }
            };
            this.LJLLL = r0;
            regFaceInfoCallback(r0);
        }
    }

    @Override // X.AbstractC1762040vqR
    public final void setFollowShotDisplayDegree(int i) {
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("FollowShotDegree", i);
        this.LIZIZ.LJJIJIIJIL("SetFollowShotDegree", tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final void setOnInfoListener(VECommonCallback vECommonCallback) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setOnInfoListener=");
        sb.append(vECommonCallback);
        C1765120vvP.LJI("TERecorder", StringBuilderCache.release(sb));
        this.LJIILLIIL = vECommonCallback;
        if (vECommonCallback != null) {
            z = true;
        } else {
            z = false;
        }
        enableTimestampCallback(z);
    }

    @Override // X.AbstractC1762040vqR
    public final void setVideoBgSpeed(double d) {
        synchronized (this.LJJIZ) {
            InterfaceC1762730vrY interfaceC1762730vrY = this.LJJIL;
            if (interfaceC1762730vrY != null && (interfaceC1762730vrY instanceof C1761980vqL)) {
                ((C1761980vqL) interfaceC1762730vrY).LJIILLIIL((float) d);
            }
        }
    }

    @Override // X.AbstractC1762040vqR
    public final int slamNotifyHideKeyBoard(boolean z) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 101);
        tEBundleObtain.setBool("isFinished", z);
        return c1762960vrv.a.callEffectInterface(tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final int slamSetLanguage(String str) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 102);
        tEBundleObtain.setString("Language", str);
        return c1762960vrv.a.callEffectInterface(tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final void startRenderAsync(VEListener.VECallListener vECallListener) {
        VEConfigCenter.getInstance().getValue("ve_titan_release_gpu_resource", false).booleanValue();
        this.LJJIFFI = vECallListener;
        int iLJJJZ = this.LIZIZ.LJJJZ();
        if (iLJJJZ != 0 && vECallListener != null) {
            vECallListener.onDone(iLJJJZ);
        }
    }

    @Override // X.AbstractC1762040vqR
    public final void stopAudioRecorder(Object obj) {
        this.LJ.LJIILL = false;
        this.LIZIZ.LJJIJIIJI("AudioCapturingForSomeScenes", false);
        VEAudioCapture vEAudioCapture = this.mVEAudioCapture;
        if (vEAudioCapture != null) {
            vEAudioCapture.stop(obj);
        }
        this.LJLL = null;
    }

    @Override // X.AbstractC1762040vqR
    public final int stopPrePlay(VEListener.VECallListener vECallListener) {
        this.LJLILLLLZI = true;
        C1761490vpY c1761490vpY = new C1761480vpX().LIZ;
        c1761490vpY.LIZ = false;
        return stopPrePlay(vECallListener, c1761490vpY);
    }

    @Override // X.AbstractC1762040vqR
    public final int stopRecord(VEListener.VECallListener vECallListener) {
        this.LJIJ = vECallListener;
        int iStopRecord = stopRecord();
        if (iStopRecord != 0 && vECallListener != null && !this.LJJJJIZL) {
            vECallListener.onDone(iStopRecord);
        }
        return iStopRecord;
    }

    @Override // X.AbstractC1762040vqR
    public final void updateDuetLayout(VEDuetLayout vEDuetLayout) {
        InterfaceC1762730vrY interfaceC1762730vrY;
        TERecorderInterface tERecorderInterface = this.LIZIZ;
        if (tERecorderInterface != null && (interfaceC1762730vrY = this.LJJIL) != null && (interfaceC1762730vrY instanceof C1761960vqJ)) {
            tERecorderInterface.LJJJI("DuetLayout", vEDuetLayout.ordinal());
        }
        VEDuetSettings vEDuetSettings = this.mVEDuetSettings;
        if (vEDuetSettings != null) {
            vEDuetSettings.setDuetLayout(vEDuetLayout);
        }
    }

    public void LJ(float f) {
        if (this.LJ.LJIIZILJ && !this.LJIIIIZZ.isEnableRenderLayer()) {
            VEAudioSpeedFilterParam vEAudioSpeedFilterParam = new VEAudioSpeedFilterParam();
            vEAudioSpeedFilterParam.a = f;
            int i = this.LJJIJ;
            if (i < 0) {
                this.LJJIJ = addTrackFilter(1, 0, vEAudioSpeedFilterParam, 0, -1);
            } else {
                updateTrackFilterParam(i, vEAudioSpeedFilterParam);
            }
        }
    }

    public final void LJI(boolean z) {
        ICameraPreview iCameraPreview;
        if (this.LJLIL && (iCameraPreview = this.LJII) != null) {
            VECameraSettings vECameraSettingsLIZ = iCameraPreview.LIZ();
            if (vECameraSettingsLIZ != null) {
                vECameraSettingsLIZ.setEnableStopRepeatingBeforeCapture(z);
            }
            TECameraSettings cameraParams = this.LJII.getCameraParams();
            if (cameraParams != null) {
                if (z) {
                    cameraParams.V2 = VEConfigCenter.getInstance().getValue("ve_enable_stop_cam_repeating_before_capture", false).booleanValue();
                } else {
                    cameraParams.V2 = false;
                }
            }
        }
    }

    @Override // X.AbstractC1762040vqR
    public final void addCommonCallback(VECommonCallback vECommonCallback) {
        if (vECommonCallback == null) {
            C1765120vvP.LIZJ("TERecorder", "VECommonCallback is null...");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addCommonCallback: ");
        sb.append(vECommonCallback.hashCode());
        C1765120vvP.LJI("TERecorder", StringBuilderCache.release(sb));
        synchronized (this.LJIILJJIL) {
            if (!((ArrayList) this.LJIILIIL).contains(vECommonCallback)) {
                ((ArrayList) this.LJIILIIL).add(vECommonCallback);
            }
        }
    }

    @Override // X.AbstractC1762040vqR
    public final void changeCamera(VECameraSettings.CAMERA_FACING_ID camera_facing_id) {
        ICameraCapture iCameraCapture = this.LJI;
        if (iCameraCapture != null) {
            iCameraCapture.LJIIIIZZ(camera_facing_id);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No Camera capture to changeCamera(");
        sb.append(camera_facing_id);
        sb.append(")");
        C1765120vvP.LJIIIIZZ("TERecorder", StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC1762040vqR
    public final int deleteFrag(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deleteRecordedFrag... index: ");
        sb.append(i);
        C1765120vvP.LJI("TERecorder", StringBuilderCache.release(sb));
        if (i < 0) {
            C1765120vvP.LJIIIIZZ("TERecorder", "deleteRecordedFrag... index less than zero!");
            return -100;
        }
        return this.LIZIZ.LJ(i);
    }

    @Override // X.AbstractC1762040vqR
    public final void deleteLastFrag(VEListener.VECallListener vECallListener) {
        this.LJJ = vECallListener;
        int iLJFF = this.LIZIZ.LJFF(true);
        synchronized (this.LJJIZ) {
            if (iLJFF == 0) {
                InterfaceC1762730vrY interfaceC1762730vrY = this.LJJIL;
                if (interfaceC1762730vrY != null) {
                    interfaceC1762730vrY.LJFF();
                }
            }
        }
        if (iLJFF != 0) {
            this.LJJ.onDone(iLJFF);
            this.LJJ = null;
        }
    }

    @Override // X.AbstractC1762040vqR
    public final void enableEffect(boolean z) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 23);
        tEBundleObtain.setInt("effectEngineType", VEEffect.TEEffectEngineType.normal.ordinal());
        tEBundleObtain.setBool("enableEffect", z);
        tEBundleObtain.setBool("needPassToPostProcess", true);
        c1762960vrv.a.callEffectInterface(tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final void enableFaceExtInfo(int i) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 10);
        tEBundleObtain.setInt("FlagType", VEEffect.TEFlagType.faceExtFlag.ordinal());
        tEBundleObtain.setInt("flag", i);
        c1762960vrv.a.callEffectInterface(tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final void enableRecordFlip(boolean z) {
        if (z) {
            VEVideoEncodeSettings.Builder builder = new VEVideoEncodeSettings.Builder(1, this.mVideoEncodeSettings);
            builder.setMirrorMode(VEVideoEncodeSettings.VEVideoEncodeMirrorMode.X_MIRROR);
            VEVideoEncodeSettings vEVideoEncodeSettingsBuild = builder.build();
            TERecorderInterface tERecorderInterface = this.LIZIZ;
            tERecorderInterface.getClass();
            tERecorderInterface.LJJIJIIJIL("VideoEncode", C1759740vmj.LJ(vEVideoEncodeSettingsBuild));
        }
    }

    @Override // X.AbstractC1762040vqR
    public final boolean fetchDistortionInfo(InterfaceC1761620vpl interfaceC1761620vpl) {
        this.LJIIJ.setDistortionInfoCallback(new NativeCallbacks.VEDistortionInfoCallback() { // from class: X.0vsT
            @Override // com.ss.android.ttve.nativePort.NativeCallbacks.VEDistortionInfoCallback
            public final void onResult(String str, String str2) {
            }
        });
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setString("operation", "fetchDistortionInfo");
        int iLJJIJIIJIL = this.LIZIZ.LJJIJIIJIL("OperateStyleAudio", tEBundleObtain);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchDistortionInfo, ret = ");
        sb.append(iLJJIJIIJIL);
        C1765120vvP.LJI("TERecorder", StringBuilderCache.release(sb));
        if (iLJJIJIIJIL == 0) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1762040vqR
    public final int getDuetAVTrackIndex(int i) {
        synchronized (this.LJJIZ) {
            InterfaceC1762730vrY interfaceC1762730vrY = this.LJJIL;
            if (interfaceC1762730vrY != null && (interfaceC1762730vrY instanceof C1761960vqJ)) {
                if (i == 0) {
                    return ((C1761960vqJ) interfaceC1762730vrY).LJII;
                }
                if (i == 1) {
                    return ((C1761960vqJ) interfaceC1762730vrY).LJI;
                }
            }
            return -1;
        }
    }

    @Override // X.AbstractC1762040vqR
    public final float getFilterIntensity(String str) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 5);
        tEBundleObtain.setInt("effectEngineType", VEEffect.TEEffectEngineType.normal.ordinal());
        tEBundleObtain.setString("filterPath", str);
        TEBundle tEBundleObtain2 = TEBundle.obtain();
        c1762960vrv.a.callEffectInterfaceWithResult(tEBundleObtain, tEBundleObtain2);
        float f = tEBundleObtain2.getFloat("filterIntensity");
        tEBundleObtain2.recycle();
        return f;
    }

    @Override // X.AbstractC1762040vqR
    public final VEFrame getFrameByConfig(C1762930vrs c1762930vrs) {
        if (c1762930vrs.LIZ == 1) {
            C1762960vrv c1762960vrv = this.LIZ;
            String str = c1762930vrs.LIZIZ;
            c1762960vrv.getClass();
            TEBundle tEBundleObtain = TEBundle.obtain();
            tEBundleObtain.setInt("effectInterfaceName", 25);
            tEBundleObtain.setInt("effectEngineType", VEEffect.TEEffectEngineType.normal.ordinal());
            tEBundleObtain.setString("FrameKey", str);
            return (VEFrame) c1762960vrv.a.callEffectInterfaceWithResult(tEBundleObtain);
        }
        return null;
    }

    @Override // X.AbstractC1762040vqR
    public final String getResourceMultiViewTag(String str) {
        String string;
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 33);
        tEBundleObtain.setString("Features", str);
        TEBundle tEBundleObtain2 = TEBundle.obtain();
        if (c1762960vrv.a.callEffectInterfaceWithResult(tEBundleObtain, tEBundleObtain2) == 0) {
            string = tEBundleObtain2.getString("Result");
        } else {
            string = "";
        }
        tEBundleObtain2.recycle();
        return string;
    }

    @Override // X.AbstractC1762040vqR
    public final void initDuet(VEDuetSettings vEDuetSettings) {
        this.mVEDuetSettings = vEDuetSettings;
        if (this.LJ.LJFF == 0) {
            this.mVERecordMode = VERecordMode.DUET;
        }
        this.LIZIZ.LJJIJIIJI("FocusSingleAudioTrack", true);
        synchronized (this.LJJIZ) {
            InterfaceC1762730vrY interfaceC1762730vrY = this.LJJIL;
            if (interfaceC1762730vrY != null && !(interfaceC1762730vrY instanceof C1761960vqJ)) {
                interfaceC1762730vrY.onDestroy();
                this.LJJIL = null;
            }
            setCameraFirstFrameOptimize(false);
        }
    }

    @Override // X.AbstractC1762040vqR
    public final boolean isGestureRegistered(VEGestureEvent vEGestureEvent) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 38);
        tEBundleObtain.setInt("effectEngineType", VEEffect.TEEffectEngineType.normal.ordinal());
        tEBundleObtain.setInt("ProcessTouchEventType", vEGestureEvent.ordinal());
        TEBundle tEBundleObtain2 = TEBundle.obtain();
        c1762960vrv.a.callEffectInterfaceWithResult(tEBundleObtain, tEBundleObtain2);
        boolean bool = tEBundleObtain2.getBool("isGestureRegisteredResult");
        tEBundleObtain2.recycle();
        return bool;
    }

    @Override // X.AbstractC1762040vqR
    public final void preventTextureRender(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preventTextureRender, prevent = ");
        sb.append(z);
        sb.append(", mbIsGettingPreviewFrame = ");
        sb.append(this.LJJJZ);
        C1765120vvP.LJI("TERecorder", StringBuilderCache.release(sb));
        if (z) {
            if (this.LJJJZ) {
                this.LJJJLZIJ = true;
                return;
            }
            TECamera tECamera = this.LIZJ;
            if (tECamera == null) {
                return;
            }
            this.LJJJLZIJ = false;
            tECamera.preventTextureRender(true);
            return;
        }
        TECamera tECamera2 = this.LIZJ;
        if (tECamera2 == null) {
            return;
        }
        this.LJJJLZIJ = false;
        tECamera2.preventTextureRender(false);
    }

    @Override // X.AbstractC1762040vqR
    public final void regSkeletonDetectCallback(InterfaceC1762970vrw interfaceC1762970vrw) {
        super.regSkeletonDetectCallback(interfaceC1762970vrw);
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.a.setSkeletonDetectCallback(interfaceC1762970vrw);
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 10);
        tEBundleObtain.setInt("FlagType", VEEffect.TEFlagType.skeletonDetectFlag.ordinal());
        tEBundleObtain.setInt("flag", 1);
        c1762960vrv.a.callEffectInterface(tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final void regSmartBeautyCallback(InterfaceC1763440vsh interfaceC1763440vsh) {
        super.regSmartBeautyCallback(null);
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.a.setSmartBeautyCallback(null);
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 10);
        tEBundleObtain.setInt("FlagType", VEEffect.TEFlagType.smartBeautyFlag.ordinal());
        tEBundleObtain.setInt("flag", 1);
        c1762960vrv.a.callEffectInterface(tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final void removeCommonCallback(VECommonCallback vECommonCallback) {
        int iHashCode;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeCommonCallback: ");
        if (vECommonCallback != null) {
            iHashCode = vECommonCallback.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        C1765120vvP.LJI("TERecorder", StringBuilderCache.release(sb));
        synchronized (this.LJIILJJIL) {
            ((ArrayList) this.LJIILIIL).remove(vECommonCallback);
        }
    }

    @Override // X.AbstractC1762040vqR
    public final void removeFaceInfoCallback(InterfaceC1762840vrj interfaceC1762840vrj) {
        super.removeFaceInfoCallback(interfaceC1762840vrj);
        C1762960vrv c1762960vrv = this.LIZ;
        List<InterfaceC1762840vrj> list = c1762960vrv.c;
        if (list != null) {
            Iterator it = ((CopyOnWriteArrayList) list).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next.equals(interfaceC1762840vrj)) {
                    ((CopyOnWriteArrayList) c1762960vrv.c).remove(next);
                }
            }
            if (((CopyOnWriteArrayList) c1762960vrv.c).isEmpty()) {
                c1762960vrv.LJI();
            }
        }
    }

    @Override // X.AbstractC1762040vqR
    public final int[] scaleReactionWindow(float f) {
        C1765120vvP.LJI("TERecorder", "scaleReactionWindow");
        VESize videoRes = this.mVideoEncodeSettings.getVideoRes();
        return new int[]{0, 0, videoRes.width, videoRes.height, 0, 0};
    }

    @Override // X.AbstractC1762040vqR
    public final void setAudioCaptureListener(final VEAudioCaptureListener vEAudioCaptureListener) {
        VEAudioCaptureListener vEAudioCaptureListener2;
        if (VERuntime.getInstance().isEnableAudioCapture()) {
            if (vEAudioCaptureListener == null && (vEAudioCaptureListener2 = this.LJLJI) != null) {
                this.mVEAudioCapture.removeCaptureListener(vEAudioCaptureListener2);
            } else if (this.LJLJI == null && vEAudioCaptureListener != null) {
                this.mVEAudioCapture.addCaptureListener(vEAudioCaptureListener);
            }
            this.LJLJI = vEAudioCaptureListener;
            return;
        }
        this.LJIIJ.setAudioCaptureListener(new NativeCallbacks.IAudioCaptureCallback() { // from class: X.0vrZ
            @Override // com.ss.android.ttve.nativePort.NativeCallbacks.IAudioCaptureCallback
            public final void onReceive(ByteBuffer byteBuffer) {
                VEAudioCaptureListener vEAudioCaptureListener3 = vEAudioCaptureListener;
                if (vEAudioCaptureListener3 != null) {
                    vEAudioCaptureListener3.onReceive(VEAudioSample.createByteBufferAudioSample(byteBuffer, byteBuffer.capacity()));
                }
            }
        });
    }

    @Override // X.AbstractC1762040vqR
    public final void setCameraFirstFrameOptimize(boolean z) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 23);
        tEBundleObtain.setInt("effectEngineType", VEEffect.TEEffectEngineType.normal.ordinal());
        tEBundleObtain.setBool("camera_first_frame_opt", z);
        c1762960vrv.a.callEffectInterface(tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final int setComposerResourcePath(String str) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 13);
        tEBundleObtain.setInt("effectEngineType", VEEffect.TEEffectEngineType.normal.ordinal());
        tEBundleObtain.setString("Path", str);
        return c1762960vrv.a.callEffectInterface(tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final boolean setEffectAudioManagerCallback(InterfaceC1761570vpg interfaceC1761570vpg) {
        this.LJIIJ.setAudioManagerCallback(new NativeCallbacks.AudioManagerCallback() { // from class: X.0vsR
            @Override // com.ss.android.ttve.nativePort.NativeCallbacks.AudioManagerCallback
            public final boolean onIntercept() {
                return false;
            }

            @Override // com.ss.android.ttve.nativePort.NativeCallbacks.AudioManagerCallback
            public final String onResult(String str, String str2) {
                return null;
            }
        });
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setString("operation", "setEffectAudioManagerCallback");
        int iLJJIJIIJIL = this.LIZIZ.LJJIJIIJIL("OperateStyleAudio", tEBundleObtain);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEffectAudioManagerCallback, ret = ");
        sb.append(iLJJIJIIJIL);
        C1765120vvP.LJI("TERecorder", StringBuilderCache.release(sb));
        if (iLJJIJIIJIL == 0) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1762040vqR
    public final void setEffectBgmEnable(boolean z) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        String str = VEEffect.k;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEffectBgmEnable... enable: ");
        sb.append(z);
        C1765120vvP.LJI(str, StringBuilderCache.release(sb));
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 28);
        tEBundleObtain.setBool("enable", z);
        c1762960vrv.a.callEffectInterface(tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final void setForceAlgorithmEnableCount(int i) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 23);
        tEBundleObtain.setInt("effectEngineType", VEEffect.TEEffectEngineType.normal.ordinal());
        tEBundleObtain.setInt("ForceAlgorithmEnableCount", i);
        c1762960vrv.a.callEffectInterface(tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final void setForceAlgorithmExecuteCount(int i) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 23);
        tEBundleObtain.setInt("effectEngineType", VEEffect.TEEffectEngineType.normal.ordinal());
        tEBundleObtain.setInt("ForceAlgorithmExecuteCount", i);
        c1762960vrv.a.callEffectInterface(tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final void setHandDetectLowpowerEnable(boolean z) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 23);
        tEBundleObtain.setInt("effectEngineType", VEEffect.TEEffectEngineType.normal.ordinal());
        tEBundleObtain.setBool("HandDetectLowpowerEnable", z);
        c1762960vrv.a.callEffectInterface(tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final void setLargeMattingModelEnable(boolean z) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 23);
        tEBundleObtain.setInt("effectEngineType", VEEffect.TEEffectEngineType.normal.ordinal());
        tEBundleObtain.setBool("LargeMattingModelEnable", z);
        c1762960vrv.a.callEffectInterface(tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final void setMusicNodes(String str) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 40);
        tEBundleObtain.setInt("effectEngineType", VEEffect.TEEffectEngineType.normal.ordinal());
        tEBundleObtain.setString("Path", str);
        c1762960vrv.a.callEffectInterface(tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final int setSkinToneIntensity(float f) {
        Pair pair = (Pair) ((HashMap) this.LJJIIJ).get(12);
        if (pair == null) {
            C1765120vvP.LIZJ("TERecorder", "Set skin tone resource first pls.");
            return -105;
        }
        VEBeautyFilterParam vEBeautyFilterParam = (VEBeautyFilterParam) pair.first;
        int iIntValue = ((Integer) pair.second).intValue();
        vEBeautyFilterParam.skinToneIntensity = f;
        updateTrackFilterParam(iIntValue, vEBeautyFilterParam);
        ((HashMap) this.LJJIIJ).put(12, pair);
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public final void setStickerRequestCallback(IStickerRequestCallback iStickerRequestCallback) {
        int i;
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.a.setStickerRequestCallback(iStickerRequestCallback);
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 10);
        tEBundleObtain.setInt("FlagType", VEEffect.TEFlagType.stickerRequestFlag.ordinal());
        if (VEEffect.LIZJ() && iStickerRequestCallback == null) {
            i = 0;
        } else {
            i = 1;
        }
        tEBundleObtain.setInt("flag", i);
        c1762960vrv.a.callEffectInterface(tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final void setVolume(VEVolumeParam vEVolumeParam) {
        super.setVolume(vEVolumeParam);
        if (vEVolumeParam.a >= 0) {
            TEBundle tEBundleObtain = TEBundle.obtain();
            tEBundleObtain.setFloat("Volume", vEVolumeParam.b);
            tEBundleObtain.setInt("TrackIndex", vEVolumeParam.a);
            this.LIZIZ.LJJIJIIJIL("setVolume", tEBundleObtain);
            return;
        }
        this.LIZIZ.LJJIZ("setVolume", vEVolumeParam.b);
    }

    @Override // X.AbstractC1762040vqR
    public final int slamGetTextBitmap(InterfaceC1756340vhF interfaceC1756340vhF) {
        int i;
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.a.setARTextBitmapCallback(interfaceC1756340vhF);
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 10);
        tEBundleObtain.setInt("FlagType", VEEffect.TEFlagType.arSlamBitmap.ordinal());
        if (VEEffect.LIZJ() && interfaceC1756340vhF == null) {
            i = 0;
        } else {
            i = 1;
        }
        tEBundleObtain.setInt("flag", i);
        c1762960vrv.a.callEffectInterface(tEBundleObtain);
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public final int slamGetTextLimitCount(InterfaceC1761460vpV interfaceC1761460vpV) {
        int i;
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.a.setARTextLimitCountCallback(interfaceC1761460vpV);
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 10);
        tEBundleObtain.setInt("FlagType", VEEffect.TEFlagType.arSlamLimit.ordinal());
        if (VEEffect.LIZJ() && interfaceC1761460vpV == null) {
            i = 0;
        } else {
            i = 1;
        }
        tEBundleObtain.setInt("flag", i);
        c1762960vrv.a.callEffectInterface(tEBundleObtain);
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public final int slamGetTextParagraphContent(InterfaceC1761460vpV interfaceC1761460vpV) {
        int i;
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.a.setARTextParagraphContentCallback(interfaceC1761460vpV);
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 10);
        tEBundleObtain.setInt("FlagType", VEEffect.TEFlagType.arSlamContent.ordinal());
        if (VEEffect.LIZJ() && interfaceC1761460vpV == null) {
            i = 0;
        } else {
            i = 1;
        }
        tEBundleObtain.setInt("flag", i);
        c1762960vrv.a.callEffectInterface(tEBundleObtain);
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public final void startAudioRecorder(Object obj) {
        VEAudioCapture vEAudioCapture;
        C1765120vvP.LJI("TERecorder", "start audio Record");
        this.LJLL = obj;
        enableAudio(true);
        if (LJIIJJI() == 0 && (vEAudioCapture = this.mVEAudioCapture) != null) {
            vEAudioCapture.start(this.LJLL);
        }
        this.LJ.LJIILL = true;
        this.LIZIZ.LJJIJIIJI("AudioCapturingForSomeScenes", true);
    }

    public final void LIZ(VEVideoEncodeSettings vEVideoEncodeSettings) {
        synchronized (this.LJJIZ) {
            InterfaceC1762730vrY interfaceC1762730vrY = this.LJJIL;
            if (interfaceC1762730vrY != null && (interfaceC1762730vrY instanceof C1761950vqI)) {
                VESize vESize = ((C1761950vqI) interfaceC1762730vrY).LJIIL;
                if (vESize.isValid()) {
                    vEVideoEncodeSettings.setVideoRes(vESize.width, vESize.height);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("_checkForceOutputSize: width=");
                    sb.append(vESize.width);
                    sb.append(", height=");
                    sb.append(vESize.height);
                    C1765120vvP.LJIIIIZZ("TERecorder", StringBuilderCache.release(sb));
                }
            }
        }
    }

    @Override // X.AbstractC1762040vqR
    public final void addLandMarkDetectListener(InterfaceC1763560vst interfaceC1763560vst) {
        final C1762960vrv c1762960vrv = this.LIZ;
        if (c1762960vrv.i == null) {
            c1762960vrv.i = new CopyOnWriteArrayList();
        }
        if (((CopyOnWriteArrayList) c1762960vrv.i).size() <= 0) {
            c1762960vrv.a.setLandMarkDetectCallback(new InterfaceC1763560vst() { // from class: X.0vr6
                @Override // X.InterfaceC1763560vst
                public final void LIZ(boolean z) {
                    Iterator it = ((CopyOnWriteArrayList) c1762960vrv.i).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC1763560vst) it.next()).LIZ(z);
                    }
                }
            });
        }
        ((CopyOnWriteArrayList) c1762960vrv.i).add(interfaceC1763560vst);
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 10);
        tEBundleObtain.setInt("FlagType", VEEffect.TEFlagType.landMarkDetectFlag.ordinal());
        tEBundleObtain.setInt("flag", 1);
        c1762960vrv.a.callEffectInterface(tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final void changeRecordContentType(VEPreviewSettings.VERecordContentType vERecordContentType) {
        super.changeRecordContentType(vERecordContentType);
        TERecorderContext tERecorderContext = this.LJ;
        if (!tERecorderContext.LJII) {
            C1765120vvP.LIZJ("TERecorder", "changeRecordContentType failed, must be EnableDynamicRecordContentType");
            return;
        }
        if (tERecorderContext.LJI == vERecordContentType.ordinal()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("changeRecordContentType suc, cur is: ");
            sb.append(vERecordContentType);
            C1765120vvP.LJIIIIZZ("TERecorder", StringBuilderCache.release(sb));
            return;
        }
        this.LJ.LJI = vERecordContentType.ordinal();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("type", vERecordContentType.ordinal());
        this.LIZIZ.LJJIJIIJIL("changeRecordContentType", tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final int changeRenderSize(VESize vESize) {
        int translateY;
        int i = this.LJJJLL;
        if (i == 90 || i == 270) {
            vESize = new VESize(vESize.height, vESize.width);
        }
        this.LJ.LJJIIZ = vESize;
        VEDisplaySettings.Builder builder = new VEDisplaySettings.Builder(this.LJJJLIIL);
        builder.setRenderSize(vESize);
        int i2 = this.LJJJLL;
        if (i2 != 90 && i2 != 270) {
            translateY = this.LJJJLIIL.getTranslateY();
        } else {
            translateY = 0;
        }
        builder.setTranslateY(translateY);
        this.LJJJLIIL = builder.build();
        this.LIZIZ.LJJJI("RenderWidth", vESize.width);
        this.LIZIZ.LJJJI("RenderHeight", vESize.height);
        return setDisplaySettings(this.LJJJLIIL);
    }

    @Override // X.AbstractC1762040vqR
    public final void enableSmartBeauty(boolean z) {
        C1762960vrv c1762960vrv = this.LIZ;
        Pair pair = (Pair) ((HashMap) c1762960vrv.f).get(0);
        Pair pair2 = (Pair) ((HashMap) c1762960vrv.f).get(6);
        if (z) {
            int[] iArr = c1762960vrv.h;
            iArr[0] = iArr[0] + 1;
            if (pair == null) {
                c1762960vrv.LIZ(new C1759760vml(0, "FaceDetect"), -1, -1, 0);
            }
            if (pair2 == null) {
                c1762960vrv.LIZ(new C1759760vml(6, "SmartBeauty"), -1, -1, 6);
                return;
            }
            return;
        }
        c1762960vrv.h[0] = r1[0] - 1;
        if (pair2 != null) {
            c1762960vrv.removeTrackAlgorithm(((Integer) pair2.second).intValue());
        }
        if (c1762960vrv.h[0] > 0 || pair == null) {
            return;
        }
        c1762960vrv.removeTrackAlgorithm(((Integer) pair.second).intValue());
    }

    @Override // X.AbstractC1762040vqR
    public final String getEffectETData(int i) {
        String string;
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 58);
        tEBundleObtain.setInt("etType", i);
        TEBundle tEBundleObtain2 = TEBundle.obtain();
        if (c1762960vrv.a.callEffectInterfaceWithResult(tEBundleObtain, tEBundleObtain2) == 0) {
            string = tEBundleObtain2.getString("Result");
            String str = VEEffect.k;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getETData etData = ");
            sb.append(string);
            C1765120vvP.LJI(str, StringBuilderCache.release(sb));
        } else {
            string = null;
        }
        tEBundleObtain2.recycle();
        return string;
    }

    @Override // X.AbstractC1762040vqR
    public final void removeLandMarkDetectListener(InterfaceC1763560vst interfaceC1763560vst) {
        C1762960vrv c1762960vrv = this.LIZ;
        List<InterfaceC1763560vst> list = c1762960vrv.i;
        if (list != null) {
            ((CopyOnWriteArrayList) list).remove(interfaceC1763560vst);
            if (((CopyOnWriteArrayList) c1762960vrv.i).isEmpty()) {
                if (VEEffect.LIZJ()) {
                    TEBundle tEBundleObtain = TEBundle.obtain();
                    tEBundleObtain.setInt("effectInterfaceName", 10);
                    tEBundleObtain.setInt("FlagType", VEEffect.TEFlagType.landMarkDetectFlag.ordinal());
                    tEBundleObtain.setInt("flag", 0);
                    c1762960vrv.a.callEffectInterface(tEBundleObtain);
                }
                c1762960vrv.a.setLandMarkDetectCallback(null);
            }
        }
    }

    @Override // X.AbstractC1762040vqR
    public final void setDetectInterval(int i) {
        C1762960vrv c1762960vrv = this.LIZ;
        Pair pair = (Pair) ((HashMap) c1762960vrv.f).get(0);
        if (pair != null) {
            int iIntValue = ((Integer) pair.second).intValue();
            C1759760vml c1759760vml = (C1759760vml) pair.first;
            c1759760vml.setForInit(false);
            c1759760vml.LIZ = i;
            TEBundle tEBundleObtain = TEBundle.obtain();
            tEBundleObtain.setInt("effectInterfaceName", 9);
            tEBundleObtain.setInt("AlgorithmIndex", iIntValue);
            TEBundle tEBundleLJFF = C1759740vmj.LJFF(c1759760vml);
            if (tEBundleLJFF != null) {
                tEBundleObtain.setHandle("AlgorithmParam", tEBundleLJFF.getHandle());
            }
            c1762960vrv.a.callEffectInterface(tEBundleObtain);
            if (tEBundleLJFF != null) {
                tEBundleLJFF.recycle();
            }
        }
    }

    @Override // X.AbstractC1762040vqR
    public final void setImageExposure(float f) throws JSONException {
        VEExposureFilterParam vEExposureFilterParam;
        int iAddTrackFilter;
        boolean z;
        Pair pair = (Pair) ((HashMap) this.LJJIIJ).get(39);
        if (pair != null) {
            vEExposureFilterParam = (VEExposureFilterParam) pair.first;
            iAddTrackFilter = ((Integer) pair.second).intValue();
        } else {
            vEExposureFilterParam = new VEExposureFilterParam();
            iAddTrackFilter = -1;
        }
        if (vEExposureFilterParam.a != f) {
            vEExposureFilterParam.a = f;
            TEBundle tEBundleObtain = TEBundle.obtain();
            if (f != 0.0f) {
                z = true;
            } else {
                z = false;
            }
            tEBundleObtain.setBool("EnableGLExposure", z);
            this.LIZIZ.LJJIJIIJIL("EnableGLExposure", tEBundleObtain);
        }
        if (iAddTrackFilter >= 0) {
            updateTrackFilterParam(iAddTrackFilter, vEExposureFilterParam);
        } else {
            iAddTrackFilter = addTrackFilter(0, 0, vEExposureFilterParam, -1, -1);
        }
        if (pair == null) {
            pair = new Pair(vEExposureFilterParam, Integer.valueOf(iAddTrackFilter));
        }
        ((HashMap) this.LJJIIJ).put(39, pair);
    }

    @Override // X.AbstractC1762040vqR
    public int setMaleMakeupState(boolean z) throws JSONException {
        VEMakeUpFilterParam vEMakeUpFilterParam;
        int iAddTrackFilter;
        if (this.LJIIIIZZ.isEnablePassEffectWhenNoEffectFilter()) {
            return 0;
        }
        Pair pair = (Pair) ((HashMap) this.LJJIIJ).get(26);
        if (pair != null) {
            vEMakeUpFilterParam = (VEMakeUpFilterParam) pair.first;
            iAddTrackFilter = ((Integer) pair.second).intValue();
        } else {
            vEMakeUpFilterParam = new VEMakeUpFilterParam();
            iAddTrackFilter = -1;
        }
        vEMakeUpFilterParam.d = z;
        if (iAddTrackFilter >= 0) {
            updateTrackFilterParam(iAddTrackFilter, vEMakeUpFilterParam);
        } else {
            iAddTrackFilter = addTrackFilter(0, 0, vEMakeUpFilterParam, -1, -1);
        }
        if (pair == null) {
            pair = new Pair(vEMakeUpFilterParam, Integer.valueOf(iAddTrackFilter));
        }
        ((HashMap) this.LJJIIJ).put(26, pair);
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public final void setPaddingBottomInRatio34(float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPaddingBottomInRatio34 from ");
        sb.append(this.mViewportPaddingBottomInRadio34);
        sb.append(" to ");
        sb.append(f);
        C1765120vvP.LJI("TERecorder", StringBuilderCache.release(sb));
        super.setPaddingBottomInRatio34(f);
        if (this.LJJLJ == VEPreviewRadio.RADIO_1_1.ordinal() || this.LJJLJ == VEPreviewRadio.RADIO_ROUND.ordinal()) {
            int i = (int) (((this.LJJLJLI.width * 4.0f) / 3.0f) * (this.mViewportPaddingBottomInRadio34 - this.LJJLL));
            VEDisplaySettings.Builder builder = new VEDisplaySettings.Builder();
            builder.setRenderSize(this.LJJZZI);
            builder.setTranslateY(i);
            builder.setFitMode(VEDisplaySettings.VEDisplayFitMode.SCALE_MODE_CENTER_INSIDE);
            VEDisplaySettings vEDisplaySettingsBuild = builder.build();
            if (this.LJJLIIJ) {
                setDisplaySettings(vEDisplaySettingsBuild);
            } else {
                this.LJJJLIIL = vEDisplaySettingsBuild;
            }
        }
    }

    @Override // X.AbstractC1762040vqR
    public final int setReshapeIntensityDict(Map<Integer, Float> map) {
        Pair pair = (Pair) ((HashMap) this.LJJIIJ).get(13);
        if (pair == null) {
            return -105;
        }
        VEReshapeFilterParam vEReshapeFilterParam = (VEReshapeFilterParam) pair.first;
        int iIntValue = ((Integer) pair.second).intValue();
        if (iIntValue < 0) {
            return -105;
        }
        for (Map.Entry<Integer, Float> entry : map.entrySet()) {
            if (entry.getKey().intValue() == 4) {
                vEReshapeFilterParam.eyeIntensity = entry.getValue().floatValue();
            } else if (entry.getKey().intValue() == 5) {
                vEReshapeFilterParam.cheekIntensity = entry.getValue().floatValue();
            }
        }
        return updateTrackFilterParam(iIntValue, vEReshapeFilterParam);
    }

    @Override // X.AbstractC1762040vqR
    public final int setReshapeResource(String str) throws JSONException {
        VEReshapeFilterParam vEReshapeFilterParam;
        int iAddTrackFilter;
        Pair pair = (Pair) ((HashMap) this.LJJIIJ).get(13);
        if (pair != null) {
            vEReshapeFilterParam = (VEReshapeFilterParam) pair.first;
            iAddTrackFilter = ((Integer) pair.second).intValue();
        } else {
            vEReshapeFilterParam = new VEReshapeFilterParam();
            iAddTrackFilter = -1;
        }
        if (str == null) {
            str = "";
        }
        vEReshapeFilterParam.resPath = str;
        if (iAddTrackFilter >= 0) {
            updateTrackFilterParam(iAddTrackFilter, vEReshapeFilterParam);
        } else {
            iAddTrackFilter = addTrackFilter(0, 0, vEReshapeFilterParam, -1, -1);
        }
        if (pair == null) {
            pair = new Pair(vEReshapeFilterParam, Integer.valueOf(iAddTrackFilter));
        }
        ((HashMap) this.LJJIIJ).put(13, pair);
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public final int setSkinTone(String str) throws JSONException {
        VEBeautyFilterParam vEBeautyFilterParam;
        int iAddTrackFilter;
        Pair pair = (Pair) ((HashMap) this.LJJIIJ).get(12);
        if (pair != null) {
            vEBeautyFilterParam = (VEBeautyFilterParam) pair.first;
            iAddTrackFilter = ((Integer) pair.second).intValue();
        } else {
            vEBeautyFilterParam = new VEBeautyFilterParam();
            iAddTrackFilter = -1;
        }
        vEBeautyFilterParam.skinTonePath = str;
        if (iAddTrackFilter >= 0) {
            updateTrackFilterParam(iAddTrackFilter, vEBeautyFilterParam);
        } else {
            iAddTrackFilter = addTrackFilter(0, 0, vEBeautyFilterParam, -1, -1);
        }
        if (pair == null) {
            pair = new Pair(vEBeautyFilterParam, Integer.valueOf(iAddTrackFilter));
        }
        ((HashMap) this.LJJIIJ).put(12, pair);
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public final void setVideoEncodeRotation(int i) {
        super.setVideoEncodeRotation(i);
        VEVideoEncodeSettings vEVideoEncodeSettings = this.mVideoEncodeSettings;
        if (vEVideoEncodeSettings != null) {
            VESize videoRes = vEVideoEncodeSettings.getVideoRes();
            if (i == 90 || i == 270) {
                videoRes = new VESize(videoRes.height, videoRes.width);
            }
            VEVideoEncodeSettings.Builder builder = new VEVideoEncodeSettings.Builder(1, this.mVideoEncodeSettings);
            builder.setRotate(i);
            builder.setVideoRes(videoRes.width, videoRes.height);
            VEVideoEncodeSettings vEVideoEncodeSettingsBuild = builder.build();
            this.mVideoEncodeSettings = vEVideoEncodeSettingsBuild;
            TERecorderInterface tERecorderInterface = this.LIZIZ;
            tERecorderInterface.getClass();
            tERecorderInterface.LJJIJIIJIL("VideoEncode", C1759740vmj.LJ(vEVideoEncodeSettingsBuild));
            return;
        }
        C1765120vvP.LJIIIIZZ("TERecorder", "setVideoEncodeRotation failed");
    }

    @Override // X.AbstractC1762040vqR
    public final int startPrePlay(VEPrePlayParams vEPrePlayParams) {
        InterfaceC1762730vrY interfaceC1762730vrY = this.LJJIL;
        if (interfaceC1762730vrY != null && (interfaceC1762730vrY instanceof C1761980vqL) && VEConfigCenter.getInstance().getValue("ve_enable_titan_video_decode_opt", false).booleanValue()) {
            int[] iArr = new int[12];
            if (TEVideoUtils.getVideoFileInfo(((C1761980vqL) this.LJJIL).LIZJ, iArr) != null) {
                vEPrePlayParams.duration = iArr[3];
            }
        }
        this.LJLILLLLZI = false;
        this.LIZIZ.LJJIJIIJIL("PrePlayParams", C1759740vmj.LJII(vEPrePlayParams));
        return this.LIZIZ.LJJJLIIL();
    }

    @Override // X.AbstractC1762040vqR
    public final int switchEffectInternal(VEEffectFilterParam vEEffectFilterParam) throws JSONException {
        int iAddTrackFilter;
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[switchEffect]switchEffectInternal, stickerId = ");
        sb.append(vEEffectFilterParam.longStickerId);
        sb.append(", path = ");
        sb.append(vEEffectFilterParam.effectPath);
        sb.append(", timeStamp = ");
        sb.append(jCurrentTimeMillis);
        C1765120vvP.LJI("TERecorder", StringBuilderCache.release(sb));
        Pair pair = (Pair) ((HashMap) this.LJJIIJ).get(8);
        if (pair != null && (iAddTrackFilter = ((Integer) pair.second).intValue()) >= 0) {
            updateTrackFilterParam(iAddTrackFilter, vEEffectFilterParam);
        } else {
            iAddTrackFilter = addTrackFilter(0, 0, vEEffectFilterParam, -1, -1);
        }
        if (pair == null) {
            pair = new Pair(vEEffectFilterParam, Integer.valueOf(iAddTrackFilter));
        }
        ((HashMap) this.LJJIIJ).put(8, pair);
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public final void updateLensParams(VEBaseRecorderLensParams vEBaseRecorderLensParams) {
        int i = vEBaseRecorderLensParams.algorithmFlag;
        if (i != 15) {
            if (i != 21) {
                if (i != 24) {
                    if (i != 33) {
                        if (i != 34) {
                            switch (i) {
                                case 28:
                                    TEBundle bundle = vEBaseRecorderLensParams.getBundle();
                                    this.LIZIZ.LJJIJIIJIL("oneKeyProcess", bundle);
                                    bundle.recycle();
                                    break;
                                case 29:
                                    this.LIZIZ.LJJIJIIJIL("RhythmicMotion", vEBaseRecorderLensParams.getBundle());
                                    break;
                            }
                            return;
                        }
                        this.LIZIZ.LJJIJIIJIL("ShakingDetect", vEBaseRecorderLensParams.getBundle());
                        return;
                    }
                    this.LIZIZ.LJJIJIIJIL("DefinitionDetect", vEBaseRecorderLensParams.getBundle());
                    return;
                }
                this.LIZIZ.LJJIJIIJIL("asf", vEBaseRecorderLensParams.getBundle());
                return;
            }
            this.LIZIZ.LJJIJIIJIL("taintSceneDetect", vEBaseRecorderLensParams.getBundle());
            enableLensProcess(21, true);
            return;
        }
        this.LIZIZ.LJJIJIIJIL("lumaDetect", vEBaseRecorderLensParams.getBundle());
    }

    @Override // X.AbstractC1762040vqR
    public final void changeRecordMode(VERecordMode vERecordMode) {
        boolean z;
        if (this.mVERecordMode == vERecordMode) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeRecordMode ");
        sb.append(vERecordMode);
        C1765120vvP.LJI("TERecorder", StringBuilderCache.release(sb));
        this.mVERecordMode = vERecordMode;
        synchronized (this.LJJIZ) {
            if (this.mVideoEncodeSettings != null && !LJIILIIL() && getRecordStatus() == RecordStatus.RUNNING.ordinal()) {
                InterfaceC1762730vrY interfaceC1762730vrY = this.LJJIL;
                if (interfaceC1762730vrY != null) {
                    interfaceC1762730vrY.onDestroy();
                    this.LJJIL = null;
                }
                VERecordMode vERecordMode2 = this.mVERecordMode;
                if (vERecordMode2 == VERecordMode.DUET) {
                    C1761950vqI c1761950vqI = new C1761950vqI(this, this.mVEDuetSettings, this.mVideoEncodeSettings.getVideoRes());
                    this.LJJIL = c1761950vqI;
                    c1761950vqI.onCreate();
                    this.LJJJI = CamWithVideoType.CAM_WITH_VIDEO_TYPE_DUET;
                } else if (vERecordMode2 == VERecordMode.REACTION) {
                    C1761940vqH c1761940vqH = new C1761940vqH(this, this.mVEReactSettings, this.mVideoEncodeSettings.getVideoRes());
                    this.LJJIL = c1761940vqH;
                    c1761940vqH.onCreate();
                    this.LJJJI = CamWithVideoType.CAM_WITH_VIDEO_TYPE_REACTION;
                }
            }
        }
        boolean z2 = true;
        if (this.mVERecordMode == VERecordMode.DUET_KARAOKE) {
            this.LJ.LJIIZILJ = true;
            this.LIZIZ.LJJIJIIJI("EnableAudioGraphRefactor", true);
        }
        this.LIZIZ.LJJIJIIJI("Karaoke", LJIILIIL());
        TERecorderInterface tERecorderInterface = this.LIZIZ;
        VERecordMode vERecordMode3 = this.mVERecordMode;
        if (vERecordMode3 != VERecordMode.KARAOKE_PURE_AUDIO && vERecordMode3 != VERecordMode.AUDIO) {
            z = false;
        } else {
            z = true;
        }
        tERecorderInterface.LJJIJIIJI("PureAudio", z);
        TERecorderInterface tERecorderInterface2 = this.LIZIZ;
        VERecordMode vERecordMode4 = this.mVERecordMode;
        if (vERecordMode4 != VERecordMode.DUET && vERecordMode4 != VERecordMode.REACTION) {
            z2 = false;
        }
        tERecorderInterface2.LJJIJIIJI("FocusSingleAudioTrack", z2);
        this.LIZIZ.LJJJI("VERecordMode", this.mVERecordMode.ordinal());
    }

    @Override // X.AbstractC1762040vqR
    public final int changeResManager(AbstractC1757240vih abstractC1757240vih) {
        int iLIZIZ;
        super.changeResManager(abstractC1757240vih);
        if (this.LJ.LJFF != 0 && this.LJ.LJFF != 1) {
            C1765120vvP.LIZJ("TERecorder", "Invoking the wrong timing!");
            return -105;
        }
        super.changeResManager(abstractC1757240vih);
        ((LinkedList) this.LJ.LJ).clear();
        ((LinkedList) this.LJ.LIZLLL).clear();
        this.LJ.getClass();
        String strLJ = abstractC1757240vih.LJ();
        String str = File.separator;
        if (!strLJ.endsWith(str)) {
            TERecorderContext tERecorderContext = this.LJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(abstractC1757240vih.LJ());
            sb.append(str);
            tERecorderContext.LIZ = StringBuilderCache.release(sb);
        }
        TERecorderInterface tERecorderInterface = this.LIZIZ;
        TERecorderContext tERecorderContext2 = this.LJ;
        if (tERecorderInterface.LIZ == 0) {
            iLIZIZ = -112;
        } else {
            tERecorderInterface.LJJIJIIJIL("RecordContext", C1759740vmj.LIZIZ(tERecorderContext2));
            iLIZIZ = tERecorderInterface.LIZIZ();
            if (iLIZIZ != 0) {
            }
            return iLIZIZ;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("changeResManager failed ret=");
        sb2.append(iLIZIZ);
        C1765120vvP.LIZJ("TERecorder", StringBuilderCache.release(sb2));
        return iLIZIZ;
    }

    @Override // X.AbstractC1762040vqR
    public final int getPreviewFrame(final VEGetFrameSettings vEGetFrameSettings) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        int iLJIILIIL;
        int i;
        this.LJJJJJ = false;
        this.LJJJJJL = false;
        this.LJJJJLL = "";
        final long jCurrentTimeMillis = System.currentTimeMillis();
        String strValueOf = this.LJLJLJ;
        if (VEConfigCenter.getInstance().getValue("ve_fix_multi_shotScreen_black", true).booleanValue()) {
            strValueOf = String.valueOf(jCurrentTimeMillis);
        }
        if (vEGetFrameSettings.LJIIIIZZ != null) {
            if (vEGetFrameSettings.LJII == null) {
                VESize vESize = vEGetFrameSettings.LIZIZ;
                if (vESize.isValid() && vEGetFrameSettings.LJIL) {
                    if (vEGetFrameSettings.LIZ == VEGetFrameSettings.VEGetFrameType.HD_GET_FRAME_MODE && VEConfigCenter.getInstance().getValue("ve_enable_recorder_photo_delay_opt", false).booleanValue() && (iLJIILIIL = this.LIZIZ.LJIILIIL("RenderSizeWidth")) > 0 && (i = vESize.width) > iLJIILIIL) {
                        vESize.width = iLJIILIIL;
                        vESize.height = (int) (iLJIILIIL / ((i * 1.0f) / vESize.height));
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getProcessedFrame, final targetSize:");
                        sb.append(vESize);
                        C1765120vvP.LJI("TERecorder", StringBuilderCache.release(sb));
                    }
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(vESize.width, vESize.height, Bitmap.Config.ARGB_8888);
                } else {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = null;
                }
                vEGetFrameSettings.LJJ = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                vEGetFrameSettings.LIZIZ = vESize;
                vEGetFrameSettings.LJJII = strValueOf;
            } else {
                throw new IllegalArgumentException("can't set frame callback");
            }
        }
        this.LJIIJ.setGetFrameListener(new NativeCallbacks.IGetFrameCallback() { // from class: X.0vhW
            @Override // com.ss.android.ttve.nativePort.NativeCallbacks.IGetFrameCallback
            public final void onResult(VEFrame vEFrame, boolean z) {
                String str;
                this.LIZLLL.LJI(true);
                VEGetFrameSettings.VEGetFrameType vEGetFrameType = vEGetFrameSettings.LIZ;
                if (vEGetFrameType != VEGetFrameSettings.VEGetFrameType.FOLLOW_SHOT_FRAME_MODE) {
                    if (vEGetFrameType == VEGetFrameSettings.VEGetFrameType.NORMAL_GET_FRAME_MODE) {
                        str = "te_record_shot_screen_time";
                    } else {
                        str = "te_record_shot_hd_screen_time";
                    }
                    C1763970vtY.LJFF(0, System.currentTimeMillis() - jCurrentTimeMillis, str);
                }
                InterfaceC1756390vhK interfaceC1756390vhK = vEGetFrameSettings.LJII;
                if (interfaceC1756390vhK != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getGetFrameCallback: consume: ");
                    sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    C1765120vvP.LJI("TERecorder", StringBuilderCache.release(sb2));
                    interfaceC1756390vhK.LIZ(vEFrame, 0);
                }
            }

            /* JADX WARN: Code restructure failed: missing block: B:17:0x0056, code lost:
            
                if (r2 == false) goto L18;
             */
            @Override // com.ss.android.ttve.nativePort.NativeCallbacks.IGetFrameCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onResult(int[] r18, int r19, int r20, long r21, boolean r23) {
                /*
                    Method dump skipped, instructions count: 245
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1756510vhW.onResult(int[], int, int, long, boolean):void");
            }
        }, strValueOf);
        this.LJJJZ = true;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getPreviewFrame, set mbIsGettingPreviewFrame = true,key is ");
        sb2.append(strValueOf);
        C1765120vvP.LJI("TERecorder", StringBuilderCache.release(sb2));
        return LIZIZ(vEGetFrameSettings, strValueOf);
    }

    @Override // X.AbstractC1762040vqR
    public final int loadDraft(C0R95 c0r95) {
        if (!c0r95.LIZ()) {
            C1765120vvP.LJI("TERecorder", "invalid draft.");
            return -100;
        }
        C1765120vvP.LJI("TERecorder", "loadDraft...");
        TEBundle tEBundleObtain = TEBundle.obtain();
        int[] iArr = new int[c0r95.LIZJ.size()];
        int[] iArr2 = new int[c0r95.LIZJ.size()];
        double[] dArr = new double[c0r95.LIZJ.size()];
        for (int i = 0; i < c0r95.LIZJ.size(); i++) {
            iArr[i] = 0;
            iArr2[i] = c0r95.LIZJ.get(i).intValue();
            dArr[i] = 1.0d;
        }
        String[] strArr = new String[c0r95.LIZ.size()];
        c0r95.LIZ.toArray(strArr);
        String[] strArr2 = new String[c0r95.LIZIZ.size()];
        c0r95.LIZIZ.toArray(strArr2);
        tEBundleObtain.setStringArray("Paths", strArr);
        tEBundleObtain.setIntArray("TrimIns", iArr);
        tEBundleObtain.setIntArray("TrimOuts", iArr2);
        tEBundleObtain.setDoubleArray("Speeds", dArr);
        tEBundleObtain.setInt("TrackType", 0);
        this.LIZIZ.LJJIJIIJIL("FillRecordedClips", tEBundleObtain);
        tEBundleObtain.setIntArray("TrimIns", iArr);
        tEBundleObtain.setIntArray("TrimOuts", iArr2);
        tEBundleObtain.setStringArray("Paths", strArr2);
        tEBundleObtain.setDoubleArray("Speeds", dArr);
        tEBundleObtain.setInt("TrackType", 1);
        this.LIZIZ.LJJIJIIJIL("FillRecordedClips", tEBundleObtain);
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public final void setOnFrameAvailableListenerExt(final VERecorder.OnFrameAvailableListenerExt onFrameAvailableListenerExt) {
        super.setOnFrameAvailableListenerExt(onFrameAvailableListenerExt);
        TEBundle tEBundleObtain = TEBundle.obtain();
        if (onFrameAvailableListenerExt != null) {
            VERecorder.OnFrameAvailableListenerExt.Config config = onFrameAvailableListenerExt.config();
            if (config != null) {
                NativeCallbacks.ICameraFrameCallback iCameraFrameCallback = new NativeCallbacks.ICameraFrameCallback() { // from class: X.0vqj
                    public AsyncContext _async_context;

                    @Override // com.ss.android.ttve.nativePort.NativeCallbacks.ICameraFrameCallback
                    public final void onResult(int i, float[] fArr, int i2, int i3, int i4, long j) {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            LIZ(i, fArr, i2, i3, i4, j);
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }

                    @Override // com.ss.android.ttve.nativePort.NativeCallbacks.ICameraFrameCallback
                    public final void onResult(ByteBuffer byteBuffer, int i, int i2, long j) {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            VEFrame vEFrameCreateByteBufferFrame = VEFrame.createByteBufferFrame(byteBuffer, i, i2, 0, j * 1000, VEFrame.ETEPixelFormat.TEPixFmt_YUV420P);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("TERecorder-onResult return yuv frame ");
                            sb.append(j);
                            C1768300w0X.LIZ(StringBuilderCache.release(sb));
                            onFrameAvailableListenerExt.OnFrameAvailable(vEFrameCreateByteBufferFrame);
                            C1768300w0X.LIZIZ();
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }

                    public final void LIZ(int i, float[] fArr, int i2, int i3, int i4, long j) {
                        VERenderContext curVERenderContext = this.LIZIZ.getCurVERenderContext();
                        if (curVERenderContext.getCurrentEnvType() == VERenderContext.RenderEnvType.VE_RENDER_ENV_OPENGL) {
                            VEFrame vEFrameCreateTextureFrame = VEFrame.createTextureFrame(curVERenderContext.getEGLContext(), i, fArr, i2, i3, i4, j, VEFrame.ETEPixelFormat.TEPixFmt_OpenGL_RGBA8);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("TERecorder-onResult return texture frame ");
                            sb.append(j);
                            C1768300w0X.LIZ(StringBuilderCache.release(sb));
                            onFrameAvailableListenerExt.OnFrameAvailable(vEFrameCreateTextureFrame);
                            C1768300w0X.LIZIZ();
                            return;
                        }
                        C1765120vvP.LJIIIIZZ("TERecorder", "Current render env is not opengl, can not return gl texture frame");
                    }
                };
                VEFrame.ETEPixelFormat eTEPixelFormat = config.LIZ;
                if (eTEPixelFormat == VEFrame.ETEPixelFormat.TEPixFmt_YUV420P) {
                    this.LJIIJ.setBufferedFrameListener(iCameraFrameCallback);
                    tEBundleObtain.setBool("NeedYUV420", true);
                } else if (eTEPixelFormat == VEFrame.ETEPixelFormat.TEPixFmt_OpenGL_RGBA8) {
                    TECallbackClient tECallbackClient = this.LJIIJ;
                    CallbackContextCarrier.captureAndSet(iCameraFrameCallback);
                    tECallbackClient.setTextureFrameListener(iCameraFrameCallback);
                    tEBundleObtain.setBool("NeedTextureRGBA8", true);
                } else {
                    tEBundleObtain.setBool("EnableFrameScreenInfo", true);
                }
                VERecorder.OnFrameAvailableListenerExt.Config.ReqFrameStage reqFrameStage = config.LIZIZ;
                if (reqFrameStage == VERecorder.OnFrameAvailableListenerExt.Config.ReqFrameStage.REQUEST_FRAME_STAGE_SOURCE) {
                    tEBundleObtain.setString("OnFrameSrcPos", "TERecordSourceBin");
                } else if (reqFrameStage == VERecorder.OnFrameAvailableListenerExt.Config.ReqFrameStage.REQUEST_FRAME_STAGE_RENDERED) {
                    tEBundleObtain.setString("OnFrameSrcPos", "TERecorderRenderBin");
                } else {
                    tEBundleObtain.setString("OnFrameSrcPos", "");
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setOnFrameAvailableListenerExt request format ");
                sb.append(config.LIZ);
                sb.append(", stage ");
                sb.append(config.LIZIZ);
                sb.append(", wxh ");
                sb.append(0);
                sb.append("x");
                sb.append(0);
                C1765120vvP.LJI("TERecorder", StringBuilderCache.release(sb));
            }
        } else {
            C1765120vvP.LJI("TERecorder", "setOnFrameAvailableListenerExt null");
            this.LJIIJ.setBufferedFrameListener(null);
            this.LJIIJ.setTextureFrameListener(null);
            tEBundleObtain.setInt("requestWidth", 0);
            tEBundleObtain.setInt("requestHeight", 0);
            tEBundleObtain.setBool("NeedYUV420", false);
            tEBundleObtain.setBool("NeedTextureRGBA8", false);
            tEBundleObtain.setBool("EnableFrameScreenInfo", false);
            tEBundleObtain.setString("OnFrameSrcPos", "");
        }
        this.LIZIZ.LJJIJIIJIL("OnFrameAvailable", tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final void startPreview(Surface surface) throws JSONException {
        TECamera tECamera = this.LIZJ;
        if (tECamera != null) {
            tECamera.setEnableCameraNotify(true);
        }
        LJIJ(surface);
        this.LJJIJIL.set(false);
        int iLJJJLL = this.LIZIZ.LJJJLL(surface);
        if (iLJJJLL == 0) {
            LJIJ(surface);
        }
        C1763970vtY.LJFF(0, iLJJJLL, "te_record_start_preview_ret");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, iLJJJLL);
            C1765520vw3.onEvent("vesdk_event_recorder_start_preview_async", jSONObject, "business");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.ter", "stpre4", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        LJIILL(1020, 0, "You can replace the Res Manager here.");
        synchronized (this.LJJIZ) {
            VEVideoEncodeSettings vEVideoEncodeSettings = this.mVideoEncodeSettings;
            if (vEVideoEncodeSettings != null && this.LJJIL == null) {
                VERecordMode vERecordMode = this.mVERecordMode;
                if (vERecordMode == VERecordMode.DUET) {
                    C1761950vqI c1761950vqI = new C1761950vqI(this, this.mVEDuetSettings, vEVideoEncodeSettings.getVideoRes());
                    this.LJJIL = c1761950vqI;
                    c1761950vqI.onCreate();
                    this.LJJJI = CamWithVideoType.CAM_WITH_VIDEO_TYPE_DUET;
                } else if (vERecordMode == VERecordMode.REACTION) {
                    C1761940vqH c1761940vqH = new C1761940vqH(this, this.mVEReactSettings, this.mVideoEncodeSettings.getVideoRes());
                    this.LJJIL = c1761940vqH;
                    c1761940vqH.onCreate();
                    this.LJJJI = CamWithVideoType.CAM_WITH_VIDEO_TYPE_REACTION;
                }
            }
        }
    }

    @Override // X.AbstractC1762040vqR
    public final int stopPreview(boolean z) {
        TECamera tECamera = this.LIZJ;
        int i = 0;
        if (tECamera != null) {
            tECamera.setEnableCameraNotify(false);
        }
        boolean z2 = true;
        if (RecordStatus.RECORDING.ordinal() == getRecordStatus() && this.LJIIIIZZ.checkStatusWhenStopPreview()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stopRecord on stopPreview isAsync=");
            sb.append(z);
            C1765120vvP.LJIIIIZZ("TERecorder", StringBuilderCache.release(sb));
            int iStopRecord = stopRecord();
            if (iStopRecord != 0) {
                LJIILL(1022, iStopRecord, "stopRecord in stopPreview!!");
                this.LJJJJIZL = false;
            } else {
                this.LJJJJIZL = true;
            }
        }
        VEAudioCapture vEAudioCapture = this.mVEAudioCapture;
        if (vEAudioCapture != null) {
            vEAudioCapture.release(this.LJLL);
            this.LJ.LJIILL = false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        VEPreviewSettings vEPreviewSettings = this.LJIIIIZZ;
        if (vEPreviewSettings == null || !vEPreviewSettings.isBlockRenderExit()) {
            z2 = false;
        }
        boolean zBooleanValue = VEConfigCenter.getInstance().getValue("veabtest_enable_titan_async_stop", false).booleanValue();
        if (z) {
            if (z2 && !zBooleanValue) {
                i = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
            }
        } else {
            i = -1;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("stopPreview start: isBlock=");
        sb2.append(z2);
        sb2.append(", isAsync=");
        sb2.append(z);
        sb2.append(", blockTimeOutInMS=");
        sb2.append(i);
        C1765120vvP.LJI("TERecorder", StringBuilderCache.release(sb2));
        int iLJJLIIIJILLIZJL = this.LIZIZ.LJJLIIIJILLIZJL(i);
        synchronized (this.LJJIZ) {
            InterfaceC1762730vrY interfaceC1762730vrY = this.LJJIL;
            if (interfaceC1762730vrY != null && (interfaceC1762730vrY instanceof C1761980vqL)) {
                interfaceC1762730vrY.onDestroy();
                this.LJJIL = null;
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("stopPreview done. cost ");
        sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
        C1765120vvP.LJI("TERecorder", StringBuilderCache.release(sb3));
        return iLJJLIIIJILLIZJL;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b A[PHI: r4
      0x002b: PHI (r4v3 com.ss.android.vesdk.VEGetFrameSettings$VEMirrorMode) = 
      (r4v2 com.ss.android.vesdk.VEGetFrameSettings$VEMirrorMode)
      (r4v4 com.ss.android.vesdk.VEGetFrameSettings$VEMirrorMode)
     binds: [B:5:0x001f, B:7:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.AbstractC1762040vqR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int getPreviewFrameWithOrigin(final com.ss.android.vesdk.VEGetFrameSettings r13) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.vesdk.TERecorder.getPreviewFrameWithOrigin(com.ss.android.vesdk.VEGetFrameSettings):int");
    }

    @Override // X.AbstractC1762040vqR
    public final void regFaceInfoCallback(InterfaceC1762840vrj interfaceC1762840vrj) {
        VEBaseAlgorithmParam c1759760vml;
        VEBaseAlgorithmParam vEBaseAlgorithmParam;
        VEBaseAlgorithmParam vEBaseAlgorithmParam2;
        super.regFaceInfoCallback(interfaceC1762840vrj);
        C1762960vrv c1762960vrv = this.LIZ;
        if (c1762960vrv.c == null) {
            c1762960vrv.c = new CopyOnWriteArrayList();
        }
        ((CopyOnWriteArrayList) c1762960vrv.c).add(interfaceC1762840vrj);
        c1762960vrv.a.setFaceInfoCallback(new C1762850vrk(c1762960vrv));
        Set<Integer> set = c1762960vrv.e;
        VEEffect.TEEffectScene tEEffectScene = VEEffect.TEEffectScene.faceInfo;
        if (!((HashSet) set).contains(Integer.valueOf(tEEffectScene.ordinal()))) {
            ((HashSet) c1762960vrv.e).add(Integer.valueOf(tEEffectScene.ordinal()));
            Pair pair = (Pair) ((HashMap) c1762960vrv.f).get(0);
            Pair pair2 = (Pair) ((HashMap) c1762960vrv.f).get(1);
            Pair pair3 = (Pair) ((HashMap) c1762960vrv.f).get(2);
            if (pair != null) {
                c1759760vml = (VEBaseAlgorithmParam) pair.first;
            } else {
                c1759760vml = new C1759760vml(0, "FaceDetect");
            }
            if (pair2 != null) {
                vEBaseAlgorithmParam = (VEBaseAlgorithmParam) pair2.first;
            } else {
                vEBaseAlgorithmParam = new VEBaseAlgorithmParam(1, "ExpressBaseDetect", false);
            }
            if (pair3 != null) {
                vEBaseAlgorithmParam2 = (VEBaseAlgorithmParam) pair3.first;
            } else {
                vEBaseAlgorithmParam2 = new VEBaseAlgorithmParam(2, "GenderDetect", false);
            }
            if (pair == null) {
                c1762960vrv.LIZ(c1759760vml, -1, -1, 0);
            } else if (c1759760vml.getForInit()) {
                c1759760vml.setForInit(false);
                c1762960vrv.updateTrackAlgorithmParam(((Integer) pair.second).intValue(), c1759760vml);
            }
            if (pair2 == null) {
                c1762960vrv.LIZ(vEBaseAlgorithmParam, -1, -1, 1);
            }
            if (pair3 == null) {
                c1762960vrv.LIZ(vEBaseAlgorithmParam2, -1, -1, 2);
            }
            for (Integer num : (Integer[]) ((HashMap) c1762960vrv.d).get(Integer.valueOf(tEEffectScene.ordinal()))) {
                int[] iArr = c1762960vrv.h;
                int iIntValue = num.intValue();
                iArr[iIntValue] = iArr[iIntValue] + 1;
            }
            TEBundle tEBundleObtain = TEBundle.obtain();
            tEBundleObtain.setInt("effectInterfaceName", 10);
            tEBundleObtain.setInt("FlagType", VEEffect.TEFlagType.faceInfo.ordinal());
            tEBundleObtain.setInt("flag", 1);
            c1762960vrv.a.callEffectInterface(tEBundleObtain);
        }
    }

    @Override // X.AbstractC1762040vqR
    public final int setVEEffectParams(VEEffectParams vEEffectParams) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 12);
        tEBundleObtain.setInt("effectEngineType", VEEffect.TEEffectEngineType.normal.ordinal());
        TEBundle tEBundleObtain2 = TEBundle.obtain();
        tEBundleObtain2.setInt("effect type", vEEffectParams.TYPE);
        tEBundleObtain2.setInt("int value one", vEEffectParams.intValueOne);
        tEBundleObtain2.setInt("int value two", vEEffectParams.intValueTwo);
        tEBundleObtain2.setInt("int value three", vEEffectParams.intValueThree);
        tEBundleObtain2.setFloat("float value one", vEEffectParams.floatValueOne);
        tEBundleObtain2.setFloat("float value two", vEEffectParams.floatValueTwo);
        tEBundleObtain2.setFloat("float value three", vEEffectParams.floatValueThree);
        tEBundleObtain2.setBool("bool value one", vEEffectParams.boolValueOne);
        tEBundleObtain2.setBool("bool value two", vEEffectParams.boolValueTwo);
        tEBundleObtain2.setBool("bool value three", vEEffectParams.boolValueThree);
        tEBundleObtain2.setString("string value one", vEEffectParams.stringValueOne);
        tEBundleObtain2.setString("string value two", vEEffectParams.stringValueTwo);
        tEBundleObtain2.setString("string value three", vEEffectParams.stringValueThree);
        ArrayList<Integer> arrayList = vEEffectParams.intArrayValue;
        if (arrayList != null && !arrayList.isEmpty()) {
            int[] iArr = new int[vEEffectParams.intArrayValue.size()];
            for (int i = 0; i < vEEffectParams.intArrayValue.size(); i++) {
                iArr[i] = vEEffectParams.intArrayValue.get(i).intValue();
            }
            tEBundleObtain2.setIntArray("int array one", iArr);
        }
        ArrayList<Float> arrayList2 = vEEffectParams.floatArrayValue;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            float[] fArr = new float[vEEffectParams.floatArrayValue.size()];
            for (int i2 = 0; i2 < vEEffectParams.floatArrayValue.size(); i2++) {
                fArr[i2] = vEEffectParams.floatArrayValue.get(i2).floatValue();
            }
            tEBundleObtain2.setFloatArray("float array one", fArr);
        }
        ArrayList<Boolean> arrayList3 = vEEffectParams.boolArrayValue;
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            int[] iArr2 = new int[vEEffectParams.boolArrayValue.size()];
            for (int i3 = 0; i3 < vEEffectParams.boolArrayValue.size(); i3++) {
                iArr2[i3] = vEEffectParams.boolArrayValue.get(i3).booleanValue() ? 1 : 0;
            }
            tEBundleObtain2.setIntArray("bool array one", iArr2);
        }
        tEBundleObtain2.setStringArray("string array one", (String[]) vEEffectParams.stringArrayOne.toArray(new String[0]));
        tEBundleObtain2.setStringArray("string array two", (String[]) vEEffectParams.stringArrayTwo.toArray(new String[0]));
        tEBundleObtain2.setStringArray("string array three", (String[]) vEEffectParams.stringArrayThree.toArray(new String[0]));
        tEBundleObtain.setHandle("ComposerParams", tEBundleObtain2.getHandle());
        int iCallEffectInterface = c1762960vrv.a.callEffectInterface(tEBundleObtain);
        tEBundleObtain2.recycle();
        return iCallEffectInterface;
    }

    @Override // X.AbstractC1762040vqR
    public final int setDisplaySettings(VEDisplaySettings vEDisplaySettings) {
        if (VEConfigCenter.getInstance().getValue("ve_enable_record_canvas_size_opt", false).booleanValue()) {
            VESize canvasSize = vEDisplaySettings.getCanvasSize();
            VESize renderSize = vEDisplaySettings.getRenderSize();
            if (canvasSize != null && renderSize != null && canvasSize.isValid() && renderSize.isValid()) {
                VESize vESize = new VESize(canvasSize.width, canvasSize.height);
                VESize vESize2 = new VESize(renderSize.width, renderSize.height);
                int i = canvasSize.width * canvasSize.height;
                if (i > 2073600) {
                    double dSqrt = Math.sqrt(2073600 / i);
                    int iRound = (int) Math.round(canvasSize.width * dSqrt);
                    int iRound2 = (int) Math.round(canvasSize.height * dSqrt);
                    C1765120vvP.LJI("TERecorder", String.format("canvas size is bigger than 1080P, executing downscale, origin size: %d x %d, new size: %d x %d", Integer.valueOf(canvasSize.width), Integer.valueOf(canvasSize.height), Integer.valueOf(iRound), Integer.valueOf(iRound2)));
                    vESize.width = iRound;
                    vESize.height = iRound2;
                }
                int i2 = vESize.width;
                int i3 = vESize2.width;
                if (i2 < i3 || vESize.height < vESize2.height) {
                    double dMin = Math.min(i2 / i3, vESize.height / vESize2.height);
                    vESize2.width = (int) (vESize2.width * dMin);
                    vESize2.height = (int) (vESize2.height * dMin);
                }
                VEDisplaySettings.Builder builder = new VEDisplaySettings.Builder(vEDisplaySettings);
                builder.setCanvasSize(vESize);
                builder.setRenderSize(vESize2);
                builder.build();
            }
        }
        if (VEDisplaySettings.VEDisPlayEffect.GAUSSIAN_BLUR == vEDisplaySettings.getDisplayEffect()) {
            VEBlurFilterParam vEBlurFilterParam = new VEBlurFilterParam();
            vEBlurFilterParam.intensity = vEDisplaySettings.getEffectIntensity();
            synchronized (this.LJJIJIIJIL) {
                int i4 = this.LJJIIZI;
                if (i4 < 0) {
                    this.LJJIIZI = addTrackFilter(0, 0, vEBlurFilterParam, -1, -1);
                } else {
                    updateTrackFilterParam(i4, vEBlurFilterParam);
                }
            }
        } else if (VEDisplaySettings.VEDisPlayEffect.NONE == vEDisplaySettings.getDisplayEffect()) {
            synchronized (this.LJJIJIIJIL) {
                int i5 = this.LJJIIZI;
                if (i5 >= 0) {
                    removeTrackFilter(i5);
                    this.LJJIIZI = -1;
                }
            }
        }
        if (vEDisplaySettings.getLayoutSize() != null && vEDisplaySettings.getCamOutSize() != null && vEDisplaySettings.getLayoutSize().isValid() && vEDisplaySettings.getCamOutSize().isValid()) {
            VEMIMOFilterParam vEMIMOFilterParam = new VEMIMOFilterParam();
            vEMIMOFilterParam.a = vEDisplaySettings.getLayoutSize().width;
            vEMIMOFilterParam.b = vEDisplaySettings.getLayoutSize().height;
            vEMIMOFilterParam.c = vEDisplaySettings.getCamOutSize().width;
            vEMIMOFilterParam.d = vEDisplaySettings.getCamOutSize().height;
            int i6 = this.LJJIJIIJI;
            if (i6 < 0) {
                this.LJJIJIIJI = addTrackFilter(0, 0, vEMIMOFilterParam, -1, -1);
            } else {
                updateTrackFilterParam(i6, vEMIMOFilterParam);
            }
        } else {
            int i7 = this.LJJIJIIJI;
            if (i7 > -1) {
                removeTrackFilter(i7);
                this.LJJIJIIJI = -1;
            }
        }
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("TranslateX", vEDisplaySettings.getTranslateX());
        tEBundleObtain.setInt("TranslateY", vEDisplaySettings.getTranslateY());
        tEBundleObtain.setBool("FlipX", vEDisplaySettings.getFlipX());
        tEBundleObtain.setBool("FlipY", vEDisplaySettings.getFlipY());
        tEBundleObtain.setInt("FitMode", vEDisplaySettings.getFitMode().ordinal());
        tEBundleObtain.setInt("Rotation", vEDisplaySettings.getRotation());
        tEBundleObtain.setInt("CameraEffectRotation", vEDisplaySettings.getEffectRotation());
        this.LIZ.j = vEDisplaySettings.getEffectRotation();
        tEBundleObtain.setInt("DisplayRotation", vEDisplaySettings.getDisplayRotation());
        tEBundleObtain.setBool("AdaptSurfaceSize", vEDisplaySettings.isForceAdaptSurfaceSize());
        VEDisplaySettings.Builder builder2 = new VEDisplaySettings.Builder(vEDisplaySettings);
        tEBundleObtain.setFloat("DisplayRatio", vEDisplaySettings.getDisplayRatio());
        if (vEDisplaySettings.getRenderSize() != null) {
            tEBundleObtain.setInt("RenderWidth", vEDisplaySettings.getRenderSize().width);
            tEBundleObtain.setInt("RenderHeight", vEDisplaySettings.getRenderSize().height);
        } else {
            tEBundleObtain.setInt("RenderWidth", this.LJJJLIIL.getRenderSize().width);
            tEBundleObtain.setInt("RenderHeight", this.LJJJLIIL.getRenderSize().height);
            builder2.setRenderSize(this.LJJJLIIL.getRenderSize());
        }
        this.LJJJLIIL = builder2.build();
        if (vEDisplaySettings.getLayoutSize() != null) {
            tEBundleObtain.setInt("LayoutWidth", vEDisplaySettings.getLayoutSize().width);
            tEBundleObtain.setInt("LayoutHeight", vEDisplaySettings.getLayoutSize().height);
        }
        if (vEDisplaySettings.getCamOutSize() != null) {
            tEBundleObtain.setInt("CamOutWidth", vEDisplaySettings.getCamOutSize().width);
            tEBundleObtain.setInt("CamOutHeight", vEDisplaySettings.getCamOutSize().height);
        }
        if (vEDisplaySettings.getCanvasSize() != null && vEDisplaySettings.getCanvasSize().isValid()) {
            tEBundleObtain.setInt("CanvasWidth", vEDisplaySettings.getCanvasSize().width);
            tEBundleObtain.setInt("CanvasHeight", vEDisplaySettings.getCanvasSize().height);
        }
        this.LIZIZ.LJJIJIIJIL("DisplaySettings", tEBundleObtain);
        this.LJJJLIIL = vEDisplaySettings;
        return this.LIZIZ.LJJIJIL();
    }

    @Override // X.AbstractC1762040vqR
    public final void captureNightEnhance(C1763700vt7 c1763700vt7, InterfaceC1761590vpi interfaceC1761590vpi) {
        throw null;
    }

    @Override // X.AbstractC1762040vqR
    public final int addTrack(int i, VETrackParams vETrackParams) {
        return LIZLLL(i, vETrackParams, false);
    }

    @Override // X.AbstractC1762040vqR
    public final int[] checkComposerNodeExclusion(String str, String str2) {
        return LIZIZ(str, str2, false);
    }

    @Override // X.AbstractC1762040vqR
    public final int[] checkComposerNodeExclusionSync(String str, String str2) {
        return LIZIZ(str, str2, true);
    }

    @Override // X.AbstractC1762040vqR
    public final void preloadEffectWithFakeFrame(int i, boolean z) {
        this.LIZIZ.LJJIII(i, z);
    }

    @Override // X.AbstractC1762040vqR
    public final int removeTrack(int i, int i2) {
        return LJIIZILJ(i, i2, false);
    }

    @Override // X.AbstractC1762040vqR
    public final boolean startFluencyTracking(String str, boolean z) {
        return this.LIZIZ.LJJJJZ(str, z);
    }

    @Override // X.AbstractC1762040vqR
    public final boolean stopFluencyTracking(String str, FluencyTrackingCallback fluencyTrackingCallback) {
        return this.LIZIZ.LJJL(str, fluencyTrackingCallback);
    }

    @Override // X.AbstractC1762040vqR
    public final int changeSurface(Surface surface, VERetCallback vERetCallback) {
        LJIJ(surface);
        return this.LIZIZ.LJJIJL(surface, 0, 0, vERetCallback);
    }

    @Override // X.AbstractC1762040vqR
    public final int pausePlayTrack(int i, int i2) {
        return this.LIZIZ.LJJJJJL(i, i2, 1, -1L, false);
    }

    @Override // X.AbstractC1762040vqR
    public final boolean posInReactionRegion(int i, int i2) {
        C1765120vvP.LJI("TERecorder", "posInReactionRegion");
        return false;
    }

    @Override // X.AbstractC1762040vqR
    public final boolean setReactionMaskImagePath(String str, boolean z) {
        C1765120vvP.LJI("TERecorder", "setReactionMaskImagePath");
        return false;
    }

    @Override // X.AbstractC1762040vqR
    public final void setScanListener(InterfaceC1763130vsC interfaceC1763130vsC, InterfaceC1763640vt1 interfaceC1763640vt1) {
        TECallbackClient tECallbackClient = this.LJIIJ;
        if (interfaceC1763130vsC != null) {
            CallbackContextCarrier.captureAndSet(interfaceC1763130vsC);
        }
        tECallbackClient.setScanListener(interfaceC1763130vsC, interfaceC1763640vt1);
    }

    @Override // X.AbstractC1762040vqR
    public final int startPlayTrack(int i, int i2) {
        return this.LIZIZ.LJJJJJL(i, i2, 0, -1L, false);
    }

    @Override // X.AbstractC1762040vqR
    public final void stopPreviewAsync(VEListener.VECallListener vECallListener, boolean z) {
        if (z) {
            this.LJIJJ = vECallListener;
        }
        stopPreview(z);
    }

    @Override // X.AbstractC1762040vqR
    public final boolean addMetadata(String str, String str2) {
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setString("MetadataKey", str);
        tEBundleObtain.setString("MetadataValue", str2);
        if (this.LIZIZ.LJJIJIIJIL("AddMetaData", tEBundleObtain) == 0) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1762040vqR
    public final void changeDuetVideo(String str, String str2) {
        synchronized (this.LJJIZ) {
            InterfaceC1762730vrY interfaceC1762730vrY = this.LJJIL;
            if (interfaceC1762730vrY != null && (interfaceC1762730vrY instanceof C1761960vqJ)) {
                ((C1761960vqJ) interfaceC1762730vrY).LJII(str, str2);
            }
        }
    }

    @Override // X.AbstractC1762040vqR
    public final void enableAudioRecorder(boolean z, Object obj) {
        enableAudio(z);
        VEAudioCapture vEAudioCapture = this.mVEAudioCapture;
        if (vEAudioCapture != null) {
            if (z) {
                LJIIJJI();
            } else {
                vEAudioCapture.release(obj);
            }
        }
    }

    @Override // X.AbstractC1762040vqR
    public final void enableFastCVProcess(int i, boolean z) {
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("FastCVFlag", i);
        tEBundleObtain.setBool("EnableFastCVProcess", z);
        this.LIZIZ.LJJIJIIJIL("EnableFastCV", tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final void enableLensProcess(int i, boolean z) {
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("LensFlag", i);
        tEBundleObtain.setBool("EnableLensProcess", z);
        this.LIZIZ.LJJIJIIJIL("EnableLens", tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final void enablePictureTestMode(boolean z, boolean z2) {
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setBool("ModeoPictureTestFlag", z);
        this.LIZIZ.LJJIJIIJIL("enablePictureTestMode", tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final int processTouchEvent(float f, float f2) {
        VEGesture vEGesture = new VEGesture();
        vEGesture.LIZ = new C1762560vrH(f, f2);
        return LJ(vEGesture);
    }

    @Override // X.AbstractC1762040vqR
    public final int setEnableLoudness(boolean z, int i) {
        this.LIZIZ.LJJIJIIJI("EnableLoudness", z);
        if (z) {
            this.LIZIZ.LJJJI("AudioLoudness", i);
            return 0;
        }
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public final void setFocus(float f, float f2) {
        C1761840vq7 c1761840vq7 = this.mRenderView;
        if (c1761840vq7 != null) {
            c1761840vq7.getClass();
        }
        C1761840vq7 c1761840vq72 = this.mRenderView;
        if (c1761840vq72 != null) {
            c1761840vq72.getClass();
        }
        setFocus(f, f2, 0, 0);
    }

    @Override // X.AbstractC1762040vqR
    public final void setLensParams(VEBaseRecorderLensParams vEBaseRecorderLensParams, VERecorder.VERecorderLensCallback vERecorderLensCallback) {
        synchronized (this.mCallbackMapLock) {
            this.callbackMap.put(Integer.valueOf(vEBaseRecorderLensParams.algorithmFlag), vERecorderLensCallback);
        }
        this.LJIIJ.setLensCallback(new NativeCallbacks.ILensCallback() { // from class: X.0vs1
            @Override // com.ss.android.ttve.nativePort.NativeCallbacks.ILensCallback
            public final void onError(int i, int i2, String str) {
                VERecorder.VERecorderLensCallback vERecorderLensCallback2 = (VERecorder.VERecorderLensCallback) this.LIZ.callbackMap.get(Integer.valueOf(i));
                if (vERecorderLensCallback2 != null) {
                    vERecorderLensCallback2.onError(i, i2, str);
                }
            }

            @Override // com.ss.android.ttve.nativePort.NativeCallbacks.ILensCallback
            public final void onSuccess(int i, float f, int i2) {
                VERecorder.VERecorderLensCallback vERecorderLensCallback2 = (VERecorder.VERecorderLensCallback) this.LIZ.callbackMap.get(Integer.valueOf(i));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("luma detect scene is ");
                sb.append(f);
                C1766350vxO.LIZ("TAG", StringBuilderCache.release(sb));
                if (vERecorderLensCallback2 != null) {
                    vERecorderLensCallback2.onSuccess(i, f, i2);
                }
            }

            @Override // com.ss.android.ttve.nativePort.NativeCallbacks.ILensCallback
            public final void onInfo(int i, int i2, int i3, String str) {
                VERecorder.VERecorderLensCallback vERecorderLensCallback2 = (VERecorder.VERecorderLensCallback) this.LIZ.callbackMap.get(Integer.valueOf(i));
                if (vERecorderLensCallback2 != null) {
                    vERecorderLensCallback2.onInfo(i, i2, i3, str);
                }
            }
        });
        updateLensParams(vEBaseRecorderLensParams);
    }

    @Override // X.AbstractC1762040vqR
    public final int slamProcessDoubleClickEvent(float f, float f2) {
        VEGesture.EventType eventType = VEGesture.EventType.DB_CLICK;
        VEGesture.GestureType gestureType = VEGesture.GestureType.TAP;
        VEGesture vEGesture = new VEGesture();
        vEGesture.LIZ = new C1762610vrM(eventType, gestureType, f, f2);
        return LJ(vEGesture);
    }

    @Override // X.AbstractC1762040vqR
    public final int slamProcessRotationEvent(float f, float f2) {
        VEGesture vEGesture = new VEGesture();
        vEGesture.LIZ = new C1762570vrI(f, f2);
        return LJ(vEGesture);
    }

    @Override // X.AbstractC1762040vqR
    public final int slamProcessScaleEvent(float f, float f2) {
        VEGesture vEGesture = new VEGesture();
        vEGesture.LIZ = new C1762580vrJ(f, f2);
        return LJ(vEGesture);
    }

    @Override // X.AbstractC1762040vqR
    public final void startRecordAsync(float f, VEListener.VECallListener vECallListener) {
        int iLJIJI = LJIJI("", f, "", false);
        if (iLJIJI == 0 && this.mVERecordMode != VERecordMode.KARAOKE_PURE_AUDIO) {
            this.LJIIZILJ = vECallListener;
        } else {
            if (vECallListener == null) {
                return;
            }
            vECallListener.onDone(iLJIJI);
        }
    }

    @Override // X.AbstractC1762040vqR
    public final void switchSingleOrDualCamera(ICameraCapture iCameraCapture, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchSingleOrDualCamera, isSingle = ");
        sb.append(z);
        C1766350vxO.LIZLLL("TERecorder", StringBuilderCache.release(sb));
        this.LIZIZ.LJJII(1093, !z ? 1 : 0);
    }

    @Override // X.AbstractC1762040vqR
    public final int animateImagePathsToPreview(List<String> list, List<String> list2) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        if (list.isEmpty()) {
            return -100;
        }
        int size = list.size();
        String[] strArr = new String[size];
        list.toArray(strArr);
        String[] strArr2 = new String[size];
        list2.toArray(strArr2);
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 34);
        tEBundleObtain.setStringArray("keys", strArr);
        tEBundleObtain.setStringArray("imagePaths", strArr2);
        return c1762960vrv.a.callEffectInterface(tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final int appendComposerNodes(String[] strArr, int i) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        if (i > 0 && strArr != null && strArr.length == i) {
            TEBundle tEBundleObtain = TEBundle.obtain();
            tEBundleObtain.setInt("effectInterfaceName", 17);
            tEBundleObtain.setInt("effectEngineType", VEEffect.TEEffectEngineType.normal.ordinal());
            tEBundleObtain.setStringArray("node paths", strArr);
            return c1762960vrv.a.callEffectInterface(tEBundleObtain);
        }
        return -100;
    }

    @Override // X.AbstractC1762040vqR
    public final float getComposerNodeValue(String str, String str2) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        if (str2 == null) {
            return -100.0f;
        }
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 20);
        tEBundleObtain.setInt("effectEngineType", VEEffect.TEEffectEngineType.normal.ordinal());
        tEBundleObtain.setString("node path", str);
        tEBundleObtain.setString("node key", str2);
        TEBundle tEBundleObtain2 = TEBundle.obtain();
        c1762960vrv.a.callEffectInterfaceWithResult(tEBundleObtain, tEBundleObtain2);
        float f = tEBundleObtain2.getFloat("Result");
        tEBundleObtain2.recycle();
        return f;
    }

    @Override // X.AbstractC1762040vqR
    public final void handleEffectAudio(boolean z, long j) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 46);
        tEBundleObtain.setBool("isPause", z);
        tEBundleObtain.setLong("type", j);
        c1762960vrv.a.callEffectInterface(tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final int reloadComposerNodes(String[] strArr, int i) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        if (i > 0 && strArr != null && strArr.length == i) {
            TEBundle tEBundleObtain = TEBundle.obtain();
            tEBundleObtain.setInt("effectInterfaceName", 16);
            tEBundleObtain.setInt("effectEngineType", VEEffect.TEEffectEngineType.normal.ordinal());
            tEBundleObtain.setStringArray("node paths", strArr);
            return c1762960vrv.a.callEffectInterface(tEBundleObtain);
        }
        return -100;
    }

    @Override // X.AbstractC1762040vqR
    public final int removeComposerNodes(String[] strArr, int i) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        if (i > 0 && strArr != null && strArr.length == i) {
            TEBundle tEBundleObtain = TEBundle.obtain();
            tEBundleObtain.setInt("effectInterfaceName", 18);
            tEBundleObtain.setInt("effectEngineType", VEEffect.TEEffectEngineType.normal.ordinal());
            tEBundleObtain.setStringArray("node paths", strArr);
            return c1762960vrv.a.callEffectInterface(tEBundleObtain);
        }
        return -100;
    }

    @Override // X.AbstractC1762040vqR
    public final void resetQRDetectZoom(float f, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resetQRDetectZoom zoom is ");
        sb.append(f);
        sb.append(" ,isZoomByUser is ");
        sb.append(z);
        C1765120vvP.LJI("TERecorder", StringBuilderCache.release(sb));
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setFloat("VE_QRCODE_DETECT_RESET_ZOOM", f);
        tEBundleObtain.setBool("VE_QRCODE_DETECT_ZOOM_BY_USER", z);
        this.LIZIZ.LJJIJIIJIL("resetQRDetectZoom", tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final int setAlgorithmPreConfig(int i, int i2) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 52);
        tEBundleObtain.setInt("width", i);
        tEBundleObtain.setInt("height", i2);
        return c1762960vrv.a.callEffectInterface(tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final int setBeautyFaceIntensity(float f, float f2) {
        Pair pair = (Pair) ((HashMap) this.LJJIIJ).get(12);
        if (pair == null) {
            return -105;
        }
        VEBeautyFilterParam vEBeautyFilterParam = (VEBeautyFilterParam) pair.first;
        int iIntValue = ((Integer) pair.second).intValue();
        if (iIntValue < 0) {
            return -105;
        }
        vEBeautyFilterParam.smoothIntensity = f;
        vEBeautyFilterParam.brightenIntensity = f2;
        return updateTrackFilterParam(iIntValue, vEBeautyFilterParam);
    }

    @Override // X.AbstractC1762040vqR
    public final int setComposerMode(int i, int i2) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 11);
        tEBundleObtain.setInt("effectEngineType", VEEffect.TEEffectEngineType.normal.ordinal());
        tEBundleObtain.setInt("Mode", i);
        tEBundleObtain.setInt("OrderType", i2);
        return c1762960vrv.a.callEffectInterface(tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final int setComposerNodes(String[] strArr, int i) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        if (i > 0 && strArr != null && strArr.length == i) {
            TEBundle tEBundleObtain = TEBundle.obtain();
            tEBundleObtain.setInt("effectInterfaceName", 15);
            tEBundleObtain.setInt("effectEngineType", VEEffect.TEEffectEngineType.normal.ordinal());
            tEBundleObtain.setStringArray("node paths", strArr);
            return c1762960vrv.a.callEffectInterface(tEBundleObtain);
        }
        return -100;
    }

    @Override // X.AbstractC1762040vqR
    public final void setDetectListener(InterfaceC1761580vph interfaceC1761580vph, int i) {
        super.setDetectListener(null, i);
        C1762960vrv c1762960vrv = this.LIZ;
        if (i == 0) {
            c1762960vrv.a.setFaceDetectListener(new InterfaceC1763730vtA() { // from class: X.0vsS
            });
            TEBundle tEBundleObtain = TEBundle.obtain();
            tEBundleObtain.setInt("effectInterfaceName", 10);
            tEBundleObtain.setInt("FlagType", VEEffect.TEFlagType.detectListenerFlag.ordinal());
            tEBundleObtain.setInt("flag", 1);
            c1762960vrv.a.callEffectInterface(tEBundleObtain);
            return;
        }
        c1762960vrv.getClass();
    }

    @Override // X.AbstractC1762040vqR
    public final void setDeviceRotation(float[] fArr, double d) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 23);
        tEBundleObtain.setInt("effectEngineType", VEEffect.TEEffectEngineType.normal.ordinal());
        tEBundleObtain.setFloatArray("deviceRotation", fArr);
        tEBundleObtain.setDouble("timeStampNano", d);
        c1762960vrv.a.callEffectInterface(tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final int setEnableAEC(boolean z, String str) {
        int iLJJIJIIJI = this.LIZIZ.LJJIJIIJI("AEC", z);
        int iLJJJJL = this.LIZIZ.LJJJJL("AecModelPath", str);
        if (z) {
            int i = this.LJLLI;
            if (i >= 0) {
                removeTrackFilter(i);
            }
            this.LJLLI = addTrackFilter(1, 0, new VEAudioAECFilterParam(str), 0, UserPublishActiveness.INVALID_VALUE);
        } else {
            removeTrackFilter(this.LJLLI);
            this.LJLLI = -1;
        }
        if (iLJJIJIIJI != 0 || iLJJJJL != 0) {
            return -1;
        }
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public final void setRecordScanSettings(C698840RMp c698840RMp, boolean z) {
        TEBundle tEBundleObtain = TEBundle.obtain();
        if (c698840RMp != null) {
            tEBundleObtain.setBool("ScanAsync", c698840RMp.LIZ);
            VESize vESize = c698840RMp.LIZIZ;
            if (vESize != null) {
                tEBundleObtain.setInt("ScanWidth", vESize.width);
                tEBundleObtain.setInt("ScanHeight", vESize.height);
            }
        }
        tEBundleObtain.setBool("ScanStart", z);
        this.LIZIZ.LJJIJIIJIL("RecordScanSettings", tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final void setRenderCacheString(String str, String str2) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 29);
        tEBundleObtain.setString("key", str);
        tEBundleObtain.setString("value", str2);
        c1762960vrv.a.callEffectInterface(tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final void setRenderCacheTexture(String str, String str2) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 31);
        tEBundleObtain.setString("key", str);
        tEBundleObtain.setString("value", str2);
        c1762960vrv.a.callEffectInterface(tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final int setReshapeIntensity(int i, float f) {
        Pair pair = (Pair) ((HashMap) this.LJJIIJ).get(13);
        if (pair == null) {
            return -105;
        }
        VEReshapeFilterParam vEReshapeFilterParam = (VEReshapeFilterParam) pair.first;
        int iIntValue = ((Integer) pair.second).intValue();
        if (iIntValue < 0) {
            return -105;
        }
        if (i == 4) {
            vEReshapeFilterParam.eyeIntensity = f;
        } else if (i == 5) {
            vEReshapeFilterParam.cheekIntensity = f;
        }
        return updateTrackFilterParam(iIntValue, vEReshapeFilterParam);
    }

    @Override // X.AbstractC1762040vqR
    public final int slamProcessIngestOri(double[] dArr, double d) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 23);
        tEBundleObtain.setInt("effectEngineType", VEEffect.TEEffectEngineType.normal.ordinal());
        tEBundleObtain.setBool("slamProcessIngestOri", true);
        tEBundleObtain.setDoubleArray("wRbs", dArr);
        tEBundleObtain.setDouble("timestamp", d);
        c1762960vrv.a.callEffectInterface(tEBundleObtain);
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public final void startCameraPreview(ICameraPreview iCameraPreview, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CAMERA_COST TERecorder startCameraPreview, isGLReady = ");
        sb.append(z);
        C1765120vvP.LJI("TERecorder", StringBuilderCache.release(sb));
        this.LJII = iCameraPreview;
        this.LIZIZ.LJJJJI(iCameraPreview.LJIILLIIL());
        if (!z) {
            LIZJ(this.LJII, true);
        } else {
            this.LIZIZ.LJJII(1051, 0);
        }
    }

    @Override // X.AbstractC1762040vqR
    public final int startRecord(String str, float f) {
        if (TextUtils.isEmpty(str)) {
            C1765120vvP.LJIIIIZZ("TERecorder", "Mp4 file path is null or empty.");
            return -100;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(VEFileUtils.getFilePathWithoutExtension(str));
        sb.append(".mp4");
        return LJIJI(StringBuilderCache.release(sb), f, "", true);
    }

    @Override // X.AbstractC1762040vqR
    public final boolean suspendGestureRecognizer(VEGestureEvent vEGestureEvent, boolean z) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 39);
        tEBundleObtain.setInt("effectEngineType", VEEffect.TEEffectEngineType.normal.ordinal());
        tEBundleObtain.setInt("ProcessTouchEventType", vEGestureEvent.ordinal());
        tEBundleObtain.setBool("Suspend", z);
        TEBundle tEBundleObtain2 = TEBundle.obtain();
        c1762960vrv.a.callEffectInterfaceWithResult(tEBundleObtain, tEBundleObtain2);
        boolean bool = tEBundleObtain2.getBool("suspendGestureRecognizerResult");
        tEBundleObtain2.recycle();
        return bool;
    }

    @Override // X.AbstractC1762040vqR
    public final void updateAlgorithmRuntimeParam(int i, float f) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 51);
        tEBundleObtain.setInt("key", i);
        tEBundleObtain.setFloat("value", f);
        c1762960vrv.a.callEffectInterface(tEBundleObtain);
    }

    public static VESize LJFF(VESize vESize, VESize vESize2) {
        VESize vESize3 = new VESize(0, 0);
        if (vESize != null && vESize2 != null && vESize.isValid() && vESize2.isValid()) {
            float f = vESize2.width * 1.0f;
            float f2 = f / vESize2.height;
            int i = vESize.width;
            int i2 = vESize.height;
            float f3 = i2;
            if (f2 > (i * 1.0f) / f3) {
                vESize3.width = i;
                vESize3.height = (int) (((i * r6) * 1.0f) / vESize2.width);
            } else {
                vESize3.height = i2;
                vESize3.width = (int) ((f / vESize2.height) * f3);
                return vESize3;
            }
        }
        return vESize3;
    }

    public final void LJII(int i, int i2) {
        int i3 = i - (i & 15);
        int i4 = i2 - (15 & i2);
        VEVideoEncodeSettings.Builder builder = new VEVideoEncodeSettings.Builder(1, this.mVideoEncodeSettings);
        builder.setVideoRes(i3, i4);
        VEVideoEncodeSettings vEVideoEncodeSettingsBuild = builder.build();
        this.mVideoEncodeSettings = vEVideoEncodeSettingsBuild;
        LIZ(vEVideoEncodeSettingsBuild);
        TERecorderInterface tERecorderInterface = this.LIZIZ;
        VEVideoEncodeSettings vEVideoEncodeSettings = this.mVideoEncodeSettings;
        tERecorderInterface.getClass();
        tERecorderInterface.LJJIJIIJIL("VideoEncode", C1759740vmj.LJ(vEVideoEncodeSettings));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeVideoOutputSizeViaInner: width=");
        sb.append(i3);
        sb.append(", height=");
        sb.append(i4);
        C1765120vvP.LJI("TERecorder", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x000e, code lost:
    
        if (r6 != false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(boolean r5, boolean r6) {
        /*
            r4 = this;
            java.lang.String r2 = "TERecorder"
            r3 = 1
            r1 = -1
            if (r5 != 0) goto La
            int r0 = r4.LJJL
            if (r0 != r1) goto L10
        La:
            int r0 = r4.LJJL
            if (r0 == r1) goto L1d
            if (r6 == 0) goto L1f
        L10:
            int r0 = r4.LJJL
            r4.removeTrack(r3, r0)
            java.lang.String r0 = "remove empty track"
            X.C1766350vxO.LIZLLL(r2, r0)
            r4.LJJL = r1
            return
        L1d:
            if (r6 != 0) goto L58
        L1f:
            if (r0 != r1) goto L58
            X.0vmo r1 = new X.0vmo
            r1.<init>()
            java.lang.String r0 = "empty_path"
            r1.LIZ(r0)
            r1.LJ()
            r0 = 2147483647(0x7fffffff, float:NaN)
            r1.LJFF(r0)
            r1.LIZLLL()
            com.ss.android.ttve.model.VETrackParams r0 = r1.LIZ
            r1 = 0
            int r0 = r4.LIZLLL(r3, r0, r1)
            r4.LJJL = r0
            r4.alignTo(r0, r3, r3, r1)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "add empty track, track index:"
            r1.append(r0)
            int r0 = r4.LJJL
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1766350vxO.LIZLLL(r2, r0)
        L58:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.vesdk.TERecorder.LJIIIIZZ(boolean, boolean):void");
    }

    @Override // X.AbstractC1762040vqR
    public final void changeVideoOutputSize(int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeOutputVideoSize: width=");
        sb.append(i);
        sb.append(", height=");
        sb.append(i2);
        C1765120vvP.LJI("TERecorder", StringBuilderCache.release(sb));
        if (this.mIsBindingViewMode && (this.LJJLJ == VEPreviewRadio.RADIO_9_16.ordinal() || this.LJJLJ == VEPreviewRadio.RADIO_FULL.ordinal())) {
            new VESize(i, i2);
            VESize vESizeLJFF = LJFF(new VESize(i, i2), this.LJJLJLI);
            if (vESizeLJFF.isValid()) {
                LJII(vESizeLJFF.width, vESizeLJFF.height);
                return;
            }
        }
        VEVideoEncodeSettings.Builder builder = new VEVideoEncodeSettings.Builder(1, this.mVideoEncodeSettings);
        builder.setVideoRes(i, i2);
        VEVideoEncodeSettings vEVideoEncodeSettingsBuild = builder.build();
        this.mVideoEncodeSettings = vEVideoEncodeSettingsBuild;
        LIZ(vEVideoEncodeSettingsBuild);
        TERecorderInterface tERecorderInterface = this.LIZIZ;
        VEVideoEncodeSettings vEVideoEncodeSettings = this.mVideoEncodeSettings;
        tERecorderInterface.getClass();
        tERecorderInterface.LJJIJIIJIL("VideoEncode", C1759740vmj.LJ(vEVideoEncodeSettings));
    }

    @Override // X.AbstractC1762040vqR
    public final int[][] checkComposerNodesExclusionSync(String[] strArr, String[] strArr2) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 67);
        tEBundleObtain.setInt("effectEngineType", VEEffect.TEEffectEngineType.normal.ordinal());
        tEBundleObtain.setStringArray("newNodePath", strArr);
        tEBundleObtain.setStringArray("nodeKey", strArr2);
        TEBundle tEBundleObtain2 = TEBundle.obtain();
        c1762960vrv.a.callEffectInterfaceWithResult(tEBundleObtain, tEBundleObtain2);
        int[] intArray = tEBundleObtain2.getIntArray("checkComposerNodesExclusionRet");
        int length = intArray.length / 2;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, length, 2);
        for (int i = 0; i < length; i++) {
            int[] iArr2 = iArr[i];
            int i2 = i * 2;
            iArr2[0] = intArray[i2];
            iArr2[1] = intArray[i2 + 1];
        }
        return iArr;
    }

    @Override // X.AbstractC1762040vqR
    public final int enableEffectSuperResolution(boolean z, boolean z2) {
        float f;
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_effect_super_resolution", false).booleanValue()) {
            if (z2) {
                f = 1080.0f;
            } else {
                VEVideoEncodeSettings vEVideoEncodeSettings = this.mVideoEncodeSettings;
                if (vEVideoEncodeSettings != null) {
                    f = vEVideoEncodeSettings.getVideoRes().width;
                } else {
                    return -1;
                }
            }
            TEBundle tEBundleObtain = TEBundle.obtain();
            tEBundleObtain.setString("Operation", "enableEffectSuperResolution");
            tEBundleObtain.setBool("enable_effect_super_resolution", z);
            tEBundleObtain.setFloat("effect_super_resolution_width", f);
            this.LIZIZ.LJJIJIIJIL("enableEffectSuperResolution", tEBundleObtain);
            C1762960vrv c1762960vrv = this.LIZ;
            c1762960vrv.getClass();
            TEBundle tEBundleObtain2 = TEBundle.obtain();
            tEBundleObtain2.setInt("effectInterfaceName", 66);
            tEBundleObtain2.setBool("enable_effect_super_resolution", z);
            tEBundleObtain2.setFloat("effect_super_resolution_width", f);
            c1762960vrv.a.callEffectInterface(tEBundleObtain2);
        }
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public final void enableScan(boolean z, long j) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        if (z) {
            if (j < 0) {
                j = 65536;
            }
            C1759780vmn c1759780vmn = new C1759780vmn();
            c1759780vmn.LIZ = 0.0f;
            c1759780vmn.LIZIZ = 0.0f;
            c1759780vmn.LIZJ = 1.0f;
            c1759780vmn.LIZLLL = 1.0f;
            c1759780vmn.LJ = true;
            c1759780vmn.LJFF = j;
            c1762960vrv.LIZ(c1759780vmn, 0, UserPublishActiveness.INVALID_VALUE, 7);
            return;
        }
        if (!((HashMap) c1762960vrv.f).containsKey(7)) {
            return;
        }
        Pair pair = (Pair) ((HashMap) c1762960vrv.f).get(7);
        c1762960vrv.removeTrackAlgorithm(((Integer) pair.second).intValue());
        ((HashMap) c1762960vrv.f).remove(pair);
    }

    @Override // X.AbstractC1762040vqR
    public final boolean processTouchEvent(VETouchPointer vETouchPointer, int i) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("ProcessTouchEventType", vETouchPointer.getEvent().ordinal());
        tEBundleObtain.setInt("PointerID", vETouchPointer.getPointerId());
        tEBundleObtain.setFloat("x", vETouchPointer.getX());
        tEBundleObtain.setFloat("y", vETouchPointer.getY());
        tEBundleObtain.setFloat("force", vETouchPointer.getForce());
        tEBundleObtain.setFloat("majorRadius", vETouchPointer.getMajorRadius());
        tEBundleObtain.setInt("pointerCount", i);
        tEBundleObtain.setInt("EffectRotation", c1762960vrv.j);
        tEBundleObtain.setInt("effectInterfaceName", 37);
        tEBundleObtain.setInt("effectEngineType", VEEffect.TEEffectEngineType.normal.ordinal());
        TEBundle tEBundleObtain2 = TEBundle.obtain();
        c1762960vrv.a.callEffectInterfaceWithResult(tEBundleObtain, tEBundleObtain2);
        boolean bool = tEBundleObtain2.getBool("processTouchEventResult");
        tEBundleObtain2.recycle();
        return bool;
    }

    @Override // X.AbstractC1762040vqR
    public final int setBeautyFace(int i, String str) throws JSONException {
        VEBeautyFilterParam vEBeautyFilterParam;
        int iAddTrackFilter;
        Pair pair = (Pair) ((HashMap) this.LJJIIJ).get(12);
        if (pair != null) {
            vEBeautyFilterParam = (VEBeautyFilterParam) pair.first;
            iAddTrackFilter = ((Integer) pair.second).intValue();
        } else {
            vEBeautyFilterParam = new VEBeautyFilterParam();
            iAddTrackFilter = -1;
        }
        if (i == 0 && iAddTrackFilter >= 0) {
            ((HashMap) this.LJJIIJ).remove(12);
            removeTrackFilter(iAddTrackFilter);
            return 0;
        }
        vEBeautyFilterParam.beautyType = i;
        if (str == null) {
            str = "";
        }
        vEBeautyFilterParam.beautyName = str;
        if (iAddTrackFilter >= 0) {
            updateTrackFilterParam(iAddTrackFilter, vEBeautyFilterParam);
        } else {
            iAddTrackFilter = addTrackFilter(0, 0, vEBeautyFilterParam, -1, -1);
        }
        if (pair == null) {
            pair = new Pair(vEBeautyFilterParam, Integer.valueOf(iAddTrackFilter));
        }
        ((HashMap) this.LJJIIJ).put(12, pair);
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public final int setFilterNew(String str, float f) {
        VEColorFilterParam vEColorFilterParam;
        int iIntValue;
        Pair pair = (Pair) ((HashMap) this.LJJIIJ).get(7);
        if (pair != null) {
            vEColorFilterParam = (VEColorFilterParam) pair.first;
            iIntValue = ((Integer) pair.second).intValue();
        } else {
            vEColorFilterParam = new VEColorFilterParam();
            iIntValue = -1;
        }
        if (str == null) {
            str = "";
        }
        vEColorFilterParam.leftFilterPath = str;
        vEColorFilterParam.rightFilterPath = "";
        vEColorFilterParam.position = 0.0f;
        vEColorFilterParam.intensity = f;
        vEColorFilterParam.rightIntensity = 0.0f;
        vEColorFilterParam.useFilterV3 = true;
        if (iIntValue >= 0) {
            updateTrackFilterParam(iIntValue, vEColorFilterParam);
        } else {
            pair = new Pair(vEColorFilterParam, Integer.valueOf(addTrackFilter(0, 0, vEColorFilterParam, -1, -1)));
        }
        ((HashMap) this.LJJIIJ).put(7, pair);
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public final void startPreviewAsync(Surface surface, VEListener.VECallListener vECallListener) {
        TECamera tECamera = this.LIZJ;
        if (tECamera != null) {
            tECamera.setEnableCameraNotify(true);
        }
        C1768290w0W.LIZ("startPreviewAsync");
        this.LJIL = vECallListener;
        C1768290w0W.LIZ("startPreview");
        this.LJJIJIL.set(false);
        int iLJJJLL = this.LIZIZ.LJJJLL(surface);
        C1768290w0W.LIZIZ();
        synchronized (this.LJJIZ) {
            VEVideoEncodeSettings vEVideoEncodeSettings = this.mVideoEncodeSettings;
            if (vEVideoEncodeSettings != null && this.LJJIL == null) {
                VERecordMode vERecordMode = this.mVERecordMode;
                if (vERecordMode == VERecordMode.DUET) {
                    C1761950vqI c1761950vqI = new C1761950vqI(this, this.mVEDuetSettings, vEVideoEncodeSettings.getVideoRes());
                    this.LJJIL = c1761950vqI;
                    c1761950vqI.onCreate();
                    this.LJJJI = CamWithVideoType.CAM_WITH_VIDEO_TYPE_DUET;
                } else if (vERecordMode == VERecordMode.REACTION) {
                    C1761940vqH c1761940vqH = new C1761940vqH(this, this.mVEReactSettings, this.mVideoEncodeSettings.getVideoRes());
                    this.LJJIL = c1761940vqH;
                    c1761940vqH.onCreate();
                    this.LJJJI = CamWithVideoType.CAM_WITH_VIDEO_TYPE_REACTION;
                }
            }
        }
        C1763970vtY.LJFF(0, iLJJJLL, "te_record_start_preview_ret");
        if (iLJJJLL != 0) {
            this.LJIL.onDone(iLJJJLL);
            this.LJIL = null;
        } else {
            LJIJ(surface);
        }
        C1768290w0W.LIZIZ();
    }

    @Override // X.AbstractC1762040vqR
    public final int stopPrePlay(VEListener.VECallListener vECallListener, C1761490vpY c1761490vpY) {
        this.LJLILLLLZI = true;
        if (LJIILJJIL()) {
            VEPrePlayParams vEPrePlayParams = new VEPrePlayParams();
            vEPrePlayParams.stopStrategy = 1;
            this.LIZIZ.LJJIJIIJIL("PrePlayParams", C1759740vmj.LJII(vEPrePlayParams));
        }
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setBool("Sync", c1761490vpY.LIZ);
        tEBundleObtain.setBool("RebuildTimeline", false);
        this.LIZIZ.LJJIJIIJIL("PrePlayStopParams", tEBundleObtain);
        this.LJIJI = vECallListener;
        if (this.LJ.LJIJ) {
            LJIIIIZZ(true, false);
        }
        return this.LIZIZ.LJJLIIIJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LIZIZ(com.ss.android.vesdk.VEGetFrameSettings r12, java.lang.String r13) {
        /*
            r11 = this;
            boolean r0 = r11.LJJJJZ
            r6 = 1
            java.lang.String r8 = "TERecorder"
            r5 = 0
            r9 = 0
            if (r0 != 0) goto L81
            int r0 = X.C1761930vqG.LIZLLL(r12)
            if (r0 != 0) goto L81
            android.view.Surface r7 = r11.LJJLIL
            com.ss.android.ttve.nativePort.TERecorderInterface r0 = r11.LIZIZ
            java.lang.String r2 = r0.LJIIZILJ()
            if (r2 == 0) goto L62
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "rect4PixelCopyStr="
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1765120vvP.LJI(r8, r0)
            java.lang.String r0 = ","
            java.lang.String[] r10 = r2.split(r0)
            int r1 = r10.length
            r0 = 4
            if (r1 != r0) goto L62
            android.graphics.Rect r4 = new android.graphics.Rect     // Catch: java.lang.NumberFormatException -> L56
            r0 = r10[r5]     // Catch: java.lang.NumberFormatException -> L56
            int r3 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.NumberFormatException -> L56
            r0 = r10[r6]     // Catch: java.lang.NumberFormatException -> L56
            int r2 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.NumberFormatException -> L56
            r0 = 2
            r0 = r10[r0]     // Catch: java.lang.NumberFormatException -> L56
            int r1 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.NumberFormatException -> L56
            r0 = 3
            r0 = r10[r0]     // Catch: java.lang.NumberFormatException -> L56
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.NumberFormatException -> L56
            r4.<init>(r3, r2, r1, r0)     // Catch: java.lang.NumberFormatException -> L56
            goto L63
        L56:
            r4 = move-exception
            java.lang.String r3 = "java/lang/NumberFormatException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.ve.ter"
            java.lang.String r0 = "cal16"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L62:
            r4 = r9
        L63:
            com.ss.android.vesdk.camera.TECamera r0 = r11.LIZJ
            X.0vqG r2 = X.C1761930vqG.LJ(r7, r4, r0)
            if (r2 == 0) goto L81
            com.ss.android.ttvecamera.TECameraServer r0 = com.ss.android.ttvecamera.TECameraServer.INSTANCE
            android.os.Handler r1 = r0.getHandler()
            X.0vhi r0 = new X.0vhi
            r0.<init>()
            if (r1 != 0) goto L7a
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = r11.LJJJJI
        L7a:
            int r0 = r2.LIZJ(r12, r9, r0, r1)
            if (r0 != 0) goto L86
            return r5
        L81:
            java.lang.String r0 = "Skip pixel copy cause by not support params."
            X.C1765120vvP.LJI(r8, r0)
        L86:
            int r0 = r11.LJJJJL
            r12.LJIILJJIL = r0
            com.ss.android.vesdk.VESize r0 = r11.LJJJJLI
            r12.LIZJ = r0
            java.lang.String r0 = ""
            r12.LJIILLIIL = r0
            r12.LJJII = r13
            boolean r0 = r11.LJLIL
            if (r0 == 0) goto Lac
            boolean r0 = r12.LJIILL
            if (r0 != 0) goto Lac
        L9c:
            r12.LJJIIZ = r6
            boolean r0 = r12.LJIILL
            if (r0 == 0) goto La5
            r11.LJI(r5)
        La5:
            com.ss.android.ttve.nativePort.TERecorderInterface r0 = r11.LIZIZ
            int r0 = r0.LJIILL(r12)
            return r0
        Lac:
            r6 = 0
            goto L9c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.vesdk.TERecorder.LIZIZ(com.ss.android.vesdk.VEGetFrameSettings, java.lang.String):int");
    }

    public final void LIZJ(ICameraPreview iCameraPreview, boolean z) {
        if (iCameraPreview.LIZ() != null) {
            this.mLastCameraFacing = iCameraPreview.LIZ().getCameraFacing();
        } else {
            VECameraSettings vECameraSettings = this.mCameraSettings;
            if (vECameraSettings != null) {
                this.mLastCameraFacing = vECameraSettings.getCameraFacing();
            }
        }
        VEMulticamMode vEMulticamMode = this.mMulticamEffectMode;
        if (vEMulticamMode != VEMulticamMode.DEFAULT_PRIMARY && vEMulticamMode != VEMulticamMode.FRONT_PRIMARY_MULTI_RENDER && vEMulticamMode != VEMulticamMode.BACK_PRIMARY_MULTI_RENDER) {
            TECamera tECamera = this.LIZJ;
            if (tECamera != null) {
                tECamera.start(iCameraPreview, z);
                return;
            }
            return;
        }
        VECameraSettings.CAMERA_FACING_ID camera_facing_id = this.mLastCameraFacing;
        if (camera_facing_id != VECameraSettings.CAMERA_FACING_ID.FACING_REAR_MAIN_FRONT_MAIN) {
            this.LIZIZ.LJJJI("DefaultFacing", camera_facing_id.ordinal());
        }
        this.LJLJJLL.LIZIZ();
        List<C1764030vte> listLIZJ = this.LIZJ.createCapturePipeline(iCameraPreview, z).LIZJ();
        List<C1764030vte> listLIZJ2 = this.LJLJJL.createCapturePipeline(iCameraPreview, z).LIZJ();
        Iterator<C1764030vte> it = listLIZJ.iterator();
        while (it.hasNext()) {
            this.LJLJJLL.LIZ(it.next());
        }
        for (C1764030vte c1764030vte : listLIZJ2) {
            c1764030vte.LJFF = false;
            this.LJLJJLL.LIZ(c1764030vte);
        }
        iCameraPreview.LJIJI(this.LJLJJLL);
        C1765120vvP.LJI("TERecorder", "_startCameraPreview, dual-camera");
    }

    @Override // X.AbstractC1762040vqR
    public final void setCustomVideoBg(String str, String str2) {
        synchronized (this.LJJIZ) {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                InterfaceC1762730vrY interfaceC1762730vrY = this.LJJIL;
                if (interfaceC1762730vrY != null && !(interfaceC1762730vrY instanceof C1761970vqK)) {
                    interfaceC1762730vrY.onDestroy();
                    this.LJJIL = null;
                }
                InterfaceC1762730vrY interfaceC1762730vrY2 = this.LJJIL;
                if (interfaceC1762730vrY2 == null) {
                    C1761970vqK c1761970vqK = new C1761970vqK(this, str, str2);
                    this.LJJIL = c1761970vqK;
                    c1761970vqK.onCreate();
                } else {
                    C1761970vqK c1761970vqK2 = (C1761970vqK) interfaceC1762730vrY2;
                    int i = c1761970vqK2.LIZLLL;
                    if (i >= 0) {
                        c1761970vqK2.LIZ.LJIIZILJ(0, i, true);
                        c1761970vqK2.LIZLLL = -1;
                    }
                    int i2 = c1761970vqK2.LJFF;
                    if (i2 != -1) {
                        c1761970vqK2.LIZ.LIZ.removeTrackFilter(i2);
                        c1761970vqK2.LJFF = -1;
                    }
                    c1761970vqK2.LIZIZ = str;
                    c1761970vqK2.LIZJ = str2;
                    c1761970vqK2.LJIIIZ();
                }
                this.LJJJI = CamWithVideoType.CAM_WITH_VIDEO_TYPE_VIDEO_GIF_BG;
            } else {
                this.LJJJI = CamWithVideoType.CAM_WITH_VIDEO_TYPE_NORMAL;
                InterfaceC1762730vrY interfaceC1762730vrY3 = this.LJJIL;
                if (interfaceC1762730vrY3 != null && (interfaceC1762730vrY3 instanceof C1761970vqK)) {
                    interfaceC1762730vrY3.onDestroy();
                    this.LJJIL = null;
                }
            }
        }
    }

    @Override // X.AbstractC1762040vqR
    public final int setReshapeParam(String str, Map<Integer, Float> map) throws JSONException {
        VEReshapeFilterParam vEReshapeFilterParam;
        int iAddTrackFilter;
        Pair pair = (Pair) ((HashMap) this.LJJIIJ).get(13);
        if (pair != null) {
            vEReshapeFilterParam = (VEReshapeFilterParam) pair.first;
            iAddTrackFilter = ((Integer) pair.second).intValue();
        } else {
            vEReshapeFilterParam = new VEReshapeFilterParam();
            iAddTrackFilter = -1;
        }
        if (str == null) {
            str = "";
        }
        vEReshapeFilterParam.resPath = str;
        for (Map.Entry<Integer, Float> entry : map.entrySet()) {
            if (entry.getKey().intValue() == 4) {
                vEReshapeFilterParam.eyeIntensity = entry.getValue().floatValue();
            } else if (entry.getKey().intValue() == 5) {
                vEReshapeFilterParam.cheekIntensity = entry.getValue().floatValue();
            }
        }
        if (iAddTrackFilter >= 0) {
            updateTrackFilterParam(iAddTrackFilter, vEReshapeFilterParam);
        } else {
            iAddTrackFilter = addTrackFilter(0, 0, vEReshapeFilterParam, -1, -1);
        }
        if (pair == null) {
            pair = new Pair(vEReshapeFilterParam, Integer.valueOf(iAddTrackFilter));
        }
        ((HashMap) this.LJJIIJ).put(13, pair);
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public final int setSafeArea(int i, VESafeAreaParams[] vESafeAreaParamsArr) {
        int length;
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("SafeType", i);
        if (vESafeAreaParamsArr == null) {
            length = 0;
        } else {
            length = vESafeAreaParamsArr.length;
            TEBundle[] tEBundleArr = new TEBundle[length];
            for (int i2 = 0; i2 < length; i2++) {
                VESafeAreaParams vESafeAreaParams = vESafeAreaParamsArr[i2];
                TEBundle tEBundleObtain2 = TEBundle.obtain();
                tEBundleObtain2.setInt("SafeType", vESafeAreaParams.safeType);
                tEBundleObtain2.setFloat("left", vESafeAreaParams.left);
                tEBundleObtain2.setFloat("top", vESafeAreaParams.top);
                tEBundleObtain2.setFloat("right", vESafeAreaParams.right);
                tEBundleObtain2.setFloat("bottom", vESafeAreaParams.bottom);
                tEBundleObtain2.setInt("safetype", vESafeAreaParams.safeType);
                tEBundleObtain2.setFloat("left", vESafeAreaParams.left);
                tEBundleObtain2.setFloat("top", vESafeAreaParams.top);
                tEBundleObtain2.setFloat("right", vESafeAreaParams.right);
                tEBundleObtain2.setFloat("bottom", vESafeAreaParams.bottom);
                tEBundleObtain.setHandle(String.valueOf(i2), tEBundleObtain2.getHandle());
                tEBundleArr[i2] = tEBundleObtain2;
            }
            for (int i3 = 0; i3 < length; i3++) {
                tEBundleArr[i3].recycle();
            }
        }
        tEBundleObtain.setInt("SafeAreaSize", length);
        tEBundleObtain.setInt("effectInterfaceName", 45);
        return c1762960vrv.a.callEffectInterface(tEBundleObtain);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [X.0vrv, com.ss.android.vesdk.VEEffect] */
    public TERecorder(Context context, AbstractC1757240vih abstractC1757240vih) throws JSONException {
        super(context, abstractC1757240vih, null);
        this.LJFF = new Object();
        this.LJII = null;
        this.LJIIL = null;
        this.LJIILIIL = new ArrayList();
        this.LJIILJJIL = new Object();
        this.LJIILL = null;
        this.LJIILLIIL = null;
        this.LJJIII = -1;
        HashMap map = new HashMap();
        this.LJJIIJ = map;
        this.LJJIIJZLJL = null;
        this.LJJIIZ = 0;
        this.LJJIIZI = -1;
        this.LJJIJ = -1;
        this.LJJIJIIJI = -1;
        this.LJJIJIIJIL = new Object();
        this.LJJIJIL = new AtomicBoolean(false);
        this.LJJIJL = false;
        this.LJJIJLIJ = false;
        this.LJJIL = null;
        this.LJJIZ = new Object();
        this.LJJJ = -1;
        this.LJJJI = CamWithVideoType.CAM_WITH_VIDEO_TYPE_NORMAL;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TERecorder_<init>_mMainHandler");
        this.LJJJJI = transmitHandler;
        this.LJJJJIZL = false;
        this.LJJJJJ = false;
        this.LJJJJJL = false;
        this.LJJJJL = 0;
        this.LJJJJLI = new VESize(360, 640);
        this.LJJJJZ = false;
        this.LJJJJZI = false;
        this.LJJJLZIJ = false;
        this.LJJJZ = false;
        this.LJJL = -1;
        this.LJJLI = null;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.LJJLIIIIJ = reentrantLock;
        this.LJJLIIIJ = reentrantLock.newCondition();
        ReentrantLock reentrantLock2 = new ReentrantLock();
        this.LJJLIIIJILLIZJL = reentrantLock2;
        this.LJJLIIIJJI = reentrantLock2.newCondition();
        ReentrantLock reentrantLock3 = new ReentrantLock();
        this.LJJLIIIJJIZ = reentrantLock3;
        this.LJJLIIIJL = reentrantLock3.newCondition();
        ReentrantLock reentrantLock4 = new ReentrantLock();
        this.LJJLIIIJLJLI = reentrantLock4;
        this.LJJLIIIJLLLLLLLZ = reentrantLock4.newCondition();
        this.LJJLIIJ = false;
        this.LJJLJ = VEPreviewRadio.RADIO_9_16.ordinal();
        this.LJJLJLI = new VESize(0, 0);
        this.LJJLL = 0.125f;
        this.LJJZ = 0;
        this.LJJZZI = new VESize(0, 0);
        this.LJJZZIII = VERecorder.VEMirrorMode.NO_MIRROR.ordinal();
        this.LJL = -1;
        this.LJLIIIL = false;
        this.LJLIIL = false;
        this.LJLIL = false;
        this.LJLILLLLZI = true;
        this.LJLJJLL = new C1763750vtC<>();
        this.LJLJL = new LinkedList();
        this.LJLJLJ = "shotScreen";
        this.LJLJLLL = false;
        this.LJLL = null;
        InterfaceC1755570vg0 interfaceC1755570vg0 = new InterfaceC1755570vg0() { // from class: X.0vqf
            @Override // X.InterfaceC1755570vg0
            public final void LIZLLL(int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPreviewSurface: ret = ");
                sb.append(i);
                C1765120vvP.LJI("TERecorder", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1755570vg0
            public final void LJ(double d) {
                C1765120vvP.LJII("TERecorder", "onOpenGLDrawBefore...");
                TERecorder tERecorder = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Render Draw Before: ");
                sb.append(d);
                tERecorder.LJIILLIIL(1004, 0, 0.0f, StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1755570vg0
            public final void LIZ(int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onOpenGLDestroy...ret:");
                sb.append(i);
                C1765120vvP.LJI("TERecorder", StringBuilderCache.release(sb));
                this.LIZ.LJLJJLL.LIZIZ();
                this.LIZ.LIZJ.release();
                this.LIZ.LJLJJL.release();
                TEVideoDataInterface tEVideoDataInterface = this.LIZ.LIZLLL;
                if (tEVideoDataInterface != null) {
                    tEVideoDataInterface.destroy();
                    this.LIZ.LIZLLL = null;
                }
                this.LIZ.LJIIIZ(1001, 0, "Render Env Destroy.");
                this.LIZ.LJIILLIIL(1001, 0, 0.0f, "Render Env Destroy.");
            }

            @Override // X.InterfaceC1755570vg0
            public final void LIZJ(int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CAMERA_COST onOpenGLCreate...ret:");
                sb.append(i);
                C1765120vvP.LJI("TERecorder", StringBuilderCache.release(sb));
                this.LIZ.LIZJ.createOESTextureIfNeed();
                TECamera tECamera = this.LIZ.LJLJJL;
                if (tECamera != null) {
                    tECamera.createOESTextureIfNeed();
                }
                TEVideoDataInterface tEVideoDataInterface = this.LIZ.LIZLLL;
                if (tEVideoDataInterface != null) {
                    tEVideoDataInterface.onGLEnvInited();
                }
                TERecorder tERecorder = this.LIZ;
                ICameraCapture iCameraCapture = tERecorder.LJI;
                if (iCameraCapture != null) {
                    tERecorder.LIZJ(iCameraCapture, false);
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                Iterator it = ((ArrayList) tERecorder.LJIIJ()).iterator();
                while (it.hasNext()) {
                    VECommonCallback vECommonCallback = (VECommonCallback) it.next();
                    if (vECommonCallback != null) {
                        vECommonCallback.onCallBackForTrack(1000, 0, 0.0f, jCurrentTimeMillis);
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("track for TET_RENDER_CREATED timeStamp:");
                sb2.append(System.currentTimeMillis());
                C1766350vxO.LIZLLL("TERecorder", StringBuilderCache.release(sb2));
                this.LIZ.LJIIIZ(1000, 0, "Render Env Created.");
                this.LIZ.LJIILLIIL(1000, 0, 0.0f, "Render Env Created.");
            }

            @Override // X.InterfaceC1755570vg0
            public final void LIZIZ(double d, int i) {
                C1765120vvP.LJII("TERecorder", "onOpenGLDrawAfter...");
                TERecorder tERecorder = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Render Draw After，timeStamp: ");
                sb.append(d);
                tERecorder.LJIILLIIL(1005, 0, 0.0f, StringBuilderCache.release(sb));
            }
        };
        this.LJLLI = -1;
        this.LJLLILLLL = false;
        this.LJLLJ = 3;
        this.LJLLL = null;
        if (VEConfigCenter.getInstance().getValue("veabtest_record_thread_priority", 0) == 0) {
            this.LJJIIJZLJL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
        }
        this.LJ = new TERecorderContext();
        TERecorderInterface tERecorderInterface = new TERecorderInterface();
        this.LIZIZ = tERecorderInterface;
        TECamera tECamera = new TECamera(tERecorderInterface.LJIIJ());
        this.LIZJ = tECamera;
        this.LJLJJL = new TECamera(tERecorderInterface.LJIILLIIL());
        tECamera.setOnCameraInfoListener(this);
        final TEEffectInterface tEEffectInterface = tERecorderInterface.LIZIZ;
        ?? r1 = new VEEffect(tEEffectInterface) { // from class: X.0vrv
        };
        this.LIZ = r1;
        r1.g = map;
        TEMessageClient tEMessageClient = new TEMessageClient();
        this.mSystemResManager = new TESystemResManager();
        boolean enableVBoost = getEnableVBoost();
        this.mIsEnableVBoost = enableVBoost;
        if (enableVBoost) {
            TESystemResManager tESystemResManager = this.mSystemResManager;
            C1763250vsO c1763250vsO = new C1763250vsO();
            tESystemResManager.LIZ = false;
            tESystemResManager.LIZIZ = c1763250vsO;
            CapabilityScheduler.registerApplication(context);
            C1766350vxO.LIZLLL("TEVBoostInterface", "init");
            tESystemResManager.LIZ = true;
        }
        TECallbackClient tECallbackClient = new TECallbackClient();
        this.LJIIJ = tECallbackClient;
        tECallbackClient.setOpenGLListeners(interfaceC1755570vg0);
        C1762100vqX c1762100vqX = new C1762100vqX(this);
        CallbackContextCarrier.captureAndSet(c1762100vqX);
        tECallbackClient.setCommonCallback(c1762100vqX);
        tEMessageClient.setErrorListener(new InterfaceC1755810vgO() { // from class: X.0vhU
            public AsyncContext _async_context;

            @Override // X.InterfaceC1755810vgO
            public final /* synthetic */ void LIZ(int i, int i2, float f, long j) {
            }

            @Override // X.InterfaceC1755810vgO
            public final void onCallback(int i, int i2, float f, String str) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Error:: type: 0x");
                    sb.append(Integer.toHexString(i));
                    sb.append("; msg: ");
                    sb.append(str);
                    C1765120vvP.LIZJ("TERecorder", StringBuilderCache.release(sb));
                    VECommonCallback vECommonCallback = this.LIZ.LJIILL;
                    if (vECommonCallback != null) {
                        vECommonCallback.onCallback(i, i2, f, str);
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }
        });
        tEMessageClient.setInfoListener(new InterfaceC1755810vgO() { // from class: X.0vqT
            public AsyncContext _async_context;

            @Override // X.InterfaceC1755810vgO
            public final void onCallback(int i, int i2, float f, String str) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZIZ(i, i2, f, str);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // X.InterfaceC1755810vgO
            public final void LIZ(int i, int i2, float f, long j) {
                VECommonCallback vECommonCallback = this.LIZ.LJIILLIIL;
                if (vECommonCallback != null) {
                    vECommonCallback.onCallBackForTrack(i, i2, f, j);
                }
            }

            public final void LIZIZ(int i, int i2, float f, String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Info:: type: 0x");
                sb.append(Integer.toHexString(i));
                sb.append("; msg: ");
                sb.append(str);
                C1765120vvP.LIZ("TERecorder", StringBuilderCache.release(sb));
                TERecorder tERecorder = this.LIZ;
                VECommonCallback vECommonCallback = tERecorder.LJIILLIIL;
                if (vECommonCallback != null) {
                    if (i == VEInfo.TE_RECORD_INFO_RECORDING_TIMESTAMP) {
                        vECommonCallback.onCallback(VEInfo.TE_RECORD_INFO_RECORDING_CLIP_TIMESTAMP, i2, tERecorder.LIZIZ.LJIILIIL("SegmentFrameTime"), str);
                    } else if (i == 1040) {
                        tERecorder.recordLagCount = i2;
                    } else if (i == 1098) {
                        tERecorder.recordSeriousLagCount = i2;
                    } else if (i == 1041) {
                        tERecorder.recordLagMaxDuration = i2;
                    } else if (i == 1043) {
                        tERecorder.recordLagTotalDuration = i2;
                    } else if (i == 1044) {
                        tERecorder.previewLagCount = i2;
                    } else if (i == 1099) {
                        tERecorder.previewSeriousLagCount = i2;
                    } else if (i == 1045) {
                        tERecorder.previewLagMaxDuration = i2;
                    } else if (i == 1046) {
                        tERecorder.previewLagTotalDuration = i2;
                    } else if (i == 1095) {
                        tERecorder.previewSubLagCount = i2;
                    } else if (i == 1096) {
                        tERecorder.previewSubLagMaxDuration = i2;
                    } else if (i == 1097) {
                        tERecorder.previewSubLagTotalDuration = i2;
                    } else if (i == 1091) {
                        tERecorder.recordRenderFps = 1000000.0f / i2;
                    } else if (i == 1092) {
                        tERecorder.recordWriteFps = 1000000.0f / i2;
                    }
                    this.LIZ.LJIILLIIL.onCallback(i, i2, f, str);
                }
            }
        });
        tERecorderInterface.LJJJJ(tEMessageClient, tECallbackClient);
        this.LJJLI = new C1763160vsF(this);
    }

    @Override // X.AbstractC1762040vqR
    public final void enableBachScan(boolean z, VEBachAlgorithmParam vEBachAlgorithmParam) {
        int i;
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setBool("EnableBachScan", z);
        tEBundleObtain.setBool("isUpdateAlgorithm", vEBachAlgorithmParam.LJFF);
        vEBachAlgorithmParam.LJFF = false;
        tEBundleObtain.setString("algorithmConfig", vEBachAlgorithmParam.algorithmConfig);
        tEBundleObtain.setInt("AlgorithmType", vEBachAlgorithmParam.getAlgorithmType());
        if (vEBachAlgorithmParam.getAlgorithmType() == 12) {
            VEBachObjectScanParam vEBachObjectScanParam = (VEBachObjectScanParam) vEBachAlgorithmParam;
            tEBundleObtain.setInt("ScanType", vEBachObjectScanParam.LJI);
            tEBundleObtain.setInt("ObjectDetectIntervalTimeMs", vEBachObjectScanParam.LJII);
            tEBundleObtain.setInt("MaxTrackNum", vEBachObjectScanParam.LJIIIIZZ);
            tEBundleObtain.setInt("MaxObjectNum", vEBachObjectScanParam.LJIIIZ);
        } else if (vEBachAlgorithmParam.getAlgorithmType() == 11) {
            VEBachQRCodeParam vEBachQRCodeParam = (VEBachQRCodeParam) vEBachAlgorithmParam;
            tEBundleObtain.setInt("FrameNum", vEBachQRCodeParam.LJIIIZ);
            if (VEConfigCenter.getInstance().getValue("ve_enable_hms_qr_scan", false).booleanValue()) {
                i = 2;
            } else {
                i = vEBachQRCodeParam.LJII;
            }
            tEBundleObtain.setLong("CodeType", i);
            tEBundleObtain.setInt("scanBehavior", vEBachQRCodeParam.LJIIJJI.ordinal());
            tEBundleObtain.setString("algorithmConfigJson", vEBachQRCodeParam.LJIILJJIL);
            tEBundleObtain.setString("guidePicAlgorithm", vEBachQRCodeParam.LJIILL);
            tEBundleObtain.setString("algorithmName", vEBachQRCodeParam.LJIILLIIL);
            tEBundleObtain.setBool("algorithmNameEnable", vEBachQRCodeParam.LJIIZILJ);
            tEBundleObtain.setBool("isMultiCode", vEBachQRCodeParam.LJIILIIL);
            tEBundleObtain.setString("modelPath", null);
        } else if (vEBachAlgorithmParam.getAlgorithmType() == 13) {
            C1762190vqg c1762190vqg = (C1762190vqg) vEBachAlgorithmParam;
            tEBundleObtain.setInt("detectFrameRate", c1762190vqg.LJI);
            tEBundleObtain.setFloat("threshold", c1762190vqg.LJII);
            tEBundleObtain.setInt("notQRCodeTimeOut", c1762190vqg.LJIIIIZZ);
            tEBundleObtain.setFloat("needZoomFactorToFrameHeight", c1762190vqg.LJIIIZ);
            tEBundleObtain.setFloat("maxFactorToFrameHeight", c1762190vqg.LJIIJ);
            tEBundleObtain.setBool("enableZoomBehavior", c1762190vqg.LJIIJJI);
            tEBundleObtain.setFloat("top", c1762190vqg.LJIIL);
            tEBundleObtain.setFloat("bottom", c1762190vqg.LJIILIIL);
            tEBundleObtain.setFloat("left", c1762190vqg.LJIILJJIL);
            tEBundleObtain.setFloat("right", c1762190vqg.LJIILL);
            tEBundleObtain.setFloat("percent", c1762190vqg.LJIILLIIL);
            tEBundleObtain.setFloat("maxZoomFactor", c1762190vqg.LJIIZILJ);
        } else if (vEBachAlgorithmParam.getAlgorithmType() == 16) {
            C1762920vrr c1762920vrr = (C1762920vrr) vEBachAlgorithmParam;
            tEBundleObtain.setBool("Enable", z);
            tEBundleObtain.setLong("CodeType", c1762920vrr.LJII);
            tEBundleObtain.setInt("detectFrameRate", c1762920vrr.LJI);
            tEBundleObtain.setBool("isMultiCode", false);
        }
        this.LIZIZ.LJJIJIIJIL("BachScan", tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final void renderFrame(VEFrame vEFrame, final VEGetFrameSettings vEGetFrameSettings) {
        if (this.LJJIJIL.get() && !VEConfigCenter.getInstance().getValue("ve_enable_multi_shotScreen", false).booleanValue()) {
            C1765120vvP.LJIIIIZZ("TERecorder", "Skip renderFrame cause by last shotScreen/getPreviewFrame/renderFrame not complete");
            vEGetFrameSettings.LJII.onResult(null, 0, 0);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderFrame, enableAsyncFix=");
        sb.append(this.LJLIIL);
        C1765120vvP.LJI("TERecorder", StringBuilderCache.release(sb));
        this.LJJIJIL.set(true);
        boolean zIsFromFrontCamera = vEFrame.isFromFrontCamera();
        ((LinkedList) this.LJLJL).offer(new Pair(Integer.valueOf(zIsFromFrontCamera ? 1 : 0), Long.valueOf(System.currentTimeMillis())));
        NativeCallbacks.IGetFrameCallback iGetFrameCallback = new NativeCallbacks.IGetFrameCallback() { // from class: X.0vhb
            @Override // com.ss.android.ttve.nativePort.NativeCallbacks.IGetFrameCallback
            public final void onResult(VEFrame vEFrame2, boolean z) throws JSONException {
                VEGetFrameSettings vEGetFrameSettings2;
                InterfaceC1756540vhZ interfaceC1756540vhZ;
                int i;
                if (!this.LIZIZ.LJLJL.isEmpty()) {
                    Pair pair = (Pair) ((LinkedList) this.LIZIZ.LJLJL).poll();
                    long jCurrentTimeMillis = System.currentTimeMillis() - ((Long) pair.second).longValue();
                    C1766350vxO.LIZLLL("TERecorder", "renderFrame cost " + jCurrentTimeMillis + "ms, facing = " + pair.first + ", isVEFrame=true");
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (vEFrame2 != null) {
                            i = 0;
                        } else {
                            i = -1;
                        }
                        jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, i);
                        jSONObject.put("cost", jCurrentTimeMillis);
                        jSONObject.put("cameraFacing", pair.first);
                        C1765520vw3.onEvent("vesdk_event_recorder_render_frame", jSONObject, "business");
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.ve.TERecorder$25", "ores", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                if (!z && (interfaceC1756540vhZ = (vEGetFrameSettings2 = vEGetFrameSettings).LJIIIZ) != null && vEGetFrameSettings2.LJ == VEGetFrameSettings.VEGetFrameEffectType.ORIGIN_AND_SOME_EFFECT) {
                    interfaceC1756540vhZ.LIZ(vEFrame2, 0);
                } else {
                    vEGetFrameSettings.LJII.LIZ(vEFrame2, 0);
                }
                this.LIZIZ.LJJIJIL.set(false);
            }

            /* JADX WARN: Removed duplicated region for block: B:21:0x009f  */
            @Override // com.ss.android.ttve.nativePort.NativeCallbacks.IGetFrameCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onResult(int[] r14, int r15, int r16, long r17, boolean r19) throws org.json.JSONException {
                /*
                    r13 = this;
                    com.ss.android.vesdk.TERecorder r0 = r13.LIZIZ
                    java.util.Queue<android.util.Pair<java.lang.Integer, java.lang.Long>> r0 = r0.LJLJL
                    boolean r0 = r0.isEmpty()
                    r9 = 0
                    r6 = r14
                    if (r0 != 0) goto L77
                    com.ss.android.vesdk.TERecorder r0 = r13.LIZIZ
                    java.util.Queue<android.util.Pair<java.lang.Integer, java.lang.Long>> r0 = r0.LJLJL
                    java.util.LinkedList r0 = (java.util.LinkedList) r0
                    java.lang.Object r5 = r0.poll()
                    android.util.Pair r5 = (android.util.Pair) r5
                    long r0 = java.lang.System.currentTimeMillis()
                    java.lang.Object r2 = r5.second
                    java.lang.Long r2 = (java.lang.Long) r2
                    long r2 = r2.longValue()
                    long r0 = r0 - r2
                    java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r2 = "renderFrame cost "
                    r3.append(r2)
                    r3.append(r0)
                    java.lang.String r2 = "ms, facing = "
                    r3.append(r2)
                    java.lang.Object r2 = r5.first
                    r3.append(r2)
                    java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r3)
                    java.lang.String r2 = "TERecorder"
                    X.C1766350vxO.LIZLLL(r2, r3)
                    org.json.JSONObject r4 = new org.json.JSONObject     // Catch: org.json.JSONException -> L68
                    r4.<init>()     // Catch: org.json.JSONException -> L68
                    java.lang.String r3 = "resultCode"
                    if (r6 == 0) goto L4f
                    r2 = 0
                    goto L50
                L4f:
                    r2 = -1
                L50:
                    r4.put(r3, r2)     // Catch: org.json.JSONException -> L68
                    java.lang.String r2 = "cost"
                    r4.put(r2, r0)     // Catch: org.json.JSONException -> L68
                    java.lang.String r1 = "cameraFacing"
                    java.lang.Object r0 = r5.first     // Catch: org.json.JSONException -> L68
                    r4.put(r1, r0)     // Catch: org.json.JSONException -> L68
                    java.lang.String r1 = "vesdk_event_recorder_render_frame"
                    java.lang.String r0 = "business"
                    X.C1765520vw3.onEvent(r1, r4, r0)     // Catch: org.json.JSONException -> L68
                    goto L77
                L68:
                    r4 = move-exception
                    java.lang.String r3 = "org/json/JSONException"
                    java.lang.String r2 = "1"
                    java.lang.String r1 = "c.s.a.ve.TERecorder$25"
                    java.lang.String r0 = "ores"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
                L77:
                    r8 = r16
                    r7 = r15
                    if (r19 != 0) goto L9f
                    com.ss.android.vesdk.VEGetFrameSettings r1 = r2
                    X.0vhZ r0 = r1.LJIIIZ
                    if (r0 == 0) goto L9f
                    com.ss.android.vesdk.VEGetFrameSettings$VEGetFrameEffectType r1 = r1.LJ
                    com.ss.android.vesdk.VEGetFrameSettings$VEGetFrameEffectType r0 = com.ss.android.vesdk.VEGetFrameSettings.VEGetFrameEffectType.ORIGIN_AND_SOME_EFFECT
                    if (r1 != r0) goto L9f
                    com.ss.android.ttve.model.VEFrame$ETEPixelFormat r12 = com.ss.android.ttve.model.VEFrame.ETEPixelFormat.TEPixFmt_RGBA8
                    r10 = r17
                    com.ss.android.ttve.model.VEFrame r1 = com.ss.android.ttve.model.VEFrame.createIntArrayFrame(r6, r7, r8, r9, r10, r12)
                    com.ss.android.vesdk.VEGetFrameSettings r0 = r2
                    X.0vhZ r0 = r0.LJIIIZ
                    r0.LIZ(r1, r9)
                L97:
                    com.ss.android.vesdk.TERecorder r0 = r13.LIZIZ
                    java.util.concurrent.atomic.AtomicBoolean r0 = r0.LJJIJIL
                    r0.set(r9)
                    return
                L9f:
                    com.ss.android.vesdk.VEGetFrameSettings r0 = r2
                    X.0vhK r0 = r0.LJII
                    r0.onResult(r6, r7, r8)
                    goto L97
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1756560vhb.onResult(int[], int, int, long, boolean):void");
            }
        };
        Bitmap bitmap = vEGetFrameSettings.LJJ;
        boolean zBooleanValue = VEConfigCenter.getInstance().getValue("ve_enable_render_frame_mem_opt", false).booleanValue();
        String strValueOf = this.LJLJLJ;
        if (VEConfigCenter.getInstance().getValue("ve_fix_multi_shotScreen_black", true).booleanValue()) {
            strValueOf = String.valueOf(System.currentTimeMillis());
        }
        this.LJIIJ.setGetFrameListener(iGetFrameCallback, strValueOf);
        vEGetFrameSettings.LJJII = strValueOf;
        ImageFrame imageFrameVEFrame2ImageFrame = TEFrameUtils.VEFrame2ImageFrame(vEFrame);
        if (imageFrameVEFrame2ImageFrame == null) {
            VEFrame.FrameBase frame = vEFrame.getFrame();
            VEFrame.ETEPixelFormat format = vEFrame.getFormat();
            VEFrame.ETEPixelFormat eTEPixelFormat = VEFrame.ETEPixelFormat.TEPixFmt_RGBA8;
            if (format == eTEPixelFormat && (frame instanceof VEFrame.IntArrayFrame)) {
                VEFrame.IntArrayFrame intArrayFrame = (VEFrame.IntArrayFrame) frame;
                if (zBooleanValue && intArrayFrame.getIntArray() != null) {
                    C1765120vvP.LJI("TERecorder", "renderFrame with mem opt.");
                    this.LJIIIZ = new TECameraFrameSetting(intArrayFrame.getIntArray(), intArrayFrame.getIntArray().length, vEFrame.getWidth(), vEFrame.getHeight(), vEFrame.getRotation(), VEFrame.ETEPixelFormat.TEPixFmt_ARGB8.ordinal());
                } else {
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(intArrayFrame.getIntArray(), vEFrame.getWidth(), vEFrame.getHeight(), Bitmap.Config.ARGB_8888);
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getByteCount());
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsToBuffer(byteBufferAllocate);
                    this.LJIIIZ = new TECameraFrameSetting(byteBufferAllocate.array(), byteBufferAllocate.capacity(), vEFrame.getWidth(), vEFrame.getHeight(), vEFrame.getRotation(), VEFrame.ETEPixelFormat.TEPixFmt_ARGB8.ordinal());
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                }
                if (bitmap != null) {
                    this.LJIIIZ.setDirectBitmap(bitmap);
                }
                if (this.mIsEnableVBoost) {
                    this.mSystemResManager.LIZ(new C1762800vrf(TESystemResManager.ActionType.BOOST_CPU, getVBoostTimeout()));
                }
                this.LIZIZ.LJJIIZ(this.LJIIIZ, vEGetFrameSettings, this.LJLIIL);
                return;
            }
            if (vEFrame.getFormat() == eTEPixelFormat && (frame instanceof VEFrame.BitmapFrame)) {
                Bitmap bitmap2 = vEFrame.toBitmap();
                if (zBooleanValue) {
                    this.LJIIIZ = new TECameraFrameSetting(bitmap2, bitmap2.getWidth(), bitmap2.getHeight(), vEFrame.getRotation(), VEFrame.ETEPixelFormat.TEPixFmt_ARGB8.ordinal());
                } else {
                    ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(bitmap2.getByteCount());
                    bitmap2.copyPixelsToBuffer(byteBufferAllocate2);
                    this.LJIIIZ = new TECameraFrameSetting(byteBufferAllocate2.array(), byteBufferAllocate2.capacity(), vEFrame.getWidth(), vEFrame.getHeight(), vEFrame.getRotation(), VEFrame.ETEPixelFormat.TEPixFmt_ARGB8.ordinal());
                    bitmap2.recycle();
                }
                if (bitmap != null) {
                    this.LJIIIZ.setDirectBitmap(bitmap);
                }
            } else {
                VEFrame.ETEPixelFormat format2 = vEFrame.getFormat();
                VEFrame.ETEPixelFormat eTEPixelFormat2 = VEFrame.ETEPixelFormat.TEPixFmt_OpenGL_RGBA8;
                if (format2 == eTEPixelFormat2 && (frame instanceof VEFrame.TextureDescFrame)) {
                    TECameraFrameSetting tECameraFrameSetting = new TECameraFrameSetting(((VEFrame.TextureDescFrame) frame).a, vEFrame.getWidth(), vEFrame.getHeight(), vEFrame.getRotation(), eTEPixelFormat2.ordinal());
                    this.LJIIIZ = tECameraFrameSetting;
                    this.LIZIZ.LJJIIZ(tECameraFrameSetting, vEGetFrameSettings, this.LJLIIL);
                    return;
                }
                if (vEFrame.getFormat() == VEFrame.ETEPixelFormat.TEPixFmt_OpenGL_OES && (vEFrame.getFrame() instanceof VEFrame.TextureFrame)) {
                    this.LJIIIZ = new TECameraFrameSetting(vEFrame.getTextureID(), 0, vEFrame.getWidth(), vEFrame.getHeight(), vEFrame.getRotation(), vEFrame.getTextureTransformMatrix(), zIsFromFrontCamera ? 1 : 0, vEFrame.getFormatOrdinal(), 0);
                    if (this.mIsEnableVBoost) {
                        this.mSystemResManager.LIZ(new C1762800vrf(TESystemResManager.ActionType.BOOST_CPU, getVBoostTimeout()));
                    }
                    this.LIZIZ.LJJIIZ(this.LJIIIZ, vEGetFrameSettings, this.LJLIIL);
                    return;
                }
                vEGetFrameSettings.LJII.onResult(null, 0, 0);
                this.LJJIJIL.set(false);
                return;
            }
        }
        int iOrdinal = 3;
        if (imageFrameVEFrame2ImageFrame.getBuf() != null) {
            if (imageFrameVEFrame2ImageFrame.getFormat() != -3) {
                iOrdinal = vEFrame.getFormat().ordinal();
            }
            this.LJIIIZ = new TECameraFrameSetting(imageFrameVEFrame2ImageFrame.getBuf(), imageFrameVEFrame2ImageFrame.getBuf().length, imageFrameVEFrame2ImageFrame.getWidth(), imageFrameVEFrame2ImageFrame.getHeight(), vEFrame.getRotation(), iOrdinal);
        } else if (vEFrame.getFormat() == VEFrame.ETEPixelFormat.TEPIXEL_FORMAT_YUV420) {
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 3, 3);
            ByteBuffer[] byteBufferArr = new ByteBuffer[3];
            new C1762650vrQ(imageFrameVEFrame2ImageFrame).LIZ(iArr, byteBufferArr);
            this.LJIIIZ = new TECameraFrameSetting(byteBufferArr[0], iArr[0], byteBufferArr[1], iArr[1], byteBufferArr[2], iArr[2], imageFrameVEFrame2ImageFrame.getWidth(), imageFrameVEFrame2ImageFrame.getHeight(), vEFrame.getRotation(), 0);
        } else if (imageFrameVEFrame2ImageFrame.getBitmap() != null) {
            C1765120vvP.LJIIIIZZ("TERecorder", "Not support now.");
        } else {
            C1765120vvP.LJIIIIZZ("TERecorder", "Not support now.");
        }
        int i = this.LJJJLL;
        if (i != 0) {
            vEGetFrameSettings.LJIILIIL = 360 - i;
            if (i == 90 || i == 270) {
                VESize vESize = vEGetFrameSettings.LIZIZ;
                vEGetFrameSettings.LIZIZ = new VESize(vESize.height, vESize.width);
            }
        }
        if (bitmap != null) {
            this.LJIIIZ.setDirectBitmap(bitmap);
        }
        if (this.mIsEnableVBoost) {
            this.mSystemResManager.LIZ(new C1762800vrf(TESystemResManager.ActionType.BOOST_CPU, getVBoostTimeout()));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("renderFrame isForceDriveRenderFrame=");
        sb2.append(vEGetFrameSettings.LJJIIZ);
        C1765120vvP.LJI("TERecorder", StringBuilderCache.release(sb2));
        this.LIZIZ.LJJIIZ(this.LJIIIZ, vEGetFrameSettings, this.LJLIIL);
        TECameraFrameSetting tECameraFrameSetting2 = this.LJIIIZ;
        if (tECameraFrameSetting2 != null && zBooleanValue) {
            tECameraFrameSetting2.release();
        }
    }

    @Override // X.AbstractC1762040vqR
    public final void setSubSurface(Surface surface, int i, int i2) {
        this.LIZIZ.LJJJJLI(surface, i, i2);
    }

    @Override // X.AbstractC1762040vqR
    public final int startRecord(String str, String str2, float f) {
        return LJIJI(str, f, str2, false);
    }

    @Override // X.AbstractC1762040vqR
    public final int updateTrack(int i, int i2, VETrackParams vETrackParams) {
        return LJIJJ(i, i2, vETrackParams, false);
    }

    @Override // X.AbstractC1762040vqR
    public final int changeSurfaceSync(Surface surface, int i, int i2) {
        LJIJ(surface);
        return this.LIZIZ.LJJIJLIJ(surface, i, i2);
    }

    @Override // X.AbstractC1762040vqR
    public final int seekTrack(int i, int i2, long j) {
        return this.LIZIZ.LJJJJJL(i, i2, 2, j * 1000, false);
    }

    public final int LIZLLL(int i, VETrackParams vETrackParams, boolean z) {
        TEBundle tEBundleLIZ = C1759740vmj.LIZ(vETrackParams);
        tEBundleLIZ.setInt("TrackType", i);
        tEBundleLIZ.setBool("UpdateTimeline", z);
        return this.LIZIZ.LJJIJIIJIL("AddTrack", tEBundleLIZ);
    }

    public final int LJIIZILJ(int i, int i2, boolean z) {
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("TrackIndex", i2);
        tEBundleObtain.setInt("TrackType", i);
        tEBundleObtain.setBool("UpdateTimeline", z);
        return this.LIZIZ.LJJIJIIJIL("RemoveTrack", tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final int changeSurface(Surface surface, int i, int i2) {
        LJIJ(surface);
        return this.LIZIZ.LJJIJL(surface, i, i2, null);
    }

    @Override // X.AbstractC1762040vqR
    public final int initFollowingShotWindow(String str, long j, long j2) {
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setString("FollowingShotFilePath", str);
        tEBundleObtain.setLong("FollowingShotTrimIn", j);
        tEBundleObtain.setLong("FollowingShotTrimOut", j2);
        return this.LIZIZ.LJJIJIIJIL("initFollowingShotWindow", tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final int preloadResources(long j, long j2, long j3) {
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setLong("FeatureType", j);
        tEBundleObtain.setLong("FeatureArg0", j2);
        tEBundleObtain.setLong("FeatureArg1", j3);
        return this.LIZIZ.LJJIJIIJIL("preloadResources", tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final int setTrackSpeed(int i, int i2, float f) {
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("TrackIndex", i);
        tEBundleObtain.setInt("TrackType", i2);
        tEBundleObtain.setFloat("TrackSpeed", f);
        return this.LIZIZ.LJJIJIIJIL("TrackSpeed", tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final int startPlayTrack(int i, int i2, boolean z) {
        return this.LIZIZ.LJJJJJL(i, i2, 0, -1L, z);
    }

    @Override // X.AbstractC1762040vqR
    public final int[] checkComposerNodeExclusion(String str, String str2, String str3) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 26);
        tEBundleObtain.setInt("effectEngineType", VEEffect.TEEffectEngineType.normal.ordinal());
        tEBundleObtain.setString("newNodePath", str);
        tEBundleObtain.setString("oldNodePath", str2);
        tEBundleObtain.setString("nodeKey", str3);
        TEBundle tEBundleObtain2 = TEBundle.obtain();
        c1762960vrv.a.callEffectInterfaceWithResult(tEBundleObtain, tEBundleObtain2);
        int[] intArray = tEBundleObtain2.getIntArray("checkComposerNodeExclusionRet");
        tEBundleObtain2.recycle();
        return intArray;
    }

    @Override // X.AbstractC1762040vqR
    public final void setExternalFaceMakeupOpacity(String str, float f, float f2) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 42);
        tEBundleObtain.setInt("effectEngineType", VEEffect.TEEffectEngineType.normal.ordinal());
        tEBundleObtain.setString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str);
        tEBundleObtain.setFloat("maleOpacity", f);
        tEBundleObtain.setFloat("femaleOpacity", f2);
        c1762960vrv.a.callEffectInterface(tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final int updateComposerNode(String str, String str2, float f) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 14);
        tEBundleObtain.setInt("effectEngineType", VEEffect.TEEffectEngineType.normal.ordinal());
        tEBundleObtain.setString("node path", str);
        tEBundleObtain.setString("node tag", str2);
        tEBundleObtain.setFloat("node value", f);
        return c1762960vrv.a.callEffectInterface(tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final void updateRotation(float f, float f2, float f3) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        int i = (int) f3;
        if (i < 0) {
            C1765120vvP.LJIIIIZZ(VEEffect.k, "updateRotation failed, rotation < 0.");
            return;
        }
        if (i > 360) {
            i %= 360;
        }
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 22);
        tEBundleObtain.setInt("effectEngineType", VEEffect.TEEffectEngineType.normal.ordinal());
        tEBundleObtain.setInt("effect orientation", i);
        c1762960vrv.a.callEffectInterface(tEBundleObtain);
    }

    public final void LJIILL(int i, int i2, String str) {
        boolean z;
        Iterator<InterfaceC1763150vsE> it = getRecorderStateExtListeners().iterator();
        while (it.hasNext()) {
            InterfaceC1763150vsE next = it.next();
            if (VEInfo.TE_RECORD_INFO_ENGINE_START == i) {
                next.LIZJ(i2, str);
                next.onInfo(i, i2, str);
                next.onInfo(1002, i2, str);
            } else if (VEInfo.TE_RECORD_INFO_VIDEO_HW_ENCODER_INIT == i) {
                int i3 = 1;
                if (i2 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                next.LIZIZ(z);
                if (i2 != 0) {
                    i3 = -1;
                }
                next.onInfo(1003, i3, "Init HardEncode");
            } else {
                next.onInfo(i, i2, str);
            }
        }
    }

    @Override // X.AbstractC1762040vqR
    public final int animateImageToPreview(String str, String str2, boolean z) {
        VEFrame vEFrameCreateByteBufferFrame;
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 34);
        if (!TextUtils.isEmpty(str2)) {
            Context context = VERuntime.getInstance().getContext();
            if (context == null) {
                return -108;
            }
            TEImageFactory.ImageInfo imageInfoDecodeFile = TEImageFactory.decodeFile(context.getContentResolver(), str2);
            if (imageInfoDecodeFile != null && (vEFrameCreateByteBufferFrame = VEFrame.createByteBufferFrame(imageInfoDecodeFile.getBitmap(), 0L)) != null) {
                tEBundleObtain.setByteBuffer("data", ((VEFrame.ByteBufferFrame) vEFrameCreateByteBufferFrame.getFrame()).getByteBuffer());
                tEBundleObtain.setInt("width", vEFrameCreateByteBufferFrame.getWidth());
                tEBundleObtain.setInt("height", vEFrameCreateByteBufferFrame.getHeight());
            } else {
                return -100;
            }
        }
        tEBundleObtain.setString("key", str);
        tEBundleObtain.setBool("forceSwitchGLThread", z);
        return c1762960vrv.a.callEffectInterface(tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final void setCustomVideoBg(String str, String str2, String str3) {
        synchronized (this.LJJIZ) {
            InterfaceC1762730vrY interfaceC1762730vrY = this.LJJIL;
            if (interfaceC1762730vrY != null && !(interfaceC1762730vrY instanceof C1761980vqL)) {
                interfaceC1762730vrY.onDestroy();
                this.LJJIL = null;
            }
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                if (this.LJJIL == null) {
                    C1761980vqL c1761980vqL = new C1761980vqL(this, str, str2, str3);
                    this.LJJIL = c1761980vqL;
                    c1761980vqL.onCreate();
                }
                ((C1761980vqL) this.LJJIL).LJIIIZ(str, str2, str3);
                this.LJJJI = CamWithVideoType.CAM_WITH_VIDEO_TYPE_VIDEO_BG;
            } else {
                this.LJJJI = CamWithVideoType.CAM_WITH_VIDEO_TYPE_NORMAL;
                InterfaceC1762730vrY interfaceC1762730vrY2 = this.LJJIL;
                if (interfaceC1762730vrY2 != null) {
                    interfaceC1762730vrY2.onDestroy();
                }
                this.LJJIL = null;
            }
        }
    }

    @Override // X.AbstractC1762040vqR
    public int setFaceMakeUp(String str, float f, float f2) throws JSONException {
        VEMakeUpFilterParam vEMakeUpFilterParam;
        int iAddTrackFilter;
        Pair pair = (Pair) ((HashMap) this.LJJIIJ).get(26);
        if (pair != null) {
            vEMakeUpFilterParam = (VEMakeUpFilterParam) pair.first;
            iAddTrackFilter = ((Integer) pair.second).intValue();
        } else {
            vEMakeUpFilterParam = new VEMakeUpFilterParam();
            iAddTrackFilter = -1;
        }
        if (str == null) {
            str = "";
        }
        vEMakeUpFilterParam.a = str;
        vEMakeUpFilterParam.b = f;
        vEMakeUpFilterParam.c = f2;
        if (iAddTrackFilter >= 0) {
            updateTrackFilterParam(iAddTrackFilter, vEMakeUpFilterParam);
        } else {
            iAddTrackFilter = addTrackFilter(0, 0, vEMakeUpFilterParam, -1, -1);
        }
        if (pair == null) {
            pair = new Pair(vEMakeUpFilterParam, Integer.valueOf(iAddTrackFilter));
        }
        ((HashMap) this.LJJIIJ).put(26, pair);
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public final int setFaceReshape(String str, float f, float f2) throws JSONException {
        VEReshapeFilterParam vEReshapeFilterParam;
        int iAddTrackFilter;
        Pair pair = (Pair) ((HashMap) this.LJJIIJ).get(13);
        if (pair != null) {
            vEReshapeFilterParam = (VEReshapeFilterParam) pair.first;
            iAddTrackFilter = ((Integer) pair.second).intValue();
        } else {
            vEReshapeFilterParam = new VEReshapeFilterParam();
            iAddTrackFilter = -1;
        }
        if (str == null) {
            str = "";
        }
        vEReshapeFilterParam.resPath = str;
        vEReshapeFilterParam.eyeIntensity = f;
        vEReshapeFilterParam.cheekIntensity = f2;
        if (iAddTrackFilter >= 0) {
            updateTrackFilterParam(iAddTrackFilter, vEReshapeFilterParam);
        } else {
            iAddTrackFilter = addTrackFilter(0, 0, vEReshapeFilterParam, -1, -1);
        }
        if (pair == null) {
            pair = new Pair(vEReshapeFilterParam, Integer.valueOf(iAddTrackFilter));
        }
        ((HashMap) this.LJJIIJ).put(13, pair);
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public final void setFilter(String str, String str2, float f) {
        VEColorFilterParam vEColorFilterParam;
        int iIntValue;
        Pair pair = (Pair) ((HashMap) this.LJJIIJ).get(7);
        if (pair != null) {
            vEColorFilterParam = (VEColorFilterParam) pair.first;
            iIntValue = ((Integer) pair.second).intValue();
        } else {
            vEColorFilterParam = new VEColorFilterParam();
            iIntValue = -1;
        }
        if (str == null) {
            str = "";
        }
        vEColorFilterParam.leftFilterPath = str;
        vEColorFilterParam.rightFilterPath = str2;
        vEColorFilterParam.position = f;
        if (iIntValue >= 0) {
            updateTrackFilterParam(iIntValue, vEColorFilterParam);
        } else {
            pair = new Pair(vEColorFilterParam, Integer.valueOf(addTrackFilter(0, 0, vEColorFilterParam, -1, -1)));
        }
        ((HashMap) this.LJJIIJ).put(7, pair);
    }

    @Override // X.AbstractC1762040vqR
    public final int setLandscape(int i, int i2, int i3) {
        VESize vESize;
        int i4 = this.LJJJLL;
        if (i4 == i) {
            return 0;
        }
        int iAbs = Math.abs(i4 - i);
        if (iAbs != 90 && iAbs != 270) {
            vESize = this.LJJJLIIL.getRenderSize();
        } else {
            vESize = new VESize(this.LJJJLIIL.getRenderSize().height, this.LJJJLIIL.getRenderSize().width);
        }
        int i5 = 360 - i;
        VEDisplaySettings.Builder builder = new VEDisplaySettings.Builder(this.LJJJLIIL);
        builder.setRenderSize(vESize);
        builder.setEffectRotation(i5);
        builder.setTranslateX(i2);
        builder.setTranslateY(i3);
        setDisplaySettings(builder.build());
        VEVideoEncodeSettings.Builder builder2 = new VEVideoEncodeSettings.Builder(1, this.mVideoEncodeSettings);
        builder2.setRotate(i5);
        changeVideoEncodeSettings(builder2.build());
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("FollowShotDegree", i);
        this.LIZIZ.LJJIJIIJIL("SetFollowShotDegree", tEBundleObtain);
        this.LJJJLL = i;
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public final int animateImagesToPreview(List<String> list, List<VEFrame> list2, boolean z) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            String[] strArr = new String[size];
            list.toArray(strArr);
            int[] iArr = new int[size];
            int[] iArr2 = new int[size];
            TEBundle tEBundleObtain = TEBundle.obtain();
            if (list2 != null && !list2.isEmpty()) {
                int size2 = list2.size();
                for (int i = 0; i < size && i < size2; i++) {
                    VEFrame vEFrame = list2.get(i);
                    String str = VEEffect.k;
                    if (vEFrame == null) {
                        C1765120vvP.LIZJ(str, "frame nullptr");
                        return -100;
                    }
                    if (!(vEFrame.getFrame() instanceof VEFrame.ByteBufferFrame)) {
                        C1765120vvP.LIZJ(str, "Only support ByteBufferFrame");
                        return -100;
                    }
                    ByteBuffer byteBuffer = ((VEFrame.ByteBufferFrame) vEFrame.getFrame()).getByteBuffer();
                    if (byteBuffer == null) {
                        C1765120vvP.LIZJ(str, "buffer nullptr");
                        return -100;
                    }
                    iArr[i] = vEFrame.getWidth();
                    iArr2[i] = vEFrame.getHeight();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("data");
                    sb.append(i);
                    tEBundleObtain.setByteBuffer(StringBuilderCache.release(sb), byteBuffer);
                }
            }
            tEBundleObtain.setInt("effectInterfaceName", 34);
            tEBundleObtain.setStringArray("keys", strArr);
            tEBundleObtain.setIntArray("widths", iArr);
            tEBundleObtain.setIntArray("heights", iArr2);
            tEBundleObtain.setBool("forceSwitchGLThread", z);
            return c1762960vrv.a.callEffectInterface(tEBundleObtain);
        }
        return -100;
    }

    @Override // X.AbstractC1762040vqR
    public final int setFilter(String str, float f, boolean z) {
        VEColorFilterParam vEColorFilterParam;
        int iIntValue;
        Pair pair = (Pair) ((HashMap) this.LJJIIJ).get(7);
        if (pair != null) {
            vEColorFilterParam = (VEColorFilterParam) pair.first;
            iIntValue = ((Integer) pair.second).intValue();
        } else {
            vEColorFilterParam = new VEColorFilterParam();
            iIntValue = -1;
        }
        if (str == null) {
            str = "";
        }
        vEColorFilterParam.leftFilterPath = str;
        vEColorFilterParam.intensity = f;
        vEColorFilterParam.useFilterResIntensity = z;
        if (iIntValue >= 0) {
            updateTrackFilterParam(iIntValue, vEColorFilterParam);
        } else {
            pair = new Pair(vEColorFilterParam, Integer.valueOf(addTrackFilter(0, 0, vEColorFilterParam, -1, -1)));
        }
        ((HashMap) this.LJJIIJ).put(7, pair);
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public final int updateClipsTimelineParam(int i, int i2, Map<Integer, VEClipTimelineParam> map) {
        if (map != null && !map.isEmpty()) {
            TEBundle tEBundleObtain = TEBundle.obtain();
            tEBundleObtain.setInt("TrackIndex", i2);
            tEBundleObtain.setInt("TrackType", i);
            int size = map.size();
            TEBundle[] tEBundleArr = new TEBundle[size];
            String[] strArr = new String[map.size()];
            int i3 = 0;
            for (Integer num : map.keySet()) {
                VEClipTimelineParam vEClipTimelineParam = map.get(num);
                TEBundle tEBundleObtain2 = TEBundle.obtain();
                tEBundleObtain2.setInt("TrimIn", vEClipTimelineParam.trimIn);
                tEBundleObtain2.setInt("TrimOut", vEClipTimelineParam.trimOut);
                tEBundleObtain2.setDouble("Speed", vEClipTimelineParam.speed);
                tEBundleObtain2.setBool("IsReverseCurveSpeed", vEClipTimelineParam.isReverseCurveSpeed);
                tEBundleObtain2.setFloatArray("CurveSpeedPointX", vEClipTimelineParam.curveSpeedPointX);
                tEBundleObtain2.setFloatArray("CurveSpeedPointY", vEClipTimelineParam.curveSpeedPointY);
                tEBundleObtain.setInt("ClipIndex", num.intValue());
                String strValueOf = String.valueOf(num);
                tEBundleObtain.setHandle(strValueOf, tEBundleObtain2.getHandle());
                tEBundleArr[i3] = tEBundleObtain2;
                strArr[i3] = strValueOf;
                i3++;
            }
            tEBundleObtain.setStringArray("ClipIndexes", strArr);
            int iLJJIJIIJIL = this.LIZIZ.LJJIJIIJIL("UpdateClipsTimelineParam", tEBundleObtain);
            for (int i4 = 0; i4 < size; i4++) {
                tEBundleArr[i4].recycle();
            }
            return iLJJIJIIJIL;
        }
        return -100;
    }

    public final void LJIIIZ(int i, int i2, String str) {
        int i3;
        if (i != 1000 && i != 1001 && i != VEInfo.TE_INFO_EFFECT_INIT && i != VEInfo.TE_INFO_DUET_DST_SIZE && i != VEInfo.TE_INFO_MULTIPLE_TRACK_EOF && i != (i3 = VEInfo.TE_INFO_DELETE_LAST_FRAG_DONE_NOTIFY) && i != VEInfo.TE_INFO_PREVIEW_FIRST_FRAME_SCREEN && i != VEInfo.TE_MSG_RECORD_ENOUGH_VIDEO_FRAME && i != VEInfo.TE_RECORD_INFO_START_RECORD && i != VEInfo.TE_RECORD_INFO_STOP_RECORD) {
            if (i == VEInfo.TE_RECORD_INFO_ENGINE_START) {
                if (i2 != -124) {
                    LJIILL(i, i2, str);
                }
                VEListener.VECallListener vECallListener = this.LJIL;
                if (vECallListener != null) {
                    vECallListener.onDone(i2);
                    this.LJIL = null;
                    return;
                }
                return;
            }
            if (i != VEInfo.TE_RECORD_INFO_VIDEO_HW_ENCODER_INIT && i != VEInfo.TE_RECORD_INFO_VIDEO_SW_ENCODER_INIT) {
                if (i == VEInfo.TE_RECORD_INFO_ENGINE_STOP) {
                    VEListener.VECallListener vECallListener2 = this.LJIJJ;
                    if (vECallListener2 != null) {
                        vECallListener2.onDone(0);
                        this.LJIJJ = null;
                    }
                    C1763970vtY.LJIIIZ(0);
                    return;
                }
                if (i == i3) {
                    VEListener.VECallListener vECallListener3 = this.LJJ;
                    if (vECallListener3 == null) {
                        return;
                    }
                    vECallListener3.onDone(i2);
                    return;
                }
                if (i == VEInfo.TE_INFO_CLEAR_ALL_FRAG_DONE_NOTIFY) {
                    return;
                }
                if (i == VEInfo.TE_INFO_PREVIEW_DISPLAY_CHANGED) {
                    LJIILL(1053, i2, str);
                    return;
                }
                if (i == VEInfo.TE_INFO_CHANGE_SURFACE) {
                    LJIILL(1071, i2, str);
                    return;
                }
                if (i == VEInfo.INFO_TITAN_START_RECORD_FIRST_FRAME) {
                    LJIILL(1080, i2, str);
                    return;
                }
                if (i == VEInfo.TE_INFO_RECORD_REACH_MAX_DURATION) {
                    LJIILL(1054, i2, str);
                    return;
                }
                if (i == 1022 || i == 1061) {
                    return;
                }
                if (i == 1050) {
                    LJIILL(1050, i2, String.valueOf(System.currentTimeMillis()));
                    return;
                }
                if (i != VEInfo.TE_RECORD_INFO_MIC_AUDIO_DELAY && i != VEInfo.TE_RECORD_INFO_MIC_AUDIO_DELAY_RET) {
                    int i4 = VEInfo.TE_INFO_PREVIEW_FIRST_FAKE_FRAME;
                    if (i == i4) {
                        LJIILL(i4, i2, str);
                        return;
                    }
                    if (i == VEInfo.TE_RECORD_INFO_ENGINE_START_RENDER) {
                        VEListener.VECallListener vECallListener4 = this.LJJIFFI;
                        if (vECallListener4 == null) {
                            return;
                        }
                        vECallListener4.onDone(0);
                        this.LJJIFFI = null;
                        return;
                    }
                    if (i == VEInfo.TE_MSG_MEDIA_ENGINE_RELEASE_GPU_RESOURCE) {
                        VEListener.VECallListener vECallListener5 = this.LJJII;
                        if (vECallListener5 == null) {
                            return;
                        }
                        vECallListener5.onDone(0);
                        this.LJJII = null;
                        return;
                    }
                    if (i == VEInfo.TE_RECORD_INFO_ENGINE_PAUSE_RENDER) {
                        VEListener.VECallListener vECallListener6 = this.LJJI;
                        if (vECallListener6 == null) {
                            return;
                        }
                        vECallListener6.onDone(0);
                        this.LJJI = null;
                        return;
                    }
                    int i5 = VEInfo.TE_MSG_EFFECT_EXPORT_RES_DONE;
                    if (i == i5) {
                        LJIILL(i5, i2, str);
                        return;
                    }
                    if (i == VEInfo.TE_MSG_AUDIO_GLITCH_HAPPEN) {
                        getClass();
                        return;
                    } else {
                        if (i != VEInfo.TE_MSG_AUDIO_GLITCH_INFO) {
                            return;
                        }
                        getClass();
                        getClass();
                        return;
                    }
                }
                LJIILL(i, i2, "");
                return;
            }
            LJIILL(i, i2, str);
            return;
        }
        LJIILL(i, i2, str);
    }

    @Override // X.AbstractC1762040vqR
    public final int alignTo(int i, int i2, int i3, int i4) {
        return this.LIZIZ.LIZ(i, i2, i3, i4);
    }

    @Override // X.AbstractC1762040vqR
    public final void notifyFollowShotSurfaceChanged(Surface surface, int i, int i2, boolean z) {
        this.LIZIZ.LJIL(surface, i, i2, z);
    }

    @Override // X.AbstractC1762040vqR
    public final void notifySurfaceChanged(int i, int i2, int i3, boolean z) {
        this.LIZIZ.LJJ(i, i2, i3, z);
    }

    @Override // X.AbstractC1762040vqR
    public final void clearDisplayColor(int i, int i2, int i3, int i4) {
        this.LIZIZ.LIZJ(i / 255.0f, i2 / 255.0f, i3 / 255.0f, i4 / 255.0f);
    }

    @Override // X.AbstractC1762040vqR
    public final void setBackground(int i, int i2, int i3, int i4) {
        this.LIZIZ.LJJIJ(i / 255.0f, i2 / 255.0f, i3 / 255.0f, i4 / 255.0f);
    }

    @Override // X.AbstractC1762040vqR
    public final void setFollowingShotWindowsBackground(int i, int i2, int i3, int i4) {
        this.LIZIZ.LJJJ(i / 255.0f, i2 / 255.0f, i3 / 255.0f, i4 / 255.0f);
    }

    @Override // X.AbstractC1762040vqR
    public final void setScanArea(float f, float f2, float f3, float f4) {
        getClass();
        C1765120vvP.LIZ("VEEffect", "Not supported yet.");
    }

    public final void LJIILLIIL(int i, int i2, float f, String str) {
        Iterator it = ((ArrayList) LJIIJ()).iterator();
        while (it.hasNext()) {
            VECommonCallback vECommonCallback = (VECommonCallback) it.next();
            if (vECommonCallback != null) {
                vECommonCallback.onCallback(i, i2, f, str);
            }
        }
    }

    public final int LJIJJ(int i, int i2, VETrackParams vETrackParams, boolean z) {
        TEBundle tEBundleLIZ = C1759740vmj.LIZ(vETrackParams);
        tEBundleLIZ.setInt("TrackIndex", i2);
        tEBundleLIZ.setInt("TrackType", i);
        tEBundleLIZ.setBool("UpdateTimeline", z);
        return this.LIZIZ.LJJIJIIJIL("UpdateTrack", tEBundleLIZ);
    }

    @Override // X.AbstractC1762040vqR
    public final int replaceComposerNodes(String[] strArr, int i, String[] strArr2, int i2) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        if (i2 > 0 && i == strArr.length && i2 == strArr2.length) {
            TEBundle tEBundleObtain = TEBundle.obtain();
            tEBundleObtain.setInt("effectInterfaceName", 19);
            tEBundleObtain.setInt("effectEngineType", VEEffect.TEEffectEngineType.normal.ordinal());
            tEBundleObtain.setStringArray("node paths old", strArr);
            tEBundleObtain.setStringArray("node paths new", strArr2);
            return c1762960vrv.a.callEffectInterface(tEBundleObtain);
        }
        return -100;
    }

    @Override // X.AbstractC1762040vqR
    public final void sendEffectMsg(int i, long j, long j2, String str) {
        synchronized (this.LJFF) {
            if (this.LJ.LJFF == 0) {
                C1765120vvP.LJIIIIZZ("TERecorder", "sendEffectMsg failed. TERecorder instance is destroying");
                return;
            }
            C1762960vrv c1762960vrv = this.LIZ;
            c1762960vrv.getClass();
            TEBundle tEBundleObtain = TEBundle.obtain();
            tEBundleObtain.setInt("effectInterfaceName", 24);
            tEBundleObtain.setInt("MsgID", i);
            tEBundleObtain.setLong("ARG1", j);
            tEBundleObtain.setLong("ARG2", j2);
            tEBundleObtain.setString("ARG3", str);
            c1762960vrv.a.callEffectInterface(tEBundleObtain);
        }
    }

    @Override // X.AbstractC1762040vqR
    public final void setFocus(float f, float f2, int i, int i2) {
        setFocus(new VEFocusSettings.Builder((int) f, (int) f2, i, i2, this.mContext.getResources().getDisplayMetrics().density).build());
    }

    @Override // X.AbstractC1762040vqR
    public final int slamDeviceConfig(boolean z, boolean z2, boolean z3, boolean z4) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 23);
        tEBundleObtain.setInt("effectEngineType", VEEffect.TEEffectEngineType.normal.ordinal());
        tEBundleObtain.setBool("slamDeviceConfig", true);
        tEBundleObtain.setBool("hasAcc", z);
        tEBundleObtain.setBool("hasGyr", z2);
        tEBundleObtain.setBool("hasGravity", z3);
        tEBundleObtain.setBool("hasOrientation", z4);
        c1762960vrv.a.callEffectInterface(tEBundleObtain);
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public final int slamProcessIngestAcc(double d, double d2, double d3, double d4) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 23);
        tEBundleObtain.setInt("effectEngineType", VEEffect.TEEffectEngineType.normal.ordinal());
        tEBundleObtain.setBool("slamProcessIngestAcc", true);
        tEBundleObtain.setDouble("ax", d);
        tEBundleObtain.setDouble("ay", d2);
        tEBundleObtain.setDouble("az", d3);
        tEBundleObtain.setDouble("timestamp", d4);
        c1762960vrv.a.callEffectInterface(tEBundleObtain);
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public final int slamProcessIngestGra(double d, double d2, double d3, double d4) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 23);
        tEBundleObtain.setInt("effectEngineType", VEEffect.TEEffectEngineType.normal.ordinal());
        tEBundleObtain.setBool("slamProcessIngestGra", true);
        tEBundleObtain.setDouble("gax", d);
        tEBundleObtain.setDouble("gay", d2);
        tEBundleObtain.setDouble("gaz", d3);
        tEBundleObtain.setDouble("timestamp", d4);
        c1762960vrv.a.callEffectInterface(tEBundleObtain);
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public final int slamProcessIngestGyr(double d, double d2, double d3, double d4) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 23);
        tEBundleObtain.setInt("effectEngineType", VEEffect.TEEffectEngineType.normal.ordinal());
        tEBundleObtain.setBool("slamProcessIngestGyr", true);
        tEBundleObtain.setDouble("grx", d);
        tEBundleObtain.setDouble("gry", d2);
        tEBundleObtain.setDouble("grz", d3);
        tEBundleObtain.setDouble("timestamp", d4);
        c1762960vrv.a.callEffectInterface(tEBundleObtain);
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public final int slamProcessTouchEventByType(int i, float f, float f2, int i2) {
        VEGesture.EventType eventType;
        if (i == 0) {
            eventType = VEGesture.EventType.TOUCH_DOWN;
        } else if (i == 1) {
            eventType = VEGesture.EventType.PAN;
        } else if (i == 2) {
            eventType = VEGesture.EventType.TOUCH_UP;
        } else if (i == 3) {
            eventType = VEGesture.EventType.TOUCH_LONG;
        } else {
            return -100;
        }
        VEGesture.GestureType gestureType = VEGesture.GestureType.values()[i2];
        VEGesture vEGesture = new VEGesture();
        vEGesture.LIZ = new C1762610vrM(eventType, gestureType, f, f2);
        return LJ(vEGesture);
    }

    @Override // X.AbstractC1762040vqR
    public final int slamSetInputText(String str, int i, int i2, String str2) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 100);
        tEBundleObtain.setString("InputText", str);
        tEBundleObtain.setInt("Arg1", i);
        tEBundleObtain.setInt("Arg2", i2);
        tEBundleObtain.setString("Arg3", str2);
        return c1762960vrv.a.callEffectInterface(tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final int updateMultiComposerNodes(int i, String[] strArr, String[] strArr2, float[] fArr) {
        C1762960vrv c1762960vrv = this.LIZ;
        c1762960vrv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 36);
        tEBundleObtain.setInt("effectEngineType", VEEffect.TEEffectEngineType.normal.ordinal());
        tEBundleObtain.setInt("node num", i);
        tEBundleObtain.setStringArray("node paths", strArr);
        tEBundleObtain.setStringArray("node keys", strArr2);
        tEBundleObtain.setFloatArray("values", fArr);
        return c1762960vrv.a.callEffectInterface(tEBundleObtain);
    }

    @Override // X.AbstractC1762040vqR
    public final void useAudioGraphOutput(boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        TERecorderContext tERecorderContext = this.LJ;
        tERecorderContext.LJIJ = z2;
        boolean z6 = true;
        if (z2) {
            tERecorderContext.LJIIZILJ = true;
            this.LIZIZ.LJJIJIIJI("EnableAudioGraphRefactor", true);
        } else {
            boolean zBooleanValue = VEConfigCenter.getInstance().getValue("ve_enable_titan_audio_graph_refactor", false).booleanValue();
            boolean zBooleanValue2 = VEConfigCenter.getInstance().getValue("ve_enable_lv_audio_graph_refactor", false).booleanValue();
            TERecorderContext tERecorderContext2 = this.LJ;
            if (!zBooleanValue && !zBooleanValue2) {
                z5 = false;
            } else {
                z5 = true;
            }
            tERecorderContext2.LJIIZILJ = z5;
            this.LIZIZ.LJJIJIIJI("EnableAudioGraphRefactor", z5);
            stopAudioRecorder(null);
            enableAudioRecorder(false, null);
        }
        LJIIIIZZ(z2, z4);
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setBool("UseAudioGraph", z2);
        tEBundleObtain.setBool("UseOutPut", z);
        tEBundleObtain.setBool("UseMicIn", z3);
        tEBundleObtain.setBool("UseBgm", z4);
        this.LIZIZ.LJJIJIIJIL("AudioGraphParam", tEBundleObtain);
        TERecorderInterface tERecorderInterface = this.LIZIZ;
        if (z2 && !z3) {
            z6 = false;
        }
        tERecorderInterface.LJJIJIIJI("UseMicIn", z6);
    }

    public final int LJIJI(String str, float f, String str2, boolean z) {
        long handle;
        VEAudioCaptureSettings vEAudioCaptureSettings;
        LJI(false);
        String str3 = this.LJ.LIZ;
        File file = new File(str3.substring(0, str3.length() - 1));
        if (!file.exists()) {
            if (!file.mkdirs()) {
                return -114;
            }
            C1765120vvP.LJI("TERecorder", "Record dir doesn't exists, create it successfully.");
        }
        if (z) {
            TERecorderContext tERecorderContext = this.LJ;
            tERecorderContext.LIZIZ = str;
            tERecorderContext.LIZJ = str;
            if (!((LinkedList) tERecorderContext.LIZLLL).offer(str) || !((LinkedList) this.LJ.LJ).offer(str)) {
                C1765120vvP.LIZJ("TERecorder", "add video path or audio error.");
            }
            this.LIZIZ.LJJJJL("VideoPath", str);
            this.LIZIZ.LJJJJL("AudioPath", str);
        } else if (!str.isEmpty() && !str2.isEmpty()) {
            TERecorderContext tERecorderContext2 = this.LJ;
            tERecorderContext2.LIZIZ = str;
            tERecorderContext2.LIZJ = str2;
            if (!((LinkedList) tERecorderContext2.LIZLLL).offer(str) || !((LinkedList) this.LJ.LJ).offer(str2)) {
                C1765120vvP.LIZJ("TERecorder", "add video path or audio error.");
            }
            this.LIZIZ.LJJJJL("VideoPath", str);
            this.LIZIZ.LJJJJL("AudioPath", str2);
        }
        synchronized (this.LJJIZ) {
            InterfaceC1762730vrY interfaceC1762730vrY = this.LJJIL;
            if (interfaceC1762730vrY != null && (interfaceC1762730vrY instanceof C1761980vqL)) {
                this.LIZIZ.LJJIJIIJI("AudioLoop", true);
                ((C1761980vqL) this.LJJIL).LJIILIIL(this.LJJIII, this.mBgmPath);
            }
        }
        if (LJIILIIL() && (vEAudioCaptureSettings = this.LJJJJ) != null) {
            TEBundle tEBundleObtain = TEBundle.obtain();
            tEBundleObtain.setInt("SampleRate", vEAudioCaptureSettings.getSampleRate());
            tEBundleObtain.setInt("Channels", vEAudioCaptureSettings.getChannel());
            tEBundleObtain.setInt("FramesPerBuffer", vEAudioCaptureSettings.getFramesPerBuffer());
            tEBundleObtain.setInt("BitsPerSample", vEAudioCaptureSettings.getBitSamples());
            this.LIZIZ.LJJIJIIJIL("CaptureSettings", tEBundleObtain);
        }
        if (this.mAttachAudioFromOther) {
            TERecorderInterface tERecorderInterface = this.LIZIZ;
            TEAudioDataInterface tEAudioDataInterface = this.LJJJIL;
            if (tEAudioDataInterface != null) {
                handle = tEAudioDataInterface.getHandle();
            } else {
                handle = 0;
            }
            tERecorderInterface.LJJJIL("AudioDataInterface", handle);
        }
        LJ(f);
        synchronized (this.LJJIZ) {
            InterfaceC1762730vrY interfaceC1762730vrY2 = this.LJJIL;
            if (interfaceC1762730vrY2 != null && (interfaceC1762730vrY2 instanceof C1761980vqL)) {
                this.LIZIZ.LJJIJIIJI("freezeAudioClock", true);
            }
        }
        int iLJJJLZIJ = this.LIZIZ.LJJJLZIJ(f);
        synchronized (this.LJJIZ) {
            if (iLJJJLZIJ == 0) {
                InterfaceC1762730vrY interfaceC1762730vrY3 = this.LJJIL;
                if (interfaceC1762730vrY3 != null) {
                    interfaceC1762730vrY3.LIZLLL(f);
                }
            }
        }
        C1763970vtY.LJFF(0, 1L, "te_titan_engine");
        C1763970vtY.LJFF(0, this.LJJJI.ordinal(), "te_record_type");
        C1763970vtY.LJFF(0, iLJJJLZIJ, "te_record_start_record_ret");
        return iLJJJLZIJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00a5  */
    @Override // X.AbstractC1762040vqR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setPreviewRatio(int r14, float r15, com.ss.android.vesdk.VESize r16, com.ss.android.vesdk.VESize r17) {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.vesdk.TERecorder.setPreviewRatio(int, float, com.ss.android.vesdk.VESize, com.ss.android.vesdk.VESize):void");
    }

    @Override // X.AbstractC1762040vqR
    public final int setRecordBGM(String str, long j, long j2, int i) {
        boolean z;
        if (getRecordStatus() != RecordStatus.RECORDING.ordinal() && getCurRecordMode() != VERecordMode.DUET) {
            if (!this.LJLILLLLZI) {
                C1765120vvP.LIZJ("TERecorder", "setRecordBGM could not be executed, after startPrePlay");
                return -105;
            }
            super.setRecordBGM(str, j, j2, i);
            if (TextUtils.isEmpty(str)) {
                TEBundle tEBundleObtain = TEBundle.obtain();
                int i2 = this.LJJIII;
                if (i2 >= 0) {
                    tEBundleObtain.setInt("TrackIndex", i2);
                    tEBundleObtain.setInt("TrackType", 1);
                    int iLJJIJIIJIL = this.LIZIZ.LJJIJIIJIL("RemoveTrack", tEBundleObtain);
                    if (iLJJIJIIJIL == 0) {
                        synchronized (this.LJJIZ) {
                            InterfaceC1762730vrY interfaceC1762730vrY = this.LJJIL;
                            if (interfaceC1762730vrY != null && (interfaceC1762730vrY instanceof C1761980vqL)) {
                                this.LIZIZ.LJJIJIIJI("FocusSingleAudioTrack", true);
                                ((C1761980vqL) this.LJJIL).LJIIJJI(this.LJJIII);
                            }
                        }
                        this.LJJIII = -1;
                    }
                    if (this.LJ.LJIIZILJ) {
                        if (!VEConfigCenter.getInstance().getValue("ve_enable_recorder_simply_project", false).booleanValue()) {
                            alignTo(this.LJJIII, 1, -1, 0);
                        } else {
                            alignTo(this.LJJIII, 1, -1, -1);
                            return iLJJIJIIJIL;
                        }
                    }
                    return iLJJIJIIJIL;
                }
            }
            if (LJIILJJIL()) {
                this.LIZIZ.LJJIJIIJI("FocusSingleAudioTrack", false);
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf((int) j));
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(Integer.valueOf((int) j2));
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(Double.valueOf(1.0d));
            if (i == 1) {
                z = true;
            } else {
                z = false;
            }
            TEBundle tEBundleObtain2 = TEBundle.obtain();
            tEBundleObtain2.setInt("TrackIndex", this.LJJIII);
            tEBundleObtain2.setInt("TrackType", 1);
            tEBundleObtain2.setStringArray("Paths", TEArrayUtils.toStringArray(arrayList));
            tEBundleObtain2.setIntArray("TrimIns", TEArrayUtils.toIntArray(arrayList2));
            tEBundleObtain2.setIntArray("TrimOuts", TEArrayUtils.toIntArray(arrayList3));
            tEBundleObtain2.setDoubleArray("Speeds", TEArrayUtils.toDoubleArray(arrayList4));
            tEBundleObtain2.setBool("Loop", z);
            int iLJJIJIIJIL2 = this.LIZIZ.LJJIJIIJIL("AudioStreamInfo", tEBundleObtain2);
            this.LJJIII = iLJJIJIIJIL2;
            if (this.LJ.LJIIZILJ) {
                alignTo(iLJJIJIIJIL2, 1, 1, 0);
            }
            return 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRecordBGM failed. Current record mode is ");
        sb.append(getCurRecordMode());
        C1765120vvP.LIZJ("TERecorder", StringBuilderCache.release(sb));
        return -105;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1762040vqR
    public final int tryRestore(List<C1760510vny> list, String str, int i, int i2) {
        setRecordBGM(str, i, 2147483647L, i2);
        int size = list.size();
        String[] strArr = new String[size];
        int[] iArr = new int[size];
        int[] iArr2 = new int[size];
        double[] dArr = new double[size];
        for (int i3 = 0; i3 < size; i3++) {
            if (!this.LJ.LIZLLL.isEmpty() && !this.LJ.LJ.isEmpty()) {
                strArr[i3] = ((LinkedList) this.LJ.LIZLLL).poll();
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LJ.LIZ);
                sb.append("/");
                sb.append(i3);
                sb.append("_frag_v");
                strArr[i3] = StringBuilderCache.release(sb);
            }
            iArr[i3] = 0;
            iArr2[i3] = (int) list.get(i3).LIZ;
            dArr[i3] = list.get(i3).LIZIZ;
        }
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setStringArray("Paths", strArr);
        tEBundleObtain.setIntArray("TrimIns", iArr);
        tEBundleObtain.setIntArray("TrimOuts", iArr2);
        tEBundleObtain.setDoubleArray("Speeds", dArr);
        tEBundleObtain.setInt("TrackType", 0);
        this.LIZIZ.LJJIJIIJIL("FillRecordedClips", tEBundleObtain);
        String[] strArr2 = new String[size];
        for (int i4 = 0; i4 < size; i4++) {
            if (!this.LJ.LIZLLL.isEmpty() && !this.LJ.LJ.isEmpty()) {
                strArr2[i4] = ((LinkedList) this.LJ.LJ).poll();
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.LJ.LIZ);
                sb2.append("/");
                sb2.append(i4);
                sb2.append("_frag_a");
                strArr2[i4] = StringBuilderCache.release(sb2);
            }
        }
        TEBundle tEBundleObtain2 = TEBundle.obtain();
        tEBundleObtain2.setStringArray("Paths", strArr2);
        tEBundleObtain2.setIntArray("TrimIns", iArr);
        tEBundleObtain2.setIntArray("TrimOuts", iArr2);
        tEBundleObtain2.setDoubleArray("Speeds", dArr);
        tEBundleObtain2.setInt("TrackType", 1);
        this.LIZIZ.LJJIJIIJIL("FillRecordedClips", tEBundleObtain2);
        int iLJJLIIIJLJLI = this.LIZIZ.LJJLIIIJLJLI();
        synchronized (this.LJJIZ) {
            InterfaceC1762730vrY interfaceC1762730vrY = this.LJJIL;
            if (interfaceC1762730vrY != null) {
                interfaceC1762730vrY.LJ();
            }
        }
        return iLJJLIIIJLJLI;
    }

    @Override // X.AbstractC1762040vqR
    public final int init(VECameraSettings vECameraSettings, VEVideoEncodeSettings vEVideoEncodeSettings, VEAudioEncodeSettings vEAudioEncodeSettings, String str, String str2) {
        throw new UnsupportedOperationException("Not supported yet in TERecorder");
    }

    @Override // X.AbstractC1762040vqR
    public final int concat(String str, String str2, int i, String str3, String str4) {
        return concat(str, str2, i, str3, str4, -1);
    }

    @Override // X.AbstractC1762040vqR
    public final void capture(int i, final boolean z, final boolean z2, InterfaceC1761600vpj interfaceC1761600vpj, InterfaceC1761590vpi interfaceC1761590vpi) {
        ICameraCapture iCameraCapture = this.LJI;
        if (iCameraCapture != null) {
            iCameraCapture.LJFF(new InterfaceC1764150vtq(z, z2) { // from class: X.0vqe
                @Override // X.InterfaceC1764150vtq
                public final /* synthetic */ void LIZIZ(Exception exc, VECameraSettings.CAMERA_FACING_ID camera_facing_id) {
                    VECameraSettings$PictureCallback$CC.$default$onTakenFail(this, exc, camera_facing_id);
                }

                @Override // X.InterfaceC1764150vtq
                public final void LIZ(Exception exc) throws NumberFormatException {
                    String[] strArrSplit;
                    C1765120vvP.LIZJ("TERecorder", O.C("capture failed, exception: ", exc.getMessage()));
                    String message = exc.getMessage();
                    if (message != null && (strArrSplit = message.split("errorCode=")) != null) {
                        try {
                            if (strArrSplit.length > 0) {
                                Integer.parseInt(strArrSplit[strArrSplit.length - 1]);
                            }
                        } catch (NumberFormatException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.ve.TERecorder$23", "onTakenFail", "java/lang/NumberFormatException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                    throw null;
                }

                @Override // X.InterfaceC1764150vtq
                public final void LIZJ(VEFrame vEFrame) {
                    int i2;
                    vEFrame.getClass();
                    this.LIZ.getClass();
                    TERecorder tERecorder = this.LIZ;
                    tERecorder.getClass();
                    int width = vEFrame.getWidth();
                    int height = vEFrame.getHeight();
                    VESize vESize = new VESize(height, width);
                    VESize renderSize = tERecorder.LJJJLIIL.getRenderSize();
                    VESize vESizeLJFF = TERecorder.LJFF(vESize, renderSize);
                    if (vESizeLJFF.width == 0 || vESizeLJFF.height == 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("originPicSize: ");
                        sb.append(vESize);
                        sb.append(", renderSize: ");
                        sb.append(renderSize);
                        sb.append(", pictureSize: ");
                        sb.append(vESizeLJFF);
                        sb.append(", surfaceSize: ");
                        sb.append(tERecorder.LJJLJLI);
                        sb.append(", ratio: ");
                        sb.append(tERecorder.LJJLJ);
                        sb.append(", mRenderSize: ");
                        sb.append(tERecorder.LJJZZI);
                        C1765120vvP.LIZJ("TERecorder", StringBuilderCache.release(sb));
                        if (tERecorder.mRenderView != null) {
                            VESize vESize2 = new VESize(width, height);
                            if (tERecorder.LJJLJ != VEPreviewRadio.RADIO_1_1.ordinal() && tERecorder.LJJLJ != VEPreviewRadio.RADIO_ROUND.ordinal()) {
                                tERecorder.mRenderView.getClass();
                                tERecorder.mRenderView.getClass();
                                VESize vESize3 = new VESize(0, 0);
                                int i3 = vESize3.width;
                                if (i3 != 0 && (i2 = vESize3.height) != 0) {
                                    int i4 = vESize2.width * i3;
                                    int i5 = vESize2.height * i2;
                                    if (i4 >= i5) {
                                        if (i4 > i5) {
                                            vESize2.width = (int) ((i5 * 1.0f) / i3);
                                        }
                                    } else {
                                        vESize2.height = (int) ((i4 * 1.0f) / i2);
                                    }
                                }
                            } else {
                                vESize2.width = vESize2.height;
                            }
                            vESizeLJFF.width = vESize2.height;
                            vESizeLJFF.height = vESize2.width;
                        }
                    }
                    throw null;
                }
            });
            return;
        }
        throw new IllegalStateException("No Camera capture to capture");
    }

    @Override // X.AbstractC1762040vqR
    public final int slamProcessPanEvent(float f, float f2, float f3, float f4, float f5) {
        VEGesture vEGesture = new VEGesture();
        vEGesture.LIZ = new C1762550vrG(f, f2, f3, f4, f5);
        return LJ(vEGesture);
    }

    @Override // X.AbstractC1762040vqR
    public final void tryRestoreAsync(final List<C1760510vny> list, final String str, final int i, final int i2, VEListener.VECallListener vECallListener) {
        this.LJIJJLI = vECallListener;
        if (this.LJJIIJZLJL == null) {
            this.LJJIIJZLJL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
        }
        this.LJJIIJZLJL.execute(new Runnable() { // from class: X.0vhg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int iTryRestore = this.e.tryRestore(list, str, i, i2);
                VEListener.VECallListener vECallListener2 = this.e.LJIJJLI;
                if (vECallListener2 != null) {
                    vECallListener2.onDone(iTryRestore);
                    this.e.LJIJJLI = null;
                }
            }
        });
    }

    @Override // X.AbstractC1762040vqR
    public final int[] updateReactionRegion(int i, int i2, int i3, int i4, float f) {
        C1765120vvP.LJI("TERecorder", "updateReactionRegion");
        VESize videoRes = this.mVideoEncodeSettings.getVideoRes();
        return new int[]{i, i2, i3, i4, 0, 0, videoRes.width, videoRes.height};
    }

    @Override // X.AbstractC1762040vqR
    public final void clearDisplayColor(int i, int i2, int i3, int i4, int i5) {
        float f = i / 255.0f;
        float f2 = i2 / 255.0f;
        float f3 = i3 / 255.0f;
        float f4 = i4 / 255.0f;
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setFloat("rgba-r", f);
        tEBundleObtain.setFloat("rgba-g", f2);
        tEBundleObtain.setFloat("rgba-b", f3);
        tEBundleObtain.setFloat("rgba-a", f4);
        tEBundleObtain.setInt("strategy", i5);
        this.LIZIZ.LJJIJIIJIL("clearDisplayColor", tEBundleObtain);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clearDisplayColor, red = ");
        sb.append(f);
        sb.append(", green = ");
        sb.append(f2);
        sb.append(", blue = ");
        sb.append(f3);
        sb.append(", alpha = ");
        sb.append(f4);
        sb.append(", strategy = ");
        sb.append(i5);
        C1765120vvP.LJI("TERecorder", StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC1762040vqR
    public final void renderFrame(Bitmap bitmap, int i, int i2, boolean z, InterfaceC1761520vpb interfaceC1761520vpb) {
        if (this.mIsEnableVBoost) {
            this.mSystemResManager.LIZ(new C1762800vrf(TESystemResManager.ActionType.BOOST_CPU, getVBoostTimeout()));
        }
        String strValueOf = this.LJLJLJ;
        if (VEConfigCenter.getInstance().getValue("ve_fix_multi_shotScreen_black", true).booleanValue()) {
            strValueOf = String.valueOf(System.currentTimeMillis());
        }
        VEFrame vEFrameCreateByteBufferFrame = VEFrame.createByteBufferFrame(bitmap, 0L);
        C1759690vme c1759690vme = new C1759690vme();
        VEGetFrameSettings.VEGetFrameType vEGetFrameType = VEGetFrameSettings.VEGetFrameType.RENDER_PICTURE_MODE;
        VEGetFrameSettings vEGetFrameSettings = c1759690vme.LIZ;
        vEGetFrameSettings.LIZ = vEGetFrameType;
        vEGetFrameSettings.LJFF = true;
        vEGetFrameSettings.LJ = VEGetFrameSettings.VEGetFrameEffectType.FULL_EFFECT;
        vEGetFrameSettings.LJI = VEGetFrameSettings.VEGetFrameFitMode.CENTER_CROP;
        VESize vESize = new VESize(i, i2);
        VEGetFrameSettings vEGetFrameSettings2 = c1759690vme.LIZ;
        vEGetFrameSettings2.LIZIZ = vESize;
        vEGetFrameSettings2.LJJII = strValueOf;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getByteCount());
        bitmap.copyPixelsToBuffer(byteBufferAllocate);
        TECameraFrameSetting tECameraFrameSetting = new TECameraFrameSetting(byteBufferAllocate.array(), byteBufferAllocate.capacity(), vEFrameCreateByteBufferFrame.getWidth(), vEFrameCreateByteBufferFrame.getHeight(), vEFrameCreateByteBufferFrame.getRotation(), VEFrame.ETEPixelFormat.TEPixFmt_ARGB8.ordinal());
        this.LJIIIZ = tECameraFrameSetting;
        this.LIZIZ.LJJIIZ(tECameraFrameSetting, vEGetFrameSettings2, false);
    }

    @Override // X.AbstractC1762040vqR
    public final void setFilterNew(String str, String str2, float f, float f2, float f3) {
        VEColorFilterParam vEColorFilterParam;
        int iIntValue;
        Pair pair = (Pair) ((HashMap) this.LJJIIJ).get(7);
        if (pair != null) {
            vEColorFilterParam = (VEColorFilterParam) pair.first;
            iIntValue = ((Integer) pair.second).intValue();
        } else {
            vEColorFilterParam = new VEColorFilterParam();
            iIntValue = -1;
        }
        if (str == null) {
            str = "";
        }
        vEColorFilterParam.leftFilterPath = str;
        if (str2 == null) {
            str2 = "";
        }
        vEColorFilterParam.rightFilterPath = str2;
        vEColorFilterParam.position = f;
        vEColorFilterParam.intensity = f2;
        vEColorFilterParam.rightIntensity = f3;
        vEColorFilterParam.useFilterV3 = true;
        if (iIntValue >= 0) {
            updateTrackFilterParam(iIntValue, vEColorFilterParam);
        } else {
            pair = new Pair(vEColorFilterParam, Integer.valueOf(addTrackFilter(0, 0, vEColorFilterParam, -1, -1)));
        }
        ((HashMap) this.LJJIIJ).put(7, pair);
    }

    @Override // X.AbstractC1762040vqR
    public final int shotScreen(int i, int i2, boolean z, boolean z2, final VERecorder.IBitmapShotScreenCallback iBitmapShotScreenCallback) {
        final boolean z3;
        VEGetFrameSettings.VEGetFrameEffectType vEGetFrameEffectType;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = null;
        if (this.LJJIJIL.get() && !VEConfigCenter.getInstance().getValue("ve_enable_multi_shotScreen", false).booleanValue()) {
            C1765120vvP.LJIIIIZZ("TERecorder", "Last screenshot not complete");
            iBitmapShotScreenCallback.LIZ(-1, null);
            return -1;
        }
        if (!this.LJIIIIZZ.isSyncCapture() && VEConfigCenter.getInstance().getValue("ve_titan_shot_screen_opt", 0) == 0) {
            z3 = false;
        } else {
            z3 = true;
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        }
        final VEGetFrameSettings vEGetFrameSettings = new C1759690vme().LIZ;
        this.LJJIJIL.set(true);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC1756390vhK interfaceC1756390vhK = new InterfaceC1756390vhK() { // from class: X.0vhM
            public final AtomicBoolean LIZ = new AtomicBoolean(false);

            @Override // X.InterfaceC1756390vhK
            public final void LIZ(VEFrame vEFrame, int i3) {
                Bitmap bitmap;
                int i4 = 0;
                this.LJFF.LJJIJIL.set(false);
                if (VEConfigCenter.getInstance().getValue("ve_enable_rec_pixel_copy_strategy", 0) == 0) {
                    return;
                }
                C1763970vtY.LJFF(0, System.currentTimeMillis() - jCurrentTimeMillis, "te_record_shot_screen_time");
                if (this.LIZ.get()) {
                    return;
                }
                this.LIZ.set(true);
                if (vEFrame != null) {
                    try {
                        bitmap = vEFrame.toBitmap();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.ve.TERecorder$13", "ores", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                } else {
                    bitmap = null;
                }
                VERecorder.IBitmapShotScreenCallback iBitmapShotScreenCallback2 = iBitmapShotScreenCallback;
                if (bitmap == null) {
                    i4 = -111;
                }
                iBitmapShotScreenCallback2.LIZ(i4, bitmap);
            }

            /* JADX WARN: Code restructure failed: missing block: B:11:0x0030, code lost:
            
                if (r5 == null) goto L12;
             */
            @Override // X.InterfaceC1756390vhK
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onResult(int[] r5, int r6, int r7) {
                /*
                    r4 = this;
                    java.util.concurrent.atomic.AtomicBoolean r1 = r4.LIZ
                    r0 = 1
                    r1.set(r0)
                    long r0 = java.lang.System.currentTimeMillis()
                    long r2 = r4
                    long r0 = r0 - r2
                    r2 = 0
                    java.lang.String r3 = "te_record_shot_screen_time"
                    X.C1763970vtY.LJFF(r2, r0, r3)
                    com.ss.android.vesdk.TERecorder r0 = r4.LJFF
                    java.util.concurrent.atomic.AtomicBoolean r0 = r0.LJJIJIL
                    r0.set(r2)
                    boolean r0 = r6
                    if (r0 == 0) goto L30
                    com.ss.android.vesdk.VEGetFrameSettings r0 = r7
                    android.graphics.Bitmap r1 = r0.LJJ
                    if (r1 == 0) goto L30
                    if (r5 != 0) goto L3b
                    if (r6 <= 0) goto L32
                    if (r7 <= 0) goto L32
                    com.ss.android.vesdk.VERecorder$IBitmapShotScreenCallback r0 = r8
                    r0.LIZ(r2, r1)
                    return
                L30:
                    if (r5 != 0) goto L3b
                L32:
                    com.ss.android.vesdk.VERecorder$IBitmapShotScreenCallback r2 = r8
                    r1 = 0
                    r0 = -111(0xffffffffffffff91, float:NaN)
                    r2.LIZ(r0, r1)
                    return
                L3b:
                    android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
                    android.graphics.Bitmap r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(r5, r6, r7, r0)
                    com.ss.android.vesdk.VERecorder$IBitmapShotScreenCallback r0 = r8
                    r0.LIZ(r2, r1)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1756410vhM.onResult(int[], int, int):void");
            }
        };
        VEGetFrameSettings.VEMirrorMode vEMirrorMode = VEGetFrameSettings.VEMirrorMode.NO_MIRROR;
        int i3 = this.LJJZZIII;
        if (i3 != 0) {
            if (i3 == 1) {
                vEMirrorMode = VEGetFrameSettings.VEMirrorMode.X_MIRROR;
            } else if (i3 == 2) {
                vEMirrorMode = VEGetFrameSettings.VEMirrorMode.Y_MIRROR;
            }
        }
        vEGetFrameSettings.LIZ = VEGetFrameSettings.VEGetFrameType.NORMAL_GET_FRAME_MODE;
        vEGetFrameSettings.LJFF = z;
        if (z2) {
            vEGetFrameEffectType = VEGetFrameSettings.VEGetFrameEffectType.FULL_EFFECT;
        } else {
            vEGetFrameEffectType = VEGetFrameSettings.VEGetFrameEffectType.NO_EFFECT;
        }
        vEGetFrameSettings.LJ = vEGetFrameEffectType;
        vEGetFrameSettings.LJI = VEGetFrameSettings.VEGetFrameFitMode.CENTER_CROP;
        vEGetFrameSettings.LIZIZ = new VESize(i, i2);
        vEGetFrameSettings.LJIIJJI = vEMirrorMode;
        vEGetFrameSettings.LJJ = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        vEGetFrameSettings.LJII = interfaceC1756390vhK;
        vEGetFrameSettings.LJIILL = this.LJJJJJ;
        return getPreviewFrame(vEGetFrameSettings);
    }

    @Override // X.AbstractC1762040vqR
    public final int init(VECameraSettings vECameraSettings, VEVideoEncodeSettings vEVideoEncodeSettings, VEAudioEncodeSettings vEAudioEncodeSettings, VEPreviewSettings vEPreviewSettings, String str, String str2) {
        VECameraCapture vECameraCapture = new VECameraCapture();
        vECameraCapture.setCameraStateListener(this.mCameraStateListener);
        int iInit = vECameraCapture.init(this.mContext, vECameraSettings);
        if (iInit != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VECameraCapture init failed, ret = ");
            sb.append(iInit);
            C1765120vvP.LIZJ("TERecorder", StringBuilderCache.release(sb));
            return iInit;
        }
        return init((ICameraCapture) vECameraCapture, vEVideoEncodeSettings, vEAudioEncodeSettings, vEPreviewSettings, str, str2, false);
    }

    @Override // X.AbstractC1762040vqR
    public final int concat(String str, String str2, int i, String str3, String str4, int i2) throws IOException {
        boolean z;
        if (this.LIZIZ.LJIJJLI()) {
            C1763970vtY.LJFF(0, -105L, "te_record_concat_ret");
            return -105;
        }
        AbstractC1757240vih abstractC1757240vih = this.mResManager;
        if (this.LJIIJJI && this.LJ.LJJIIJZLJL != TERecorderContext.MicConfig.ENABLE) {
            z = true;
        } else {
            z = false;
        }
        VERecordData vERecordDataCreate = VERecordData.create(abstractC1757240vih, z);
        if (vERecordDataCreate == null) {
            return -100;
        }
        int size = vERecordDataCreate.getSegmentData().size();
        if (size <= 0) {
            C1765120vvP.LIZJ("VEUtils", "frag count is 0");
            C1763970vtY.LJFF(0, -100L, "te_record_concat_ret");
            return -100;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String[] strArr = new String[size];
        String[] strArr2 = new String[size];
        long[] jArr = new long[size];
        long[] jArr2 = new long[size];
        int i3 = 0;
        do {
            strArr[i3] = vERecordDataCreate.getSegmentData().get(i3).mVideo;
            jArr2[i3] = vERecordDataCreate.getSegmentData().get(i3).mVideoLength;
            strArr2[i3] = vERecordDataCreate.getSegmentData().get(i3).mAudio;
            jArr[i3] = vERecordDataCreate.getSegmentData().get(i3).mAudioLength;
            vERecordDataCreate.getSegmentData().get(i3);
            i3++;
        } while (i3 < size);
        vERecordDataCreate.concatVideo = str;
        vERecordDataCreate.concatAudio = str2;
        int iConcatRecordFrag = TEVideoUtils.concatRecordFrag(strArr, jArr2, strArr2, jArr, vERecordDataCreate.isUseMusic(), 0, str3, str4, vERecordDataCreate.concatVideo, vERecordDataCreate.concatAudio);
        C1763970vtY.LJFF(0, iConcatRecordFrag, "te_record_concat_ret");
        C1763970vtY.LJFF(0, System.currentTimeMillis() - jCurrentTimeMillis, "te_record_concat_time");
        return iConcatRecordFrag;
    }

    @Override // X.AbstractC1762040vqR
    public final int shotScreen(int i, int i2, boolean z, boolean z2, final VERecorder.IVEFrameShotScreenCallback iVEFrameShotScreenCallback, boolean z3) {
        VEGetFrameSettings.VEGetFrameEffectType vEGetFrameEffectType;
        if (this.LJJJJZ) {
            C1765120vvP.LIZJ("TERecorder", "mNeedTwoFrame should not be open");
            iVEFrameShotScreenCallback.onShotScreen(null, -100);
            return -1;
        }
        if (this.LJIIIIZZ.isSyncCapture()) {
            C1765120vvP.LIZJ("TERecorder", "isSyncCapture should not be open");
        }
        if (z && z2) {
            C1765120vvP.LIZJ("TERecorder", "needEffect and needOriginPic are true");
            iVEFrameShotScreenCallback.onShotScreen(null, -100);
            return -1;
        }
        if (this.LJJIJIL.get() && !VEConfigCenter.getInstance().getValue("ve_enable_multi_shotScreen", false).booleanValue()) {
            C1765120vvP.LJIIIIZZ("TERecorder", "Last screenshot not complete");
            iVEFrameShotScreenCallback.onShotScreen(null, -1);
            return -1;
        }
        this.LJJIJIL.set(true);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        VESize vESize = new VESize(i, i2);
        if (this.mIsBindingViewMode && this.LJJJLIIL != null) {
            VESize vESize2 = new VESize(i, i2);
            VESize renderSize = this.LJJJLIIL.getRenderSize();
            if (renderSize != null && renderSize.width > 0 && renderSize.height > 0) {
                VESize vESizeLJFF = LJFF(vESize2, renderSize);
                if (vESizeLJFF.width > 0 && vESizeLJFF.height > 0) {
                    vESize = vESizeLJFF;
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("aspect shot screen size err: ");
                    sb.append(vESizeLJFF);
                    C1766350vxO.LIZIZ("TERecorder", StringBuilderCache.release(sb));
                }
            }
        }
        VEGetFrameSettings.VEMirrorMode vEMirrorMode = VEGetFrameSettings.VEMirrorMode.NO_MIRROR;
        int i3 = this.LJJZZIII;
        if (i3 != 0) {
            if (i3 == 1) {
                vEMirrorMode = VEGetFrameSettings.VEMirrorMode.X_MIRROR;
            } else if (i3 == 2) {
                vEMirrorMode = VEGetFrameSettings.VEMirrorMode.Y_MIRROR;
            }
        }
        InterfaceC1756390vhK interfaceC1756390vhK = new InterfaceC1756390vhK() { // from class: X.0vhN
            @Override // X.InterfaceC1756390vhK
            public final void LIZ(VEFrame vEFrame, int i4) {
                C1763970vtY.LJFF(0, System.currentTimeMillis() - jCurrentTimeMillis, "te_record_shot_hd_screen_time");
                this.LIZJ.LJJIJIL.set(false);
                iVEFrameShotScreenCallback.onShotScreen(vEFrame, i4);
            }

            @Override // X.InterfaceC1756390vhK
            public final void onResult(int[] iArr, int i4, int i5) {
                C1763970vtY.LJFF(0, System.currentTimeMillis() - jCurrentTimeMillis, "te_record_shot_hd_screen_time");
                this.LIZJ.LJJIJIL.set(false);
                C1765120vvP.LIZJ("TERecorder", "onResult in shotScreen should not be called");
                iVEFrameShotScreenCallback.onShotScreen(null, -200);
            }
        };
        VEGetFrameSettings.VEResultType vEResultType = VEGetFrameSettings.VEResultType.RGBA_ARRAY;
        if (this.LJJJJJL && !this.LJJJJLL.isEmpty()) {
            vEResultType = VEGetFrameSettings.VEResultType.TEXTURE;
        } else {
            this.LJJJJLL = "";
        }
        C1759690vme c1759690vme = new C1759690vme();
        VEGetFrameSettings.VEGetFrameType vEGetFrameType = VEGetFrameSettings.VEGetFrameType.NORMAL_GET_FRAME_MODE;
        VEGetFrameSettings vEGetFrameSettings = c1759690vme.LIZ;
        vEGetFrameSettings.LIZ = vEGetFrameType;
        vEGetFrameSettings.LJFF = true;
        if (z) {
            vEGetFrameEffectType = VEGetFrameSettings.VEGetFrameEffectType.FULL_EFFECT;
        } else {
            vEGetFrameEffectType = VEGetFrameSettings.VEGetFrameEffectType.NO_EFFECT;
        }
        vEGetFrameSettings.LJ = vEGetFrameEffectType;
        vEGetFrameSettings.LJI = VEGetFrameSettings.VEGetFrameFitMode.CENTER_CROP;
        vEGetFrameSettings.LIZIZ = vESize;
        vEGetFrameSettings.LJII = interfaceC1756390vhK;
        vEGetFrameSettings.LJIIL = false;
        vEGetFrameSettings.LJIILL = this.LJJJJJ;
        vEGetFrameSettings.LJIIZILJ = vEResultType;
        vEGetFrameSettings.LJIJI = this.LJJJJLL;
        vEGetFrameSettings.LJIIJJI = vEMirrorMode;
        return getPreviewFrame(vEGetFrameSettings);
    }

    @Override // X.AbstractC1762040vqR
    public final void capture(int i, int i2, int i3, boolean z, boolean z2, InterfaceC1761600vpj interfaceC1761600vpj, InterfaceC1761590vpi interfaceC1761590vpi) {
        if (this.LJI != null) {
        } else {
            throw new IllegalStateException("No Camera capture to capture");
        }
    }

    @Override // X.AbstractC1762040vqR
    public final void concatAsync(final String str, final String str2, final int i, final String str3, final String str4, final VEListener.VECallListener vECallListener, final int i2) {
        if (this.LJJIIJZLJL == null) {
            this.LJJIIJZLJL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
        }
        this.LJJIIJZLJL.execute(new Runnable() { // from class: X.0vhf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int iConcat = this.h.concat(str, str2, i, str3, str4, i2);
                VEListener.VECallListener vECallListener2 = vECallListener;
                if (vECallListener2 != null) {
                    vECallListener2.onDone(iConcat);
                }
            }
        });
    }

    @Override // X.AbstractC1762040vqR
    public final int init(ICameraCapture iCameraCapture, VEVideoEncodeSettings vEVideoEncodeSettings, VEAudioEncodeSettings vEAudioEncodeSettings, VEPreviewSettings vEPreviewSettings, String str, String str2, boolean z) {
        VECameraSettings vECameraSettingsLIZ;
        boolean z2;
        VERecordMode vERecordMode;
        long handle;
        int i;
        attachCameraCapture(iCameraCapture);
        if (iCameraCapture == null) {
            vECameraSettingsLIZ = null;
        } else {
            vECameraSettingsLIZ = iCameraCapture.LIZ();
        }
        this.mCameraSettings = vECameraSettingsLIZ;
        if (vECameraSettingsLIZ != null && vECameraSettingsLIZ.getOutputMode() == VECameraSettings.CAMERA_OUTPUT_MODE.SURFACE_FRAME && this.mCameraSettings.getCameraType() != VECameraSettings.CAMERA_TYPE.TYPE1) {
            this.mCameraSettings.setOutPutMode(VECameraSettings.CAMERA_OUTPUT_MODE.SURFACE);
        }
        TERecorderContext tERecorderContext = this.LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(File.separator);
        tERecorderContext.LIZ = StringBuilderCache.release(sb);
        if (!this.mIsBindingViewMode) {
            if (vEPreviewSettings.getDisplaySettings() != null) {
                VEDisplaySettings.Builder builder = new VEDisplaySettings.Builder(vEPreviewSettings.getDisplaySettings());
                builder.setRenderSize(vEPreviewSettings.getRenderSize());
                this.LJJJLIIL = builder.build();
            } else {
                VEDisplaySettings.Builder builder2 = new VEDisplaySettings.Builder();
                builder2.setRenderSize(vEPreviewSettings.getRenderSize());
                this.LJJJLIIL = builder2.build();
            }
        }
        this.LJ.LJI = vEPreviewSettings.getRecordContentType();
        this.LJ.LJII = vEPreviewSettings.isEnableDynamicRecordContentType();
        TERecorderContext tERecorderContext2 = this.LJ;
        tERecorderContext2.LJIIIIZZ = vEPreviewSettings.mEnableHDR10BitRecordType;
        tERecorderContext2.LJIIIZ = vEPreviewSettings.mHDR10BitDynamicRangeProfile;
        tERecorderContext2.LJIIJJI = vEPreviewSettings.needPostProcess();
        this.LJ.LIZLLL = new LinkedList();
        this.LJ.LJ = new LinkedList();
        this.LJ.LJIIJ = vEPreviewSettings.isRecordEffectContentHighSpeed();
        this.LJ.LJIILJJIL = vEPreviewSettings.isEnable2DEngineEffect();
        this.LJ.LJIILIIL = vEPreviewSettings.isEnableEffectAmazingEngine();
        this.LJ.LJIILLIIL = vEPreviewSettings.isFollowShotIndependentThread();
        this.LJ.LJJI = vEPreviewSettings.isVideoDecodeUseSetMultiTrackStatus();
        this.LJ.LJJIFFI = vEPreviewSettings.getHwDecodeConfig();
        this.LJ.LJJII = vEPreviewSettings.isEnableTitanAudioOpt();
        this.LJ.LJJIIJ = vEPreviewSettings.isEnablePlayAVSyncOpt();
        boolean zBooleanValue = VEConfigCenter.getInstance().getValue("ve_enable_titan_audio_graph_refactor", false).booleanValue();
        boolean zBooleanValue2 = VEConfigCenter.getInstance().getValue("ve_enable_lv_audio_graph_refactor", false).booleanValue();
        TERecorderContext tERecorderContext3 = this.LJ;
        if (!zBooleanValue && !zBooleanValue2) {
            z2 = false;
        } else {
            z2 = true;
        }
        tERecorderContext3.LJIIZILJ = z2;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("enableAudioGraphRefactor: ");
        sb2.append(this.LJ.LJIIZILJ);
        C1765120vvP.LJI("TERecorder", StringBuilderCache.release(sb2));
        VEConfigCenter.getInstance().updateConfigToNative("ve_enable_recorder_photo_delay_opt");
        TERecorderContext tERecorderContext4 = this.LJ;
        tERecorderContext4.LJIJI = true;
        tERecorderContext4.LJIJJ = vEPreviewSettings.getAudioDecodeTimeOpt();
        VEConfigCenter.ValuePkt value = VEConfigCenter.getInstance().getValue("ve_enable_render_encode_resolution_align4");
        if (value != null && value.getValue() != null) {
            VEVideoEncodeSettings.ENCODE_STANDARD encode_standard = VEVideoEncodeSettings.ENCODE_STANDARD.values()[vEVideoEncodeSettings.getEncodeStandard()];
            VEVideoEncodeSettings.Builder builder3 = new VEVideoEncodeSettings.Builder(1, vEVideoEncodeSettings);
            if (((Boolean) value.getValue()).booleanValue()) {
                i = 4;
            } else {
                i = 16;
            }
            builder3.setResolutionAlignment(i);
            if (vEVideoEncodeSettings.isEnableHdr10BitEncode()) {
                builder3.setEncodeStandard(encode_standard);
            }
            this.mVideoEncodeSettings = builder3.build();
        } else {
            this.mVideoEncodeSettings = vEVideoEncodeSettings;
        }
        this.mAudioEncodeSettings = vEAudioEncodeSettings;
        this.LJIIIIZZ = vEPreviewSettings;
        this.mDetectModelsDir = str2;
        this.LJLJLLL = z;
        C1763970vtY.LIZ(0);
        C1763970vtY.LIZJ(0);
        C1763970vtY.LJFF(0, 1L, "te_titan_engine");
        if (this.LJ.LJFF != 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("initInternalRecorder called in a invalid state: ");
            sb3.append(this.LJ.LJFF);
            sb3.append("should be : ");
            sb3.append(0);
            C1765120vvP.LIZJ("TERecorder", StringBuilderCache.release(sb3));
            return -105;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("create audio capture VERecordMode is ");
        sb4.append(this.mVERecordMode);
        C1765120vvP.LJI("TERecorder", StringBuilderCache.release(sb4));
        if ((VERuntime.getInstance().isEnableAudioCapture() && !this.mAttachAudioFromOther) || (vERecordMode = this.mVERecordMode) == VERecordMode.KARAOKE || vERecordMode == VERecordMode.KARAOKE_PURE_AUDIO || vERecordMode == VERecordMode.DUET_KARAOKE) {
            this.mVEAudioCapture = new VEAudioCapture();
            TEAudioDataInterface tEAudioDataInterface = new TEAudioDataInterface();
            this.LJJJIL = tEAudioDataInterface;
            this.mVEAudioCapture.addCaptureListener(tEAudioDataInterface);
            this.mVEAudioCapture.setAudioDeviceChangeListener(this.LJJLI);
        }
        this.LJ.LJJIIZ = this.LJIIIIZZ.getRenderSize();
        this.LJ.LJIJJLI = this.LJIIIIZZ.isEnableRenderLayer();
        this.LJ.LJIL = this.LJIIIIZZ.isEnableModelHotUpdate();
        this.LJ.LJJ = this.LJIIIIZZ.isEnablePassEffectWhenNoEffectFilter();
        int iLJIJJ = this.LIZIZ.LJIJJ(this.LJ, this.mVideoEncodeSettings, this.mAudioEncodeSettings, this.LJIIIIZZ);
        if (iLJIJJ == 0) {
            this.LJ.LJFF = 1;
        }
        if (this.LJIIIIZZ.isEnableRenderLayer()) {
            LJIIL();
        }
        if (!this.LJIIIIZZ.isEnablePassEffectWhenNoEffectFilter() && !this.LJIIIIZZ.isEnableModelHotUpdate() && !this.LJIIIIZZ.isEnableRenderLayer()) {
            VEFocusRunEffectFilter vEFocusRunEffectFilter = new VEFocusRunEffectFilter();
            int i2 = this.LJJJ;
            if (i2 >= 0) {
                updateTrackFilterParam(i2, vEFocusRunEffectFilter);
            } else {
                this.LJJJ = addTrackFilter(0, 0, vEFocusRunEffectFilter, -1, -1);
            }
        }
        VEARCoreParam vEARCoreParam = new VEARCoreParam();
        vEARCoreParam.setEnableARCore(this.LJLJLLL);
        setARCoreParam(vEARCoreParam);
        if (this.mAttachAudioFromOther && this.LJJJIL == null) {
            this.LJJJIL = new TEAudioDataInterface();
        }
        TERecorderInterface tERecorderInterface = this.LIZIZ;
        TEAudioDataInterface tEAudioDataInterface2 = this.LJJJIL;
        if (tEAudioDataInterface2 != null) {
            handle = tEAudioDataInterface2.getHandle();
        } else {
            handle = 0;
        }
        tERecorderInterface.LJJJIL("AudioDataInterface", handle);
        if (this.mAttachAudioFromOther) {
            TERecorderContext tERecorderContext5 = this.LJ;
            if (tERecorderContext5.LJIIZILJ) {
                tERecorderContext5.LJIILL = true;
                this.LIZIZ.LJJIJIIJI("AudioCapturingForSomeScenes", true);
            }
        }
        this.LIZIZ.LJJJJJ(new TEMemMonitor(this.mContext));
        this.LIZIZ.LJI();
        this.LJLIIL = VEConfigCenter.getInstance().getValue("ve_enable_render_frame_async_fix", false).booleanValue();
        this.LJLIL = VEConfigCenter.getInstance().getValue("ve_enable_stop_cam_repeating_before_capture", false).booleanValue();
        return iLJIJJ;
    }

    @Override // X.AbstractC1762040vqR
    public final int shotScreen(final String str, final int i, final int i2, boolean z, boolean z2, final Bitmap.CompressFormat compressFormat, final InterfaceC1756310vhC interfaceC1756310vhC) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        VEGetFrameSettings.VEGetFrameEffectType vEGetFrameEffectType;
        if (this.LJJIJIL.get() && !VEConfigCenter.getInstance().getValue("ve_enable_multi_shotScreen", false).booleanValue()) {
            C1765120vvP.LJIIIIZZ("TERecorder", "Last screenshot not complete");
            interfaceC1756310vhC.LIZ(-1);
            return -1;
        }
        this.LJJIJIL.set(true);
        if (this.LJJJJZI) {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        } else {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = null;
        }
        final VEGetFrameSettings vEGetFrameSettings = new C1759690vme().LIZ;
        InterfaceC1756390vhK interfaceC1756390vhK = new InterfaceC1756390vhK() { // from class: X.0vig
            public final AtomicBoolean LIZ = new AtomicBoolean(false);

            @Override // X.InterfaceC1756390vhK
            public final void LIZ(VEFrame vEFrame, int i3) throws IOException {
                Bitmap bitmap;
                this.LJII.LJJIJIL.set(false);
                if (VEConfigCenter.getInstance().getValue("ve_enable_rec_pixel_copy_strategy", 0) == 0 || this.LIZ.get()) {
                    return;
                }
                this.LIZ.set(true);
                if (this.LJII.LJJJJZI) {
                    Bitmap bitmap2 = vEGetFrameSettings.LJJ;
                    if (bitmap2 == null || i <= 0 || i2 <= 0 || bitmap2.isRecycled()) {
                        interfaceC1756310vhC.LIZ(-111);
                        return;
                    }
                } else if (vEFrame == null && vEGetFrameSettings.LJJ == null) {
                    interfaceC1756310vhC.LIZ(-111);
                    return;
                }
                Bitmap bitmap3 = vEGetFrameSettings.LJJ;
                if (bitmap3 != null && !bitmap3.isRecycled()) {
                    bitmap = vEGetFrameSettings.LJJ;
                } else {
                    bitmap = vEFrame.toBitmap();
                }
                if (str.endsWith(".rgba")) {
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getByteCount());
                    bitmap.copyPixelsToBuffer(byteBufferAllocate);
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(str);
                        fileOutputStream.write(byteBufferAllocate.array());
                        fileOutputStream.close();
                    } catch (FileNotFoundException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.ve.TERecorder$12", "ores", "java/io/FileNotFoundException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.ve.TERecorder$12", "ores", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                } else {
                    C1765130vvQ.LIZ(bitmap, str, compressFormat);
                }
                bitmap.recycle();
                interfaceC1756310vhC.LIZ(0);
            }

            @Override // X.InterfaceC1756390vhK
            public final void onResult(int[] iArr, int i3, int i4) throws IOException {
                this.LIZ.set(true);
                this.LJII.LJJIJIL.set(false);
                if (this.LJII.LJJJJZI) {
                    Bitmap bitmap = vEGetFrameSettings.LJJ;
                    if (bitmap == null || i3 <= 0 || i4 <= 0 || bitmap.isRecycled()) {
                        interfaceC1756310vhC.LIZ(-111);
                        return;
                    }
                } else if (iArr == null && vEGetFrameSettings.LJJ == null) {
                    interfaceC1756310vhC.LIZ(-111);
                    return;
                }
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = vEGetFrameSettings.LJJ;
                if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 == null) {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iArr, i3, i4, Bitmap.Config.ARGB_8888);
                }
                if (str.endsWith(".rgba")) {
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2.getByteCount());
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2.copyPixelsToBuffer(byteBufferAllocate);
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(str);
                        fileOutputStream.write(byteBufferAllocate.array());
                        fileOutputStream.close();
                    } catch (FileNotFoundException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.ve.TERecorder$12", "ores", "java/io/FileNotFoundException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.ve.TERecorder$12", "ores", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                } else {
                    C1765130vvQ.LIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, str, compressFormat);
                }
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2.recycle();
                interfaceC1756310vhC.LIZ(0);
            }
        };
        VEGetFrameSettings.VEMirrorMode vEMirrorMode = VEGetFrameSettings.VEMirrorMode.NO_MIRROR;
        int i3 = this.LJJZZIII;
        if (i3 != 0) {
            if (i3 == 1) {
                vEMirrorMode = VEGetFrameSettings.VEMirrorMode.X_MIRROR;
            } else if (i3 == 2) {
                vEMirrorMode = VEGetFrameSettings.VEMirrorMode.Y_MIRROR;
            }
        }
        vEGetFrameSettings.LIZ = VEGetFrameSettings.VEGetFrameType.NORMAL_GET_FRAME_MODE;
        vEGetFrameSettings.LJFF = z;
        if (z2) {
            vEGetFrameEffectType = VEGetFrameSettings.VEGetFrameEffectType.FULL_EFFECT;
        } else {
            vEGetFrameEffectType = VEGetFrameSettings.VEGetFrameEffectType.NO_EFFECT;
        }
        vEGetFrameSettings.LJ = vEGetFrameEffectType;
        vEGetFrameSettings.LJI = VEGetFrameSettings.VEGetFrameFitMode.CENTER_CROP;
        vEGetFrameSettings.LIZIZ = new VESize(i, i2);
        vEGetFrameSettings.LJIIJJI = vEMirrorMode;
        vEGetFrameSettings.LJII = interfaceC1756390vhK;
        vEGetFrameSettings.LJJ = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        vEGetFrameSettings.LJIILL = this.LJJJJJ;
        vEGetFrameSettings.LJIILLIIL = str;
        return getPreviewFrame(vEGetFrameSettings);
    }

    @Override // X.AbstractC1762040vqR
    public final int shotScreen(String str, int i, int i2, boolean z, boolean z2, Bitmap.CompressFormat compressFormat, InterfaceC1756310vhC interfaceC1756310vhC, boolean z3) {
        return shotScreen(str, i, i2, z, z2, compressFormat, interfaceC1756310vhC);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00e6  */
    /* JADX WARN: Type inference failed for: r11v2, types: [X.0vhQ] */
    /* JADX WARN: Type inference failed for: r8v3, types: [X.0vhR] */
    @Override // X.AbstractC1762040vqR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int shotScreen(int r23, int r24, boolean r25, final com.ss.android.vesdk.VERecorder.IBitmapShotScreenCallback r26, boolean r27, final com.ss.android.vesdk.VERecorder.IVEFrameShotScreenCallback r28, boolean r29, boolean r30) {
        /*
            Method dump skipped, instructions count: 509
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.vesdk.TERecorder.shotScreen(int, int, boolean, com.ss.android.vesdk.VERecorder$IBitmapShotScreenCallback, boolean, com.ss.android.vesdk.VERecorder$IVEFrameShotScreenCallback, boolean, boolean):int");
    }
}
