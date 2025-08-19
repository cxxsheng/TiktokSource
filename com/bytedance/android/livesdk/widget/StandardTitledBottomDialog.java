package com.bytedance.android.livesdk.widget;

import X.C07F3;
import X.C1254790ieI;
import X.C1774606qT;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.InterfaceC1461790o2A;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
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
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public abstract class StandardTitledBottomDialog extends LiveStandardSheetDialog {
    public ImageView backView;
    public boolean isViewValid;
    public TextView titleView;

    public boolean canLandscapeSlide() {
        return false;
    }

    public abstract int getLayoutId();

    public final ImageView getBackView() {
        return this.backView;
    }

    public final TextView getTitleView() {
        return this.titleView;
    }

    public final boolean isViewValid() {
        return this.isViewValid;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.isViewValid = true;
    }

    @Override // com.bytedance.android.livesdk.pannel.SheetBaseDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.isViewValid = false;
    }

    public void initViews() {
        this.titleView = (TextView) findViewById(R.id.v0__res_0x7f0a901a);
    }

    public boolean shouldDisableSlide() {
        if (!isLandscape() || canLandscapeSlide()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.widget.LiveStandardSheetDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        C1774606qT.LIZIZ().LIZLLL();
        C07F3.LIZLLL().LJFF();
    }

    @Override // com.bytedance.android.livesdk.widget.LiveStandardSheetDialog, android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_android_livesdk_widget_StandardTitledBottomDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        C1774606qT.LIZIZ().LIZ();
        C07F3.LIZLLL().LIZ();
    }

    public final void setBackView(ImageView imageView) {
        this.backView = imageView;
    }

    public final void setTitleView(TextView textView) {
        this.titleView = textView;
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_widget_StandardTitledBottomDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(LiveStandardSheetDialog liveStandardSheetDialog) {
        super.show();
        DialogLancet.injectIfEnable(liveStandardSheetDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_widget_StandardTitledBottomDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(LiveStandardSheetDialog liveStandardSheetDialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_widget_StandardTitledBottomDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(liveStandardSheetDialog);
        C1254790ieI.LIZ(liveStandardSheetDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_widget_StandardTitledBottomDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(LiveStandardSheetDialog liveStandardSheetDialog) {
        Intrinsics.checkNotNull(liveStandardSheetDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(liveStandardSheetDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(liveStandardSheetDialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_widget_StandardTitledBottomDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(liveStandardSheetDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_widget_StandardTitledBottomDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(LiveStandardSheetDialog liveStandardSheetDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_widget_StandardTitledBottomDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(liveStandardSheetDialog);
        } else {
            ModalEventMonitor.record(3, liveStandardSheetDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_widget_StandardTitledBottomDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(liveStandardSheetDialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_widget_StandardTitledBottomDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(LiveStandardSheetDialog liveStandardSheetDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_widget_StandardTitledBottomDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(liveStandardSheetDialog);
        if (liveStandardSheetDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((liveStandardSheetDialog instanceof BottomSheetDialog) || (liveStandardSheetDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (liveStandardSheetDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(liveStandardSheetDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(liveStandardSheetDialog);
    }

    private final View wrapInContent(int i) throws Throwable {
        ViewGroup viewGroup;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d4178, null, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vha)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i, viewGroup, true);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(wrapInContent(getLayoutId()));
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setGravity(80);
        }
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.07EH
            @Override // X.InterfaceC1461790o2A
            public final /* synthetic */ boolean LIZ(int i) {
                return true;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return this.LIZ.shouldDisableSlide();
            }
        });
        initViews();
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_widget_StandardTitledBottomDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(LiveStandardSheetDialog liveStandardSheetDialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_widget_StandardTitledBottomDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(liveStandardSheetDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((liveStandardSheetDialog instanceof Dialog) && liveStandardSheetDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(liveStandardSheetDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (liveStandardSheetDialog instanceof Dialog) && liveStandardSheetDialog != null) {
                c2252541CzJ.LJIIIIZZ(liveStandardSheetDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (liveStandardSheetDialog instanceof Dialog) && liveStandardSheetDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(liveStandardSheetDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (liveStandardSheetDialog instanceof Dialog) && liveStandardSheetDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(liveStandardSheetDialog));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StandardTitledBottomDialog(Context context, boolean z) {
        super(context, z, false, false, false);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
