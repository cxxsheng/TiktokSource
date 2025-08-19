package com.bytedance.creativex.camerakit.camera.recorder.bizapi;

import X.C0RJ3;
import X.C1760590vo6;
import X.C1762230vqk;
import X.C1763190vsI;
import X.C1764300vu5;
import X.C1764310vu6;
import X.C1764350vuA;
import X.C1764370vuC;
import X.C1764490vuO;
import X.C1764600vuZ;
import X.C498080JYl;
import X.C704220Rd3;
import X.C705580RfF;
import X.InterfaceC1763540vsr;
import X.InterfaceC1764440vuJ;
import X.InterfaceC1764450vuK;
import X.InterfaceC1764460vuL;
import X.InterfaceC1767010vyS;
import X.InterfaceC688790QtG;
import X.InterfaceC694090R4i;
import X.InterfaceC699930RQu;
import com.bytedance.creativex.camerakit.camera.recorder.VERecordPreInitManager;
import com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.vesdk.IVERecorderBusiness;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VEInfo;
import com.ss.android.vesdk.VERenderCallbackSettings;
import com.ss.android.vesdk.constants.VEDurationType;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.ALambdaS1002S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class BizApiRecorderCallbackRegistry implements IRecorderCallbackRegistry {
    public final IVERecorderBusiness LIZ;
    public final InterfaceC1764460vuL LIZIZ;
    public final Function0<ICameraController> LIZJ;
    public final Function0<InterfaceC1764450vuK> LIZLLL;
    public final C498080JYl LJ;
    public InterfaceC1767010vyS LJFF;
    public Function1<? super Integer, Unit> LJI;
    public final Lazy LJII;
    public final CopyOnWriteArraySet<Function3<Integer, Integer, String, Unit>> LJIIIIZZ;
    public final Function3<Integer, Integer, String, Unit> LJIIIZ;
    public final C1764310vu6 LJIIJ;
    public final C1764300vu5 LJIIJJI;
    public final C1762230vqk LJIIL;
    public final Map<Function1<Long, Unit>, C1760590vo6> LJIILIIL;

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry
    public final int getFPS() {
        return this.LJ.a;
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry
    public final void LIZJ() {
        C1764310vu6 c1764310vu6 = this.LJIIJ;
        c1764310vu6.b.clear();
        c1764310vu6.a.removeCommonCallBack(c1764310vu6);
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry
    public final void LJI() {
        C1764300vu5 c1764300vu5 = this.LJIIJJI;
        c1764300vu5.b.clear();
        c1764300vu5.a.removeCommonCallBack(c1764300vu5);
    }

    public final CopyOnWriteArrayList<InterfaceC1764440vuJ> LJIIJJI() {
        return (CopyOnWriteArrayList) this.LJII.getValue();
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry
    public final void LIZIZ() {
        C1764350vuA c1764350vuA = new C1764350vuA(this);
        VERecordPreInitManager vERecordPreInitManager = VERecordPreInitManager.LIZ;
        if (VERecordPreInitManager.LIZJ()) {
            C1764490vuO c1764490vuO = VERecordPreInitManager.LIZIZ;
            if (c1764490vuO != null) {
                C1764370vuC c1764370vuC = (C1764370vuC) c1764490vuO.LJFF.getValue();
                synchronized (c1764370vuC) {
                    C705580RfF.LIZ.LIZ("VERecordPreInitManager setRealCommonCallBack");
                    c1764370vuC.LIZ(c1764350vuA);
                    c1764370vuC.b = c1764350vuA;
                }
                return;
            }
            return;
        }
        this.LIZ.addCommonCallBack(c1764350vuA);
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry
    public final void setControllerCallback(InterfaceC1767010vyS interfaceC1767010vyS) {
        this.LJFF = interfaceC1767010vyS;
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry
    public final void LJIIJ(Function1<? super Integer, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJI = callback;
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry
    public final void LIZLLL(C1764600vuZ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJIIJJI().remove(listener);
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry
    public final void unRegisterExternalOnInfoCallback(Function3<? super Integer, ? super Integer, ? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJIIIIZZ.remove(callback);
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry
    public final void LJII(InterfaceC688790QtG callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1764310vu6 c1764310vu6 = this.LJIIJ;
        c1764310vu6.getClass();
        c1764310vu6.b.remove(callback);
        if (c1764310vu6.b.isEmpty()) {
            c1764310vu6.a.removeCommonCallBack(c1764310vu6);
        }
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry
    public final void LJIIIIZZ(InterfaceC688790QtG callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1764310vu6 c1764310vu6 = this.LJIIJ;
        c1764310vu6.getClass();
        if (c1764310vu6.b.isEmpty()) {
            c1764310vu6.a.addCommonCallBack(c1764310vu6);
        }
        c1764310vu6.b.add(callback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry
    public final void addOnProgressUpdateCallback(final Function1<? super Long, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        final IVERecorderBusiness iVERecorderBusiness = this.LIZ;
        InterfaceC694090R4i interfaceC694090R4i = new InterfaceC694090R4i(iVERecorderBusiness, callback) { // from class: X.0vo6
            public final IVERecorderBusiness LIZ;
            public final Function1<Long, Unit> LIZIZ;

            @Override // com.ss.android.vesdk.VECommonCallback
            public final /* synthetic */ void onCallBackForTrack(int i, int i2, float f, long j) {
                VECommonCallback.CC.$default$onCallBackForTrack(this, i, i2, f, j);
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(iVERecorderBusiness, "recBizApi");
                Intrinsics.checkNotNullParameter(callback, "callback");
                this.LIZ = iVERecorderBusiness;
                this.LIZIZ = callback;
            }

            @Override // com.ss.android.vesdk.VECommonCallback
            public final void onCallback(int i, int i2, float f, String str) {
                if (i != VEInfo.TE_RECORD_INFO_RECORDING_TIMESTAMP) {
                    return;
                }
                this.LIZIZ.invoke(Long.valueOf(this.LIZ.getRecordControl().LJIIL(VEDurationType.LATEST_SEGMENT_WITH_SPEED) / 1000));
            }
        };
        this.LJIILIIL.put(callback, interfaceC694090R4i);
        LJIIIZ(interfaceC694090R4i);
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry
    public final void registerExternalOnInfoCallback(Function3<? super Integer, ? super Integer, ? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!this.LJIIIIZZ.contains(callback)) {
            this.LJIIIIZZ.add(callback);
        }
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry
    public final void LIZ(InterfaceC1764440vuJ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEListener: CameraKit & VEBusinessApi, addNativeInitListener,listener=");
        sb.append(listener);
        sb.append(", nativeInitState=");
        sb.append((Object) null);
        c705580RfF.LIZ(StringBuilderCache.release(sb));
        if (!LJIIJJI().contains(listener)) {
            LJIIJJI().add(listener);
        }
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry
    public final void LJ(InterfaceC1763540vsr listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1762230vqk c1762230vqk = this.LJIIL;
        c1762230vqk.getClass();
        synchronized (c1762230vqk) {
            if (c1762230vqk.LIZJ.isEmpty()) {
                C1763190vsI c1763190vsI = new C1763190vsI();
                VEFrame.ETEPixelFormat eTEPixelFormat = VEFrame.ETEPixelFormat.TEPixFmt_OpenGL_RGBA8;
                VERenderCallbackSettings vERenderCallbackSettings = c1763190vsI.LIZ;
                vERenderCallbackSettings.LIZIZ = eTEPixelFormat;
                vERenderCallbackSettings.LIZ = true;
                c1762230vqk.LIZ.getPreviewControl().LJJJLZIJ(vERenderCallbackSettings, c1762230vqk);
            }
            if (!c1762230vqk.LIZJ.contains(listener)) {
                c1762230vqk.LIZJ.add(listener);
            }
        }
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry
    public final void LJFF(C704220Rd3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1762230vqk c1762230vqk = this.LJIIL;
        c1762230vqk.getClass();
        synchronized (c1762230vqk) {
            if (!c1762230vqk.LIZJ.contains(listener)) {
                return;
            }
            c1762230vqk.LIZJ.remove(listener);
            if (c1762230vqk.LIZJ.isEmpty()) {
                c1762230vqk.LIZ.getPreviewControl().LJJJLZIJ(null, null);
            }
        }
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry
    public final void LJIIIZ(InterfaceC694090R4i listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1764300vu5 c1764300vu5 = this.LJIIJJI;
        c1764300vu5.getClass();
        if (c1764300vu5.b.isEmpty()) {
            c1764300vu5.a.addCommonCallBack(c1764300vu5);
        }
        if (!c1764300vu5.b.contains(listener)) {
            c1764300vu5.b.add(listener);
        }
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry
    public final void removeOnProgressUpdateCallback(Function1<? super Long, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Object obj = ((LinkedHashMap) this.LJIILIIL).get(callback);
        if (obj != null) {
            C1764300vu5 c1764300vu5 = this.LJIIJJI;
            c1764300vu5.getClass();
            c1764300vu5.b.remove(obj);
            if (c1764300vu5.b.isEmpty()) {
                c1764300vu5.a.removeCommonCallBack(c1764300vu5);
            }
        }
    }

    public final void LJIIL(int i, int i2, String str) {
        InterfaceC1767010vyS interfaceC1767010vyS;
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEListener: veOnInfo, infoType=");
        sb.append(i);
        sb.append(", ext=");
        sb.append(i2);
        sb.append(", msg=");
        sb.append(str);
        sb.append(", nativeInitState=");
        sb.append((Object) null);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        if (i != 1000) {
            if (i != 1001) {
                if (i == 1040) {
                    C0RJ3.LIZ = Integer.valueOf(i2);
                } else if (i == 1041) {
                    C0RJ3.LIZIZ = Integer.valueOf(i2);
                }
                this.LJIIIZ.invoke(Integer.valueOf(i), Integer.valueOf(i2), str);
            }
            this.LIZLLL.invoke().LJIIIZ();
        } else if (this.LIZIZ.LJIIJ()) {
            return;
        } else {
            this.LIZLLL.invoke().LIZ();
        }
        if (i == VEInfo.TE_INFO_PREVIEW_FIRST_FRAME_SCREEN && (interfaceC1767010vyS = this.LJFF) != null) {
            interfaceC1767010vyS.LJI();
        }
        this.LJIIIZ.invoke(Integer.valueOf(i), Integer.valueOf(i2), str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BizApiRecorderCallbackRegistry(IVERecorderBusiness recBizApi, InterfaceC1764460vuL recorderContext, Function0<? extends ICameraController> cameraControllerProvider, Function0<? extends InterfaceC1764450vuK> renderPipelineProvider) {
        Intrinsics.checkNotNullParameter(recBizApi, "recBizApi");
        Intrinsics.checkNotNullParameter(recorderContext, "recorderContext");
        Intrinsics.checkNotNullParameter(cameraControllerProvider, "cameraControllerProvider");
        Intrinsics.checkNotNullParameter(renderPipelineProvider, "renderPipelineProvider");
        this.LIZ = recBizApi;
        this.LIZIZ = recorderContext;
        this.LIZJ = cameraControllerProvider;
        this.LIZLLL = renderPipelineProvider;
        C498080JYl c498080JYl = new C498080JYl();
        this.LJ = c498080JYl;
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(49));
        CopyOnWriteArraySet<Function3<Integer, Integer, String, Unit>> copyOnWriteArraySet = new CopyOnWriteArraySet<>();
        copyOnWriteArraySet.add(c498080JYl);
        this.LJIIIIZZ = copyOnWriteArraySet;
        this.LJIIIZ = new ALambdaS1002S0100000_15(this, 18);
        this.LJIIJ = new C1764310vu6(recBizApi);
        this.LJIIJJI = new C1764300vu5(recBizApi);
        this.LJIIL = new C1762230vqk(recBizApi, cameraControllerProvider);
        this.LJIILIIL = new LinkedHashMap();
    }
}
