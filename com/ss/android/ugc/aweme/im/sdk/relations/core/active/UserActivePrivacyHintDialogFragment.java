package com.ss.android.ugc.aweme.im.sdk.relations.core.active;

import X.AbstractC1848280y5X;
import X.AbstractC1859050yMu;
import X.C0FQE;
import X.C1321804zd;
import X.C1726060uuP;
import X.C1745020vOz;
import X.C1750490vXo;
import X.C1754050vdY;
import X.C1754270vdu;
import X.C1847060y3Z;
import X.C1847980y53;
import X.C1848230y5S;
import X.C1848240y5T;
import X.C1848250y5U;
import X.C1848260y5V;
import X.C1848270y5W;
import X.C1848290y5Y;
import X.C1848310y5a;
import X.C1848320y5b;
import X.C1848330y5c;
import X.C1848340y5d;
import X.C1848350y5e;
import X.C1849320y7D;
import X.C1849720y7r;
import X.C1866710yZG;
import X.C1DEC;
import X.C1DED;
import X.C349901Hi;
import X.C504990JkU;
import X.C555440Ljf;
import X.C568800MCl;
import X.InterfaceC1848380y5h;
import X.InterfaceC1851520yAl;
import X.InterfaceC398260Fcj;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS73S0100000_36;
import Y.AConsumerS115S0100000_28;
import Y.AUListenerS192S0100000_4;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.aweme.im.platform.host.model.pad.IMPadComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.abtest.IMOneWayCFSettings;
import com.ss.android.ugc.aweme.im.internal.ILegacyService;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.viewmodel.UserActivePrivacyViewModel;
import com.ss.android.ugc.aweme.im.service.experiment.IMReduceRecommendGlobalTextExp;
import com.ss.android.ugc.aweme.im.service.experiment.ImOnlineStatusPanelConfigSetting;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.dialog.PadBubbleDialogAnchorConfig;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.exview.ImImageView;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.ALambdaS946S0100000_9;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class UserActivePrivacyHintDialogFragment extends BottomSheetDialogFragment implements IMPadComponent, InterfaceC398260Fcj, SceneInterface {
    public static final C1847980y53 Companion = new C1847980y53();
    public static final float DP_21 = DuxUnitExtensionKt.LIZ(21.0f);
    public static int dialogStyle;
    public static boolean isActiveSettingFetching;
    public static Function1<? super Boolean, Unit> mCallback;
    public static Function3<? super Integer, ? super Boolean, ? super BottomSheetDialogFragment, Unit> mSelectCallback;
    public Object handle;
    public View lineBelow;
    public BottomSheetBehavior<View> mBottomSheetBehavior;
    public boolean mCallCancel;
    public boolean mIsViewValid;
    public CommonItemView privacySwitch;
    public Function1<? super Boolean, Unit> successCallback;
    public UserActivePrivacyViewModel viewModel;
    public final /* synthetic */ C1847060y3Z $$delegate_0 = new C1847060y3Z(0);
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final Lazy mEnterFrom$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 357));

    @JvmStatic
    public static final boolean shouldShow() {
        Companion.getClass();
        return C1847980y53.LIZJ();
    }

    @JvmStatic
    public static final DialogFragment show(FragmentManager fragmentManager, String str, Function1<? super Boolean, Unit> function1, Function3<? super Integer, ? super Boolean, ? super BottomSheetDialogFragment, Unit> function3) {
        Companion.getClass();
        return C1847980y53.LIZLLL(fragmentManager, str, function1, function3);
    }

    @JvmStatic
    public static final void showWithEnterFrom(FragmentManager fragmentManager, String str, Function1<? super Boolean, Unit> function1) {
        Companion.getClass();
        C1847980y53.LJ(fragmentManager, str, function1);
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public void executePadAdaptOperation() {
    }

    @Override // X.InterfaceC398260Fcj
    public int getDp(int i) {
        return this.$$delegate_0.getDp(i);
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public float getPadAdaptContentPaddingTop() {
        return 6.0f;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public int getPadAdaptMaxHeight(float f, float f2) {
        return -1;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public PadBubbleDialogAnchorConfig getPadBubbleAnchorConfig() {
        return null;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public UserActivePrivacyHintDialogFragment getPointer() {
        return this;
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/relations/core/active/UserActivePrivacyHintDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "UserActivePrivacyHintDialogFragment";
    }

    public <T> T hookLayoutInflater(Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return (T) this.$$delegate_0.LIZ(block);
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public boolean isNeedTopBar() {
        return true;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public Object getHandle() {
        return this.handle;
    }

    public final Function1<Boolean, Unit> getSuccessCallback() {
        return this.successCallback;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public IMPadComponent.Type type() {
        return IMPadComponent.Type.IPadDialogAdapter;
    }

    /* renamed from: com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActivePrivacyHintDialogFragment$updateDialogView$1, reason: invalid class name */
    /* loaded from: classes23.dex */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Unit> {
        public AnonymousClass1(Object obj) {
            super(0, obj, UserActivePrivacyHintDialogFragment.class, "onReduceRecommendClick", "onReduceRecommendClick()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((UserActivePrivacyHintDialogFragment) this.receiver).onReduceRecommendClick();
        }
    }

    private final void mobPrivacyClick() {
        C1866710yZG.onEventV3("online_status_privacy_window_click");
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public /* bridge */ /* synthetic */ Object getPointer() {
        getPointer();
        return this;
    }

    private final String getMEnterFrom() {
        return (String) this.mEnterFrom$delegate.getValue();
    }

    private final void setBottomSheetCallback() {
        BottomSheetBehavior<View> bottomSheetBehavior = getBottomSheetBehavior();
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0k9v
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View p0, float f) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View bottomSheet, int i) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    if (i == 5) {
                        this.LIZ.dismiss();
                    }
                }
            });
        }
    }

    private final void setupClickListeners() {
        setupPermissionOptionClickListeners();
        setupEditButtonClickListeners();
        setupOtherButtonClickListeners();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        PlatformAbility.LIZIZ.getPad().LJIILL(this);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.mIsViewValid = false;
        _$_clearFindViewByIdCache();
    }

    public final void onPrivacyClick() {
        C1726060uuP.LIZIZ("aweme://privacy/setting", "user_avtive_privacy_hint");
        mobPrivacyClick();
        dismiss();
    }

    private final void mobImpression() {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", getMEnterFrom());
        C1866710yZG.LJFF("online_status_privacy_window_show", c1849320y7D.builder());
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public C1DEC getPadAdaptDialogConfig() {
        return new C1DEC(0, new C1DED(2.0f, 2.0f, 2.0f, 0.0f), false, 1019);
    }

    private final BottomSheetBehavior<View> getBottomSheetBehavior() {
        Object parent;
        ViewGroup.LayoutParams layoutParams;
        Object behavior;
        CoordinatorLayout.LayoutParams layoutParams2;
        View view;
        BottomSheetBehavior<View> bottomSheetBehavior = this.mBottomSheetBehavior;
        if (bottomSheetBehavior != null) {
            return bottomSheetBehavior;
        }
        View view2 = getView();
        BottomSheetBehavior<View> bottomSheetBehavior2 = null;
        if (view2 != null) {
            parent = view2.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view = (View) parent) != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof CoordinatorLayout.LayoutParams) && (layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams) != null) {
            behavior = layoutParams2.getBehavior();
        } else {
            behavior = null;
        }
        if (behavior instanceof BottomSheetBehavior) {
            bottomSheetBehavior2 = (BottomSheetBehavior) behavior;
        }
        this.mBottomSheetBehavior = bottomSheetBehavior2;
        return bottomSheetBehavior2;
    }

    private final void loadUserAvatar() {
        C555440Ljf c555440Ljf = new C555440Ljf((ImageView) _$_findCachedViewById(R.id.image));
        c555440Ljf.LIZ.setUrlModel(C0FQE.LIZIZ().getAvatarLarger());
        c555440Ljf.LIZ("cause_UserActivePrivacyHintDialogFragment");
        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
    }

    private final void observeViewModel() {
        UserActivePrivacyViewModel userActivePrivacyViewModel = this.viewModel;
        UserActivePrivacyViewModel userActivePrivacyViewModel2 = null;
        if (userActivePrivacyViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            userActivePrivacyViewModel = null;
        }
        userActivePrivacyViewModel.b.observe(getViewLifecycleOwner(), new C1321804zd(new ALambdaS920S0100000_36(this, 383)));
        UserActivePrivacyViewModel userActivePrivacyViewModel3 = this.viewModel;
        if (userActivePrivacyViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            userActivePrivacyViewModel2 = userActivePrivacyViewModel3;
        }
        userActivePrivacyViewModel2.d.observe(getViewLifecycleOwner(), new C1321804zd(new ALambdaS920S0100000_36(this, 384)));
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        BottomSheetBehavior<View> bottomSheetBehavior = getBottomSheetBehavior();
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setState(4);
        }
        Function1<? super Boolean, Unit> function1 = mCallback;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
        try {
            super.dismiss();
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.co.act8.use10", "dis", "java/lang/IllegalStateException", ProfileManager.VERSION);
            super.dismissAllowingStateLoss();
        }
    }

    public final void onDialogShow() {
        Object parent;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2;
        View view3 = getView();
        Object parent2 = null;
        if (view3 != null) {
            parent = view3.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view2 = (View) parent) != null) {
            parent2 = view2.getParent();
        }
        if ((parent2 instanceof View) && (view = (View) parent2) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v9__res_0x7f0a9185)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 2868));
        }
    }

    public final void onReduceRecommendClick() {
        C1849720y7r.LJII(C1849720y7r.LIZIZ(false).size(), "click", "online_board_setting");
        EnterRelationParams.V2.getClass();
        EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(37, null);
        builderLIZ.LIZ.f10894Y = 0;
        builderLIZ.setEnterMethod(getMEnterFrom());
        EnterRelationParams enterRelationParams = builderLIZ.LIZ;
        enterRelationParams.F = "online_board_setting";
        ILegacyService iLegacyServiceLJFF = C1754270vdu.LJFF();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        iLegacyServiceLJFF.startRelationSelectActivity(contextRequireContext, enterRelationParams);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        Window window;
        if (!this.mCallCancel) {
            try {
                Dialog dialog = getDialog();
                if (dialog != null && (window = dialog.getWindow()) != null) {
                    window.setWindowAnimations(0);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.co.act8.use10", "osto", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        C504990JkU.LIZ(fragmentActivityRequireActivity).el1(true);
        super.onStop();
    }

    private final void setupEditButtonClickListeners() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.dxs);
        if (view_$_findCachedViewById != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view_$_findCachedViewById, R.id.mw_)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 2869));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(_$_findCachedViewById(R.id.upb), R.id.mw_);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(this, 2870));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(_$_findCachedViewById(R.id.upa), R.id.mw_);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS40S0100000_2(this, 2871));
        }
    }

    private final void setupOtherButtonClickListeners() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.und), new ACListenerS40S0100000_2(this, 2872));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.action), new ACListenerS40S0100000_2(this, 2873));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.close), new ACListenerS40S0100000_2(this, 2874));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.nxv), new ACListenerS40S0100000_2(this, 2875));
        CommonItemView commonItemView = this.privacySwitch;
        if (commonItemView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("privacySwitch");
            commonItemView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView, new ACListenerS73S0100000_36(this, 49));
    }

    private final void setupPermissionOptionClickListeners() {
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.uo__res_0x7f0a87ec);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ACListenerS40S0100000_2(this, 2876));
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.upb);
        if (view_$_findCachedViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, new ACListenerS40S0100000_2(this, 2877));
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.dxs);
        if (view_$_findCachedViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById3, new ACListenerS40S0100000_2(this, 2878));
        }
        View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.upa);
        if (view_$_findCachedViewById4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById4, new ACListenerS40S0100000_2(this, 2879));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.uo__res_0x7f0a87ed), new ACListenerS40S0100000_2(this, 2880));
    }

    private final void setupTextContent() {
        String string;
        String string2;
        String string3;
        Context context = getContext();
        CommonItemView commonItemView = null;
        if (context != null && (string3 = context.getString(R.string.__res_0x7f114c9c)) != null && string3.length() > 0) {
            ((TextView) _$_findCachedViewById(R.id.title)).setText(string3);
        }
        Context context2 = getContext();
        if (context2 != null && (string2 = context2.getString(R.string.__res_0x7f114c9b)) != null && string2.length() > 0) {
            ((TextView) _$_findCachedViewById(R.id.content)).setText(string2);
        }
        Context context3 = getContext();
        if (context3 != null && (string = context3.getString(R.string.__res_0x7f114c9a)) != null && string.length() > 0) {
            CommonItemView commonItemView2 = this.privacySwitch;
            if (commonItemView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("privacySwitch");
            } else {
                commonItemView = commonItemView2;
            }
            commonItemView.setLeftText(string);
        }
    }

    private final void trySyncCloseFriends() {
        if (IMOneWayCFSettings.LIZ()) {
            InterfaceC1851520yAl friends = PlatformAbility.LIZIZ.getFriends();
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            friends.LJI(viewLifecycleOwner, new ALambdaS920S0100000_36(this, 385));
            return;
        }
        Observable observableLJJJJ = PlatformAbility.LIZIZ.getFriends().LJJJJ();
        if (observableLJJJJ == null) {
            return;
        }
        observableLJJJJ.subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS920S0100000_36(this, 386), 57), new AConsumerS115S0100000_28((Function1) AFLambdaS383S0000000_25.get$arr$(416), 57));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        View view;
        BottomSheetBehavior<View> bottomSheetBehavior;
        View view2;
        super.onStart();
        setBottomSheetCallback();
        View view3 = getView();
        Object parent = null;
        if (view3 != null) {
            parent = view3.getParent();
        }
        if ((parent instanceof View) && (view2 = (View) parent) != null) {
            view2.setBackgroundColor(0);
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getPad().isPad() && (bottomSheetBehavior = getBottomSheetBehavior()) != null) {
            bottomSheetBehavior.setState(3);
        }
        if (!platformAbility.getPad().LJI() && (view = getView()) != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0jum
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Window window;
                    Dialog dialog = this.a.getDialog();
                    if (dialog != null && (window = dialog.getWindow()) != null) {
                        window.setWindowAnimations(R.style.__res_0x7f12091f);
                    }
                }
            }, 50L);
        }
    }

    private final void tryOrderOptionList() {
        List<Integer> list = ImOnlineStatusPanelConfigSetting.LIZ().getList();
        List defaultOrder = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 5, 3, 4});
        Map permissionToViewMap = MapsKt__MapsKt.mapOf(TuplesKt.to(1, _$_findCachedViewById(R.id.uo__res_0x7f0a87ec)), TuplesKt.to(2, _$_findCachedViewById(R.id.upb)), TuplesKt.to(3, _$_findCachedViewById(R.id.upa)), TuplesKt.to(4, _$_findCachedViewById(R.id.uo__res_0x7f0a87ed)), TuplesKt.to(5, _$_findCachedViewById(R.id.dxs)));
        if (!Intrinsics.areEqual(ImOnlineStatusPanelConfigSetting.LIZ(), ImOnlineStatusPanelConfigSetting.LIZ)) {
            C1848310y5a c1848310y5a = C1848310y5a.LIZ;
            ViewGroup viewGroup = (ViewGroup) _$_findCachedViewById(R.id.uny);
            c1848310y5a.getClass();
            Intrinsics.checkNotNullParameter(defaultOrder, "defaultOrder");
            Intrinsics.checkNotNullParameter(permissionToViewMap, "permissionToViewMap");
            if (list != null && !list.isEmpty()) {
                if (defaultOrder.size() == list.size()) {
                    int size = defaultOrder.size();
                    for (int i = 0; i < size; i++) {
                        if (((Number) defaultOrder.get(i)).intValue() == list.get(i).intValue()) {
                        }
                    }
                    return;
                }
                if (viewGroup != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                }
                Map mutableMap = MapsKt__MapsKt.toMutableMap(permissionToViewMap);
                Iterator<Integer> it = list.iterator();
                while (it.hasNext()) {
                    View view = (View) mutableMap.remove(Integer.valueOf(it.next().intValue()));
                    if (view != null && viewGroup != null) {
                        viewGroup.addView(view);
                    }
                }
                for (View view2 : mutableMap.values()) {
                    if (viewGroup != null) {
                        viewGroup.addView(view2);
                    }
                }
            }
        }
    }

    private final void updateDialogView() {
        String strLIZ;
        String strLIZIZ;
        String strLIZJ;
        String strLIZ2;
        String strLIZIZ2;
        String strLIZJ2;
        Set setLIZIZ = C1849720y7r.LIZIZ(false);
        new LinkedHashSet();
        C1848310y5a c1848310y5a = C1848310y5a.LIZ;
        int i = dialogStyle;
        TextView textView = (TextView) _$_findCachedViewById(R.id.title);
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.content);
        CommonItemView commonItemView = this.privacySwitch;
        if (commonItemView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("privacySwitch");
            commonItemView = null;
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.action);
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.lal);
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.und);
        TextView textView3 = (TextView) _$_findCachedViewById(R.id.vtx);
        View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.uok);
        View view_$_findCachedViewById5 = _$_findCachedViewById(R.id.nxv);
        View view = this.lineBelow;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lineBelow");
            view = null;
        }
        Context context = getContext();
        String enterFrom = getMEnterFrom();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this);
        c1848310y5a.getClass();
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (i == 1) {
            C1848290y5Y c1848290y5YLIZ = C349901Hi.LIZ();
            if (c1848290y5YLIZ != null && (strLIZJ2 = c1848290y5YLIZ.LIZJ()) != null && strLIZJ2.length() > 0 && textView != null) {
                textView.setText(strLIZJ2);
            }
            C1848290y5Y c1848290y5YLIZ2 = C349901Hi.LIZ();
            if (c1848290y5YLIZ2 != null && (strLIZIZ2 = c1848290y5YLIZ2.LIZIZ()) != null && strLIZIZ2.length() > 0 && textView2 != null) {
                textView2.setText(strLIZIZ2);
            }
            C1848290y5Y c1848290y5YLIZ3 = C349901Hi.LIZ();
            if (c1848290y5YLIZ3 != null && (strLIZ2 = c1848290y5YLIZ3.LIZ()) != null && strLIZ2.length() > 0 && commonItemView != null) {
                commonItemView.setLeftText(strLIZ2);
            }
        } else {
            C1848290y5Y c1848290y5YLIZ4 = C349901Hi.LIZ();
            if (c1848290y5YLIZ4 != null && (strLIZJ = c1848290y5YLIZ4.LIZJ()) != null && strLIZJ.length() > 0 && textView != null) {
                textView.setText(strLIZJ);
            }
            C1848290y5Y c1848290y5YLIZ5 = C349901Hi.LIZ();
            if (c1848290y5YLIZ5 != null && (strLIZIZ = c1848290y5YLIZ5.LIZIZ()) != null && strLIZIZ.length() > 0 && textView2 != null) {
                textView2.setText(strLIZIZ);
            }
            C1848290y5Y c1848290y5YLIZ6 = C349901Hi.LIZ();
            if (c1848290y5YLIZ6 != null && (strLIZ = c1848290y5YLIZ6.LIZ()) != null && strLIZ.length() > 0 && commonItemView != null) {
                commonItemView.setLeftText(strLIZ);
            }
        }
        if (view_$_findCachedViewById2 != null) {
            view_$_findCachedViewById2.setPadding(view_$_findCachedViewById2.getPaddingLeft(), view_$_findCachedViewById2.getPaddingTop(), view_$_findCachedViewById2.getPaddingRight(), UnitUtils.dp2px(8.0d));
        }
        if (textView2 != null) {
            textView2.setLineSpacing(UnitUtils.dp2px(2.0d), 1.0f);
        }
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(8);
        }
        if (view_$_findCachedViewById3 != null) {
            view_$_findCachedViewById3.setVisibility(8);
        }
        if ((!setLIZIZ.isEmpty()) && !Intrinsics.areEqual(enterFrom, "privacy_setting")) {
            if (view_$_findCachedViewById3 != null) {
                view_$_findCachedViewById3.setVisibility(0);
            }
            if (context != null && textView3 != null) {
                textView3.setText(context.getString(R.string.__res_0x7f114838, IMReduceRecommendGlobalTextExp.LIZ()));
            }
            if (view_$_findCachedViewById3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById3, new ACListenerS40S0100000_2(anonymousClass1, 4659));
            }
        }
        if (view_$_findCachedViewById4 != null) {
            view_$_findCachedViewById4.setVisibility(8);
        }
        if (view_$_findCachedViewById5 != null) {
            view_$_findCachedViewById5.setVisibility(8);
        }
        if (view != null) {
            view.setVisibility(8);
        }
        setNewStyleVisibility(true);
    }

    public final void registerSuccessCallback(Function1<? super Boolean, Unit> function1) {
        this.successCallback = function1;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public void setHandle(Object obj) {
        this.handle = obj;
    }

    public final void setSuccessCallback(Function1<? super Boolean, Unit> function1) {
        this.successCallback = function1;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        initAccess(getDialog());
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        this.mCallCancel = true;
        super.onCancel(dialog);
    }

    private final void initView(View view) {
        BottomSheetBehavior<View> bottomSheetBehavior = getBottomSheetBehavior();
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setSkipCollapsed(true);
        }
        loadUserAvatar();
        setupTextContent();
        setupClickListeners();
        tryOrderOptionList();
        updateDialogView();
    }

    private final void setTransparentStatusBar(Window window) {
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        Object objHookLayoutInflater = hookLayoutInflater(new ALambdaS561S0200000_36(this, bundle, 140));
        Intrinsics.checkNotNullExpressionValue(objHookLayoutInflater, "hookLayoutInflater(...)");
        return (LayoutInflater) objHookLayoutInflater;
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void initAccess(Dialog dialog) {
        if (dialog == null) {
            return;
        }
        View viewFindViewById = dialog.findViewById(R.id.ehu);
        if (viewFindViewById != null) {
            viewFindViewById.setImportantForAccessibility(1);
            viewFindViewById.setClickable(true);
            viewFindViewById.setFocusable(true);
        }
        View viewFindViewById2 = dialog.findViewById(R.id.v9__res_0x7f0a9185);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setContentDescription("返回");
            viewFindViewById2.setImportantForAccessibility(1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 2867));
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setCancelable(false);
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0y5Z
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.onDialogShow();
            }
        });
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0kJ4
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (keyEvent.getKeyCode() == 4) {
                    if (keyEvent.getAction() == 1) {
                        this.a.dismiss();
                    }
                    return true;
                }
                return false;
            }
        });
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(80);
            window.setSoftInputMode(48);
        }
        setTransparentStatusBar(dialogOnCreateDialog.getWindow());
        return dialogOnCreateDialog;
    }

    private final void setNewStyleVisibility(boolean z) {
        boolean z2;
        int i;
        int i2 = 0;
        if (PlatformAbility.LIZIZ.getFriends().isExperimentOn() && DefaultFlavorService.LIZIZ().LJI()) {
            z2 = true;
        } else {
            z2 = false;
        }
        C1848310y5a c1848310y5a = C1848310y5a.LIZ;
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.uo__res_0x7f0a87ec);
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.upb);
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.upa);
        View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.uo__res_0x7f0a87ed);
        View view_$_findCachedViewById5 = _$_findCachedViewById(R.id.dxs);
        c1848310y5a.getClass();
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(i);
        }
        if (view_$_findCachedViewById2 != null) {
            view_$_findCachedViewById2.setVisibility(i);
        }
        if (view_$_findCachedViewById3 != null) {
            view_$_findCachedViewById3.setVisibility(i);
        }
        if (view_$_findCachedViewById4 != null) {
            view_$_findCachedViewById4.setVisibility(i);
        }
        if (view_$_findCachedViewById5 != null) {
            if (!z || !z2) {
                i2 = 8;
            }
            view_$_findCachedViewById5.setVisibility(i2);
        }
    }

    @JvmStatic
    public static final boolean shouldShow(List<AbstractC1859050yMu> list) {
        String strLIZ;
        String strLIZ2;
        Companion.getClass();
        if (!C568800MCl.LJ() || PlatformAbility.LIZIZ.getSecurityCompliance().isTeenModeON() || !UserActiveStatusManager.LJIL() || (strLIZ = C0FQE.LIZ()) == null) {
            return false;
        }
        Keva repo = Keva.getRepo("USER_ACTIVE_PRIVACY_HINT");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZ);
        sb.append("lastShowTime");
        if (System.currentTimeMillis() - repo.getLong(StringBuilderCache.release(sb), 0L) < 259200000) {
            return false;
        }
        Keva repo2 = Keva.getRepo("USER_ACTIVE_PRIVACY_HINT");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strLIZ);
        sb2.append("showTimes");
        int i = repo2.getInt(StringBuilderCache.release(sb2), 0);
        if (i != 0) {
            if (i != 1 || (strLIZ2 = C0FQE.LIZ()) == null) {
                return false;
            }
            Keva repo3 = Keva.getRepo("USER_ACTIVE_PRIVACY_HINT");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strLIZ2);
            sb3.append("dialog_style1");
            if (repo3.getInt(StringBuilderCache.release(sb3), 0) == 0 && C1847980y53.LIZIZ(list)) {
                dialogStyle = 1;
            } else {
                Keva repo4 = Keva.getRepo("USER_ACTIVE_PRIVACY_HINT");
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(strLIZ2);
                sb4.append("dialog_style2");
                if (repo4.getInt(StringBuilderCache.release(sb4), 0) != 0 || !C1847980y53.LIZ(list)) {
                    return false;
                }
                dialogStyle = 2;
            }
        } else if (C1847980y53.LIZIZ(list)) {
            dialogStyle = 1;
        } else {
            if (!C1847980y53.LIZ(list)) {
                return false;
            }
            dialogStyle = 2;
        }
        return true;
    }

    public final void handleEvent(AbstractC1848280y5X abstractC1848280y5X) {
        ValueAnimator valueAnimatorOfFloat;
        if (abstractC1848280y5X instanceof C1848250y5U) {
            C1848310y5a c1848310y5a = C1848310y5a.LIZ;
            int i = ((C1848250y5U) abstractC1848280y5X).LIZIZ;
            c1848310y5a.getClass();
            DuxToast.showText(ActivityStack.getTopActivity(), i);
            return;
        }
        if (abstractC1848280y5X instanceof C1848340y5d) {
            C1848310y5a c1848310y5a2 = C1848310y5a.LIZ;
            Context context = getContext();
            c1848310y5a2.getClass();
            if (context == null) {
                return;
            }
            String string = context.getString(R.string.__res_0x7f113adb);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            C1745020vOz.LJIIIIZZ(context, string, 0, 12);
            return;
        }
        if (abstractC1848280y5X instanceof C1848260y5V) {
            ILegacyService iLegacyServiceLJFF = C1754270vdu.LJFF();
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            Object obj = ((C1848260y5V) abstractC1848280y5X).LIZ;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.EnterRelationParams");
            iLegacyServiceLJFF.startRelationSelectActivity(contextRequireContext, (EnterRelationParams) obj);
            return;
        }
        if (abstractC1848280y5X instanceof C1848330y5c) {
            UserActivePrivacyViewModel userActivePrivacyViewModel = this.viewModel;
            FragmentActivity fragmentActivity = null;
            if (userActivePrivacyViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                userActivePrivacyViewModel = null;
            }
            FragmentActivity activity = getActivity();
            if (activity instanceof FragmentActivity) {
                fragmentActivity = activity;
            }
            userActivePrivacyViewModel.Yk1(fragmentActivity);
            return;
        }
        if (abstractC1848280y5X instanceof C1848350y5e) {
            DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.uje);
            if (dmtStatusView == null) {
                return;
            }
            dmtStatusView.showLoading();
            return;
        }
        if (abstractC1848280y5X instanceof C1848320y5b) {
            DmtStatusView dmtStatusView2 = (DmtStatusView) _$_findCachedViewById(R.id.uje);
            if (dmtStatusView2 != null) {
                dmtStatusView2.reset();
            }
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.uje);
            if (view_$_findCachedViewById == null) {
                return;
            }
            view_$_findCachedViewById.setVisibility(8);
            return;
        }
        if (abstractC1848280y5X instanceof C1848270y5W) {
            C1848310y5a c1848310y5a3 = C1848310y5a.LIZ;
            final boolean z = ((C1848270y5W) abstractC1848280y5X).LIZ;
            boolean z2 = !z;
            final ImImageView imImageView = (ImImageView) _$_findCachedViewById(R.id.nlg);
            final AppCompatTextView appCompatTextView = (AppCompatTextView) _$_findCachedViewById(R.id.tv_description);
            c1848310y5a3.getClass();
            if (z2 == z || imImageView == null || appCompatTextView == null) {
                return;
            }
            appCompatTextView.setVisibility(8);
            imImageView.setVisibility(0);
            float f = (C1848310y5a.LIZIZ / 2) + 0.5f;
            imImageView.setPivotX(f);
            imImageView.setPivotY(f);
            if (z) {
                valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            } else {
                valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            }
            Intrinsics.checkNotNull(valueAnimatorOfFloat);
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.08fp
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    if (!z) {
                        imImageView.setVisibility(8);
                        appCompatTextView.setVisibility(0);
                    }
                }
            });
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(imImageView, 226));
            valueAnimatorOfFloat.setDuration(300L);
            valueAnimatorOfFloat.start();
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws Throwable {
        C1848230y5S c1848230y5SLIZ;
        C1848230y5S c1848230y5SLIZ2;
        super.onCreate(bundle);
        EventBusWrapper.register(this);
        this.viewModel = (UserActivePrivacyViewModel) ViewModelProviders.of(this).get(UserActivePrivacyViewModel.class);
        setStyle(1, R.style.__res_0x7f12089b);
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        setStyle(1, platformAbility.getPad().LJIIIIZZ(R.style.__res_0x7f12089b, true));
        UserActivePrivacyViewModel userActivePrivacyViewModel = this.viewModel;
        final UserActivePrivacyViewModel userActivePrivacyViewModel2 = null;
        if (userActivePrivacyViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            userActivePrivacyViewModel = null;
        }
        String enterFrom = getMEnterFrom();
        userActivePrivacyViewModel.getClass();
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        MutableLiveData<C1848230y5S> mutableLiveData = userActivePrivacyViewModel.a;
        C1848230y5S value = mutableLiveData.getValue();
        if (value != null) {
            c1848230y5SLIZ = C1848230y5S.LIZ(value, 0, null, null, false, false, 0, 0, enterFrom, NitaOptAB.OPEN_ALL);
        } else {
            c1848230y5SLIZ = null;
        }
        mutableLiveData.setValue(c1848230y5SLIZ);
        UserActivePrivacyViewModel userActivePrivacyViewModel3 = this.viewModel;
        if (userActivePrivacyViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            userActivePrivacyViewModel3 = null;
        }
        int i = dialogStyle;
        MutableLiveData<C1848230y5S> mutableLiveData2 = userActivePrivacyViewModel3.a;
        C1848230y5S value2 = mutableLiveData2.getValue();
        if (value2 != null) {
            userActivePrivacyViewModel2 = null;
            c1848230y5SLIZ2 = C1848230y5S.LIZ(value2, 0, null, null, false, false, i, 0, null, 223);
        } else {
            c1848230y5SLIZ2 = null;
        }
        mutableLiveData2.setValue(c1848230y5SLIZ2);
        UserActivePrivacyViewModel userActivePrivacyViewModel4 = this.viewModel;
        if (userActivePrivacyViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            userActivePrivacyViewModel4 = userActivePrivacyViewModel2;
        }
        userActivePrivacyViewModel4.e = new ALambdaS912S0100000_28(this, 175);
        UserActivePrivacyViewModel userActivePrivacyViewModel5 = this.viewModel;
        if (userActivePrivacyViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            userActivePrivacyViewModel5 = userActivePrivacyViewModel2;
        }
        userActivePrivacyViewModel5.f = new ALambdaS946S0100000_9(this, 13);
        Single.fromObservable(C1750490vXo.LIZ.reportUserActivePopups()).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<BaseResponse>() { // from class: X.05fL
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable disposable) {
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable th) {
                String message;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reportUserActivePopups failed: ");
                if (th != null) {
                    message = th.getMessage();
                } else {
                    message = "";
                }
                sb.append(message);
                IMLog.e("ImApiUtil", StringBuilderCache.release(sb));
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(BaseResponse baseResponse) {
                Object objValueOf;
                BaseResponse baseResponse2 = baseResponse;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reportUserActivePopups success: ");
                if (baseResponse2 != null) {
                    objValueOf = Integer.valueOf(baseResponse2.status_code);
                } else {
                    objValueOf = "";
                }
                sb.append(objValueOf);
                IMLog.i("ImApiUtil", StringBuilderCache.release(sb));
            }
        });
        UserActivePrivacyViewModel userActivePrivacyViewModel6 = this.viewModel;
        if (userActivePrivacyViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            userActivePrivacyViewModel2 = userActivePrivacyViewModel6;
        }
        final C1848230y5S value3 = userActivePrivacyViewModel2.a.getValue();
        if (value3 == null) {
            value3 = new C1848230y5S(0, null, null, false, 255);
        }
        userActivePrivacyViewModel2.g.getClass();
        int i2 = C1754050vdY.LJ().LIZ.getInt("key_active_setting_option", 0);
        userActivePrivacyViewModel2.g.getClass();
        List<String> listLJJIFFI = C1754050vdY.LJ().LJJIFFI();
        userActivePrivacyViewModel2.g.getClass();
        userActivePrivacyViewModel2.a.setValue(C1848230y5S.LIZ(value3, i2, listLJJIFFI, C1754050vdY.LJ().LJJII(), true, false, 0, 0, null, ReportExperiment.MASK_REPORT));
        C1848240y5T c1848240y5T = userActivePrivacyViewModel2.g;
        InterfaceC1848380y5h interfaceC1848380y5h = new InterfaceC1848380y5h() { // from class: X.0y5R
            @Override // X.InterfaceC1848380y5h
            public final void LIZ() {
                C1848230y5S c1848230y5SLIZ3;
                MutableLiveData<C1848230y5S> mutableLiveData3 = userActivePrivacyViewModel2.a;
                C1848230y5S value4 = mutableLiveData3.getValue();
                if (value4 != null) {
                    c1848230y5SLIZ3 = C1848230y5S.LIZ(value4, 0, null, null, false, false, 0, 0, null, 247);
                } else {
                    c1848230y5SLIZ3 = null;
                }
                mutableLiveData3.postValue(c1848230y5SLIZ3);
                userActivePrivacyViewModel2.c.postValue(C1848320y5b.LIZ);
            }

            /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
            @Override // X.InterfaceC1848380y5h
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(int r16, java.util.List<java.lang.String> r17, java.util.List<java.lang.String> r18) {
                /*
                    r15 = this;
                    r1 = r15
                    X.0y5S r0 = r1
                    int r0 = r0.LIZ
                    r4 = r16
                    if (r0 == r4) goto L21
                    com.ss.android.ugc.aweme.im.sdk.relations.core.active.viewmodel.UserActivePrivacyViewModel r0 = r2
                    X.0y5T r0 = r0.g
                    r0.getClass()
                    boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.IMActiveStatusLocalStoreOpt.LIZ()
                    if (r0 != 0) goto L21
                    X.0vdY r0 = X.C1754050vdY.LJ()
                    com.bytedance.keva.Keva r2 = r0.LIZ
                    java.lang.String r0 = "key_active_setting_option"
                    r2.storeInt(r0, r4)
                L21:
                    com.ss.android.ugc.aweme.im.sdk.relations.core.active.viewmodel.UserActivePrivacyViewModel r0 = r2
                    kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.Boolean, kotlin.Unit> r3 = r0.f
                    if (r3 == 0) goto L30
                    java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                    r3.invoke(r2, r0)
                L30:
                    com.ss.android.ugc.aweme.im.sdk.relations.core.active.viewmodel.UserActivePrivacyViewModel r0 = r2
                    X.0y5T r2 = r0.g
                    X.0y5S r0 = r1
                    java.util.List<java.lang.String> r0 = r0.LIZIZ
                    r2.getClass()
                    r5 = r17
                    boolean r0 = X.C1848240y5T.LIZ(r0, r5)
                    if (r0 != 0) goto L57
                    com.ss.android.ugc.aweme.im.sdk.relations.core.active.viewmodel.UserActivePrivacyViewModel r0 = r2
                    X.0y5T r0 = r0.g
                    r0.getClass()
                    boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.IMActiveStatusLocalStoreOpt.LIZ()
                    if (r0 != 0) goto L57
                    X.0vdY r0 = X.C1754050vdY.LJ()
                    r0.LJLILLLLZI(r5)
                L57:
                    com.ss.android.ugc.aweme.im.sdk.relations.core.active.viewmodel.UserActivePrivacyViewModel r0 = r2
                    X.0y5T r2 = r0.g
                    X.0y5S r0 = r1
                    java.util.List<java.lang.String> r0 = r0.LIZJ
                    r2.getClass()
                    r6 = r18
                    boolean r0 = X.C1848240y5T.LIZ(r0, r6)
                    if (r0 != 0) goto L7e
                    com.ss.android.ugc.aweme.im.sdk.relations.core.active.viewmodel.UserActivePrivacyViewModel r0 = r2
                    X.0y5T r0 = r0.g
                    r0.getClass()
                    boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.IMActiveStatusLocalStoreOpt.LIZ()
                    if (r0 != 0) goto L7e
                    X.0vdY r0 = X.C1754050vdY.LJ()
                    r0.LJLJI(r6)
                L7e:
                    com.ss.android.ugc.aweme.im.sdk.relations.core.active.viewmodel.UserActivePrivacyViewModel r0 = r2
                    X.0y5T r0 = r0.g
                    r0.getClass()
                    com.ss.android.ugc.aweme.im.internal.IChatRoomService r0 = X.C1754270vdu.LIZIZ()
                    r0.LJJJJL(r4, r5, r6)
                    com.ss.android.ugc.aweme.im.sdk.relations.core.active.viewmodel.UserActivePrivacyViewModel r0 = r2
                    X.0y5T r0 = r0.g
                    r0.getClass()
                    boolean r8 = com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager.LJIJJ()
                    com.ss.android.ugc.aweme.im.sdk.relations.core.active.viewmodel.UserActivePrivacyViewModel r0 = r2
                    androidx.lifecycle.MutableLiveData<X.0y5S> r0 = r0.a
                    java.lang.Object r3 = r0.getValue()
                    X.0y5S r3 = (X.C1848230y5S) r3
                    if (r3 == 0) goto Ld1
                    r7 = 0
                    r11 = 0
                    r12 = 224(0xe0, float:3.14E-43)
                    r9 = r7
                    r10 = r7
                    X.0y5S r9 = X.C1848230y5S.LIZ(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
                Lad:
                    com.ss.android.ugc.aweme.im.sdk.relations.core.active.viewmodel.UserActivePrivacyViewModel r0 = r2
                    androidx.lifecycle.MutableLiveData<X.0y5S> r0 = r0.a
                    r0.postValue(r9)
                    r3 = 4
                    if (r4 == r3) goto Lbd
                    if (r4 <= 0) goto Lce
                    if (r8 == 0) goto Lbf
                    if (r4 != r3) goto Lce
                Lbd:
                    if (r8 == 0) goto Lce
                Lbf:
                    com.ss.android.ugc.aweme.im.sdk.relations.core.active.viewmodel.UserActivePrivacyViewModel r0 = r2
                    androidx.lifecycle.MutableLiveData<X.0y5X> r2 = r0.c
                    X.0y5W r1 = new X.0y5W
                    if (r4 == r3) goto Lcf
                    r0 = 1
                Lc8:
                    r1.<init>(r0)
                    r2.postValue(r1)
                Lce:
                    return
                Lcf:
                    r0 = 0
                    goto Lc8
                Ld1:
                    X.0y5S r9 = new X.0y5S
                    r14 = 224(0xe0, float:3.14E-43)
                    r10 = r4
                    r11 = r5
                    r12 = r6
                    r13 = r8
                    r9.<init>(r10, r11, r12, r13, r14)
                    goto Lad
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1848220y5R.LIZIZ(int, java.util.List, java.util.List):void");
            }
        };
        c1848240y5T.getClass();
        UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
        UserActiveStatusManager.LJ(interfaceC1848380y5h);
        platformAbility.getPad().LJIIL(this);
    }

    public final void updateUIState(C1848230y5S c1848230y5S) {
        int size;
        int size2;
        int i;
        Resources resources;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        C1848310y5a c1848310y5a = C1848310y5a.LIZ;
        UserActivePermissionSettingItem userActivePermissionSettingItem = (UserActivePermissionSettingItem) _$_findCachedViewById(R.id.uo__res_0x7f0a87ec);
        UserActivePermissionSettingItem userActivePermissionSettingItem2 = (UserActivePermissionSettingItem) _$_findCachedViewById(R.id.upb);
        UserActivePermissionSettingItem userActivePermissionSettingItem3 = (UserActivePermissionSettingItem) _$_findCachedViewById(R.id.upa);
        UserActivePermissionSettingItem userActivePermissionSettingItem4 = (UserActivePermissionSettingItem) _$_findCachedViewById(R.id.uo__res_0x7f0a87ed);
        UserActivePermissionSettingItem userActivePermissionSettingItem5 = (UserActivePermissionSettingItem) _$_findCachedViewById(R.id.dxs);
        int i2 = c1848230y5S.LIZ;
        c1848310y5a.getClass();
        int i3 = 0;
        if (userActivePermissionSettingItem != null) {
            if (i2 == 1) {
                z5 = true;
            } else {
                z5 = false;
            }
            userActivePermissionSettingItem.setSelect(z5);
        }
        if (userActivePermissionSettingItem2 != null) {
            if (i2 == 2) {
                z4 = true;
            } else {
                z4 = false;
            }
            userActivePermissionSettingItem2.setSelect(z4);
        }
        if (userActivePermissionSettingItem3 != null) {
            if (i2 == 3) {
                z3 = true;
            } else {
                z3 = false;
            }
            userActivePermissionSettingItem3.setSelect(z3);
        }
        if (userActivePermissionSettingItem4 != null) {
            if (i2 == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            userActivePermissionSettingItem4.setSelect(z2);
        }
        if (userActivePermissionSettingItem5 != null) {
            if (i2 == 5) {
                z = true;
            } else {
                z = false;
            }
            userActivePermissionSettingItem5.setSelect(z);
        }
        UserActivePermissionSettingItem userActivePermissionSettingItem6 = (UserActivePermissionSettingItem) _$_findCachedViewById(R.id.uo__res_0x7f0a87ec);
        UserActivePermissionSettingItem userActivePermissionSettingItem7 = (UserActivePermissionSettingItem) _$_findCachedViewById(R.id.upb);
        UserActivePermissionSettingItem userActivePermissionSettingItem8 = (UserActivePermissionSettingItem) _$_findCachedViewById(R.id.upa);
        UserActivePermissionSettingItem userActivePermissionSettingItem9 = (UserActivePermissionSettingItem) _$_findCachedViewById(R.id.uo__res_0x7f0a87ed);
        UserActivePermissionSettingItem userActivePermissionSettingItem10 = (UserActivePermissionSettingItem) _$_findCachedViewById(R.id.dxs);
        List<String> list = c1848230y5S.LIZIZ;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        List<String> list2 = c1848230y5S.LIZJ;
        if (list2 != null) {
            size2 = list2.size();
        } else {
            size2 = 0;
        }
        int i4 = c1848230y5S.LJI;
        if (userActivePermissionSettingItem6 != null) {
            userActivePermissionSettingItem6.LIZIZ(1, 0);
        }
        if (userActivePermissionSettingItem7 != null) {
            userActivePermissionSettingItem7.LIZIZ(2, size);
        }
        if (userActivePermissionSettingItem8 != null) {
            userActivePermissionSettingItem8.LIZIZ(3, size2);
        }
        if (userActivePermissionSettingItem9 != null) {
            userActivePermissionSettingItem9.LIZIZ(4, 0);
        }
        if (userActivePermissionSettingItem10 != null) {
            userActivePermissionSettingItem10.LIZIZ(5, i4);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPermissionItemsPermission, close_friend_count=");
        sb.append(i4);
        IMLog.i(StringBuilderCache.release(sb));
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.uo__res_0x7f0a87ec);
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.upb);
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.upa);
        View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.uo__res_0x7f0a87ed);
        View view_$_findCachedViewById5 = _$_findCachedViewById(R.id.dxs);
        DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.uje);
        boolean z6 = true ^ c1848230y5S.LIZLLL;
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setEnabled(z6);
        }
        if (view_$_findCachedViewById2 != null) {
            view_$_findCachedViewById2.setEnabled(z6);
        }
        if (view_$_findCachedViewById3 != null) {
            view_$_findCachedViewById3.setEnabled(z6);
        }
        if (view_$_findCachedViewById4 != null) {
            view_$_findCachedViewById4.setEnabled(z6);
        }
        if (view_$_findCachedViewById5 != null) {
            view_$_findCachedViewById5.setEnabled(z6);
        }
        if (view_$_findCachedViewById5 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view_$_findCachedViewById5, R.id.mw_)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setEnabled(z6);
        }
        if (view_$_findCachedViewById3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view_$_findCachedViewById3, R.id.mw_)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setEnabled(z6);
        }
        if (view_$_findCachedViewById2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view_$_findCachedViewById2, R.id.mw_)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setEnabled(z6);
        }
        if (!z6) {
            if (dmtStatusView != null) {
                dmtStatusView.showLoading();
            }
        } else if (dmtStatusView != null) {
            dmtStatusView.reset();
            dmtStatusView.setVisibility(8);
        }
        CommonItemView commonItemView = this.privacySwitch;
        ColorStateList colorStateList = null;
        if (commonItemView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("privacySwitch");
            commonItemView = null;
        }
        Context context = getContext();
        boolean z7 = c1848230y5S.LJ;
        if (commonItemView != null) {
            DmtSettingSwitch dmtSettingSwitch = (DmtSettingSwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonItemView, R.id.zli);
            if (dmtSettingSwitch != null) {
                if (context != null && (resources = context.getResources()) != null) {
                    colorStateList = resources.getColorStateList(R.color.__res_0x7f0607ee);
                }
                dmtSettingSwitch.setTrackTintList(colorStateList);
            }
            commonItemView.setChecked(z7);
        }
        ImImageView imImageView = (ImImageView) _$_findCachedViewById(R.id.nlg);
        DmtStatusView dmtStatusView2 = (DmtStatusView) _$_findCachedViewById(R.id.uje);
        View view_$_findCachedViewById6 = _$_findCachedViewById(R.id.tv_description);
        boolean z8 = c1848230y5S.LJ;
        Context context2 = getContext();
        if (imImageView != null) {
            imImageView.setImageResource(R.drawable.im_ic_user_active_light);
        }
        if (dmtStatusView2 != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context2);
            builderCreateDefaultBuilder.useDefaultLoadingView();
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context2);
            builder.LIZLLL(R.drawable.__res_0x7f0840be);
            builder.LJFF(" ");
            builder.desc(R.string.__res_0x7f1141b9);
            builderCreateDefaultBuilder.setEmptyViewStatus(builder.build());
            dmtStatusView2.setBuilder(builderCreateDefaultBuilder);
            dmtStatusView2.reset();
        }
        if (imImageView != null) {
            if (!z8) {
                i = 8;
            } else {
                i = 0;
            }
            imImageView.setVisibility(i);
        }
        if (view_$_findCachedViewById6 != null) {
            if (z8) {
                i3 = 8;
            }
            view_$_findCachedViewById6.setVisibility(i3);
        }
    }

    @JvmStatic
    public static final UserActivePrivacyHintDialogFragment newInstance(Function1<? super Boolean, Unit> function1, Function3<? super Integer, ? super Boolean, ? super BottomSheetDialogFragment, Unit> function3) {
        Companion.getClass();
        UserActivePrivacyHintDialogFragment userActivePrivacyHintDialogFragment = new UserActivePrivacyHintDialogFragment();
        if (function1 != null) {
            mCallback = function1;
        }
        mSelectCallback = function3;
        return userActivePrivacyHintDialogFragment;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.mIsViewValid = true;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uoj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.privacySwitch = (CommonItemView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.otb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.lineBelow = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        initView(view);
        UserActivePrivacyViewModel userActivePrivacyViewModel = this.viewModel;
        if (userActivePrivacyViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            userActivePrivacyViewModel = null;
        }
        C1848230y5S value = userActivePrivacyViewModel.a.getValue();
        if (value != null) {
            C1848240y5T c1848240y5T = userActivePrivacyViewModel.g;
            int i = value.LJFF;
            c1848240y5T.getClass();
            String strLIZ = C0FQE.LIZ();
            if (strLIZ != null) {
                Keva.getRepo("USER_ACTIVE_PRIVACY_HINT").storeInt(strLIZ, Keva.getRepo("USER_ACTIVE_PRIVACY_HINT").getInt(strLIZ, 0) + 1);
                Keva repo = Keva.getRepo("USER_ACTIVE_PRIVACY_HINT");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLIZ);
                sb.append("showTimes");
                String strRelease = StringBuilderCache.release(sb);
                Keva repo2 = Keva.getRepo("USER_ACTIVE_PRIVACY_HINT");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strLIZ);
                sb2.append("showTimes");
                repo.storeInt(strRelease, repo2.getInt(StringBuilderCache.release(sb2), 0) + 1);
                if (i == 1) {
                    Keva repo3 = Keva.getRepo("USER_ACTIVE_PRIVACY_HINT");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strLIZ);
                    sb3.append("dialog_style1");
                    String strRelease2 = StringBuilderCache.release(sb3);
                    Keva repo4 = Keva.getRepo("USER_ACTIVE_PRIVACY_HINT");
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(strLIZ);
                    sb4.append("dialog_style1");
                    repo3.storeInt(strRelease2, repo4.getInt(StringBuilderCache.release(sb4), 0) + 1);
                } else {
                    Keva repo5 = Keva.getRepo("USER_ACTIVE_PRIVACY_HINT");
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(strLIZ);
                    sb5.append("dialog_style2");
                    String strRelease3 = StringBuilderCache.release(sb5);
                    Keva repo6 = Keva.getRepo("USER_ACTIVE_PRIVACY_HINT");
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(strLIZ);
                    sb6.append("dialog_style2");
                    repo5.storeInt(strRelease3, repo6.getInt(StringBuilderCache.release(sb6), 0) + 1);
                }
                Keva repo7 = Keva.getRepo("USER_ACTIVE_PRIVACY_HINT");
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(strLIZ);
                sb7.append("lastShowTime");
                repo7.storeLong(StringBuilderCache.release(sb7), System.currentTimeMillis());
            }
        }
        trySyncCloseFriends();
        mobImpression();
        observeViewModel();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (Intrinsics.areEqual(getMEnterFrom(), "privacy_setting")) {
            i = R.layout.__res_0x7f0d17b6;
        } else {
            i = R.layout.__res_0x7f0d17b1;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, i, viewGroup, false);
    }
}
