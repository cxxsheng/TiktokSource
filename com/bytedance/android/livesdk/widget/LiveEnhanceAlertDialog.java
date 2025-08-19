package com.bytedance.android.livesdk.widget;

import X.C1254790ieI;
import X.C1261570ipE;
import X.C1752906my;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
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
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LiveEnhanceAlertDialog extends Dialog {
    public final int WIDTH;
    public final Builder mBuilder;

    public void com_bytedance_android_livesdk_widget_LiveEnhanceAlertDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_livesdk_widget_LiveEnhanceAlertDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveEnhanceAlertDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_livesdk_widget_LiveEnhanceAlertDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_widget_LiveEnhanceAlertDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_widget_LiveEnhanceAlertDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_widget_LiveEnhanceAlertDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public static final class Builder {
        public final Context LIZ;
        public String LIZIZ;
        public String LIZJ;
        public View.OnClickListener LIZLLL;
        public String LJ;
        public View.OnClickListener LJFF;
        public String LJI;
        public boolean LJII;

        public final LiveEnhanceAlertDialog show() {
            LiveEnhanceAlertDialog liveEnhanceAlertDialog = new LiveEnhanceAlertDialog(this.LIZ, this);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(liveEnhanceAlertDialog);
            return liveEnhanceAlertDialog;
        }

        public final Builder setCancelOutSize(boolean z) {
            this.LJII = z;
            return this;
        }

        public final Builder setLeftClickListener(View.OnClickListener onClickListener) {
            this.LIZLLL = onClickListener;
            return this;
        }

        public final Builder setRightClickListener(View.OnClickListener onClickListener) {
            this.LJFF = onClickListener;
            return this;
        }

        public final Builder content(String content) {
            Intrinsics.checkNotNullParameter(content, "content");
            this.LIZJ = content;
            return this;
        }

        public final Builder leftText(String leftText) {
            Intrinsics.checkNotNullParameter(leftText, "leftText");
            this.LJ = leftText;
            return this;
        }

        public final Builder rightText(String rightText) {
            Intrinsics.checkNotNullParameter(rightText, "rightText");
            this.LJI = rightText;
            return this;
        }

        public final Builder title(String title) {
            Intrinsics.checkNotNullParameter(title, "title");
            this.LIZIZ = title;
            return this;
        }

        public Builder(Context mContext) {
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            this.LIZ = mContext;
            this.LJII = true;
        }
    }

    @Override // android.app.Dialog
    public void show() {
        WindowManager.LayoutParams attributes;
        INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveEnhanceAlertDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        if (getWindow() != null) {
            Window window = getWindow();
            if (window != null) {
                attributes = window.getAttributes();
                if (attributes != null) {
                    attributes.width = (int) C1752906my.LIZ(getContext(), this.WIDTH);
                    attributes.height = -2;
                    attributes.gravity = 17;
                }
            } else {
                attributes = null;
            }
            Window window2 = getWindow();
            if (window2 != null) {
                window2.setAttributes(attributes);
            }
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveEnhanceAlertDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveEnhanceAlertDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_widget_LiveEnhanceAlertDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(LiveEnhanceAlertDialog liveEnhanceAlertDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveEnhanceAlertDialog, false);
        }
        liveEnhanceAlertDialog.com_bytedance_android_livesdk_widget_LiveEnhanceAlertDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_widget_LiveEnhanceAlertDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(LiveEnhanceAlertDialog liveEnhanceAlertDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveEnhanceAlertDialog, true);
        }
        liveEnhanceAlertDialog.com_bytedance_android_livesdk_widget_LiveEnhanceAlertDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_widget_LiveEnhanceAlertDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(LiveEnhanceAlertDialog liveEnhanceAlertDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveEnhanceAlertDialog, false);
        }
        liveEnhanceAlertDialog.com_bytedance_android_livesdk_widget_LiveEnhanceAlertDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveEnhanceAlertDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveEnhanceAlertDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveEnhanceAlertDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveEnhanceAlertDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveEnhanceAlertDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveEnhanceAlertDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveEnhanceAlertDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveEnhanceAlertDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveEnhanceAlertDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3b42, (ViewGroup) null);
        setContentView(viewInflate);
        setCancelable(false);
        setCanceledOnTouchOutside(this.mBuilder.LJII);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.title);
        if (textView != null) {
            String str = this.mBuilder.LIZIZ;
            if (str != null && str.length() != 0) {
                textView.setText(this.mBuilder.LIZIZ);
                textView.setVisibility(0);
            } else {
                textView.setVisibility(8);
            }
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.content);
        if (textView2 != null) {
            String str2 = this.mBuilder.LIZJ;
            if (str2 != null && str2.length() != 0) {
                textView2.setText(this.mBuilder.LIZJ);
                textView2.setVisibility(0);
            } else {
                textView2.setVisibility(8);
            }
        }
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.cjz);
        if (textView3 != null) {
            String str3 = this.mBuilder.LJ;
            if (str3 != null && str3.length() != 0) {
                textView3.setText(this.mBuilder.LJ);
                textView3.setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS40S0100000_2(this, 840));
            } else {
                textView3.setVisibility(8);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.divider);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                }
            }
        }
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.cnd);
        if (textView4 != null) {
            String str4 = this.mBuilder.LJI;
            if (str4 != null && str4.length() != 0) {
                textView4.setText(this.mBuilder.LJI);
                textView4.setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS40S0100000_2(this, 841));
            } else {
                textView4.setVisibility(8);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.divider);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 == null) {
                    return;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
        }
    }

    public LiveEnhanceAlertDialog(Context context, Builder builder) {
        super(context, R.style.__res_0x7f120bfa);
        this.mBuilder = builder;
        this.WIDTH = 280;
    }
}
