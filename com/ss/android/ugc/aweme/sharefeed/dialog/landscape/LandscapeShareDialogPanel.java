package com.ss.android.ugc.aweme.sharefeed.dialog.landscape;

import X.AbstractC1069060doj;
import X.C1069070dok;
import X.C1069130doq;
import X.C1086920eHX;
import X.C1088970eKq;
import X.C1098904Bk;
import X.C1254790ieI;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.InterfaceC1084240eDD;
import X.InterfaceC1087000eHf;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import androidx.fragment.app.Fragment;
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
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.service.IExternalShareService;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import com.ss.android.ugc.aweme.sharer.panelmodel.PanelBuilder$buildPanel$1;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SideslipSharePanel;
import com.ss.android.ugc.aweme.sharer.utils.AbsFragmentInfer;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes18.dex */
public final class LandscapeShareDialogPanel extends SideslipSharePanel implements InterfaceC1087000eHf {
    public AbsFragmentInfer diaFragment;
    public final Fragment fragment;
    public final Context incontext;
    public boolean isDismissed;
    public QUIModule mRootUIModule;
    public C1069070dok panelModel;
    public final QUIManager uiManager;

    public AbsFragmentInfer getDiaFragment() {
        return this.diaFragment;
    }

    public final Fragment getFragment() {
        return this.fragment;
    }

    public final C1069070dok getPanelModel() {
        return this.panelModel;
    }

    @Override // X.InterfaceC1087000eHf
    public AbsFragmentInfer getDialogFragment() {
        return getDiaFragment();
    }

    private final void addTouchOutsideTalkBack() {
        View viewFindViewById = findViewById(R.id.v9__res_0x7f0a9185);
        if (viewFindViewById != null) {
            C1088970eKq c1088970eKq = C1088970eKq.LIZ;
            String string = getContext().getString(R.string.__res_0x7f1181b6);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String name = Button.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            C1088970eKq.LIZ(c1088970eKq, viewFindViewById, string, name, null, 4);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        SharePackage sharePackageLIZIZ;
        AbstractC1069060doj abstractC1069060doj;
        INVOKESPECIAL_com_ss_android_ugc_aweme_sharefeed_dialog_landscape_LandscapeShareDialogPanel_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        IExternalShareService shareService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getShareService();
        C1069070dok c1069070dok = this.panelModel;
        if (c1069070dok != null && (abstractC1069060doj = c1069070dok.l) != null) {
            sharePackageLIZIZ = abstractC1069060doj.LIZIZ();
        } else {
            sharePackageLIZIZ = null;
        }
        shareService.LJIL(this, "a1128.b843995", 2, sharePackageLIZIZ, "LandscapeShareDialogPanel");
    }

    private final void clipWindowAndHideTouchOutsideWhenNeeded() {
        AbstractC1069060doj abstractC1069060doj;
        SharePackage sharePackageLIZIZ;
        Bundle extras;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window = getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 5894);
        }
        C1069070dok c1069070dok = this.panelModel;
        if (c1069070dok != null && (abstractC1069060doj = c1069070dok.l) != null && (sharePackageLIZIZ = abstractC1069060doj.LIZIZ()) != null && (extras = sharePackageLIZIZ.getExtras()) != null && extras.getBoolean("need_clip_window")) {
            Window window2 = getWindow();
            if (window2 != null) {
                window2.setLayout(C1098904Bk.LIZIZ(375), -1);
                window2.setGravity(80);
                window2.getAttributes().gravity = 8388613;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, 32);
            }
            setCancelable(false);
            View viewFindViewById = findViewById(R.id.v9__res_0x7f0a9185);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() throws JSONException {
        SharePanelModel sharePanelModel;
        C1086920eHX c1086920eHXLJIIJ;
        InterfaceC1084240eDD interfaceC1084240eDD;
        AbstractC1069060doj abstractC1069060doj;
        if (this.isDismissed) {
            return;
        }
        IExternalShareService shareService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getShareService();
        C1069070dok c1069070dok = this.panelModel;
        SharePackage sharePackageLIZIZ = null;
        if (c1069070dok != null && (abstractC1069060doj = c1069070dok.l) != null) {
            sharePackageLIZIZ = abstractC1069060doj.LIZIZ();
        }
        shareService.LJIL(this, "a1128.b843995", 3, sharePackageLIZIZ, "LandscapeShareDialogPanel");
        QUIModule qUIModule = this.mRootUIModule;
        if (qUIModule != null) {
            qUIModule.getUiManager().unbind(qUIModule.getClass());
        }
        C1069070dok c1069070dok2 = this.panelModel;
        if ((c1069070dok2 instanceof SharePanelModel) && (sharePanelModel = (SharePanelModel) c1069070dok2) != null && (c1086920eHXLJIIJ = sharePanelModel.LJIIJ()) != null && (interfaceC1084240eDD = c1086920eHXLJIIJ.LJII) != null) {
            interfaceC1084240eDD.LIZIZ(this.incontext, c1086920eHXLJIIJ.LJFF);
        }
        super.dismiss();
        this.isDismissed = true;
    }

