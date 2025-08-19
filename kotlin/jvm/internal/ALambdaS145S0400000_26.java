package kotlin.jvm.internal;

import X.C1164510gIg;
import X.C1165070gJa;
import X.C1165660gKX;
import X.C1165780gKj;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.discover.commodity.view.NestedAppbarLayout;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWord;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWordsExtra;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import com.ss.android.ugc.aweme.discover.model.SearchSugResponse;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.discover.ui.PreventParentInterruptRecyclerView;
import com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment;
import com.ss.android.ugc.aweme.discover.widget.GuideSearchHeadView;
import com.ss.android.ugc.aweme.search.mob.SearchTrendingShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsShowMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.vision.result.panel.widget.PhotoSearchAppbarLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public class ALambdaS145S0400000_26 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS145S0400000_26 aLambdaS145S0400000_26) {
        Function0<Boolean> function0 = ((NestedAppbarLayout) ((AppBarLayout) aLambdaS145S0400000_26.l0)).c;
        boolean zOnTouchEvent = true;
        if (function0 == null || !function0.invoke().booleanValue()) {
            zOnTouchEvent = super/*com.google.android.material.appbar.HeaderBehavior*/.onTouchEvent((CoordinatorLayout) aLambdaS145S0400000_26.l2, (AppBarLayout) aLambdaS145S0400000_26.l0, (MotionEvent) aLambdaS145S0400000_26.l1);
        }
        return Boolean.valueOf(zOnTouchEvent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS145S0400000_26 aLambdaS145S0400000_26) {
        if (!CollectionUtils.isEmpty((List) aLambdaS145S0400000_26.l1)) {
            ViewTreeObserver viewTreeObserver = ((GuideSearchHeadView) aLambdaS145S0400000_26.l3).getListView().getViewTreeObserver();
            final GuideSearchHeadView guideSearchHeadView = (GuideSearchHeadView) aLambdaS145S0400000_26.l3;
            final List list = (List) aLambdaS145S0400000_26.l0;
            final List list2 = (List) aLambdaS145S0400000_26.l1;
            final GuideSearchWordsExtra guideSearchWordsExtra = (GuideSearchWordsExtra) aLambdaS145S0400000_26.l2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0ghR
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(guideSearchHeadView.getListView().getViewTreeObserver(), this);
                    PreventParentInterruptRecyclerView listView = guideSearchHeadView.getListView();
                    final GuideSearchHeadView guideSearchHeadView2 = guideSearchHeadView;
                    final List<GuideSearchWord> list3 = list;
                    final List<GuideSearchWord> list4 = list2;
                    final GuideSearchWordsExtra guideSearchWordsExtra2 = guideSearchWordsExtra;
                    TimonTransmit.android_view_View_postDelayed(listView, new Runnable() { // from class: X.0ghS
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            int iFindLastVisibleItemPosition = guideSearchHeadView2.getLayoutManager().findLastVisibleItemPosition();
                            int i = 0;
                            if (iFindLastVisibleItemPosition >= 0 && iFindLastVisibleItemPosition < list3.size()) {
                                int i2 = iFindLastVisibleItemPosition + 1;
                                if (iFindLastVisibleItemPosition >= 0) {
                                    while (true) {
                                        if (!list3.get(i).getShouldMob()) {
                                            i2--;
                                        }
                                        if (i == iFindLastVisibleItemPosition) {
                                            break;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                                guideSearchHeadView2.LJIIL(list4, guideSearchWordsExtra2, i2);
                                return;
                            }
                            EnsureManager.ensureNotReachHere();
                            guideSearchHeadView2.LJIIL(list4, guideSearchWordsExtra2, -1);
                        }
                    }, 30L);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS145S0400000_26 aLambdaS145S0400000_26) {
        Drawable background;
        ((ViewGroup) aLambdaS145S0400000_26.l3).setZ(999.0f);
        View view = ((C1165660gKX) aLambdaS145S0400000_26.l0).F;
        if (view != null && (background = view.getBackground()) != null) {
            ((ViewGroup) aLambdaS145S0400000_26.l3).setBackground(background);
        } else {
            ((ViewGroup) aLambdaS145S0400000_26.l3).setBackgroundColor(-1);
        }
        ((ViewGroup) aLambdaS145S0400000_26.l1).setVisibility(0);
        ((View) aLambdaS145S0400000_26.l2).setVisibility(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS145S0400000_26 aLambdaS145S0400000_26) {
        Function0<Boolean> function0 = ((PhotoSearchAppbarLayout) ((AppBarLayout) aLambdaS145S0400000_26.l0)).c;
        boolean zOnTouchEvent = true;
        if (function0 == null || !function0.invoke().booleanValue()) {
            zOnTouchEvent = super/*com.google.android.material.appbar.HeaderBehavior*/.onTouchEvent((CoordinatorLayout) aLambdaS145S0400000_26.l2, (AppBarLayout) aLambdaS145S0400000_26.l0, (MotionEvent) aLambdaS145S0400000_26.l1);
        }
        return Boolean.valueOf(zOnTouchEvent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS145S0400000_26 aLambdaS145S0400000_26) {
        int iIntValue;
        String id;
        String id2;
        String poiId;
        if (((SearchIntermediateFragment) aLambdaS145S0400000_26.l3).A != null) {
            ((SearchSugResponse) aLambdaS145S0400000_26.l2).getClass();
        }
        C1165070gJa c1165070gJa = ((SearchIntermediateFragment) aLambdaS145S0400000_26.l3).A;
        if (c1165070gJa != null) {
            SearchEnterParam searchEnterParam = (SearchEnterParam) aLambdaS145S0400000_26.l0;
            if (searchEnterParam != null) {
                poiId = searchEnterParam.getPoiId();
            } else {
                poiId = null;
            }
            c1165070gJa.d = poiId;
        }
        SearchIntermediateFragment searchIntermediateFragment = (SearchIntermediateFragment) aLambdaS145S0400000_26.l3;
        C1165070gJa c1165070gJa2 = searchIntermediateFragment.A;
        if (c1165070gJa2 == null) {
            return null;
        }
        FragmentActivity activity = searchIntermediateFragment.getActivity();
        List list = (List) aLambdaS145S0400000_26.l1;
        if (list != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                SearchSugEntity searchSugEntity = (SearchSugEntity) obj;
                if (searchSugEntity.LJII()) {
                    Integer numValueOf = Integer.valueOf(i);
                    SearchTrendingShowMobEvent searchTrendingShowMobEvent = new SearchTrendingShowMobEvent();
                    searchTrendingShowMobEvent.LJJIJIIJI(c1165070gJa2.b);
                    searchTrendingShowMobEvent.LJJJLZIJ("sug");
                    Function0<Integer> function0 = c1165070gJa2.c;
                    if (function0 != null) {
                        iIntValue = function0.invoke().intValue();
                    } else {
                        iIntValue = C1165780gKj.LIZIZ;
                    }
                    searchTrendingShowMobEvent.LJLIIIL(C1164510gIg.LIZ(iIntValue, activity));
                    searchTrendingShowMobEvent.LLIILII("history");
                    searchTrendingShowMobEvent.LJJI("input_keyword", c1165070gJa2.a);
                    Intrinsics.checkNotNull(searchTrendingShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
                    searchTrendingShowMobEvent.LJJZ(searchSugEntity.LIZ());
                    Word wordLJI = searchSugEntity.LJI();
                    if (wordLJI != null) {
                        id = wordLJI.getId();
                    } else {
                        id = null;
                    }
                    searchTrendingShowMobEvent.LJJIJIL(id);
                    searchTrendingShowMobEvent.LJJLIIIJLJLI(numValueOf);
                    searchTrendingShowMobEvent.LJLJLJ();
                    searchTrendingShowMobEvent.post();
                    if (!searchSugEntity.LJIIIIZZ()) {
                        searchSugEntity.LJIIL(true);
                        TrendingWordsShowMobEvent trendingWordsShowMobEvent = new TrendingWordsShowMobEvent();
                        Word wordLJI2 = searchSugEntity.LJI();
                        if (wordLJI2 != null) {
                            id2 = wordLJI2.getId();
                        } else {
                            id2 = null;
                        }
                        trendingWordsShowMobEvent.LJJIJIL(id2);
                        trendingWordsShowMobEvent.LJJLIIIJLLLLLLLZ(c1165070gJa2.d);
                        trendingWordsShowMobEvent.LLIIL("sug");
                        trendingWordsShowMobEvent.LLIIIZ(searchSugEntity.LIZ());
                        trendingWordsShowMobEvent.LLIIJLIL(Integer.valueOf(i));
                        trendingWordsShowMobEvent.LJJL(searchSugEntity.LIZJ());
                        trendingWordsShowMobEvent.LLF("normal_sug");
                        trendingWordsShowMobEvent.appendExtraParams(searchSugEntity.LIZIZ());
                        TrendingWordsShowMobEvent trendingWordsShowMobEvent2 = trendingWordsShowMobEvent;
                        trendingWordsShowMobEvent2.LJLJLJ();
                        c1165070gJa2.Yk1(trendingWordsShowMobEvent2, searchSugEntity);
                        trendingWordsShowMobEvent2.post();
                    }
                }
                i = i2;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS145S0400000_26(AppBarLayout appBarLayout, PhotoSearchAppbarLayout.Behavior behavior, CoordinatorLayout coordinatorLayout, MotionEvent motionEvent, int i) {
        super(0);
        this.$t = i;
        this.l0 = appBarLayout;
        this.l3 = behavior;
        this.l2 = coordinatorLayout;
        this.l1 = motionEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS145S0400000_26(ViewGroup viewGroup, C1165660gKX c1165660gKX, ViewGroup viewGroup2, View view, int i) {
        super(0);
        this.$t = i;
        this.l3 = viewGroup;
        this.l0 = c1165660gKX;
        this.l1 = viewGroup2;
        this.l2 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS145S0400000_26(SearchIntermediateFragment searchIntermediateFragment, SearchIntermediateFragment<SuggestType> searchIntermediateFragment2, SearchSugResponse searchSugResponse, SearchEnterParam searchEnterParam, List<SearchSugEntity> list) {
        super(0);
        this.$t = list;
        this.l3 = searchIntermediateFragment;
        this.l2 = searchIntermediateFragment2;
        this.l0 = searchSugResponse;
        this.l1 = searchEnterParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS145S0400000_26(List list, List<GuideSearchWord> list2, GuideSearchHeadView guideSearchHeadView, List<GuideSearchWord> list3, GuideSearchWordsExtra guideSearchWordsExtra) {
        super(0);
        this.$t = guideSearchWordsExtra;
        this.l1 = list;
        this.l3 = list2;
        this.l0 = guideSearchHeadView;
        this.l2 = list3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS145S0400000_26(AppBarLayout appBarLayout, NestedAppbarLayout.Behavior behavior, CoordinatorLayout coordinatorLayout, MotionEvent motionEvent, int i) {
        super(0);
        this.$t = i;
        this.l0 = appBarLayout;
        this.l3 = behavior;
        this.l2 = coordinatorLayout;
        this.l1 = motionEvent;
    }
}
