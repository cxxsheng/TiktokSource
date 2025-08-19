package com.ss.android.ugc.aweme.live.hostbusiness;

import O.O;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1541590q6s;
import X.C1551870qNS;
import X.C1865307Ce;
import X.C1898650zOm;
import X.C19862012gh;
import X.C19862112gi;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C296420Bcr;
import X.C818860VxZ;
import X.InterfaceC1898660zOn;
import X.InterfaceC20308814Rv;
import X.InterfaceC20720915vw;
import Y.ACListenerS79S0100000_42;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.TranslateAnimation;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.newmedia.ui.webview.BulletWebView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.landpage.IAdLandPageService;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.live.LiveAdSupportService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.hostbusiness.LiveDouPlusDialog;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public class LiveDouPlusDialog extends Dialog implements WeakHandler.IHandler {
    public static String maxLoadingDurationKey = "dp_max_loading_interval";
    public int dialogHashCode;
    public InterfaceC20720915vw dialogMonitor;
    public boolean isContentShow;
    public FragmentActivity mActivity;
    public BulletWebView mBulletWebView;
    public boolean mFixWebView;
    public WeakHandler mHandler;
    public boolean mIsOriginDialog;
    public boolean mIsOverlap;
    public WeakReference<LiveDouPlusDialog> mOverlappedDialogRef;
    public InterfaceC20308814Rv mPageStateCallback;
    public View mRootView;
    public View mTransparentMaskView;
    public String mUrl;
    public long maxLoadingDuration;
    public InterfaceC1898660zOn sensorView;

    public void com_ss_android_ugc_aweme_live_hostbusiness_LiveDouPlusDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_live_hostbusiness_LiveDouPlusDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_live_hostbusiness_LiveDouPlusDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    public boolean interceptMaskTouch() {
        return false;
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_live_hostbusiness_LiveDouPlusDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_live_hostbusiness_LiveDouPlusDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public void com_ss_android_ugc_aweme_live_hostbusiness_LiveDouPlusDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_live_hostbusiness_LiveDouPlusDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        this.isContentShow = true;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        BulletWebView bulletWebView = this.mBulletWebView;
        if (bulletWebView != null) {
            SSWebView webView = bulletWebView.getWebView();
            if (webView != null && GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_canGoBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_canGoBack(webView)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_goBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_goBack(webView);
                return;
            } else {
                super.onBackPressed();
                return;
            }
        }
        super.onBackPressed();
    }

    public void onLiveEndToast() {
        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f1125ad).show();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        BulletWebView bulletWebView = this.mBulletWebView;
        if (bulletWebView != null) {
            bulletWebView.release();
            View view = this.mRootView;
            if (view instanceof ViewGroup) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) view, this.mBulletWebView);
            }
        }
        super.dismiss();
        this.mIsOverlap = false;
        WeakReference<LiveDouPlusDialog> weakReference = this.mOverlappedDialogRef;
        if (weakReference != null) {
            LiveDouPlusDialog liveDouPlusDialog = weakReference.get();
            if (liveDouPlusDialog != null) {
                liveDouPlusDialog.setIsOverlap(false);
            }
            this.mOverlappedDialogRef.clear();
        }
        this.mBulletWebView = null;
        QmiHandler.removeMessages2(this.mHandler, this.dialogHashCode);
        EventBusWrapper.unregister(this);
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_live_hostbusiness_LiveDouPlusDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        if (this.mBulletWebView != null) {
            BulletWebView bulletWebView = this.mBulletWebView;
            String str = this.mUrl;
            bulletWebView.getClass();
            if (str != null) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("crossplatform_disable_loading_bgcolor", true);
                Uri uri = Uri.parse(str);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                bulletWebView.loadUri(uri, bundle, null, bulletWebView.a, null);
            }
        }
        QmiHandler.removeMessages2(this.mHandler, this.dialogHashCode);
        this.mHandler.sendEmptyMessageDelayed(this.dialogHashCode, this.maxLoadingDuration);
        EventBusWrapper.register(this);
    }

    public void initDialogMonitor() throws JSONException {
        String str;
        Uri uri = Uri.parse(this.mUrl);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("entrance_type", uri.getQueryParameter("entrance_type"));
            String queryParameter = uri.getQueryParameter("room_id");
            if (!TextUtils.isEmpty(queryParameter)) {
                if (queryParameter != null) {
                    str = queryParameter;
                } else {
                    str = "0L";
                }
                if (Long.parseLong(str) > 0) {
                    jSONObject.put("room_id", queryParameter);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.hos2.liv81", "indimo", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.dialogMonitor = LiveOuterService.LLLLLLIL().LJJIIZ(this.mUrl, jSONObject);
    }

    public void updateDialogSize() {
        if (!IPadCommonServiceDelegate.INSTANCE.isPad()) {
            IFoldCommonServiceDelegate iFoldCommonServiceDelegate = IFoldCommonServiceDelegate.INSTANCE;
            if (!iFoldCommonServiceDelegate.isFoldDevice() || iFoldCommonServiceDelegate.getFoldStatus() != 3) {
                return;
            }
        }
        BulletWebView bulletWebView = this.mBulletWebView;
        if (bulletWebView != null) {
            float screenHeight = UIUtils.getScreenHeight(getContext());
            float screenWidth = UIUtils.getScreenWidth(getContext());
            int iDip2Px = (int) UIUtils.dip2Px(getContext(), 20.0f);
            int iDip2Px2 = (int) UIUtils.dip2Px(getContext(), 28.0f);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) bulletWebView.getLayoutParams();
            marginLayoutParams.width = (int) UIUtils.dip2Px(getContext(), 375.0f);
            if (screenHeight > screenWidth) {
                marginLayoutParams.height = (int) UIUtils.dip2Px(getContext(), 700.0f);
            } else {
                marginLayoutParams.height = -1;
                marginLayoutParams.topMargin = iDip2Px2;
            }
            marginLayoutParams.rightMargin = iDip2Px;
            marginLayoutParams.bottomMargin = iDip2Px;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bulletWebView, marginLayoutParams);
        }
    }

    private void setIsOverlap(boolean z) {
        this.mIsOverlap = z;
    }

    public void setFixWebView(boolean z) {
        this.mFixWebView = z;
    }

    public void setIsOriginDialog(boolean z) {
        this.mIsOriginDialog = z;
    }

    public void setPageStateCallback(InterfaceC20308814Rv interfaceC20308814Rv) {
        this.mPageStateCallback = interfaceC20308814Rv;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_live_hostbusiness_LiveDouPlusDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public void onDisableGestureEvent(JSONObject jSONObject) {
        TerminalMonitor.monitorStatusRate("aweme_dp_disable_gesture_close", 1, jSONObject);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_live_hostbusiness_LiveDouPlusDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_live_hostbusiness_LiveDouPlusDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(LiveDouPlusDialog liveDouPlusDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveDouPlusDialog, false);
        }
        liveDouPlusDialog.com_ss_android_ugc_aweme_live_hostbusiness_LiveDouPlusDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_live_hostbusiness_LiveDouPlusDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(LiveDouPlusDialog liveDouPlusDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveDouPlusDialog, true);
        }
        liveDouPlusDialog.com_ss_android_ugc_aweme_live_hostbusiness_LiveDouPlusDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_live_hostbusiness_LiveDouPlusDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(LiveDouPlusDialog liveDouPlusDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveDouPlusDialog, false);
        }
        liveDouPlusDialog.com_ss_android_ugc_aweme_live_hostbusiness_LiveDouPlusDialog__onStop$___twin___();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(View view) {
        dismiss();
        InterfaceC20720915vw interfaceC20720915vw = this.dialogMonitor;
        if (interfaceC20720915vw != null) {
            interfaceC20720915vw.LIZIZ(this.maxLoadingDuration, "loading");
        }
    }

    private void translateDialog(final boolean z) {
        final View view = this.mRootView;
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.15vu
            @Override // java.lang.Runnable
            public final void run() {
                LiveDouPlusDialog.lambda$translateDialog$1(z, view);
            }
        });
    }

    public LiveDouPlusDialog getNewWebDialog(C296420Bcr c296420Bcr) {
        return new LiveDouPlusDialog(this.mActivity, c296420Bcr.LIZ, new WeakReference(this));
    }

    public void showDialogContent(boolean z) {
        if (this.isContentShow != z) {
            this.isContentShow = z;
            translateDialog(z);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_live_hostbusiness_LiveDouPlusDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_live_hostbusiness_LiveDouPlusDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_live_hostbusiness_LiveDouPlusDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_live_hostbusiness_LiveDouPlusDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_live_hostbusiness_LiveDouPlusDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
        if (message != null) {
            int i = message.what;
            int i2 = this.dialogHashCode;
            if (i == i2) {
                QmiHandler.removeMessages2(this.mHandler, i2);
                UIUtils.setViewVisibility(this.mTransparentMaskView, 0);
            }
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_live_hostbusiness_LiveDouPlusDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_live_hostbusiness_LiveDouPlusDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
        if (dialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((dialog instanceof BottomSheetDialog) || (dialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (dialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        DialogLancet.addEyeProtectionMaskView(dialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(dialog);
    }

    @Subscribe
    public void onEvent(C296420Bcr c296420Bcr) {
        if (c296420Bcr != null && !TextUtils.isEmpty(c296420Bcr.LIZ)) {
            LiveDouPlusDialog newWebDialog = getNewWebDialog(c296420Bcr);
            setIsOverlap(true);
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(newWebDialog);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.hos2.liv81", "oe", "java/lang/Exception", ProfileManager.VERSION);
                setIsOverlap(false);
                String message = e.getMessage();
                if (Logger.debug()) {
                    Logger.throwException(e);
                } else {
                    ExceptionMonitor.ensureNotReachHere(O.C("LiveDouPlusDialog", message));
                }
            }
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_live_hostbusiness_LiveDouPlusDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_live_hostbusiness_LiveDouPlusDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((dialog instanceof Dialog) && dialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(dialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (dialog instanceof Dialog) && dialog != null) {
                c2252541CzJ.LJIIIIZZ(dialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (dialog instanceof Dialog) && dialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(dialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (dialog instanceof Dialog) && dialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(dialog));
        }
    }

    @Subscribe
    public void onEvent(C19862112gi c19862112gi) throws JSONException {
        if (c19862112gi != null && !TextUtils.isEmpty(c19862112gi.LIZJ) && !TextUtils.isEmpty(c19862112gi.LIZ)) {
            new StringBuilder();
            final String eventName = O.C(c19862112gi.LIZ, "_payCallback");
            final JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("payToast", c19862112gi.LIZIZ);
                jSONObject2.put("horseLight", c19862112gi.LIZJ);
                jSONObject.put(MiPushMessage.KEY_EXTRA, jSONObject2);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.hos2.liv81", "oe", "org/json/JSONException", ProfileManager.VERSION);
            }
            BulletWebView bulletWebView = this.mBulletWebView;
            if (bulletWebView != null) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                bulletWebView.onEvent(new IEvent(eventName, jSONObject) { // from class: X.15vv
                    public final String LIZ;
                    public final Object LIZIZ;

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final String getName() {
                        return this.LIZ;
                    }

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final Object getParams() {
                        return this.LIZIZ;
                    }

                    {
                        this.LIZ = eventName;
                        this.LIZIZ = jSONObject;
                    }
                });
            }
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 67108864);
            window.requestFeature(1);
            window.setSoftInputMode(16);
            setContentView(IAdLandPageService.CC.get().getLiveDouPlusLayoutId());
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setLayout(-1, -1);
            window.setDimAmount(0.0f);
        }
        setCancelable(true);
        View viewFindViewById = findViewById(R.id.css);
        this.mRootView = viewFindViewById;
        viewFindViewById.setBackgroundResource(R.color.SDQuaternary);
        if (this.mFixWebView) {
            LiveAdSupportService.LJIJ().LJIILL(UIUtils.getStatusBarHeight(this.mActivity), this.mRootView);
        }
        BulletWebView bulletWebView = (BulletWebView) findViewById(R.id.cs0);
        this.mBulletWebView = bulletWebView;
        FragmentActivity activity = this.mActivity;
        BulletWebViewClient bulletWebViewClient = new BulletWebViewClient() { // from class: X.15vx
            @Override // android.webkit.WebViewClient
            public final void onPageFinished(WebView webView, String str) {
                InterfaceC20720915vw interfaceC20720915vw = this.b.dialogMonitor;
                if (interfaceC20720915vw != null) {
                    interfaceC20720915vw.LIZ(str);
                }
                LiveDouPlusDialog liveDouPlusDialog = this.b;
                if (liveDouPlusDialog.mPageStateCallback != null && liveDouPlusDialog.isShowing()) {
                    this.b.mPageStateCallback.LIZ();
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                InterfaceC20720915vw interfaceC20720915vw = this.b.dialogMonitor;
                if (interfaceC20720915vw != null) {
                    interfaceC20720915vw.onPageStart(str);
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
            public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                String url;
                int errorCode;
                InterfaceC20720915vw interfaceC20720915vw;
                String string = "";
                if (webView == null) {
                    url = "";
                } else {
                    url = webView.getUrl();
                }
                if (webResourceError == null) {
                    errorCode = 0;
                } else {
                    errorCode = webResourceError.getErrorCode();
                }
                if (webResourceRequest != null && webResourceRequest.isForMainFrame() && (interfaceC20720915vw = this.b.dialogMonitor) != null) {
                    if (webResourceRequest.getUrl() != null) {
                        string = webResourceRequest.getUrl().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    }
                    interfaceC20720915vw.LIZJ(errorCode, url, string);
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
            public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                String url;
                int statusCode;
                InterfaceC20720915vw interfaceC20720915vw;
                String string = "";
                if (webView == null) {
                    url = "";
                } else {
                    url = webView.getUrl();
                }
                if (webResourceResponse == null) {
                    statusCode = 0;
                } else {
                    statusCode = webResourceResponse.getStatusCode();
                }
                if (webResourceRequest != null && webResourceRequest.isForMainFrame() && (interfaceC20720915vw = this.b.dialogMonitor) != null) {
                    if (webResourceRequest.getUrl() != null) {
                        string = webResourceRequest.getUrl().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    }
                    interfaceC20720915vw.LIZJ(statusCode, url, string);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView webView, int i, String str, String str2) {
                InterfaceC20720915vw interfaceC20720915vw = this.b.dialogMonitor;
                if (interfaceC20720915vw != null) {
                    interfaceC20720915vw.LIZJ(i, str2, "");
                }
            }
        };
        bulletWebView.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        bulletWebView.setActivityWrapper(new C1541590q6s(activity));
        bulletWebView.a.registerHolder(BulletWebViewClient.class, bulletWebViewClient);
        updateDialogSize();
        this.mTransparentMaskView = findViewById(R.id.csj);
        if (!interceptMaskTouch()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mTransparentMaskView, new ACListenerS79S0100000_42(this, 42));
        }
        InterfaceC1898660zOn interfaceC1898660zOn = (InterfaceC1898660zOn) findViewById(R.id.csu);
        this.sensorView = interfaceC1898660zOn;
        interfaceC1898660zOn.setSensor(new C1898650zOm(this));
    }

    @Subscribe
    public void onEvent(C1551870qNS c1551870qNS) throws JSONException {
        int i;
        if (c1551870qNS == null) {
            return;
        }
        View view = this.mTransparentMaskView;
        if (c1551870qNS.LIZ == 1) {
            i = 8;
        } else {
            i = 0;
        }
        UIUtils.setViewVisibility(view, i);
        if (c1551870qNS.LIZ == 1) {
            QmiHandler.removeMessages2(this.mHandler, this.dialogHashCode);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("disable_gesture", c1551870qNS.LIZ);
            jSONObject.put("url", this.mUrl);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.hos2.liv81", "oe", "java/lang/Exception", ProfileManager.VERSION);
        }
        onDisableGestureEvent(jSONObject);
    }

    @Subscribe
    public void onEvent(C19862012gh c19862012gh) {
        LiveDouPlusDialog liveDouPlusDialog;
        if (("live_end".equals(c19862012gh.LIZ) || "order_check".equals(c19862012gh.LIZ)) && isShowing()) {
            if ("live_end".equals(c19862012gh.LIZ) && this.mIsOriginDialog) {
                onLiveEndToast();
            }
            InterfaceC20720915vw interfaceC20720915vw = this.dialogMonitor;
            if (interfaceC20720915vw != null) {
                interfaceC20720915vw.LIZIZ(this.maxLoadingDuration, c19862012gh.LIZ);
            }
            dismiss();
            return;
        }
        if (isShowing() && !this.mIsOverlap) {
            WeakReference<LiveDouPlusDialog> weakReference = this.mOverlappedDialogRef;
            if (weakReference != null && (liveDouPlusDialog = weakReference.get()) != null) {
                liveDouPlusDialog.setIsOverlap(false);
            }
            InterfaceC20720915vw interfaceC20720915vw2 = this.dialogMonitor;
            if (interfaceC20720915vw2 != null) {
                interfaceC20720915vw2.LIZIZ(this.maxLoadingDuration, c19862012gh.LIZ);
            }
            dismiss();
        }
    }

    public static /* synthetic */ void lambda$translateDialog$1(boolean z, View view) {
        float height;
        float height2;
        if (z) {
            height2 = view.getHeight();
            height = 0.0f;
        } else {
            height = view.getHeight();
            height2 = 0.0f;
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, height2, height);
        translateAnimation.setDuration(300L);
        translateAnimation.setFillAfter(true);
        view.startAnimation(translateAnimation);
    }

    public LiveDouPlusDialog(Context context, String str) throws JSONException {
        super(context);
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "LiveDouPlusDialog_<init>_mHandler");
        this.mHandler = weakHandler;
        this.isContentShow = true;
        this.mUrl = str;
        try {
            this.maxLoadingDuration = Integer.parseInt(Uri.parse(str).getQueryParameter(maxLoadingDurationKey)) * 1000;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.hos2.liv81", "<i", "java/lang/Exception", ProfileManager.VERSION);
            this.maxLoadingDuration = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        }
        this.dialogHashCode = hashCode();
        initDialogMonitor();
        if (context instanceof FragmentActivity) {
            this.mActivity = (FragmentActivity) context;
            return;
        }
        if (ViewUtils.getActivity(context) instanceof FragmentActivity) {
            this.mActivity = (FragmentActivity) ViewUtils.getActivity(context);
        } else if (Logger.debug()) {
            Logger.throwException(new NullPointerException("LiveDouPlusDialog: context is not fragment activity!"));
        } else {
            ExceptionMonitor.ensureNotReachHere("LiveDouPlusDialog: context is not fragment activity!");
        }
    }

    public LiveDouPlusDialog(Context context, String str, WeakReference<LiveDouPlusDialog> weakReference) {
        this(context, str);
        this.mOverlappedDialogRef = weakReference;
    }
}
