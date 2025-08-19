package com.bytedance.creativex.camerakit.camera.recorder.bizapi;

import X.C1496380ovx;
import X.C1762250vqm;
import X.C1764430vuI;
import X.C1764500vuP;
import X.C705580RfF;
import X.InterfaceC1761530vpc;
import X.InterfaceC1767010vyS;
import com.bytedance.creativex.camerakit.camera.recorder.VERecordPreInitManager;
import com.bytedance.creativex.camerakit.camera.session.recorder.IRecorder;
import com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry;
import com.bytedance.creativex.camerakit.camera.session.recorder.impl.RecorderConfig;
import com.bytedance.creativex.camerakit.camera.session.recorder.impl.RecorderImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.asve.recorder.audio.IAudioController;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import com.ss.android.ugc.asve.recorder.duet.IDuetController;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.asve.scanner.IScanController;
import com.ss.android.vesdk.IVERecorderBusiness;
import com.ss.android.vesdk.VERecorder;
import com.ss.android.vesdk.VESDK;
import com.ss.android.vesdk.VEVolumeParam;
import com.ss.android.vesdk.entities.VERecorderContext;
import com.ss.android.vesdk.internal.apiimpl.VERecorderFactory;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class BizApiRecorderImpl implements IRecorder {
    public final RecorderConfig a;
    public volatile boolean b;
    public long c;
    public final String d;
    public final String e;
    public final boolean f;
    public final long g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7466m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public volatile boolean r;

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorder
    public final void requestInterceptVECallback(boolean z) {
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorder
    public final long LIZIZ() {
        return this.c;
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorder
    public final ICameraController getCameraController() {
        return LJFF();
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorder
    public final VERecorder LIZJ() {
        "not support using new engine".toString();
        throw new IllegalStateException("not support using new engine");
    }

    public final BizApiCameraController LJFF() {
        return (BizApiCameraController) this.k.getValue();
    }

    public final IVERecorderBusiness LJI() {
        return (IVERecorderBusiness) this.i.getValue();
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorder
    public final IAudioController getAudioController() {
        return (IAudioController) this.l.getValue();
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorder
    public final IDuetController getDuetController() {
        return (IDuetController) this.p.getValue();
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorder
    public final IEffectController getEffectController() {
        return (IEffectController) this.n.getValue();
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorder
    public final IMediaController getMediaController() {
        return (IMediaController) this.f7466m.getValue();
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorder
    public final IRecorderCallbackRegistry getRecorderCallbackRegistry() {
        return (IRecorderCallbackRegistry) this.q.getValue();
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorder
    public final IScanController getScanController() {
        return (IScanController) this.o.getValue();
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorder
    public final void release() {
        C705580RfF.LIZ.logD("BizApiRecorderImpl camera ON_DESTROY ");
        LJI().uninit();
        LJI().release();
        InterfaceC1767010vyS interfaceC1767010vyS = LJFF().f7464m;
        if (interfaceC1767010vyS != null) {
            interfaceC1767010vyS.LJII();
        }
        LJFF().w.destroy();
        VERecordPreInitManager.LIZ.LIZLLL(true);
        getAudioController().LJIIL(C1496380ovx.LIZ("bpea-audio_tools_record_stop"));
    }

    public final IVERecorderBusiness LJ() {
        InterfaceC1761530vpc interfaceC1761530vpc = this.a.LJ;
        String[] strArr = {"ve_recorder_create"};
        if (interfaceC1761530vpc != null) {
            interfaceC1761530vpc.LIZ((String[]) Arrays.copyOf(strArr, 1));
        }
        IVERecorderBusiness iVERecorderBusinessCreateVERecorderInstance = VERecorderFactory.createVERecorderInstance();
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VERecordPreInitManager <Inner> VERecorder:Create!!!--Biz=");
        sb.append(iVERecorderBusinessCreateVERecorderInstance);
        c705580RfF.LIZ(StringBuilderCache.release(sb));
        if (interfaceC1761530vpc != null) {
            interfaceC1761530vpc.LIZIZ((String[]) Arrays.copyOf(strArr, 1));
        }
        Intrinsics.checkNotNullExpressionValue(iVERecorderBusinessCreateVERecorderInstance, "withStep(...)");
        return iVERecorderBusinessCreateVERecorderInstance;
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorder
    public final void LIZLLL() {
        String str;
        boolean z;
        getEffectController().LJJJZ();
        if (this.r || this.h.getValue() != RecorderImpl.Mode.DUET) {
            return;
        }
        C705580RfF.LIZ.LIZ("initDuet() called");
        if (this.a.LIZIZ.LJJI().LIZJ()) {
            str = null;
        } else {
            str = this.e;
        }
        if (!this.a.LIZIZ.LJIIL().invoke().booleanValue()) {
            getMediaController().LJJLIIIJLJLI(0L, 0L, str, false);
        }
        IDuetController duetController = getDuetController();
        String str2 = this.d;
        if (this.a.LIZIZ.LJJI().LJII() * 1.3333333333333333d > this.a.LIZIZ.LJJI().LJFF()) {
            z = true;
        } else {
            z = false;
        }
        this.a.LIZIZ.LJJI().LIZIZ();
        duetController.LIZ(str2, str, z, this.f, this.g);
        getDuetController().LIZIZ();
        this.r = true;
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorder
    public final void init() {
        if (this.b) {
            return;
        }
        VESDK.enableAudioCapture(true);
        this.c = System.currentTimeMillis();
        getRecorderCallbackRegistry().LIZIZ();
        VEVolumeParam vEVolumeParam = new VEVolumeParam();
        vEVolumeParam.b = this.a.LIZIZ.LJIIJJI().LJI();
        vEVolumeParam.c = this.a.LIZIZ.LJIIJJI().LJIIIIZZ();
        getMediaController().LJIIJ(vEVolumeParam);
        getEffectController().LJJJIL(new ALambdaS919S0100000_35(this, 106));
        if (!this.a.LIZIZ.LJJIIJ()) {
            getEffectController().LJJJJZI(LJFF().LLJLLIL());
        }
        if (!C1764430vuI.LIZ(this.a.LIZIZ)) {
            C705580RfF.LIZ.LIZ("VERecordPreInitManager  inner try Biz initRecorder");
            InterfaceC1761530vpc interfaceC1761530vpc = this.a.LJ;
            String[] strArr = {"ve_recorder_context"};
            if (interfaceC1761530vpc != null) {
                interfaceC1761530vpc.LIZ((String[]) Arrays.copyOf(strArr, 1));
            }
            RecorderConfig recorderConfig = this.a;
            VERecorderContext vERecorderContextLIZIZ = C1762250vqm.LIZIZ(recorderConfig.LIZJ, recorderConfig.LIZIZ, ((BizApiRecorderSettingsHolder) this.j.getValue()).LJ);
            if (interfaceC1761530vpc != null) {
                interfaceC1761530vpc.LIZIZ((String[]) Arrays.copyOf(strArr, 1));
            }
            LJI().init(vERecorderContextLIZIZ);
        }
        if (!this.a.LIZIZ.LJJII().invoke().booleanValue() && !this.a.LIZIZ.LJJIJIIJI()) {
            getEffectController().LJJIJLIJ();
        }
        InterfaceC1761530vpc interfaceC1761530vpc2 = this.a.LJ;
        if (interfaceC1761530vpc2 != null) {
            interfaceC1761530vpc2.LIZ("ve_recorder_init_to_camera_init");
        }
        this.a.LIZIZ.LJJIIJZLJL();
        this.b = true;
    }

    public BizApiRecorderImpl(RecorderConfig recorderConfig) {
        Intrinsics.checkNotNullParameter(recorderConfig, "recorderConfig");
        this.a = recorderConfig;
        this.d = recorderConfig.LIZIZ.LJJI().LJ();
        this.e = recorderConfig.LIZIZ.LJJI().LIZLLL();
        this.f = recorderConfig.LIZIZ.LJJI().LIZ();
        this.g = recorderConfig.LIZIZ.LJJI().LJI();
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 145));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 140));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 150));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 139));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 141));
        this.f7466m = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 144));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 143));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 149));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 142));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 148));
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorder
    public final void LIZ(C1764500vuP resManager, String workSpacePath) {
        Intrinsics.checkNotNullParameter(resManager, "resManager");
        Intrinsics.checkNotNullParameter(workSpacePath, "workSpacePath");
        LJI().getRecordControl().LJJLIIIJJI(resManager);
        getEffectController().LJJIIZ();
    }
}
