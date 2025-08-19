package com.bytedance.feelgood;

import O.O;
import X.C0WC4;
import X.C1196760h8h;
import X.C1214390hb8;
import X.C1221400hmR;
import X.C1221590hmk;
import X.C1254790ieI;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C823100WAn;
import X.InterfaceC1214530hbM;
import X.InterfaceC1221530hme;
import X.InterfaceC1221540hmf;
import X.InterfaceC1221550hmg;
import X.InterfaceC1221560hmh;
import X.InterfaceC1221600hml;
import Y.ACListenerS40S0100000_2;
import android.R;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.feelgood.ADFeelgoodDialog;
import com.bytedance.feelgood.wrapper.DialogWrapper;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.processor.IWebApiProcessorV2;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.example.webviewclient_hook_library.WebViewClientUtils;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public class ADFeelgoodDialog extends DialogWrapper {
    public final String TAG;
    public FrameLayout failView;
    public InterfaceC1214530hbM feelGoodCallBack;
    public C1214390hb8 feelGoodConfig;
    public boolean isShowFailedView;
    public ADFeelgoodDialog mContext;
    public boolean mLoadSuccess;
    public boolean mNeedLoading;
    public InterfaceC1221560hmh mWindowCallback;
    public InterfaceC1221530hme openEventCallBack;
    public C1196760h8h openMondel;
    public ProgressBar progressBar;
    public Date requestTimeoutAt;
    public FrameLayout rootView;
    public InterfaceC1221550hmg statusCallBack;
    public boolean surveyResult;
    public String webUrl;
    public WebView webView;

    public boolean getSurveyResult() {
        return this.surveyResult;
    }

    public void emptyWebView() {
        WebView webView = this.webView;
        if (webView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(webView);
            this.webView.destroy();
            this.webView = null;
        }
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_feelgood_ADFeelgoodDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        InterfaceC1214530hbM interfaceC1214530hbM = this.feelGoodCallBack;
        if (interfaceC1214530hbM != null) {
            interfaceC1214530hbM.LIZ();
        }
        InterfaceC1221530hme interfaceC1221530hme = this.openEventCallBack;
        if (interfaceC1221530hme != null) {
            interfaceC1221530hme.LIZ();
        }
    }

    public boolean isShowDialog() {
        Date time = Calendar.getInstance().getTime();
        Date date = this.requestTimeoutAt;
        if (date != null && time.after(date)) {
            return false;
        }
        InterfaceC1214530hbM interfaceC1214530hbM = this.feelGoodCallBack;
        if (interfaceC1214530hbM != null) {
            interfaceC1214530hbM.LIZIZ();
            InterfaceC1221550hmg interfaceC1221550hmg = this.statusCallBack;
            if (interfaceC1221550hmg != null) {
                interfaceC1221550hmg.LIZ(true);
            }
            return true;
        }
        InterfaceC1221530hme interfaceC1221530hme = this.openEventCallBack;
        if (interfaceC1221530hme != null) {
            interfaceC1221530hme.LIZIZ();
            InterfaceC1221550hmg interfaceC1221550hmg2 = this.statusCallBack;
            if (interfaceC1221550hmg2 != null) {
                interfaceC1221550hmg2.LIZ(true);
            }
        }
        return true;
    }

    @Override // com.bytedance.feelgood.wrapper.DialogWrapper
    public void resetCurrentSurveyResult(boolean z) {
        this.surveyResult = z;
    }

    public void setFeelGoodCallBack(InterfaceC1214530hbM interfaceC1214530hbM) {
        this.feelGoodCallBack = interfaceC1214530hbM;
    }

    public void setNeedLoading(boolean z) {
        this.mNeedLoading = z;
    }

    public void setOpenEventCallBack(InterfaceC1221530hme interfaceC1221530hme) {
        this.openEventCallBack = interfaceC1221530hme;
    }

    public void setRequestTimeoutAt(Date date) {
        this.requestTimeoutAt = date;
    }

    public void setStatusCallBack(InterfaceC1221550hmg interfaceC1221550hmg) {
        this.statusCallBack = interfaceC1221550hmg;
    }

    public static void INVOKESPECIAL_com_bytedance_feelgood_ADFeelgoodDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(DialogWrapper dialogWrapper) {
        super.show();
        DialogLancet.injectIfEnable(dialogWrapper);
    }

    public static void INVOKESPECIAL_com_bytedance_feelgood_ADFeelgoodDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(DialogWrapper dialogWrapper) {
        INVOKESPECIAL_com_bytedance_feelgood_ADFeelgoodDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dialogWrapper);
        C1254790ieI.LIZ(dialogWrapper);
    }

    public void sendParamsToJs(final C0WC4 c0wc4) {
        TimonTransmit.android_view_View_post(this.rootView, new Runnable() { // from class: X.0hmY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.b.sendMessageToJs(c0wc4);
            }
        });
    }

    public static void INVOKESPECIAL_com_bytedance_feelgood_ADFeelgoodDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(DialogWrapper dialogWrapper) {
        Intrinsics.checkNotNull(dialogWrapper, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialogWrapper);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialogWrapper);
        }
        INVOKESPECIAL_com_bytedance_feelgood_ADFeelgoodDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialogWrapper);
    }

    public static void INVOKESPECIAL_com_bytedance_feelgood_ADFeelgoodDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(DialogWrapper dialogWrapper) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_feelgood_ADFeelgoodDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialogWrapper);
        } else {
            ModalEventMonitor.record(3, dialogWrapper.getClass().getName());
            INVOKESPECIAL_com_bytedance_feelgood_ADFeelgoodDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialogWrapper);
        }
    }

    public void addLoadingView(boolean z) {
        int i = 8;
        if (!this.mNeedLoading) {
            this.progressBar.setVisibility(8);
            return;
        }
        ProgressBar progressBar = this.progressBar;
        if (z) {
            i = 0;
        }
        progressBar.setVisibility(i);
    }

    public void loadWebUrl(String str) {
        if (this.webView != null && !TextUtils.isEmpty(str)) {
            this.webUrl = str;
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(this.webView, str);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_feelgood_ADFeelgoodDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(DialogWrapper dialogWrapper) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_feelgood_ADFeelgoodDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialogWrapper);
        if (dialogWrapper instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((dialogWrapper instanceof BottomSheetDialog) || (dialogWrapper instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (dialogWrapper.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(dialogWrapper, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(dialogWrapper);
    }

    private WebView initWebView(Context context) throws JSONException {
        final WebView webView = new WebView(context);
        webView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.transparent));
        new C823100WAn(context).LIZ(webView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(webView, new WebViewClient() { // from class: X.0WBW
            @Override // android.webkit.WebViewClient
            public final boolean onRenderProcessGone(WebView webView2, RenderProcessGoneDetail renderProcessGoneDetail) {
                return WebViewClientUtils.insertActionInMethod(webView2, renderProcessGoneDetail);
            }

            @Override // android.webkit.WebViewClient
            public final void onPageFinished(WebView webView2, String str) {
                String str2;
                super.onPageFinished(webView2, str);
                this.LIZ.addLoadingView(false);
                ADFeelgoodDialog aDFeelgoodDialog = this.LIZ;
                if (aDFeelgoodDialog.mLoadSuccess && !aDFeelgoodDialog.mNeedLoading && (str2 = aDFeelgoodDialog.webUrl) != null && str2.equals(str) && !this.LIZ.mContext.isShowing() && this.LIZ.isShowDialog()) {
                    C0WDF.LIZIZ(this.LIZ.mContext);
                }
                ADFeelgoodDialog aDFeelgoodDialog2 = this.LIZ;
                if (aDFeelgoodDialog2.mLoadSuccess) {
                    aDFeelgoodDialog2.mContext.webView.setVisibility(0);
                }
                this.LIZ.mLoadSuccess = true;
            }

            @Override // android.webkit.WebViewClient
            public final boolean shouldOverrideUrlLoading(WebView webView2, WebResourceRequest webResourceRequest) {
                String string;
                if (C0WN4.LIZIZ(webView2, HostLancetType.MultiPlatformLancet)) {
                    return super.shouldOverrideUrlLoading(webView2, webResourceRequest);
                }
                IWebApiProcessorV2 iWebApiProcessorV2BusinessMutiPlatformSafeCall = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall();
                Uri url = webResourceRequest.getUrl();
                if (url != null) {
                    string = url.toString();
                } else {
                    string = null;
                }
                boolean zShouldOverrideUrlLoading = iWebApiProcessorV2BusinessMutiPlatformSafeCall.shouldOverrideUrlLoading(webView2, string);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C0WBW.class.getCanonicalName());
                sb.append("@");
                sb.append(hashCode());
                StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("MultiPlatformSecurityLancet.shouldOverrideUrlLoading: permit=");
                sb2.append(!zShouldOverrideUrlLoading);
                sb2.append(" originUrl: ");
                sb2.append(url);
                StringBuilderCache.release(sb2);
                if (!zShouldOverrideUrlLoading) {
                    if (url != null && TeenInnerServiceProxy.INSTANCE.shouldOverrideUrlLoading(webView2, url.toString())) {
                        return true;
                    }
                    return super.shouldOverrideUrlLoading(webView2, webResourceRequest);
                }
                return true;
            }

            @Override // android.webkit.WebViewClient
            public final void onPageStarted(WebView webView2, String str, Bitmap bitmap) {
                super.onPageStarted(webView2, str, bitmap);
                this.LIZ.addLoadingView(true);
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedSslError(WebView webView2, SslErrorHandler sslErrorHandler, SslError sslError) {
                super.onReceivedSslError(webView2, sslErrorHandler, sslError);
                InterfaceC1214530hbM interfaceC1214530hbM = this.LIZ.feelGoodCallBack;
                if (interfaceC1214530hbM != null) {
                    interfaceC1214530hbM.LJ(sslError.getPrimaryError(), sslError.getCertificate().toString());
                }
                InterfaceC1221530hme interfaceC1221530hme = this.LIZ.openEventCallBack;
                if (interfaceC1221530hme != null) {
                    sslError.getPrimaryError();
                    sslError.getCertificate().toString();
                    interfaceC1221530hme.LJ();
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView webView2, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                super.onReceivedError(webView2, webResourceRequest, webResourceError);
                this.LIZ.mLoadSuccess = false;
                Uri url = webResourceRequest.getUrl();
                String str = this.LIZ.webUrl;
                if (str != null && str.equals(url.toString())) {
                    ADFeelgoodDialog aDFeelgoodDialog = this.LIZ;
                    if (aDFeelgoodDialog.mNeedLoading) {
                        aDFeelgoodDialog.changeFailViewVisible(true);
                    }
                }
                InterfaceC1214530hbM interfaceC1214530hbM = this.LIZ.feelGoodCallBack;
                if (interfaceC1214530hbM != null) {
                    interfaceC1214530hbM.LJ(webResourceError.getErrorCode(), webResourceError.getDescription().toString());
                }
                InterfaceC1221530hme interfaceC1221530hme = this.LIZ.openEventCallBack;
                if (interfaceC1221530hme != null) {
                    webResourceError.getErrorCode();
                    webResourceError.getDescription().toString();
                    interfaceC1221530hme.LJ();
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedHttpError(WebView webView2, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                super.onReceivedHttpError(webView2, webResourceRequest, webResourceResponse);
                this.LIZ.mLoadSuccess = false;
                Uri url = webResourceRequest.getUrl();
                String str = this.LIZ.webUrl;
                if (str != null && str.equals(url.toString())) {
                    ADFeelgoodDialog aDFeelgoodDialog = this.LIZ;
                    if (aDFeelgoodDialog.mNeedLoading) {
                        aDFeelgoodDialog.changeFailViewVisible(true);
                    }
                }
                InterfaceC1214530hbM interfaceC1214530hbM = this.LIZ.feelGoodCallBack;
                if (interfaceC1214530hbM != null) {
                    interfaceC1214530hbM.LJ(webResourceResponse.getStatusCode(), webResourceResponse.getReasonPhrase());
                }
                InterfaceC1221530hme interfaceC1221530hme = this.LIZ.openEventCallBack;
                if (interfaceC1221530hme != null) {
                    webResourceResponse.getStatusCode();
                    webResourceResponse.getReasonPhrase();
                    interfaceC1221530hme.LJ();
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView webView2, int i, String str, String str2) {
                super.onReceivedError(webView2, i, str, str2);
            }
        });
        webView.addJavascriptInterface(new C1221590hmk(this, new InterfaceC1221600hml(webView) { // from class: X.0hmU
            @Override // X.InterfaceC1221600hml
            public final void LIZIZ(String str) {
            }

            @Override // X.InterfaceC1221600hml
            public final void LIZ(String str, String str2) {
                boolean z;
                InterfaceC1214530hbM interfaceC1214530hbM = this.LIZ.feelGoodCallBack;
                if (interfaceC1214530hbM != null) {
                    interfaceC1214530hbM.LIZJ();
                }
                InterfaceC1221530hme interfaceC1221530hme = this.LIZ.openEventCallBack;
                if (interfaceC1221530hme != null) {
                    interfaceC1221530hme.LIZJ();
                    z = true;
                } else {
                    z = false;
                }
                this.LIZ.sendMessageResultToJs(str, z);
            }
        }, new InterfaceC1221540hmf() { // from class: X.0hmd
            @Override // X.InterfaceC1221540hmf
            public final void LIZ(C0WC4 c0wc4) {
                this.LIZ.sendParamsToJs(c0wc4);
            }
        }), "DPBridgeSdk");
        return webView;
    }

    public void changeFailViewVisible(boolean z) {
        if (this.isShowFailedView == z) {
            return;
        }
        this.isShowFailedView = z;
        WebView webView = this.webView;
        int i = 8;
        if (webView != null) {
            if (z) {
                webView.setVisibility(8);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(this.webView, this.webUrl);
            }
        }
        FrameLayout frameLayout = this.failView;
        if (z) {
            i = 0;
        }
        frameLayout.setVisibility(i);
    }

    public static void INVOKESPECIAL_com_bytedance_feelgood_ADFeelgoodDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(DialogWrapper dialogWrapper) {
        INVOKESPECIAL_com_bytedance_feelgood_ADFeelgoodDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialogWrapper);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((dialogWrapper instanceof Dialog) && dialogWrapper != null) {
                C2252541CzJ.LIZIZ.LIZJ(dialogWrapper);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (dialogWrapper instanceof Dialog) && dialogWrapper != null) {
                c2252541CzJ.LJIIIIZZ(dialogWrapper);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (dialogWrapper instanceof Dialog) && dialogWrapper != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(dialogWrapper);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (dialogWrapper instanceof Dialog) && dialogWrapper != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(dialogWrapper));
        }
    }

    private void initView(Context context) {
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), com.ss.android.ugc.aweme.R.layout.__res_0x7f0d1172, null, false);
        this.rootView = frameLayout;
        TimonTransmit.android_view_View_post(frameLayout, new Runnable() { // from class: X.0hmV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ADFeelgoodDialog aDFeelgoodDialog = this.a;
                new C1221610hmm(aDFeelgoodDialog.getWindow(), aDFeelgoodDialog.rootView);
            }
        });
        this.webView = initWebView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.webView, new FrameLayout.LayoutParams(-1, -1));
        this.rootView.addView(this.webView);
        this.failView = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, com.ss.android.ugc.aweme.R.id.ph6);
        ProgressBar progressBar = (ProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, com.ss.android.ugc.aweme.R.id.progress);
        this.progressBar = progressBar;
        progressBar.setVisibility(8);
        this.failView.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.failView, new ACListenerS40S0100000_2(this, 1057));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, com.ss.android.ugc.aweme.R.id.x6o), new ACListenerS40S0100000_2(this, 1058));
        setContentView(this.rootView);
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(com.ss.android.ugc.aweme.R.style.__res_0x7f1207a7);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            attributes.alpha = 1.0f;
            attributes.dimAmount = 0.5f;
            window.setAttributes(attributes);
        }
        setCancelable(true);
    }

    public void sendMessageToJs(C0WC4 c0wc4) throws JSONException {
        String str;
        C1221400hmR c1221400hmR = new C1221400hmR();
        c1221400hmR.LIZ = c0wc4.LIZ;
        c1221400hmR.LIZ(this.feelGoodConfig.LIZIZ, "channel");
        c1221400hmR.LIZ(this.feelGoodConfig.LIZJ, "language");
        c1221400hmR.LIZ(this.openMondel.LJFF, "taskID");
        c1221400hmR.LIZ(this.openMondel.LJI, "taskSetting");
        c1221400hmR.LIZ("android", "nativePlatform");
        c1221400hmR.LIZ(this.feelGoodConfig.LIZ, "appKey");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("user_id", this.feelGoodConfig.LJFF);
            jSONObject.put("user_name", this.feelGoodConfig.LJI);
            jSONObject.put("web_id", this.feelGoodConfig.LJ);
            jSONObject.put("os_name", "android");
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("device_name", Build.MODEL);
            C1214390hb8 c1214390hb8 = this.feelGoodConfig;
            if (c1214390hb8 != null && (str = c1214390hb8.LJII) != null) {
                jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, str);
            }
            Map<String, String> map = this.openMondel.LJ;
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey().toString(), entry.getValue().toString());
                }
            }
            c1221400hmR.LIZ(jSONObject, "user");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.fee63.ADFeelgoodDialog", "senmetjs", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (this.webView == null) {
            return;
        }
        this.webView.evaluateJavascript(O.C("javascript:DpSdk2JSBridge._handleMessageFromApp(", c1221400hmR.LIZIZ(), ")"), null);
    }

    public ADFeelgoodDialog(Context context, InterfaceC1221560hmh interfaceC1221560hmh) {
        this(context, 0, interfaceC1221560hmh);
    }

    public void sendMessageResultToJs(final String str, final boolean z) {
        FrameLayout frameLayout = this.rootView;
        if (frameLayout != null) {
            TimonTransmit.android_view_View_post(frameLayout, new Runnable() { // from class: X.0hmQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1221400hmR c1221400hmR = new C1221400hmR();
                    c1221400hmR.LIZ = str;
                    c1221400hmR.LIZ(Boolean.valueOf(z), "result");
                    if (this.c.webView == null) {
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("javascript:DpSdk2JSBridge._handleMessageFromApp(");
                    sb.append(c1221400hmR.LIZIZ());
                    sb.append(")");
                    this.c.webView.evaluateJavascript(StringBuilderCache.release(sb), null);
                }
            });
        }
    }

    public ADFeelgoodDialog(Context context, int i, InterfaceC1221560hmh interfaceC1221560hmh) {
        super(context, com.ss.android.ugc.aweme.R.style.__res_0x7f1207a6);
        this.surveyResult = true;
        this.mNeedLoading = true;
        this.TAG = "ADFeelgoodDialog";
        this.mContext = this;
        this.mLoadSuccess = true;
        initView(context);
    }

    public ADFeelgoodDialog(Context context, C1214390hb8 c1214390hb8, C1196760h8h c1196760h8h) {
        super(context, com.ss.android.ugc.aweme.R.style.__res_0x7f1207a6);
        this.surveyResult = true;
        this.mNeedLoading = true;
        this.TAG = "ADFeelgoodDialog";
        this.mContext = this;
        this.mLoadSuccess = true;
        this.feelGoodConfig = c1214390hb8;
        this.openMondel = c1196760h8h;
        c1196760h8h.getClass();
        initView(context);
    }
}
