package com.tt.miniapp.websocket;

import android.os.Handler;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.HandlerThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.debugrouter.DebugRouterSlot;
import com.bytedance.debugrouter.DebugRouterSlotDelegate;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.he.v8_inspect.RemoteInspect;
import com.tt.miniapp.IJsRuntimeDebugger;
import com.tt.miniapp.debug.remote.RemoteMessageQueue;
import com.tt.miniapp.jsbridge.JsRuntime;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class JsRuntimeHdtDebugger implements IJsRuntimeDebugger, DebugRouterSlotDelegate {
    public static final Companion Companion = new Companion();
    public volatile boolean isConnected;
    public final JsRuntime jsRuntime;
    public volatile String mCachedPausedMessage;
    public volatile CopyOnWriteArrayList<String> mCachedScriptParsedMessage;
    public volatile CopyOnWriteArrayList<String> mCachedValidBreakpointId;
    public volatile CopyOnWriteArrayList<String> mConsoleApiCalledMessage;
    public DebugRouterSlot mDebugRouterSlot;
    public final RemoteInspect mInspector;
    public final RemoteMessageQueue mMessageQueue;
    public int mSlot;

    public static final class Companion {
    }

    @Override // com.tt.miniapp.IJsRuntimeDebugger
    public void disconnect() {
    }

    @Override // com.tt.miniapp.IJsRuntimeDebugger
    public boolean isConnected() {
        return this.isConnected;
    }

    @Override // com.tt.miniapp.IJsRuntimeDebugger
    public void setup() {
        connect();
    }

    private final String getMSessionId() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JSWORKERSESSION");
        sb.append(this.mSlot);
        return StringBuilderCache.release(sb);
    }

    private final String getMTargetId() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JSWORKERTARGET");
        sb.append(this.mSlot);
        return StringBuilderCache.release(sb);
    }

    @Override // com.tt.miniapp.IJsRuntimeDebugger
    public void connect() {
        if (this.isConnected) {
            return;
        }
        this.mMessageQueue.setSender(new Function1<String, Boolean>() { // from class: com.tt.miniapp.websocket.JsRuntimeHdtDebugger.connect.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(String str) {
                String msg = str;
                Intrinsics.checkNotNullParameter(msg, "msg");
                JsRuntimeHdtDebugger.this.mInspector.dispatch(msg);
                return Boolean.TRUE;
            }
        });
        this.isConnected = this.mInspector.connect();
        this.mMessageQueue.enable();
        this.mDebugRouterSlot.setType("worker");
        this.mSlot = this.mDebugRouterSlot.plug();
    }

    @Override // com.tt.miniapp.IJsRuntimeDebugger
    public void destroy() {
        BdpLogger.i("JsRuntimeDebugger", "destroy");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\"method\":\"Target.targetDestroyed\",\"params\":{\"targetId\":\"");
        sb.append(getMTargetId());
        sb.append("\"}}");
        responseToHybridDevtool(StringBuilderCache.release(sb));
        this.mDebugRouterSlot.pull();
    }

    private final void disconnectDevtool() {
        BdpLogger.i("JsRuntimeDebugger", "disconnectDevtool");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\n            \"id\": 0,\n            \"method\": \"Debugger.resume\",\n            \"params\": {\n                \"terminateOnResume\": true\n            },\n            \"sessionId\": \"");
        sb.append(getMSessionId());
        sb.append("\"\n        }");
        sendMessageToV8(prepareMessage(StringBuilderCache.release(sb)));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("{\n            \"method\": \"Target.detachFromTarget\",\n            \"params\": {\n                \"sessionId\": \"");
        sb2.append(getMSessionId());
        sb2.append("\",\n                \"targetId\": \"");
        sb2.append(getMTargetId());
        sb2.append("\"\n            }\n        }");
        responseToHybridDevtool(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("{\n           \"method\": \"Target.targetDestroyed\",\n           \"params\": {\n               \"targetId\": \"");
        sb3.append(getMTargetId());
        sb3.append("\"\n           }\n        }");
        responseToHybridDevtool(StringBuilderCache.release(sb3));
    }

    public String getTemplateUrl() {
        String appId;
        IAppInfo appInfo;
        BdpAppContext appContext = this.jsRuntime.getAppContext();
        if (appContext == null || (appInfo = appContext.getAppInfo()) == null || (appId = appInfo.getAppId()) == null) {
            appId = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getAppId();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("jsc?app_id=");
        sb.append(appId);
        sb.append("&hdt_session_id=");
        sb.append(this.mSlot);
        return StringBuilderCache.release(sb);
    }

    private final String generateEmptyResponse(String str) {
        Object objCreateFailure;
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.remove("method");
            jSONObject.remove("params");
            jSONObject.put("result", new JSONObject());
            objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.web3.jsr", "geempres1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (String) objCreateFailure;
    }

    private final JSONObject prepareMessage(String str) {
        Object obj;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "timeout", false, 2, (Object) null)) {
                JSONObjectProtectorUtils.getJSONObject(jSONObject, "params").remove("timeout");
            }
            Result.m1866constructorimpl(jSONObject);
            obj = jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.web3.jsr", "pre2me", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        JSONObject jSONObject2 = new JSONObject();
        boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
        Object obj2 = obj;
        if (zM1872isFailureimpl) {
            obj2 = jSONObject2;
        }
        return (JSONObject) obj2;
    }

    private final void responseToHybridDevtool(String str) {
        Integer numValueOf;
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("jsc => hdt, msg.len: ");
        if (str != null) {
            numValueOf = Integer.valueOf(str.length());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", response: ");
        sb.append(str);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i("JsRuntimeDebugger", objArr);
        this.mDebugRouterSlot.sendDataAsync("CDP", str);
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

    public JsRuntimeHdtDebugger(JsRuntime jsRuntime) {
        Intrinsics.checkNotNullParameter(jsRuntime, "jsRuntime");
        this.jsRuntime = jsRuntime;
        Looper looper = HandlerThreadUtil.getDefaultHandlerThread().getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "getDefaultHandlerThread().looper");
        this.mMessageQueue = new RemoteMessageQueue("JsRuntimeHdtDebugger", looper);
        this.mInspector = new RemoteInspect(new RemoteInspect.Delegate() { // from class: com.tt.miniapp.websocket.JsRuntimeHdtDebugger$mInspector$1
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
                BdpLogger.i("JsRuntimeHdtDebugger", "onReceiveMessage", str);
                if (str == null) {
                    return;
                }
                this.this$0.handleResponseToHybridDevtool(str);
            }
        });
        this.mDebugRouterSlot = new DebugRouterSlot(this);
        this.mCachedPausedMessage = "";
        this.mCachedScriptParsedMessage = new CopyOnWriteArrayList<>();
        this.mCachedValidBreakpointId = new CopyOnWriteArrayList<>();
        this.mConsoleApiCalledMessage = new CopyOnWriteArrayList<>();
    }

    private final void responseToSetDiscoverTarget(String str) {
        BdpLogger.i("JsRuntimeDebugger", "responseToSetDiscoverTarget");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\n                \"targetId\": \"");
        sb.append(getMTargetId());
        sb.append("\",\n                \"type\": \"worker\",\n                \"title\": \"Jsc-worker\",\n                \"url\": \"");
        sb.append(getTemplateUrl());
        sb.append("\",\n                \"attached\": false,\n                \"canAccessOpener\": false\n            }");
        String strRelease = StringBuilderCache.release(sb);
        responseToHybridDevtool(generateEmptyResponse(str));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("{\n                \"method\": \"Target.targetCreated\",\n                \"params\": {\n                    \"targetInfo\": ");
        sb2.append(strRelease);
        sb2.append("\n                }\n            }");
        responseToHybridDevtool(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("{\n                \"method\": \"Target.attachedToTarget\",\n                \"params\": {\n                    \"sessionId\": \"");
        sb3.append(getMSessionId());
        sb3.append("\",\n                    \"targetInfo\": ");
        sb3.append(strRelease);
        sb3.append(",\n                    \"waitingForDebugger\": false\n                }\n            }");
        responseToHybridDevtool(StringBuilderCache.release(sb3));
        Iterator<String> it = this.mConsoleApiCalledMessage.iterator();
        while (it.hasNext()) {
            responseToHybridDevtool(it.next());
        }
        Iterator<String> it2 = this.mCachedScriptParsedMessage.iterator();
        while (it2.hasNext()) {
            responseToHybridDevtool(it2.next());
        }
        if (this.mCachedPausedMessage.length() > 0) {
            responseToHybridDevtool(this.mCachedPausedMessage);
        }
        Iterator<String> it3 = this.mCachedValidBreakpointId.iterator();
        while (it3.hasNext()) {
            String next = it3.next();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("{\n                \"id\":0,\n                \"method\":\"Debugger.removeBreakpoint\",\n                \"params\":{\"breakpointId\":\"");
            sb4.append(next);
            sb4.append("\"}\n            }");
            sendMessageToV8(new JSONObject(StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb4))));
        }
        this.mCachedValidBreakpointId.clear();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public final void handleResponseToHybridDevtool(String str) {
        Object objCreateFailure;
        String strOptString;
        BdpLogger.i("JsRuntimeDebugger", "handleResponseToHybridDevtool");
        try {
            objCreateFailure = new JSONObject(str).put("sessionId", getMSessionId());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.web3.jsr", "hres1thydev6", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            JSONObject jSONObject = (JSONObject) objCreateFailure;
            String strOptString2 = jSONObject.optString("method");
            if (jSONObject.has("result")) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("result");
                if (jSONObjectOptJSONObject != null) {
                    strOptString = jSONObjectOptJSONObject.optString("breakpointId");
                } else {
                    strOptString = null;
                }
                if (!Intrinsics.areEqual(strOptString, "")) {
                    this.mCachedValidBreakpointId.add(strOptString);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("remember possible breakpoint id: ");
                    sb.append(strOptString);
                    BdpLogger.i("JsRuntimeDebugger", StringBuilderCache.release(sb));
                }
            }
            if (strOptString2 != null) {
                switch (strOptString2.hashCode()) {
                    case 36960585:
                        if (strOptString2.equals("Debugger.scriptParsed")) {
                            this.mCachedScriptParsedMessage.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                            break;
                        }
                        break;
                    case 100879227:
                        if (strOptString2.equals("Debugger.paused")) {
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "it.toString()");
                            this.mCachedPausedMessage = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                            break;
                        }
                        break;
                    case 720033066:
                        if (strOptString2.equals("Debugger.resumed")) {
                            this.mCachedPausedMessage = "";
                            break;
                        }
                        break;
                    case 1466203670:
                        if (strOptString2.equals("Runtime.consoleAPICalled")) {
                            this.mConsoleApiCalledMessage.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                            break;
                        }
                        break;
                }
            }
            responseToHybridDevtool(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void onMessage(String str, String str2) {
        Integer numValueOf;
        Object objCreateFailure;
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hdt => jsc, msg.len: ");
        if (str2 != null) {
            numValueOf = Integer.valueOf(str2.length());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", msg: ");
        sb.append(str2);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i("JsRuntimeDebugger", objArr);
        if (Intrinsics.areEqual(str, "CDP") && str2 != null) {
            try {
                objCreateFailure = new JSONObject(str2);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.tt.m.web3.jsr", "ome", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1873isSuccessimpl(objCreateFailure)) {
                return;
            }
            JSONObject jSONObject = (JSONObject) objCreateFailure;
            String strOptString = jSONObject.optString("method");
            String strOptString2 = jSONObject.optString("sessionId");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("method: ");
            sb2.append(strOptString);
            sb2.append(", sessionId: ");
            sb2.append(strOptString2);
            sb2.append(", mSessionId: ");
            sb2.append(getMSessionId());
            BdpLogger.i("JsRuntimeDebugger", StringBuilderCache.release(sb2));
            if (strOptString != null) {
                switch (strOptString.hashCode()) {
                    case -773419148:
                        if (strOptString.equals("Target.setDiscoverTargets")) {
                            responseToSetDiscoverTarget(str2);
                            return;
                        }
                        break;
                    case 72629688:
                        if (strOptString.equals("Page.reload")) {
                            disconnectDevtool();
                            return;
                        }
                        break;
                    case 1551046081:
                        if (strOptString.equals("Runtime.discardConsoleEntries")) {
                            this.mConsoleApiCalledMessage.clear();
                            return;
                        }
                        break;
                    case 1740274226:
                        if (strOptString.equals("Debugger.setBreakpointByUrl")) {
                            if (!Intrinsics.areEqual(strOptString2, getMSessionId())) {
                                return;
                            }
                            sendMessageToV8(prepareMessage(str2));
                            return;
                        }
                        break;
                }
            }
            sendMessageToV8(prepareMessage(str2));
        }
    }
}
