package com.ss.android.ugc.aweme.feed.double_column.fragment;

import X.AbstractC1672280tVf;
import X.C1219250hiy;
import X.C14CP;
import X.C1672260tVd;
import X.C1679820thp;
import X.C1679860tht;
import X.C1700140uEb;
import X.C1B2O;
import X.C1IUN;
import X.C2203921B7j;
import X.C23573095k;
import X.C2386209Gn;
import X.C616720O0t;
import X.C931400aEh;
import X.C931420aEj;
import X.RunnableC1700160uEd;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS70S0100000_33;
import Y.AConsumerS120S0100000_33;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.google.android.material.appbar.AppBarLayout;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnLoadMoreListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.adapter.FeedArrayList;
import com.ss.android.ugc.aweme.feed.double_column.fragment.DoubleColumnFragment;
import com.ss.android.ugc.aweme.feed.double_column.ui.DoubleColumnSearchTitle;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS249S0300000_26;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class DoubleColumnFragment extends C1B2O {
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public String f9873m;
    public FeedArrayList n;
    public boolean o;
    public boolean p;
    public SuggestWordResponse q;
    public C1679820thp r;
    public final Function0<Unit> s = new ALambdaS864S0100000_33(this, 301);

    /* renamed from: t, reason: collision with root package name */
    public List<? extends Aweme> f9874t;

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feed/double_column/fragment/DoubleColumnFragment";
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "DoubleColumnFragment";
    }

    @Override // X.C1B2O
    public final boolean nf(boolean z) {
        return true;
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        if (C1679860tht.LIZIZ == 5) {
            View view = getView();
            if ((view instanceof ViewGroup) && view != null) {
                view.saveHierarchyState(C1679860tht.LIZLLL);
            }
        }
        super.onDestroyView();
    }

    public final void BV(View view) {
        View view2 = null;
        if (view == null) {
            View view3 = this.l;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("container");
            } else {
                view2 = view3;
            }
            view2.setVisibility(0);
            return;
        }
        view.setScaleX(1.05f);
        view.setScaleY(1.05f);
        View view4 = this.l;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
        } else {
            view2 = view4;
        }
        view2.setVisibility(0);
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat("scaleX", 1.05f, 1.0f), PropertyValuesHolder.ofFloat("scaleY", 1.05f, 1.0f));
        objectAnimatorOfPropertyValuesHolder.setDuration(150L);
        objectAnimatorOfPropertyValuesHolder.start();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String string;
        List<Aweme> listLIZLLL;
        FeedArrayList feedArrayList;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("enter_from")) == null) {
            string = "homepage_hot";
        }
        this.f9873m = string;
        AbstractC1672280tVf abstractC1672280tVfLIZ = C1672260tVd.LIZ(string);
        if (abstractC1672280tVfLIZ != null) {
            listLIZLLL = abstractC1672280tVfLIZ.LIZLLL();
        } else {
            listLIZLLL = null;
        }
        this.f9874t = listLIZLLL;
        this.n = new FeedArrayList();
        List<? extends Aweme> list = this.f9874t;
        if (list != null) {
            Intrinsics.areEqual((Object) null, C1679860tht.LIZ);
            if (list.size() >= 0 && (feedArrayList = this.n) != null) {
                List<? extends Aweme> listSubList = list.subList(0, list.size());
                ArrayList arrayList = new ArrayList();
                for (Object obj : listSubList) {
                    if (C1679860tht.LIZ((Aweme) obj)) {
                        arrayList.add(obj);
                    }
                }
                feedArrayList.addAll(arrayList);
            }
        }
        FeedArrayList feedArrayList2 = this.n;
        if (feedArrayList2 != null) {
            Iterator<E> it = feedArrayList2.iterator();
            while (it.hasNext()) {
                C931400aEh.LIZIZ((Aweme) it.next());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v27, types: [X.0thp, androidx.recyclerview.widget.RecyclerView$Adapter] */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        WindowManager windowManager;
        final SmartRefreshLayout smartRefreshLayout;
        T tCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int iIndexOf;
        final DoubleColumnSearchTitle doubleColumnSearchTitle;
        TextView textView;
        View view;
        TextView textView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        AppBarLayout appBarLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        super.onActivityCreated(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            windowManager = activity.getWindowManager();
        } else {
            windowManager = null;
        }
        final C931420aEj c931420aEj = new C931420aEj(windowManager);
        View view2 = getView();
        if (view2 != null) {
            smartRefreshLayout = (SmartRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.gbs);
        } else {
            smartRefreshLayout = null;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        View view3 = getView();
        if (view3 != null) {
            tCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.vf6);
        } else {
            tCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = 0;
        }
        objectRef.element = tCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C1219250hiy c1219250hiy = new C1219250hiy(getActivity(), this, (RecyclerView) objectRef.element, this.f9873m);
        FeedArrayList feedArrayList = this.n;
        int iIndexOf2 = -1;
        if (feedArrayList != null) {
            iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends Object>) feedArrayList, (Object) null);
        } else {
            iIndexOf = -1;
        }
        Math.max(iIndexOf, 0);
        final RecyclerView recyclerView = (RecyclerView) objectRef.element;
        if (recyclerView != 0) {
            ?? r1 = new C14CP(this.n, c1219250hiy) { // from class: X.0thp
                public final List<Aweme> h;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(feedArrayList, c1219250hiy);
                    Intrinsics.checkNotNullParameter(c1219250hiy, "dcContext");
                    this.h = feedArrayList;
                }
            };
            this.r = r1;
            recyclerView.setAdapter(r1);
            recyclerView.setLayoutManager(new StaggeredGridLayoutManager() { // from class: com.ss.android.ugc.aweme.feed.double_column.fragment.DoubleColumnFragment$onActivityCreated$1$2
                public boolean a;

                @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final void onLayoutCompleted(RecyclerView.State state) {
                    C14CP c14cp;
                    super.onLayoutCompleted(state);
                    if (state != null && state.getTargetScrollPosition() == -1 && !this.a) {
                        this.a = true;
                        RecyclerView.Adapter adapter = recyclerView.getAdapter();
                        if ((adapter instanceof C1679820thp) && (c14cp = (C14CP) adapter) != null) {
                            Iterator<Aweme> it = c14cp.e.iterator();
                            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                            while (it.hasNext()) {
                                c14cp.LLLLLIL(it.next());
                            }
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2, 1);
                }

                @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final void smoothScrollToPosition(RecyclerView recyclerView2, RecyclerView.State state, int i) {
                    Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                    Context context = recyclerView2.getContext();
                    final C931420aEj c931420aEj2 = c931420aEj;
                    LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: X.0OJy
                        @Override // androidx.recyclerview.widget.LinearSmoothScroller
                        public final int calculateTimeForScrolling(int i2) {
                            return 1;
                        }

                        @Override // androidx.recyclerview.widget.LinearSmoothScroller
                        public final int getVerticalSnapPreference() {
                            return -1;
                        }

                        @Override // androidx.recyclerview.widget.LinearSmoothScroller
                        public final void updateActionForInterimTarget(RecyclerView.SmoothScroller.Action action) {
                            PointF pointFComputeScrollVectorForPosition = computeScrollVectorForPosition(getTargetPosition());
                            if (pointFComputeScrollVectorForPosition == null || (pointFComputeScrollVectorForPosition.x == 0.0f && pointFComputeScrollVectorForPosition.y == 0.0f)) {
                                int targetPosition = getTargetPosition();
                                if (action != null) {
                                    action.jumpTo(targetPosition);
                                }
                                stop();
                                return;
                            }
                            normalize(pointFComputeScrollVectorForPosition);
                            this.mTargetVector = pointFComputeScrollVectorForPosition;
                            this.mInterimTargetDx = (int) (c931420aEj2.LIZ() * pointFComputeScrollVectorForPosition.x);
                            int iLIZ = (int) (c931420aEj2.LIZ() * pointFComputeScrollVectorForPosition.y);
                            this.mInterimTargetDy = iLIZ;
                            if (action != null) {
                                action.update((int) (this.mInterimTargetDx * 1.2d), (int) (iLIZ * 1.2d), (int) (1 * 1.2d), this.mLinearInterpolator);
                            }
                        }
                    };
                    linearSmoothScroller.setTargetPosition(i);
                    startSmoothScroll(linearSmoothScroller);
                }
            });
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0Wol
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view4, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view4, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.getItemOffsets(outRect, view4, parent, state);
                    outRect.set(new Rect(C23573095k.LIZLLL(4), 0, C23573095k.LIZLLL(4), C23573095k.LIZLLL(8)));
                }
            });
            Intrinsics.areEqual((Object) null, C1679860tht.LIZ);
            FeedArrayList feedArrayList2 = this.n;
            if (feedArrayList2 != null) {
                iIndexOf2 = CollectionsKt___CollectionsKt.indexOf((List<? extends Object>) feedArrayList2, (Object) null);
            }
            final int iMax = Math.max(iIndexOf2, 0);
            recyclerView.smoothScrollToPosition(iMax);
            recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.0uEc
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrollStateChanged(RecyclerView recyclerView2, int i) {
                    View viewFindViewByPosition;
                    Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                    if (i == 0) {
                        RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
                        if (layoutManager != null && (viewFindViewByPosition = layoutManager.findViewByPosition(iMax)) != null) {
                            this.BV(viewFindViewByPosition);
                        }
                        recyclerView.removeOnScrollListener(this);
                        TimonTransmit.android_view_View_removeCallbacks(recyclerView2, new RunnableC1700160uEd(this.s));
                        this.p = true;
                    }
                }
            });
            TimonTransmit.android_view_View_postDelayed(recyclerView, new RunnableC1700160uEd(this.s), 1000L);
            C2203921B7j.LIZ(recyclerView, new C1700140uEb(this, objectRef, smartRefreshLayout, recyclerView));
        }
        if (smartRefreshLayout != null) {
            Context context = smartRefreshLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            smartRefreshLayout.LJJIII(new C616720O0t(context), -2);
            smartRefreshLayout.setEnableRefresh(false);
            smartRefreshLayout.LIZIZ(true);
            smartRefreshLayout.f8325J = true;
            smartRefreshLayout.I = true;
            smartRefreshLayout.LJJIFFI(new OnLoadMoreListener() { // from class: X.0uEY
                @Override // com.scwang.smartrefresh.layout.listener.OnLoadMoreListener
                public final void onLoadMore(RefreshLayout it) {
                    Lifecycle lifecycle;
                    Intrinsics.checkNotNullParameter(it, "it");
                    DoubleColumnFragment doubleColumnFragment = this;
                    doubleColumnFragment.o = true;
                    AbstractC1672280tVf abstractC1672280tVfLIZ = C1672260tVd.LIZ(doubleColumnFragment.f9873m);
                    if (abstractC1672280tVfLIZ != null) {
                        abstractC1672280tVfLIZ.LIZJ();
                    }
                    AbstractC1672280tVf abstractC1672280tVfLIZ2 = C1672260tVd.LIZ(this.f9873m);
                    if (abstractC1672280tVfLIZ2 != null) {
                        final Ref.ObjectRef<RecyclerView> objectRef2 = objectRef;
                        final SmartRefreshLayout smartRefreshLayout2 = smartRefreshLayout;
                        final DoubleColumnFragment doubleColumnFragment2 = this;
                        final SmartRefreshLayout smartRefreshLayout3 = smartRefreshLayout;
                        InterfaceC1672270tVe interfaceC1672270tVe = new InterfaceC1672270tVe() { // from class: X.0uEZ
                            @Override // X.InterfaceC1672270tVe
                            public final void LIZ(Exception e) {
                                Intrinsics.checkNotNullParameter(e, "e");
                                DmtToast.makeNeutralToast(smartRefreshLayout3.getContext(), R.string.__res_0x7f116154).show();
                                smartRefreshLayout2.finishLoadMore();
                            }

                            @Override // X.InterfaceC1672270tVe
                            public final void onLoadMoreResult(List<? extends Aweme> list, boolean z) {
                                C14CP c14cp;
                                Intrinsics.checkNotNullParameter(list, "list");
                                RecyclerView recyclerView2 = objectRef2.element;
                                RecyclerView.Adapter adapter = null;
                                if (recyclerView2 != null) {
                                    adapter = recyclerView2.getAdapter();
                                }
                                if ((adapter instanceof C1679820thp) && (c14cp = (C14CP) adapter) != null) {
                                    ArrayList arrayList = new ArrayList();
                                    for (Object obj : list) {
                                        if (C1679860tht.LIZ((Aweme) obj)) {
                                            arrayList.add(obj);
                                        }
                                    }
                                    c14cp.LLLLLJIL(arrayList);
                                }
                                if (z) {
                                    smartRefreshLayout2.finishLoadMore();
                                } else {
                                    smartRefreshLayout2.finishLoadMoreWithNoMoreData();
                                }
                                doubleColumnFragment2.o = false;
                            }
                        };
                        FragmentActivity activity2 = doubleColumnFragment2.getActivity();
                        abstractC1672280tVfLIZ2.LIZ = interfaceC1672270tVe;
                        if (activity2 != null && (lifecycle = activity2.getLifecycle()) != null) {
                            lifecycle.addObserver(new C1672290tVg(activity2, abstractC1672280tVfLIZ2));
                        }
                    }
                }
            });
            smartRefreshLayout.P0 = new C2386209Gn() { // from class: X.0uEe
                @Override // X.C2386209Gn, X.InterfaceC2287811Ea0
                public final void LJII() {
                }
            };
        }
        View view4 = getView();
        if (view4 != null) {
            doubleColumnSearchTitle = (DoubleColumnSearchTitle) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._0v__res_0x7f0aaef9);
        } else {
            doubleColumnSearchTitle = null;
        }
        View view5 = getView();
        if (view5 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.gbt);
        } else {
            textView = null;
        }
        Observable observableLLLLLILLIL = C1IUN.LIZJ.LLLLLILLIL();
        if (observableLLLLLILLIL != null) {
            observableLLLLLILLIL.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS249S0300000_26(textView, this, (Aweme) null, 12), 39), new AConsumerS120S0100000_33((Function1) AFLambdaS383S0000000_25.get$arr$(333), 39));
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("search_entrance_style", "input");
        eventMapBuilderNewBuilder.appendParam("is_search_button", ProfileManager.VERSION);
        eventMapBuilderNewBuilder.appendParam("enter_from_second", "global_model");
        eventMapBuilderNewBuilder.appendParam("enter_from", this.f9873m);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_search", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.double_column.fragment.DoubleColumnFragment", "com.ss.android.ugc.aweme.feed.double_column.fragment.DoubleColumnFragment", "onActivityCreated", "(Landroid/os/Bundle;)V", "0");
        View view6 = getView();
        if (view6 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.search_btn)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS16S0200000_2(this, textView, 521));
        }
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS16S0200000_2(this, textView, 522));
        }
        View view7 = getView();
        if (view7 != null && (appBarLayout = (AppBarLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.v4m)) != null) {
            appBarLayout.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: X.0hYV
                @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
                public final void onOffsetChanged(AppBarLayout appBarLayout2, int i) {
                    DoubleColumnSearchTitle doubleColumnSearchTitle2 = doubleColumnSearchTitle;
                    if (doubleColumnSearchTitle2 != null) {
                        doubleColumnSearchTitle2.setOffset(i);
                    }
                }
            });
        }
        View view8 = getView();
        if (view8 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.gbm)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS70S0100000_33(this, 3));
            ViewExtensionsKt.expandTouchArea(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, C23573095k.LIZLLL(36));
        }
        String str = this.f9873m;
        if (str != null && str.equals("homepage_follow") && (view = getView()) != null && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v02)) != null) {
            textView2.setText(R.string.__res_0x7f1119a8);
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d084c, viewGroup, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.e78);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void CV(Aweme aweme, TextView textView, boolean z) {
        String aid;
        String authorUid;
        String aid2;
        CharSequence text;
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("search_enter_from", "global_model");
        pairArr[1] = TuplesKt.to("search_enter_method", "global_model");
        String authorUid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        pairArr[2] = TuplesKt.to("search_group_id", aid);
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        pairArr[3] = TuplesKt.to("search_author_id", authorUid);
        GsonUtil.toJson(MapsKt__MapsKt.mutableMapOf(pairArr));
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getContext(), "//search");
        if (z) {
            if (textView != null) {
                text = textView.getText();
            } else {
                text = null;
            }
            smartRouteBuildRoute.withParam("keyword", text);
            smartRouteBuildRoute.withParam("enter_method", "search_button");
        }
        smartRouteBuildRoute.withParam("enter_from", this.f9873m);
        smartRouteBuildRoute.withParam("enter_from_second", "global_model");
        smartRouteBuildRoute.withParam("previous_page", this.f9873m);
        smartRouteBuildRoute.withParam("search_from", "video_title_challenge");
        smartRouteBuildRoute.withParam("tab_status", 1);
        smartRouteBuildRoute.withParam("search_style", LiveAudienceAvatarConfig.DEFAULT);
        smartRouteBuildRoute.withParam("search_entrance_style", "input");
        if (aweme != null) {
            aid2 = aweme.getAid();
        } else {
            aid2 = null;
        }
        smartRouteBuildRoute.withParam("group_id", aid2);
        if (aweme != null) {
            authorUid2 = aweme.getAuthorUid();
        }
        smartRouteBuildRoute.withParam("author_id", authorUid2);
        smartRouteBuildRoute.withParam("needBack2Origin", ProfileManager.VERSION);
        smartRouteBuildRoute.withParam("is_search_button", 1);
        smartRouteBuildRoute.open();
    }
}
