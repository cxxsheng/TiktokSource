package kotlin.jvm.internal;

import X.C0JX5;
import X.C0RK7;
import X.C1316590kFy;
import X.C1317500kHR;
import X.C1331960kel;
import X.C1334710kjC;
import X.C1335950klC;
import X.C1336870kmg;
import X.C1339450kqq;
import X.C331201Ad;
import X.C526200Kdb;
import X.InterfaceC1330760kcp;
import Y.AComparatorS81S0000000_28;
import android.view.View;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.core.UsageStatistic;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedMusicCoverPresenterNew;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.panel.trends.TrendsDetailFeedPanel;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment;
import com.ss.android.ugc.aweme.trends.network.TrendsDetail;
import com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData;
import com.ss.ugc.aweme.TrendsInfo;
import com.ss.ugc.aweme.TrendsMaterial;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.LongRange;

/* loaded from: classes22.dex */
public class ALambdaS37S0200100_28 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS37S0200100_28 aLambdaS37S0200100_28, Object obj) {
        ((TrendsDetailFeedPanel) aLambdaS37S0200100_28.l1).Q(true, aLambdaS37S0200100_28.j2, (C1335950klC) obj);
        ((C1339450kqq) aLambdaS37S0200100_28.l0).close();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS37S0200100_28 aLambdaS37S0200100_28, Object obj) {
        TrendsDetailFeedPanel trendsDetailFeedPanel = (TrendsDetailFeedPanel) aLambdaS37S0200100_28.l1;
        long j = aLambdaS37S0200100_28.j2;
        Intrinsics.checkNotNull((Throwable) obj);
        trendsDetailFeedPanel.M();
        trendsDetailFeedPanel.P(0, j, true);
        ((C1339450kqq) aLambdaS37S0200100_28.l0).close();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS37S0200100_28 aLambdaS37S0200100_28, Object obj) {
        ((TrendsDetailFeedPanel) aLambdaS37S0200100_28.l1).Q(false, aLambdaS37S0200100_28.j2, (C1335950klC) obj);
        ((C1339450kqq) aLambdaS37S0200100_28.l0).close();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS37S0200100_28 aLambdaS37S0200100_28, Object obj) {
        TrendsDetailFeedPanel trendsDetailFeedPanel = (TrendsDetailFeedPanel) aLambdaS37S0200100_28.l1;
        long j = aLambdaS37S0200100_28.j2;
        Intrinsics.checkNotNull((Throwable) obj);
        trendsDetailFeedPanel.L();
        trendsDetailFeedPanel.P(0, j, false);
        ((C1339450kqq) aLambdaS37S0200100_28.l0).close();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS37S0200100_28 aLambdaS37S0200100_28, Object obj) {
        List listEmptyList;
        long jLongValue = ((Number) obj).longValue();
        List list = (List) ((Map) aLambdaS37S0200100_28.l0).get(Long.valueOf(jLongValue));
        if (list == null || (listEmptyList = CollectionsKt___CollectionsKt.sortedWith(list, new AComparatorS81S0000000_28(2))) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        LongRange longRange = new LongRange(jLongValue, aLambdaS37S0200100_28.j2 + jLongValue);
        ((UsageStatistic) aLambdaS37S0200100_28.l1).getClass();
        return new C1317500kHR(jLongValue, UsageStatistic.LJFF(listEmptyList, longRange), listEmptyList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS37S0200100_28 aLambdaS37S0200100_28, Object obj) {
        Music music;
        Aweme aweme;
        if (((Boolean) obj).booleanValue() || (((aweme = ((FeedMusicCoverPresenterNew) aLambdaS37S0200100_28.l1).K) != null && aweme.flashMobTrends == 1) || C331201Ad.LIZ || C1336870kmg.LIZ())) {
            FeedMusicCoverPresenterNew feedMusicCoverPresenterNew = (FeedMusicCoverPresenterNew) aLambdaS37S0200100_28.l1;
            View view = (View) aLambdaS37S0200100_28.l0;
            Aweme aweme2 = feedMusicCoverPresenterNew.K;
            if (aweme2 != null) {
                music = aweme2.getMusic();
            } else {
                music = null;
            }
            FeedMusicCoverPresenterNew.LJJLIIIJJIZ(feedMusicCoverPresenterNew, view, music, aLambdaS37S0200100_28.j2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS37S0200100_28 aLambdaS37S0200100_28, Object obj) {
        ToolsLogUtil.e(C0RK7.LIZIZ, "HalfMovieDetailFragment showError, getVideoFeatures onError");
        ((C0JX5) aLambdaS37S0200100_28.l0).monitorFetchVideoFeatures(((HalfStickerPropDetailFragment) aLambdaS37S0200100_28.l1).getAwemeId(), "effect_detail_page", false, System.currentTimeMillis() - aLambdaS37S0200100_28.j2, -1, ((Throwable) obj).getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS37S0200100_28 aLambdaS37S0200100_28, Object obj) {
        String imprId;
        boolean z;
        TrendsInfo trendsInfo;
        List<TrendsMaterial> list;
        C1334710kjC param = (C1334710kjC) obj;
        Intrinsics.checkNotNullParameter(param, "param");
        LogPbBean logPb = ((TrendsDetail) aLambdaS37S0200100_28.l1).getLogPb();
        if (logPb != null) {
            imprId = logPb.getImprId();
        } else {
            imprId = null;
        }
        param.LJI = imprId;
        param.LIZ = 0;
        param.LJFF = aLambdaS37S0200100_28.j2;
        String useSameAction = ((TrendsDetail) aLambdaS37S0200100_28.l1).getUseSameAction();
        if (useSameAction != null && useSameAction.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        param.LJ = z;
        TrendsDetailActivityPageData trendsDetailActivityPageData = (TrendsDetailActivityPageData) aLambdaS37S0200100_28.l0;
        if (trendsDetailActivityPageData != null && (trendsInfo = trendsDetailActivityPageData.getTrendsInfo()) != null && (list = trendsInfo.trendsMaterials) != null) {
            param.LJIIIZ = list.size();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                String str = ((TrendsMaterial) obj2).buttonSchema;
                if (str == null || str.length() == 0) {
                    arrayList.add(obj2);
                }
            }
            param.LJIIJ = arrayList.size();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS37S0200100_28 aLambdaS37S0200100_28, Object obj) {
        boolean z;
        C1331960kel c1331960kel;
        C526200Kdb c526200Kdb = (C526200Kdb) obj;
        if (c526200Kdb.LIZIZ() == 0) {
            ((HalfStickerPropDetailFragment) aLambdaS37S0200100_28.l1).featuresJson = c526200Kdb.LIZ();
            List<InterfaceC1330760kcp> list = ((HalfStickerPropDetailFragment) aLambdaS37S0200100_28.l1).mFragments;
            Intrinsics.checkNotNullExpressionValue(list, "access$getMFragments$p$s1564553998(...)");
            HalfStickerPropDetailFragment halfStickerPropDetailFragment = (HalfStickerPropDetailFragment) aLambdaS37S0200100_28.l1;
            for (InterfaceC1330760kcp interfaceC1330760kcp : list) {
                if ((interfaceC1330760kcp instanceof C1331960kel) && (c1331960kel = (C1331960kel) interfaceC1330760kcp) != null) {
                    c1331960kel.V = halfStickerPropDetailFragment.featuresJson;
                }
            }
            C0JX5 c0jx5 = (C0JX5) aLambdaS37S0200100_28.l0;
            String awemeId = ((HalfStickerPropDetailFragment) aLambdaS37S0200100_28.l1).getAwemeId();
            String strLIZ = c526200Kdb.LIZ();
            if (strLIZ != null && strLIZ.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            c0jx5.monitorFetchVideoFeatures(awemeId, "effect_detail_page", !z, System.currentTimeMillis() - aLambdaS37S0200100_28.j2, 0, null);
        } else {
            ((C0JX5) aLambdaS37S0200100_28.l0).monitorFetchVideoFeatures(((HalfStickerPropDetailFragment) aLambdaS37S0200100_28.l1).getAwemeId(), "effect_detail_page", false, System.currentTimeMillis() - aLambdaS37S0200100_28.j2, c526200Kdb.LIZIZ(), c526200Kdb.LIZJ());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS37S0200100_28) (LINE:67239943) kotlin.jvm.internal.ALambdaS37S0200100_28.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS37S0200100_28(Map map, Map<Long, List<C1316590kFy>> map2, long j, UsageStatistic usageStatistic) {
        Object obj;
        super(1);
        this.$t = usageStatistic;
        this.l0 = map;
        this.j2 = map2;
        this.l1 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS37S0200100_28(TrendsDetail trendsDetail, long j, TrendsDetailActivityPageData trendsDetailActivityPageData, int i) {
        super(1);
        this.$t = i;
        this.l1 = trendsDetail;
        this.j2 = j;
        this.l0 = trendsDetailActivityPageData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS37S0200100_28(HalfStickerPropDetailFragment halfStickerPropDetailFragment, C0JX5 c0jx5, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = halfStickerPropDetailFragment;
        this.l0 = c0jx5;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS37S0200100_28(FeedMusicCoverPresenterNew feedMusicCoverPresenterNew, View view, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = feedMusicCoverPresenterNew;
        this.l0 = view;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS37S0200100_28(TrendsDetailFeedPanel trendsDetailFeedPanel, long j, C1339450kqq c1339450kqq, int i) {
        super(1);
        this.$t = i;
        this.l1 = trendsDetailFeedPanel;
        this.j2 = j;
        this.l0 = c1339450kqq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS37S0200100_28(C0JX5 c0jx5, HalfStickerPropDetailFragment halfStickerPropDetailFragment, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0jx5;
        this.l1 = halfStickerPropDetailFragment;
        this.j2 = j;
    }
}
