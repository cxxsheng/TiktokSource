package com.ss.android.ugc.aweme.discover.commodity.view.dialog;

import X.AnonymousClass0147;
import X.C0XNL;
import X.C1254790ieI;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C817000VuZ;
import X.C817010Vua;
import X.C8398039t;
import X.InterfaceC1992507kW;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.mob.SimilarCommodityMobEvent;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.services.ISettingService;
import com.ss.android.ugc.aweme.setting.services.SettingServiceImpl;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class SimilarCommodityGuideDialog extends AppCompatDialog implements View.OnClickListener {
    public boolean defaultHasPermission;
    public TextView guideTitleContentTV;
    public boolean isShow;
    public View ivCloseBtn;
    public SimpleDraweeView svDialogImage;
    public DuxButton tvCancel;
    public DuxButton tvConfirm;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_discover_commodity_view_dialog_SimilarCommodityGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Activity activity;
        Context context = getContext();
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        if (activity != null && activity.isFinishing()) {
            return;
        }
        this.isShow = false;
        super.dismiss();
    }

    private final void setAuthorizationInfo() {
        String strLIZ;
        this.defaultHasPermission = AnonymousClass0147.LIZ();
        C817010Vua c817010Vua = C817000VuZ.LIZIZ;
        if (c817010Vua == null || (strLIZ = c817010Vua.LIZ()) == null) {
            strLIZ = C817000VuZ.LIZ.LIZ();
        }
        SimpleDraweeView simpleDraweeView = this.svDialogImage;
        if (simpleDraweeView != null) {
            UrlModel urlModel = new UrlModel();
            urlModel.setUri(strLIZ);
            urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(strLIZ));
            FrescoHelper.LIZJ(simpleDraweeView, urlModel);
        }
        if (this.defaultHasPermission) {
            TextView textView = this.guideTitleContentTV;
            if (textView != null) {
                textView.setText(R.string.__res_0x7f11798d);
            }
            DuxButton duxButton = this.tvCancel;
            if (duxButton != null) {
                duxButton.setText(R.string.__res_0x7f117986);
            }
            DuxButton duxButton2 = this.tvConfirm;
            if (duxButton2 != null) {
                duxButton2.setText(R.string.__res_0x7f117987);
                return;
            }
            return;
        }
        TextView textView2 = this.guideTitleContentTV;
        if (textView2 != null) {
            textView2.setText(R.string.__res_0x7f11798e);
        }
        DuxButton duxButton3 = this.tvCancel;
        if (duxButton3 != null) {
            duxButton3.setText(R.string.__res_0x7f117989);
        }
        DuxButton duxButton4 = this.tvConfirm;
        if (duxButton4 == null) {
            return;
        }
        duxButton4.setText(R.string.__res_0x7f117988);
    }

    @Override // android.app.Dialog
    public void show() {
        Activity activity;
        String str;
        Context context = getContext();
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        if ((activity != null && activity.isFinishing()) || this.isShow) {
            return;
        }
        this.isShow = true;
        INVOKESPECIAL_com_ss_android_ugc_aweme_discover_commodity_view_dialog_SimilarCommodityGuideDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        SimilarCommodityMobEvent.AuthorGuideDialogShow authorGuideDialogShow = new SimilarCommodityMobEvent.AuthorGuideDialogShow();
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        authorGuideDialogShow.LJ("EVENT_ORIGIN_FEATURE", "TEMAI", c8398039t);
        if (AnonymousClass0147.LIZ()) {
            str = "open";
        } else {
            str = "close";
        }
        authorGuideDialogShow.LJ("status", str, c8398039t);
        authorGuideDialogShow.post();
    }

    private final void initView() {
        Window window = getWindow();
        if (window != null) {
            window.requestFeature(1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            Intrinsics.checkNotNullExpressionValue(attributes, "getAttributes(...)");
            attributes.width = -1;
            attributes.height = -2;
            attributes.windowAnimations = R.style.__res_0x7f120a8e;
            attributes.gravity = 80;
            window.setAttributes(attributes);
            window.setBackgroundDrawableResource(android.R.color.transparent);
        }
        setContentView(R.layout.__res_0x7f0d31d0);
        this.svDialogImage = (SimpleDraweeView) findViewById(R.id.kbo);
        this.guideTitleContentTV = (TextView) findViewById(R.id.kbu);
        this.tvCancel = (DuxButton) findViewById(R.id.kbq);
        this.tvConfirm = (DuxButton) findViewById(R.id.kbs);
        this.ivCloseBtn = findViewById(R.id.kbn);
        setCanceledOnTouchOutside(true);
        setAuthorizationInfo();
        DuxButton duxButton = this.tvCancel;
        if (duxButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, this);
        }
        DuxButton duxButton2 = this.tvConfirm;
        if (duxButton2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton2, this);
        }
        View view = this.ivCloseBtn;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, this);
        }
    }

    public SimilarCommodityGuideDialog(Context context) {
        super(context);
        initView();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_discover_commodity_view_dialog_SimilarCommodityGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(AppCompatDialog appCompatDialog) {
        super.show();
        DialogLancet.injectIfEnable(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_discover_commodity_view_dialog_SimilarCommodityGuideDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_discover_commodity_view_dialog_SimilarCommodityGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(appCompatDialog);
        C1254790ieI.LIZ(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_discover_commodity_view_dialog_SimilarCommodityGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(AppCompatDialog appCompatDialog) {
        Intrinsics.checkNotNull(appCompatDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(appCompatDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(appCompatDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_discover_commodity_view_dialog_SimilarCommodityGuideDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_discover_commodity_view_dialog_SimilarCommodityGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(AppCompatDialog appCompatDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_discover_commodity_view_dialog_SimilarCommodityGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        } else {
            ModalEventMonitor.record(3, appCompatDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_discover_commodity_view_dialog_SimilarCommodityGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_discover_commodity_view_dialog_SimilarCommodityGuideDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(AppCompatDialog appCompatDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_discover_commodity_view_dialog_SimilarCommodityGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(appCompatDialog);
        if (appCompatDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((appCompatDialog instanceof BottomSheetDialog) || (appCompatDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (appCompatDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(appCompatDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_discover_commodity_view_dialog_SimilarCommodityGuideDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_discover_commodity_view_dialog_SimilarCommodityGuideDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(appCompatDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((appCompatDialog instanceof Dialog) && appCompatDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(appCompatDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (appCompatDialog instanceof Dialog) && appCompatDialog != null) {
                c2252541CzJ.LJIIIIZZ(appCompatDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (appCompatDialog instanceof Dialog) && appCompatDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(appCompatDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (appCompatDialog instanceof Dialog) && appCompatDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(appCompatDialog));
        }
    }

    public void com_ss_android_ugc_aweme_discover_commodity_view_dialog_SimilarCommodityGuideDialog__onClick$___twin___(View view) {
        Integer numValueOf;
        if (view != null) {
            numValueOf = Integer.valueOf(view.getId());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == R.id.kbq) {
                if (this.defaultHasPermission) {
                    ISettingService iSettingServiceLIZ = SettingServiceImpl.LIZ();
                    if (iSettingServiceLIZ != null) {
                        iSettingServiceLIZ.setSimilarCommoditySwitchValue(getContext(), false);
                    }
                    UIUtils.displayToast(getContext(), R.string.__res_0x7f11798b);
                    SimilarCommodityMobEvent.LIZ("close");
                } else {
                    SimilarCommodityMobEvent.LIZ("quit");
                }
                dismiss();
                return;
            }
            if (numValueOf.intValue() == R.id.kbs) {
                if (!this.defaultHasPermission) {
                    ISettingService iSettingServiceLIZ2 = SettingServiceImpl.LIZ();
                    if (iSettingServiceLIZ2 != null) {
                        iSettingServiceLIZ2.setSimilarCommoditySwitchValue(getContext(), true);
                    }
                    UIUtils.displayToast(getContext(), R.string.__res_0x7f11798c);
                    SimilarCommodityMobEvent.LIZ("open");
                } else {
                    SimilarCommodityMobEvent.LIZ("quit");
                }
                dismiss();
                return;
            }
            if (numValueOf.intValue() != R.id.kbn) {
                return;
            }
            SimilarCommodityMobEvent.LIZ("quit");
            dismiss();
        }
    }

    public static void com_ss_android_ugc_aweme_discover_commodity_view_dialog_SimilarCommodityGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(SimilarCommodityGuideDialog similarCommodityGuideDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_discover_commodity_view_dialog_SimilarCommodityGuideDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(similarCommodityGuideDialog, view);
        } else {
            OperateMonitor.onClick(view, similarCommodityGuideDialog.getClass().getName());
            com_ss_android_ugc_aweme_discover_commodity_view_dialog_SimilarCommodityGuideDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(similarCommodityGuideDialog, view);
        }
    }

    public static void com_ss_android_ugc_aweme_discover_commodity_view_dialog_SimilarCommodityGuideDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(SimilarCommodityGuideDialog similarCommodityGuideDialog, View view) {
        String simpleName;
        similarCommodityGuideDialog.com_ss_android_ugc_aweme_discover_commodity_view_dialog_SimilarCommodityGuideDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(similarCommodityGuideDialog.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.v.di.SimilarCommodityGuideDialog", "com_ss_android_ugc_aweme_discover_commodity_view_dialog_SimilarCommodityGuideDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
