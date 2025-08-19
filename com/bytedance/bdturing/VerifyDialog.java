package com.bytedance.bdturing;

import X.AbstractC825440WJn;
import X.C0WBE;
import X.C0WBR;
import X.C0WBV;
import X.C0WC0;
import X.C0WCB;
import X.C0WCC;
import X.C0WJA;
import X.C0WJB;
import X.C0WJV;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import X.C825650WKi;
import X.C826140WMf;
import X.HandlerC826170WMi;
import X.InterfaceC823360WBn;
import X.InterfaceC825430WJm;
import Y.ACListenerS43S0100000_6;
import android.app.Activity;
import android.app.Dialog;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.Point;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.GlobalProxyLancet;
import com.bytedance.bdturing.BdTuringConfig;
import com.bytedance.bdturing.EventReport;
import com.bytedance.bdturing.VerifyDialog;
import com.bytedance.bdturing.VerifyWebView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public class VerifyDialog extends Dialog implements InterfaceC825430WJm {
    public Context context;
    public boolean isColseByH5;
    public boolean isDismissing;
    public boolean isPageLoadSuccess;
    public ImageView loading;
    public C0WJB mCallback;
    public Button mCloseBtn;
    public EventReport.CloseType mCloseReson;
    public FrameLayout mDialogLayout;
    public String mErrorText;
    public Button mFeedbackBtn;
    public TextView mFeedbackContent;
    public ViewGroup mFeedbackGroup;
    public boolean mIsOrientationChange;
    public C0WBV mJsBridge;
    public long mMaskTime;
    public C0WJA mOnDialogBackgroundListener;
    public DialogInterface.OnDismissListener mOnDismissListener;
    public C826140WMf mOnTouchReportListener;
    public ComponentCallbacks mOrientationListener;
    public String mUrl;
    public InterfaceC823360WBn mVerifyHandler;
    public int mVerifyType;
    public CardView mWebContainer;
    public VerifyWebView mWebView;
    public AbstractC825440WJn request;
    public C0WBE webViewListener;

    public void com_bytedance_bdturing_VerifyDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_bdturing_VerifyDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_bdturing_VerifyDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_bdturing_VerifyDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_bdturing_VerifyDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_bdturing_VerifyDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_bdturing_VerifyDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public AbstractC825440WJn getRequest() {
        return this.request;
    }

    private void setListeners() {
        setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0WJ6
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                int keyCode = keyEvent.getKeyCode();
                int action = keyEvent.getAction();
                if (keyCode == 4 && action == 1) {
                    if (this.a.mFeedbackGroup.getVisibility() == 0) {
                        this.a.mCloseReson = EventReport.CloseType.CLOSE_FB_SYSTEM;
                        return false;
                    }
                    VerifyWebView verifyWebView = this.a.mWebView;
                    if (verifyWebView != null && GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_canGoBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_canGoBack(verifyWebView)) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_goBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_goBack(this.a.mWebView);
                        return true;
                    }
                    this.a.mCloseReson = EventReport.CloseType.CLOSE_REASON_BACK;
                    return false;
                }
                return false;
            }
        });
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_bdturing_VerifyDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        this.mMaskTime = System.currentTimeMillis();
    }

    private void initWindow() {
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        getWindow().setAttributes(attributes);
    }

    @Override // X.InterfaceC825430WJm
    public synchronized void clearResource() {
        if (this.context == null && this.mJsBridge == null) {
            return;
        }
        this.context = null;
        this.mJsBridge.LIZIZ();
        this.mJsBridge = null;
    }

    public void stopLoading() {
        if (this.request.LIZLLL) {
            this.loading.clearAnimation();
            this.loading.setVisibility(8);
        }
        if (this.request.LIZJ) {
            this.mDialogLayout.setBackgroundColor(-2013265920);
        }
    }

    private void startLoading() {
        if (this.request.LIZLLL) {
            RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
            rotateAnimation.setDuration(1000L);
            rotateAnimation.setRepeatCount(-1);
            rotateAnimation.setInterpolator(new LinearInterpolator());
            this.loading.startAnimation(rotateAnimation);
            this.mDialogLayout.setBackgroundColor(-2013265920);
            return;
        }
        this.loading.setVisibility(8);
    }

    private void initViews() {
        this.mFeedbackGroup = (ViewGroup) findViewById(R.id._4n2_res_0x7f0ac6dd);
        this.mFeedbackContent = (TextView) findViewById(R.id._0br_res_0x7f0aaba9);
        this.mFeedbackBtn = (Button) findViewById(R.id.bmr);
        this.mCloseBtn = (Button) findViewById(R.id.ch4);
        this.loading = (ImageView) findViewById(R.id.loading);
        this.mWebView = (VerifyWebView) findViewById(R.id._3_e_res_0x7f0ac492);
        this.mWebContainer = (CardView) findViewById(R.id.z4__res_0x7f0aaa03);
        this.mDialogLayout = (FrameLayout) findViewById(R.id.f28);
        ACListenerS43S0100000_6 aCListenerS43S0100000_6 = new ACListenerS43S0100000_6(this, 330);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mFeedbackBtn, aCListenerS43S0100000_6);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mCloseBtn, aCListenerS43S0100000_6);
        this.mWebView.LJFF(this.webViewListener);
        C826140WMf c826140WMf = new C826140WMf(this.request.LIZLLL());
        this.mOnTouchReportListener = c826140WMf;
        this.mWebView.setOnTouchListener(c826140WMf);
    }

    @Override // android.app.Dialog, android.content.DialogInterface, X.InterfaceC825430WJm
    public void dismiss() {
        if (this.mWebView != null) {
            TimonTransmit.android_view_View_post(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()), new Runnable(this) { // from class: X.0WCk
                public CallbackRunnable _d_p;
                public final VerifyWebView a;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewParent parent;
                    VerifyWebView verifyWebView = this.a;
                    if (verifyWebView != null && (parent = verifyWebView.getParent()) != null && (parent instanceof ViewGroup)) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, this.a);
                    }
                }

                {
                    this.a = this.mWebView;
                }
            });
            this.mWebView = null;
        }
        if (this.isDismissing) {
            return;
        }
        this.isDismissing = true;
        if (isShowing()) {
            try {
                super.dismiss();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdt.VerifyDialog", "dis", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        this.request.getClass();
        if (AbstractC825440WJn.LIZJ() != null) {
            this.request.getClass();
            AbstractC825440WJn.LIZJ().unregisterComponentCallbacks(this.mOrientationListener);
        }
        C0WJA c0wja = this.mOnDialogBackgroundListener;
        if (c0wja != null) {
            Activity activity = c0wja.a;
            if (activity != null) {
                activity.getApplication().unregisterActivityLifecycleCallbacks(c0wja);
            }
            this.mOnDialogBackgroundListener = null;
        }
        DialogInterface.OnDismissListener onDismissListener = this.mOnDismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(this);
        }
        C0WCB c0wcb = C0WBR.LIZ;
        HandlerC826170WMi handlerC826170WMi = c0wcb.LIZIZ;
        if (handlerC826170WMi != null) {
            c0wcb.LIZIZ.sendMessageDelayed(handlerC826170WMi.obtainMessage(1, this), ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        }
        C0WJB c0wjb = this.mCallback;
        if (c0wjb != null && !this.isPageLoadSuccess) {
            c0wjb.LIZ(3, null);
            this.mCallback = null;
        }
        if (!this.isColseByH5) {
            notifyJsToClose(this.mCloseReson.getName());
        }
        if (!this.isPageLoadSuccess) {
            EventReport.LJJIJIIJIL(this.mCloseReson, this.request);
            clearResource();
        }
        c0wcb.LIZIZ(3, null);
    }

    @Override // android.app.Dialog
    public void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.mOnDismissListener = onDismissListener;
    }

    public static void INVOKESPECIAL_com_bytedance_bdturing_VerifyDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_bdturing_VerifyDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_bdturing_VerifyDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(VerifyDialog verifyDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(verifyDialog, false);
        }
        verifyDialog.com_bytedance_bdturing_VerifyDialog__hide$___twin___();
    }

    public static void com_bytedance_bdturing_VerifyDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(VerifyDialog verifyDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(verifyDialog, true);
        }
        verifyDialog.com_bytedance_bdturing_VerifyDialog__onStart$___twin___();
    }

    public static void com_bytedance_bdturing_VerifyDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(VerifyDialog verifyDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(verifyDialog, false);
        }
        verifyDialog.com_bytedance_bdturing_VerifyDialog__onStop$___twin___();
    }

    public boolean callJsCode(String str) {
        C0WBV c0wbv = this.mJsBridge;
        if (c0wbv == null) {
            return false;
        }
        c0wbv.LIZ(str);
        return true;
    }

    @Override // X.InterfaceC825430WJm
    public void cancelByConflict(int i) {
        C0WJB c0wjb = this.mCallback;
        if (c0wjb != null) {
            c0wjb.LIZ(i, null);
            this.mCallback = null;
        }
        dismiss();
    }

    public static void INVOKESPECIAL_com_bytedance_bdturing_VerifyDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_bdturing_VerifyDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_bdturing_VerifyDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_bdturing_VerifyDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_bdturing_VerifyDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public String getFeedbackContent(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Service error");
        sb.append(i);
        sb.append(", Please feed back to us");
        return StringBuilderCache.release(sb);
    }

    public static void INVOKESPECIAL_com_bytedance_bdturing_VerifyDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_bdturing_VerifyDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    private void notifyJsToClose(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("style", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.VerifyDialog", "notifyJsToClose", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        callJsCode(C0WC0.LIZIZ("bytedcert.goToClose", jSONObject, "bytedcert.goToClose"));
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(MotionEvent motionEvent) throws Throwable {
        this.mOnTouchReportListener.LIZ(motionEvent);
        if (this.request.LIZIZ) {
            if (this.mFeedbackGroup.getVisibility() == 0) {
                this.mCloseReson = EventReport.CloseType.CLOSE_FB_MASK;
            } else {
                this.mCloseReson = EventReport.CloseType.CLOSE_REASON_MASK;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public static void INVOKESPECIAL_com_bytedance_bdturing_VerifyDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_bdturing_VerifyDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) throws JSONException {
        super.onCreate(bundle);
        setContentView(LayoutInflater.from(this.context).inflate(R.layout.__res_0x7f0d213d, (ViewGroup) null));
        initWindow();
        initViews();
        startLoading();
        this.request.getClass();
        if (AbstractC825440WJn.LIZJ() != null) {
            this.request.getClass();
            AbstractC825440WJn.LIZJ().registerComponentCallbacks(this.mOrientationListener);
            this.request.getClass();
            EventReport.LJJIL(C0WJV.LJII(AbstractC825440WJn.LIZJ()), this.request);
        }
        C0WJA c0wja = this.mOnDialogBackgroundListener;
        Activity activity = c0wja.a;
        if (activity != null) {
            activity.getApplication().registerActivityLifecycleCallbacks(c0wja);
        }
        setCanceledOnTouchOutside(this.request.LIZIZ);
        C825650WKi c825650WKi = C825650WKi.LIZ;
        setCancelable(C825650WKi.LJIIIIZZ());
        this.mJsBridge = new C0WBV(this.mVerifyHandler, this.mWebView);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadUrl = ");
        sb.append(this.mUrl);
        StringBuilderCache.release(sb);
        GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(this.mWebView, this.mUrl);
        if (this.request.LJ()) {
            DisplayMetrics displayMetrics = this.context.getResources().getDisplayMetrics();
            ViewGroup.LayoutParams layoutParams = this.mWebView.getLayoutParams();
            layoutParams.width = displayMetrics.widthPixels;
            layoutParams.height = displayMetrics.heightPixels;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mWebView, layoutParams);
            this.mWebView.setVisibility(0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerifyDialog(AbstractC825440WJn abstractC825440WJn, C0WJB c0wjb) {
        super(AbstractC825440WJn.LIZJ(), R.style.__res_0x7f12059f);
        abstractC825440WJn.getClass();
        this.isPageLoadSuccess = false;
        this.isColseByH5 = false;
        this.isDismissing = false;
        this.mIsOrientationChange = false;
        this.mErrorText = null;
        this.mOnTouchReportListener = null;
        this.mCloseReson = EventReport.CloseType.CLOSE_REASON_APP;
        this.mVerifyHandler = new C0WCC() { // from class: X.0WJ5
            @Override // X.C0WCC
            public final void LIZIZ() {
                this.LIZ.clearResource();
            }

            @Override // X.C0WCC
            public final void LJIILL() {
                AbstractC825440WJn abstractC825440WJn2 = this.LIZ.request;
                if (abstractC825440WJn2 instanceof C825340WJd) {
                    abstractC825440WJn2.getClass();
                }
            }

            @Override // X.C0WCC
            public final void LIZLLL(C0WC0 c0wc0) {
                JSONObject jSONObject = new JSONObject();
                C01ZZ.LIZIZ("maskTime", Long.valueOf(this.LIZ.mMaskTime), jSONObject);
                c0wc0.LIZLLL(1, jSONObject);
            }

            @Override // X.C0WCC
            public final void LJFF(C0WC0 c0wc0) {
                JSONObject theme;
                BdTuringConfig bdTuringConfig = C0WBQ.LIZ.LIZ;
                if (bdTuringConfig != null) {
                    theme = bdTuringConfig.getTheme(this.LIZ.mVerifyType);
                } else {
                    theme = null;
                }
                c0wc0.LIZLLL(1, theme);
            }

            @Override // X.C0WCC
            public final void LJIIJ(String str, C0WCD c0wcd) {
                C0WK6 c0wk6 = new C0WK6(str);
                c0wk6.LIZLLL = false;
                c0wk6.LIZJ = false;
                VerifyDialog verifyDialog = this.LIZ;
                verifyDialog.mOnDismissListener.onDismiss(verifyDialog);
                C825670WKk c825670WKk = C0WBQ.LIZ;
                this.LIZ.request.getClass();
                c825670WKk.LJII(AbstractC825440WJn.LIZJ(), c0wk6, c0wcd);
            }

            @Override // X.C0WCC
            public final void LJIIIIZZ(int i, int i2, boolean z) throws NoSuchMethodException, SecurityException {
                this.LIZ.changeDialog(i, i2, z);
            }

            @Override // X.C0WCC
            public final void LJIIIZ(int i, int i2, boolean z) {
                this.LIZ.changeDialogV2(i, i2, z);
            }

            @Override // X.C0WCC
            public final void LJIIJJI(String str, String str2, String str3, int i, JSONObject jSONObject) throws JSONException {
                boolean z;
                if (i == 0) {
                    z = true;
                } else {
                    z = false;
                }
                EventReport.LJJJJ(i, this.LIZ.request);
                if (this.LIZ.mCallback != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("token", str);
                        jSONObject2.put("mobile", str2);
                        jSONObject2.put("decision", str3);
                        jSONObject2.put("query", jSONObject);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.bdt.VerifyDialog$5", "onVerifyResult", "org/json/JSONException", ProfileManager.VERSION);
                        C0WBP.LIZIZ(e);
                    }
                    if (z) {
                        this.LIZ.mCallback.onSuccess(i, jSONObject2);
                    } else {
                        this.LIZ.mCallback.LIZ(i, jSONObject2);
                    }
                    this.LIZ.mCallback = null;
                }
                VerifyDialog verifyDialog = this.LIZ;
                verifyDialog.isColseByH5 = true;
                verifyDialog.dismiss();
            }
        };
        this.webViewListener = new C0WBE() { // from class: X.0WJ9
            @Override // X.C0WBE
            public final void LIZ(int i, String str, String str2) {
            }

            @Override // X.C0WBE
            public final void LJJLL() {
                this.LIZ.isPageLoadSuccess = true;
            }

            @Override // X.C0WBE
            public final void LJJLIIIJLLLLLLLZ(int i, String str) {
                VerifyDialog verifyDialog = this.LIZ;
                verifyDialog.isPageLoadSuccess = false;
                if (!verifyDialog.isDismissing) {
                    verifyDialog.mErrorText = verifyDialog.getFeedbackContent(i);
                }
                VerifyDialog verifyDialog2 = this.LIZ;
                verifyDialog2.mCloseReson = EventReport.CloseType.CLOSE_REASON_PAGE_LOAD_FAILED;
                verifyDialog2.dismiss();
            }
        };
        this.mOrientationListener = new ComponentCallbacks() { // from class: X.0WCh
            @Override // android.content.ComponentCallbacks
            public final void onLowMemory() {
            }

            @Override // android.content.ComponentCallbacks
            public final void onConfigurationChanged(Configuration configuration) throws JSONException {
                int i;
                boolean z;
                int i2 = configuration.orientation;
                if (i2 != 1) {
                    if (i2 != 2) {
                        return;
                    } else {
                        i = 1;
                    }
                } else {
                    i = 2;
                }
                if (this.a.request.LJI() == 2) {
                    z = true;
                } else {
                    z = false;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("canOrientation: ");
                sb.append(z);
                StringBuilderCache.release(sb);
                if (!z) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("orientation", i);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.bdt.VerifyDialog$8", "ocon22cha1", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                String strLIZIZ = C0WC0.LIZIZ("bytedcert.orientation_changing", jSONObject, "bytedcert.orientation_changing");
                VerifyDialog verifyDialog = this.a;
                verifyDialog.mIsOrientationChange = true;
                verifyDialog.callJsCode(strLIZIZ);
                EventReport.LJJIZ(i, this.a.request);
            }
        };
        this.request = abstractC825440WJn;
        this.mVerifyType = abstractC825440WJn.LJI();
        this.mUrl = this.request.LJII();
        this.mCallback = c0wjb;
        this.request.getClass();
        this.mOnDialogBackgroundListener = new C0WJA(AbstractC825440WJn.LIZJ());
        this.context = AbstractC825440WJn.LIZJ();
        setListeners();
    }

    public void changeDialogV2(int i, int i2, boolean z) {
        final boolean z2;
        Activity activity;
        int i3;
        int i4;
        final int i5 = i2;
        final int i6 = i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeDialogV2 webContentWidth = ");
        sb.append(i6);
        sb.append(", webContentHeight = ");
        sb.append(i5);
        StringBuilderCache.release(sb);
        if (!this.isDismissing && isShowing()) {
            if (!this.request.LJ() && !z) {
                z2 = false;
            } else {
                z2 = true;
            }
            Context context = this.mWebView.getContext();
            if (context instanceof Activity) {
                activity = (Activity) context;
            } else {
                activity = null;
            }
            if (z2 && activity != null) {
                Point pointLJI = C0WJV.LJI(activity);
                i6 = pointLJI.x;
                i5 = pointLJI.y;
            }
            final ViewGroup.LayoutParams layoutParams = this.mWebView.getLayoutParams();
            if (this.mIsOrientationChange && (i3 = layoutParams.width) > 0 && (i4 = layoutParams.height) > 0) {
                this.mWebView.LJII(i6, i5, i3, i4);
                this.mIsOrientationChange = false;
            } else {
                TimonTransmit.android_view_View_post(this.mWebView, new Runnable() { // from class: X.0WJ8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        VerifyDialog verifyDialog = this.e;
                        if (!verifyDialog.isDismissing && verifyDialog.mWebView != null) {
                            verifyDialog.stopLoading();
                            CardView cardView = this.e.mWebContainer;
                            if (cardView != null && z2) {
                                cardView.setRadius(0.0f);
                            }
                            ViewGroup.LayoutParams layoutParams2 = layoutParams;
                            layoutParams2.width = i6;
                            layoutParams2.height = i5;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.e.mWebView, layoutParams2);
                            this.e.mWebView.setVisibility(0);
                        }
                    }
                });
            }
        }
    }

    public void changeDialog(int i, int i2, boolean z) throws NoSuchMethodException, SecurityException {
        final boolean z2;
        Activity activity;
        int i3;
        int i4;
        final int iRound = i2;
        final int iRound2 = i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeDialog width = ");
        sb.append(iRound2);
        sb.append(", height = ");
        sb.append(iRound);
        StringBuilderCache.release(sb);
        if (!this.isDismissing && isShowing()) {
            if (!this.request.LJ() && !z) {
                z2 = false;
            } else {
                z2 = true;
            }
            Context context = this.mWebView.getContext();
            if (context instanceof Activity) {
                activity = (Activity) context;
            } else {
                activity = null;
            }
            if (z2 && activity != null) {
                Point pointLJI = C0WJV.LJI(activity);
                iRound2 = pointLJI.x;
                iRound = pointLJI.y;
            } else {
                float fLJIIIIZZ = C0WJV.LJIIIIZZ(this.context);
                if (iRound2 > 0 && iRound > 0) {
                    iRound2 = Math.round(iRound2 * fLJIIIIZZ);
                    iRound = Math.round(fLJIIIIZZ * iRound);
                }
            }
            final ViewGroup.LayoutParams layoutParams = this.mWebView.getLayoutParams();
            if (this.mIsOrientationChange && (i3 = layoutParams.width) > 0 && (i4 = layoutParams.height) > 0) {
                this.mWebView.LJII(iRound2, iRound, i3, i4);
                this.mIsOrientationChange = false;
            } else {
                TimonTransmit.android_view_View_post(this.mWebView, new Runnable() { // from class: X.0WJ7
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        CardView cardView;
                        VerifyDialog verifyDialog = this.e;
                        if (verifyDialog.isDismissing) {
                            return;
                        }
                        verifyDialog.stopLoading();
                        if (z2 && (cardView = this.e.mWebContainer) != null) {
                            cardView.setRadius(0.0f);
                        }
                        ViewGroup.LayoutParams layoutParams2 = layoutParams;
                        layoutParams2.width = iRound2;
                        layoutParams2.height = iRound;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.e.mWebView, layoutParams2);
                        this.e.mWebView.setVisibility(0);
                    }
                });
            }
        }
    }
}
