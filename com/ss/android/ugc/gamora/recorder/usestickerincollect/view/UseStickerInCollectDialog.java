package com.ss.android.ugc.gamora.recorder.usestickerincollect.view;

import X.C0XNL;
import X.C1254790ieI;
import X.C13384055n;
import X.C1865307Ce;
import X.C2227308hI;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C296450Bcu;
import X.C296460Bcv;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.collect_aweme.AVCollectAwemeModel;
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
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class UseStickerInCollectDialog extends AppCompatDialog implements View.OnClickListener {
    public static final C296450Bcu Companion = new Object() { // from class: X.0Bcu
    };
    public final C296460Bcv argument;
    public View ivClose;
    public SmartImageView ivCover;
    public final Lazy rootContent$delegate;
    public DmtTextView tvExitPage;
    public DmtTextView tvHint;
    public DmtTextView tvStickerName;
    public DmtTextView tvUseSticker;

    public final C296460Bcv getArgument() {
        return null;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_gamora_recorder_usestickerincollect_view_UseStickerInCollectDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_gamora_recorder_usestickerincollect_view_UseStickerInCollectDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        throw null;
    }

    private final View getRootContent() {
        return (View) this.rootContent$delegate.getValue();
    }

    public final void safeDismiss() {
        if (isShowing()) {
            dismiss();
        }
    }

    private final void initEvent() {
        View view = this.ivClose;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, this);
        }
        DmtTextView dmtTextView = this.tvUseSticker;
        if (dmtTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, this);
        }
        DmtTextView dmtTextView2 = this.tvExitPage;
        if (dmtTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, this);
        }
    }

    private final void initView() {
        this.ivClose = findViewById(R.id.iv_close);
        this.tvExitPage = (DmtTextView) findViewById(R.id._1_h_res_0x7f0ab77c);
        this.ivCover = (SmartImageView) findViewById(R.id.b3);
        this.tvStickerName = (DmtTextView) findViewById(R.id._3a0_res_0x7f0abe80);
        this.tvUseSticker = (DmtTextView) findViewById(R.id._3il_res_0x7f0abfb2);
        throw null;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_gamora_recorder_usestickerincollect_view_UseStickerInCollectDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(AppCompatDialog appCompatDialog) {
        super.show();
        DialogLancet.injectIfEnable(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_gamora_recorder_usestickerincollect_view_UseStickerInCollectDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_ss_android_ugc_gamora_recorder_usestickerincollect_view_UseStickerInCollectDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(appCompatDialog);
        C1254790ieI.LIZ(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_gamora_recorder_usestickerincollect_view_UseStickerInCollectDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(AppCompatDialog appCompatDialog) {
        Intrinsics.checkNotNull(appCompatDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(appCompatDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(appCompatDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_gamora_recorder_usestickerincollect_view_UseStickerInCollectDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_gamora_recorder_usestickerincollect_view_UseStickerInCollectDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(AppCompatDialog appCompatDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_gamora_recorder_usestickerincollect_view_UseStickerInCollectDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        } else {
            ModalEventMonitor.record(3, appCompatDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_gamora_recorder_usestickerincollect_view_UseStickerInCollectDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_gamora_recorder_usestickerincollect_view_UseStickerInCollectDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(AppCompatDialog appCompatDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_gamora_recorder_usestickerincollect_view_UseStickerInCollectDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(appCompatDialog);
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

    public void com_ss_android_ugc_gamora_recorder_usestickerincollect_view_UseStickerInCollectDialog__onClick$___twin___(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (C13384055n.LIZ(v)) {
            return;
        }
        int id = v.getId();
        if (id != R.id.iv_close && id != R.id._3il_res_0x7f0abfb2 && id != R.id._1_h_res_0x7f0ab77c) {
        } else {
            throw null;
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_gamora_recorder_usestickerincollect_view_UseStickerInCollectDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_ss_android_ugc_gamora_recorder_usestickerincollect_view_UseStickerInCollectDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(appCompatDialog);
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

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
        setContentView(getRootContent());
        initView();
        initEvent();
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setBackgroundDrawable(getContext().getResources().getDrawable(R.color.transparent));
            window2.setDimAmount(0.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2), 1024);
            WindowManager.LayoutParams attributes = window2.getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            window2.setAttributes(attributes);
        }
        setCancelable(false);
    }

    public final void updateViewData(AVCollectAwemeModel aVCollectAwemeModel) {
        String hintText;
        String stickerName;
        DmtTextView dmtTextView;
        if (aVCollectAwemeModel != null && (stickerName = aVCollectAwemeModel.getStickerName()) != null && (dmtTextView = this.tvStickerName) != null) {
            dmtTextView.setText(stickerName);
        }
        DmtTextView dmtTextView2 = this.tvHint;
        if (dmtTextView2 != null) {
            if (aVCollectAwemeModel != null) {
                hintText = aVCollectAwemeModel.getHintText();
            } else {
                hintText = null;
            }
            dmtTextView2.setText(hintText);
        }
        SmartImageView smartImageView = this.ivCover;
        if (smartImageView != null && aVCollectAwemeModel != null) {
            UrlModel videoCover = aVCollectAwemeModel.getVideoCover();
            if (videoCover != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(videoCover));
                lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                lightenImageRequestBuilderLoad.callerId("UseStickerInCollectDialog");
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.display();
                return;
            }
            String cover = aVCollectAwemeModel.getCover();
            if (cover != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(new File(cover));
                lightenImageRequestBuilderLoad2.resize(smartImageView.getWidth(), smartImageView.getHeight());
                lightenImageRequestBuilderLoad2.bitmapConfig(Bitmap.Config.RGB_565);
                lightenImageRequestBuilderLoad2.actualImageScaleType(ScaleType.CENTER_CROP);
                lightenImageRequestBuilderLoad2.into(smartImageView);
                lightenImageRequestBuilderLoad2.display();
                return;
            }
            Bitmap coverBitmap = aVCollectAwemeModel.getCoverBitmap();
            if (coverBitmap != null) {
                smartImageView.setImageBitmap(coverBitmap);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UseStickerInCollectDialog(Context context, C296460Bcv argument) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(argument, "argument");
        this.rootContent$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 354));
    }

    public static void com_ss_android_ugc_gamora_recorder_usestickerincollect_view_UseStickerInCollectDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(UseStickerInCollectDialog useStickerInCollectDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_gamora_recorder_usestickerincollect_view_UseStickerInCollectDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(useStickerInCollectDialog, view);
        } else {
            OperateMonitor.onClick(view, useStickerInCollectDialog.getClass().getName());
            com_ss_android_ugc_gamora_recorder_usestickerincollect_view_UseStickerInCollectDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(useStickerInCollectDialog, view);
        }
    }

    public static void com_ss_android_ugc_gamora_recorder_usestickerincollect_view_UseStickerInCollectDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(UseStickerInCollectDialog useStickerInCollectDialog, View view) {
        String simpleName;
        useStickerInCollectDialog.com_ss_android_ugc_gamora_recorder_usestickerincollect_view_UseStickerInCollectDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(useStickerInCollectDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.usestickerincollect.v.UseStickerInCollectDialog", "com_ss_android_ugc_gamora_recorder_usestickerincollect_view_UseStickerInCollectDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
