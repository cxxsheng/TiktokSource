package com.bytedance.creativex.camerakit.camera.session.recorder.impl;

import X.AbstractC1764420vuH;
import X.C1760600vo7;
import X.C1762830vri;
import X.C1764270vu2;
import X.C1764290vu4;
import X.C1764340vu9;
import X.C1764360vuB;
import X.C1764380vuD;
import X.C1764400vuF;
import X.C1764410vuG;
import X.C1764430vuI;
import X.C1764480vuN;
import X.C1764600vuZ;
import X.C1988907jw;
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
import android.opengl.EGLContext;
import com.bytedance.creativex.camerakit.camera.recorder.VERecordPreInitManager;
import com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.vesdk.TERecorder;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VEInfo;
import com.ss.android.vesdk.VERecorder;
import java.util.Iterator;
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
import kotlin.jvm.internal.ALambdaS1020S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class VERecorderCallbackRegistry implements IRecorderCallbackRegistry {
    public final VERecorder LIZ;
    public final InterfaceC1764460vuL LIZIZ;
    public final Function0<Boolean> LIZJ;
    public final Function0<ICameraController> LIZLLL;
    public final Function0<InterfaceC1764450vuK> LJ;
    public final C498080JYl LJFF;
    public InterfaceC1767010vyS LJI;
    public Function1<? super Integer, Unit> LJII;
    public final Lazy LJIIIIZZ;
    public final CopyOnWriteArraySet<Function3<Integer, Integer, String, Unit>> LJIIIZ;
    public final Function3<Integer, Integer, String, Unit> LJIIJ;
    public C1764400vuF LJIIJJI;
    public final C1764340vu9 LJIIL;
    public final C1764270vu2 LJIILIIL;
    public final C1764290vu4 LJIILJJIL;
    public final C1762830vri LJIILL;
    public final Map<Function1<Long, Unit>, C1760600vo7> LJIILLIIL;

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry
    public final int getFPS() {
        return this.LJFF.a;
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry
    public final void LIZJ() {
        C1764270vu2 c1764270vu2 = this.LJIILIIL;
        c1764270vu2.LIZJ.clear();
        c1764270vu2.LIZ.setCommonCallback(null);
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry
    public final void LJI() {
        C1764290vu4 c1764290vu4 = this.LJIILJJIL;
        c1764290vu4.LIZJ.clear();
        c1764290vu4.LIZ.LIZIZ.setOnInfoListener(null);
    }

    public final CopyOnWriteArrayList<InterfaceC1764440vuJ> LJIIJJI() {
        return (CopyOnWriteArrayList) this.LJIIIIZZ.getValue();
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry
    public final void LIZIZ() {
        if (C1764430vuI.LIZ(this.LIZIZ)) {
            VERecordPreInitManager vERecordPreInitManager = VERecordPreInitManager.LIZ;
            C1764480vuN c1764480vuN = VERecordPreInitManager.LIZJ;
            if (c1764480vuN != null) {
                C1764340vu9 stateCallback = this.LJIIL;
                Intrinsics.checkNotNullParameter(stateCallback, "stateCallback");
                C1764360vuB c1764360vuB = (C1764360vuB) c1764480vuN.LJII.getValue();
                c1764360vuB.getClass();
                C705580RfF.LIZ.LIZ("VERecordPreInitManager setRealCommonCallBack");
                Iterator<AbstractC1764420vuH> it = c1764360vuB.LIZ.iterator();
                while (it.hasNext()) {
                    AbstractC1764420vuH next = it.next();
                    C705580RfF c705580RfF = C705580RfF.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("VERecordPreInitManager observer=");
                    sb.append(next);
                    sb.append(", replaySize=");
                    sb.append(c1764360vuB.LIZ.size());
                    c705580RfF.LIZ(StringBuilderCache.release(sb));
                    if (next instanceof C1764380vuD) {
                        C1764380vuD c1764380vuD = (C1764380vuD) next;
                        stateCallback.onInfo(c1764380vuD.LIZ, c1764380vuD.LIZIZ, c1764380vuD.LIZLLL);
                    } else if (next instanceof C1764410vuG) {
                        stateCallback.LIZIZ(((C1764410vuG) next).LIZ);
                    } else if (next instanceof C1764400vuF) {
                        C1764400vuF c1764400vuF = (C1764400vuF) next;
                        stateCallback.LIZJ(c1764400vuF.LIZ, c1764400vuF.LIZIZ);
                    } else if (next instanceof C1988907jw) {
                        next.getClass();
                        next.getClass();
                        stateCallback.LIZ(0, null);
                    }
                }
                c1764360vuB.LIZIZ = stateCallback;
                return;
            }
            return;
        }
        VERecorder vERecorder = this.LIZ;
        vERecorder.LIZIZ.addRecorderStateListener(this.LJIIL);
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry
    public final void setControllerCallback(InterfaceC1767010vyS interfaceC1767010vyS) {
        this.LJI = interfaceC1767010vyS;
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry
    public final void LJIIJ(Function1<? super Integer, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJII = callback;
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry
    public final void LIZLLL(C1764600vuZ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJIIJJI().remove(listener);
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry
    public final void unRegisterExternalOnInfoCallback(Function3<? super Integer, ? super Integer, ? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJIIIZ.remove(callback);
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry
    public final void LJII(InterfaceC688790QtG callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1764270vu2 c1764270vu2 = this.LJIILIIL;
        c1764270vu2.getClass();
        c1764270vu2.LIZJ.remove(callback);
        if (c1764270vu2.LIZJ.isEmpty()) {
            c1764270vu2.LIZ.setCommonCallback(null);
        }
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry
    public final void LJIIIIZZ(InterfaceC688790QtG callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1764270vu2 c1764270vu2 = this.LJIILIIL;
        c1764270vu2.getClass();
        if (c1764270vu2.LIZJ.isEmpty()) {
            c1764270vu2.LIZ.setCommonCallback(c1764270vu2);
        }
        c1764270vu2.LIZJ.add(callback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry
    public final void addOnProgressUpdateCallback(final Function1<? super Long, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        InterfaceC694090R4i interfaceC694090R4i = new InterfaceC694090R4i(callback) { // from class: X.0vo7
            public final Function1<Long, Unit> LIZ;

            @Override // com.ss.android.vesdk.VECommonCallback
            public final /* synthetic */ void onCallBackForTrack(int i, int i2, float f, long j) {
                VECommonCallback.CC.$default$onCallBackForTrack(this, i, i2, f, j);
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(callback, "callback");
                this.LIZ = callback;
            }

            @Override // com.ss.android.vesdk.VECommonCallback
            public final void onCallback(int i, int i2, float f, String str) {
                if (i != VEInfo.TE_RECORD_INFO_RECORDING_CLIP_TIMESTAMP) {
                    return;
                }
                this.LIZ.invoke(Long.valueOf((long) (f / 1000)));
            }
        };
        this.LJIILLIIL.put(callback, interfaceC694090R4i);
        LJIIIZ(interfaceC694090R4i);
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry
    public final void registerExternalOnInfoCallback(Function3<? super Integer, ? super Integer, ? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!this.LJIIIZ.contains(callback)) {
            this.LJIIIZ.add(callback);
        }
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry
    public final void LJ(InterfaceC1763540vsr listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        final C1762830vri c1762830vri = this.LJIILL;
        c1762830vri.getClass();
        synchronized (c1762830vri) {
            if (c1762830vri.LIZLLL.isEmpty()) {
                final VERecorder vERecorder = c1762830vri.LIZ;
                vERecorder.getClass();
                vERecorder.LIZIZ.setOnFrameAvailableListenerExt(new VERecorder.OnFrameAvailableListenerExt() { // from class: X.0vqp
                    @Override // com.ss.android.vesdk.VERecorder.OnFrameAvailableListenerExt
                    public final VERecorder.OnFrameAvailableListenerExt.Config config() {
                        VERecorder.OnFrameAvailableListenerExt.Config config = new VERecorder.OnFrameAvailableListenerExt.Config();
                        config.LIZ = VEFrame.ETEPixelFormat.TEPixFmt_OpenGL_RGBA8;
                        InterfaceC1762820vrh interfaceC1762820vrh = c1762830vri;
                        if (interfaceC1762820vrh != null) {
                            interfaceC1762820vrh.LIZ();
                            config.LIZIZ = VERecorder.OnFrameAvailableListenerExt.Config.ReqFrameStage.REQUEST_FRAME_STAGE_RENDERED;
                            return config;
                        }
                        config.LIZIZ = VERecorder.OnFrameAvailableListenerExt.Config.ReqFrameStage.REQUEST_FRAME_STAGE_SOURCE;
                        return config;
                    }

                    @Override // com.ss.android.vesdk.VERecorder.OnFrameAvailableListenerExt
                    public final void OnFrameAvailable(VEFrame vEFrame) {
                        long segmentFrameTimeUS;
                        if (c1762830vri == null) {
                            return;
                        }
                        if (vEFrame != null && vEFrame.getFormat() == VEFrame.ETEPixelFormat.TEPixFmt_OpenGL_RGBA8) {
                            VEFrame.TextureFrame textureFrame = (VEFrame.TextureFrame) vEFrame.getFrame();
                            InterfaceC1762820vrh interfaceC1762820vrh = c1762830vri;
                            EGLContext eGLContext = textureFrame.a;
                            int i = textureFrame.b;
                            int width = vEFrame.getWidth();
                            int height = vEFrame.getHeight();
                            long timeStamp = vEFrame.getTimeStamp();
                            TERecorder tERecorder = vERecorder.LIZIZ;
                            if (tERecorder != null) {
                                segmentFrameTimeUS = tERecorder.getSegmentFrameTimeUS();
                            } else {
                                segmentFrameTimeUS = 0;
                            }
                            interfaceC1762820vrh.LIZIZ(eGLContext, i, 10, width, height, timeStamp, segmentFrameTimeUS);
                            return;
                        }
                        c1762830vri.LIZIZ(null, 0, 10, 0, 0, 0L, 0L);
                    }
                });
            }
            if (!c1762830vri.LIZLLL.contains(listener)) {
                c1762830vri.LIZLLL.add(listener);
            }
        }
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry
    public final void LJFF(C704220Rd3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1762830vri c1762830vri = this.LJIILL;
        c1762830vri.getClass();
        synchronized (c1762830vri) {
            if (!c1762830vri.LIZLLL.contains(listener)) {
                return;
            }
            c1762830vri.LIZLLL.remove(listener);
            if (c1762830vri.LIZLLL.isEmpty()) {
                c1762830vri.LIZ.LIZIZ.setOnFrameAvailableListenerExt(null);
            }
        }
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry
    public final void LJIIIZ(InterfaceC694090R4i listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1764290vu4 c1764290vu4 = this.LJIILJJIL;
        c1764290vu4.getClass();
        if (c1764290vu4.LIZJ.isEmpty()) {
            c1764290vu4.LIZ.LIZIZ.setOnInfoListener(c1764290vu4);
        }
        if (!c1764290vu4.LIZJ.contains(listener)) {
            c1764290vu4.LIZJ.add(listener);
        }
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry
    public final void removeOnProgressUpdateCallback(Function1<? super Long, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Object obj = ((LinkedHashMap) this.LJIILLIIL).get(callback);
        if (obj != null) {
            C1764290vu4 c1764290vu4 = this.LJIILJJIL;
            c1764290vu4.getClass();
            c1764290vu4.LIZJ.remove(obj);
            if (c1764290vu4.LIZJ.isEmpty()) {
                c1764290vu4.LIZ.LIZIZ.setOnInfoListener(null);
            }
        }
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry
    public final void LIZ(InterfaceC1764440vuJ listener) {
        C1764400vuF c1764400vuF;
        Intrinsics.checkNotNullParameter(listener, "listener");
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEListener: CameraKit, addNativeInitListener,listener=");
        sb.append(listener);
        sb.append(", nativeInitState=");
        sb.append(this.LJIIJJI);
        c705580RfF.LIZ(StringBuilderCache.release(sb));
        if (!LJIIJJI().contains(listener)) {
            LJIIJJI().add(listener);
            if (SCreationConfig.LIZLLL() && (c1764400vuF = this.LJIIJJI) != null) {
                listener.LIZIZ(c1764400vuF.LIZ);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VERecorderCallbackRegistry(VERecorder actualRecorder, InterfaceC1764460vuL recorderContext, Function0<Boolean> interceptCallbacks, Function0<? extends ICameraController> cameraControllerProvider, Function0<? extends InterfaceC1764450vuK> renderPipelineProvider) {
        Intrinsics.checkNotNullParameter(actualRecorder, "actualRecorder");
        Intrinsics.checkNotNullParameter(recorderContext, "recorderContext");
        Intrinsics.checkNotNullParameter(interceptCallbacks, "interceptCallbacks");
        Intrinsics.checkNotNullParameter(cameraControllerProvider, "cameraControllerProvider");
        Intrinsics.checkNotNullParameter(renderPipelineProvider, "renderPipelineProvider");
        this.LIZ = actualRecorder;
        this.LIZIZ = recorderContext;
        this.LIZJ = interceptCallbacks;
        this.LIZLLL = cameraControllerProvider;
        this.LJ = renderPipelineProvider;
        C498080JYl c498080JYl = new C498080JYl();
        this.LJFF = c498080JYl;
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(51));
        CopyOnWriteArraySet<Function3<Integer, Integer, String, Unit>> copyOnWriteArraySet = new CopyOnWriteArraySet<>();
        copyOnWriteArraySet.add(c498080JYl);
        this.LJIIIZ = copyOnWriteArraySet;
        this.LJIIJ = new ALambdaS1020S0100000_35(this, 0);
        this.LJIIL = new C1764340vu9(this);
        this.LJIILIIL = new C1764270vu2(actualRecorder, interceptCallbacks);
        this.LJIILJJIL = new C1764290vu4(actualRecorder, interceptCallbacks);
        this.LJIILL = new C1762830vri(actualRecorder, interceptCallbacks, cameraControllerProvider);
        this.LJIILLIIL = new LinkedHashMap();
    }
}
