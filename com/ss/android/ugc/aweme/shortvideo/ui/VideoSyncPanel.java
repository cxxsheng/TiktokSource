package com.ss.android.ugc.aweme.shortvideo.ui;

import X.C0T9O;
import X.C0T9Q;
import X.C0T9Z;
import X.C1254790ieI;
import X.C1473905j4;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C2268221DjV;
import X.C746760TAx;
import X.C807970Vg0;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS55S0100000_18;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatDialog;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.publish.VideoSyncModel;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.mob.VideoSyncMob;
import com.ss.android.ugc.aweme.shortvideo.publish.XiguaVideoSyncHelper;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class VideoSyncPanel extends BottomSheetDialog {
    public static final C807970Vg0 Companion = new Object() { // from class: X.0Vg0
    };
    public final Function0<Boolean> blockVideoSyncChangeAction;
    public final C0T9Q[] extendedItems;
    public final boolean isAutoSyncXG;
    public C0T9O itemAdapter;
    public RecyclerView listView;
    public C746760TAx mDTInsulateUtil;
    public BaseShortVideoContext shortVideoContext;
    public C0T9Z videoSyncHintListener;

    public final C0T9O getItemAdapter() {
        return this.itemAdapter;
    }

    public final RecyclerView getListView() {
        return this.listView;
    }

    public final BaseShortVideoContext getShortVideoContext() {
        return this.shortVideoContext;
    }

    private final void adjustDialogHeight() {
        int screenHeight = UIUtils.getScreenHeight(getContext()) - UIUtils.getStatusBarHeight(getContext());
        Window window = getWindow();
        if (window != null) {
            if (screenHeight == 0) {
                screenHeight = -1;
            }
            window.setLayout(-1, screenHeight);
            window.setGravity(80);
            Window window2 = getWindow();
            Intrinsics.checkNotNull(window2);
            WindowManager.LayoutParams attributes = window2.getAttributes();
            attributes.gravity = 80;
            Window window3 = getWindow();
            Intrinsics.checkNotNull(window3);
            window3.setAttributes(attributes);
            setCanceledOnTouchOutside(true);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        BaseShortVideoContext baseShortVideoContext = this.shortVideoContext;
        if (baseShortVideoContext != null) {
            XiguaVideoSyncHelper.LIZ.getClass();
            if (XiguaVideoSyncHelper.LIZLLL(baseShortVideoContext) != null) {
                C746760TAx c746760TAx = this.mDTInsulateUtil;
                if (c746760TAx != null) {
                    c746760TAx.LJ();
                }
                C0T9Z c0t9z = this.videoSyncHintListener;
                if (c0t9z != null) {
                    c0t9z.onChange();
                }
                VideoSyncMob.LJFF(baseShortVideoContext);
                C2268221DjV.LIZ().getAccountService().setVideoSyncOpenSyncCache(VideoSyncModel.INSTANCE.isOpenSync());
                XiguaVideoSyncHelper.LJIIJ(baseShortVideoContext);
            }
        }
        super.dismiss();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.053z
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
                View viewFindViewById = ((AppCompatDialog) dialogInterface).findViewById(R.id.ehu);
                if (viewFindViewById != null) {
                    BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
                    bottomSheetBehaviorFrom.setPeekHeight(viewFindViewById.getHeight());
                    bottomSheetBehaviorFrom.setSkipCollapsed(true);
                }
            }
        });
        BaseShortVideoContext baseShortVideoContext = this.shortVideoContext;
        if (baseShortVideoContext != null) {
            XiguaVideoSyncHelper.LIZ.getClass();
            if (XiguaVideoSyncHelper.LIZLLL(baseShortVideoContext) != null) {
                VideoSyncMob.LJII(baseShortVideoContext);
                C0T9O c0t9o = this.itemAdapter;
                if (c0t9o != null) {
                    c0t9o.notifyDataSetChanged();
                }
                INVOKESPECIAL_com_ss_android_ugc_aweme_shortvideo_ui_VideoSyncPanel_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
            }
        }
    }

    public final void setItemAdapter(C0T9O c0t9o) {
        this.itemAdapter = c0t9o;
    }

    public final void setListView(RecyclerView recyclerView) {
        this.listView = recyclerView;
    }

    public final void setShortVideoContext(BaseShortVideoContext baseShortVideoContext) {
        this.shortVideoContext = baseShortVideoContext;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_shortvideo_ui_VideoSyncPanel_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        super.show();
        DialogLancet.injectIfEnable(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_shortvideo_ui_VideoSyncPanel_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_shortvideo_ui_VideoSyncPanel_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog);
        C1254790ieI.LIZ(bottomSheetDialog);
    }

    public final void setDTInsulateUtil(C746760TAx dtInsulateUtil) {
        Intrinsics.checkNotNullParameter(dtInsulateUtil, "dtInsulateUtil");
        this.mDTInsulateUtil = dtInsulateUtil;
    }

    public final void setHintListener(C0T9Z videoSyncHintListener) {
        Intrinsics.checkNotNullParameter(videoSyncHintListener, "videoSyncHintListener");
        this.videoSyncHintListener = videoSyncHintListener;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_shortvideo_ui_VideoSyncPanel_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BottomSheetDialog bottomSheetDialog) {
        Intrinsics.checkNotNull(bottomSheetDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_shortvideo_ui_VideoSyncPanel_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_shortvideo_ui_VideoSyncPanel_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BottomSheetDialog bottomSheetDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_shortvideo_ui_VideoSyncPanel_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        } else {
            ModalEventMonitor.record(3, bottomSheetDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_shortvideo_ui_VideoSyncPanel_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_shortvideo_ui_VideoSyncPanel_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_shortvideo_ui_VideoSyncPanel_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(bottomSheetDialog);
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

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_shortvideo_ui_VideoSyncPanel_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_shortvideo_ui_VideoSyncPanel_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bottomSheetDialog);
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
        int i;
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d2146);
        View viewFindViewById = findViewById(R.id.back_btn);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 3961));
            C1473905j4.LIZIZ(viewFindViewById);
        }
        this.listView = (RecyclerView) findViewById(R.id._8p_res_0x7f0a05c0);
        adjustDialogHeight();
        if (this.listView == null) {
            return;
        }
        View viewFindViewById2 = findViewById(R.id.pte);
        if (viewFindViewById2 != null) {
            if (this.isAutoSyncXG) {
                i = 0;
            } else {
                i = 8;
            }
            viewFindViewById2.setVisibility(i);
        }
        View viewFindViewById3 = findViewById(R.id.m53);
        if (viewFindViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new ACListenerS55S0100000_18(this, 12));
        }
        RecyclerView recyclerView = this.listView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
            BaseShortVideoContext baseShortVideoContext = this.shortVideoContext;
            if (baseShortVideoContext != null) {
                C0T9O c0t9o = new C0T9O(this, baseShortVideoContext, recyclerView, this.extendedItems, this.blockVideoSyncChangeAction, this.isAutoSyncXG);
                this.itemAdapter = c0t9o;
                recyclerView.setAdapter(c0t9o);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoSyncPanel(BaseShortVideoContext shortVideoContext, Context context, C0T9Q[] extendedItems, Function0<Boolean> function0, boolean z) {
        super(context, R.style.__res_0x7f1204e0);
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(extendedItems, "extendedItems");
        this.extendedItems = extendedItems;
        this.blockVideoSyncChangeAction = function0;
        this.isAutoSyncXG = z;
        this.shortVideoContext = shortVideoContext;
    }
}
