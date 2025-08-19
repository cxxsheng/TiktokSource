package com.tt.miniapp.component.nativeview;

import android.app.Activity;
import android.webkit.GeolocationPermissions;
import android.webkit.PermissionRequest;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionResult;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService;
import com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.net.NetWorkMonitorGlobalConfig;
import com.ss.android.ugc.aweme.net.lancet.WebLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.component.nativeview.webview.NativeWebView;
import com.tt.miniapp.component.nativeview.webview.NativeWebViewChromeClient;
import com.tt.miniapp.component.nativeview.webview.WebviewSafeUtil;
import com.tt.miniapp.event.InnerEventHelper;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class NativeWebViewChromeClientFlavor extends NativeWebViewChromeClient {
    public final long INTERNAL;
    public final HashMap<String, Long> mOrigins;
    public final HashMap<String, Boolean[]> mPermissionRequestCache;

    public interface HostPermissionRequestResult {
        void onDenied();

        void onGranted();
    }

    /* renamed from: com_tt_miniapp_component_nativeview_NativeWebViewChromeClientFlavor_-1967324548_android_webkit_PermissionRequest_deny, reason: not valid java name */
    public static void m1051x260bf1ce(PermissionRequest permissionRequest) {
        if (HeliosOptimize.shouldSkip(102606, permissionRequest)) {
            permissionRequest.deny();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102606, permissionRequest, objArr)) {
            permissionRequest.deny();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(-1967324548);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102606, "android/webkit/PermissionRequest", "deny", permissionRequest, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        permissionRequest.deny();
    }

    private int getPermissionDialogContentResId(boolean z, boolean z2) {
        return z ? z2 ? R.string.__res_0x7f115b5c : R.string.__res_0x7f115b5a : R.string.__res_0x7f115b5b;
    }

    @Override // android.webkit.WebChromeClient
    public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) throws JSONException {
        Object[] objArr = {str, callback};
        if (!(HeliosOptimize.shouldSkip(100003, this, objArr) | HeliosOptimize.shouldSkip(100003, this))) {
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;Landroid/webkit/GeolocationPermissions$Callback;)V");
            extraInfo.setHashTokenValue(-969306152);
            extraInfo.psm = 0;
            if (heliosApiHook.preInvoke(100003, "com/tt/miniapp/component/nativeview/NativeWebViewChromeClientFlavor", "onGeolocationPermissionsShowPrompt", this, objArr, "void", extraInfo).isIntercept()) {
                return;
            }
        }
        com_tt_miniapp_component_nativeview_NativeWebViewChromeClientFlavor_com_ss_android_ugc_aweme_net_lancet_WebLancet_onGeolocationPermissionsShowPrompt(this, str, callback);
    }

    @Override // android.webkit.WebChromeClient
    public void onPermissionRequest(final PermissionRequest permissionRequest) {
        Object[] objArr = {permissionRequest};
        if (!(HeliosOptimize.shouldSkip(102604, this, objArr) | HeliosOptimize.shouldSkip(102604, this))) {
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/webkit/PermissionRequest;)V");
            extraInfo.setHashTokenValue(-1967324548);
            extraInfo.psm = 0;
            if (heliosApiHook.preInvoke(102604, "com/tt/miniapp/component/nativeview/NativeWebViewChromeClientFlavor", "onPermissionRequest", this, objArr, "void", extraInfo).isIntercept()) {
                return;
            }
        }
        BdpLogger.i("tma_NativeWebViewChromeClient", "onPermissionRequest");
        String url = this.nativeWebView.getUrl();
        if (!WebviewSafeUtil.INSTANCE.isUrlInRecorderWhiteList(this.bdpAppContext, url)) {
            BdpLogger.e("tma_NativeWebViewChromeClient", "onPermissionRequest error: not int white list");
            InnerEventHelper.mpInvokeWebViewComponentUnSafeApi(this.bdpAppContext, "onPermissionRequestNotAllowList", url);
            m1051x260bf1ce(permissionRequest);
            return;
        }
        InnerEventHelper.mpInvokeWebViewComponentUnSafeApi(this.bdpAppContext, "native_getUserMedia", url);
        final String[] resources = permissionRequest.getResources();
        final LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean z = false;
        boolean z2 = false;
        for (String str : resources) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("need resource: ");
            sb.append(str);
            BdpLogger.i("tma_NativeWebViewChromeClient", StringBuilderCache.release(sb));
            if (str.equals("android.webkit.resource.VIDEO_CAPTURE")) {
                linkedHashSet.add("android.permission.CAMERA");
                z2 = true;
            }
            if (str.equals("android.webkit.resource.AUDIO_CAPTURE")) {
                linkedHashSet.add("android.permission.RECORD_AUDIO");
                z = true;
            }
        }
        if (linkedHashSet.isEmpty()) {
            BdpLogger.i("tma_NativeWebViewChromeClient", "onPermissionRequest error: no media permission needed");
            m1051x260bf1ce(permissionRequest);
            return;
        }
        final Activity currentActivity = this.bdpAppContext.getCurrentActivity();
        if (currentActivity == null) {
            BdpLogger.i("tma_NativeWebViewChromeClient", "onPermissionRequest error: no activity found, deny as default");
            m1051x260bf1ce(permissionRequest);
        } else {
            final BdpPermissionService bdpPermissionService = (BdpPermissionService) BdpManager.getInst().getService(BdpPermissionService.class);
            showPageAuthRequestModel(currentActivity, url, z, z2, new HostPermissionRequestResult() { // from class: com.tt.miniapp.component.nativeview.NativeWebViewChromeClientFlavor.3
                public static void com_tt_miniapp_component_nativeview_NativeWebViewChromeClientFlavor$3_940498408_android_webkit_PermissionRequest_deny(PermissionRequest permissionRequest2) {
                    if (HeliosOptimize.shouldSkip(102606, permissionRequest2)) {
                        permissionRequest2.deny();
                        return;
                    }
                    Object[] objArr2 = new Object[0];
                    if (HeliosOptimize.shouldSkip(102606, permissionRequest2, objArr2)) {
                        permissionRequest2.deny();
                        return;
                    }
                    HeliosApiHook heliosApiHook2 = new HeliosApiHook();
                    ExtraInfo extraInfo2 = new ExtraInfo(false, "()V");
                    extraInfo2.setHashTokenValue(940498408);
                    extraInfo2.psm = 0;
                    if (heliosApiHook2.preInvoke(102606, "android/webkit/PermissionRequest", "deny", permissionRequest2, objArr2, "void", extraInfo2).isIntercept()) {
                        return;
                    }
                    permissionRequest2.deny();
                }

                @Override // com.tt.miniapp.component.nativeview.NativeWebViewChromeClientFlavor.HostPermissionRequestResult
                public void onDenied() {
                    com_tt_miniapp_component_nativeview_NativeWebViewChromeClientFlavor$3_940498408_android_webkit_PermissionRequest_deny(permissionRequest);
                }

                @Override // com.tt.miniapp.component.nativeview.NativeWebViewChromeClientFlavor.HostPermissionRequestResult
                public void onGranted() {
                    bdpPermissionService.requestPermissions(currentActivity, linkedHashSet, new PermissionRequestAction() { // from class: com.tt.miniapp.component.nativeview.NativeWebViewChromeClientFlavor.3.1
                        /* renamed from: com_tt_miniapp_component_nativeview_NativeWebViewChromeClientFlavor$3$1_-195959369_android_webkit_PermissionRequest_grant, reason: not valid java name */
                        public static void m1053x9e99c4ad(PermissionRequest permissionRequest2, String[] strArr) {
                            if (HeliosOptimize.shouldSkip(102605, permissionRequest2)) {
                                permissionRequest2.grant(strArr);
                                return;
                            }
                            Object[] objArr2 = {strArr};
                            if (HeliosOptimize.shouldSkip(102605, permissionRequest2, objArr2)) {
                                permissionRequest2.grant(strArr);
                                return;
                            }
                            HeliosApiHook heliosApiHook2 = new HeliosApiHook();
                            ExtraInfo extraInfo2 = new ExtraInfo(false, "([Ljava/lang/String;)V");
                            extraInfo2.setHashTokenValue(-195959369);
                            extraInfo2.psm = 0;
                            if (heliosApiHook2.preInvoke(102605, "android/webkit/PermissionRequest", "grant", permissionRequest2, objArr2, "void", extraInfo2).isIntercept()) {
                                return;
                            }
                            permissionRequest2.grant(strArr);
                        }

                        public static void com_tt_miniapp_component_nativeview_NativeWebViewChromeClientFlavor$3$1_894321446_android_webkit_PermissionRequest_deny(PermissionRequest permissionRequest2) {
                            if (HeliosOptimize.shouldSkip(102606, permissionRequest2)) {
                                permissionRequest2.deny();
                                return;
                            }
                            Object[] objArr2 = new Object[0];
                            if (HeliosOptimize.shouldSkip(102606, permissionRequest2, objArr2)) {
                                permissionRequest2.deny();
                                return;
                            }
                            HeliosApiHook heliosApiHook2 = new HeliosApiHook();
                            ExtraInfo extraInfo2 = new ExtraInfo(false, "()V");
                            extraInfo2.setHashTokenValue(894321446);
                            extraInfo2.psm = 0;
                            if (heliosApiHook2.preInvoke(102606, "android/webkit/PermissionRequest", "deny", permissionRequest2, objArr2, "void", extraInfo2).isIntercept()) {
                                return;
                            }
                            permissionRequest2.deny();
                        }

                        @Override // com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction
                        public void onGranted() {
                            BdpLogger.i("tma_NativeWebViewChromeClient", "requestPermissions: grant");
                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                            m1053x9e99c4ad(permissionRequest, resources);
                        }

                        @Override // com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction
                        public void onDenied(List<BdpPermissionResult> list) {
                            BdpLogger.i("tma_NativeWebViewChromeClient", "request system permissions: deny");
                            com_tt_miniapp_component_nativeview_NativeWebViewChromeClientFlavor$3$1_894321446_android_webkit_PermissionRequest_deny(permissionRequest);
                        }
                    }, "bpea-miniapp_webview_media");
                }
            });
        }
    }

    public NativeWebViewChromeClientFlavor(NativeWebView nativeWebView, BdpAppContext bdpAppContext) {
        super(nativeWebView, bdpAppContext);
        this.mOrigins = new HashMap<>();
        this.INTERNAL = PageSessionHandleDelay.DEFAULT;
        this.mPermissionRequestCache = new HashMap<>();
    }

    public void com_tt_miniapp_component_nativeview_NativeWebViewChromeClientFlavor__onGeolocationPermissionsShowPrompt$___twin___(final String str, final GeolocationPermissions.Callback callback) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("tma_NativeWebViewChromeClient", "location permission ", str);
        }
        if (this.nativeWebView.getWebViewAuthProcess() != null && !this.nativeWebView.getWebViewAuthProcess().enableJs()) {
            InnerEventHelper.mpInvokeWebViewComponentUnSafeApi(this.bdpAppContext, "native_getCurrentPosition", str);
        }
        if (this.nativeWebView.getWebViewAuthProcess() != null && !this.nativeWebView.getWebViewAuthProcess().enableGeolocationPermissions()) {
            callbackGeolocationPermissions(str, callback, false);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long l = this.mOrigins.get(str);
        this.mOrigins.put(str, Long.valueOf(jCurrentTimeMillis));
        if (l != null && jCurrentTimeMillis - l.longValue() < PageSessionHandleDelay.DEFAULT) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("tma_NativeWebViewChromeClient", "request internal too short, origin", str);
            }
            callbackGeolocationPermissions(str, callback, false);
        } else {
            AuthorizeManager authorizeManager = ((AuthorizationService) this.bdpAppContext.getService(AuthorizationService.class)).getAuthorizeManager();
            List listSingletonList = Collections.singletonList(MiniAppPermissions.LOCATION);
            AppPermissionRequest.RequestExtra.Builder builder = new AppPermissionRequest.RequestExtra.Builder();
            builder.setNeedAuthPrivacyScopes(Collections.singletonList(5));
            authorizeManager.requestBdpAppPermission(new AppPermissionRequest(listSingletonList, builder.build()), new AppAuthorizeCallback() { // from class: com.tt.miniapp.component.nativeview.NativeWebViewChromeClientFlavor.1
                @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                public void onDenied(AppPermissionResult appPermissionResult) {
                    NativeWebViewChromeClientFlavor.this.callbackGeolocationPermissions(str, callback, false);
                }

                @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                public void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> extendDataFetchResult) {
                    NativeWebViewChromeClientFlavor.this.callbackGeolocationPermissions(str, callback, false);
                }

                @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                public void onGranted(AppPermissionResult appPermissionResult) {
                    NativeWebViewChromeClientFlavor.this.callbackGeolocationPermissions(str, callback, true);
                }
            }, "bpea-miniapp_NativeWebViewChromeClientFlavor_location_permission");
        }
    }

    public void callbackGeolocationPermissions(final String str, final GeolocationPermissions.Callback callback, final boolean z) {
        BdpPool.runOnMain(new Runnable() { // from class: com.tt.miniapp.component.nativeview.NativeWebViewChromeClientFlavor.2
            public CallbackRunnable _d_p;

            /* renamed from: com_tt_miniapp_component_nativeview_NativeWebViewChromeClientFlavor$2_-122403304_android_webkit_GeolocationPermissions$Callback_invoke, reason: not valid java name */
            public static void m1052x343fe995(GeolocationPermissions.Callback callback2, String str2, boolean z2, boolean z3) {
                if (HeliosOptimize.shouldSkip(100012, callback2)) {
                    callback2.invoke(str2, z2, z3);
                    return;
                }
                Object[] objArr = {str2, Boolean.valueOf(z2), Boolean.valueOf(z3)};
                if (HeliosOptimize.shouldSkip(100012, callback2, objArr)) {
                    callback2.invoke(str2, z2, z3);
                    return;
                }
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;ZZ)V");
                extraInfo.setHashTokenValue(-122403304);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100012, "android/webkit/GeolocationPermissions$Callback", "invoke", callback2, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
                callback2.invoke(str2, z2, z3);
            }

            @Override // java.lang.Runnable
            public void run() {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("tma_NativeWebViewChromeClient", "origin:", str, "allow location:", Boolean.valueOf(z));
                }
                m1052x343fe995(callback, str, z, false);
            }
        });
    }

    public static void com_tt_miniapp_component_nativeview_NativeWebViewChromeClientFlavor_com_ss_android_ugc_aweme_net_lancet_WebLancet_onGeolocationPermissionsShowPrompt(NativeWebViewChromeClientFlavor nativeWebViewChromeClientFlavor, String str, GeolocationPermissions.Callback callback) throws JSONException {
        if (!NetWorkMonitorGlobalConfig.isReady()) {
            nativeWebViewChromeClientFlavor.com_tt_miniapp_component_nativeview_NativeWebViewChromeClientFlavor__onGeolocationPermissionsShowPrompt$___twin___(str, callback);
        } else {
            WebLancet.reportMonitor(str);
            nativeWebViewChromeClientFlavor.com_tt_miniapp_component_nativeview_NativeWebViewChromeClientFlavor__onGeolocationPermissionsShowPrompt$___twin___(str, callback);
        }
    }

    private int getCacheResult(String str, boolean z, boolean z2) {
        Boolean bool;
        Boolean[] boolArr = this.mPermissionRequestCache.get(str);
        if (boolArr == null) {
            return -1;
        }
        BdpLogger.i("tma_NativeWebViewChromeClient", "has requested before, res: ", boolArr);
        if (z) {
            if (z2) {
                Boolean bool2 = boolArr[0];
                if (bool2 == null || boolArr[1] == null || !bool2.booleanValue() || !boolArr[1].booleanValue()) {
                    return 0;
                }
                return 1;
            }
            Boolean bool3 = boolArr[0];
            if (bool3 != null) {
                return bool3.booleanValue() ? 1 : 0;
            }
        }
        if (!z2 || (bool = boolArr[1]) == null) {
            return -1;
        }
        return bool.booleanValue() ? 1 : 0;
    }

    public void cacheResult(String str, boolean z, boolean z2, boolean z3) {
        Boolean[] boolArr = this.mPermissionRequestCache.get(str);
        if (boolArr == null) {
            boolArr = new Boolean[2];
        }
        if (z2) {
            if (z3) {
                boolArr[0] = Boolean.valueOf(z);
                boolArr[1] = Boolean.valueOf(z);
            } else {
                boolArr[0] = Boolean.valueOf(z);
            }
        } else {
            boolArr[1] = Boolean.valueOf(z);
        }
        this.mPermissionRequestCache.put(str, boolArr);
    }

    /* JADX WARN: Not initialized variable reg: 10, insn: 0x00af: INVOKE (r10 I:com.tt.miniapp.component.nativeview.NativeWebViewChromeClientFlavor$HostPermissionRequestResult) INTERFACE call: com.tt.miniapp.component.nativeview.NativeWebViewChromeClientFlavor.HostPermissionRequestResult.onDenied():void A[MD:():void (m)] (LINE:84279471), block:B:13:0x0098 */
    private void showPageAuthRequestModel(Activity activity, String str, final boolean z, final boolean z2, final HostPermissionRequestResult hostPermissionRequestResult) {
        HostPermissionRequestResult hostPermissionRequestResultOnDenied;
        try {
            URL url = new URL(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(url.getHost());
            sb.append(url.getPath());
            final String strRelease = StringBuilderCache.release(sb);
            int cacheResult = getCacheResult(strRelease, z, z2);
            BdpLogger.i("tma_NativeWebViewChromeClient", "cacheResult: ", Integer.valueOf(cacheResult));
            if (cacheResult == 1) {
                hostPermissionRequestResult.onGranted();
                return;
            }
            if (cacheResult == 0) {
                hostPermissionRequestResult.onDenied();
                return;
            }
            String str2 = String.format(activity.getString(getPermissionDialogContentResId(z, z2)), url.getHost());
            BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
            builder.setContent(str2);
            builder.setConfirmText(activity.getString(R.string.__res_0x7f115958));
            builder.setConfirmColor("#5C6E95");
            builder.setCancelText(activity.getString(R.string.__res_0x7f11595b));
            builder.showCancel(true);
            ((BasicUiService) this.bdpAppContext.getService(BasicUiService.class)).showModal(builder.build(), new BdpShowModalCallback() { // from class: com.tt.miniapp.component.nativeview.NativeWebViewChromeClientFlavor.4
                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public final /* synthetic */ void onConfirmClickWithContent(String str3) {
                    BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str3);
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public final /* synthetic */ void onShow() {
                    BdpShowModalCallback.CC.$default$onShow(this);
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public void onCancelClick() {
                    BdpLogger.d("tma_NativeWebViewChromeClient", "cancel click");
                    hostPermissionRequestResult.onDenied();
                    NativeWebViewChromeClientFlavor.this.cacheResult(strRelease, false, z, z2);
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public void onConfirmClick() {
                    BdpLogger.d("tma_NativeWebViewChromeClient", "confirm click");
                    hostPermissionRequestResult.onGranted();
                    NativeWebViewChromeClientFlavor.this.cacheResult(strRelease, true, z, z2);
                }
            });
        } catch (MalformedURLException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.NativeWebViewChromeClientFlavor", "showPageAuthRequestModel", "java/net/MalformedURLException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            BdpLogger.e("tma_NativeWebViewChromeClient", "parse url error");
            hostPermissionRequestResultOnDenied.onDenied();
        }
    }
}
