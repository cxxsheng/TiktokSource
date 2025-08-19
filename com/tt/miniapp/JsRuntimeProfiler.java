package com.tt.miniapp;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.he.v8_inspect.RemoteInspect;
import com.tt.miniapp.jsbridge.JsRuntime;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class JsRuntimeProfiler implements IJsRuntimeProfiler {
    public static final Companion Companion = new Companion();
    public boolean isConnected;
    public final JsRuntime jsRuntime;
    public final RemoteInspect mInspector;
    public final Function1<JSONObject, Unit> onProfileResultReady;

    @Override // com.tt.miniapp.IJsRuntimeDebugger
    public boolean isConnected() {
        return this.isConnected;
    }

    @Override // com.tt.miniapp.IJsRuntimeDebugger
    public void setup() {
        connect();
    }

    @Override // com.tt.miniapp.IJsRuntimeDebugger
    public void destroy() {
        this.mInspector.dispose();
    }

    @Override // com.tt.miniapp.IJsRuntimeDebugger
    public void disconnect() {
        this.mInspector.disconnect();
    }

    @Override // com.tt.miniapp.IJsRuntimeDebugger
    public void connect() {
        this.isConnected = this.mInspector.connect();
    }

    @Override // com.tt.miniapp.IJsRuntimeProfiler
    public void stopProfile() {
        BdpLogger.i("JsRuntimeProfiler", "stop profiler");
        sendMessageToV8(new JSONObject("{\n                    \"id\":4,    \n                    \"method\":\"Profiler.stop\",\n                    \"params\":{}\n                }"));
    }

    @Override // com.tt.miniapp.IJsRuntimeDebugger
    public void sendMessageToV8(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(data);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "data.toString()");
        this.mInspector.dispatch(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    public final void handleResponseMsg(String message) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            objCreateFailure = new JSONObject(message);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.jsr3", "hres1ms", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            JSONObject jSONObject = (JSONObject) objCreateFailure;
            if (jSONObject.has("result") && jSONObject.optJSONObject("result").has("profile")) {
                JSONObject profile = jSONObject.optJSONObject("result").optJSONObject("profile");
                Function1<JSONObject, Unit> function1 = this.onProfileResultReady;
                Intrinsics.checkNotNullExpressionValue(profile, "profile");
                function1.invoke(profile);
            }
        }
    }

    @Override // com.tt.miniapp.IJsRuntimeProfiler
    public void startProfile(int i) {
        BdpLogger.i("JsRuntimeProfiler", "start profiler");
        sendMessageToV8(new JSONObject("{\n                    \"id\":1,\n                    \"method\":\"Profiler.enable\",\n                    \"params\":{}\n                }"));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\n                    \"id\":2,    \n                    \"method\":\"Profiler.setSamplingInterval\",\n                    \"params\":{\n                      \"interval\": ");
        sb.append(i);
        sb.append("\n                    }\n                }");
        sendMessageToV8(new JSONObject(StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb))));
        sendMessageToV8(new JSONObject("{\n                    \"id\":3,    \n                    \"method\":\"Profiler.start\",\n                    \"params\":{}\n                }"));
        this.mInspector.forceFlushDispachedMessages();
    }

    public static final class Companion {
        public final JSONObject[] sliceProfileDataForIDE(JSONObject profile) {
            Intrinsics.checkNotNullParameter(profile, "profile");
            ArrayList<JSONObject> arrayList = new ArrayList<>();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("startTime", profile.optLong("startTime"));
            jSONObject.put("endTime", profile.optLong("endTime"));
            jSONObject.put("endUTCTime", profile.optLong("endUTCTime"));
            jSONObject.put("endElapsedTime", profile.optLong("endElapsedTime"));
            jSONObject.put("endUptime", profile.optLong("endUptime"));
            jSONObject.put("sliceIndex", arrayList.size());
            arrayList.add(jSONObject);
            JSONArray jSONArrayOptJSONArray = profile.optJSONArray("nodes");
            Intrinsics.checkNotNullExpressionValue(jSONArrayOptJSONArray, "profile.optJSONArray(\"nodes\")");
            splitChunk(jSONArrayOptJSONArray, 250, "nodes", arrayList);
            JSONArray jSONArrayOptJSONArray2 = profile.optJSONArray("samples");
            Intrinsics.checkNotNullExpressionValue(jSONArrayOptJSONArray2, "profile.optJSONArray(\"samples\")");
            splitChunk(jSONArrayOptJSONArray2, 8500, "samples", arrayList);
            JSONArray jSONArrayOptJSONArray3 = profile.optJSONArray("timeDeltas");
            Intrinsics.checkNotNullExpressionValue(jSONArrayOptJSONArray3, "profile.optJSONArray(\"timeDeltas\")");
            splitChunk(jSONArrayOptJSONArray3, 8500, "timeDeltas", arrayList);
            arrayList.get(0).put("totalSlice", arrayList.size());
            return (JSONObject[]) arrayList.toArray(new JSONObject[0]);
        }

        public final void append(JSONArray intoArr, JSONArray arr) {
            Intrinsics.checkNotNullParameter(intoArr, "intoArr");
            Intrinsics.checkNotNullParameter(arr, "arr");
            int length = arr.length();
            for (int i = 0; i < length; i++) {
                intoArr.put(arr.get(i));
            }
        }

        private final void splitChunk(JSONArray jSONArray, int i, String str, ArrayList<JSONObject> arrayList) throws JSONException {
            int length = jSONArray.length();
            if (length != 0 && i != 0) {
                int iCeil = (int) Math.ceil(length / i);
                int i2 = 0;
                while (i2 < iCeil) {
                    int i3 = i2 * i;
                    int iMin = Math.min(i3 + i, length);
                    JSONArray jSONArray2 = new JSONArray();
                    while (i3 < iMin) {
                        jSONArray2.put(jSONArray.get(i3));
                        i3++;
                    }
                    i2++;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(str, jSONArray2);
                    jSONObject.put("sliceIndex", arrayList.size());
                    arrayList.add(jSONObject);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public JsRuntimeProfiler(JsRuntime jsRuntime, Function1<? super JSONObject, Unit> onProfileResultReady) {
        Intrinsics.checkNotNullParameter(jsRuntime, "jsRuntime");
        Intrinsics.checkNotNullParameter(onProfileResultReady, "onProfileResultReady");
        this.jsRuntime = jsRuntime;
        this.onProfileResultReady = onProfileResultReady;
        this.mInspector = new RemoteInspect(new RemoteInspect.Delegate() { // from class: com.tt.miniapp.JsRuntimeProfiler$mInspector$1
            @Override // com.he.v8_inspect.RemoteInspect.Delegate
            public Handler getHandler() {
                Handler jsHandler = this.this$0.jsRuntime.getJsHandler();
                if (jsHandler != null) {
                    return jsHandler;
                }
                throw new NullPointerException("js handler can not be null!");
            }

            @Override // com.he.v8_inspect.RemoteInspect.Delegate
            public void send(String str) {
                if (str == null) {
                    return;
                }
                this.this$0.handleResponseMsg(str);
            }
        });
    }
}
