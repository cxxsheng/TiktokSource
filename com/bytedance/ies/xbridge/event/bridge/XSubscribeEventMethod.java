package com.bytedance.ies.xbridge.event.bridge;

import X.AbstractC523930KZw;
import X.C523920KZv;
import X.C531370Klw;
import X.C617760O4t;
import X.InterfaceC523950KZy;
import X.InterfaceC524090KaC;
import android.app.Activity;
import android.content.Context;
import android.view.Window;
import android.webkit.WebView;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.api.IContainerIDProvider;
import com.bytedance.ies.xbridge.event.AppEvent;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Subscriber;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.ies.xbridge.model.results.XDefaultResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeMethodHelper;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class XSubscribeEventMethod extends AbstractC523930KZw implements StatefulMethod {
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

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public void release() {
        super.release();
        EventCenter.release(getContainerId());
    }

    @Override // X.AbstractC523930KZw
    public void handle(C523920KZv params, InterfaceC523950KZy callback, XBridgePlatformType type) {
        WebView webView;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        String containerId = getContainerId();
        String str = params.LIZ;
        Window window = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eventName");
            str = null;
        }
        long j = params.LIZIZ;
        XBridgeMethod.JsEventDelegate jsEventDelegate = (XBridgeMethod.JsEventDelegate) provideContext(XBridgeMethod.JsEventDelegate.class);
        IESJsBridge iESJsBridge = (IESJsBridge) provideContext(IESJsBridge.class);
        if (iESJsBridge != null) {
            webView = iESJsBridge.getWebView();
        } else {
            webView = null;
        }
        AppEvent appEventLIZ = C531370Klw.LIZ(str);
        if (appEventLIZ != null) {
            appEventLIZ.active();
        }
        if (Intrinsics.areEqual(str, AppEvent.KeyboardStatusChange.getEventName())) {
            Context context = getContext();
            XBridgeMethodHelper.INSTANCE.getClass();
            Activity activityLIZ = XBridgeMethodHelper.LIZ(context);
            AppEvent appEventLIZ2 = C531370Klw.LIZ(str);
            if (appEventLIZ2 != null && appEventLIZ2.isActive()) {
                if (activityLIZ != null) {
                    window = activityLIZ.getWindow();
                }
                C617760O4t.LIZIZ(context, window, new InterfaceC524090KaC() { // from class: X.0KJi
                    @Override // X.InterfaceC524090KaC
                    public final void LIZ(int i) {
                        String eventName = AppEvent.KeyboardStatusChange.getEventName();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        Pair[] pairArr = new Pair[2];
                        boolean z = false;
                        pairArr[0] = TuplesKt.to("height1", Integer.valueOf(i));
                        if (i != 0) {
                            z = true;
                        }
                        pairArr[1] = TuplesKt.to("visible", Boolean.valueOf(z));
                        EventCenter.enqueueEvent(new Event(eventName, jCurrentTimeMillis, new DefaultXReadableMapImpl(new JSONObject(MapsKt__MapsKt.mapOf(pairArr)))));
                    }
                });
            }
        }
        EventCenter.registerSubscriber(new Subscriber(containerId, j, jsEventDelegate, webView), str);
        callback.onSuccess(new XDefaultResultModel(), "");
    }
}
