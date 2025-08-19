package com.ss.android.ugc.aweme.promote;

import X.C1254790ieI;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818730VxM;
import X.C818770VxQ;
import X.C818790VxS;
import X.InterfaceC818740VxN;
import Y.ACListenerS32S0200000_19;
import Y.ACListenerS56S0100000_19;
import Y.ATListenerS632S0100000_26;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.Message;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.promote.PromoteProgramDialog;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.aweme.views.DmtLoadingDialog;
import com.ss.android.ugc.aweme.views.ResizableDialog;
import java.util.regex.Matcher;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes13.dex */
public class PromoteProgramDialog extends ResizableDialog implements WeakHandler.IHandler {
    public View mBtnJoin;
    public View mBtnNext;
    public Activity mContext;
    public DmtLoadingDialog mDialog;
    public WeakHandler mHandler;
    public String mLinkUrl;
    public InterfaceC818740VxN mPromoteProgramPresenter;
    public View mRootView;
    public String mShowPosition;
    public String mStrRegular;
    public TextView mTvMsg;
    public TextView mTvProtocol;
    public TextView mTvTitle;
    public View mView;

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        showLoadDialog(false);
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_promote_PromoteProgramDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        DmtDialog.viewAnim(true, this.mRootView);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBus eventBus = EventBus.getDefault();
        if (eventBus.isRegistered(this)) {
            eventBus.unregister(this);
        }
    }

    private void initProtocolText() {
        final TextClickable textClickable = new TextClickable();
        textClickable.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(this.mStrRegular);
        final int i = 0;
        textClickable.LIZ = 0;
        TextView textView = this.mTvProtocol;
        if (textView != null) {
            SpannableString spannableString = new SpannableString(textView.getText());
            String string = spannableString.toString();
            try {
                Matcher matcher = textClickable.LIZJ.matcher(string);
                Matcher matcher2 = textClickable.LIZLLL.matcher(string);
                boolean z = false;
                while (true) {
                    final int i2 = 1;
                    if (!matcher2.find()) {
                        break;
                    }
                    final String strGroup = matcher2.group(1);
                    spannableString.setSpan(new ClickableSpan(strGroup, i2) { // from class: X.0VxP
                        public final String a;

                        @Override // android.text.style.ClickableSpan
                        public final void onClick(View view) throws Resources.NotFoundException {
                            InterfaceC818780VxR interfaceC818780VxR = this.b.LIZIZ;
                            if (interfaceC818780VxR != null) {
                                C818770VxQ c818770VxQ = (C818770VxQ) interfaceC818780VxR;
                                if (c818770VxQ.LIZ.mStrRegular.equals(this.a)) {
                                    PromoteProgramDialog promoteProgramDialog = c818770VxQ.LIZ;
                                    ((C818730VxM) promoteProgramDialog.mPromoteProgramPresenter).LIZ(promoteProgramDialog.mContext, promoteProgramDialog.mLinkUrl, promoteProgramDialog.mStrRegular);
                                }
                            }
                        }

                        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                        public final void updateDrawState(TextPaint textPaint) {
                            InterfaceC818780VxR interfaceC818780VxR = this.b.LIZIZ;
                            if (interfaceC818780VxR != null) {
                                C818770VxQ c818770VxQ = (C818770VxQ) interfaceC818780VxR;
                                c818770VxQ.getClass();
                                textPaint.setFakeBoldText(true);
                                Activity activity = c818770VxQ.LIZ.mContext;
                                if (activity != null) {
                                    textPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity.getResources(), R.color.TextReverse2));
                                }
                                textPaint.setUnderlineText(true);
                            }
                        }

                        {
                            this.a = strGroup;
                        }
                    }, matcher2.start(), matcher2.end(), 33);
                    matcher2.start();
                    matcher2.end();
                    z = true;
                }
                while (matcher.find()) {
                    final String strGroup2 = matcher.group(textClickable.LIZ);
                    spannableString.setSpan(new ClickableSpan(strGroup2, i) { // from class: X.0VxP
                        public final String a;

                        @Override // android.text.style.ClickableSpan
                        public final void onClick(View view) throws Resources.NotFoundException {
                            InterfaceC818780VxR interfaceC818780VxR = this.b.LIZIZ;
                            if (interfaceC818780VxR != null) {
                                C818770VxQ c818770VxQ = (C818770VxQ) interfaceC818780VxR;
                                if (c818770VxQ.LIZ.mStrRegular.equals(this.a)) {
                                    PromoteProgramDialog promoteProgramDialog = c818770VxQ.LIZ;
                                    ((C818730VxM) promoteProgramDialog.mPromoteProgramPresenter).LIZ(promoteProgramDialog.mContext, promoteProgramDialog.mLinkUrl, promoteProgramDialog.mStrRegular);
                                }
                            }
                        }

                        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                        public final void updateDrawState(TextPaint textPaint) {
                            InterfaceC818780VxR interfaceC818780VxR = this.b.LIZIZ;
                            if (interfaceC818780VxR != null) {
                                C818770VxQ c818770VxQ = (C818770VxQ) interfaceC818780VxR;
                                c818770VxQ.getClass();
                                textPaint.setFakeBoldText(true);
                                Activity activity = c818770VxQ.LIZ.mContext;
                                if (activity != null) {
                                    textPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity.getResources(), R.color.TextReverse2));
                                }
                                textPaint.setUnderlineText(true);
                            }
                        }

                        {
                            this.a = strGroup2;
                        }
                    }, matcher.start(), matcher.end(), 33);
                    matcher.start();
                    matcher.end();
                    z = true;
                }
                if (z) {
                    textView.setText(spannableString);
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(textView, new ATListenerS632S0100000_26(spannableString, 5));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro151.tex44", "filte", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        textClickable.LIZIZ = new C818770VxQ(this);
    }

    public void initView() {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "PromoteProgramDialog_initView_mHandler");
        this.mHandler = weakHandler;
        Integer cache = SharePrefCache.inst().getPromoteDialogPopupClickType().getCache();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mBtnJoin, new ACListenerS32S0200000_19(cache, this, 40));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mBtnNext, new ACListenerS56S0100000_19(this, 69));
        String cache2 = SharePrefCache.inst().getPromoteDialogPopupPopupTitle().getCache();
        String cache3 = SharePrefCache.inst().getPromoteDialogPopupPopupMsg().getCache();
        String cache4 = SharePrefCache.inst().getPromoteDialogPopupPopupContent().getCache();
        if (!TextUtils.isEmpty(cache2)) {
            this.mTvTitle.setText(cache2);
        }
        if (this.mTvTitle.getText() != null) {
            if (cache.intValue() == 0) {
                TextView textView = this.mTvTitle;
                textView.setText(textView.getText().toString().replaceAll("!", "").replaceAll("！", ""));
            }
            TextView textView2 = this.mTvTitle;
            textView2.setText(textView2.getText().toString().replaceAll("\\\\n", "\n"));
        }
        if (!TextUtils.isEmpty(cache3)) {
            this.mTvMsg.setText(cache3);
        } else {
            this.mTvMsg.setVisibility(8);
        }
        if (!TextUtils.isEmpty(cache4)) {
            this.mTvProtocol.setText(cache4);
        }
        initProtocolText();
    }

    @Subscribe
    public void closeKrCopyright(C818730VxM c818730VxM) {
        dismiss();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_promote_PromoteProgramDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(ResizableDialog resizableDialog) {
        super.show();
        DialogLancet.injectIfEnable(resizableDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_promote_PromoteProgramDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(ResizableDialog resizableDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_promote_PromoteProgramDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(resizableDialog);
        C1254790ieI.LIZ(resizableDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_promote_PromoteProgramDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(ResizableDialog resizableDialog) {
        Intrinsics.checkNotNull(resizableDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(resizableDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(resizableDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_promote_PromoteProgramDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(resizableDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_promote_PromoteProgramDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(ResizableDialog resizableDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_promote_PromoteProgramDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(resizableDialog);
        } else {
            ModalEventMonitor.record(3, resizableDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_promote_PromoteProgramDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(resizableDialog);
        }
    }

    public void showLoadDialog(boolean z) {
        if (z) {
            if (this.mDialog == null) {
                this.mDialog = new DmtLoadingDialog(this.mContext);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.mDialog);
        } else {
            DmtLoadingDialog dmtLoadingDialog = this.mDialog;
            if (dmtLoadingDialog == null) {
                return;
            }
            dmtLoadingDialog.dismiss();
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_promote_PromoteProgramDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(ResizableDialog resizableDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_promote_PromoteProgramDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(resizableDialog);
        if (resizableDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((resizableDialog instanceof BottomSheetDialog) || (resizableDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (resizableDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(resizableDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(resizableDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_promote_PromoteProgramDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(ResizableDialog resizableDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_promote_PromoteProgramDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(resizableDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((resizableDialog instanceof Dialog) && resizableDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(resizableDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (resizableDialog instanceof Dialog) && resizableDialog != null) {
                c2252541CzJ.LJIIIIZZ(resizableDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (resizableDialog instanceof Dialog) && resizableDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(resizableDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (resizableDialog instanceof Dialog) && resizableDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(resizableDialog));
        }
    }

    public void create(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0ba5, (ViewGroup) null);
        this.mView = viewInflate;
        setContentView(viewInflate);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.dimAmount = DmtDialog.dimAmount;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 2);
        window.setAttributes(attributes);
        window.setWindowAnimations(0);
        attributes.width = (int) UIUtils.dip2Px(getContext(), 280.0f);
        new PromoteProgramDialog_ViewBinding(this, this.mView);
        this.mPromoteProgramPresenter = new C818730VxM();
        String cache = SharePrefCache.inst().getPromoteDialogPopupPopupUrl().getCache();
        if (TextUtils.isEmpty(cache)) {
            cache = "";
        }
        this.mLinkUrl = cache;
        String cache2 = SharePrefCache.inst().getPromoteDialogPopupPopupLinkText().getCache();
        if (TextUtils.isEmpty(cache2)) {
            cache2 = this.mStrRegular;
        }
        this.mStrRegular = cache2;
        initView();
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
        showLoadDialog(false);
        Object obj = message.obj;
        int i = message.what;
        if (obj instanceof ApiServerException) {
            DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), ((ApiServerException) obj).getErrorMsg()).show();
            return;
        }
        if (obj instanceof Exception) {
            DmtToast.makeNegativeToast(getContext(), getContext().getResources().getString(R.string.__res_0x7f11622c)).show();
            return;
        }
        if ((obj instanceof PromoteProgramResponse) && i == 1 && ((PromoteProgramResponse) obj).isConfirmedSuccess()) {
            dismiss();
            if (C818790VxS.LIZ == null) {
                C818790VxS.LIZ = KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "aweme-promote-dialog", 0);
            }
            SharedPreferences.Editor editorEdit = C818790VxS.LIZ.edit();
            editorEdit.putBoolean("joined", true);
            editorEdit.apply();
        }
    }

    private void init(Activity activity, String str) {
        this.mContext = activity;
        this.mShowPosition = str;
        setCancelable(false);
        EventBus eventBus = EventBus.getDefault();
        if (!eventBus.isRegistered(this)) {
            eventBus.register(this);
        }
        create(activity);
    }

    public PromoteProgramDialog(Activity activity, String str) {
        super((Context) activity, R.style.__res_0x7f120946, false, true);
        this.mStrRegular = activity.getString(R.string.__res_0x7f117141);
        init(activity, str);
    }

    public PromoteProgramDialog(Activity activity, String str, int i) {
        super(activity, R.style.__res_0x7f120946, false, true, true);
        this.mStrRegular = activity.getString(R.string.__res_0x7f117141);
        init(activity, str);
    }
}
