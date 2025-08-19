package com.ss.android.ugc.aweme.feed.atlas;

import X.C1254790ieI;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C811450Vlc;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS53S0100000_16;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PhotoSaveBottomPanel extends BottomSheetDialog {
    public Aweme aweme;
    public TextView closeBtn;
    public Context ctx;
    public Function0<Unit> dismissCallBack;
    public String enterFrom;
    public final String enterMethod;
    public View.OnClickListener onSaveClickInterceptor;
    public int picPos;
    public TextView saveBtn;
    public Function0<Unit> showCallBack;

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final Context getCtx() {
        return this.ctx;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final int getPicPos() {
        return this.picPos;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        Function0<Unit> function0 = this.dismissCallBack;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_feed_atlas_PhotoSaveBottomPanel_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        Function0<Unit> function0 = this.showCallBack;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final void initListener() {
        TextView textView = this.closeBtn;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 2036));
        }
        TextView textView2 = this.saveBtn;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS53S0100000_16(this, 63));
        }
    }

    public final void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setOnSaveClickInterceptor(View.OnClickListener onClickListener) {
        this.onSaveClickInterceptor = onClickListener;
    }

    public final void setPicPos(int i) {
        this.picPos = i;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_feed_atlas_PhotoSaveBottomPanel_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        super.show();
        DialogLancet.injectIfEnable(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_feed_atlas_PhotoSaveBottomPanel_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_feed_atlas_PhotoSaveBottomPanel_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog);
        C1254790ieI.LIZ(bottomSheetDialog);
    }

    public final void setCtx(Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.ctx = context;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_feed_atlas_PhotoSaveBottomPanel_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BottomSheetDialog bottomSheetDialog) {
        Intrinsics.checkNotNull(bottomSheetDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_feed_atlas_PhotoSaveBottomPanel_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_feed_atlas_PhotoSaveBottomPanel_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BottomSheetDialog bottomSheetDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_feed_atlas_PhotoSaveBottomPanel_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        } else {
            ModalEventMonitor.record(3, bottomSheetDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_feed_atlas_PhotoSaveBottomPanel_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_feed_atlas_PhotoSaveBottomPanel_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_feed_atlas_PhotoSaveBottomPanel_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(bottomSheetDialog);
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

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_feed_atlas_PhotoSaveBottomPanel_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_feed_atlas_PhotoSaveBottomPanel_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bottomSheetDialog);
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

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        TextView textView;
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d098b);
        View viewFindViewById = findViewById(R.id.root_layout);
        Intrinsics.checkNotNull(viewFindViewById);
        C811450Vlc.LIZ(this, viewFindViewById, false, false);
        this.closeBtn = (TextView) findViewById(R.id.cancel_btn);
        this.saveBtn = (TextView) findViewById(R.id.wts);
        if (PhotosService.LIZIZ.LJJJ().isSlidesClip(this.aweme, this.picPos) && (textView = this.saveBtn) != null) {
            textView.setText(getContext().getString(R.string.__res_0x7f111c16));
        }
        initListener();
    }

    public final void setShowAndDismissCallBack(Function0<Unit> showCallBack, Function0<Unit> dismissCallBack) {
        Intrinsics.checkNotNullParameter(showCallBack, "showCallBack");
        Intrinsics.checkNotNullParameter(dismissCallBack, "dismissCallBack");
        this.showCallBack = showCallBack;
        this.dismissCallBack = dismissCallBack;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoSaveBottomPanel(Context ctx, int i, Aweme aweme, int i2, String enterMethod) {
        super(ctx, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.ctx = ctx;
        this.aweme = aweme;
        this.picPos = i2;
        this.enterMethod = enterMethod;
    }
}
