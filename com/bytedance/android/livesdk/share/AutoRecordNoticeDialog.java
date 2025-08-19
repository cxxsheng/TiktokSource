package com.bytedance.android.livesdk.share;

import X.C0XNL;
import X.C1254790ieI;
import X.C1621630sBy;
import X.C1640406Nr;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C289910BHu;
import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.CompoundButton;
import android.widget.TextView;
import android.widget.ToggleButton;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.LiveCoinConfigUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class AutoRecordNoticeDialog extends AppCompatDialog implements View.OnClickListener {
    public static final C1640406Nr Companion = new Object() { // from class: X.06Nr
    };
    public TextView mContentText;
    public Context mContext;
    public View mDivider;
    public View mRootView;
    public ToggleButton mToggle;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_livesdk_share_AutoRecordNoticeDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_android_livesdk_share_AutoRecordNoticeDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.copyFrom(window.getAttributes());
            layoutParams.width = C1621630sBy.LIZJ(280.0f);
            layoutParams.height = -2;
            window.setAttributes(layoutParams);
            View view = this.mDivider;
            if (view != null) {
                LayoutParamExtensionsKt.LJIILL(view, C1621630sBy.LIZJ(280.0f));
            }
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_share_AutoRecordNoticeDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(AppCompatDialog appCompatDialog) {
        super.show();
        DialogLancet.injectIfEnable(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_share_AutoRecordNoticeDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_share_AutoRecordNoticeDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(appCompatDialog);
        C1254790ieI.LIZ(appCompatDialog);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AutoRecordNoticeDialog(Context context) {
        this(context, R.style.__res_0x7f120bfa);
        Intrinsics.checkNotNullParameter(context, "context");
        init(context);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_share_AutoRecordNoticeDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(AppCompatDialog appCompatDialog) {
        Intrinsics.checkNotNull(appCompatDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(appCompatDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(appCompatDialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_share_AutoRecordNoticeDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_share_AutoRecordNoticeDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(AppCompatDialog appCompatDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_share_AutoRecordNoticeDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        } else {
            ModalEventMonitor.record(3, appCompatDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_share_AutoRecordNoticeDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_share_AutoRecordNoticeDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(AppCompatDialog appCompatDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_share_AutoRecordNoticeDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(appCompatDialog);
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

    private final void setOnClick(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pt_);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cjz);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, this);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cnd);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, this);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_share_AutoRecordNoticeDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_share_AutoRecordNoticeDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(appCompatDialog);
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

    public void com_bytedance_android_livesdk_share_AutoRecordNoticeDialog__onClick$___twin___(View view) {
        Integer numValueOf;
        boolean z;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
            if (numValueOf.intValue() == R.id.pt_) {
                ToggleButton toggleButton = this.mToggle;
                boolean z2 = false;
                if (toggleButton != null) {
                    if (toggleButton.isChecked()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    toggleButton.setChecked(!z);
                }
                PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_CAN_SHOW_AUTO_RECORD_NOTICE;
                ToggleButton toggleButton2 = this.mToggle;
                if (toggleButton2 != null && toggleButton2.isChecked()) {
                    z2 = true;
                }
                Boolean boolValueOf = Boolean.valueOf(!z2);
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, boolValueOf);
                return;
            }
            if (numValueOf.intValue() == R.id.cjz) {
                PluginProperty<Boolean> pluginProperty2 = LivePluginProperties.LIVE_CAN_AUTO_RECORD;
                Boolean bool = Boolean.FALSE;
                pluginProperty2.getClass();
                C289910BHu.LJ(pluginProperty2, bool);
                dismiss();
                return;
            }
            if (numValueOf.intValue() != R.id.cnd) {
                return;
            }
            PluginProperty<Boolean> pluginProperty3 = LivePluginProperties.LIVE_CAN_AUTO_RECORD;
            Boolean bool2 = Boolean.TRUE;
            pluginProperty3.getClass();
            C289910BHu.LJ(pluginProperty3, bool2);
            dismiss();
        }
    }

    private final void init(Context context) {
        this.mContext = context;
        View view = null;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3939, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.mRootView = viewInflate;
        setOnClick(viewInflate);
        View view2 = this.mRootView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view2 = null;
        }
        setContentView(view2);
        View view3 = this.mRootView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view3 = null;
        }
        this.mDivider = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._0xy_res_0x7f0aaf3c);
        View view4 = this.mRootView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view4 = null;
        }
        ToggleButton toggleButton = (ToggleButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.cpv);
        if (toggleButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(toggleButton, new CompoundButton.OnCheckedChangeListener() { // from class: X.07Cn
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_CAN_SHOW_AUTO_RECORD_NOTICE;
                    boolean z2 = true;
                    if (z) {
                        z2 = false;
                    }
                    Boolean boolValueOf = Boolean.valueOf(z2);
                    pluginProperty.getClass();
                    C289910BHu.LJ(pluginProperty, boolValueOf);
                }
            });
        } else {
            toggleButton = null;
        }
        this.mToggle = toggleButton;
        View view5 = this.mRootView;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
        } else {
            view = view5;
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_content);
        this.mContentText = textView;
        if (textView != null) {
            textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11ad10, LiveCoinConfigUtils.INSTANCE.getCurrency()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoRecordNoticeDialog(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        init(context);
    }

    public static void com_bytedance_android_livesdk_share_AutoRecordNoticeDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AutoRecordNoticeDialog autoRecordNoticeDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_livesdk_share_AutoRecordNoticeDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(autoRecordNoticeDialog, view);
        } else {
            OperateMonitor.onClick(view, autoRecordNoticeDialog.getClass().getName());
            com_bytedance_android_livesdk_share_AutoRecordNoticeDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(autoRecordNoticeDialog, view);
        }
    }

    public static void com_bytedance_android_livesdk_share_AutoRecordNoticeDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AutoRecordNoticeDialog autoRecordNoticeDialog, View view) {
        String simpleName;
        autoRecordNoticeDialog.com_bytedance_android_livesdk_share_AutoRecordNoticeDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(autoRecordNoticeDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.sha.AutoRecordNoticeDialog", "com_bytedance_android_livesdk_share_AutoRecordNoticeDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
