package com.ss.android.ugc.aweme.share.qrcode;

import X.C1069070dok;
import X.C1086920eHX;
import X.C811450Vlc;
import X.C853520XTn;
import X.InterfaceC1084240eDD;
import X.InterfaceC1087000eHf;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.challenge.ui.behavior.LockableBottomSheetBehavior;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.sharefeed.impl.ShareFeedImpl;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import com.ss.android.ugc.aweme.sharer.panelmodel.PanelBuilder$buildPanel$1;
import com.ss.android.ugc.aweme.sharer.utils.AbsFragmentInfer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class DialogPanel extends BottomSheetDialog implements InterfaceC1087000eHf {
    public AbsFragmentInfer diaFragment;
    public LockableBottomSheetBehavior<FrameLayout> dialogBehavior;
    public final Fragment fragment;
    public final Context inContext;
    public boolean isCancelOnTouchOutSide;
    public boolean isDismissed;
    public QUIModule mRootUIModule;
    public final C1069070dok panelModel;
    public final QUIManager uiManager;

    public AbsFragmentInfer getDiaFragment() {
        return this.diaFragment;
    }

    public final LockableBottomSheetBehavior<FrameLayout> getDialogBehavior() {
        return this.dialogBehavior;
    }

    public final Fragment getFragment() {
        return this.fragment;
    }

    public final C1069070dok getPanelModel() {
        return this.panelModel;
    }

    public final boolean isCancelOnTouchOutSide() {
        return this.isCancelOnTouchOutSide;
    }

    @Override // X.InterfaceC1087000eHf
    public AbsFragmentInfer getDialogFragment() {
        return getDiaFragment();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStart() {
        LockableBottomSheetBehavior<FrameLayout> lockableBottomSheetBehavior;
        INVOKESPECIAL_com_ss_android_ugc_aweme_share_qrcode_DialogPanel_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        LockableBottomSheetBehavior<FrameLayout> lockableBottomSheetBehavior2 = this.dialogBehavior;
        if (lockableBottomSheetBehavior2 != null && lockableBottomSheetBehavior2.getState() == 5 && (lockableBottomSheetBehavior = this.dialogBehavior) != null) {
            lockableBottomSheetBehavior.setState(4);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        InterfaceC1084240eDD interfaceC1084240eDD;
        if (this.isDismissed) {
            return;
        }
        QUIModule qUIModule = this.mRootUIModule;
        if (qUIModule != null) {
            qUIModule.getUiManager().unbind(qUIModule.getClass());
        }
        C1069070dok c1069070dok = this.panelModel;
        Intrinsics.checkNotNull(c1069070dok, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel");
        C1086920eHX c1086920eHXLJIIJ = ((SharePanelModel) c1069070dok).LJIIJ();
        if (c1086920eHXLJIIJ != null && (interfaceC1084240eDD = c1086920eHXLJIIJ.LJII) != null) {
            interfaceC1084240eDD.LIZIZ(this.inContext, ((SharePanelModel) this.panelModel).LJIIJ().LJFF);
        }
        super.dismiss();
        this.isDismissed = true;
    }

    public final void setCancelOnTouchOutSide(boolean z) {
        this.isCancelOnTouchOutSide = z;
    }

    @Override // X.InterfaceC1087000eHf
    public void setDiaFragment(AbsFragmentInfer absFragmentInfer) {
        this.diaFragment = absFragmentInfer;
    }

    public final void setDialogBehavior(LockableBottomSheetBehavior<FrameLayout> lockableBottomSheetBehavior) {
        this.dialogBehavior = lockableBottomSheetBehavior;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        this.isCancelOnTouchOutSide = z;
    }

    public final void setDialogTouch(boolean z) {
        LockableBottomSheetBehavior<FrameLayout> lockableBottomSheetBehavior = this.dialogBehavior;
        if (lockableBottomSheetBehavior != null) {
            lockableBottomSheetBehavior.a = z;
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_share_qrcode_DialogPanel_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(BottomSheetDialog bottomSheetDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(bottomSheetDialog);
        }
        super.onStart();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void setCancelable(boolean z) {
        super.setCancelable(z);
        LockableBottomSheetBehavior<FrameLayout> lockableBottomSheetBehavior = this.dialogBehavior;
        if (lockableBottomSheetBehavior != null) {
            lockableBottomSheetBehavior.setHideable(z);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        CoordinatorLayout.LayoutParams layoutParams;
        super.onCreate(bundle);
        PanelBuilder$buildPanel$1 panelBuilder$buildPanel$1LJIILJJIL = ShareFeedImpl.LJJI().LJIILJJIL(this.panelModel);
        this.uiManager.init((QUIModule) panelBuilder$buildPanel$1LJIILJJIL, this.inContext, true);
        Fragment fragment = this.fragment;
        if (fragment != null) {
            this.uiManager.setFragment(fragment);
        }
        setContentView(this.uiManager.rootView());
        View viewFindViewById = findViewById(R.id.ehu);
        ViewGroup.LayoutParams layoutParams2 = null;
        if (viewFindViewById != null) {
            layoutParams2 = viewFindViewById.getLayoutParams();
        }
        if ((layoutParams2 instanceof CoordinatorLayout.LayoutParams) && (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) != null) {
            LockableBottomSheetBehavior<FrameLayout> lockableBottomSheetBehavior = new LockableBottomSheetBehavior<>();
            lockableBottomSheetBehavior.a = true;
            this.dialogBehavior = lockableBottomSheetBehavior;
            layoutParams.setBehavior(lockableBottomSheetBehavior);
        }
        C1069070dok c1069070dok = this.panelModel;
        c1069070dok.e = this;
        c1069070dok.g = this.uiManager.rootView();
        Window window = getWindow();
        if (window != null) {
            C853520XTn.LJIILL(window);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.uiManager.rootView(), R.id.x5g);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 3856));
        }
        this.uiManager.bind(panelBuilder$buildPanel$1LJIILJJIL.getClass(), this.panelModel);
        this.mRootUIModule = panelBuilder$buildPanel$1LJIILJJIL;
        C811450Vlc.LIZ(this, this.uiManager.rootView(), true, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogPanel(Context inContext, Fragment fragment, C1069070dok panelModel, int i) {
        super(inContext, i);
        Intrinsics.checkNotNullParameter(inContext, "inContext");
        Intrinsics.checkNotNullParameter(panelModel, "panelModel");
        this.inContext = inContext;
        this.fragment = fragment;
        this.panelModel = panelModel;
        this.uiManager = new QUIManager();
    }
}
