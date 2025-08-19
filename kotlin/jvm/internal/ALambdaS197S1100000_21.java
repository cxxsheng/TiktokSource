package kotlin.jvm.internal;

import X.C0Y3F;
import X.C0Y3G;
import X.C0YJE;
import X.C0YJK;
import X.C0YJL;
import X.C0YJM;
import X.C0YK9;
import X.C0YKA;
import X.C0YKB;
import X.C0YKC;
import X.C0YUT;
import X.C1219990hkA;
import X.C862270XlO;
import X.C869130XwS;
import X.C869140XwT;
import X.C870190XyA;
import X.C875110YEo;
import X.C875150YEs;
import X.C875650YGq;
import X.C875680YGt;
import X.C876390YJm;
import X.C883110Ydu;
import X.C938603ev;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.SearchXiGuaVideoRootModule;
import com.ss.android.ugc.aweme.base.card.SearchLifeVideoVH;
import com.ss.android.ugc.aweme.base.card.SearchVideoCardLayout;
import com.ss.android.ugc.aweme.base.card.SearchVideoVH;
import com.ss.android.ugc.aweme.commercialize.search.ISearchAdGraphicsCommodityDelegate;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchProductOnlyViewHolder;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.CommodityContentRecommendListener;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.SearchLiveCommodityDoubleViewHolder;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.SearchLiveCommoditySingleViewHolder;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.mob.ISearchCommodityMobHelper;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.user.common.SearchCommodityUserViewHolder;
import com.ss.android.ugc.aweme.discover.model.MarketRecommendInfo;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.ShopInfo;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedLayout;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.creator.ServiceInfoViewStub;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoListenerDelegate;
import com.ss.android.ugc.aweme.search.performance.SearchAsyncInflater;
import com.ss.android.ugc.aweme.xsearch.horizontallist.LynxSearchHorizontal;
import com.ss.android.ugc.aweme.xsearch.horizontallist.SearchHorizontalForLynx;
import com.ss.android.ugc.aweme.xsearch.longvideo.LynxSearchLongVideo;
import com.ss.android.ugc.aweme.xsearch.longvideo.LynxSearchLongVideoV2;
import com.ss.android.ugc.aweme.xsearch.longvideo.SearchLongVideoV2ForLynx;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes15.dex */
public class ALambdaS197S1100000_21 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS197S1100000_21(C0YK9 c0yk9, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = c0yk9;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS197S1100000_21(C0YKA c0yka, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = c0yka;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS197S1100000_21(AwemeRawAd awemeRawAd, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = awemeRawAd;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS197S1100000_21(SearchVideoListenerDelegate searchVideoListenerDelegate, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = searchVideoListenerDelegate;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS197S1100000_21(LynxSearchLongVideo lynxSearchLongVideo, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = lynxSearchLongVideo;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS197S1100000_21(LynxSearchLongVideoV2 lynxSearchLongVideoV2, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = lynxSearchLongVideoV2;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS197S1100000_21(String str, C869130XwS c869130XwS, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = c869130XwS;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS197S1100000_21(String str, C869140XwT c869140XwT, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = c869140XwT;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS197S1100000_21(String str, LynxSearchHorizontal lynxSearchHorizontal, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = lynxSearchHorizontal;
    }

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
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS197S1100000_21 aLambdaS197S1100000_21) {
        ((ServiceInfoViewStub) aLambdaS197S1100000_21.l1).LIZLLL(aLambdaS197S1100000_21.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS197S1100000_21 aLambdaS197S1100000_21) {
        ((C883110Ydu) ((LynxSearchLongVideo) aLambdaS197S1100000_21.l1).mView).setObjectFit(aLambdaS197S1100000_21.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS197S1100000_21 aLambdaS197S1100000_21) {
        ((C883110Ydu) ((LynxSearchLongVideo) aLambdaS197S1100000_21.l1).mView).setPoster(aLambdaS197S1100000_21.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS197S1100000_21 aLambdaS197S1100000_21) {
        ((SearchLongVideoV2ForLynx) ((LynxSearchLongVideoV2) aLambdaS197S1100000_21.l1).mView).setObjectFit(aLambdaS197S1100000_21.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS197S1100000_21 aLambdaS197S1100000_21) {
        final Context context = ((BaseSearchProductOnlyViewHolder) aLambdaS197S1100000_21.l1).getContext();
        final C0YJE c0yje = ((BaseSearchProductOnlyViewHolder) aLambdaS197S1100000_21.l1).M;
        final BaseSearchProductOnlyViewHolder baseSearchProductOnlyViewHolder = (BaseSearchProductOnlyViewHolder) aLambdaS197S1100000_21.l1;
        final String str = aLambdaS197S1100000_21.s0;
        return new CommodityContentRecommendListener(str, context, c0yje) { // from class: X.0YJa
            @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.CommodityContentRecommendListener, com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener
            public final void LJIIJ(List<String> list) {
                super.LJIIJ(list);
                this.LJIIJJI.n = list;
            }

            @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.CommodityContentRecommendListener, com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener
            public final void LJI(String str2) throws JSONException {
                super.LJI(str2);
                BaseSearchProductOnlyViewHolder baseSearchProductOnlyViewHolder2 = this.LJIIJJI;
                baseSearchProductOnlyViewHolder2.W2(baseSearchProductOnlyViewHolder2.L);
            }

            @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.CommodityContentRecommendListener, com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener
            public final void LJII(List<String> list) {
                super.LJII(list);
                this.LJIIJJI.x0(list);
            }

            @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.CommodityContentRecommendListener, com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener
            public final void onIconRecommendAreaShopClick(String str2) throws JSONException {
                super.onIconRecommendAreaShopClick(str2);
                BaseSearchProductOnlyViewHolder baseSearchProductOnlyViewHolder2 = this.LJIIJJI;
                baseSearchProductOnlyViewHolder2.W2(baseSearchProductOnlyViewHolder2.L);
            }

            @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.CommodityContentRecommendListener, com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener
            public final void LIZJ(ShopInfo shopInfo) throws JSONException {
                ISearchAdGraphicsCommodityDelegate iSearchAdGraphicsCommodityDelegate;
                Intrinsics.checkNotNullParameter(shopInfo, "shopInfo");
                super.LIZJ(shopInfo);
                BaseSearchProductOnlyViewHolder baseSearchProductOnlyViewHolder2 = this.LJIIJJI;
                baseSearchProductOnlyViewHolder2.W2(baseSearchProductOnlyViewHolder2.L);
                if (this.LJIIJJI.z2() && (iSearchAdGraphicsCommodityDelegate = this.LJIIJJI.F) != null) {
                    iSearchAdGraphicsCommodityDelegate.LIZIZ();
                }
            }

            {
                super(context, c0yje, this.LJIIJJI, null, str);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS197S1100000_21 aLambdaS197S1100000_21) {
        final Context context = ((C0YKB) aLambdaS197S1100000_21.l1).getContext();
        C0YKB c0ykb = (C0YKB) aLambdaS197S1100000_21.l1;
        final C0YJK c0yjk = c0ykb.p;
        final Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> function2K2 = c0ykb.K2();
        final C0YKB c0ykb2 = (C0YKB) aLambdaS197S1100000_21.l1;
        final String str = aLambdaS197S1100000_21.s0;
        return new CommodityContentRecommendListener(str, context, c0yjk, function2K2) { // from class: X.0YJf
            @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.CommodityContentRecommendListener, com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener
            public final void LJIIJ(List<String> list) {
                super.LJIIJ(list);
                this.LJIIJJI.v = list;
            }

            @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.CommodityContentRecommendListener, com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener
            public final void LIZJ(ShopInfo shopInfo) throws JSONException {
                Intrinsics.checkNotNullParameter(shopInfo, "shopInfo");
                super.LIZJ(shopInfo);
                this.LJIIJJI.getClass();
            }

            {
                super(context, c0yjk, this.LJIIJJI, function2K2, str);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS197S1100000_21 aLambdaS197S1100000_21) {
        ((SearchHorizontalForLynx) ((LynxSearchHorizontal) aLambdaS197S1100000_21.l1).getView()).setScrollMonitorTag(aLambdaS197S1100000_21.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS197S1100000_21 aLambdaS197S1100000_21) {
        ((C883110Ydu) ((LynxSearchLongVideo) aLambdaS197S1100000_21.l1).mView).setSessionId(Integer.parseInt(aLambdaS197S1100000_21.s0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS197S1100000_21 aLambdaS197S1100000_21) {
        ((SearchLongVideoV2ForLynx) ((LynxSearchLongVideoV2) aLambdaS197S1100000_21.l1).mView).setSessionId(Integer.parseInt(aLambdaS197S1100000_21.s0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS197S1100000_21 aLambdaS197S1100000_21) {
        final Context context = ((C0YKA) aLambdaS197S1100000_21.l1).getContext();
        C0YKA c0yka = (C0YKA) aLambdaS197S1100000_21.l1;
        final C0YJK c0yjk = c0yka.p;
        final Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> function2K2 = c0yka.K2();
        final C0YKA c0yka2 = (C0YKA) aLambdaS197S1100000_21.l1;
        final String str = aLambdaS197S1100000_21.s0;
        return new CommodityContentRecommendListener(str, context, c0yjk, function2K2) { // from class: X.0YJg
            @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.CommodityContentRecommendListener, com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener
            public final void LJIIJ(List<String> list) {
                super.LJIIJ(list);
                this.LJIIJJI.v = list;
            }

            @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.CommodityContentRecommendListener, com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener
            public final void LIZJ(ShopInfo shopInfo) throws JSONException {
                Intrinsics.checkNotNullParameter(shopInfo, "shopInfo");
                super.LIZJ(shopInfo);
                this.LJIIJJI.getClass();
            }

            {
                super(context, c0yjk, this.LJIIJJI, function2K2, str);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS197S1100000_21 aLambdaS197S1100000_21) {
        final Context context = ((SearchLiveCommoditySingleViewHolder) aLambdaS197S1100000_21.l1).getContext();
        SearchLiveCommoditySingleViewHolder searchLiveCommoditySingleViewHolder = (SearchLiveCommoditySingleViewHolder) aLambdaS197S1100000_21.l1;
        final C0YJL c0yjl = searchLiveCommoditySingleViewHolder.C;
        final Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> function2N2 = searchLiveCommoditySingleViewHolder.N2();
        final SearchLiveCommoditySingleViewHolder searchLiveCommoditySingleViewHolder2 = (SearchLiveCommoditySingleViewHolder) aLambdaS197S1100000_21.l1;
        final String str = aLambdaS197S1100000_21.s0;
        return new CommodityContentRecommendListener(str, context, c0yjl, function2N2) { // from class: X.0YJc
            @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.CommodityContentRecommendListener, com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener
            public final void LJIIJ(List<String> list) {
                super.LJIIJ(list);
                this.LJIIJJI.E = list;
            }

            @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.CommodityContentRecommendListener, com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener
            public final void LJI(String str2) throws JSONException {
                super.LJI(str2);
                this.LJIIJJI.I2();
            }

            @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.CommodityContentRecommendListener, com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener
            public final void onIconRecommendAreaShopClick(String str2) throws JSONException {
                super.onIconRecommendAreaShopClick(str2);
                this.LJIIJJI.I2();
            }

            @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.CommodityContentRecommendListener, com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener
            public final void LIZJ(ShopInfo shopInfo) throws JSONException {
                Intrinsics.checkNotNullParameter(shopInfo, "shopInfo");
                super.LIZJ(shopInfo);
                this.LJIIJJI.I2();
                this.LJIIJJI.M2();
            }

            {
                super(context, c0yjl, this.LJIIJJI, function2N2, str);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS197S1100000_21 aLambdaS197S1100000_21) {
        final Context context = ((C0YK9) aLambdaS197S1100000_21.l1).getContext();
        C0YK9 c0yk9 = (C0YK9) aLambdaS197S1100000_21.l1;
        final C0YJK c0yjk = c0yk9.p;
        final Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> function2L2 = c0yk9.L2();
        final C0YK9 c0yk92 = (C0YK9) aLambdaS197S1100000_21.l1;
        final String str = aLambdaS197S1100000_21.s0;
        return new CommodityContentRecommendListener(str, context, c0yjk, function2L2) { // from class: X.0YJd
            @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.CommodityContentRecommendListener, com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener
            public final void LJIIJ(List<String> list) {
                super.LJIIJ(list);
                this.LJIIJJI.v = list;
            }

            @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.CommodityContentRecommendListener, com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener
            public final void LJI(String str2) throws JSONException {
                super.LJI(str2);
                this.LJIIJJI.H2();
            }

            @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.CommodityContentRecommendListener, com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener
            public final void onIconRecommendAreaShopClick(String str2) throws JSONException {
                super.onIconRecommendAreaShopClick(str2);
                this.LJIIJJI.H2();
            }

            @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.CommodityContentRecommendListener, com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener
            public final void LIZJ(ShopInfo shopInfo) throws JSONException {
                Intrinsics.checkNotNullParameter(shopInfo, "shopInfo");
                super.LIZJ(shopInfo);
                this.LJIIJJI.H2();
                this.LJIIJJI.K2();
            }

            {
                super(context, c0yjk, this.LJIIJJI, function2L2, str);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS197S1100000_21 aLambdaS197S1100000_21) {
        final Context context = ((C876390YJm) aLambdaS197S1100000_21.l1).getContext();
        final C0YJM c0yjm = ((C876390YJm) aLambdaS197S1100000_21.l1).z;
        final C876390YJm c876390YJm = (C876390YJm) aLambdaS197S1100000_21.l1;
        final String str = aLambdaS197S1100000_21.s0;
        return new CommodityContentRecommendListener(str, context, c0yjm) { // from class: X.0YJl
            @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.CommodityContentRecommendListener, com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener
            public final void LIZIZ(MarketRecommendInfo marketInfo) {
                Intrinsics.checkNotNullParameter(marketInfo, "marketInfo");
                C876390YJm c876390YJm2 = this.LJIIJJI;
                ISearchCommodityMobHelper.DefaultImpls.mobClick$default(c876390YJm2.z, "click_shop", null, c876390YJm2.J2(), 2, null);
                C876390YJm c876390YJm3 = this.LJIIJJI;
                String schema = marketInfo.getSchema();
                if (schema == null) {
                    schema = "";
                }
                c876390YJm3.L2(schema);
            }

            {
                super(context, c0yjm, this.LJIIJJI, null, str);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS197S1100000_21 aLambdaS197S1100000_21) {
        int i = C875110YEo.A;
        SearchCommodityUserViewHolder searchCommodityUserViewHolder = (SearchCommodityUserViewHolder) aLambdaS197S1100000_21.l1;
        return C875150YEs.LIZJ(searchCommodityUserViewHolder.C, searchCommodityUserViewHolder.y, searchCommodityUserViewHolder.z, searchCommodityUserViewHolder.x, searchCommodityUserViewHolder.G, 0.0f, aLambdaS197S1100000_21.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS197S1100000_21 aLambdaS197S1100000_21) {
        String strValueOf;
        if (((AwemeRawAd) aLambdaS197S1100000_21.l1).getCreativeId() == null) {
            strValueOf = "";
        } else {
            strValueOf = String.valueOf(((AwemeRawAd) aLambdaS197S1100000_21.l1).getCreativeId());
        }
        C0YUT.LIZ(strValueOf, aLambdaS197S1100000_21.s0, ((AwemeRawAd) aLambdaS197S1100000_21.l1).getLogExtra());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS197S1100000_21 aLambdaS197S1100000_21) throws Throwable {
        SearchCommodityUserViewHolder searchCommodityUserViewHolder = (SearchCommodityUserViewHolder) aLambdaS197S1100000_21.l1;
        FrameLayout parent = searchCommodityUserViewHolder.B;
        C875680YGt c875680YGt = searchCommodityUserViewHolder.G;
        Integer num = searchCommodityUserViewHolder.A;
        String str = aLambdaS197S1100000_21.s0;
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d31cc, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C875650YGq(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, searchCommodityUserViewHolder, c875680YGt, num, str);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS197S1100000_21 aLambdaS197S1100000_21) {
        Set<SearchAsyncInflater> set = C870190XyA.LIZ;
        String str = aLambdaS197S1100000_21.s0;
        if (str == null) {
            str = "";
        }
        C870190XyA.LIZ(str);
        C869130XwS c869130XwS = (C869130XwS) aLambdaS197S1100000_21.l1;
        c869130XwS.getClass();
        FollowFeedLayout followFeedLayout = new FollowFeedLayout(c869130XwS.z.getContext());
        followFeedLayout.setOrientation(1);
        SearchLifeVideoVH searchLifeVideoVH = new SearchLifeVideoVH(followFeedLayout, c869130XwS.A);
        C870190XyA.LIZIZ = false;
        C870190XyA.LIZJ = "";
        C870190XyA.LIZLLL = "";
        return searchLifeVideoVH;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS197S1100000_21 aLambdaS197S1100000_21) {
        Set<C0Y3F> setLIZIZ = ((SearchVideoListenerDelegate) aLambdaS197S1100000_21.l1).LIZIZ();
        String str = aLambdaS197S1100000_21.s0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLIZIZ, 10));
        Iterator<T> it = setLIZIZ.iterator();
        while (it.hasNext()) {
            ((C0Y3G) it.next()).onPausePlay(str);
            arrayList.add(Unit.INSTANCE);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS197S1100000_21 aLambdaS197S1100000_21) {
        Set<C0Y3F> setLIZIZ = ((SearchVideoListenerDelegate) aLambdaS197S1100000_21.l1).LIZIZ();
        String str = aLambdaS197S1100000_21.s0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLIZIZ, 10));
        Iterator<T> it = setLIZIZ.iterator();
        while (it.hasNext()) {
            ((C0Y3G) it.next()).onPlayCompletedFirstTime(str);
            arrayList.add(Unit.INSTANCE);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS197S1100000_21 aLambdaS197S1100000_21) {
        Set<C0Y3F> setLIZIZ = ((SearchVideoListenerDelegate) aLambdaS197S1100000_21.l1).LIZIZ();
        String str = aLambdaS197S1100000_21.s0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLIZIZ, 10));
        Iterator<T> it = setLIZIZ.iterator();
        while (it.hasNext()) {
            ((C0Y3G) it.next()).onPlayPause(str);
            arrayList.add(Unit.INSTANCE);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS197S1100000_21 aLambdaS197S1100000_21) {
        Set<C0Y3F> setLIZIZ = ((SearchVideoListenerDelegate) aLambdaS197S1100000_21.l1).LIZIZ();
        String str = aLambdaS197S1100000_21.s0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLIZIZ, 10));
        Iterator<T> it = setLIZIZ.iterator();
        while (it.hasNext()) {
            ((C0Y3G) it.next()).onPlayPrepare(str);
            arrayList.add(Unit.INSTANCE);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS197S1100000_21 aLambdaS197S1100000_21) {
        Set<C0Y3F> setLIZIZ = ((SearchVideoListenerDelegate) aLambdaS197S1100000_21.l1).LIZIZ();
        String str = aLambdaS197S1100000_21.s0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLIZIZ, 10));
        Iterator<T> it = setLIZIZ.iterator();
        while (it.hasNext()) {
            ((C0Y3G) it.next()).onPlayRelease(str);
            arrayList.add(Unit.INSTANCE);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS197S1100000_21 aLambdaS197S1100000_21) {
        Set<C0Y3F> setLIZIZ = ((SearchVideoListenerDelegate) aLambdaS197S1100000_21.l1).LIZIZ();
        String str = aLambdaS197S1100000_21.s0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLIZIZ, 10));
        Iterator<T> it = setLIZIZ.iterator();
        while (it.hasNext()) {
            ((C0Y3G) it.next()).onPlayStop(str);
            arrayList.add(Unit.INSTANCE);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS197S1100000_21 aLambdaS197S1100000_21) {
        Set<C0Y3F> setLIZIZ = ((SearchVideoListenerDelegate) aLambdaS197S1100000_21.l1).LIZIZ();
        String str = aLambdaS197S1100000_21.s0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLIZIZ, 10));
        Iterator<T> it = setLIZIZ.iterator();
        while (it.hasNext()) {
            ((C0Y3G) it.next()).onPlaying(str);
            arrayList.add(Unit.INSTANCE);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS197S1100000_21 aLambdaS197S1100000_21) {
        Set<C0Y3F> setLIZIZ = ((SearchVideoListenerDelegate) aLambdaS197S1100000_21.l1).LIZIZ();
        String str = aLambdaS197S1100000_21.s0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLIZIZ, 10));
        Iterator<T> it = setLIZIZ.iterator();
        while (it.hasNext()) {
            ((C0Y3F) it.next()).onPreparePlay(str);
            arrayList.add(Unit.INSTANCE);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS197S1100000_21 aLambdaS197S1100000_21) {
        Set<C0Y3F> setLIZIZ = ((SearchVideoListenerDelegate) aLambdaS197S1100000_21.l1).LIZIZ();
        String str = aLambdaS197S1100000_21.s0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLIZIZ, 10));
        Iterator<T> it = setLIZIZ.iterator();
        while (it.hasNext()) {
            ((C0Y3G) it.next()).onRenderFirstFrameFromResume(str);
            arrayList.add(Unit.INSTANCE);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS197S1100000_21 aLambdaS197S1100000_21) {
        Set<C0Y3F> setLIZIZ = ((SearchVideoListenerDelegate) aLambdaS197S1100000_21.l1).LIZIZ();
        String str = aLambdaS197S1100000_21.s0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLIZIZ, 10));
        Iterator<T> it = setLIZIZ.iterator();
        while (it.hasNext()) {
            ((C0Y3G) it.next()).onResumePlay(str);
            arrayList.add(Unit.INSTANCE);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS197S1100000_21 aLambdaS197S1100000_21) {
        final Context context = ((SearchLiveCommodityDoubleViewHolder) aLambdaS197S1100000_21.l1).getContext();
        final C0YJL c0yjlD2 = ((SearchLiveCommodityDoubleViewHolder) aLambdaS197S1100000_21.l1).D2();
        final Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> function2O2 = ((SearchLiveCommodityDoubleViewHolder) aLambdaS197S1100000_21.l1).O2();
        final SearchLiveCommodityDoubleViewHolder searchLiveCommodityDoubleViewHolder = (SearchLiveCommodityDoubleViewHolder) aLambdaS197S1100000_21.l1;
        final String str = aLambdaS197S1100000_21.s0;
        return new CommodityContentRecommendListener(str, context, c0yjlD2, function2O2) { // from class: X.0YJb
            @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.CommodityContentRecommendListener, com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener
            public final void LJIIJ(List<String> list) {
                super.LJIIJ(list);
                this.LJIIJJI.E = list;
            }

            @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.CommodityContentRecommendListener, com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener
            public final void LJI(String str2) throws JSONException {
                super.LJI(str2);
                this.LJIIJJI.I2();
            }

            @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.CommodityContentRecommendListener, com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener
            public final void onIconRecommendAreaShopClick(String str2) throws JSONException {
                super.onIconRecommendAreaShopClick(str2);
                this.LJIIJJI.I2();
            }

            @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.CommodityContentRecommendListener, com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener
            public final void LIZJ(ShopInfo shopInfo) throws JSONException {
                Intrinsics.checkNotNullParameter(shopInfo, "shopInfo");
                super.LIZJ(shopInfo);
                this.LJIIJJI.I2();
                this.LJIIJJI.N2();
            }

            {
                super(context, c0yjlD2, this.LJIIJJI, function2O2, str);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS197S1100000_21 aLambdaS197S1100000_21) {
        final Context context = ((C0YKC) aLambdaS197S1100000_21.l1).getContext();
        final C0YJK c0yjkA2 = ((C0YKC) aLambdaS197S1100000_21.l1).A2();
        final Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> function2L2 = ((C0YKC) aLambdaS197S1100000_21.l1).L2();
        final C0YKC c0ykc = (C0YKC) aLambdaS197S1100000_21.l1;
        final String str = aLambdaS197S1100000_21.s0;
        return new CommodityContentRecommendListener(str, context, c0yjkA2, function2L2) { // from class: X.0YJe
            @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.CommodityContentRecommendListener, com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener
            public final void LJI(String str2) throws JSONException {
                super.LJI(str2);
                this.LJIIJJI.H2();
            }

            @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.CommodityContentRecommendListener, com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener
            public final void onIconRecommendAreaShopClick(String str2) throws JSONException {
                super.onIconRecommendAreaShopClick(str2);
                this.LJIIJJI.H2();
            }

            @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.CommodityContentRecommendListener, com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener
            public final void LIZJ(ShopInfo shopInfo) throws JSONException {
                Intrinsics.checkNotNullParameter(shopInfo, "shopInfo");
                super.LIZJ(shopInfo);
                this.LJIIJJI.H2();
                this.LJIIJJI.K2();
            }

            {
                super(context, c0yjkA2, this.LJIIJJI, function2L2, str);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS197S1100000_21 aLambdaS197S1100000_21) {
        final ViewGroup viewGroup;
        Set<SearchAsyncInflater> set = C870190XyA.LIZ;
        String str = aLambdaS197S1100000_21.s0;
        if (str == null) {
            str = "";
        }
        C870190XyA.LIZ(str);
        C869140XwT c869140XwT = (C869140XwT) aLambdaS197S1100000_21.l1;
        c869140XwT.getClass();
        if (C1219990hkA.LIZ) {
            Context context = c869140XwT.z.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ViewGroup searchVideoCardLayout = new SearchVideoCardLayout(context);
            searchVideoCardLayout.setId(R.id.j8c);
            SceneContextHookUtil.setViewInvokePoint(searchVideoCardLayout, "com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixXiguaComponentCard.createVH()");
            viewGroup = searchVideoCardLayout;
        } else {
            FollowFeedLayout followFeedLayout = new FollowFeedLayout(c869140XwT.z.getContext());
            followFeedLayout.setOrientation(1);
            viewGroup = followFeedLayout;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, new ViewGroup.LayoutParams(-1, -2));
        viewGroup.setImportantForAccessibility(2);
        if (C862270XlO.LIZJ) {
            viewGroup.setPadding(0, (int) C938603ev.LIZ(6), 0, 0);
        } else {
            viewGroup.setPadding(0, (int) C938603ev.LIZ(8), 0, 0);
        }
        viewGroup.setClipToPadding(false);
        final SearchCardParams searchCardParams = c869140XwT.A;
        SearchVideoVH searchVideoVH = new SearchVideoVH(viewGroup, searchCardParams) { // from class: X.0XwB
            @Override // com.ss.android.ugc.aweme.base.card.SearchVideoVH
            public final boolean i2() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.base.card.SearchVideoVH
            public final QUIModule j2() {
                View itemView = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                return new SearchXiGuaVideoRootModule(itemView, this.a);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewGroup, searchCardParams);
                Intrinsics.checkNotNullParameter(viewGroup, "itemView");
                Intrinsics.checkNotNullParameter(searchCardParams, "params");
            }
        };
        C870190XyA.LIZIZ = false;
        C870190XyA.LIZJ = "";
        C870190XyA.LIZLLL = "";
        return searchVideoVH;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS197S1100000_21(ServiceInfoViewStub serviceInfoViewStub, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = serviceInfoViewStub;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS197S1100000_21(C0YKC c0ykc, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = c0ykc;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS197S1100000_21(SearchCommodityUserViewHolder searchCommodityUserViewHolder, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = searchCommodityUserViewHolder;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS197S1100000_21(BaseSearchProductOnlyViewHolder baseSearchProductOnlyViewHolder, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = baseSearchProductOnlyViewHolder;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS197S1100000_21(SearchLiveCommoditySingleViewHolder searchLiveCommoditySingleViewHolder, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = searchLiveCommoditySingleViewHolder;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS197S1100000_21(C0YKB c0ykb, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = c0ykb;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS197S1100000_21(C876390YJm c876390YJm, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = c876390YJm;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS197S1100000_21(SearchLiveCommodityDoubleViewHolder searchLiveCommodityDoubleViewHolder, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = searchLiveCommodityDoubleViewHolder;
        this.s0 = str;
    }
}
