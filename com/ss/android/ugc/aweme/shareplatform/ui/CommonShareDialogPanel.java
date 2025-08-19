package com.ss.android.ugc.aweme.shareplatform.ui;

import X.C03HC;
import X.C0XDY;
import X.C1065070diI;
import X.C1069070dok;
import X.C1069130doq;
import X.C1081060e85;
import X.C1086920eHX;
import X.C1088190eJa;
import X.C1092690eQq;
import X.C1254790ieI;
import X.C1273204rn;
import X.C1865307Ce;
import X.C202371140g;
import X.C20648415kF;
import X.C21337418Vl;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C2256591DDy;
import X.C811450Vlc;
import X.C853520XTn;
import X.InterfaceC1084240eDD;
import X.InterfaceC1087000eHf;
import X.InterfaceC2256481DDn;
import Y.AObjectS162S0100000_24;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.challenge.ui.behavior.LockableBottomSheetBehavior;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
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
import com.ss.android.ugc.aweme.sharer.abtest.SharePanelMemoryFix;
import com.ss.android.ugc.aweme.sharer.panelmodel.PanelBuilder$buildPanel$1;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.utils.AbsFragmentInfer;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public class CommonShareDialogPanel extends BottomSheetDialog implements InterfaceC1087000eHf, InterfaceC2256481DDn {
    public static final C1092690eQq Companion = new Object() { // from class: X.0eQq
    };
    public final String btm;
    public AbsFragmentInfer diaFragment;
    public long dialogShowTimeStamp;
    public final Fragment fragment;
    public final Context inContext;
    public int inputMode;
    public boolean isDismissed;
    public final boolean isTwoLine;
    public QUIModule mRootUIModule;
    public C1069070dok panelModel;
    public final String sence;
    public boolean slideDismiss;
    public final int style;
    public Observer<C21337418Vl> topViewObserver;
    public final QUIManager uiManager;

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    public final void needNotSlideDismiss() {
        this.slideDismiss = false;
    }

    public String getBtm() {
        return this.btm;
    }

    public AbsFragmentInfer getDiaFragment() {
        return this.diaFragment;
    }

    public final Fragment getFragment() {
        return this.fragment;
    }

    public final C1069070dok getPanelModel() {
        return this.panelModel;
    }

    public String getSence() {
        return this.sence;
    }

    @Override // X.InterfaceC1087000eHf
    public AbsFragmentInfer getDialogFragment() {
        return getDiaFragment();
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return C1273204rn.LIZ();
    }

    private final void disableBehavior() {
        CoordinatorLayout.LayoutParams layoutParams;
        View viewFindViewById = findViewById(R.id.ehu);
        ViewGroup.LayoutParams layoutParams2 = null;
        if (viewFindViewById != null) {
            layoutParams2 = viewFindViewById.getLayoutParams();
        }
        if ((layoutParams2 instanceof CoordinatorLayout.LayoutParams) && (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) != null) {
            LockableBottomSheetBehavior lockableBottomSheetBehavior = new LockableBottomSheetBehavior();
            lockableBottomSheetBehavior.a = true;
            layoutParams.setBehavior(lockableBottomSheetBehavior);
        }
    }

    private final void fixEmojiPanel() {
        SharePanelModel sharePanelModel;
        C1069070dok c1069070dok = this.panelModel;
        View view = null;
        if ((c1069070dok instanceof SharePanelModel) && (sharePanelModel = (SharePanelModel) c1069070dok) != null && sharePanelModel.o) {
            Object parent = this.uiManager.rootView().getParent();
            if (parent instanceof View) {
                view = (View) parent;
            }
            BottomSheetBehavior.from(view).setSkipCollapsed(true);
            this.inputMode |= 48;
            Window window = getWindow();
            if (window != null) {
                window.setSoftInputMode(this.inputMode);
            }
        }
    }

    public final void listenDismissEvent() {
        C1081060e85 c1081060e85;
        MutableLiveData<Boolean> mutableLiveData;
        try {
            if (getDiaFragment() == null) {
                return;
            }
            C1069070dok c1069070dok = this.panelModel;
            if (c1069070dok != null && (c1081060e85 = (C1081060e85) C1065070diI.LIZ(c1069070dok, C1081060e85.class, getDiaFragment())) != null && (mutableLiveData = c1081060e85.d) != null) {
                mutableLiveData.setValue(Boolean.TRUE);
            }
            CrashlyticsWrapper.log("ShareDialogPanel", "registerTouchEventListener dismiss event");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha13.ui.com69", "lis2dise", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void listenTouchEvent() {
        C1081060e85 c1081060e85;
        MutableLiveData<Boolean> mutableLiveData;
        try {
            if (getDiaFragment() == null) {
                return;
            }
            C1069070dok c1069070dok = this.panelModel;
            if (c1069070dok != null && (c1081060e85 = (C1081060e85) C1065070diI.LIZ(c1069070dok, C1081060e85.class, getDiaFragment())) != null && (mutableLiveData = c1081060e85.c) != null) {
                mutableLiveData.setValue(Boolean.TRUE);
            }
            CrashlyticsWrapper.log("ShareDialogPanel", "registerTouchEventListener onTouch event");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha13.ui.com69", "lis2toe", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        SharePanelModel sharePanelModel;
        C1086920eHX c1086920eHXLJIIJ;
        INVOKESPECIAL_com_ss_android_ugc_aweme_shareplatform_ui_CommonShareDialogPanel_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        IExternalShareService shareService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getShareService();
        String btm = getBtm();
        C1069070dok c1069070dok = this.panelModel;
        SharePackage sharePackage = null;
        if ((c1069070dok instanceof SharePanelModel) && (sharePanelModel = (SharePanelModel) c1069070dok) != null && (c1086920eHXLJIIJ = sharePanelModel.LJIIJ()) != null) {
            sharePackage = c1086920eHXLJIIJ.LJFF;
        }
        shareService.LJIL(this, btm, 2, sharePackage, "CommonShareDialogPanel");
    }

    private final void registerKeyBoardListener() {
        LifecycleOwner activity;
        try {
            if (getDiaFragment() != null) {
                C1069070dok c1069070dok = this.panelModel;
                View view = null;
                if (c1069070dok != null && c1069070dok.g != null) {
                    Lazy lazy = SharePanelMemoryFix.LIZ;
                    if (((Boolean) SharePanelMemoryFix.LIZ.getValue()).booleanValue()) {
                        activity = getDiaFragment();
                    } else {
                        AbsFragmentInfer diaFragment = getDiaFragment();
                        if (diaFragment != null) {
                            activity = diaFragment.getActivity();
                        } else {
                            activity = null;
                        }
                    }
                    C1069070dok c1069070dok2 = this.panelModel;
                    if (c1069070dok2 != null) {
                        view = c1069070dok2.g;
                    }
                    KeyboardUtils.LIZ(activity, view, new C0XDY() { // from class: X.0e90
                        @Override // X.C0XDY
                        public final void onHide() {
                            C1081060e85 c1081060e85;
                            MutableLiveData<Boolean> mutableLiveData;
                            C1069070dok panelModel = this.LIZ.getPanelModel();
                            if (panelModel != null && (c1081060e85 = (C1081060e85) C1065070diI.LIZ(panelModel, C1081060e85.class, this.LIZ.getDiaFragment())) != null && (mutableLiveData = c1081060e85.a) != null) {
                                mutableLiveData.setValue(Boolean.FALSE);
                            }
                            CrashlyticsWrapper.log(4, "ShareDialogPanel", " observer key board on hide ");
                        }

                        @Override // X.C0XDY
                        public final void onShow() {
                            C1081060e85 c1081060e85;
                            MutableLiveData<Boolean> mutableLiveData;
                            C1069070dok panelModel = this.LIZ.getPanelModel();
                            if (panelModel != null && (c1081060e85 = (C1081060e85) C1065070diI.LIZ(panelModel, C1081060e85.class, this.LIZ.getDiaFragment())) != null && (mutableLiveData = c1081060e85.a) != null) {
                                mutableLiveData.setValue(Boolean.TRUE);
                            }
                            CrashlyticsWrapper.log(4, "ShareDialogPanel", " observer key board on show ");
                        }
                    });
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha13.ui.com69", "regkboalis", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() throws JSONException {
        SharePackage sharePackage;
        View view;
        View rootView;
        SharePanelModel sharePanelModel;
        C1086920eHX c1086920eHXLJIIJ;
        InterfaceC1084240eDD interfaceC1084240eDD;
        SharePanelModel sharePanelModel2;
        C1086920eHX c1086920eHXLJIIJ2;
        if (this.isDismissed) {
            return;
        }
        IExternalShareService shareService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getShareService();
        String btm = getBtm();
        C1069070dok c1069070dok = this.panelModel;
        if ((c1069070dok instanceof SharePanelModel) && (sharePanelModel2 = (SharePanelModel) c1069070dok) != null && (c1086920eHXLJIIJ2 = sharePanelModel2.LJIIJ()) != null) {
            sharePackage = c1086920eHXLJIIJ2.LJFF;
        } else {
            sharePackage = null;
        }
        shareService.LJIL(this, btm, 3, sharePackage, "CommonShareDialogPanel");
        C202371140g.LIZJ(C202371140g.LIZ, "video_share", 0L, null, 6);
        QUIModule qUIModule = this.mRootUIModule;
        if (qUIModule != null) {
            qUIModule.getUiManager().unbind(qUIModule.getClass());
        }
        C1069070dok c1069070dok2 = this.panelModel;
        if ((c1069070dok2 instanceof SharePanelModel) && (sharePanelModel = (SharePanelModel) c1069070dok2) != null && (c1086920eHXLJIIJ = sharePanelModel.LJIIJ()) != null && (interfaceC1084240eDD = c1086920eHXLJIIJ.LJII) != null) {
            interfaceC1084240eDD.LIZLLL(Long.valueOf(System.currentTimeMillis() - this.dialogShowTimeStamp), this.panelModel, c1086920eHXLJIIJ.LJFF, this.inContext);
        }
        C1069070dok c1069070dok3 = this.panelModel;
        if (c1069070dok3 != null && (view = c1069070dok3.g) != null && (rootView = view.getRootView()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("root view ");
            sb.append(rootView);
            CrashlyticsWrapper.log("ShareDialogPanel", StringBuilderCache.release(sb));
            KeyboardUtils.dismissKeyboard(rootView);
        }
        super.dismiss();
        this.isDismissed = true;
        listenDismissEvent();
        EventBusWrapper.unregister(this);
        Observer<C21337418Vl> observer = this.topViewObserver;
        if (observer != null) {
            Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
            C03HC.LIZ().LIZIZ.removeObserver(observer);
        }
        this.topViewObserver = null;
        EventBusWrapper.post(new Object() { // from class: X.0eQy
        });
        C1088190eJa.LIZIZ.LJ(this.inContext);
    }

    @Override // X.InterfaceC1087000eHf
    public void setDiaFragment(AbsFragmentInfer absFragmentInfer) {
        this.diaFragment = absFragmentInfer;
    }

    public final void setInputMode(int i) {
        this.inputMode = i;
    }

    public final void setPanelModel(C1069070dok c1069070dok) {
        this.panelModel = c1069070dok;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_shareplatform_ui_CommonShareDialogPanel_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        super.show();
        DialogLancet.injectIfEnable(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_shareplatform_ui_CommonShareDialogPanel_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_shareplatform_ui_CommonShareDialogPanel_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog);
        C1254790ieI.LIZ(bottomSheetDialog);
    }

    public final void onTopViewStateChange(C21337418Vl c21337418Vl) throws JSONException {
        if (c21337418Vl != null && c21337418Vl.LIZ) {
            dismiss();
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_shareplatform_ui_CommonShareDialogPanel_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BottomSheetDialog bottomSheetDialog) {
        Intrinsics.checkNotNull(bottomSheetDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_shareplatform_ui_CommonShareDialogPanel_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_shareplatform_ui_CommonShareDialogPanel_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BottomSheetDialog bottomSheetDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_shareplatform_ui_CommonShareDialogPanel_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        } else {
            ModalEventMonitor.record(3, bottomSheetDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_shareplatform_ui_CommonShareDialogPanel_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_shareplatform_ui_CommonShareDialogPanel_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_shareplatform_ui_CommonShareDialogPanel_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(bottomSheetDialog);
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

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (!this.isDismissed) {
            try {
                listenTouchEvent();
                return super.dispatchTouchEvent(ev);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha13.ui.com69", "dis2toe", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log(6, "ShareDialogPanel", "dispatchTouchEvent error " + e);
            }
        }
        return false;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_shareplatform_ui_CommonShareDialogPanel_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_shareplatform_ui_CommonShareDialogPanel_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bottomSheetDialog);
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
        String str;
        Observer<C21337418Vl> observer;
        SharePanelModel sharePanelModel;
        C1086920eHX c1086920eHXLJIIJ;
        SharePanelModel sharePanelModel2;
        C1086920eHX c1086920eHXLJIIJ2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate dialog type = ");
        sb.append(this);
        sb.append(" scene = ");
        C1069070dok c1069070dok = this.panelModel;
        SharePackage sharePackage = null;
        if ((c1069070dok instanceof SharePanelModel) && (sharePanelModel2 = (SharePanelModel) c1069070dok) != null && (c1086920eHXLJIIJ2 = sharePanelModel2.LJIIJ()) != null) {
            str = c1086920eHXLJIIJ2.LJIJJ;
        } else {
            str = null;
        }
        sb.append(str);
        StringBuilderCache.release(sb);
        super.onCreate(bundle);
        C20648415kF.LJFF("share_dialog_rendering_time");
        IExternalShareService shareService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getShareService();
        String btm = getBtm();
        C1069070dok c1069070dok2 = this.panelModel;
        if ((c1069070dok2 instanceof SharePanelModel) && (sharePanelModel = (SharePanelModel) c1069070dok2) != null && (c1086920eHXLJIIJ = sharePanelModel.LJIIJ()) != null) {
            sharePackage = c1086920eHXLJIIJ.LJFF;
        }
        shareService.LJIL(this, btm, 1, sharePackage, "CommonShareDialogPanel");
        C1069070dok c1069070dok3 = this.panelModel;
        if (c1069070dok3 != null) {
            PanelBuilder$buildPanel$1 panelBuilder$buildPanel$1LIZ = C1069130doq.LIZ(c1069070dok3);
            this.uiManager.init((QUIModule) panelBuilder$buildPanel$1LIZ, this.inContext, true);
            Fragment fragment = this.fragment;
            if (fragment != null) {
                this.uiManager.setFragment(fragment);
            }
            setContentView(this.uiManager.rootView());
            if (!this.slideDismiss) {
                disableBehavior();
            }
            C1069070dok c1069070dok4 = this.panelModel;
            if (c1069070dok4 != null) {
                c1069070dok4.e = this;
                c1069070dok4.g = this.uiManager.rootView();
            }
            this.uiManager.bind(PanelBuilder$buildPanel$1.class, this.panelModel);
            this.mRootUIModule = panelBuilder$buildPanel$1LIZ;
            this.isDismissed = false;
            Window window = getWindow();
            if (window != null) {
                C853520XTn.LJIILL(window);
                window.setSoftInputMode(this.inputMode);
            }
            registerKeyBoardListener();
            C811450Vlc.LIZ(this, this.uiManager.rootView(), true, true);
            if (this.topViewObserver == null) {
                this.topViewObserver = new AObjectS162S0100000_24(this, 135);
            }
            Fragment fragment2 = this.fragment;
            if (fragment2 != null && (observer = this.topViewObserver) != null) {
                Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
                C03HC.LIZ().LIZIZ.observe(fragment2, observer, false);
            }
            fixEmojiPanel();
            this.dialogShowTimeStamp = System.currentTimeMillis();
            C20648415kF.LJ("share_dialog_rendering_time", new JSONObject());
        }
    }

    public final void init(C1069070dok panelModel, int i) {
        Intrinsics.checkNotNullParameter(panelModel, "panelModel");
        this.panelModel = panelModel;
        this.inputMode = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonShareDialogPanel(Context inContext, Fragment fragment, int i, boolean z) {
        String str;
        super(inContext, i);
        Intrinsics.checkNotNullParameter(inContext, "inContext");
        this.inContext = inContext;
        this.fragment = fragment;
        this.style = i;
        this.isTwoLine = z;
        this.uiManager = new QUIManager();
        this.slideDismiss = true;
        this.inputMode = 16;
        if (z) {
            str = "a1128.b98633";
        } else {
            str = "a1128.b90453";
        }
        this.btm = str;
        this.sence = "ShareDialogPanel";
    }

    public static /* synthetic */ void init$default(CommonShareDialogPanel commonShareDialogPanel, C1069070dok c1069070dok, int i, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                i = 16;
            }
            commonShareDialogPanel.init(c1069070dok, i);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: init");
    }
}
