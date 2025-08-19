package com.ss.android.ugc.vcd.guide;

import X.C01YK;
import X.C0VJQ;
import X.C0X1W;
import X.C0XNL;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1362860lSb;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C802940VUz;
import X.C808260VgT;
import X.C808340Vgb;
import X.C808420Vgj;
import X.C808490Vgq;
import X.C818860VxZ;
import X.InterfaceC808540Vgv;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Spannable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.ui.MaxHeightScrollView;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.vcd.DmtLoadingDialog;
import com.ss.android.ugc.vcd.IVcdApi;
import com.ss.android.ugc.vcd.VcdCallbackManager;
import com.ss.android.ugc.vcd.guide.VcdRelationDialog;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS144S1100000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class VcdRelationDialog extends Dialog implements DialogInterface.OnShowListener, View.OnClickListener {
    public static final C808340Vgb Companion = new Object() { // from class: X.0Vgb
    };
    public static boolean SHOWING;
    public final Activity activity;
    public final C808420Vgj customData;
    public final Lazy defaultData$delegate;
    public C01YK[] finalAgreementText;
    public String finalDialogText;
    public String finalDialogTitle;
    public final Lazy isHotsoonUser$delegate;
    public final Lazy loadingDialog$delegate;
    public final Lazy vcdApi$delegate;

    public void com_ss_android_ugc_vcd_guide_VcdRelationDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_vcd_guide_VcdRelationDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_vcd_guide_VcdRelationDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_vcd_guide_VcdRelationDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_vcd_guide_VcdRelationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_vcd_guide_VcdRelationDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_vcd_guide_VcdRelationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_vcd_guide_VcdRelationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final Activity getActivity() {
        return this.activity;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        SHOWING = false;
    }

    private final C808420Vgj getDefaultData() {
        return (C808420Vgj) this.defaultData$delegate.getValue();
    }

    private final IVcdApi getVcdApi() {
        return (IVcdApi) this.vcdApi$delegate.getValue();
    }

    public final DmtLoadingDialog getLoadingDialog() {
        return (DmtLoadingDialog) this.loadingDialog$delegate.getValue();
    }

    public final boolean isHotsoonUser() {
        return ((Boolean) this.isHotsoonUser$delegate.getValue()).booleanValue();
    }

    public final void setupScrollCover() {
        ViewUtils.LIZ(findViewById(R.id._3_n_res_0x7f0ac473), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0Vgy
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                if (((MaxHeightScrollView) this.a.findViewById(R.id._3_n_res_0x7f0ac473)).LIZ()) {
                    ViewTreeObserver viewTreeObserver = this.a.findViewById(R.id._3_n_res_0x7f0ac473).getViewTreeObserver();
                    final VcdRelationDialog vcdRelationDialog = this.a;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(viewTreeObserver, new ViewTreeObserver.OnScrollChangedListener() { // from class: X.0Vh0
                        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                        public final void onScrollChanged() {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                            ViewGroup viewGroup = (ViewGroup) vcdRelationDialog.findViewById(R.id._3_n_res_0x7f0ac473);
                            if (viewGroup != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0)) != null) {
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom() == vcdRelationDialog.findViewById(R.id._3_n_res_0x7f0ac473).getHeight() + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(vcdRelationDialog.findViewById(R.id._3_n_res_0x7f0ac473))) {
                                    if (vcdRelationDialog.findViewById(R.id._3_m_res_0x7f0ac472).getVisibility() != 8) {
                                        vcdRelationDialog.findViewById(R.id._3_m_res_0x7f0ac472).setVisibility(8);
                                    }
                                } else {
                                    if (vcdRelationDialog.findViewById(R.id._3_m_res_0x7f0ac472).getVisibility() == 0) {
                                        return;
                                    }
                                    vcdRelationDialog.findViewById(R.id._3_m_res_0x7f0ac472).setVisibility(0);
                                }
                            }
                        }
                    });
                    return;
                }
                this.a.findViewById(R.id._3_m_res_0x7f0ac472).setVisibility(8);
            }
        });
    }

    @Override // android.app.Dialog
    public void show() {
        if (!validateData()) {
            VcdCallbackManager.LIZIZ(-2, "Can't show relation popup, it must have both title and text");
        } else {
            setOnShowListener(this);
            INVOKESPECIAL_com_ss_android_ugc_vcd_guide_VcdRelationDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        }
    }

    private final void setupAgreementView() {
        boolean z;
        if (!C808260VgT.LIZLLL(this.finalAgreementText)) {
            findViewById(R.id._3_j_res_0x7f0ac46f).setVisibility(8);
            return;
        }
        C802940VUz c802940VUz = new C802940VUz();
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.activity, R.color.__res_0x7f06093c);
        C01YK[] c01ykArr = this.finalAgreementText;
        if (c01ykArr != null) {
            int length = c01ykArr.length;
            int i = 0;
            int i2 = 0;
            while (i2 < length) {
                C01YK c01yk = c01ykArr[i2];
                int i3 = i + 1;
                String strLIZIZ = c01yk.LIZIZ();
                if (strLIZIZ != null && strLIZIZ.length() != 0) {
                    if (i > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (c01yk.LIZ() != null) {
                        String strLIZJ = C808260VgT.LIZJ(c01yk.LIZ());
                        c802940VUz.LIZ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, c01yk.LIZIZ(), strLIZJ, new ALambdaS144S1100000_19(this, strLIZJ, 30), z);
                    } else {
                        c802940VUz.LIZIZ(c01yk.LIZIZ(), null, z);
                    }
                }
                i2++;
                i = i3;
            }
        }
        Spannable spannableLIZJ = c802940VUz.LIZJ();
        findViewById(R.id._3_j_res_0x7f0ac46f).setVisibility(0);
        C0VJQ.LIZ(spannableLIZJ, (TextView) findViewById(R.id._3_j_res_0x7f0ac46f));
    }

    private final void setupViews() {
        ((TextView) findViewById(R.id._3_p_res_0x7f0ac475)).setText(this.finalDialogTitle);
        ((TextView) findViewById(R.id._3_o_res_0x7f0ac474)).setText(this.finalDialogText);
        ((TextView) findViewById(R.id._3_k_res_0x7f0ac470)).setText(getContext().getString(R.string.__res_0x7f111e66));
        ((TextView) findViewById(R.id._3_l_res_0x7f0ac471)).setText(getContext().getString(R.string.__res_0x7f11637d));
        ViewUtils.LIZ(findViewById(R.id._3_n_res_0x7f0ac473), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0Vga
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.a.setupScrollCover();
            }
        });
        setupAgreementView();
        C1362860lSb.LIZJ(findViewById(R.id._3_k_res_0x7f0ac470));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id._3_k_res_0x7f0ac470), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id._3_l_res_0x7f0ac471), this);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean validateData() {
        /*
            r3 = this;
            X.0Vgj r0 = r3.customData
            r2 = 0
            if (r0 == 0) goto L84
            java.lang.String r0 = r0.LJFF()
        L9:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L77
            X.0Vgj r0 = r3.customData
            if (r0 == 0) goto L82
            java.lang.String r0 = r0.LJFF()
        L17:
            r3.finalDialogTitle = r0
            X.0Vgj r0 = r3.customData
            if (r0 == 0) goto L75
            java.lang.String r0 = r0.LJ()
        L21:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L68
            X.0Vgj r0 = r3.customData
            if (r0 == 0) goto L73
            java.lang.String r0 = r0.LJ()
        L2f:
            r3.finalDialogText = r0
            X.0Vgj r0 = r3.customData
            r1 = 0
            if (r0 == 0) goto L5d
            X.01YK[] r0 = r0.LIZ()
            if (r0 == 0) goto L5d
            int r0 = r0.length
            if (r0 == 0) goto L5d
            X.0Vgj r0 = r3.customData
            X.01YK[] r2 = r0.LIZ()
        L45:
            r3.finalAgreementText = r2
            java.lang.String r0 = r3.finalDialogTitle
            if (r0 == 0) goto L5c
            int r0 = r0.length()
            if (r0 <= 0) goto L5c
            java.lang.String r0 = r3.finalDialogText
            if (r0 == 0) goto L5c
            int r0 = r0.length()
            if (r0 <= 0) goto L5c
            r1 = 1
        L5c:
            return r1
        L5d:
            X.0Vgj r0 = r3.getDefaultData()
            if (r0 == 0) goto L45
            X.01YK[] r2 = r0.LIZ()
            goto L45
        L68:
            X.0Vgj r0 = r3.getDefaultData()
            if (r0 == 0) goto L73
            java.lang.String r0 = r0.LJ()
            goto L2f
        L73:
            r0 = r2
            goto L2f
        L75:
            r0 = r2
            goto L21
        L77:
            X.0Vgj r0 = r3.getDefaultData()
            if (r0 == 0) goto L82
            java.lang.String r0 = r0.LJFF()
            goto L17
        L82:
            r0 = r2
            goto L17
        L84:
            r0 = r2
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.vcd.guide.VcdRelationDialog.validateData():boolean");
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_vcd_guide_VcdRelationDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_vcd_guide_VcdRelationDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_vcd_guide_VcdRelationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(VcdRelationDialog vcdRelationDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(vcdRelationDialog, false);
        }
        vcdRelationDialog.com_ss_android_ugc_vcd_guide_VcdRelationDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_vcd_guide_VcdRelationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(VcdRelationDialog vcdRelationDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(vcdRelationDialog, true);
        }
        vcdRelationDialog.com_ss_android_ugc_vcd_guide_VcdRelationDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_vcd_guide_VcdRelationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(VcdRelationDialog vcdRelationDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(vcdRelationDialog, false);
        }
        vcdRelationDialog.com_ss_android_ugc_vcd_guide_VcdRelationDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_vcd_guide_VcdRelationDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_vcd_guide_VcdRelationDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_vcd_guide_VcdRelationDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_vcd_guide_VcdRelationDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_vcd_guide_VcdRelationDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_vcd_guide_VcdRelationDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_vcd_guide_VcdRelationDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d4428);
        setCancelable(false);
        setupViews();
        if (isHotsoonUser()) {
            logEvent("vcd_relation_acquire_show");
        } else {
            logEvent("vcd_relation_auth_show");
        }
    }

    @Override // android.content.DialogInterface.OnShowListener
    public void onShow(DialogInterface dialogInterface) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VcdRelationDialog is shown, from: ");
        C808420Vgj c808420Vgj = this.customData;
        if (c808420Vgj != null) {
            str = c808420Vgj.LJII;
        } else {
            str = null;
        }
        sb.append(str);
        StringBuilderCache.release(sb);
        SHOWING = true;
        Integer reportValue = getReportValue(14);
        if (reportValue != null) {
            getVcdApi().reportGuide(reportValue.intValue());
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_vcd_guide_VcdRelationDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_ss_android_ugc_vcd_guide_VcdRelationDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Integer getReportValue(int r4) {
        /*
            r3 = this;
            X.0Vgj r0 = r3.customData
            r2 = 0
            if (r0 == 0) goto L10
            java.lang.String r1 = r0.LJII
            if (r1 == 0) goto L10
            int r0 = r1.hashCode()
            switch(r0) {
                case -1271119582: goto L47;
                case -1006804125: goto L38;
                case -562830579: goto L29;
                case -309425751: goto L11;
                case 1691937916: goto L20;
                default: goto L10;
            }
        L10:
            return r2
        L11:
            java.lang.String r0 = "profile"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L10
            r0 = 1000(0x3e8, float:1.401E-42)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L55
        L20:
            java.lang.String r0 = "homepage_hot"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L41
            return r2
        L29:
            java.lang.String r0 = "personal_homepage"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L10
            r0 = 3000(0xbb8, float:4.204E-42)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L55
        L38:
            java.lang.String r0 = "others"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L41
            return r2
        L41:
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L55
        L47:
            java.lang.String r0 = "homepage_follow"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L10
            r0 = 2000(0x7d0, float:2.803E-42)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L55:
            if (r0 == 0) goto L10
            int r0 = r0.intValue()
            int r4 = r4 + r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.vcd.guide.VcdRelationDialog.getReportValue(int):java.lang.Integer");
    }

    public void com_ss_android_ugc_vcd_guide_VcdRelationDialog__onClick$___twin___(View view) {
        Integer numValueOf;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
            if (numValueOf.intValue() == R.id._3_k_res_0x7f0ac470) {
                if (NoDoubleClickUtils.isDoubleClick(view)) {
                    return;
                }
                C0X1W.LIZJ(getLoadingDialog());
                if (isHotsoonUser()) {
                    logEvent("vcd_relation_acquire_confirm");
                } else {
                    logEvent("vcd_relation_auth_confirm");
                }
                IVcdApi vcdApi = getVcdApi();
                IVcdApi.LIZ.getClass();
                vcdApi.LJFF(new InterfaceC808540Vgv() { // from class: X.0VgZ
                    @Override // X.InterfaceC808540Vgv
                    public final void onSuccess() {
                        C0X1W.LIZ(this.LIZ.getLoadingDialog());
                        DmtToast.makePositiveToast(this.LIZ.getActivity(), R.string.__res_0x7f1150d1).show();
                        C0X1W.LIZ(this.LIZ);
                        EventBusWrapper.post(new C808350Vgc(true));
                        if (this.LIZ.isHotsoonUser()) {
                            this.LIZ.logEvent("vcd_relation_acquire_success");
                        } else {
                            this.LIZ.logEvent("vcd_relation_auth_success");
                        }
                    }

                    @Override // X.InterfaceC808540Vgv
                    public final void onFailed(int i, String str) {
                        C0X1W.LIZ(this.LIZ.getLoadingDialog());
                        DmtToast.makeNegativeToast(this.LIZ.getActivity(), R.string.__res_0x7f115f24).show();
                    }
                }, "", C808490Vgq.LIZJ, false);
                return;
            }
            if (numValueOf.intValue() == R.id._3_l_res_0x7f0ac471) {
                C0X1W.LIZ(this);
                Integer reportValue = getReportValue(16);
                if (reportValue != null) {
                    getVcdApi().reportGuide(reportValue.intValue());
                }
                VcdCallbackManager.LIZ();
            }
        }
    }

    public final void logEvent(String str) {
        String str2;
        C808420Vgj c808420Vgj = this.customData;
        if (c808420Vgj != null && (str2 = c808420Vgj.LJII) != null) {
            String str3 = "homepage_hot";
            switch (str2.hashCode()) {
                case -1006804125:
                    if (!str2.equals("others")) {
                        return;
                    }
                    break;
                case -562830579:
                    if (!str2.equals("personal_homepage")) {
                        return;
                    }
                    str3 = "homepage_follow";
                    break;
                case -309425751:
                    if (str2.equals("profile")) {
                        str3 = "personal_homepage";
                        break;
                    } else {
                        return;
                    }
                case 3322092:
                    if (!str2.equals("live") || !StringUtilsKt.isNonNullOrEmpty(this.customData.LJIIIIZZ) || (str3 = this.customData.LJIIIIZZ) == null) {
                        return;
                    }
                    break;
                case 1691937916:
                    if (!str2.equals("homepage_hot")) {
                        return;
                    }
                    break;
                default:
                    return;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", str3);
            TrackerAttributionWrapper.LIZJ(str, "com.ss.android.ugc.vcd.guide.VcdRelationDialog", "com.ss.android.ugc.vcd.guide.VcdRelationDialog", "logEvent", "(Ljava/lang/String;)V", "0", eventMapBuilderNewBuilder.builder());
        }
    }

    public static void com_ss_android_ugc_vcd_guide_VcdRelationDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(VcdRelationDialog vcdRelationDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_vcd_guide_VcdRelationDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(vcdRelationDialog, view);
        } else {
            OperateMonitor.onClick(view, vcdRelationDialog.getClass().getName());
            com_ss_android_ugc_vcd_guide_VcdRelationDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(vcdRelationDialog, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VcdRelationDialog(Activity activity, C808420Vgj c808420Vgj) {
        super(activity, R.style.__res_0x7f120cd3);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.customData = c808420Vgj;
        this.loadingDialog$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 606));
        this.defaultData$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(984));
        this.finalDialogTitle = "";
        this.finalDialogText = "";
        this.vcdApi$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(368));
        this.isHotsoonUser$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(985));
    }

    public static void com_ss_android_ugc_vcd_guide_VcdRelationDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(VcdRelationDialog vcdRelationDialog, View view) {
        String simpleName;
        vcdRelationDialog.com_ss_android_ugc_vcd_guide_VcdRelationDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(vcdRelationDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.vc.gu.VcdRelationDialog", "com_ss_android_ugc_vcd_guide_VcdRelationDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
