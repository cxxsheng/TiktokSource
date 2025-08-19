package com.ss.android.ugc.aweme.im.sdk.safe;

import X.C1254790ieI;
import X.C15LB;
import X.C1740710vI2;
import X.C1754050vdY;
import X.C1849320y7D;
import X.C1865307Ce;
import X.C1866710yZG;
import X.C2252511CzG;
import X.C2252541CzJ;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS73S0100000_36;
import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog;
import com.ss.android.ugc.aweme.im.sdk.safe.UnderAgeSafeTipsDialog;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class UnderAgeSafeTipsDialog extends BaseBottomShareDialog {
    public final Function0<Unit> callBack;
    public String chatType;
    public String clickActionType;
    public DmtTextView confirmBtn;
    public String conversationId;
    public CountDownTimer countDownTimer;
    public SmartImageView coverIv;
    public DmtTextView descriptionTv;
    public IMUser fromUser;
    public final long interval;
    public boolean isCountDown;
    public final C15LB option;
    public DmtTextView reportTv;
    public Integer sessionChatType;
    public DmtTextView titleTv;
    public String toUserId;

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public int getContentResId() {
        return R.layout.__res_0x7f0d17b0;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public final String getChatType() {
        return this.chatType;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final IMUser getFromUser() {
        return this.fromUser;
    }

    public final C15LB getOption() {
        return this.option;
    }

    public final Integer getSessionChatType() {
        return this.sessionChatType;
    }

    public final String getToUserId() {
        return this.toUserId;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        CountDownTimer countDownTimer = this.countDownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        CountDownTimer countDownTimer = this.countDownTimer;
        if (countDownTimer != null) {
            countDownTimer.pause();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        CountDownTimer countDownTimer = this.countDownTimer;
        if (countDownTimer != null) {
            countDownTimer.resume();
        }
    }

    public final String getPopupType() {
        int iLJI = this.option.LJI();
        if (iLJI != 1) {
            if (iLJI != 2) {
                if (iLJI != 3) {
                    if (iLJI != 5) {
                        return "";
                    }
                    return "5";
                }
                return "sensitive_item";
            }
            return "strange";
        }
        return "safety_education";
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (this.isCountDown) {
            return;
        }
        super.dismiss();
        Function0<Unit> function0 = this.callBack;
        if (function0 != null) {
            function0.invoke();
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("chat_type", this.chatType);
        c1849320y7D.LJJIFFI("conversation_id", this.conversationId);
        c1849320y7D.LJJIFFI("to_user_id", this.toUserId);
        c1849320y7D.LJJIFFI("popup_type", getPopupType());
        c1849320y7D.LJJIFFI("account_type", this.clickActionType);
        C1866710yZG.LJFF("teen_safety_popup_close", c1849320y7D.builder());
        this.clickActionType = "click_blank";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public void initView() {
        super.initView();
        BottomSheetBehavior.from(getBottomSheetView()).setState(3);
        this.coverIv = (SmartImageView) findViewById(R.id.fca);
        this.titleTv = (DmtTextView) findViewById(R.id.vz6);
        this.descriptionTv = (DmtTextView) findViewById(R.id.fxk);
        this.reportTv = (DmtTextView) findViewById(R.id.v3a);
        this.confirmBtn = (DmtTextView) findViewById(R.id.c_b);
        initData();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_safe_UnderAgeSafeTipsDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        if (this.option.LJI() == 3 || this.option.LJ() == 0) {
            C1754050vdY.LJ().LJLZ(this.option.LJI());
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("chat_type", this.chatType);
        c1849320y7D.LJJIFFI("conversation_id", this.conversationId);
        c1849320y7D.LJJIFFI("to_user_id", this.toUserId);
        c1849320y7D.LJJIFFI("popup_type", getPopupType());
        C1866710yZG.LJFF("teen_safety_popup_show", c1849320y7D.builder());
    }

    private final void initData() {
        C15LB c15lb = this.option;
        SmartImageView smartImageView = this.coverIv;
        if (smartImageView != null) {
            smartImageView.setVisibility(8);
        }
        if (!TextUtils.isEmpty(c15lb.LIZLLL())) {
            SmartImageView smartImageView2 = this.coverIv;
            if (smartImageView2 != null) {
                smartImageView2.setVisibility(0);
            }
            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
            builderNewBuilder.cornersRadius(UIUtils.dip2Px(C1740710vI2.LIZJ(), 8.0f));
            CircleOptions circleOptionsBuild = builderNewBuilder.build();
            String strLIZLLL = c15lb.LIZLLL();
            Intrinsics.checkNotNull(strLIZLLL);
            LightenImageRequestBuilder lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_im_LightenLancet_load(strLIZLLL);
            lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.into(this.coverIv);
            lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.circle(circleOptionsBuild);
            lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.display();
        }
        if (TextUtils.isEmpty(c15lb.LJFF())) {
            DmtTextView dmtTextView = this.titleTv;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(8);
            }
        } else {
            DmtTextView dmtTextView2 = this.titleTv;
            if (dmtTextView2 != null) {
                dmtTextView2.setVisibility(0);
            }
            DmtTextView dmtTextView3 = this.titleTv;
            if (dmtTextView3 != null) {
                dmtTextView3.setText(c15lb.LJFF());
            }
        }
        if (TextUtils.isEmpty(c15lb.LIZJ())) {
            DmtTextView dmtTextView4 = this.descriptionTv;
            if (dmtTextView4 != null) {
                dmtTextView4.setVisibility(8);
            }
        } else {
            DmtTextView dmtTextView5 = this.descriptionTv;
            if (dmtTextView5 != null) {
                dmtTextView5.setVisibility(0);
            }
            DmtTextView dmtTextView6 = this.descriptionTv;
            if (dmtTextView6 != null) {
                dmtTextView6.setText(c15lb.LIZJ());
            }
        }
        if (c15lb.LIZ()) {
            DmtTextView dmtTextView7 = this.reportTv;
            if (dmtTextView7 != null) {
                dmtTextView7.setVisibility(0);
            }
        } else {
            DmtTextView dmtTextView8 = this.reportTv;
            if (dmtTextView8 != null) {
                dmtTextView8.setVisibility(8);
            }
        }
        if (c15lb.LJ() > 0) {
            startCountDown(c15lb.LJ(), c15lb.LIZIZ());
        }
        DmtTextView dmtTextView9 = this.confirmBtn;
        if (dmtTextView9 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView9, new ACListenerS40S0100000_2(this, 2896));
        }
        DmtTextView dmtTextView10 = this.reportTv;
        if (dmtTextView10 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView10, new ACListenerS73S0100000_36(this, 54));
        }
    }

    public final void setChatType(String str) {
        this.chatType = str;
    }

    public final void setConversationId(String str) {
        this.conversationId = str;
    }

    public final void setFromUser(IMUser iMUser) {
        this.fromUser = iMUser;
    }

    public final void setSessionChatType(Integer num) {
        this.sessionChatType = num;
    }

    public final void setToUserId(String str) {
        this.toUserId = str;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_safe_UnderAgeSafeTipsDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BaseBottomShareDialog baseBottomShareDialog) {
        super.show();
        DialogLancet.injectIfEnable(baseBottomShareDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_safe_UnderAgeSafeTipsDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BaseBottomShareDialog baseBottomShareDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_safe_UnderAgeSafeTipsDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(baseBottomShareDialog);
        C1254790ieI.LIZ(baseBottomShareDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_safe_UnderAgeSafeTipsDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BaseBottomShareDialog baseBottomShareDialog) {
        Intrinsics.checkNotNull(baseBottomShareDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(baseBottomShareDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(baseBottomShareDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_safe_UnderAgeSafeTipsDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(baseBottomShareDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_safe_UnderAgeSafeTipsDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BaseBottomShareDialog baseBottomShareDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_safe_UnderAgeSafeTipsDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseBottomShareDialog);
        } else {
            ModalEventMonitor.record(3, baseBottomShareDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_safe_UnderAgeSafeTipsDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseBottomShareDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_safe_UnderAgeSafeTipsDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BaseBottomShareDialog baseBottomShareDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_safe_UnderAgeSafeTipsDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(baseBottomShareDialog);
        if (baseBottomShareDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((baseBottomShareDialog instanceof BottomSheetDialog) || (baseBottomShareDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (baseBottomShareDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(baseBottomShareDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(baseBottomShareDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_safe_UnderAgeSafeTipsDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BaseBottomShareDialog baseBottomShareDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_safe_UnderAgeSafeTipsDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(baseBottomShareDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((baseBottomShareDialog instanceof Dialog) && baseBottomShareDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(baseBottomShareDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (baseBottomShareDialog instanceof Dialog) && baseBottomShareDialog != null) {
                c2252541CzJ.LJIIIIZZ(baseBottomShareDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (baseBottomShareDialog instanceof Dialog) && baseBottomShareDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(baseBottomShareDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (baseBottomShareDialog instanceof Dialog) && baseBottomShareDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(baseBottomShareDialog));
        }
    }

    private final void startCountDown(final int i, final String str) {
        this.isCountDown = true;
        DmtTextView dmtTextView = this.confirmBtn;
        if (dmtTextView != null) {
            dmtTextView.setEnabled(false);
        }
        CountDownTimer countDownTimer = new CountDownTimer(this.interval * i, this.interval, new CountDownTimer.CountDownTimerListener() { // from class: X.0yFc
            @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
            public final void onStart() {
                UnderAgeSafeTipsDialog underAgeSafeTipsDialog = this.a;
                DmtTextView dmtTextView2 = underAgeSafeTipsDialog.confirmBtn;
                if (dmtTextView2 != null) {
                    dmtTextView2.setText(underAgeSafeTipsDialog.getContext().getString(R.string.__res_0x7f11b4d5, str, Integer.valueOf(i)));
                }
            }

            @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
            public final void onFinish() {
                UnderAgeSafeTipsDialog underAgeSafeTipsDialog = this.a;
                underAgeSafeTipsDialog.isCountDown = false;
                DmtTextView dmtTextView2 = underAgeSafeTipsDialog.confirmBtn;
                if (dmtTextView2 != null) {
                    dmtTextView2.setEnabled(true);
                }
                DmtTextView dmtTextView3 = this.a.confirmBtn;
                if (dmtTextView3 != null) {
                    dmtTextView3.setText(str);
                }
                if (this.a.getOption().LJI() == 5) {
                    C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                    int iLJI = this.a.getOption().LJI();
                    Keva keva = c1754050vdYLJ.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("key_old_man_dialog_show_type_");
                    sb.append(iLJI);
                    keva.storeLong(StringBuilderCache.release(sb), System.currentTimeMillis());
                } else if (this.a.getOption().LJ() > 0 && this.a.getOption().LJI() != 3) {
                    C1754050vdY.LJ().LJLZ(this.a.getOption().LJI());
                }
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("chat_type", this.a.getChatType());
                c1849320y7D.LJJIFFI("conversation_id", this.a.getConversationId());
                c1849320y7D.LJJIFFI("to_user_id", this.a.getToUserId());
                c1849320y7D.LJJIFFI("popup_type", this.a.getPopupType());
                C1866710yZG.LJFF("teen_safety_popup_countdown", c1849320y7D.builder());
            }

            @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
            public final void onTick(long j) {
                UnderAgeSafeTipsDialog underAgeSafeTipsDialog = this.a;
                DmtTextView dmtTextView2 = underAgeSafeTipsDialog.confirmBtn;
                if (dmtTextView2 != null) {
                    dmtTextView2.setText(underAgeSafeTipsDialog.getContext().getString(R.string.__res_0x7f11b4d5, str, Integer.valueOf((int) (j / this.a.interval))));
                }
            }
        });
        this.countDownTimer = countDownTimer;
        countDownTimer.start();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnderAgeSafeTipsDialog(C15LB option, Context context, Function0<Unit> function0) {
        super(context, R.style.__res_0x7f1208c9);
        Intrinsics.checkNotNullParameter(option, "option");
        Intrinsics.checkNotNullParameter(context, "context");
        this.option = option;
        this.callBack = function0;
        this.interval = 1000L;
        this.clickActionType = "click_blank";
    }
}
