package com.bytedance.ies.xbridge.event.bridge;

import X.AbstractC531390Kly;
import X.C531370Klw;
import X.C531420Km1;
import X.C617760O4t;
import X.InterfaceC531450Km4;
import android.content.Context;
import android.webkit.WebView;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.api.IContainerIDProvider;
import com.bytedance.ies.xbridge.event.AppEvent;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Subscriber;
import com.bytedance.ies.xbridge.model.results.XDefaultResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeMethodHelper;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class XUnsubscribeEventMethod extends AbstractC531390Kly implements StatefulMethod {
    private final String getContainerId() {
        String strProvideContainerID;
        IContainerIDProvider hostContainerID = getHostContainerID();
        if (hostContainerID == null || (strProvideContainerID = hostContainerID.provideContainerID()) == null) {
            return "";
        }
        return strProvideContainerID;
    }

    private final Context getContext() {
        return (Context) provideContext(Context.class);
    }

    private final IContainerIDProvider getHostContainerID() {
        return (IContainerIDProvider) provideContext(IContainerIDProvider.class);
    }

    @Override // X.AbstractC531390Kly
    public void handle(C531420Km1 params, InterfaceC531450Km4 callback, XBridgePlatformType type) {
        IESJsBridge iESJsBridge;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        String str = params.LIZ;
        WebView webView = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eventName");
            str = null;
        }
        String containerId = getContainerId();
        long jCurrentTimeMillis = System.currentTimeMillis();
        XBridgeMethod.JsEventDelegate jsEventDelegate = (XBridgeMethod.JsEventDelegate) provideContext(XBridgeMethod.JsEventDelegate.class);
        if (containerId.length() == 0 && (iESJsBridge = (IESJsBridge) provideContext(IESJsBridge.class)) != null) {
            webView = iESJsBridge.getWebView();
        }
        AppEvent appEventLIZ = C531370Klw.LIZ(str);
        if (appEventLIZ != null) {
            appEventLIZ.unActive();
        }
        if (Intrinsics.areEqual(str, AppEvent.KeyboardStatusChange.getEventName())) {
            Context context = getContext();
            XBridgeMethodHelper.INSTANCE.getClass();
            C617760O4t.LIZJ(XBridgeMethodHelper.LIZ(context));
        }
        EventCenter.unregisterSubscriber(new Subscriber(containerId, jCurrentTimeMillis, jsEventDelegate, webView), str);
        callback.onSuccess(new XDefaultResultModel(), "");
    }
}
