package com.bytedance.ies.ui_for_d.view.customView;

import X.C0XNL;
import X.C1756120vgt;
import X.C1759790vmo;
import X.C1762930vrs;
import X.C1764010vtc;
import X.C1765120vvP;
import X.C2186281Aad;
import X.InterfaceC1763150vsE;
import X.InterfaceC1763240vsN;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ui_for_d.view.customView.NaviRenderView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ttve.model.VETrackParams;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.vesdk.VEAudioEncodeSettings;
import com.ss.android.vesdk.VECameraSettings;
import com.ss.android.vesdk.VEInfo;
import com.ss.android.vesdk.VEListener;
import com.ss.android.vesdk.VEPreviewSettings;
import com.ss.android.vesdk.VERecorder;
import com.ss.android.vesdk.VESDK;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.VETouchPointer;
import com.ss.android.vesdk.VEUtils;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import com.ss.android.vesdk.filterparam.VEEffectFilterParam;
import com.ss.android.vesdk.model.VEPrePlayParams;
import defpackage.v2;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.io.FileSystemException;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class NaviRenderView extends SurfaceView {
    public static final /* synthetic */ int p = 0;
    public int a;
    public Pair<Integer, Integer> b;
    public boolean c;
    public C1764010vtc d;
    public String e;
    public int f;
    public int g;
    public int h;
    public int i;
    public final PointF j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7816m;
    public final Lazy n;
    public final Lazy o;

    public final boolean getEnableTouch() {
        return this.c;
    }

    public final int getFps() {
        return this.a;
    }

    public final Pair<Integer, Integer> getPreviewSize() {
        return this.b;
    }

    public final VERecorder getRecorder() {
        return (VERecorder) this.o.getValue();
    }

    public final String getRecorderWorkspace() {
        return (String) this.n.getValue();
    }

    public final void LJ() {
        this.d.LJIL();
        getRecorder().stopPreviewAsync(null);
        getRecorder().onDestroy();
    }

    public final void LJII() {
        getRecorder().LJIILLIIL(new VEListener.VECallListener() { // from class: X.0vsW
            @Override // com.ss.android.vesdk.VEListener.VECallListener
            public final void onDone(int i) {
            }
        });
        if (this.g >= 0) {
            VERecorder recorder = getRecorder();
            recorder.LIZIZ.removeTrack(1, this.g);
            this.g = -1;
        }
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getRecorder().LIZIZ.setRecorderStateListener(null);
        this.d.getClass();
        VESDK.enableRefactorRecorder(false);
    }

    public final void LJFF() {
        VERecorder recorder = getRecorder();
        recorder.getClass();
        C1765120vvP.LJIIIIZZ("VERecorder", "onResume...");
        recorder.LIZIZ.onResume();
        getRecorder().LJIILIIL(this.d);
        getRecorder().LIZJ(true);
        getRecorder().LJIIIZ(1);
        getRecorder().LIZIZ.clearAllFrags();
        if (this.e.length() > 0 && this.f > 0) {
            LJII();
            LIZ(this.f, this.e);
        }
    }

    public final void LIZLLL() {
        this.d = new C1764010vtc();
        SurfaceHolder holder = getHolder();
        SurfaceHolder.Callback callback = new SurfaceHolder.Callback() { // from class: X.0vsK
            public AsyncContext _async_context;

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceDestroyed(SurfaceHolder p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                this.a.d.LJIL();
                this.a.getRecorder().stopPreviewAsync(null);
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceCreated(SurfaceHolder holder2) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    Intrinsics.checkNotNullParameter(holder2, "holder");
                    this.a.getRecorder().startPreviewAsync(holder2.getSurface(), null);
                    this.a.d.LJIJJLI();
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceChanged(SurfaceHolder holder2, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(holder2, "holder");
                this.a.getRecorder().changeSurface(holder2.getSurface());
            }
        };
        CallbackContextCarrier.captureAndSet(callback);
        holder.addCallback(callback);
        VECameraSettings.Builder builder = new VECameraSettings.Builder();
        builder.setFps(this.a);
        builder.setPreviewSize(this.b.getFirst().intValue(), this.b.getSecond().intValue());
        this.d.LJIILIIL(builder.build());
        VERecorder recorder = getRecorder();
        recorder.LIZIZ.setRecorderStateListener(new InterfaceC1763150vsE() { // from class: X.0vsL
            @Override // X.InterfaceC1763140vsD
            public final void LIZIZ(boolean z) {
            }

            @Override // X.InterfaceC1763140vsD
            public final void LIZJ(int i, String str) {
            }

            @Override // X.InterfaceC1763150vsE
            public final void onInfo(int i, int i2, String str) {
                NaviRenderView naviRenderView = this.LIZ;
                if (i == 1000) {
                    naviRenderView.getRecorder().LJIILIIL(naviRenderView.d);
                    naviRenderView.getRecorder().LIZJ(true);
                    naviRenderView.getRecorder().LJIIIZ(1);
                } else {
                    naviRenderView.getClass();
                    if (i != VEInfo.TE_RECORD_INFO_ENGINE_START) {
                        return;
                    }
                    naviRenderView.getRecorder().LIZJ(true);
                    naviRenderView.getRecorder().LJIIIZ(1);
                }
            }
        });
        VERecorder recorder2 = getRecorder();
        VEVideoEncodeSettings.Builder builder2 = new VEVideoEncodeSettings.Builder(1);
        builder2.setVideoRes(OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H);
        VEVideoEncodeSettings vEVideoEncodeSettingsBuild = builder2.build();
        VEAudioEncodeSettings vEAudioEncodeSettingsBuild = new VEAudioEncodeSettings.Builder().Build();
        VEPreviewSettings.Builder builder3 = new VEPreviewSettings.Builder();
        builder3.setRenderSize(new VESize(this.b.getFirst().intValue(), this.b.getSecond().intValue()));
        builder3.blockRenderExit(true);
        builder3.enableCheckStatusWhenStopPreview(true);
        recorder2.init(null, vEVideoEncodeSettingsBuild, vEAudioEncodeSettingsBuild, builder3.build());
        getRecorder().LIZIZ.enableAudio(false);
    }

    public final void setEnableTouch(boolean z) {
        this.c = z;
    }

    public final void setFps(int i) {
        this.a = i;
    }

    public final void setPreviewSize(Pair<Integer, Integer> pair) {
        Intrinsics.checkNotNullParameter(pair, "<set-?>");
        this.b = pair;
    }

    public final void LJIIJ(final InterfaceC1763240vsN listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.k = true;
        getRecorder().LJIIZILJ(new VEListener.VECallListener() { // from class: X.0vsJ
            @Override // com.ss.android.vesdk.VEListener.VECallListener
            public final void onDone(int i) throws FileSystemException {
                NaviRenderView naviRenderView = this.LIZ;
                naviRenderView.f7816m = false;
                naviRenderView.k = false;
                if (i < 0) {
                    listener.LIZ(i, "");
                    return;
                }
                String[] recordedVideoPaths = naviRenderView.getRecorder().LIZIZ.getRecordedVideoPaths();
                if (recordedVideoPaths != null && recordedVideoPaths.length != 0) {
                    File file = new File((String) ArraysKt___ArraysKt.last(recordedVideoPaths));
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.LIZ.getRecorderWorkspace());
                    sb.append('/');
                    sb.append(System.currentTimeMillis());
                    sb.append(".mp4");
                    File file2 = new File(StringBuilderCache.release(sb));
                    FilesKt.copyTo$default(file, file2, false, 0, 6, null);
                    InterfaceC1763240vsN interfaceC1763240vsN = listener;
                    String absolutePath = file2.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                    interfaceC1763240vsN.LIZ(i, absolutePath);
                    NaviRenderView naviRenderView2 = this.LIZ;
                    if (naviRenderView2.l) {
                        naviRenderView2.LJ();
                        this.LIZ.l = false;
                        return;
                    }
                    return;
                }
                listener.LIZ(-2784728, "");
            }
        });
    }

    public final Bitmap LIZJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        C2186281Aad.LIZ("根据拍照返回key 开始获取图片");
        try {
            VERecorder recorder = getRecorder();
            C1762930vrs c1762930vrs = new C1762930vrs();
            c1762930vrs.LIZIZ = key;
            c1762930vrs.LIZ = 1;
            VEFrame frameByConfig = recorder.LIZIZ.getFrameByConfig(c1762930vrs);
            if (frameByConfig == null) {
                return null;
            }
            return frameByConfig.toBitmap();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.ui_.v.cus13.nav16", "gavbit", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final void LJIIIZ(final InterfaceC1763240vsN listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f7816m = true;
        getRecorder().LJIILLIIL(null);
        VERecorder recorder = getRecorder();
        VEListener.VECallListener vECallListener = new VEListener.VECallListener() { // from class: X.0vsM
            @Override // com.ss.android.vesdk.VEListener.VECallListener
            public final void onDone(int i) {
                if (i != 0) {
                    this.LIZ.f7816m = false;
                }
                listener.LIZ(i, "");
            }
        };
        recorder.getClass();
        recorder.LIZIZ.startRecordAsync(1.0f, new C1756120vgt(1.0f, vECallListener));
    }

    public final void setStickerPath(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setStickerPath: path：");
        sb.append(path);
        C2186281Aad.LIZ(StringBuilderCache.release(sb));
        VERecorder recorder = getRecorder();
        recorder.getClass();
        VEEffectFilterParam vEEffectFilterParam = new VEEffectFilterParam();
        vEEffectFilterParam.effectPath = path;
        vEEffectFilterParam.stickerId = 0;
        vEEffectFilterParam.reqId = 0;
        vEEffectFilterParam.stickerTag = "";
        recorder.LIZIZ.switchEffect(vEEffectFilterParam);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null && this.c) {
            if (this.h == 0 || this.i == 0) {
                this.h = getWidth();
                this.i = getHeight();
            }
            int action = motionEvent.getAction() & 255;
            int pointerCount = motionEvent.getPointerCount();
            VETouchPointer vETouchPointer = new VETouchPointer();
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action != 3) {
                            if (action != 5) {
                                if (action == 6) {
                                    vETouchPointer.setEvent(VETouchPointer.TouchEvent.ENDED);
                                    LIZIZ(vETouchPointer, motionEvent, (motionEvent.getAction() & 65280) >> 8);
                                    LJI(vETouchPointer, motionEvent);
                                }
                            } else {
                                vETouchPointer.setEvent(VETouchPointer.TouchEvent.BEGAN);
                                LIZIZ(vETouchPointer, motionEvent, (motionEvent.getAction() & 65280) >> 8);
                                LJI(vETouchPointer, motionEvent);
                            }
                        } else {
                            vETouchPointer.setEvent(VETouchPointer.TouchEvent.CANCELED);
                            LIZIZ(vETouchPointer, motionEvent, 0);
                            LJI(vETouchPointer, motionEvent);
                        }
                    } else {
                        vETouchPointer.setEvent(VETouchPointer.TouchEvent.MOVED);
                        for (int i = 0; i < pointerCount; i++) {
                            LIZIZ(vETouchPointer, motionEvent, i);
                            LJI(vETouchPointer, motionEvent);
                        }
                    }
                } else {
                    vETouchPointer.setEvent(VETouchPointer.TouchEvent.ENDED);
                    LIZIZ(vETouchPointer, motionEvent, 0);
                    LJI(vETouchPointer, motionEvent);
                }
            } else {
                vETouchPointer.setEvent(VETouchPointer.TouchEvent.BEGAN);
                LIZIZ(vETouchPointer, motionEvent, 0);
                LJI(vETouchPointer, motionEvent);
            }
        }
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.ui_.v.cus13.nav16", "com_bytedance_ies_ui_for_d_view_customView_NaviRenderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJI(VETouchPointer vETouchPointer, MotionEvent motionEvent) {
        this.j.set(vETouchPointer.getX(), vETouchPointer.getY());
        vETouchPointer.setX(this.j.x / this.h);
        vETouchPointer.setY(this.j.y / this.i);
        VERecorder recorder = getRecorder();
        int pointerCount = motionEvent.getPointerCount();
        recorder.getClass();
        if (vETouchPointer.getEvent() != null && pointerCount >= 0) {
            recorder.LIZIZ.processTouchEvent(vETouchPointer, pointerCount);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NaviRenderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        VESDK.enableRefactorRecorder(true);
        this.a = 30;
        this.b = new Pair<>(Integer.valueOf(OpenOptimizeTakePhotoMaxW.OPTION_W), Integer.valueOf(OpenOptimizeTakePhotoMaxH.OPTION_H));
        this.d = new C1764010vtc();
        this.e = "";
        this.g = -1;
        this.j = new PointF();
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 191));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, BuildConfig.VERSION_CODE));
    }

    public final int LIZ(int i, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (this.e.length() > 0 && this.f > 0) {
            LJII();
        }
        this.e = path;
        this.f = i;
        if (i <= 0) {
            VEUtils.VEAudioFileInfo audioFileInfo = VEUtils.getAudioFileInfo(path);
            if (audioFileInfo != null) {
                i = audioFileInfo.duration;
            }
            this.f = i;
        }
        C1759790vmo c1759790vmo = new C1759790vmo();
        c1759790vmo.LIZ(this.e);
        c1759790vmo.LIZLLL();
        c1759790vmo.LJ();
        c1759790vmo.LJFF(this.f);
        c1759790vmo.LIZIZ();
        c1759790vmo.LIZJ(this.f);
        VETrackParams.TrackPriority trackPriority = VETrackParams.TrackPriority.External;
        VETrackParams vETrackParams = c1759790vmo.LIZ;
        vETrackParams.h = trackPriority;
        this.g = getRecorder().LIZIZ.LIZLLL(1, vETrackParams, false);
        return getRecorder().LIZIZ.startPrePlay(new VEPrePlayParams(-1, true));
    }

    public static void LIZIZ(VETouchPointer vETouchPointer, MotionEvent motionEvent, int i) {
        int pointerId = motionEvent.getPointerId(i);
        float x = motionEvent.getX(i);
        float y = motionEvent.getY(i);
        vETouchPointer.setForce(motionEvent.getPressure(i));
        vETouchPointer.setPointerId(pointerId);
        vETouchPointer.setX(x);
        vETouchPointer.setY(y);
        vETouchPointer.setMajorRadius(30.0f);
    }

    public final void LJIIIIZZ(int i, long j, long j2, String arg3) {
        Intrinsics.checkNotNullParameter(arg3, "arg3");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendEffectMsg: msgID：");
        sb.append(i);
        sb.append(" arg1：");
        sb.append(j);
        sb.append(" arg2：");
        sb.append(j2);
        sb.append(" arg3：");
        sb.append(arg3);
        C2186281Aad.LIZ(StringBuilderCache.release(sb));
        getRecorder().LIZIZ.sendEffectMsg(i, j, j2, arg3);
    }
}
