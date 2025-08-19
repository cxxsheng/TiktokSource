package com.ss.android.ugc.aweme.xsearch.searchlist;

import X.C0Y11;
import X.C0YD0;
import X.C0YDK;
import X.C0YSS;
import X.C0YYK;
import X.C1102804Cx;
import X.C1181120gjT;
import X.C1220080hkJ;
import X.C21629419e5;
import X.C873440Y8d;
import X.C875950YHu;
import X.C876030YIc;
import X.C878160YQh;
import X.C887320Ykh;
import X.InterfaceC2290431EeE;
import X.InterfaceC2290761Eel;
import X.InterfaceC2290771Eem;
import X.InterfaceC2290781Een;
import X.InterfaceC872300Y3t;
import X.InterfaceC873680Y9b;
import X.RunnableC2290931Ef2;
import android.app.Activity;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.behavior.LynxContext;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.discover.absettings.SearchHotSpotThreeTabAB;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBackGestureOptimize;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBackGestureOptimizeConfig;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.xsearch.abtest.FixSearchHorizontalCardAnchor;
import com.ss.android.ugc.aweme.xsearch.searchlist.ILynxSearchList;
import com.ss.android.ugc.aweme.xsearch.searchlist.SearchListData;
import com.ss.android.ugc.aweme.xsearch.searchlist.SearchListPlayManager;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class SearchListPlayManager implements InterfaceC2290761Eel, InterfaceC2290771Eem, InterfaceC873680Y9b, a0.c, View.OnAttachStateChangeListener, InterfaceC2290781Een, InterfaceC2290431EeE, RecyclerView.OnChildAttachStateChangeListener {
    public final SearchListData a;
    public final XSearchList b;
    public boolean c;
    public a0 d;
    public InterfaceC872300Y3t e;
    public C0Y11 f;
    public final Lazy g;
    public final Lazy h;
    public boolean i;
    public int j;

    @Override // X.InterfaceC873680Y9b
    public final void LLIFFJFJJ() {
    }

    @Override // X.InterfaceC873680Y9b
    public final String M1() {
        return "defaultString";
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
    public final void onChildViewDetachedFromWindow(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // X.InterfaceC2290431EeE
    public final void destroy() {
        EventBusWrapper.unregister(this);
    }

    public final SearchListChildPlayManager LJFF() {
        return (SearchListChildPlayManager) this.h.getValue();
    }

    @Override // X.InterfaceC873680Y9b
    public final View LJJLIIIJLLLLLLLZ() {
        C1181120gjT.LIZLLL("SearchListPlayManager", "container()");
        return LJFF().LJJLIIIJLLLLLLLZ();
    }

    @Override // X.InterfaceC2290771Eem
    public final void LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onIsAutoPlayChange(");
        sb.append(true);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListPlayManager", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC873680Y9b
    public final void releaseMedia() {
        C1181120gjT.LIZLLL("SearchListPlayManager", "releaseMedia()");
        if (this.a.LJIJJLI) {
            this.c = false;
        }
        LJFF().releaseMedia();
        C0Y11 c0y11 = this.f;
        if (c0y11 != null) {
            c0y11.jb();
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [android.view.View] */
    public final void LIZLLL() {
        View view;
        C1181120gjT.LIZLLL("SearchListPlayManager", "attachAutoPlay()");
        Object parent = this.b.getView().getParent();
        if ((parent instanceof View) && (view = (View) parent) != null) {
            C0YSS c0yssLIZ = C1220080hkJ.LIZ(view);
            LJII(c0yssLIZ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("attach auto play ");
            sb.append(c0yssLIZ);
            C1181120gjT.LIZLLL("SearchListPlayManager", StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJIIIIZZ() {
        C875950YHu c875950YHu;
        C1181120gjT.LIZLLL("SearchListPlayManager", "contextPause()");
        if (this.a.LJIJJLI) {
            this.c = false;
        }
        LJFF().LJIIIIZZ();
        C0Y11 c0y11 = this.f;
        if (c0y11 != null) {
            c0y11.jb();
        }
        C0YD0 c0yd0 = this.a.LIZ;
        if (c0yd0 != null && (c875950YHu = c0yd0.LJIIJJI) != null) {
            c875950YHu.setScene("pause");
            c875950YHu.LIZJ();
            c875950YHu.LIZLLL();
        }
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJIIIZ() {
        C875950YHu c875950YHu;
        C1181120gjT.LIZLLL("SearchListPlayManager", "pauseMedia()");
        if (this.a.LJIJJLI) {
            this.c = false;
        }
        LJFF().LJIIIZ();
        C0Y11 c0y11 = this.f;
        if (c0y11 != null) {
            c0y11.jb();
        }
        C0YD0 c0yd0 = this.a.LIZ;
        if (c0yd0 != null && (c875950YHu = c0yd0.LJIIJJI) != null) {
            c875950YHu.setScene("pause");
            c875950YHu.LIZJ();
            c875950YHu.LIZLLL();
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View] */
    @Override // X.InterfaceC873680Y9b
    public final void LJJLI() {
        C1181120gjT.LIZLLL("SearchListPlayManager", "contextResume()");
        LJFF().LJJLI();
        final int i = this.j;
        if (i >= 0) {
            this.j = -1;
            TimonTransmit.android_view_View_post(this.b.getView(), new Runnable() { // from class: X.1Ef5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJI(i);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.a0.c
    public final boolean LJJZZI() {
        boolean z;
        if (this.a.LJIJJLI && this.c) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableListeningScroll(): ");
        sb.append(z);
        C1181120gjT.LIZLLL("SearchListPlayManager", StringBuilderCache.release(sb));
        return z;
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLIIIJLJLI() {
        C0Y11 c0y11;
        C1181120gjT.LIZLLL("SearchListPlayManager", "playMedia()");
        this.c = true;
        SearchListData searchListData = this.a;
        if (!searchListData.LJIJ) {
            return;
        }
        if (searchListData.LJIJJLI) {
            this.c = true;
        }
        SearchMediaCenter searchMediaCenter = SearchMediaCenter.LIZ;
        SearchMediaCenter.LIZLLL(this);
        LJFF().LJJLIIIJLJLI();
        C0YD0 c0yd0 = this.a.LIZ;
        if (c0yd0 != null) {
            List<Aweme> awemeList = c0yd0.LIZ.getAwemeList();
            if (awemeList != null && awemeList.size() > 0 && (c0y11 = this.f) != null) {
                c0y11.IU(awemeList.get(0));
            }
            C875950YHu c875950YHu = c0yd0.LJIIJJI;
            if (c875950YHu != null) {
                c875950YHu.LIZ();
                c875950YHu.onFirstFrame();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [android.view.View] */
    @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
    public final void onChildViewAttachedToWindow(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.i) {
            this.i = false;
            AsyncStackHandler.postAtFrontOfQueue(this.b.getView().getHandler(), new Runnable() { // from class: X.1EeN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SearchListPlayManager searchListPlayManager = this.a;
                    searchListPlayManager.LJI(searchListPlayManager.a.LJJIJIIJI);
                }
            });
        }
    }

    @Override // X.InterfaceC2290761Eel
    public final void LIZIZ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActiveChange(");
        sb.append(z);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListPlayManager", StringBuilderCache.release(sb));
        if (z && this.a.LJJIFFI) {
            LIZLLL();
            C1181120gjT.LIZLLL("SearchListPlayManager", "tryAutoPlay()");
            ThreadUtils.runOnUiThread(new RunnableC2290931Ef2(this));
        } else {
            C1181120gjT.LIZLLL("SearchListPlayManager", "detachAutoPlay()");
            LJII(null);
        }
    }

    public final void LJII(C0YSS c0yss) {
        a0 a0Var;
        InterfaceC872300Y3t interfaceC872300Y3t;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateAutoBean(");
        sb.append(c0yss);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListPlayManager", StringBuilderCache.release(sb));
        LJIIIZ();
        C0Y11 c0y11 = null;
        if (c0yss != null) {
            a0Var = c0yss.LIZ;
        } else {
            a0Var = null;
        }
        this.d = a0Var;
        if (c0yss != null) {
            interfaceC872300Y3t = c0yss.LIZIZ;
        } else {
            interfaceC872300Y3t = null;
        }
        this.e = interfaceC872300Y3t;
        if (c0yss != null) {
            c0y11 = c0yss.LIZJ;
        }
        this.f = c0y11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC2290781Een
    public final void LIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSessionIdChange(");
        sb.append(i);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListPlayManager", StringBuilderCache.release(sb));
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(i);
        if (c0yd0LIZIZ != null) {
            c0yd0LIZIZ.LJ = new WeakReference<>(this.b.getView());
            c0yd0LIZIZ.LJIIIZ(new WeakReference<>(this));
            this.a.LIZ = c0yd0LIZIZ;
            if (SettingsManager.getInstance().getIntValue("search_mix_feed_anchor", 1) == 1) {
                int i2 = c0yd0LIZIZ.LJIIL;
                List<Aweme> awemeList = c0yd0LIZIZ.LIZ.getAwemeList();
                Intrinsics.checkNotNullExpressionValue(awemeList, "getAwemeList(...)");
                Iterator<T> it = awemeList.iterator();
                while (it.hasNext()) {
                    ((Aweme) it.next()).setSearchPosition(i2);
                }
            }
        }
        C1181120gjT.LIZLLL("SearchListPlayManager", "reBindData()");
        ((RecyclerView) this.b.getView()).scrollToPosition(0);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewDetachedFromWindow(");
        sb.append(v);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListPlayManager", StringBuilderCache.release(sb));
        a0 a0Var = this.d;
        if (a0Var != null) {
            a0Var.LJIJJ((ScrollStateObserver) this.g.getValue());
        }
        SearchMediaCenter.LIZ.LJIJ(this);
        if (this.a.LJIJJLI) {
            releaseMedia();
        }
        LJFF().onViewDetachedFromWindow(v);
        C1181120gjT.LIZLLL("SearchListPlayManager", "detachAutoPlay()");
        LJII(null);
        this.i = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v30, types: [android.view.View] */
    public final void LJI(int i) {
        int iRoundToInt;
        int iRoundToInt2;
        int measuredWidth;
        LinearLayoutManager linearLayoutManager;
        Float preferItemWidth;
        int i2 = 0;
        if (i == 0) {
            RecyclerView.LayoutManager layoutManager = ((RecyclerView) this.b.getView()).getLayoutManager();
            if ((layoutManager instanceof LinearLayoutManager) && layoutManager != null) {
                layoutManager.scrollToPosition(0);
                return;
            }
            return;
        }
        ILynxSearchList.HorizontalStyle horizontalStyle = this.a.LIZLLL;
        if (horizontalStyle != null) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, horizontalStyle.getItemSpace(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iRoundToInt = 0;
        }
        ILynxSearchList.HorizontalStyle horizontalStyle2 = this.a.LIZLLL;
        if (horizontalStyle2 != null && (preferItemWidth = horizontalStyle2.getPreferItemWidth()) != null) {
            iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, preferItemWidth.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iRoundToInt2 = 0;
        }
        ILynxSearchList.HorizontalStyle horizontalStyle3 = this.a.LIZLLL;
        if (horizontalStyle3 != null) {
            MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, horizontalStyle3.getLeftMargin(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.a.LJIILL, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        String str = this.a.LJIILIIL;
        int iHashCode = str.hashCode();
        if (iHashCode != -1364013995) {
            if (iHashCode != 3317767) {
                if (iHashCode == 108511772 && str.equals("right")) {
                    measuredWidth = (this.b.getView().getMeasuredWidth() - iRoundToInt3) - iRoundToInt2;
                    i2 = measuredWidth - iRoundToInt;
                }
            } else if (str.equals("left")) {
                i2 = iRoundToInt3 - iRoundToInt;
            }
        } else if (str.equals("center")) {
            measuredWidth = (this.b.getView().getMeasuredWidth() - iRoundToInt2) / 2;
            i2 = measuredWidth - iRoundToInt;
        }
        RecyclerView.LayoutManager layoutManager2 = ((RecyclerView) this.b.getView()).getLayoutManager();
        if ((layoutManager2 instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager2) != null) {
            linearLayoutManager.scrollToPositionWithOffset(i, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewAttachedToWindow(");
        sb.append(v);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListPlayManager", StringBuilderCache.release(sb));
        SearchListData searchListData = this.a;
        if (searchListData.LJJIJIIJI == 0) {
            ((RecyclerView) this.b.getView()).scrollToPosition(0);
            this.i = false;
        } else if (searchListData.LJJIJL && ((ViewGroup) this.b.getView()).getChildCount() <= 0) {
            this.a.LJIIIZ = this;
            this.i = true;
        } else {
            LJI(this.a.LJJIJIIJI);
            this.i = false;
        }
        if (this.a.LJIJ) {
            LIZLLL();
        }
        a0 a0Var = this.d;
        if (a0Var != null) {
            a0Var.LJIJI((ScrollStateObserver) this.g.getValue());
        }
        SearchMediaCenter.LIZ.LJIILJJIL(this);
        a0 a0Var2 = this.d;
        if (a0Var2 != null) {
            a0Var2.LJII();
        }
        LJFF().onViewAttachedToWindow(v);
        C1181120gjT.LIZLLL("SearchListPlayManager", "tryAutoPlay()");
        ThreadUtils.runOnUiThread(new RunnableC2290931Ef2(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [android.view.View, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v41, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v8, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v5, types: [android.view.View] */
    @Subscribe
    public final void onVideoEvent(C21629419e5 event) {
        String str;
        Aweme aweme;
        int iLJ;
        int itemCount;
        LinearLayoutManager linearLayoutManager;
        float leftMargin;
        ComponentActivity componentActivity;
        Integer value;
        C0YD0 c0yd0;
        DynamicPatch dynamicPatch;
        List<Aweme> awemeList;
        Intrinsics.checkNotNullParameter(event, "event");
        ?? view = this.b.getView();
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        C0YD0 c0yd02 = this.a.LIZ;
        if (c0yd02 != null) {
            str = c0yd02.LJIILL;
        } else {
            str = null;
        }
        if (!C0YYK.LIZ(view, str)) {
            return;
        }
        if (!ViewCompat.isAttachedToWindow(this.b.getView())) {
            if (C873440Y8d.LIZ) {
                ActivityUtil activityUtilActivity = AhaUtil.Companion.activity();
                LynxContext lynxContext = this.b.getLynxContext();
                Intrinsics.checkNotNullExpressionValue(lynxContext, "getLynxContext(...)");
                Activity activityByContext = activityUtilActivity.getActivityByContext(lynxContext);
                if ((activityByContext == null || activityByContext.hashCode() != event.LJIJJ) && event.LJIJJ != -1) {
                    return;
                }
            } else {
                return;
            }
        }
        if (event.LIZ != 21 || !event.LJIIJ) {
            return;
        }
        if (LJJLIIIJLLLLLLLZ() != null) {
            C878160YQh.LIZ.LIZ(null);
        }
        Object obj = event.LIZIZ;
        if ((obj instanceof Aweme) && (aweme = (Aweme) obj) != null) {
            if (!((Boolean) FixSearchHorizontalCardAnchor.LIZ.getValue()).booleanValue() || !event.LJIILLIIL || ((c0yd0 = this.a.LIZ) != null && (dynamicPatch = c0yd0.LIZ) != null && (awemeList = dynamicPatch.getAwemeList()) != null && awemeList.contains(aweme))) {
                ActivityUtil activityUtilActivity2 = AhaUtil.Companion.activity();
                LynxContext lynxContext2 = this.b.getLynxContext();
                Intrinsics.checkNotNullExpressionValue(lynxContext2, "getLynxContext(...)");
                Activity activityByContext2 = activityUtilActivity2.getActivityByContext(lynxContext2);
                if ((activityByContext2 instanceof FragmentActivity) && (componentActivity = (ComponentActivity) activityByContext2) != null && SearchHotSpotThreeTabAB.LIZ() && event.LIZ == 21 && (value = ((C887320Ykh) new ViewModelProvider(componentActivity).get(C887320Ykh.class)).a.getValue()) != null && value.intValue() == 1) {
                    return;
                }
                SearchBackGestureOptimizeConfig searchBackGestureOptimizeConfig = SearchBackGestureOptimize.LIZ;
                ?? view2 = this.b.getView();
                Intrinsics.checkNotNullExpressionValue(view2, "getView(...)");
                if ((SearchBackGestureOptimize.LJ(C0YDK.LIZ(view2)) && event.LJIIZILJ) || (iLJ = LJ(aweme, event)) < 0) {
                    return;
                }
                RecyclerView.Adapter adapter = ((RecyclerView) this.b.getView()).getAdapter();
                if (adapter != null) {
                    itemCount = adapter.getItemCount();
                } else {
                    itemCount = UserPublishActiveness.INVALID_VALUE;
                }
                final int iMin = Math.min(iLJ, itemCount - 1);
                if (this.a.LJJIJIIJIL) {
                    Lifecycle.State currentLifeCycleState = this.b.getCurrentLifeCycleState();
                    if (currentLifeCycleState != null && currentLifeCycleState != Lifecycle.State.RESUMED) {
                        this.j = iMin;
                    }
                    TimonTransmit.android_view_View_post(this.b.getView(), new Runnable() { // from class: X.1EeJ
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Integer numValueOf;
                            int iRoundToInt;
                            Float preferItemWidth;
                            this.a.LJI(iMin);
                            SearchListData searchListData = this.a.a;
                            if (searchListData.LJJIJIL) {
                                ILynxSearchList.HorizontalStyle horizontalStyle = searchListData.LIZLLL;
                                if (horizontalStyle != null && (preferItemWidth = horizontalStyle.getPreferItemWidth()) != null) {
                                    numValueOf = Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, preferItemWidth.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                } else {
                                    numValueOf = null;
                                }
                                ILynxSearchList.HorizontalStyle horizontalStyle2 = this.a.a.LIZLLL;
                                if (horizontalStyle2 != null) {
                                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, horizontalStyle2.getItemSpace(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                } else {
                                    iRoundToInt = 0;
                                }
                                if (numValueOf != null) {
                                    SearchListPlayManager searchListPlayManager = this.a;
                                    int i = iMin;
                                    numValueOf.intValue();
                                    C617840O5b c617840O5b = searchListPlayManager.a.LJIJJ;
                                    if (c617840O5b != null) {
                                        c617840O5b.onEvent("scroll", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("scrollLeft", Integer.valueOf((numValueOf.intValue() + iRoundToInt) * i))), null);
                                    }
                                }
                            }
                        }
                    });
                    return;
                }
                RecyclerView.LayoutManager layoutManager = ((RecyclerView) this.b.getView()).getLayoutManager();
                if (!(layoutManager instanceof LinearLayoutManager) || (linearLayoutManager = (LinearLayoutManager) layoutManager) == null) {
                    return;
                }
                Context context = this.b.getView().getContext();
                ILynxSearchList.HorizontalStyle horizontalStyle = this.a.LIZLLL;
                if (horizontalStyle != null) {
                    leftMargin = horizontalStyle.getLeftMargin();
                } else {
                    leftMargin = 0.0f;
                }
                linearLayoutManager.scrollToPositionWithOffset(iMin, C1102804Cx.LIZ(context, leftMargin));
            }
        }
    }

    public SearchListPlayManager(SearchListData searchListData, XSearchList xSearchList) {
        Intrinsics.checkNotNullParameter(searchListData, "searchListData");
        Intrinsics.checkNotNullParameter(xSearchList, "xSearchList");
        this.a = searchListData;
        this.b = xSearchList;
        this.c = !searchListData.LJIJJLI;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 254));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 253));
        this.j = -1;
        C1181120gjT.LIZLLL("SearchListPlayManager", "init()");
        xSearchList.setSearchListPlayManager(this);
        searchListData.LJIJI = this;
        searchListData.LJIL = this;
        searchListData.LJJII = this;
        searchListData.LJIIIIZZ = this;
        EventBusWrapper.register(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int LJ(com.ss.android.ugc.aweme.feed.model.Aweme r9, X.C21629419e5 r10) {
        /*
            r8 = this;
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = r9.getAid()
            r3 = 0
            r2 = 1
            r5 = -1
            if (r0 == 0) goto L33
            com.bytedance.ies.abmock.SettingsManager r1 = com.bytedance.ies.abmock.SettingsManager.getInstance()
            java.lang.String r0 = "search_mix_feed_anchor"
            int r0 = r1.getIntValue(r0, r2)
            if (r0 != r2) goto L36
            int r0 = r9.getSearchPosition()
            if (r0 == r5) goto L36
            int r1 = r9.getSearchPosition()
            com.ss.android.ugc.aweme.xsearch.searchlist.SearchListData r0 = r8.a
            X.0YD0 r0 = r0.LIZ
            if (r0 == 0) goto L34
            int r0 = r0.LJIIL
        L31:
            if (r1 == r0) goto L36
        L33:
            return r5
        L34:
            r0 = -1
            goto L31
        L36:
            int r1 = r9.getAwemeType()
            r0 = 106(0x6a, float:1.49E-43)
            if (r1 == r0) goto L33
            java.lang.String r7 = r9.getAid()
            if (r7 != 0) goto L45
            return r5
        L45:
            com.ss.android.ugc.aweme.xsearch.searchlist.SearchListData r0 = r8.a
            X.0YD0 r0 = r0.LIZ
            if (r0 == 0) goto Lbf
            com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch r0 = r0.LIZ
            if (r0 == 0) goto Lbf
            java.util.List r6 = r0.getAwemeList()
            if (r6 == 0) goto Lbf
            int r1 = r6.size()
            r4 = 0
        L5a:
            if (r4 >= r1) goto L9e
            java.lang.Object r0 = r6.get(r4)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            java.lang.String r0 = r0.getAid()
            if (r0 == 0) goto L77
            boolean r0 = android.text.TextUtils.equals(r0, r7)
            if (r0 == 0) goto L77
            if (r4 == r5) goto L9f
            com.ss.android.ugc.aweme.xsearch.searchlist.SearchListData r0 = r8.a
            java.util.List<com.ss.android.ugc.aweme.xsearch.searchlist.ILynxSearchList$CardData> r0 = r0.LJIIJ
            if (r0 != 0) goto L7a
            return r4
        L77:
            int r4 = r4 + 1
            goto L5a
        L7a:
            java.util.Iterator r2 = r0.iterator()
        L7e:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L9d
            int r1 = r3 + 1
            java.lang.Object r0 = r2.next()
            com.ss.android.ugc.aweme.xsearch.searchlist.ILynxSearchList$CardData r0 = (com.ss.android.ugc.aweme.xsearch.searchlist.ILynxSearchList.CardData) r0
            java.lang.Integer r0 = r0.getAwemeIndex()
            if (r0 == 0) goto L9b
            int r0 = r0.intValue()
            if (r0 <= r5) goto L9b
            if (r0 != r4) goto L9b
            return r3
        L9b:
            r3 = r1
            goto L7e
        L9d:
            return r4
        L9e:
            r4 = -1
        L9f:
            com.ss.android.ugc.aweme.xsearch.searchlist.SearchListData r0 = r8.a
            boolean r0 = r0.LJJIJLIJ
            if (r0 == 0) goto La6
            return r4
        La6:
            boolean r0 = r10.LJIL
            if (r0 == 0) goto Lab
            return r4
        Lab:
            int r1 = r6.size()
            com.ss.android.ugc.aweme.xsearch.searchlist.SearchListData r0 = r8.a
            java.util.List<com.ss.android.ugc.aweme.xsearch.searchlist.ILynxSearchList$CardData> r0 = r0.LJIIJ
            if (r0 == 0) goto Lb9
            int r3 = r0.size()
        Lb9:
            int r0 = java.lang.Math.max(r1, r3)
            int r0 = r0 - r2
            return r0
        Lbf:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xsearch.searchlist.SearchListPlayManager.LJ(com.ss.android.ugc.aweme.feed.model.Aweme, X.19e5):int");
    }
}
