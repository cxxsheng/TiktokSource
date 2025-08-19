package com.ss.android.ugc.closefriends.recorder;

import X.AbstractC1765110vvO;
import X.C03AS;
import X.C1374660lld;
import X.C1392630mEc;
import X.C1764330vu8;
import X.C1764640vud;
import X.C1764720vul;
import X.C1764750vuo;
import X.C1765100vvN;
import X.C1766940vyL;
import X.C1767500vzF;
import X.C1767510vzG;
import X.C1769740w2r;
import X.C1769800w2x;
import X.C1769810w2y;
import X.C1769820w2z;
import X.C1769830w30;
import X.C1769870w34;
import X.C1769880w35;
import X.C1769890w36;
import X.C1769910w38;
import X.C1769990w3G;
import X.C1770000w3H;
import X.C1770010w3I;
import X.C1770500w45;
import X.C1771850w6G;
import X.C1771900w6L;
import X.C1773870w9W;
import X.C1795780wir;
import X.C2384591IGg;
import X.C942780aX3;
import X.InterfaceC1374590llW;
import X.InterfaceC1374650llc;
import X.InterfaceC1764440vuJ;
import X.InterfaceC1764740vun;
import X.InterfaceC1765880vwd;
import X.InterfaceC1766930vyK;
import X.InterfaceC1768580w0z;
import X.InterfaceC1769620w2f;
import X.InterfaceC1769900w37;
import X.InterfaceC2384631IGk;
import X.InterfaceC2384641IGl;
import X.InterfaceC703850RcS;
import X.InterfaceC704500RdV;
import X.InterfaceC940690aTg;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.litecam.camera.LiteCamVECameraController;
import com.bytedance.creativex.litecam.constant.LITECAM_CAMERA_OPTION_FLAG;
import com.bytedance.creativex.litecam.constant.LiteCamEncodeBitrateMode;
import com.bytedance.creativex.litecam.constant.LiteCamEncodeProfile;
import com.bytedance.creativex.litecam.constant.LiteCamEncodeStandard;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.recorder.beauty.MomentCameraBeautyController;
import com.ss.android.ugc.aweme.closefriends.runtime.ab.abtest.IMChangePicCameraBtnFixSetting;
import com.ss.android.ugc.aweme.services.camera.DefaultMomentCameraBeautyController;
import com.ss.android.ugc.aweme.services.camera.DefaultMomentCameraCaptureController;
import com.ss.android.ugc.aweme.services.camera.IMomentCamera;
import com.ss.android.ugc.aweme.services.camera.IMomentCameraBeautyController;
import com.ss.android.ugc.aweme.services.camera.IMomentCameraCaptureController;
import com.ss.android.ugc.aweme.services.camera.IMomentFilterController;
import com.ss.android.ugc.aweme.services.camera.MomentCameraEvent;
import com.ss.android.ugc.aweme.services.camera.MomentCameraFacing;
import com.ss.android.ugc.aweme.services.camera.MomentCameraInitConfig;
import com.ss.android.ugc.aweme.services.camera.MomentCameraSetting;
import com.ss.android.ugc.aweme.services.camera.MotionShootConfig;
import com.ss.android.ugc.aweme.services.camera.RecordCallback;
import com.ss.android.ugc.aweme.services.camera.SingleCameraDeviceInfo;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.closefriends.camera.ui.progress.MomentCircleProgressSegmentView;
import com.ss.android.ugc.closefriends.recorder.MomentCamera;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.vesdk.VECameraCapture;
import com.ss.android.vesdk.VECameraSettings;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VEDisplaySettings;
import com.ss.android.vesdk.VEInfo;
import com.ss.android.vesdk.VEMulticamMode;
import com.ss.android.vesdk.VERecorder;
import com.ss.android.vesdk.VESDK;
import com.ss.android.vesdk.VESize;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS179S0101000_35;
import kotlin.jvm.internal.ALambdaS508S0200000_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class MomentCamera implements IMomentCamera, InterfaceC1766930vyK {
    public C1764720vul LIZ;
    public VERecorder LIZIZ;
    public VECameraCapture LIZJ;
    public C2384591IGg LIZLLL;
    public C1392630mEc LJ;
    public RecordCallback LJFF;
    public int LJI;
    public int LJII;
    public MomentCameraInitConfig LJIIIIZZ;
    public C1770010w3I LJIIIZ;
    public Context LJIIJ;
    public InterfaceC1769900w37 LJIIJJI;
    public final Function4<Integer, Integer, String, VERecorder, Unit> LJIIL = new Function4<Integer, Integer, String, VERecorder, Unit>() { // from class: com.ss.android.ugc.closefriends.recorder.MomentCamera$externalInfoCallback$1
        {
            super(4);
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, String str, VERecorder vERecorder) throws JSONException {
            int iIntValue = num.intValue();
            num2.intValue();
            Intrinsics.checkNotNullParameter(vERecorder, "<unused var>");
            MomentCamera momentCamera = this.this$0;
            momentCamera.getClass();
            ThreadExtensionKt.LIZLLL(0L, new ALambdaS179S0101000_35(iIntValue, momentCamera, 3));
            if (iIntValue == 1050) {
                String str2 = C1770500w45.LIZ;
                C1770500w45.LJI = System.currentTimeMillis();
                if (C1770500w45.LJFF > 0) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", C1770500w45.LJI - C1770500w45.LJFF);
                    C1771900w6L.LIZIZ("im_camera_performance_effect_first_frame", jSONObject);
                }
            } else if (iIntValue == VEInfo.TE_INFO_PREVIEW_FIRST_FRAME_SCREEN) {
                String str3 = C1770500w45.LIZ;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (C1770500w45.LJIIJ > 0) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("duration", jCurrentTimeMillis - C1770500w45.LJIIJ);
                    C1771900w6L.LIZIZ("im_camera_performance_camera_frame_delay", jSONObject2);
                }
            } else if (iIntValue == 1053) {
                this.this$0.LJJ.onNext(Unit.INSTANCE);
            }
            return Unit.INSTANCE;
        }
    };
    public final C1769820w2z LJIILIIL = new InterfaceC703850RcS() { // from class: X.0w2z
        @Override // X.InterfaceC703850RcS
        public final void LIZJ() throws JSONException {
            Object obj;
            Object obj2;
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean z = false;
            if (C1770500w45.LIZIZ) {
                C1770500w45.LIZIZ = false;
                z = true;
            }
            C1770500w45.LJFF = jCurrentTimeMillis;
            if (C1770500w45.LJ > 0) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("duration", C1770500w45.LJFF - C1770500w45.LJ);
                String str = ProfileManager.VERSION;
                if (!z) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                jSONObject.put("is_cold_start", obj);
                C1771900w6L.LIZIZ("im_camera_performance_open_camera", jSONObject);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("duration", C1770500w45.LJFF - C1770500w45.LIZJ);
                jSONObject2.put("enter_from", C1770500w45.LIZ);
                if (!z) {
                    obj2 = "0";
                } else {
                    obj2 = ProfileManager.VERSION;
                }
                jSONObject2.put("is_cold_start", obj2);
                C1771900w6L.LIZIZ("im_camera_performance_camera_first_frame", jSONObject2);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("duration", C1770500w45.LIZLLL - C1770500w45.LIZJ);
                jSONObject3.put("enter_from", C1770500w45.LIZ);
                if (!z) {
                    str = "0";
                }
                jSONObject3.put("is_cold_start", str);
                C1771900w6L.LIZIZ("im_camera_performance_record_page_first_frame", jSONObject3);
            }
            C1770500w45.LJIIJ = jCurrentTimeMillis;
            C1771850w6G.LJI("Moment_Camera_", "OnFrameRefreshListener call");
            this.LIZ.LJIJJLI.onNext(Unit.INSTANCE);
        }
    };
    public int[] LJIILJJIL = {OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H};
    public int[] LJIILL = {OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H};
    public MomentCameraSetting LJIILLIIL = new MomentCameraSetting();
    public final C1769890w36 LJIIZILJ = new C1769890w36();
    public C1374660lld LJIJ;
    public MomentCameraBeautyController LJIJI;
    public C1769880w35 LJIJJ;
    public final PublishSubject<Unit> LJIJJLI;
    public final PublishSubject<MomentCameraEvent> LJIL;
    public final PublishSubject<Unit> LJJ;
    public final PublishSubject<Unit> LJJI;
    public C1773870w9W LJJIFFI;
    public String LJJII;
    public final boolean LJJIII;
    public final CoroutineScope LJJIIJ;
    public final C1769740w2r LJJIIJZLJL;
    public final C1769800w2x LJJIIZ;
    public final C1769810w2y LJJIIZI;
    public final Function1<Integer, Unit> LJJIJ;
    public final MomentCamera$recordLayoutListener$1 LJJIJIIJI;

    @Override // X.InterfaceC1766930vyK
    public final void onChange() {
    }

    @Override // X.InterfaceC1766930vyK
    public final void onZoomSupport(int i, boolean z, boolean z2, float f, List<Integer> list) {
    }

    @Override // com.ss.android.ugc.aweme.services.camera.IMomentCamera
    public final IMomentFilterController filterController() {
        return this.LJIJ;
    }

    @Override // com.ss.android.ugc.aweme.services.camera.IMomentCamera
    public final MomentCameraSetting getCameraSetting() {
        return this.LJIILLIIL;
    }

    @Override // com.ss.android.ugc.aweme.services.camera.IMomentCamera
    public final Observable<MomentCameraEvent> observeCameraEvent() {
        return this.LJIL;
    }

    @Override // com.ss.android.ugc.aweme.services.camera.IMomentCamera
    public final Observable<Unit> observeFirstFrameRender() {
        return this.LJIJJLI;
    }

    public final LiteCamVECameraController LJ() {
        C1764720vul c1764720vul = this.LIZ;
        if (c1764720vul == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liteCam");
            c1764720vul = null;
        }
        return c1764720vul.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.camera.IMomentCamera
    public final View getCameraView() {
        C1773870w9W c1773870w9W = this.LJJIFFI;
        if (c1773870w9W == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewRootView");
            return null;
        }
        return c1773870w9W;
    }

    @Override // com.ss.android.ugc.aweme.services.camera.IMomentCamera
    public final boolean isCameraRunning() {
        if (LJ().LJIILIIL() == 3) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.camera.IMomentCamera
    public final Observable<Unit> observeEffectFirstFrame() {
        Observable<Unit> observableHide = this.LJJI.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // com.ss.android.ugc.aweme.services.camera.IMomentCamera
    public final Observable<Unit> observePreviewDisplayChanged() {
        Observable<Unit> observableHide = this.LJJ.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    public final InterfaceC1769620w2f LIZLLL() {
        C1764720vul c1764720vul = this.LIZ;
        if (c1764720vul == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liteCam");
            c1764720vul = null;
        }
        return (InterfaceC1769620w2f) c1764720vul.LJFF.getValue();
    }

    public final boolean LJFF() {
        if (this.LJIILLIIL.getCameraFacing() != MomentCameraFacing.BACK_WIDE && this.LJIILLIIL.getFlashMode() == 1) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0w35] */
    @Override // com.ss.android.ugc.aweme.services.camera.IMomentCamera
    public final IMomentCameraCaptureController captureController() {
        if (this.LJIJJ == null) {
            final LiteCamVECameraController liteCamVECameraControllerLJ = LJ();
            this.LJIJJ = new IMomentCameraCaptureController(liteCamVECameraControllerLJ) { // from class: X.0w35
                public final InterfaceC1765840vwZ LIZ;

                {
                    Intrinsics.checkNotNullParameter(liteCamVECameraControllerLJ, "cameraController");
                    this.LIZ = liteCamVECameraControllerLJ;
                }

                @Override // com.ss.android.ugc.aweme.services.camera.IMomentCameraCaptureController
                public final void focusAtPoint(int i, int i2, float f, int i3, int i4) {
                    this.LIZ.LJII(i, f, new float[]{i3, i4}, i2);
                }
            };
        }
        C1769880w35 c1769880w35 = this.LJIJJ;
        if (c1769880w35 == null) {
            return DefaultMomentCameraCaptureController.INSTANCE;
        }
        return c1769880w35;
    }

    @Override // com.ss.android.ugc.aweme.services.camera.IMomentCamera
    public final int getCameraState() {
        int iLJIILIIL = LJ().LJIILIIL();
        if (iLJIILIIL != 2) {
            if (iLJIILIIL == 3) {
                return 2;
            }
            return 0;
        }
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.services.camera.IMomentCamera
    public final TextureView getTextureView() {
        View viewLIZIZ;
        InterfaceC1769900w37 interfaceC1769900w37 = this.LJIIJJI;
        if (interfaceC1769900w37 != null) {
            viewLIZIZ = interfaceC1769900w37.LIZIZ();
        } else {
            viewLIZIZ = null;
        }
        if (!(viewLIZIZ instanceof TextureView)) {
            return null;
        }
        return (TextureView) viewLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.camera.IMomentCamera
    public final boolean isCameraClosed() {
        int iLJIILIIL = LJ().LJIILIIL();
        if (iLJIILIIL != 4 && iLJIILIIL != 0) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.camera.IMomentCamera
    public final IMomentCameraBeautyController beautyController() {
        if (this.LJIJI == null) {
            C1764720vul c1764720vul = this.LIZ;
            if (c1764720vul == null) {
                Intrinsics.throwUninitializedPropertyAccessException("liteCam");
                c1764720vul = null;
            }
            this.LJIJI = new MomentCameraBeautyController((InterfaceC1374590llW) c1764720vul.LJIIIIZZ.getValue());
        }
        MomentCameraBeautyController momentCameraBeautyController = this.LJIJI;
        if (momentCameraBeautyController == null) {
            return DefaultMomentCameraBeautyController.INSTANCE;
        }
        return momentCameraBeautyController;
    }

    public final void LJI() {
        int i;
        StringBuilder sb = new StringBuilder("onCameraOpened, ");
        int flashMode = this.LJIILLIIL.getFlashMode();
        if (this.LJIILLIIL.isBack() && flashMode != -1) {
            LiteCamVECameraController liteCamVECameraControllerLJ = LJ();
            if (flashMode != 1 && flashMode == 3) {
                i = 2;
            } else {
                i = 0;
            }
            liteCamVECameraControllerLJ.LJIJJLI(i);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("switchFlashMode: ");
            sb2.append(flashMode);
            sb.append(StringBuilderCache.release(sb2));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C1771850w6G.LJI("Moment_Camera_", string);
    }

    @Override // com.ss.android.ugc.aweme.services.camera.IMomentCamera
    public final void destroy() {
        CoroutineScopeKt.cancel$default(this.LJJIIJ, null, 1, null);
        C1771850w6G.LJI("Moment_Camera_", "destroy");
        C1764720vul c1764720vul = this.LIZ;
        if (c1764720vul == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liteCam");
            c1764720vul = null;
        }
        InterfaceC1768580w0z interfaceC1768580w0z = (InterfaceC1768580w0z) c1764720vul.LJIIIZ.getValue();
        interfaceC1768580w0z.LIZLLL(this.LJIIL);
        interfaceC1768580w0z.LJI(this.LJJIIJZLJL);
        interfaceC1768580w0z.LIZJ(this.LJJIIZI);
        LiteCamVECameraController liteCamVECameraControllerLJ = LJ();
        C1769820w2z listener = this.LJIILIIL;
        liteCamVECameraControllerLJ.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1764330vu8 c1764330vu8 = liteCamVECameraControllerLJ.G;
        c1764330vu8.getClass();
        c1764330vu8.LIZLLL.remove(listener);
        liteCamVECameraControllerLJ.LJIJ(this.LJJIIZ);
        IMomentCamera.DefaultImpls.closeCamera$default(this, false, 1, null);
        InterfaceC1769900w37 interfaceC1769900w37 = this.LJIIJJI;
        if (interfaceC1769900w37 != null) {
            interfaceC1769900w37.release();
        }
        MomentCameraInitConfig momentCameraInitConfig = this.LJIIIIZZ;
        if (momentCameraInitConfig != null && !momentCameraInitConfig.getDisableRefactorRecorder()) {
            VESDK.enableRefactorRecorder(false);
            VESDK.enableAudioCapture(false);
        }
        C03AS.LIZ();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0w2z] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0w2r] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0w2x] */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0w2y] */
    /* JADX WARN: Type inference failed for: r0v18, types: [com.ss.android.ugc.closefriends.recorder.MomentCamera$recordLayoutListener$1] */
    public MomentCamera() {
        PublishSubject<Unit> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJIJJLI = publishSubjectCreate;
        PublishSubject<MomentCameraEvent> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.LJIL = publishSubjectCreate2;
        PublishSubject<Unit> publishSubjectCreate3 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate3, "create(...)");
        this.LJJ = publishSubjectCreate3;
        PublishSubject<Unit> publishSubjectCreate4 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate4, "create(...)");
        this.LJJI = publishSubjectCreate4;
        this.LJJIII = true;
        this.LJJIIJ = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain()));
        this.LJJIIJZLJL = new InterfaceC1764440vuJ() { // from class: X.0w2r
            @Override // X.InterfaceC1764440vuJ
            public final void LIZ(int i) {
            }

            @Override // X.InterfaceC1764440vuJ
            public final void LIZIZ(int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onNativeInitCallBack ");
                sb.append(i);
                C1771850w6G.LJI("Moment_Camera_", StringBuilderCache.release(sb));
                if (i >= 0) {
                    C1374660lld c1374660lld = this.LIZ.LJIJ;
                    if (c1374660lld != null) {
                        c1374660lld.onEnvReady();
                    }
                    this.LIZ.LJIL.onNext(new MomentCameraEvent(100));
                }
            }
        };
        this.LJJIIZ = new InterfaceC1766930vyK() { // from class: X.0w2x
            @Override // X.InterfaceC1766930vyK
            public final void onChange() {
            }

            @Override // X.InterfaceC1766930vyK
            public final void onZoomSupport(int i, boolean z, boolean z2, float f, List<Integer> list) {
                Function2<Integer, SingleCameraDeviceInfo, Unit> onCameraInfoGet;
                float fIntValue;
                Integer num;
                MomentCamera momentCamera = this.LIZ;
                if (momentCamera.LJIIJ == null) {
                    return;
                }
                LiteCamVECameraController liteCamVECameraControllerLJ = momentCamera.LJ();
                MomentCamera momentCamera2 = this.LIZ;
                C1769890w36 c1769890w36 = momentCamera2.LJIIZILJ;
                MomentCameraFacing facing = momentCamera2.LJIILLIIL.getCameraFacing();
                c1769890w36.getClass();
                Intrinsics.checkNotNullParameter(facing, "facing");
                LinkedHashMap linkedHashMap = (LinkedHashMap) c1769890w36.LIZ;
                Object c1769830w30 = linkedHashMap.get(facing);
                if (c1769830w30 == null) {
                    SingleCameraDeviceInfo singleCameraDeviceInfo = new SingleCameraDeviceInfo();
                    singleCameraDeviceInfo.setCameraFacing(facing);
                    c1769830w30 = new C1769830w30(singleCameraDeviceInfo);
                    linkedHashMap.put(facing, c1769830w30);
                }
                C1769830w30 c1769830w302 = (C1769830w30) c1769830w30;
                c1769830w302.LIZIZ = i;
                SingleCameraDeviceInfo singleCameraDeviceInfo2 = c1769830w302.LIZ;
                if (singleCameraDeviceInfo2 == null) {
                    return;
                }
                if (this.LIZ.LJIILLIIL.getCameraFacing().isBack()) {
                    singleCameraDeviceInfo2.setSupportWideAngle(C1766870vyE.LIZ(liteCamVECameraControllerLJ));
                }
                singleCameraDeviceInfo2.setSupportZoom(z);
                if (list == null) {
                    list = CollectionsKt__CollectionsKt.emptyList();
                }
                Intrinsics.checkNotNullParameter(list, "<set-?>");
                c1769830w302.LIZLLL = list;
                c1769830w302.LIZJ = (int) f;
                if (c1769830w302.LIZIZ == VECameraSettings.CAMERA_TYPE.TYPE1.ordinal()) {
                    SingleCameraDeviceInfo singleCameraDeviceInfo3 = c1769830w302.LIZ;
                    if (c1769830w302.LIZJ > 0 && (!c1769830w302.LIZLLL.isEmpty()) && (num = (Integer) CollectionsKt___CollectionsKt.getOrNull(c1769830w302.LIZLLL, c1769830w302.LIZJ)) != null) {
                        fIntValue = num.intValue() / ((Number) CollectionsKt___CollectionsKt.first((List) c1769830w302.LIZLLL)).floatValue();
                    } else {
                        fIntValue = 0.0f;
                    }
                    singleCameraDeviceInfo3.setMaxZoomFactor(fIntValue);
                } else {
                    c1769830w302.LIZ.setMaxZoomFactor(f);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onZoomSupport,cameraType:");
                sb.append(i);
                sb.append(", supportZoom:");
                sb.append(z);
                sb.append(", supportSmooth:");
                sb.append(z2);
                sb.append(", maxZoom:");
                sb.append(f);
                sb.append(", realMax:");
                sb.append(c1769830w302.LIZ.getMaxZoomFactor());
                C1771850w6G.LJI("Moment_Camera_", StringBuilderCache.release(sb));
                singleCameraDeviceInfo2.getReceiveEvent().add(1);
                MomentCameraInitConfig momentCameraInitConfig = this.LIZ.LJIIIIZZ;
                if (momentCameraInitConfig != null && (onCameraInfoGet = momentCameraInitConfig.getOnCameraInfoGet()) != null) {
                    onCameraInfoGet.invoke(1, singleCameraDeviceInfo2);
                }
            }
        };
        this.LJJIIZI = new VECommonCallback() { // from class: X.0w2y
            public long LIZ = -100;

            @Override // com.ss.android.vesdk.VECommonCallback
            public final /* synthetic */ void onCallBackForTrack(int i, int i2, float f, long j) {
                VECommonCallback.CC.$default$onCallBackForTrack(this, i, i2, f, j);
            }

            @Override // com.ss.android.vesdk.VECommonCallback
            public final void onCallback(int i, int i2, float f, String str) {
                if (i != VEInfo.TE_RECORD_INFO_RECORDING_CLIP_TIMESTAMP) {
                    return;
                }
                long millis = TimeUnit.MICROSECONDS.toMillis((long) f);
                if (millis != this.LIZ && millis != 0) {
                    this.LIZ = millis;
                    C1392630mEc c1392630mEc = this.LIZIZ.LJ;
                    if (c1392630mEc != null) {
                        c1392630mEc.a = CollectionsKt__CollectionsKt.emptyList();
                        c1392630mEc.b = millis;
                        c1392630mEc.r = 1;
                        c1392630mEc.postInvalidate();
                    }
                    RecordCallback recordCallback = this.LIZIZ.LJFF;
                    if (recordCallback != null) {
                        recordCallback.onProcessMicros(millis);
                    }
                    C1795780wir.LIZ().LJIIIIZZ().LJIILLIIL();
                    if (millis >= 10000) {
                        C1771850w6G.LJI("Moment_Camera_", "record time max stop");
                        this.LIZIZ.LIZLLL().LJFF(this.LIZIZ.LJJIJ);
                    }
                }
            }
        };
        this.LJJIJ = new ALambdaS919S0100000_35(this, 216);
        this.LJJIJIIJI = new InterfaceC2384631IGk() { // from class: com.ss.android.ugc.closefriends.recorder.MomentCamera$recordLayoutListener$1
            @Override // X.InterfaceC2384631IGk
            public final void LIZ(int i) {
            }

            @Override // X.InterfaceC2384631IGk
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC2384631IGk
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC2384631IGk
            public final void LJFF(float f) {
            }

            @Override // X.InterfaceC2384631IGk
            public final void LJI() {
            }

            @Override // X.InterfaceC2384631IGk
            public final void LJ() throws JSONException {
                C1771850w6G.LJI("Moment_Camera_", "onRecordEnd");
                LJII();
            }

            @Override // X.InterfaceC2384631IGk
            public final boolean LJIIIIZZ() {
                RecordCallback recordCallback = this.LIZ.LJFF;
                if (recordCallback != null) {
                    recordCallback.onRecordFail(-1);
                    return false;
                }
                return false;
            }

            @Override // X.InterfaceC2384631IGk
            public final void onAudioPremissRejected() {
                RecordCallback recordCallback = this.LIZ.LJFF;
                if (recordCallback != null) {
                    recordCallback.onAudioPremissRejected();
                }
            }

            @Override // X.InterfaceC2384631IGk
            public final void shotScreen() {
                C1771850w6G.LJI("Moment_Camera_", "shotScreen");
                RecordCallback recordCallback = this.LIZ.LJFF;
                if (recordCallback != null) {
                    recordCallback.shotScreen();
                }
            }

            @Override // X.InterfaceC2384631IGk
            public final void LIZJ() {
                C942780aX3 c942780aX3 = new C942780aX3();
                c942780aX3.LJ("status", "failed", InterfaceC940690aTg.LIZ);
                C1771900w6L.LIZ("tool_performance_press_record_button", c942780aX3.LIZ);
                RecordCallback recordCallback = this.LIZ.LJFF;
                if (recordCallback != null) {
                    recordCallback.onRecordFail(-1);
                }
            }

            @Override // X.InterfaceC2384631IGk
            public final void LJII() throws JSONException {
                String str = C1770500w45.LIZ;
                float fLIZJ = this.LIZ.LIZLLL().LIZJ();
                int iLJI = this.LIZ.LIZLLL().LJI();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("fps", Float.valueOf(fLIZJ));
                jSONObject.put("lag_count", iLJI);
                C1771900w6L.LIZIZ("im_camera_performance_video_record", jSONObject);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onRecordEnd : ");
                sb.append(false);
                sb.append(", file path : ");
                sb.append(C1764640vud.LIZ().getWorkspace().getAbsolutePath());
                C1771850w6G.LJI("Moment_Camera_", StringBuilderCache.release(sb));
                this.LIZ.LIZLLL().LJFF(this.LIZ.LJJIJ);
            }

            @Override // X.InterfaceC2384631IGk
            public final void onRecordStart() throws JSONException {
                String str;
                String str2 = C1770500w45.LIZ;
                float fLJIILIIL = this.LIZ.LIZLLL().LJIILIIL();
                int iLJII = this.LIZ.LIZLLL().LJII();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("fps", Float.valueOf(fLJIILIIL));
                jSONObject.put("lag_count", iLJII);
                C1771900w6L.LIZIZ("im_camera_performance_video_preview", jSONObject);
                C1795780wir.LIZ().LJ().LIZ();
                C1771850w6G.LJI("Moment_Camera_", "startRecord delete removeRecordingTempFiles");
                this.LIZ.LIZLLL().LJIJJ(AFLambdaS387S0000000_29.get$arr$(410));
                MomentCamera momentCamera = this.LIZ;
                C1770010w3I c1770010w3I = momentCamera.LJIIIZ;
                String str3 = null;
                if (c1770010w3I != null) {
                    str = c1770010w3I.LJIIIIZZ;
                } else {
                    str = null;
                }
                momentCamera.LJJII = MomentCamera.LIZJ(str);
                if (this.LIZ.LJFF()) {
                    C1771850w6G.LJI("Moment_Camera_", "switchFlashMode on");
                    this.LIZ.LJ().LJIJJLI(2);
                }
                InterfaceC1769620w2f interfaceC1769620w2fLIZLLL = this.LIZ.LIZLLL();
                String str4 = this.LIZ.LJJII;
                if (str4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoMP4FilePath");
                } else {
                    str3 = str4;
                }
                interfaceC1769620w2fLIZLLL.LJIIZILJ(str3, new ALambdaS919S0100000_35(this.LIZ, 218));
            }
        };
    }

    public static int LJII(int i) {
        return MathKt__MathJVMKt.roundToInt((i * 1.0d) / 16) * 16;
    }

    public static TokenCert LIZIZ(String str) {
        if (str != null && str.length() != 0) {
            return TokenCert.Companion.with(str);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.camera.IMomentCamera
    public final void shotScreen(MotionShootConfig shootConfig) {
        Intrinsics.checkNotNullParameter(shootConfig, "shootConfig");
        BuildersKt__Builders_commonKt.launch$default(this.LJJIIJ, null, null, new AnonymousClass1(shootConfig, null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.services.camera.IMomentCamera
    public final void switchFlashLightMode(int i) {
        int i2;
        this.LJIILLIIL.setFlashMode(i);
        if (i != 1 && i == 3) {
            i2 = 2;
        } else {
            i2 = 0;
        }
        LJ().LJIJJLI(i2);
    }

    @Override // com.ss.android.ugc.aweme.services.camera.IMomentCamera
    public final void takePhoto(MotionShootConfig shootConfig) {
        Intrinsics.checkNotNullParameter(shootConfig, "shootConfig");
        BuildersKt__Builders_commonKt.launch$default(this.LJJIIJ, null, null, new C2434121(new MomentCamera$takePhoto$_takePhoto$1(this, shootConfig, null), shootConfig, null), 3, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.closefriends.recorder.MomentCamera$shotScreen$1", f = "MomentCamera.kt", i = {}, l = {820}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.closefriends.recorder.MomentCamera$shotScreen$1, reason: invalid class name */
    /* loaded from: classes17.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ MotionShootConfig $shootConfig;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MotionShootConfig motionShootConfig, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$shootConfig = motionShootConfig;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MomentCamera.this.new AnonymousClass1(this.$shootConfig, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                MomentCamera momentCamera = MomentCamera.this;
                MotionShootConfig motionShootConfig = this.$shootConfig;
                this.label = 1;
                obj = momentCamera.LIZ(motionShootConfig, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            Function2<Bitmap, String, Unit> shootCallback = this.$shootConfig.getShootCallback();
            if (shootCallback != 0) {
                shootCallback.invoke(obj, "");
            }
            return Unit.INSTANCE;
        }
    }

    public static String LIZJ(String str) {
        String strLIZ = C1795780wir.LIZ().LIZ().LIZ(str);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd-HHmmssSSS", Locale.US);
        Date time = Calendar.getInstance(TimeZone.getTimeZone("GMT+8")).getTime();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(simpleDateFormat.format(time));
        sb.append("_video.mp4");
        File file = new File(strLIZ, StringBuilderCache.release(sb));
        if (file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        } else {
            FileUtils.LJII(strLIZ, false);
        }
        String absolutePath = file.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    @Override // com.ss.android.ugc.aweme.services.camera.IMomentCamera
    public final void closeCamera(boolean z) {
        String certCloseCamera;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("closeCamera, async: ");
        sb.append(z);
        C1771850w6G.LJI("Moment_Camera_", StringBuilderCache.release(sb));
        LiteCamVECameraController liteCamVECameraControllerLJ = LJ();
        MomentCameraInitConfig momentCameraInitConfig = this.LJIIIIZZ;
        if (momentCameraInitConfig != null) {
            certCloseCamera = momentCameraInitConfig.getCertCloseCamera();
        } else {
            certCloseCamera = null;
        }
        liteCamVECameraControllerLJ.LJIILLIIL(LIZIZ(certCloseCamera), z);
        LIZLLL().LJ(AFLambdaS365S0000000_12.get$arr$(918), true);
        this.LJIL.onNext(new MomentCameraEvent(103));
        C1392630mEc c1392630mEc = this.LJ;
        if (c1392630mEc != null) {
            c1392630mEc.a = CollectionsKt__CollectionsKt.emptyList();
            c1392630mEc.b = 0L;
            c1392630mEc.r = 1;
            c1392630mEc.postInvalidate();
        }
        C1795780wir.LIZ().LIZIZ().LIZ("Moment_Camera_");
        C1795780wir.LIZ().LIZIZ().LIZIZ("Moment_Camera_");
    }

    @DebugMetadata(c = "com.ss.android.ugc.closefriends.recorder.MomentCamera$takePhoto$1", f = "MomentCamera.kt", i = {}, l = {802, 803, 812}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.closefriends.recorder.MomentCamera$takePhoto$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2434121 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function1<Continuation<? super Bitmap>, Object> $_takePhoto;
        public final /* synthetic */ MotionShootConfig $shootConfig;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2434121(Function1<? super Continuation<? super Bitmap>, ? extends Object> function1, MotionShootConfig motionShootConfig, Continuation<? super C2434121> continuation) {
            super(2, continuation);
            this.$_takePhoto = function1;
            this.$shootConfig = motionShootConfig;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MomentCamera.this.new C2434121(this.$_takePhoto, this.$shootConfig, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:10:0x001e  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x006c A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r6.label
                java.lang.String r2 = "Moment_Camera_"
                r1 = 3
                r4 = 2
                r5 = 1
                if (r0 == 0) goto L26
                if (r0 == r5) goto L5f
                if (r0 == r4) goto L6d
                if (r0 != r1) goto L8b
                kotlin.ResultKt.throwOnFailure(r7)
            L16:
                com.ss.android.ugc.aweme.services.camera.MotionShootConfig r0 = r6.$shootConfig
                kotlin.jvm.functions.Function2 r1 = r0.getShootCallback()
                if (r1 == 0) goto L23
                java.lang.String r0 = ""
                r1.invoke(r7, r0)
            L23:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L26:
                kotlin.ResultKt.throwOnFailure(r7)
                com.ss.android.ugc.closefriends.recorder.MomentCamera r0 = com.ss.android.ugc.closefriends.recorder.MomentCamera.this
                com.ss.android.ugc.aweme.services.camera.MomentCameraSetting r0 = r0.LJIILLIIL
                boolean r0 = r0.isBack()
                if (r0 == 0) goto L80
                com.ss.android.ugc.closefriends.recorder.MomentCamera r0 = com.ss.android.ugc.closefriends.recorder.MomentCamera.this
                boolean r0 = r0.LJFF()
                if (r0 == 0) goto L80
                java.lang.String r0 = "switchFlashMode on"
                X.C1771850w6G.LJI(r2, r0)
                com.ss.android.ugc.closefriends.recorder.MomentCamera r0 = com.ss.android.ugc.closefriends.recorder.MomentCamera.this
                com.bytedance.creativex.litecam.camera.LiteCamVECameraController r0 = r0.LJ()
                r0.LJIJJLI(r4)
                com.ss.android.ugc.closefriends.recorder.MomentCamera r0 = com.ss.android.ugc.closefriends.recorder.MomentCamera.this
                com.ss.android.ugc.aweme.services.camera.MomentCameraInitConfig r0 = r0.LJIIIIZZ
                if (r0 == 0) goto L5c
                long r0 = r0.getShootFlashOnDelay()
            L53:
                r6.label = r5
                java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r6)
                if (r0 != r3) goto L62
                return r3
            L5c:
                r0 = 500(0x1f4, double:2.47E-321)
                goto L53
            L5f:
                kotlin.ResultKt.throwOnFailure(r7)
            L62:
                kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super android.graphics.Bitmap>, java.lang.Object> r0 = r6.$_takePhoto
                r6.label = r4
                java.lang.Object r7 = r0.invoke(r6)
                if (r7 != r3) goto L70
                return r3
            L6d:
                kotlin.ResultKt.throwOnFailure(r7)
            L70:
                com.ss.android.ugc.closefriends.recorder.MomentCamera r1 = com.ss.android.ugc.closefriends.recorder.MomentCamera.this
                java.lang.String r0 = "switchFlashMode off"
                X.C1771850w6G.LJI(r2, r0)
                com.bytedance.creativex.litecam.camera.LiteCamVECameraController r1 = r1.LJ()
                r0 = 0
                r1.LJIJJLI(r0)
                goto L16
            L80:
                kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super android.graphics.Bitmap>, java.lang.Object> r0 = r6.$_takePhoto
                r6.label = r1
                java.lang.Object r7 = r0.invoke(r6)
                if (r7 != r3) goto L16
                return r3
            L8b:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.closefriends.recorder.MomentCamera.C2434121.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [X.0mEc] */
    @Override // com.ss.android.ugc.aweme.services.camera.IMomentCamera
    public final void addRecordProgressView(ViewGroup container) {
        String string;
        Intrinsics.checkNotNullParameter(container, "container");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addRecordProgressView ");
        sb.append(container);
        sb.append(", ");
        sb.append(container);
        sb.append(".hash ");
        sb.append(container.getContext());
        C1771850w6G.LJI("Moment_Camera_", StringBuilderCache.release(sb));
        Activity activity = null;
        if (this.LIZLLL == null) {
            Context context = container.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C2384591IGg c2384591IGg = new C2384591IGg(context);
            this.LIZLLL = c2384591IGg;
            Context context2 = this.LJIIJ;
            if (context2 != null) {
                string = context2.getString(R.string.__res_0x7f11239e);
            } else {
                string = null;
            }
            c2384591IGg.setContentDescription(string);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) UIUtils.dip2Px(76.0f), (int) UIUtils.dip2Px(76.0f));
        if (((Boolean) IMChangePicCameraBtnFixSetting.LIZ.getValue()).booleanValue()) {
            layoutParams.gravity = 1;
        } else {
            layoutParams.gravity = 17;
        }
        container.addView(this.LIZLLL, layoutParams);
        C2384591IGg c2384591IGg2 = this.LIZLLL;
        if (c2384591IGg2 != null) {
            c2384591IGg2.setOnRecordingListener(new ALambdaS866S0100000_35(this, 384));
            c2384591IGg2.setOnRadiusChangeListener(new ALambdaS508S0200000_35(c2384591IGg2, this, 41));
            c2384591IGg2.setOnStartIdleListener(AFLambdaS333S0000000_35.get$arr$(256));
            c2384591IGg2.setOnIdleListener(new ALambdaS866S0100000_35(this, 385));
            c2384591IGg2.LJJIII();
            c2384591IGg2.setRecordListener(this.LJJIJIIJI);
            c2384591IGg2.setQuickShootProgressAnimationExpr(true);
            c2384591IGg2.V2 = false;
            if (c2384591IGg2.f5030O) {
                Paint paint = c2384591IGg2.H2;
                if (paint != null) {
                    paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c2384591IGg2.getContext(), R.color.__res_0x7f0601c5));
                }
            } else {
                Paint paint2 = c2384591IGg2.H2;
                if (paint2 != null) {
                    paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c2384591IGg2.getContext(), R.color.__res_0x7f0601c5));
                }
            }
            c2384591IGg2.setEnabled(true);
            c2384591IGg2.setDisablePhotoActionCancel(true);
            Object context3 = c2384591IGg2.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            while (true) {
                if (!(context3 instanceof ContextWrapper)) {
                    break;
                }
                if (context3 instanceof Activity) {
                    activity = (Activity) context3;
                    break;
                } else {
                    context3 = ((ContextWrapper) context3).getBaseContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getBaseContext(...)");
                }
            }
            c2384591IGg2.setActivity(activity);
            c2384591IGg2.setPressRecordGestureListener(new InterfaceC2384641IGl() { // from class: X.0w32
                @Override // X.InterfaceC2384641IGl
                public final void LIZ() {
                }

                @Override // X.InterfaceC2384641IGl
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC2384641IGl
                public final void LIZJ() {
                }

                @Override // X.InterfaceC2384641IGl
                public final void LIZLLL() {
                }

                @Override // X.InterfaceC2384641IGl
                public final void LJ() {
                }

                @Override // X.InterfaceC2384641IGl
                public final void onUp(float f, float f2) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onUp x:");
                    sb2.append(f);
                    sb2.append(", :");
                    sb2.append(f2);
                    C1771850w6G.LJI("Moment_Camera_", StringBuilderCache.release(sb2));
                }

                @Override // X.InterfaceC2384641IGl
                public final void onDown(float f, float f2) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onDown x:");
                    sb2.append(f);
                    sb2.append(", :");
                    sb2.append(f2);
                    C1771850w6G.LJI("Moment_Camera_", StringBuilderCache.release(sb2));
                    RecordCallback recordCallback = this.LIZ.LJFF;
                    if (recordCallback != null) {
                        recordCallback.onTouchDown();
                    }
                }
            });
        }
        if (this.LJ == null) {
            Context context4 = container.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            this.LJ = new MomentCircleProgressSegmentView(context4) { // from class: X.0mEc
                public final C04DK A;
                public final Paint B;
                public boolean C;
                public List<C1392640mEd> D;
                public float E;
                public boolean F;
                public final float[] G;
                public final PathMeasure H;
                public final Path I;

                /* renamed from: J, reason: collision with root package name */
                public final Path f3305J;
                public final Matrix K;
                public long y;
                public int z;

                @Override // com.ss.android.ugc.closefriends.camera.ui.progress.MomentCircleProgressSegmentView, X.C1392670mEg
                public final void LIZIZ(Canvas canvas) {
                }

                @Override // com.ss.android.ugc.closefriends.camera.ui.progress.MomentCircleProgressSegmentView
                public final void LIZLLL(Canvas canvas, float f) {
                }

                public final long getAnimationDuration() {
                    return this.y;
                }

                public final int getFullShowTime() {
                    return this.z;
                }

                public final void setAnimationDuration(long j) {
                    this.y = j;
                }

                public final void setFullShowTime(int i) {
                    this.z = i;
                }

                @Override // com.ss.android.ugc.closefriends.camera.ui.progress.MomentCircleProgressSegmentView, X.C1392670mEg, android.view.View
                public final boolean onTouchEvent(MotionEvent motionEvent) {
                    Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                    if (boolValueOf != null) {
                        boolean zBooleanValue = boolValueOf.booleanValue();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                v2.LIZJ(zBooleanValue, motionEvent, this);
                                return zBooleanValue;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.clo.cam1.ui.progress.MomentBesselCircleProgressSegmentView", "com_ss_android_ugc_closefriends_camera_ui_progress_MomentBesselCircleProgressSegmentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context4, null, 0);
                    Intrinsics.checkNotNullParameter(context4, "context");
                    this.y = 15000L;
                    this.z = 6500;
                    C04DK c04dk = new C04DK(context4);
                    this.A = c04dk;
                    Paint paint3 = new Paint();
                    this.B = paint3;
                    this.D = new ArrayList();
                    this.G = new float[2];
                    this.H = new PathMeasure();
                    this.I = c04dk.b;
                    this.f3305J = new Path();
                    this.K = new Matrix();
                    this.D = new ArrayList();
                    ArrayList arrayList = new ArrayList();
                    C1392640mEd c1392640mEd = new C1392640mEd();
                    c1392640mEd.LIZ = "m";
                    c1392640mEd.LIZ(new float[]{65.0f, 0.0f});
                    arrayList.add(c1392640mEd);
                    LJFF(new float[]{65.12f, 0.0f, 65.23f, 0.0f, 65.3f, 0.0f}, arrayList);
                    C1392640mEd c1392640mEd2 = new C1392640mEd();
                    c1392640mEd2.LIZ = "l";
                    c1392640mEd2.LIZ(new float[]{65.3f, 0.012f});
                    arrayList.add(c1392640mEd2);
                    LJFF(new float[]{67.95f, 0.2f, 70.0f, 2.35f, 70.0f, 5.0f}, arrayList);
                    LJFF(new float[]{70.0f, 7.6f, 67.95f, 9.8f, 65.35f, 9.98f}, arrayList);
                    C1392640mEd c1392640mEd3 = new C1392640mEd();
                    c1392640mEd3.LIZ = "l";
                    c1392640mEd3.LIZ(new float[]{62.5f, 10.0f});
                    arrayList.add(c1392640mEd3);
                    LJFF(new float[]{30.2f, 10.0f, 4.0f, 36.2f, 4.0f, 68.5f}, arrayList);
                    LJFF(new float[]{4.0f, 84.0f, 10.0f, 98.0f, 19.85f, 108.5f}, arrayList);
                    LJFF(new float[]{20.27f, 109.0f, 20.27f, 109.7f, 19.8f, 110.2f}, arrayList);
                    LJFF(new float[]{19.38f, 110.59f, 18.6f, 110.59f, 18.2f, 110.1f}, arrayList);
                    LJFF(new float[]{6.94f, 98.4f, 0.0f, 82.5f, 0.0f, 65.0f}, arrayList);
                    LJFF(new float[]{0.0f, 29.1f, 29.1f, 0.0f, 65.0f}, arrayList);
                    this.F = true;
                    ((ArrayList) this.D).addAll(arrayList);
                    paint3.setStyle(Paint.Style.FILL);
                    paint3.setColor(-65536);
                    paint3.setAntiAlias(true);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c04dk, new FrameLayout.LayoutParams(-1, -1));
                    addView(c04dk);
                }

                @Override // android.view.ViewGroup, android.view.View
                public final void dispatchDraw(Canvas canvas) {
                    List<C1392640mEd> list;
                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                    if (!this.C && (list = this.D) != null && !((ArrayList) list).isEmpty()) {
                        this.C = true;
                        this.A.b.reset();
                        Iterator it = ((ArrayList) this.D).iterator();
                        while (it.hasNext()) {
                            C1392640mEd c1392640mEd = (C1392640mEd) it.next();
                            Path path = this.A.b;
                            String str = c1392640mEd.LIZ;
                            int iHashCode = str.hashCode();
                            if (iHashCode != 99) {
                                if (iHashCode != 108) {
                                    if (iHashCode == 109 && str.equals("m")) {
                                        PointF pointF = (PointF) ((ArrayList) c1392640mEd.LIZIZ).get(0);
                                        path.moveTo(pointF.x * getContext().getResources().getDisplayMetrics().density, pointF.y * getContext().getResources().getDisplayMetrics().density);
                                    }
                                } else if (str.equals("l")) {
                                    PointF pointF2 = (PointF) ((ArrayList) c1392640mEd.LIZIZ).get(0);
                                    path.lineTo(pointF2.x * getContext().getResources().getDisplayMetrics().density, pointF2.y * getContext().getResources().getDisplayMetrics().density);
                                }
                            } else if (str.equals("c")) {
                                ArrayList arrayList = (ArrayList) c1392640mEd.LIZIZ;
                                path.cubicTo(getContext().getResources().getDisplayMetrics().density * ((PointF) arrayList.get(0)).x, getContext().getResources().getDisplayMetrics().density * ((PointF) arrayList.get(0)).y, getContext().getResources().getDisplayMetrics().density * ((PointF) arrayList.get(1)).x, getContext().getResources().getDisplayMetrics().density * ((PointF) arrayList.get(1)).y, getContext().getResources().getDisplayMetrics().density * ((PointF) arrayList.get(2)).x, ((PointF) arrayList.get(2)).y * getContext().getResources().getDisplayMetrics().density);
                            }
                        }
                        C04DK c04dk = this.A;
                        Paint paint3 = this.B;
                        c04dk.getClass();
                        Intrinsics.checkNotNullParameter(paint3, "<set-?>");
                        c04dk.a = paint3;
                        this.A.setRotation(0.0f - 0);
                    }
                    if (this.b < this.z) {
                        if (this.E != 0.0f) {
                            float f = this.E / 2.0f;
                            canvas.drawCircle(getWidth() / 2.0f, f, f, this.B);
                        }
                        canvas.clipRect(getWidth() / 2, 0, getWidth(), getHeight());
                    }
                    this.A.setVisibility(0);
                    super.dispatchDraw(canvas);
                }

                public static void LJFF(float[] fArr, List list) {
                    C1392640mEd c1392640mEd = new C1392640mEd();
                    c1392640mEd.LIZ = "c";
                    Intrinsics.checkNotNull(fArr);
                    c1392640mEd.LIZ(fArr);
                    ((ArrayList) list).add(c1392640mEd);
                }

                @Override // com.ss.android.ugc.closefriends.camera.ui.progress.MomentCircleProgressSegmentView
                public final void LJ(float f, int i) {
                    float f2;
                    float f3 = f / i;
                    setScaleX(f3);
                    setScaleY(f3);
                    this.A.setRotation(((this.b / (this.y * 1.0f)) * 360.0f) + 0);
                    this.K.setRotate(this.A.getRotation(), this.A.getWidth() / 2.0f, this.A.getHeight() / 2.0f);
                    this.f3305J.reset();
                    this.I.transform(this.K, this.f3305J);
                    this.H.setPath(this.f3305J, false);
                    if (this.b < this.z) {
                        PathMeasure pathMeasure = this.H;
                        float f4 = 2;
                        float length = pathMeasure.getLength() / f4;
                        float[] fArr = this.G;
                        float f5 = 0.0f;
                        if (this.F) {
                            f2 = length;
                            length = 0.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        this.E = 0.0f;
                        while (true) {
                            float f6 = (f2 + length) / f4;
                            pathMeasure.getPosTan(f6, fArr, null);
                            if (((int) fArr[0]) == ((int) (getWidth() / 2.0f))) {
                                this.E = fArr[1];
                                break;
                            } else if (Math.abs(f2 - length) < 3.0f) {
                                if (Math.abs(((int) fArr[0]) - ((int) (getWidth() / 2.0f))) < 2) {
                                    f5 = fArr[1];
                                }
                                this.E = f5;
                            } else if (fArr[0] > getWidth() / 2.0f) {
                                length = f6;
                            } else {
                                f2 = f6;
                            }
                        }
                    }
                    invalidate();
                }
            };
        }
        C1392630mEc c1392630mEc = this.LJ;
        if (c1392630mEc != null) {
            c1392630mEc.setClickable(false);
            c1392630mEc.setFocusable(false);
            c1392630mEc.setVisibility(0);
            C1795780wir.LIZ().LJIIIIZZ().LJIILLIIL();
            long j = 10000;
            c1392630mEc.setMaxDuration(j);
            c1392630mEc.setAnimationDuration(j);
            c1392630mEc.setFullShowTime((int) ((j / 15000.0f) * 6500));
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) UIUtils.dip2Px(130.0f), (int) UIUtils.dip2Px(130.0f));
            if (((Boolean) IMChangePicCameraBtnFixSetting.LIZ.getValue()).booleanValue()) {
                layoutParams2.gravity = 1;
                layoutParams2.setMargins(0, -((int) UIUtils.dip2Px(27.0f)), 0, 0);
            } else {
                layoutParams2.gravity = 17;
            }
            container.addView(c1392630mEc, layoutParams2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x010f, code lost:
    
        if (r3 < 1.0f) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0111, code lost:
    
        r4 = r1.LIZJ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0113, code lost:
    
        if (r4 > 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0115, code lost:
    
        r4 = r1.LIZLLL.size() - 1;
     */
    @Override // com.ss.android.ugc.aweme.services.camera.IMomentCamera
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void startZoom(float r10) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.closefriends.recorder.MomentCamera.startZoom(float):void");
    }

    @Override // com.ss.android.ugc.aweme.services.camera.IMomentCamera
    public final void setLatestZoom(MomentCameraFacing cameraFacing, float f) {
        Intrinsics.checkNotNullParameter(cameraFacing, "cameraFacing");
        C1769890w36 c1769890w36 = this.LJIIZILJ;
        c1769890w36.getClass();
        C1769830w30 c1769830w30 = (C1769830w30) ((LinkedHashMap) c1769890w36.LIZ).get(cameraFacing);
        if (c1769830w30 != null) {
            c1769830w30.LJ = f;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.0llf] */
    public final Object LIZ(MotionShootConfig motionShootConfig, Continuation<? super Bitmap> continuation) {
        Pair pair;
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        if (motionShootConfig.getWidth() > 0 && motionShootConfig.getHeight() > 0) {
            pair = TuplesKt.to(Boxing.boxInt(motionShootConfig.getWidth()), Boxing.boxInt(motionShootConfig.getHeight()));
        } else {
            pair = TuplesKt.to(Boxing.boxInt(OpenOptimizeTakePhotoMaxW.OPTION_W), Boxing.boxInt(OpenOptimizeTakePhotoMaxH.OPTION_H));
        }
        C1764720vul c1764720vul = this.LIZ;
        if (c1764720vul == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liteCam");
            c1764720vul = null;
        }
        ((InterfaceC1374650llc) c1764720vul.LJII.getValue()).LIZ(((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue(), new VERecorder.IBitmapShotScreenCallback() { // from class: X.0llf
            @Override // com.ss.android.vesdk.VERecorder.IBitmapShotScreenCallback
            public final void LIZ(int i, Bitmap bitmap) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("shotScreen finish, ");
                sb.append(i);
                C1771850w6G.LJI("Moment_Camera_", StringBuilderCache.release(sb));
                Continuation<Bitmap> continuation2 = safeContinuation;
                Result.m1866constructorimpl(bitmap);
                continuation2.resumeWith(bitmap);
            }
        }, motionShootConfig.getNeedEffect(), motionShootConfig.getNeedEffect());
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // com.ss.android.ugc.aweme.services.camera.IMomentCamera
    public final void changeSurfaceSize(int i, int i2) {
        Surface surfaceLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeSurfaceSize width=");
        sb.append(i);
        sb.append(" height=");
        sb.append(i2);
        C1771850w6G.LJI("Moment_Camera_", StringBuilderCache.release(sb));
        InterfaceC1769900w37 interfaceC1769900w37 = this.LJIIJJI;
        VERecorder vERecorder = null;
        if (interfaceC1769900w37 != null && (surfaceLIZ = interfaceC1769900w37.LIZ()) != null) {
            VERecorder vERecorder2 = this.LIZIZ;
            if (vERecorder2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("veRecorder");
            } else {
                vERecorder = vERecorder2;
            }
            vERecorder.LIZ(surfaceLIZ, i, i2);
            return;
        }
        this.LJI = i;
        this.LJII = i2;
        C1771850w6G.LJI("Moment_Camera_", "changeSurfaceSize previewSurface is null");
    }

    @Override // com.ss.android.ugc.aweme.services.camera.IMomentCamera
    public final void switchCamera(final MomentCameraFacing momentCameraFacing, final Function1<? super Boolean, Unit> function1) {
        String certSwitchCamera;
        LiteCamVECameraController liteCamVECameraControllerLJ = LJ();
        if (momentCameraFacing == null) {
            momentCameraFacing = this.LJIILLIIL.getCameraFacing().m955switch();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchCamera ");
        sb.append(momentCameraFacing.name());
        C1771850w6G.LJI("Moment_Camera_", StringBuilderCache.release(sb));
        liteCamVECameraControllerLJ.LJIL(new ALambdaS508S0200000_35(momentCameraFacing, this, 42));
        int i = C1769870w34.LIZ[momentCameraFacing.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                i2 = 0;
            }
        }
        InterfaceC704500RdV interfaceC704500RdV = new InterfaceC704500RdV() { // from class: X.0w31
            @Override // X.InterfaceC704500RdV
            public final void LIZIZ(int i3) {
                this.LIZ.LJIILLIIL.setCameraFacing(momentCameraFacing);
                this.LIZ.LJI();
                Function1<Boolean, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Boolean.TRUE);
                }
            }

            @Override // X.InterfaceC704500RdV
            public final void LIZ(int i3, int i4, String str) {
                Function1<Boolean, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Boolean.FALSE);
                }
            }
        };
        MomentCameraInitConfig momentCameraInitConfig = this.LJIIIIZZ;
        if (momentCameraInitConfig != null) {
            certSwitchCamera = momentCameraInitConfig.getCertSwitchCamera();
        } else {
            certSwitchCamera = null;
        }
        liteCamVECameraControllerLJ.LJIIJ(C1766940vyL.LIZ(i2), interfaceC704500RdV, LIZIZ(certSwitchCamera));
    }

    @Override // com.ss.android.ugc.aweme.services.camera.IMomentCamera
    public final void openCamera(boolean z, final Function1<? super Boolean, Unit> function1) {
        String certOpenCamera;
        int iLJIILIIL;
        C1771850w6G.LJI("Moment_Camera_", "openCamera");
        LiteCamVECameraController liteCamVECameraControllerLJ = LJ();
        int i = 2;
        if (z && ((iLJIILIIL = LJ().LJIILIIL()) == 3 || iLJIILIIL == 2)) {
            return;
        }
        MomentCameraFacing cameraFacing = this.LJIILLIIL.getCameraFacing();
        Intrinsics.checkNotNullParameter(cameraFacing, "<this>");
        int i2 = C1769870w34.LIZ[cameraFacing.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                i = 0;
                liteCamVECameraControllerLJ.LJIL(new ALambdaS919S0100000_35(this, 217));
            }
        } else {
            i = 1;
        }
        liteCamVECameraControllerLJ.y = true;
        liteCamVECameraControllerLJ.LJIJI(false);
        C1795780wir.LIZ().LIZIZ().LJI("Moment_Camera_");
        InterfaceC704500RdV interfaceC704500RdV = new InterfaceC704500RdV() { // from class: X.0w2q
            @Override // X.InterfaceC704500RdV
            public final void LIZIZ(int i3) {
                boolean z2;
                Surface surfaceLIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("openCamera success ");
                sb.append(i3);
                C1771850w6G.LJI("Moment_Camera_", StringBuilderCache.release(sb));
                this.LIZ.LJI();
                MomentCamera momentCamera = this.LIZ;
                momentCamera.getClass();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("previewCamera ");
                InterfaceC1769900w37 interfaceC1769900w37 = momentCamera.LJIIJJI;
                VERecorder vERecorder = null;
                if (interfaceC1769900w37 != null && interfaceC1769900w37.LIZ() != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                sb2.append(z2);
                C1771850w6G.LJI("Moment_Camera_", StringBuilderCache.release(sb2));
                InterfaceC1769900w37 interfaceC1769900w372 = momentCamera.LJIIJJI;
                if (interfaceC1769900w372 != null && (surfaceLIZ = interfaceC1769900w372.LIZ()) != null) {
                    if (momentCamera.LJI != 0 && momentCamera.LJII != 0) {
                        VERecorder vERecorder2 = momentCamera.LIZIZ;
                        if (vERecorder2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("veRecorder");
                            vERecorder2 = null;
                        }
                        vERecorder2.LIZIZ.startPreview(null);
                        VERecorder vERecorder3 = momentCamera.LIZIZ;
                        if (vERecorder3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("veRecorder");
                        } else {
                            vERecorder = vERecorder3;
                        }
                        vERecorder.LIZ(surfaceLIZ, momentCamera.LJI, momentCamera.LJII);
                    } else {
                        InterfaceC1769620w2f interfaceC1769620w2fLIZLLL = momentCamera.LIZLLL();
                        String DEVICE = Build.DEVICE;
                        Intrinsics.checkNotNullExpressionValue(DEVICE, "DEVICE");
                        interfaceC1769620w2fLIZLLL.LJIIJJI(surfaceLIZ, DEVICE, AFLambdaS365S0000000_12.get$arr$(919));
                    }
                }
                Function1<Boolean, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Boolean.TRUE);
                }
                this.LIZ.LJIL.onNext(new MomentCameraEvent(102));
                C1795780wir.LIZ().LIZIZ().LJFF("Moment_Camera_");
            }

            @Override // X.InterfaceC704500RdV
            public final void LIZ(int i3, int i4, String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("openCamera failed ");
                sb.append(i3);
                C1771850w6G.LJI("Moment_Camera_", StringBuilderCache.release(sb));
                Function1<Boolean, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Boolean.FALSE);
                }
                InterfaceC1769720w2p interfaceC1769720w2pLIZIZ = C1795780wir.LIZ().LIZIZ();
                if (str == null) {
                    str = "";
                }
                interfaceC1769720w2pLIZIZ.LIZJ("Moment_Camera_", str);
            }
        };
        MomentCameraInitConfig momentCameraInitConfig = this.LJIIIIZZ;
        C1764720vul c1764720vul = null;
        if (momentCameraInitConfig != null) {
            certOpenCamera = momentCameraInitConfig.getCertOpenCamera();
        } else {
            certOpenCamera = null;
        }
        liteCamVECameraControllerLJ.LJIIZILJ(C1766940vyL.LIZ(i), interfaceC704500RdV, LIZIZ(certOpenCamera));
        C1769910w38 c1769910w38 = new C1769910w38();
        Context context = this.LJIIJ;
        if (context != null) {
            c1769910w38.LIZ = context;
            InterfaceC1769620w2f interfaceC1769620w2fLIZLLL = LIZLLL();
            C1764720vul c1764720vul2 = this.LIZ;
            if (c1764720vul2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("liteCam");
            } else {
                c1764720vul = c1764720vul2;
            }
            C1770010w3I c1770010w3I = new C1770010w3I(interfaceC1769620w2fLIZLLL, c1764720vul, c1769910w38);
            this.LJIIIZ = c1770010w3I;
            int[] iArr = this.LJIILJJIL;
            int i3 = iArr[0];
            int i4 = iArr[1];
            c1770010w3I.LJIIIZ = i3;
            c1770010w3I.LJIIJ = i4;
        }
    }

    @Override // com.ss.android.ugc.aweme.services.camera.IMomentCamera
    public final void init(final MomentCameraInitConfig config, RecordCallback recordCallback) {
        InterfaceC1769900w37 c1769990w3G;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(recordCallback, "recordCallback");
        this.LJIIIIZZ = config;
        this.LJIIJ = config.getActivityContext();
        C1795780wir.LIZ().LJFF().LIZ();
        if (!config.getDisableRefactorRecorder()) {
            VESDK.enableRefactorRecorder(true);
            VESDK.enableAudioCapture(true);
        }
        MomentCameraSetting cameraSetting = config.getCameraSetting();
        this.LJIILLIIL = cameraSetting;
        if (cameraSetting.getRenderWidth() > 0 && this.LJIILLIIL.getRenderHeight() > 0) {
            this.LJIILJJIL = new int[]{this.LJIILLIIL.getRenderWidth(), this.LJIILLIIL.getRenderHeight()};
        }
        if (this.LJIILLIIL.getPreviewWidth() > 0 && this.LJIILLIIL.getPreviewHeight() > 0) {
            this.LJIILL = new int[]{this.LJIILLIIL.getPreviewWidth(), this.LJIILLIIL.getPreviewHeight()};
        }
        AbstractC1765110vvO abstractC1765110vvO = new AbstractC1765110vvO(config) { // from class: com.ss.android.ugc.closefriends.recorder.MomentCamera$init$recorderContext$1
            public final C1767500vzF LIZ;
            public final C1767510vzG LIZIZ = new InterfaceC1764740vun() { // from class: X.0vzG
                @Override // X.InterfaceC1764740vun
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC1764740vun
                public final void LIZLLL() {
                }

                @Override // X.InterfaceC1764740vun
                public final boolean LJ() {
                    return true;
                }

                @Override // X.InterfaceC1764740vun
                public final void LJFF() {
                }

                @Override // X.InterfaceC1764740vun
                public final float LIZ() {
                    return 2.6f;
                }

                @Override // X.InterfaceC1764740vun
                public final LiteCamEncodeProfile LIZJ() {
                    return LiteCamEncodeProfile.LITECAM_ENCODE_PROFILE_HIGH;
                }

                @Override // X.InterfaceC1764740vun
                public final LiteCamEncodeStandard LJI() {
                    return LiteCamEncodeStandard.LITECAM_ENCODE_STANDARD_H264;
                }

                @Override // X.InterfaceC1764740vun
                public final LiteCamEncodeBitrateMode LJII() {
                    return LiteCamEncodeBitrateMode.LITECAM_ENCODE_BITRATE_VBR;
                }
            };

            @Override // X.InterfaceC1764730vum
            public final InterfaceC1764740vun LJIIJJI() {
                return this.LIZIZ;
            }

            @Override // X.InterfaceC1764730vum
            public final InterfaceC1765880vwd getCameraContext() {
                return this.LIZ;
            }

            @Override // X.InterfaceC1764730vum
            public final boolean LJFF() {
                return this.LIZJ.LJJIII;
            }

            @Override // X.InterfaceC1764730vum
            public final Function0<Boolean> LJIIL() {
                return new ALambdaS866S0100000_35(this.LIZJ, 388);
            }

            @Override // X.InterfaceC1764730vum
            public final Pair<Integer, Integer> getOutputSize() {
                return new Pair<>(Integer.valueOf(this.LIZJ.LJIILJJIL[0]), Integer.valueOf(this.LIZJ.LJIILJJIL[1]));
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [X.0vzF] */
            /* JADX WARN: Type inference failed for: r0v1, types: [X.0vzG] */
            {
                this.LIZ = new InterfaceC1765880vwd() { // from class: X.0vzF
                    @Override // X.InterfaceC1765880vwd
                    public final void LIZ() {
                    }

                    @Override // X.InterfaceC1765880vwd
                    public final void LIZLLL() {
                    }

                    @Override // X.InterfaceC1765880vwd
                    public final void LJI() {
                    }

                    @Override // X.InterfaceC1765880vwd
                    public final void LJIIIIZZ() {
                    }

                    @Override // X.InterfaceC1765880vwd
                    public final int LJFF() {
                        return 10;
                    }

                    @Override // X.InterfaceC1765880vwd
                    public final int LJII() {
                        return 50;
                    }

                    @Override // X.InterfaceC1765880vwd
                    public final VECameraSettings.PREVIEW_SIZE_STRATEGY LJIIIZ() {
                        return VECameraSettings.PREVIEW_SIZE_STRATEGY.DEFAULT;
                    }

                    @Override // X.InterfaceC1765880vwd
                    public final VEMulticamMode LJIIJ() {
                        return VEMulticamMode.NONE;
                    }

                    @Override // X.InterfaceC1765880vwd
                    public final byte LIZIZ() {
                        return LITECAM_CAMERA_OPTION_FLAG.LITECAM_OPTION_FLAG_PICTURE_SIZE.getOption();
                    }

                    @Override // X.InterfaceC1765880vwd
                    public final int[] LIZJ() {
                        return momentCamera.LJIILL;
                    }

                    @Override // X.InterfaceC1765880vwd
                    public final int[] getCameraRenderSize() {
                        return momentCamera.LJIILJJIL;
                    }

                    @Override // X.InterfaceC1765880vwd
                    public final VECameraSettings.CAMERA_MODE_TYPE getCameraModeType() {
                        MomentCameraInitConfig momentCameraInitConfig = momentCamera.LJIIIIZZ;
                        if (momentCameraInitConfig != null && momentCameraInitConfig.getUseVideoCameraMode()) {
                            return VECameraSettings.CAMERA_MODE_TYPE.VIDEO_MODE;
                        }
                        return VECameraSettings.CAMERA_MODE_TYPE.IMAGE_MODE;
                    }

                    @Override // X.InterfaceC1765880vwd
                    public final VECameraSettings.CAMERA_FACING_ID getDefaultCameraFacing() {
                        MomentCameraSetting cameraSetting2;
                        MomentCameraFacing cameraFacing;
                        VECameraSettings.CAMERA_FACING_ID camera_facing_id;
                        MomentCameraInitConfig momentCameraInitConfig = momentCamera.LJIIIIZZ;
                        if (momentCameraInitConfig != null && (cameraSetting2 = momentCameraInitConfig.getCameraSetting()) != null && (cameraFacing = cameraSetting2.getCameraFacing()) != null) {
                            int i = C1769870w34.LIZ[cameraFacing.ordinal()];
                            if (i != 1) {
                                if (i != 2) {
                                    camera_facing_id = VECameraSettings.CAMERA_FACING_ID.FACING_BACK;
                                } else {
                                    camera_facing_id = VECameraSettings.CAMERA_FACING_ID.FACING_WIDE_ANGLE;
                                }
                            } else {
                                camera_facing_id = VECameraSettings.CAMERA_FACING_ID.FACING_FRONT;
                            }
                            if (camera_facing_id != null) {
                                return camera_facing_id;
                            }
                        }
                        return VECameraSettings.CAMERA_FACING_ID.FACING_BACK;
                    }

                    @Override // X.InterfaceC1765880vwd
                    public final VEDisplaySettings LJ() {
                        VEDisplaySettings.VEDisplayFitMode vEDisplayFitMode;
                        VEDisplaySettings.Builder builder = new VEDisplaySettings.Builder();
                        if (config.getDisplayFill()) {
                            vEDisplayFitMode = VEDisplaySettings.VEDisplayFitMode.SCALE_MODE_CENTER_CROP;
                        } else {
                            vEDisplayFitMode = VEDisplaySettings.VEDisplayFitMode.SCALE_MODE_CENTER_INSIDE;
                        }
                        builder.setFitMode(vEDisplayFitMode);
                        MomentCamera momentCamera = momentCamera;
                        int renderWidth = config.getCameraSetting().getRenderWidth();
                        momentCamera.getClass();
                        int iLJII = MomentCamera.LJII(renderWidth);
                        MomentCamera momentCamera2 = momentCamera;
                        int renderHeight = config.getCameraSetting().getRenderHeight();
                        momentCamera2.getClass();
                        builder.setRenderSize(new VESize(iLJII, MomentCamera.LJII(renderHeight)));
                        VEDisplaySettings vEDisplaySettingsBuild = builder.build();
                        Intrinsics.checkNotNullExpressionValue(vEDisplaySettingsBuild, "build(...)");
                        return vEDisplaySettingsBuild;
                    }
                };
            }
        };
        this.LIZIZ = new VERecorder(new C1764750vuo(new C1765100vvN()), this.LJIIJ);
        this.LIZJ = new VECameraCapture();
        this.LIZ = new C1764720vul(config.getLifecycleOwner(), abstractC1765110vvO, new ALambdaS919S0100000_35(this, 215));
        C1771850w6G.LJI("Moment_Camera_", "startLiteCam");
        C1764720vul c1764720vul = this.LIZ;
        C1764720vul c1764720vul2 = null;
        if (c1764720vul == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liteCam");
            c1764720vul = null;
        }
        c1764720vul.LIZJ();
        c1764720vul.LIZIZ().LJ(this.LJJIIZ);
        LiteCamVECameraController liteCamVECameraControllerLJ = LJ();
        C1769820w2z listener = this.LJIILIIL;
        liteCamVECameraControllerLJ.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1764330vu8 c1764330vu8 = liteCamVECameraControllerLJ.G;
        c1764330vu8.getClass();
        c1764330vu8.LIZLLL.add(listener);
        LJ().LJIL(new ALambdaS919S0100000_35(this, 219));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("output width ");
        sb.append(abstractC1765110vvO.getOutputSize().getFirst().intValue());
        sb.append("， height : ");
        sb.append(abstractC1765110vvO.getOutputSize().getSecond().intValue());
        C1771850w6G.LJI("Moment_Camera_", StringBuilderCache.release(sb));
        C1764720vul c1764720vul3 = this.LIZ;
        if (c1764720vul3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liteCam");
            c1764720vul3 = null;
        }
        InterfaceC1768580w0z interfaceC1768580w0z = (InterfaceC1768580w0z) c1764720vul3.LJIIIZ.getValue();
        interfaceC1768580w0z.LJFF(this.LJIIL);
        interfaceC1768580w0z.LIZ(this.LJJIIJZLJL);
        interfaceC1768580w0z.LJ(this.LJJIIZI);
        Context activityContext = config.getActivityContext();
        if (config.getUseTextureView()) {
            c1769990w3G = new C1770000w3H(activityContext, LIZLLL());
        } else {
            c1769990w3G = new C1769990w3G(activityContext, LIZLLL());
        }
        this.LJIIJJI = c1769990w3G;
        Context activityContext2 = config.getActivityContext();
        InterfaceC1769900w37 interfaceC1769900w37 = this.LJIIJJI;
        Intrinsics.checkNotNull(interfaceC1769900w37);
        View viewLIZIZ = interfaceC1769900w37.LIZIZ();
        C1773870w9W c1773870w9W = new C1773870w9W(activityContext2, LJ());
        this.LJJIFFI = c1773870w9W;
        c1773870w9W.addView(viewLIZIZ);
        C1764720vul c1764720vul4 = this.LIZ;
        if (c1764720vul4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liteCam");
        } else {
            c1764720vul2 = c1764720vul4;
        }
        this.LJIJ = new C1374660lld(c1764720vul2);
        LIZLLL().LJIILJJIL(new C1764750vuo(new C1765100vvN()));
        this.LJFF = recordCallback;
    }

    @Override // com.ss.android.ugc.aweme.services.camera.IMomentCamera
    public final void setCameraSize(int i, int i2, boolean z) {
        VEDisplaySettings.VEDisplayFitMode vEDisplayFitMode;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setCameraSize width=");
        sb.append(i);
        sb.append(" height=");
        sb.append(i2);
        sb.append(" fill=");
        sb.append(z);
        C1771850w6G.LJI("Moment_Camera_", StringBuilderCache.release(sb));
        this.LJIILJJIL = new int[]{i, i2};
        C1770010w3I c1770010w3I = this.LJIIIZ;
        if (c1770010w3I != null) {
            c1770010w3I.LJIIIZ = i;
            c1770010w3I.LJIIJ = i2;
        }
        VEDisplaySettings.Builder builder = new VEDisplaySettings.Builder();
        builder.setRenderSize(new VESize(LJII(i), LJII(i2)));
        if (z) {
            vEDisplayFitMode = VEDisplaySettings.VEDisplayFitMode.SCALE_MODE_CENTER_CROP;
        } else {
            vEDisplayFitMode = VEDisplaySettings.VEDisplayFitMode.SCALE_MODE_CENTER_INSIDE;
        }
        builder.setFitMode(vEDisplayFitMode);
        VEDisplaySettings vEDisplaySettingsBuild = builder.build();
        InterfaceC1769620w2f interfaceC1769620w2fLIZLLL = LIZLLL();
        Intrinsics.checkNotNull(vEDisplaySettingsBuild);
        interfaceC1769620w2fLIZLLL.LJIIL(vEDisplaySettingsBuild);
        LIZLLL().LIZ(i, i2);
    }
}
