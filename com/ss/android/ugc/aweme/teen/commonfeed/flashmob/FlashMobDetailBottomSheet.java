package com.ss.android.ugc.aweme.teen.commonfeed.flashmob;

import X.AnonymousClass0435;
import X.C0XUE;
import X.C1295300jhd;
import X.C1305870jyg;
import X.C1309000k3j;
import X.C1311260k7N;
import X.C1311270k7O;
import X.C1379505Li;
import X.C1379705Lk;
import X.C1425205bD;
import X.C831970Wdc;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS165S0100000_28;
import android.app.Dialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.BottomSheetBehavior;
import com.bytedance.dux.panel.BottomSheetDialog;
import com.bytedance.dux.panel.DuxBasicPanelFragment;
import com.bytedance.dux.tools.SimpleColorFilter;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.teen.commonfeed.flashmob.FlashMobDetailBottomSheet;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.ScrollSwitchViewModel;
import com.ss.android.ugc.aweme.utils.NavigationBarUtil;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.ALambdaS965S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes22.dex */
public final class FlashMobDetailBottomSheet extends DuxBasicPanelFragment {
    public static final C1309000k3j Companion = new Object() { // from class: X.0k3j
    };
    public FlashMobDetailViewModel detailModel;
    public Dialog dialogSelf;
    public CompositeDisposable disposes;
    public String effectId;
    public ViewGroup mainContentLayout;
    public Function1<? super View, Unit> onCreateFlashMob;
    public Function1<? super View, Unit> onJoinFlashMob;
    public int originAnimRes;
    public Bundle savedInstanceState;
    public String title;
    public final Lazy scrollSwitchViewModel$delegate = C0XUE.LIZJ(ScrollSwitchViewModel.class, new ALambdaS859S0100000_28(this, 727));
    public int panelHeight = (int) (ScreenUtils.getScreenHeight() * 0.73f);
    public final Lazy listView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 725));
    public final Lazy loadingView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 417));
    public final Lazy bottomLayout$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 722));
    public final Lazy joinButton$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 724));
    public final Lazy createButton$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 723));
    public boolean isInForeground = true;
    public final Observer<Boolean> innerLoadMoreObserver = new AObjectS165S0100000_28(this, 136);
    public final Observer<Integer> innerPlayPosChangedObserver = new AObjectS165S0100000_28(this, 137);
    public final Runnable restoreAnimation = new Runnable() { // from class: X.05Bq
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            Dialog dialog;
            Window window;
            Window window2;
            WindowManager.LayoutParams attributes;
            Dialog dialog2 = this.a.dialogSelf;
            if (dialog2 == null || (window2 = dialog2.getWindow()) == null || (attributes = window2.getAttributes()) == null || attributes.windowAnimations == 0) {
                FlashMobDetailBottomSheet flashMobDetailBottomSheet = this.a;
                if (flashMobDetailBottomSheet.originAnimRes != 0 && (dialog = flashMobDetailBottomSheet.dialogSelf) != null && (window = dialog.getWindow()) != null) {
                    window.setWindowAnimations(this.a.originAnimRes);
                }
            }
        }
    };

    public final FlashMobDetailViewModel getDetailModel() {
        return this.detailModel;
    }

    public final CompositeDisposable getDisposes() {
        return this.disposes;
    }

    public final Function1<View, Unit> getOnCreateFlashMob() {
        return this.onCreateFlashMob;
    }

    public final Function1<View, Unit> getOnJoinFlashMob() {
        return this.onJoinFlashMob;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        this.isInForeground = false;
    }

    private final LinearLayout getBottomLayout() {
        return (LinearLayout) this.bottomLayout$delegate.getValue();
    }

    private final DmtTextView getCreateButton() {
        return (DmtTextView) this.createButton$delegate.getValue();
    }

    private final DmtTextView getJoinButton() {
        return (DmtTextView) this.joinButton$delegate.getValue();
    }

    private final C1379505Li getLoadingView() {
        return (C1379505Li) this.loadingView$delegate.getValue();
    }

    private final ScrollSwitchViewModel getScrollSwitchViewModel() {
        return (ScrollSwitchViewModel) this.scrollSwitchViewModel$delegate.getValue();
    }

    public final FlashMobDetailRecyclerView getListView() {
        return (FlashMobDetailRecyclerView) this.listView$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        this.isInForeground = true;
        ThreadUtils.runOnUiThread(this.restoreAnimation);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = this.dialogSelf;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            NavigationBarUtil.navigationBarDark(window);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        Window window;
        super.onStop();
        Dialog dialog = this.dialogSelf;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setWindowAnimations(0);
        }
    }

    private final Drawable getJoinButtonBg() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(999.0f);
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.__res_0x7f060156));
        return new RippleDrawable(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.__res_0x7f06016b)), gradientDrawable, null);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        MutableLiveData<Integer> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        super.onDestroyView();
        ThreadUtils.LIZ(this.restoreAnimation);
        FlashMobDetailViewModel flashMobDetailViewModel = this.detailModel;
        if (flashMobDetailViewModel != null && (mutableLiveData2 = flashMobDetailViewModel.i) != null) {
            mutableLiveData2.removeObserver(this.innerLoadMoreObserver);
        }
        FlashMobDetailViewModel flashMobDetailViewModel2 = this.detailModel;
        if (flashMobDetailViewModel2 != null && (mutableLiveData = flashMobDetailViewModel2.l) != null) {
            mutableLiveData.removeObserver(this.innerPlayPosChangedObserver);
        }
    }

    public final void setDetailModel(FlashMobDetailViewModel flashMobDetailViewModel) {
        this.detailModel = flashMobDetailViewModel;
    }

    public final void setDisposes(CompositeDisposable compositeDisposable) {
        this.disposes = compositeDisposable;
    }

    public final void setOnCreateFlashMob(Function1<? super View, Unit> function1) {
        this.onCreateFlashMob = function1;
    }

    public final void setOnJoinFlashMob(Function1<? super View, Unit> function1) {
        this.onJoinFlashMob = function1;
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        this.dialogSelf = dialogOnCreateDialog;
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putString(MiPushMessage.KEY_TITLE, this.title);
        outState.putString("effect_id", this.effectId);
        outState.putBoolean("fragment_recreate", true);
    }

    public final void setPanelHeight(int i) {
        BottomSheetDialog bottomSheetDialog;
        BottomSheetBehavior<FrameLayout> behavior;
        this.panelHeight = i;
        Dialog dialog = this.dialogSelf;
        if ((dialog instanceof BottomSheetDialog) && (bottomSheetDialog = (BottomSheetDialog) dialog) != null && (behavior = bottomSheetDialog.getBehavior()) != null) {
            behavior.c = i;
        }
        ViewGroup viewGroup = this.mainContentLayout;
        if (viewGroup != null) {
            viewGroup.requestLayout();
        }
        getLoadingView().setTargetHeight(this.panelHeight - UiExtKt.LJIIIIZZ(R.dimen.__res_0x7f070079));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String string2 = null;
        if (arguments != null) {
            string = arguments.getString(MiPushMessage.KEY_TITLE);
        } else {
            string = null;
        }
        this.title = string;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string2 = arguments2.getString("effect_id");
        }
        this.effectId = string2;
        setMaxPanelHeight(this.panelHeight);
        setUseToneBg(true);
        setAdaptNavBarColor(true);
        setBackgroundDimEnable(false);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        setPanelHeader(new C831970Wdc(contextRequireContext, false));
    }

    private final void configJoinFlashMobButton(FrameLayout frameLayout) {
        double d;
        float f;
        double d2;
        double d3;
        DmtTextView joinButton = getJoinButton();
        double d4 = 24.0d;
        if (C1295300jhd.LIZ()) {
            d = 32.0d;
        } else {
            d = 24.0d;
        }
        int iDp2px = UnitUtils.dp2px(d);
        double d5 = 48.0d;
        if (C1295300jhd.LIZ()) {
            d4 = 48.0d;
        }
        int iDp2px2 = UnitUtils.dp2px(d4);
        joinButton.setGravity(17);
        if (C1295300jhd.LIZ()) {
            f = 24.0f;
        } else {
            f = 15.0f;
        }
        joinButton.setTextSize(f);
        joinButton.setTypeface(Typeface.DEFAULT_BOLD);
        joinButton.getPaint().setFakeBoldText(true);
        joinButton.setBackground(getJoinButtonBg());
        if (C1295300jhd.LIZ()) {
            d2 = 12.0d;
        } else {
            d2 = 8.0d;
        }
        joinButton.setCompoundDrawablePadding(UnitUtils.dp2px(d2));
        Drawable drawable = ContextCompat.getDrawable(joinButton.getContext(), R.drawable.__res_0x7f085dcc);
        if (drawable != null) {
            drawable.setBounds(0, 0, iDp2px, iDp2px);
            drawable.setColorFilter(new SimpleColorFilter(UiExtKt.LJII(R.color.ConstTextInverse)));
        } else {
            drawable = null;
        }
        joinButton.setText(R.string.__res_0x7f118a48);
        joinButton.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(joinButton.getContext(), R.color.ConstTextInverse));
        joinButton.setCompoundDrawables(drawable, null, null, null);
        joinButton.setPadding(iDp2px2, 0, iDp2px2, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(joinButton, new ACListenerS40S0100000_2(this, MessageConstant.MessageType.MESSAGE_SMS_DATA));
        if (C1295300jhd.LIZ()) {
            d5 = 74.0d;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, UnitUtils.dp2px(d5));
        layoutParams.gravity = 81;
        if (C1295300jhd.LIZ()) {
            d3 = 36.0d;
        } else {
            d3 = 20.0d;
        }
        layoutParams.bottomMargin = UnitUtils.dp2px(d3);
        frameLayout.addView(joinButton, layoutParams);
    }

    @JvmStatic
    public static final FlashMobDetailBottomSheet newInstance(String str, String str2) {
        Companion.getClass();
        Bundle bundle = new Bundle();
        bundle.putString(MiPushMessage.KEY_TITLE, str);
        bundle.putString("effect_id", str2);
        FlashMobDetailBottomSheet flashMobDetailBottomSheet = new FlashMobDetailBottomSheet();
        flashMobDetailBottomSheet.setArguments(bundle);
        return flashMobDetailBottomSheet;
    }

    public final void onTeenAwemeItemClick(View view, Aweme aweme) {
        String aid;
        MutableLiveData<Integer> mutableLiveData;
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        if (aweme != null && !NetworkUtils.isNetworkAvailable(activity)) {
            DmtToast.makeNeutralToast(activity, getString(R.string.__res_0x7f11891f)).show();
            return;
        }
        FlashMobDetailViewModel flashMobDetailViewModel = this.detailModel;
        if (flashMobDetailViewModel != null && (mutableLiveData = flashMobDetailViewModel.d) != null) {
            mutableLiveData.setValue(0);
        }
        C1305870jyg.LIZ = this.detailModel;
        Bundle bundle = new Bundle();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        bundle.putString("aid", aid);
        bundle.putInt("panel_type", 12);
        bundle.putBoolean("use_out_model", true);
        bundle.putSerializable("extra_mob", new MobParams("operation_creation_detail", new HashMap(), new HashMap()));
        C1311270k7O c1311270k7OLJFF = C1311260k7N.LJFF();
        c1311270k7OLJFF.LIZIZ = "Feed";
        c1311270k7OLJFF.LIZJ = "OperationCreationDetail";
        c1311270k7OLJFF.LJIIJJI = 0;
        bundle.putString("enter_quality_session_id", c1311270k7OLJFF.LIZ);
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, "//teen_mode_only/detail");
        smartRouteBuildRoute.withParam("enter_quality_session_id", c1311270k7OLJFF.LIZ);
        smartRouteBuildRoute.withParam("enter_from", "operation_creation_detail");
        smartRouteBuildRoute.withParam(bundle);
        smartRouteBuildRoute.withBundleAnimation(ActivityOptionsCompat.LIZ(view, view.getWidth(), view.getHeight()).toBundle());
        smartRouteBuildRoute.open();
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        int i;
        ScrollSwitchViewModel scrollSwitchViewModel;
        LiveData<Integer> screenOrientation;
        MutableLiveData<Integer> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        Window window;
        WindowManager.LayoutParams attributes;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.savedInstanceState = bundle;
        Dialog dialog = this.dialogSelf;
        if (dialog != null && (window = dialog.getWindow()) != null && (attributes = window.getAttributes()) != null) {
            i = attributes.windowAnimations;
        } else {
            i = 0;
        }
        this.originAnimRes = i;
        C1379505Li loadingView = getLoadingView();
        loadingView.setTargetHeight(this.panelHeight - MathKt__MathJVMKt.roundToInt(view.getContext().getResources().getDimension(R.dimen.__res_0x7f070079)));
        FlashMobDetailViewModel flashMobDetailViewModel = this.detailModel;
        CompositeDisposable compositeDisposable = this.disposes;
        if (flashMobDetailViewModel != null) {
            MutableLiveData<Boolean> mutableLiveData3 = flashMobDetailViewModel.c;
            if (mutableLiveData3 != null) {
                Object context = loadingView.getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                mutableLiveData3.observe((LifecycleOwner) context, new C1379705Lk(new ALambdaS886S0100000_2(loadingView, 374)));
            }
            MutableLiveData<Integer> mutableLiveData4 = flashMobDetailViewModel.d;
            if (mutableLiveData4 != null) {
                Object context2 = loadingView.getContext();
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                mutableLiveData4.observe((LifecycleOwner) context2, new C1379705Lk(new ALambdaS886S0100000_2(loadingView, 375)));
            }
            MutableLiveData<Boolean> mutableLiveData5 = flashMobDetailViewModel.h;
            if (mutableLiveData5 != null) {
                Object context3 = loadingView.getContext();
                Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                mutableLiveData5.observe((LifecycleOwner) context3, new C1379705Lk(new ALambdaS886S0100000_2(loadingView, 376)));
            }
            MutableLiveData<List<Aweme>> mutableLiveData6 = flashMobDetailViewModel.a;
            if (mutableLiveData6 != null) {
                Object context4 = loadingView.getContext();
                Intrinsics.checkNotNull(context4, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                mutableLiveData6.observe((LifecycleOwner) context4, new C1379705Lk(new ALambdaS886S0100000_2(loadingView, 377)));
            }
        }
        DmtTextView dmtTextView = loadingView.c;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("retryButton");
            dmtTextView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS16S0200000_2(flashMobDetailViewModel, compositeDisposable, 1110));
        FlashMobDetailViewModel flashMobDetailViewModel2 = this.detailModel;
        if (flashMobDetailViewModel2 != null && (mutableLiveData2 = flashMobDetailViewModel2.i) != null) {
            mutableLiveData2.observeForever(this.innerLoadMoreObserver);
        }
        FlashMobDetailViewModel flashMobDetailViewModel3 = this.detailModel;
        if (flashMobDetailViewModel3 != null && (mutableLiveData = flashMobDetailViewModel3.l) != null) {
            mutableLiveData.observeForever(this.innerPlayPosChangedObserver);
        }
        if (C1295300jhd.LIZ() && (scrollSwitchViewModel = getScrollSwitchViewModel()) != null && (screenOrientation = scrollSwitchViewModel.getScreenOrientation()) != null) {
            screenOrientation.observe(this, new AnonymousClass0435(new ALambdaS912S0100000_28(this, 414)));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public FrameLayout onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FrameLayout frameLayout = new FrameLayout(requireContext());
        final Context context = frameLayout.getContext();
        LinearLayout linearLayout = new LinearLayout(context) { // from class: X.0431
            @Override // android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.fla1.FlashMobDetailBottomSheet$onCreateView$1$1", "com_ss_android_ugc_aweme_teen_commonfeed_flashmob_FlashMobDetailBottomSheet$onCreateView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // android.widget.LinearLayout, android.view.View
            public final void onMeasure(int i, int i2) {
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(this.a.panelHeight - MathKt__MathJVMKt.roundToInt(getContext().getResources().getDimension(R.dimen.__res_0x7f070079)), 1073741824));
            }
        };
        linearLayout.setOrientation(1);
        Context context2 = linearLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C1425205bD c1425205bD = new C1425205bD(context2);
        c1425205bD.a.setText(this.title);
        c1425205bD.b.setText(R.string.__res_0x7f11888e);
        linearLayout.addView(c1425205bD.itemView);
        FlashMobDetailRecyclerView listView = getListView();
        FlashMobDetailRVAdapter flashMobDetailRVAdapter = new FlashMobDetailRVAdapter(this, this.detailModel, this.effectId);
        flashMobDetailRVAdapter.d = new ALambdaS859S0100000_28(this, 726);
        flashMobDetailRVAdapter.e = new ALambdaS965S0100000_28(this, 48);
        listView.setAdapter(flashMobDetailRVAdapter);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 1.0f;
        linearLayout.addView(listView, layoutParams);
        this.mainContentLayout = linearLayout;
        frameLayout.addView(linearLayout);
        frameLayout.addView(getLoadingView());
        configJoinFlashMobButton(frameLayout);
        if (viewGroup != null) {
            viewGroup.addView(frameLayout);
        }
        return frameLayout;
    }
}
