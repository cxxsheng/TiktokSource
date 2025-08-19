package com.tt.miniapp.component.nativeview.webview;

import X.C0J12;
import X.C1781560wLv;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBar;
import com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest;
import com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.util.VideoFullScreenHelper;
import java.util.LinkedHashSet;

/* loaded from: classes4.dex */
public class NativeWebViewChromeClient extends WebChromeClient {
    public BdpAppContext bdpAppContext;
    public NativeWebView nativeWebView;

    @Override // android.webkit.WebChromeClient
    public Bitmap getDefaultVideoPoster() {
        return null;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        return com_tt_miniapp_component_nativeview_webview_NativeWebViewChromeClient_com_ss_android_ugc_aweme_lancet_XBridgeLancet_onShowFileChooser(this, webView, valueCallback, fileChooserParams);
    }

    @Override // android.webkit.WebChromeClient
    public void onHideCustomView() {
        WebViewManager.IRender iRender;
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("tma_NativeWebViewChromeClient", "onHideCustomView ");
        }
        super.onHideCustomView();
        NativeWebView nativeWebView = this.nativeWebView;
        VideoFullScreenHelper videoFullScreenHelper = nativeWebView.mHelper;
        if (videoFullScreenHelper != null && (iRender = nativeWebView.mRender) != null) {
            videoFullScreenHelper.exitFullScreen(iRender.getAppContext().getCurrentActivity());
        }
    }

    private boolean isDefaultUrl(String str) {
        if (str == null) {
            return false;
        }
        if (!str.startsWith(NativeWebView.getUnsafePageUrl()) && !str.startsWith("file:///android_asset/error-page.html")) {
            return false;
        }
        return true;
    }

    public NativeWebViewChromeClient(NativeWebView nativeWebView, BdpAppContext bdpAppContext) {
        this.nativeWebView = nativeWebView;
        this.bdpAppContext = bdpAppContext;
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("tma_NativeWebViewChromeClient", "onProgressChanged ", Integer.valueOf(i));
        }
        if (i >= 99) {
            this.nativeWebView.mProgressBarView.hide();
        } else {
            if (!this.nativeWebView.mProgressBarView.isShown()) {
                this.nativeWebView.mProgressBarView.show();
            }
            this.nativeWebView.mProgressBarView.setProgress(i);
        }
        super.onProgressChanged(webView, i);
    }

    private boolean isUrlTitle(String str, String str2) {
        if (str == null) {
            return false;
        }
        if (str.equals(str2)) {
            return true;
        }
        Uri uri = Uri.parse(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(uri.getScheme());
        sb.append("://");
        sb.append(str2);
        if (!str.equals(StringBuilderCache.release(sb))) {
            return false;
        }
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("title is url:");
            sb2.append(str);
            BdpLogger.d("tma_NativeWebViewChromeClient", StringBuilderCache.release(sb2));
        }
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedTitle(WebView webView, String str) {
        super.onReceivedTitle(webView, str);
        WebViewManager.IRender iRender = this.nativeWebView.mRender;
        if (iRender != null && iRender.getPage() != null) {
            BdpTitleBar titleBar = this.nativeWebView.mRender.getPage().getTitleBar();
            String title = titleBar.getTitle(true);
            if (!isUrlTitle(webView.getUrl(), str) && !isDefaultUrl(webView.getUrl()) && !TextUtils.isEmpty(str)) {
                titleBar.setTitle(str, false);
            } else {
                titleBar.setTitle(title, false);
            }
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("tma_NativeWebViewChromeClient", "onShowCustomView ");
        }
        super.onShowCustomView(view, customViewCallback);
        NativeWebView nativeWebView = this.nativeWebView;
        if (nativeWebView.mHelper == null) {
            nativeWebView.mHelper = new VideoFullScreenHelper(nativeWebView.getMiniAppContext());
        }
        this.nativeWebView.mHelper.setDirection(VideoFullScreenHelper.ScreenDirection.PORTRAIT);
        NativeWebView nativeWebView2 = this.nativeWebView;
        WebViewManager.IRender iRender = nativeWebView2.mRender;
        if (iRender != null) {
            nativeWebView2.mHelper.enterFullScreen(iRender.getAppContext().getCurrentActivity(), view, customViewCallback);
        }
    }

    public boolean com_tt_miniapp_component_nativeview_webview_NativeWebViewChromeClient__onShowFileChooser$___twin___(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        InnerEventHelper.mpInvokeWebViewComponentUnSafeApi(this.nativeWebView.getMiniAppContext(), "onShowFileChooser", "");
        C0J12 fileChooseHandler = this.nativeWebView.getFileChooseHandler();
        if (fileChooseHandler == null) {
            return false;
        }
        BdpAppContext bdpAppContext = this.bdpAppContext;
        final C1781560wLv c1781560wLv = (C1781560wLv) fileChooseHandler;
        String[] acceptTypes = fileChooserParams.getAcceptTypes();
        if (c1781560wLv.LIZ == null) {
            c1781560wLv.LIZ = valueCallback;
            final String str = acceptTypes[0];
            c1781560wLv.LIZIZ = null;
            final Intent intentLIZIZ = c1781560wLv.LIZIZ(c1781560wLv.LIZ(), new Intent("android.media.action.VIDEO_CAPTURE"), new Intent("android.provider.MediaStore.RECORD_SOUND"));
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.addCategory("android.intent.category.OPENABLE");
            intent.setType("*/*");
            intentLIZIZ.putExtra("android.intent.extra.INTENT", intent);
            LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
            if (str.startsWith("image/")) {
                intentLIZIZ = c1781560wLv.LIZIZ(c1781560wLv.LIZ());
                intentLIZIZ.putExtra("android.intent.extra.INTENT", C1781560wLv.LIZJ("image/"));
                linkedHashSet.add("android.permission.CAMERA");
                if (Build.VERSION.SDK_INT >= 33 && bdpAppContext.getApplicationContext().getApplicationInfo().targetSdkVersion >= 33) {
                    linkedHashSet.add("android.permission.READ_MEDIA_IMAGES");
                } else {
                    linkedHashSet.add("android.permission.READ_EXTERNAL_STORAGE");
                }
            } else if (str.startsWith("video/")) {
                intentLIZIZ = c1781560wLv.LIZIZ(new Intent("android.media.action.VIDEO_CAPTURE"));
                intentLIZIZ.putExtra("android.intent.extra.INTENT", C1781560wLv.LIZJ("video/"));
                linkedHashSet.add("android.permission.CAMERA");
                if (Build.VERSION.SDK_INT >= 33 && bdpAppContext.getApplicationContext().getApplicationInfo().targetSdkVersion >= 33) {
                    linkedHashSet.add("android.permission.READ_MEDIA_VIDEO");
                } else {
                    linkedHashSet.add("android.permission.READ_EXTERNAL_STORAGE");
                }
            } else if (str.startsWith("audio/")) {
                intentLIZIZ = c1781560wLv.LIZIZ(new Intent("android.provider.MediaStore.RECORD_SOUND"));
                intentLIZIZ.putExtra("android.intent.extra.INTENT", C1781560wLv.LIZJ("audio/"));
                linkedHashSet.add("android.permission.RECORD_AUDIO");
                if (Build.VERSION.SDK_INT >= 33 && bdpAppContext.getApplicationContext().getApplicationInfo().targetSdkVersion >= 33) {
                    linkedHashSet.add("android.permission.READ_MEDIA_AUDIO");
                } else {
                    linkedHashSet.add("android.permission.READ_EXTERNAL_STORAGE");
                }
            } else {
                linkedHashSet.add("android.permission.CAMERA");
                linkedHashSet.add("android.permission.RECORD_AUDIO");
                if (Build.VERSION.SDK_INT >= 33 && bdpAppContext.getApplicationContext().getApplicationInfo().targetSdkVersion >= 33) {
                    linkedHashSet.add("android.permission.READ_MEDIA_IMAGES");
                    linkedHashSet.add("android.permission.READ_MEDIA_VIDEO");
                    linkedHashSet.add("android.permission.READ_MEDIA_AUDIO");
                } else {
                    linkedHashSet.add("android.permission.READ_EXTERNAL_STORAGE");
                }
            }
            ((AuthorizationService) bdpAppContext.getService(AuthorizationService.class)).getAuthorizeManager().requestSystemPermission(linkedHashSet, new PermissionRequestAction() { // from class: X.0wLw
                @Override // com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction
                public final synchronized boolean shouldInvokeImmediatelyWhenDenied() {
                    return false;
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction
                public final void onGranted() {
                    C1781560wLv c1781560wLv2 = c1781560wLv;
                    Intent intent2 = intentLIZIZ;
                    c1781560wLv2.getClass();
                    new BdpActivityResultRequest(c1781560wLv2.LIZLLL).startForResult(intent2, 11, new C1781580wLx(c1781560wLv2));
                }

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Code restructure failed: missing block: B:57:0x012b, code lost:
                
                    if (r4 != null) goto L58;
                 */
                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                /* JADX WARN: Removed duplicated region for block: B:9:0x0040  */
                @Override // com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onDenied(java.util.List<com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionResult> r11) {
                    /*
                        Method dump skipped, instructions count: 418
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1781570wLw.onDenied(java.util.List):void");
                }
            }, "bpea-miniapp_BdpFileChooseHandlerImpl_permission");
        }
        return true;
    }

    public static boolean com_tt_miniapp_component_nativeview_webview_NativeWebViewChromeClient_com_ss_android_ugc_aweme_lancet_XBridgeLancet_onShowFileChooser(NativeWebViewChromeClient nativeWebViewChromeClient, WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        boolean zCom_tt_miniapp_component_nativeview_webview_NativeWebViewChromeClient__onShowFileChooser$___twin___;
        String url = webView.getUrl();
        String name = nativeWebViewChromeClient.getClass().getName();
        IUITrackerService iUITrackerServiceLIZ = UITrackerServiceImpl.LIZ();
        if (!TextUtils.isEmpty(url)) {
            iUITrackerServiceLIZ.collectJSBInfo(url, "webview", "inputTypeFile", name);
        }
        try {
            try {
                zCom_tt_miniapp_component_nativeview_webview_NativeWebViewChromeClient__onShowFileChooser$___twin___ = nativeWebViewChromeClient.com_tt_miniapp_component_nativeview_webview_NativeWebViewChromeClient__onShowFileChooser$___twin___(webView, valueCallback, fileChooserParams);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.we.NativeWebViewChromeClient", "com_tt_miniapp_component_nativeview_webview_NativeWebViewChromeClient_com_ss_android_ugc_aweme_lancet_XBridgeLancet_onShowFileChooser", "java/lang/Exception", ProfileManager.VERSION);
                if (!TextUtils.isEmpty(url)) {
                    zCom_tt_miniapp_component_nativeview_webview_NativeWebViewChromeClient__onShowFileChooser$___twin___ = false;
                } else {
                    return false;
                }
            }
            if (!TextUtils.isEmpty(url)) {
                iUITrackerServiceLIZ.removeJSBInfo();
            }
            return zCom_tt_miniapp_component_nativeview_webview_NativeWebViewChromeClient__onShowFileChooser$___twin___;
        } catch (Throwable th) {
            if (!TextUtils.isEmpty(url)) {
                iUITrackerServiceLIZ.removeJSBInfo();
            }
            throw th;
        }
    }
}
