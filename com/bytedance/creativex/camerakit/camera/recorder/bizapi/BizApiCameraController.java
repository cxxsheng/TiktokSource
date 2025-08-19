package com.bytedance.creativex.camerakit.camera.recorder.bizapi;

import X.C0RAY;
import X.C0RB7;
import X.C0RM2;
import X.C1764140vtp;
import X.C1765330vvk;
import X.C1766180vx7;
import X.C1766880vyF;
import X.C1767280vyt;
import X.C632030Oju;
import X.C691780Qy5;
import X.C704090Rcq;
import X.C704530RdY;
import X.C705110ReU;
import X.C705490Rf6;
import X.C705560RfD;
import X.C705580RfF;
import X.InterfaceC1761530vpc;
import X.InterfaceC1762380vqz;
import X.InterfaceC1764450vuK;
import X.InterfaceC1764460vuL;
import X.InterfaceC1766990vyQ;
import X.InterfaceC1767010vyS;
import X.InterfaceC1767040vyV;
import X.InterfaceC1767150vyg;
import X.InterfaceC1767260vyr;
import X.InterfaceC1767270vys;
import X.InterfaceC1767560vzL;
import X.InterfaceC629670Og6;
import X.InterfaceC699930RQu;
import X.InterfaceC703850RcS;
import X.InterfaceC704180Rcz;
import X.InterfaceC704500RdV;
import android.content.Context;
import android.os.Bundle;
import android.util.SparseIntArray;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.creativex.camerakit.camera.recorder.VERecordPreInitManager;
import com.bytedance.creativex.camerakit.camera.recorder.bizapi.BizApiCameraController;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttvecamera.TECameraServer;
import com.ss.android.ttvecamera.TECameraSettings;
import com.ss.android.ttvecamera.TEFocusSettings;
import com.ss.android.ttvecamera.TEFrameSizei;
import com.ss.android.ugc.asve.recorder.camera.CameraRecordMode;
import com.ss.android.ugc.asve.recorder.camera.CameraTypeUtils;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import com.ss.android.ugc.asve.recorder.camera.widecamera.BasicWideCameraOperation;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.vesdk.EventTrace;
import com.ss.android.vesdk.IVERecorderBusiness;
import com.ss.android.vesdk.VECameraCapture;
import com.ss.android.vesdk.VECameraFrameTime;
import com.ss.android.vesdk.VECameraSettings;
import com.ss.android.vesdk.VEConfigCenter;
import com.ss.android.vesdk.VEFocusSettings;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.entities.VESensorEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import kotlin.jvm.internal.ALambdaS103S0110000_35;
import kotlin.jvm.internal.ALambdaS508S0200000_35;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class BizApiCameraController implements ICameraController, InterfaceC1764450vuK {
    public static int R;
    public final Lazy A;
    public boolean B;
    public final boolean C;
    public final List<Integer> D;
    public float E;
    public float F;
    public float G;
    public boolean H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public int f7462J;
    public boolean K;
    public final boolean L;
    public boolean M;
    public final List<InterfaceC1767150vyg> N;

    /* renamed from: O, reason: collision with root package name */
    public Function3<? super Integer, ? super Integer, ? super String, Unit> f7463O;
    public int P;
    public SparseIntArray Q;
    public final Context a;
    public final IVERecorderBusiness b;
    public final InterfaceC1764460vuL c;
    public final BizApiRecorderSettingsHolder d;
    public final BasicWideCameraOperation e;
    public final InterfaceC1761530vpc f;
    public final List<Function0<Unit>> g;
    public final CopyOnWriteArrayList<InterfaceC1766990vyQ> h;
    public final CopyOnWriteArrayList<InterfaceC703850RcS> i;
    public final CopyOnWriteArrayList<InterfaceC704500RdV> j;
    public Function0<Unit> k;
    public InterfaceC1767270vys l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1767010vyS f7464m;
    public final int n;
    public final int o;
    public boolean p;
    public boolean q;
    public int r;
    public final Object s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7465t;
    public boolean u;
    public boolean v;
    public final VECameraCapture w;
    public final MutableLiveData<Boolean> x;
    public final Lazy y;
    public float z;

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final HashMap<String, EventTrace> LIZIZ(String str) {
        return null;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLILLIZIL() {
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final int LLILZ() {
        return 0;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLJJIII(VECameraCapture cameraCapture) {
        Intrinsics.checkNotNullParameter(cameraCapture, "cameraCapture");
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLJJIJIIJIL() {
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLJLIL(C705560RfD cameraCapture) {
        Intrinsics.checkNotNullParameter(cameraCapture, "cameraCapture");
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLLF(int i) {
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final int gi() {
        return 0;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final boolean LIZLLL() {
        return this.p;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final float LJ() {
        return this.z;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final VECameraCapture LLJJI() {
        return this.w;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final List<Integer> LLLIIIIL() {
        return this.D;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final int LLLIL() {
        return R;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final LiveData getOpenGLCreate() {
        return this.x;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final int i0() {
        return this.P;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final VECameraSettings LLIZ() {
        return this.d.LJI;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLJIJIL() {
        this.w.LJJIIZI();
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final VECameraSettings LLLIILIL() {
        return this.d.LJI;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final C632030Oju getCameraECInfo() {
        return this.w.getCameraECInfo();
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final int getCameraState() {
        return this.w.LJJIIJ();
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final int K5() {
        return this.Q.get(this.P);
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final Bundle LJIIIIZZ() {
        Bundle bundleLJJII = this.w.LJJII();
        Intrinsics.checkNotNullExpressionValue(bundleLJJII, "getCameraAllFeatures(...)");
        return bundleLJJII;
    }

    public final InterfaceC1767040vyV LJIIJJI() {
        return (InterfaceC1767040vyV) this.y.getValue();
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final VESize LLIILZL() {
        VESize vESize = this.w.f;
        Intrinsics.checkNotNullExpressionValue(vESize, "getPreviewFrameSize(...)");
        return vESize;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final InterfaceC704180Rcz LLILLL() {
        return (InterfaceC704180Rcz) this.A.getValue();
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final float LLL() {
        if (LLLIIL()) {
            return this.G;
        }
        return this.F;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final int getBackCameraPos() {
        return LLILLL().LJ();
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final VECameraFrameTime getCameraFrameTime() {
        InterfaceC1762380vqz previewControl = this.b.getPreviewControl();
        if (previewControl != null) {
            return previewControl.LJI();
        }
        return null;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final int getCameraPosition() {
        return this.d.LJI.getCameraFacing().ordinal();
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final int getFrontCameraPos() {
        return LLILLL().LJI();
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void resetCameraFrameTime() {
        InterfaceC1762380vqz previewControl = this.b.getPreviewControl();
        if (previewControl != null) {
            previewControl.LJJII();
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void Hi() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("enable_body_beauty", false);
        C1767280vyt c1767280vyt = this.w.k;
        c1767280vyt.getClass();
        TECameraServer.INSTANCE.setFeatureParameters(c1767280vyt, bundle);
    }

    public final void LJIIL() {
        Intrinsics.checkNotNullParameter(this, "cameraController");
        if (C0RB7.LIZ) {
            LLLFFI(AFLambdaS393S0000000_35.get$arr$(24));
        }
    }

    public final void LJIILIIL() {
        if (this.c.LJIJI()) {
            this.w.i = new C1765330vvk(this);
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final List<TEFrameSizei> LLD() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("support_preview_sizes", null);
        this.w.LJJIJIIJI(bundle);
        return bundle.getParcelableArrayList("support_preview_sizes");
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final boolean LLILZLL() {
        if (this.z != -1.0f && !((ArrayList) this.D).isEmpty()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final boolean LLJLLIL() {
        if (!this.B) {
            return false;
        }
        return this.w.isARCoreSupported(this.a, this.d.LJI);
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final String LLLII() {
        VECameraCapture vECameraCapture = this.w;
        int i = this.r;
        vECameraCapture.getClass();
        String strLJJIIJZLJL = VECameraCapture.LJJIIJZLJL(i);
        Intrinsics.checkNotNullExpressionValue(strLJJIIJZLJL, "getCameraTypeString(...)");
        return strLJJIIJZLJL;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final boolean LLLIIL() {
        Intrinsics.checkNotNullParameter(this, "cameraController");
        if (!C705110ReU.LIZJ(this) && CameraTypeUtils.isNotCamera1(this.r)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1764450vuK
    public final void LJIIIZ() {
        synchronized (this.s) {
            this.f7465t = false;
            this.x.postValue(Boolean.FALSE);
            if (this.u) {
                this.u = false;
                C705580RfF c705580RfF = C705580RfF.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("VERecordPreInitManager onRenderPipelineDestroyed, pipelineAttached=");
                sb.append(this.u);
                sb.append(", enablePreviewBeforePipeline=");
                sb.append(this.L);
                c705580RfF.LIZ(StringBuilderCache.release(sb));
            }
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLILIL() {
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ZOOM [");
        sb.append(System.identityHashCode(this));
        sb.append("] scaleEnd");
        c705580RfF.logD(StringBuilderCache.release(sb));
        this.E = 0.0f;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final boolean LLJI() {
        boolean z;
        if (!LLILZLL()) {
            return false;
        }
        if (this.C) {
            InterfaceC704180Rcz interfaceC704180RczLLILLL = LLILLL();
            if (getCameraPosition() == 1) {
                z = true;
            } else {
                z = false;
            }
            if (interfaceC704180RczLLILLL.LJIIIZ(z)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final int LLJJJJLIIL() {
        Integer num;
        this.w.k.getClass();
        HashMap<String, Object> previewMetadata = TECameraServer.INSTANCE.getPreviewMetadata();
        if (previewMetadata != null) {
            Object obj = previewMetadata.get("iso");
            if ((obj instanceof Integer) && (num = (Integer) obj) != null) {
                return num.intValue();
            }
            return -1;
        }
        return -1;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLJJLIIIJLLLLLLLZ() {
        LLLFFI(new ALambdaS919S0100000_35(this, 104));
        LJIIL();
        this.w.setZoomListener(new BizApiCameraController$generateCameraZoomListener$1(this));
        this.w.setCameraStateListener(new BizApiCameraController$generateCameraStateExtListener$1(false, this));
        LJIILIIL();
        this.w.LJJ(this.d.LJI);
    }

    public final void LJIIJ() {
        if (this.u) {
            this.w.LJJIJLIJ();
            return;
        }
        if (this.K || this.L) {
            this.v = false;
        }
        if (!this.L) {
            LJIILJJIL("openCameraSuccess", false, false);
            InterfaceC1767010vyS interfaceC1767010vyS = this.f7464m;
            if (interfaceC1767010vyS != null) {
                interfaceC1767010vyS.LIZJ();
            }
            this.u = true;
            C705580RfF c705580RfF = C705580RfF.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VERecordPreInitManager doStartPreviewLocked, pipelineAttached=");
            sb.append(this.u);
            sb.append(", enablePreviewBeforePipeline=");
            sb.append(this.L);
            c705580RfF.LIZ(StringBuilderCache.release(sb));
            return;
        }
        if (this.b.getPreviewControl() == null) {
            return;
        }
        LJIILJJIL("openCameraSuccess", true, false);
        InterfaceC1767010vyS interfaceC1767010vyS2 = this.f7464m;
        if (interfaceC1767010vyS2 != null) {
            interfaceC1767010vyS2.LIZJ();
        }
        this.u = true;
        C705580RfF c705580RfF2 = C705580RfF.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("VERecordPreInitManager doStartPreviewLocked, pipelineAttached=");
        sb2.append(this.u);
        sb2.append(", enablePreviewBeforePipeline=");
        sb2.append(this.L);
        c705580RfF2.LIZ(StringBuilderCache.release(sb2));
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void startPreview() {
        InterfaceC1767270vys interfaceC1767270vys = this.l;
        if (interfaceC1767270vys != null) {
            interfaceC1767270vys.previewSize(this.n, this.o);
        }
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEBusinessApi startPreview needStartPreview ");
        sb.append(this.v);
        sb.append(", startPreviewBeforePipeline ");
        sb.append(this.K);
        sb.append(", pipelinesReady ");
        sb.append(this.f7465t);
        sb.append(", pipelineAttached ");
        sb.append(this.u);
        c705580RfF.LIZ(StringBuilderCache.release(sb));
        synchronized (this.s) {
            this.v = true;
            if (this.K || this.L || this.f7465t) {
                LJIIJ();
            }
        }
    }

    @Override // X.InterfaceC1764450vuK
    public final void LIZ() {
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEBusinessApi onRenderPipelineCreated needStartPreview ");
        sb.append(this.v);
        sb.append(", startPreviewBeforePipeline ");
        sb.append(this.K);
        sb.append(", enablePreviewBeforePipeline ");
        sb.append(this.L);
        sb.append(", pipelinesReady ");
        sb.append(this.f7465t);
        sb.append(", pipelineAttached ");
        sb.append(this.u);
        sb.append(", hasCameraOpenSuccessEvent() ");
        sb.append(C1766180vx7.LIZIZ());
        sb.append(", pipelineAttached=");
        sb.append(this.u);
        c705580RfF.LIZ(StringBuilderCache.release(sb));
        synchronized (this.s) {
            boolean z = true;
            this.f7465t = true;
            this.x.postValue(Boolean.TRUE);
            if (this.K) {
                z = this.u;
            } else if (this.L) {
                if (!this.u && C1766180vx7.LIZIZ()) {
                    LJIILJJIL("glReady", true, true);
                    InterfaceC1767010vyS interfaceC1767010vyS = this.f7464m;
                    if (interfaceC1767010vyS != null) {
                        interfaceC1767010vyS.LIZJ();
                    }
                } else {
                    z = this.u;
                }
            } else if (this.v) {
                if (!this.u) {
                    LJIILJJIL("glReady", false, true);
                    InterfaceC1767010vyS interfaceC1767010vyS2 = this.f7464m;
                    if (interfaceC1767010vyS2 != null) {
                        interfaceC1767010vyS2.LIZJ();
                    }
                }
            } else {
                z = false;
            }
            this.u = z;
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLILZIL(InterfaceC1767270vys interfaceC1767270vys) {
        this.l = interfaceC1767270vys;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLJLL(int i) {
        this.P = i;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLLIIII(int i) {
        R = i;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLIIZ(C0RM2 c0rm2) {
        this.w.LLIIZ(c0rm2);
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLJJIJIL(TokenCert tokenCert) {
        this.w.LJJJIL(tokenCert);
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLJJJ(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.k = callback;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLJJJJJIL(InterfaceC703850RcS interfaceC703850RcS) {
        if (interfaceC703850RcS != null) {
            this.i.remove(interfaceC703850RcS);
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLJLILLLLZIIL(Function3<? super Integer, ? super Integer, ? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f7463O = callback;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLLILZ(InterfaceC703850RcS interfaceC703850RcS) {
        if (interfaceC703850RcS != null) {
            this.i.add(interfaceC703850RcS);
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void setExposureCompensation(int i) {
        this.w.setExposureCompensation(i);
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LJFF(int i) {
        this.w.k.getClass();
        TECameraServer.INSTANCE.setDeviceRotation(i);
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLIL(float f) {
        this.b.getEffectControl().LLIL(f);
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final boolean LLILL(VESize size) {
        Intrinsics.checkNotNullParameter(size, "size");
        return this.w.LLILL(size);
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLIZLLLIL(boolean z) {
        this.d.LIZ(new ALambdaS103S0110000_35(z, this, 0));
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLJJL(CameraRecordMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.b.setRecordMode(C691780Qy5.LIZ(mode));
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLJZIJLIL(InterfaceC704500RdV cameraOpenListener) {
        Intrinsics.checkNotNullParameter(cameraOpenListener, "cameraOpenListener");
        this.j.remove(cameraOpenListener);
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLLFF(Cert cert) {
        LIZJ(cert, this.c.getCameraContext().LIZLLL());
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLLFFI(Function1<? super VECameraSettings.Builder, Unit> builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.d.LIZ(builder);
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLLI(boolean z) {
        this.b.getPreviewControl().preventTextureRender(z);
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLLIIIL(InterfaceC704500RdV cameraOpenListener) {
        Intrinsics.checkNotNullParameter(cameraOpenListener, "cameraOpenListener");
        this.j.add(cameraOpenListener);
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final long getAvgExpTime(boolean z) {
        this.w.k.getClass();
        return TECameraServer.INSTANCE.getAvgExpTime(z);
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void setControllerCallback(InterfaceC1767010vyS interfaceC1767010vyS) {
        this.f7464m = interfaceC1767010vyS;
        if (interfaceC1767010vyS != null) {
            interfaceC1767010vyS.LJ(new InterfaceC1767260vyr() { // from class: X.0vyl
            });
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void yi(VESize size) {
        Intrinsics.checkNotNullParameter(size, "size");
        this.w.LJJIJL(size);
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLILII(final Function1<? super float[], Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        VECameraCapture vECameraCapture = this.w;
        InterfaceC1767560vzL interfaceC1767560vzL = new InterfaceC1767560vzL(action) { // from class: X.0vyh
            public final /* synthetic */ Function1 LIZ;

            {
                Intrinsics.checkNotNullParameter(action, "function");
                this.LIZ = action;
            }

            @Override // X.InterfaceC1767560vzL
            public final /* synthetic */ void LIZ(float[] fArr) {
                this.LIZ.invoke(fArr);
            }
        };
        C1767280vyt c1767280vyt = vECameraCapture.k;
        c1767280vyt.getClass();
        TECameraServer.INSTANCE.getFOV(c1767280vyt, interfaceC1767560vzL);
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLILLJJLI(InterfaceC1767150vyg zoomListener) {
        Intrinsics.checkNotNullParameter(zoomListener, "zoomListener");
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS560S0200000_35(this, zoomListener, 17));
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final boolean LLJILLL(VEFocusSettings setting) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        if (this.w.focusAtPoint(setting) == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLJJ(final C704090Rcq callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        VECameraCapture vECameraCapture = this.w;
        vECameraCapture.k.LJ(new InterfaceC629670Og6() { // from class: X.0vyW
            @Override // X.InterfaceC629670Og6
            public final void getCurrentISO(int i) {
                callback.invoke(Integer.valueOf(i), Integer.valueOf(this.I), Integer.valueOf(this.f7462J));
            }
        });
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final boolean LLJJJIL(float f) {
        if (!LLILZLL()) {
            return false;
        }
        VECameraCapture vECameraCapture = this.w;
        C1767280vyt c1767280vyt = vECameraCapture.k;
        c1767280vyt.getClass();
        TECameraServer.INSTANCE.zoomV2(c1767280vyt, f, vECameraCapture);
        return true;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final int LLJL(Cert cert) {
        int iLJI;
        if (getCameraPosition() == 1) {
            iLJI = LLILLL().LJ();
        } else {
            iLJI = LLILLL().LJI();
        }
        LLJJJJ(iLJI, null, cert);
        return iLJI;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLJLLL(InterfaceC1767150vyg zoomListener) {
        Intrinsics.checkNotNullParameter(zoomListener, "zoomListener");
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS560S0200000_35(this, zoomListener, 18));
    }

    public final void LJIILL(float f) {
        Intrinsics.checkNotNullParameter(this, "cameraController");
        if (C705110ReU.LIZJ(this) && this.M) {
            C705580RfF c705580RfF = C705580RfF.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ZOOM veStartShaderZoom zoom:");
            sb.append(f);
            c705580RfF.LIZ(StringBuilderCache.release(sb));
            return;
        }
        C705580RfF c705580RfF2 = C705580RfF.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ZOOM veStartZoom zoom:");
        sb2.append(f);
        c705580RfF2.LIZ(StringBuilderCache.release(sb2));
        this.w.startZoom(f);
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LJI(int i) {
        InterfaceC1767010vyS interfaceC1767010vyS;
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Flash:switchFlashMode,mode:");
        sb.append(i);
        c705580RfF.logD(StringBuilderCache.release(sb));
        VECameraSettings.CAMERA_FLASH_MODE camera_flash_modeLIZIZ = C1766880vyF.LIZIZ(i);
        if (camera_flash_modeLIZIZ != VECameraSettings.CAMERA_FLASH_MODE.CAMERA_FLASH_AUTO) {
            this.w.LJIIIZ(camera_flash_modeLIZIZ);
        } else {
            this.w.LJIIIZ(VECameraSettings.CAMERA_FLASH_MODE.CAMERA_FLASH_OFF);
        }
        if (camera_flash_modeLIZIZ == VECameraSettings.CAMERA_FLASH_MODE.CAMERA_FLASH_TORCH) {
            InterfaceC1767010vyS interfaceC1767010vyS2 = this.f7464m;
            if (interfaceC1767010vyS2 != null) {
                interfaceC1767010vyS2.LJIILJJIL();
            }
        } else if (camera_flash_modeLIZIZ == VECameraSettings.CAMERA_FLASH_MODE.CAMERA_FLASH_OFF && (interfaceC1767010vyS = this.f7464m) != null) {
            interfaceC1767010vyS.LJIIZILJ();
        }
        this.P = i;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final boolean scaleCameraByRatio(float f) {
        if (!LLILZLL() || !LLJI()) {
            return false;
        }
        if (LLLIIL()) {
            float f2 = 1;
            float f3 = this.z - f2;
            if (this.G <= 0.0f) {
                this.G = 1.0f;
            }
            if (f > 0.0f) {
                float f4 = f2 + (((f - this.E) * f3) / this.G);
                this.E = f;
                C705580RfF c705580RfF = C705580RfF.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ZOOM scaleCamera factor = ");
                sb.append(f4);
                c705580RfF.logD(StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ZOOM scaleCamera zoomV2CurrentZoom = ");
                sb2.append(this.G);
                c705580RfF.logD(StringBuilderCache.release(sb2));
                float f5 = this.G * f4;
                if (f5 < this.z && (this.H || f4 > 1.0f)) {
                    this.G = f5;
                    return LLJJJIL(f4);
                }
            }
            return false;
        }
        C705580RfF c705580RfF2 = C705580RfF.LIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("ZOOM [");
        sb3.append(System.identityHashCode(this));
        sb3.append("] scaleCameraByRatio ratio = ");
        sb3.append(f);
        c705580RfF2.logD(StringBuilderCache.release(sb3));
        if (f <= 0.05d) {
            f /= 4.0f;
        }
        float fMax = Math.max(0.0f, ((f - this.E) * this.z) + this.F);
        this.E = f;
        return startZoom(fMax);
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final boolean startZoom(float f) {
        float f2;
        if (!LLILZLL()) {
            return false;
        }
        boolean zLIZJ = C705110ReU.LIZJ(this);
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ZOOM startZoom newZoom = ");
        sb.append(f);
        sb.append(", currentZoom = ");
        sb.append(this.F);
        sb.append(", shouldUseShaderZoom:");
        sb.append(zLIZJ);
        sb.append(", isFrontCamera:");
        sb.append(this.M);
        c705580RfF.LIZ(StringBuilderCache.release(sb));
        InterfaceC704180Rcz interfaceC704180RczLLILLL = LLILLL();
        float f3 = this.z;
        getCameraPosition();
        interfaceC704180RczLLILLL.LIZIZ(f3);
        InterfaceC704180Rcz interfaceC704180RczLLILLL2 = LLILLL();
        getCameraPosition();
        interfaceC704180RczLLILLL2.LIZ();
        float fMax = Math.max(Math.min(this.z, f), 0.0f);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ZOOM startZoom zoomUpperLimit:");
        sb2.append(f3);
        sb2.append(", zoomBottomLimit:");
        sb2.append(0.0f);
        sb2.append(", maxZoom:");
        sb2.append(this.z);
        sb2.append(", zoomTemp:");
        sb2.append(fMax);
        c705580RfF.LIZ(StringBuilderCache.release(sb2));
        if (0.0f > fMax || fMax > f3) {
            return false;
        }
        if (C705110ReU.LIZJ(this) && this.M) {
            float f4 = this.z;
            float f5 = 1;
            f2 = ((fMax / f4) * (f4 - f5)) + f5;
        } else {
            f2 = fMax;
        }
        LJIILL(f2);
        this.F = fMax;
        return true;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLJJIJI(TECameraSettings.ARConfig aRConfig, TokenCert tokenCert) {
        this.w.LJJJI(aRConfig, tokenCert);
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLJZ(float[] quaternion, double d) {
        Intrinsics.checkNotNullParameter(quaternion, "quaternion");
        this.b.getEffectControl().LJIILJJIL(new VESensorEvent(VESensorEvent.VESensorEventType.DeviceRotation, d, quaternion));
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLJ(final C0RAY c0ray, Cert cert) {
        LJIIL();
        LLLIIIL(new InterfaceC704500RdV(this) { // from class: X.0vyc
            public final /* synthetic */ BizApiCameraController LIZIZ;

            @Override // X.InterfaceC704500RdV
            public final void LIZIZ(int i) {
                InterfaceC704500RdV interfaceC704500RdV = c0ray;
                if (interfaceC704500RdV != null) {
                    interfaceC704500RdV.LIZIZ(i);
                }
                this.LIZIZ.LLJZIJLIL(this);
            }

            {
                this.LIZIZ = this;
            }

            @Override // X.InterfaceC704500RdV
            public final void LIZ(int i, int i2, String str) {
                InterfaceC704500RdV interfaceC704500RdV = c0ray;
                if (interfaceC704500RdV != null) {
                    interfaceC704500RdV.LIZ(i, i2, str);
                }
                this.LIZIZ.LLJZIJLIL(this);
            }
        });
        this.w.setZoomListener(new BizApiCameraController$generateCameraZoomListener$1(this));
        this.w.setCameraStateListener(new BizApiCameraController$generateCameraStateExtListener$1(false, this));
        LJIILIIL();
        this.w.LJJJ(this.d.LJI, cert);
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLJILJIL(final C704530RdY c704530RdY, Cert cert) {
        LJIIL();
        LLLIIIL(new InterfaceC704500RdV(this) { // from class: X.0vyd
            public final /* synthetic */ BizApiCameraController LIZIZ;

            @Override // X.InterfaceC704500RdV
            public final void LIZIZ(int i) {
                InterfaceC704500RdV interfaceC704500RdV = c704530RdY;
                if (interfaceC704500RdV != null) {
                    interfaceC704500RdV.LIZIZ(i);
                }
                this.LIZIZ.LLJZIJLIL(this);
            }

            {
                this.LIZIZ = this;
            }

            @Override // X.InterfaceC704500RdV
            public final void LIZ(int i, int i2, String str) {
                InterfaceC704500RdV interfaceC704500RdV = c704530RdY;
                if (interfaceC704500RdV != null) {
                    interfaceC704500RdV.LIZ(i, i2, str);
                }
                this.LIZIZ.LLJZIJLIL(this);
            }
        });
        this.w.setZoomListener(new BizApiCameraController$generateCameraZoomListener$1(this));
        this.w.setCameraStateListener(new BizApiCameraController$generateCameraStateExtListener$1(true, this));
        LJIILIIL();
        this.w.LJJJ(this.d.LJI, cert);
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final boolean scaleCamera(float f, float f2) {
        if (!LLILZLL() || !LLJI()) {
            return false;
        }
        if (LLLIIL()) {
            return LLJJJIL(f2);
        }
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ZOOM scaleCamera distanceDelta = ");
        sb.append(f);
        c705580RfF.logD(StringBuilderCache.release(sb));
        return startZoom(Math.max(0.0f, ((this.z / 1000) * f) + this.F));
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LIZJ(Cert cert, boolean z) {
        if (!this.q) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("async: ");
        sb.append(z);
        sb.append(", policyPlaceholder: ");
        sb.append(cert);
        C705490Rf6.LIZ("ACTION_NAME_CLOSE_CAMERA", StringBuilderCache.release(sb));
        CukaieManifest.LJFF().i("CameraCapturePreOpener: realClose");
        synchronized (this.s) {
            this.v = false;
            this.w.stopPreview();
            InterfaceC1767010vyS interfaceC1767010vyS = this.f7464m;
            if (interfaceC1767010vyS != null) {
                interfaceC1767010vyS.LIZIZ();
            }
        }
        this.w.close(z, cert);
        InterfaceC1767010vyS interfaceC1767010vyS2 = this.f7464m;
        if (interfaceC1767010vyS2 != null) {
            interfaceC1767010vyS2.LJFF(cert);
        }
        this.w.setCameraStateListener(null);
        this.w.setZoomListener(null);
        this.w.LLIIZ(null);
        this.j.clear();
        this.v = false;
        this.q = false;
        this.p = false;
        this.r = -1;
        CameraTypeUtils.LIZ.setCurrentCameraType(-1);
        Iterator it = ((ArrayList) this.g).iterator();
        while (it.hasNext()) {
            ((Function0) it.next()).invoke();
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLJILJILJ(int i, int i2, C1764140vtp callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1767280vyt c1767280vyt = this.w.k;
        c1767280vyt.getClass();
        TECameraServer.INSTANCE.takePicture(c1767280vyt, i2, i, callback);
    }

    public final void LJIILJJIL(String str, boolean z, boolean z2) {
        VERecordPreInitManager vERecordPreInitManager = VERecordPreInitManager.LIZ;
        if (VERecordPreInitManager.LIZJ() && VERecordPreInitManager.LJFF.get()) {
            C705580RfF c705580RfF = C705580RfF.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VERecordPreInitManager  ");
            sb.append(str);
            sb.append(":: startCameraCaptureWithoutGLReady intercept due to preInit and preStart");
            c705580RfF.logE(StringBuilderCache.release(sb));
            return;
        }
        if (z) {
            C705580RfF c705580RfF2 = C705580RfF.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("VERecordPreInitManager  ");
            sb2.append(str);
            sb2.append("::inner startCameraCaptureWithoutGLReady");
            c705580RfF2.logE(StringBuilderCache.release(sb2));
            this.b.getPreviewControl().LJJIIJZLJL(this.w, z2);
            return;
        }
        C705580RfF c705580RfF3 = C705580RfF.LIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("VERecordPreInitManager  ");
        sb3.append(str);
        sb3.append("::inner startCameraCapture");
        c705580RfF3.logE(StringBuilderCache.release(sb3));
        this.b.getPreviewControl().LJJJJZI(this.w, z2);
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLJJJJ(int i, final InterfaceC704500RdV interfaceC704500RdV, Cert cert) {
        Intrinsics.checkNotNullParameter(this, "cameraController");
        if (C705110ReU.LIZJ(this) && this.M) {
            LJIILL(1.0f);
        }
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        this.M = z;
        LLLIIIL(new InterfaceC704500RdV() { // from class: X.0vya
            @Override // X.InterfaceC704500RdV
            public final void LIZIZ(int i2) {
                this.LIZ.LLJZIJLIL(this);
                BizApiCameraController bizApiCameraController = this.LIZ;
                bizApiCameraController.E = 0.0f;
                bizApiCameraController.F = 0.0f;
                InterfaceC704500RdV interfaceC704500RdV2 = interfaceC704500RdV;
                if (interfaceC704500RdV2 != null) {
                    interfaceC704500RdV2.LIZIZ(i2);
                }
            }

            @Override // X.InterfaceC704500RdV
            public final void LIZ(int i2, int i3, String str) {
                this.LIZ.LLJZIJLIL(this);
                BizApiCameraController bizApiCameraController = this.LIZ;
                bizApiCameraController.E = 0.0f;
                bizApiCameraController.F = 0.0f;
                InterfaceC704500RdV interfaceC704500RdV2 = interfaceC704500RdV;
                if (interfaceC704500RdV2 != null) {
                    interfaceC704500RdV2.LIZ(i2, i3, str);
                }
            }
        });
        VECameraSettings.CAMERA_FACING_ID camera_facing_idLIZ = C1766880vyF.LIZ(i);
        this.d.LIZ(new ALambdaS508S0200000_35(camera_facing_idLIZ, this, 16));
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("camera_switch VECameraController changeCamera cameraIndex:");
        sb.append(i);
        sb.append(", facingId:");
        sb.append(camera_facing_idLIZ);
        sb.append(", cameraSettings.cameraFacing:");
        sb.append(this.d.LJI.getCameraFacing());
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        this.w.LJJJ(this.d.LJI, cert);
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLLFZ(int i, InterfaceC704500RdV interfaceC704500RdV, Cert cert) {
        boolean z;
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        this.M = z;
        this.d.LJI.setCameraFacing(C1766880vyF.LIZ(i));
        LJIIL();
        InterfaceC1767040vyV interfaceC1767040vyVLJIIJJI = LJIIJJI();
        Context applicationContext = this.a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        interfaceC1767040vyVLJIIJJI.LIZ(applicationContext, this.d.LJI);
        final C704530RdY c704530RdY = (C704530RdY) interfaceC704500RdV;
        LLLIIIL(new InterfaceC704500RdV() { // from class: X.0vyT
            @Override // X.InterfaceC704500RdV
            public final void LIZIZ(int i2) {
                InterfaceC1761530vpc interfaceC1761530vpc = this.LIZ.f;
                if (interfaceC1761530vpc != null) {
                    interfaceC1761530vpc.LIZIZ("camera_open");
                }
                InterfaceC704500RdV interfaceC704500RdV2 = c704530RdY;
                if (interfaceC704500RdV2 != null) {
                    interfaceC704500RdV2.LIZIZ(i2);
                }
                this.LIZ.LLJZIJLIL(this);
            }

            @Override // X.InterfaceC704500RdV
            public final void LIZ(int i2, int i3, String str) {
                this.LIZ.q = false;
                InterfaceC704500RdV interfaceC704500RdV2 = c704530RdY;
                if (interfaceC704500RdV2 != null) {
                    interfaceC704500RdV2.LIZ(i2, i3, str);
                }
                this.LIZ.LLJZIJLIL(this);
            }
        });
        LJIIJJI().setZoomListener(new BizApiCameraController$generateCameraZoomListener$1(this));
        LJIIJJI().setCameraStateListener(new BizApiCameraController$generateCameraStateExtListener$1(false, this));
        if (this.c.LJIJI()) {
            LJIIJJI().LIZLLL(new C1765330vvk(this));
        }
        LJIIJJI().LIZJ(cert);
        LJIIJJI().LIZIZ();
        InterfaceC1767010vyS interfaceC1767010vyS = this.f7464m;
        if (interfaceC1767010vyS != null) {
            interfaceC1767010vyS.LJIIL();
        }
        this.q = true;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final boolean LJII(int i, float f, float[] points, int i2) {
        Intrinsics.checkNotNullParameter(points, "points");
        if (points.length < 2) {
            return false;
        }
        VECameraCapture vECameraCapture = this.w;
        int i3 = (int) points[0];
        int i4 = (int) points[1];
        C1767280vyt c1767280vyt = vECameraCapture.k;
        c1767280vyt.getClass();
        TEFocusSettings tEFocusSettings = new TEFocusSettings(i, i2, i3, i4, f);
        tEFocusSettings.LJFF = System.currentTimeMillis();
        if (TECameraServer.INSTANCE.focusAtPoint(c1767280vyt, tEFocusSettings) != 0) {
            return false;
        }
        return true;
    }

    public BizApiCameraController(Context context, BizApiRecorderSettingsHolder settingsHolder, InterfaceC1764460vuL recorderContext, BasicWideCameraOperation basicWideCameraOperation, InterfaceC1761530vpc interfaceC1761530vpc, IVERecorderBusiness recBizApi) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recBizApi, "recBizApi");
        Intrinsics.checkNotNullParameter(recorderContext, "recorderContext");
        Intrinsics.checkNotNullParameter(settingsHolder, "settingsHolder");
        this.a = context;
        this.b = recBizApi;
        this.c = recorderContext;
        this.d = settingsHolder;
        this.e = basicWideCameraOperation;
        this.f = interfaceC1761530vpc;
        this.g = new ArrayList();
        this.h = new CopyOnWriteArrayList<>();
        this.i = new CopyOnWriteArrayList<>();
        this.j = new CopyOnWriteArrayList<>();
        this.n = OpenOptimizeTakePhotoMaxW.OPTION_W;
        this.o = OpenOptimizeTakePhotoMaxH.OPTION_H;
        this.r = -1;
        this.s = new Object();
        VECameraCapture vECameraCaptureLJFF = C1766180vx7.LJFF();
        this.w = vECameraCaptureLJFF == null ? new VECameraCapture() : vECameraCaptureLJFF;
        this.x = new MutableLiveData<>();
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 136));
        this.z = -1.0f;
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 137));
        this.C = true;
        this.D = new ArrayList();
        this.G = 1.0f;
        this.H = true;
        this.I = -1;
        this.f7462J = 1;
        this.L = !this.K && VEConfigCenter.getInstance().getValue("ve_enable_post_pending_task_that_require_gl_env", false).booleanValue();
        getCameraPosition();
        this.N = new ArrayList();
        SparseIntArray sparseIntArray = new SparseIntArray(3);
        sparseIntArray.put(0, 2);
        sparseIntArray.put(2, 0);
        this.Q = sparseIntArray;
    }
}
