package com.ss.android.ugc.aweme.mix.refactor.dialog;

import X.C0WJ0;
import X.C1230970i1s;
import X.C1296900jkD;
import X.C1406440mat;
import X.C160600cj;
import X.C1694890u68;
import X.C1699090uCu;
import X.C1699130uCy;
import X.C1699210uD6;
import X.C1699230uD8;
import X.C1699290uDE;
import X.C1699430uDS;
import X.C1699440uDT;
import X.C1699480uDX;
import X.C1699490uDY;
import X.C1699630uDm;
import X.C1699660uDp;
import X.C19843612dj;
import X.C1EDE;
import X.C1EDQ;
import X.C2396821IlR;
import X.C510130Jsm;
import X.C793202wZ;
import X.C849380XDp;
import X.InterfaceC1699120uCx;
import X.InterfaceC1699280uDD;
import X.InterfaceC1699520uDb;
import X.InterfaceC1699600uDj;
import X.InterfaceC1699710uDu;
import X.InterfaceC1778006r1;
import X.InterpolatorC300840Bjz;
import Y.ACListenerS40S0100000_2;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Outline;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Property;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.panel.BottomSheetDialog;
import com.bytedance.dux.panel.DuxBasePanelDialog;
import com.bytedance.dux.panel.DuxBasicPanelFragment;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.widget.RadiusLayout;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.router.OnActivityResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.DownLoadUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.mix.api.CompilationFlow;
import com.ss.android.ugc.aweme.mix.api.Source;
import com.ss.android.ugc.aweme.mix.download.CompilationDownloadActivity;
import com.ss.android.ugc.aweme.mix.model.MixVideoParam;
import com.ss.android.ugc.aweme.mix.refactor.dialog.CompilationDialogFragment;
import com.ss.android.ugc.aweme.mix.refactor.dialog.CompilationListFragment;
import com.ss.android.ugc.aweme.mix.refactor.dialog.SegmentPresenter;
import com.ss.android.ugc.aweme.mix.refactor.dialog.bottom.CompilationDialogBottomPresenter;
import com.ss.android.ugc.aweme.mix.refactor.dialog.header.AbsDialogHeader;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public class CompilationDialogFragment extends DuxBasicPanelFragment implements InterfaceC1699280uDD, InterfaceC1699120uCx {
    public static final C1699290uDE Companion = new Object() { // from class: X.0uDE
    };
    public OnBackPressedCallback backPressedCallback;
    public CompilationDialogBottomPresenter bottomPresenter;
    public View cachedView;
    public CompilationFlow dataFlow;
    public InterfaceC1699520uDb dialogCallBack;
    public String dismissReason;
    public AbsDialogHeader header;
    public CompilationListFragment listComponent;
    public InterfaceC1699710uDu mixFlowProvider;
    public MixVideoParam mixParam;
    public Long scrollToEpisode;
    public long swipeStartTime;
    public ObjectAnimator tranAnimator;
    public C1699430uDS config = new C1699430uDS();
    public final Lazy dialogShowingManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 419));
    public float rootViewHeight = TypedValue.applyDimension(1, 540, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    public final C1699490uDY listCallBack = new InterfaceC1699600uDj() { // from class: X.0uDY
        @Override // X.InterfaceC1699600uDj
        public final void LIZ() {
            Long scrollToEpisode = this.LIZ.getScrollToEpisode();
            if (scrollToEpisode != null) {
                CompilationDialogFragment compilationDialogFragment = this.LIZ;
                long jLongValue = scrollToEpisode.longValue();
                CompilationListFragment listComponent = compilationDialogFragment.getListComponent();
                if (listComponent != null) {
                    listComponent.MV(jLongValue, false, false, false);
                }
            }
            this.LIZ.setScrollToEpisode(null);
        }
    };
    public final C1699480uDX callBack = new C1EDE() { // from class: X.0uDX
        @Override // X.C1EDE
        public final void LIZLLL(View p0, int i) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            CompilationListFragment listComponent = this.a.getListComponent();
            if (listComponent != null) {
                listComponent.k = i;
            }
        }

        @Override // X.C1EDE
        public final void LIZJ(View p0, float f) {
            CompilationDialogFragment compilationDialogFragment;
            InterfaceC1699520uDb interfaceC1699520uDb;
            Intrinsics.checkNotNullParameter(p0, "p0");
            if (!Float.isNaN(f) && (interfaceC1699520uDb = (compilationDialogFragment = this.a).dialogCallBack) != null) {
                float f2 = compilationDialogFragment.rootViewHeight;
                interfaceC1699520uDb.LIZ((f * f2) + f2, f2);
            }
        }
    };
    public final Function1<Boolean, Unit> mPadSplitStatusChangeCallback = new ALambdaS917S0100000_33(this, 411);

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/mix/refactor/dialog/CompilationDialogFragment";
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "CompilationDialogFragment";
    }

    @Override // X.InterfaceC1699120uCx
    public CompilationFlow dataFlow() {
        return this.dataFlow;
    }

    public final String getDismissReason() {
        return this.dismissReason;
    }

    public final CompilationListFragment getListComponent() {
        return this.listComponent;
    }

    public final InterfaceC1699710uDu getMixFlowProvider() {
        return this.mixFlowProvider;
    }

    public final MixVideoParam getMixParam() {
        return this.mixParam;
    }

    public final Long getScrollToEpisode() {
        return this.scrollToEpisode;
    }

    @Override // X.InterfaceC1699120uCx
    public MixVideoParam mixParam() {
        return this.mixParam;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        initDialogWindow();
    }

    public final DialogShowingManager getDialogShowingManager() {
        return (DialogShowingManager) this.dialogShowingManager$delegate.getValue();
    }

    @Override // X.InterfaceC1699280uDD
    public boolean isShowing() {
        Dialog dialog = getDialog();
        if (dialog == null || !dialog.isShowing()) {
            return false;
        }
        return true;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        C1699090uCu c1699090uCu;
        super.onDestroyView();
        CompilationDialogBottomPresenter compilationDialogBottomPresenter = this.bottomPresenter;
        if (compilationDialogBottomPresenter != null && (c1699090uCu = compilationDialogBottomPresenter.LJ) != null) {
            EventBusWrapper.unregister(c1699090uCu);
        }
    }

    private final void doMonitor() {
        BaseDataFlowViewModel<T, K>.a aVar;
        NextLiveData<Boolean> nextLiveData;
        CompilationFlow compilationFlow = this.dataFlow;
        if (compilationFlow != null && (aVar = compilationFlow.f10126t) != null && (nextLiveData = BaseDataFlowViewModel.this.j) != null) {
            nextLiveData.observe(this, new C510130Jsm(new ALambdaS917S0100000_33(this, 409)));
        }
    }

    private final void initBottomAction() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = getView();
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f15);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.bottomPresenter = new CompilationDialogBottomPresenter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, this, this.config);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        C1699090uCu c1699090uCu;
        super.onDestroy();
        CompilationDialogBottomPresenter compilationDialogBottomPresenter = this.bottomPresenter;
        if (compilationDialogBottomPresenter != null && (c1699090uCu = compilationDialogBottomPresenter.LJ) != null) {
            EventBusWrapper.unregister(c1699090uCu);
        }
        ObjectAnimator objectAnimator = this.tranAnimator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    public final void onDialogDismiss() {
        InterfaceC1699520uDb interfaceC1699520uDb = this.dialogCallBack;
        if (interfaceC1699520uDb != null) {
            String str = this.dismissReason;
            if (str == null) {
                str = "click_blank";
            }
            interfaceC1699520uDb.LIZIZ(str);
        }
        this.dismissReason = null;
        OnBackPressedCallback onBackPressedCallback = this.backPressedCallback;
        if (onBackPressedCallback != null) {
            onBackPressedCallback.remove();
        }
    }

    private final CompilationListFragment createListComponent() {
        String eventType;
        String previousPage;
        String str;
        C1699430uDS listConfig = this.config;
        MixVideoParam mixVideoParam = this.mixParam;
        if (mixVideoParam == null || (eventType = mixVideoParam.getEventType()) == null) {
            eventType = "compilation_play";
        }
        MixVideoParam mixVideoParam2 = this.mixParam;
        String str2 = "";
        if (mixVideoParam2 == null || (previousPage = mixVideoParam2.getPreviousPage()) == null) {
            previousPage = "";
        }
        MixVideoParam mixVideoParam3 = this.mixParam;
        if (mixVideoParam3 != null && (str = mixVideoParam3.preMixId) != null) {
            str2 = str;
        }
        long j = 0;
        C1699440uDT c1699440uDT = new C1699440uDT(eventType, previousPage, j, j, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("pre_compilation_id", str2)), 12);
        InterfaceC1699710uDu interfaceC1699710uDu = this.mixFlowProvider;
        Intrinsics.checkNotNullParameter(listConfig, "listConfig");
        CompilationListFragment compilationListFragment = new CompilationListFragment();
        compilationListFragment.g = listConfig;
        compilationListFragment.h = c1699440uDT;
        compilationListFragment.f11304m = interfaceC1699710uDu;
        C1699490uDY callBack = this.listCallBack;
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        ((ArrayList) compilationListFragment.f11305t).add(callBack);
        return compilationListFragment;
    }

    private final void initComponent() {
        CompilationListFragment compilationListFragment;
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag(CompilationListFragment.class.getSimpleName());
        if (fragmentFindFragmentByTag instanceof CompilationListFragment) {
            compilationListFragment = (CompilationListFragment) fragmentFindFragmentByTag;
        } else {
            compilationListFragment = null;
        }
        this.listComponent = compilationListFragment;
        if (compilationListFragment == null) {
            CompilationListFragment compilationListFragmentCreateListComponent = createListComponent();
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.lwo, compilationListFragmentCreateListComponent, CompilationListFragment.class.getSimpleName());
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
            this.listComponent = compilationListFragmentCreateListComponent;
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction2 = getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction2.show(compilationListFragment);
        fragmentTransactionBeginTransaction2.commitNowAllowingStateLoss();
    }

    private final void initDialogWindow() {
        FragmentActivity activity;
        Dialog dialog;
        Window window;
        int i;
        int iLIZ;
        if (!this.config.LJII && (activity = getActivity()) != null && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null) {
            AhaUtil.Companion.getClass();
            int i2 = this.config.LJIIIIZZ;
            if (i2 > 0) {
                if (C19843612dj.LIZIZ(activity)) {
                    iLIZ = C19843612dj.LIZ();
                } else {
                    iLIZ = 0;
                }
                i = i2 + iLIZ;
            } else {
                i = -2;
            }
            window.setLayout(-1, i);
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.gravity = 80;
                attributes.flags = 8;
                window.setAttributes(attributes);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 32, 32);
            if (C19843612dj.LIZIZ(activity)) {
                Window window2 = activity.getWindow();
                Intrinsics.checkNotNullExpressionValue(window2, "getWindow(...)");
                int navigationBarColor = window2.getNavigationBarColor();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, navigationBarColor);
            }
        }
    }

    private final void initView() {
        Object parent;
        View view;
        ViewGroup.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        ConstraintLayout.LayoutParams layoutParams3;
        View view2 = getView();
        ViewGroup.LayoutParams layoutParams4 = null;
        if (view2 != null) {
            parent = view2.getParent();
        } else {
            parent = null;
        }
        if (parent instanceof RadiusLayout) {
            view = (View) parent;
            if (view != null) {
                layoutParams4 = view.getLayoutParams();
            }
        } else {
            view = null;
        }
        if ((layoutParams4 instanceof ConstraintLayout.LayoutParams) && (layoutParams3 = (ConstraintLayout.LayoutParams) layoutParams4) != null) {
            ((ViewGroup.MarginLayoutParams) layoutParams3).height = 0;
            layoutParams3.bottomToBottom = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams3);
        }
        if (C2396821IlR.LIZIZ.LJIIZILJ()) {
            View view3 = getView();
            if (view3 == null || (layoutParams = view3.getLayoutParams()) == null) {
                layoutParams = new ViewGroup.LayoutParams(-1, -1);
            }
            if ((layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams) != null) {
                layoutParams2.height = -1;
                layoutParams2.gravity = 80;
                if (view3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams2);
                }
            }
        }
        checkPadContainerHeight();
        InterfaceC1699520uDb interfaceC1699520uDb = this.dialogCallBack;
        if (interfaceC1699520uDb != null) {
            float f = this.rootViewHeight;
            interfaceC1699520uDb.LIZ(f, f);
        }
    }

    private final void checkPadContainerHeight() {
        Integer numValueOf;
        ViewGroup viewGroup;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        View viewLJII;
        ViewGroup viewGroup2;
        Resources resources;
        Configuration configuration;
        C2396821IlR c2396821IlR = C2396821IlR.LIZIZ;
        if (!c2396821IlR.LJIIZILJ()) {
            return;
        }
        Context context = getContext();
        if (context != null && (resources = context.getResources()) != null && (configuration = resources.getConfiguration()) != null) {
            numValueOf = Integer.valueOf(configuration.orientation);
        } else {
            numValueOf = null;
        }
        View view = getView();
        if (view != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f4i);
        } else {
            viewGroup = null;
        }
        AbsDialogHeader absDialogHeader = this.header;
        if (absDialogHeader != null && (viewLJII = absDialogHeader.LJII()) != null && viewGroup != null) {
            viewGroup.setVisibility(0);
            if (viewGroup.getChildCount() == 0) {
                ViewParent parent = viewLJII.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, viewLJII);
                }
                viewGroup.addView(viewLJII, new FrameLayout.LayoutParams(-1, -2));
            }
        }
        if ((numValueOf == null || numValueOf.intValue() != 2) && !c2396821IlR.LJIIIIZZ()) {
            int i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().heightPixels;
            View view2 = getView();
            if (view2 != null && (layoutParams = view2.getLayoutParams()) != null) {
                layoutParams.height = (int) (i * 0.6f);
            }
        } else {
            View view3 = getView();
            if (view3 != null && (layoutParams2 = view3.getLayoutParams()) != null) {
                layoutParams2.height = -1;
            }
        }
        if (c2396821IlR.LJI()) {
            if (numValueOf != null && numValueOf.intValue() == 2) {
                ViewOutlineProvider viewOutlineProvider = new ViewOutlineProvider() { // from class: X.045v
                    @Override // android.view.ViewOutlineProvider
                    public final void getOutline(View view4, Outline outline) {
                        Intrinsics.checkNotNullParameter(view4, "view");
                        Intrinsics.checkNotNullParameter(outline, "outline");
                        outline.setRoundRect(0, 0, view4.getWidth(), view4.getHeight(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                };
                View view4 = getView();
                if (view4 != null) {
                    view4.setOutlineProvider(viewOutlineProvider);
                }
                View view5 = getView();
                if (view5 != null) {
                    view5.setClipToOutline(true);
                }
            } else {
                View view6 = getView();
                if (view6 != null) {
                    view6.setOutlineProvider(null);
                }
                View view7 = getView();
                if (view7 != null) {
                    view7.setClipToOutline(false);
                }
            }
        }
        View view8 = getView();
        if (view8 != null) {
            TimonTransmit.android_view_View_post(view8, new Runnable() { // from class: X.0uDk
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SegmentPresenter segmentPresenterHV;
                    C094X c094x;
                    CompilationListFragment listComponent = this.a.getListComponent();
                    if (listComponent != null && (segmentPresenterHV = listComponent.HV()) != null && (c094x = segmentPresenterHV.LJIIIIZZ) != null) {
                        segmentPresenterHV.LJ(c094x.c);
                    }
                }
            });
        }
        View view9 = getView();
        if (view9 != null) {
            view9.requestLayout();
        }
    }

    public final void initPanel() {
        AbsDialogHeader c849380XDp;
        C849380XDp c849380XDp2;
        C1699630uDm c1699630uDmFl1;
        CompilationFlow compilationFlow = this.dataFlow;
        MixStruct mixStructLIZ = null;
        if (compilationFlow != null && (c1699630uDmFl1 = compilationFlow.Fl1()) != null) {
            mixStructLIZ = c1699630uDmFl1.LIZ();
        }
        final Context context = getContext();
        if (context != null) {
            final boolean zAuto = this.config.LJI.auto();
            final ALambdaS917S0100000_33 aLambdaS917S0100000_33 = new ALambdaS917S0100000_33(this, 410);
            boolean zIsCacheFromDisk = false;
            if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
                if (mixStructLIZ != null && !C1699130uCy.LJII(mixStructLIZ) && !C1699130uCy.LJIJJLI(mixStructLIZ) && !C1699130uCy.LJIILJJIL(mixStructLIZ)) {
                    c849380XDp = new AbsDialogHeader(context, zAuto, aLambdaS917S0100000_33) { // from class: X.0XDo
                        public final DuxTextView LJIIIZ;
                        public final DuxTextView LJIIJ;
                        public final DuxImageView LJIIJJI;
                        public final DuxTextView LJIIL;
                        public final DuxTextView LJIILIIL;

                        @Override // com.ss.android.ugc.aweme.mix.refactor.dialog.header.AbsDialogHeader
                        public final int LJIIIIZZ() {
                            return R.layout.__res_0x7f0d0a28;
                        }

                        @Override // com.ss.android.ugc.aweme.mix.refactor.dialog.header.AbsDialogHeader
                        public final void LJFF(Aweme aweme, MixStruct mixStruct) {
                            MixStruct mixInfo;
                            Object string;
                            Object string2;
                            if (mixStruct == null) {
                                if (aweme == null || (mixInfo = aweme.getMixInfo()) == null) {
                                    return;
                                }
                            } else {
                                mixInfo = mixStruct;
                            }
                            if (C1699130uCy.LJIIZILJ(mixInfo)) {
                                DuxTextView duxTextView = this.LJIILIIL;
                                duxTextView.setVisibility(0);
                                Context context2 = duxTextView.getContext();
                                Object[] objArr = new Object[1];
                                MixStatisStruct mixStatisStruct = mixInfo.statis;
                                if (mixStatisStruct == null || (string2 = Long.valueOf(mixStatisStruct.updatedToEpisode).toString()) == null) {
                                    string2 = 0;
                                }
                                objArr[0] = string2;
                                duxTextView.setText(context2.getString(R.string.__res_0x7f115d36, objArr));
                                this.LJIIL.setVisibility(8);
                                this.LJIIJJI.setVisibility(8);
                            } else if (C1699130uCy.LJIJJ(mixInfo)) {
                                DuxTextView duxTextView2 = this.LJIILIIL;
                                duxTextView2.setVisibility(0);
                                duxTextView2.setEllipsize(null);
                                C1214150hak.LJIIIZ(0.0f, duxTextView2);
                                duxTextView2.setText(duxTextView2.getContext().getString(R.string.__res_0x7f115d3a));
                                DuxTextView duxTextView3 = this.LJIIL;
                                duxTextView3.setVisibility(0);
                                duxTextView3.setEllipsize(TextUtils.TruncateAt.END);
                                C1214150hak.LJIIIZ(1.0f, duxTextView3);
                                String string3 = mixInfo.mixName;
                                if (string3 == null) {
                                    string3 = duxTextView3.getContext().getString(R.string.__res_0x7f115d3b);
                                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                                }
                                duxTextView3.setText(string3);
                                this.LJIIJJI.setVisibility(0);
                            } else {
                                DuxTextView duxTextView4 = this.LJIILIIL;
                                duxTextView4.setVisibility(0);
                                duxTextView4.setText(mixInfo.mixName);
                                C1214150hak.LJIIIZ(1.0f, duxTextView4);
                                duxTextView4.setEllipsize(TextUtils.TruncateAt.END);
                                DuxTextView duxTextView5 = this.LJIIL;
                                duxTextView5.setVisibility(0);
                                duxTextView5.setEllipsize(null);
                                C1214150hak.LJIIIZ(0.0f, duxTextView5);
                                Context context3 = this.LIZ;
                                Object[] objArr2 = new Object[1];
                                MixStatisStruct mixStatisStruct2 = mixInfo.statis;
                                if (mixStatisStruct2 == null || (string = Long.valueOf(mixStatisStruct2.updatedToEpisode).toString()) == null) {
                                    string = 0;
                                }
                                objArr2[0] = string;
                                String string4 = context3.getString(R.string.__res_0x7f115d37, objArr2);
                                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                                duxTextView5.setText(string4);
                                this.LJIIJJI.setVisibility(0);
                            }
                            C1698990uCk.LIZIZ().LJII(this.LJIIIZ, mixInfo.chargeInfo, false);
                            C1698990uCk.LIZJ().LIZIZ(this.LJIIJ, mixStruct, false);
                            C1698990uCk.LIZJ().LIZJ(this.LJIIIZ, this.LJIIJ);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(context, zAuto, aLambdaS917S0100000_33);
                            Intrinsics.checkNotNullParameter(context, "context");
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJII(), R.id.f2g);
                            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                            this.LJIIIZ = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJII(), R.id.f40);
                            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                            this.LJIIJ = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJII(), R.id.uah);
                            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                            this.LJIIJJI = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJII(), R.id.f2y);
                            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                            this.LJIIL = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJII(), R.id.eny);
                            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
                            this.LJIILIIL = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
                        }
                    };
                } else {
                    c849380XDp = new C849380XDp(context, zAuto, aLambdaS917S0100000_33);
                }
            } else if (C1699130uCy.LJIIL(mixStructLIZ)) {
                c849380XDp = new AbsDialogHeader(context, zAuto, aLambdaS917S0100000_33) { // from class: X.0XDR
                    public final DuxTextView LJIIIZ;
                    public final View LJIIJ;
                    public final DuxTextView LJIIJJI;
                    public final DuxTextView LJIIL;
                    public final View LJIILIIL;

                    @Override // com.ss.android.ugc.aweme.mix.refactor.dialog.header.AbsDialogHeader
                    public final int LJIIIIZZ() {
                        return R.layout.__res_0x7f0d0a12;
                    }

                    @Override // com.ss.android.ugc.aweme.mix.refactor.dialog.header.AbsDialogHeader
                    public final void LJFF(Aweme aweme, MixStruct mixStruct) {
                        Object string;
                        if (mixStruct == null) {
                            return;
                        }
                        DuxTextView duxTextView = this.LJIIIZ;
                        if (duxTextView != null) {
                            duxTextView.setVisibility(0);
                            duxTextView.setText(mixStruct.mixName);
                            C1214150hak.LJIIIZ(1.0f, duxTextView);
                            duxTextView.setEllipsize(TextUtils.TruncateAt.END);
                        }
                        DuxTextView duxTextView2 = this.LJIIJJI;
                        if (duxTextView2 != null) {
                            duxTextView2.setVisibility(0);
                            duxTextView2.setEllipsize(null);
                            C1214150hak.LJIIIZ(0.0f, duxTextView2);
                            Context context2 = this.LIZ;
                            Object[] objArr = new Object[1];
                            MixStatisStruct mixStatisStruct = mixStruct.statis;
                            if (mixStatisStruct == null || (string = Long.valueOf(mixStatisStruct.updatedToEpisode).toString()) == null) {
                                string = 0;
                            }
                            objArr[0] = string;
                            String string2 = context2.getString(R.string.__res_0x7f115d37, objArr);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            duxTextView2.setText(string2);
                        }
                        DuxTextView duxTextView3 = this.LJIIL;
                        if (duxTextView3 != null) {
                            String playListInfo = mixStruct.getPlayListInfo();
                            if (!Boolean.valueOf(StringUtilsKt.isNonNullOrEmpty(playListInfo)).booleanValue() || playListInfo == null) {
                                playListInfo = "由抖音为你智能生成";
                            }
                            duxTextView3.setText(playListInfo);
                        }
                        View view = this.LJIIJ;
                        if (view != null) {
                            view.setVisibility(0);
                        }
                        ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(mixStruct, 3177);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJIILIIL, aCListenerS40S0100000_2);
                        DuxTextView duxTextView4 = this.LJIIL;
                        if (duxTextView4 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView4, aCListenerS40S0100000_2);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, zAuto, aLambdaS917S0100000_33);
                        Intrinsics.checkNotNullParameter(context, "context");
                        this.LJIIIZ = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJII(), R.id.eny);
                        this.LJIIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJII(), R.id.uah);
                        this.LJIIJJI = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJII(), R.id.f2y);
                        this.LJIIL = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJII(), R.id.f3k);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJII(), R.id.f36);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        this.LJIILIIL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    }
                };
            } else if (mixStructLIZ != null && !C1699130uCy.LJII(mixStructLIZ) && !C1699130uCy.LJIJJLI(mixStructLIZ) && !C1699130uCy.LJIILJJIL(mixStructLIZ)) {
                c849380XDp = new AbsDialogHeader(context, zAuto, aLambdaS917S0100000_33) { // from class: X.0XDo
                    public final DuxTextView LJIIIZ;
                    public final DuxTextView LJIIJ;
                    public final DuxImageView LJIIJJI;
                    public final DuxTextView LJIIL;
                    public final DuxTextView LJIILIIL;

                    @Override // com.ss.android.ugc.aweme.mix.refactor.dialog.header.AbsDialogHeader
                    public final int LJIIIIZZ() {
                        return R.layout.__res_0x7f0d0a28;
                    }

                    @Override // com.ss.android.ugc.aweme.mix.refactor.dialog.header.AbsDialogHeader
                    public final void LJFF(Aweme aweme, MixStruct mixStruct) {
                        MixStruct mixInfo;
                        Object string;
                        Object string2;
                        if (mixStruct == null) {
                            if (aweme == null || (mixInfo = aweme.getMixInfo()) == null) {
                                return;
                            }
                        } else {
                            mixInfo = mixStruct;
                        }
                        if (C1699130uCy.LJIIZILJ(mixInfo)) {
                            DuxTextView duxTextView = this.LJIILIIL;
                            duxTextView.setVisibility(0);
                            Context context2 = duxTextView.getContext();
                            Object[] objArr = new Object[1];
                            MixStatisStruct mixStatisStruct = mixInfo.statis;
                            if (mixStatisStruct == null || (string2 = Long.valueOf(mixStatisStruct.updatedToEpisode).toString()) == null) {
                                string2 = 0;
                            }
                            objArr[0] = string2;
                            duxTextView.setText(context2.getString(R.string.__res_0x7f115d36, objArr));
                            this.LJIIL.setVisibility(8);
                            this.LJIIJJI.setVisibility(8);
                        } else if (C1699130uCy.LJIJJ(mixInfo)) {
                            DuxTextView duxTextView2 = this.LJIILIIL;
                            duxTextView2.setVisibility(0);
                            duxTextView2.setEllipsize(null);
                            C1214150hak.LJIIIZ(0.0f, duxTextView2);
                            duxTextView2.setText(duxTextView2.getContext().getString(R.string.__res_0x7f115d3a));
                            DuxTextView duxTextView3 = this.LJIIL;
                            duxTextView3.setVisibility(0);
                            duxTextView3.setEllipsize(TextUtils.TruncateAt.END);
                            C1214150hak.LJIIIZ(1.0f, duxTextView3);
                            String string3 = mixInfo.mixName;
                            if (string3 == null) {
                                string3 = duxTextView3.getContext().getString(R.string.__res_0x7f115d3b);
                                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                            }
                            duxTextView3.setText(string3);
                            this.LJIIJJI.setVisibility(0);
                        } else {
                            DuxTextView duxTextView4 = this.LJIILIIL;
                            duxTextView4.setVisibility(0);
                            duxTextView4.setText(mixInfo.mixName);
                            C1214150hak.LJIIIZ(1.0f, duxTextView4);
                            duxTextView4.setEllipsize(TextUtils.TruncateAt.END);
                            DuxTextView duxTextView5 = this.LJIIL;
                            duxTextView5.setVisibility(0);
                            duxTextView5.setEllipsize(null);
                            C1214150hak.LJIIIZ(0.0f, duxTextView5);
                            Context context3 = this.LIZ;
                            Object[] objArr2 = new Object[1];
                            MixStatisStruct mixStatisStruct2 = mixInfo.statis;
                            if (mixStatisStruct2 == null || (string = Long.valueOf(mixStatisStruct2.updatedToEpisode).toString()) == null) {
                                string = 0;
                            }
                            objArr2[0] = string;
                            String string4 = context3.getString(R.string.__res_0x7f115d37, objArr2);
                            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                            duxTextView5.setText(string4);
                            this.LJIIJJI.setVisibility(0);
                        }
                        C1698990uCk.LIZIZ().LJII(this.LJIIIZ, mixInfo.chargeInfo, false);
                        C1698990uCk.LIZJ().LIZIZ(this.LJIIJ, mixStruct, false);
                        C1698990uCk.LIZJ().LIZJ(this.LJIIIZ, this.LJIIJ);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, zAuto, aLambdaS917S0100000_33);
                        Intrinsics.checkNotNullParameter(context, "context");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJII(), R.id.f2g);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        this.LJIIIZ = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJII(), R.id.f40);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                        this.LJIIJ = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJII(), R.id.uah);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                        this.LJIIJJI = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJII(), R.id.f2y);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                        this.LJIIL = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJII(), R.id.eny);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
                        this.LJIILIIL = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
                    }
                };
            } else {
                c849380XDp = new C849380XDp(context, zAuto, aLambdaS917S0100000_33);
            }
            this.header = c849380XDp;
            if (c849380XDp instanceof C849380XDp) {
                C849380XDp c849380XDp3 = (C849380XDp) c849380XDp;
                if (c849380XDp3 != null) {
                    c849380XDp3.LJJ = new ALambdaS506S0200000_33(this, context, 51);
                }
                if (C793202wZ.LIZ) {
                    AbsDialogHeader absDialogHeader = this.header;
                    if ((absDialogHeader instanceof C849380XDp) && (c849380XDp2 = (C849380XDp) absDialogHeader) != null) {
                        MixVideoParam mixVideoParam = this.mixParam;
                        if (mixVideoParam != null) {
                            zIsCacheFromDisk = mixVideoParam.isCacheFromDisk();
                        }
                        c849380XDp2.LJIL = zIsCacheFromDisk;
                    }
                }
            }
            setPanelHeader(this.header);
            setFixedPanelHeight(true);
            int iRoundToInt = this.config.LJIIIIZZ;
            if (iRoundToInt <= 0) {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 540, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            setMaxPanelHeight(iRoundToInt);
            setDisableAutoAdaptHeight(true);
            setAutoSwitchDayNight(this.config.LJI.auto());
            setAdaptNavBarColor(true);
            setBottomSheetCallbacks(CollectionsKt__CollectionsJVMKt.listOf(this.callBack));
            if (!this.config.LJI.auto()) {
                setStyleId(R.style.__res_0x7f12091a);
            }
            if (C160600cj.LIZ) {
                setAnimConfig(new C1EDQ() { // from class: X.0uDR
                    @Override // X.C1EDQ
                    public final ObjectAnimator LIZ(View v) {
                        Intrinsics.checkNotNullParameter(v, "v");
                        return null;
                    }

                    @Override // X.C1EDQ
                    public final ObjectAnimator LIZIZ(View v) {
                        BottomSheetDialog bottomSheetDialog;
                        FrameLayout bottomSheet;
                        Intrinsics.checkNotNullParameter(v, "v");
                        Dialog dialog = this.LIZ.getDialog();
                        if (!(dialog instanceof DuxBasePanelDialog) || (bottomSheetDialog = (BottomSheetDialog) dialog) == null || (bottomSheet = bottomSheetDialog.getBottomSheet()) == null) {
                            return null;
                        }
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(v, (Property<View, Float>) View.TRANSLATION_Y, bottomSheet.getTranslationY(), this.LIZ.rootViewHeight);
                        objectAnimatorOfFloat.setDuration(160L);
                        objectAnimatorOfFloat.setInterpolator(new InterpolatorC300840Bjz(0.3f, 0.0f, 0.9f, 0.6f));
                        return objectAnimatorOfFloat;
                    }
                });
            }
        }
    }

    public final void setDismissReason(String str) {
        this.dismissReason = str;
    }

    public final void setListComponent(CompilationListFragment compilationListFragment) {
        this.listComponent = compilationListFragment;
    }

    public final void setMixFlowProvider(InterfaceC1699710uDu interfaceC1699710uDu) {
        this.mixFlowProvider = interfaceC1699710uDu;
    }

    public final void setMixParam(MixVideoParam mixVideoParam) {
        this.mixParam = mixVideoParam;
    }

    public final void setScrollToEpisode(Long l) {
        this.scrollToEpisode = l;
    }

    @Override // X.InterfaceC1699280uDD
    public void hide(String str) {
        this.dismissReason = str;
        dismissAllowingStateLoss();
    }

    @Override // X.InterfaceC1699280uDD
    public void setDialogCallBack(InterfaceC1699520uDb callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.dialogCallBack = callBack;
    }

    @Override // X.InterfaceC1699280uDD
    public void setListConfig(C1699430uDS config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
    }

    public void setOnBackPressedCallback(OnBackPressedCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.backPressedCallback = callback;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        checkPadContainerHeight();
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        String mixId;
        DialogShowingManager dialogShowingManager;
        MixVideoParam mixVideoParam = this.mixParam;
        if (mixVideoParam != null) {
            mixId = mixVideoParam.getMixId();
        } else {
            mixId = null;
        }
        C1296900jkD.LIZJ(mixId, "mix_video_play").LIZIZ();
        initPanel();
        if (!C2396821IlR.LIZIZ.LJIIZILJ() && (dialogShowingManager = getDialogShowingManager()) != null) {
            dialogShowingManager.setMixDialogShowing(true);
        }
        return super.onCreateDialog(bundle);
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        DialogShowingManager dialogShowingManager = getDialogShowingManager();
        if (dialogShowingManager != null) {
            dialogShowingManager.setMixDialogShowing(false);
        }
        if (C2396821IlR.LIZIZ.LJIIZILJ() && Intrinsics.areEqual(IPadMultiScreenDelegate.INSTANCE.LJIIIZ(), "slide_right")) {
            this.dismissReason = "slide_video_right";
        }
        onDialogDismiss();
    }

    public final void openDownloadPage(Context context) {
        MixStruct mixStructLIZ;
        Aweme second;
        C1699210uD6 c1699210uD6H2;
        C1406440mat c1406440mat;
        Pair<? extends Source, ? extends Aweme> value;
        C1699210uD6 c1699210uD6H22;
        C1406440mat c1406440mat2;
        Pair<? extends Source, ? extends Aweme> value2;
        C1699630uDm c1699630uDmFl1;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Class<? extends FragmentActivity> cls = C1230970i1s.LIZ;
            C1230970i1s.LIZ(activity, CompilationDownloadActivity.class);
        }
        CompilationFlow compilationFlow = this.dataFlow;
        Aweme second2 = null;
        if (compilationFlow != null && (c1699630uDmFl1 = compilationFlow.Fl1()) != null) {
            mixStructLIZ = c1699630uDmFl1.LIZ();
        } else {
            mixStructLIZ = null;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//compilation/download");
        smartRouteBuildRoute.withParam("mix_info", (Serializable) mixStructLIZ);
        smartRouteBuildRoute.withParam("previous_page", "compilation_play");
        InterfaceC1699710uDu interfaceC1699710uDu = this.mixFlowProvider;
        if (interfaceC1699710uDu != null && (c1699210uD6H22 = interfaceC1699710uDu.H2()) != null && (c1406440mat2 = c1699210uD6H22.d) != null && (value2 = c1406440mat2.getValue()) != null) {
            second = value2.getSecond();
        } else {
            second = null;
        }
        smartRouteBuildRoute.withParam("just_watched_episode", C1694890u68.LJFF(second));
        InterfaceC1699710uDu interfaceC1699710uDu2 = this.mixFlowProvider;
        if (interfaceC1699710uDu2 != null && (c1699210uD6H2 = interfaceC1699710uDu2.H2()) != null && (c1406440mat = c1699210uD6H2.d) != null && (value = c1406440mat.getValue()) != null) {
            second2 = value.getSecond();
        }
        smartRouteBuildRoute.withParam("latest_watched_episode", C1694890u68.LJFF(second2));
        smartRouteBuildRoute.open(1, new OnActivityResultCallback() { // from class: X.0uDy
            @Override // com.bytedance.router.OnActivityResultCallback
            public final void onActivityResult(int i, int i2, Intent intent) {
                Context context2;
                if (i2 == 1 && (context2 = this.LIZ.getContext()) != null) {
                    DownLoadUtils.LJIIIZ(DownLoadUtils.LIZ, context2, "compilation_download", this.LIZ.getView(), 28);
                }
            }
        });
    }

    @JvmStatic
    public static final CompilationDialogFragment create(InterfaceC1699710uDu provider, MixVideoParam mixVideoParam) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(provider, "provider");
        CompilationDialogFragment compilationDialogFragment = new CompilationDialogFragment();
        compilationDialogFragment.setMixFlowProvider(provider);
        compilationDialogFragment.setMixParam(mixVideoParam);
        return compilationDialogFragment;
    }

    public final void handleSwipe(float f, MotionEvent motionEvent) {
        BottomSheetDialog bottomSheetDialog;
        FrameLayout bottomSheet;
        boolean z;
        Dialog dialog = getDialog();
        if ((dialog instanceof DuxBasePanelDialog) && (bottomSheetDialog = (BottomSheetDialog) dialog) != null && (bottomSheet = bottomSheetDialog.getBottomSheet()) != null) {
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                z = false;
            } else {
                z = true;
            }
            float fCurrentTimeMillis = f / (System.currentTimeMillis() - this.swipeStartTime);
            if ((!z || f <= this.rootViewHeight * 0.3d) && fCurrentTimeMillis <= 300.0f) {
                if (f > 0.0f && motionEvent.getAction() == 2) {
                    bottomSheet.setTranslationY(f);
                    bottomSheet.requestLayout();
                    bottomSheet.invalidate();
                } else {
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(bottomSheet, (Property<FrameLayout, Float>) View.TRANSLATION_Y, bottomSheet.getTranslationY(), 0.0f);
                    this.tranAnimator = objectAnimatorOfFloat;
                    if (objectAnimatorOfFloat != null) {
                        objectAnimatorOfFloat.setDuration(120L);
                    }
                    ObjectAnimator objectAnimator = this.tranAnimator;
                    if (objectAnimator != null) {
                        objectAnimator.setInterpolator(new InterpolatorC300840Bjz(0.3f, 0.0f, 0.9f, 0.6f));
                    }
                    ObjectAnimator objectAnimator2 = this.tranAnimator;
                    if (objectAnimator2 != null) {
                        objectAnimator2.start();
                    }
                }
            } else {
                hide("right_slide");
            }
            if (z) {
                this.swipeStartTime = 0L;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.06r0, android.view.View, android.view.ViewGroup] */
    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        final Context context;
        BottomSheetDialog bottomSheetDialog;
        FrameLayout bottomSheet;
        FragmentActivity activity;
        OnBackPressedDispatcher onBackPressedDispatcher;
        C1699210uD6 c1699210uD6H2;
        MutableLiveData<Pair<Source, Aweme>> mutableLiveData;
        C1699630uDm c1699630uDmFl1;
        MutableLiveData<MixStruct> mutableLiveData2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        doMonitor();
        initView();
        initComponent();
        initBottomAction();
        CompilationFlow compilationFlow = this.dataFlow;
        if (compilationFlow != null && (c1699630uDmFl1 = compilationFlow.Fl1()) != null && (mutableLiveData2 = c1699630uDmFl1.LIZIZ) != null) {
            mutableLiveData2.observe(this, new C510130Jsm(new ALambdaS917S0100000_33(this, 412)));
        }
        if (C2396821IlR.LIZIZ.LJIIZILJ()) {
            InterfaceC1699710uDu interfaceC1699710uDu = this.mixFlowProvider;
            if (interfaceC1699710uDu != null && (c1699210uD6H2 = interfaceC1699710uDu.H2()) != null && (mutableLiveData = c1699210uD6H2.c) != null) {
                mutableLiveData.observe(this, new C510130Jsm(new ALambdaS917S0100000_33(this, 413)));
            }
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0uDl
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SegmentPresenter segmentPresenterHV;
                    C094X c094x;
                    CompilationListFragment listComponent = this.a.getListComponent();
                    if (listComponent != null && (segmentPresenterHV = listComponent.HV()) != null && (c094x = segmentPresenterHV.LJIIIIZZ) != null) {
                        segmentPresenterHV.LJ(c094x.c);
                    }
                }
            });
        }
        OnBackPressedCallback onBackPressedCallback = this.backPressedCallback;
        if (onBackPressedCallback != null && (activity = getActivity()) != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
            onBackPressedDispatcher.addCallback(onBackPressedCallback);
        }
        if (C160600cj.LIZ && (context = getContext()) != null) {
            Dialog dialog = getDialog();
            if ((dialog instanceof DuxBasePanelDialog) && (bottomSheetDialog = (BottomSheetDialog) dialog) != null && (bottomSheet = bottomSheetDialog.getBottomSheet()) != null) {
                ViewGroup viewGroupLIZIZ = C0WJ0.LIZIZ(bottomSheet);
                if ((viewGroupLIZIZ instanceof CoordinatorLayout) && viewGroupLIZIZ != 0) {
                    ViewGroup.LayoutParams layoutParams = bottomSheet.getLayoutParams();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupLIZIZ, bottomSheet);
                    ?? r1 = new FrameLayout(context) { // from class: X.06r0
                        public float a;
                        public float b;
                        public boolean c;
                        public InterfaceC1778006r1 d;

                        public final void setOnSwipeDismissListener(InterfaceC1778006r1 listener) {
                            Intrinsics.checkNotNullParameter(listener, "listener");
                            this.d = listener;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(context, null, 0);
                            Intrinsics.checkNotNullParameter(context, "context");
                        }

                        public static View LIZ(ViewGroup viewGroup) {
                            View viewLIZ;
                            int childCount = viewGroup.getChildCount();
                            for (int i = 0; i < childCount; i++) {
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof RecyclerView) && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.canScrollHorizontally(1) || viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.canScrollHorizontally(-1))) {
                                    return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                                }
                                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ViewGroup) && (viewLIZ = LIZ((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) != null) {
                                    return viewLIZ;
                                }
                            }
                            return null;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:17:0x0037  */
                        @Override // android.view.View
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final boolean onTouchEvent(android.view.MotionEvent r7) {
                            /*
                                r6 = this;
                                java.lang.String r0 = "event"
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                                int r1 = r7.getAction()
                                r2 = 1
                                if (r1 == r2) goto L37
                                r0 = 2
                                if (r1 == r0) goto L21
                                r0 = 3
                                if (r1 == r0) goto L37
                            L12:
                                boolean r2 = super.onTouchEvent(r7)
                            L16:
                                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
                                if (r0 == 0) goto L6f
                                boolean r5 = r0.booleanValue()
                                goto L50
                            L21:
                                boolean r0 = r6.c
                                if (r0 == 0) goto L12
                                float r1 = r7.getX()
                                float r0 = r6.a
                                float r1 = r1 - r0
                                r7.getY()
                                X.06r1 r0 = r6.d
                                if (r0 == 0) goto L16
                                r0.LIZ(r7, r1)
                                goto L16
                            L37:
                                boolean r0 = r6.c
                                if (r0 == 0) goto L12
                                float r1 = r7.getX()
                                float r0 = r6.a
                                float r1 = r1 - r0
                                r7.getY()
                                X.06r1 r0 = r6.d
                                if (r0 == 0) goto L4c
                                r0.LIZ(r7, r1)
                            L4c:
                                r0 = 0
                                r6.c = r0
                                goto L16
                            L50:
                                X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L62
                                boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L62
                                if (r0 == 0) goto L6e
                                X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L62
                                boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L62
                                if (r0 == 0) goto L6e
                                defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> L62
                                return r5
                            L62:
                                r4 = move-exception
                                java.lang.String r3 = "java/lang/Exception"
                                java.lang.String r2 = "1"
                                java.lang.String r1 = "c.s.a.u.aw.mix1.re.di.SwipeDismissFrameLayout"
                                java.lang.String r0 = "com_ss_android_ugc_aweme_mix_refactor_dialog_SwipeDismissFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
                                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                            L6e:
                                return r5
                            L6f:
                                java.lang.NullPointerException r1 = new java.lang.NullPointerException
                                java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
                                r1.<init>(r0)
                                throw r1
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1777906r0.onTouchEvent(android.view.MotionEvent):boolean");
                        }

                        /* JADX WARN: Removed duplicated region for block: B:30:0x008c  */
                        @Override // android.view.ViewGroup
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final boolean onInterceptTouchEvent(android.view.MotionEvent r13) {
                            /*
                                r12 = this;
                                java.lang.String r0 = "ev"
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
                                int r0 = r13.getAction()
                                r4 = 0
                                if (r0 == 0) goto L91
                                r6 = 2
                                if (r0 != r6) goto L8c
                                float r11 = r13.getX()
                                float r0 = r12.a
                                float r11 = r11 - r0
                                float r10 = r13.getY()
                                float r0 = r12.b
                                float r10 = r10 - r0
                                android.view.View r5 = LIZ(r12)
                                float r0 = java.lang.Math.abs(r10)
                                double r2 = (double) r0
                                float r0 = java.lang.Math.abs(r11)
                                double r0 = (double) r0
                                double r0 = java.lang.Math.atan2(r2, r0)
                                double r8 = java.lang.Math.toDegrees(r0)
                                r7 = 1
                                if (r5 == 0) goto L63
                                int[] r6 = new int[r6]
                                com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(r5, r6)
                                float r0 = r13.getRawX()
                                int r3 = (int) r0
                                float r0 = r13.getRawY()
                                int r2 = (int) r0
                                r1 = r6[r4]
                                if (r3 <= r1) goto L63
                                int r0 = r5.getWidth()
                                int r1 = r1 + r0
                                if (r3 >= r1) goto L63
                                r1 = r6[r7]
                                if (r2 <= r1) goto L63
                                int r0 = r5.getHeight()
                                int r1 = r1 + r0
                                if (r2 >= r1) goto L63
                                r0 = -1
                                boolean r0 = r5.canScrollHorizontally(r0)
                                if (r0 != r7) goto L63
                                r4 = 1
                            L63:
                                r1 = 4633641066610819072(0x404e000000000000, double:60.0)
                                int r0 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
                                if (r0 >= 0) goto L8c
                                r0 = 0
                                int r0 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
                                if (r0 <= 0) goto L8c
                                float r1 = java.lang.Math.abs(r10)
                                float r0 = java.lang.Math.abs(r11)
                                int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                                if (r0 >= 0) goto L8c
                                if (r4 != 0) goto L8c
                                r12.c = r7
                                r12.requestDisallowInterceptTouchEvent(r7)
                            L81:
                                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r7)
                                if (r0 == 0) goto Lca
                                boolean r5 = r0.booleanValue()
                                goto Lab
                            L8c:
                                boolean r7 = super.onInterceptTouchEvent(r13)
                                goto L81
                            L91:
                                float r0 = r13.getX()
                                r12.a = r0
                                float r0 = r13.getY()
                                r12.b = r0
                                r12.c = r4
                                X.06r1 r0 = r12.d
                                if (r0 == 0) goto La6
                                r0.onStart()
                            La6:
                                boolean r7 = super.onInterceptTouchEvent(r13)
                                goto L81
                            Lab:
                                X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lbd
                                boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lbd
                                if (r0 == 0) goto Lc9
                                X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lbd
                                boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lbd
                                if (r0 == 0) goto Lc9
                                defpackage.v2.LIZIZ(r5, r13, r12)     // Catch: java.lang.Exception -> Lbd
                                return r5
                            Lbd:
                                r4 = move-exception
                                java.lang.String r3 = "java/lang/Exception"
                                java.lang.String r2 = "1"
                                java.lang.String r1 = "c.s.a.u.aw.mix1.re.di.SwipeDismissFrameLayout"
                                java.lang.String r0 = "com_ss_android_ugc_aweme_mix_refactor_dialog_SwipeDismissFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
                                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                            Lc9:
                                return r5
                            Lca:
                                java.lang.NullPointerException r1 = new java.lang.NullPointerException
                                java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
                                r1.<init>(r0)
                                throw r1
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1777906r0.onInterceptTouchEvent(android.view.MotionEvent):boolean");
                        }
                    };
                    r1.addView(bottomSheet);
                    viewGroupLIZIZ.addView((View) r1, layoutParams);
                    r1.setOnSwipeDismissListener(new InterfaceC1778006r1() { // from class: X.0uDZ
                        @Override // X.InterfaceC1778006r1
                        public final void onStart() {
                            this.LIZ.swipeStartTime = System.currentTimeMillis();
                        }

                        @Override // X.InterfaceC1778006r1
                        public final void LIZ(MotionEvent event, float f) {
                            Intrinsics.checkNotNullParameter(event, "event");
                            this.LIZ.handleSwipe(f, event);
                        }
                    });
                }
            }
        }
    }

    @Override // X.InterfaceC1699280uDD
    public void show(FragmentManager fm, long j, String str) {
        Intrinsics.checkNotNullParameter(fm, "fm");
        if (!isAdded()) {
            FragmentTransaction fragmentTransactionBeginTransaction = fm.beginTransaction();
            fragmentTransactionBeginTransaction.remove(this);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            FragmentTransaction fragmentTransactionBeginTransaction2 = fm.beginTransaction();
            fragmentTransactionBeginTransaction2.add(this, str);
            fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
            this.scrollToEpisode = Long.valueOf(j);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        CompilationFlow compilationFlowLIZ;
        String previousPage;
        ViewParent parent;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        ViewGroup viewGroup2;
        String previousPage2;
        CompilationFlow compilationFlow;
        CompilationFlow compilationFlow2;
        List<Aweme> listNl1;
        C1699660uDp c1699660uDpLE;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        InterfaceC1699710uDu interfaceC1699710uDu = this.mixFlowProvider;
        String mixId = null;
        if (interfaceC1699710uDu != null && (c1699660uDpLE = interfaceC1699710uDu.lE()) != null) {
            compilationFlowLIZ = c1699660uDpLE.LIZ();
        } else {
            compilationFlowLIZ = null;
        }
        this.dataFlow = compilationFlowLIZ;
        if (compilationFlowLIZ != null) {
            compilationFlowLIZ.Hl1(false);
        }
        MixVideoParam mixVideoParam = this.mixParam;
        if (mixVideoParam != null) {
            previousPage = mixVideoParam.getPreviousPage();
        } else {
            previousPage = null;
        }
        if (!Intrinsics.areEqual(previousPage, "offline_active_download")) {
            MixVideoParam mixVideoParam2 = this.mixParam;
            if (mixVideoParam2 != null) {
                previousPage2 = mixVideoParam2.getPreviousPage();
            } else {
                previousPage2 = null;
            }
            if (!Intrinsics.areEqual(previousPage2, "offline_mode") && (((compilationFlow = this.dataFlow) == null || (listNl1 = compilationFlow.nl1()) == null || ((ArrayList) listNl1).size() < 2) && (compilationFlow2 = this.dataFlow) != null)) {
                compilationFlow2.qU(null);
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0a15, viewGroup, false);
        View view = this.cachedView;
        if (view != null) {
            parent = view.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, this.cachedView);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            Context context = getContext();
            if (context != null) {
                if (this.config.LJI.auto()) {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060004);
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06011b);
                }
                gradientDrawable.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackground(gradientDrawable);
        }
        MixVideoParam mixVideoParam3 = this.mixParam;
        if (mixVideoParam3 != null) {
            mixId = mixVideoParam3.getMixId();
        }
        C1699230uD8 c1699230uD8LIZJ = C1296900jkD.LIZJ(mixId, "mix_video_play");
        c1699230uD8LIZJ.getClass();
        if (!Intrinsics.areEqual(c1699230uD8LIZJ, C1296900jkD.LIZJ) && c1699230uD8LIZJ.LJIIIZ()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = c1699230uD8LIZJ.LJIIJ;
            if (j != 0) {
                c1699230uD8LIZJ.LJIJJ = jCurrentTimeMillis - j;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
