package com.bytedance.webx.monitor.jsb2;

import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.WebView;
import com.bytedance.android.monitorV2.entity.JSBError;
import com.bytedance.android.monitorV2.executor.HybridMonitorExecutor;
import com.bytedance.android.monitorV2.webview.WebViewMonitorHelper;
import com.bytedance.ies.web.jsbridge2.IMethodInvocationListener;
import com.bytedance.ies.web.jsbridge2.Js2JavaCall;
import com.bytedance.ies.web.jsbridge2.TimeLineEvent;
import com.bytedance.ies.web.jsbridge2.TimeLineEventSummary;
import com.bytedance.webx.monitor.jsb2.MonitorJSBListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.SoftReference;
import java.util.List;

/* loaded from: classes26.dex */
public class MonitorJSBListener implements IMethodInvocationListener {
    public final SoftReference<WebView> LIZ;

    @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
    public final /* synthetic */ void onRejected(Js2JavaCall js2JavaCall, int i, Object obj) {
        IMethodInvocationListener.CC.$default$onRejected(this, js2JavaCall, i, obj);
    }

    public MonitorJSBListener(WebView webView) {
        this.LIZ = new SoftReference<>(webView);
    }

    @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
    public final void onInvoked(String str, final String str2) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        HybridMonitorExecutor.INSTANCE.submit(new Runnable() { // from class: X.0pXd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                WebView webView = this.c.LIZ.get();
                if (webView != null && !TextUtils.isEmpty(str2)) {
                    C1519810pXk c1519810pXk = new C1519810pXk();
                    c1519810pXk.LIZ = str2;
                    c1519810pXk.LIZIZ = 0;
                    c1519810pXk.LJFF = 0L;
                    WebViewMonitorHelper.getInstance().handleJSBInfo(webView, c1519810pXk);
                }
            }
        });
    }

    @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
    public final void onInvoked(String str, final String str2, final TimeLineEventSummary timeLineEventSummary) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        HybridMonitorExecutor.INSTANCE.submit(new Runnable() { // from class: X.0pXb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                long elapsedTimestamp;
                List<TimeLineEvent> list;
                WebView webView = this.d.LIZ.get();
                if (webView != null && !TextUtils.isEmpty(str2)) {
                    TimeLineEventSummary timeLineEventSummary2 = timeLineEventSummary;
                    if (timeLineEventSummary2 != null && (list = timeLineEventSummary2.jsbCallTimeLineEvents) != null) {
                        for (TimeLineEvent timeLineEvent : list) {
                            if (timeLineEvent != null && TimeLineEvent.Constants.LABEL_CREATE_JAVA_CALL.equals(timeLineEvent.getLabel())) {
                                elapsedTimestamp = timeLineEvent.getElapsedTimestamp();
                                break;
                            }
                        }
                        elapsedTimestamp = 0;
                    } else {
                        elapsedTimestamp = 0;
                    }
                    C1519810pXk c1519810pXk = new C1519810pXk();
                    c1519810pXk.LIZ = str2;
                    c1519810pXk.LIZIZ = 0;
                    c1519810pXk.LJFF = elapsedTimestamp;
                    if (elapsedTimestamp != 0) {
                        long j = jElapsedRealtime;
                        c1519810pXk.LJI = j;
                        c1519810pXk.LJ = j - elapsedTimestamp;
                    }
                    WebViewMonitorHelper.getInstance().handleJSBInfo(webView, c1519810pXk);
                }
            }
        });
    }

    @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
    public final void onRejected(String str, final String str2, final int i) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        HybridMonitorExecutor.INSTANCE.submit(new Runnable(str2, i, jElapsedRealtime) { // from class: X.0pXc
            public CallbackRunnable _d_p;
            public final /* synthetic */ String a;
            public final /* synthetic */ int b;

            @Override // java.lang.Runnable
            public final void run() {
                int i2;
                WebView webView = this.c.LIZ.get();
                if (webView != null && !TextUtils.isEmpty(this.a)) {
                    C1519810pXk c1519810pXk = new C1519810pXk();
                    c1519810pXk.LIZ = this.a;
                    MonitorJSBListener monitorJSBListener = this.c;
                    int i3 = this.b;
                    monitorJSBListener.getClass();
                    int i4 = 3;
                    if (i3 != 1) {
                        if (i3 != 2) {
                            i2 = 3;
                        } else {
                            i2 = 2;
                        }
                    } else {
                        i2 = 1;
                    }
                    c1519810pXk.LIZIZ = i2;
                    c1519810pXk.LJFF = 0L;
                    WebViewMonitorHelper.getInstance().handleJSBInfo(webView, c1519810pXk);
                    JSBError jSBError = new JSBError();
                    jSBError.bridgeName = this.a;
                    MonitorJSBListener monitorJSBListener2 = this.c;
                    int i5 = this.b;
                    monitorJSBListener2.getClass();
                    if (i5 != 1) {
                        if (i5 == 2) {
                            i4 = 2;
                        }
                    } else {
                        i4 = 1;
                    }
                    jSBError.errorCode = i4;
                    WebViewMonitorHelper.getInstance().handleJSBError(webView, jSBError);
                }
            }
        });
    }

    @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
    public final void onRejected(String str, String str2, int i, String str3) {
        onRejected(str, str2, i);
    }

    @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
    public final void onRejected(String str, final String str2, final int i, final String str3, final TimeLineEventSummary timeLineEventSummary) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        HybridMonitorExecutor.INSTANCE.submit(new Runnable() { // from class: X.0pXa
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                long elapsedTimestamp;
                int i2;
                List<TimeLineEvent> list;
                WebView webView = this.f.LIZ.get();
                if (webView != null && !TextUtils.isEmpty(str2)) {
                    TimeLineEventSummary timeLineEventSummary2 = timeLineEventSummary;
                    if (timeLineEventSummary2 != null && (list = timeLineEventSummary2.jsbCallTimeLineEvents) != null) {
                        for (TimeLineEvent timeLineEvent : list) {
                            if (timeLineEvent != null && TimeLineEvent.Constants.LABEL_CREATE_JAVA_CALL.equals(timeLineEvent.getLabel())) {
                                elapsedTimestamp = timeLineEvent.getElapsedTimestamp();
                                break;
                            }
                        }
                        elapsedTimestamp = 0;
                    } else {
                        elapsedTimestamp = 0;
                    }
                    C1519810pXk c1519810pXk = new C1519810pXk();
                    c1519810pXk.LIZ = str2;
                    MonitorJSBListener monitorJSBListener = this.f;
                    int i3 = i;
                    monitorJSBListener.getClass();
                    int i4 = 3;
                    if (i3 != 1) {
                        if (i3 != 2) {
                            i2 = 3;
                        } else {
                            i2 = 2;
                        }
                    } else {
                        i2 = 1;
                    }
                    c1519810pXk.LIZIZ = i2;
                    c1519810pXk.LIZJ = str3;
                    c1519810pXk.LJFF = elapsedTimestamp;
                    if (elapsedTimestamp != 0) {
                        long j = jElapsedRealtime;
                        c1519810pXk.LJI = j;
                        c1519810pXk.LJ = j - elapsedTimestamp;
                    }
                    WebViewMonitorHelper.getInstance().handleJSBInfo(webView, c1519810pXk);
                    JSBError jSBError = new JSBError();
                    jSBError.bridgeName = str2;
                    MonitorJSBListener monitorJSBListener2 = this.f;
                    int i5 = i;
                    monitorJSBListener2.getClass();
                    if (i5 != 1) {
                        if (i5 == 2) {
                            i4 = 2;
                        }
                    } else {
                        i4 = 1;
                    }
                    jSBError.errorCode = i4;
                    jSBError.errorMessage = str3;
                    WebViewMonitorHelper.getInstance().handleJSBError(webView, jSBError);
                }
            }
        });
    }
}
