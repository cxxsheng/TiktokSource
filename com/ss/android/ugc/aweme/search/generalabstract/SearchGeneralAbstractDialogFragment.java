package com.ss.android.ugc.aweme.search.generalabstract;

import X.AbstractC1201000hFX;
import X.C1191030gzS;
import X.C1200930hFQ;
import X.C1200940hFR;
import X.C1200960hFT;
import X.C1200970hFU;
import X.C1200980hFV;
import X.C1201010hFY;
import X.C1201090hFg;
import X.C1211300hW9;
import X.C8398039t;
import X.C898510Z6o;
import X.InterfaceC1057950dWo;
import X.InterfaceC1659530tB6;
import X.InterfaceC1992507kW;
import Y.ACListenerS37S0200000_24;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.bytedance.ies.ugc.aweme.photos.annotation.PhotoScaleScene;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.search.abtest.experiment.GeneralAbstractUpgrade;
import com.ss.android.ugc.aweme.search.abtest.experiment.NewHubbleHomePageSearchPlan;
import com.ss.android.ugc.aweme.search.entrance.api.SearchEntranceService;
import com.ss.android.ugc.aweme.search.generalabstract.exp.SearchAbstractPanelVlmExp;
import com.ss.android.ugc.aweme.search.generalabstract.mob.SearchGeneralAbstractEvent;
import com.ss.android.ugc.aweme.search.gson.BusinessTypeAdapterFactoryDelegate;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.videoabstract.SearchBottomDialogFragment;
import com.ss.android.ugc.aweme.util.VideoScalingPanelUtil;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS943S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes20.dex */
public final class SearchGeneralAbstractDialogFragment extends SearchBottomDialogFragment {
    public static final C1200930hFQ Companion = new C1200930hFQ();
    public SearchAbstractBottomSheetBehavior<?> behavior;
    public BottomSheetBehavior<?> bottomSheetBehavior;
    public WeakReference<View> childRv;
    public Fragment currentFragment;
    public C1200960hFT enterParam;
    public C898510Z6o feedModel;
    public long initDownTime;
    public float initDownX;
    public float initDownY;
    public boolean isDis;
    public boolean isFromClick;
    public int showHeight;
    public final Lazy expandSize$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 901));
    public final Lazy initSize$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 902));
    public final Lazy viewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 903));
    public final Lazy requestId$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 978));
    public int lastState = 4;
    public final Lazy ivExpand$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 325));
    public boolean isShowing = true;
    public HashMap<String, WeakReference<View>> childRvMap = new HashMap<>();
    public final C1200940hFR bottomSheetCallbackReal = new C1200940hFR(this);
    public final C1200980hFV bottomSheetCallback = new AbstractC1201000hFX() { // from class: X.0hFV
        @Override // X.AbstractC1201000hFX
        public final void LIZ(View bottomSheet, float f) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            this.LIZ.bottomSheetCallbackReal.LIZ(bottomSheet, f);
        }

        @Override // X.AbstractC1201000hFX
        public final void LIZIZ(View bottomSheet, int i) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            this.LIZ.bottomSheetCallbackReal.LIZIZ(bottomSheet, i);
        }
    };
    public final C1200970hFU bottomSheetCallbackOrigin = new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0hFU
        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public final void onSlide(View bottomSheet, float f) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            this.LIZ.bottomSheetCallbackReal.LIZ(bottomSheet, f);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public final void onStateChanged(View bottomSheet, int i) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            this.LIZ.bottomSheetCallbackReal.LIZIZ(bottomSheet, i);
        }
    };

    @Override // com.ss.android.ugc.aweme.search.videoabstract.SearchBottomDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/generalabstract/SearchGeneralAbstractDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.search.videoabstract.SearchBottomDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SearchGeneralAbstractDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.search.videoabstract.SearchBottomDialogFragment
    public void onClose() {
    }

    public final C1200960hFT getEnterParam() {
        return this.enterParam;
    }

    public final boolean isDis() {
        return this.isDis;
    }

    private final int getLayoutId() {
        if (GeneralAbstractUpgrade.LIZ()) {
            return R.layout.__res_0x7f0d2f9e;
        }
        return R.layout.__res_0x7f0d2f9d;
    }

    private final String getRequestId() {
        return (String) this.requestId$delegate.getValue();
    }

    public final int getExpandSize() {
        return ((Number) this.expandSize$delegate.getValue()).intValue();
    }

    public final int getInitSize() {
        return ((Number) this.initSize$delegate.getValue()).intValue();
    }

    public final ImageView getIvExpand() {
        return (ImageView) this.ivExpand$delegate.getValue();
    }

    public final VideoItemParams getVideoItemParams() {
        C1201010hFY viewModel = getViewModel();
        if (viewModel != null) {
            return viewModel.a;
        }
        return null;
    }

    public final C1201010hFY getViewModel() {
        return (C1201010hFY) this.viewModel$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.search.videoabstract.SearchBottomDialogFragment
    public void onShow() {
        Function0<Unit> function0;
        C1200960hFT c1200960hFT = this.enterParam;
        if (c1200960hFT != null && (function0 = c1200960hFT.LJFF) != null) {
            function0.invoke();
        }
    }

    public final int screenHeight() {
        return ScreenUtils.getWindowContentHeight(getActivity());
    }

    public final void closeDialog() {
        Function0<Unit> function0;
        IDuxToastOperation iDuxToastOperation;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        IFeedViewHolder currentViewHolderP;
        this.isShowing = false;
        VideoItemParams videoItemParams = getVideoItemParams();
        if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP()) != null) {
            VideoScalingPanelUtil videoScalingPanelUtil = VideoScalingPanelUtil.INSTANCE;
            float initSize = getInitSize();
            PhotoScaleScene photoScaleScene = PhotoScaleScene.UNKNOWN;
            videoScalingPanelUtil.getClass();
            VideoScalingPanelUtil.LIZIZ(initSize, false, currentViewHolderP, photoScaleScene);
        }
        C1201010hFY viewModel = getViewModel();
        if (viewModel != null && (iDuxToastOperation = viewModel.c) != null) {
            iDuxToastOperation.dismiss();
        }
        C1200960hFT c1200960hFT = this.enterParam;
        if (c1200960hFT != null && (function0 = c1200960hFT.LJ) != null) {
            function0.invoke();
        }
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.0hFV] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0hFU] */
    public SearchGeneralAbstractDialogFragment() {
        BusinessTypeAdapterFactoryDelegate.INSTANCE.addFactory("CachalotBusiness", AFLambdaS324S0000000_26.get$arr$(755));
    }

    public final void mobSplitScreenSwitch() {
        Map<String, String> mapEmptyMap;
        String aid;
        String str;
        String str2;
        FeedParam feedParamLJJ;
        Aweme aweme;
        C1201090hFg c1201090hFg;
        SearchGeneralAbstractEvent searchGeneralAbstractEvent = new SearchGeneralAbstractEvent("abstract_panel_split_screen_switch");
        C1200960hFT c1200960hFT = this.enterParam;
        if (c1200960hFT == null || (c1201090hFg = c1200960hFT.LIZLLL) == null || (mapEmptyMap = c1201090hFg.LIZ()) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        searchGeneralAbstractEvent.appendExtraParams(mapEmptyMap);
        VideoItemParams videoItemParams = getVideoItemParams();
        String searchParams = null;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        searchGeneralAbstractEvent.getClass();
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        searchGeneralAbstractEvent.LJ("group_id", aid, c8398039t);
        VideoItemParams videoItemParams2 = getVideoItemParams();
        if (videoItemParams2 != null && (feedParamLJJ = videoItemParams2.LJJ()) != null) {
            searchParams = feedParamLJJ.getSearchParams();
        }
        searchGeneralAbstractEvent.LJ("search_params", searchParams, c8398039t);
        if (this.isFromClick) {
            str = "click";
        } else {
            str = "swipe";
        }
        searchGeneralAbstractEvent.LJ("click_type", str, c8398039t);
        if (this.lastState == 3) {
            str2 = "nine_split_screen";
        } else {
            str2 = "seven_split_screen";
        }
        searchGeneralAbstractEvent.LJ("page_type", str2, c8398039t);
        searchGeneralAbstractEvent.LJFF("request_id", getRequestId());
        searchGeneralAbstractEvent.post();
        this.isFromClick = false;
    }

    private final void addSearchIcon() {
        FragmentActivity activity;
        Window window;
        ViewGroup viewGroup;
        if (!NewHubbleHomePageSearchPlan.LIZ() && !C1211300hW9.LIZJ() && (activity = getActivity()) != null) {
            InterfaceC1057950dWo searchEntranceAbility = SearchEntranceService.INSTANCE.getSearchEntranceAbility(activity);
            Dialog dialog = getDialog();
            if (dialog != null && (window = dialog.getWindow()) != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.d2u)) != null) {
                FrameLayout frameLayout = new FrameLayout(activity);
                ImageView imageView = new ImageView(activity);
                imageView.setImageResource(R.drawable.__res_0x7f0808cb);
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                float f = 32;
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                layoutParams.gravity = 17;
                frameLayout.addView(imageView, layoutParams);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS37S0200000_24(this, searchEntranceAbility, 86));
                float f2 = 44;
                CoordinatorLayout.LayoutParams layoutParams2 = new CoordinatorLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                layoutParams2.gravity = 8388613;
                viewGroup.addView(frameLayout, 1, layoutParams2);
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        View viewFindViewById;
        int initSize;
        Window window;
        CoordinatorLayout.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        super.onStart();
        Dialog dialog = getDialog();
        CoordinatorLayout.LayoutParams layoutParams3 = null;
        if (dialog != null) {
            viewFindViewById = dialog.findViewById(R.id.ehu);
        } else {
            viewFindViewById = null;
        }
        if (GeneralAbstractUpgrade.LIZ()) {
            initSize = getExpandSize();
        } else {
            initSize = getInitSize();
        }
        if (viewFindViewById != null && (layoutParams2 = viewFindViewById.getLayoutParams()) != null) {
            layoutParams2.height = initSize;
        }
        if (SearchAbstractUseSelfBehavior.LIZ()) {
            if (viewFindViewById != null) {
                ViewGroup.LayoutParams layoutParams4 = viewFindViewById.getLayoutParams();
                if ((layoutParams4 instanceof CoordinatorLayout.LayoutParams) && (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams4) != null) {
                    SearchAbstractBottomSheetBehavior<?> searchAbstractBottomSheetBehavior = new SearchAbstractBottomSheetBehavior<>(requireContext(), null);
                    searchAbstractBottomSheetBehavior.setState(4);
                    C1200980hFV c1200980hFV = this.bottomSheetCallback;
                    ((ArrayList) searchAbstractBottomSheetBehavior.r).clear();
                    if (c1200980hFV != null && !((ArrayList) searchAbstractBottomSheetBehavior.r).contains(c1200980hFV)) {
                        ((ArrayList) searchAbstractBottomSheetBehavior.r).add(c1200980hFV);
                    }
                    searchAbstractBottomSheetBehavior.setPeekHeight(getInitSize());
                    searchAbstractBottomSheetBehavior.g = true;
                    searchAbstractBottomSheetBehavior.i = false;
                    this.behavior = searchAbstractBottomSheetBehavior;
                    layoutParams.setBehavior(searchAbstractBottomSheetBehavior);
                    layoutParams3 = layoutParams;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, layoutParams3);
            }
        } else {
            BottomSheetBehavior<?> bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
            bottomSheetBehaviorFrom.setState(4);
            bottomSheetBehaviorFrom.setBottomSheetCallback(this.bottomSheetCallbackOrigin);
            bottomSheetBehaviorFrom.setPeekHeight(getInitSize());
            this.bottomSheetBehavior = bottomSheetBehaviorFrom;
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.dimAmount = 0.0f;
            window.setAttributes(attributes);
        }
        this.isShowing = true;
    }

    public final void setDis(boolean z) {
        this.isDis = z;
    }

    public final void setEnterParam(C1200960hFT c1200960hFT) {
        this.enterParam = c1200960hFT;
    }

    public final View getCurrentItemView(View view) {
        View viewLJJ;
        if (SearchAbstractPanelVlmExp.LIZ()) {
            Fragment fragment = this.currentFragment;
            if (fragment instanceof SearchAbstractPanelFragment) {
                Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.generalabstract.SearchAbstractPanelFragment");
                C1191030gzS c1191030gzS = ((SearchAbstractPanelFragment) fragment).e;
                if (c1191030gzS != null && (viewLJJ = c1191030gzS.LJJ()) != null) {
                    return viewLJJ;
                }
            }
        }
        return view;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle bundle) {
        if (((Boolean) SearchAbstractNotRestoreView.LIZ.getValue()).booleanValue()) {
            super.onViewStateRestored(null);
        } else {
            super.onViewStateRestored(bundle);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.search.generalabstract.SearchGeneralAbstractDialogFragment$onViewCreated$2", f = "SearchGeneralAbstractDialogFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.search.generalabstract.SearchGeneralAbstractDialogFragment$onViewCreated$2, reason: invalid class name */
    /* loaded from: classes15.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SearchGeneralAbstractDialogFragment.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String generalAbstract;
            Aweme aweme;
            SearchExtraStruct searchExtraStruct;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                VideoItemParams videoItemParams = SearchGeneralAbstractDialogFragment.this.getVideoItemParams();
                if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null) {
                    generalAbstract = searchExtraStruct.getGeneralAbstract();
                } else {
                    generalAbstract = null;
                }
                SearchGeneralAbstractDialogFragment.this.feedModel = (C898510Z6o) GsonUtil.fromJson(generalAbstract, C898510Z6o.class);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final int getHeight(float f) {
        float initSize;
        if (f >= 0.0f) {
            initSize = getInitSize() + ((getExpandSize() - getInitSize()) * f);
        } else {
            initSize = getInitSize() * (1 + f);
        }
        return (int) initSize;
    }

    public final void updateHeight(float f) {
        ViewGroup.LayoutParams layoutParams;
        this.showHeight = getHeight(f);
        View view = getView();
        if (view != null) {
            View view2 = getView();
            if (view2 != null && (layoutParams = view2.getLayoutParams()) != null) {
                layoutParams.height = this.showHeight;
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void bindTitle(android.view.View r7) {
        /*
            r6 = this;
            r0 = 2131380006(0x7f0a4726, float:1.8380289E38)
            android.view.View r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r7, r0)
            com.bytedance.lighten.loader.SmartImageView r5 = (com.bytedance.lighten.loader.SmartImageView) r5
            r0 = 2131401406(0x7f0a9abe, float:1.8423693E38)
            android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r7, r0)
            android.widget.TextView r4 = (android.widget.TextView) r4
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r6.getVideoItemParams()
            r3 = 0
            if (r0 == 0) goto L54
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L54
            com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct r0 = r0.getSearchExtraStruct()
            if (r0 == 0) goto L54
            com.ss.android.ugc.aweme.feed.model.search.VideoPanelPrefix r2 = r0.getVideoPanelPrefix()
            if (r2 == 0) goto L55
            java.lang.String r1 = r2.getText()
        L2f:
            android.content.Context r0 = r6.getContext()
            boolean r0 = X.C0Z8X.LIZ(r0)
            if (r0 == 0) goto L4d
            if (r2 == 0) goto L3f
            java.lang.String r3 = r2.getPanelIconUrlDark()
        L3f:
            r4.setText(r1)
            com.bytedance.lighten.core.LightenImageRequestBuilder r0 = com.bytedance.lighten.core.Lighten.load(r3)
            r0.into(r5)
            r0.display()
            return
        L4d:
            if (r2 == 0) goto L3f
            java.lang.String r3 = r2.getPanelIconUrl()
            goto L3f
        L54:
            r2 = r3
        L55:
            r1 = r3
            goto L2f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.generalabstract.SearchGeneralAbstractDialogFragment.bindTitle(android.view.View):void");
    }

    @Override // com.ss.android.ugc.aweme.search.videoabstract.SearchBottomDialogFragment
    public void initListeners(final View view) {
        DispatchTouchEventLinearLayout dispatchTouchEventLinearLayout;
        Intrinsics.checkNotNullParameter(view, "view");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_close), new ACListenerS43S0100000_6(this, 574));
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0hFW
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    this.a.closeDialog();
                }
            });
        }
        if (GeneralAbstractUpgrade.LIZ()) {
            ImageView ivExpand = getIvExpand();
            if (ivExpand != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(ivExpand, new ACListenerS40S0100000_2(new ACListenerS43S0100000_6(this, 575), 3694));
            }
            if ((view instanceof DispatchTouchEventLinearLayout) && (dispatchTouchEventLinearLayout = (DispatchTouchEventLinearLayout) view) != null) {
                View.OnTouchListener onTouchListener = new View.OnTouchListener() { // from class: X.0BNj
                    /* JADX WARN: Removed duplicated region for block: B:26:0x00ae A[PHI: r3
                      0x00ae: PHI (r3v1 android.view.View) = (r3v0 android.view.View), (r3v3 android.view.View) binds: [B:25:0x00ac, B:23:0x008f] A[DONT_GENERATE, DONT_INLINE]] */
                    @Override // android.view.View.OnTouchListener
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final boolean onTouch(android.view.View r10, android.view.MotionEvent r11) {
                        /*
                            r9 = this;
                            int r1 = r11.getActionMasked()
                            r0 = 1
                            r8 = 0
                            if (r1 == 0) goto L6d
                            if (r1 != r0) goto L6c
                            com.ss.android.ugc.aweme.search.generalabstract.SearchGeneralAbstractDialogFragment r0 = r9.a
                            long r3 = r0.initDownTime
                            r1 = 0
                            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                            if (r0 <= 0) goto L6c
                            float r1 = r11.getRawY()
                            com.ss.android.ugc.aweme.search.generalabstract.SearchGeneralAbstractDialogFragment r0 = r9.a
                            float r0 = r0.initDownY
                            float r1 = r1 - r0
                            java.lang.Float r0 = java.lang.Float.valueOf(r1)
                            int r7 = com.bytedance.dux.tools.DuxUnitExtensionKt.LIZ(r0)
                            float r1 = r11.getRawX()
                            com.ss.android.ugc.aweme.search.generalabstract.SearchGeneralAbstractDialogFragment r0 = r9.a
                            float r0 = r0.initDownX
                            float r1 = r1 - r0
                            java.lang.Float r0 = java.lang.Float.valueOf(r1)
                            int r6 = com.bytedance.dux.tools.DuxUnitExtensionKt.LIZ(r0)
                            long r4 = java.lang.System.currentTimeMillis()
                            com.ss.android.ugc.aweme.search.generalabstract.SearchGeneralAbstractDialogFragment r3 = r9.a
                            long r0 = r3.initDownTime
                            long r4 = r4 - r0
                            float r2 = (float) r4
                            r0 = 1148846080(0x447a0000, float:1000.0)
                            float r2 = r2 / r0
                            r0 = 0
                            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                            if (r0 <= 0) goto L6c
                            r0 = 25
                            if (r7 < r0) goto L6c
                            int r0 = r6 * 2
                            if (r7 < r0) goto L6c
                            float r1 = (float) r7
                            float r1 = r1 / r2
                            r0 = 1137180672(0x43c80000, float:400.0)
                            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                            if (r0 < 0) goto L6c
                            X.0hFY r1 = r3.getViewModel()
                            if (r1 == 0) goto L62
                            java.lang.String r0 = "slide"
                            r1.d = r0
                        L62:
                            com.ss.android.ugc.aweme.search.generalabstract.SearchGeneralAbstractDialogFragment r0 = r9.a
                            r0.dismissAllowingStateLoss()
                            com.ss.android.ugc.aweme.search.generalabstract.SearchGeneralAbstractDialogFragment r0 = r9.a
                            r0.closeDialog()
                        L6c:
                            return r8
                        L6d:
                            com.ss.android.ugc.aweme.search.generalabstract.SearchGeneralAbstractDialogFragment r1 = r9.a
                            android.view.View r0 = r2
                            android.view.View r4 = r1.getCurrentItemView(r0)
                            com.ss.android.ugc.aweme.search.generalabstract.SearchGeneralAbstractDialogFragment r0 = r9.a
                            java.util.HashMap<java.lang.String, java.lang.ref.WeakReference<android.view.View>> r1 = r0.childRvMap
                            int r0 = r4.hashCode()
                            java.lang.String r0 = java.lang.String.valueOf(r0)
                            java.lang.Object r0 = r1.get(r0)
                            java.lang.ref.Reference r0 = (java.lang.ref.Reference) r0
                            if (r0 == 0) goto L91
                            java.lang.Object r3 = r0.get()
                            android.view.View r3 = (android.view.View) r3
                            if (r3 != 0) goto Lae
                        L91:
                            r0 = 2131361930(0x7f0a008a, float:1.8343626E38)
                            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r4, r0)
                            com.ss.android.ugc.aweme.search.generalabstract.SearchGeneralAbstractDialogFragment r0 = r9.a
                            java.util.HashMap<java.lang.String, java.lang.ref.WeakReference<android.view.View>> r2 = r0.childRvMap
                            int r0 = r4.hashCode()
                            java.lang.String r1 = java.lang.String.valueOf(r0)
                            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
                            r0.<init>(r3)
                            r2.put(r1, r0)
                            if (r3 == 0) goto L6c
                        Lae:
                            r0 = -1
                            boolean r0 = r3.canScrollVertically(r0)
                            if (r0 != 0) goto L6c
                            com.ss.android.ugc.aweme.search.generalabstract.SearchGeneralAbstractDialogFragment r1 = r9.a
                            float r0 = r11.getRawX()
                            r1.initDownX = r0
                            com.ss.android.ugc.aweme.search.generalabstract.SearchGeneralAbstractDialogFragment r1 = r9.a
                            float r0 = r11.getRawY()
                            r1.initDownY = r0
                            com.ss.android.ugc.aweme.search.generalabstract.SearchGeneralAbstractDialogFragment r2 = r9.a
                            long r0 = java.lang.System.currentTimeMillis()
                            r2.initDownTime = r0
                            return r8
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnTouchListenerC291360BNj.onTouch(android.view.View, android.view.MotionEvent):boolean");
                    }
                };
                if (!((ArrayList) dispatchTouchEventLinearLayout.a).contains(onTouchListener)) {
                    ((ArrayList) dispatchTouchEventLinearLayout.a).add(onTouchListener);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.search.videoabstract.SearchBottomDialogFragment
    public void initViews(View view) {
        Context context;
        Dialog dialog;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        Intrinsics.checkNotNullParameter(view, "view");
        bindTitle(view);
        C1200960hFT c1200960hFT = this.enterParam;
        if (c1200960hFT == null || c1200960hFT.LJIIIIZZ) {
            addSearchIcon();
        }
        updateHeight(0.0f);
        if (GeneralAbstractUpgrade.LIZ()) {
            C1200960hFT c1200960hFT2 = this.enterParam;
            Integer num = null;
            if (c1200960hFT2 != null && c1200960hFT2.LJII != null && (context = getContext()) != null && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.d2u)) != null) {
                C1200960hFT c1200960hFT3 = this.enterParam;
                if (c1200960hFT3 != null) {
                    num = c1200960hFT3.LJII;
                }
                Intrinsics.checkNotNull(num);
                viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, num.intValue()));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.search.videoabstract.SearchBottomDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C1201090hFg c1201090hFg;
        Fragment fragment;
        Object obj;
        Integer num;
        C1201090hFg c1201090hFg2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (bundle == null) {
            if (SearchAbstractPanelVlmExp.LIZ()) {
                SearchAbstractPanelFragment searchAbstractPanelFragment = new SearchAbstractPanelFragment();
                C1200960hFT c1200960hFT = this.enterParam;
                if (c1200960hFT != null) {
                    c1201090hFg2 = c1200960hFT.LIZLLL;
                } else {
                    c1201090hFg2 = null;
                }
                searchAbstractPanelFragment.j = c1201090hFg2;
                fragment = searchAbstractPanelFragment;
            } else {
                SearchGeneralAbstractFragment searchGeneralAbstractFragment = new SearchGeneralAbstractFragment();
                C1200960hFT c1200960hFT2 = this.enterParam;
                if (c1200960hFT2 != null) {
                    c1201090hFg = c1200960hFT2.LIZLLL;
                } else {
                    c1201090hFg = null;
                }
                searchGeneralAbstractFragment.I = c1201090hFg;
                fragment = searchGeneralAbstractFragment;
            }
            this.currentFragment = fragment;
            Bundle bundle2 = new Bundle();
            Bundle arguments = getArguments();
            if (arguments != null) {
                obj = arguments.get("scroll_to_rank");
            } else {
                obj = null;
            }
            if ((obj instanceof Integer) && (num = (Integer) obj) != null) {
                bundle2.putInt("scroll_to_rank", num.intValue());
            }
            SearchResultParam searchResultParam = new SearchResultParam();
            searchResultParam.setSearchFrom("detail_panel_general_abstract");
            bundle2.putSerializable("search_key", searchResultParam);
            fragment.setArguments(bundle2);
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.add(R.id.jxe, fragment);
            fragmentTransactionBeginTransaction.commit();
        } else if (((Boolean) SearchAbstractNotRestoreView.LIZ.getValue()).booleanValue()) {
            dismissAllowingStateLoss();
            closeDialog();
        }
        if (!GeneralAbstractUpgrade.LIZ()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AnonymousClass2(null), 3, null);
        if (SearchAbstractUseSelfBehavior.LIZ()) {
            ((SearchGeneralAbstractDialogRoot) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jxe)).setNeedInterceptNestedPreScroll(new ALambdaS943S0100000_6(this, 21));
        }
    }

    @Override // com.ss.android.ugc.aweme.search.videoabstract.SearchBottomDialogFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, getLayoutId(), null, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
