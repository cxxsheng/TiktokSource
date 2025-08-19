package com.ss.android.ugc.aweme.longvideo.panel;

import X.C1695730u7U;
import X.C2244608k5;
import X.C2297908sg;
import X.C2314108vI;
import X.C23493092i;
import X.InterfaceC2204508dc;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.mob.EnterMoreLvInfoEvent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public abstract class AbsRightDialogPanel extends BottomSheetDialogFragment implements InterfaceC2204508dc {
    public View cacheView;
    public boolean hasInit;
    public final C2244608k5 lifeCycleObserver;
    public BottomSheetBehavior<View> mBehavior;
    public FrameLayout mContentContainer;
    public FrameLayout mTopTitleContainer;
    public DialogInterface.OnDismissListener onClickListener;
    public final C2314108vI params;

    public abstract String getInfoType();

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.__res_0x7f120a7e;
    }

    public abstract void initContent(FrameLayout frameLayout);

    public abstract void initTopTitle(FrameLayout frameLayout);

    public final View getCacheView() {
        return this.cacheView;
    }

    public final BottomSheetBehavior<View> getMBehavior() {
        return this.mBehavior;
    }

    public final C2314108vI getParams() {
        return this.params;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        initDialogWindow();
    }

    private final int getDialogPanelLayout() {
        if (this.params.LJI) {
            return R.layout.__res_0x7f0d2c55;
        }
        return R.layout.__res_0x7f0d2c85;
    }

    private final int getDialogWidth() {
        Integer num = this.params.LJ;
        if (num != null) {
            return num.intValue();
        }
        return -2;
    }

    private final void initDialogBehavior() {
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: com.ss.android.ugc.aweme.longvideo.panel.AbsRightDialogPanel.initDialogBehavior.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Window window;
                    View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                    final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    View viewFindViewById;
                    Dialog dialog = AbsRightDialogPanel.this.getDialog();
                    if (dialog != null && (viewFindViewById = dialog.findViewById(R.id.ehu)) != null) {
                        AbsRightDialogPanel absRightDialogPanel = AbsRightDialogPanel.this;
                        BottomSheetBehavior<View> bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
                        bottomSheetBehaviorFrom.setPeekHeight(UIUtils.getScreenHeight(AbsRightDialogPanel.this.getContext()));
                        bottomSheetBehaviorFrom.setHideable(false);
                        absRightDialogPanel.setMBehavior(bottomSheetBehaviorFrom);
                        C2297908sg.LIZLLL(viewFindViewById, AFLambdaS356S0000000_4.get$arr$(423));
                        viewFindViewById.setBackground(null);
                    }
                    Dialog dialog2 = AbsRightDialogPanel.this.getDialog();
                    if (dialog2 != null && (window = dialog2.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.container)) != null) {
                        TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new Runnable() { // from class: X.092h
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, 0, 0, 0);
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.requestLayout();
                            }
                        });
                    }
                }
            });
        }
    }

    public final FrameLayout getMContentContainer() {
        FrameLayout frameLayout = this.mContentContainer;
        if (frameLayout != null) {
            return frameLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mContentContainer");
        return null;
    }

    public final FrameLayout getMTopTitleContainer() {
        FrameLayout frameLayout = this.mTopTitleContainer;
        if (frameLayout != null) {
            return frameLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mTopTitleContainer");
        return null;
    }

    @Override // X.InterfaceC2204508dc
    public void dismissSafe() {
        Dialog dialog = getDialog();
        if (dialog != null && dialog.isShowing()) {
            dismissAllowingStateLoss();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        ComponentActivity componentActivity;
        Lifecycle lifecycle;
        super.onDestroyView();
        Context context = getContext();
        if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null && (lifecycle = componentActivity.getLifecycle()) != null) {
            lifecycle.removeObserver(this.lifeCycleObserver);
        }
    }

    private final void initDialogWindow() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(getDialogWidth(), -1);
            window.setGravity(8388613);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 8388613;
            if (!this.params.LIZLLL) {
                attributes.flags = 8;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 32, 32);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setAttributes(attributes);
            window.setWindowAnimations(R.style.__res_0x7f120a7d);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCanceledOnTouchOutside(true);
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null) {
            dialog3.setCancelable(true);
        }
    }

    private final void mobShow() {
        FragmentActivity fragmentActivity;
        String authorUid;
        String aid;
        Integer numValueOf;
        Long lValueOf;
        String strLJIIZILJ;
        Context context = getContext();
        String strLJIJJLI = null;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            EnterMoreLvInfoEvent enterMoreLvInfoEvent = new EnterMoreLvInfoEvent();
            String str = this.params.LIZIZ;
            String strLJJI = "";
            if (str == null) {
                str = "";
            }
            enterMoreLvInfoEvent.LJJIFFI(str);
            Aweme aweme = this.params.LIZ;
            if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
                authorUid = "";
            }
            enterMoreLvInfoEvent.LJJ(authorUid);
            Aweme aweme2 = this.params.LIZ;
            if (aweme2 != null) {
                strLJJI = C1695730u7U.LJJI(aweme2);
            }
            enterMoreLvInfoEvent.LJJIIJ(strLJJI);
            Aweme aweme3 = this.params.LIZ;
            if (aweme3 != null) {
                aid = aweme3.getAid();
            } else {
                aid = null;
            }
            enterMoreLvInfoEvent.LJJIIZI(C23493092i.LIZ(fragmentActivity, aid));
            Aweme aweme4 = this.params.LIZ;
            if (aweme4 != null) {
                numValueOf = Integer.valueOf(C1695730u7U.LJJIFFI(aweme4));
            } else {
                numValueOf = null;
            }
            enterMoreLvInfoEvent.LJJIIJZLJL(numValueOf);
            Aweme aweme5 = this.params.LIZ;
            if (aweme5 != null) {
                lValueOf = Long.valueOf(C1695730u7U.LJJ(aweme5));
            } else {
                lValueOf = null;
            }
            enterMoreLvInfoEvent.LJJIII(lValueOf);
            Aweme aweme6 = this.params.LIZ;
            if (aweme6 != null) {
                strLJIIZILJ = C1695730u7U.LJIIZILJ(aweme6);
            } else {
                strLJIIZILJ = null;
            }
            enterMoreLvInfoEvent.LJIJJLI(strLJIIZILJ);
            Aweme aweme7 = this.params.LIZ;
            if (aweme7 != null) {
                strLJIJJLI = C1695730u7U.LJIJJLI(aweme7);
            }
            enterMoreLvInfoEvent.LJJII(strLJIJJLI);
            enterMoreLvInfoEvent.LJIJJLI = false;
            Intrinsics.checkNotNull(enterMoreLvInfoEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.mob.BaseRelatedVideoEvent");
            enterMoreLvInfoEvent.LJIL("is_landscape_status", ProfileManager.VERSION);
            enterMoreLvInfoEvent.LJIL("info_type", getInfoType());
            enterMoreLvInfoEvent.post();
        }
    }

    public final void setCacheView(View view) {
        this.cacheView = view;
    }

    public final void setMBehavior(BottomSheetBehavior<View> bottomSheetBehavior) {
        this.mBehavior = bottomSheetBehavior;
    }

    @Override // X.InterfaceC2204508dc
    public void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.onClickListener = onDismissListener;
    }

    public final void setMContentContainer(FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.mContentContainer = frameLayout;
    }

    public final void setMTopTitleContainer(FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.mTopTitleContainer = frameLayout;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, getTheme());
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        DialogInterface.OnDismissListener onDismissListener = this.onClickListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialog);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.08k5] */
    public AbsRightDialogPanel(C2314108vI params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.params = params;
        this.lifeCycleObserver = new ByteXGenericLifecycleObserver() { // from class: X.08k5
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_PAUSE) {
                    onPause();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void onPause() {
                this.a.dismissAllowingStateLoss();
            }
        };
    }

    @Override // X.InterfaceC2204508dc
    public void show(FragmentManager fragmentManager) {
        if (fragmentManager == null || isAdded()) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.add(this, "AbsRightDialogPanel");
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    private final void initView(View view) {
        view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.092g
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }
        });
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._01l_res_0x7f0aafd1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        setMTopTitleContainer((FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.content_container);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        setMContentContainer((FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        initTopTitle(getMTopTitleContainer());
        initContent(getMContentContainer());
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        ComponentActivity componentActivity;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Context context = getContext();
        if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null && (lifecycle = componentActivity.getLifecycle()) != null) {
            lifecycle.addObserver(this.lifeCycleObserver);
        }
        if (!this.hasInit) {
            this.hasInit = true;
            initView(view);
        }
        initDialogWindow();
        initDialogBehavior();
        mobShow();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (this.cacheView == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, getDialogPanelLayout(), viewGroup, false);
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = getDialogWidth();
            } else {
                layoutParams = new ViewGroup.LayoutParams(getDialogWidth(), -1);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
            this.cacheView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        View view = this.cacheView;
        ViewParent parent = null;
        if (view != null && view.getParent() != null) {
            View view2 = this.cacheView;
            if (view2 != null) {
                parent = view2.getParent();
            }
            if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, this.cacheView);
            }
        }
        return this.cacheView;
    }
}
