package com.ss.android.ugc.aweme.search.common.base;

import X.C1185410gqO;
import X.C1199480hD5;
import X.InterfaceC1185400gqN;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.android.material.bottomsheet.ECBottomSheetBehavior;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.search.common.utils.DisplayUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public abstract class BaseBottomSheetDialogFragment extends BottomSheetDialogFragment implements QViewModelOwner, SceneInterface {
    public static final C1185410gqO Companion = new Object() { // from class: X.0gqO
    };
    public BottomSheetBehavior<View> behavior;
    public int dialogHeight;
    public boolean enablePullToFullPage;
    public boolean enablePullUpExpand;
    public boolean hasInflate;
    public InterfaceC1185400gqN onBottomSheetCallback;
    public QUIModule rootModule;
    public int screenHeight;
    public View sheetView;
    public final QUIManager uiManager = new QUIManager();
    public final Lazy bindModuleForOnlyOnce$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 796));
    public float floatScreen = 0.73f;
    public boolean enablePullDownClose = true;
    public boolean enableCollapseState = true;
    public boolean enableTransparent = true;
    public boolean enableBgClick = true;

    public abstract QUIModule createRootModule(LayoutInflater layoutInflater, ViewGroup viewGroup);

    public int getHeight() {
        return -1;
    }

    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/common/base/BaseBottomSheetDialogFragment";
    }

    public String getSceneSimpleName() {
        return "BaseBottomSheetDialogFragment";
    }

    public abstract int getState();

    public abstract void onOutSideClick();

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        super.dismissAllowingStateLoss();
    }

    public final BottomSheetBehavior<View> getBehavior() {
        return this.behavior;
    }

    public final boolean getEnableBgClick() {
        return this.enableBgClick;
    }

    public final boolean getEnableCollapseState() {
        return this.enableCollapseState;
    }

    public final boolean getEnablePullDownClose() {
        return this.enablePullDownClose;
    }

    public final boolean getEnablePullToFullPage() {
        return this.enablePullToFullPage;
    }

    public final boolean getEnablePullUpExpand() {
        return this.enablePullUpExpand;
    }

    public final boolean getEnableTransparent() {
        return this.enableTransparent;
    }

    public final float getFloatScreen() {
        return this.floatScreen;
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

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        try {
            super.dismissAllowingStateLoss();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.ba.bas86", "disall1sta1los", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final int getDialogHeight() {
        if (this.dialogHeight == 0) {
            return (int) (getScreenHeight() * this.floatScreen);
        }
        return getDialogHeight();
    }

    public final int getScreenHeight() {
        if (this.screenHeight == 0) {
            DisplayUtils.ScreenType screenType = DisplayUtils.LIZ;
            return DisplayUtils.LIZ(getContext());
        }
        return getScreenHeight();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        Boolean boolValueOf;
        super.onResume();
        try {
            View view = getView();
            if (view != null) {
                boolValueOf = Boolean.valueOf(TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0gqL
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Window window;
                        Function1<? super String, Unit> function1 = C1179070ggA.LIZ;
                        if (function1 != null) {
                            function1.invoke("topTabMall");
                        }
                        Dialog dialog = this.a.getDialog();
                        if (dialog != null && (window = dialog.getWindow()) != null) {
                            window.setWindowAnimations(R.style.__res_0x7f120463);
                        }
                    }
                }, 300L));
            } else {
                boolValueOf = null;
            }
            Result.m1866constructorimpl(boolValueOf);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.ba.bas86", "ores3", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        int peekHeight;
        ECBottomSheetBehavior eCBottomSheetBehavior;
        AppCompatDelegate delegate;
        super.onStart();
        ECSearchBottomSheetDialog eCSearchBottomSheetDialog = (ECSearchBottomSheetDialog) getDialog();
        if (eCSearchBottomSheetDialog != null) {
            eCSearchBottomSheetDialog.setCanceledOnTouchOutside(this.enableBgClick);
        }
        View viewFindViewById = null;
        if (eCSearchBottomSheetDialog != null && (delegate = eCSearchBottomSheetDialog.getDelegate()) != null) {
            viewFindViewById = delegate.findViewById(R.id.ehu);
        }
        this.sheetView = viewFindViewById;
        if (viewFindViewById != null) {
            if (eCSearchBottomSheetDialog != null) {
                eCSearchBottomSheetDialog.setBackground(this.enableTransparent);
            }
            boolean z = false;
            viewFindViewById.setBackground(new ColorDrawable(0));
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            layoutParams.width = -1;
            if (this.enablePullUpExpand) {
                peekHeight = getHeight();
            } else {
                peekHeight = getPeekHeight();
            }
            layoutParams.height = peekHeight;
            ECBottomSheetBehavior eCBottomSheetBehaviorFrom = ECBottomSheetBehavior.Companion.from(viewFindViewById);
            this.behavior = eCBottomSheetBehaviorFrom;
            if (eCBottomSheetBehaviorFrom != null) {
                eCBottomSheetBehaviorFrom.setSkipCollapsed(this.enableCollapseState);
            }
            BottomSheetBehavior<View> bottomSheetBehavior = this.behavior;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.setState(getState());
            }
            BottomSheetBehavior<View> bottomSheetBehavior2 = this.behavior;
            if (bottomSheetBehavior2 != null) {
                bottomSheetBehavior2.setHideable(this.enablePullDownClose);
            }
            BottomSheetBehavior<View> bottomSheetBehavior3 = this.behavior;
            if (bottomSheetBehavior3 != null) {
                bottomSheetBehavior3.setPeekHeight(getPeekHeight());
            }
            BottomSheetBehavior<View> bottomSheetBehavior4 = this.behavior;
            if ((bottomSheetBehavior4 instanceof ECBottomSheetBehavior) && (eCBottomSheetBehavior = (ECBottomSheetBehavior) bottomSheetBehavior4) != null) {
                if (this.enablePullDownClose && this.enablePullUpExpand && this.enablePullToFullPage) {
                    z = true;
                }
                eCBottomSheetBehavior.setEnablePullToFull(z);
            }
            BottomSheetBehavior<View> bottomSheetBehavior5 = this.behavior;
            if (bottomSheetBehavior5 != null) {
                bottomSheetBehavior5.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0gqM
                    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                    public final void onSlide(View bottomSheet, float f) {
                        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                        InterfaceC1185400gqN interfaceC1185400gqN = this.LIZ.onBottomSheetCallback;
                        if (interfaceC1185400gqN != null) {
                            interfaceC1185400gqN.LIZ(bottomSheet, f);
                        }
                    }

                    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                    public final void onStateChanged(View bottomSheet, int i) {
                        ECBottomSheetBehavior eCBottomSheetBehavior2;
                        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                        InterfaceC1185400gqN interfaceC1185400gqN = this.LIZ.onBottomSheetCallback;
                        if (interfaceC1185400gqN != null) {
                            interfaceC1185400gqN.onStateChanged(bottomSheet, i);
                        }
                        BottomSheetBehavior<View> behavior = this.LIZ.getBehavior();
                        if ((behavior instanceof ECBottomSheetBehavior) && (eCBottomSheetBehavior2 = (ECBottomSheetBehavior) behavior) != null) {
                            eCBottomSheetBehavior2.setCurrentState(i);
                        }
                    }
                });
            }
        }
    }

    public final void setBehavior(BottomSheetBehavior<View> bottomSheetBehavior) {
        this.behavior = bottomSheetBehavior;
    }

    public final void setDialogHeight(int i) {
        this.dialogHeight = i;
    }

    public final void setEnableBgClick(boolean z) {
        this.enableBgClick = z;
    }

    public final void setEnablePullToFullPage(boolean z) {
        this.enablePullToFullPage = z;
    }

    public final void setEnablePullUpExpand(boolean z) {
        this.enablePullUpExpand = z;
    }

    public final void setEnableTransparent(boolean z) {
        this.enableTransparent = z;
    }

    public final void setFloatScreen(float f) {
        this.floatScreen = f;
    }

    public final void setOnBottomSheetCallback(InterfaceC1185400gqN interfaceC1185400gqN) {
        this.onBottomSheetCallback = interfaceC1185400gqN;
    }

    public final void setScreenHeight(int i) {
        this.screenHeight = i;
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

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return new ECSearchBottomSheetDialog(contextRequireContext, R.style.__res_0x7f120514, new ALambdaS857S0100000_26(this, 797));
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
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (!this.hasInflate) {
            QUIManager qUIManager = this.uiManager;
            QUIModule qUIModuleOnCreateRootModule = onCreateRootModule(inflater, viewGroup);
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            C1199480hD5.LIZ(qUIManager, qUIModuleOnCreateRootModule, contextRequireContext, this);
            this.hasInflate = true;
        }
        return this.uiManager.rootView();
    }
}
