package com.bytedance.pia.core.worker.binding;

import X.C029N;
import X.C1GBH;
import X.C1GBK;
import X.C1GCU;
import X.C2332391GBm;
import X.InterfaceC1508420pFN;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.pia.core.api.resource.LoadFrom;
import com.bytedance.pia.core.utils.GsonUtils;
import com.bytedance.pia.core.utils.WorkerUtils;
import com.bytedance.pia.core.worker.Worker;
import com.bytedance.pia.core.worker.binding.BaseModule;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vmsdk.jsbridge.JSMethod;
import com.bytedance.vmsdk.jsbridge.JSModule;
import com.bytedance.vmsdk.jsbridge.utils.Callback;
import com.bytedance.vmsdk.jsbridge.utils.JavaOnlyMap;
import com.bytedance.vmsdk.jsbridge.utils.ReadableMap;
import com.bytedance.vmsdk.jsbridge.utils.WritableMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public class BaseModule extends JSModule {
    public final ConcurrentLinkedQueue<JavaOnlyMap> localBridgeMessages;
    public final ConcurrentLinkedQueue<JavaOnlyMap> localMessages;
    public final C1GCU<ReadableMap> remoteBridgeMessages;
    public final C1GCU<ReadableMap> remoteMessages;
    public final Worker worker;

    @JSMethod
    public String getUserAgent() {
        return this.worker.LJIIL;
    }

    @JSMethod
    public String getWorkerName() {
        return this.worker.LJI;
    }

    @JSMethod
    public void terminate() {
        this.worker.LJII(null);
    }

    @JSMethod
    public WritableMap getBridgeMessage() {
        return this.localBridgeMessages.poll();
    }

    @JSMethod
    public String getHref() {
        return this.worker.LJIIJ.toString();
    }

    @JSMethod
    public WritableMap getMessage() {
        return this.localMessages.poll();
    }

    @JSMethod
    public WritableMap getGlobalProps() {
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.put("settings", new JavaOnlyMap());
        Map<String, ?> map = this.worker.LJIILL;
        if (map != null) {
            javaOnlyMap.put("businessProps", WorkerUtils.LIZIZ(GsonProtectorUtils.toJsonTree(GsonUtils.LIZIZ(), map).getAsJsonObject()));
            return javaOnlyMap;
        }
        javaOnlyMap.put("businessProps", new JavaOnlyMap());
        return javaOnlyMap;
    }

    @JSMethod
    public void postBridgeMessage(ReadableMap readableMap) {
        if (readableMap != null) {
            this.remoteBridgeMessages.LIZ(readableMap);
        }
    }

    public void setBridgeMessageHandle(InterfaceC1508420pFN<ReadableMap> interfaceC1508420pFN) {
        this.remoteBridgeMessages.LIZJ(interfaceC1508420pFN);
    }

    public void setMessageHandle(InterfaceC1508420pFN<ReadableMap> interfaceC1508420pFN) {
        this.remoteMessages.LIZJ(interfaceC1508420pFN);
    }

    @JSMethod
    public void postMessage(ReadableMap readableMap) {
        if (readableMap != null) {
            this.remoteMessages.LIZ(readableMap);
            return;
        }
        throw new NullPointerException("message can not be null!");
    }

    public void sendWorkerBridgeMessage(JavaOnlyMap javaOnlyMap) {
        this.localBridgeMessages.offer(javaOnlyMap);
        this.worker.LIZJ("globalThis.__PIA_NATIVE__.onWorkerBridgeMessage();");
    }

    public void sendWorkerMessage(JavaOnlyMap javaOnlyMap) {
        this.localMessages.offer(javaOnlyMap);
        this.worker.LIZJ("globalThis.__PIA_NATIVE__.onWorkerMessage();");
    }

    @JSMethod
    public void terminateWithResult(ReadableMap readableMap) {
        if (readableMap == null) {
            this.worker.LJII(null);
        } else {
            this.worker.LJII(WorkerUtils.LIZLLL(readableMap));
        }
    }

    @JSMethod
    public void trace(String str) {
        if (str == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objOpt = jSONObject.opt(next);
                if (objOpt != null) {
                    if (objOpt instanceof Number) {
                        this.worker.LJIIZILJ.LJIILLIIL.LIZIZ(next, ((Long) objOpt).longValue());
                    } else {
                        this.worker.LJIIZILJ.LJIILLIIL.LIZ(objOpt, next);
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pi.co.wo.bin1.BaseModule", "tra1", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static /* synthetic */ void lambda$importScriptsAsync$0(Callback callback, String str) {
        if (callback != null) {
            callback.invoke(str);
        }
    }

    public static /* synthetic */ void lambda$importScriptsAsync$1(Callback callback, String str) {
        if (callback != null) {
            callback.invoke(str);
        }
    }

    public BaseModule(Context context, Object obj) {
        super(context, obj);
        this.remoteMessages = new C1GCU<>();
        this.localMessages = new ConcurrentLinkedQueue<>();
        this.remoteBridgeMessages = new C1GCU<>();
        this.localBridgeMessages = new ConcurrentLinkedQueue<>();
        this.worker = (Worker) obj;
    }

    @JSMethod
    public void log(String str, int i) {
        try {
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(this.worker.LJII);
                            sb.append(str);
                            C1GBK.LIZIZ(StringBuilderCache.release(sb));
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(this.worker.LJII);
                            sb2.append(str);
                            String message = StringBuilderCache.release(sb2);
                            Intrinsics.checkNotNullParameter(message, "message");
                            C1GBK.LJII(message);
                        }
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(this.worker.LJII);
                        sb3.append(str);
                        C1GBK.LJIIIIZZ(StringBuilderCache.release(sb3));
                    }
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(this.worker.LJII);
                    sb4.append(str);
                    C1GBK.LJFF(StringBuilderCache.release(sb4));
                }
            } else {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(this.worker.LJII);
                sb5.append(str);
                String message2 = StringBuilderCache.release(sb5);
                Intrinsics.checkNotNullParameter(message2, "message");
                C1GBK.LIZ(6, message2, null);
            }
            ((C2332391GBm) this.worker.LJIIZILJ).LJIIJJI("event-on-worker-log", str, Integer.valueOf(i));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pi.co.wo.bin1.BaseModule", "l", "java/lang/Throwable", ProfileManager.VERSION);
            C1GBK.LJIIIZ(4, "Worker invoke log error:", th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [X.1GDX] */
    /* JADX WARN: Type inference failed for: r10v0, types: [X.1GDW] */
    /* JADX WARN: Type inference failed for: r12v0, types: [X.0pFN, X.1GCo] */
    @JSMethod
    public void importScriptsAsync(final String str, final Callback callback, final Callback callback2) {
        final Worker worker = this.worker;
        final ?? r10 = new InterfaceC1508420pFN() { // from class: X.1GDW
            @Override // X.InterfaceC1508420pFN
            public final void accept(Object obj) {
                BaseModule.lambda$importScriptsAsync$0(callback, (String) obj);
            }
        };
        final ?? r0 = new InterfaceC1508420pFN() { // from class: X.1GDX
            @Override // X.InterfaceC1508420pFN
            public final void accept(Object obj) {
                BaseModule.lambda$importScriptsAsync$1(callback2, (String) obj);
            }
        };
        worker.getClass();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final ?? r12 = new InterfaceC1508420pFN() { // from class: X.1GCo
            @Override // X.InterfaceC1508420pFN
            public final void accept(Object obj) {
                String string;
                Worker worker2 = worker;
                InterfaceC1508420pFN interfaceC1508420pFN = r0;
                Throwable th = (Throwable) obj;
                worker2.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(worker2.LJII);
                sb.append("load script async error:");
                C1GBK.LIZJ(StringBuilderCache.release(sb), th);
                if (th != null) {
                    string = th.toString();
                } else {
                    string = "";
                }
                interfaceC1508420pFN.accept(string);
            }
        };
        InterfaceC1508420pFN interfaceC1508420pFN = new InterfaceC1508420pFN() { // from class: X.1GC0
            @Override // X.InterfaceC1508420pFN
            public final void accept(Object obj) {
                Worker worker2 = worker;
                long j = jCurrentTimeMillis;
                InterfaceC1508420pFN interfaceC1508420pFN2 = r10;
                String str2 = str;
                InterfaceC1508420pFN interfaceC1508420pFN3 = r12;
                C0WAR c0war = (C0WAR) obj;
                worker2.getClass();
                try {
                    String strLIZ = C0WAT.LIZ(c0war);
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - j;
                    worker2.LJIILIIL.evaluateJavaScript(strLIZ);
                    interfaceC1508420pFN2.accept(String.valueOf(jCurrentTimeMillis2));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.pi.co.wo.Worker", "lambda$loadScriptAsync$6", "java/lang/Throwable", ProfileManager.VERSION);
                    C2332371GBk c2332371GBk = worker2.LJIIZILJ.LJIIIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("url=");
                    sb.append(str2);
                    sb.append(", error=");
                    sb.append(Log.getStackTraceString(th));
                    c2332371GBk.LIZIZ("worker", -6, StringBuilderCache.release(sb));
                    interfaceC1508420pFN3.accept(th);
                }
            }
        };
        if (TextUtils.isEmpty(str)) {
            worker.LJIIZILJ.LJIIIZ.LIZIZ("worker", -2, "script url is empty.");
            r12.accept(new RuntimeException("invalid url"));
        }
        Uri uri = Uri.parse(str);
        if (!C029N.LIZJ(uri)) {
            worker.LJIIZILJ.LJIIIZ.LIZIZ("worker", -2, uri.toString());
            r12.accept(new RuntimeException("invalid url"));
        }
        worker.LJIIJJI.LIZIZ(interfaceC1508420pFN, r12, new C1GBH(uri), LoadFrom.Auto);
    }
}
