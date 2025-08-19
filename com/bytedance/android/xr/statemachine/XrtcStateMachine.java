package com.bytedance.android.xr.statemachine;

import X.C1814230xCc;
import X.C1814430xCw;
import X.C1814930xDk;
import X.C1817500xHt;
import X.C1822560xQ3;
import X.InterfaceC1813980xCD;
import X.InterfaceC1814000xCF;
import X.RunnableC1813940xC9;
import com.bytedance.android.xr.ab.XrFixStateMachineBugExp;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.toast.ToastType;
import com.bytedance.android.xr.utils.toast.XrToast;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public abstract class XrtcStateMachine {
    public static final /* synthetic */ int LJII = 0;
    public final InterfaceC1813980xCD LIZ;
    public final boolean LIZIZ = ((Boolean) XrFixStateMachineBugExp.LIZ.getValue()).booleanValue();
    public final HashMap<RoomState, InterfaceC1814000xCF> LIZJ = new HashMap<>();
    public volatile RoomState LIZLLL;
    public RoomState LJ;
    public final PthreadHandlerThreadV2 LJFF;
    public final TransmitHandler LJI;

    static {
        new Object() { // from class: X.0xCE
        };
    }

    public XrtcStateMachine(C1814230xCc c1814230xCc) {
        this.LIZ = c1814230xCc;
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("XrtcStateMachine_HandlerThread");
        this.LJFF = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "XrtcStateMachine_<init>_handler");
        this.LJI = transmitHandler;
    }

    public final boolean LIZIZ(RoomState toState) {
        Intrinsics.checkNotNullParameter(toState, "toState");
        HashMap<RoomState, InterfaceC1814000xCF> map = this.LIZJ;
        RoomState roomState = this.LIZLLL;
        if (roomState == null) {
            Intrinsics.throwUninitializedPropertyAccessException("state");
            roomState = null;
        }
        InterfaceC1814000xCF interfaceC1814000xCF = map.get(roomState);
        if (interfaceC1814000xCF == null) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("process ==> null preState: ");
            RoomState roomState2 = this.LJ;
            if (roomState2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("preState");
                roomState2 = null;
            }
            sb.append(roomState2);
            sb.append(", curState: ");
            RoomState roomState3 = this.LIZLLL;
            if (roomState3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("state");
                roomState3 = null;
            }
            sb.append(roomState3);
            sb.append(", toState: ");
            sb.append(toState);
            C1822560xQ3.LIZLLL(xrRtcLogger, "XrtcStateMachine", null, StringBuilderCache.release(sb), 2);
            return false;
        }
        return interfaceC1814000xCF.LIZ(toState);
    }

    public final void LIZ(RoomState state, InterfaceC1814000xCF processor) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(processor, "processor");
        this.LIZJ.put(state, processor);
    }

    public final boolean LIZJ(final RoomState toState, final Object obj) {
        Intrinsics.checkNotNullParameter(toState, "toState");
        HashMap<RoomState, InterfaceC1814000xCF> map = this.LIZJ;
        RoomState roomState = this.LIZLLL;
        final RoomState roomState2 = null;
        if (roomState == null) {
            Intrinsics.throwUninitializedPropertyAccessException("state");
            roomState = null;
        }
        InterfaceC1814000xCF interfaceC1814000xCF = map.get(roomState);
        if (interfaceC1814000xCF == null) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("process ==> null preState: ");
            RoomState roomState3 = this.LJ;
            if (roomState3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("preState");
                roomState3 = null;
            }
            sb.append(roomState3);
            sb.append(", curState: ");
            RoomState roomState4 = this.LIZLLL;
            if (roomState4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("state");
                roomState4 = null;
            }
            sb.append(roomState4);
            sb.append(", toState: ");
            sb.append(toState);
            sb.append(",fixStateMachineBug=");
            sb.append(this.LIZIZ);
            C1822560xQ3.LIZLLL(xrRtcLogger, "XrtcStateMachine", null, StringBuilderCache.release(sb), 2);
            return false;
        }
        if (interfaceC1814000xCF.LIZ(toState)) {
            XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("process ==> success preState: ");
            RoomState roomState5 = this.LJ;
            if (roomState5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("preState");
                roomState5 = null;
            }
            sb2.append(roomState5);
            sb2.append(", curState: ");
            RoomState roomState6 = this.LIZLLL;
            if (roomState6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("state");
                roomState6 = null;
            }
            sb2.append(roomState6);
            sb2.append(", toState: ");
            sb2.append(toState);
            sb2.append(",fixStateMachineBug=");
            sb2.append(this.LIZIZ);
            C1822560xQ3.LIZLLL(xrRtcLogger2, "XrtcStateMachine", null, StringBuilderCache.release(sb2), 2);
            RoomState.Companion.getClass();
            if (C1814930xDk.LIZIZ(toState) && (!(obj instanceof C1814430xCw) || ((C1814430xCw) obj).LIZJ.length() == 0)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("checkParamsValid, toState=");
                sb3.append(toState);
                sb3.append(", invalid obj param=");
                sb3.append(obj);
                XrRtcLogger.LIZ.LJFF("XrtcStateMachine", StringBuilderCache.release(sb3), null);
                XQContextImpl.LJIIIIZZ().isDebugMode();
            }
            RoomState roomState7 = this.LIZLLL;
            if (roomState7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("state");
                roomState7 = null;
            }
            this.LJ = roomState7;
            this.LIZLLL = toState;
            if (this.LIZIZ) {
                RoomState roomState8 = this.LJ;
                if (roomState8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("preState");
                } else {
                    roomState2 = roomState8;
                }
                this.LJI.post(new RunnableC1813940xC9(new Function0<Unit>() { // from class: com.bytedance.android.xr.statemachine.XrtcStateMachine$process$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        InterfaceC1813980xCD interfaceC1813980xCD = this.this$0.LIZ;
                        if (interfaceC1813980xCD != null) {
                            interfaceC1813980xCD.LJ(roomState2, toState, obj);
                        }
                        return Unit.INSTANCE;
                    }
                }));
                return true;
            }
            this.LJI.post(new RunnableC1813940xC9(new ALambdaS561S0200000_36(this, obj, 76)));
            return true;
        }
        XrToast xrToast = XrToast.a;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("状态机切换失败，请检查啊!!! preState->");
        RoomState roomState9 = this.LJ;
        if (roomState9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("preState");
            roomState9 = null;
        }
        sb4.append(roomState9);
        sb4.append(", currentState->");
        RoomState roomState10 = this.LIZLLL;
        if (roomState10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("state");
            roomState10 = null;
        }
        sb4.append(roomState10);
        sb4.append(",toState->");
        sb4.append(toState);
        String strRelease = StringBuilderCache.release(sb4);
        ToastType toastType = ToastType.TYPE_TEST;
        xrToast.getClass();
        XrToast.LIZJ(null, strRelease, toastType, null);
        String str = C1817500xHt.LIZ;
        String simpleName = getClass().getSimpleName();
        RoomState roomState11 = this.LIZLLL;
        if (roomState11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("state");
            roomState11 = null;
        }
        String value = roomState11.getValue();
        String value2 = toState.getValue();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("state_machine_class", simpleName);
            if (value != null) {
                jSONObject.put("cur_state", value);
            }
            if (value2 != null) {
                jSONObject.put("to_state", value2);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xr", "lsta1mac2prere", "org/json/JSONException", ProfileManager.VERSION);
        }
        C1817500xHt.LJJIIZI("state_machine_process_error", jSONObject);
        XrRtcLogger xrRtcLogger3 = XrRtcLogger.LIZ;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("process ==> fail preState: ");
        RoomState roomState12 = this.LJ;
        if (roomState12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("preState");
            roomState12 = null;
        }
        sb5.append(roomState12);
        sb5.append(", curState: ");
        RoomState roomState13 = this.LIZLLL;
        if (roomState13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("state");
            roomState13 = null;
        }
        sb5.append(roomState13);
        sb5.append(", toState: ");
        sb5.append(toState);
        C1822560xQ3.LIZLLL(xrRtcLogger3, "XrtcStateMachine", null, StringBuilderCache.release(sb5), 2);
        return false;
    }
}
