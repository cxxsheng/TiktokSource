package com.ss.ugc.aweme.large_font_mode_impl.dialog;

import X.C11F6;
import X.C11F7;
import X.C1254790ieI;
import X.C1865307Ce;
import X.C20643315jQ;
import X.C20643915jW;
import X.C2252511CzG;
import X.C2252541CzJ;
import Y.ACListenerS42S0100000_4;
import Y.ACListenerS52S0110000_42;
import Y.ACListenerS66S0100000_29;
import Y.ACListenerS79S0100000_42;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.ForegroundColorSpan;
import android.text.style.UnderlineSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.dialog.SwitchFontModeDialog;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class SwitchFontModeDialog extends AlertDialog {
    public static final C20643315jQ Companion = new Object() { // from class: X.15jQ
    };
    public ImageView closeImg;
    public DmtTextView confirmTv;
    public FontMode curFontMode;
    public final String enterFrom;
    public long enterTimestamp;
    public String exitMethod;
    public final ILargeFontModeService largeFontModeService;
    public DmtTextView subTitleTv;

    /* renamed from: switch, reason: not valid java name */
    public DmtSettingSwitch f80switch;

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_ugc_aweme_large_font_mode_impl_dialog_SwitchFontModeDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        this.enterTimestamp = System.currentTimeMillis();
        ALog.i("LargeFontModeDialog", "Dialog is showing");
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        C11F6.a.getClass();
        C11F7.LIZ(false);
        int i = C20643915jW.LIZ;
        C20643915jW.LIZ(this.enterFrom, this.exitMethod, this.curFontMode, System.currentTimeMillis() - this.enterTimestamp);
        super.dismiss();
        ALog.i("LargeFontModeDialog", "Dialog dismissed");
    }

    private final void initView() {
        boolean zIsLargeFontMode;
        this.f80switch = (DmtSettingSwitch) findViewById(R.id.zo1);
        this.confirmTv = (DmtTextView) findViewById(R.id.zn_);
        this.subTitleTv = (DmtTextView) findViewById(R.id._3b__res_0x7f0abeb4);
        ImageView imageView = (ImageView) findViewById(R.id.i2v);
        this.closeImg = imageView;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS66S0100000_29(this, 69));
        }
        DmtSettingSwitch dmtSettingSwitch = this.f80switch;
        if (dmtSettingSwitch != null) {
            ILargeFontModeService iLargeFontModeService = this.largeFontModeService;
            if (iLargeFontModeService != null) {
                zIsLargeFontMode = iLargeFontModeService.isLargeFontMode();
            } else {
                zIsLargeFontMode = false;
            }
            dmtSettingSwitch.setCheckedWithoutAnimator(zIsLargeFontMode);
        }
        View viewFindViewById = findViewById(R.id.zpr);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS79S0100000_42(this, 75));
        }
        DmtTextView dmtTextView = this.confirmTv;
        if (dmtTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS66S0100000_29(this, 70));
        }
        SpannableString spannableString = new SpannableString(getContext().getString(R.string.__res_0x7f118715));
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0601f4));
        UnderlineSpan underlineSpan = new UnderlineSpan() { // from class: com.ss.ugc.aweme.large_font_mode_impl.dialog.SwitchFontModeDialog$initView$linkedSpan$1
            @Override // android.text.style.UnderlineSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.getContext(), R.color.__res_0x7f0601f4));
                ds.setUnderlineText(false);
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, foregroundColorSpan, 10, 20, 18);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, underlineSpan, 10, 20, 18);
        DmtTextView dmtTextView2 = this.subTitleTv;
        if (dmtTextView2 != null) {
            dmtTextView2.setText(spannableString);
        }
        DmtTextView dmtTextView3 = this.subTitleTv;
        if (dmtTextView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView3, new ACListenerS42S0100000_4(this, 596));
        }
    }

    public static void INVOKESPECIAL_com_ss_ugc_aweme_large_font_mode_impl_dialog_SwitchFontModeDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(AlertDialog alertDialog) {
        super.show();
        DialogLancet.injectIfEnable(alertDialog);
    }

    public static void INVOKESPECIAL_com_ss_ugc_aweme_large_font_mode_impl_dialog_SwitchFontModeDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(AlertDialog alertDialog) {
        INVOKESPECIAL_com_ss_ugc_aweme_large_font_mode_impl_dialog_SwitchFontModeDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(alertDialog);
        C1254790ieI.LIZ(alertDialog);
    }

    public static void INVOKESPECIAL_com_ss_ugc_aweme_large_font_mode_impl_dialog_SwitchFontModeDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(AlertDialog alertDialog) {
        Intrinsics.checkNotNull(alertDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(alertDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(alertDialog);
        }
        INVOKESPECIAL_com_ss_ugc_aweme_large_font_mode_impl_dialog_SwitchFontModeDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(alertDialog);
    }

    public static void INVOKESPECIAL_com_ss_ugc_aweme_large_font_mode_impl_dialog_SwitchFontModeDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(AlertDialog alertDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_ugc_aweme_large_font_mode_impl_dialog_SwitchFontModeDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(alertDialog);
        } else {
            ModalEventMonitor.record(3, alertDialog.getClass().getName());
            INVOKESPECIAL_com_ss_ugc_aweme_large_font_mode_impl_dialog_SwitchFontModeDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(alertDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_ugc_aweme_large_font_mode_impl_dialog_SwitchFontModeDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(AlertDialog alertDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_ugc_aweme_large_font_mode_impl_dialog_SwitchFontModeDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(alertDialog);
        if (alertDialog instanceof com.bytedance.ies.uikit.dialog.AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((alertDialog instanceof BottomSheetDialog) || (alertDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (alertDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(alertDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(alertDialog);
    }

    public static void INVOKESPECIAL_com_ss_ugc_aweme_large_font_mode_impl_dialog_SwitchFontModeDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(AlertDialog alertDialog) {
        INVOKESPECIAL_com_ss_ugc_aweme_large_font_mode_impl_dialog_SwitchFontModeDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(alertDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((alertDialog instanceof Dialog) && alertDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(alertDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (alertDialog instanceof Dialog) && alertDialog != null) {
                c2252541CzJ.LJIIIIZZ(alertDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (alertDialog instanceof Dialog) && alertDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(alertDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (alertDialog instanceof Dialog) && alertDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(alertDialog));
        }
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ALog.i("LargeFontModeDialog", "Dialog onCrate");
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d1ebf, (ViewGroup) null);
        Window window = getWindow();
        if (window != null) {
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setPadding(0, 0, 0, 0);
            }
            window.setBackgroundDrawableResource(android.R.color.transparent);
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.height = -2;
            }
            WindowManager.LayoutParams attributes2 = window.getAttributes();
            if (attributes2 != null) {
                attributes2.width = -1;
            }
            WindowManager.LayoutParams attributes3 = window.getAttributes();
            if (attributes3 != null) {
                attributes3.gravity = 80;
            }
        }
        setContentView(viewInflate);
        initView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwitchFontModeDialog(Context context, String enterFrom) {
        FontMode fontMode;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.enterFrom = enterFrom;
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        this.largeFontModeService = iLargeFontModeServiceLIZ;
        this.curFontMode = (iLargeFontModeServiceLIZ == null || (fontMode = iLargeFontModeServiceLIZ.getFontMode()) == null) ? FontMode.StandardFont100 : fontMode;
        this.exitMethod = "click_blank_area";
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0040, code lost:
    
        if (r2 <= r1.getSpecialScale()) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.ugc.aweme.large_font_mode_api.enums.FontMode getFontMode(boolean r4, android.content.Context r5) {
        /*
            r3 = this;
            r0 = 1
            if (r4 != r0) goto L6d
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "largeFontModeService?.getSystemFontScale() = "
            r1.append(r0)
            com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService r0 = r3.largeFontModeService
            if (r0 == 0) goto L46
            float r0 = r0.getSystemFontScale()
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
        L18:
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService r0 = r3.largeFontModeService
            if (r0 == 0) goto L43
            float r2 = r0.getSystemFontScale()
        L26:
            com.ss.ugc.aweme.large_font_mode_api.enums.FontMode r1 = com.ss.ugc.aweme.large_font_mode_api.enums.FontMode.LargeFont115
            float r0 = r1.getSpecialScale()
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto L42
            float r0 = r1.getSpecialScale()
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto L48
            com.ss.ugc.aweme.large_font_mode_api.enums.FontMode r1 = com.ss.ugc.aweme.large_font_mode_api.enums.FontMode.LargeFont125
            float r0 = r1.getSpecialScale()
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 > 0) goto L48
        L42:
            return r1
        L43:
            r2 = 1065353216(0x3f800000, float:1.0)
            goto L26
        L46:
            r0 = 0
            goto L18
        L48:
            com.ss.ugc.aweme.large_font_mode_api.enums.FontMode r0 = com.ss.ugc.aweme.large_font_mode_api.enums.FontMode.LargeFont125
            float r0 = r0.getSpecialScale()
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto L5d
            com.ss.ugc.aweme.large_font_mode_api.enums.FontMode r1 = com.ss.ugc.aweme.large_font_mode_api.enums.FontMode.LargeFont130
            float r0 = r1.getSpecialScale()
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 > 0) goto L5d
            return r1
        L5d:
            com.ss.ugc.aweme.large_font_mode_api.enums.FontMode r0 = com.ss.ugc.aweme.large_font_mode_api.enums.FontMode.LargeFont130
            float r0 = r0.getSpecialScale()
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto L6a
            com.ss.ugc.aweme.large_font_mode_api.enums.FontMode r1 = com.ss.ugc.aweme.large_font_mode_api.enums.FontMode.LargeFont160
            return r1
        L6a:
            com.ss.ugc.aweme.large_font_mode_api.enums.FontMode r1 = com.ss.ugc.aweme.large_font_mode_api.enums.FontMode.FollowSystem
            return r1
        L6d:
            if (r4 != 0) goto L72
            com.ss.ugc.aweme.large_font_mode_api.enums.FontMode r1 = com.ss.ugc.aweme.large_font_mode_api.enums.FontMode.FollowSystem
            return r1
        L72:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.aweme.large_font_mode_impl.dialog.SwitchFontModeDialog.getFontMode(boolean, android.content.Context):com.ss.ugc.aweme.large_font_mode_api.enums.FontMode");
    }

    public final void showConfirmDialog(final Context context, final boolean z) {
        String str;
        DmtDialog.Builder builder = new DmtDialog.Builder(context);
        StringBuilder sb = StringBuilderCache.get();
        if (z) {
            str = "开启";
        } else {
            str = "关闭";
        }
        sb.append(str);
        sb.append("大字简明模式？");
        builder.setTitle(StringBuilderCache.release(sb));
        builder.setMessage("点击确定，重启后生效");
        builder.setNegativeButton("取消", new ACListenerS52S0110000_42(this, z, 1));
        builder.setPositiveButton("确定", new DialogInterface.OnClickListener() { // from class: X.15jO
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialog, int i) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                FontMode fontMode = this.a.getFontMode(z, context);
                int i2 = C20643915jW.LIZ;
                C20643915jW.LIZJ(this.a.curFontMode.getModeLevel(), fontMode.getModeLevel(), "large_font_mode_launch_confirmed", "layer", null);
                DmtSettingSwitch dmtSettingSwitch = this.a.f80switch;
                if (dmtSettingSwitch != null) {
                    dmtSettingSwitch.setCheckedWithoutAnimator(z);
                }
                ILargeFontModeService iLargeFontModeService = this.a.largeFontModeService;
                if (iLargeFontModeService != null) {
                    iLargeFontModeService.updateUserSettingFontConfig(fontMode);
                }
                ILargeFontModeService iLargeFontModeService2 = this.a.largeFontModeService;
                if (iLargeFontModeService2 != null) {
                    iLargeFontModeService2.setFontMode(fontMode);
                }
                SwitchFontModeDialog switchFontModeDialog = this.a;
                switchFontModeDialog.curFontMode = fontMode;
                switchFontModeDialog.exitMethod = "click_launch_confirm";
                dialog.dismiss();
                C11F6.a.getClass();
                C11F7.LIZ(false);
                String enterFrom = this.a.getEnterFrom();
                SwitchFontModeDialog switchFontModeDialog2 = this.a;
                C20643915jW.LIZ(enterFrom, switchFontModeDialog2.exitMethod, switchFontModeDialog2.curFontMode, System.currentTimeMillis() - this.a.enterTimestamp);
                TransmitHandler transmitHandler = new TransmitHandler();
                QmiHandler.setName2(transmitHandler, "SwitchFontModeDialog$showConfirmDialog$1$dialog$2_onClick");
                final SwitchFontModeDialog switchFontModeDialog3 = this.a;
                final Context context2 = context;
                transmitHandler.postDelayed(new Runnable() { // from class: X.15jP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ILargeFontModeService iLargeFontModeService3 = switchFontModeDialog3.largeFontModeService;
                        if (iLargeFontModeService3 != null) {
                            iLargeFontModeService3.restartApp(context2);
                        }
                        ALog.d("LargeFontModeDialog", "restart app");
                    }
                }, 300L);
            }
        });
        builder.setCancelable(false);
        builder.create().showDmtDialog();
    }
}
