package com.bytedance.creativex.camerakit.camera.session.recorder.impl;

import X.C1763100vs9;
import X.C1764430vuI;
import X.C1764500vuP;
import X.C515460K3h;
import X.C705580RfF;
import X.InterfaceC1761530vpc;
import X.InterfaceC1764460vuL;
import X.InterfaceC1767010vyS;
import android.view.Surface;
import android.view.SurfaceHolder;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.creativex.camerakit.camera.recorder.VERecordPreInitManager;
import com.bytedance.creativex.camerakit.camera.session.recorder.IRecorder;
import com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry;
import com.ss.android.ugc.asve.recorder.audio.IAudioController;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import com.ss.android.ugc.asve.recorder.camera.VECameraController;
import com.ss.android.ugc.asve.recorder.duet.IDuetController;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.asve.scanner.IScanController;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.vesdk.VEAudioEncodeSettings;
import com.ss.android.vesdk.VEPreviewSettings;
import com.ss.android.vesdk.VERecorder;
import com.ss.android.vesdk.VESDK;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import com.ss.android.vesdk.VEVolumeParam;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class RecorderImpl implements IRecorder, ByteXGenericLifecycleObserver {
    public final RecorderConfig a;
    public volatile boolean b;
    public boolean c;
    public boolean d;
    public final Function0<Boolean> e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public volatile boolean f7467m;
    public final String n;
    public final String o;
    public final boolean p;
    public final long q;
    public long r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f7468t;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            release();
        }
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorder
    public final long LIZIZ() {
        return this.r;
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorder
    public final VERecorder LIZJ() {
        return LJFF();
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorder
    public ICameraController getCameraController() {
        return LJ();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Mode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Mode[] $VALUES;
        public static final Mode CUSTOM;
        public static final Mode DUET;
        public static final Mode REACTION;

        public static EnumEntries<Mode> getEntries() {
            return $ENTRIES;
        }

        public static Mode[] values() {
            return (Mode[]) $VALUES.clone();
        }

        static {
            Mode mode = new Mode("CUSTOM", 0);
            CUSTOM = mode;
            Mode mode2 = new Mode("REACTION", 1);
            REACTION = mode2;
            Mode mode3 = new Mode("DUET", 2);
            DUET = mode3;
            Mode[] modeArr = {mode, mode2, mode3};
            $VALUES = modeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(modeArr);
        }

        public static Mode valueOf(String str) {
            return (Mode) Enum.valueOf(Mode.class, str);
        }

        public Mode(String str, int i) {
        }
    }

    public final VECameraController LJ() {
        return (VECameraController) this.g.getValue();
    }

    public final VERecorder LJFF() {
        return (VERecorder) this.f.getValue();
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorder
    public final IAudioController getAudioController() {
        return (IAudioController) this.h.getValue();
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorder
    public final IDuetController getDuetController() {
        return (IDuetController) this.l.getValue();
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorder
    public final IEffectController getEffectController() {
        return (IEffectController) this.j.getValue();
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorder
    public final IMediaController getMediaController() {
        return (IMediaController) this.i.getValue();
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorder
    public final IRecorderCallbackRegistry getRecorderCallbackRegistry() {
        return (IRecorderCallbackRegistry) this.f7468t.getValue();
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorder
    public final IScanController getScanController() {
        return (IScanController) this.k.getValue();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        InterfaceC1764460vuL recorderContext = this.a.LIZIZ;
        Intrinsics.checkNotNullParameter(recorderContext, "recorderContext");
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        InterfaceC1764460vuL recorderContext = this.a.LIZIZ;
        Intrinsics.checkNotNullParameter(recorderContext, "recorderContext");
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorder
    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void release() {
        C705580RfF.LIZ.logD("RecorderImpl camera ON_DESTROY ");
        InterfaceC1767010vyS interfaceC1767010vyS = LJ().p;
        if (interfaceC1767010vyS != null) {
            interfaceC1767010vyS.LJII();
        }
        LJFF().onDestroy();
        LJ().A.destroy();
        VERecordPreInitManager.LIZ.LIZLLL(true);
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorder
    public final void LIZLLL() {
        String str;
        boolean z;
        getEffectController().LJJJZ();
        if (this.f7467m || this.s.getValue() != Mode.DUET) {
            return;
        }
        C705580RfF.LIZ.LIZ("initDuet() called");
        if (this.a.LIZIZ.LJJI().LIZJ()) {
            str = null;
        } else {
            str = this.o;
        }
        if (!this.a.LIZIZ.LJIIL().invoke().booleanValue()) {
            getMediaController().LJJLIIIJLJLI(0L, 0L, str, false);
        }
        IDuetController duetController = getDuetController();
        String str2 = this.n;
        if (this.a.LIZIZ.LJJI().LJII() * 1.3333333333333333d > this.a.LIZIZ.LJJI().LJFF()) {
            z = true;
        } else {
            z = false;
        }
        this.a.LIZIZ.LJJI().LIZIZ();
        duetController.LIZ(str2, str, z, this.p, this.q);
        getDuetController().LIZIZ();
        this.f7467m = true;
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorder
    public void init() {
        SurfaceHolder surfaceHolder;
        if (this.b) {
            return;
        }
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS866S0100000_35(this, 157));
        if (this.a.LIZIZ.isAutoPreview() && (surfaceHolder = this.a.LIZIZ.getSurfaceHolder()) != null) {
            SurfaceHolder.Callback callback = new SurfaceHolder.Callback() { // from class: com.bytedance.creativex.camerakit.camera.session.recorder.impl.RecorderImpl$initPreview$1
                public AsyncContext _async_context;

                @Override // android.view.SurfaceHolder.Callback
                public final void surfaceChanged(SurfaceHolder holder, int i, int i2, int i3) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                }

                @Override // android.view.SurfaceHolder.Callback
                public final void surfaceDestroyed(SurfaceHolder holder) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    this.a.getMediaController().LJJJJL();
                }

                @Override // android.view.SurfaceHolder.Callback
                public final void surfaceCreated(SurfaceHolder holder) {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        Intrinsics.checkNotNullParameter(holder, "holder");
                        this.a.LIZLLL();
                        IMediaController mediaController = this.a.getMediaController();
                        Surface surface = holder.getSurface();
                        Intrinsics.checkNotNullExpressionValue(surface, "getSurface(...)");
                        mediaController.LJIIJJI(surface, "", AFLambdaS365S0000000_12.get$arr$(76));
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }
            };
            CallbackContextCarrier.captureAndSet(callback);
            surfaceHolder.addCallback(callback);
            Surface surface = surfaceHolder.getSurface();
            if (surface != null && surface.isValid()) {
                LIZLLL();
                getMediaController().LJIIJJI(surface, "", AFLambdaS365S0000000_12.get$arr$(77));
            }
        }
        VESDK.enableRefactorRecorder(true);
        VESDK.enableAudioCapture(true);
        this.r = System.currentTimeMillis();
        getRecorderCallbackRegistry().LIZIZ();
        VEVolumeParam vEVolumeParam = new VEVolumeParam();
        vEVolumeParam.b = this.a.LIZIZ.LJIIJJI().LJI();
        vEVolumeParam.c = this.a.LIZIZ.LJIIJJI().LJIIIIZZ();
        getMediaController().LJIIJ(vEVolumeParam);
        if (!C1764430vuI.LIZ(this.a.LIZIZ)) {
            C515460K3h c515460K3h = this.a.LJFF;
            if (c515460K3h != null) {
                getRecorderCallbackRegistry().LJIIIIZZ(c515460K3h);
            }
            C705580RfF.LIZ.LIZ("VERecordPreInitManager verecord inner init, preInitRecorder=false");
            LJFF().LIZIZ.enableEffectAmazing(this.a.LIZIZ.LJ());
            LJFF().LIZIZ.enableNewAudioCapture(false);
            InterfaceC1761530vpc interfaceC1761530vpc = this.a.LJ;
            String[] strArr = {"ve_recorder_init"};
            if (interfaceC1761530vpc != null) {
                interfaceC1761530vpc.LIZ((String[]) Arrays.copyOf(strArr, 1));
            }
            InterfaceC1761530vpc interfaceC1761530vpc2 = this.a.LJ;
            String[] strArr2 = {"ve_video_encode_settings"};
            if (interfaceC1761530vpc2 != null) {
                interfaceC1761530vpc2.LIZ((String[]) Arrays.copyOf(strArr2, 1));
            }
            VEVideoEncodeSettings vEVideoEncodeSettingsLIZIZ = C1763100vs9.LIZIZ(this.a.LIZIZ, LJFF());
            if (interfaceC1761530vpc2 != null) {
                interfaceC1761530vpc2.LIZIZ((String[]) Arrays.copyOf(strArr2, 1));
            }
            InterfaceC1761530vpc interfaceC1761530vpc3 = this.a.LJ;
            String[] strArr3 = {"ve_audio_encode_settings"};
            if (interfaceC1761530vpc3 != null) {
                interfaceC1761530vpc3.LIZ((String[]) Arrays.copyOf(strArr3, 1));
            }
            VEAudioEncodeSettings vEAudioEncodeSettingsBuild = new VEAudioEncodeSettings.Builder().Build();
            Intrinsics.checkNotNullExpressionValue(vEAudioEncodeSettingsBuild, "Build(...)");
            if (interfaceC1761530vpc3 != null) {
                interfaceC1761530vpc3.LIZIZ((String[]) Arrays.copyOf(strArr3, 1));
            }
            InterfaceC1761530vpc interfaceC1761530vpc4 = this.a.LJ;
            String[] strArr4 = {"ve_preview_settings"};
            if (interfaceC1761530vpc4 != null) {
                interfaceC1761530vpc4.LIZ((String[]) Arrays.copyOf(strArr4, 1));
            }
            VEPreviewSettings vEPreviewSettingsLIZ = C1763100vs9.LIZ(this.a.LIZIZ);
            if (interfaceC1761530vpc4 != null) {
                interfaceC1761530vpc4.LIZIZ((String[]) Arrays.copyOf(strArr4, 1));
            }
            if (this.a.LIZIZ.LJJIIJ()) {
                LJFF().init(null, vEVideoEncodeSettingsLIZIZ, vEAudioEncodeSettingsBuild, vEPreviewSettingsLIZ);
            } else {
                LJFF().LJII(null, vEVideoEncodeSettingsLIZIZ, vEAudioEncodeSettingsBuild, vEPreviewSettingsLIZ, LJ().LLJLLIL());
            }
            if (interfaceC1761530vpc != null) {
                interfaceC1761530vpc.LIZIZ((String[]) Arrays.copyOf(strArr, 1));
            }
        }
        InterfaceC1761530vpc interfaceC1761530vpc5 = this.a.LJ;
        if (interfaceC1761530vpc5 != null) {
            interfaceC1761530vpc5.LIZ("ve_recorder_init_to_camera_init");
        }
        if (this.a.LIZIZ.LJJ()) {
            int[] cameraRenderSize = this.a.LIZIZ.getCameraContext().getCameraRenderSize();
            if (cameraRenderSize.length == 2) {
                VESize vESize = new VESize(cameraRenderSize[0], cameraRenderSize[1]);
                LJFF().LIZIZ.setDisplaySettings(this.a.LIZIZ.getCameraContext().LJIILL(vESize));
            }
        }
        VERecorder vERecorderLJFF = LJFF();
        this.a.LIZIZ.LJJIIJZLJL();
        Intrinsics.checkNotNullParameter(vERecorderLJFF, "<this>");
        this.b = true;
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorder
    public final void requestInterceptVECallback(boolean z) {
        this.c = z;
    }

    public RecorderImpl(RecorderConfig recorderConfig) {
        Intrinsics.checkNotNullParameter(recorderConfig, "recorderConfig");
        this.a = recorderConfig;
        this.e = new ALambdaS866S0100000_35(this, 158);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 153));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 152));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 154));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 159));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 156));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 164));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 155));
        this.n = recorderConfig.LIZIZ.LJJI().LJ();
        this.o = recorderConfig.LIZIZ.LJJI().LIZLLL();
        this.p = recorderConfig.LIZIZ.LJJI().LIZ();
        this.q = recorderConfig.LIZIZ.LJJI().LJI();
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, BalanceExecutionNormalLow.ID));
        this.f7468t = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 163));
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorder
    public final void LIZ(C1764500vuP resManager, String workSpacePath) {
        Intrinsics.checkNotNullParameter(resManager, "resManager");
        Intrinsics.checkNotNullParameter(workSpacePath, "workSpacePath");
        VERecorder vERecorderLJFF = LJFF();
        if (vERecorderLJFF.LIZIZ.changeResManager(resManager) == 0) {
            vERecorderLJFF.LIZ = resManager;
        }
        getEffectController().LJJIIZ();
    }
}
