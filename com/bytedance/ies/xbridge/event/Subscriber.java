package com.bytedance.ies.xbridge.event;

import android.webkit.WebView;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgeMethod;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class Subscriber {
    public final String containerID;
    public IDLXBridgeMethod.JSEventDelegate idlJsEventDelegate;
    public final XBridgeMethod.JsEventDelegate jsEventDelegate;
    public final long timestamp;
    public final WebView webView;

    public final String getContainerID() {
        return this.containerID;
    }

    public final IDLXBridgeMethod.JSEventDelegate getIdlJsEventDelegate() {
        return this.idlJsEventDelegate;
    }

    public final XBridgeMethod.JsEventDelegate getJsEventDelegate() {
        return this.jsEventDelegate;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final WebView getWebView() {
        return this.webView;
    }

    public int hashCode() {
        return this.containerID.hashCode();
    }

    public final void setIdlJsEventDelegate(IDLXBridgeMethod.JSEventDelegate jSEventDelegate) {
        this.idlJsEventDelegate = jSEventDelegate;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof Subscriber)) {
            return false;
        }
        Subscriber subscriber = (Subscriber) obj;
        if (Intrinsics.areEqual(this.containerID, subscriber.containerID) && this.containerID.length() > 0) {
            return true;
        }
        if (!Intrinsics.areEqual(this.containerID, subscriber.containerID) || !Intrinsics.areEqual(this.webView, subscriber.webView) || this.webView == null) {
            return false;
        }
        return true;
    }

    public Subscriber(String containerID, long j, XBridgeMethod.JsEventDelegate jsEventDelegate, WebView webView) {
        Intrinsics.checkNotNullParameter(containerID, "containerID");
        this.containerID = containerID;
        this.timestamp = j;
        this.jsEventDelegate = jsEventDelegate;
        this.webView = webView;
    }
}
