package com.ss.android.ugc.aweme.profile.ui;

import X.C0G0D;
import X.C1254790ieI;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.router.SmartRouter;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.PublishLinkContent;
import com.ss.android.ugc.aweme.profile.model.PublishRemindInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class PunishInfoBottomSheetDialog extends BottomSheetDialog {
    public final User user;

    public final User getUser() {
        return this.user;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        setContentView(R.layout.__res_0x7f0d2a50);
        INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_PunishInfoBottomSheetDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    private final void initListener() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.c_b), new ACListenerS40S0100000_2(this, 3564));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.c_x_res_0x7f0a19ab), new ACListenerS40S0100000_2(this, 3565));
    }

    private final void initView() {
        String str;
        Integer numValueOf;
        String str2;
        Integer numValueOf2;
        Integer numValueOf3;
        PublishRemindInfo publishRemindInfo = this.user.publishRemindInfo;
        if (publishRemindInfo != null) {
            Intrinsics.checkNotNull(publishRemindInfo);
            if (publishRemindInfo.isPunish) {
                PublishRemindInfo publishRemindInfo2 = this.user.publishRemindInfo;
                Intrinsics.checkNotNull(publishRemindInfo2);
                if (publishRemindInfo2.banType == 2) {
                    TextView textView = (TextView) findViewById(R.id.title);
                    PublishRemindInfo publishRemindInfo3 = this.user.publishRemindInfo;
                    Intrinsics.checkNotNull(publishRemindInfo3);
                    textView.setText(publishRemindInfo3.punishTitle);
                    TextView textView2 = (TextView) findViewById(R.id.content);
                    PublishRemindInfo publishRemindInfo4 = this.user.publishRemindInfo;
                    Intrinsics.checkNotNull(publishRemindInfo4);
                    PublishLinkContent publishLinkContent = publishRemindInfo4.punishContent;
                    Integer numValueOf4 = null;
                    if (publishLinkContent != null) {
                        str = publishLinkContent.content;
                    } else {
                        str = null;
                    }
                    textView2.setText(str);
                    PublishRemindInfo publishRemindInfo5 = this.user.publishRemindInfo;
                    Intrinsics.checkNotNull(publishRemindInfo5);
                    PublishLinkContent publishLinkContent2 = publishRemindInfo5.punishContent;
                    if (publishLinkContent2 != null) {
                        numValueOf = Integer.valueOf(publishLinkContent2.linkIndex);
                    } else {
                        numValueOf = null;
                    }
                    if (C0G0D.LJI(numValueOf) >= 0) {
                        ClickableSpan clickableSpan = new ClickableSpan() { // from class: X.0Bvr
                            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                            public final void updateDrawState(TextPaint ds) {
                                Intrinsics.checkNotNullParameter(ds, "ds");
                                ds.setUnderlineText(false);
                                ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.getContext(), R.color.__res_0x7f0601f4));
                            }

                            @Override // android.text.style.ClickableSpan
                            public final void onClick(View widget) {
                                String str3;
                                Intrinsics.checkNotNullParameter(widget, "widget");
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("user_id", AccountProxyService.userService().getCurUserId());
                                eventMapBuilderNewBuilder.appendParam("to_user_id", this.a.getUser().getUid());
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("punish_pub_info_pop_rule_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.PunishInfoBottomSheetDialog", "com.ss.android.ugc.aweme.profile.ui.PunishInfoBottomSheetDialog$initView$clickSpan$1", "onClick", "(Landroid/view/View;)V", "0");
                                Context context = this.a.getContext();
                                PublishRemindInfo publishRemindInfo6 = this.a.getUser().publishRemindInfo;
                                Intrinsics.checkNotNull(publishRemindInfo6);
                                PublishLinkContent publishLinkContent3 = publishRemindInfo6.punishContent;
                                if (publishLinkContent3 != null) {
                                    str3 = publishLinkContent3.linkUrl;
                                } else {
                                    str3 = null;
                                }
                                SmartRouter.buildRoute(context, str3).open();
                                this.a.dismiss();
                            }
                        };
                        PublishRemindInfo publishRemindInfo6 = this.user.publishRemindInfo;
                        Intrinsics.checkNotNull(publishRemindInfo6);
                        PublishLinkContent publishLinkContent3 = publishRemindInfo6.punishContent;
                        if (publishLinkContent3 != null) {
                            str2 = publishLinkContent3.content;
                        } else {
                            str2 = null;
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
                        PublishRemindInfo publishRemindInfo7 = this.user.publishRemindInfo;
                        Intrinsics.checkNotNull(publishRemindInfo7);
                        PublishLinkContent publishLinkContent4 = publishRemindInfo7.punishContent;
                        if (publishLinkContent4 != null) {
                            numValueOf2 = Integer.valueOf(publishLinkContent4.linkIndex);
                        } else {
                            numValueOf2 = null;
                        }
                        int iLJI = C0G0D.LJI(numValueOf2);
                        PublishRemindInfo publishRemindInfo8 = this.user.publishRemindInfo;
                        Intrinsics.checkNotNull(publishRemindInfo8);
                        PublishLinkContent publishLinkContent5 = publishRemindInfo8.punishContent;
                        if (publishLinkContent5 != null) {
                            numValueOf3 = Integer.valueOf(publishLinkContent5.linkIndex);
                        } else {
                            numValueOf3 = null;
                        }
                        int iLJI2 = C0G0D.LJI(numValueOf3);
                        PublishRemindInfo publishRemindInfo9 = this.user.publishRemindInfo;
                        Intrinsics.checkNotNull(publishRemindInfo9);
                        PublishLinkContent publishLinkContent6 = publishRemindInfo9.punishContent;
                        if (publishLinkContent6 != null) {
                            numValueOf4 = Integer.valueOf(publishLinkContent6.linkLength);
                        }
                        spannableStringBuilder.setSpan(clickableSpan, iLJI, iLJI2 + C0G0D.LJI(numValueOf4), 17);
                        ((TextView) findViewById(R.id.content)).setText(spannableStringBuilder);
                        ((TextView) findViewById(R.id.content)).setMovementMethod(LinkMovementMethod.getInstance());
                        return;
                    }
                    return;
                }
            }
        }
        dismiss();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_PunishInfoBottomSheetDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        super.show();
        DialogLancet.injectIfEnable(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_PunishInfoBottomSheetDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_PunishInfoBottomSheetDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog);
        C1254790ieI.LIZ(bottomSheetDialog);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        initListener();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_PunishInfoBottomSheetDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BottomSheetDialog bottomSheetDialog) {
        Intrinsics.checkNotNull(bottomSheetDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_PunishInfoBottomSheetDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_PunishInfoBottomSheetDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BottomSheetDialog bottomSheetDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_PunishInfoBottomSheetDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        } else {
            ModalEventMonitor.record(3, bottomSheetDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_PunishInfoBottomSheetDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_PunishInfoBottomSheetDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_PunishInfoBottomSheetDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(bottomSheetDialog);
        if (bottomSheetDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((bottomSheetDialog instanceof BottomSheetDialog) || (bottomSheetDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (bottomSheetDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(bottomSheetDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_PunishInfoBottomSheetDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_PunishInfoBottomSheetDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bottomSheetDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(bottomSheetDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
                c2252541CzJ.LJIIIIZZ(bottomSheetDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(bottomSheetDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(bottomSheetDialog));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PunishInfoBottomSheetDialog(Context context, User user) {
        super(context, R.style.__res_0x7f120a3a);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(user, "user");
        this.user = user;
    }
}
