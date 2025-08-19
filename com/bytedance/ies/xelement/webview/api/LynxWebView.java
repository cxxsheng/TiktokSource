package com.bytedance.ies.xelement.webview.api;

import X.C1CCV;
import X.C1CCW;
import X.C2145008Lt;
import X.InterfaceC2218101Bkr;
import X.InterfaceC2220111Bo6;
import Y.ARunnableS383S0100000_47;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.webkit.WebResourceError;
import android.webkit.WebView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.view.AndroidView;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import com.lynx.tasm.event.LynxDetailEvent;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes43.dex */
public final class LynxWebView extends UISimpleView<C2145008Lt> {
    public static final C1CCW Companion = new Object() { // from class: X.1CCW
    };
    public InterfaceC2220111Bo6 provider;
    public String type;
    public String url;
    public WebView webView;
    public HashMap<String, Object> webViewParams;
    public C1CCV webViewService;

    public final InterfaceC2220111Bo6 getProvider() {
        return this.provider;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        super.destroy();
        WebView webView = this.webView;
        if (webView != null) {
            webView.destroy();
        }
        this.webView = null;
        C1CCV c1ccv = this.webViewService;
        if (c1ccv != null) {
            c1ccv.destroy();
        }
        this.webViewService = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.1CCS] */
    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onNodeReady() {
        C1CCV c1ccvLIZ;
        super.onNodeReady();
        if (this.webViewService == null) {
            InterfaceC2220111Bo6 interfaceC2220111Bo6 = this.provider;
            WebView webView = null;
            if (interfaceC2220111Bo6 != null) {
                String str = this.type;
                LynxContext mContext = this.mContext;
                Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
                c1ccvLIZ = interfaceC2220111Bo6.LIZ(mContext, str);
            } else {
                c1ccvLIZ = null;
            }
            this.webViewService = c1ccvLIZ;
            if (c1ccvLIZ != null) {
                c1ccvLIZ.setParams();
            }
            C1CCV c1ccv = this.webViewService;
            if (c1ccv != null) {
                c1ccv.LIZ();
            }
            C1CCV c1ccv2 = this.webViewService;
            if (c1ccv2 != 0) {
                c1ccv2.LIZJ(new InterfaceC2218101Bkr() { // from class: X.1CCS
                    @Override // X.InterfaceC2218101Bkr
                    public final void LIZ() {
                        C1CCV c1ccv3 = this.LIZ.webViewService;
                        if (c1ccv3 != null) {
                            c1ccv3.LIZIZ("(function() {   window.addEventListener('message', function(event) {       window.LynxWebViewBridge.onMessageReceived(event.data);   });})();");
                        }
                        this.LIZ.getLynxContext().getEventEmitter().sendCustomEvent(new LynxDetailEvent(this.LIZ.getSign(), TrackLoadSettingsAtom.TYPE));
                    }

                    @Override // X.InterfaceC2218101Bkr
                    public final void LIZIZ(String message) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        EventEmitter eventEmitter = this.LIZ.getLynxContext().getEventEmitter();
                        LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(this.LIZ.getSign(), "message");
                        lynxDetailEvent.addDetail("msg", message);
                        eventEmitter.sendCustomEvent(lynxDetailEvent);
                    }

                    @Override // X.InterfaceC2218101Bkr
                    public final void LIZJ(WebResourceError webResourceError) {
                        Integer numValueOf;
                        EventEmitter eventEmitter = this.LIZ.getLynxContext().getEventEmitter();
                        LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(this.LIZ.getSign(), "error");
                        CharSequence description = null;
                        if (webResourceError != null) {
                            numValueOf = Integer.valueOf(webResourceError.getErrorCode());
                        } else {
                            numValueOf = null;
                        }
                        lynxDetailEvent.addDetail("errorCode", numValueOf);
                        if (webResourceError != null) {
                            description = webResourceError.getDescription();
                        }
                        lynxDetailEvent.addDetail("errorMsg", String.valueOf(description));
                        eventEmitter.sendCustomEvent(lynxDetailEvent);
                    }
                });
            }
            C1CCV c1ccv3 = this.webViewService;
            if (c1ccv3 != null) {
                webView = c1ccv3.getWebView();
            }
            this.webView = webView;
            if (webView != null) {
                ((ViewGroup) this.mView).addView(webView, new ViewGroup.LayoutParams(-1, -1));
            }
        }
        TimonTransmit.android_view_View_post(this.mView, new ARunnableS383S0100000_47(this, 28));
    }

    @LynxProp(name = "enable-debug")
    public final void setDebug(boolean z) {
        WebView.setWebContentsDebuggingEnabled(z);
    }

    public final void setProvider(InterfaceC2220111Bo6 interfaceC2220111Bo6) {
        this.provider = interfaceC2220111Bo6;
    }

    @LynxProp(name = "src")
    public final void setSrc(String str) {
        this.url = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final void setType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }

    @LynxProp(name = "webview-type")
    public final void setWebViewType(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxWebView(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.type = "default";
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.08Lt] */
    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public C2145008Lt createView(final Context context) {
        if (context == null) {
            return null;
        }
        return new AndroidView(context) { // from class: X.08Lt
            {
                new LinkedHashMap();
            }

            @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.xe.we.api.WebViewContainer", "com_bytedance_ies_xelement_webview_api_WebViewContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.View
            public final void onMeasure(int i, int i2) {
                super.onMeasure(i, i2);
                if (getChildCount() > 0) {
                    getChildAt(0).measure(i, i2);
                }
            }

            @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.ViewGroup, android.view.View
            public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
                super.onLayout(z, i, i2, i3, i4);
                if (getChildCount() > 0) {
                    getChildAt(0).layout(0, 0, getWidth(), getHeight());
                }
            }
        };
    }

    @LynxProp(name = "params")
    public final void setParams(ReadableMap readableMap) {
        HashMap<String, Object> mapAsHashMap;
        if (readableMap != null) {
            mapAsHashMap = readableMap.asHashMap();
        } else {
            mapAsHashMap = null;
        }
        this.webViewParams = mapAsHashMap;
    }

    /* renamed from: onNodeReady$lambda-2, reason: not valid java name */
    public static final void m570onNodeReady$lambda2(LynxWebView this$0) {
        C1CCV c1ccv;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String str = this$0.url;
        if (str != null && (c1ccv = this$0.webViewService) != null) {
            c1ccv.loadUrl(str);
        }
    }

    @LynxUIMethod
    public final void reload(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        C1CCV c1ccv = this.webViewService;
        if (c1ccv != null) {
            c1ccv.reload();
        }
        if (callback != null) {
            callback.invoke(0);
        }
    }

    @LynxUIMethod
    public final void eval(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        String string = params.getString("func");
        if (string != null) {
            C1CCV c1ccv = this.webViewService;
            if (c1ccv != null) {
                c1ccv.LIZIZ(string);
            }
            if (callback != null) {
                callback.invoke(0);
                return;
            }
            return;
        }
        if (callback == null) {
            return;
        }
        callback.invoke(4, "params error");
    }
}
