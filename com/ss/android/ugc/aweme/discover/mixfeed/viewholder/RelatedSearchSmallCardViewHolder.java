package com.ss.android.ugc.aweme.discover.mixfeed.viewholder;

import X.C0YHP;
import X.C1211300hW9;
import X.C14HI;
import X.C1I11;
import X.C2146908Mm;
import X.C850710XIs;
import X.C864730XpM;
import X.C885050Yh2;
import X.C887370Ykm;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.DoubleColumnExperienceOptimize;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchRelatedCardFitPadExperiment;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.module.StaggerCardTextInfoContainerModule;
import com.ss.android.ugc.aweme.discover.model.RelatedSearchWordItem;
import com.ss.android.ugc.aweme.discover.model.suggest.RecommendWordMob;
import com.ss.android.ugc.aweme.search.abtest.experiment.DoubleColumnRSOptExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchRSStyleExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.VideoSearchCardRevisionRelatedWords;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.settings.FtStaggerDualColumnLargeFont;
import com.ss.android.ugc.aweme.widget.BorderLayout;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes15.dex */
public final class RelatedSearchSmallCardViewHolder extends AbsSearchViewHolder implements C0YHP {
    public static final /* synthetic */ int x = 0;
    public SearchMixFeed h;
    public RecommendWordMob i;
    public SearchResultParam j;
    public SearchResultParam k;
    public List<? extends RelatedSearchWordItem> l;

    /* renamed from: m, reason: collision with root package name */
    public final DmtTextView f9445m;
    public final LinearLayout n;
    public final LinearLayout o;
    public final float p;
    public final float q;
    public final float r;
    public final float s;

    /* renamed from: t, reason: collision with root package name */
    public Integer f9446t;
    public boolean u;
    public final Lazy v;
    public Observer<C1I11> w;

    @Override // X.C0YHP, android.content.ComponentCallbacks
    public final /* synthetic */ void onConfigurationChanged(Configuration configuration) {
    }

    @Override // X.C0YHP, android.content.ComponentCallbacks
    public final /* synthetic */ void onLowMemory() {
    }

    public final String w2() {
        if (((Boolean) VideoSearchCardRevisionRelatedWords.LIZ.getValue()).booleanValue()) {
            return LJJJIL().LIZLLL;
        }
        return "general";
    }

