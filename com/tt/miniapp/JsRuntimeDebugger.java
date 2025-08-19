package com.tt.miniapp;

import android.os.Handler;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.HandlerThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.he.v8_inspect.RemoteInspect;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapp.debug.remote.RemoteMessageQueue;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.util.ChannelUtil;
import kotlin.jvm.internal.ALambdaS187S1100000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class JsRuntimeDebugger implements IJsRuntimeDebugger {
    public static final Companion Companion = new Companion();
    public volatile boolean isConnected;
    public final JsRuntime jsRuntime;
    public final RemoteInspect mInspector;
    public final RemoteMessageQueue mMessageQueue;
    public RemoteDebugManager mRemoteDebugManager;

    public static final class Companion {
    }

    @Override // com.tt.miniapp.IJsRuntimeDebugger
    public boolean isConnected() {
        return this.isConnected;
    }

    @Override // com.tt.miniapp.IJsRuntimeDebugger
    public void disconnect() {
        this.mInspector.disconnect();
    }

    @Override // com.tt.miniapp.IJsRuntimeDebugger
    public void destroy() {
        BdpLogger.i("JsRuntimeDebugger", "destroy");
        this.mInspector.dispose();
    }

    @Override // com.tt.miniapp.IJsRuntimeDebugger
    public void connect() {
        if (this.isConnected) {
            return;
        }
        this.mMessageQueue.setSender(new ALambdaS895S0100000_11(this, 99));
        if (this.jsRuntime.inJsThread()) {
            this.isConnected = this.mInspector.connect();
            this.mMessageQueue.enable();
        } else {
            this.jsRuntime.postOnJsc("", new ALambdaS895S0100000_11(this, 100));
        }
    }

    @Override // com.tt.miniapp.IJsRuntimeDebugger
    public void setup() {
        RemoteDebugManager remoteDebugManager;
        boolean z;
        RemoteDebugManager remoteDebugManager2;
        RemoteDebugManager remoteDebugManager3;
        BdpAppContext appContext = this.jsRuntime.getAppContext();
        if (appContext != null) {
            remoteDebugManager = (RemoteDebugManager) appContext.getService(RemoteDebugManager.class);
        } else {
            remoteDebugManager = null;
        }
        this.mRemoteDebugManager = remoteDebugManager;
        boolean z2 = false;
        if (DebugUtil.debug() || ChannelUtil.isLocalTest() || ((remoteDebugManager3 = this.mRemoteDebugManager) != null && remoteDebugManager3.getMIsRemoteDebug())) {
            z = true;
        } else {
            z = false;
        }
        RemoteDebugManager remoteDebugManager4 = this.mRemoteDebugManager;
        if ((remoteDebugManager4 != null && remoteDebugManager4.isProfileWithPreload()) || ((remoteDebugManager2 = this.mRemoteDebugManager) != null && remoteDebugManager2.isProfileWithoutPreload())) {
            z2 = true;
        }
        if (z && !z2) {
            connect();
        }
    }

    public final void notifyRemoteDevToolMessage(String str) {
        BdpPool.execute(new ALambdaS187S1100000_11(this, str, 17));
    }

    public JsRuntimeDebugger(JsRuntime jsRuntime) {
        Intrinsics.checkNotNullParameter(jsRuntime, "jsRuntime");
        this.jsRuntime = jsRuntime;
        Looper looper = HandlerThreadUtil.getDefaultHandlerThread().getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "getDefaultHandlerThread().looper");
        this.mMessageQueue = new RemoteMessageQueue("JsRuntimeDebugger", looper);
        this.mInspector = new RemoteInspect(new RemoteInspect.Delegate() { // from class: com.tt.miniapp.JsRuntimeDebugger$mInspector$1
            @Override // com.he.v8_inspect.RemoteInspect.Delegate
            public Handler getHandler() throws Exception {
                Handler jsHandler = this.this$0.jsRuntime.getJsHandler();
                if (jsHandler != null) {
                    return jsHandler;
                }
                throw new Exception("js handler can not be null!");
            }

            @Override // com.he.v8_inspect.RemoteInspect.Delegate
            public void send(String str) {
                BdpLogger.d("JsRuntimeDebugger", "onReceiveMessage", str);
                if (str == null) {
                    return;
                }
                this.this$0.notifyRemoteDevToolMessage(str);
            }
        });
    }

    @Override // com.tt.miniapp.IJsRuntimeDebugger
    public void sendMessageToV8(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("JsRuntimeDebugger", "send", data);
        }
        RemoteMessageQueue remoteMessageQueue = this.mMessageQueue;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(data);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "data.toString()");
        remoteMessageQueue.send(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }
}
