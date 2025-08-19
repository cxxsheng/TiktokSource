package com.tt.miniapp.extraWeb.control;

import X.C0WN4;
import android.R;
import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.ViewGroup;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.service.protocol.inner.InnerService;
import com.bytedance.bdp.bdpbase.util.MimeTypeUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.net.NetWorkMonitorGlobalConfig;
import com.ss.android.ugc.aweme.net.model.InterceptActionEnum;
import com.ss.android.ugc.aweme.net.model.InterceptContext;
import com.ss.android.ugc.aweme.net.monitor.NetWorkMonitorManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.frontendapiinterface.ApiCallResultHelper;
import com.tt.frontendapiinterface.IBackPress;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.extraWeb.ComponentWebViewRender;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.jsbridge.JscCoreService;
import com.tt.miniapp.offlinezip.OfflineZipFileHelper;
import com.tt.miniapp.offlinezip.OfflineZipManager;
import com.tt.miniapp.offlinezip.OnOfflineResourceCheckAvailableListener;
import com.tt.miniapp.thread.ThreadUtil;
import com.tt.miniapp.util.AppbrandWebSettingsUtil;
import com.tt.miniapp.util.ToolUtils;
import com.tt.miniapp.view.webcore.BaseWebView;
import com.tt.miniapp.view.webcore.webclient.MiniAppWebClient;
import com.tt.miniapp.webbridge.WebBridge;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public class ModalWebViewControl extends ContextService<MiniAppContext> implements IBackPress {
    public static final int LOAD_FAILED = InnerService.LOAD_FAIL;
    public static final int PATH_AND_URL_EMPTY = InnerService.PATH_AND_URL_EMPTY;
    public static final int PATH_PARAM_ERROR = InnerService.PATH_PARAM_ERROR;
    public LinkedHashMap<Integer, Integer> mModalWebViewIndex;
    public SparseArray<ComponentWebViewRender> mModalWebViewRenderArray;

    public interface OpenModalWebViewListener {
        void onOpenModalWebView(boolean z, int i, String str, int i2);
    }

    public interface OperateModalWebViewShowStateListener {
        void onOperateShowStateFinish(boolean z);
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    private int getCurrentOpenModalWebViewId() {
        ComponentWebViewRender componentWebViewRenderValueAt;
        int size = this.mModalWebViewRenderArray.size() - 1;
        if (size >= 0 && (componentWebViewRenderValueAt = this.mModalWebViewRenderArray.valueAt(size)) != null) {
            return componentWebViewRenderValueAt.getWebViewId();
        }
        return -1;
    }

    public ModalWebViewControl(MiniAppContext miniAppContext) {
        super(miniAppContext);
        this.mModalWebViewRenderArray = new SparseArray<>();
        this.mModalWebViewIndex = new LinkedHashMap<>();
    }

    public boolean closeModalWebView(int i) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("ModalWebViewControl", "closeModalWebView");
        }
        final ComponentWebViewRender modalWebViewRender = getModalWebViewRender(i, true);
        if (modalWebViewRender == null) {
            return false;
        }
        ThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapp.extraWeb.control.ModalWebViewControl.6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                WebViewManager webViewManager = (WebViewManager) ModalWebViewControl.this.getAppContext().getService(WebViewManager.class);
                if (webViewManager != null) {
                    webViewManager.removeRender(modalWebViewRender.getWebViewId());
                }
                ToolUtils.clearWebView(modalWebViewRender.getWebView());
            }
        });
        return true;
    }

    private boolean checkStyleValid(JSONObject jSONObject) {
        if (jSONObject.has("left") || jSONObject.has("top") || jSONObject.has("width") || jSONObject.has("height")) {
            try {
                JSONObjectProtectorUtils.getInt(jSONObject, "left");
                JSONObjectProtectorUtils.getInt(jSONObject, "top");
                int i = JSONObjectProtectorUtils.getInt(jSONObject, "width");
                int i2 = JSONObjectProtectorUtils.getInt(jSONObject, "height");
                if (i < 0 || i2 < 0) {
                    return false;
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.ext11.con7.mod4", "chstyval", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogger.e("ModalWebViewControl", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), e);
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0012 A[Catch: all -> 0x0022, TryCatch #0 {, blocks: (B:5:0x0004, B:6:0x0008, B:8:0x0012, B:9:0x0020), top: B:14:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.tt.miniapp.extraWeb.ComponentWebViewRender getModalWebViewRender(int r4, boolean r5) {
        /*
            r3 = this;
            monitor-enter(r3)
            r0 = -1
            if (r4 != r0) goto L8
            int r4 = r3.getCurrentOpenModalWebViewId()     // Catch: java.lang.Throwable -> L22
        L8:
            android.util.SparseArray<com.tt.miniapp.extraWeb.ComponentWebViewRender> r0 = r3.mModalWebViewRenderArray     // Catch: java.lang.Throwable -> L22
            java.lang.Object r2 = r0.get(r4)     // Catch: java.lang.Throwable -> L22
            com.tt.miniapp.extraWeb.ComponentWebViewRender r2 = (com.tt.miniapp.extraWeb.ComponentWebViewRender) r2     // Catch: java.lang.Throwable -> L22
            if (r5 == 0) goto L20
            android.util.SparseArray<com.tt.miniapp.extraWeb.ComponentWebViewRender> r0 = r3.mModalWebViewRenderArray     // Catch: java.lang.Throwable -> L22
            r0.remove(r4)     // Catch: java.lang.Throwable -> L22
            java.util.LinkedHashMap<java.lang.Integer, java.lang.Integer> r1 = r3.mModalWebViewIndex     // Catch: java.lang.Throwable -> L22
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> L22
            r1.remove(r0)     // Catch: java.lang.Throwable -> L22
        L20:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L22
            return r2
        L22:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L22
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.extraWeb.control.ModalWebViewControl.getModalWebViewRender(int, boolean):com.tt.miniapp.extraWeb.ComponentWebViewRender");
    }

    public boolean isSameUri(Uri uri, Uri uri2) {
        if (uri == uri2) {
            return true;
        }
        if (uri != null && uri2 != null && TextUtils.equals(uri.getScheme(), uri2.getScheme()) && TextUtils.equals(uri.getHost(), uri2.getHost()) && TextUtils.equals(uri.getPath(), uri2.getPath())) {
            return true;
        }
        return false;
    }

    public boolean moduleFileExists(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        File offlineDir = OfflineZipFileHelper.INSTANCE.getOfflineDir(getAppContext().getApplicationContext());
        if (!TextUtils.isEmpty(str2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(File.separator);
            sb.append(str2);
            str = StringBuilderCache.release(sb);
        }
        return new File(offlineDir, str).exists();
    }

    public synchronized int getModalWebViewInsertIndex(ViewGroup viewGroup, int i) {
        ArrayList arrayList = new ArrayList(this.mModalWebViewIndex.entrySet());
        Collections.sort(arrayList, new Comparator<Map.Entry<Integer, Integer>>() { // from class: com.tt.miniapp.extraWeb.control.ModalWebViewControl.7
            @Override // java.util.Comparator
            public int compare(Map.Entry<Integer, Integer> entry, Map.Entry<Integer, Integer> entry2) {
                return entry.getValue().compareTo(entry2.getValue());
            }
        });
        this.mModalWebViewIndex.clear();
        int i2 = -1;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            Map.Entry entry = (Map.Entry) arrayList.get(i3);
            if (((Integer) entry.getKey()).intValue() == i) {
                i2 = i3;
            }
            this.mModalWebViewIndex.put((Integer) entry.getKey(), (Integer) entry.getValue());
        }
        if (i2 + 1 >= arrayList.size()) {
            return -1;
        }
        return viewGroup.indexOfChild(this.mModalWebViewRenderArray.get(((Integer) ((Map.Entry) arrayList.get(r1)).getKey()).intValue()).getWebView()) - 1;
    }

    /* renamed from: com.tt.miniapp.extraWeb.control.ModalWebViewControl$4, reason: invalid class name */
    public class AnonymousClass4 implements ICnCall<MiniAppFileDao, Object> {
        public final /* synthetic */ Activity val$activity;
        public final /* synthetic */ Uri val$loadUri;
        public final /* synthetic */ String val$loadUrl;
        public final /* synthetic */ String val$moduleName;
        public final /* synthetic */ String val$offlinePath;
        public final /* synthetic */ OpenModalWebViewListener val$openModalWebViewListener;
        public final /* synthetic */ boolean val$openModalWebViewWithHide;
        public final /* synthetic */ ModalWebViewStyle val$style;
        public final /* synthetic */ boolean val$useLocalUrl;

        @Override // com.bytedance.bdp.appbase.chain.ICnCall
        public Object call(MiniAppFileDao miniAppFileDao, Flow flow) throws JSONException {
            final boolean[] zArr = {true};
            final BaseWebView baseWebView = new BaseWebView(this.val$activity);
            baseWebView.bindAppContext(ModalWebViewControl.this.getAppContext());
            baseWebView.setBackgroundColor(0);
            BaseBundleModel baseBundle = ((JsRuntimeService) ModalWebViewControl.this.getAppContext().getService(JsRuntimeService.class)).getBaseBundle();
            MiniAppWebClient miniAppWebClient = new MiniAppWebClient(baseBundle, baseWebView.getContext()) { // from class: com.tt.miniapp.extraWeb.control.ModalWebViewControl.4.1
                @Override // com.tt.miniapp.view.webcore.webclient.MiniAppWebClient, android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                    return com_tt_miniapp_extraWeb_control_ModalWebViewControl$4$1_com_ss_android_ugc_aweme_net_lancet_WebLancet_shouldInterceptRequest(this, webView, webResourceRequest);
                }

                @Override // com.tt.miniapp.view.webcore.webclient.MiniAppWebClient, android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str) {
                    INVOKESPECIAL_com_tt_miniapp_extraWeb_control_ModalWebViewControl$4$1_com_ss_android_ugc_aweme_security_web_WebViewClientLancet_onPageFinished(this, webView, str);
                    if (!TextUtils.isEmpty(str) && ModalWebViewControl.this.isSameUri(Uri.parse(str), AnonymousClass4.this.val$loadUri)) {
                        BdpPool.execute(new Runnable() { // from class: com.tt.miniapp.extraWeb.control.ModalWebViewControl.4.1.1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public void run() {
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                if (zArr[0]) {
                                    AnonymousClass4.this.val$openModalWebViewListener.onOpenModalWebView(true, 0, null, baseWebView.webviewId);
                                    InnerEventHelper.mpOpenModalWebviewResultSuccess(ModalWebViewControl.this.getAppContext());
                                } else {
                                    AnonymousClass4.this.val$openModalWebViewListener.onOpenModalWebView(false, ModalWebViewControl.LOAD_FAILED, "load failed", baseWebView.webviewId);
                                }
                            }
                        });
                    }
                }

                public WebResourceResponse com_tt_miniapp_extraWeb_control_ModalWebViewControl$4$1__shouldInterceptRequest$___twin___(WebView webView, WebResourceRequest webResourceRequest) {
                    if (webResourceRequest != null && webResourceRequest.getUrl() != null) {
                        Uri url = webResourceRequest.getUrl();
                        String scheme = url.getScheme();
                        String path = url.getPath();
                        if (AnonymousClass4.this.val$useLocalUrl && TextUtils.equals(scheme, "file") && !TextUtils.isEmpty(path) && !path.startsWith(AnonymousClass4.this.val$offlinePath)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(AnonymousClass4.this.val$offlinePath);
                            sb.append(path);
                            try {
                                File file = new File(StringBuilderCache.release(sb));
                                if (file.getCanonicalPath().startsWith(AnonymousClass4.this.val$offlinePath) && file.exists()) {
                                    return new WebResourceResponse(MimeTypeUtil.getMimeType(url.toString()), "UTF-8", new FileInputStream(file));
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.tt.m.ext11.con7.ModalWebViewControl$4$1", "com_tt_miniapp_extraWeb_control_ModalWebViewControl$4$1__shouldInterceptRequest$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                                BdpLogger.e("ModalWebViewControl", "shouldInterceptRequest", e);
                            }
                        }
                        return super.shouldInterceptRequest(webView, webResourceRequest);
                    }
                    return super.shouldInterceptRequest(webView, webResourceRequest);
                }

                public static void INVOKESPECIAL_com_tt_miniapp_extraWeb_control_ModalWebViewControl$4$1_com_ss_android_ugc_aweme_security_web_WebViewClientLancet_onPageFinished(MiniAppWebClient miniAppWebClient2, WebView webView, String str) {
                    if (C0WN4.LIZIZ(webView, HostLancetType.WebViewClientLancet)) {
                        super.onPageFinished(webView, str);
                    } else {
                        WebViewPageContextProvider.INSTANCE.getAndAddPageContainer(webView).loadNewUrl(str);
                        super.onPageFinished(webView, str);
                    }
                }

                public static WebResourceResponse com_tt_miniapp_extraWeb_control_ModalWebViewControl$4$1_com_ss_android_ugc_aweme_net_lancet_WebLancet_shouldInterceptRequest(AnonymousClass1 anonymousClass1, WebView webView, WebResourceRequest webResourceRequest) {
                    if (!NetWorkMonitorGlobalConfig.isReady()) {
                        return anonymousClass1.com_tt_miniapp_extraWeb_control_ModalWebViewControl$4$1__shouldInterceptRequest$___twin___(webView, webResourceRequest);
                    }
                    InterceptContext<WebResourceRequest, WebResourceResponse> interceptContextOnShouldInterceptRequest = NetWorkMonitorManager.instance.onShouldInterceptRequest(new InterceptContext<>(webResourceRequest, null, webView, null, null, InterceptActionEnum.CONTINUE));
                    if (interceptContextOnShouldInterceptRequest.getAction() == InterceptActionEnum.INTERCEPT && interceptContextOnShouldInterceptRequest.getResponse() != null) {
                        return interceptContextOnShouldInterceptRequest.getResponse();
                    }
                    if (interceptContextOnShouldInterceptRequest.getAction() == InterceptActionEnum.EXCEPTION && interceptContextOnShouldInterceptRequest.getException() != null) {
                        throw interceptContextOnShouldInterceptRequest.getException();
                    }
                    return anonymousClass1.com_tt_miniapp_extraWeb_control_ModalWebViewControl$4$1__shouldInterceptRequest$___twin___(interceptContextOnShouldInterceptRequest.getWebView(), interceptContextOnShouldInterceptRequest.getRequest());
                }

                @Override // com.tt.miniapp.view.webcore.webclient.MiniAppWebClient, android.webkit.WebViewClient
                public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                    boolean zIsSameUri = ModalWebViewControl.this.isSameUri(webResourceRequest.getUrl(), AnonymousClass4.this.val$loadUri);
                    if (zIsSameUri) {
                        zArr[0] = false;
                    }
                    MiniAppContext appContext = ModalWebViewControl.this.getAppContext();
                    AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                    boolean zModuleFileExists = ModalWebViewControl.this.moduleFileExists(anonymousClass4.val$moduleName, "index.html");
                    int errorCode = webResourceError.getErrorCode();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("description:");
                    sb.append((Object) webResourceError.getDescription());
                    sb.append("failingUrl:");
                    sb.append(webResourceRequest.getUrl());
                    InnerEventHelper.mpOpenModalWebviewResultFail(appContext, zIsSameUri, zModuleFileExists, errorCode, StringBuilderCache.release(sb));
                    super.onReceivedError(webView, webResourceRequest, webResourceError);
                }

                @Override // android.webkit.WebViewClient
                public void onReceivedError(WebView webView, int i, String str, String str2) {
                    boolean z = false;
                    if (!TextUtils.isEmpty(str2)) {
                        boolean zIsSameUri = ModalWebViewControl.this.isSameUri(Uri.parse(str2), AnonymousClass4.this.val$loadUri);
                        if (zIsSameUri) {
                            zArr[0] = false;
                        }
                        z = zIsSameUri;
                    }
                    MiniAppContext appContext = ModalWebViewControl.this.getAppContext();
                    AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                    boolean zModuleFileExists = ModalWebViewControl.this.moduleFileExists(anonymousClass4.val$moduleName, "index.html");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("description:");
                    sb.append(str);
                    sb.append("failingUrl:");
                    sb.append(str2);
                    InnerEventHelper.mpOpenModalWebviewResultFail(appContext, z, zModuleFileExists, i, StringBuilderCache.release(sb));
                    super.onReceivedError(webView, i, str, str2);
                }
            };
            miniAppWebClient.bindMiniAppFileDao(miniAppFileDao);
            miniAppWebClient.bindAppContext(ModalWebViewControl.this.getAppContext(), "");
            GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(baseWebView, miniAppWebClient);
            ComponentWebViewRender componentWebViewRender = new ComponentWebViewRender(ModalWebViewControl.this.getAppContext(), baseWebView);
            WebBridge webBridge = new WebBridge(baseWebView);
            webBridge.bindAppContext(ModalWebViewControl.this.getAppContext(), componentWebViewRender);
            baseWebView.addJavascriptInterface(webBridge, "ttJSCore");
            ((JsRuntimeService) ModalWebViewControl.this.getAppContext().getService(JsRuntimeService.class)).notifyWebViewReady(baseWebView.webviewId);
            AppbrandWebSettingsUtil.setDefaultSetting(baseBundle.getVersionInfo(), baseWebView.getSettings());
            AppbrandWebSettingsUtil.setSafeBrowsingEnable(baseWebView.getSettings());
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(baseWebView, this.val$loadUrl);
            synchronized (ModalWebViewControl.this) {
                ModalWebViewControl.this.mModalWebViewRenderArray.put(baseWebView.webviewId, componentWebViewRender);
                ModalWebViewControl.this.mModalWebViewIndex.put(Integer.valueOf(baseWebView.webviewId), Integer.valueOf(this.val$style.zIndex));
            }
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) this.val$activity.findViewById(R.id.content), 0);
            ModalWebViewStyle modalWebViewStyle = this.val$style;
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(modalWebViewStyle.width, modalWebViewStyle.height);
            ModalWebViewStyle modalWebViewStyle2 = this.val$style;
            marginLayoutParams.leftMargin = modalWebViewStyle2.left;
            marginLayoutParams.topMargin = modalWebViewStyle2.top;
            viewGroup.addView(baseWebView, ModalWebViewControl.this.getModalWebViewInsertIndex(viewGroup, baseWebView.webviewId), marginLayoutParams);
            ModalWebViewStyle modalWebViewStyle3 = this.val$style;
            if (modalWebViewStyle3.left > 0 || modalWebViewStyle3.top > 0) {
                TimonTransmit.android_view_View_post(baseWebView, new Runnable() { // from class: com.tt.miniapp.extraWeb.control.ModalWebViewControl.4.2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) baseWebView.getLayoutParams();
                        int i = marginLayoutParams2.leftMargin;
                        ModalWebViewStyle modalWebViewStyle4 = AnonymousClass4.this.val$style;
                        int i2 = modalWebViewStyle4.left;
                        if (i != i2) {
                            marginLayoutParams2.leftMargin = i2;
                        }
                        int i3 = marginLayoutParams2.topMargin;
                        int i4 = modalWebViewStyle4.top;
                        if (i3 != i4) {
                            marginLayoutParams2.topMargin = i4;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(baseWebView, marginLayoutParams2);
                    }
                });
            }
            ((WebViewManager) ModalWebViewControl.this.getAppContext().getService(WebViewManager.class)).addRender(componentWebViewRender);
            if (this.val$openModalWebViewWithHide) {
                baseWebView.setVisibility(8);
                return null;
            }
            return null;
        }

        public AnonymousClass4(Activity activity, Uri uri, String str, OpenModalWebViewListener openModalWebViewListener, boolean z, String str2, String str3, ModalWebViewStyle modalWebViewStyle, boolean z2) {
            this.val$activity = activity;
            this.val$loadUri = uri;
            this.val$moduleName = str;
            this.val$openModalWebViewListener = openModalWebViewListener;
            this.val$useLocalUrl = z;
            this.val$offlinePath = str2;
            this.val$loadUrl = str3;
            this.val$style = modalWebViewStyle;
            this.val$openModalWebViewWithHide = z2;
        }
    }

    public void openModalWebView(String str, final OpenModalWebViewListener openModalWebViewListener) throws IOException {
        boolean sandboxMode;
        String strOptString;
        final boolean z;
        final boolean z2;
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("ModalWebViewControl", "openModalWebView");
        }
        final FragmentActivity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            BdpLogger.e("ModalWebViewControl", "openModalWebView currentActivity == null");
            openModalWebViewListener.onOpenModalWebView(false, 1003, "activity is null", -1);
            InnerEventHelper.mpOpenModalWebviewResultFail(getAppContext(), true, true, 1003, "activity is null");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            BdpLogger.e("ModalWebViewControl", "openModalWebView TextUtils.isEmpty(params)");
            int i = PATH_AND_URL_EMPTY;
            openModalWebViewListener.onOpenModalWebView(false, i, "path and url are both empty", -1);
            InnerEventHelper.mpOpenModalWebviewResultFail(getAppContext(), true, true, i, "path and url are both empty");
            return;
        }
        final ModalWebViewStyle modalWebViewStyle = new ModalWebViewStyle(0, 0, -1, -1, 0);
        if (getAppContext().getAppInfo().getSchemeInfo() != null) {
            sandboxMode = getAppContext().getAppInfo().getSchemeInfo().getSandboxMode();
        } else {
            sandboxMode = false;
        }
        try {
            final String canonicalPath = OfflineZipFileHelper.INSTANCE.getOfflineDir(currentActivity.getBaseContext()).getCanonicalPath();
            JSONObject jSONObject = new JSONObject(str);
            try {
                String strOptString2 = jSONObject.optString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("style");
                if (jSONObjectOptJSONObject != null && !TextUtils.equals("{}", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject))) {
                    if (!checkStyleValid(jSONObjectOptJSONObject)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("openModalWebView style params invalid ");
                        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject));
                        BdpLogger.e("ModalWebViewControl", StringBuilderCache.release(sb));
                        String strGenerateIllegalParamExtraInfo = ApiCallResultHelper.generateIllegalParamExtraInfo("style");
                        openModalWebViewListener.onOpenModalWebView(false, 1003, strGenerateIllegalParamExtraInfo, -1);
                        InnerEventHelper.mpOpenModalWebviewResultFail(getAppContext(), true, true, 1003, strGenerateIllegalParamExtraInfo);
                        return;
                    }
                    if (jSONObjectOptJSONObject.has("left") && jSONObjectOptJSONObject.has("top") && jSONObjectOptJSONObject.has("width") && jSONObjectOptJSONObject.has("height")) {
                        modalWebViewStyle.left = (int) UIUtils.dip2Px(currentActivity, jSONObjectOptJSONObject.optInt("left"));
                        modalWebViewStyle.top = (int) UIUtils.dip2Px(currentActivity, jSONObjectOptJSONObject.optInt("top"));
                        modalWebViewStyle.width = (int) UIUtils.dip2Px(currentActivity, jSONObjectOptJSONObject.optInt("width"));
                        modalWebViewStyle.height = (int) UIUtils.dip2Px(currentActivity, jSONObjectOptJSONObject.optInt("height"));
                    }
                    modalWebViewStyle.zIndex = jSONObjectOptJSONObject.optInt("zIndex");
                }
                if (!TextUtils.isEmpty(strOptString2) && strOptString2.startsWith("ttoffline")) {
                    strOptString = OfflineZipManager.INSTANCE.offlineUrlToFileUrl(currentActivity.getBaseContext(), strOptString2, sandboxMode);
                    if (TextUtils.isEmpty(strOptString)) {
                        BdpLogger.e("ModalWebViewControl", "openModalWebView TextUtils.isEmpty(loadUrl) params:", str);
                        String strGenerateIllegalParamExtraInfo2 = ApiCallResultHelper.generateIllegalParamExtraInfo(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
                        int i2 = PATH_PARAM_ERROR;
                        openModalWebViewListener.onOpenModalWebView(false, i2, strGenerateIllegalParamExtraInfo2, -1);
                        InnerEventHelper.mpOpenModalWebviewResultFail(getAppContext(), true, true, i2, strGenerateIllegalParamExtraInfo2);
                    }
                    z = true;
                } else {
                    strOptString = jSONObject.optString("url");
                    if (TextUtils.isEmpty(strOptString)) {
                        BdpLogger.e("ModalWebViewControl", "openModalWebView TextUtils.isEmpty(loadUrl) params:", str);
                        String strGenerateIllegalParamExtraInfo3 = ApiCallResultHelper.generateIllegalParamExtraInfo("url");
                        openModalWebViewListener.onOpenModalWebView(false, 1003, strGenerateIllegalParamExtraInfo3, -1);
                        InnerEventHelper.mpOpenModalWebviewResultFail(getAppContext(), true, true, 1003, strGenerateIllegalParamExtraInfo3);
                        return;
                    }
                    z = false;
                }
                if (jSONObject.optInt("hide") == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                String str2 = "pay-sandbox";
                if (!TextUtils.isEmpty(strOptString) && strOptString.contains(canonicalPath)) {
                    String strSubstring = strOptString.substring(strOptString.indexOf(canonicalPath) + canonicalPath.length());
                    if (strSubstring.length() > 0 && strSubstring.indexOf(File.separator) == 0) {
                        strSubstring = strSubstring.substring(1);
                    }
                    if (!sandboxMode) {
                        str2 = strSubstring.split(File.separator)[0];
                    }
                    final String str3 = str2;
                    final String str4 = strOptString;
                    OfflineZipManager.INSTANCE.loadOfflineResource(currentActivity.getBaseContext(), str2, "micro_app", new OnOfflineResourceCheckAvailableListener() { // from class: com.tt.miniapp.extraWeb.control.ModalWebViewControl.1
                        @Override // com.tt.miniapp.offlinezip.OnOfflineResourceCheckAvailableListener
                        public void onComplete(boolean z3) {
                            ModalWebViewControl.this.loadWebView(currentActivity, str3, openModalWebViewListener, z, canonicalPath, str4, modalWebViewStyle, z2);
                        }
                    });
                    return;
                }
                if (sandboxMode && z) {
                    final boolean z3 = true;
                    final String str5 = strOptString;
                    OfflineZipManager.INSTANCE.loadOfflineResource(currentActivity.getBaseContext(), "pay-sandbox", "micro_app", new OnOfflineResourceCheckAvailableListener() { // from class: com.tt.miniapp.extraWeb.control.ModalWebViewControl.2
                        @Override // com.tt.miniapp.offlinezip.OnOfflineResourceCheckAvailableListener
                        public void onComplete(boolean z4) {
                            ModalWebViewControl.this.loadWebView(currentActivity, "pay-sandbox", openModalWebViewListener, z3, canonicalPath, str5, modalWebViewStyle, z2);
                        }
                    });
                    return;
                }
                loadWebView(currentActivity, "pay", openModalWebViewListener, z, canonicalPath, strOptString, modalWebViewStyle, z2);
                MiniAppContext appContext = getAppContext();
                boolean zModuleFileExists = moduleFileExists("pay", "index.html");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("description:unbelivablefailingUrl:");
                sb2.append(strOptString);
                InnerEventHelper.mpOpenModalWebviewResultFail(appContext, true, zModuleFileExists, 0, StringBuilderCache.release(sb2));
            } catch (Exception e) {
                e = e;
                CatcherTrace.reportThrowable(e, "c.tt.m.ext11.con7.mod4", "opmod6wev", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("ModalWebViewControl", "openModalWebView", e);
                String strGenerateThrowableExtraInfo = ApiCallResultHelper.generateThrowableExtraInfo(e);
                openModalWebViewListener.onOpenModalWebView(false, 1003, strGenerateThrowableExtraInfo, -1);
                InnerEventHelper.mpOpenModalWebviewResultFail(getAppContext(), true, true, 1003, strGenerateThrowableExtraInfo);
                MiniAppContext appContext2 = getAppContext();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("openModalWebView parse loadUrl exception:");
                sb3.append(e);
                InnerEventHelper.mpTechnologyMsg(appContext2, StringBuilderCache.release(sb3));
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    @Override // com.tt.frontendapiinterface.IBackPress
    public boolean onBackPressed(int i, ExitReason exitReason, String str) {
        int currentOpenModalWebViewId = getCurrentOpenModalWebViewId();
        if (currentOpenModalWebViewId != -1) {
            ((JscCoreService) getAppContext().getService(JscCoreService.class)).sendAppOnPressBackButton("modalWebview", currentOpenModalWebViewId);
            return true;
        }
        return false;
    }

    public void operateModalWebViewShowState(int i, final boolean z, final OperateModalWebViewShowStateListener operateModalWebViewShowStateListener) {
        final ComponentWebViewRender modalWebViewRender = getModalWebViewRender(i, false);
        if (modalWebViewRender != null) {
            ThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapp.extraWeb.control.ModalWebViewControl.5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    BaseWebView webView = modalWebViewRender.getWebView();
                    int i2 = 0;
                    if (webView != null) {
                        if (!z) {
                            i2 = 8;
                        }
                        webView.setVisibility(i2);
                        operateModalWebViewShowStateListener.onOperateShowStateFinish(true);
                        return;
                    }
                    operateModalWebViewShowStateListener.onOperateShowStateFinish(false);
                }
            });
        } else {
            operateModalWebViewShowStateListener.onOperateShowStateFinish(false);
        }
    }

    public static class ModalWebViewStyle {
        public int height;
        public int left;
        public int top;
        public int width;
        public int zIndex;

        public ModalWebViewStyle(int i, int i2, int i3, int i4, int i5) {
            this.left = i;
            this.top = i2;
            this.width = i3;
            this.height = i4;
            this.zIndex = i5;
        }
    }

    public void loadWebView(Activity activity, final String str, OpenModalWebViewListener openModalWebViewListener, boolean z, String str2, String str3, ModalWebViewStyle modalWebViewStyle, boolean z2) {
        Uri uri = Uri.parse(str3);
        Chain<MiniAppFileDao> chainLoadMiniAppFileDao = ((AbsPkgSource) getAppContext().getService(AbsPkgSource.class)).loadMiniAppFileDao();
        chainLoadMiniAppFileDao.runOnMain();
        chainLoadMiniAppFileDao.map(new AnonymousClass4(activity, uri, str, openModalWebViewListener, z, str2, str3, modalWebViewStyle, z2)).catchJava(Throwable.class, new ICnCall<Throwable, Object>() { // from class: com.tt.miniapp.extraWeb.control.ModalWebViewControl.3
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public Object call(Throwable th, Flow flow) {
                String stackTraceString = Log.getStackTraceString(th);
                BdpLogger.e("ModalWebViewControl", "shouldInterceptRequest", stackTraceString);
                InnerEventHelper.mpOpenModalWebviewResultFail(ModalWebViewControl.this.getAppContext(), true, ModalWebViewControl.this.moduleFileExists(str, "index.html"), 1003, stackTraceString);
                return null;
            }
        }).start();
    }
}
