package com.ss.android.ugc.asve.recorder.media;

import X.AbstractC1757240vih;
import X.C0R95;
import X.C0RFU;
import X.C1756120vgt;
import X.C1759590vmU;
import X.C1759650vma;
import X.C1759670vmc;
import X.C1759690vme;
import X.C1760510vny;
import X.C1761540vpd;
import X.C1763100vs9;
import X.C1763920vtT;
import X.C1765520vw3;
import X.C695270R8w;
import X.C695670RAk;
import X.C703920RcZ;
import X.C704200Rd1;
import X.C705580RfF;
import X.InterfaceC1756310vhC;
import X.InterfaceC1756330vhE;
import X.InterfaceC1759540vmP;
import X.InterfaceC1761400vpP;
import X.InterfaceC1761450vpU;
import X.InterfaceC1761460vpV;
import X.InterfaceC1761500vpZ;
import X.InterfaceC1761530vpc;
import X.InterfaceC1764460vuL;
import X.InterfaceC1767010vyS;
import X.InterfaceC699930RQu;
import android.graphics.Bitmap;
import android.os.Looper;
import android.view.Surface;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.asve.recorder.ASMediaSegment;
import com.ss.android.ugc.asve.recorder.RecorderConcatResult;
import com.ss.android.ugc.asve.recorder.audio.IAudioController;
import com.ss.android.ugc.asve.recorder.camera.VECameraController;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.vesdk.VECameraSettings;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VEConfigCenter;
import com.ss.android.vesdk.VEDisplaySettings;
import com.ss.android.vesdk.VEListener;
import com.ss.android.vesdk.VERecordMode;
import com.ss.android.vesdk.VERecorder;
import com.ss.android.vesdk.VEShotScreenSettings;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import com.ss.android.vesdk.VEVolumeParam;
import com.ss.android.vesdk.listener.VERetCallback;
import com.ss.android.vesdk.model.VEPrePlayParams;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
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
import kotlin.jvm.internal.ALambdaS258S0300000_35;
import kotlin.jvm.internal.ALambdaS9S0002000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class VEMediaController implements IMediaController {
    public final VERecorder LIZ;
    public final InterfaceC1764460vuL LIZIZ;
    public final VECameraSettings LIZJ;
    public final VECameraController LIZLLL;
    public final IAudioController LJ;
    public final InterfaceC1761530vpc LJFF;
    public InterfaceC1767010vyS LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public final MutableLiveData<Boolean> LJIIIZ;
    public final List<InterfaceC1761450vpU> LJIIJ;
    public final List<VEListener.VECallListener> LJIIJJI;
    public final List<InterfaceC1761400vpP> LJIIL;

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final boolean LJJJJZ() {
        return this.LJII;
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final MutableLiveData LJJLIIIJJIZ() {
        return this.LJIIIZ;
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final VEDisplaySettings LJJJJZI() {
        return this.LIZ.LIZIZ.LJJJLIIL;
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final int LJJLIIIJLLLLLLLZ() {
        return this.LIZ.LIZIZ.LJJIIZ;
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void clearAllFrags() {
        this.LIZ.LIZIZ.clearAllFrags();
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final String[] LIZIZ() {
        return this.LIZ.LIZIZ.getRecordedVideoPaths();
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final float LIZJ() {
        return this.LIZ.LIZIZ.getRecordRenderFps();
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final int LJI() {
        return this.LIZ.LIZIZ.getRecordLagCount();
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final int LJII() {
        return this.LIZ.LIZIZ.getPreviewLagCount();
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJIIIIZZ() {
        C705580RfF.LIZ.LIZ("CameraKit startFollowingShotPreview");
        this.LIZ.LIZIZ.startFollowingShotPreview();
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final float LJIILIIL() {
        return this.LIZ.LIZIZ.getPreviewRenderFps();
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final int LJIILLIIL() {
        return this.LIZ.LIZIZ.getPreviewLagMaxDuration();
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final int LJIJI() {
        return this.LIZ.LIZIZ.getRecordLagMaxDuration();
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final int LJJIFFI() {
        return this.LIZ.LIZIZ.getRecordCount();
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJIIZI() {
        this.LIZ.LIZIZ.startRenderAsync(null);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final int LJJIJ() {
        return this.LIZ.LIZIZ.getPreviewLagTotalDuration();
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final float[] LJJIJL() {
        float[] aECSuggestVolume = this.LIZ.LIZIZ.getAECSuggestVolume();
        Intrinsics.checkNotNullExpressionValue(aECSuggestVolume, "getAECSuggestVolume(...)");
        return aECSuggestVolume;
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final long LJJIZ() {
        return RangesKt___RangesKt.coerceAtLeast(this.LIZ.LIZIZ.getSegmentFrameTimeUS(), 0L);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final float LJJJ() {
        return this.LIZ.LIZIZ.getRecordRenderDropFps();
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final float LJJJJ() {
        return this.LIZ.LIZIZ.getPreviewDropFps();
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final boolean LJJJJIZL() {
        if (this.LIZ.LIZIZ.getRecordStatus() == 3) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final float LJJJJJL() {
        return this.LIZ.LIZIZ.getPreviewAvgRenderFps();
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final boolean LJJJJLL() {
        if (this.LIZ.LIZIZ.setEnableAEC(false, null) != 0) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final int LJJJLL() {
        return this.LIZ.LIZIZ.getRecordLagTotalDuration();
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final float LJJLIIIIJ() {
        return this.LIZ.LIZIZ.getRecordAvgRenderFps();
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final float LJJLIIJ() {
        return this.LIZ.LIZIZ.getRecordWriteFps();
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final C0R95 getRecordDraft() {
        return this.LIZ.LIZIZ.getRecordDraft();
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJJJL() {
        if (!this.LJIIIIZZ) {
            return;
        }
        if (this.LIZIZ.LJIJ()) {
            this.LJIIIIZZ = false;
        }
        C705580RfF.LIZ.logD("CameraKit stopPreviewVe");
        this.LIZ.stopPreview();
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final int getCurrentMotionPhotoDuration() {
        InterfaceC1761500vpZ motionPhotoControl = this.LIZ.LIZIZ.getMotionPhotoControl();
        if (motionPhotoControl != null) {
            return motionPhotoControl.getCurrentDuration();
        }
        return -1;
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final int refreshMotionPhoto() {
        InterfaceC1761500vpZ motionPhotoControl = this.LIZ.LIZIZ.getMotionPhotoControl();
        if (motionPhotoControl != null) {
            return motionPhotoControl.refreshMotionPhoto();
        }
        return -1;
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJIIJ() {
        VEPrePlayParams vEPrePlayParams = new VEPrePlayParams();
        vEPrePlayParams.isLoop = true;
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraKit, startPrePlay oldPrePlayStatus:");
        sb.append(this.LJII);
        c705580RfF.LIZ(StringBuilderCache.release(sb));
        this.LJII = true;
        LJJLJLI(false);
        this.LIZ.LIZIZ.startPrePlay(vEPrePlayParams);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void stopRecordVe() throws JSONException {
        C705580RfF.LIZ.logD("CameraKit, stopRecordVe");
        int iStopRecord = this.LIZ.LIZIZ.stopRecord();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, iStopRecord);
            if (VEConfigCenter.getInstance().getValue("ve_enable_report_business", false).booleanValue()) {
                C1765520vw3.onEvent("vesdk_event_recorder_record_finish", jSONObject, "business", false, true);
            } else {
                C1765520vw3.onEvent("vesdk_event_recorder_record_finish", jSONObject, "business");
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.VERecorder", "storec", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void setControllerCallback(InterfaceC1767010vyS interfaceC1767010vyS) {
        this.LJI = interfaceC1767010vyS;
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJJLZIJ(Surface surface) {
        this.LIZ.changeSurface(surface);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJLIIIJILLIZJL(C695270R8w c695270R8w) {
        this.LIZ.LIZIZ.releaseGPUResourcesAsync(c695270R8w);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void enableAudio(boolean z) {
        this.LIZ.LIZIZ.enableAudio(z);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void enablePhotoCamFlip(boolean z) {
        this.LIZ.LIZIZ.getClass();
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void enablePreviewPureColorFakeFrame(boolean z) {
        this.LIZ.LIZIZ.enablePreviewPureColorFakeFrame(z);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void enableRecordCamFlip(boolean z) {
        this.LIZ.LIZIZ.enableRecordFlip(z);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final String LIZLLL(String features) {
        Intrinsics.checkNotNullParameter(features, "features");
        return this.LIZ.LIZIZ.getResourceMultiViewTag(features);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJIIJ(VEVolumeParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZ.LIZIZ.setVolume(param);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final int LJIIL(VEDisplaySettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        return this.LIZ.LIZIZ.setDisplaySettings(settings);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJIILL(InterfaceC1761460vpV callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.LIZIZ.slamGetTextParagraphContent(callback);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJIJJLI(C0RFU listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.LJIIJ).add(listener);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJIL(boolean z) {
        this.LIZ.LIZIZ.enablePictureTestMode(z, false);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJIIJZLJL(VESize size) {
        Intrinsics.checkNotNullParameter(size, "size");
        this.LIZ.LIZIZ.changeRenderSize(size);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJIJIIJI(long j) {
        this.LIZ.LIZIZ.setRecordMaxDuration(j * 1000);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJIL(boolean z) {
        this.LIZ.LIZIZ.setEnableLoudness(z, -12);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJJI(C704200Rd1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LIZIZ.pauseRenderAsync(listener);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJJJI(boolean z) {
        C705580RfF.LIZ.logD("CameraKit, useMusic");
        this.LIZ.LIZIZ.LJIIJJI = z;
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJLI(C0RFU listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.LJIIJ).remove(listener);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final boolean LJJLIIIJJI(boolean z) {
        if (this.LIZ.LIZIZ.setEnableEarBack(z) == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void changeRecordMode(VERecordMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.LIZ.LIZIZ.changeRecordMode(mode);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final int loadRecordDraft(C0R95 recordDraft) {
        Intrinsics.checkNotNullParameter(recordDraft, "recordDraft");
        return this.LIZ.LIZIZ.loadDraft(recordDraft);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void motionPhotoFlush(int i) {
        InterfaceC1761500vpZ motionPhotoControl = this.LIZ.LIZIZ.getMotionPhotoControl();
        if (motionPhotoControl != null) {
            motionPhotoControl.LJJLIIIJ(i);
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJFF(final Function1<? super Integer, Unit> function1) {
        C705580RfF.LIZ.logD("CameraKit, stopRecordAsync");
        this.LIZ.LJIIZILJ(new VEListener.VECallListener() { // from class: X.0GAs
            @Override // com.ss.android.vesdk.VEListener.VECallListener
            public final void onDone(int i) {
                Function1<Integer, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Integer.valueOf(i));
                }
            }
        });
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJIJJ(final Function2<? super Integer, ? super Integer, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C705580RfF.LIZ.LIZ("CameraKit addCommonCallback");
        VERecorder vERecorder = this.LIZ;
        vERecorder.LIZIZ.addCommonCallback(new VECommonCallback() { // from class: X.0QtX
            @Override // com.ss.android.vesdk.VECommonCallback
            public final /* synthetic */ void onCallBackForTrack(int i, int i2, float f, long j) {
                VECommonCallback.CC.$default$onCallBackForTrack(this, i, i2, f, j);
            }

            @Override // com.ss.android.vesdk.VECommonCallback
            public final void onCallback(int i, int i2, float f, String str) {
                callback.invoke(Integer.valueOf(i), Integer.valueOf(i2));
            }
        });
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJII(Function1<? super VEShotScreenSettings.Builder, Unit> builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        VEShotScreenSettings.Builder builder2 = new VEShotScreenSettings.Builder();
        builder.invoke(builder2);
        this.LIZ.shotScreen(builder2.build());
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
        this.LIZ.LJ(c1759690vme.LIZ);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void setSpeed(float f) {
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraKit setSpeed: ");
        sb.append(f);
        c705580RfF.LIZ(StringBuilderCache.release(sb));
        this.LIZ.LIZIZ.setSpeed(f);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJIILJJIL(Function1<? super VEDisplaySettings.Builder, Unit> block) {
        VEDisplaySettings.Builder builder;
        Intrinsics.checkNotNullParameter(block, "block");
        VEDisplaySettings vEDisplaySettings = this.LIZ.LIZIZ.LJJJLIIL;
        if (vEDisplaySettings != null) {
            builder = new VEDisplaySettings.Builder(vEDisplaySettings);
        } else {
            builder = new VEDisplaySettings.Builder();
        }
        block.invoke(builder);
        VEDisplaySettings vEDisplaySettingsBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(vEDisplaySettingsBuild, "build(...)");
        LJIIL(vEDisplaySettingsBuild);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJI(int i) {
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraKit startPrePlay-> duration: ");
        sb.append(i);
        sb.append(", isLoop: ");
        sb.append(true);
        sb.append(", oldPrePlayStatus:");
        sb.append(this.LJII);
        c705580RfF.LIZ(StringBuilderCache.release(sb));
        this.LJII = true;
        VERecorder vERecorder = this.LIZ;
        VEPrePlayParams vEPrePlayParams = new VEPrePlayParams(i, true, 1);
        vEPrePlayParams.timeUnit = 1;
        vERecorder.LIZIZ.startPrePlay(vEPrePlayParams);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJIII(final VEListener.VECallListener vECallListener) {
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraKit, stopPrePlay oldPrePlayStatus:");
        sb.append(this.LJII);
        c705580RfF.LIZ(StringBuilderCache.release(sb));
        this.LJII = false;
        this.LIZ.LJIILLIIL(new VEListener.VECallListener() { // from class: X.0vmZ
            @Override // com.ss.android.vesdk.VEListener.VECallListener
            public final void onDone(int i) {
                C705580RfF c705580RfF2 = C705580RfF.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("CameraKit, stopPrePlay ret=");
                sb2.append(i);
                c705580RfF2.LIZ(StringBuilderCache.release(sb2));
                VEListener.VECallListener vECallListener2 = vECallListener;
                if (vECallListener2 != null) {
                    vECallListener2.onDone(i);
                }
                this.LJJLJLI(true);
            }
        });
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJJJJ(boolean z) {
        VEVideoEncodeSettings vEVideoEncodeSettingsLJI;
        int i = C1761540vpd.LIZ;
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraKit curDegree: ");
        sb.append(i);
        c705580RfF.LIZ(StringBuilderCache.release(sb));
        if (i != -1 && (vEVideoEncodeSettingsLJI = this.LIZ.LJI()) != null) {
            vEVideoEncodeSettingsLJI.setEncodeRotate(i);
            LJJLJ(vEVideoEncodeSettingsLJI);
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJJJLI(Function1<? super VEVideoEncodeSettings.Builder, Unit> block) {
        VEVideoEncodeSettings.Builder builder;
        Intrinsics.checkNotNullParameter(block, "block");
        VEVideoEncodeSettings vEVideoEncodeSettingsLJI = this.LIZ.LJI();
        if (vEVideoEncodeSettingsLJI != null) {
            builder = new VEVideoEncodeSettings.Builder(1, vEVideoEncodeSettingsLJI);
        } else {
            builder = new VEVideoEncodeSettings.Builder(1);
        }
        block.invoke(builder);
        VEVideoEncodeSettings vEVideoEncodeSettingsBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(vEVideoEncodeSettingsBuild, "build(...)");
        LJJLJ(vEVideoEncodeSettingsBuild);
    }

    public final void LJJLJ(VEVideoEncodeSettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        C1763100vs9.LIZJ(settings, this.LIZIZ, this.LIZ);
        this.LIZ.LIZIZ.changeVideoEncodeSettings(settings);
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ResolutionUni End-Mid changeVideoEncodeSettings ");
        sb.append(settings.getVideoRes().width);
        sb.append(':');
        sb.append(settings.getVideoRes().height);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
    }

    public final void LJJLJLI(boolean z) {
        if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            this.LJIIIZ.postValue(Boolean.valueOf(z));
        } else {
            this.LJIIIZ.setValue(Boolean.valueOf(z));
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.asve.recorder.media.VEMediaController$startRecordMp4Async$1", f = "VEMediaController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.asve.recorder.media.VEMediaController$startRecordMp4Async$1, reason: invalid class name */
    /* loaded from: classes19.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function1<Integer, Unit> $callback;
        public final /* synthetic */ boolean $micOpenTriggerByThis;
        public final /* synthetic */ String $mp4FilePath;
        public final /* synthetic */ float $speed;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(String str, float f, Function1<? super Integer, Unit> function1, boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$mp4FilePath = str;
            this.$speed = f;
            this.$callback = function1;
            this.$micOpenTriggerByThis = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VEMediaController.this.new AnonymousClass1(this.$mp4FilePath, this.$speed, this.$callback, this.$micOpenTriggerByThis, continuation);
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
                int iLJIILL = VEMediaController.this.LIZ.LJIILL(this.$mp4FilePath, this.$speed);
                this.$callback.invoke(Boxing.boxInt(iLJIILL));
                if (this.$micOpenTriggerByThis) {
                    if (iLJIILL == 0) {
                        InterfaceC1767010vyS interfaceC1767010vyS = VEMediaController.this.LJI;
                        if (interfaceC1767010vyS != null) {
                            interfaceC1767010vyS.LJIIJ();
                        }
                    } else {
                        InterfaceC1767010vyS interfaceC1767010vyS2 = VEMediaController.this.LJI;
                        if (interfaceC1767010vyS2 != null) {
                            interfaceC1767010vyS2.LIZLLL(iLJIILL);
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final int stopRecord(VEListener.VECallListener vECallListener) throws JSONException {
        C705580RfF.LIZ.logD("CameraKit, stopRecord");
        int iStopRecord = this.LIZ.LIZIZ.stopRecord(vECallListener);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, iStopRecord);
            if (VEConfigCenter.getInstance().getValue("ve_enable_report_business", false).booleanValue()) {
                C1765520vw3.onEvent("vesdk_event_recorder_record_finish", jSONObject, "business", false, true);
                return iStopRecord;
            }
            C1765520vw3.onEvent("vesdk_event_recorder_record_finish", jSONObject, "business");
            return iStopRecord;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.VERecorder", "storec", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return iStopRecord;
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LIZ(int i, int i2) {
        LJJJJLI(new ALambdaS9S0002000_35(i, i2, 2));
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJIJ(Surface surface, VERetCallback vERetCallback) {
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraKit changeSurfaceWithCallback-> surface: ");
        sb.append(surface);
        c705580RfF.LIZ(StringBuilderCache.release(sb));
        if (surface != null) {
            this.LIZ.LIZIZ.changeSurface(surface, vERetCallback);
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final boolean LJJIJIL(String modelPath, boolean z) {
        Intrinsics.checkNotNullParameter(modelPath, "modelPath");
        if (this.LIZ.LIZIZ.setEnableAEC(z, modelPath) == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJLIIIJL(float f, final Function1<? super Integer, Unit> function1) {
        C705580RfF.LIZ.logD("CameraKit, startRecordAsyncVe");
        LJJJJJ(false);
        VERecorder vERecorder = this.LIZ;
        VEListener.VECallListener vECallListener = new VEListener.VECallListener() { // from class: X.0GAr
            @Override // com.ss.android.vesdk.VEListener.VECallListener
            public final void onDone(int i) {
                Function1<Integer, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Integer.valueOf(i));
                }
            }
        };
        vERecorder.getClass();
        vERecorder.LIZIZ.startRecordAsync(f, new C1756120vgt(f, vECallListener));
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJ(final Function1 function1, boolean z) {
        if (!this.LJIIIIZZ) {
            return;
        }
        if (this.LIZIZ.LJIJ()) {
            this.LJIIIIZZ = false;
        }
        C705580RfF.LIZ.LIZ("CameraKit, stopPreviewAsync");
        VERecorder vERecorder = this.LIZ;
        vERecorder.LIZIZ.stopPreviewAsync(new VEListener.VECallListener(function1) { // from class: X.0eel
            public final /* synthetic */ Function1 LIZ;

            {
                Intrinsics.checkNotNullParameter(function1, "function");
                this.LIZ = function1;
            }

            @Override // com.ss.android.vesdk.VEListener.VECallListener
            public final /* synthetic */ void onDone(int i) {
                this.LIZ.invoke(Integer.valueOf(i));
            }
        }, z);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJIIZ(long j, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraKit initFollowingShotWindow-> path: ");
        sb.append(path);
        sb.append(", trimInUs: ");
        sb.append(0L);
        sb.append(", trimOutUs: ");
        sb.append(j);
        c705580RfF.LIZ(StringBuilderCache.release(sb));
        this.LIZ.LIZIZ.initFollowingShotWindow(path, 0L, j);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJIJIIJIL(Function0 function0, final Function1 function1) {
        C705580RfF c705580RfF = C705580RfF.LIZ;
        c705580RfF.logD("CameraKit deleteLastFrag");
        if (this.LIZ.LIZIZ.getRecordStatus() == 3) {
            LJFF(new ALambdaS258S0300000_35(this, (VEMediaController) function0, (Function0<Unit>) function1, (Function1<? super Integer, Unit>) 4));
            return;
        }
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LIZIZ()) {
            c705580RfF.logD("CameraKit deleteLastFrag async=0");
            this.LIZ.LIZIZ.deleteLastFrag();
        } else {
            VERecorder vERecorder = this.LIZ;
            vERecorder.LIZIZ.deleteLastFrag(new VEListener.VECallListener() { // from class: X.0Rtg
                @Override // com.ss.android.vesdk.VEListener.VECallListener
                public final void onDone(int i) {
                    C705580RfF c705580RfF2 = C705580RfF.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("CameraKit deleteLastFrag async=1, ret=");
                    sb.append(i);
                    c705580RfF2.logD(StringBuilderCache.release(sb));
                    Function1<Integer, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(Integer.valueOf(i));
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void startRecordAsync(float f, final Function1<? super Integer, Unit> callback) {
        InterfaceC1767010vyS interfaceC1767010vyS;
        Intrinsics.checkNotNullParameter(callback, "callback");
        final boolean z = false;
        LJJJJJ(false);
        C705580RfF.LIZ.logD("CameraKit, startRecordAsync");
        if (this.LJ.LIZLLL() && !this.LJ.LJIIIIZZ()) {
            z = true;
        }
        VERecorder vERecorder = this.LIZ;
        VEListener.VECallListener vECallListener = new VEListener.VECallListener() { // from class: X.0eej
            @Override // com.ss.android.vesdk.VEListener.VECallListener
            public final void onDone(int i) {
                InterfaceC1767010vyS interfaceC1767010vyS2;
                callback.invoke(Integer.valueOf(i));
                if (z && (interfaceC1767010vyS2 = this.LJI) != null) {
                    interfaceC1767010vyS2.LJIIJ();
                }
            }
        };
        vERecorder.getClass();
        vERecorder.LIZIZ.startRecordAsync(f, new C1756120vgt(f, vECallListener));
        if (z && (interfaceC1767010vyS = this.LJI) != null) {
            interfaceC1767010vyS.LIZ();
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void renderFrame(int i, int i2, Bitmap bitmap) {
        this.LIZ.LIZIZ.renderFrame(bitmap, i, i2, false, null);
    }

    public final VESize LJJLIL(int i, int i2, int i3) {
        if (i != 90 && i != 270) {
            return new VESize(i2, i3);
        }
        return new VESize(i3, i2);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJIIJJI(Surface surface, String deviceName, final Function1<? super Integer, Unit> function1) {
        InterfaceC1761530vpc interfaceC1761530vpc;
        Intrinsics.checkNotNullParameter(surface, "surface");
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        Iterator it = ((ArrayList) this.LJIIL).iterator();
        while (it.hasNext()) {
            ((InterfaceC1761400vpP) it.next()).LIZJ();
        }
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraKit, startPreviewAsync intercept: ");
        sb.append(false);
        c705580RfF.logD(StringBuilderCache.release(sb));
        this.LJIIIIZZ = true;
        this.LIZ.LIZIZ.attachCameraSettings(this.LIZJ);
        VEListener.VECallListener vECallListener = new VEListener.VECallListener() { // from class: X.0eek
            @Override // com.ss.android.vesdk.VEListener.VECallListener
            public final void onDone(int i) {
                Function1<Integer, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Integer.valueOf(i));
                }
                Iterator<VEListener.VECallListener> it2 = this.LJIIJJI.iterator();
                while (it2.hasNext()) {
                    it2.next().onDone(i);
                }
            }
        };
        if (surface.isValid() && (interfaceC1761530vpc = this.LJFF) != null) {
            interfaceC1761530vpc.LIZ("ve_recorder_start_to_surface_create");
        }
        this.LIZ.startPreviewAsync(surface, vECallListener);
        Iterator it2 = ((ArrayList) this.LJIIL).iterator();
        while (it2.hasNext()) {
            ((InterfaceC1761400vpP) it2.next()).LJFF();
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void startRecordMp4(String mp4FilePath, float f, Function1<? super Integer, Unit> callback) {
        Intrinsics.checkNotNullParameter(mp4FilePath, "mp4FilePath");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C705580RfF.LIZ.logD("CameraKit, startRecordMp4");
        boolean z = false;
        LJJJJJ(false);
        if (this.LJ.LIZLLL() && !this.LJ.LJIIIIZZ()) {
            z = true;
        }
        int iLJIILL = this.LIZ.LJIILL(mp4FilePath, f);
        callback.invoke(Integer.valueOf(iLJIILL));
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecordDraftOpti#open record draft opti# : startRecordMp4. ret=");
        sb.append(iLJIILL);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        if (z) {
            InterfaceC1767010vyS interfaceC1767010vyS = this.LJI;
            if (interfaceC1767010vyS != null) {
                interfaceC1767010vyS.LIZ();
            }
            if (iLJIILL == 0) {
                InterfaceC1767010vyS interfaceC1767010vyS2 = this.LJI;
                if (interfaceC1767010vyS2 != null) {
                    interfaceC1767010vyS2.LJIIJ();
                    return;
                }
                return;
            }
            InterfaceC1767010vyS interfaceC1767010vyS3 = this.LJI;
            if (interfaceC1767010vyS3 == null) {
                return;
            }
            interfaceC1767010vyS3.LIZLLL(iLJIILL);
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void startRecordMp4Async(String mp4FilePath, float f, Function1<? super Integer, Unit> callback) {
        InterfaceC1767010vyS interfaceC1767010vyS;
        Intrinsics.checkNotNullParameter(mp4FilePath, "mp4FilePath");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C705580RfF.LIZ.logD("CameraKit, startRecordMp4Async");
        boolean z = false;
        LJJJJJ(false);
        if (this.LJ.LIZLLL() && !this.LJ.LJIIIIZZ()) {
            z = true;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(mp4FilePath, f, callback, z, null), 2, null);
        if (z && (interfaceC1767010vyS = this.LJI) != null) {
            interfaceC1767010vyS.LIZ();
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJIIIZ(Surface surface, int i, int i2, boolean z) {
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraKit notifyFollowShotSurfaceChanged-> width: ");
        sb.append(i);
        sb.append(", height: ");
        sb.append(i2);
        c705580RfF.LIZ(StringBuilderCache.release(sb));
        this.LIZ.LIZIZ.notifyFollowShotSurfaceChanged(surface, i, i2, z);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJLIIIJLJLI(long j, long j2, String str, boolean z) {
        int i;
        Iterator it = ((ArrayList) this.LJIIL).iterator();
        while (it.hasNext()) {
            ((InterfaceC1761400vpP) it.next()).LIZIZ(j);
        }
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraKit, setMusicTime bgmPaths:");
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
        VERecorder vERecorder = this.LIZ;
        int i2 = (int) j;
        if (z) {
            i = 1;
        } else {
            i = 2;
        }
        vERecorder.LIZIZ.setRecordBGM(str, i2, -1, i);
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
    public final void LJJJZ(List mediaSegments, String videoDir, String str, int i, C703920RcZ listener) {
        Intrinsics.checkNotNullParameter(mediaSegments, "mediaSegments");
        Intrinsics.checkNotNullParameter(videoDir, "videoDir");
        Intrinsics.checkNotNullParameter(listener, "listener");
        VERecorder vERecorder = this.LIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mediaSegments, 10));
        Iterator it = mediaSegments.iterator();
        while (it.hasNext()) {
            ASMediaSegment aSMediaSegment = (ASMediaSegment) it.next();
            Intrinsics.checkNotNullParameter(aSMediaSegment, "<this>");
            arrayList.add(new C1760510vny(aSMediaSegment.b, aSMediaSegment.a));
        }
        vERecorder.LIZIZ.tryRestoreAsync(arrayList, str, i, 2, listener);
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void shotScreen(int i, int i2, boolean z, boolean z2, boolean z3, final Function2<? super Bitmap, ? super Integer, Unit> function2) {
        C705580RfF.LIZ.logD("CameraKit, shotScreen2");
        this.LIZ.LJIIL(i, i2, new VERecorder.IBitmapShotScreenCallback() { // from class: X.0JZ1
            @Override // com.ss.android.vesdk.VERecorder.IBitmapShotScreenCallback
            public final void LIZ(int i3, Bitmap bitmap) {
                Function2<Bitmap, Integer, Unit> function22 = function2;
                if (function22 != null) {
                    function22.invoke(bitmap, Integer.valueOf(i3));
                }
            }
        }, z, z2, z3);
    }

    public VEMediaController(VERecorder recorder, InterfaceC1764460vuL recorderContext, VECameraSettings cameraSettings, VECameraController cameraController, IAudioController audioController, InterfaceC1761530vpc interfaceC1761530vpc) {
        Intrinsics.checkNotNullParameter(recorder, "recorder");
        Intrinsics.checkNotNullParameter(recorderContext, "recorderContext");
        Intrinsics.checkNotNullParameter(cameraSettings, "cameraSettings");
        Intrinsics.checkNotNullParameter(cameraController, "cameraController");
        Intrinsics.checkNotNullParameter(audioController, "audioController");
        this.LIZ = recorder;
        this.LIZIZ = recorderContext;
        this.LIZJ = cameraSettings;
        this.LIZLLL = cameraController;
        this.LJ = audioController;
        this.LJFF = interfaceC1761530vpc;
        this.LJIIIIZZ = true;
        this.LJIIIZ = new MutableLiveData<>();
        this.LJIIJ = new ArrayList();
        this.LJIIJJI = new ArrayList();
        this.LJIIL = new ArrayList();
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void shotScreen(String str, final int i, final int i2, boolean z, final boolean z2, Bitmap.CompressFormat format, final InterfaceC1756310vhC interfaceC1756310vhC) {
        Intrinsics.checkNotNullParameter(format, "format");
        C705580RfF.LIZ.logD("CameraKit, shotScreen1");
        VERecorder vERecorder = this.LIZ;
        vERecorder.getClass();
        C1763920vtT.LIZ(1L, "ve_use_camera");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        vERecorder.LIZIZ.shotScreen(str, i, i2, z, z2, format, new InterfaceC1756310vhC() { // from class: X.0vh7
            public final /* synthetic */ boolean LIZJ = true;

            @Override // X.InterfaceC1756310vhC
            public final void LIZ(int i3) throws JSONException {
                try {
                    JSONObject jSONObject = new JSONObject();
                    String str2 = "vesdk_event_recorder_shot_screen";
                    jSONObject.put("width", i);
                    jSONObject.put("height", i2);
                    jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, i3);
                    if (this.LIZJ) {
                        str2 = "vesdk_event_recorder_take_picture";
                    }
                    jSONObject.put("is_effect", z2);
                    jSONObject.put("duration", System.currentTimeMillis() - jCurrentTimeMillis);
                    if (VEConfigCenter.getInstance().getValue("ve_enable_report_business", false).booleanValue()) {
                        C1765520vw3.onEvent(str2, jSONObject, "business", false, true);
                    } else {
                        C1765520vw3.onEvent(str2, jSONObject, "business");
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ve.VERecorder$5", "onShotScreen", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                interfaceC1756310vhC.LIZ(i3);
            }
        });
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void concatAsync(String videoPath, String audioPath, boolean z, String description, String coment, final Function1<? super RecorderConcatResult, Unit> function1, AbstractC1757240vih abstractC1757240vih, boolean z2) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(audioPath, "audioPath");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(coment, "coment");
        if (z) {
            this.LIZ.LIZIZ("", "", new InterfaceC1756330vhE() { // from class: X.0vo3
                @Override // X.InterfaceC1756330vhE
                public final void LIZ(int i, String str, String str2) {
                    Function1<RecorderConcatResult, Unit> function12 = function1;
                    if (function12 != null) {
                        Intrinsics.checkNotNull(str);
                        Intrinsics.checkNotNull(str2);
                        function12.invoke(new RecorderConcatResult(i, str, str2));
                    }
                }
            });
        } else {
            this.LIZ.LIZIZ(description, coment, new InterfaceC1756330vhE() { // from class: X.0vo4
                @Override // X.InterfaceC1756330vhE
                public final void LIZ(int i, String str, String str2) {
                    Function1<RecorderConcatResult, Unit> function12 = function1;
                    if (function12 != null) {
                        Intrinsics.checkNotNull(str);
                        Intrinsics.checkNotNull(str2);
                        function12.invoke(new RecorderConcatResult(i, str, str2));
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJIIZILJ(String strImagePath, int i, int i2, Bitmap.CompressFormat format, InterfaceC1759540vmP interfaceC1759540vmP, boolean z, VERecorder.IVEFrameShotScreenCallback frameCallback, int i3) {
        Intrinsics.checkNotNullParameter(strImagePath, "strImagePath");
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(frameCallback, "frameCallback");
        VEShotScreenSettings.Builder builder = new VEShotScreenSettings.Builder();
        builder.LJI(i3);
        builder.LIZIZ(strImagePath);
        builder.setTargetResolution(LJJLIL(i3, i, i2));
        builder.setFormat(format);
        builder.setNeedDelay(z);
        builder.setNeedEffect(true);
        if (interfaceC1759540vmP != null) {
            Intrinsics.checkNotNull(builder);
            builder.LJIIIIZZ(new C1759590vmU(interfaceC1759540vmP));
        }
        builder.LIZJ(frameCallback);
        builder.LIZLLL();
        builder.LJFF(strImagePath);
        this.LIZ.shotScreen(builder.build());
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJIJLIJ(String strImagePath, int i, int i2, boolean z, Bitmap.CompressFormat format, Function1<? super Integer, Unit> callback, boolean z2, int i3) {
        Intrinsics.checkNotNullParameter(strImagePath, "strImagePath");
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C705580RfF.LIZ.logD("CameraKit, shotScreen3");
        VEShotScreenSettings.Builder builder = new VEShotScreenSettings.Builder();
        builder.LJI(i3);
        builder.LIZIZ(strImagePath);
        builder.setTargetResolution(LJJLIL(i3, i, i2));
        builder.setNeedEffect(z);
        builder.setFormat(format);
        builder.LJII(new C1759670vmc(callback));
        builder.setNeedDelay(z2);
        this.LIZ.shotScreen(builder.build());
    }

    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    public final void LJJ(String strImagePath, int i, int i2, Bitmap.CompressFormat format, Function1 function1, Function2 function2, InterfaceC1759540vmP interfaceC1759540vmP, boolean z, int i3) {
        C1759650vma c1759650vma;
        Intrinsics.checkNotNullParameter(strImagePath, "strImagePath");
        Intrinsics.checkNotNullParameter(format, "format");
        VEShotScreenSettings.Builder builder = new VEShotScreenSettings.Builder();
        builder.LJI(i3);
        builder.LIZIZ(strImagePath);
        builder.setTargetResolution(LJJLIL(i3, i, i2));
        builder.setFormat(format);
        builder.setNeedDelay(z);
        builder.setNeedEffect(true);
        Intrinsics.checkNotNull(builder);
        builder.LJIIIIZZ(new C1759590vmU(interfaceC1759540vmP));
        if (function1 != null) {
            builder.LJII(new C1759670vmc(function1));
        } else {
            if (function2 != null) {
                c1759650vma = new C1759650vma(function2);
            } else {
                c1759650vma = null;
            }
            builder.setBitmapCallback(c1759650vma);
        }
        this.LIZ.shotScreen(builder.build());
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01df  */
    @Override // com.ss.android.ugc.asve.recorder.media.IMediaController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJLIIL(int r27, int r28, android.graphics.Bitmap.CompressFormat r29, final boolean r30, final boolean r31, final kotlin.jvm.functions.Function2 r32, final kotlin.jvm.functions.Function2 r33, final X.InterfaceC1759540vmP r34, boolean r35, boolean r36, final boolean r37, final boolean r38, final int r39, boolean r40) {
        /*
            Method dump skipped, instructions count: 596
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.asve.recorder.media.VEMediaController.LJJJLIIL(int, int, android.graphics.Bitmap$CompressFormat, boolean, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, X.0vmP, boolean, boolean, boolean, boolean, int, boolean):void");
    }
}
