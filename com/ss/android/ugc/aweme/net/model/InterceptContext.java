package com.ss.android.ugc.aweme.net.model;

import android.webkit.WebView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class InterceptContext<Q, R> {
    public final JSONObject LIZ;
    public InterceptActionEnum action;
    public RuntimeException exception;
    public Q request;
    public R response;
    public WebView webView;

    public InterceptContext() {
        this(null, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InterceptContext)) {
            return false;
        }
        InterceptContext interceptContext = (InterceptContext) obj;
        return Intrinsics.areEqual(this.request, interceptContext.request) && Intrinsics.areEqual(this.response, interceptContext.response) && Intrinsics.areEqual(this.webView, interceptContext.webView) && Intrinsics.areEqual(this.LIZ, interceptContext.LIZ) && Intrinsics.areEqual(this.exception, interceptContext.exception) && this.action == interceptContext.action;
    }

    public final int hashCode() {
        Q q = this.request;
        int iHashCode = (q == null ? 0 : q.hashCode()) * 31;
        R r = this.response;
        int iHashCode2 = (iHashCode + (r == null ? 0 : r.hashCode())) * 31;
        WebView webView = this.webView;
        int iHashCode3 = (iHashCode2 + (webView == null ? 0 : webView.hashCode())) * 31;
        JSONObject jSONObject = this.LIZ;
        int iHashCode4 = (iHashCode3 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        RuntimeException runtimeException = this.exception;
        return ((iHashCode4 + (runtimeException != null ? runtimeException.hashCode() : 0)) * 31) + this.action.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InterceptContext(request=");
        sb.append(this.request);
        sb.append(", response=");
        sb.append(this.response);
        sb.append(", webView=");
        sb.append(this.webView);
        sb.append(", extra=");
        sb.append(this.LIZ);
        sb.append(", exception=");
        sb.append(this.exception);
        sb.append(", action=");
        sb.append(this.action);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final InterceptActionEnum getAction() {
        return this.action;
    }

    public final RuntimeException getException() {
        return this.exception;
    }

    public final Q getRequest() {
        return this.request;
    }

    public final R getResponse() {
        return this.response;
    }

    public final WebView getWebView() {
        return this.webView;
    }

    public final void LIZIZ(Q q) {
        this.request = q;
    }

    public final void LIZJ(R r) {
        this.response = r;
    }

    public final void LIZ(InterceptActionEnum interceptActionEnum) {
        Intrinsics.checkNotNullParameter(interceptActionEnum, "<set-?>");
        this.action = interceptActionEnum;
    }

    public /* synthetic */ InterceptContext(Object obj, int i) {
        this((i & 1) != 0 ? null : obj, null, null, null, null, (i & 32) != 0 ? InterceptActionEnum.CONTINUE : null);
    }

    public InterceptContext(Q q, R r, WebView webView, JSONObject jSONObject, RuntimeException runtimeException, InterceptActionEnum action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.request = q;
        this.response = r;
        this.webView = webView;
        this.LIZ = jSONObject;
        this.exception = runtimeException;
        this.action = action;
    }
}
