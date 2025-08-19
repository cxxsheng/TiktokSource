package com.bytedance.timon.permission.ui;

import X.C05GE;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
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
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PermissionRetainDialog extends Dialog {
    public final String content;
    public final C05GE listener;
    public final String[] permission;
    public final Map<String, String> permissionToNameMap;

    public void com_bytedance_timon_permission_ui_PermissionRetainDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_timon_permission_ui_PermissionRetainDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_timon_permission_ui_PermissionRetainDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_timon_permission_ui_PermissionRetainDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_timon_permission_ui_PermissionRetainDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_timon_permission_ui_PermissionRetainDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_timon_permission_ui_PermissionRetainDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final Map<String, String> getPermissionToNameMap() {
        return this.permissionToNameMap;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        super.onBackPressed();
        this.listener.onDenied();
        dismiss();
    }

    @Override // android.app.Dialog
    public void show() {
        String[] strArr = this.permission;
        if (strArr.length == 1 && Intrinsics.areEqual(strArr[0], "android.permission.READ_MEDIA_VISUAL_USER_SELECTED")) {
            return;
        }
        INVOKESPECIAL_com_bytedance_timon_permission_ui_PermissionRetainDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    public static void INVOKESPECIAL_com_bytedance_timon_permission_ui_PermissionRetainDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_timon_permission_ui_PermissionRetainDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_timon_permission_ui_PermissionRetainDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(PermissionRetainDialog permissionRetainDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(permissionRetainDialog, false);
        }
        permissionRetainDialog.com_bytedance_timon_permission_ui_PermissionRetainDialog__hide$___twin___();
    }

    public static void com_bytedance_timon_permission_ui_PermissionRetainDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(PermissionRetainDialog permissionRetainDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(permissionRetainDialog, true);
        }
        permissionRetainDialog.com_bytedance_timon_permission_ui_PermissionRetainDialog__onStart$___twin___();
    }

    public static void com_bytedance_timon_permission_ui_PermissionRetainDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(PermissionRetainDialog permissionRetainDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(permissionRetainDialog, false);
        }
        permissionRetainDialog.com_bytedance_timon_permission_ui_PermissionRetainDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_bytedance_timon_permission_ui_PermissionRetainDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_timon_permission_ui_PermissionRetainDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_timon_permission_ui_PermissionRetainDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_timon_permission_ui_PermissionRetainDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_timon_permission_ui_PermissionRetainDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_timon_permission_ui_PermissionRetainDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_timon_permission_ui_PermissionRetainDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public static void INVOKESPECIAL_com_bytedance_timon_permission_ui_PermissionRetainDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_timon_permission_ui_PermissionRetainDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d3700);
        setCanceledOnTouchOutside(false);
        Object objFirst = this.permissionToNameMap.get(ArraysKt___ArraysKt.first(this.permission));
        if (objFirst == null) {
            objFirst = ArraysKt___ArraysKt.first(this.permission);
        }
        View viewFindViewById = findViewById(R.id.title);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById, "findViewById<TextView>(R.id.title)");
        ((TextView) viewFindViewById).setText(getContext().getString(R.string.__res_0x7f118ba8, objFirst));
        View viewFindViewById2 = findViewById(R.id.content);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById2, "findViewById<TextView>(R.id.content)");
        TextView textView = (TextView) viewFindViewById2;
        String string = this.content;
        if (string == null) {
            string = getContext().getString(R.string.__res_0x7f118baa);
        }
        textView.setText(string);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.d5y), new ACListenerS40S0100000_2(this, 1173));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.b5b), new ACListenerS40S0100000_2(this, 1174));
    }

    public PermissionRetainDialog(Context context, String[] strArr, String str, C05GE c05ge) {
        super(context, R.style.__res_0x7f12058b);
        this.permission = strArr;
        this.content = str;
        this.listener = c05ge;
        this.permissionToNameMap = MapsKt__MapsKt.mapOf(TuplesKt.to("android.permission.ACCESS_COARSE_LOCATION", "位置"), TuplesKt.to("android.permission.ACCESS_FINE_LOCATION", "位置"), TuplesKt.to("android.permission.READ_PHONE_STATE", "设备访问"), TuplesKt.to("android.permission.CAMERA", "相机"), TuplesKt.to("android.permission.RECORD_AUDIO", "麦克风"), TuplesKt.to("android.permission.WRITE_EXTERNAL_STORAGE", "存储空间/照片"), TuplesKt.to("android.permission.READ_EXTERNAL_STORAGE", "存储空间/照片"), TuplesKt.to("android.permission.READ_MEDIA_AUDIO", "存储空间/音频"), TuplesKt.to("android.permission.READ_MEDIA_IMAGES", "存储空间/照片"), TuplesKt.to("android.permission.READ_MEDIA_VIDEO", "存储空间/视频"), TuplesKt.to("android.permission.READ_CALENDAR", "日历"), TuplesKt.to("android.permission.WRITE_CALENDAR", "日历"), TuplesKt.to("android.permission.READ_CONTACTS", "通讯录"), TuplesKt.to("android.permission.WRITE_CONTACTS", "通讯录"), TuplesKt.to("android.permission.ACTIVITY_RECOGNITION", "运动健康"));
    }
}
