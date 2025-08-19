package com.bytedance.creativex.camerakit.camera.recorder.bizapi;

import X.AbstractC1757240vih;
import X.C0R95;
import X.C0RFU;
import X.C1496380ovx;
import X.C1756640vhj;
import X.C1759690vme;
import X.C1759720vmh;
import X.C1760450vns;
import X.C1760460vnt;
import X.C1760480vnv;
import X.C1760490vnw;
import X.C1761470vpW;
import X.C1761480vpX;
import X.C1761490vpY;
import X.C1761540vpd;
import X.C1761780vq1;
import X.C1762120vqZ;
import X.C1763090vs8;
import X.C1766030vws;
import X.C1766340vxN;
import X.C1766810vy8;
import X.C695270R8w;
import X.C695670RAk;
import X.C703920RcZ;
import X.C704200Rd1;
import X.C704300RdB;
import X.C705580RfF;
import X.C960870b0E;
import X.InterfaceC1756310vhC;
import X.InterfaceC1759540vmP;
import X.InterfaceC1760440vnr;
import X.InterfaceC1761380vpN;
import X.InterfaceC1761390vpO;
import X.InterfaceC1761400vpP;
import X.InterfaceC1761450vpU;
import X.InterfaceC1761460vpV;
import X.InterfaceC1761530vpc;
import X.InterfaceC1762160vqd;
import X.InterfaceC1762380vqz;
import X.InterfaceC1767010vyS;
import X.InterfaceC699930RQu;
import X.InterfaceC705590RfG;
import Y.AContinuationS680S0100000_35;
import android.graphics.Bitmap;
import android.os.Looper;
import android.util.Log;
import android.view.Surface;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.creativex.camerakit.camera.recorder.bizapi.BizApiMediaController;
import com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ttvecamera.TEFrameSizei;
import com.ss.android.ugc.asve.recorder.ASMediaSegment;
import com.ss.android.ugc.asve.recorder.RecorderConcatResult;
import com.ss.android.ugc.asve.recorder.audio.IAudioController;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.vesdk.IVERecorderBusiness;
import com.ss.android.vesdk.VEAudioEncodeSettings;
import com.ss.android.vesdk.VECameraCapture;
import com.ss.android.vesdk.VEDisplaySettings;
import com.ss.android.vesdk.VEGetFrameSettings;
import com.ss.android.vesdk.VEListener;
import com.ss.android.vesdk.VERecordMode;
import com.ss.android.vesdk.VERecorder;
import com.ss.android.vesdk.VERecorderCommonCallBack;
import com.ss.android.vesdk.VEShotScreenSettings;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.VEUtils;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import com.ss.android.vesdk.VEVolumeParam;
import com.ss.android.vesdk.constants.VEClipType;
import com.ss.android.vesdk.constants.VEDurationType;
import com.ss.android.vesdk.constants.VETrackType;
import com.ss.android.vesdk.entities.VEPreviewSettings;
import com.ss.android.vesdk.entities.VERecordStatus;
import com.ss.android.vesdk.entities.VERecorderDelClipType;
import com.ss.android.vesdk.filterparam.VEAudioAECFilterParam;
import com.ss.android.vesdk.listener.VEGetFrameCallback;
import com.ss.android.vesdk.listener.VEOnARTextCallback;
import com.ss.android.vesdk.listener.VERetCallback;
import com.ss.android.vesdk.model.VEPrePlayParams;
import com.ss.android.vesdk.model.VERecPerformanceData;
import com.ss.android.vesdk.model.VERecPreviewPerfData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Deprecated;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import kotlin.jvm.internal.ALambdaS11S0000001_35;
import kotlin.jvm.internal.ALambdaS1S1000001_35;
import kotlin.jvm.internal.ALambdaS309S0300000_35;
import kotlin.jvm.internal.ALambdaS42S0010000_35;
import kotlin.jvm.internal.ALambdaS508S0200000_35;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.ALambdaS59S0210000_35;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.ALambdaS9S0002000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes30.dex */
public final class BizApiMediaController implements IMediaController {
    public final IVERecorderBusiness LIZ;
    public final BizApiRecorderSettingsHolder LIZIZ;
    public final ICameraController LIZJ;
    public final IAudioController LIZLLL;
    public final InterfaceC1761530vpc LJ;
    public final IRecorderCallbackRegistry LJFF;
    public final Function0<Unit> LJI;
    public InterfaceC1767010vyS LJII;
    public boolean LJIIIIZZ;
    public final MutableLiveData<Boolean> LJIIIZ;
    public final List<InterfaceC1761450vpU> LJIIJ;
    public final List<VEListener.VECallListener> LJIIJJI;
    public final List<InterfaceC1761400vpP> LJIIL;
    public boolean LJIILIIL;
    public int LJIILJJIL;
    public C960870b0E LJIILL;
    public final TokenCert LJIILLIIL;
    public int LJIIZILJ;

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final int LJII() {
        return 0;
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final int LJIILLIIL() {
        return 0;
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final int LJIJI() {
        return 0;
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJIL(boolean z) {
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJII(Function1<? super VEShotScreenSettings.Builder, Unit> builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJIJIIJI(long j) {
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final float[] LJJIJL() {
        return new float[0];
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final float LJJJ() {
        return 0.0f;
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final float LJJJJ() {
        return 0.0f;
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    @Deprecated(message = "Pass the value via VERecordData#create")
    public final void LJJJJI(boolean z) {
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void changeRecordMode(VERecordMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void enablePhotoCamFlip(boolean z) {
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void renderFrame(int i, int i2, Bitmap bitmap) {
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final boolean LJJJJZ() {
        return this.LJIIIIZZ;
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final MutableLiveData LJJLIIIJJIZ() {
        return this.LJIIIZ;
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJIIZI() {
        this.LIZ.start();
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final String[] LIZIZ() {
        return this.LIZ.getRecordControl().LIZIZ();
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final int LJJIFFI() {
        InterfaceC1760440vnr recordControl = this.LIZ.getRecordControl();
        if (recordControl != null) {
            return recordControl.LJJIJ();
        }
        return -1;
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final VEDisplaySettings LJJJJZI() {
        return C1762120vqZ.LIZIZ(this.LIZIZ.LJ);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final int getCurrentMotionPhotoDuration() {
        return this.LIZ.getMotionPhotoControl().getCurrentDuration();
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final C0R95 getRecordDraft() {
        return this.LIZ.getRecordControl().getRecordDraft();
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final int refreshMotionPhoto() {
        return this.LIZ.getMotionPhotoControl().refreshMotionPhoto();
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final float LIZJ() {
        VERecPerformanceData vERecPerformanceDataLJ;
        InterfaceC1760440vnr recordControl = this.LIZ.getRecordControl();
        if (recordControl != null && (vERecPerformanceDataLJ = recordControl.LJ()) != null) {
            return vERecPerformanceDataLJ.recordRenderFps;
        }
        return 0.0f;
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final int LJI() {
        VERecPerformanceData vERecPerformanceDataLJ;
        InterfaceC1760440vnr recordControl = this.LIZ.getRecordControl();
        if (recordControl != null && (vERecPerformanceDataLJ = recordControl.LJ()) != null) {
            return vERecPerformanceDataLJ.recordLagCount;
        }
        return -1;
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJIIIIZZ() {
        C705580RfF.LIZ.LIZ("VEBusinessApi startFollowingShotPreview");
        this.LIZ.getPlayControl().LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final float LJIILIIL() {
        VERecPreviewPerfData vERecPreviewPerfDataLJ;
        InterfaceC1762380vqz previewControl = this.LIZ.getPreviewControl();
        if (previewControl != null && (vERecPreviewPerfDataLJ = previewControl.LJ()) != null) {
            return vERecPreviewPerfDataLJ.previewRenderFps;
        }
        return -1.0f;
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final int LJJIJ() {
        VERecPreviewPerfData vERecPreviewPerfDataLJ;
        InterfaceC1762380vqz previewControl = this.LIZ.getPreviewControl();
        if (previewControl != null && (vERecPreviewPerfDataLJ = previewControl.LJ()) != null) {
            return vERecPreviewPerfDataLJ.previewLagTotalDuration;
        }
        return -1;
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final long LJJIZ() {
        InterfaceC1760440vnr recordControl = this.LIZ.getRecordControl();
        if (recordControl == null) {
            return 0L;
        }
        return RangesKt___RangesKt.coerceAtLeast(recordControl.LJIIL(VEDurationType.LATEST_SEGMENT_WITH_SPEED), 0L);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final boolean LJJJJIZL() {
        VERecordStatus recordStatus;
        InterfaceC1760440vnr recordControl = this.LIZ.getRecordControl();
        if (recordControl == null || (recordStatus = recordControl.getRecordStatus()) == null || recordStatus.ordinal() != 3) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final float LJJJJJL() {
        VERecPreviewPerfData vERecPreviewPerfDataLJ;
        InterfaceC1762380vqz previewControl = this.LIZ.getPreviewControl();
        if (previewControl != null && (vERecPreviewPerfDataLJ = previewControl.LJ()) != null) {
            return vERecPreviewPerfDataLJ.previewAvgRenderFps;
        }
        return -1.0f;
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJJJL() {
        C705580RfF.LIZ.logD("VEBusinessApi stopPreviewVe");
        this.LIZLLL.LJI(null, false);
        this.LIZ.stop();
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final boolean LJJJJLL() {
        if (this.LJIIZILJ > 0) {
            this.LIZ.getModelControl().removeTrackFilter(this.LJIIZILJ);
            this.LJIIZILJ = 0;
        }
        return false;
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final int LJJJLL() {
        VERecPerformanceData vERecPerformanceDataLJ;
        InterfaceC1760440vnr recordControl = this.LIZ.getRecordControl();
        if (recordControl != null && (vERecPerformanceDataLJ = recordControl.LJ()) != null) {
            return vERecPerformanceDataLJ.recordLagTotalDuration;
        }
        return -1;
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final float LJJLIIIIJ() {
        VERecPerformanceData vERecPerformanceDataLJ;
        InterfaceC1760440vnr recordControl = this.LIZ.getRecordControl();
        if (recordControl != null && (vERecPerformanceDataLJ = recordControl.LJ()) != null) {
            return vERecPerformanceDataLJ.recordAvgRenderFps;
        }
        return 0.0f;
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final int LJJLIIIJLLLLLLLZ() {
        VERecPerformanceData vERecPerformanceDataLJ;
        InterfaceC1760440vnr recordControl = this.LIZ.getRecordControl();
        if (recordControl != null && (vERecPerformanceDataLJ = recordControl.LJ()) != null) {
            return vERecPerformanceDataLJ.countOfLastFragFrames;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final float LJJLIIJ() {
        VERecPerformanceData vERecPerformanceDataLJ;
        InterfaceC1760440vnr recordControl = this.LIZ.getRecordControl();
        if (recordControl != null && (vERecPerformanceDataLJ = recordControl.LJ()) != null) {
            return vERecPerformanceDataLJ.recordWriteFps;
        }
        return 0.0f;
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void clearAllFrags() {
        InterfaceC1760440vnr recordControl = this.LIZ.getRecordControl();
        VERecorderDelClipType vERecorderDelClipType = new VERecorderDelClipType();
        vERecorderDelClipType.LIZ = VERecorderDelClipType.VEDelType.ALL_CLIP;
        recordControl.LJJIFFI(vERecorderDelClipType);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void stopRecordVe() {
        C705580RfF.LIZ.logD("VEBusinessApi stopRecordVe");
        IVERecorderBusiness iVERecorderBusiness = this.LIZ;
        IAudioController iAudioController = this.LIZLLL;
        C1759720vmh.LIZLLL(iVERecorderBusiness, iAudioController, this.LJIILLIIL, iAudioController.LIZIZ(), null);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJIIJ() {
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEBusinessApi, startPrePlay oldPrePlayStatus:");
        sb.append(this.LJIIIIZZ);
        c705580RfF.LIZ(StringBuilderCache.release(sb));
        VEPrePlayParams vEPrePlayParams = new VEPrePlayParams();
        vEPrePlayParams.isLoop = true;
        this.LJIIIIZZ = true;
        LJJLL(false);
        this.LIZ.getPlayControl().LJJLIL(vEPrePlayParams);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void setControllerCallback(InterfaceC1767010vyS interfaceC1767010vyS) {
        this.LJII = interfaceC1767010vyS;
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void enableAudio(boolean z) {
        IAudioController.DefaultImpls.enableAudioRecorder$default(this.LIZLLL, z, null, 2, null);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final String LIZLLL(String features) {
        Intrinsics.checkNotNullParameter(features, "features");
        return this.LIZ.getEffectControl().LIZLLL(features);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJIIJ(VEVolumeParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZ.getPlayControl().LJIIJ(param);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJIILJJIL(Function1<? super VEDisplaySettings.Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.LIZIZ.LIZIZ(block);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJIJJLI(C0RFU listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.LJIIJ).add(listener);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJIL(final boolean z) {
        final int i = -12;
        this.LIZIZ.LIZLLL(new Function1<C1763090vs8, Unit>() { // from class: com.bytedance.creativex.camerakit.camera.recorder.bizapi.BizApiMediaController$setEnableLoudness$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C1763090vs8 c1763090vs8) {
                C1763090vs8 it = c1763090vs8;
                Intrinsics.checkNotNullParameter(it, "it");
                boolean z2 = z;
                int i2 = i;
                if (z2) {
                    it.LIZ.LJFF = i2;
                } else {
                    it.LIZ.LJFF = Integer.MIN_VALUE;
                }
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJLI(C0RFU listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.LJIIJ).remove(listener);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJLIIIJILLIZJL(final C695270R8w c695270R8w) {
        this.LIZ.releaseGPUResources(new VERetCallback() { // from class: X.0vpS
            @Override // com.ss.android.vesdk.listener.RetCallback
            public final void onDone(int i) {
                c695270R8w.onDone(i);
            }
        });
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void enableRecordCamFlip(boolean z) {
        LJJJJLI(new ALambdaS42S0010000_35(z, 4));
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final int loadRecordDraft(C0R95 recordDraft) {
        Intrinsics.checkNotNullParameter(recordDraft, "recordDraft");
        return this.LIZ.getRecordControl().LJJIZ(recordDraft);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void motionPhotoFlush(int i) {
        this.LIZ.getMotionPhotoControl().LJJLIIIJ(i);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJFF(Function1<? super Integer, Unit> function1) {
        C705580RfF.LIZ.logD("VEBusinessApi stopRecordAsync");
        IVERecorderBusiness iVERecorderBusiness = this.LIZ;
        IAudioController iAudioController = this.LIZLLL;
        C1759720vmh.LIZLLL(iVERecorderBusiness, iAudioController, this.LJIILLIIL, iAudioController.LIZIZ(), function1);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final int LJIIL(VEDisplaySettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        BizApiRecorderSettingsHolder bizApiRecorderSettingsHolder = this.LIZIZ;
        bizApiRecorderSettingsHolder.getClass();
        bizApiRecorderSettingsHolder.LJ = C1762120vqZ.LIZ(settings);
        return bizApiRecorderSettingsHolder.LIZ.getPreviewControl().LJJJI(bizApiRecorderSettingsHolder.LJ);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJIILL(final InterfaceC1761460vpV callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        InterfaceC1762160vqd effectControl = this.LIZ.getEffectControl();
        if (effectControl != null) {
            effectControl.LJJIJL(new VEOnARTextCallback() { // from class: X.0vpT
                @Override // com.ss.android.vesdk.listener.VEOnARTextCallback
                public final void onContentResult(String[] strArr) {
                    callback.onContentResult(strArr);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJIJJ(final Function2<? super Integer, ? super Integer, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C705580RfF.LIZ.LIZ("VEBusinessApi addCommonCallback");
        this.LIZ.addCommonCallBack(new VERecorderCommonCallBack() { // from class: X.0Fvc
            @Override // com.ss.android.vesdk.VERecorderCommonCallBack
            public final void onError(int i, int i2, double d, String str) {
            }

            @Override // com.ss.android.vesdk.VERecorderCommonCallBack
            public final void onInfo(int i, int i2, double d, String str, Object obj) {
                callback.invoke(Integer.valueOf(i), Integer.valueOf(i2));
            }
        });
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJIIJZLJL(VESize size) {
        Intrinsics.checkNotNullParameter(size, "size");
        this.LIZIZ.LIZIZ(new ALambdaS919S0100000_35(size, 105));
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJJI(C704200Rd1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.stop();
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS560S0200000_35(this, listener, 19));
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJJIL(C695670RAk veCommonInterceptor) {
        Intrinsics.checkNotNullParameter(veCommonInterceptor, "veCommonInterceptor");
        if (((ArrayList) this.LJIIL).contains(veCommonInterceptor)) {
            ((ArrayList) this.LJIIL).remove(veCommonInterceptor);
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJL(InterfaceC1761400vpP veCommonInterceptor) {
        Intrinsics.checkNotNullParameter(veCommonInterceptor, "veCommonInterceptor");
        if (!((ArrayList) this.LJIIL).contains(veCommonInterceptor)) {
            ((ArrayList) this.LJIIL).add(veCommonInterceptor);
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJLIIIJ(Function1<? super C1759690vme, Unit> builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        C1759690vme c1759690vme = new C1759690vme();
        builder.invoke(c1759690vme);
        final VEGetFrameSettings vEGetFrameSettings = c1759690vme.LIZ;
        this.LIZ.getPreviewControl().LJJIJIIJIL(vEGetFrameSettings, new VEGetFrameCallback() { // from class: X.0vha
            @Override // com.ss.android.vesdk.listener.VEGetFrameCallback
            public final void onGetFrame(VEFrame vEFrame, int i) {
                vEGetFrameSettings.LJII.LIZ(vEFrame, i);
            }
        });
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final boolean LJJLIIIJJI(boolean z) {
        if (this.LIZIZ.LIZLLL(new ALambdaS42S0010000_35(z, 5)) == 0) {
            return true;
        }
        return false;
    }

    public final C1760450vns LJJLJ(Function1<? super C1760460vnt, Unit> function1) {
        C1760460vnt c1760460vnt = new C1760460vnt();
        BizApiRecorderSettingsHolder bizApiRecorderSettingsHolder = this.LIZIZ;
        VEAudioEncodeSettings vEAudioEncodeSettings = bizApiRecorderSettingsHolder.LIZLLL;
        C1760450vns c1760450vns = c1760460vnt.LIZ;
        c1760450vns.LJ = vEAudioEncodeSettings;
        c1760450vns.LJFF = bizApiRecorderSettingsHolder.LIZJ;
        c1760450vns.LIZ = this.LJIILIIL;
        function1.invoke(c1760460vnt);
        C1760450vns c1760450vns2 = c1760460vnt.LIZ;
        Intrinsics.checkNotNullExpressionValue(c1760450vns2, "build(...)");
        return c1760450vns2;
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void setSpeed(float f) {
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEBusinessApi setSpeed: ");
        sb.append(f);
        c705580RfF.LIZ(StringBuilderCache.release(sb));
        this.LIZ.getDuetControl().setSpeed(f);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final int stopRecord(VEListener.VECallListener vECallListener) {
        C705580RfF.LIZ.logD("VEBusinessApi stopRecord");
        IVERecorderBusiness iVERecorderBusiness = this.LIZ;
        IAudioController iAudioController = this.LIZLLL;
        return C1759720vmh.LIZLLL(iVERecorderBusiness, iAudioController, this.LJIILLIIL, iAudioController.LIZIZ(), new ALambdaS909S0100000_25(vECallListener, 18));
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJI(int i) {
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEBusinessApi startPrePlay-> duration: ");
        sb.append(i);
        sb.append(", isLoop: ");
        sb.append(true);
        sb.append(", oldPrePlayStatus:");
        sb.append(this.LJIIIIZZ);
        c705580RfF.LIZ(StringBuilderCache.release(sb));
        this.LJIIIIZZ = true;
        this.LIZ.getPlayControl().LJJLIL(new VEPrePlayParams(i, true, 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0vmY] */
    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJIII(final VEListener.VECallListener vECallListener) {
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEBusinessApi, stopPrePlay oldPrePlayStatus:");
        sb.append(this.LJIIIIZZ);
        c705580RfF.LIZ(StringBuilderCache.release(sb));
        this.LJIIIIZZ = false;
        InterfaceC1761390vpO playControl = this.LIZ.getPlayControl();
        C1761490vpY c1761490vpY = new C1761480vpX().LIZ;
        c1761490vpY.LIZ = false;
        playControl.LJJLIIIJILLIZJL(c1761490vpY, new VERetCallback(this) { // from class: X.0vmY
            public final /* synthetic */ BizApiMediaController LIZIZ;

            {
                this.LIZIZ = this;
            }

            @Override // com.ss.android.vesdk.listener.RetCallback
            public final void onDone(int i) {
                C705580RfF c705580RfF2 = C705580RfF.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("VEBusinessApi, stopPrePlay ret=");
                sb2.append(i);
                c705580RfF2.LIZ(StringBuilderCache.release(sb2));
                VEListener.VECallListener vECallListener2 = vECallListener;
                if (vECallListener2 != null) {
                    vECallListener2.onDone(i);
                }
                this.LIZIZ.LJJLL(true);
            }
        });
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJJJJ(boolean z) {
        int i = C1761540vpd.LIZ;
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEBusinessApi curDegree: ");
        sb.append(i);
        sb.append(", isFromLivePhoto: ");
        sb.append(z);
        c705580RfF.LIZ(StringBuilderCache.release(sb));
        if (i == -1) {
            return;
        }
        VEVideoEncodeSettings vEVideoEncodeSettings = this.LIZIZ.LIZJ;
        vEVideoEncodeSettings.setEncodeRotate(i);
        BizApiRecorderSettingsHolder bizApiRecorderSettingsHolder = this.LIZIZ;
        bizApiRecorderSettingsHolder.getClass();
        bizApiRecorderSettingsHolder.LIZJ = vEVideoEncodeSettings;
        if (z) {
            this.LIZ.getRecordControl().LJJJIL(vEVideoEncodeSettings);
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJJJLI(Function1<? super VEVideoEncodeSettings.Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        BizApiRecorderSettingsHolder bizApiRecorderSettingsHolder = this.LIZIZ;
        bizApiRecorderSettingsHolder.getClass();
        VEVideoEncodeSettings.Builder builder = new VEVideoEncodeSettings.Builder(1, bizApiRecorderSettingsHolder.LIZJ);
        block.invoke(builder);
        VEVideoEncodeSettings vEVideoEncodeSettingsBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(vEVideoEncodeSettingsBuild, "build(...)");
        bizApiRecorderSettingsHolder.LIZJ = vEVideoEncodeSettingsBuild;
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJJLZIJ(Surface surface) {
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEBusinessApi changeSurface, surface -> ");
        sb.append(surface);
        c705580RfF.logD(StringBuilderCache.release(sb));
        InterfaceC1762380vqz previewControl = this.LIZ.getPreviewControl();
        if (previewControl != null) {
            previewControl.LJJJJLL(new C1761780vq1(surface), null);
        }
    }

    public final void LJJLL(boolean z) {
        if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            this.LJIIIZ.postValue(Boolean.valueOf(z));
        } else {
            this.LJIIIZ.setValue(Boolean.valueOf(z));
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void enablePreviewPureColorFakeFrame(boolean z) {
        BizApiRecorderSettingsHolder bizApiRecorderSettingsHolder = this.LIZIZ;
        ALambdaS42S0010000_35 aLambdaS42S0010000_35 = new ALambdaS42S0010000_35(z, 3);
        bizApiRecorderSettingsHolder.getClass();
        VEPreviewSettings.Builder builder = new VEPreviewSettings.Builder(bizApiRecorderSettingsHolder.LJ);
        aLambdaS42S0010000_35.invoke(builder);
        VEPreviewSettings vEPreviewSettingsBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(vEPreviewSettingsBuild, "build(...)");
        bizApiRecorderSettingsHolder.LJ = vEPreviewSettingsBuild;
        bizApiRecorderSettingsHolder.LIZ.getPreviewControl().LJJJI(bizApiRecorderSettingsHolder.LJ);
    }

    @DebugMetadata(c = "com.bytedance.creativex.camerakit.camera.recorder.bizapi.BizApiMediaController$startRecordMp4Async$1", f = "BizApiMediaController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.creativex.camerakit.camera.recorder.bizapi.BizApiMediaController$startRecordMp4Async$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function1<Integer, Unit> $callback;
        public final /* synthetic */ boolean $micOpenTriggerByThis;
        public final /* synthetic */ String $mp4FilePath;
        public final /* synthetic */ float $speed;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Function1<? super Integer, Unit> function1, boolean z, float f, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$callback = function1;
            this.$micOpenTriggerByThis = z;
            this.$speed = f;
            this.$mp4FilePath = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BizApiMediaController.this.new AnonymousClass1(this.$callback, this.$micOpenTriggerByThis, this.$speed, this.$mp4FilePath, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                C1760450vns c1760450vnsLJJLJ = BizApiMediaController.this.LJJLJ(new ALambdaS1S1000001_35(this.$speed, this.$mp4FilePath, 1));
                BizApiMediaController.this.LJJJJJ(false);
                BizApiMediaController bizApiMediaController = BizApiMediaController.this;
                IVERecorderBusiness iVERecorderBusiness = bizApiMediaController.LIZ;
                IAudioController iAudioController = bizApiMediaController.LIZLLL;
                int iLIZJ = C1759720vmh.LIZJ(iVERecorderBusiness, c1760450vnsLJJLJ, iAudioController, iAudioController.LIZIZ(), null);
                this.$callback.invoke(Boxing.boxInt(iLIZJ));
                if (this.$micOpenTriggerByThis) {
                    if (iLIZJ == 0) {
                        InterfaceC1767010vyS interfaceC1767010vyS = BizApiMediaController.this.LJII;
                        if (interfaceC1767010vyS != null) {
                            interfaceC1767010vyS.LJIIJ();
                        }
                    } else {
                        InterfaceC1767010vyS interfaceC1767010vyS2 = BizApiMediaController.this.LJII;
                        if (interfaceC1767010vyS2 != null) {
                            interfaceC1767010vyS2.LIZLLL(iLIZJ);
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LIZ(int i, int i2) {
        LJJJJLI(new ALambdaS9S0002000_35(i, i2, 0));
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJ(final Function1 function1, boolean z) {
        C705580RfF.LIZ.logD("VEBusinessApi stopPreviewAsync");
        InterfaceC1762380vqz previewControl = this.LIZ.getPreviewControl();
        if (previewControl != null) {
            previewControl.LJJJJLL(new C1761780vq1(null), new VERetCallback() { // from class: X.0ULj
                @Override // com.ss.android.vesdk.listener.RetCallback
                public final void onDone(int i) {
                    Function1<Integer, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(Integer.valueOf(i));
                    }
                }
            });
        }
        LJJJJL();
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJIJ(Surface surface, VERetCallback vERetCallback) {
        InterfaceC1762380vqz previewControl;
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEBusinessApi changeSurfaceWithCallback-> surface: ");
        sb.append(surface);
        c705580RfF.LIZ(StringBuilderCache.release(sb));
        if (surface != null && (previewControl = this.LIZ.getPreviewControl()) != null) {
            previewControl.LJJJJLL(new C1761780vq1(surface), vERetCallback);
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJIIZ(long j, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEBusinessApi initFollowingShotWindow-> path: ");
        sb.append(path);
        sb.append(", trimInUs: ");
        sb.append(0L);
        sb.append(", trimOutUs: ");
        sb.append(j);
        c705580RfF.LIZ(StringBuilderCache.release(sb));
        this.LIZ.getPlayControl().LJJIL(path, j);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final boolean LJJIJIL(String modelPath, boolean z) {
        Intrinsics.checkNotNullParameter(modelPath, "modelPath");
        if (z) {
            int iLJJIJIIJI = this.LIZ.getModelControl().LJJIJIIJI("track_mic", VETrackType.AudioTrack, new VEAudioAECFilterParam(modelPath), 0, UserPublishActiveness.INVALID_VALUE);
            this.LJIIZILJ = iLJJIJIIJI;
            if (iLJJIJIIJI <= 0) {
                return false;
            }
            return true;
        }
        if (this.LJIIZILJ > 0) {
            this.LIZ.getModelControl().removeTrackFilter(this.LJIIZILJ);
            this.LJIIZILJ = 0;
        }
        return false;
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJLIIIJL(float f, final Function1<? super Integer, Unit> function1) {
        C705580RfF.LIZ.logD("VEBusinessApi startRecordAsyncVe");
        C1760450vns c1760450vnsLJJLJ = LJJLJ(new ALambdaS11S0000001_35(f, 2));
        LJJJJJ(false);
        IVERecorderBusiness iVERecorderBusiness = this.LIZ;
        IAudioController iAudioController = this.LIZLLL;
        C1759720vmh.LIZJ(iVERecorderBusiness, c1760450vnsLJJLJ, iAudioController, iAudioController.LIZIZ(), new Function1<Integer, Unit>() { // from class: com.bytedance.creativex.camerakit.camera.recorder.bizapi.BizApiMediaController$startRecordAsyncVe$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                int iIntValue = num.intValue();
                Function1<Integer, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Integer.valueOf(iIntValue));
                }
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJIJIIJIL(Function0 function0, Function1 function1) {
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEBusinessApi deleteLastFrag, ");
        sb.append(Log.getStackTraceString(new Throwable()));
        c705580RfF.logD(StringBuilderCache.release(sb));
        if (this.LIZ.getRecordControl() == null) {
            return;
        }
        if (this.LIZ.getRecordControl().getRecordStatus().ordinal() == 3) {
            LJFF(new ALambdaS508S0200000_35(this, (BizApiMediaController) function0, (Function0<Unit>) 17));
            return;
        }
        InterfaceC1760440vnr recordControl = this.LIZ.getRecordControl();
        VERecorderDelClipType vERecorderDelClipType = new VERecorderDelClipType();
        vERecorderDelClipType.LIZ = VERecorderDelClipType.VEDelType.LAST_CLIP;
        recordControl.LJJIFFI(vERecorderDelClipType);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void startRecordAsync(float f, Function1<? super Integer, Unit> callback) {
        boolean z;
        InterfaceC1767010vyS interfaceC1767010vyS;
        Intrinsics.checkNotNullParameter(callback, "callback");
        C705580RfF.LIZ.logD("VEBusinessApi startRecordAsync");
        if (this.LIZLLL.LIZLLL() && !this.LIZLLL.LJIIIIZZ()) {
            z = true;
        } else {
            z = false;
        }
        C1760450vns c1760450vnsLJJLJ = LJJLJ(new ALambdaS11S0000001_35(f, 1));
        LJJJJJ(false);
        IVERecorderBusiness iVERecorderBusiness = this.LIZ;
        IAudioController iAudioController = this.LIZLLL;
        C1759720vmh.LIZJ(iVERecorderBusiness, c1760450vnsLJJLJ, iAudioController, iAudioController.LIZIZ(), new ALambdaS59S0210000_35((Function1) callback, (Function1<? super Integer, Unit>) z, (boolean) this, (BizApiMediaController) 1));
        if (z && (interfaceC1767010vyS = this.LJII) != null) {
            interfaceC1767010vyS.LIZ();
        }
    }

    public final VESize LJJLIL(int i, int i2, int i3) {
        if (i != 90 && i != 270) {
            return new VESize(i2, i3);
        }
        return new VESize(i3, i2);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void startRecordMp4(String mp4FilePath, float f, Function1<? super Integer, Unit> callback) {
        boolean z;
        Intrinsics.checkNotNullParameter(mp4FilePath, "mp4FilePath");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C705580RfF.LIZ.logD("VEBusinessApi startRecordMp4");
        if (this.LIZLLL.LIZLLL() && !this.LIZLLL.LJIIIIZZ()) {
            z = true;
        } else {
            z = false;
        }
        C1760450vns c1760450vnsLJJLJ = LJJLJ(new ALambdaS1S1000001_35(f, mp4FilePath, 0));
        LJJJJJ(false);
        IVERecorderBusiness iVERecorderBusiness = this.LIZ;
        IAudioController iAudioController = this.LIZLLL;
        int iLIZJ = C1759720vmh.LIZJ(iVERecorderBusiness, c1760450vnsLJJLJ, iAudioController, iAudioController.LIZIZ(), null);
        callback.invoke(Integer.valueOf(iLIZJ));
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecordDraftOpti#open record draft opti# : startRecordMp4. ret=");
        sb.append(iLIZJ);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        if (z) {
            InterfaceC1767010vyS interfaceC1767010vyS = this.LJII;
            if (interfaceC1767010vyS != null) {
                interfaceC1767010vyS.LIZ();
            }
            if (iLIZJ == 0) {
                InterfaceC1767010vyS interfaceC1767010vyS2 = this.LJII;
                if (interfaceC1767010vyS2 != null) {
                    interfaceC1767010vyS2.LJIIJ();
                    return;
                }
                return;
            }
            InterfaceC1767010vyS interfaceC1767010vyS3 = this.LJII;
            if (interfaceC1767010vyS3 == null) {
                return;
            }
            interfaceC1767010vyS3.LIZLLL(iLIZJ);
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void startRecordMp4Async(String mp4FilePath, float f, Function1<? super Integer, Unit> callback) {
        boolean z;
        InterfaceC1767010vyS interfaceC1767010vyS;
        Intrinsics.checkNotNullParameter(mp4FilePath, "mp4FilePath");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C705580RfF.LIZ.logD("VEBusinessApi startRecordMp4Async");
        if (this.LIZLLL.LIZLLL() && !this.LIZLLL.LJIIIIZZ()) {
            z = true;
        } else {
            z = false;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(callback, z, f, mp4FilePath, null), 2, null);
        if (z && (interfaceC1767010vyS = this.LJII) != null) {
            interfaceC1767010vyS.LIZ();
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJIIJJI(Surface surface, String deviceName, final Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        Iterator it = ((ArrayList) this.LJIIL).iterator();
        while (it.hasNext()) {
            ((InterfaceC1761400vpP) it.next()).LIZJ();
        }
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEBusinessApi startPreviewAsync, surface -> ");
        sb.append(surface);
        sb.append(", intercept: ");
        sb.append(false);
        c705580RfF.logD(StringBuilderCache.release(sb));
        InterfaceC1761530vpc interfaceC1761530vpc = this.LJ;
        if (interfaceC1761530vpc != null) {
            interfaceC1761530vpc.LIZ("ve_recorder_start_to_surface_create");
        }
        Iterator it2 = ((ArrayList) this.LJIIL).iterator();
        while (it2.hasNext()) {
            ((InterfaceC1761400vpP) it2.next()).LIZ();
        }
        C705580RfF c705580RfF2 = C705580RfF.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("VEBusinessApi, startPreview intercept: ");
        sb2.append(false);
        c705580RfF2.logD(StringBuilderCache.release(sb2));
        this.LIZ.start();
        Iterator it3 = ((ArrayList) this.LJIIL).iterator();
        while (it3.hasNext()) {
            ((InterfaceC1761400vpP) it3.next()).LJ();
        }
        InterfaceC1762380vqz previewControl = this.LIZ.getPreviewControl();
        if (previewControl != null) {
            previewControl.LJJJJLL(new C1761780vq1(surface), new VERetCallback() { // from class: X.0vjm
                @Override // com.ss.android.vesdk.listener.RetCallback
                public final void onDone(int i) {
                    Function1<Integer, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(Integer.valueOf(i));
                    }
                    Iterator<VEListener.VECallListener> it4 = this.LJIIJJI.iterator();
                    while (it4.hasNext()) {
                        it4.next().onDone(i);
                    }
                }
            });
            previewControl.LJJJI(this.LIZIZ.LJ);
        }
        Iterator it4 = ((ArrayList) this.LJIIL).iterator();
        while (it4.hasNext()) {
            ((InterfaceC1761400vpP) it4.next()).LJFF();
        }
    }

    public final void LJJLJLI(long j, String str, boolean z) {
        C960870b0E c960870b0E;
        long j2;
        int i = 0;
        if (str != null && (!StringsKt__StringsKt.isBlank(str))) {
            c960870b0E = new C960870b0E(str, j);
        } else {
            c960870b0E = new C960870b0E(i);
        }
        this.LJIILIIL = z;
        if (Intrinsics.areEqual(this.LJIILL, c960870b0E)) {
            return;
        }
        if (c960870b0E.LIZ.length() > 0) {
            if (this.LJIILL.LIZ.length() == 0) {
                i = 1;
            }
            if (i != 0) {
                InterfaceC1761380vpN modelControl = this.LIZ.getModelControl();
                C1760490vnw c1760490vnw = new C1760490vnw();
                VETrackType vETrackType = VETrackType.AudioTrack;
                C1760480vnv c1760480vnv = c1760490vnw.LIZ;
                c1760480vnv.LIZ = vETrackType;
                c1760480vnv.LIZIZ = "recorder_bgm";
                modelControl.LJJJZ(c1760480vnv);
            } else {
                InterfaceC1761380vpN modelControl2 = this.LIZ.getModelControl();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("recorder_bgm_clip_");
                sb.append(this.LJIILJJIL);
                modelControl2.LJIILL(StringBuilderCache.release(sb));
            }
            VEUtils.VEAudioFileInfo audioFileInfo = VEUtils.getAudioFileInfo(c960870b0E.LIZ);
            if (audioFileInfo != null) {
                j2 = audioFileInfo.duration;
            } else {
                j2 = -1;
            }
            this.LJIILL = c960870b0E;
            InterfaceC1761380vpN modelControl3 = this.LIZ.getModelControl();
            C1761470vpW c1761470vpW = new C1761470vpW();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("recorder_bgm_clip_");
            int i2 = this.LJIILJJIL + 1;
            this.LJIILJJIL = i2;
            sb2.append(i2);
            String strRelease = StringBuilderCache.release(sb2);
            C1766810vy8 c1766810vy8 = c1761470vpW.LIZ;
            c1766810vy8.LJ = strRelease;
            c1766810vy8.LIZ = str;
            long j3 = 1000;
            c1766810vy8.LIZJ = j * j3;
            c1766810vy8.LIZIZ = VEClipType.Audio;
            c1766810vy8.LIZLLL = j2 * j3;
            modelControl3.LJJJLIIL(c1766810vy8, "recorder_bgm", (j2 - j) * j3);
        } else if (this.LJIILL.LIZ.length() > 0) {
            this.LJIILL = new C960870b0E(i);
            this.LIZ.getModelControl().LJIJI();
            this.LIZIZ.LIZLLL(AFLambdaS393S0000000_35.get$arr$(25));
        }
        this.LIZ.getModelControl().LJJ();
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJIIIZ(Surface surface, int i, int i2, boolean z) {
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEBusinessApi notifyFollowShotSurfaceChanged-> width: ");
        sb.append(i);
        sb.append(", height: ");
        sb.append(i2);
        c705580RfF.LIZ(StringBuilderCache.release(sb));
        this.LIZ.getPlayControl().LJIIIZ(surface, i, i2, z);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJLIIIJLJLI(long j, long j2, String str, boolean z) {
        Iterator it = ((ArrayList) this.LJIIL).iterator();
        while (it.hasNext()) {
            ((InterfaceC1761400vpP) it.next()).LIZIZ(j);
        }
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEBusinessApi, setMusicTime bgmPaths:");
        sb.append(str);
        sb.append(", musicStartTime:");
        sb.append(j);
        sb.append(", isLoopSwitchOn:");
        sb.append(z);
        sb.append(", isIntercept: ");
        sb.append(false);
        c705580RfF.LIZ(StringBuilderCache.release(sb));
        Iterator it2 = ((ArrayList) this.LJIIJ).iterator();
        while (it2.hasNext()) {
            ((InterfaceC1761450vpU) it2.next()).LIZ();
        }
        LJJLJLI(j, str, z);
        Iterator it3 = ((ArrayList) this.LJIIJ).iterator();
        while (it3.hasNext()) {
            ((InterfaceC1761450vpU) it3.next()).LIZIZ(str);
        }
        Iterator it4 = ((ArrayList) this.LJIIL).iterator();
        while (it4.hasNext()) {
            ((InterfaceC1761400vpP) it4.next()).LIZLLL();
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJJZ(final List mediaSegments, String videoDir, final String str, final int i, C703920RcZ listener) {
        Intrinsics.checkNotNullParameter(mediaSegments, "mediaSegments");
        Intrinsics.checkNotNullParameter(videoDir, "videoDir");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Task.callInBackground(new Callable() { // from class: X.0vnz
            @Override // java.util.concurrent.Callable
            public final Object call() {
                this.a.LJJLJLI(i, str, false);
                InterfaceC1761380vpN modelControl = this.a.LIZ.getModelControl();
                List<ASMediaSegment> list = mediaSegments;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (ASMediaSegment aSMediaSegment : list) {
                    Intrinsics.checkNotNullParameter(aSMediaSegment, "<this>");
                    arrayList.add(new C1760510vny(aSMediaSegment.b, aSMediaSegment.a));
                }
                return Integer.valueOf(modelControl.LJJIIZ(arrayList));
            }
        }).continueWith(new AContinuationS680S0100000_35(listener, 1), Task.BACKGROUND_EXECUTOR);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void shotScreen(int i, int i2, boolean z, boolean z2, boolean z3, final Function2<? super Bitmap, ? super Integer, Unit> function2) {
        VEGetFrameSettings.VEGetFrameEffectType vEGetFrameEffectType;
        C705580RfF.LIZ.logD("VEBusinessApi shotScreen2");
        C1759690vme c1759690vme = new C1759690vme();
        VESize vESize = new VESize(i, i2);
        VEGetFrameSettings vEGetFrameSettings = c1759690vme.LIZ;
        vEGetFrameSettings.LIZIZ = vESize;
        vEGetFrameSettings.LJFF = z;
        if (z2) {
            vEGetFrameEffectType = VEGetFrameSettings.VEGetFrameEffectType.FULL_EFFECT;
        } else {
            vEGetFrameEffectType = VEGetFrameSettings.VEGetFrameEffectType.NO_EFFECT;
        }
        vEGetFrameSettings.LJ = vEGetFrameEffectType;
        this.LIZ.getPreviewControl().LJJIJIIJIL(c1759690vme.LIZ, new VEGetFrameCallback() { // from class: X.0vmG
            @Override // com.ss.android.vesdk.listener.VEGetFrameCallback
            public final void onGetFrame(VEFrame vEFrame, int i3) {
                if (vEFrame != null) {
                    Function2<Bitmap, Integer, Unit> function22 = function2;
                    if (function22 != null) {
                        function22.invoke(vEFrame.toBitmap(), Integer.valueOf(i3));
                        return;
                    }
                    return;
                }
                Function2<Bitmap, Integer, Unit> function23 = function2;
                if (function23 == null) {
                    return;
                }
                function23.invoke(null, Integer.valueOf(i3));
            }
        });
    }

    public BizApiMediaController(IVERecorderBusiness recBizApi, BizApiRecorderSettingsHolder settingsHolder, BizApiCameraController cameraController, IAudioController audioController, InterfaceC1761530vpc interfaceC1761530vpc, IRecorderCallbackRegistry recorderCallbackRegistry, Function0 function0) {
        Intrinsics.checkNotNullParameter(recBizApi, "recBizApi");
        Intrinsics.checkNotNullParameter(settingsHolder, "settingsHolder");
        Intrinsics.checkNotNullParameter(cameraController, "cameraController");
        Intrinsics.checkNotNullParameter(audioController, "audioController");
        Intrinsics.checkNotNullParameter(recorderCallbackRegistry, "recorderCallbackRegistry");
        this.LIZ = recBizApi;
        this.LIZIZ = settingsHolder;
        this.LIZJ = cameraController;
        this.LIZLLL = audioController;
        this.LJ = interfaceC1761530vpc;
        this.LJFF = recorderCallbackRegistry;
        this.LJI = function0;
        this.LJIIIZ = new MutableLiveData<>();
        this.LJIIJ = new ArrayList();
        this.LJIIJJI = new ArrayList();
        this.LJIIL = new ArrayList();
        this.LJIILJJIL = -1;
        this.LJIILL = new C960870b0E(0);
        this.LJIILLIIL = C1496380ovx.LIZ("bpea-audio_tools_record_stop");
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void shotScreen(String str, int i, int i2, boolean z, boolean z2, Bitmap.CompressFormat format, final InterfaceC1756310vhC interfaceC1756310vhC) {
        VEGetFrameSettings.VEGetFrameEffectType vEGetFrameEffectType;
        Intrinsics.checkNotNullParameter(format, "format");
        C705580RfF.LIZ.logD("VEBusinessApi shotScreen1");
        C1759690vme c1759690vme = new C1759690vme();
        c1759690vme.LIZ.LJIILLIIL = str;
        VESize vESize = new VESize(i, i2);
        VEGetFrameSettings vEGetFrameSettings = c1759690vme.LIZ;
        vEGetFrameSettings.LIZIZ = vESize;
        vEGetFrameSettings.LJFF = z;
        if (z2) {
            vEGetFrameEffectType = VEGetFrameSettings.VEGetFrameEffectType.FULL_EFFECT;
        } else {
            vEGetFrameEffectType = VEGetFrameSettings.VEGetFrameEffectType.NO_EFFECT;
        }
        vEGetFrameSettings.LJ = vEGetFrameEffectType;
        InterfaceC1762380vqz previewControl = this.LIZ.getPreviewControl();
        Intrinsics.checkNotNullExpressionValue(previewControl, "getPreviewControl(...)");
        VEGetFrameSettings vEGetFrameSettings2 = c1759690vme.LIZ;
        Intrinsics.checkNotNullExpressionValue(vEGetFrameSettings2, "build(...)");
        previewControl.LJJIJIIJIL(vEGetFrameSettings2, new C1756640vhj(new VEGetFrameCallback() { // from class: X.0vhL
            @Override // com.ss.android.vesdk.listener.VEGetFrameCallback
            public final void onGetFrame(VEFrame vEFrame, int i3) {
                if (vEFrame != null) {
                    InterfaceC1756310vhC interfaceC1756310vhC2 = interfaceC1756310vhC;
                    if (interfaceC1756310vhC2 != null) {
                        interfaceC1756310vhC2.LIZ(i3);
                        return;
                    }
                    return;
                }
                InterfaceC1756310vhC interfaceC1756310vhC3 = interfaceC1756310vhC;
                if (interfaceC1756310vhC3 == null) {
                    return;
                }
                interfaceC1756310vhC3.LIZ(i3);
            }
        }, str, format));
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void concatAsync(String videoPath, String audioPath, boolean z, final String description, final String coment, final Function1<? super RecorderConcatResult, Unit> function1, final AbstractC1757240vih abstractC1757240vih, final boolean z2) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(audioPath, "audioPath");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(coment, "coment");
        if (!z && abstractC1757240vih != null) {
            Task.callInBackground(new Callable() { // from class: X.0vo1
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    AbstractC1757240vih abstractC1757240vih2 = abstractC1757240vih;
                    boolean z3 = z2;
                    String str = description;
                    String str2 = coment;
                    final Function1<RecorderConcatResult, Unit> function12 = function1;
                    return Integer.valueOf(VEUtils.concat(abstractC1757240vih2, z3, 0, str, str2, new InterfaceC1756330vhE() { // from class: X.0vo2
                        @Override // X.InterfaceC1756330vhE
                        public final void LIZ(int i, String str3, String str4) {
                            Function1<RecorderConcatResult, Unit> function13 = function12;
                            if (function13 != null) {
                                Intrinsics.checkNotNull(str3);
                                Intrinsics.checkNotNull(str4);
                                function13.invoke(new RecorderConcatResult(i, str3, str4));
                            }
                        }
                    }, 0));
                }
            });
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJIIZILJ(String strImagePath, int i, int i2, Bitmap.CompressFormat format, final InterfaceC1759540vmP interfaceC1759540vmP, boolean z, final VERecorder.IVEFrameShotScreenCallback frameCallback, int i3) {
        Intrinsics.checkNotNullParameter(strImagePath, "strImagePath");
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(frameCallback, "frameCallback");
        C705580RfF.LIZ.logD("VEBusinessApi shotScreenForTakePhotoByGLCache");
        C1759690vme c1759690vme = new C1759690vme();
        VEGetFrameSettings vEGetFrameSettings = c1759690vme.LIZ;
        vEGetFrameSettings.LJIILJJIL = i3;
        vEGetFrameSettings.LJIILLIIL = strImagePath;
        VESize vESizeLJJLIL = LJJLIL(i3, i, i2);
        VEGetFrameSettings vEGetFrameSettings2 = c1759690vme.LIZ;
        vEGetFrameSettings2.LIZIZ = vESizeLJJLIL;
        vEGetFrameSettings2.LJ = VEGetFrameSettings.VEGetFrameEffectType.FULL_EFFECT;
        vEGetFrameSettings2.LJIILL = z;
        vEGetFrameSettings2.LJIIZILJ = VEGetFrameSettings.VEResultType.TEXTURE;
        vEGetFrameSettings2.LJIJI = strImagePath;
        this.LIZ.getPreviewControl().LJJIJIIJIL(c1759690vme.LIZ, new VEGetFrameCallback() { // from class: X.0vmO
            @Override // com.ss.android.vesdk.listener.VEGetFrameCallback
            public final void onGetFrame(VEFrame vEFrame, int i4) {
                if (vEFrame != null) {
                    VERecorder.IVEFrameShotScreenCallback iVEFrameShotScreenCallback = frameCallback;
                    InterfaceC1759540vmP interfaceC1759540vmP2 = interfaceC1759540vmP;
                    iVEFrameShotScreenCallback.onShotScreen(vEFrame, i4);
                    if (interfaceC1759540vmP2 != null) {
                        HashMap<String, String> metaData = vEFrame.getMetaData();
                        Intrinsics.checkNotNullExpressionValue(metaData, "getMetaData(...)");
                        interfaceC1759540vmP2.LIZ(metaData);
                        return;
                    }
                    return;
                }
                frameCallback.onShotScreen(null, i4);
            }
        });
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJIJLIJ(String strImagePath, int i, int i2, boolean z, Bitmap.CompressFormat format, final Function1<? super Integer, Unit> callback, boolean z2, int i3) {
        VEGetFrameSettings.VEGetFrameEffectType vEGetFrameEffectType;
        Intrinsics.checkNotNullParameter(strImagePath, "strImagePath");
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C705580RfF.LIZ.logD("VEBusinessApi shotScreen3");
        C1759690vme c1759690vme = new C1759690vme();
        VEGetFrameSettings vEGetFrameSettings = c1759690vme.LIZ;
        vEGetFrameSettings.LJIILJJIL = i3;
        vEGetFrameSettings.LJIILLIIL = strImagePath;
        VESize vESizeLJJLIL = LJJLIL(i3, i, i2);
        VEGetFrameSettings vEGetFrameSettings2 = c1759690vme.LIZ;
        vEGetFrameSettings2.LIZIZ = vESizeLJJLIL;
        if (z) {
            vEGetFrameEffectType = VEGetFrameSettings.VEGetFrameEffectType.FULL_EFFECT;
        } else {
            vEGetFrameEffectType = VEGetFrameSettings.VEGetFrameEffectType.NO_EFFECT;
        }
        vEGetFrameSettings2.LJ = vEGetFrameEffectType;
        vEGetFrameSettings2.LJIILL = z2;
        InterfaceC1762380vqz previewControl = this.LIZ.getPreviewControl();
        Intrinsics.checkNotNullExpressionValue(previewControl, "getPreviewControl(...)");
        VEGetFrameSettings vEGetFrameSettings3 = c1759690vme.LIZ;
        Intrinsics.checkNotNullExpressionValue(vEGetFrameSettings3, "build(...)");
        previewControl.LJJIJIIJIL(vEGetFrameSettings3, new C1756640vhj(new VEGetFrameCallback() { // from class: X.0vjk
            @Override // com.ss.android.vesdk.listener.VEGetFrameCallback
            public final void onGetFrame(VEFrame vEFrame, int i4) {
                if (vEFrame != null) {
                    callback.invoke(Integer.valueOf(i4));
                } else {
                    callback.invoke(Integer.valueOf(i4));
                }
            }
        }, strImagePath, format));
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJ(String strImagePath, int i, int i2, Bitmap.CompressFormat format, final Function1 function1, final Function2 function2, final InterfaceC1759540vmP interfaceC1759540vmP, boolean z, int i3) {
        Intrinsics.checkNotNullParameter(strImagePath, "strImagePath");
        Intrinsics.checkNotNullParameter(format, "format");
        C705580RfF.LIZ.logD("VEBusinessApi shotScreenForTakePhoto");
        C1759690vme c1759690vme = new C1759690vme();
        VEGetFrameSettings vEGetFrameSettings = c1759690vme.LIZ;
        vEGetFrameSettings.LJIILJJIL = i3;
        vEGetFrameSettings.LJIILLIIL = strImagePath;
        VESize vESizeLJJLIL = LJJLIL(i3, i, i2);
        VEGetFrameSettings vEGetFrameSettings2 = c1759690vme.LIZ;
        vEGetFrameSettings2.LIZIZ = vESizeLJJLIL;
        vEGetFrameSettings2.LJ = VEGetFrameSettings.VEGetFrameEffectType.FULL_EFFECT;
        vEGetFrameSettings2.LJIILL = z;
        InterfaceC1762380vqz previewControl = this.LIZ.getPreviewControl();
        if (previewControl != null) {
            VEGetFrameSettings vEGetFrameSettings3 = c1759690vme.LIZ;
            Intrinsics.checkNotNullExpressionValue(vEGetFrameSettings3, "build(...)");
            previewControl.LJJIJIIJIL(vEGetFrameSettings3, new C1756640vhj(new VEGetFrameCallback() { // from class: X.0vmN
                @Override // com.ss.android.vesdk.listener.VEGetFrameCallback
                public final void onGetFrame(VEFrame vEFrame, int i4) {
                    if (vEFrame != null) {
                        Function1<Integer, Unit> function12 = function1;
                        Function2<Bitmap, Integer, Unit> function22 = function2;
                        InterfaceC1759540vmP interfaceC1759540vmP2 = interfaceC1759540vmP;
                        if (function12 != null) {
                            function12.invoke(0);
                        } else if (function22 != null) {
                            function22.invoke(vEFrame.toBitmap(), Integer.valueOf(i4));
                        }
                        if (interfaceC1759540vmP2 != null) {
                            HashMap<String, String> metaData = vEFrame.getMetaData();
                            Intrinsics.checkNotNullExpressionValue(metaData, "getMetaData(...)");
                            interfaceC1759540vmP2.LIZ(metaData);
                            return;
                        }
                        return;
                    }
                    Function1<Integer, Unit> function13 = function1;
                    if (function13 != null) {
                        function13.invoke(-1024);
                        return;
                    }
                    Function2<Bitmap, Integer, Unit> function23 = function2;
                    if (function23 == null) {
                        return;
                    }
                    function23.invoke(null, Integer.valueOf(i4));
                }
            }, strImagePath, format));
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJJLIIL(int i, int i2, Bitmap.CompressFormat format, final boolean z, final boolean z2, final Function2 function2, final Function2 callbackBitmap, final InterfaceC1759540vmP interfaceC1759540vmP, boolean z3, final boolean z4, final boolean z5, final boolean z6, final int i3, boolean z7) {
        int i4 = i2;
        int i5 = i;
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(callbackBitmap, "callbackBitmap");
        if (z3) {
            C705580RfF.LIZ.LIZ("VEBusinessApi shotScreenForTakePhotoV2 case1");
            final ICameraController cameraController = this.LIZJ;
            final Function0<Unit> function0 = this.LJI;
            Intrinsics.checkNotNullParameter(cameraController, "cameraController");
            if (z5) {
                C1759720vmh.LIZ(this, new TEFrameSizei(i5, i4), z, z2, z4, z5, function2, callbackBitmap, interfaceC1759540vmP, null, z6, function0, i3);
                return;
            }
            final TEFrameSizei tEFrameSizei = new TEFrameSizei(i5, i4);
            VESize vESize = cameraController.LLJJI().e;
            VESize vESize2 = new VESize(vESize.height, vESize.width);
            VESize vESize3 = new VESize(vESize.width, vESize.height);
            VECameraCapture vECameraCaptureLLJJI = cameraController.LLJJI();
            C704300RdB.LIZIZ();
            ArrayList parcelableArrayList = vECameraCaptureLLJJI.LJJII().getParcelableArrayList("support_preview_sizes");
            boolean z8 = false;
            if (parcelableArrayList == null) {
                InterfaceC705590RfG interfaceC705590RfGLIZ = ((C1766030vws) C704300RdB.LIZJ()).LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PhotoModuleHD: list is null, use current preview size for taking photo -> ");
                sb.append(vESize);
                interfaceC705590RfGLIZ.logE(StringBuilderCache.release(sb));
                int i6 = vESize2.width;
                int i7 = vESize2.height;
                tEFrameSizei.a = i6;
                tEFrameSizei.b = i7;
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = parcelableArrayList.iterator();
                while (it.hasNext()) {
                    TEFrameSizei tEFrameSizei2 = (TEFrameSizei) it.next();
                    arrayList.add(new TEFrameSizei(tEFrameSizei2.b, tEFrameSizei2.a));
                }
                int size = arrayList.size();
                for (int i8 = 0; i8 < size; i8++) {
                    InterfaceC705590RfG interfaceC705590RfGLIZ2 = ((C1766030vws) C704300RdB.LIZJ()).LIZ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("PhotoModuleHD: camera support preview size ");
                    sb2.append(i8);
                    sb2.append(':');
                    sb2.append(((TEFrameSizei) arrayList.get(i8)).a);
                    sb2.append('x');
                    sb2.append(((TEFrameSizei) arrayList.get(i8)).b);
                    interfaceC705590RfGLIZ2.logD(StringBuilderCache.release(sb2));
                }
                if (arrayList.contains(tEFrameSizei)) {
                    InterfaceC705590RfG interfaceC705590RfGLIZ3 = ((C1766030vws) C704300RdB.LIZJ()).LIZ();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("PhotoModuleHD: targetSize is supported -> ");
                    sb3.append(tEFrameSizei);
                    interfaceC705590RfGLIZ3.logD(StringBuilderCache.release(sb3));
                    if (tEFrameSizei.a != vESize2.width || tEFrameSizei.b != vESize2.height) {
                        cameraController.LLJJI().LLILL(new VESize(tEFrameSizei.a, tEFrameSizei.b));
                        z8 = true;
                    }
                } else {
                    TEFrameSizei tEFrameSizeiLJIIJ = C1766340vxN.LJIIJ(arrayList, new TEFrameSizei(vESize2.width, vESize2.height), new TEFrameSizei(tEFrameSizei.a, tEFrameSizei.b));
                    if (tEFrameSizeiLJIIJ != null) {
                        InterfaceC705590RfG interfaceC705590RfGLIZ4 = ((C1766030vws) C704300RdB.LIZJ()).LIZ();
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("PhotoModuleHD: use recommended teFrameSize -> ");
                        sb4.append(tEFrameSizeiLJIIJ);
                        interfaceC705590RfGLIZ4.logD(StringBuilderCache.release(sb4));
                        int i9 = tEFrameSizeiLJIIJ.a;
                        int i10 = tEFrameSizeiLJIIJ.b;
                        tEFrameSizei.a = i9;
                        tEFrameSizei.b = i10;
                        cameraController.LLJJI().LLILL(new VESize(tEFrameSizeiLJIIJ.a, tEFrameSizeiLJIIJ.b));
                        z8 = true;
                    } else {
                        InterfaceC705590RfG interfaceC705590RfGLIZ5 = ((C1766030vws) C704300RdB.LIZJ()).LIZ();
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("PhotoModuleHD: use the current previewSize -> ");
                        sb5.append(vESize);
                        interfaceC705590RfGLIZ5.logD(StringBuilderCache.release(sb5));
                        int i11 = vESize2.width;
                        int i12 = vESize2.height;
                        tEFrameSizei.a = i11;
                        tEFrameSizei.b = i12;
                    }
                }
            }
            final ALambdaS309S0300000_35 aLambdaS309S0300000_35 = new ALambdaS309S0300000_35(vESize, vESize3, cameraController, 7);
            if (z8) {
                cameraController.LLJJI().setCameraStateListener(new VEListener.VECameraStateExtListener() { // from class: X.0vpK
                    @Override // com.ss.android.vesdk.VEListener.VECameraStateListener
                    public final void cameraOpenFailed(int i13) {
                    }

                    @Override // com.ss.android.vesdk.VEListener.VECameraStateListener
                    public final void cameraOpenSuccess() {
                    }

                    @Override // com.ss.android.vesdk.VEListener.VECameraStateExtListener
                    public final void onError(int i13, String str) {
                    }

                    @Override // com.ss.android.vesdk.VEListener.VECameraStateExtListener
                    public final /* synthetic */ void onInfoForTrack(int i13, int i14, String str, long j) {
                        VEListener.VECameraStateExtListener.CC.$default$onInfoForTrack(this, i13, i14, str, j);
                    }

                    @Override // com.ss.android.vesdk.VEListener.VECameraStateExtListener
                    public final void onInfo(int i13, int i14, String str) {
                        if (i13 == 0) {
                            C1759720vmh.LIZ(this.LIZ, tEFrameSizei, z, z2, z4, z5, function2, callbackBitmap, interfaceC1759540vmP, aLambdaS309S0300000_35, z6, function0, i3);
                            cameraController.LLJJI().setCameraStateListener(null);
                        }
                    }
                });
                return;
            } else {
                C1759720vmh.LIZ(this, tEFrameSizei, z, z2, z4, z5, function2, callbackBitmap, interfaceC1759540vmP, aLambdaS309S0300000_35, z6, function0, i3);
                return;
            }
        }
        if (z7) {
            VEVideoEncodeSettings vEVideoEncodeSettings = this.LIZIZ.LIZJ;
            i5 = vEVideoEncodeSettings.getVideoRes().width;
            i4 = vEVideoEncodeSettings.getVideoRes().height;
        }
        C705580RfF.LIZ.LIZ("VEBusinessApi shotScreenForTakePhotoV2 case2");
        C1759720vmh.LIZ(this, new TEFrameSizei(i5, i4), z, z2, true, z5, function2, callbackBitmap, interfaceC1759540vmP, null, z6, this.LJI, i3);
    }
}
