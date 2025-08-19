package com.bytedance.creativex.litecam.camera;

import X.C1761800vq3;
import X.C1764010vtc;
import X.C1764330vu8;
import X.C1764640vud;
import X.C1765050vvI;
import X.C1766870vyE;
import X.C1767000vyR;
import X.C1767280vyt;
import X.C1770650w4K;
import X.C632030Oju;
import X.InterfaceC1764610vua;
import X.InterfaceC1764730vum;
import X.InterfaceC1765840vwZ;
import X.InterfaceC1765880vwd;
import X.InterfaceC1766890vyG;
import X.InterfaceC1766900vyH;
import X.InterfaceC1766930vyK;
import X.InterfaceC1766950vyM;
import X.InterfaceC1766990vyQ;
import X.InterfaceC704500RdV;
import android.content.Context;
import android.os.Bundle;
import android.util.SparseIntArray;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.creativex.litecam.camera.LiteCamVECameraController;
import com.bytedance.creativex.litecam.context.PreviewSize;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttvecamera.TECameraServer;
import com.ss.android.ttvecamera.TEFocusSettings;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.vesdk.VEAudioCaptureSettings;
import com.ss.android.vesdk.VECameraCapture;
import com.ss.android.vesdk.VECameraSettings;
import com.ss.android.vesdk.VEInfo;
import com.ss.android.vesdk.VEMulticamMode;
import com.ss.android.vesdk.VERTAudioWaveformMgr;
import com.ss.android.vesdk.VERecorder;
import com.ss.android.vesdk.VEUtils;
import com.ss.android.vesdk.audio.VEAudioCaptureListener;
import com.ss.android.vesdk.audio.VEAudioSample;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S0111001_35;
import kotlin.jvm.internal.ALambdaS0S0221001_35;
import kotlin.jvm.internal.ALambdaS103S0110000_35;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class LiteCamVECameraController implements InterfaceC1765840vwZ, InterfaceC1764610vua, ByteXGenericLifecycleObserver {
    public final boolean A;
    public final List<Integer> B;
    public float C;
    public final boolean D;
    public boolean E;
    public final List<InterfaceC1766930vyK> F;
    public final C1764330vu8 G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f7469J;
    public float K;
    public Function1<? super Float, Unit> L;
    public final C1765050vvI M;
    public final VERecorder a;
    public final InterfaceC1764730vum b;
    public final C1770650w4K c;
    public final Function0<VECameraCapture> d;
    public final Function0<C1764010vtc> e;
    public final Function0<Boolean> f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final List<Function0<Unit>> j;
    public final CopyOnWriteArrayList<InterfaceC1766990vyQ> k;
    public final CopyOnWriteArrayList<InterfaceC704500RdV> l;

    /* renamed from: m, reason: collision with root package name */
    public Function0<Unit> f7470m;
    public InterfaceC1766890vyG n;
    public boolean o;
    public volatile int p;
    public final Object q;
    public final ReentrantLock r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7471t;
    public boolean u;
    public VECameraSettings v;
    public VEMulticamMode w;
    public float x;
    public boolean y;
    public final Lazy z;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.InterfaceC1765840vwZ
    public final boolean LIZLLL() {
        return this.o;
    }

    @Override // X.InterfaceC1765840vwZ
    public final boolean LIZIZ() {
        return LJIIL().LIZIZ();
    }

    public final VECameraCapture LJIIL() {
        return (VECameraCapture) this.g.getValue();
    }

    public final int LJIILIIL() {
        return LJIIL().LJJIIJ();
    }

    public final InterfaceC1766950vyM LJIILJJIL() {
        return (InterfaceC1766950vyM) this.z.getValue();
    }

    @Override // X.InterfaceC1765840vwZ
    public final C632030Oju getCameraECInfo() {
        return LJIIL().getCameraECInfo();
    }

    public final boolean LJI() {
        if (this.x != -1.0f && !((ArrayList) this.B).isEmpty()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1765840vwZ
    public final Bundle LJIIIIZZ() {
        VECameraCapture vECameraCaptureLJIIL = LJIIL();
        Intrinsics.checkNotNullExpressionValue(CukaieManifest.LIZ().getApplicationContext(), "getApplicationContext(...)");
        Bundle bundleLJJII = vECameraCaptureLJIIL.LJJII();
        Intrinsics.checkNotNullExpressionValue(bundleLJJII, "getCameraAllFeatures(...)");
        return bundleLJJII;
    }

    public final boolean LJIILL() {
        if (C1766870vyE.LIZIZ(this) || this.p != VECameraSettings.CAMERA_TYPE.TYPE2.ordinal()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1764610vua
    public final void LJIIIZ() {
        synchronized (this.q) {
            this.s = false;
            if (this.f7471t) {
                this.a.LIZIZ.stopCameraPreview();
                this.f7471t = false;
            } else if (this.H) {
                this.a.LIZIZ.stopCameraPreview();
            }
            this.H = false;
        }
    }

    public final void LJIIJJI() {
        if (this.f7471t) {
            LJIIL().LJJIJLIJ();
            return;
        }
        if (this.D) {
            this.u = false;
        }
        this.a.LJIIJJI(this.w);
        this.a.LJIILJJIL(LJIIL(), this.s);
        InterfaceC1766890vyG interfaceC1766890vyG = this.n;
        if (interfaceC1766890vyG != null) {
            interfaceC1766890vyG.LIZJ();
        }
        this.f7471t = true;
    }

    @Override // X.InterfaceC1764610vua
    public final void LIZ() {
        synchronized (this.q) {
            C1761800vq3 c1761800vq3 = C1761800vq3.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onRenderPipelineCreated startPreviewBeforePipeline=");
            sb.append(this.D);
            sb.append(" needStartPreview=");
            sb.append(this.u);
            sb.append(" pipelineAttached=");
            sb.append(this.f7471t);
            sb.append(" hasPreparedRecordAudioEnv=");
            sb.append(this.I);
            sb.append(" audioPipelineAttached=");
            sb.append(this.H);
            c1761800vq3.LIZ(StringBuilderCache.release(sb));
            boolean z = true;
            this.s = true;
            if (this.D) {
                z = this.f7471t;
            } else if (this.u) {
                if (!this.f7471t) {
                    this.a.LJIIJJI(this.w);
                    this.a.LJIILJJIL(LJIIL(), true);
                    InterfaceC1766890vyG interfaceC1766890vyG = this.n;
                    if (interfaceC1766890vyG != null) {
                        interfaceC1766890vyG.LIZJ();
                    }
                }
            } else {
                if (this.I && !this.H) {
                    this.a.LJIIJJI(this.w);
                    this.a.LJIILJJIL((C1764010vtc) this.h.getValue(), true);
                    this.H = true;
                    InterfaceC1766890vyG interfaceC1766890vyG2 = this.n;
                    if (interfaceC1766890vyG2 != null) {
                        interfaceC1766890vyG2.LIZJ();
                    }
                }
                z = false;
            }
            this.f7471t = z;
        }
    }

    @Override // X.InterfaceC1765840vwZ
    public final void setExposureCompensation(int i) {
        LJIIL().setExposureCompensation(i);
    }

    public final void LJIJI(boolean z) {
        LJIL(new ALambdaS103S0110000_35(false, this, 1));
    }

    public final void LJ(InterfaceC1766930vyK zoomListener) {
        Intrinsics.checkNotNullParameter(zoomListener, "zoomListener");
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS560S0200000_35(this, zoomListener, 20));
    }

    public final void LJIJ(InterfaceC1766930vyK zoomListener) {
        Intrinsics.checkNotNullParameter(zoomListener, "zoomListener");
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS560S0200000_35(this, zoomListener, 21));
    }

    public final void LJIL(Function1<? super VECameraSettings.Builder, Unit> builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        VECameraSettings.Builder builder2 = new VECameraSettings.Builder(this.v);
        builder.invoke(builder2);
        VECameraSettings vECameraSettingsBuild = builder2.build();
        Intrinsics.checkNotNullExpressionValue(vECameraSettingsBuild, "build(...)");
        boolean z = true;
        if (vECameraSettingsBuild.getCameraFacing().ordinal() != 1) {
            z = false;
        }
        this.E = z;
        this.v = vECameraSettingsBuild;
    }

    public final void LJIJJLI(int i) {
        VECameraSettings.CAMERA_FLASH_MODE camera_flash_mode;
        InterfaceC1766890vyG interfaceC1766890vyG;
        C1761800vq3 c1761800vq3 = C1761800vq3.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Flash:switchFlashMode,mode:");
        sb.append(i);
        c1761800vq3.logD(StringBuilderCache.release(sb));
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            camera_flash_mode = VECameraSettings.CAMERA_FLASH_MODE.CAMERA_FLASH_RED_EYE;
                        } else {
                            throw new IllegalStateException();
                        }
                    } else {
                        camera_flash_mode = VECameraSettings.CAMERA_FLASH_MODE.CAMERA_FLASH_AUTO;
                    }
                } else {
                    camera_flash_mode = VECameraSettings.CAMERA_FLASH_MODE.CAMERA_FLASH_TORCH;
                }
            } else {
                camera_flash_mode = VECameraSettings.CAMERA_FLASH_MODE.CAMERA_FLASH_ON;
            }
        } else {
            camera_flash_mode = VECameraSettings.CAMERA_FLASH_MODE.CAMERA_FLASH_OFF;
        }
        if (camera_flash_mode != VECameraSettings.CAMERA_FLASH_MODE.CAMERA_FLASH_AUTO) {
            LJIIL().LJIIIZ(camera_flash_mode);
        } else {
            LJIIL().LJIIIZ(VECameraSettings.CAMERA_FLASH_MODE.CAMERA_FLASH_OFF);
        }
        if (camera_flash_mode == VECameraSettings.CAMERA_FLASH_MODE.CAMERA_FLASH_TORCH) {
            InterfaceC1766890vyG interfaceC1766890vyG2 = this.n;
            if (interfaceC1766890vyG2 != null) {
                interfaceC1766890vyG2.LJIILJJIL();
                return;
            }
            return;
        }
        if (camera_flash_mode != VECameraSettings.CAMERA_FLASH_MODE.CAMERA_FLASH_OFF || (interfaceC1766890vyG = this.n) == null) {
            return;
        }
        interfaceC1766890vyG.LJIIZILJ();
    }

    public final void LJJ(float f) {
        if (C1766870vyE.LIZIZ(this) && this.E) {
            C1761800vq3 c1761800vq3 = C1761800vq3.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ZOOM veStartShaderZoom zoom:");
            sb.append(f);
            c1761800vq3.LIZ(StringBuilderCache.release(sb));
            this.a.LIZIZ.startShaderZoom(f);
            return;
        }
        C1761800vq3 c1761800vq32 = C1761800vq3.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ZOOM veStartZoom zoom:");
        sb2.append(f);
        c1761800vq32.LIZ(StringBuilderCache.release(sb2));
        LJIIL().startZoom(f);
    }

    public final boolean LJIJJ(float f) {
        float f2;
        if (!LJI()) {
            return false;
        }
        boolean zLIZIZ = C1766870vyE.LIZIZ(this);
        C1761800vq3 c1761800vq3 = C1761800vq3.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ZOOM startZoom newZoom = ");
        sb.append(f);
        sb.append(", currentZoom = ");
        sb.append(this.C);
        sb.append(", shouldUseShaderZoom:");
        sb.append(zLIZIZ);
        sb.append(", isFrontCamera:");
        sb.append(this.E);
        c1761800vq3.LIZ(StringBuilderCache.release(sb));
        InterfaceC1766950vyM interfaceC1766950vyMLJIILJJIL = LJIILJJIL();
        float f3 = this.x;
        this.v.getCameraFacing().ordinal();
        interfaceC1766950vyMLJIILJJIL.LIZIZ(f3);
        InterfaceC1766950vyM interfaceC1766950vyMLJIILJJIL2 = LJIILJJIL();
        this.v.getCameraFacing().ordinal();
        interfaceC1766950vyMLJIILJJIL2.LIZ();
        float fMax = Math.max(Math.min(this.x, f), 0.0f);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ZOOM startZoom zoomUpperLimit:");
        sb2.append(f3);
        sb2.append(", zoomBottomLimit:");
        sb2.append(0.0f);
        sb2.append(", maxZoom:");
        sb2.append(this.x);
        sb2.append(", zoomTemp:");
        sb2.append(fMax);
        c1761800vq3.LIZ(StringBuilderCache.release(sb2));
        if (0.0f > fMax || fMax > f3) {
            return false;
        }
        if (C1766870vyE.LIZIZ(this) && this.E) {
            float f4 = this.x;
            float f5 = 1;
            f2 = ((fMax / f4) * (f4 - f5)) + f5;
        } else {
            f2 = fMax;
        }
        LJJ(f2);
        this.C = fMax;
        return true;
    }

    @Override // X.InterfaceC1765840vwZ
    public final void LIZJ(Cert cert, boolean z) {
        LJIILLIIL(null, z);
    }

    public final void LJIILLIIL(Cert cert, boolean z) {
        synchronized (this.q) {
            this.u = false;
            LJIIL().stopPreview();
            InterfaceC1766890vyG interfaceC1766890vyG = this.n;
            if (interfaceC1766890vyG != null) {
                interfaceC1766890vyG.LIZIZ();
            }
        }
        this.r.lock();
        LJIIL().close(z, cert);
        LJIIL().setCameraStateListener(null);
        this.r.unlock();
        InterfaceC1766890vyG interfaceC1766890vyG2 = this.n;
        if (interfaceC1766890vyG2 != null) {
            interfaceC1766890vyG2.LJIJJ();
        }
        LJIIL().setZoomListener(null);
        LJIIL().LLIIZ(null);
        this.l.clear();
        this.u = false;
        this.o = false;
        this.p = -1;
        C1767000vyR.LIZ = -1;
        Iterator<Function0<Unit>> it = this.j.iterator();
        while (it.hasNext()) {
            it.next().invoke();
        }
    }

    @Override // X.InterfaceC1765840vwZ
    public final boolean scaleCamera(float f, float f2) {
        if (!LJI() || !LJI()) {
            return false;
        }
        if (this.A) {
            InterfaceC1766950vyM interfaceC1766950vyMLJIILJJIL = LJIILJJIL();
            this.v.getCameraFacing().ordinal();
            interfaceC1766950vyMLJIILJJIL.LIZLLL();
        }
        if (LJIILL()) {
            if (!LJI()) {
                return false;
            }
            VECameraCapture vECameraCaptureLJIIL = LJIIL();
            C1767280vyt c1767280vyt = vECameraCaptureLJIIL.k;
            c1767280vyt.getClass();
            TECameraServer.INSTANCE.zoomV2(c1767280vyt, f2, vECameraCaptureLJIIL);
            return true;
        }
        C1761800vq3 c1761800vq3 = C1761800vq3.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ZOOM scaleCamera distanceDelta = ");
        sb.append(f);
        c1761800vq3.logD(StringBuilderCache.release(sb));
        return LJIJJ(Math.max(0.0f, ((this.x / 1000) * f) + this.C));
    }

    public final void LJFF(int i, int i2, String str) {
        Iterator<InterfaceC704500RdV> it = this.l.iterator();
        while (it.hasNext()) {
            it.next().LIZ(i, i2, str);
        }
        InterfaceC1766890vyG interfaceC1766890vyG = this.n;
        if (interfaceC1766890vyG != null) {
            interfaceC1766890vyG.LJIILLIIL(i2, str);
        }
    }

    public final void LJIIJ(VECameraSettings.CAMERA_FACING_ID facingId, final InterfaceC704500RdV interfaceC704500RdV, TokenCert tokenCert) {
        boolean z;
        Intrinsics.checkNotNullParameter(facingId, "facingId");
        if (C1766870vyE.LIZIZ(this) && this.E) {
            LJJ(1.0f);
        }
        if (facingId == VECameraSettings.CAMERA_FACING_ID.FACING_FRONT) {
            z = true;
        } else {
            z = false;
        }
        this.E = z;
        this.l.add(new InterfaceC704500RdV() { // from class: X.0vyI
            @Override // X.InterfaceC704500RdV
            public final void LIZIZ(int i) {
                LiteCamVECameraController liteCamVECameraController = this.LIZ;
                liteCamVECameraController.getClass();
                liteCamVECameraController.l.remove(this);
                this.LIZ.getClass();
                this.LIZ.C = 0.0f;
                InterfaceC704500RdV interfaceC704500RdV2 = interfaceC704500RdV;
                if (interfaceC704500RdV2 != null) {
                    interfaceC704500RdV2.LIZIZ(i);
                }
            }

            @Override // X.InterfaceC704500RdV
            public final void LIZ(int i, int i2, String str) {
                LiteCamVECameraController liteCamVECameraController = this.LIZ;
                liteCamVECameraController.getClass();
                liteCamVECameraController.l.remove(this);
                this.LIZ.getClass();
                this.LIZ.C = 0.0f;
                InterfaceC704500RdV interfaceC704500RdV2 = interfaceC704500RdV;
                if (interfaceC704500RdV2 != null) {
                    interfaceC704500RdV2.LIZ(i, i2, str);
                }
            }
        });
        VECameraSettings.Builder builder = new VECameraSettings.Builder(this.v);
        builder.setCameraFacing(facingId);
        builder.setRetryCnt(this.b.getCameraContext().LJII());
        VECameraSettings vECameraSettingsBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(vECameraSettingsBuild, "build(...)");
        this.v = vECameraSettingsBuild;
        LJIIL().LJJJ(this.v, tokenCert);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [com.bytedance.creativex.litecam.camera.LiteCamVECameraController$generateCameraZoomListener$1] */
    public final void LJIIZILJ(VECameraSettings.CAMERA_FACING_ID camera_facing_id, final InterfaceC704500RdV interfaceC704500RdV, TokenCert tokenCert) {
        boolean z;
        if (camera_facing_id == VECameraSettings.CAMERA_FACING_ID.FACING_FRONT) {
            z = true;
        } else {
            z = false;
        }
        this.E = z;
        this.v.setCameraFacing(camera_facing_id);
        if (LJIILL()) {
            VECameraSettings.Builder builder = new VECameraSettings.Builder(this.v);
            builder.setCameraZoomLimitFactor(1.0f);
            C1761800vq3.LIZ.logD("ZOOM enableMaxZoomOptimized");
            VECameraSettings vECameraSettingsBuild = builder.build();
            Intrinsics.checkNotNullExpressionValue(vECameraSettingsBuild, "build(...)");
            this.v = vECameraSettingsBuild;
        }
        InterfaceC1766900vyH interfaceC1766900vyH = (InterfaceC1766900vyH) this.i.getValue();
        Context applicationContext = CukaieManifest.LIZ().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        Context applicationContext2 = applicationContext.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
        interfaceC1766900vyH.LIZ(applicationContext2, this.v);
        ((InterfaceC1766900vyH) this.i.getValue()).LIZIZ(interfaceC704500RdV);
        this.l.add(new InterfaceC704500RdV(this) { // from class: X.0vyJ
            public final /* synthetic */ LiteCamVECameraController LIZIZ;

            @Override // X.InterfaceC704500RdV
            public final void LIZIZ(int i) {
                InterfaceC704500RdV interfaceC704500RdV2 = interfaceC704500RdV;
                if (interfaceC704500RdV2 != null) {
                    interfaceC704500RdV2.LIZIZ(i);
                }
                LiteCamVECameraController liteCamVECameraController = this.LIZIZ;
                liteCamVECameraController.getClass();
                liteCamVECameraController.l.remove(this);
            }

            {
                this.LIZIZ = this;
            }

            @Override // X.InterfaceC704500RdV
            public final void LIZ(int i, int i2, String str) {
                InterfaceC704500RdV interfaceC704500RdV2 = interfaceC704500RdV;
                if (interfaceC704500RdV2 != null) {
                    interfaceC704500RdV2.LIZ(i, i2, str);
                }
                LiteCamVECameraController liteCamVECameraController = this.LIZIZ;
                liteCamVECameraController.getClass();
                liteCamVECameraController.l.remove(this);
            }
        });
        ((InterfaceC1766900vyH) this.i.getValue()).LIZLLL(new VERecorder.VECameraZoomListener() { // from class: com.bytedance.creativex.litecam.camera.LiteCamVECameraController$generateCameraZoomListener$1
            @Override // com.ss.android.vesdk.VERecorder.VECameraZoomListener
            public final boolean enableSmooth() {
                return this.LIZ.y;
            }

            @Override // com.ss.android.vesdk.VERecorder.VECameraZoomListener
            public final void onChange(int i, float f, boolean z2) {
                if (this.LIZ.f.invoke().booleanValue()) {
                    return;
                }
                this.LIZ.getClass();
                ThreadExtensionKt.LIZLLL(0L, new ALambdaS0S0111001_35(this.LIZ, f, i, z2, 1));
            }

            @Override // com.ss.android.vesdk.VERecorder.VECameraZoomListener
            public final void onZoomSupport(int i, boolean z2, boolean z3, float f, List<Integer> list) {
                if (this.LIZ.f.invoke().booleanValue()) {
                    return;
                }
                ThreadExtensionKt.LIZLLL(0L, new ALambdaS0S0221001_35(this.LIZ, (LiteCamVECameraController) f, (float) list, (List<Integer>) i, (int) z2, z3, true));
            }
        });
        this.r.lock();
        ((InterfaceC1766900vyH) this.i.getValue()).LJ(new LiteCamVECameraController$generateCameraStateListener$1(false, this));
        ((InterfaceC1766900vyH) this.i.getValue()).LIZJ(tokenCert);
        this.r.unlock();
        InterfaceC1766890vyG interfaceC1766890vyG = this.n;
        if (interfaceC1766890vyG != null) {
            interfaceC1766890vyG.LJIIL();
        }
    }

    @Override // X.InterfaceC1765840vwZ
    public final boolean LJII(int i, float f, float[] points, int i2) {
        Intrinsics.checkNotNullParameter(points, "points");
        if (points.length < 2) {
            return false;
        }
        VECameraCapture vECameraCaptureLJIIL = LJIIL();
        int i3 = (int) points[0];
        int i4 = (int) points[1];
        C1767280vyt c1767280vyt = vECameraCaptureLJIIL.k;
        c1767280vyt.getClass();
        TEFocusSettings tEFocusSettings = new TEFocusSettings(i, i2, i3, i4, f);
        tEFocusSettings.LJFF = System.currentTimeMillis();
        if (TECameraServer.INSTANCE.focusAtPoint(c1767280vyt, tEFocusSettings) != 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v41, types: [X.0vvI] */
    public LiteCamVECameraController(VERecorder veRecorder, InterfaceC1764730vum recorderContext, C1770650w4K c1770650w4K, Function0<? extends VECameraCapture> function0, Function0<? extends C1764010vtc> function02, Function0<Boolean> interceptCallback) {
        VECameraSettings.CAMERA_OUTPUT_MODE camera_output_mode;
        Intrinsics.checkNotNullParameter(veRecorder, "veRecorder");
        Intrinsics.checkNotNullParameter(recorderContext, "recorderContext");
        Intrinsics.checkNotNullParameter(interceptCallback, "interceptCallback");
        this.a = veRecorder;
        this.b = recorderContext;
        this.c = c1770650w4K;
        this.d = function0;
        this.e = function02;
        this.f = interceptCallback;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 172));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 173));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 175));
        this.j = new ArrayList();
        this.k = new CopyOnWriteArrayList<>();
        this.l = new CopyOnWriteArrayList<>();
        this.p = -1;
        this.q = new Object();
        this.r = new ReentrantLock();
        InterfaceC1765880vwd cameraContext = recorderContext.getCameraContext();
        Intrinsics.checkNotNullParameter(cameraContext, "<this>");
        VECameraSettings.Builder builder = new VECameraSettings.Builder();
        builder.setIsUseNewCameraTypeStrategy(true);
        builder.setCameraFacing(cameraContext.getDefaultCameraFacing());
        builder.setOptionFlag(cameraContext.LIZIZ());
        cameraContext.LJI();
        int iLIZ = C1764640vud.LIZ().LIZ();
        if (iLIZ != 1) {
            if (iLIZ != 2) {
                if (iLIZ != 3) {
                    camera_output_mode = VECameraSettings.CAMERA_OUTPUT_MODE.SURFACE;
                } else {
                    camera_output_mode = VECameraSettings.CAMERA_OUTPUT_MODE.SURFACE_FRAME;
                }
            } else {
                camera_output_mode = VECameraSettings.CAMERA_OUTPUT_MODE.FRAME;
            }
        } else {
            camera_output_mode = VECameraSettings.CAMERA_OUTPUT_MODE.SURFACE;
        }
        builder.setOutPutMode(camera_output_mode);
        builder.setRetryCnt(cameraContext.LJII());
        builder.setRetryStartPreviewCnt(cameraContext.LJFF());
        int[] iArrLIZJ = cameraContext.LIZJ();
        if (iArrLIZJ.length >= 2) {
            builder.setPreviewSize(iArrLIZJ[0], iArrLIZJ[1]);
        } else {
            PreviewSize previewSizeLJIILJJIL = C1764640vud.LIZ().LJIILJJIL();
            if (previewSizeLJIILJJIL != null) {
                builder.setPreviewSize(previewSizeLJIILJJIL.getWidth(), previewSizeLJIILJJIL.getHeight());
            }
        }
        builder.setCameraModeType(cameraContext.getCameraModeType());
        builder.setPreviewSizeStrategy(cameraContext.LJIIIZ());
        VECameraSettings vECameraSettingsBuild = builder.build();
        cameraContext.LIZ();
        vECameraSettingsBuild.enableManualReleaseCaptureResult(true);
        this.v = vECameraSettingsBuild;
        this.w = recorderContext.getCameraContext().LJIIJ();
        this.x = -1.0f;
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 176));
        recorderContext.LIZJ();
        recorderContext.LJIILJJIL();
        this.A = true;
        this.B = new ArrayList();
        recorderContext.LJIIJ();
        this.D = false;
        this.F = new ArrayList();
        this.G = new C1764330vu8(veRecorder, interceptCallback, new ALambdaS866S0100000_35(this, 174));
        SparseIntArray sparseIntArray = new SparseIntArray(3);
        sparseIntArray.put(0, 2);
        sparseIntArray.put(2, 3);
        recorderContext.LIZIZ();
        this.K = 6.6666665f;
        this.M = new VEAudioCaptureListener() { // from class: X.0vvI
            public VERTAudioWaveformMgr a;

            @Override // com.ss.android.vesdk.audio.VEAudioCaptureListener, X.InterfaceC1763680vt5
            public final void onError(int i, int i2, String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // com.ss.android.vesdk.audio.VEAudioCaptureListener
            public final void onReceive(VEAudioSample sample) {
                Intrinsics.checkNotNullParameter(sample, "sample");
                VERTAudioWaveformMgr vERTAudioWaveformMgr = this.a;
                if (vERTAudioWaveformMgr == null) {
                    return;
                }
                VEAudioSample.SampleBuffer sampleBuffer = sample.getSampleBuffer();
                Intrinsics.checkNotNull(sampleBuffer, "null cannot be cast to non-null type com.ss.android.vesdk.audio.VEAudioSample.ByteBufferSampleBuffer");
                ByteBuffer buffer = ((VEAudioSample.ByteBufferSampleBuffer) sampleBuffer).getBuffer();
                int iRemaining = buffer.remaining() / 2;
                short[] sArr = new short[iRemaining];
                for (int i = 0; i < iRemaining; i++) {
                    sArr[i] = buffer.getShort(i);
                }
                if (vERTAudioWaveformMgr.process(sArr, 0, iRemaining / 2) >= 1) {
                    float[] fArr = new float[1];
                    vERTAudioWaveformMgr.getRemainedPoints(fArr, 0, 1);
                    Function1<? super Float, Unit> function1 = this.b.L;
                    if (function1 != null) {
                        function1.invoke(Float.valueOf(fArr[0]));
                    }
                }
            }

            @Override // com.ss.android.vesdk.audio.VEAudioCaptureListener, X.InterfaceC1763680vt5
            public final void onInfo(int i, int i2, double d, Object obj) {
                if (i == VEInfo.TE_INFO_RECORD_AUDIO_CAPTURE_INIT) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.vesdk.VEAudioCaptureSettings");
                    VEAudioCaptureSettings vEAudioCaptureSettings = (VEAudioCaptureSettings) obj;
                    if (this.a == null) {
                        this.a = VEUtils.createRTAudioWaveformMgr(2, vEAudioCaptureSettings.getChannel(), vEAudioCaptureSettings.getSampleRate(), this.b.K, 14);
                    }
                }
            }
        };
    }
}
