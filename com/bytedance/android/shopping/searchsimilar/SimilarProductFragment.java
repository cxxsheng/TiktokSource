package com.bytedance.android.shopping.searchsimilar;

import X.C0DFG;
import X.C0DKJ;
import X.C0DO1;
import X.C0DO3;
import X.C0DO9;
import X.C0DOI;
import X.C2043307si;
import X.C340310DFq;
import X.C357840Dtj;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS44S0100000_7;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmPage;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.core.monitor.fps.FpsMonitorFactory;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.core.widget.DoubleColorBallStatusView;
import com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment;
import com.bytedance.android.shopping.searchsimilar.model.SimilarProductParam;
import com.bytedance.android.shopping.searchsimilar.viewmodel.SimilarProductState;
import com.bytedance.android.shopping.searchsimilar.viewmodel.SimilarProductVM;
import com.bytedance.jedi.arch.ISubscriber;
import com.bytedance.jedi.arch.lifecycleAwareLazy;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.AFLambdaS420S0000000_7;
import kotlin.jvm.internal.ALambdaS128S0400000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS944S0100000_7;
import kotlin.jvm.internal.ALambdaS995S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

@BtmPage("a1.b1875")
/* loaded from: classes53.dex */
public final class SimilarProductFragment extends ToggleBottomSheetFragment {
    public static final C0DO1 Companion = new Object() { // from class: X.0DO1
    };
    public final int SCREEN_HEIGHT;
    public int SIMILAR_PRODUCT_DIALOG_HEIGHT;
    public final int STATUS_BAR_HEIGHT;
    public ConstraintLayout contentView;
    public LinearLayout descriptionView;
    public boolean dismissing;
    public boolean expanded;
    public int expendHeight;
    public LinearLayout initializeLoadingContainer;
    public DoubleColorBallStatusView initializeLoadingView;
    public boolean isFirstResume;
    public boolean isInitializeLoadingComplete;
    public FrameLayout leftCloseIconContainer;
    public DoubleColorBallStatusView loadingView;
    public boolean mIsVideoOriginalPlaying;
    public float mLastOffset;
    public TextView netErrorButton;
    public LinearLayout netErrorContainer;
    public TextView noResultButton;
    public LinearLayout noResultContainer;
    public int peekHeight;
    public C0DKJ productCardAdapter;
    public RecyclerView productCardRecyclerView;
    public C0DO9 productFrameAdapter;
    public RecyclerView productFrameRecyclerView;
    public RelativeLayout similarProductContainer;
    public SimilarProductParam similarProductParam;
    public final lifecycleAwareLazy similarProductVM$delegate;
    public C0DO3 tabHelper;
    public TabLayout tabLayoutView;

