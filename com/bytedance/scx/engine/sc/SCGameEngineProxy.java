package com.bytedance.scx.engine.sc;

import X.C0IUQ;
import X.C12RT;
import X.C12S2;
import X.C12S3;
import X.C12S6;
import X.C12SD;
import X.C12SV;
import X.C12TX;
import X.C19762712Du;
import X.C19802412Tb;
import X.C405550FoU;
import X.InterfaceC1757820vjd;
import X.InterfaceC1775540wCD;
import X.SurfaceHolderCallbackC1759440vmF;
import Y.ATListenerS641S0100000_35;
import android.content.Context;
import android.net.LocalSocket;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.ipc.BdpIPC;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scx.constants.SCXError;
import com.bytedance.scx.core.CreateSCEngineData;
import com.bytedance.scx.core.ISCXGameProxy;
import com.bytedance.scx.core.SCXEventName;
import com.bytedance.scx.core.SCXMgr;
import com.bytedance.scx.engine.sc.SCGameEngineProxy;
import com.bytedance.scx.engine.sc.ipc.SCXRenderProcessIpcProvider;
import com.bytedance.scx.engine.sc.ipc.impl.SequentialIPCMsgSender;
import com.bytedance.scx.utils.SCXMonitor;
import com.bytedance.scx.utils.ScxPool;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivity;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS262S0300000_39;
import kotlin.jvm.internal.ALambdaS972S0100000_35;
import kotlin.jvm.internal.ALambdaS976S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class SCGameEngineProxy extends ISCXGameProxy {
    public final CreateSCEngineData LIZLLL;
    public C12S3 LJ;
    public SurfaceView LJFF;
    public C12SD LJI;
    public SCXRenderProcessIpcProvider LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public C12TX LJIIJJI;
    public String LJIIL;
    public final SequentialIPCMsgSender LJIILIIL;
    public final C12S2 LJIILJJIL;
    public final SurfaceHolderCallbackC1759440vmF LJIILL;
    public final ATListenerS641S0100000_35 LJIILLIIL;

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final boolean LJIIJJI() {
        return true;
    }

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final SCXMgr.EngineType LJFF() {
        return SCXMgr.EngineType.SC;
    }

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final boolean LJIIIZ() {
        return this.LJIIJ;
    }

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final boolean LJIIJ() {
        return this.LJIIIZ;
    }

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final JSONObject LJ() {
        return new JSONObject();
    }

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final void LJIILIIL() {
        try {
            C19802412Tb.LIZ("SCGameEngineProxy", "onOrientationChanged");
            SCXRenderProcessIpcProvider sCXRenderProcessIpcProvider = this.LJII;
            if (sCXRenderProcessIpcProvider != null) {
                sCXRenderProcessIpcProvider.onOrientationChanged();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.scx.eng.sc.SCGameEngineProxy", "oori2cha1", "java/lang/Exception", ProfileManager.VERSION);
            C19802412Tb.LIZJ("SCGameEngineProxy", "onOrientationChanged", e);
        }
    }

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final void LJJII() {
        try {
            SCXRenderProcessIpcProvider sCXRenderProcessIpcProvider = this.LJII;
            if (sCXRenderProcessIpcProvider != null) {
                sCXRenderProcessIpcProvider.stopRecording();
            }
            this.LJIIIZ = false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.scx.eng.sc.SCGameEngineProxy", "stopRecording", "java/lang/Exception", ProfileManager.VERSION);
            C19802412Tb.LIZJ("SCGameEngineProxy", "stopRecording", e);
        }
    }

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final void LJJIII() {
        C19802412Tb.LIZ("SCGameEngineProxy", "useFakeSurface");
        try {
            SCXRenderProcessIpcProvider sCXRenderProcessIpcProvider = this.LJII;
            if (sCXRenderProcessIpcProvider != null) {
                sCXRenderProcessIpcProvider.useFakeSurface();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.scx.eng.sc.SCGameEngineProxy", "useFakeSurface", "java/lang/Exception", ProfileManager.VERSION);
            C19802412Tb.LIZJ("SCGameEngineProxy", "useFakeSurface", e);
        }
    }

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final void LJJIIJ() {
        C19802412Tb.LIZ("SCGameEngineProxy", "useRealSurface");
        try {
            SCXRenderProcessIpcProvider sCXRenderProcessIpcProvider = this.LJII;
            if (sCXRenderProcessIpcProvider != null) {
                sCXRenderProcessIpcProvider.useRealSurface();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.scx.eng.sc.SCGameEngineProxy", "useRealSurface", "java/lang/Exception", ProfileManager.VERSION);
            C19802412Tb.LIZJ("SCGameEngineProxy", "useRealSurface", e);
        }
    }

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final JSONObject LIZLLL() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("engine_type", "sc");
        jSONObject.put("engine_state", this.LIZ.name());
        jSONObject.put("engine_data", GsonUtil.toJson(this.LIZLLL));
        return jSONObject;
    }

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final void LJIIL() {
        C19802412Tb.LIZ("VBridgeMessenger", "onMessageServerReady");
        C12TX c12tx = this.LJIIJJI;
        if (c12tx != null) {
            c12tx.LIZLLL();
        }
        String str = this.LJIIL;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMsgAddress");
            str = null;
        }
        C12TX c12tx2 = new C12TX(str, new ALambdaS976S0100000_39(this, 45));
        this.LJIIJJI = c12tx2;
        ThreadMethodProxy.setName(c12tx2, "VBridgeMessenger-Client");
        c12tx2.w = new LocalSocket();
        ThreadMethodProxy.start(c12tx2);
    }

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final void LJIIZILJ() {
        C19802412Tb.LIZ("SCGameEngineProxy", "releaseUI");
        SurfaceView surfaceView = this.LJFF;
        if (surfaceView != null) {
            SurfaceHolder holder = surfaceView.getHolder();
            if (holder != null) {
                holder.removeCallback(this.LJIILL);
            }
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(surfaceView, null);
            this.LJFF = null;
        }
        C12SD c12sd = this.LJI;
        if (c12sd != null) {
            ScxPool.LIZIZ(new C12S6(c12sd));
            this.LJI = null;
        }
    }

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final void LJIILJJIL() {
        C19802412Tb.LIZ("SCGameEngineProxy", "pause, mState:" + this.LIZ.name());
        if (LJIILLIIL()) {
            try {
                SCXRenderProcessIpcProvider sCXRenderProcessIpcProvider = this.LJII;
                if (sCXRenderProcessIpcProvider != null) {
                    sCXRenderProcessIpcProvider.pause();
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.scx.eng.sc.SCGameEngineProxy", "pau", "java/lang/Exception", ProfileManager.VERSION);
                C19802412Tb.LIZJ("SCGameEngineProxy", "pause", e);
                return;
            }
        }
        C19802412Tb.LIZIZ("SCGameEngineProxy", "pause abort, state:" + this.LIZ + " not valid");
    }

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final void LJIILL() {
        if (this.LIZ == ISCXGameProxy.State.INITIALIZED) {
            LJIL(ISCXGameProxy.State.PRELOADING);
            C19802412Tb.LIZ("SCGameEngineProxy", "preload engineData-->" + this.LIZLLL + ", mRenderIpcProvider-->" + this.LJII);
            try {
                SCXRenderProcessIpcProvider sCXRenderProcessIpcProvider = this.LJII;
                if (sCXRenderProcessIpcProvider != null) {
                    sCXRenderProcessIpcProvider.preloadGame(this.LIZLLL);
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.scx.eng.sc.SCGameEngineProxy", "pre", "java/lang/Exception", ProfileManager.VERSION);
                C19802412Tb.LIZJ("SCGameEngineProxy", "preloadGame", e);
                return;
            }
        }
        C19802412Tb.LIZIZ("SCGameEngineProxy", "preload abort, state:" + this.LIZ);
    }

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final void LJIJ() {
        C19802412Tb.LIZ("SCGameEngineProxy", "resume, mState:" + this.LIZ.name());
        if (LJIILLIIL()) {
            try {
                SCXRenderProcessIpcProvider sCXRenderProcessIpcProvider = this.LJII;
                if (sCXRenderProcessIpcProvider != null) {
                    sCXRenderProcessIpcProvider.resume();
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.scx.eng.sc.SCGameEngineProxy", "res3", "java/lang/Exception", ProfileManager.VERSION);
                C19802412Tb.LIZJ("SCGameEngineProxy", "resume", e);
                return;
            }
        }
        C19802412Tb.LIZIZ("SCGameEngineProxy", "resume abort, state:" + this.LIZ + " not valid");
    }

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final void LJJI() {
        if (this.LIZ != ISCXGameProxy.State.INITIALIZED && this.LIZ != ISCXGameProxy.State.PRELOADED) {
            C19802412Tb.LIZIZ("SCGameEngineProxy", "start abort, state:" + this.LIZ + " not valid");
            return;
        }
        try {
            SCXRenderProcessIpcProvider sCXRenderProcessIpcProvider = this.LJII;
            if (sCXRenderProcessIpcProvider == null) {
                return;
            }
            sCXRenderProcessIpcProvider.start(this.LIZLLL);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.scx.eng.sc.SCGameEngineProxy", "st", "java/lang/Exception", ProfileManager.VERSION);
            C19802412Tb.LIZJ("SCGameEngineProxy", "start", e);
        }
    }

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final void LIZJ() {
        C19802412Tb.LIZ("SCGameEngineProxy", "exit, state:" + this.LIZ);
        if (this.LIZ != ISCXGameProxy.State.RELEASED && this.LIZ != ISCXGameProxy.State.RELEASING) {
            try {
                SCXRenderProcessIpcProvider sCXRenderProcessIpcProvider = this.LJII;
                if (sCXRenderProcessIpcProvider != null) {
                    sCXRenderProcessIpcProvider.stop();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.scx.eng.sc.SCGameEngineProxy", "exit$scx_basic_release", "java/lang/Exception", ProfileManager.VERSION);
                C19802412Tb.LIZJ("SCGameEngineProxy", "stop", e);
            }
            LJIL(ISCXGameProxy.State.RELEASING);
            LJIIZILJ();
            C12S3 c12s3 = this.LJ;
            if (c12s3 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release processName-->");
                String str = c12s3.LIZIZ;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("processName");
                    str = null;
                }
                sb.append(str);
                C19802412Tb.LIZIZ("SCXProcessInfo", StringBuilderCache.release(sb));
                Context context = c12s3.LIZ;
                String str2 = c12s3.LIZIZ;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("processName");
                    str2 = null;
                }
                int pidFromProcessName = ProcessUtil.getPidFromProcessName(context, str2);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("release pid-->");
                sb2.append(pidFromProcessName);
                C19802412Tb.LIZIZ("SCXProcessInfo", StringBuilderCache.release(sb2));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(pidFromProcessName);
            }
            this.LJ = null;
            this.LJII = null;
            return;
        }
        C19802412Tb.LIZIZ("SCGameEngineProxy", "exit abort, state:" + this.LIZ + " not valid");
    }

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final void LIZ(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        C19802412Tb.LIZ("SCGameEngineProxy", "attachNPTHUserData");
        SCXRenderProcessIpcProvider sCXRenderProcessIpcProvider = this.LJII;
        if (sCXRenderProcessIpcProvider != null) {
            sCXRenderProcessIpcProvider.attachNPTHUserData("Hamlet/Mars/LynxData", data);
        }
    }

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final void LJIJJLI(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAudioEnable:");
        sb.append(z);
        C19802412Tb.LIZ("SCGameEngineProxy", StringBuilderCache.release(sb));
        SCXRenderProcessIpcProvider sCXRenderProcessIpcProvider = this.LJII;
        if (sCXRenderProcessIpcProvider != null) {
            sCXRenderProcessIpcProvider.setAudioEnable(z);
        }
        this.LJIIJ = z;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.12S2] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0vmF] */
    public SCGameEngineProxy(CreateSCEngineData engineData) {
        Intrinsics.checkNotNullParameter(engineData, "engineData");
        this.LIZLLL = engineData;
        this.LJIIJ = true;
        this.LJIILIIL = new SequentialIPCMsgSender("MsgSender-Main", new ALambdaS972S0100000_35(this, 32));
        this.LJIILJJIL = new C12SV() { // from class: X.12S2
            @Override // X.C12SV
            public final void LIZ(C12S3 monitor) {
                Intrinsics.checkNotNullParameter(monitor, "monitor");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("processStatusListener onDied -->");
                sb.append(this.LIZ.LIZ);
                C19802412Tb.LIZ("SCGameEngineProxy", StringBuilderCache.release(sb));
                if (this.LIZ.LIZ == ISCXGameProxy.State.RELEASING) {
                    this.LIZ.LIZIZ(SCXEventName.UNITY_PROCESS_KILLED, null);
                    this.LIZ.LJIL(ISCXGameProxy.State.RELEASED);
                } else {
                    this.LIZ.LIZIZ(SCXEventName.UNITY_PROCESS_DIED, null);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("process onDied abnormal, state:");
                    sb2.append(this.LIZ.LIZ);
                    SCXMonitor.LIZ("ProcessDied", StringBuilderCache.release(sb2));
                    SCGameEngineProxy sCGameEngineProxy = this.LIZ;
                    SCXError.Companion.getClass();
                    sCGameEngineProxy.LJII(SCXError.ErrScProcessDieError);
                }
                C12TX c12tx = this.LIZ.LJIIJJI;
                if (c12tx != null) {
                    c12tx.LIZLLL();
                }
                this.LIZ.LJIIJJI = null;
            }

            @Override // X.C12SV
            public final void LIZIZ(C12S3 monitor) {
                SCXRenderProcessIpcProvider sCXRenderProcessIpcProvider;
                Intrinsics.checkNotNullParameter(monitor, "monitor");
                C19802412Tb.LIZ("SCGameEngineProxy", "processStatusListener onAlive");
                String str = null;
                C405550FoU.LIZJ("start_sc_process", null);
                try {
                    this.LIZ.LIZIZ(SCXEventName.UNITY_PROCESS_RUNNING, null);
                    SCGameEngineProxy sCGameEngineProxy = this.LIZ;
                    C12S3 c12s3 = sCGameEngineProxy.LJ;
                    if (c12s3 != null) {
                        BdpIPC bdpIPCLIZIZ = c12s3.LIZLLL;
                        if (bdpIPCLIZIZ == null) {
                            synchronized (c12s3.LJ) {
                                bdpIPCLIZIZ = c12s3.LIZLLL;
                                if (bdpIPCLIZIZ == null) {
                                    bdpIPCLIZIZ = c12s3.LIZIZ();
                                }
                            }
                        }
                        sCXRenderProcessIpcProvider = (SCXRenderProcessIpcProvider) bdpIPCLIZIZ.create(SCXRenderProcessIpcProvider.class);
                    } else {
                        sCXRenderProcessIpcProvider = null;
                    }
                    sCGameEngineProxy.LJII = sCXRenderProcessIpcProvider;
                    SCGameEngineProxy sCGameEngineProxy2 = this.LIZ;
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    sCGameEngineProxy2.LJIIL = string;
                    SCGameEngineProxy sCGameEngineProxy3 = this.LIZ;
                    SCXRenderProcessIpcProvider sCXRenderProcessIpcProvider2 = sCGameEngineProxy3.LJII;
                    if (sCXRenderProcessIpcProvider2 != null) {
                        String str2 = sCGameEngineProxy3.LIZIZ;
                        CreateSCEngineData createSCEngineData = sCGameEngineProxy3.LIZLLL;
                        String str3 = sCGameEngineProxy3.LJIIL;
                        if (str3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mMsgAddress");
                        } else {
                            str = str3;
                        }
                        sCXRenderProcessIpcProvider2.createUnityEnv(str2, createSCEngineData, str);
                    }
                    this.LIZ.LJIIIIZZ = C1233320i5f.LIZ().getBoolean("first_launch", true);
                    if (this.LIZ.LJIIIIZZ) {
                        C1233320i5f.LIZ().storeBoolean("first_launch", false);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.scx.eng.sc.SCGameEngineProxy$processStatusListener$1", "onAlive", "java/lang/Exception", ProfileManager.VERSION);
                    SCXMonitor.LIZIZ("HandleProcessAlive", e);
                    C19802412Tb.LIZJ("SCGameEngineProxy", "onAlive", e);
                }
            }
        };
        this.LJIILL = new SurfaceHolder.Callback() { // from class: X.0vmF
            public AsyncContext _async_context;

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceDestroyed(SurfaceHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("surfaceDestroyed surfaceView--->");
                sb.append(holder.getSurface());
                C19802412Tb.LIZ("SCGameEngineProxy", StringBuilderCache.release(sb));
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceCreated(SurfaceHolder holder) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("surfaceCreated surfaceView--->");
                    sb.append(holder.getSurface());
                    C19802412Tb.LIZ("SCGameEngineProxy", StringBuilderCache.release(sb));
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceChanged(SurfaceHolder holder, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                C19802412Tb.LIZ("SCGameEngineProxy", "surfaceChanged surfaceView--->" + holder.getSurface());
                try {
                    SCXRenderProcessIpcProvider sCXRenderProcessIpcProvider = this.a.LJII;
                    if (sCXRenderProcessIpcProvider != null) {
                        sCXRenderProcessIpcProvider.bindSurface(holder.getSurface(), i2, i3);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.scx.eng.sc.SCGameEngineProxy$surfaceCallback$1", "surcha1", "java/lang/Exception", ProfileManager.VERSION);
                    C19802412Tb.LIZJ("SCGameEngineProxy", "bindSurface", e);
                }
            }
        };
        this.LJIILLIIL = new ATListenerS641S0100000_35(this, 5);
    }

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final void LJIJJ(JSONObject msg) {
        C12TX c12tx;
        Intrinsics.checkNotNullParameter(msg, "msg");
        C12TX c12tx2 = this.LJIIJJI;
        if (c12tx2 != null && c12tx2.LJI() && (c12tx = this.LJIIJJI) != null) {
            AFLambdaS397S0000000_39 aFLambdaS397S0000000_39 = AFLambdaS397S0000000_39.get$arr$(191);
            c12tx.LJII();
            TransmitHandler transmitHandler = c12tx.D;
            if (transmitHandler != null) {
                transmitHandler.post(new C0IUQ(c12tx, msg, 2, aFLambdaS397S0000000_39));
            }
        }
    }

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final View LJI(WorldActivity worldActivity) {
        if (this.LJFF == null) {
            if (!LJIILLIIL()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("state:");
                sb.append(this.LIZ);
                sb.append(" not valid");
                SCXMonitor.LIZ("SC_getGameView", StringBuilderCache.release(sb));
                return null;
            }
            if (worldActivity == null) {
                return null;
            }
            SurfaceView surfaceView = new SurfaceView(worldActivity);
            SurfaceHolder holder = surfaceView.getHolder();
            SurfaceHolderCallbackC1759440vmF surfaceHolderCallbackC1759440vmF = this.LJIILL;
            if (surfaceHolderCallbackC1759440vmF != null) {
                CallbackContextCarrier.captureAndSet(surfaceHolderCallbackC1759440vmF);
            }
            holder.addCallback(surfaceHolderCallbackC1759440vmF);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(surfaceView, this.LJIILLIIL);
            this.LJFF = surfaceView;
        }
        SurfaceView surfaceView2 = this.LJFF;
        Intrinsics.checkNotNull(surfaceView2);
        return surfaceView2;
    }

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final void LJIIIIZZ(WorldActivity worldActivity) {
        ISCXGameProxy.State state = this.LIZ;
        ISCXGameProxy.State state2 = ISCXGameProxy.State.INITIALIZING;
        if (state.compareTo(state2) >= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init abort, state:");
            sb.append(this.LIZ);
            C19802412Tb.LIZIZ("SCGameEngineProxy", StringBuilderCache.release(sb));
            return;
        }
        LJIL(state2);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("init, engineData:");
        sb2.append(this.LIZLLL);
        C19802412Tb.LIZ("SCGameEngineProxy", StringBuilderCache.release(sb2));
        C405550FoU.LJ("start_sc_process", null);
        C12S3 c12s3 = new C12S3(this.LIZLLL.getServiceInfo());
        C12S2 listener = this.LJIILJJIL;
        Intrinsics.checkNotNullParameter(listener, "listener");
        c12s3.LJFF.add(listener);
        c12s3.LIZIZ();
        this.LJ = c12s3;
    }

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final void LJIJI(JSONObject msg, C12RT c12rt) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        int i = C12TX.E;
        C12TX c12tx = this.LJIIJJI;
        if (c12tx != null && c12tx.LJI()) {
            C12TX c12tx2 = this.LJIIJJI;
            if (c12tx2 != null) {
                ALambdaS262S0300000_39 aLambdaS262S0300000_39 = new ALambdaS262S0300000_39(this, msg, c12rt, 24);
                c12tx2.LJII();
                TransmitHandler transmitHandler = c12tx2.D;
                if (transmitHandler != null) {
                    transmitHandler.post(new C0IUQ(c12tx2, msg, 1, aLambdaS262S0300000_39));
                    return;
                }
                return;
            }
            return;
        }
        this.LJIILIIL.LIZIZ(msg);
        c12rt.onSendResult(true, 0, "", "");
    }

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final void LJJ(final C19762712Du c19762712Du, String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        try {
            SCXRenderProcessIpcProvider sCXRenderProcessIpcProvider = this.LJII;
            if (sCXRenderProcessIpcProvider != null) {
                sCXRenderProcessIpcProvider.snapshot(filePath, new IpcBaseCallback<JSONObject>() { // from class: com.bytedance.scx.engine.sc.SCGameEngineProxy$snapshot$1
                    @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                    public void onResponse(int i, String str, final JSONObject jSONObject) {
                        if (i == 0) {
                            Lazy lazy = ScxPool.LIZ;
                            final InterfaceC1757820vjd interfaceC1757820vjd = c19762712Du;
                            ScxPool.LIZIZ(new Runnable() { // from class: X.0HRE
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    boolean zOptBoolean;
                                    int iOptInt;
                                    String strOptString;
                                    InterfaceC1757820vjd interfaceC1757820vjd2 = interfaceC1757820vjd;
                                    if (interfaceC1757820vjd2 != null) {
                                        JSONObject jSONObject2 = jSONObject;
                                        int iOptInt2 = 0;
                                        if (jSONObject2 != null) {
                                            zOptBoolean = jSONObject2.optBoolean("success");
                                        } else {
                                            zOptBoolean = false;
                                        }
                                        JSONObject jSONObject3 = jSONObject;
                                        if (jSONObject3 != null) {
                                            iOptInt = jSONObject3.optInt("width");
                                        } else {
                                            iOptInt = 0;
                                        }
                                        JSONObject jSONObject4 = jSONObject;
                                        if (jSONObject4 != null) {
                                            iOptInt2 = jSONObject4.optInt("height");
                                        }
                                        JSONObject jSONObject5 = jSONObject;
                                        if (jSONObject5 != null) {
                                            strOptString = jSONObject5.optString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
                                        } else {
                                            strOptString = null;
                                        }
                                        interfaceC1757820vjd2.LIZ(iOptInt, iOptInt2, strOptString, zOptBoolean);
                                    }
                                }
                            });
                        }
                    }
                });
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.scx.eng.sc.SCGameEngineProxy", "snapshot", "java/lang/Exception", ProfileManager.VERSION);
            C19802412Tb.LIZJ("SCGameEngineProxy", "snapshot", e);
        }
    }

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final void LJJIFFI(boolean z, String filePath, final InterfaceC1775540wCD interfaceC1775540wCD) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        try {
            SCXRenderProcessIpcProvider sCXRenderProcessIpcProvider = this.LJII;
            if (sCXRenderProcessIpcProvider != null) {
                sCXRenderProcessIpcProvider.startRecording(z, filePath, new IpcBaseCallback<JSONObject>() { // from class: com.bytedance.scx.engine.sc.SCGameEngineProxy$startRecording$1
                    @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                    public void onResponse(int i, String str, final JSONObject jSONObject) {
                        if (i == 0) {
                            Lazy lazy = ScxPool.LIZ;
                            final InterfaceC1775540wCD interfaceC1775540wCD2 = interfaceC1775540wCD;
                            final SCGameEngineProxy sCGameEngineProxy = this;
                            ScxPool.LIZIZ(new Runnable() { // from class: X.0wCC
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    int iOptInt;
                                    String strOptString;
                                    String strOptString2;
                                    String strOptString3;
                                    String strOptString4;
                                    Integer numValueOf;
                                    JSONObject jSONObject2 = jSONObject;
                                    if (jSONObject2 != null) {
                                        iOptInt = jSONObject2.optInt("type");
                                    } else {
                                        iOptInt = -1;
                                    }
                                    JSONObject jSONObjectOptJSONObject = null;
                                    String strOptString5 = null;
                                    JSONObject jSONObjectOptJSONObject2 = null;
                                    if (iOptInt != 0) {
                                        if (iOptInt != 1) {
                                            if (iOptInt != 2) {
                                                if (iOptInt == 3) {
                                                    sCGameEngineProxy.LJIIIZ = false;
                                                    InterfaceC1775540wCD interfaceC1775540wCD3 = interfaceC1775540wCD2;
                                                    if (interfaceC1775540wCD3 != null) {
                                                        JSONObject jSONObject3 = jSONObject;
                                                        if (jSONObject3 != null) {
                                                            numValueOf = Integer.valueOf(jSONObject3.optInt("code"));
                                                        } else {
                                                            numValueOf = null;
                                                        }
                                                        JSONObject jSONObject4 = jSONObject;
                                                        if (jSONObject4 != null) {
                                                            strOptString5 = jSONObject4.optString("message");
                                                        }
                                                        interfaceC1775540wCD3.onRecordError(numValueOf, strOptString5);
                                                        return;
                                                    }
                                                    return;
                                                }
                                                return;
                                            }
                                            InterfaceC1775540wCD interfaceC1775540wCD4 = interfaceC1775540wCD2;
                                            if (interfaceC1775540wCD4 == null) {
                                                return;
                                            }
                                            JSONObject jSONObject5 = jSONObject;
                                            if (jSONObject5 != null) {
                                                strOptString3 = jSONObject5.optString("event");
                                            } else {
                                                strOptString3 = null;
                                            }
                                            JSONObject jSONObject6 = jSONObject;
                                            if (jSONObject6 != null) {
                                                strOptString4 = jSONObject6.optString("message");
                                            } else {
                                                strOptString4 = null;
                                            }
                                            JSONObject jSONObject7 = jSONObject;
                                            if (jSONObject7 != null) {
                                                jSONObjectOptJSONObject2 = jSONObject7.optJSONObject("data");
                                            }
                                            interfaceC1775540wCD4.onRecordEvent(strOptString3, strOptString4, jSONObjectOptJSONObject2);
                                            return;
                                        }
                                        InterfaceC1775540wCD interfaceC1775540wCD5 = interfaceC1775540wCD2;
                                        if (interfaceC1775540wCD5 == null) {
                                            return;
                                        }
                                        JSONObject jSONObject8 = jSONObject;
                                        if (jSONObject8 != null) {
                                            strOptString2 = jSONObject8.optString("filePath");
                                        } else {
                                            strOptString2 = null;
                                        }
                                        interfaceC1775540wCD5.onRecordResult(null, strOptString2);
                                        return;
                                    }
                                    InterfaceC1775540wCD interfaceC1775540wCD6 = interfaceC1775540wCD2;
                                    if (interfaceC1775540wCD6 == null) {
                                        return;
                                    }
                                    JSONObject jSONObject9 = jSONObject;
                                    if (jSONObject9 != null) {
                                        strOptString = jSONObject9.optString("recorderType");
                                    } else {
                                        strOptString = null;
                                    }
                                    JSONObject jSONObject10 = jSONObject;
                                    if (jSONObject10 != null) {
                                        jSONObjectOptJSONObject = jSONObject10.optJSONObject("data");
                                    }
                                    interfaceC1775540wCD6.onRecordStart(strOptString, jSONObjectOptJSONObject);
                                }
                            });
                        }
                    }
                });
            }
            this.LJIIIZ = true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.scx.eng.sc.SCGameEngineProxy", "strec17", "java/lang/Exception", ProfileManager.VERSION);
            C19802412Tb.LIZJ("SCGameEngineProxy", "startRecording", e);
        }
    }
}
