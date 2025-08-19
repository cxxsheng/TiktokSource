package com.ss.android.ugc.aweme.search.vision.result;

import X.C1199480hD5;
import X.C1199610hDI;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.app.AppCompatDialog;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.search.common.utils.DisplayUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public abstract class PhotoBaseBottomSheetDialogFragment extends BottomSheetDialogFragment implements QViewModelOwner, SceneInterface {
    public static final C1199610hDI Companion = new Object() { // from class: X.0hDI
    };
    public BottomSheetBehavior<View> behavior;
    public CoordinatorLayout coordinator;
    public int dialogHeight;
    public boolean enablePullUpExpand;
    public boolean hasInflate;
    public QUIModule rootModule;
    public int screenHeight;
    public View sheetView;
    public final QUIManager uiManager = new QUIManager();
    public int lastBehaviorState = 4;
    public final Lazy bindModuleForOnlyOnce$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 984));
    public float floatScreen = 0.73f;
    public boolean enablePullDownClose = true;
    public boolean enableCollapseState = true;

    public abstract QUIModule createRootModule(LayoutInflater layoutInflater, ViewGroup viewGroup);

    public int getHeight() {
        return -1;
    }

    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/vision/result/PhotoBaseBottomSheetDialogFragment";
    }

    public String getSceneSimpleName() {
        return "PhotoBaseBottomSheetDialogFragment";
    }

    public abstract void onOutSideClick();

    public void showNow() {
    }

    public void showSharePanel(String filePath, String extra, String screenShotWithQr) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(screenShotWithQr, "screenShotWithQr");
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        dismissAllowingStateLoss();
    }

    public final BottomSheetBehavior<View> getBehavior() {
        return this.behavior;
    }

    public final CoordinatorLayout getCoordinator() {
        return this.coordinator;
    }

    public final boolean getEnableCollapseState() {
        return this.enableCollapseState;
    }

    public final boolean getEnablePullDownClose() {
        return this.enablePullDownClose;
    }

    public final boolean getEnablePullUpExpand() {
        return this.enablePullUpExpand;
    }

    public final float getFloatScreen() {
        return this.floatScreen;
    }

    public final int getLastBehaviorState() {
        return this.lastBehaviorState;
    }

    public final View getSheetView() {
        return this.sheetView;
    }

    private final Unit getBindModuleForOnlyOnce() {
        this.bindModuleForOnlyOnce$delegate.getValue();
        return Unit.INSTANCE;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    public int getPeekHeight() {
        return getDialogHeight();
    }

    private final int getScreenHeight() {
        if (this.screenHeight == 0) {
            DisplayUtils.ScreenType screenType = DisplayUtils.LIZ;
            return DisplayUtils.LIZ(getContext());
        }
        return getScreenHeight();
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        try {
            super.dismissAllowingStateLoss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.pho21", "disall1sta1los", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final int getDialogHeight() {
        if (this.dialogHeight == 0) {
            return (int) (getScreenHeight() * this.floatScreen);
        }
        return getDialogHeight();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        Window window;
        super.onResume();
        try {
            Dialog dialog = getDialog();
            if (dialog != null && (window = dialog.getWindow()) != null) {
                window.setWindowAnimations(R.style.__res_0x7f120465);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.pho21", "ores3", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void setOnOutSideClickListener() {
        AppCompatDialog appCompatDialog;
        AppCompatDelegate delegate;
        View viewFindViewById;
        Dialog dialog = getDialog();
        if ((dialog instanceof BottomSheetDialog) && (appCompatDialog = (AppCompatDialog) dialog) != null && (delegate = appCompatDialog.getDelegate()) != null && (viewFindViewById = delegate.findViewById(R.id.v9__res_0x7f0a9185)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 3704));
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        View viewFindViewById;
        int peekHeight;
        AppCompatDelegate delegate;
        AppCompatDelegate delegate2;
        super.onStart();
        if (this.sheetView == null) {
            BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) getDialog();
            if (bottomSheetDialog != null) {
                bottomSheetDialog.setCanceledOnTouchOutside(false);
            }
            CoordinatorLayout coordinatorLayout = null;
            if (bottomSheetDialog != null && (delegate2 = bottomSheetDialog.getDelegate()) != null) {
                viewFindViewById = delegate2.findViewById(R.id.ehu);
            } else {
                viewFindViewById = null;
            }
            this.sheetView = viewFindViewById;
            if (bottomSheetDialog != null && (delegate = bottomSheetDialog.getDelegate()) != null) {
                coordinatorLayout = (CoordinatorLayout) delegate.findViewById(R.id.d2u);
            }
            this.coordinator = coordinatorLayout;
            View view = this.sheetView;
            if (view != null) {
                view.setBackground(new ColorDrawable(0));
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.width = -1;
                if (this.enablePullUpExpand) {
                    peekHeight = getHeight();
                } else {
                    peekHeight = getPeekHeight();
                }
                layoutParams.height = peekHeight;
                BottomSheetBehavior<View> bottomSheetBehaviorFrom = BottomSheetBehavior.from(view);
                this.behavior = bottomSheetBehaviorFrom;
                if (bottomSheetBehaviorFrom != null) {
                    bottomSheetBehaviorFrom.setSkipCollapsed(this.enableCollapseState);
                }
                BottomSheetBehavior<View> bottomSheetBehavior = this.behavior;
                if (bottomSheetBehavior != null) {
                    bottomSheetBehavior.setState(this.lastBehaviorState);
                }
                BottomSheetBehavior<View> bottomSheetBehavior2 = this.behavior;
                if (bottomSheetBehavior2 != null) {
                    bottomSheetBehavior2.setHideable(this.enablePullDownClose);
                }
                BottomSheetBehavior<View> bottomSheetBehavior3 = this.behavior;
                if (bottomSheetBehavior3 != null) {
                    bottomSheetBehavior3.setPeekHeight(getPeekHeight());
                }
            }
        }
    }

    public final void setBehavior(BottomSheetBehavior<View> bottomSheetBehavior) {
        this.behavior = bottomSheetBehavior;
    }

    public final void setCoordinator(CoordinatorLayout coordinatorLayout) {
        this.coordinator = coordinatorLayout;
    }

    public final void setDialogHeight(int i) {
        this.dialogHeight = i;
    }

    public final void setEnablePullUpExpand(boolean z) {
        this.enablePullUpExpand = z;
    }

    public final void setFloatScreen(float f) {
        this.floatScreen = f;
    }

    public final void setLastBehaviorState(int i) {
        this.lastBehaviorState = i;
    }

    public final void setSheetView(View view) {
        this.sheetView = view;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f120514);
    }

    public final void setEnableCollapseState(boolean z) {
        BottomSheetBehavior<View> bottomSheetBehavior = this.behavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setSkipCollapsed(z);
        }
        this.enableCollapseState = z;
    }

    public final void setEnablePullDownClose(boolean z) {
        this.enablePullDownClose = z;
        BottomSheetBehavior<View> bottomSheetBehavior = this.behavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setHideable(z);
        }
    }

    private final QUIModule onCreateRootModule(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        QUIModule qUIModuleCreateRootModule = createRootModule(layoutInflater, viewGroup);
        this.rootModule = qUIModuleCreateRootModule;
        return qUIModuleCreateRootModule;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        getBindModuleForOnlyOnce();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (!this.hasInflate) {
            QUIManager qUIManager = this.uiManager;
            QUIModule qUIModuleOnCreateRootModule = onCreateRootModule(inflater, viewGroup);
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            C1199480hD5.LIZ(qUIManager, qUIModuleOnCreateRootModule, contextRequireContext, this);
            this.hasInflate = true;
            try {
                Dialog dialog = getDialog();
                if (dialog != null && (window = dialog.getWindow()) != null) {
                    window.setWindowAnimations(R.style.__res_0x7f120465);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.pho21", "ocv", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return this.uiManager.rootView();
    }
}
