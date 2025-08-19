package com.bytedance.unisus.uniservice.worker;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.debugrouter.DebugRouterSlot;
import com.bytedance.debugrouter.DebugRouterSlotDelegate;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.uniservice.worker.IWorkerInspectorBridge;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class HDTInspectorBridge implements IWorkerInspectorBridge, DebugRouterSlotDelegate {
    public static final Companion Companion = new Companion();
    public IWorkerInspectorBridge.DispatchCallback mDispatchCallback;
    public long mNative;
    public int mSlot;
    public String mUrl;
    public int mWorkerId;
    public DebugRouterSlot mDebugRouterSlot = new DebugRouterSlot(this);
    public String mCachedPausedMessage = "";
    public ArrayList<String> mCachedScriptParsedMessage = new ArrayList<>();
    public ArrayList<String> mCachedValidBreakpointId = new ArrayList<>();

    public static final class Companion {
    }

    private final String getMSessionId() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UNISUSWORKERSESSION");
        sb.append(this.mSlot);
        return StringBuilderCache.release(sb);
    }

    private final String getMTargetID() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UNISUSWORKERTARGET");
        sb.append(this.mSlot);
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.unisus.uniservice.worker.IWorkerInspectorBridge
    public void onWorkerInspectorDisposed() {
        dispatchToWorkerInspector("{\"id\":0,\"method\":\"Debugger.setBreakpointsActive\",\"params\":{\"active\":false}}");
        disconnectDevtool();
        this.mDebugRouterSlot.pull();
        this.mWorkerId = 0;
        this.mNative = 0L;
    }

    public String getTemplateUrl() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.mUrl);
        sb.append("?worker_id=");
        sb.append(this.mWorkerId);
        sb.append("&hdt_session_id=$");
        sb.append(this.mSlot);
        return StringBuilderCache.release(sb);
    }

    private final void disconnectDevtool() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\n            \"id\": 0,\n            \"method\": \"Debugger.resume\",\n            \"params\": {\n                \"terminateOnResume\": true\n            },\n            \"sessionId\": \"");
        sb.append(getMSessionId());
        sb.append("\"\n        }");
        dispatchToWorkerInspector(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("{\n            \"method\": \"Target.detachFromTarget\",\n            \"params\": {\n                \"sessionId\": \"");
        sb2.append(getMSessionId());
        sb2.append("\",\n                \"targetId\": \"");
        sb2.append(getMTargetID());
        sb2.append("\"\n            }\n        }");
        responseToDevTool(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("{\n           \"method\": \"Target.targetDestroyed\",\n           \"params\": {\n               \"targetId\": \"");
        sb3.append(getMTargetID());
        sb3.append("\"\n           }\n        }");
        responseToDevTool(StringBuilderCache.release(sb3));
    }

    private final void responseToDevTool(String str) {
        this.mDebugRouterSlot.sendDataAsync("CDP", str);
    }

    private final void dispatchToWorkerInspector(String str) {
        IWorkerInspectorBridge.DispatchCallback dispatchCallback = this.mDispatchCallback;
        if (dispatchCallback != null) {
            dispatchCallback.dispatchMessage(this.mNative, this.mWorkerId, str);
        }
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
            CatcherTrace.reportThrowable(th, "c.b.uni3.uni7.wo.hdt", "geempres1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (String) objCreateFailure;
    }

    private final String prepareMessage(String str) {
        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "timeout", false, 2, (Object) null)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObjectProtectorUtils.getJSONObject(jSONObject, "params").remove("timeout");
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "json.toString()");
                return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.uni3.uni7.wo.hdt", "pre2me", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return str;
    }

    private final void responseToSetDiscoverTarget(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\n                \"targetId\": \"");
        sb.append(getMTargetID());
        sb.append("\",\n                \"type\": \"worker\",\n                \"title\": \"Unisus-worker\",\n                \"url\": \"");
        sb.append(getTemplateUrl());
        sb.append("\",\n                \"attached\": false,\n                \"canAccessOpener\": false\n            }");
        String strRelease = StringBuilderCache.release(sb);
        responseToDevTool(generateEmptyResponse(str));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("{\n                \"method\": \"Target.targetCreated\",\n                \"params\": {\n                    \"targetInfo\": ");
        sb2.append(strRelease);
        sb2.append("\n                }\n            }");
        responseToDevTool(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("{\n                \"method\": \"Target.attachedToTarget\",\n                \"params\": {\n                    \"sessionId\": \"");
        sb3.append(getMSessionId());
        sb3.append("\",\n                    \"targetInfo\": ");
        sb3.append(strRelease);
        sb3.append(",\n                    \"waitingForDebugger\": false\n                }\n            }");
        responseToDevTool(StringBuilderCache.release(sb3));
        Iterator<String> it = this.mCachedScriptParsedMessage.iterator();
        while (it.hasNext()) {
            responseToDevTool(it.next());
        }
        if (this.mCachedPausedMessage.length() > 0) {
            responseToDevTool(this.mCachedPausedMessage);
        }
        Iterator<String> it2 = this.mCachedValidBreakpointId.iterator();
        while (it2.hasNext()) {
            String next = it2.next();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("{\n                \"id\":0,\n                \"method\":\"Debugger.removeBreakpoint\",\n                \"params\":{\"breakpointId\":\"");
            sb4.append(next);
            sb4.append("\"}\n            }");
            dispatchToWorkerInspector(StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb4)));
        }
        this.mCachedValidBreakpointId.clear();
    }

    @Override // com.bytedance.unisus.uniservice.worker.IWorkerInspectorBridge
    public void sendResponse(String str) {
        Object objCreateFailure;
        try {
            objCreateFailure = new JSONObject(str).put("sessionId", getMSessionId());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.uni3.uni7.wo.hdt", "senres1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            JSONObject jSONObject = (JSONObject) objCreateFailure;
            String strOptString = jSONObject.optString("method");
            if (jSONObject.has("result")) {
                String strOptString2 = jSONObject.optJSONObject("result").optString("breakpointId");
                if (!Intrinsics.areEqual(strOptString2, "")) {
                    this.mCachedValidBreakpointId.add(strOptString2);
                }
            } else if (Intrinsics.areEqual(strOptString, "Debugger.paused")) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "it.toString()");
                this.mCachedPausedMessage = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            } else if (Intrinsics.areEqual(strOptString, "Debugger.resumed")) {
                this.mCachedPausedMessage = "";
            } else if (Intrinsics.areEqual(strOptString, "Debugger.scriptParsed")) {
                this.mCachedScriptParsedMessage.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            } else if (jSONObject.has("error")) {
                String strOptString3 = jSONObject.optJSONObject("error").optString("message");
                Intrinsics.checkExpressionValueIsNotNull(strOptString3, "it.optJSONObject(\"error\").optString(\"message\")");
                if (StringsKt__StringsKt.contains$default((CharSequence) strOptString3, (CharSequence) "'Target.setDiscoverTargetsPing' wasn't found", false, 2, (Object) null)) {
                    jSONObject.remove("error");
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "responseJson.toString()");
                    responseToSetDiscoverTarget(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
                    return;
                }
            }
            responseToDevTool(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
    }

    public void onMessage(String str, String str2) throws JSONException {
        Object objCreateFailure;
        if (!(!Intrinsics.areEqual(str, "CDP")) && str2 != null) {
            try {
                objCreateFailure = new JSONObject(str2);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.uni3.uni7.wo.hdt", "ome", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1873isSuccessimpl(objCreateFailure)) {
                JSONObject jSONObject = (JSONObject) objCreateFailure;
                String strOptString = jSONObject.optString("method");
                String strOptString2 = jSONObject.optString("sessionId");
                if (Intrinsics.areEqual(strOptString, "Target.setDiscoverTargets")) {
                    jSONObject.put("method", "Target.setDiscoverTargetsPing");
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "it.toString()");
                    dispatchToWorkerInspector(prepareMessage(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
                    return;
                }
                if (Intrinsics.areEqual(strOptString, "Page.reload")) {
                    disconnectDevtool();
                } else {
                    if (Intrinsics.areEqual(strOptString, "Debugger.setBreakpointByUrl")) {
                        if (Intrinsics.areEqual(strOptString2, getMSessionId())) {
                            dispatchToWorkerInspector(prepareMessage(str2));
                            return;
                        }
                        return;
                    }
                    dispatchToWorkerInspector(prepareMessage(str2));
                }
            }
        }
    }

    public HDTInspectorBridge(long j, int i, String str, IWorkerInspectorBridge.DispatchCallback dispatchCallback) {
        this.mNative = j;
        this.mWorkerId = i;
        this.mDispatchCallback = dispatchCallback;
        this.mUrl = str;
        this.mDebugRouterSlot.setType("worker");
        this.mSlot = this.mDebugRouterSlot.plug();
        dispatchToWorkerInspector("{\"id\":1,\"method\":\"Runtime.enable\",\"params\":{}}");
        dispatchToWorkerInspector("{\"id\":2,\"method\":\"Debugger.enable\",\"params\":{\"maxScriptsCacheSize\":10000000}}");
        dispatchToWorkerInspector("{\"id\":3,\"method\":\"Profiler.enable\",\"params\":{}}");
        dispatchToWorkerInspector("{\"id\":4,\"method\":\"Console.enable\",\"params\":{}}");
    }
}
