package com.ss.android.ugc.aweme.ml.video.annie;

import X.C0WFW;
import X.C0WX1;
import X.C0WXV;
import X.C1254720ieB;
import X.C1254790ieI;
import X.C1535510px4;
import X.C1535540px7;
import X.C1865307Ce;
import X.C1EDE;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.DialogInterfaceOnDismissListenerC826280WMt;
import Y.ADListenerS708S0100000_20;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.panel.BottomSheetDialog;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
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
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class AnnieBottomSheetDialog extends BottomSheetDialog {
    public final Lazy dialogHeight$delegate;
    public C0WX1 dialogListener;
    public DialogInterface.OnDismissListener dismissListenerWrapper;
    public FragmentManager fragmentManager;
    public DialogInterface.OnDismissListener originDismissListener;
    public final Lazy queryResolver$delegate;
    public final float totalHeight;
    public final Uri uri;

    public final C0WX1 getDialogListener() {
        return null;
    }

    public final void setDialogListener(C0WX1 c0wx1) {
    }

    public final FragmentManager getFragmentManager() {
        return this.fragmentManager;
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_ml_video_annie_AnnieBottomSheetDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        fixWindowWidthIssue();
    }

    public final int getDialogHeight() {
        return ((Number) this.dialogHeight$delegate.getValue()).intValue();
    }

    public final List<C0WXV> getQueryResolver() {
        return (List) this.queryResolver$delegate.getValue();
    }

    private final void fixWindowWidthIssue() {
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            window.setAttributes(attributes);
        }
    }

    private final void handleSchema() {
        for (C0WXV c0wxv : getQueryResolver()) {
            if (c0wxv.LIZJ(this.uri)) {
                c0wxv.LIZIZ(this.uri, this);
            }
        }
    }

    public final void bindAnniex() {
        FragmentTransaction fragmentTransactionBeginTransaction;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Activity activityLIZ = ContextExtKt.LIZ(context);
        if (activityLIZ == null) {
            return;
        }
        AnnieX annieX = AnnieX.INSTANCE;
        ALambdaS915S0100000_31 aLambdaS915S0100000_31 = new ALambdaS915S0100000_31(activityLIZ, 187);
        annieX.getClass();
        C1535540px7 c1535540px7 = new C1535540px7();
        aLambdaS915S0100000_31.invoke(c1535540px7);
        C1535510px4 c1535510px4 = new C1535510px4(c1535540px7);
        String string = this.uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        c1535510px4.LIZIZ(string);
        FragmentManager fragmentManager = this.fragmentManager;
        if (fragmentManager != null && (fragmentTransactionBeginTransaction = fragmentManager.beginTransaction()) != null) {
            fragmentTransactionBeginTransaction.replace(R.id.iur, c1535510px4.LIZJ());
            fragmentTransactionBeginTransaction.commit();
        }
    }

    public final void setFragmentManager(FragmentManager fragmentManager) {
        this.fragmentManager = fragmentManager;
    }

    @Override // android.app.Dialog
    public void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.originDismissListener = onDismissListener;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_ml_video_annie_AnnieBottomSheetDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        super.show();
        DialogLancet.injectIfEnable(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_ml_video_annie_AnnieBottomSheetDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_ml_video_annie_AnnieBottomSheetDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog);
        C1254790ieI.LIZ(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_ml_video_annie_AnnieBottomSheetDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BottomSheetDialog bottomSheetDialog) {
        Intrinsics.checkNotNull(bottomSheetDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_ml_video_annie_AnnieBottomSheetDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_ml_video_annie_AnnieBottomSheetDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BottomSheetDialog bottomSheetDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_ml_video_annie_AnnieBottomSheetDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        } else {
            ModalEventMonitor.record(3, bottomSheetDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_ml_video_annie_AnnieBottomSheetDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_ml_video_annie_AnnieBottomSheetDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_ml_video_annie_AnnieBottomSheetDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(bottomSheetDialog);
        if (bottomSheetDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((bottomSheetDialog instanceof com.google.android.material.bottomsheet.BottomSheetDialog) || (bottomSheetDialog instanceof BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (bottomSheetDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(bottomSheetDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_ml_video_annie_AnnieBottomSheetDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_ml_video_annie_AnnieBottomSheetDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bottomSheetDialog);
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

    @Override // com.bytedance.dux.panel.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(getLayoutInflater().inflate(R.layout.__res_0x7f0d0b6b, (ViewGroup) null), new ViewGroup.LayoutParams(-1, getDialogHeight()));
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setDimAmount(0.0f);
        }
        getBehavior().setPeekHeight(getDialogHeight());
        handleSchema();
        bindAnniex();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_ml_video_annie_AnnieBottomSheetDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(BottomSheetDialog bottomSheetDialog, DialogInterface.OnDismissListener onDismissListener) {
        if (onDismissListener != null && C1254720ieB.LIZIZ) {
            onDismissListener = new DialogInterfaceOnDismissListenerC826280WMt(onDismissListener);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_ml_video_annie_AnnieBottomSheetDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(bottomSheetDialog, onDismissListener);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_ml_video_annie_AnnieBottomSheetDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(BottomSheetDialog bottomSheetDialog, DialogInterface.OnDismissListener onDismissListener) {
        try {
            if (!(onDismissListener instanceof C0WFW)) {
                onDismissListener = new C0WFW(onDismissListener);
            }
            super.setOnDismissListener(onDismissListener);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.ann.AnnieBottomSheetDialog", "INVOKESPECIAL_com_ss_android_ugc_aweme_ml_video_annie_AnnieBottomSheetDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener", "java/lang/Exception", ProfileManager.VERSION);
            e.printStackTrace();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnnieBottomSheetDialog(Context context, Uri uri) {
        super(context, R.style.__res_0x7f1204b7);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.uri = uri;
        this.dialogHeight$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 966));
        this.totalHeight = UIUtils.getScreenHeight(ContextExtKt.LIZ(context) == null ? AppMonitor.INSTANCE.getCurrentActivity() : r0);
        this.dismissListenerWrapper = new ADListenerS708S0100000_20(this, 6);
        this.queryResolver$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(493));
        addBottomSheetCallback(new C1EDE() { // from class: X.0WXU
            @Override // X.C1EDE
            public final void LIZLLL(View bottomSheet, int i) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }

            @Override // X.C1EDE
            public final void LIZJ(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                this.a.getDialogListener();
            }
        });
        INVOKESPECIAL_com_ss_android_ugc_aweme_ml_video_annie_AnnieBottomSheetDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(this, this.dismissListenerWrapper);
    }
}
