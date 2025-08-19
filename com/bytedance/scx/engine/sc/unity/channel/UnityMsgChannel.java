package com.bytedance.scx.engine.sc.unity.channel;

import X.C12IN;
import X.C12IO;
import X.C19802412Tb;
import android.os.Handler;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scx.utils.SCXMonitor;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class UnityMsgChannel implements C12IO {
    public static final C12IN Companion = new Object() { // from class: X.12IN
    };
    public final Function1<String, Unit> onReceiveUnityMsg;
    public Handler unityHandler;
    public Looper unityLooper;

    private final void prepareEngineMainHandler() {
        Looper looperMyLooper;
        if (this.unityHandler != null) {
            return;
        }
        synchronized (this) {
            if (this.unityHandler == null && (looperMyLooper = Looper.myLooper()) != null) {
                this.unityLooper = looperMyLooper;
                TransmitHandler transmitHandler = new TransmitHandler(looperMyLooper);
                QmiHandler.setName2(transmitHandler, "UnityMsgChannel_prepareEngineMainHandler_unityHandler");
                this.unityHandler = transmitHandler;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("construct unityHandler, threadId:");
                sb.append(ThreadMethodProxy.currentThread().getId());
                sb.append(", threadName:");
                sb.append(ThreadMethodProxy.currentThread().getName());
                C19802412Tb.LIZ("UnityMsgChannel", StringBuilderCache.release(sb));
            }
        }
    }

    public final void callUnity(JSONObject jSONObject) {
        VBridgeMsgChannel.sendMsgToUnity(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
    }

    @Override // X.C12IO
    public void onReceiveMsgFromUnity(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.onReceiveUnityMsg.invoke(msg);
        prepareEngineMainHandler();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UnityMsgChannel(Function1<? super String, Unit> onReceiveUnityMsg) {
        Intrinsics.checkNotNullParameter(onReceiveUnityMsg, "onReceiveUnityMsg");
        this.onReceiveUnityMsg = onReceiveUnityMsg;
        try {
            C19802412Tb.LIZ("UnityMsgChannel", "UnityMsgChannel init");
            VBridgeMsgChannel.setMsgCallback(this);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.scx.eng.sc.unity.cha1.UnityMsgChannel", "<i", "java/lang/Exception", ProfileManager.VERSION);
            SCXMonitor.LIZIZ("UnityMsgChannel init", e);
        }
    }

    public final void sendMsgToGame(final JSONObject msg) {
        Handler handler;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!Intrinsics.areEqual(Looper.myLooper(), this.unityLooper) && (handler = this.unityHandler) != null) {
            Intrinsics.checkNotNull(handler);
            handler.post(new Runnable() { // from class: X.12IM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.callUnity(msg);
                }
            });
        } else {
            callUnity(msg);
        }
    }
}
