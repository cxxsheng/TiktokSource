package com.bytedance.ies.android.loki_web.protocol;

import X.C1519120pWd;
import X.C1519150pWg;
import X.C1519210pWm;
import X.C1519230pWo;
import X.InterfaceC1519220pWn;
import X.InterfaceC1519450pXA;
import X.InterfaceC1565530qjU;
import android.os.Looper;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import com.bytedance.ies.android.loki_base.LokiLogger;
import com.bytedance.ies.android.loki_base.dev.model.METHOD_STATUS;
import com.bytedance.ies.android.loki_base.dev.model.METHOD_TYPE;
import com.bytedance.ies.android.loki_web.protocol.WebBridgeProtocol;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public abstract class WebBridgeProtocol {
    public final TransmitHandler LIZ;
    public WebView LIZIZ;
    public LokiComponentContextHolder LIZJ;
    public volatile boolean LIZLLL;

    public abstract C1519120pWd LIZ(String str, LokiComponentContextHolder lokiComponentContextHolder);

    public abstract String LIZIZ(C1519120pWd c1519120pWd, JSONObject jSONObject);

    public void LJIIIZ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    public abstract void LJIIJ(WebView webView);

    public abstract void LJIILIIL(String str, JSONObject jSONObject);

    public boolean LJIILJJIL(String str) {
        return false;
    }

    public final LokiComponentContextHolder LJ() {
        LokiComponentContextHolder lokiComponentContextHolder = this.LIZJ;
        if (lokiComponentContextHolder == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contextHolder");
        }
        return lokiComponentContextHolder;
    }

    public WebBridgeProtocol() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "WebBridgeProtocol_<init>_mainHandler");
        this.LIZ = transmitHandler;
    }

    public final String LJFF() {
        WebView webView;
        if (!this.LIZLLL && (webView = this.LIZIZ) != null) {
            try {
                return webView.getUrl();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.a.loki_web.pro12.web20", "gwevursy", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = LokiLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get url failed: ");
                sb.append(th.getMessage());
                LokiLogger.LIZ("WebBridgeProtocol", StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("unknown: exception: ");
                sb2.append(th.getMessage());
                return StringBuilderCache.release(sb2);
            }
        }
        return "unknown: destroyed or not initialize";
    }

    public final void LJII(final String str) {
        if (this.LIZLLL) {
            LokiLogger.LIZ("WebBridgeProtocol", "webview已销毁，handleJSMessage未执行");
        } else if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            LJI(str);
        } else {
            this.LIZ.post(new Runnable() { // from class: X.0pWi
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJI(str);
                }
            });
        }
    }

    public final void LJI(String str) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (str == null) {
            str = "{}";
        }
        LokiComponentContextHolder lokiComponentContextHolder = this.LIZJ;
        if (lokiComponentContextHolder == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contextHolder");
        }
        final C1519120pWd c1519120pWdLIZ = LIZ(str, lokiComponentContextHolder);
        InterfaceC1565530qjU interfaceC1565530qjU = new InterfaceC1565530qjU() { // from class: X.0pWf
            @Override // X.InterfaceC1565530qjU
            public final void onComplete(JSONObject data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.LIZ.LIZJ(null, this.LIZ.LIZIZ(c1519120pWdLIZ, data));
                Lazy lazy = LokiLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bridge call success, detail info: ");
                sb.append(c1519120pWdLIZ);
                LokiLogger.LIZ("WebBridgeProtocol", StringBuilderCache.release(sb));
                WebBridgeProtocol.LJIIIIZZ(this.LIZ.LJ(), c1519120pWdLIZ.LJIIIIZZ, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("call_from", "h5"), TuplesKt.to("state", "execute success"), TuplesKt.to("data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(data))));
                WebBridgeProtocol webBridgeProtocol = this.LIZ;
                LokiComponentContextHolder lokiComponentContextHolderLJ = webBridgeProtocol.LJ();
                long j = jCurrentTimeMillis;
                Thread threadCurrentThread = ThreadMethodProxy.currentThread();
                Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
                String name = threadCurrentThread.getName();
                Intrinsics.checkNotNullExpressionValue(name, "Thread.currentThread().name");
                C1519120pWd c1519120pWd = c1519120pWdLIZ;
                String str2 = c1519120pWd.LJIIIIZZ;
                JSONObject jSONObject = c1519120pWd.LJIIIZ;
                METHOD_STATUS method_status = METHOD_STATUS.SUCCESS;
                METHOD_TYPE method_type = METHOD_TYPE.CALL;
                webBridgeProtocol.getClass();
                WebBridgeProtocol.LJIIJJI(lokiComponentContextHolderLJ, j, name, str2, jSONObject, data, method_status, method_type);
            }

            @Override // X.InterfaceC1565530qjU
            public final void onError(int i, String message) throws JSONException {
                Intrinsics.checkNotNullParameter(message, "message");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", i);
                jSONObject.put("message", message);
                this.LIZ.LIZJ(null, this.LIZ.LIZIZ(c1519120pWdLIZ, jSONObject));
                Lazy lazy = LokiLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bridge call fail, detail info: ");
                sb.append(c1519120pWdLIZ);
                LokiLogger.LIZ("WebBridgeProtocol", StringBuilderCache.release(sb));
                WebBridgeProtocol.LJIIIIZZ(this.LIZ.LJ(), c1519120pWdLIZ.LJIIIIZZ, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("call_from", "h5"), TuplesKt.to("state", "execute error"), TuplesKt.to("msg", message)));
                WebBridgeProtocol webBridgeProtocol = this.LIZ;
                LokiComponentContextHolder lokiComponentContextHolderLJ = webBridgeProtocol.LJ();
                long j = jCurrentTimeMillis;
                Thread threadCurrentThread = ThreadMethodProxy.currentThread();
                Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
                String name = threadCurrentThread.getName();
                Intrinsics.checkNotNullExpressionValue(name, "Thread.currentThread().name");
                C1519120pWd c1519120pWd = c1519120pWdLIZ;
                String str2 = c1519120pWd.LJIIIIZZ;
                JSONObject jSONObject2 = c1519120pWd.LJIIIZ;
                METHOD_STATUS method_status = METHOD_STATUS.FAIL;
                METHOD_TYPE method_type = METHOD_TYPE.CALL;
                webBridgeProtocol.getClass();
                WebBridgeProtocol.LJIIJJI(lokiComponentContextHolderLJ, j, name, str2, jSONObject2, jSONObject, method_status, method_type);
            }

            @Override // X.InterfaceC1565530qjU
            public final void onError(int i, String message, JSONObject data) throws JSONException {
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(data, "data");
                data.put("code", i);
                data.put("message", message);
                this.LIZ.LIZJ(null, this.LIZ.LIZIZ(c1519120pWdLIZ, data));
                Lazy lazy = LokiLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bridge call fail, detail info: ");
                sb.append(c1519120pWdLIZ);
                LokiLogger.LIZ("WebBridgeProtocol", StringBuilderCache.release(sb));
                WebBridgeProtocol.LJIIIIZZ(this.LIZ.LJ(), c1519120pWdLIZ.LJIIIIZZ, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("call_from", "h5"), TuplesKt.to("state", "execute error"), TuplesKt.to("msg", message)));
                WebBridgeProtocol webBridgeProtocol = this.LIZ;
                LokiComponentContextHolder lokiComponentContextHolderLJ = webBridgeProtocol.LJ();
                long j = jCurrentTimeMillis;
                Thread threadCurrentThread = ThreadMethodProxy.currentThread();
                Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
                String name = threadCurrentThread.getName();
                Intrinsics.checkNotNullExpressionValue(name, "Thread.currentThread().name");
                C1519120pWd c1519120pWd = c1519120pWdLIZ;
                String str2 = c1519120pWd.LJIIIIZZ;
                JSONObject jSONObject = c1519120pWd.LJIIIZ;
                METHOD_STATUS method_status = METHOD_STATUS.FAIL;
                METHOD_TYPE method_type = METHOD_TYPE.CALL;
                webBridgeProtocol.getClass();
                WebBridgeProtocol.LJIIJJI(lokiComponentContextHolderLJ, j, name, str2, jSONObject, data, method_status, method_type);
            }
        };
        Function1<Throwable, Unit> function1 = new Function1<Throwable, Unit>() { // from class: com.bytedance.ies.android.loki_web.protocol.WebBridgeProtocol$handleJSBridgeInternal$reject$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) throws JSONException {
                METHOD_STATUS method_status;
                Throwable it = th;
                Intrinsics.checkNotNullParameter(it, "it");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", 0);
                String message = it.getMessage();
                if (message == null) {
                    message = "not found";
                }
                jSONObject.put("msg", message);
                this.this$0.LIZJ(null, this.this$0.LIZIZ(c1519120pWdLIZ, jSONObject));
                Lazy lazy = LokiLogger.LIZ;
                LokiLogger.LIZIZ("WebBridgeProtocol", "LokiBridge.call reject", it);
                WebBridgeProtocol.LJIIIIZZ(this.this$0.LJ(), c1519120pWdLIZ.LJIIIIZZ, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("call_from", "h5"), TuplesKt.to("msg", "LokiBridge call reject")));
                WebBridgeProtocol webBridgeProtocol = this.this$0;
                LokiComponentContextHolder lokiComponentContextHolderLJ = webBridgeProtocol.LJ();
                long j = jCurrentTimeMillis;
                Thread threadCurrentThread = ThreadMethodProxy.currentThread();
                Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
                String name = threadCurrentThread.getName();
                Intrinsics.checkNotNullExpressionValue(name, "Thread.currentThread().name");
                C1519120pWd c1519120pWd = c1519120pWdLIZ;
                String str2 = c1519120pWd.LJIIIIZZ;
                JSONObject jSONObject2 = c1519120pWd.LJIIIZ;
                if (Intrinsics.areEqual(it.getMessage(), "cannot_find")) {
                    method_status = METHOD_STATUS.NOT_FOUND;
                } else {
                    method_status = METHOD_STATUS.FAIL;
                }
                METHOD_TYPE method_type = METHOD_TYPE.CALL;
                webBridgeProtocol.getClass();
                WebBridgeProtocol.LJIIJJI(lokiComponentContextHolderLJ, j, name, str2, jSONObject2, jSONObject, method_status, method_type);
                return Unit.INSTANCE;
            }
        };
        LokiComponentContextHolder lokiComponentContextHolder2 = this.LIZJ;
        if (lokiComponentContextHolder2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contextHolder");
        }
        LJIIIIZZ(lokiComponentContextHolder2, c1519120pWdLIZ.LJIIIIZZ, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c1519120pWdLIZ.LJIIIZ))));
        InterfaceC1519450pXA interfaceC1519450pXA = (InterfaceC1519450pXA) C1519210pWm.LIZ(InterfaceC1519450pXA.class);
        if (interfaceC1519450pXA != null) {
            interfaceC1519450pXA.LIZJ(c1519120pWdLIZ.LJIIIIZZ, c1519120pWdLIZ.LJIIIZ, c1519120pWdLIZ.LJIIJ, interfaceC1565530qjU, function1);
        }
    }

    public final void LIZJ(final ValueCallback valueCallback, final String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            LIZLLL(valueCallback, url);
        } else {
            this.LIZ.post(new Runnable() { // from class: X.0pWh
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZLLL(valueCallback, url);
                }
            });
        }
    }

    public final void LIZLLL(ValueCallback valueCallback, String str) {
        if (this.LIZLLL) {
            Lazy lazy = LokiLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("webview已销毁，evaluateJavaScriptInternal未执行，url: ");
            sb.append(str);
            LokiLogger.LIZIZ("WebBridgeProtocol", StringBuilderCache.release(sb), null);
            return;
        }
        try {
            WebView webView = this.LIZIZ;
            if (webView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webView");
            }
            webView.evaluateJavascript(str, valueCallback);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.a.loki_web.pro12.web20", "evajascr2int1", "java/lang/Throwable", ProfileManager.VERSION);
            Lazy lazy2 = LokiLogger.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("webview.evaluateJavascript失败：");
            sb2.append(th.getMessage());
            LokiLogger.LIZIZ("WebBridgeProtocol", StringBuilderCache.release(sb2), null);
        }
    }

    public static void LJIIIIZZ(LokiComponentContextHolder lokiComponentContextHolder, String str, Map map) {
        String str2 = str;
        if (str2 == null) {
            str2 = "";
        }
        C1519230pWo.LIZ(16, "bridge_process", str2, lokiComponentContextHolder.LJ.LJI(), null, map);
    }

    public static void LJIIJJI(LokiComponentContextHolder recordMethodInvoke, long j, String threadName, String func, JSONObject params, JSONObject jSONObject, METHOD_STATUS status, METHOD_TYPE type) {
        Intrinsics.checkNotNullParameter(recordMethodInvoke, "$this$recordMethodInvoke");
        Intrinsics.checkNotNullParameter(threadName, "threadName");
        Intrinsics.checkNotNullParameter(func, "func");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(type, "type");
        InterfaceC1519220pWn interfaceC1519220pWn = recordMethodInvoke.LIZLLL;
        if (interfaceC1519220pWn != null) {
            new C1519150pWg(type, j, threadName, func, params, jSONObject, status, System.currentTimeMillis() - j);
            interfaceC1519220pWn.LIZ();
        }
    }
}