    @Override // X.InterfaceC1087000eHf
    public void setDiaFragment(AbsFragmentInfer absFragmentInfer) {
        this.diaFragment = absFragmentInfer;
    }

    public final void setPanelModel(C1069070dok c1069070dok) {
        this.panelModel = c1069070dok;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_sharefeed_dialog_landscape_LandscapeShareDialogPanel_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(SideslipSharePanel sideslipSharePanel) {
        super.show();
        DialogLancet.injectIfEnable(sideslipSharePanel);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_sharefeed_dialog_landscape_LandscapeShareDialogPanel_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(SideslipSharePanel sideslipSharePanel) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_sharefeed_dialog_landscape_LandscapeShareDialogPanel_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(sideslipSharePanel);
        C1254790ieI.LIZ(sideslipSharePanel);
    }

    public final void init(C1069070dok model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.panelModel = model;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_sharefeed_dialog_landscape_LandscapeShareDialogPanel_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(SideslipSharePanel sideslipSharePanel) {
        Intrinsics.checkNotNull(sideslipSharePanel, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(sideslipSharePanel);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(sideslipSharePanel);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_sharefeed_dialog_landscape_LandscapeShareDialogPanel_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(sideslipSharePanel);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_sharefeed_dialog_landscape_LandscapeShareDialogPanel_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(SideslipSharePanel sideslipSharePanel) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_sharefeed_dialog_landscape_LandscapeShareDialogPanel_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(sideslipSharePanel);
        } else {
            ModalEventMonitor.record(3, sideslipSharePanel.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_sharefeed_dialog_landscape_LandscapeShareDialogPanel_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(sideslipSharePanel);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_sharefeed_dialog_landscape_LandscapeShareDialogPanel_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(SideslipSharePanel sideslipSharePanel) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_sharefeed_dialog_landscape_LandscapeShareDialogPanel_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(sideslipSharePanel);
        if (sideslipSharePanel instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((sideslipSharePanel instanceof BottomSheetDialog) || (sideslipSharePanel instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (sideslipSharePanel.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(sideslipSharePanel, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(sideslipSharePanel);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_sharefeed_dialog_landscape_LandscapeShareDialogPanel_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(SideslipSharePanel sideslipSharePanel) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_sharefeed_dialog_landscape_LandscapeShareDialogPanel_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(sideslipSharePanel);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((sideslipSharePanel instanceof Dialog) && sideslipSharePanel != null) {
                C2252541CzJ.LIZIZ.LIZJ(sideslipSharePanel);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (sideslipSharePanel instanceof Dialog) && sideslipSharePanel != null) {
                c2252541CzJ.LJIIIIZZ(sideslipSharePanel);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (sideslipSharePanel instanceof Dialog) && sideslipSharePanel != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(sideslipSharePanel);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (sideslipSharePanel instanceof Dialog) && sideslipSharePanel != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(sideslipSharePanel));
        }
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.base.SideslipDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        SharePackage sharePackageLIZIZ;
        AbstractC1069060doj abstractC1069060doj;
        super.onCreate(bundle);
        IExternalShareService shareService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getShareService();
        C1069070dok c1069070dok = this.panelModel;
        if (c1069070dok != null && (abstractC1069060doj = c1069070dok.l) != null) {
            sharePackageLIZIZ = abstractC1069060doj.LIZIZ();
        } else {
            sharePackageLIZIZ = null;
        }
        shareService.LJIL(this, "a1128.b843995", 1, sharePackageLIZIZ, "LandscapeShareDialogPanel");
        C1069070dok c1069070dok2 = this.panelModel;
        if (c1069070dok2 != null) {
            PanelBuilder$buildPanel$1 panelBuilder$buildPanel$1LIZ = C1069130doq.LIZ(c1069070dok2);
            this.uiManager.init((QUIModule) panelBuilder$buildPanel$1LIZ, this.incontext, true);
            Fragment fragment = this.fragment;
            if (fragment != null) {
                this.uiManager.setFragment(fragment);
            }
            setContentView(this.uiManager.rootView());
            c1069070dok2.e = this;
            c1069070dok2.g = this.uiManager.rootView();
            this.uiManager.bind(PanelBuilder$buildPanel$1.class, c1069070dok2);
            this.mRootUIModule = panelBuilder$buildPanel$1LIZ;
            addTouchOutsideTalkBack();
            clipWindowAndHideTouchOutsideWhenNeeded();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeShareDialogPanel(Context incontext, Fragment fragment, int i) {
        super(incontext, i);
        Intrinsics.checkNotNullParameter(incontext, "incontext");
        this.incontext = incontext;
        this.fragment = fragment;
        this.uiManager = new QUIManager();
    }
}
