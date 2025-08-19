package com.ss.android.ugc.aweme.discover.widget.feelgood;

import X.C0WC4;
import X.C1007930cE8;
import X.C1196540h8L;
import X.C1196760h8h;
import X.C1214390hb8;
import X.C1221400hmR;
import X.C1221590hmk;
import X.C1254790ieI;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C2257508mA;
import X.C823100WAn;
import X.C965280b7L;
import X.C965290b7M;
import X.InterfaceC1214530hbM;
import X.InterfaceC1221530hme;
import X.InterfaceC1221540hmf;
import X.InterfaceC1221550hmg;
import X.InterfaceC1221560hmh;
import X.InterfaceC1221600hml;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.feelgood.wrapper.DialogWrapper;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.views.BulletLoadView;
import com.ss.android.ugc.aweme.discover.widget.feelgood.ECSearchFeelGoodDialog;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.mob.SearchFeedbackErrorMobEvent;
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
public final class ECSearchFeelGoodDialog extends DialogWrapper {
    public static final C1196540h8L Companion = new Object() { // from class: X.0h8L
    };
    public static long clickTime;
    public static boolean isShowing;
    public final String TAG;
    public BulletContainerView bulletContainerView;
    public FrameLayout failView;
    public InterfaceC1214530hbM feelGoodCallBack;
    public final C1214390hb8 feelGoodConfig;
    public boolean isShowFailedView;
    public final ECSearchFeelGoodDialog mContext;
    public final boolean mLoadSuccess;
    public boolean mNeedLoading;
    public InterfaceC1221560hmh mWindowCallback;
    public InterfaceC1221530hme openEventCallBack;
    public final C1196760h8h openModel;
    public ProgressBar progressBar;
    public Date requestTimeoutAt;
    public FrameLayout rootView;
    public InterfaceC1221550hmg statusCallBack;
    public boolean surveyResult;
    public String webUrl;
    public WebView webView;

    public final boolean getSurveyResult() {
        return this.surveyResult;
    }

    public final void release() {
        BulletContainerView bulletContainerView = this.bulletContainerView;
        if (bulletContainerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
            bulletContainerView = null;
        }
        bulletContainerView.release();
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_discover_widget_feelgood_ECSearchFeelGoodDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        InterfaceC1214530hbM interfaceC1214530hbM = this.feelGoodCallBack;
        if (interfaceC1214530hbM != null) {
            Intrinsics.checkNotNull(interfaceC1214530hbM);
            interfaceC1214530hbM.LIZ();
        }
        InterfaceC1221530hme interfaceC1221530hme = this.openEventCallBack;
        if (interfaceC1221530hme != null) {
            Intrinsics.checkNotNull(interfaceC1221530hme);
            interfaceC1221530hme.LIZ();
        }
    }