    @Override // com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment
    public int getDialogLayoutId() {
        return R.layout.__res_0x7f0d0d66;
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment
    public int getLayoutId() {
        return R.layout.__res_0x7f0d0d67;
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/shopping/searchsimilar/SimilarProductFragment";
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SimilarProductFragment";
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment
    public String getTAG() {
        return "javaClass";
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment
    public int getHeight() {
        return this.expendHeight;
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment, X.InterfaceC362880E4l
    public int getPeekHeight() {
        return this.peekHeight;
    }

    private final void pauseVideoPlaying() {
        C340310DFq.LIZIZ.pauseVideoPlaying(this.contentView);
    }

    private final void recoverAudio() {
        C340310DFq.LIZIZ.recoverAudio();
    }

    private final void recoverVideo() {
        C340310DFq.LIZIZ.recoverVideo();
    }

    private final void resumeVideoPlaying() {
        recoverAudio();
        recoverVideo();
    }

    private final void recordVideoPlayRelativeInfo() {
        this.mIsVideoOriginalPlaying = C340310DFq.LIZIZ.isPlaying();
    }

    public final SimilarProductVM getSimilarProductVM() {
        return (SimilarProductVM) this.similarProductVM$delegate.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0DO1] */
    static {
        BtmSDK.INSTANCE.registerPageClass(SimilarProductFragment.class, "a1.b1875", true);
    }

    private final void showInitializeLoadingView() {
        RelativeLayout relativeLayout = this.similarProductContainer;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        LinearLayout linearLayout = this.initializeLoadingContainer;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        DoubleColorBallStatusView doubleColorBallStatusView = this.initializeLoadingView;
        if (doubleColorBallStatusView != null) {
            doubleColorBallStatusView.reset();
        }
        DoubleColorBallStatusView doubleColorBallStatusView2 = this.initializeLoadingView;
        if (doubleColorBallStatusView2 != null) {
            doubleColorBallStatusView2.showLoading();
        }
    }

    public final void hideInitializeLoadingView() {
        DoubleColorBallStatusView doubleColorBallStatusView = this.initializeLoadingView;
        if (doubleColorBallStatusView != null) {
            doubleColorBallStatusView.reset();
        }
        LinearLayout linearLayout = this.initializeLoadingContainer;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        RelativeLayout relativeLayout = this.similarProductContainer;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        if (!this.mIsVideoOriginalPlaying && !this.dismissing) {
            C340310DFq.LIZIZ.interruptResumePlayerOnResume(true, getContext());
        }
        C0DOI.LJIIL("ec_similar_product_page");
        C0DOI.LJIIJJI();
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment, androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (this.expanded) {
            pauseVideoPlaying();
        }
        C340310DFq.LIZIZ.interruptResumePlayerOnResume(true, getContext());
        if (this.isFirstResume) {
            recordVideoPlayRelativeInfo();
            this.isFirstResume = false;
        }
        C0DOI.LJIIJ("ec_similar_product_page");
        C0DOI.LJIIIZ("ec_similar_product_page");
    }

    public SimilarProductFragment() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(SimilarProductVM.class);
        ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(orCreateKotlinClass, 931);
        this.similarProductVM$delegate = new lifecycleAwareLazy(this, aLambdaS838S0100000_7, new ALambdaS128S0400000_7(this, aLambdaS838S0100000_7, orCreateKotlinClass, AFLambdaS420S0000000_7.get$arr$(28), 30));
        this.SCREEN_HEIGHT = ScreenUtils.getScreenHeight(getContext());
        this.STATUS_BAR_HEIGHT = ScreenUtils.getStatusBarHeight();
        int iLIZIZ = C357840Dtj.LIZIZ(580);
        this.SIMILAR_PRODUCT_DIALOG_HEIGHT = iLIZIZ;
        this.expendHeight = iLIZIZ;
        this.peekHeight = iLIZIZ;
        this.isFirstResume = true;
    }

    private final void initScribe() {
        ISubscriber.DefaultImpls.selectSubscribe$default(this, getSimilarProductVM(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.searchsimilar.SimilarProductFragment.initScribe.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((SimilarProductState) obj).isInitializeLoadingSuccess());
            }
        }, null, new ALambdaS944S0100000_7(this, 129), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, getSimilarProductVM(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.searchsimilar.SimilarProductFragment.initScribe.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((SimilarProductState) obj).getSortRuleList();
            }
        }, null, new ALambdaS944S0100000_7(this, 130), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, getSimilarProductVM(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.searchsimilar.SimilarProductFragment.initScribe.5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((SimilarProductState) obj).getProductFrameList();
            }
        }, null, new ALambdaS944S0100000_7(this, 131), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, getSimilarProductVM(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.searchsimilar.SimilarProductFragment.initScribe.7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((SimilarProductState) obj).isLoadingMore());
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.searchsimilar.SimilarProductFragment.initScribe.8
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((SimilarProductState) obj).getHasMore());
            }
        }, null, new ALambdaS995S0100000_7(this, 22), 4, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, getSimilarProductVM(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.searchsimilar.SimilarProductFragment.initScribe.10
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((SimilarProductState) obj).getSimilarProductList();
            }
        }, null, new ALambdaS944S0100000_7(this, 128), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, getSimilarProductVM(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.searchsimilar.SimilarProductFragment.initScribe.12
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((SimilarProductState) obj).isLoadingError());
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.searchsimilar.SimilarProductFragment.initScribe.13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((SimilarProductState) obj).isRefreshLoad());
            }
        }, null, new ALambdaS995S0100000_7(this, 20), 4, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, getSimilarProductVM(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.searchsimilar.SimilarProductFragment.initScribe.15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((SimilarProductState) obj).isNoData());
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.searchsimilar.SimilarProductFragment.initScribe.16
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((SimilarProductState) obj).isRefreshLoad());
            }
        }, null, new ALambdaS995S0100000_7(this, 21), 4, null);
    }

    private final void initViews() {
        String monitorName;
        this.tabHelper = new C0DO3();
        TabLayout tabLayout = this.tabLayoutView;
        if (tabLayout != null) {
            tabLayout.setSelectedTabIndicator(R.drawable.__res_0x7f081270);
        }
        FrameLayout frameLayout = this.leftCloseIconContainer;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS40S0100000_2(this, 908));
        }
        LinearLayout linearLayout = this.descriptionView;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS40S0100000_2(this, 909));
        }
        showInitializeLoadingView();
        C0DO9 c0do9 = new C0DO9(getSimilarProductVM());
        SimilarProductParam similarProductParam = this.similarProductParam;
        String monitorName2 = null;
        if (similarProductParam != null) {
            monitorName = similarProductParam.getMonitorName();
        } else {
            monitorName = null;
        }
        c0do9.b = monitorName;
        this.productFrameAdapter = c0do9;
        RecyclerView recyclerView = this.productFrameRecyclerView;
        if (recyclerView != null) {
            recyclerView.setAdapter(c0do9);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
            linearLayoutManager.setOrientation(0);
            recyclerView.setLayoutManager(linearLayoutManager);
            recyclerView.setNestedScrollingEnabled(false);
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Rx
                public final int a = C357840Dtj.LIZIZ(12);
                public final int b = C357840Dtj.LIZIZ(16);

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    int itemCount;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    RecyclerView.Adapter adapter = parent.getAdapter();
                    if (adapter != null && (itemCount = adapter.getItemCount()) != 0) {
                        if (parent.getChildAdapterPosition(view) == 0) {
                            outRect.left = this.b;
                            return;
                        }
                        outRect.left = this.a;
                        if (parent.getChildAdapterPosition(view) != itemCount - 1) {
                            return;
                        }
                        outRect.right = this.b;
                    }
                }
            });
        }
        C0DKJ c0dkj = new C0DKJ(getSimilarProductVM(), this.productCardRecyclerView);
        SimilarProductParam similarProductParam2 = this.similarProductParam;
        if (similarProductParam2 != null) {
            monitorName2 = similarProductParam2.getMonitorName();
        }
        c0dkj.v = monitorName2;
        c0dkj.r = new ALambdaS838S0100000_7(this, 930);
        c0dkj.LLLLLIL(C357840Dtj.LIZIZ(20), C357840Dtj.LIZIZ(16));
        Context context = getContext();
        if (context != null) {
            c0dkj.LLLLJI(ResourceHelper.Companion.getString(context, R.string.__res_0x7f112777, new Object[0]));
        }
        Context context2 = getContext();
        if (context2 != null) {
            c0dkj.c = ResourceHelper.Companion.getColor(context2, R.color.TextReverse3);
        }
        Context context3 = getContext();
        if (context3 != null) {
            c0dkj.b = ResourceHelper.Companion.getColor(context3, R.color.TextReverse3);
        }
        c0dkj.resetLoadMoreState();
        this.productCardAdapter = c0dkj;
        RecyclerView recyclerView2 = this.productCardRecyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(c0dkj);
            recyclerView2.setLayoutManager(new StaggeredGridLayoutManager(2, 1));
            recyclerView2.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0BLl
                public final int a = C357840Dtj.LIZIZ(Double.valueOf(2.5d));
                public final int b = C357840Dtj.LIZIZ(9);
                public final int c = C357840Dtj.LIZIZ(5);

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
                    if (((StaggeredGridLayoutManager.LayoutParams) layoutParams).getSpanIndex() % 2 == 0) {
                        outRect.left = this.b;
                        outRect.right = this.a;
                    } else {
                        outRect.left = this.a;
                        outRect.right = this.b;
                    }
                    outRect.top = this.c;
                }
            });
            recyclerView2.setFocusableInTouchMode(false);
            FpsMonitorFactory.Companion.get(MonitorScenes.FPS_SCENE_ANCHOR_V3_SIMILAR_PRODUCT_SCREEN).startRecyclerView(recyclerView2);
        }
        TextView textView = this.netErrorButton;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS44S0100000_7(this, 62));
        }
        TextView textView2 = this.noResultButton;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(this, 910));
        }
    }

    private final void toggleVideoStateByExpandedState(boolean z) {
        if (isResumed()) {
            if (z) {
                pauseVideoPlaying();
            } else {
                resumeVideoPlaying();
            }
        }
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment
    public void onExpandStateChanged(boolean z) {
        super.onExpandStateChanged(z);
        this.expanded = false;
        boolean z2 = this.mIsVideoOriginalPlaying;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        this.dismissing = true;
        C340310DFq c340310DFq = C340310DFq.LIZIZ;
        c340310DFq.interruptResumePlayerOnResume(false, getContext());
        boolean zIsPlaying = c340310DFq.isPlaying();
        if (this.mIsVideoOriginalPlaying && !zIsPlaying) {
            recoverVideo();
        }
        recoverAudio();
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Object obj;
        int iIntValue;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        SimilarProductParam similarProductParam = null;
        if (arguments != null) {
            obj = arguments.get("param_key");
        } else {
            obj = null;
        }
        if (obj instanceof SimilarProductParam) {
            similarProductParam = (SimilarProductParam) obj;
        }
        this.similarProductParam = similarProductParam;
        if (similarProductParam != null) {
            Context context = getContext();
            if (context != null) {
                C2043307si c2043307si = new C2043307si();
                C2043307si.LIZ(c2043307si, "group_id", similarProductParam.getAwemeId());
                C2043307si.LIZ(c2043307si, "author_id", similarProductParam.getAuthorId());
                C2043307si.LIZ(c2043307si, "carrier_source", similarProductParam.getEnterFrom());
                C2043307si.LIZ(c2043307si, "page_name", "similar_product_homepage");
                C0DFG.LIZ(context, c2043307si);
            }
            SimilarProductVM similarProductVM = getSimilarProductVM();
            similarProductVM.getClass();
            similarProductVM.e = similarProductParam;
            similarProductVM.p = similarProductParam.getMonitorName();
            Integer totalPanelHeight = similarProductParam.getTotalPanelHeight();
            if (totalPanelHeight != null && (iIntValue = totalPanelHeight.intValue()) > 0) {
                this.peekHeight = iIntValue;
                this.expendHeight = iIntValue;
            }
        }
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment
    public void onOffset(float f) {
        super.onOffset(f);
        if (this.mLastOffset < 0.4f && f >= 0.4f) {
            BottomSheetBehavior<View> behavior = getBehavior();
            if (behavior != null) {
                behavior.setState(3);
            }
            View sheetView = getSheetView();
            if (sheetView != null) {
                sheetView.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
            }
        }
        if (this.mLastOffset >= 0.4f && f < 0.4f) {
            BottomSheetBehavior<View> behavior2 = getBehavior();
            if (behavior2 != null) {
                behavior2.setState(4);
            }
            View sheetView2 = getSheetView();
            if (sheetView2 != null) {
                sheetView2.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
            }
        }
        this.mLastOffset = f;
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        ConstraintLayout constraintLayout;
        FrameLayout frameLayout;
        LinearLayout linearLayout;
        RecyclerView recyclerView;
        TabLayout tabLayout;
        RecyclerView recyclerView2;
        RelativeLayout relativeLayout;
        LinearLayout linearLayout2;
        DoubleColorBallStatusView doubleColorBallStatusView;
        DoubleColorBallStatusView doubleColorBallStatusView2;
        LinearLayout linearLayout3;
        TextView textView;
        LinearLayout linearLayout4;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        TextView textView2 = null;
        if (dialog != null) {
            constraintLayout = (ConstraintLayout) dialog.findViewById(R.id.g75);
        } else {
            constraintLayout = null;
        }
        this.contentView = constraintLayout;
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            frameLayout = (FrameLayout) dialog2.findViewById(R.id.g8f);
        } else {
            frameLayout = null;
        }
        this.leftCloseIconContainer = frameLayout;
        Dialog dialog3 = getDialog();
        if (dialog3 != null) {
            linearLayout = (LinearLayout) dialog3.findViewById(R.id.g78);
        } else {
            linearLayout = null;
        }
        this.descriptionView = linearLayout;
        Dialog dialog4 = getDialog();
        if (dialog4 != null) {
            recyclerView = (RecyclerView) dialog4.findViewById(R.id.g7_);
        } else {
            recyclerView = null;
        }
        this.productFrameRecyclerView = recyclerView;
        Dialog dialog5 = getDialog();
        if (dialog5 != null) {
            tabLayout = (TabLayout) dialog5.findViewById(R.id.g8i);
        } else {
            tabLayout = null;
        }
        this.tabLayoutView = tabLayout;
        Dialog dialog6 = getDialog();
        if (dialog6 != null) {
            recyclerView2 = (RecyclerView) dialog6.findViewById(R.id.g7z);
        } else {
            recyclerView2 = null;
        }
        this.productCardRecyclerView = recyclerView2;
        Dialog dialog7 = getDialog();
        if (dialog7 != null) {
            relativeLayout = (RelativeLayout) dialog7.findViewById(R.id.g74);
        } else {
            relativeLayout = null;
        }
        this.similarProductContainer = relativeLayout;
        Dialog dialog8 = getDialog();
        if (dialog8 != null) {
            linearLayout2 = (LinearLayout) dialog8.findViewById(R.id.g8c);
        } else {
            linearLayout2 = null;
        }
        this.initializeLoadingContainer = linearLayout2;
        Dialog dialog9 = getDialog();
        if (dialog9 != null) {
            doubleColorBallStatusView = (DoubleColorBallStatusView) dialog9.findViewById(R.id.g8d);
        } else {
            doubleColorBallStatusView = null;
        }
        this.initializeLoadingView = doubleColorBallStatusView;
        Dialog dialog10 = getDialog();
        if (dialog10 != null) {
            doubleColorBallStatusView2 = (DoubleColorBallStatusView) dialog10.findViewById(R.id.g8g);
        } else {
            doubleColorBallStatusView2 = null;
        }
        this.loadingView = doubleColorBallStatusView2;
        Dialog dialog11 = getDialog();
        if (dialog11 != null) {
            linearLayout3 = (LinearLayout) dialog11.findViewById(R.id.e0n);
        } else {
            linearLayout3 = null;
        }
        this.noResultContainer = linearLayout3;
        Dialog dialog12 = getDialog();
        if (dialog12 != null) {
            textView = (TextView) dialog12.findViewById(R.id.e0u);
        } else {
            textView = null;
        }
        this.noResultButton = textView;
        Dialog dialog13 = getDialog();
        if (dialog13 != null) {
            linearLayout4 = (LinearLayout) dialog13.findViewById(R.id.g2y);
        } else {
            linearLayout4 = null;
        }
        this.netErrorContainer = linearLayout4;
        Dialog dialog14 = getDialog();
        if (dialog14 != null) {
            textView2 = (TextView) dialog14.findViewById(R.id.g8h);
        }
        this.netErrorButton = textView2;
        initViews();
        initScribe();
        getSimilarProductVM().Zk1();
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C0DOI.LJIIJ("ec_similar_product_page");
        C0DOI.LJIIIZ("ec_similar_product_page");
        return super.onCreateView(inflater, viewGroup, bundle);
    }
}
