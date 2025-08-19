package com.minigame.merge.miniapp.debugv2;

import X.C0JCK;
import Y.ARunnableS15S2000000_11;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.base.thread.HandlerThreadUtil;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.he.jsbinding.JsEngine;
import com.he.jsbinding.JsScopedContext;
import com.he.v8_inspect.RemoteInspect;
import com.minigame.merge.miniapp.debugv2.MglJsRuntimeDebugger;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.IJsRuntimeDebugger;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapp.debug.remote.RemoteMessageQueue;
import com.tt.miniapp.jsbridge.JsRuntime;
import java.io.BufferedWriter;
import java.util.ArrayList;
import java.util.ListIterator;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MglJsRuntimeDebugger implements IJsRuntimeDebugger {
    public final BdpAppContext LIZ;
    public final JsRuntime LIZIZ;
    public final String LIZJ;
    public volatile boolean LIZLLL;
    public final RemoteDebugManager LJ;
    public final RemoteMessageQueue LJFF;
    public final TransmitHandler LJI;
    public final RemoteInspect LJII;
    public final C0JCK LJIIIIZZ;

    @Override // com.tt.miniapp.IJsRuntimeDebugger
    public final boolean isConnected() {
        return this.LIZLLL;
    }

    @Override // com.tt.miniapp.IJsRuntimeDebugger
    public final void disconnect() {
        this.LJII.disconnect();
    }

    @Override // com.tt.miniapp.IJsRuntimeDebugger
    public final void setup() {
        BdpPool.execute(new ALambdaS842S0100000_11(this, 376));
    }

    @Override // com.tt.miniapp.IJsRuntimeDebugger
    public final void connect() {
        if (this.LIZLLL) {
            return;
        }
        this.LJFF.setSender(new ALambdaS895S0100000_11(this, 67));
        this.LIZIZ.postOnJsc("Debugger connect", new JsEngine.ScopeCallback() { // from class: X.0JCH
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext jsScopedContext) {
                if (this.LIZ.LIZLLL) {
                    return;
                }
                MglJsRuntimeDebugger mglJsRuntimeDebugger = this.LIZ;
                mglJsRuntimeDebugger.LIZLLL = mglJsRuntimeDebugger.LJII.connect();
                this.LIZ.LJFF.enable();
                this.LIZ.LJ.onV8InspectReady();
            }
        });
    }

    @Override // com.tt.miniapp.IJsRuntimeDebugger
    public final void destroy() {
        BdpLogger.i(this.LIZJ, "destroy");
        this.LJII.dispose();
    }

    @Override // com.tt.miniapp.IJsRuntimeDebugger
    public final void sendMessageToV8(JSONObject data) {
        boolean z;
        Intrinsics.checkNotNullParameter(data, "data");
        String strOptString = data.optString("method");
        if (!Intrinsics.areEqual(strOptString, "HeapProfiler.takeHeapSnapshot") && !Intrinsics.areEqual(strOptString, "HeapProfiler.stopTrackingHeapObjects")) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            C0JCK c0jck = this.LJIIIIZZ;
            c0jck.getClass();
            String strOptString2 = data.optString("method");
            if (Intrinsics.areEqual(strOptString2, "HeapProfiler.takeHeapSnapshot")) {
                c0jck.LJ = "takeHeapSnapshot";
                c0jck.LJFF = data.optBoolean("copy_on_device", false);
            } else if (Intrinsics.areEqual(strOptString2, "HeapProfiler.stopTrackingHeapObjects")) {
                c0jck.LJ = "startTrackingHeapObjects";
                c0jck.LJFF = data.optBoolean("copy_on_device", false);
            }
        }
        data.remove("copy_on_device");
        BdpLogger.d(this.LIZJ, "send", data);
        RemoteMessageQueue remoteMessageQueue = this.LJFF;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(data);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "data.toString()");
        remoteMessageQueue.send(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    public MglJsRuntimeDebugger(BdpAppContext appContext, JsRuntime jsRuntime) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(jsRuntime, "jsRuntime");
        this.LIZ = appContext;
        this.LIZIZ = jsRuntime;
        this.LIZJ = "JsRuntimeDebugger";
        this.LJ = (RemoteDebugManager) appContext.getService(RemoteDebugManager.class);
        Looper looper = HandlerThreadUtil.getNewHandlerThread("mgl_remote_debug").getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "getNewHandlerThread(\"mgl_remote_debug\").looper");
        this.LJFF = new RemoteMessageQueue("JsRuntimeDebugger", looper);
        TransmitHandler transmitHandler = new TransmitHandler(HandlerThreadUtil.getNewHandlerThread("mgl_v8_message_thread").getLooper());
        QmiHandler.setName2(transmitHandler, "MglJsRuntimeDebugger_<init>_v8MessageHandler");
        this.LJI = transmitHandler;
        this.LJII = new RemoteInspect(new RemoteInspect.Delegate() { // from class: X.0JCG
            @Override // com.he.v8_inspect.RemoteInspect.Delegate
            public final Handler getHandler() throws Exception {
                Handler jsHandler = this.LIZ.LIZIZ.getJsHandler();
                if (jsHandler != null) {
                    return jsHandler;
                }
                throw new Exception("js handler can not be null!");
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v35, types: [T, org.json.JSONObject] */
            @Override // com.he.v8_inspect.RemoteInspect.Delegate
            public final void send(final String str) {
                String strOptString;
                BdpLogger.i(this.LIZ.LIZJ, "onReceiveMessage", str);
                if (str == null) {
                    return;
                }
                final MglJsRuntimeDebugger mglJsRuntimeDebugger = this.LIZ;
                mglJsRuntimeDebugger.getClass();
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                try {
                    objectRef.element = new JSONObject(str);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.deb2.mgl5", "norem1dev1toome", "org/json/JSONException", ProfileManager.VERSION);
                }
                T t2 = objectRef.element;
                if (t2 != 0) {
                    String str2 = "";
                    if (Intrinsics.areEqual(((JSONObject) t2).optString("method"), "HeapProfiler.addHeapSnapshotChunk")) {
                        C0JCK c0jck = mglJsRuntimeDebugger.LJIIIIZZ;
                        JSONObject jsonObject = (JSONObject) objectRef.element;
                        c0jck.getClass();
                        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                        if (c0jck.LJFF) {
                            JSONObject jSONObjectOptJSONObject = jsonObject.optJSONObject("params");
                            if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("chunk")) != null) {
                                str2 = strOptString;
                            }
                            ((ArrayList) c0jck.LIZIZ).add(str2);
                        }
                    } else {
                        final C0JCK c0jck2 = mglJsRuntimeDebugger.LJIIIIZZ;
                        c0jck2.getClass();
                        try {
                            try {
                                if (c0jck2.LJFF && !((ArrayList) c0jck2.LIZIZ).isEmpty()) {
                                    c0jck2.LIZLLL(C0JCK.LIZJ(Intrinsics.areEqual(c0jck2.LJ, "takeHeapSnapshot"), true));
                                    ((ArrayList) c0jck2.LIZIZ).add("");
                                    ListIterator listIterator = ((ArrayList) c0jck2.LIZIZ).listIterator();
                                    final String strLIZJ = C0JCK.LIZJ(Intrinsics.areEqual(c0jck2.LJ, "takeHeapSnapshot"), true);
                                    while (listIterator.hasNext()) {
                                        final String str3 = (String) listIterator.next();
                                        c0jck2.LIZLLL.post(new Runnable() { // from class: X.0JCI
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() throws Throwable {
                                                C0JCK c0jck3 = c0jck2;
                                                String str4 = str3;
                                                String str5 = strLIZJ;
                                                c0jck3.getClass();
                                                try {
                                                    if (TextUtils.isEmpty(str4)) {
                                                        c0jck3.LIZ();
                                                        c0jck3.LIZIZ(str5, c0jck3.LJI);
                                                        String string = c0jck3.LIZ.getResources().getString(R.string.__res_0x7f115838);
                                                        Intrinsics.checkNotNullExpressionValue(string, "context.resources.getStr…file_snapshot_file_toast)");
                                                        ToastUtils.INSTANCE.showToast(c0jck3.LIZ, string, 1);
                                                        return;
                                                    }
                                                    BufferedWriter bufferedWriter = c0jck3.LIZJ;
                                                    if (bufferedWriter != null) {
                                                        bufferedWriter.append((CharSequence) str4);
                                                    }
                                                    BufferedWriter bufferedWriter2 = c0jck3.LIZJ;
                                                    if (bufferedWriter2 != null) {
                                                        bufferedWriter2.flush();
                                                    }
                                                } catch (Exception e2) {
                                                    CatcherTrace.reportThrowable(e2, "c.mi.me.m.deb2.v8", "wr", "java/lang/Exception", ProfileManager.VERSION);
                                                    BdpLogger.e("V8HeapSnapshotWriter", "write file", e2);
                                                    c0jck3.LIZJ = null;
                                                }
                                            }
                                        });
                                    }
                                }
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.mi.me.m.deb2.v8", "not1snchume", "java/lang/Exception", ProfileManager.VERSION);
                                BdpLogger.e("V8HeapSnapshotWriter", "notSnapshotChunkMessage", e2);
                            }
                        } finally {
                            ((ArrayList) c0jck2.LIZIZ).clear();
                        }
                    }
                    mglJsRuntimeDebugger.LJI.post(new Runnable() { // from class: X.0Ira
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            mglJsRuntimeDebugger.LJ.sendToV8DevTool(objectRef.element);
                            String uniqueId = mglJsRuntimeDebugger.LIZ.getUniqueId();
                            BdpPool.execute(BdpTask.TaskType.IO, new ARunnableS15S2000000_11(str, uniqueId, 0));
                        }
                    });
                }
            }
        });
        this.LJIIIIZZ = new C0JCK(appContext.getApplicationContext());
    }
}
