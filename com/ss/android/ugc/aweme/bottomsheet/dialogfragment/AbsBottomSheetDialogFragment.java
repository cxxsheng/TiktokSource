package com.ss.android.ugc.aweme.bottomsheet.dialogfragment;

import X.AbstractC2281471EBq;
import X.C1567350qmQ;
import X.C1ED0;
import X.C1ED3;
import X.C1ED4;
import X.C2272711Dqk;
import X.C2282261EEr;
import X.C2282291EEu;
import X.C2282311EEw;
import X.C2282321EEx;
import X.InterfaceC2281461EBp;
import X.InterfaceC2282331EEy;
import Y.ACListenerS42S0100000_4;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.Display;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public abstract class AbsBottomSheetDialogFragment extends BottomSheetDialogFragment implements DialogInterface.OnShowListener, SceneInterface {
    public static final C2282321EEx Companion = new Object() { // from class: X.1EEx
    };
    public AdBottomSheetDialog adDialog;
    public C1ED0 behavior;
    public C2282291EEu behaviorHelper;
    public View bottomSheetMask;
    public View container;
    public View coordinator;
    public C1ED4 keyDownCallback;
    public ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener;
    public View parent;
    public View rootView;
    public View touchOutside;
    public int currentState = -1;
    public C1567350qmQ params = new C1567350qmQ();
    public List<AbstractC2281471EBq> stateChangeCallbackList = new ArrayList();
    public List<InterfaceC2282331EEy> behaviorListenerList = new ArrayList();
    public boolean adaptionBottomNavigationBar = true;
    public final C2282261EEr behaviorListener = new AbstractC2281471EBq() { // from class: X.1EEr
        @Override // X.AbstractC2281471EBq
        public final void LIZ(View bottomSheet, float f) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            Iterator<T> it = this.LIZ.getStateChangeCallbackList().iterator();
            while (it.hasNext()) {
                ((AbstractC2281471EBq) it.next()).LIZ(bottomSheet, f);
            }
        }

        @Override // X.AbstractC2281471EBq
        public final void LIZIZ(View bottomSheet, int i) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            this.LIZ.getBehaviorHelper().LIZ(i);
            if (i != 3 && i != 4) {
                if (i != 5) {
                    Iterator<T> it = this.LIZ.getStateChangeCallbackList().iterator();
                    while (it.hasNext()) {
                        ((AbstractC2281471EBq) it.next()).LIZIZ(bottomSheet, i);
                    }
                    return;
                } else {
                    if (this.LIZ.getCurrentState() == i) {
                        return;
                    }
                    this.LIZ.setCurrentState(i);
                    this.LIZ.getBottomSheetMask().setVisibility(8);
                    Iterator<T> it2 = this.LIZ.getStateChangeCallbackList().iterator();
                    while (it2.hasNext()) {
                        ((AbstractC2281471EBq) it2.next()).LIZIZ(bottomSheet, i);
                    }
                    this.LIZ.dismissAllowingStateLoss();
                    return;
                }
            }
            if (this.LIZ.getCurrentState() == i) {
                return;
            }
            this.LIZ.setCurrentState(i);
            Iterator<T> it3 = this.LIZ.getStateChangeCallbackList().iterator();
            while (it3.hasNext()) {
                ((AbstractC2281471EBq) it3.next()).LIZIZ(bottomSheet, i);
            }
        }
    };

    public C1ED0 createBehavior() {
        return null;
    }

    public abstract AdBottomSheetDialog createDialog();

    public abstract View createRootView();

    public abstract void doBusiness();

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/bottomsheet/dialogfragment/AbsBottomSheetDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AbsBottomSheetDialogFragment";
    }

    public final boolean getAdaptionBottomNavigationBar() {
        return this.adaptionBottomNavigationBar;
    }

    public final List<InterfaceC2282331EEy> getBehaviorListenerList() {
        return this.behaviorListenerList;
    }

    public final int getCurrentState() {
        return this.currentState;
    }

    public final C1ED4 getKeyDownCallback() {
        return this.keyDownCallback;
    }

    public final ViewTreeObserver.OnGlobalLayoutListener getOnGlobalLayoutListener() {
        return this.onGlobalLayoutListener;
    }

    public final C1567350qmQ getParams() {
        return this.params;
    }

    public final List<AbstractC2281471EBq> getStateChangeCallbackList() {
        return this.stateChangeCallbackList;
    }

    public void updateView() {
        updateViewPosition();
        updateMask();
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        getBehavior().setState(5);
    }

    public final AdBottomSheetDialog getAdDialog() {
        AdBottomSheetDialog adBottomSheetDialog = this.adDialog;
        if (adBottomSheetDialog != null) {
            return adBottomSheetDialog;
        }
        Intrinsics.throwUninitializedPropertyAccessException("adDialog");
        return null;
    }

    public final C1ED0 getBehavior() {
        C1ED0 c1ed0 = this.behavior;
        if (c1ed0 != null) {
            return c1ed0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("behavior");
        return null;
    }

    public final C2282291EEu getBehaviorHelper() {
        C2282291EEu c2282291EEu = this.behaviorHelper;
        if (c2282291EEu != null) {
            return c2282291EEu;
        }
        Intrinsics.throwUninitializedPropertyAccessException("behaviorHelper");
        return null;
    }

    public final View getBottomSheetMask() {
        View view = this.bottomSheetMask;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bottomSheetMask");
        return null;
    }

    public final View getContainer() {
        View view = this.container;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("container");
        return null;
    }

    public final View getCoordinator() {
        View view = this.coordinator;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("coordinator");
        return null;
    }

    public final View getParent() {
        View view = this.parent;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parent");
        return null;
    }

    public final View getRootView() {
        View view = this.rootView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rootView");
        return null;
    }

    private final void initKenDownListener() {
        C1ED3 c1ed3;
        List<C1ED4> backPressedListeners;
        KeyEvent.Callback dialog = getDialog();
        if ((dialog instanceof C1ED3) && (c1ed3 = (C1ED3) dialog) != null && (backPressedListeners = c1ed3.getBackPressedListeners()) != null) {
            backPressedListeners.add(new C1ED4() { // from class: X.1EEt
                @Override // X.C1ED4
                public final void onBackPressed() {
                    C1ED4 keyDownCallback = this.LIZ.getKeyDownCallback();
                    if (keyDownCallback != null) {
                        keyDownCallback.onBackPressed();
                    } else {
                        this.LIZ.getBehavior().setState(5);
                    }
                }
            });
        }
    }

    public final void initBehaviorListener() {
        getBehavior().LIZ(this.behaviorListener);
        getBehavior().LJ(new InterfaceC2281461EBp() { // from class: X.1EEs
            @Override // X.InterfaceC2281461EBp
            public final void LIZ(float f, View bottomSheet) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (Float.isNaN(f)) {
                    this.LIZ.getBottomSheetMask().setAlpha(1.0f);
                } else {
                    if (f <= 0.0f) {
                        return;
                    }
                    this.LIZ.getBottomSheetMask().setAlpha(1.0f - f);
                }
            }
        });
    }

    public final void initGlobalLayoutListener() {
        this.onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1EEv
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() throws Resources.NotFoundException {
                this.a.adaptionNavigationBar();
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getContainer().getViewTreeObserver(), this.onGlobalLayoutListener);
    }

    public final boolean isShowing() {
        if (this.behavior == null) {
            return false;
        }
        if (getBehavior().getState() != 4 && getBehavior().getState() != 3) {
            return false;
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        Iterator<T> it = this.behaviorListenerList.iterator();
        while (it.hasNext()) {
            ((InterfaceC2282331EEy) it.next()).LIZ(3);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        Iterator<T> it = this.behaviorListenerList.iterator();
        while (it.hasNext()) {
            ((InterfaceC2282331EEy) it.next()).LIZ(2);
        }
    }

    public final void updateMask() {
        if (this.params.LIZ.LIZIZ) {
            getBottomSheetMask().setVisibility(0);
        }
    }

    public final void updateViewPosition() {
        View coordinator = getCoordinator();
        ViewGroup.LayoutParams layoutParams = coordinator.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = this.params.LIZ.LIZLLL;
        coordinator.requestLayout();
    }

    private final boolean bindBehavior() {
        C1ED0 c1ed0CreateBehavior = createBehavior();
        if (c1ed0CreateBehavior != null) {
            getAdDialog().changeBehavior(c1ed0CreateBehavior, getParent());
        } else {
            C2272711Dqk c2272711Dqk = C1ED0.L3;
            View parent = getParent();
            c2272711Dqk.getClass();
            c1ed0CreateBehavior = C2272711Dqk.LIZ(parent);
        }
        setBehavior(c1ed0CreateBehavior);
        if (this.behavior == null) {
            return false;
        }
        setBehaviorHelper(createBehaviorHelper(getBehavior()));
        return true;
    }

    private final void initMask() throws Resources.NotFoundException {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContainer(), R.id.b_4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        setBottomSheetMask(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        adaptionNavigationBar();
        View parent = getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        View view = new View(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, ScreenUtils.getScreenHeight(view.getContext())));
        ((ViewGroup) parent).addView(view);
    }

    public void initListener() {
        View view = this.touchOutside;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("touchOutside");
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS42S0100000_4(this, 153));
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnShowListener(this);
        }
        initKenDownListener();
        initBehaviorListener();
        initGlobalLayoutListener();
    }

    public final void initParams() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setWindowAnimations(R.style.__res_0x7f1205a6);
        }
        getBehaviorHelper().LIZIZ = this.params.LIZ.LIZ;
        getBehavior().setPeekHeight(this.params.LIZ.LIZJ);
        this.adaptionBottomNavigationBar = this.params.LIZ.LJI;
    }

    public final void adaptionNavigationBar() throws Resources.NotFoundException {
        if (!this.adaptionBottomNavigationBar) {
            return;
        }
        Activity activityLIZ = C2282311EEw.LIZ(getContext());
        int navigationBarHeight = 0;
        if (activityLIZ != null) {
            try {
                Display defaultDisplay = activityLIZ.getWindowManager().getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getRealSize(point);
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activityLIZ.getWindow());
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
                if (2 == activityLIZ.getResources().getConfiguration().orientation) {
                    if (point.x != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.content).getWidth()) {
                        navigationBarHeight = ScreenUtils.getNavigationBarHeight();
                    }
                } else {
                    Rect rect = new Rect();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, rect);
                    if (rect.bottom != point.y) {
                        navigationBarHeight = ScreenUtils.getNavigationBarHeight();
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bot2.uti.bot22", "isnavbars", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        View container = getContainer();
        if (container.getPaddingBottom() != navigationBarHeight) {
            container.setPadding(container.getPaddingLeft(), container.getPaddingTop(), container.getPaddingRight(), navigationBarHeight);
        }
    }

    public final void setAdaptionBottomNavigationBar(boolean z) {
        this.adaptionBottomNavigationBar = z;
    }

    public final void setCurrentState(int i) {
        this.currentState = i;
    }

    public final void setKeyDownCallback(C1ED4 c1ed4) {
        this.keyDownCallback = c1ed4;
    }

    public final void setOnGlobalLayoutListener(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        this.onGlobalLayoutListener = onGlobalLayoutListener;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        return createDialog();
    }

    public final void setAdDialog(AdBottomSheetDialog adBottomSheetDialog) {
        Intrinsics.checkNotNullParameter(adBottomSheetDialog, "<set-?>");
        this.adDialog = adBottomSheetDialog;
    }

    public final void setBehavior(C1ED0 c1ed0) {
        Intrinsics.checkNotNullParameter(c1ed0, "<set-?>");
        this.behavior = c1ed0;
    }

    public final void setBehaviorHelper(C2282291EEu c2282291EEu) {
        Intrinsics.checkNotNullParameter(c2282291EEu, "<set-?>");
        this.behaviorHelper = c2282291EEu;
    }

    public final void setBehaviorListenerList(List<InterfaceC2282331EEy> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.behaviorListenerList = list;
    }

    public final void setBottomSheetMask(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.bottomSheetMask = view;
    }

    public final void setContainer(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.container = view;
    }

    public final void setCoordinator(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.coordinator = view;
    }

    public final void setParams(C1567350qmQ c1567350qmQ) {
        Intrinsics.checkNotNullParameter(c1567350qmQ, "<set-?>");
        this.params = c1567350qmQ;
    }

    public final void setParent(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.parent = view;
    }

    public final void setRootView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.rootView = view;
    }

    public final void setStateChangeCallbackList(List<AbstractC2281471EBq> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.stateChangeCallbackList = list;
    }

    public C2282291EEu createBehaviorHelper(C1ED0 behavior) {
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        return new C2282291EEu(behavior);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        this.stateChangeCallbackList.clear();
        Iterator<T> it = this.behaviorListenerList.iterator();
        while (it.hasNext()) {
            ((InterfaceC2282331EEy) it.next()).LIZ(4);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(getContainer().getViewTreeObserver(), this.onGlobalLayoutListener);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
    @Override // android.content.DialogInterface.OnShowListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onShow(android.content.DialogInterface r6) {
        /*
            r5 = this;
            X.1ED0 r4 = r5.getBehavior()
            X.1EEu r0 = r5.getBehaviorHelper()
            int r3 = r0.LIZIZ
            r2 = 1
            if (r3 == r2) goto L30
            r1 = 2
            r0 = 3
            if (r3 == r1) goto L14
            if (r3 == r0) goto L30
            r0 = 5
        L14:
            r4.setState(r0)
            r5.updateMask()
            java.util.List<X.1EEy> r0 = r5.behaviorListenerList
            java.util.Iterator r1 = r0.iterator()
        L20:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L32
            java.lang.Object r0 = r1.next()
            X.1EEy r0 = (X.InterfaceC2282331EEy) r0
            r0.LIZ(r2)
            goto L20
        L30:
            r0 = 4
            goto L14
        L32:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bottomsheet.dialogfragment.AbsBottomSheetDialogFragment.onShow(android.content.DialogInterface):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) throws Resources.NotFoundException {
        super.onActivityCreated(bundle);
        Object parent = getRootView().getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.widget.FrameLayout");
        setParent((View) parent);
        Object parent2 = getParent().getParent();
        Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.View");
        setCoordinator((View) parent2);
        Object parent3 = getCoordinator().getParent();
        Intrinsics.checkNotNull(parent3, "null cannot be cast to non-null type android.view.View");
        setContainer((View) parent3);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContainer(), R.id.v9__res_0x7f0a9185);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.touchOutside = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (!bindBehavior()) {
            return;
        }
        initParams();
        initMask();
        updateView();
        initListener();
        doBusiness();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        setRootView(view);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return createRootView();
    }
}