    public final void x2() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        ViewGroup viewGroupLIZ = C2146908Mm.LIZ(itemView);
        if (viewGroupLIZ != null && (viewGroupLIZ instanceof C887370Ykm)) {
            int childCount = viewGroupLIZ.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroupLIZ, i);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof BorderLayout) {
                    ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                    int childCount2 = viewGroup.getChildCount();
                    for (int i2 = 0; i2 < childCount2; i2++) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i2).setVisibility(8);
                    }
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setVisibility(8);
            }
            C864730XpM.LJII(-((int) C850710XIs.LIZIZ(8)), viewGroupLIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
        if (SearchRelatedCardFitPadExperiment.LIZ() && C1211300hW9.LIZLLL()) {
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            Observer<C1I11> observer = this.w;
            duxWindowAdaptManager.getClass();
            DuxWindowAdaptManager.LJIJJ(observer);
        }
    }

    public final int t2(float f) {
        float fLIZ;
        if (!this.u && FtStaggerDualColumnLargeFont.LIZ()) {
            fLIZ = C885050Yh2.LIZ();
        } else {
            fLIZ = 0.0f;
        }
        return (int) (((f * 4) / 3) + C850710XIs.LIZIZ(StaggerCardTextInfoContainerModule.j) + fLIZ);
    }

    public final float u2(Integer num) {
        float fLIZIZ;
        float fLIZIZ2 = C14HI.LIZIZ(this.itemView.getContext(), num, null);
        if (DoubleColumnExperienceOptimize.LIZJ()) {
            fLIZIZ = C850710XIs.LIZ(3 * 4.0f);
        } else {
            fLIZIZ = C850710XIs.LIZIZ(24);
        }
        return (fLIZIZ2 - fLIZIZ) / 2;
    }

    public final void s2(int i) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        Number numberValueOf;
        this.f9446t = null;
        int iT2 = t2(u2(Integer.valueOf(i)));
        if (!this.u) {
            IMExtKt.setHeight(this.itemView, iT2);
        } else {
            ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = -2;
            }
        }
        LinearLayout linearLayout = this.n;
        if (linearLayout != null) {
            int childCount = linearLayout.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                LinearLayout linearLayout2 = this.n;
                if (linearLayout2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout2, i2)) != null) {
                    IMExtKt.setHeight(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, v2(Integer.valueOf(i)));
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, R.id.wkw);
                    if (textView != null) {
                        SearchRSStyleExperiment.Config config = SearchRSStyleExperiment.LIZ;
                        if (config != null) {
                            numberValueOf = Float.valueOf(config.getWordSize());
                        } else {
                            numberValueOf = 14;
                        }
                        C885050Yh2.LIZJ(numberValueOf.intValue(), textView);
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RelatedSearchSmallCardViewHolder(View itemView) {
        DmtTextView dmtTextView;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        float fLIZIZ = C850710XIs.LIZIZ(12);
        this.p = fLIZIZ;
        float fLIZIZ2 = C850710XIs.LIZIZ(8);
        this.q = fLIZIZ2;
        this.r = C850710XIs.LIZIZ(8);
        this.s = C850710XIs.LIZIZ(8);
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 392));
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vvv), "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vvw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DmtTextView dmtTextView2 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.f9445m = dmtTextView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vvu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.n = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vvy);
        this.o = linearLayout;
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vvx);
        Boolean boolLIZJ = DoubleColumnRSOptExperiment.LIZIZ().LIZJ();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolLIZJ, bool) && imageView != null) {
            DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.TextPrimary));
        }
        if (Intrinsics.areEqual(DoubleColumnRSOptExperiment.LIZIZ().LIZ(), bool)) {
            if (linearLayout != 0) {
                dmtTextView = linearLayout;
            } else {
                dmtTextView = dmtTextView2;
            }
            C864730XpM.LJIIJ((int) fLIZIZ, dmtTextView);
        }
        if (((Boolean) DoubleColumnRSOptExperiment.LIZLLL.getValue()).booleanValue()) {
            C864730XpM.LJII((int) fLIZIZ2, linearLayout != 0 ? linearLayout : dmtTextView2);
        }
    }

    public final int v2(Integer num) {
        Integer num2;
        int dulRSCellHeight;
        if (this.u) {
            SearchRSStyleExperiment.Config config = SearchRSStyleExperiment.LIZ;
            if (config != null) {
                dulRSCellHeight = config.getDulRSCellHeight();
            } else {
                dulRSCellHeight = 44;
            }
            int iLIZIZ = (int) C850710XIs.LIZIZ(dulRSCellHeight);
            this.f9446t = Integer.valueOf(iLIZIZ);
            return iLIZIZ;
        }
        if (SearchRelatedCardFitPadExperiment.LIZ()) {
            if (!C1211300hW9.LIZLLL() && (num2 = this.f9446t) != null) {
                return num2.intValue();
            }
        } else {
            Integer num3 = this.f9446t;
            if (num3 != null) {
                return num3.intValue();
            }
        }
        float fU2 = u2(num);
        int iT2 = t2(fU2);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec((int) fU2, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        View view = this.o;
        if (view == null) {
            view = this.f9445m;
        }
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        int iRoundToInt = MathKt__MathJVMKt.roundToInt((((((iT2 - view.getMeasuredHeight()) - this.p) - this.q) - (this.r * (DoubleColumnRSOptExperiment.LIZ() - 1))) - this.s) / DoubleColumnRSOptExperiment.LIZ());
        this.f9446t = Integer.valueOf(iRoundToInt);
        return iRoundToInt;
    }

    public final void z2(TrendingWordsMobEvent<?> trendingWordsMobEvent) {
        String groupId;
        String wordsSource;
        String queryId;
        String keyword;
        String searchFrom;
        SearchEnterParam searchEnterParam;
        trendingWordsMobEvent.LJJIIJ("a1128.b896018.c61218.d0");
        SearchResultParam searchResultParam = this.j;
        String info = null;
        if (searchResultParam != null && (searchEnterParam = searchResultParam.getSearchEnterParam()) != null) {
            groupId = searchEnterParam.getGroupId();
        } else {
            groupId = null;
        }
        trendingWordsMobEvent.LJJIJIIJIL(groupId);
        RecommendWordMob recommendWordMob = this.i;
        if (recommendWordMob != null) {
            wordsSource = recommendWordMob.getWordsSource();
        } else {
            wordsSource = null;
        }
        trendingWordsMobEvent.LLIIL(wordsSource);
        trendingWordsMobEvent.LJZI(w2());
        trendingWordsMobEvent.LJLJLJ();
        trendingWordsMobEvent.LJJIIZI("dual");
        trendingWordsMobEvent.LJJLIIIJL(LJJJIL().LJIILLIIL);
        trendingWordsMobEvent.LJZ(LJJJIL().LJFF);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("search_id", LJJJIL().LJIIL);
        RecommendWordMob recommendWordMob2 = this.i;
        if (recommendWordMob2 != null) {
            queryId = recommendWordMob2.getQueryId();
        } else {
            queryId = null;
        }
        eventMapBuilderNewBuilder.appendParam("query_id", queryId);
        SearchResultParam searchResultParam2 = this.j;
        if (searchResultParam2 != null) {
            keyword = searchResultParam2.getKeyword();
        } else {
            keyword = null;
        }
        eventMapBuilderNewBuilder.appendParam("query", keyword);
        eventMapBuilderNewBuilder.appendParam("rank", LJJJIL().LJIIZILJ);
        SearchResultParam searchResultParam3 = this.j;
        if (searchResultParam3 != null) {
            searchFrom = searchResultParam3.getSearchFrom();
        } else {
            searchFrom = null;
        }
        eventMapBuilderNewBuilder.appendParam("source", searchFrom);
        RecommendWordMob recommendWordMob3 = this.i;
        if (recommendWordMob3 != null) {
            info = recommendWordMob3.getInfo();
        }
        eventMapBuilderNewBuilder.appendParam("info", info);
        trendingWordsMobEvent.appendExtraParams(eventMapBuilderNewBuilder.builder());
        trendingWordsMobEvent.post();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01ce  */
    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewAttachedToWindow(android.view.View r13) {
        /*
            Method dump skipped, instructions count: 785
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.RelatedSearchSmallCardViewHolder.onViewAttachedToWindow(android.view.View):void");
    }
}
