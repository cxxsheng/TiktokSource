package com.ss.android.ugc.aweme.modules.videoInfo.panel;

import X.C092D;
import X.C0FT5;
import X.C1695730u7U;
import X.C1DW1;
import X.C1DW4;
import X.C2256571DDw;
import X.C2314108vI;
import X.C23493092i;
import X.C23496092l;
import X.C23498092n;
import X.InterpolatorC836940Wld;
import Y.AObserverS238S0100000_4;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.mob.EnterMoreLvInfoEvent;
import com.ss.android.ugc.aweme.modules.videoInfo.panel.AbsBottomDialogPanel;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.vm.PageControlViewModel;
import com.ss.android.ugc.aweme.vm.RelatedVideoViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public abstract class AbsBottomDialogPanel extends BottomSheetDialogFragment {
    public final C0FT5 backPressedCallback;
    public View cacheView;
    public boolean hasInit;
    public final C23496092l lifeCycleObserver;
    public BottomSheetBehavior<View> mBehavior;
    public FrameLayout mContentContainer;
    public final boolean mIsInPadLandscapeOptimizeMode;
    public int mLastOrientation;
    public final Lazy mPageControlViewModel$delegate;
    public FrameLayout mTopTitleContainer;
    public DialogInterface.OnDismissListener onClickListener;
    public final C2314108vI params;
    public final Lazy relatedVideoViewModel$delegate;

    public abstract String getInfoType();

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.__res_0x7f120294;
    }

    public abstract void initContent(FrameLayout frameLayout);

    public abstract void initTopTitle(FrameLayout frameLayout);

    public final View getCacheView() {
        return this.cacheView;
    }

    public final BottomSheetBehavior<View> getMBehavior() {
        return this.mBehavior;
    }

    public final boolean getMIsInPadLandscapeOptimizeMode() {
        return this.mIsInPadLandscapeOptimizeMode;
    }

    public final C2314108vI getParams() {
        return this.params;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        initDialogWindow();
    }

    private final void initDialogBehavior() {
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.092j
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View viewFindViewById;
                    Dialog dialog = this.a.getDialog();
                    if (dialog != null && (viewFindViewById = dialog.findViewById(R.id.ehu)) != null) {
                        AbsBottomDialogPanel absBottomDialogPanel = this.a;
                        final BottomSheetBehavior<View> bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
                        bottomSheetBehaviorFrom.setPeekHeight(viewFindViewById.getHeight());
                        viewFindViewById.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.092m
                            @Override // android.view.View.OnLayoutChangeListener
                            public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                                int i9 = i4 - i2;
                                if (i9 > i8 - i6) {
                                    bottomSheetBehaviorFrom.setPeekHeight(i9);
                                }
                            }
                        });
                        absBottomDialogPanel.setMBehavior(bottomSheetBehaviorFrom);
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

    public final PageControlViewModel getMPageControlViewModel() {
        return (PageControlViewModel) this.mPageControlViewModel$delegate.getValue();
    }

    public final FrameLayout getMTopTitleContainer() {
        FrameLayout frameLayout = this.mTopTitleContainer;
        if (frameLayout != null) {
            return frameLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mTopTitleContainer");
        return null;
    }

    public final RelatedVideoViewModel getRelatedVideoViewModel() {
        return (RelatedVideoViewModel) this.relatedVideoViewModel$delegate.getValue();
    }

    private final int getContentHeight() {
        View viewFindViewById;
        FragmentActivity activity = getActivity();
        if (activity != null && (viewFindViewById = activity.findViewById(android.R.id.content)) != null) {
            return viewFindViewById.getHeight();
        }
        return UIUtils.getScreenHeight(getContext());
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

    private final void initPadObserver() {
        if (this.mIsInPadLandscapeOptimizeMode) {
            getMPageControlViewModel().b.observe(this, new AObserverS238S0100000_4(this, 92));
            getMPageControlViewModel().g.observe(this, new AObserverS238S0100000_4(this, 93));
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        FragmentActivity activity;
        super.dismiss();
        try {
            if (this.mIsInPadLandscapeOptimizeMode && (activity = getActivity()) != null) {
                activity.onBackPressed();
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mod1.vid27.pa.abs49", "dis", "java/lang/IllegalStateException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        FragmentActivity activity;
        super.dismissAllowingStateLoss();
        try {
            if (this.mIsInPadLandscapeOptimizeMode && (activity = getActivity()) != null) {
                activity.onBackPressed();
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mod1.vid27.pa.abs49", "disall1sta1los", "java/lang/IllegalStateException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    private final int getDialogHeight() {
        int iLJI = 0;
        if (IPadCommonServiceDelegate.INSTANCE.isPad() && Intrinsics.areEqual(this.params.LIZIZ, "livesdk_co_play")) {
            return C2256571DDw.LIZIZ.LJIILLIIL(false);
        }
        Context context = getContext();
        if (context == null) {
            return 0;
        }
        Aweme aweme = this.params.LIZ;
        if (aweme != null) {
            iLJI = (int) C1DW1.LJI(context, aweme);
        }
        if (this.mIsInPadLandscapeOptimizeMode) {
            return ScreenUtils.getScreenHeight(AppContextManager.INSTANCE.getApplicationContext());
        }
        Integer num = this.params.LJFF;
        if (num != null) {
            return num.intValue();
        }
        return getContentHeight() - iLJI;
    }

    private final void initDialogWindow() {
        Window window;
        OnBackPressedDispatcher onBackPressedDispatcher;
        if (IPadCommonServiceDelegate.INSTANCE.isPad() && Intrinsics.areEqual(this.params.LIZIZ, "livesdk_co_play")) {
            return;
        }
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-1, getDialogHeight());
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 80;
            if (!this.params.LIZLLL) {
                attributes.flags = 8;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 32, 32);
                FragmentActivity activity = getActivity();
                if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
                    onBackPressedDispatcher.addCallback(this.backPressedCallback);
                }
            }
            window.setAttributes(attributes);
            window.setWindowAnimations(R.style.__res_0x7f120918);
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
        String strLJIJJLI;
        Context context = getContext();
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null || getInfoType().length() == 0) {
            return;
        }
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
        } else {
            strLJIJJLI = null;
        }
        enterMoreLvInfoEvent.LJJII(strLJIJJLI);
        C092D.LIZIZ(fragmentActivity).getClass();
        enterMoreLvInfoEvent.LJIL("search_params", null);
        Intrinsics.checkNotNull(enterMoreLvInfoEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.mob.BaseRelatedVideoEvent");
        enterMoreLvInfoEvent.LJIL("is_landscape_status", "0");
        enterMoreLvInfoEvent.LJIL("info_type", getInfoType());
        enterMoreLvInfoEvent.post();
    }

    public final void setCacheView(View view) {
        this.cacheView = view;
    }

    public final void setMBehavior(BottomSheetBehavior<View> bottomSheetBehavior) {
        this.mBehavior = bottomSheetBehavior;
    }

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

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (this.mLastOrientation != newConfig.orientation && !Intrinsics.areEqual(this.params.LIZIZ, "livesdk_co_play")) {
            dismissAllowingStateLoss();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        DialogInterface.OnDismissListener onDismissListener = this.onClickListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialog);
        }
        remove();
    }

    private final void initView(View view) {
        view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.092o
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }
        });
        if (this.mIsInPadLandscapeOptimizeMode) {
            view.setClickable(true);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._01l_res_0x7f0aafd1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        setMTopTitleContainer((FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.content_container);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        setMContentContainer((FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        initTopTitle(getMTopTitleContainer());
        initContent(getMContentContainer());
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0FT5] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.092l] */
    public AbsBottomDialogPanel(C2314108vI params) {
        boolean z;
        Intrinsics.checkNotNullParameter(params, "params");
        this.params = params;
        this.relatedVideoViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 588));
        this.mPageControlViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 587));
        if (C1DW4.LIZIZ.LIZIZ() && IPadCommonServiceDelegate.INSTANCE.LIZIZ() && !Intrinsics.areEqual(params.LIZIZ, "livesdk_co_play")) {
            z = true;
        } else {
            z = false;
        }
        this.mIsInPadLandscapeOptimizeMode = z;
        this.mLastOrientation = 1;
        this.lifeCycleObserver = new ByteXGenericLifecycleObserver() { // from class: X.092l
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
        this.backPressedCallback = new OnBackPressedCallback() { // from class: X.0FT5
            @Override // androidx.activity.OnBackPressedCallback
            public final void handleOnBackPressed() {
                this.LIZ.dismissAllowingStateLoss();
                try {
                    C0XNK.LJII.LJIILIIL("onBackPressed", false, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mod1.vid27.pa.AbsBottomDialogPanel$backPressedCallback$1", "com_ss_android_ugc_aweme_modules_videoInfo_panel_AbsBottomDialogPanel$backPressedCallback$1_com_bytedance_android_replay_business_viewinfo_ViewActionLancet_handleOnBackPressed", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            {
                super(true);
            }
        };
    }

    public final void show(FragmentManager fragmentManager) {
        if (fragmentManager == null || isAdded()) {
            return;
        }
        if (this.mIsInPadLandscapeOptimizeMode) {
            boolean z = C23498092n.LIZ;
            Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("AbsBottomDialogPanel");
            C23498092n.LIZ = true;
            if (fragmentFindFragmentByTag != null) {
                if (!Intrinsics.areEqual(getClass(), fragmentFindFragmentByTag.getClass())) {
                    C23498092n.LIZIZ = PadLongVideoTransactionType.REPLACE;
                    fragmentManager.popBackStack("AbsBottomDialogPanel", 1);
                    FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
                    fragmentTransactionBeginTransaction.replace(R.id.v_e_res_0x7f0a918a, this, "AbsBottomDialogPanel");
                    fragmentTransactionBeginTransaction.setTransition(MessageConstant.MessageType.MESSAGE_P2P);
                    fragmentTransactionBeginTransaction.addToBackStack("AbsBottomDialogPanel");
                    fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                    return;
                }
                return;
            }
            C23498092n.LIZIZ = PadLongVideoTransactionType.OPEN;
            FragmentTransaction fragmentTransactionBeginTransaction2 = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction2.add(R.id.v_e_res_0x7f0a918a, this, "AbsBottomDialogPanel");
            fragmentTransactionBeginTransaction2.setTransition(MessageConstant.MessageType.MESSAGE_NOTIFICATION);
            fragmentTransactionBeginTransaction2.addToBackStack("AbsBottomDialogPanel");
            fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction3 = fragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction3.add(this, "AbsBottomDialogPanel");
        fragmentTransactionBeginTransaction3.commitAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        ComponentActivity componentActivity;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.mLastOrientation = view.getContext().getResources().getConfiguration().orientation;
        Context context = getContext();
        if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null) {
            componentActivity.getLifecycle().addObserver(this.lifeCycleObserver);
            initPadObserver();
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
    public Animation onCreateAnimation(int i, boolean z, int i2) {
        Animation translateAnimation;
        if (this.mIsInPadLandscapeOptimizeMode) {
            boolean z2 = C23498092n.LIZ;
            if (z) {
                translateAnimation = new TranslateAnimation(1, 1.0f, 1, 0.0f, 1, 0.0f, 1, 0.0f);
            } else {
                if (C23498092n.LIZIZ == PadLongVideoTransactionType.REPLACE) {
                    translateAnimation = new AlphaAnimation(1.0f, 0.0f);
                } else {
                    translateAnimation = new TranslateAnimation(1, 0.0f, 1, 1.0f, 1, 0.0f, 1, 0.0f);
                }
                C23498092n.LIZIZ = PadLongVideoTransactionType.OPEN;
            }
            translateAnimation.setDuration(300L);
            translateAnimation.setInterpolator(new InterpolatorC836940Wld(0.42f, 0.0f, 0.58f, 1.0f));
            return translateAnimation;
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (this.cacheView == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2c9a, viewGroup, false);
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = getDialogHeight();
            } else {
                layoutParams = new ViewGroup.LayoutParams(-1, getDialogHeight());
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
