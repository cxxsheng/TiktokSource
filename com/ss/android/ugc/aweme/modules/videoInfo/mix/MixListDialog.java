package com.ss.android.ugc.aweme.modules.videoInfo.mix;

import X.C1686330tsK;
import X.C549390LZu;
import X.C556770Llo;
import X.C557310Lmg;
import X.InterfaceC556760Lln;
import Y.ACListenerS14S0300000_13;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS122S0300000_13;
import Y.AObjectS144S0100000_4;
import Y.AObjectS151S0100000_13;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.button.DuxRightIconButton;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.mix.service.IMixInternalService;
import com.ss.android.ugc.aweme.mix.service.MixInternalService;
import com.ss.android.ugc.aweme.modules.videoInfo.mix.MixListDialog;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import com.ss.android.ugc.aweme.views.PocketRefreshLayout;
import com.ss.android.ugc.aweme.vm.RelatedVideoViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public final class MixListDialog extends BottomSheetDialogFragment {
    public static final C556770Llo Companion = new Object() { // from class: X.0Llo
    };
    public View cacheView;
    public InterfaceC556760Lln component;
    public boolean hasInit;
    public DmtStatusView listStatusView;
    public BottomSheetBehavior<View> mBehavior;
    public C549390LZu mixViewModel;
    public FpsRecyclerView recyclerView;
    public PocketRefreshLayout refreshLayout;
    public float slide;
    public final String label = "related_video";
    public final Lazy relatedVideoViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 644));
    public final C557310Lmg backPressedCallback = new OnBackPressedCallback() { // from class: X.0Lmg
        @Override // androidx.activity.OnBackPressedCallback
        public final void handleOnBackPressed() {
            this.LIZ.dismissAllowingStateLoss();
            try {
                C0XNK.LJII.LJIILIIL("onBackPressed", false, null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mod1.vid27.mix1.MixListDialog$backPressedCallback$1", "com_ss_android_ugc_aweme_modules_videoInfo_mix_MixListDialog$backPressedCallback$1_com_bytedance_android_replay_business_viewinfo_ViewActionLancet_handleOnBackPressed", "java/lang/Exception", ProfileManager.VERSION);
            }
        }

        {
            super(true);
        }
    };

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.__res_0x7f12091a;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        initDialogWindow();
    }

    private final RelatedVideoViewModel getRelatedVideoViewModel() {
        return (RelatedVideoViewModel) this.relatedVideoViewModel$delegate.getValue();
    }

    private final void initDialogBehavior() {
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Lll
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View viewFindViewById;
                    Dialog dialog = this.a.getDialog();
                    if (dialog != null && (viewFindViewById = dialog.findViewById(R.id.ehu)) != null) {
                        MixListDialog mixListDialog = this.a;
                        final BottomSheetBehavior<View> bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
                        bottomSheetBehaviorFrom.setPeekHeight(viewFindViewById.getHeight());
                        viewFindViewById.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0Llm
                            @Override // android.view.View.OnLayoutChangeListener
                            public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                                int i9 = i4 - i2;
                                if (i9 > i8 - i6) {
                                    bottomSheetBehaviorFrom.setPeekHeight(i9);
                                }
                            }
                        });
                        mixListDialog.mBehavior = bottomSheetBehaviorFrom;
                    }
                }
            });
        }
    }

    private final int getContentHeight() {
        View viewFindViewById;
        FragmentActivity activity = getActivity();
        if (activity != null && (viewFindViewById = activity.findViewById(android.R.id.content)) != null) {
            return viewFindViewById.getHeight();
        }
        return UIUtils.getScreenHeight(getContext());
    }

    private final int getDialogHeight() {
        C549390LZu c549390LZu = this.mixViewModel;
        if (c549390LZu == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mixViewModel");
            c549390LZu = null;
        }
        c549390LZu.getClass();
        return getContentHeight();
    }

    public final MixStruct getMixInfo() {
        C549390LZu c549390LZu = this.mixViewModel;
        if (c549390LZu == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mixViewModel");
            c549390LZu = null;
        }
        return c549390LZu.a.getValue();
    }

    private final void initDialogWindow() {
        Window window;
        OnBackPressedDispatcher onBackPressedDispatcher;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-1, getDialogHeight());
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 80;
            attributes.flags = 8;
            window.setAttributes(attributes);
            window.setWindowAnimations(R.style.__res_0x7f120918);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 32, 32);
            FragmentActivity activity = getActivity();
            if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
                onBackPressedDispatcher.addCallback(this.backPressedCallback);
            }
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

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        remove();
    }

    public final void show(FragmentManager fragmentManager) {
        if (fragmentManager == null || isAdded()) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.add(this, "MixListDialog");
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    public final void onShareClicked(View view) {
        if (getMixInfo() == null || getRelatedVideoViewModel().d.getValue() == null) {
            return;
        }
        C549390LZu c549390LZu = this.mixViewModel;
        C549390LZu c549390LZu2 = null;
        if (c549390LZu == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mixViewModel");
            c549390LZu = null;
        }
        if (c549390LZu.d.getValue() == null) {
            return;
        }
        C549390LZu c549390LZu3 = this.mixViewModel;
        if (c549390LZu3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mixViewModel");
        } else {
            c549390LZu2 = c549390LZu3;
        }
        c549390LZu2.getClass();
    }

    private final void initBottomView(View view) {
        String str;
        C1686330tsK value;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f2a);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 3201));
        DuxButton duxButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f18);
        Intrinsics.checkNotNull(duxButton);
        NextLiveData<C1686330tsK> nextLiveData = getRelatedVideoViewModel().d;
        if (nextLiveData == null || (value = nextLiveData.getValue()) == null || (str = value.d) == null) {
            str = "";
        }
        MixCollectComponent mixCollectComponent = new MixCollectComponent(this, duxButton, str, new ALambdaS486S0200000_13(duxButton, this, 116));
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        lifecycle.addObserver(mixCollectComponent);
        AObjectS122S0300000_13 aObjectS122S0300000_13 = new AObjectS122S0300000_13(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, duxButton, view, 0);
        C549390LZu c549390LZu = this.mixViewModel;
        if (c549390LZu == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mixViewModel");
            c549390LZu = null;
        }
        c549390LZu.a.observe(this, aObjectS122S0300000_13);
        aObjectS122S0300000_13.onChanged(getMixInfo());
    }

    private final void initTitleRemind(DuxRightIconButton duxRightIconButton) {
        IMixInternalService iMixInternalServiceLJIIIIZZ = MixInternalService.LJIIIIZZ();
        AObjectS122S0300000_13 aObjectS122S0300000_13 = new AObjectS122S0300000_13(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 8, 9}), duxRightIconButton, iMixInternalServiceLJIIIIZZ, 1);
        aObjectS122S0300000_13.onChanged(getMixInfo());
        C549390LZu c549390LZu = this.mixViewModel;
        if (c549390LZu == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mixViewModel");
            c549390LZu = null;
        }
        c549390LZu.a.observe(this, aObjectS122S0300000_13);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxRightIconButton, new ACListenerS14S0300000_13(iMixInternalServiceLJIIIIZZ, duxRightIconButton, this, 18));
    }

    private final void initTopView(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f4k);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 3202));
        }
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f4o);
        if (duxTextView != null) {
            AObjectS144S0100000_4 aObjectS144S0100000_4 = new AObjectS144S0100000_4(duxTextView, 248);
            aObjectS144S0100000_4.onChanged(getMixInfo());
            C549390LZu c549390LZu = this.mixViewModel;
            if (c549390LZu == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mixViewModel");
                c549390LZu = null;
            }
            c549390LZu.a.observe(this, aObjectS144S0100000_4);
        }
        DuxRightIconButton duxRightIconButton = (DuxRightIconButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rdy);
        if (duxRightIconButton != null) {
            initTitleRemind(duxRightIconButton);
        }
    }

    private final void initView(View view) {
        view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0LZt
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                C549390LZu c549390LZu = this.a.mixViewModel;
                if (c549390LZu == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mixViewModel");
                    c549390LZu = null;
                }
                c549390LZu.e.postValue(Boolean.TRUE);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                C549390LZu c549390LZu = this.a.mixViewModel;
                if (c549390LZu == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mixViewModel");
                    c549390LZu = null;
                }
                c549390LZu.e.postValue(Boolean.FALSE);
            }
        });
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vt7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.refreshLayout = (PocketRefreshLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rou);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.recyclerView = (FpsRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        DmtStatusView dmtStatusView = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.listStatusView = dmtStatusView;
        InterfaceC556760Lln interfaceC556760Lln = this.component;
        FpsRecyclerView fpsRecyclerView = null;
        if (interfaceC556760Lln != null) {
            if (dmtStatusView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listStatusView");
                dmtStatusView = null;
            }
            interfaceC556760Lln.initStatusView(dmtStatusView);
        }
        InterfaceC556760Lln interfaceC556760Lln2 = this.component;
        if (interfaceC556760Lln2 != null) {
            PocketRefreshLayout pocketRefreshLayout = this.refreshLayout;
            if (pocketRefreshLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
                pocketRefreshLayout = null;
            }
            FpsRecyclerView fpsRecyclerView2 = this.recyclerView;
            if (fpsRecyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            } else {
                fpsRecyclerView = fpsRecyclerView2;
            }
            interfaceC556760Lln2.mb(pocketRefreshLayout, fpsRecyclerView, "related_video");
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f4m);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            initTopView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f1_);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
            initBottomView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f12091a);
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        C549390LZu c549390LZu = (C549390LZu) ViewModelProviders.of(activity).get(C549390LZu.class);
        this.mixViewModel = c549390LZu;
        C549390LZu c549390LZu2 = null;
        if (c549390LZu == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mixViewModel");
            c549390LZu = null;
        }
        MixStruct value = c549390LZu.a.getValue();
        if (value != null) {
            this.component = new MixListComponent(activity, value);
        }
        C549390LZu c549390LZu3 = this.mixViewModel;
        if (c549390LZu3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mixViewModel");
        } else {
            c549390LZu2 = c549390LZu3;
        }
        c549390LZu2.a.observe(this, new AObjectS151S0100000_13(this, 99));
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (!this.hasInit) {
            this.hasInit = true;
            initView(view);
        }
        initDialogWindow();
        initDialogBehavior();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (this.cacheView == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2c54, viewGroup, false);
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
