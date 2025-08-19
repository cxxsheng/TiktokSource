package com.bytedance.caijing.sdk.infra.base.impl.jsb.h5jsb;

import android.app.Activity;
import android.net.Uri;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.caijing.sdk.infra.base.api.container.ContainerService;
import com.bytedance.caijing.sdk.infra.base.api.container.IJSBCallback;
import com.bytedance.caijing.sdk.infra.base.api.container.IJSBMethod;
import com.bytedance.caijing.sdk.infra.base.api.container.interfaceWrapper.IJSBContext;
import com.bytedance.caijing.sdk.infra.base.api.container.interfaceWrapper.IJSBWebView;
import com.bytedance.caijing.sdk.infra.base.api.container.interfaceWrapper.JSBResult;
import com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.ContainerName;
import com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.ContainerType;
import com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.IContainerContext;
import com.bytedance.caijing.sdk.infra.base.api.container.view.CJJSBModuleView;
import com.bytedance.caijing.sdk.infra.base.api.container.view.IJSBModule;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.IPluginJSBHelper;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.PlugInContainerService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.h5jsb.geninfo.CJJsbError;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.utils.ContainerUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sdk.bridge.annotation.BridgeContext;
import com.bytedance.sdk.bridge.annotation.BridgeMethod;
import com.bytedance.sdk.bridge.annotation.BridgeParam;
import com.bytedance.sdk.bridge.js.webview.IWebView;
import com.bytedance.sdk.bridge.model.BridgeResult;
import com.bytedance.sdk.bridge.model.IBridgeContext;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class CJJSBModule implements IJSBModule {
    public Activity LIZ;
    public CJJSBModuleView LIZIZ;
    public String LIZJ = "";
    public final IPluginJSBHelper LIZLLL;
    public IJSBMethod LJ;

    public class IWebViewWrapper implements IJSBWebView {
        public final IWebView LIZ;

        @Override // com.bytedance.caijing.sdk.infra.base.api.container.interfaceWrapper.IJSBWebView
        public final Activity getActivity() {
            IWebView iWebView = this.LIZ;
            if (iWebView != null) {
                return iWebView.getActivity();
            }
            return null;
        }

        @Override // com.bytedance.caijing.sdk.infra.base.api.container.interfaceWrapper.IJSBWebView
        public final String getUrl() {
            IWebView iWebView = this.LIZ;
            if (iWebView != null) {
                return iWebView.getUrl();
            }
            return null;
        }

        public IWebViewWrapper(IWebView iWebView) {
            this.LIZ = iWebView;
        }

        @Override // com.bytedance.caijing.sdk.infra.base.api.container.interfaceWrapper.IJSBWebView
        public final void loadUrl(String str) {
            IWebView iWebView = this.LIZ;
            if (iWebView != null) {
                iWebView.loadUrl(str);
            }
        }

        @Override // com.bytedance.caijing.sdk.infra.base.api.container.interfaceWrapper.IJSBWebView
        public final void addJavascriptInterface(Object obj, String str) {
            IWebView iWebView = this.LIZ;
            if (iWebView != null) {
                iWebView.addJavascriptInterface(obj, str);
            }
        }

        @Override // com.bytedance.caijing.sdk.infra.base.api.container.interfaceWrapper.IJSBWebView
        public final void evaluateJavascript(String str, Object obj) {
            IWebView iWebView = this.LIZ;
            if (iWebView != null) {
                iWebView.evaluateJavascript(str, obj);
            }
        }
    }

    public class JSBContextWrapper implements IJSBContext {
        public final IBridgeContext LIZ;

        @Override // com.bytedance.caijing.sdk.infra.base.api.container.interfaceWrapper.IJSBContext
        public final String getCallbackId() {
            return "";
        }

        @Override // com.bytedance.caijing.sdk.infra.base.api.container.interfaceWrapper.IJSBContext
        public final Activity getActivity() {
            IBridgeContext iBridgeContext = this.LIZ;
            if (iBridgeContext != null) {
                return iBridgeContext.getActivity();
            }
            return null;
        }

        @Override // com.bytedance.caijing.sdk.infra.base.api.container.interfaceWrapper.IJSBContext
        public final IJSBWebView getIWebView() {
            IBridgeContext iBridgeContext = this.LIZ;
            if (iBridgeContext != null) {
                return new IWebViewWrapper(iBridgeContext.getIWebView());
            }
            return null;
        }

        @Override // com.bytedance.caijing.sdk.infra.base.api.container.interfaceWrapper.IJSBContext
        public final WebView getWebView() {
            IBridgeContext iBridgeContext = this.LIZ;
            if (iBridgeContext != null) {
                return iBridgeContext.getWebView();
            }
            return null;
        }

        @Override // com.bytedance.caijing.sdk.infra.base.api.container.interfaceWrapper.IJSBContext
        public final void callback(JSBResult jSBResult) throws Throwable {
            Integer numValueOf;
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
            IBridgeContext iBridgeContext = this.LIZ;
            if (iBridgeContext != null) {
                JSBBridgeResultAdapter jSBBridgeResultAdapter = JSBBridgeResultAdapter.LIZ;
                JSONObject data = jSBResult.getData();
                String message = jSBResult.getMessage();
                boolean zIsRaw = jSBResult.isRaw();
                jSBBridgeResultAdapter.getClass();
                Method method = JSBBridgeResultAdapter.LIZIZ;
                if (method == null) {
                    try {
                        method = BridgeResult.class.getMethod("createSuccessResult", JSONObject.class, String.class, Boolean.TYPE);
                        JSBBridgeResultAdapter.LIZIZ = method;
                    } catch (NoSuchMethodException e) {
                        CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.JSBBridgeResultAdapter", "findBestMatchMethod", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                        try {
                            method = BridgeResult.class.getMethod("createSuccessResult", JSONObject.class, String.class);
                            JSBBridgeResultAdapter.LIZIZ = method;
                        } catch (NoSuchMethodException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.cai.sd.inf1.ba.im.js.h5.JSBBridgeResultAdapter", "findBestMatchMethod", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                            throw new IllegalStateException("BridgeResult.createSuccessResult method not found", e2);
                        }
                    }
                }
                Class<?> cls = null;
                if (method != null) {
                    try {
                        Class<?>[] parameterTypes = method.getParameterTypes();
                        if (parameterTypes != null && (numValueOf = Integer.valueOf(parameterTypes.length)) != null) {
                            if (numValueOf.intValue() == 3) {
                                objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[]{data, message, Boolean.valueOf(zIsRaw)});
                            } else if (numValueOf.intValue() == 2) {
                                objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[]{data, message});
                            }
                            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof BridgeResult) {
                                iBridgeContext.callback((BridgeResult) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
                                return;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Unexpected result type: ");
                            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke != null) {
                                cls = objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke.getClass();
                            }
                            sb.append(cls);
                            throw new IllegalStateException(StringBuilderCache.release(sb));
                        }
                    } catch (InvocationTargetException e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.cai.sd.inf1.ba.im.js.h5.JSBBridgeResultAdapter", "createSuccessResult", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                        Throwable targetException = e3.getTargetException();
                        if (targetException != null) {
                            throw targetException;
                        }
                        throw e3;
                    }
                }
                throw new IllegalStateException("Unsupported method signature");
            }
        }

        public JSBContextWrapper(CJJSBModule cJJSBModule, IBridgeContext iBridgeContext) {
            this.LIZ = iBridgeContext;
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.view.IJSBModule
    public final void release() {
        this.LIZ = null;
        this.LIZIZ = null;
        IJSBMethod iJSBMethod = this.LJ;
        if (iJSBMethod != null) {
            iJSBMethod.release();
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.view.IJSBModule
    public final JSONObject getShareInfo() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("platform", "share_native");
            CJJSBModuleView cJJSBModuleView = this.LIZIZ;
            if (cJJSBModuleView != null) {
                jSONObject.put("url", cJJSBModuleView.getUrl());
                return jSONObject;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "gshi", "java/lang/Exception", ProfileManager.VERSION);
        }
        return jSONObject;
    }

    public class JSBCallBackWrapper implements IJSBCallback {
        public long LIZ = -1;
        public final String LIZIZ;
        public final IBridgeContext LIZJ;
        public final JSONObject LIZLLL;

        @Override // com.bytedance.caijing.sdk.infra.base.api.container.IJSBCallback
        public final void onStart(IJSBMethod iJSBMethod) {
            this.LIZ = SystemClock.elapsedRealtime();
            if (iJSBMethod != null) {
                CJJSBModule.this.LJ = iJSBMethod;
                iJSBMethod.putDependency(IContainerContext.class, new IContainerContext() { // from class: com.bytedance.caijing.sdk.infra.base.impl.jsb.h5jsb.CJJSBModule.JSBCallBackWrapper.1
                    @Override // com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.IContainerContext
                    public final Map<String, String> getReportParams() {
                        return null;
                    }

                    @Override // com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.IContainerContext
                    public final Map<String, String> getSecurityHeader() {
                        return null;
                    }

                    @Override // com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.IContainerContext
                    public final ContainerName getContaierName() {
                        return ContainerName.CJ_H5;
                    }

                    @Override // com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.IContainerContext
                    public final ContainerType getContainerType() {
                        return ContainerType.H5;
                    }

                    @Override // com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.IContainerContext
                    public final String getContainerId() {
                        Activity activity = CJJSBModule.this.LIZ;
                        if (activity != null) {
                            return String.valueOf(activity.hashCode());
                        }
                        return "";
                    }

                    @Override // com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.IContainerContext
                    public final String getSchema() {
                        CJJSBModuleView cJJSBModuleView = CJJSBModule.this.LIZIZ;
                        if (cJJSBModuleView != null && !TextUtils.isEmpty(cJJSBModuleView.getSchema())) {
                            return CJJSBModule.this.LIZIZ.getSchema();
                        }
                        return "";
                    }
                });
            }
        }

        @Override // com.bytedance.caijing.sdk.infra.base.api.container.IJSBCallback
        public final void onSuccess(JSONObject jSONObject) throws JSONException {
            BridgeResult bridgeResultCreateSuccessResult;
            if (jSONObject != null) {
                try {
                    jSONObject.put("cj_jsb_native_callback_timestamp", System.currentTimeMillis());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cjj1", "osu", "java/lang/Exception", ProfileManager.VERSION);
                }
                bridgeResultCreateSuccessResult = BridgeResult.Companion.createSuccessResult(jSONObject);
            } else {
                bridgeResultCreateSuccessResult = BridgeResult.Companion.createSuccessResult();
            }
            CJJSBModule cJJSBModule = CJJSBModule.this;
            IBridgeContext iBridgeContext = this.LIZJ;
            long j = this.LIZ;
            String str = this.LIZIZ;
            ContainerUtils containerUtils = ContainerUtils.LIZ;
            JSONObject jSONObject2 = this.LIZLLL;
            containerUtils.getClass();
            cJJSBModule.LIZ(iBridgeContext, bridgeResultCreateSuccessResult, null, j, str, ContainerUtils.LIZJ(jSONObject2));
        }

        @Override // com.bytedance.caijing.sdk.infra.base.api.container.IJSBCallback
        public final void onFailed(String str, JSONObject jSONObject) throws JSONException {
            try {
                jSONObject.put("cj_jsb_native_callback_timestamp", System.currentTimeMillis());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cjj1", "ofai", "java/lang/Exception", ProfileManager.VERSION);
            }
            BridgeResult bridgeResultCreateErrorResult = BridgeResult.Companion.createErrorResult(str, jSONObject);
            CJJsbError cJJsbError = CJJsbError.LIZ;
            String str2 = this.LIZIZ;
            cJJsbError.getClass();
            ErrorInfo errorInfoLIZ = CJJsbError.LIZ(str2);
            if (errorInfoLIZ != null) {
                if (str == null) {
                    str = "";
                }
                errorInfoLIZ.LIZIZ = str;
            }
            CJJSBModule cJJSBModule = CJJSBModule.this;
            IBridgeContext iBridgeContext = this.LIZJ;
            long j = this.LIZ;
            String str3 = this.LIZIZ;
            ContainerUtils containerUtils = ContainerUtils.LIZ;
            JSONObject jSONObject2 = this.LIZLLL;
            containerUtils.getClass();
            cJJSBModule.LIZ(iBridgeContext, bridgeResultCreateErrorResult, errorInfoLIZ, j, str3, ContainerUtils.LIZJ(jSONObject2));
        }

        public JSBCallBackWrapper(IBridgeContext iBridgeContext, String str, JSONObject jSONObject) {
            this.LIZIZ = "";
            this.LIZJ = iBridgeContext;
            this.LIZLLL = jSONObject;
            this.LIZIZ = str;
        }
    }

    @BridgeMethod("ttcjpay.blockNativeBack")
    public void blockNativeBack(@BridgeContext IBridgeContext iBridgeContext) {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.blockNativeBack")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.blockNativeBack", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "blnatbac", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.ccmGetEntryInfo")
    public void ccmGetEntryInfo(@BridgeContext IBridgeContext iBridgeContext) {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.ccmGetEntryInfo")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.ccmGetEntryInfo", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "ccmgent1i", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.getAppInfo")
    public void getAppInfo(@BridgeContext IBridgeContext iBridgeContext) {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.getAppInfo")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.getAppInfo", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "gappi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.getH5InitTime")
    public void getH5InitTime(@BridgeContext IBridgeContext iBridgeContext) {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.getH5InitTime")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.getH5InitTime", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "gh5inti", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.getPhoneInfo")
    public void getPhoneInfo(@BridgeContext IBridgeContext iBridgeContext) {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.getPhoneInfo")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.getPhoneInfo", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "gphoi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.vipInfo")
    public void getVipInfo(@BridgeContext IBridgeContext iBridgeContext) {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.vipInfo")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.vipInfo", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "gvipi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.goSettings")
    public void goSettings(@BridgeContext IBridgeContext iBridgeContext) {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.goSettings")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.goSettings", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "goset1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.hideLoading")
    public void hideLoading(@BridgeContext IBridgeContext iBridgeContext) {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.hideLoading")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.hideLoading", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "hiloa", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.login")
    public void loginFailure(@BridgeContext IBridgeContext iBridgeContext) {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.login")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.login", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "logfai1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.setVisible")
    public void notifyWebViewVisibility(@BridgeContext IBridgeContext iBridgeContext) {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.setVisible")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.setVisible", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "nowevvis1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.payInfo")
    public void payInfo(@BridgeContext IBridgeContext iBridgeContext) {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.payInfo")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.payInfo", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "payi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.disableHistory")
    public void setDisableHistory(@BridgeContext IBridgeContext iBridgeContext) {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.disableHistory")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.disableHistory", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "sedis4his", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.showLoading")
    public void showLoading(@BridgeContext IBridgeContext iBridgeContext) {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.showLoading")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.showLoading", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "sloa", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.supportFile")
    public void supportFile(@BridgeContext IBridgeContext iBridgeContext) {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.supportFile")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.supportFile", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "supfi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public CJJSBModule(Activity activity, CJJSBModuleView cJJSBModuleView) {
        this.LIZ = activity;
        this.LIZIZ = cJJSBModuleView;
        PlugInContainerService plugInContainerService = (PlugInContainerService) CJServiceManager.INSTANCE.getService(PlugInContainerService.class);
        if (plugInContainerService != null) {
            this.LIZLLL = plugInContainerService.getJSBHelper();
        }
    }

    @BridgeMethod("ttcjpay.openAppByScheme")
    private void openAppByScheme(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("app_scheme") String str) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("app_scheme", str);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.openAppByScheme")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.openAppByScheme", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "opappbsch", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.authAlipay")
    public void authAlipay(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("infoStr") String str) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("infoStr", str);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.authAlipay")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.authAlipay", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "aut1ali4", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.checkAppInstalled")
    public void checkAppInstalled(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("open_url") String str) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("open_url", str);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.checkAppInstalled")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.checkAppInstalled", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "chappins3", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.close")
    public void closeCurrentActivity(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("disable_animation") int i) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("disable_animation", i);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.close")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.close", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "clocuac", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.closeWebview")
    public void closeWebView(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("id") String str) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", str);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.closeWebview")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.closeWebview", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "clowev", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.copyToClipboard")
    public void copyToClipboard(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("text") String str) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("text", str);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.copyToClipboard")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.copyToClipboard", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "coptcli2", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.disallowCapture")
    public void disallowCapture(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("disallow") int i) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("disallow", i);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.disallowCapture")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.disallowCapture", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "dis15cap", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.dnsPrefetch")
    public void dnsPrefetch(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("host") String str) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("host", str);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.dnsPrefetch")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.dnsPrefetch", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "dnpre3", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.dypay")
    public void dypay(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("sdk_info") String str) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sdk_info", str);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.dypay")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.dypay", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "dyp", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.decrypt")
    public void executeDecrypt(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("data") String str) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("data", str);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.decrypt")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.decrypt", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "exedec1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.pay")
    public void executePay(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("data") String str) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("data", str);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.pay")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.pay", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "exepay", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.isAppInstalled")
    public void getAppIsInstalled(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("open_url") String str) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("open_url", str);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.isAppInstalled")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.isAppInstalled", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "gappisins3", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.goMyBankCard")
    public void goMyBankCard(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("params") String str) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("params", str);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.goMyBankCard")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.goMyBankCard", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "gomyban2car", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.goRecharge")
    public void goRecharge(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("params") String str) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("params", str);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.goRecharge")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.goRecharge", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "gorec34", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.performanceTracker")
    public void performanceTracker(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("event_list") String str) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event_list", str);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.performanceTracker")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.performanceTracker", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "pertra7", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.prefetchData")
    public void prefetchData(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH) String str) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.prefetchData")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.prefetchData", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "pre3d", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.sendDeviceInfo")
    public void sendDeviceInfo(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam(Scene.SCENE_SERVICE) String str) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Scene.SCENE_SERVICE, str);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.sendDeviceInfo")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.sendDeviceInfo", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "sendevi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.setWebviewInfo")
    public void setWebViewInfo(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("id") String str) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", str);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.setWebviewInfo")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.setWebviewInfo", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "sewevi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.showToast")
    public void showToast(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("message") String str) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("message", str);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.showToast")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.showToast", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "stoa", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.signAlipay")
    public void signAliPay(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("sign_params") String str) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sign_params", str);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.signAlipay")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.signAlipay", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "sig2ali1pay", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.disableDragBack")
    public void switchDragBack(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("disable") int i) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("disable", i);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.disableDragBack")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.disableDragBack", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "swdra2bac", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.deviceInfo")
    public void deviceInfo(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("type") int i) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", i);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.deviceInfo")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.putDependency(IJSBContext.class, new JSBContextWrapper(this, iBridgeContext));
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.deviceInfo", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "devi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.getMegaObject")
    public void getMegaObject(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("id") String str) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", str);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.getMegaObject")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.putDependency(IJSBContext.class, new JSBContextWrapper(this, iBridgeContext));
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.getMegaObject", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "gmegob", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.preconnect")
    public void preConnect(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("urls") String str) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("urls", str);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.preconnect")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.putDependency(IJSBContext.class, new JSBContextWrapper(this, iBridgeContext));
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.preconnect", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "pre1con9", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("registerBtmPage")
    public void registerBtmPage(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("btm") String str) throws JSONException {
        IJSBMethod hostXBridge;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("btm", str);
            ContainerService containerService = (ContainerService) CJServiceManager.INSTANCE.getService(ContainerService.class);
            if (containerService != null && containerService.getXBridgeHelper() != null && (hostXBridge = containerService.getXBridgeHelper().getHostXBridge("registerBtmPage", iBridgeContext.getWebView(), iBridgeContext.getActivity())) != null) {
                hostXBridge.putDependency(CJJSBModuleView.class, this.LIZIZ);
                hostXBridge.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "registerBtmPage", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "regbtmpag", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.callHostApp")
    public void callHostApp(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("method") String str, @BridgeParam("data") String str2) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("method", str);
            jSONObject.put("data", str2);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.callHostApp")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.callHostApp", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "calhosapp", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.ai")
    public void cjAi(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("biz") String str, @BridgeParam("params") JSONObject jSONObject) {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("biz", str);
            jSONObject2.put("params", jSONObject);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.ai")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject2, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.ai", jSONObject2));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "cjAi", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.facepp")
    public void doFaceWithKS(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("url") String str, @BridgeParam("return_url") String str2) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("url", str);
            jSONObject.put("return_url", str2);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.facepp")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.facepp", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "dofacwks", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.downloadFile")
    public void downloadPdfFile(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("download_url") String str, @BridgeParam("file_name") String str2) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("download_url", str);
            jSONObject.put("file_name", str2);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.downloadFile")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.downloadFile", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "dowpdffi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.dyVerify")
    public void dyVerify(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("verify_id") String str, @BridgeParam("verify_token") String str2) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("verify_id", str);
            jSONObject.put("verify_token", str2);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.dyVerify")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.dyVerify", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "dyver", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.sendNotification")
    public void executeSendNotification(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("data") String str, @BridgeParam("type") String str2) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("data", str);
            jSONObject.put("type", str2);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.sendNotification")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.sendNotification", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "exesennot2", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.abTest")
    public void getABTest(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("ab_setting_key") String str, @BridgeParam("isExposure") String str2) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ab_setting_key", str);
            jSONObject.put("isExposure", str2);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.abTest")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.abTest", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "gabtes", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.openPage")
    public void openPage(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("goto_type") String str, @BridgeParam("url") String str2) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("goto_type", str);
            jSONObject.put("url", str2);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.openPage")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.openPage", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "oppag", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.operateCert")
    public void operateCert(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("action_type") String str, @BridgeParam("action_params") JSONObject jSONObject) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("action_type", str);
            jSONObject2.put("action_params", jSONObject);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.operateCert")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject2, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.operateCert", jSONObject2));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "opecer", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.requestWXH5Payment")
    public void requestWXH5Payment(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("url") String str, @BridgeParam("referer") String str2) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("url", str);
            jSONObject.put("referer", str2);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.requestWXH5Payment")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.requestWXH5Payment", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "rewxh5pay1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.sendLog")
    public void sendLog(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("event") String str, @BridgeParam("params") String str2) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event", str);
            jSONObject.put("params", str2);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.sendLog")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.sendLog", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "senl", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.setDeviceInfo")
    public void setDeviceInfo(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("page") int i, @BridgeParam("action") String str) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("page", i);
            jSONObject.put("action", str);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.setDeviceInfo")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.setDeviceInfo", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "sedevi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.setTitle")
    public void setWebViewText(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam(MiPushMessage.KEY_TITLE) String str, @BridgeParam("subTitle") String str2) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(MiPushMessage.KEY_TITLE, str);
            jSONObject.put("subTitle", str2);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.setTitle")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.setTitle", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "sewevte", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.checkLivePlugin")
    public void checkLivePlugin(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("is_install_background") boolean z, @BridgeParam("is_only_check") boolean z2) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("is_install_background", z);
            jSONObject.put("is_only_check", z2);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.checkLivePlugin")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.putDependency(IJSBContext.class, new JSBContextWrapper(this, iBridgeContext));
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.checkLivePlugin", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "chlivplu", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("createBtmChain")
    public void createBtmChain(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("btm") String str, @BridgeParam("enter_new_page") boolean z) throws JSONException {
        IJSBMethod hostXBridge;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("btm", str);
            jSONObject.put("enter_new_page", z);
            ContainerService containerService = (ContainerService) CJServiceManager.INSTANCE.getService(ContainerService.class);
            if (containerService != null && containerService.getXBridgeHelper() != null && (hostXBridge = containerService.getXBridgeHelper().getHostXBridge("createBtmChain", iBridgeContext.getWebView(), iBridgeContext.getActivity())) != null) {
                hostXBridge.putDependency(CJJSBModuleView.class, this.LIZIZ);
                hostXBridge.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "createBtmChain", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "cbtmcha6", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("pia.rendering.execute")
    public void piaMethod(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("url") String str, @BridgeParam("context") JSONObject jSONObject) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("url", str);
            jSONObject2.put("context", jSONObject);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("pia.rendering.execute")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.putDependency(IJSBContext.class, new JSBContextWrapper(this, iBridgeContext));
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject2, new JSBCallBackWrapper(iBridgeContext, "pia.rendering.execute", jSONObject2));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "piamet", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.saveImgToAlbum")
    public void saveImgToAlbum(@BridgeContext final IBridgeContext iBridgeContext, @BridgeParam("dataURL") String str, @BridgeParam("extension") String str2) throws JSONException {
        IJSBMethod h5jsb;
        try {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            final JSONObject jSONObject = new JSONObject();
            jSONObject.put("data_url", str);
            jSONObject.put("extension", str2);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.saveImgToAlbum")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.putDependency(IJSBContext.class, new IJSBContext() { // from class: com.bytedance.caijing.sdk.infra.base.impl.jsb.h5jsb.CJJSBModule.3
                    @Override // com.bytedance.caijing.sdk.infra.base.api.container.interfaceWrapper.IJSBContext
                    public final String getCallbackId() {
                        return "";
                    }

                    @Override // com.bytedance.caijing.sdk.infra.base.api.container.interfaceWrapper.IJSBContext
                    public final Activity getActivity() {
                        return iBridgeContext.getActivity();
                    }

                    @Override // com.bytedance.caijing.sdk.infra.base.api.container.interfaceWrapper.IJSBContext
                    public final WebView getWebView() {
                        return iBridgeContext.getWebView();
                    }

                    @Override // com.bytedance.caijing.sdk.infra.base.api.container.interfaceWrapper.IJSBContext
                    public final IJSBWebView getIWebView() {
                        return new IWebViewWrapper(iBridgeContext.getIWebView());
                    }

                    @Override // com.bytedance.caijing.sdk.infra.base.api.container.interfaceWrapper.IJSBContext
                    public final void callback(JSBResult jSBResult) {
                        ErrorInfo errorInfoLIZ;
                        if (jSBResult == null) {
                            return;
                        }
                        BridgeResult bridgeResultCreateErrorResult = BridgeResult.Companion.createErrorResult(jSBResult.getMessage(), jSBResult.getData());
                        bridgeResultCreateErrorResult.setCode(jSBResult.getCode());
                        bridgeResultCreateErrorResult.setMessage(jSBResult.getMessage());
                        bridgeResultCreateErrorResult.setData(jSBResult.getData());
                        JSBBridgeResultAdapter.LIZ(bridgeResultCreateErrorResult, jSBResult.isRaw());
                        iBridgeContext.callback(bridgeResultCreateErrorResult);
                        if (jSBResult.getCode() != BridgeResult.CODE.SUCCESS.getValue()) {
                            CJJsbError.LIZ.getClass();
                            errorInfoLIZ = CJJsbError.LIZ("ttcjpay.saveImgToAlbum");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("fail:");
                            sb.append(jSBResult.getCode());
                            String strRelease = StringBuilderCache.release(sb);
                            errorInfoLIZ.getClass();
                            if (strRelease == null) {
                                strRelease = "";
                            }
                            errorInfoLIZ.LIZIZ = strRelease;
                        } else {
                            errorInfoLIZ = null;
                        }
                        CJJSBModule cJJSBModule = CJJSBModule.this;
                        IBridgeContext iBridgeContext2 = iBridgeContext;
                        long j = jCurrentTimeMillis;
                        ContainerUtils containerUtils = ContainerUtils.LIZ;
                        JSONObject jSONObject2 = jSONObject;
                        containerUtils.getClass();
                        cJJSBModule.LIZ(iBridgeContext2, bridgeResultCreateErrorResult, errorInfoLIZ, j, "ttcjpay.saveImgToAlbum", ContainerUtils.LIZJ(jSONObject2));
                    }
                });
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.saveImgToAlbum", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "saimgtalb", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.alog")
    public void alog(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("level") String str, @BridgeParam("tag") String str2, @BridgeParam("log") String str3) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tag", str2);
            jSONObject.put("log", str3);
            jSONObject.put("level", str);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.alog")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.alog", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "alo", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.encrypt")
    public void executeEncrypt(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("data") String str, @BridgeParam("public_key") String str2, @BridgeParam("isec_key") String str3) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("data", str);
            jSONObject.put("public_key", str2);
            jSONObject.put("isec_key", str3);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.encrypt")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.encrypt", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "exeenc1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.publishEvent")
    public void publishEvent(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("event_name") String str, @BridgeParam("params") String str2, @BridgeParam("timestamp") String str3) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event_name", str);
            jSONObject.put("params", str2);
            jSONObject.put("timestamp", str3);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.publishEvent")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.putDependency(IJSBContext.class, new JSBContextWrapper(this, iBridgeContext));
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.publishEvent", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "pube", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.sendPageStatus")
    public void sendPageStatus(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("code") int i, @BridgeParam("url") String str, @BridgeParam("err_msg") String str2) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", String.valueOf(i));
            jSONObject.put("url", str);
            jSONObject.put("err_msg", str2);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.sendPageStatus")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.sendPageStatus", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "senpagsta", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.sendMonitor")
    public void sendMonitor(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("event") String str, @BridgeParam("params") String str2, @BridgeParam("category") String str3, @BridgeParam("metric") String str4) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event", str);
            jSONObject.put("params", str2);
            jSONObject.put("category", str3);
            jSONObject.put("metric", str4);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.sendMonitor")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.sendMonitor", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "senmo", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.updatePayTypeInfo")
    public void updatePayTypeInfo(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("default_pay_channel") String str, @BridgeParam("pay_channels") String str2, @BridgeParam(Constants.APP_ID) String str3, @BridgeParam("merchant_id") String str4) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("default_pay_channel", str);
            jSONObject.put("pay_channels", str2);
            jSONObject.put(Constants.APP_ID, str3);
            jSONObject.put("merchant_id", str4);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.updatePayTypeInfo")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.updatePayTypeInfo", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "upaytyi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LIZ(IBridgeContext iBridgeContext, BridgeResult bridgeResult, ErrorInfo errorInfo, long j, String str, Map<String, Object> map) {
        int code;
        String str2;
        if (iBridgeContext != null) {
            if (bridgeResult != null) {
                iBridgeContext.callback(bridgeResult);
            } else {
                iBridgeContext.callback(BridgeResult.Companion.createSuccessResult());
            }
        }
        if (this.LIZIZ == null) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        if (errorInfo != null) {
            code = errorInfo.LIZ;
            str2 = errorInfo.LIZIZ;
        } else {
            if (bridgeResult != null) {
                code = bridgeResult.getCode();
            } else {
                code = 1;
            }
            str2 = "";
        }
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            this.LIZJ = this.LIZIZ.getUrl();
        }
        PlugInContainerService plugInContainerService = (PlugInContainerService) CJServiceManager.INSTANCE.getService(PlugInContainerService.class);
        if (plugInContainerService != null) {
            plugInContainerService.reportJSBResult(str, this.LIZJ, true, map, code, str2, jElapsedRealtime, this.LIZIZ.getMerchantId(), this.LIZIZ.getAppId());
        }
    }

    @BridgeMethod("ttcjpay.chooseMedia")
    public void chooseMedia(@BridgeContext final IBridgeContext iBridgeContext, @BridgeParam("camera_type") String str, @BridgeParam("source_type") String str2, @BridgeParam("compress_size") int i, @BridgeParam("save_to_dcim") String str3, @BridgeParam("maxCount") int i2) throws JSONException {
        IJSBMethod h5jsb;
        try {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            final JSONObject jSONObject = new JSONObject();
            jSONObject.put("camera_type", str);
            jSONObject.put("source_type", str2);
            jSONObject.put("compress_size", i);
            jSONObject.put("save_to_dcim", str3);
            jSONObject.put("maxCount", i2);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.chooseMedia")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.putDependency(IJSBContext.class, new IJSBContext() { // from class: com.bytedance.caijing.sdk.infra.base.impl.jsb.h5jsb.CJJSBModule.1
                    @Override // com.bytedance.caijing.sdk.infra.base.api.container.interfaceWrapper.IJSBContext
                    public final String getCallbackId() {
                        return "";
                    }

                    @Override // com.bytedance.caijing.sdk.infra.base.api.container.interfaceWrapper.IJSBContext
                    public final Activity getActivity() {
                        IBridgeContext iBridgeContext2 = iBridgeContext;
                        if (iBridgeContext2 != null) {
                            return iBridgeContext2.getActivity();
                        }
                        return null;
                    }

                    @Override // com.bytedance.caijing.sdk.infra.base.api.container.interfaceWrapper.IJSBContext
                    public final IJSBWebView getIWebView() {
                        IBridgeContext iBridgeContext2 = iBridgeContext;
                        if (iBridgeContext2 != null) {
                            return new IWebViewWrapper(iBridgeContext2.getIWebView());
                        }
                        return null;
                    }

                    @Override // com.bytedance.caijing.sdk.infra.base.api.container.interfaceWrapper.IJSBContext
                    public final WebView getWebView() {
                        IBridgeContext iBridgeContext2 = iBridgeContext;
                        if (iBridgeContext2 != null) {
                            return iBridgeContext2.getWebView();
                        }
                        return null;
                    }

                    @Override // com.bytedance.caijing.sdk.infra.base.api.container.interfaceWrapper.IJSBContext
                    public final void callback(JSBResult jSBResult) {
                        if (jSBResult == null) {
                            return;
                        }
                        String str4 = "";
                        ErrorInfo errorInfo = new ErrorInfo(0, "");
                        BridgeResult bridgeResultCreateErrorResult = BridgeResult.Companion.createErrorResult();
                        bridgeResultCreateErrorResult.setCode(jSBResult.getCode());
                        bridgeResultCreateErrorResult.setMessage(jSBResult.getMessage());
                        bridgeResultCreateErrorResult.setData(jSBResult.getData());
                        JSBBridgeResultAdapter.LIZ(bridgeResultCreateErrorResult, jSBResult.isRaw());
                        if (jSBResult.getCode() != 0) {
                            CJJSBModule cJJSBModule = CJJSBModule.this;
                            IBridgeContext iBridgeContext2 = iBridgeContext;
                            long j = jCurrentTimeMillis;
                            ContainerUtils containerUtils = ContainerUtils.LIZ;
                            JSONObject jSONObject2 = jSONObject;
                            containerUtils.getClass();
                            cJJSBModule.LIZ(iBridgeContext2, bridgeResultCreateErrorResult, errorInfo, j, "ttcjpay.chooseMedia", ContainerUtils.LIZJ(jSONObject2));
                            return;
                        }
                        CJJsbError.LIZ.getClass();
                        if (CJJsbError.LIZ("ttcjpay.chooseMedia") != null) {
                            errorInfo = CJJsbError.LIZ("ttcjpay.chooseMedia");
                            String message = jSBResult.getMessage();
                            errorInfo.getClass();
                            if (message != null) {
                                str4 = message;
                            }
                            errorInfo.LIZIZ = str4;
                        }
                        CJJSBModule cJJSBModule2 = CJJSBModule.this;
                        IBridgeContext iBridgeContext3 = iBridgeContext;
                        long j2 = jCurrentTimeMillis;
                        ContainerUtils containerUtils2 = ContainerUtils.LIZ;
                        JSONObject jSONObject3 = jSONObject;
                        containerUtils2.getClass();
                        cJJSBModule2.LIZ(iBridgeContext3, bridgeResultCreateErrorResult, errorInfo, j2, "ttcjpay.chooseMedia", ContainerUtils.LIZJ(jSONObject3));
                    }
                });
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.chooseMedia", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "chomed", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.faceVerification")
    public void faceVerification(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam(Scene.SCENE_SERVICE) String str, @BridgeParam("ticket") String str2, @BridgeParam("mode") String str3, @BridgeParam("cert_app_id") String str4, @BridgeParam("eventParams") String str5) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Scene.SCENE_SERVICE, str);
            jSONObject.put("ticket", str2);
            jSONObject.put("mode", str3);
            jSONObject.put("cert_app_id", str4);
            jSONObject.put("use_new_api", "true");
            jSONObject.put("eventParams", str5);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.faceVerification")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.faceVerification", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "facver4", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.notifyOrderResult")
    public void notifyOrderResult(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("service") String str, @BridgeParam("data") String str2, @BridgeParam("response") String str3, @BridgeParam("sign") String str4, @BridgeParam("sign_type") String str5) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("service", str);
            jSONObject.put("data", str2);
            jSONObject.put("response", str3);
            jSONObject.put("sign", str4);
            jSONObject.put("sign_type", str5);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.notifyOrderResult")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.notifyOrderResult", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "noordres", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.CJModalView")
    public void openModalView(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("url") String str, @BridgeParam("enable_animation") int i, @BridgeParam("fullpage") int i2, @BridgeParam("background_color") String str2, @BridgeParam("show_loading") int i3) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("url", str);
            jSONObject.put("enable_animation", i);
            jSONObject.put("fullpage", i2);
            jSONObject.put("background_color", str2);
            jSONObject.put("show_loading", i3);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.CJModalView")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.CJModalView", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "opmod6v", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.ttpay")
    public void pay(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("sdk_info") String str, @BridgeParam("ext") String str2, @BridgeParam("service") int i, @BridgeParam("sub_way") String str3, @BridgeParam("referer") String str4) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sdk_info", str);
            jSONObject.put("ext", str2);
            jSONObject.put("service", i);
            jSONObject.put("sub_way", str3);
            jSONObject.put("referer", str4);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.ttpay")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.ttpay", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "pay", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.setShareInfo")
    public void setShareInfo(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam(defaultString = "share_native", value = "platform") String str, @BridgeParam(MiPushMessage.KEY_TITLE) String str2, @BridgeParam("desc") String str3, @BridgeParam("image") String str4, @BridgeParam("url") String str5) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("platform", str);
            jSONObject.put(MiPushMessage.KEY_TITLE, str2);
            jSONObject.put("desc", str3);
            jSONObject.put("image", str4);
            jSONObject.put("url", str5);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.setShareInfo")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.putDependency(IJSBContext.class, new JSBContextWrapper(this, iBridgeContext));
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.setShareInfo", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "seshi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.CJAuth")
    public void authRealName(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam(Constants.APP_ID) String str, @BridgeParam("merchant_id") String str2, @BridgeParam("log_data") String str3, @BridgeParam("theme") String str4, @BridgeParam(Scene.SCENE_SERVICE) String str5, @BridgeParam("style") String str6) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Constants.APP_ID, str);
            jSONObject.put("merchant_id", str2);
            jSONObject.put("log_data", str3);
            jSONObject.put("theme", str4);
            jSONObject.put(Scene.SCENE_SERVICE, str5);
            jSONObject.put("style", str6);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.CJAuth")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.CJAuth", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "aut1rea1na", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.backBlock")
    public void executeBackBlock(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam(MiPushMessage.KEY_TITLE) String str, @BridgeParam("context") String str2, @BridgeParam("policy") int i, @BridgeParam("confirm") String str3, @BridgeParam("cancel") String str4, @BridgeParam("enable_animation") String str5) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(MiPushMessage.KEY_TITLE, str);
            jSONObject.put("context", str2);
            jSONObject.put("policy", i);
            jSONObject.put("confirm", str3);
            jSONObject.put("cancel", str4);
            jSONObject.put("enable_animation", str5);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.backBlock")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.backBlock", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "exebacbl", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.loginAPI")
    public void loginAPI(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("merchant_id") String str, @BridgeParam(Constants.APP_ID) String str2, @BridgeParam("tagAid") String str3, @BridgeParam("loginMode") String str4, @BridgeParam("loginExt") String str5, @BridgeParam("track_base_params") String str6) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("merchant_id", str);
            jSONObject.put(Constants.APP_ID, str2);
            jSONObject.put("tagAid", str3);
            jSONObject.put("loginMode", str4);
            jSONObject.put("loginExt", str5);
            jSONObject.put("track_base_params", str6);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.loginAPI")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.loginAPI", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "logapi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.request")
    public void request(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("url") String str, @BridgeParam("method") String str2, @BridgeParam("dataType") String str3, @BridgeParam("params") String str4, @BridgeParam("header") String str5, @BridgeParam("need_cj_jsb_timestamp") String str6, @BridgeParam("cj_jsb_fe_invoke_timestamp") String str7) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("url", str);
            jSONObject.put("method", str2);
            jSONObject.put("dataType", str3);
            jSONObject.put("params", str4);
            jSONObject.put("header", str5);
            jSONObject.put("cj_jsb_native_invoke_timestamp", System.currentTimeMillis());
            jSONObject.put("cj_jsb_fe_invoke_timestamp", str7);
            jSONObject.put("need_cj_jsb_timestamp", str6);
            try {
                String queryParameter = Uri.parse(str).getQueryParameter("old_struct_use_cj_data");
                if (!TextUtils.isEmpty(queryParameter)) {
                    jSONObject.put("old_struct_use_cj_data", queryParameter);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "re", "java/lang/Exception", ProfileManager.VERSION);
            }
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.request")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.request", jSONObject));
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "re", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.uploadMedia")
    public void uploadMedia(@BridgeContext final IBridgeContext iBridgeContext, @BridgeParam("file_path") String str, @BridgeParam("header") String str2, @BridgeParam("params") String str3, @BridgeParam("public_key") String str4, @BridgeParam("isec_key") String str5, @BridgeParam("compress_limit") int i, @BridgeParam("url") String str6, @BridgeParam("is_caijing_saas") String str7) throws JSONException {
        IJSBMethod h5jsb;
        try {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            final JSONObject jSONObject = new JSONObject();
            jSONObject.put("file_path", str);
            jSONObject.put("header", str2);
            jSONObject.put("params", str3);
            jSONObject.put("public_key", str4);
            jSONObject.put("isec_key", str5);
            jSONObject.put("compress_limit", i);
            jSONObject.put("url", str6);
            jSONObject.put("is_caijing_saas", str7);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.uploadMedia")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.putDependency(IJSBContext.class, new IJSBContext() { // from class: com.bytedance.caijing.sdk.infra.base.impl.jsb.h5jsb.CJJSBModule.2
                    @Override // com.bytedance.caijing.sdk.infra.base.api.container.interfaceWrapper.IJSBContext
                    public final String getCallbackId() {
                        return "";
                    }

                    @Override // com.bytedance.caijing.sdk.infra.base.api.container.interfaceWrapper.IJSBContext
                    public final Activity getActivity() {
                        IBridgeContext iBridgeContext2 = iBridgeContext;
                        if (iBridgeContext2 != null) {
                            return iBridgeContext2.getActivity();
                        }
                        return null;
                    }

                    @Override // com.bytedance.caijing.sdk.infra.base.api.container.interfaceWrapper.IJSBContext
                    public final IJSBWebView getIWebView() {
                        IBridgeContext iBridgeContext2 = iBridgeContext;
                        if (iBridgeContext2 != null) {
                            return new IWebViewWrapper(iBridgeContext2.getIWebView());
                        }
                        return null;
                    }

                    @Override // com.bytedance.caijing.sdk.infra.base.api.container.interfaceWrapper.IJSBContext
                    public final WebView getWebView() {
                        IBridgeContext iBridgeContext2 = iBridgeContext;
                        if (iBridgeContext2 != null) {
                            return iBridgeContext2.getWebView();
                        }
                        return null;
                    }

                    @Override // com.bytedance.caijing.sdk.infra.base.api.container.interfaceWrapper.IJSBContext
                    public final void callback(JSBResult jSBResult) {
                        if (jSBResult == null) {
                            return;
                        }
                        String str8 = "";
                        ErrorInfo errorInfo = new ErrorInfo(0, "");
                        BridgeResult bridgeResultCreateErrorResult = BridgeResult.Companion.createErrorResult();
                        bridgeResultCreateErrorResult.setCode(jSBResult.getCode());
                        bridgeResultCreateErrorResult.setMessage(jSBResult.getMessage());
                        bridgeResultCreateErrorResult.setData(jSBResult.getData());
                        JSBBridgeResultAdapter.LIZ(bridgeResultCreateErrorResult, jSBResult.isRaw());
                        if (jSBResult.getCode() != 0) {
                            CJJSBModule cJJSBModule = CJJSBModule.this;
                            IBridgeContext iBridgeContext2 = iBridgeContext;
                            long j = jCurrentTimeMillis;
                            ContainerUtils containerUtils = ContainerUtils.LIZ;
                            JSONObject jSONObject2 = jSONObject;
                            containerUtils.getClass();
                            cJJSBModule.LIZ(iBridgeContext2, bridgeResultCreateErrorResult, errorInfo, j, "ttcjpay.uploadMedia", ContainerUtils.LIZJ(jSONObject2));
                            return;
                        }
                        CJJsbError.LIZ.getClass();
                        if (CJJsbError.LIZ("ttcjpay.uploadMedia") != null) {
                            errorInfo = CJJsbError.LIZ("ttcjpay.uploadMedia");
                            String message = jSBResult.getMessage();
                            errorInfo.getClass();
                            if (message != null) {
                                str8 = message;
                            }
                            errorInfo.LIZIZ = str8;
                        }
                        CJJSBModule cJJSBModule2 = CJJSBModule.this;
                        IBridgeContext iBridgeContext3 = iBridgeContext;
                        long j2 = jCurrentTimeMillis;
                        ContainerUtils containerUtils2 = ContainerUtils.LIZ;
                        JSONObject jSONObject3 = jSONObject;
                        containerUtils2.getClass();
                        cJJSBModule2.LIZ(iBridgeContext3, bridgeResultCreateErrorResult, errorInfo, j2, "ttcjpay.uploadMedia", ContainerUtils.LIZJ(jSONObject3));
                    }
                });
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.uploadMedia", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "upmed", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.bioPaymentShowState")
    public void bioPaymentShowState(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("appId") String str, @BridgeParam("signType") String str2, @BridgeParam("sign") String str3, @BridgeParam("uid") String str4, @BridgeParam("merchantId") String str5, @BridgeParam("did") String str6, @BridgeParam("timestamp") String str7, @BridgeParam("is_caijing_saas") String str8, @BridgeParam("onlyReturnDeviceType") boolean z) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appId", str);
            jSONObject.put("signType", str2);
            jSONObject.put("sign", str3);
            jSONObject.put("uid", str4);
            jSONObject.put("merchantId", str5);
            jSONObject.put("did", str6);
            jSONObject.put("timestamp", str7);
            jSONObject.put("onlyReturnDeviceType", z);
            if (!TextUtils.isEmpty(str8)) {
                jSONObject.put("is_caijing_saas", str8);
            }
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.bioPaymentShowState")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.bioPaymentShowState", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "biopay1ssta1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.faceVerifyFullPage")
    public void copyToClipboard(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam(Constants.APP_ID) String str, @BridgeParam("merchant_id") String str2, @BridgeParam("order_id") String str3, @BridgeParam("server_source") String str4, @BridgeParam("risk_source") String str5, @BridgeParam("live_route") String str6, @BridgeParam("is_signed") String str7, @BridgeParam("configuration_params") String str8, @BridgeParam("ext_params") String str9) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Constants.APP_ID, str);
            jSONObject.put("merchant_id", str2);
            jSONObject.put("order_id", str3);
            jSONObject.put("server_source", str4);
            jSONObject.put("risk_source", str5);
            jSONObject.put("live_route", str6);
            jSONObject.put("is_signed", str7);
            jSONObject.put("configuration_params", str8);
            jSONObject.put("ext_params", str9);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.faceVerifyFullPage")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.faceVerifyFullPage", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "coptcli2", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.closeCallback")
    public void executeCloseAndCallback(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("service") String str, @BridgeParam("code") String str2, @BridgeParam("data") String str3, @BridgeParam("amount") String str4, @BridgeParam("success_desc") String str5, @BridgeParam("fail_desc") String str6, @BridgeParam("callback_id") String str7, @BridgeParam("ext") String str8, @BridgeParam("style") String str9, @BridgeParam("pay_token") String str10) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("service", str);
            jSONObject.put("code", str2);
            jSONObject.put("data", str3);
            jSONObject.put("amount", str4);
            jSONObject.put("success_desc", str5);
            jSONObject.put("fail_desc", str6);
            jSONObject.put("callback_id", str7);
            jSONObject.put("ext", str8);
            jSONObject.put("style", str9);
            jSONObject.put("pay_token", str10);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.closeCallback")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.closeCallback", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "execloandcal1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.ocr")
    public void doOCR(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("type") String str, @BridgeParam("merchant_id") String str2, @BridgeParam(Constants.APP_ID) String str3, @BridgeParam("rule") String str4, @BridgeParam("compress_size") int i, @BridgeParam("track_base_param") String str5, @BridgeParam("frontUploadInteface") String str6, @BridgeParam("backUploadInteface") String str7, @BridgeParam("publicKey") String str8, @BridgeParam("is_caijing_saas") String str9, @BridgeParam("params") String str10) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", str);
            jSONObject.put("merchant_id", str2);
            jSONObject.put(Constants.APP_ID, str3);
            jSONObject.put("rule", str4);
            jSONObject.put("compress_size", i);
            jSONObject.put("track_base_param", str5);
            jSONObject.put("frontUploadInteface", str6);
            jSONObject.put("backUploadInteface", str7);
            jSONObject.put("publicKey", str8);
            jSONObject.put("is_caijing_saas", str9);
            jSONObject.put("params", str10);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.ocr")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.ocr", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "doocr", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.switchBioPaymentState")
    public void switchBioPaymentState(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("appId") String str, @BridgeParam("signType") String str2, @BridgeParam("sign") String str3, @BridgeParam("uid") String str4, @BridgeParam("merchantId") String str5, @BridgeParam("did") String str6, @BridgeParam("timestamp") String str7, @BridgeParam("open") String str8, @BridgeParam("member_biz_order_no") String str9, @BridgeParam("verify_type") String str10, @BridgeParam("verify_info") String str11, @BridgeParam("is_caijing_saas") String str12, @BridgeParam("source") String str13) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appId", str);
            jSONObject.put("signType", str2);
            jSONObject.put("sign", str3);
            jSONObject.put("uid", str4);
            jSONObject.put("merchantId", str5);
            jSONObject.put("did", str6);
            jSONObject.put("timestamp", str7);
            jSONObject.put("open", str8);
            jSONObject.put("member_biz_order_no", str9);
            jSONObject.put("verify_type", str10);
            jSONObject.put("verify_info", str11);
            if (!TextUtils.isEmpty(str13)) {
                jSONObject.put("source", str13);
            }
            if (!TextUtils.isEmpty(str12)) {
                jSONObject.put("is_caijing_saas", str12);
            }
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.switchBioPaymentState")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.switchBioPaymentState", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "swbiopay1sta1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @BridgeMethod("ttcjpay.goH5")
    public void openH5(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam(MiPushMessage.KEY_TITLE) String str, @BridgeParam("url") String str2, @BridgeParam("hide_status_bar") String str3, @BridgeParam("background_color") String str4, @BridgeParam("status_bar_text_style") String str5, @BridgeParam("back_button_color") String str6, @BridgeParam("back_button_icon") String str7, @BridgeParam("title_text_color") String str8, @BridgeParam("title_bar_bg_color") String str9, @BridgeParam("hide_title_bar") String str10, @BridgeParam("canvas_mode") String str11, @BridgeParam("show_loading") int i, @BridgeParam("enable_font_scale") String str12, @BridgeParam("is_caijing_saas") String str13) throws JSONException {
        IJSBMethod h5jsb;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(MiPushMessage.KEY_TITLE, str);
            jSONObject.put("url", str2);
            jSONObject.put("hide_status_bar", str3);
            jSONObject.put("background_color", str4);
            jSONObject.put("status_bar_text_style", str5);
            jSONObject.put("back_button_color", str6);
            jSONObject.put("back_button_icon", str7);
            jSONObject.put("title_text_color", str8);
            jSONObject.put("title_bar_bg_color", str9);
            jSONObject.put("hide_title_bar", str10);
            jSONObject.put("canvas_mode", str11);
            jSONObject.put("show_loading", i);
            jSONObject.put("enable_font_scale", str12);
            jSONObject.put("is_caijing_saas", str13);
            IPluginJSBHelper iPluginJSBHelper = this.LIZLLL;
            if (iPluginJSBHelper != null && (h5jsb = iPluginJSBHelper.getH5JSB("ttcjpay.goH5")) != null) {
                h5jsb.putDependency(CJJSBModuleView.class, this.LIZIZ);
                h5jsb.handle(iBridgeContext.getActivity(), jSONObject, new JSBCallBackWrapper(iBridgeContext, "ttcjpay.goH5", jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.h5.cj", "oph5", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
