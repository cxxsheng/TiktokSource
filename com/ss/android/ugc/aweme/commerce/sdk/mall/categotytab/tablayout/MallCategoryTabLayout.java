package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.tablayout;

import X.C0N68;
import X.C0NIQ;
import X.C0NPG;
import X.C0NPH;
import X.C0NPR;
import X.C0NPS;
import X.C0NPW;
import X.C0XNL;
import X.C1020003s3;
import X.C585360Mqp;
import X.C591640N2h;
import X.C592910N7e;
import X.C592990N7m;
import X.C593050N7s;
import Y.ACListenerS40S0100000_2;
import Y.ASListenerS0S0100000_2;
import Y.AUListenerS199S0100000_14;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.mall.categorytab.CategoryTabId;
import com.bytedance.android.shopping.api.mall.model.MallCategoryTab;
import com.bytedance.android.shopping.api.mall.model.TabUIConfig;
import com.bytedance.android.shopping.mall.homepage.card.BigFontAdapter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.home.MallHomeFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.tablayout.MallCategoryTabLayout;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.view.ViewConfigHelper;
import com.ss.android.ugc.aweme.legou.biz.api.ILegouMallBizApi;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class MallCategoryTabLayout extends FrameLayout {
    public static final Set<String> v = new LinkedHashSet();
    public final Context a;
    public boolean b;
    public TabUIConfig c;
    public Set<String> d;
    public Map<String, C593050N7s> e;
    public Map<String, Boolean> f;
    public C0NPS g;
    public C592990N7m h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9099m;
    public Function1<? super String, Unit> n;
    public Function2<? super String, ? super Integer, Unit> o;
    public final List<MallCategoryTab> p;
    public final boolean q;
    public String r;
    public MallCategoryTab s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f9100t;
    public final C0NPR u;

    public final Set<String> getEnteredTabSet() {
        return this.d;
    }

    public final C592990N7m getTabAnimationController() {
        return this.h;
    }

    public final C0NPS getTabBenefitShowListener() {
        return this.g;
    }

    public final Map<String, C593050N7s> getTabNodeMap() {
        return this.e;
    }

    public final Map<String, Boolean> getTabRedBadgeShowMap() {
        return this.f;
    }

    public final void LIZJ() {
        getAdapter().notifyDataSetChanged();
    }

    private final C0NPG getAdapter() {
        return (C0NPG) this.f9100t.getValue();
    }

    private final ImageView getImgEntranceView() {
        Object value = this.k.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    private final ViewGroup getTabListContainer() {
        Object value = this.l.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewGroup) value;
    }

    public final View getEntranceView() {
        Object value = this.j.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final StickyRecyclerView getRecyclerView() {
        Object value = this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (StickyRecyclerView) value;
    }

    public final C0NPH getTabIndicatorManager() {
        return (C0NPH) this.f9099m.getValue();
    }

    public static abstract class ViewHolder extends RecyclerView.ViewHolder {
        public final C0NPW a;
        public final Function2<Integer, MallCategoryTab, Unit> b;
        public final Function2<String, Integer, Unit> c;
        public final Function0<Boolean> d;
        public final C0NPS e;
        public final C592990N7m f;
        public final Set<String> g;
        public final Map<String, C593050N7s> h;
        public final Map<String, Boolean> i;
        public final Set<String> j;
        public MallCategoryTab k;

        public static float h2() {
            BigFontAdapter.FontType next;
            Lazy lazy = BigFontAdapter.LIZ;
            if (BigFontAdapter.LIZIZ("xtab_homepage") && AppContextManager.INSTANCE.isLegou()) {
                Iterator<BigFontAdapter.FontType> it = BigFontAdapter.FontType.getEntries().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        int size = next.getSize();
                        BigFontAdapter.FontType.Companion.getClass();
                        if (size == C591640N2h.LIZ()) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                BigFontAdapter.FontType fontType = next;
                if (fontType == null) {
                    fontType = BigFontAdapter.FontType.MEDIUM;
                }
                return fontType.getScale();
            }
            return 1.0f;
        }

        /* JADX WARN: Removed duplicated region for block: B:56:0x00d9  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x00e6  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void j2() {
            /*
                Method dump skipped, instructions count: 283
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.tablayout.MallCategoryTabLayout.ViewHolder.j2():void");
        }

        /* JADX WARN: Removed duplicated region for block: B:53:0x010c  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x0118  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void i2(com.bytedance.android.shopping.api.mall.model.MallCategoryTab r36, boolean r37, boolean r38) {
            /*
                Method dump skipped, instructions count: 344
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.tablayout.MallCategoryTabLayout.ViewHolder.i2(com.bytedance.android.shopping.api.mall.model.MallCategoryTab, boolean, boolean):void");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ViewHolder(C0NPW tabItemView, Function2<? super Integer, ? super MallCategoryTab, Unit> onClickListener, Function2<? super String, ? super Integer, Unit> onShowCallback, Function0<Boolean> enableBottomLineShow, C0NPS c0nps, C592990N7m c592990N7m, Set<String> set, Map<String, C593050N7s> map, Map<String, Boolean> map2, Set<String> realShowLottieTabSet) {
            super(tabItemView);
            Intrinsics.checkNotNullParameter(tabItemView, "tabItemView");
            Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
            Intrinsics.checkNotNullParameter(onShowCallback, "onShowCallback");
            Intrinsics.checkNotNullParameter(enableBottomLineShow, "enableBottomLineShow");
            Intrinsics.checkNotNullParameter(realShowLottieTabSet, "realShowLottieTabSet");
            this.a = tabItemView;
            this.b = onClickListener;
            this.c = onShowCallback;
            this.d = enableBottomLineShow;
            this.e = c0nps;
            this.f = c592990N7m;
            this.g = set;
            this.h = map;
            this.i = map2;
            this.j = realShowLottieTabSet;
        }
    }

    public final void setEnteredTabSet(Set<String> set) {
        this.d = set;
    }

    public final void setTabAnimationController(C592990N7m c592990N7m) {
        this.h = c592990N7m;
    }

    public final void setTabBenefitShowListener(C0NPS c0nps) {
        this.g = c0nps;
    }

    public final void setTabClickListener(Function1<? super String, Unit> function1) {
        this.n = function1;
    }

    public final void setTabNodeMap(Map<String, C593050N7s> map) {
        this.e = map;
    }

    public final void setTabRedBadgeShowMap(Map<String, Boolean> map) {
        this.f = map;
    }

    public final void setEntranceViewVisibility(int i) {
        getEntranceView().setVisibility(i);
    }

    public final void setOnItemShowListener(Function2<? super String, ? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.o = listener;
    }

    public static final class TabLayoutManager extends LinearLayoutManager {
        public Function0<Unit> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TabLayoutManager(Context context) {
            super(context, 0, false);
            Intrinsics.checkNotNullParameter(context, "context");
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final void onLayoutCompleted(RecyclerView.State state) {
            super.onLayoutCompleted(state);
            Function0<Unit> function0 = this.a;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public final void LJI(TabUIConfig tabUIConfig) {
        Intrinsics.checkNotNullParameter(tabUIConfig, "tabUIConfig");
        this.c = tabUIConfig;
        C0NPG adapter = getAdapter();
        adapter.getClass();
        adapter.l = tabUIConfig;
    }

    public final void setRightEntranceClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getEntranceView(), new ACListenerS40S0100000_2(listener, 1644));
    }

    public final void LIZLLL(boolean z) {
        int i;
        this.b = z;
        getAdapter().k = z;
        if (this.b) {
            i = R.drawable.__res_0x7f081235;
        } else {
            i = R.drawable.__res_0x7f081236;
        }
        getImgEntranceView().setImageDrawable(VectorDrawableCompat.create(getResources(), i, null));
        getAdapter().notifyDataSetChanged();
        TimonTransmit.android_view_View_post(getRecyclerView(), new Runnable() { // from class: X.0NPN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getRecyclerView().LJIJJLI(true);
            }
        });
    }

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.cat1.tab14.mal22", "com_ss_android_ugc_aweme_commerce_sdk_mall_categotytab_tablayout_MallCategoryTabLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setRightMargin(int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        getRecyclerView().setRightTransparentWidth(i);
        ViewGroup.LayoutParams layoutParams = getRecyclerView().getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginEnd(i);
            }
        } else {
            marginLayoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getRecyclerView(), marginLayoutParams);
        getRecyclerView().setHorizontalFadingEdgeEnabled(true);
    }

    public final void LIZ(final int i) {
        final LinearLayoutManager linearLayoutManager;
        try {
            RecyclerView.LayoutManager layoutManager = getRecyclerView().getLayoutManager();
            if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null && getAdapter().getItemCount() > i) {
                int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                if (getAdapter().LJJIII(i) && getRecyclerView().b != null) {
                    getRecyclerView().scrollToPosition(i);
                    return;
                }
                if (i >= iFindFirstVisibleItemPosition && i <= iFindLastVisibleItemPosition) {
                    final Context context = getRecyclerView().getContext();
                    LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: X.0NwK
                        @Override // androidx.recyclerview.widget.LinearSmoothScroller
                        public final int getHorizontalSnapPreference() {
                            return -1;
                        }

                        @Override // androidx.recyclerview.widget.LinearSmoothScroller
                        public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                            Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
                            return 100.0f / displayMetrics.densityDpi;
                        }

                        @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
                        public final void onTargetFound(View targetView, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
                            int iRoundToInt;
                            Intrinsics.checkNotNullParameter(targetView, "targetView");
                            Intrinsics.checkNotNullParameter(state, "state");
                            Intrinsics.checkNotNullParameter(action, "action");
                            float end = OrientationHelper.createHorizontalHelper(linearLayoutManager).getEnd() / 2;
                            if (this.getEntranceView().getVisibility() == 0) {
                                end += MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 18, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            }
                            if (this.q) {
                                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            } else {
                                iRoundToInt = 0;
                            }
                            int decoratedStart = (int) (end - ((r5.getDecoratedStart(targetView) + (targetView.getMeasuredWidth() / 2)) + iRoundToInt));
                            int iCalculateTimeForDeceleration = calculateTimeForDeceleration(Math.abs(decoratedStart));
                            if (iCalculateTimeForDeceleration > 0) {
                                action.update(-decoratedStart, 0, iCalculateTimeForDeceleration, this.mDecelerateInterpolator);
                            }
                        }
                    };
                    linearSmoothScroller.setTargetPosition(i);
                    linearLayoutManager.startSmoothScroll(linearSmoothScroller);
                    return;
                }
                getRecyclerView().scrollToPosition(i);
                TimonTransmit.android_view_View_post(getRecyclerView(), new Runnable() { // from class: X.0NPQ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.LIZ(i);
                    }
                });
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.cat1.tab14.mal22", "hrec8vautscr1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void setSelectedTabId(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (!Intrinsics.areEqual(this.r, tabId)) {
            List<MallCategoryTab> list = getAdapter().f1838m;
            int i = 0;
            if ((list instanceof Collection) && list.isEmpty()) {
                return;
            }
            Iterator<MallCategoryTab> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next().getTabId(), tabId)) {
                    this.r = tabId;
                    C0NPG adapter = getAdapter();
                    adapter.getClass();
                    adapter.o = tabId;
                    getAdapter().notifyDataSetChanged();
                    Iterator it2 = ((ArrayList) getAdapter().f1838m).iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        if (Intrinsics.areEqual(((MallCategoryTab) it2.next()).getTabId(), tabId)) {
                            if (i >= 3) {
                                return;
                            }
                        } else {
                            i++;
                        }
                    }
                    TimonTransmit.android_view_View_post(getRecyclerView(), new Runnable() { // from class: X.0NPO
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.getRecyclerView().LJIJJLI(false);
                        }
                    });
                    return;
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v25, types: [X.0NPR] */
    public MallCategoryTabLayout(Context context) {
        boolean zLIZIZ;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = false;
        this.a = context;
        FrameLayout.inflate(context, R.layout.__res_0x7f0d077c, this);
        C0N68 c0n68LIZJ = C585360Mqp.LIZJ();
        MallHomeFragment mallHomeFragmentUI = c0n68LIZJ != null ? c0n68LIZJ.uI() : null;
        if ((mallHomeFragmentUI instanceof MallHomeFragment) && mallHomeFragmentUI != null) {
            zLIZIZ = mallHomeFragmentUI.isDarkMode();
        } else {
            C0NIQ.LIZ.getClass();
            zLIZIZ = C0NIQ.LIZIZ();
        }
        this.b = zLIZIZ;
        this.c = (TabUIConfig) ViewConfigHelper.LIZ.getValue();
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 887));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 885));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 886));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 889));
        this.f9099m = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 888));
        this.p = new ArrayList();
        HybridAppInfoService.INSTANCE.getClass();
        if (HybridAppInfoService.LJIIJJI()) {
            ILegouMallBizApi.LIZ.getClass();
            C592910N7e.LIZ().LJIIJ();
        } else {
            z = true;
        }
        this.q = z;
        this.f9100t = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 884));
        this.u = new Object() { // from class: X.0NPR
        };
    }

    public final void LIZIZ(List<MallCategoryTab> tabList) {
        int i;
        Intrinsics.checkNotNullParameter(tabList, "tabList");
        ViewGroup.LayoutParams layoutParams = getTabListContainer().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.height = ViewConfigHelper.LIZIZ().LJ;
        layoutParams2.topMargin = ViewConfigHelper.LIZIZ().LJFF;
        layoutParams2.bottomMargin = ViewConfigHelper.LIZIZ().LJI;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getTabListContainer(), layoutParams2);
        ((ArrayList) getAdapter().f1838m).addAll(tabList);
        getRecyclerView().setAdapter(getAdapter());
        getRecyclerView().setStick(this.q);
        StickyRecyclerView recyclerView = getRecyclerView();
        TabLayoutManager tabLayoutManager = new TabLayoutManager(this.a);
        tabLayoutManager.a = new ALambdaS539S0200000_14(tabLayoutManager, this, 155);
        recyclerView.setLayoutManager(tabLayoutManager);
        getRecyclerView().addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0NPF
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view, parent, state);
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                MallCategoryTabLayout mallCategoryTabLayout = this.a;
                if (mallCategoryTabLayout.q) {
                    if (childAdapterPosition == ((ArrayList) mallCategoryTabLayout.p).size() - 1) {
                        outRect.right = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.a.c.getMarginLeft(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                } else {
                    if (childAdapterPosition == 0) {
                        outRect.left = ViewConfigHelper.LIZIZ().LJIILL;
                    }
                    outRect.right = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            }
        });
        getRecyclerView().addOnScrollListener(new ASListenerS0S0100000_2(1));
        if (this.b) {
            i = R.drawable.__res_0x7f081235;
        } else {
            i = R.drawable.__res_0x7f081236;
        }
        getImgEntranceView().setImageDrawable(VectorDrawableCompat.create(getResources(), i, null));
    }

    public final void setTabList(List<MallCategoryTab> tabList) {
        String title;
        ViewHolder viewHolder;
        Intrinsics.checkNotNullParameter(tabList, "tabList");
        Iterator<Integer> it = getAdapter().p.iterator();
        while (true) {
            title = null;
            if (!it.hasNext()) {
                break;
            }
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = getRecyclerView().findViewHolderForAdapterPosition(it.next().intValue());
            if (viewHolderFindViewHolderForAdapterPosition != null && (viewHolderFindViewHolderForAdapterPosition instanceof ViewHolder) && (viewHolder = (ViewHolder) viewHolderFindViewHolderForAdapterPosition) != null) {
                C0NPW c0npw = viewHolder.a;
                AnimatedDrawable2 animatedDrawable2 = c0npw.b;
                if (animatedDrawable2 != null) {
                    animatedDrawable2.stop();
                }
                c0npw.a.set(false);
            }
        }
        getAdapter().p.clear();
        ((ArrayList) getAdapter().f1838m).clear();
        ((ArrayList) this.p).clear();
        v.clear();
        ((ArrayList) getAdapter().f1838m).addAll(tabList);
        ((ArrayList) this.p).addAll(tabList);
        if (!((ArrayList) this.p).isEmpty()) {
            List<MallCategoryTab> list = this.p;
            ArrayList arrayList = new ArrayList();
            Iterator it2 = ((ArrayList) list).iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                if (Intrinsics.areEqual(((MallCategoryTab) next).getTabId(), CategoryTabId.HOME.getId())) {
                    arrayList.add(next);
                }
            }
            MallCategoryTab mallCategoryTab = (MallCategoryTab) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
            if (mallCategoryTab != null) {
                MallCategoryTab mallCategoryTab2 = this.s;
                if (mallCategoryTab2 != null) {
                    title = mallCategoryTab2.getTitle();
                }
                if (!C1020003s3.LIZ(title, mallCategoryTab.getTitle())) {
                    getRecyclerView().LJIJJLI(true);
                    this.s = mallCategoryTab;
                }
            }
        }
        getAdapter().notifyDataSetChanged();
        TimonTransmit.android_view_View_post(getRecyclerView(), new Runnable() { // from class: X.0NPP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getRecyclerView().LJIJJLI(true);
            }
        });
    }

    public static final View LJFF(int i, MallCategoryTabLayout mallCategoryTabLayout) {
        if (mallCategoryTabLayout.getAdapter().LJJIII(i) && mallCategoryTabLayout.getRecyclerView().b != null) {
            return mallCategoryTabLayout.getRecyclerView().getCurrentStickyingView();
        }
        RecyclerView.LayoutManager layoutManager = mallCategoryTabLayout.getRecyclerView().getLayoutManager();
        if (layoutManager != null) {
            return layoutManager.findViewByPosition(i);
        }
        return null;
    }

    public final void LJ(float f, int i) {
        int i2;
        boolean z;
        C0NPW c0npw;
        View viewM13getBottomLine;
        boolean z2;
        C0NPW c0npw2;
        View viewFindViewByPosition;
        float f2;
        float f3;
        FrameLayout.LayoutParams layoutParams;
        C0NPG adapter = getAdapter();
        Iterator it = ((ArrayList) adapter.f1838m).iterator();
        int i3 = 0;
        while (true) {
            i2 = -1;
            if (it.hasNext()) {
                if (Intrinsics.areEqual(((MallCategoryTab) it.next()).getTabId(), adapter.o)) {
                    break;
                } else {
                    i3++;
                }
            } else {
                i3 = -1;
                break;
            }
        }
        if (i == i3) {
            z = true;
        } else {
            if (i != i3 - 1) {
                return;
            }
            z = false;
            i = i3;
        }
        if (i >= 0) {
            if (i == 0 && !z) {
                return;
            }
            View curTabView = LJFF(i, this);
            if (!(curTabView instanceof C0NPW) || (c0npw = (C0NPW) curTabView) == null || (viewM13getBottomLine = c0npw.m13getBottomLine()) == null) {
                return;
            }
            if (z) {
                i2 = 1;
            }
            int i4 = i2 + i;
            if (i4 < 0 || i4 > ((ArrayList) getAdapter().f1838m).size()) {
                return;
            }
            if (f == 0.0f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                if (!getTabIndicatorManager().LJ) {
                    MallCategoryTab mallCategoryTab = (MallCategoryTab) CollectionsKt___CollectionsKt.getOrNull(getAdapter().f1838m, i);
                    if (mallCategoryTab != null) {
                        C0NPH tabIndicatorManager = getTabIndicatorManager();
                        boolean z3 = this.b;
                        tabIndicatorManager.getClass();
                        Intrinsics.checkNotNullParameter(curTabView, "currentTabView");
                        Log.INSTANCE.d("lzw111", "tabIndicatorManager init");
                        tabIndicatorManager.LIZIZ(mallCategoryTab, z3);
                        tabIndicatorManager.LIZ.setX(tabIndicatorManager.LIZ(curTabView));
                        ViewGroup.LayoutParams layoutParams2 = tabIndicatorManager.LIZ.getLayoutParams();
                        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                            layoutParams.gravity = 80;
                            HybridAppInfoService.INSTANCE.getClass();
                            if (HybridAppInfoService.LJIIJJI()) {
                                layoutParams.setMargins(0, 0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(tabIndicatorManager.LIZ, layoutParams);
                        }
                        ValueAnimator valueAnimator = tabIndicatorManager.LIZJ;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        tabIndicatorManager.LIZ.setAlpha(1.0f);
                        tabIndicatorManager.LIZ.setVisibility(0);
                        tabIndicatorManager.LJ = true;
                    }
                    getTabIndicatorManager().getClass();
                    getTabIndicatorManager().getClass();
                    viewM13getBottomLine.setVisibility(8);
                }
            } else {
                View viewLJFF = LJFF(i3, this);
                if ((viewLJFF instanceof C0NPW) && (c0npw2 = (C0NPW) viewLJFF) != null) {
                    View viewM13getBottomLine2 = c0npw2.m13getBottomLine();
                    if (viewM13getBottomLine2 != null) {
                        viewM13getBottomLine2.setVisibility(0);
                    }
                    TimonTransmit.android_view_View_post(c0npw2, new Runnable() { // from class: X.0NPK
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C0NPH tabIndicatorManager2 = this.a.getTabIndicatorManager();
                            tabIndicatorManager2.getClass();
                            Log log = Log.INSTANCE;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(" hide tabIndicator indicator.x = ");
                            sb.append(tabIndicatorManager2.LIZ.getX());
                            log.d("lzw333", StringBuilderCache.release(sb));
                            if (tabIndicatorManager2.LJ) {
                                tabIndicatorManager2.LJ = false;
                                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                                tabIndicatorManager2.LIZJ = valueAnimatorOfFloat;
                                if (valueAnimatorOfFloat != null) {
                                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS199S0100000_14(tabIndicatorManager2, 26));
                                }
                                ValueAnimator valueAnimator2 = tabIndicatorManager2.LIZJ;
                                if (valueAnimator2 != null) {
                                    C902903Ya.LIZ(valueAnimator2, new ALambdaS898S0100000_14(tabIndicatorManager2, 555));
                                }
                                ValueAnimator valueAnimator3 = tabIndicatorManager2.LIZJ;
                                if (valueAnimator3 != null) {
                                    valueAnimator3.setDuration(50L);
                                }
                                ValueAnimator valueAnimator4 = tabIndicatorManager2.LIZJ;
                                if (valueAnimator4 != null) {
                                    valueAnimator4.start();
                                }
                            }
                        }
                    });
                }
            }
            RecyclerView.LayoutManager layoutManager = getRecyclerView().getLayoutManager();
            if (layoutManager == null || (viewFindViewByPosition = layoutManager.findViewByPosition(i4)) == null) {
                return;
            }
            if (z) {
                f2 = f;
            } else {
                f2 = 1.0f - f;
            }
            if (f2 >= 0.5f) {
                MallCategoryTab mallCategoryTab2 = (MallCategoryTab) CollectionsKt___CollectionsKt.getOrNull(getAdapter().f1838m, i4);
                if (mallCategoryTab2 != null) {
                    getTabIndicatorManager().LIZIZ(mallCategoryTab2, this.b);
                }
            } else {
                MallCategoryTab mallCategoryTab3 = (MallCategoryTab) CollectionsKt___CollectionsKt.getOrNull(getAdapter().f1838m, i);
                if (mallCategoryTab3 != null) {
                    getTabIndicatorManager().LIZIZ(mallCategoryTab3, this.b);
                }
            }
            C0NPH tabIndicatorManager2 = getTabIndicatorManager();
            tabIndicatorManager2.getClass();
            Intrinsics.checkNotNullParameter(curTabView, "curTabView");
            Log log = Log.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isNext：");
            sb.append(z);
            sb.append(" positionOffset: ");
            sb.append(f);
            log.d("lzw111", StringBuilderCache.release(sb));
            float fLIZ = tabIndicatorManager2.LIZ(curTabView);
            float fLIZ2 = tabIndicatorManager2.LIZ(viewFindViewByPosition);
            if (z) {
                f3 = f;
            } else {
                f3 = 1.0f - f;
            }
            tabIndicatorManager2.LIZ.setX(fLIZ + ((fLIZ2 - fLIZ) * f3));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" indicator.x = ");
            sb2.append(tabIndicatorManager2.LIZ.getX());
            sb2.append(" translationX = ");
            sb2.append(tabIndicatorManager2.LIZ.getTranslationX());
            log.d("lzw111", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" move indicator.x = ");
            sb3.append(tabIndicatorManager2.LIZ.getX());
            sb3.append(" curTabView:");
            sb3.append(curTabView.getX());
            sb3.append(" nextTabView:");
            sb3.append(viewFindViewByPosition.getX());
            sb3.append(" offset: ");
            sb3.append(f);
            log.d("lzw333", StringBuilderCache.release(sb3));
        }
    }
}
