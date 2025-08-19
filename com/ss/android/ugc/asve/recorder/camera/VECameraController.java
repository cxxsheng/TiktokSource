package com.ss.android.ugc.asve.recorder.camera;

import X.C0RAY;
import X.C0RB7;
import X.C0RM2;
import X.C1764140vtp;
import X.C1765310vvi;
import X.C1766180vx7;
import X.C1766200vx9;
import X.C1766880vyF;
import X.C1767060vyX;
import X.C1767280vyt;
import X.C632030Oju;
import X.C691780Qy5;
import X.C696210RCm;
import X.C704090Rcq;
import X.C704530RdY;
import X.C705110ReU;
import X.C705420Rez;
import X.C705490Rf6;
import X.C705560RfD;
import X.C705580RfF;
import X.InterfaceC1377350lpy;
import X.InterfaceC1761530vpc;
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
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttvecamera.TECameraServer;
import com.ss.android.ttvecamera.TECameraSettings;
import com.ss.android.ttvecamera.TEFocusSettings;
import com.ss.android.ttvecamera.TEFrameSizei;
import com.ss.android.ugc.asve.recorder.camera.VECameraController;
import com.ss.android.ugc.asve.recorder.camera.widecamera.BasicWideCameraOperation;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.vesdk.EventTrace;
import com.ss.android.vesdk.VECameraCapture;
import com.ss.android.vesdk.VECameraFrameTime;
import com.ss.android.vesdk.VECameraSettings;
import com.ss.android.vesdk.VEConfigCenter;
import com.ss.android.vesdk.VEFocusSettings;
import com.ss.android.vesdk.VEMulticamMode;
import com.ss.android.vesdk.VERecorder;
import com.ss.android.vesdk.VESize;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class VECameraController implements ICameraController, InterfaceC1764450vuK, ByteXGenericLifecycleObserver {
    public static int H0;
    public static int L0;
    public final VECameraCapture A;
    public final Lazy B;
    public VECameraSettings C;
    public float D;
    public final Lazy E;
    public final VEMulticamMode F;
    public boolean G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final boolean f8352J;
    public final List<Integer> K;
    public float L;
    public float M;
    public float N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f8353O;
    public int P;
    public int Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public final List<InterfaceC1767150vyg> U;
    public Function3<? super Integer, ? super Integer, ? super String, Unit> V;
    public C1766200vx9 W;

    /* renamed from: X, reason: collision with root package name */
    public int f8354X;

    /* renamed from: Y, reason: collision with root package name */
    public SparseIntArray f8355Y;
    public final SparseIntArray Z;
    public final Context a;
    public final LifecycleOwner b;
    public final VERecorder c;
    public final InterfaceC1764460vuL d;
    public final BasicWideCameraOperation e;
    public final boolean f;
    public final Function0<Boolean> g;
    public final InterfaceC1761530vpc h;
    public final boolean i;
    public final List<Function0<Unit>> j;
    public final CopyOnWriteArrayList<InterfaceC1766990vyQ> k;
    public final CopyOnWriteArrayList<InterfaceC703850RcS> l;

    /* renamed from: m, reason: collision with root package name */
    public final CopyOnWriteArrayList<InterfaceC704500RdV> f8356m;
    public Function0<Unit> n;
    public InterfaceC1767270vys o;
    public InterfaceC1767010vyS p;
    public C1767060vyX q;
    public final int r;
    public final int s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f8357t;
    public int u;
    public final Object v;
    public final MutableLiveData<Boolean> w;
    public boolean x;
    public boolean y;
    public boolean z;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final boolean LIZLLL() {
        return this.f8357t;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final float LJ() {
        return this.D;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final int LLILZ() {
        return L0;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final VECameraSettings LLIZ() {
        return this.C;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final VECameraCapture LLJJI() {
        return this.A;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final List<Integer> LLLIIIIL() {
        return this.K;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final VECameraSettings LLLIILIL() {
        return this.C;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final int LLLIL() {
        return H0;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final LiveData getOpenGLCreate() {
        return this.w;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final int i0() {
        return this.f8354X;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLILLIZIL() {
        this.c.LIZIZ.detachCameraCapture();
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLJIJIL() {
        this.A.LJJIIZI();
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final C632030Oju getCameraECInfo() {
        return this.A.getCameraECInfo();
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final int getCameraState() {
        return this.A.LJJIIJ();
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void resetCameraFrameTime() {
        this.c.LIZIZ.resetCameraFrameTime();
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final int K5() {
        return this.f8355Y.get(this.f8354X);
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final Bundle LJIIIIZZ() {
        Bundle bundleLJJII = this.A.LJJII();
        Intrinsics.checkNotNullExpressionValue(bundleLJJII, "getCameraAllFeatures(...)");
        return bundleLJJII;
    }

    public final InterfaceC1767040vyV LJIIJJI() {
        return (InterfaceC1767040vyV) this.B.getValue();
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final VESize LLIILZL() {
        VESize vESize = this.A.f;
        Intrinsics.checkNotNullExpressionValue(vESize, "getPreviewFrameSize(...)");
        return vESize;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final InterfaceC704180Rcz LLILLL() {
        return (InterfaceC704180Rcz) this.E.getValue();
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final float LLL() {
        if (LLLIIL()) {
            return this.N;
        }
        return this.M;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final int getBackCameraPos() {
        return LLILLL().LJ();
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final VECameraFrameTime getCameraFrameTime() {
        return this.c.LIZIZ.getCameraFrameTime();
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final int getCameraPosition() {
        return this.C.getCameraFacing().ordinal();
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final int getFrontCameraPos() {
        return LLILLL().LJI();
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final int gi() {
        return this.Z.get(this.f8354X);
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void Hi() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("enable_body_beauty", false);
        C1767280vyt c1767280vyt = this.A.k;
        c1767280vyt.getClass();
        TECameraServer.INSTANCE.setFeatureParameters(c1767280vyt, bundle);
    }

    @Override // X.InterfaceC1764450vuK
    public final void LJIIIZ() {
        synchronized (this.v) {
            this.x = false;
            this.w.postValue(Boolean.FALSE);
            if (this.y) {
                this.c.LIZIZ.stopCameraPreview();
                this.y = false;
            }
        }
    }

    public final void LJIILIIL() {
        if (this.d.LJIJI()) {
            this.A.i = new C1765310vvi(this);
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final List<TEFrameSizei> LLD() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("support_preview_sizes", null);
        this.A.LJJIJIIJI(bundle);
        return bundle.getParcelableArrayList("support_preview_sizes");
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final boolean LLILZLL() {
        if (this.D != -1.0f && !this.K.isEmpty()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final boolean LLJLLIL() {
        if (!this.H) {
            return false;
        }
        return this.A.isARCoreSupported(this.a, this.C);
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final String LLLII() {
        VECameraCapture vECameraCapture = this.A;
        int i = this.u;
        vECameraCapture.getClass();
        String strLJJIIJZLJL = VECameraCapture.LJJIIJZLJL(i);
        Intrinsics.checkNotNullExpressionValue(strLJJIIJZLJL, "getCameraTypeString(...)");
        return strLJJIIJZLJL;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final boolean LLLIIL() {
        Intrinsics.checkNotNullParameter(this, "cameraController");
        if (!C705110ReU.LIZJ(this) && CameraTypeUtils.isNotCamera1(this.u)) {
            return true;
        }
        return false;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        if (this.f8357t || this.f) {
            LIZJ(C696210RCm.LJI, this.d.getCameraContext().LIZLLL());
        }
    }

    public final void LJIIL() {
        Intrinsics.checkNotNullParameter(this, "cameraController");
        if (C0RB7.LIZ) {
            VECameraSettings.Builder builder = new VECameraSettings.Builder(this.C);
            builder.setCameraZoomLimitFactor(1.0f);
            C705580RfF.LIZ.logD("ZOOM enableMaxZoomOptimized");
            VECameraSettings vECameraSettingsBuild = builder.build();
            Intrinsics.checkNotNullExpressionValue(vECameraSettingsBuild, "build(...)");
            this.C = vECameraSettingsBuild;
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
        this.L = 0.0f;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final boolean LLJI() {
        boolean z;
        if (!LLILZLL()) {
            return false;
        }
        if (this.f8352J) {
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
        this.A.k.getClass();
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
        LLLFFI(new ALambdaS919S0100000_35(this, 124));
        LJIIL();
        this.A.setZoomListener(new VECameraController$generateCameraZoomListener$1(this));
        this.A.setCameraStateListener(new VECameraController$generateCameraStateExtListener$1(this, false));
        LJIILIIL();
        this.A.LJJ(this.C);
    }

    public final void LJIIJ() {
        if (this.y) {
            this.A.LJJIJLIJ();
            return;
        }
        if (this.R) {
            this.z = false;
        }
        this.c.LJIIJJI(this.F);
        LJIILJJIL("openCameraSuccess", this.x);
        InterfaceC1767010vyS interfaceC1767010vyS = this.p;
        if (interfaceC1767010vyS != null) {
            interfaceC1767010vyS.LIZJ();
        }
        this.y = true;
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VERecordPreInitManager doStartPreviewLocked pipelineAttache=");
        sb.append(this.y);
        c705580RfF.LIZ(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLJJIJIIJIL() {
        String str;
        String str2;
        String str3;
        String str4;
        if (this.i && this.q != null) {
            InterfaceC1377350lpy interfaceC1377350lpyLJI = CukaieManifest.LJI();
            Pair[] pairArr = new Pair[4];
            C1767060vyX c1767060vyX = this.q;
            String str5 = "";
            if (c1767060vyX == null || (str = c1767060vyX.LIZ) == null) {
                str = "";
            }
            pairArr[0] = TuplesKt.to("runtime_shot_hd_max_resolution", str);
            C1767060vyX c1767060vyX2 = this.q;
            if (c1767060vyX2 == null || (str2 = c1767060vyX2.LIZIZ) == null) {
                str2 = "";
            }
            pairArr[1] = TuplesKt.to("runtime_shot_hd_34_max_resolution", str2);
            C1767060vyX c1767060vyX3 = this.q;
            if (c1767060vyX3 == null || (str3 = c1767060vyX3.LIZJ) == null) {
                str3 = "";
            }
            pairArr[2] = TuplesKt.to("runtime_shot_hd_916_max_resolution", str3);
            C1767060vyX c1767060vyX4 = this.q;
            if (c1767060vyX4 != null && (str4 = c1767060vyX4.LJ) != null) {
                str5 = str4;
            }
            pairArr[3] = TuplesKt.to("runtime_shot_hd_support_resolution", str5);
            interfaceC1377350lpyLJI.onEvent("camera_hd_shot_params", MapsKt__MapsKt.mutableMapOf(pairArr));
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void startPreview() {
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VECameraController startPreview pipelineAttached=");
        sb.append(this.y);
        sb.append(", startPreviewBeforePipeline=");
        sb.append(this.R);
        sb.append(", pipelinesReady=");
        sb.append(this.x);
        c705580RfF.LIZ(StringBuilderCache.release(sb));
        InterfaceC1767270vys interfaceC1767270vys = this.o;
        if (interfaceC1767270vys != null) {
            interfaceC1767270vys.previewSize(this.r, this.s);
        }
        synchronized (this.v) {
            this.z = true;
            if (this.R || this.x) {
                LJIIJ();
            }
        }
    }

    @Override // X.InterfaceC1764450vuK
    public final void LIZ() {
        boolean zLIZIZ;
        synchronized (this.v) {
            boolean z = true;
            if (this.S) {
                C1766200vx9 c1766200vx9 = this.W;
                if (c1766200vx9 != null) {
                    zLIZIZ = c1766200vx9.LJ.get();
                } else {
                    zLIZIZ = C1766180vx7.LIZIZ();
                }
                if (zLIZIZ) {
                    this.z = true;
                }
            }
            this.W = null;
            C705580RfF c705580RfF = C705580RfF.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VERecordPreInitManager onRenderPipelineCreated, startPreviewBeforePipeline=");
            sb.append(this.R);
            sb.append(", pipelineAttached=");
            sb.append(this.y);
            sb.append("，needStartPreview=");
            sb.append(this.z);
            sb.append(", hasCameraOpenSuccessEvent()=");
            sb.append(C1766180vx7.LIZIZ());
            c705580RfF.LIZ(StringBuilderCache.release(sb));
            this.x = true;
            this.w.postValue(Boolean.TRUE);
            if (this.R) {
                z = this.y;
            } else if (this.z) {
                if (!this.y) {
                    this.c.LJIIJJI(this.F);
                    LJIILJJIL("glReady", true);
                    InterfaceC1767010vyS interfaceC1767010vyS = this.p;
                    if (interfaceC1767010vyS != null) {
                        interfaceC1767010vyS.LIZJ();
                    }
                }
            } else {
                z = false;
            }
            this.y = z;
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLILZIL(InterfaceC1767270vys interfaceC1767270vys) {
        this.o = interfaceC1767270vys;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLJLL(int i) {
        this.f8354X = i;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLLF(int i) {
        L0 = i;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLLIIII(int i) {
        H0 = i;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLIIZ(C0RM2 c0rm2) {
        this.A.LLIIZ(c0rm2);
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLJJIJIL(TokenCert tokenCert) {
        this.A.LJJJIL(tokenCert);
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLJJJ(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.n = callback;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLJJJJJIL(InterfaceC703850RcS interfaceC703850RcS) {
        if (interfaceC703850RcS != null) {
            this.l.remove(interfaceC703850RcS);
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLJLILLLLZIIL(Function3<? super Integer, ? super Integer, ? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.V = callback;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLLI(boolean z) {
        this.c.LIZIZ.preventTextureRender(z);
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLLILZ(InterfaceC703850RcS interfaceC703850RcS) {
        if (interfaceC703850RcS != null) {
            this.l.add(interfaceC703850RcS);
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void setExposureCompensation(int i) {
        this.A.setExposureCompensation(i);
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LJFF(int i) {
        this.A.k.getClass();
        TECameraServer.INSTANCE.setDeviceRotation(i);
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLIL(float f) {
        this.c.LIZIZ.updateRotation(0.0f, 0.0f, f);
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final boolean LLILL(VESize size) {
        Intrinsics.checkNotNullParameter(size, "size");
        return this.A.LLILL(size);
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLJJIII(VECameraCapture cameraCapture) {
        Intrinsics.checkNotNullParameter(cameraCapture, "cameraCapture");
        this.c.LJIILIIL(cameraCapture);
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLJLIL(C705560RfD cameraCapture) {
        Intrinsics.checkNotNullParameter(cameraCapture, "cameraCapture");
        this.c.LJIILIIL(cameraCapture);
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLJZIJLIL(InterfaceC704500RdV cameraOpenListener) {
        Intrinsics.checkNotNullParameter(cameraOpenListener, "cameraOpenListener");
        this.f8356m.remove(cameraOpenListener);
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLLFF(Cert cert) {
        LIZJ(cert, this.d.getCameraContext().LIZLLL());
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLLIIIL(InterfaceC704500RdV cameraOpenListener) {
        Intrinsics.checkNotNullParameter(cameraOpenListener, "cameraOpenListener");
        this.f8356m.add(cameraOpenListener);
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final long getAvgExpTime(boolean z) {
        this.A.k.getClass();
        return TECameraServer.INSTANCE.getAvgExpTime(z);
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void setControllerCallback(InterfaceC1767010vyS interfaceC1767010vyS) {
        this.p = interfaceC1767010vyS;
        if (interfaceC1767010vyS != null) {
            interfaceC1767010vyS.LJ(new InterfaceC1767260vyr() { // from class: X.0vyn
            });
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void yi(VESize size) {
        Intrinsics.checkNotNullParameter(size, "size");
        this.A.LJJIJL(size);
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLILII(final Function1<? super float[], Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        VECameraCapture vECameraCapture = this.A;
        InterfaceC1767560vzL interfaceC1767560vzL = new InterfaceC1767560vzL(action) { // from class: X.0vyi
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
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS560S0200000_35(this, zoomListener, 44));
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final boolean LLJILLL(VEFocusSettings setting) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        if (this.A.focusAtPoint(setting) == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLJJ(final C704090Rcq callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        VECameraCapture vECameraCapture = this.A;
        vECameraCapture.k.LJ(new InterfaceC629670Og6() { // from class: X.0vyY
            @Override // X.InterfaceC629670Og6
            public final void getCurrentISO(int i) {
                callback.invoke(Integer.valueOf(i), Integer.valueOf(this.P), Integer.valueOf(this.Q));
            }
        });
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final boolean LLJJJIL(float f) {
        if (!LLILZLL()) {
            return false;
        }
        VECameraCapture vECameraCapture = this.A;
        C1767280vyt c1767280vyt = vECameraCapture.k;
        c1767280vyt.getClass();
        TECameraServer.INSTANCE.zoomV2(c1767280vyt, f, vECameraCapture);
        return true;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLJJL(CameraRecordMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        VERecorder vERecorder = this.c;
        vERecorder.LIZIZ.setRecordMode(C691780Qy5.LIZ(mode));
        this.c.LIZIZ.getMotionPhotoControl();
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
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS560S0200000_35(this, zoomListener, 45));
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final HashMap<String, EventTrace> LIZIZ(String str) {
        VERecorder vERecorder = this.c;
        vERecorder.getClass();
        if (VEConfigCenter.getInstance().getValue("veabtest_new_event_trace", false).booleanValue()) {
            return vERecorder.LIZIZ.getEventTraceByScene("record_frame");
        }
        return null;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLIZLLLIL(boolean z) {
        VECameraSettings.Builder builder = new VECameraSettings.Builder(this.C);
        builder.setCameraAntiShake(z);
        builder.setRetryCnt(this.d.getCameraContext().LJII());
        VECameraSettings vECameraSettingsBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(vECameraSettingsBuild, "build(...)");
        this.C = vECameraSettingsBuild;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLLFFI(Function1<? super VECameraSettings.Builder, Unit> builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        VECameraSettings.Builder builder2 = new VECameraSettings.Builder(this.C);
        builder.invoke(builder2);
        VECameraSettings vECameraSettingsBuild = builder2.build();
        Intrinsics.checkNotNullExpressionValue(vECameraSettingsBuild, "build(...)");
        boolean z = true;
        if (vECameraSettingsBuild.getCameraFacing().ordinal() != 1) {
            z = false;
        }
        this.T = z;
        this.C = vECameraSettingsBuild;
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
            this.A.LJIIIZ(camera_flash_modeLIZIZ);
        } else {
            this.A.LJIIIZ(VECameraSettings.CAMERA_FLASH_MODE.CAMERA_FLASH_OFF);
        }
        if (camera_flash_modeLIZIZ == VECameraSettings.CAMERA_FLASH_MODE.CAMERA_FLASH_TORCH) {
            InterfaceC1767010vyS interfaceC1767010vyS2 = this.p;
            if (interfaceC1767010vyS2 != null) {
                interfaceC1767010vyS2.LJIILJJIL();
            }
        } else if (camera_flash_modeLIZIZ == VECameraSettings.CAMERA_FLASH_MODE.CAMERA_FLASH_OFF && (interfaceC1767010vyS = this.p) != null) {
            interfaceC1767010vyS.LJIIZILJ();
        }
        this.f8354X = i;
    }

    public final void LJIILL(float f) {
        Intrinsics.checkNotNullParameter(this, "cameraController");
        if (C705110ReU.LIZJ(this) && this.T) {
            C705580RfF c705580RfF = C705580RfF.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ZOOM veStartShaderZoom zoom:");
            sb.append(f);
            c705580RfF.LIZ(StringBuilderCache.release(sb));
            this.c.LIZIZ.startShaderZoom(f);
            return;
        }
        C705580RfF c705580RfF2 = C705580RfF.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ZOOM veStartZoom zoom:");
        sb2.append(f);
        c705580RfF2.LIZ(StringBuilderCache.release(sb2));
        this.A.startZoom(f);
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final boolean scaleCameraByRatio(float f) {
        if (!LLILZLL() || !LLJI()) {
            return false;
        }
        if (LLLIIL()) {
            float f2 = 1;
            float f3 = this.D - f2;
            if (this.N <= 0.0f) {
                this.N = 1.0f;
            }
            if (f > 0.0f) {
                float f4 = f2 + (((f - this.L) * f3) / this.N);
                this.L = f;
                C705580RfF c705580RfF = C705580RfF.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ZOOM scaleCamera factor = ");
                sb.append(f4);
                c705580RfF.logD(StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ZOOM scaleCamera zoomV2CurrentZoom = ");
                sb2.append(this.N);
                c705580RfF.logD(StringBuilderCache.release(sb2));
                float f5 = this.N * f4;
                if (f5 < this.D && (this.f8353O || f4 > 1.0f)) {
                    this.N = f5;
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
        float fMax = Math.max(0.0f, ((f - this.L) * this.D) + this.M);
        this.L = f;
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
        sb.append(this.M);
        sb.append(", shouldUseShaderZoom:");
        sb.append(zLIZJ);
        sb.append(", isFrontCamera:");
        sb.append(this.T);
        c705580RfF.LIZ(StringBuilderCache.release(sb));
        InterfaceC704180Rcz interfaceC704180RczLLILLL = LLILLL();
        float f3 = this.D;
        getCameraPosition();
        interfaceC704180RczLLILLL.LIZIZ(f3);
        InterfaceC704180Rcz interfaceC704180RczLLILLL2 = LLILLL();
        getCameraPosition();
        interfaceC704180RczLLILLL2.LIZ();
        float fMax = Math.max(Math.min(this.D, f), 0.0f);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ZOOM startZoom zoomUpperLimit:");
        sb2.append(f3);
        sb2.append(", zoomBottomLimit:");
        sb2.append(0.0f);
        sb2.append(", maxZoom:");
        sb2.append(this.D);
        sb2.append(", zoomTemp:");
        sb2.append(fMax);
        c705580RfF.LIZ(StringBuilderCache.release(sb2));
        if (0.0f > fMax || fMax > f3) {
            return false;
        }
        if (C705110ReU.LIZJ(this) && this.T) {
            float f4 = this.D;
            float f5 = 1;
            f2 = ((fMax / f4) * (f4 - f5)) + f5;
        } else {
            f2 = fMax;
        }
        LJIILL(f2);
        this.M = fMax;
        return true;
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLJJIJI(TECameraSettings.ARConfig aRConfig, TokenCert tokenCert) {
        this.A.LJJJI(aRConfig, tokenCert);
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLJZ(float[] quaternion, double d) {
        Intrinsics.checkNotNullParameter(quaternion, "quaternion");
        this.c.LIZIZ.setDeviceRotation(quaternion, d);
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLJ(final C0RAY c0ray, Cert cert) {
        LJIIL();
        LLLIIIL(new InterfaceC704500RdV() { // from class: X.0vye
            @Override // X.InterfaceC704500RdV
            public final void LIZIZ(int i) {
                InterfaceC704500RdV interfaceC704500RdV = c0ray;
                if (interfaceC704500RdV != null) {
                    interfaceC704500RdV.LIZIZ(i);
                }
                this.LLJZIJLIL(this);
            }

            @Override // X.InterfaceC704500RdV
            public final void LIZ(int i, int i2, String str) {
                InterfaceC704500RdV interfaceC704500RdV = c0ray;
                if (interfaceC704500RdV != null) {
                    interfaceC704500RdV.LIZ(i, i2, str);
                }
                this.LLJZIJLIL(this);
            }
        });
        this.A.setZoomListener(new VECameraController$generateCameraZoomListener$1(this));
        this.A.setCameraStateListener(new VECameraController$generateCameraStateExtListener$1(this, false));
        LJIILIIL();
        this.A.LJJJ(this.C, cert);
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLJILJIL(final C704530RdY c704530RdY, Cert cert) {
        LJIIL();
        LLLIIIL(new InterfaceC704500RdV() { // from class: X.0vyf
            @Override // X.InterfaceC704500RdV
            public final void LIZIZ(int i) {
                InterfaceC704500RdV interfaceC704500RdV = c704530RdY;
                if (interfaceC704500RdV != null) {
                    interfaceC704500RdV.LIZIZ(i);
                }
                this.LLJZIJLIL(this);
            }

            @Override // X.InterfaceC704500RdV
            public final void LIZ(int i, int i2, String str) {
                InterfaceC704500RdV interfaceC704500RdV = c704530RdY;
                if (interfaceC704500RdV != null) {
                    interfaceC704500RdV.LIZ(i, i2, str);
                }
                this.LLJZIJLIL(this);
            }
        });
        this.A.setZoomListener(new VECameraController$generateCameraZoomListener$1(this));
        this.A.setCameraStateListener(new VECameraController$generateCameraStateExtListener$1(this, true));
        LJIILIIL();
        this.A.LJJJ(this.C, cert);
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LIZJ(Cert cert, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("async: ");
        sb.append(z);
        sb.append(", policyPlaceholder: ");
        sb.append(cert);
        C705490Rf6.LIZ("ACTION_NAME_CLOSE_CAMERA", StringBuilderCache.release(sb));
        CukaieManifest.LJFF().i("CameraCapturePreOpener: realClose");
        synchronized (this.v) {
            this.z = false;
            this.A.stopPreview();
            InterfaceC1767010vyS interfaceC1767010vyS = this.p;
            if (interfaceC1767010vyS != null) {
                interfaceC1767010vyS.LIZIZ();
            }
        }
        this.A.close(z, cert);
        InterfaceC1767010vyS interfaceC1767010vyS2 = this.p;
        if (interfaceC1767010vyS2 != null) {
            interfaceC1767010vyS2.LJFF(cert);
        }
        this.A.setCameraStateListener(null);
        this.A.setZoomListener(null);
        this.A.LLIIZ(null);
        this.f8356m.clear();
        this.z = false;
        this.f8357t = false;
        this.u = -1;
        CameraTypeUtils.LIZ.setCurrentCameraType(-1);
        Iterator<Function0<Unit>> it = this.j.iterator();
        while (it.hasNext()) {
            it.next().invoke();
        }
    }

    public final void LJIILJJIL(String str, boolean z) {
        if (this.I) {
            this.I = false;
            C705580RfF c705580RfF = C705580RfF.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VERecordPreInitManager  ");
            sb.append(str);
            sb.append("::inner startCameraPreview intercept due to preStart");
            c705580RfF.logE(StringBuilderCache.release(sb));
            return;
        }
        C705580RfF c705580RfF2 = C705580RfF.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("VERecordPreInitManager isPreStartCameraPreview=");
        sb2.append(this.I);
        sb2.append("  ");
        sb2.append(str);
        sb2.append("::inner  startCameraPreview");
        c705580RfF2.logE(StringBuilderCache.release(sb2));
        InterfaceC1761530vpc interfaceC1761530vpc = this.h;
        String[] strArr = {"camera_start_preview"};
        if (interfaceC1761530vpc != null) {
            interfaceC1761530vpc.LIZ((String[]) Arrays.copyOf(strArr, 1));
        }
        this.c.LJIILJJIL(this.A, z);
        if (interfaceC1761530vpc != null) {
            interfaceC1761530vpc.LIZIZ((String[]) Arrays.copyOf(strArr, 1));
        }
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
        return startZoom(Math.max(0.0f, ((this.D / 1000) * f) + this.M));
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLJILJILJ(int i, int i2, C1764140vtp callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1767280vyt c1767280vyt = this.A.k;
        c1767280vyt.getClass();
        TECameraServer.INSTANCE.takePicture(c1767280vyt, i2, i, callback);
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLJJJJ(int i, final InterfaceC704500RdV interfaceC704500RdV, Cert cert) {
        Intrinsics.checkNotNullParameter(this, "cameraController");
        if (C705110ReU.LIZJ(this) && this.T) {
            LJIILL(1.0f);
        }
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        this.T = z;
        LLLIIIL(new InterfaceC704500RdV() { // from class: X.0vyb
            @Override // X.InterfaceC704500RdV
            public final void LIZIZ(int i2) {
                this.LLJZIJLIL(this);
                VECameraController vECameraController = this;
                vECameraController.L = 0.0f;
                vECameraController.M = 0.0f;
                InterfaceC704500RdV interfaceC704500RdV2 = interfaceC704500RdV;
                if (interfaceC704500RdV2 != null) {
                    interfaceC704500RdV2.LIZIZ(i2);
                }
            }

            @Override // X.InterfaceC704500RdV
            public final void LIZ(int i2, int i3, String str) {
                this.LLJZIJLIL(this);
                VECameraController vECameraController = this;
                vECameraController.L = 0.0f;
                vECameraController.M = 0.0f;
                InterfaceC704500RdV interfaceC704500RdV2 = interfaceC704500RdV;
                if (interfaceC704500RdV2 != null) {
                    interfaceC704500RdV2.LIZ(i2, i3, str);
                }
            }
        });
        VECameraSettings.CAMERA_FACING_ID camera_facing_idLIZ = C1766880vyF.LIZ(i);
        VECameraSettings.Builder builder = new VECameraSettings.Builder(this.C);
        builder.setCameraFacing(camera_facing_idLIZ);
        builder.setRetryCnt(this.d.getCameraContext().LJII());
        VECameraSettings vECameraSettingsBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(vECameraSettingsBuild, "build(...)");
        this.C = vECameraSettingsBuild;
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("camera_switch VECameraController changeCamera cameraIndex:");
        sb.append(i);
        sb.append(", facingId:");
        sb.append(camera_facing_idLIZ);
        sb.append(", cameraSettings.cameraFacing:");
        sb.append(this.C.getCameraFacing());
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        this.A.LJJJ(this.C, cert);
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final void LLLFZ(int i, InterfaceC704500RdV interfaceC704500RdV, Cert cert) {
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        this.T = z;
        this.C.setCameraFacing(C1766880vyF.LIZ(i));
        LJIIL();
        InterfaceC1767040vyV interfaceC1767040vyVLJIIJJI = LJIIJJI();
        Context applicationContext = this.a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        interfaceC1767040vyVLJIIJJI.LIZ(applicationContext, this.C);
        final C704530RdY c704530RdY = (C704530RdY) interfaceC704500RdV;
        LLLIIIL(new InterfaceC704500RdV() { // from class: X.0vyU
            @Override // X.InterfaceC704500RdV
            public final void LIZIZ(int i2) {
                InterfaceC1761530vpc interfaceC1761530vpc = this.h;
                if (interfaceC1761530vpc != null) {
                    interfaceC1761530vpc.LIZIZ("camera_open");
                }
                InterfaceC704500RdV interfaceC704500RdV2 = c704530RdY;
                if (interfaceC704500RdV2 != null) {
                    interfaceC704500RdV2.LIZIZ(i2);
                }
                this.LLJZIJLIL(this);
            }

            @Override // X.InterfaceC704500RdV
            public final void LIZ(int i2, int i3, String str) {
                InterfaceC704500RdV interfaceC704500RdV2 = c704530RdY;
                if (interfaceC704500RdV2 != null) {
                    interfaceC704500RdV2.LIZ(i2, i3, str);
                }
                this.LLJZIJLIL(this);
            }
        });
        LJIIJJI().setZoomListener(new VECameraController$generateCameraZoomListener$1(this));
        this.W = LJIIJJI().setCameraStateListener(new VECameraController$generateCameraStateExtListener$1(this, false));
        if (this.d.LJIJI()) {
            LJIIJJI().LIZLLL(new C1765310vvi(this));
        }
        LJIIJJI().LIZJ(cert);
        LJIIJJI().LIZIZ();
        InterfaceC1767010vyS interfaceC1767010vyS = this.p;
        if (interfaceC1767010vyS != null) {
            interfaceC1767010vyS.LJIIL();
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.camera.ICameraController
    public final boolean LJII(int i, float f, float[] points, int i2) {
        Intrinsics.checkNotNullParameter(points, "points");
        if (points.length < 2) {
            return false;
        }
        VECameraCapture vECameraCapture = this.A;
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

    public VECameraController(Context context, LifecycleOwner lifecycleOwner, VERecorder veRecorder, InterfaceC1764460vuL recorderContext, BasicWideCameraOperation basicWideCameraOperation, boolean z, Function0<Boolean> interceptCallback, InterfaceC1761530vpc interfaceC1761530vpc, boolean z2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(veRecorder, "veRecorder");
        Intrinsics.checkNotNullParameter(recorderContext, "recorderContext");
        Intrinsics.checkNotNullParameter(interceptCallback, "interceptCallback");
        this.a = context;
        this.b = lifecycleOwner;
        this.c = veRecorder;
        this.d = recorderContext;
        this.e = basicWideCameraOperation;
        this.f = z;
        this.g = interceptCallback;
        this.h = interfaceC1761530vpc;
        this.i = z2;
        this.j = new ArrayList();
        this.k = new CopyOnWriteArrayList<>();
        this.l = new CopyOnWriteArrayList<>();
        this.f8356m = new CopyOnWriteArrayList<>();
        this.r = OpenOptimizeTakePhotoMaxW.OPTION_W;
        this.s = OpenOptimizeTakePhotoMaxH.OPTION_H;
        this.u = -1;
        this.v = new Object();
        this.w = new MutableLiveData<>();
        VECameraCapture vECameraCaptureLJFF = C1766180vx7.LJFF();
        this.A = vECameraCaptureLJFF == null ? new VECameraCapture() : vECameraCaptureLJFF;
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 228));
        this.C = C705420Rez.LIZ(recorderContext.getCameraContext(), new ALambdaS919S0100000_35(this, 123));
        this.D = -1.0f;
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 229));
        this.F = VEMulticamMode.NONE;
        this.f8352J = true;
        this.K = new ArrayList();
        this.N = 1.0f;
        this.f8353O = true;
        this.P = -1;
        this.Q = 1;
        getCameraPosition();
        this.U = new ArrayList();
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS866S0100000_35(this, 227));
        SparseIntArray sparseIntArray = new SparseIntArray(3);
        sparseIntArray.put(0, 2);
        sparseIntArray.put(2, 0);
        this.f8355Y = sparseIntArray;
        SparseIntArray sparseIntArray2 = new SparseIntArray(2);
        sparseIntArray2.put(0, 2);
        sparseIntArray2.put(2, 0);
        this.Z = sparseIntArray2;
    }
}