    public final String getFeelGoodUrl() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("online feelgoodUrlOnline ");
        C965290b7M c965290b7M = C965280b7L.LIZ;
        String strLIZ = c965290b7M.LIZ();
        if (strLIZ == null) {
            strLIZ = "https://survey.feelgood.cn/embed-survey";
        }
        sb.append(strLIZ);
        StringBuilderCache.release(sb);
        String strLIZ2 = c965290b7M.LIZ();
        if (strLIZ2 == null) {
            return "https://survey.feelgood.cn/embed-survey";
        }
        return strLIZ2;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0hma] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0hmS] */
    public final void initWebView() {
        final WebView webView = this.webView;
        if (webView != null) {
            new C823100WAn(getContext()).LIZ(webView);
            final ?? r1 = new InterfaceC1221600hml(webView) { // from class: X.0hmS
                @Override // X.InterfaceC1221600hml
                public final void LIZIZ(String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }

                @Override // X.InterfaceC1221600hml
                public final void LIZ(String callbackID, String msg) {
                    boolean z;
                    Intrinsics.checkNotNullParameter(callbackID, "callbackID");
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    InterfaceC1214530hbM interfaceC1214530hbM = this.LIZ.feelGoodCallBack;
                    if (interfaceC1214530hbM != null) {
                        Intrinsics.checkNotNull(interfaceC1214530hbM);
                        interfaceC1214530hbM.LIZJ();
                    }
                    InterfaceC1221530hme interfaceC1221530hme = this.LIZ.openEventCallBack;
                    if (interfaceC1221530hme != null) {
                        Intrinsics.checkNotNull(interfaceC1221530hme);
                        interfaceC1221530hme.LIZJ();
                        z = true;
                    } else {
                        z = false;
                    }
                    this.LIZ.sendMessageResultToJs(callbackID, z);
                }
            };
            final ?? r0 = new InterfaceC1221540hmf() { // from class: X.0hma
                @Override // X.InterfaceC1221540hmf
                public final void LIZ(C0WC4 c0wc4) {
                    ECSearchFeelGoodDialog eCSearchFeelGoodDialog = this.LIZ;
                    Intrinsics.checkNotNull(c0wc4);
                    eCSearchFeelGoodDialog.sendParamsToJs(c0wc4);
                }
            };
            webView.addJavascriptInterface(new C1221590hmk(this, r1, r0) { // from class: X.0hmj
                public final DialogWrapper LIZLLL;
                public final String LJ;
                public final String LJFF;
                public final String LJI;

                @Override // X.C1221590hmk
                @JavascriptInterface
                public void call(String method, String str) {
                    Intrinsics.checkNotNullParameter(method, "method");
                    if (!TextUtils.isEmpty(method) && str != null) {
                        if (Intrinsics.areEqual(this.LJ, method)) {
                            C0WC4 c0wc4LIZ = C0WC4.LIZ(str);
                            boolean zOptBoolean = false;
                            String str2 = "";
                            if (c0wc4LIZ != null) {
                                try {
                                    zOptBoolean = c0wc4LIZ.LIZIZ.optBoolean("success");
                                    String strOptString = c0wc4LIZ.LIZIZ.optString("message");
                                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                                    str2 = strOptString;
                                } catch (JSONException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.w.fee63.ECSearchFeelgoodJsBridge", "actclocon4", "org/json/JSONException", ProfileManager.VERSION);
                                    e.getMessage();
                                }
                            }
                            if (Intrinsics.areEqual(str2, this.LJI) || Intrinsics.areEqual(str2, this.LJFF)) {
                                DmtToast.makeNeutralToast(this.LIZLLL.getContext(), "网络错误").show();
                            }
                            this.LIZLLL.resetCurrentSurveyResult(zOptBoolean);
                            this.LIZLLL.dismiss();
                            return;
                        }
                        super.call(method, str);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this, r1, r0);
                    Intrinsics.checkNotNullParameter(this, "dialog");
                    Intrinsics.checkNotNullParameter(r1, "obtainMessageListener");
                    Intrinsics.checkNotNullParameter(r0, "obtainParamsListener");
                    this.LIZLLL = this;
                    this.LJ = "closeContainer";
                    this.LJFF = "FeelGood Component Runtime Error";
                    this.LJI = "FeelGood Component Init Error";
                }
            }, "DPBridgeSdk");
        }
    }

    private final boolean isShowDialog() {
        Date time = Calendar.getInstance().getTime();
        Date date = this.requestTimeoutAt;
        if (date != null && time.after(date)) {
            return false;
        }
        InterfaceC1214530hbM interfaceC1214530hbM = this.feelGoodCallBack;
        if (interfaceC1214530hbM != null) {
            Intrinsics.checkNotNull(interfaceC1214530hbM);
            Intrinsics.checkNotNull(this.openModel);
            interfaceC1214530hbM.LIZIZ();
            InterfaceC1221550hmg interfaceC1221550hmg = this.statusCallBack;
            if (interfaceC1221550hmg != null) {
                Intrinsics.checkNotNull(interfaceC1221550hmg);
                interfaceC1221550hmg.LIZ(true);
            }
            return true;
        }
        InterfaceC1221530hme interfaceC1221530hme = this.openEventCallBack;
        if (interfaceC1221530hme != null) {
            Intrinsics.checkNotNull(interfaceC1221530hme);
            Intrinsics.checkNotNull(this.openModel);
            interfaceC1221530hme.LIZIZ();
            InterfaceC1221550hmg interfaceC1221550hmg2 = this.statusCallBack;
            if (interfaceC1221550hmg2 != null) {
                Intrinsics.checkNotNull(interfaceC1221550hmg2);
                interfaceC1221550hmg2.LIZ(true);
            }
        }
        return true;
    }

    @Override // com.bytedance.feelgood.wrapper.DialogWrapper
    public void resetCurrentSurveyResult(boolean z) {
        this.surveyResult = z;
    }

    public final void setFeelGoodCallBack(InterfaceC1214530hbM interfaceC1214530hbM) {
        this.feelGoodCallBack = interfaceC1214530hbM;
    }

    public final void setNeedLoading(boolean z) {
        this.mNeedLoading = z;
    }

    public final void setOpenEventCallBack(InterfaceC1221530hme interfaceC1221530hme) {
        this.openEventCallBack = interfaceC1221530hme;
    }

    public final void setRequestTimeoutAt(Date date) {
        this.requestTimeoutAt = date;
    }

    public final void setStatusCallBack(InterfaceC1221550hmg interfaceC1221550hmg) {
        this.statusCallBack = interfaceC1221550hmg;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_discover_widget_feelgood_ECSearchFeelGoodDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(DialogWrapper dialogWrapper) {
        super.show();
        DialogLancet.injectIfEnable(dialogWrapper);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_discover_widget_feelgood_ECSearchFeelGoodDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(DialogWrapper dialogWrapper) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_discover_widget_feelgood_ECSearchFeelGoodDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dialogWrapper);
        C1254790ieI.LIZ(dialogWrapper);
    }

    public final void sendParamsToJs(final C0WC4 c0wc4) {
        FrameLayout frameLayout = this.rootView;
        if (frameLayout != null) {
            TimonTransmit.android_view_View_post(frameLayout, new Runnable() { // from class: X.0hmZ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    this.a.sendMessageToJs(c0wc4);
                }
            });
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_discover_widget_feelgood_ECSearchFeelGoodDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(DialogWrapper dialogWrapper) {
        Intrinsics.checkNotNull(dialogWrapper, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialogWrapper);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialogWrapper);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_discover_widget_feelgood_ECSearchFeelGoodDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialogWrapper);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_discover_widget_feelgood_ECSearchFeelGoodDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(DialogWrapper dialogWrapper) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_discover_widget_feelgood_ECSearchFeelGoodDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialogWrapper);
        } else {
            ModalEventMonitor.record(3, dialogWrapper.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_discover_widget_feelgood_ECSearchFeelGoodDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialogWrapper);
        }
    }

    public final void addLoadingView(boolean z) {
        int i = 8;
        if (!this.mNeedLoading) {
            ProgressBar progressBar = this.progressBar;
            if (progressBar != null) {
                progressBar.setVisibility(8);
                return;
            }
            return;
        }
        ProgressBar progressBar2 = this.progressBar;
        if (progressBar2 == null) {
            return;
        }
        if (z) {
            i = 0;
        }
        progressBar2.setVisibility(i);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_discover_widget_feelgood_ECSearchFeelGoodDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(DialogWrapper dialogWrapper) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_discover_widget_feelgood_ECSearchFeelGoodDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialogWrapper);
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

    public final void changeFailViewVisible(boolean z) {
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
                String str = this.webUrl;
                if (str != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str);
                }
            }
        }
        FrameLayout frameLayout = this.failView;
        if (frameLayout != null) {
            if (z) {
                i = 0;
            }
            frameLayout.setVisibility(i);
        }
    }

    public final void loadWebUrl(String webUrl) {
        Intrinsics.checkNotNullParameter(webUrl, "webUrl");
        if (!TextUtils.isEmpty(webUrl)) {
            this.webUrl = webUrl;
            BulletContainerView bulletContainerView = this.bulletContainerView;
            if (bulletContainerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
                bulletContainerView = null;
            }
            Uri uri = Uri.parse(webUrl);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            IBulletContainer.DefaultImpls.loadUri$default(bulletContainerView, uri, null, new C1007930cE8() { // from class: X.0hWW
                @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onKitViewCreate(Uri uri2, IKitViewService iKitViewService) {
                    View viewRealView;
                    Intrinsics.checkNotNullParameter(uri2, "uri");
                    BulletContainerView bulletContainerView2 = this.b.bulletContainerView;
                    if (bulletContainerView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
                        bulletContainerView2 = null;
                    }
                    bulletContainerView2.dispatchShowLoading();
                    if (iKitViewService != null && (viewRealView = iKitViewService.realView()) != null && (viewRealView instanceof WebView)) {
                        this.b.webView = (WebView) viewRealView;
                    } else {
                        this.b.webView = new WebView(this.b.getContext());
                    }
                    this.b.initWebView();
                }

                @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onLoadFail(Uri uri2, Throwable e) {
                    Intrinsics.checkNotNullParameter(uri2, "uri");
                    Intrinsics.checkNotNullParameter(e, "e");
                    this.b.surveyResult = false;
                    SearchFeedbackErrorMobEvent searchFeedbackErrorMobEvent = new SearchFeedbackErrorMobEvent();
                    Map<String, String> map = this.b.openModel.LJ;
                    Intrinsics.checkNotNullExpressionValue(map, "getExtraParams(...)");
                    searchFeedbackErrorMobEvent.LJLJL(map);
                    searchFeedbackErrorMobEvent.LJJI("task_id", this.b.openModel.LJFF);
                    searchFeedbackErrorMobEvent.LJJI("error_msg", e.getMessage());
                    searchFeedbackErrorMobEvent.post();
                    DmtToast.makeNeutralToast(this.b.getContext(), "请求超时，请稍后再试").show();
                    C0WDF.LIZ(this.b);
                }
            }, 2, null);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_discover_widget_feelgood_ECSearchFeelGoodDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(DialogWrapper dialogWrapper) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_discover_widget_feelgood_ECSearchFeelGoodDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialogWrapper);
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

    private final void initBulletContainerView(Context context) {
        Integer numValueOf;
        BulletContainerView bulletContainerView = new BulletContainerView(context, null, 0);
        this.bulletContainerView = bulletContainerView;
        BulletContainerView bulletContainerView2 = null;
        int iIntValue = 0;
        IBulletContainer.DefaultImpls.setLoadingView$default(bulletContainerView, new BulletLoadView(context, null, 6, 0), 0, 0, 0, 0, 0, 62, null);
        BulletContainerView bulletContainerView3 = this.bulletContainerView;
        if (bulletContainerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
            bulletContainerView3 = null;
        }
        BulletContainerView.setErrorView$default(bulletContainerView3, new C2257508mA(context), null, 2, null);
        Resources resources = context.getResources();
        if (resources != null) {
            numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f060bfd));
        } else {
            numValueOf = null;
        }
        BulletContainerView bulletContainerView4 = this.bulletContainerView;
        if (bulletContainerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
            bulletContainerView4 = null;
        }
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        }
        bulletContainerView4.setBackgroundColor(iIntValue);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        BulletContainerView bulletContainerView5 = this.bulletContainerView;
        if (bulletContainerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
            bulletContainerView5 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bulletContainerView5, layoutParams);
        FrameLayout frameLayout = this.rootView;
        if (frameLayout != null) {
            BulletContainerView bulletContainerView6 = this.bulletContainerView;
            if (bulletContainerView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
            } else {
                bulletContainerView2 = bulletContainerView6;
            }
            frameLayout.addView(bulletContainerView2);
        }
    }

    private final void initView(Context context) {
        FrameLayout frameLayout;
        ProgressBar progressBar = null;
        FrameLayout frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1172, null, false);
        this.rootView = frameLayout2;
        Intrinsics.checkNotNull(frameLayout2);
        TimonTransmit.android_view_View_post(frameLayout2, new Runnable() { // from class: X.0hmW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ECSearchFeelGoodDialog eCSearchFeelGoodDialog = this.a;
                new C1221610hmm(eCSearchFeelGoodDialog.getWindow(), eCSearchFeelGoodDialog.rootView);
            }
        });
        FrameLayout frameLayout3 = this.rootView;
        if (frameLayout3 != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout3, R.id.ph6);
        } else {
            frameLayout = null;
        }
        this.failView = frameLayout;
        FrameLayout frameLayout4 = this.rootView;
        if (frameLayout4 != null) {
            progressBar = (ProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout4, R.id.progress);
        }
        this.progressBar = progressBar;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        FrameLayout frameLayout5 = this.failView;
        if (frameLayout5 != null) {
            frameLayout5.setVisibility(8);
        }
        FrameLayout frameLayout6 = this.rootView;
        Intrinsics.checkNotNull(frameLayout6);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout6, R.id.x6o), new ACListenerS40S0100000_2(this, 1892));
        initBulletContainerView(context);
        FrameLayout frameLayout7 = this.rootView;
        Intrinsics.checkNotNull(frameLayout7);
        setContentView(frameLayout7);
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(R.style.__res_0x7f1207a7);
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

    public final void sendMessageToJs(C0WC4 c0wc4) throws JSONException {
        C1221400hmR c1221400hmR = new C1221400hmR();
        c1221400hmR.LIZ = c0wc4.LIZ;
        c1221400hmR.LIZ(this.feelGoodConfig.LIZIZ, "channel");
        c1221400hmR.LIZ(this.feelGoodConfig.LIZJ, "language");
        c1221400hmR.LIZ(this.openModel.LJFF, "taskID");
        c1221400hmR.LIZ(this.openModel.LJI, "taskSetting");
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
            String str = this.feelGoodConfig.LJII;
            if (str != null) {
                jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, str);
            }
            C1214390hb8 c1214390hb8 = this.feelGoodConfig;
            Intrinsics.checkNotNull(c1214390hb8);
            c1214390hb8.getClass();
            Map<String, String> map = this.openModel.LJ;
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    Intrinsics.checkNotNull(entry, "null cannot be cast to non-null type kotlin.collections.Map.Entry<*, *>");
                    Map.Entry<String, String> entry2 = entry;
                    jSONObject.put(String.valueOf(entry2.getKey()), String.valueOf(entry2.getValue()));
                }
            }
            c1221400hmR.LIZ(jSONObject, "user");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.w.fee63.ECSearchFeelGoodDialog", "senmetjs", "org/json/JSONException", ProfileManager.VERSION);
            e.getMessage();
        }
        if (this.webView == null) {
            return;
        }
        String str2 = "javascript:DpSdk2JSBridge._handleMessageFromApp(" + c1221400hmR.LIZIZ() + ')';
        WebView webView = this.webView;
        Intrinsics.checkNotNull(webView);
        webView.evaluateJavascript(str2, null);
    }

    public final void sendMessageResultToJs(final String str, final boolean z) {
        FrameLayout frameLayout = this.rootView;
        if (frameLayout != null) {
            Intrinsics.checkNotNull(frameLayout);
            TimonTransmit.android_view_View_post(frameLayout, new Runnable() { // from class: X.0hmO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1221400hmR c1221400hmR = new C1221400hmR();
                    c1221400hmR.LIZ = str;
                    c1221400hmR.LIZ(Boolean.valueOf(z), "result");
                    if (this.webView == null) {
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("javascript:DpSdk2JSBridge._handleMessageFromApp(");
                    sb.append(c1221400hmR.LIZIZ());
                    sb.append(')');
                    String strRelease = StringBuilderCache.release(sb);
                    WebView webView = this.webView;
                    if (webView != null) {
                        webView.evaluateJavascript(strRelease, null);
                    }
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECSearchFeelGoodDialog(Context context, C1196760h8h openModel, C1214390hb8 feelGoodConfig) {
        super(context, R.style.__res_0x7f1207a6);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(openModel, "openModel");
        Intrinsics.checkNotNullParameter(feelGoodConfig, "feelGoodConfig");
        this.openModel = openModel;
        this.feelGoodConfig = feelGoodConfig;
        this.mNeedLoading = true;
        this.TAG = "ECSearchFeelGoodDialog";
        this.mContext = this;
        this.mLoadSuccess = true;
        openModel.getClass();
        initView(context);
    }
}
