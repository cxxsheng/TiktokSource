package com.tt.miniapp.report.usability.communication;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.view.webcore.BaseWebView;
import com.tt.miniapp.view.webcore.NestWebView;
import com.tt.miniapphost.util.JsonBuilder;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS206S0101000_11;
import kotlin.jvm.internal.ALambdaS78S0301000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ExtendInfoMessenger {
    public final BdpAppContext appContext;
    public final HashSet<Integer> fetchingIds;
    public final long messageTimeOut;
    public final HashMap<Integer, BlankErrorLatch> pageLatches;

    public static final class BlankErrorLatch {
        public final AbsentValue<Unit> jscResult;
        public final AbsentValue<Unit> webViewResult;

        private Object[] getObjects() {
            return new Object[]{this.jscResult, this.webViewResult};
        }

        public final BlankErrorLatch copy(AbsentValue<Unit> jscResult, AbsentValue<Unit> webViewResult) {
            Intrinsics.checkNotNullParameter(jscResult, "jscResult");
            Intrinsics.checkNotNullParameter(webViewResult, "webViewResult");
            return new BlankErrorLatch(jscResult, webViewResult);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof BlankErrorLatch) {
                return CheckNpe.checkEqual(((BlankErrorLatch) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("ExtendInfoMessenger$BlankErrorLatch:%s,%s", getObjects());
        }

        public final AbsentValue<Unit> getJscResult() {
            return this.jscResult;
        }

        public final AbsentValue<Unit> getWebViewResult() {
            return this.webViewResult;
        }

        public BlankErrorLatch(AbsentValue<Unit> jscResult, AbsentValue<Unit> webViewResult) {
            Intrinsics.checkNotNullParameter(jscResult, "jscResult");
            Intrinsics.checkNotNullParameter(webViewResult, "webViewResult");
            this.jscResult = jscResult;
            this.webViewResult = webViewResult;
        }
    }

    public final synchronized boolean isFetchingMessage(int i) {
        return this.fetchingIds.contains(Integer.valueOf(i));
    }

    public final synchronized void onWebViewDestroyed(int i) {
        this.pageLatches.remove(Integer.valueOf(i));
    }

    public final void fetchMessageFromJsc(int i) {
        JsRuntimeService jsRuntimeService = (JsRuntimeService) this.appContext.getService(JsRuntimeService.class);
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.put("webviewId", Integer.valueOf(i));
        jsRuntimeService.sendMsgToJsCore("onPageBlank", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jsonBuilder.build()), i);
    }

    public final void onJscMessageReceived(int i) {
        AbsentValue<Unit> jscResult;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Jsc message received: ");
        sb.append(i);
        BdpLogger.i("ErrorInfoMessenger", StringBuilderCache.release(sb));
        BlankErrorLatch blankErrorLatch = this.pageLatches.get(Integer.valueOf(i));
        if (blankErrorLatch != null && (jscResult = blankErrorLatch.getJscResult()) != null) {
            jscResult.setValueIfAbsent(null);
        }
    }

    public final void onWebViewMessageReceived(int i) {
        AbsentValue<Unit> webViewResult;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WebView message received: ");
        sb.append(i);
        BdpLogger.i("ErrorInfoMessenger", StringBuilderCache.release(sb));
        BlankErrorLatch blankErrorLatch = this.pageLatches.get(Integer.valueOf(i));
        if (blankErrorLatch != null && (webViewResult = blankErrorLatch.getWebViewResult()) != null) {
            webViewResult.setValueIfAbsent(null);
        }
    }

    public final synchronized Chain<Throwable> fetchMessageFromTmaRuntime(int i) {
        if (this.fetchingIds.contains(Integer.valueOf(i))) {
            return null;
        }
        this.fetchingIds.add(Integer.valueOf(i));
        AbsentValue absentValue = new AbsentValue();
        AbsentValue absentValue2 = new AbsentValue();
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnCPU();
        return chainCreate.map(new ALambdaS78S0301000_11(this, (ExtendInfoMessenger) i, (int) absentValue, (AbsentValue<Unit>) absentValue2, (AbsentValue<Unit>) 4)).waitIfAbsent(absentValue, this.messageTimeOut).waitIfAbsent(absentValue2, this.messageTimeOut).certain(new ALambdaS206S0101000_11(this, i, 1));
    }

    public final void fetchMessageFromWebView(int i) {
        BaseWebView webView;
        NestWebView nestWebView;
        WebViewManager.IRender render = ((WebViewManager) this.appContext.getService(WebViewManager.class)).getRender(i);
        if (render != null) {
            webView = render.getWebView();
        } else {
            webView = null;
        }
        if ((webView instanceof NestWebView) && (nestWebView = (NestWebView) webView) != null) {
            JsonBuilder jsonBuilder = new JsonBuilder();
            jsonBuilder.put("webviewId", Integer.valueOf(i));
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jsonBuilder.build());
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JsonBuilder().put(WEBVIE…ageId).build().toString()");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ttJSBridge.subscribeHandler('");
            sb.append("onPageBlank");
            sb.append("',");
            sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            sb.append(')');
            nestWebView.forceEvaluateJavascript(StringBuilderCache.release(sb), true, null);
        }
    }

    public ExtendInfoMessenger(BdpAppContext appContext, long j) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        this.messageTimeOut = j;
        this.pageLatches = new HashMap<>();
        this.fetchingIds = new HashSet<>();
    }
}
