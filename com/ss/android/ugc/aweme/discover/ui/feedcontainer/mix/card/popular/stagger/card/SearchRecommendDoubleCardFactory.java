package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.popular.stagger.card;

import X.AbstractC878530YRs;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.ColorDrawable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.absettings.SearchDulRecommendCardConfigExp;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.model.suggest.PopularRecommendData;
import com.ss.android.ugc.aweme.discover.model.suggest.RecomWordData;
import com.ss.android.ugc.aweme.discover.model.suggest.TrendingSource;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.popular.stagger.holder.DoubleCardContentImageRectangle$layoutManager$1;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.popular.stagger.holder.DoubleCardContentImageSquare$layoutManager$1;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.popular.stagger.holder.RecommendDoubleCardEventHelper;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public final class SearchRecommendDoubleCardFactory extends AbstractC878530YRs<SearchMixFeed> {
    public static volatile SearchRecommendDoubleCardFactory LIZJ;
    public final String LIZIZ = "554751";

    public static SearchRecommendDoubleCardFactory LIZ() {
        if (LIZJ == null) {
            synchronized (SearchRecommendDoubleCardFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new SearchRecommendDoubleCardFactory();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return this.LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(final CachalotContext cachalotContext, final ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new MixBaseViewHolderCard(parent, cachalotContext) { // from class: X.0YkI
            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard
            public final void LJLJJL(SearchMixFeed searchMixFeed) {
                final C887080YkJ c887080YkJ;
                PopularRecommendData popularRecommendData;
                boolean z;
                AbstractC887100YkL abstractC887100YkL;
                Integer numValueOf;
                String strLIZ;
                String string;
                String strLIZLLL;
                String key;
                C886900Yk1 c886900Yk1;
                TrendingSource trendingSourceLJIIIIZZ;
                Integer docType;
                AbstractC887100YkL abstractC887100YkL2;
                if (searchMixFeed == null) {
                    return;
                }
                RecyclerView.ViewHolder holder = getHolder();
                String strLJFF = null;
                if ((holder instanceof C887080YkJ) && (c887080YkJ = (C887080YkJ) holder) != null) {
                    C897930Z4i.LJIIIZ(LJJLJ());
                    c887080YkJ.i = searchMixFeed;
                    searchMixFeed.getRecommendWordMob();
                    C886900Yk1 c886900Yk12 = searchMixFeed.doublePopularRecommendData;
                    if (c886900Yk12 != null) {
                        popularRecommendData = c886900Yk12.LIZ;
                    } else {
                        popularRecommendData = null;
                    }
                    c887080YkJ.j = popularRecommendData;
                    c887080YkJ.r.LIZ(popularRecommendData);
                    C886770Yjo c886770Yjo = c887080YkJ.r;
                    c887080YkJ.l = c886770Yjo.LIZJ;
                    c887080YkJ.f2633m = c886770Yjo.LIZLLL;
                    c887080YkJ.n = c886770Yjo.LJ;
                    c887080YkJ.k = c886770Yjo.LIZIZ;
                    if (C1211300hW9.LIZLLL() && (abstractC887100YkL2 = c887080YkJ.q) != null) {
                        abstractC887100YkL2.LIZIZ = null;
                    }
                    RecommendDoubleCardEventHelper recommendDoubleCardEventHelper = c887080YkJ.p;
                    C887140YkP data = c887080YkJ.z;
                    recommendDoubleCardEventHelper.getClass();
                    Intrinsics.checkNotNullParameter(data, "data");
                    recommendDoubleCardEventHelper.LIZJ = data;
                    if (!C885990YiY.LIZIZ(c887080YkJ.j)) {
                        c887080YkJ.v2();
                        return;
                    }
                    if (C885990YiY.LIZ(c887080YkJ.j)) {
                        c887080YkJ.v2();
                        return;
                    }
                    final int iT2 = c887080YkJ.t2(c887080YkJ.u2(null));
                    IMExtKt.setHeight(c887080YkJ.itemView, iT2);
                    IMExtKt.setHeight(c887080YkJ.s, iT2);
                    C864730XpM.LJI(c887080YkJ.itemView, 0, 0, 0);
                    if (c887080YkJ.l) {
                        c887080YkJ.w.setVisibility(0);
                        c887080YkJ.v.setVisibility(8);
                    } else {
                        c887080YkJ.w.setVisibility(8);
                        c887080YkJ.v.setVisibility(0);
                    }
                    if (SearchDulRecommendCardConfigExp.LIZIZ().LIZJ() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (c887080YkJ.l) {
                        if (z) {
                            final RecyclerView recyclerView = c887080YkJ.w;
                            abstractC887100YkL = new AbstractC887100YkL(recyclerView) { // from class: X.0YkN
                                public static final int LJFF;
                                public static final int LJI = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 9, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                public static final int LJII;
                                public static final int LJIIIIZZ;
                                public C887240YkZ LIZLLL;
                                public final DoubleCardContentImageSquare$layoutManager$1 LJ;

                                @Override // X.InterfaceC887200YkV
                                public final void LIZIZ() {
                                    List<Word> listEmptyList;
                                    View view = this.LIZ;
                                    Intrinsics.checkNotNull(view, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
                                    RecyclerView recyclerView2 = (RecyclerView) view;
                                    recyclerView2.setLayoutManager(this.LJ);
                                    InterfaceC887180YkT interfaceC887180YkT = this.LIZJ;
                                    if (interfaceC887180YkT == null || (listEmptyList = interfaceC887180YkT.LIZ()) == null) {
                                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                                    }
                                    this.LIZLLL = new C887240YkZ(listEmptyList, this.LIZJ, true);
                                    int iLJFF = LJFF(null);
                                    C887240YkZ c887240YkZ = this.LIZLLL;
                                    if (c887240YkZ != null) {
                                        c887240YkZ.d = iLJFF;
                                        c887240YkZ.e = iLJFF;
                                    }
                                    recyclerView2.setAdapter(c887240YkZ);
                                    C864730XpM.LJIIJ(0, recyclerView2);
                                    if (recyclerView2.getItemDecorationCount() <= 0) {
                                        recyclerView2.addItemDecoration(new C2247608kZ(LJI, LJII));
                                    }
                                }

                                static {
                                    float f = 8;
                                    LJFF = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                    float f2 = 16;
                                    LJII = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                    float f3 = 12;
                                    MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                    MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                    MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                    LJIIIIZZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Type inference failed for: r0v1, types: [com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.popular.stagger.holder.DoubleCardContentImageSquare$layoutManager$1] */
                                {
                                    super(recyclerView);
                                    Intrinsics.checkNotNullParameter(recyclerView, "rootView");
                                    this.LJ = new StaggeredGridLayoutManager() { // from class: com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.popular.stagger.holder.DoubleCardContentImageSquare$layoutManager$1
                                        @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                                        public final boolean canScrollVertically() {
                                            return false;
                                        }
                                    };
                                }

                                @Override // X.InterfaceC887200YkV
                                public final void LIZ(int i) {
                                    int iLJFF = LJFF(Integer.valueOf(i));
                                    C887240YkZ c887240YkZ = this.LIZLLL;
                                    if (c887240YkZ != null) {
                                        c887240YkZ.d = iLJFF;
                                        c887240YkZ.e = iLJFF;
                                    }
                                    View view = this.LIZ;
                                    Intrinsics.checkNotNull(view, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
                                    C864730XpM.LJIIJ(0, view);
                                    C887240YkZ c887240YkZ2 = this.LIZLLL;
                                    if (c887240YkZ2 != null) {
                                        c887240YkZ2.notifyDataSetChanged();
                                    }
                                }

                                public final int LJFF(Integer num) {
                                    int iLIZIZ;
                                    Integer num2;
                                    if (!C1211300hW9.LIZLLL() && (num2 = this.LIZIZ) != null) {
                                        return num2.intValue();
                                    }
                                    float fLJ = LJ(num);
                                    int i = LJI;
                                    int i2 = LJFF;
                                    float f = 2;
                                    int i3 = (int) (((fLJ - i) - (i2 * 2)) / f);
                                    int iLJ = (int) (((LJ(num) - i) - (i2 * 2)) / f);
                                    InterfaceC887180YkT interfaceC887180YkT = this.LIZJ;
                                    if (interfaceC887180YkT != null) {
                                        iLIZIZ = interfaceC887180YkT.LIZIZ(num);
                                    } else {
                                        iLIZIZ = 0;
                                    }
                                    int i4 = iLJ + iLIZIZ + LJIIIIZZ;
                                    this.LIZIZ = Integer.valueOf(i4);
                                    this.LIZIZ = Integer.valueOf(i4);
                                    return i3;
                                }
                            };
                        } else {
                            final RecyclerView recyclerView2 = c887080YkJ.w;
                            abstractC887100YkL = new AbstractC887100YkL(recyclerView2) { // from class: X.0YkM
                                public static final int LJII;
                                public static final int LJIIIIZZ;
                                public static final int LJIIJ;
                                public static final int LJIIJJI;
                                public C887240YkZ LIZLLL;
                                public TextView LJ;
                                public final DoubleCardContentImageRectangle$layoutManager$1 LJFF;
                                public static final int LJI = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                public static final int LJIIIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));

                                static {
                                    float f = 4;
                                    LJII = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                    float f2 = 12;
                                    LJIIIIZZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                    LJIIJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                    LJIIJJI = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                }

                                public static int LJII() {
                                    int i = C2172608Wj.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
                                    if (i != 1) {
                                        if (i != 2) {
                                            if (i == 3) {
                                                return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                            }
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                    }
                                    return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                }

                                @Override // X.InterfaceC887200YkV
                                public final void LIZIZ() {
                                    List<Word> listEmptyList;
                                    View view = this.LIZ;
                                    Intrinsics.checkNotNull(view, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
                                    RecyclerView recyclerView3 = (RecyclerView) view;
                                    recyclerView3.setLayoutManager(this.LJFF);
                                    InterfaceC887180YkT interfaceC887180YkT = this.LIZJ;
                                    if (interfaceC887180YkT == null || (listEmptyList = interfaceC887180YkT.LIZ()) == null) {
                                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                                    }
                                    C887240YkZ c887240YkZ = new C887240YkZ(listEmptyList, this.LIZJ, false);
                                    this.LIZLLL = c887240YkZ;
                                    c887240YkZ.d = (int) (LJFF(null) / 1.3333334f);
                                    C887240YkZ c887240YkZ2 = this.LIZLLL;
                                    if (c887240YkZ2 != null) {
                                        c887240YkZ2.e = LJFF(null);
                                    }
                                    recyclerView3.setAdapter(this.LIZLLL);
                                    C864730XpM.LJIIJ(LJI(null), recyclerView3);
                                    if (recyclerView3.getItemDecorationCount() <= 0) {
                                        recyclerView3.addItemDecoration(new C2247608kZ(LJII, LJII()));
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Type inference failed for: r0v1, types: [com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.popular.stagger.holder.DoubleCardContentImageRectangle$layoutManager$1] */
                                {
                                    super(recyclerView2);
                                    Intrinsics.checkNotNullParameter(recyclerView2, "rootView");
                                    this.LJFF = new StaggeredGridLayoutManager() { // from class: com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.popular.stagger.holder.DoubleCardContentImageRectangle$layoutManager$1
                                        @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                                        public final boolean canScrollVertically() {
                                            return false;
                                        }
                                    };
                                }

                                @Override // X.InterfaceC887200YkV
                                public final void LIZ(int i) {
                                    C887240YkZ c887240YkZ = this.LIZLLL;
                                    if (c887240YkZ != null) {
                                        c887240YkZ.d = (int) (LJFF(Integer.valueOf(i)) / 1.3333334f);
                                    }
                                    C887240YkZ c887240YkZ2 = this.LIZLLL;
                                    if (c887240YkZ2 != null) {
                                        c887240YkZ2.e = LJFF(Integer.valueOf(i));
                                    }
                                    View view = this.LIZ;
                                    Intrinsics.checkNotNull(view, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
                                    C864730XpM.LJIIJ(LJI(Integer.valueOf(i)), view);
                                    C887240YkZ c887240YkZ3 = this.LIZLLL;
                                    if (c887240YkZ3 != null) {
                                        c887240YkZ3.notifyDataSetChanged();
                                    }
                                }

                                public final int LJFF(Integer num) {
                                    int iLIZIZ;
                                    Integer num2;
                                    if (!C1211300hW9.LIZLLL() && (num2 = this.LIZIZ) != null) {
                                        return num2.intValue();
                                    }
                                    int iLJ = (int) (((int) (((LJ(num) - LJII) - (LJI * 2)) / 2)) * 1.3333334f);
                                    int iLIZLLL = AbstractC887100YkL.LIZLLL(LJ(num));
                                    InterfaceC887180YkT interfaceC887180YkT = this.LIZJ;
                                    if (interfaceC887180YkT != null) {
                                        iLIZIZ = interfaceC887180YkT.LIZIZ(num);
                                    } else {
                                        iLIZIZ = 0;
                                    }
                                    int iLJII = (((((iLIZLLL - iLIZIZ) - LJIIIIZZ) - LJIIIZ) - LJIIJ) - LJII()) / 2;
                                    this.LIZIZ = Integer.valueOf(iLJII);
                                    if (iLJII <= iLJ) {
                                        iLJ = iLJII;
                                    }
                                    this.LIZIZ = Integer.valueOf(iLJ);
                                    return iLJ;
                                }

                                public final int LJI(Integer num) {
                                    int iLIZIZ;
                                    int iLIZLLL = AbstractC887100YkL.LIZLLL(LJ(num));
                                    InterfaceC887180YkT interfaceC887180YkT = this.LIZJ;
                                    int measuredHeight = 0;
                                    if (interfaceC887180YkT != null) {
                                        iLIZIZ = interfaceC887180YkT.LIZIZ(num);
                                    } else {
                                        iLIZIZ = 0;
                                    }
                                    int iLJFF = LJFF(num);
                                    if (this.LJ == null) {
                                        this.LJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ.getContext()), R.layout.__res_0x7f0d31bf, null, false), R.id.xe2);
                                    }
                                    TextView textView = this.LJ;
                                    if (textView != null) {
                                        textView.measure(View.MeasureSpec.makeMeasureSpec((int) LJ(num), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
                                        measuredHeight = textView.getMeasuredHeight();
                                    }
                                    int iLJII = (((((iLIZLLL - iLIZIZ) - LJIIIIZZ) - LJIIIZ) - LJIIJ) - LJII()) - (((iLJFF + LJIIJJI) + measuredHeight) * 2);
                                    int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                    if (iLJII <= iRoundToInt) {
                                        return iLJII;
                                    }
                                    return iRoundToInt + ((iLJII - iRoundToInt) / 2);
                                }
                            };
                        }
                    } else {
                        final LinearLayout linearLayout = c887080YkJ.v;
                        abstractC887100YkL = new AbstractC887100YkL(linearLayout) { // from class: X.0YkK
                            public static final float LIZLLL = C850710XIs.LIZIZ(8);

                            public final int LJFF() {
                                Integer num;
                                if (!C1211300hW9.LIZLLL() && (num = this.LIZIZ) != null) {
                                    return num.intValue();
                                }
                                this.LIZIZ = Integer.valueOf((int) C850710XIs.LIZIZ(SearchDulRecommendCardConfigExp.LIZIZ().LJFF()));
                                return (int) C850710XIs.LIZIZ(SearchDulRecommendCardConfigExp.LIZIZ().LJFF());
                            }

                            @Override // X.InterfaceC887200YkV
                            public final void LIZIZ() {
                                List<Word> listLIZ;
                                TextView textView;
                                View view = this.LIZ;
                                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.LinearLayout");
                                ViewGroup viewGroup = (ViewGroup) view;
                                int iLJI = SearchDulRecommendCardConfigExp.LIZIZ().LJI();
                                InterfaceC887180YkT interfaceC887180YkT = this.LIZJ;
                                if (interfaceC887180YkT != null && (listLIZ = interfaceC887180YkT.LIZ()) != null) {
                                    final int i = 0;
                                    for (final Word word : listLIZ) {
                                        int i2 = i + 1;
                                        if (i < iLJI) {
                                            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt == null) {
                                                View view2 = this.LIZ;
                                                Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.widget.LinearLayout");
                                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = SearchPerformanceHelper.LIZJ(R.layout.__res_0x7f0d31c0, (ViewGroup) view2);
                                                IMExtKt.setHeight(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, LJFF());
                                                C864730XpM.LJII((int) LIZLLL, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                                                viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, i);
                                            }
                                            if (C1211300hW9.LIZLLL()) {
                                                int childCount = viewGroup.getChildCount();
                                                for (int i3 = 0; i3 < childCount; i3++) {
                                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i3);
                                                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 != null) {
                                                        IMExtKt.setHeight(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, LJFF());
                                                    }
                                                }
                                            }
                                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, R.id.xe5)) != null) {
                                                textView.setText(word.getWord());
                                            }
                                            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, new AbstractC1070060dqL() { // from class: X.0YkQ
                                                @Override // X.AbstractC1070060dqL
                                                public final void LIZLLL(MotionEvent event, View view3) {
                                                    Intrinsics.checkNotNullParameter(view3, "view");
                                                    Intrinsics.checkNotNullParameter(event, "event");
                                                    InterfaceC887180YkT interfaceC887180YkT2 = this.b.LIZJ;
                                                    if (interfaceC887180YkT2 != null) {
                                                        int i4 = i;
                                                        View view4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                                                        Word word2 = word;
                                                        Long realClickTime = this.a;
                                                        Intrinsics.checkNotNullExpressionValue(realClickTime, "realClickTime");
                                                        interfaceC887180YkT2.LIZJ(i4, view4, word2, realClickTime.longValue());
                                                    }
                                                }
                                            });
                                            i = i2;
                                        } else {
                                            return;
                                        }
                                    }
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(linearLayout);
                                Intrinsics.checkNotNullParameter(linearLayout, "rootView");
                            }

                            @Override // X.InterfaceC887200YkV
                            public final void LIZ(int i) {
                                View view = this.LIZ;
                                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.LinearLayout");
                                ViewGroup viewGroup = (ViewGroup) view;
                                int childCount = viewGroup.getChildCount();
                                for (int i2 = 0; i2 < childCount; i2++) {
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i2);
                                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                                        IMExtKt.setHeight(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, LJFF());
                                        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, R.id.xe5);
                                        if (textView != null) {
                                            C885050Yh2.LIZJ(14, textView);
                                        }
                                    }
                                }
                            }
                        };
                    }
                    c887080YkJ.q = abstractC887100YkL;
                    abstractC887100YkL.LIZJ(c887080YkJ.A);
                    AbstractC887100YkL abstractC887100YkL3 = c887080YkJ.q;
                    if (abstractC887100YkL3 != null) {
                        abstractC887100YkL3.LIZIZ();
                    }
                    if (c887080YkJ.l) {
                        if (!z) {
                            C864730XpM.LJII(0, c887080YkJ.u);
                            C864730XpM.LJIIJ(0, c887080YkJ.x);
                        } else {
                            C864730XpM.LJII((int) C850710XIs.LIZIZ(4), c887080YkJ.u);
                            C864730XpM.LJIIJ((int) C850710XIs.LIZIZ(8), c887080YkJ.x);
                        }
                    } else {
                        C864730XpM.LJII((int) C850710XIs.LIZIZ(8), c887080YkJ.u);
                    }
                    RecommendDoubleCardEventHelper recommendDoubleCardEventHelper2 = c887080YkJ.p;
                    String strLIZJ = C886190Yis.LIZJ(c887080YkJ.f2633m);
                    List<Word> list = c887080YkJ.f2633m;
                    if (list != null) {
                        numValueOf = Integer.valueOf(list.size());
                    } else {
                        numValueOf = null;
                    }
                    String strValueOf = String.valueOf(numValueOf);
                    recommendDoubleCardEventHelper2.getClass();
                    RecomWordData recomWordDataLIZIZ = recommendDoubleCardEventHelper2.LIZIZ();
                    if (recomWordDataLIZIZ != null) {
                        strLIZ = recomWordDataLIZIZ.LIZ();
                    } else {
                        strLIZ = null;
                    }
                    RecomWordData recomWordDataLIZIZ2 = recommendDoubleCardEventHelper2.LIZIZ();
                    if (recomWordDataLIZIZ2 != null && (docType = recomWordDataLIZIZ2.getDocType()) != null) {
                        string = docType.toString();
                    } else {
                        string = null;
                    }
                    RecomWordData recomWordDataLIZIZ3 = recommendDoubleCardEventHelper2.LIZIZ();
                    if (recomWordDataLIZIZ3 != null) {
                        strLIZLLL = recomWordDataLIZIZ3.LIZLLL();
                    } else {
                        strLIZLLL = null;
                    }
                    String str2 = recommendDoubleCardEventHelper2.LIZ().LJFF;
                    String str3 = recommendDoubleCardEventHelper2.LIZ().LJIIJ;
                    if (!(!StringsKt__StringsKt.isBlank(str3))) {
                        str3 = "general";
                    }
                    ItemMobParam itemMobParamLIZ = recommendDoubleCardEventHelper2.LIZ();
                    RecomWordData recomWordDataLIZIZ4 = recommendDoubleCardEventHelper2.LIZIZ();
                    if (recomWordDataLIZIZ4 != null && (trendingSourceLJIIIIZZ = recomWordDataLIZIZ4.LJIIIIZZ()) != null) {
                        key = trendingSourceLJIIIIZZ.getKey();
                    } else {
                        key = null;
                    }
                    RecomWordData recomWordDataLIZIZ5 = recommendDoubleCardEventHelper2.LIZIZ();
                    if (recomWordDataLIZIZ5 != null) {
                        strLJFF = recomWordDataLIZIZ5.LJFF();
                    }
                    C886190Yis.LIZ(strLIZ, "dual", string, strLIZLLL, str2, str3, itemMobParamLIZ, ProfileManager.VERSION, key, null, strLIZJ, strValueOf, strLJFF, "a1128.b9768.c308479.d0");
                    c887080YkJ.s.setBackground(new ColorDrawable(0));
                    SearchMixFeed searchMixFeed2 = c887080YkJ.i;
                    if (searchMixFeed2 == null || (c886900Yk1 = searchMixFeed2.doublePopularRecommendData) == null || !c886900Yk1.LIZIZ) {
                        return;
                    }
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, iT2);
                    valueAnimatorOfInt.setDuration(250L);
                    valueAnimatorOfInt.setInterpolator(new AccelerateInterpolator());
                    valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0YkR
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            Object animatedValue = animation.getAnimatedValue();
                            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                            c887080YkJ.w2(((Integer) animatedValue).intValue() - iT2);
                        }
                    });
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.0YkO
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            c887080YkJ.w2(0);
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            C886900Yk1 c886900Yk13;
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            SearchMixFeed searchMixFeed3 = c887080YkJ.i;
                            if (searchMixFeed3 != null && (c886900Yk13 = searchMixFeed3.doublePopularRecommendData) != null) {
                                c886900Yk13.LIZIZ = false;
                            }
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            c887080YkJ.w2(-iT2);
                            c887080YkJ.itemView.setVisibility(0);
                        }
                    });
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.play(valueAnimatorOfInt);
                    animatorSet.start();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(cachalotContext, parent, null);
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard
            public final RecyclerView.ViewHolder LJLJJLL(InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, C1074360dxH c1074360dxH, SearchRecomWordModel searchRecomWordModel, C0ZHL c0zhl, Function0 positionProvider) {
                Intrinsics.checkNotNullParameter(positionProvider, "positionProvider");
                int i = C887080YkJ.B;
                ViewGroup parent2 = this.z;
                Intrinsics.checkNotNullParameter(parent2, "parent");
                return new C887080YkJ(SearchPerformanceHelper.LIZJ(R.layout.__res_0x7f0d31be, parent2), c0zhl);
            }
        };
    }
}
