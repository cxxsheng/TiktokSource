package com.ss.android.ugc.aweme.playlet.pocket;

import X.AbstractC554310Lhq;
import X.C1696280u8N;
import X.C554320Lhr;
import X.C554370Lhw;
import Y.AConsumerS120S0100000_33;
import Y.AFunctionS465S0100000_33;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.playlet.FeedAdPlayletExtraInfo;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.playlet.commonfeed.PlayletVideoAutoPlayFailDetail;
import com.ss.android.ugc.aweme.playlet.model.PlayletList;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesFlowVM;
import com.ss.ugc.aweme.SeriesOutflowContinuePlayInfo;
import com.ss.ugc.aweme.SeriesPlayDetailInfo;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS12S0000100_4;
import kotlin.jvm.internal.ALambdaS133S0101000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;

/* loaded from: classes28.dex */
public final class SeriesFlowVM extends AbstractC554310Lhq<SeriesFlowDataSet> {
    public final MutableLiveData<String> A;
    public String B;
    public String C;
    public String D;
    public int E;
    public long F;
    public int G;
    public boolean H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final List<Aweme> f11640J;
    public Aweme K;
    public String L;
    public final QLiveData<Boolean> M;
    public final long u;
    public final long v;
    public final long w;
    public final String x;
    public final String y;
    public long z;

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void ll1(HashMap<String, Object> map) {
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final C554370Lhw ql1() {
        return new SeriesFlowDataSet(0);
    }

    public SeriesFlowVM() {
        this(null, 0L, 1L, 0L, null, null);
    }

    public final String Ll1() {
        return this.A.getValue();
    }

    public final long Jl1() {
        Long lValueOf = Long.valueOf(this.w);
        if (lValueOf.longValue() > 0) {
            return lValueOf.longValue();
        }
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final boolean Yk1() {
        if (this.a.LIZIZ && Intrinsics.areEqual(BaseDataFlowViewModel.this.e.getValue(), Boolean.FALSE)) {
            return true;
        }
        return false;
    }

    public final long Hl1() {
        Aweme next;
        SeriesStructV2 seriesStructV2;
        SeriesStatsStruct seriesStatsStruct;
        SeriesStatsStruct seriesStatsStruct2;
        Iterator<Aweme> it = nl1().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                SeriesStructV2 seriesStructV22 = next.seriesInfo;
                if (seriesStructV22 != null && (seriesStatsStruct2 = seriesStructV22.stats) != null && seriesStatsStruct2.currentEpisode > 0) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Aweme aweme = next;
        if (aweme != null && (seriesStructV2 = aweme.seriesInfo) != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
            return seriesStatsStruct.currentEpisode;
        }
        return this.v;
    }

    public final long Il1() {
        Object objPrevious;
        SeriesStructV2 seriesStructV2;
        SeriesStatsStruct seriesStatsStruct;
        SeriesStatsStruct seriesStatsStruct2;
        ArrayList arrayList = (ArrayList) nl1();
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                objPrevious = listIterator.previous();
                SeriesStructV2 seriesStructV22 = ((Aweme) objPrevious).seriesInfo;
                if (seriesStructV22 != null && (seriesStatsStruct2 = seriesStructV22.stats) != null && seriesStatsStruct2.currentEpisode > 0) {
                    break;
                }
            } else {
                objPrevious = null;
                break;
            }
        }
        Aweme aweme = (Aweme) objPrevious;
        if (aweme != null && (seriesStructV2 = aweme.seriesInfo) != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
            return seriesStatsStruct.currentEpisode;
        }
        return this.v;
    }

    public final String Kl1() {
        String str = this.C;
        if (str != null && str.length() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.B);
            sb.append('_');
            sb.append(this.C);
            return StringBuilderCache.release(sb);
        }
        return this.B;
    }

    public final Integer Gl1(long j) {
        return Integer.valueOf(CollectionsKt__CollectionsKt.binarySearch$default(nl1(), 0, 0, new ALambdaS12S0000100_4(j, 5), 3, (Object) null));
    }

    public final Aweme Fl1(String aid) {
        Aweme next;
        Intrinsics.checkNotNullParameter(aid, "aid");
        Iterator<Aweme> it = nl1().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.getAid(), aid)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return next;
    }

    public final boolean Ml1(Aweme aweme) {
        long j;
        Long prevEpisodeRank;
        Long lValueOf;
        if (aweme == null) {
            return false;
        }
        if (aweme.isSeriesContinueAdAweme()) {
            FeedAdPlayletExtraInfo feedAdPlayletExtraInfo = aweme.getFeedAdPlayletExtraInfo();
            if (feedAdPlayletExtraInfo == null || (lValueOf = feedAdPlayletExtraInfo.getNextEpisodeRank()) == null) {
                FeedAdPlayletExtraInfo feedAdPlayletExtraInfo2 = aweme.getFeedAdPlayletExtraInfo();
                if (feedAdPlayletExtraInfo2 == null || (prevEpisodeRank = feedAdPlayletExtraInfo2.getPrevEpisodeRank()) == null) {
                    return false;
                }
                lValueOf = Long.valueOf(prevEpisodeRank.longValue() + 1);
            }
            return new LongRange(Hl1(), Il1()).contains(lValueOf.longValue());
        }
        SeriesPlayDetailInfo seriesPlayDetailInfo = aweme.seriesPlayInfo;
        if (seriesPlayDetailInfo == null) {
            long seriesCurrentEpisode = aweme.getSeriesCurrentEpisode();
            long jHl1 = Hl1();
            long jIl1 = Il1();
            long j2 = seriesCurrentEpisode + 1;
            if (jHl1 > j2 || j2 > jIl1) {
                return false;
            }
            return true;
        }
        SeriesOutflowContinuePlayInfo seriesOutflowContinuePlayInfo = seriesPlayDetailInfo.outflowContinuePlayInfo;
        if (seriesOutflowContinuePlayInfo != null) {
            j = seriesOutflowContinuePlayInfo.nextItemEpisode;
        } else {
            j = -1;
        }
        long jHl12 = Hl1();
        if (j > Il1() || jHl12 > j) {
            return false;
        }
        return true;
    }

    public final boolean Nl1(Aweme aweme) {
        long j;
        Long prevEpisodeRank;
        Long lValueOf;
        if (aweme == null) {
            return false;
        }
        if (aweme.isAd()) {
            FeedAdPlayletExtraInfo feedAdPlayletExtraInfo = aweme.getFeedAdPlayletExtraInfo();
            if (feedAdPlayletExtraInfo == null || (lValueOf = feedAdPlayletExtraInfo.getNextEpisodeRank()) == null) {
                FeedAdPlayletExtraInfo feedAdPlayletExtraInfo2 = aweme.getFeedAdPlayletExtraInfo();
                if (feedAdPlayletExtraInfo2 == null || (prevEpisodeRank = feedAdPlayletExtraInfo2.getPrevEpisodeRank()) == null) {
                    return false;
                }
                lValueOf = Long.valueOf(prevEpisodeRank.longValue() + 2);
            }
            return new LongRange(Hl1(), Il1()).contains(lValueOf.longValue());
        }
        SeriesPlayDetailInfo seriesPlayDetailInfo = aweme.seriesPlayInfo;
        if (seriesPlayDetailInfo == null) {
            long seriesCurrentEpisode = aweme.getSeriesCurrentEpisode();
            long jHl1 = Hl1();
            long jIl1 = Il1();
            long j2 = seriesCurrentEpisode + 2;
            if (jHl1 > j2 || j2 > jIl1) {
                return false;
            }
            return true;
        }
        SeriesOutflowContinuePlayInfo seriesOutflowContinuePlayInfo = seriesPlayDetailInfo.outflowContinuePlayInfo;
        if (seriesOutflowContinuePlayInfo != null) {
            j = seriesOutflowContinuePlayInfo.nextItemEpisode;
        } else {
            j = -1;
        }
        long jHl12 = Hl1();
        long jIl12 = Il1();
        long j3 = j + 1;
        if (jHl12 > j3 || j3 > jIl12) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void kl1(HashMap<String, Object> map) {
        Object obj;
        Object obj2;
        Long l;
        Object obj3;
        Integer num;
        if (!NetworkStateManager.getInstance().LIZ()) {
            xl1();
            this.L = PlayletVideoAutoPlayFailDetail.NETWORK_UNAVAILABLE.getType();
            this.M.postValue(Boolean.FALSE);
            return;
        }
        if (map != null) {
            obj = map.get("disable_insert_ad");
        } else {
            obj = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(obj, ProfileManager.VERSION);
        if (map != null) {
            obj2 = map.get("pre_series_aweme_index");
        } else {
            obj2 = null;
        }
        if (obj2 instanceof Long) {
            l = (Long) obj2;
        } else {
            l = null;
        }
        if (map != null) {
            obj3 = map.get("pre_series_material_type");
        } else {
            obj3 = null;
        }
        if (obj3 instanceof Integer) {
            num = (Integer) obj3;
        } else {
            num = null;
        }
        String value = this.A.getValue();
        if (value == null) {
            value = "";
        }
        this.L = null;
        Observable map2 = C1696280u8N.LIZJ((C1696280u8N) this.I.getValue(), value, this.z, 2, 0, null, Kl1(), zAreEqual ? 1 : 0, Jl1(), 0, this.D, 0, null, 0L, 0, this.E, null, null, this.x, this.y, null, l, num, null, 4832536).doOnError(new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, 561), 74)).map(new AFunctionS465S0100000_33(new ALambdaS133S0101000_33(2, this, 16), 15));
        Intrinsics.checkNotNullExpressionValue(map2, "map(...)");
        map2.subscribe(new Observer<PlayletList>() { // from class: X.0u85
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                this.a.xl1();
            }

            @Override // io.reactivex.Observer
            public final void onNext(PlayletList playletList) {
                PlayletList list = playletList;
                Intrinsics.checkNotNullParameter(list, "list");
                SeriesFlowVM seriesFlowVM = this.a;
                List<Aweme> list2 = list.awemeList;
                boolean z = true;
                if (list.hasMore != 1) {
                    z = false;
                }
                seriesFlowVM.yl1(list2, z);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void ml1(HashMap<String, Object> map) {
        Object obj;
        Object obj2;
        Long l;
        Object obj3;
        Integer num;
        if (!NetworkStateManager.getInstance().LIZ()) {
            bC0();
            this.L = PlayletVideoAutoPlayFailDetail.NETWORK_UNAVAILABLE.getType();
            this.M.postValue(Boolean.FALSE);
            return;
        }
        String value = this.A.getValue();
        if (value == null) {
            value = "";
        }
        this.L = null;
        long j = this.u;
        if (map != null) {
            obj = map.get("disable_insert_ad");
        } else {
            obj = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(obj, ProfileManager.VERSION);
        if (map != null) {
            obj2 = map.get("pre_series_aweme_index");
        } else {
            obj2 = null;
        }
        if (obj2 instanceof Long) {
            l = (Long) obj2;
        } else {
            l = null;
        }
        if (map != null) {
            obj3 = map.get("pre_series_material_type");
        } else {
            obj3 = null;
        }
        if (obj3 instanceof Integer) {
            num = (Integer) obj3;
        } else {
            num = null;
        }
        C1696280u8N.LIZJ((C1696280u8N) this.I.getValue(), value, j, 2, 0, null, Kl1(), zAreEqual ? 1 : 0, Jl1(), 0, this.D, 0, null, 0L, 0, this.E, null, null, this.x, this.y, null, l, num, null, 4832536).doOnError(new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, 562), 74)).map(new AFunctionS465S0100000_33(new ALambdaS917S0100000_33(this, 563), 15)).subscribe(new Observer<PlayletList>() { // from class: X.0u81
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                this.a.bC0();
            }

            @Override // io.reactivex.Observer
            public final void onNext(PlayletList playletList) {
                boolean z;
                PlayletList list = playletList;
                Intrinsics.checkNotNullParameter(list, "list");
                SeriesFlowVM seriesFlowVM = this.a;
                List<Aweme> list2 = list.awemeList;
                boolean z2 = false;
                if (list.hasMore == 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (list.minCursor != 0) {
                    z2 = true;
                }
                seriesFlowVM.Dl1(list2, z, z2);
            }
        });
    }

    public SeriesFlowVM(List<? extends Aweme> list, long j, long j2, long j3, String str, String str2) {
        boolean z;
        SeriesStructV2 seriesStructV2;
        SeriesStatsStruct seriesStatsStruct;
        SeriesStatsStruct seriesStatsStruct2;
        super(new C554320Lhr(false, false, false, false, 31));
        this.u = j;
        this.v = j2;
        this.w = j3;
        this.x = str;
        this.y = str2;
        this.A = new MutableLiveData<>();
        this.B = "";
        this.I = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS331S0000000_33.get$arr$(744));
        this.f11640J = new ArrayList();
        this.M = new QLiveData<>();
        if (list != null) {
            if (!list.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
                SeriesStructV2 seriesStructV22 = ((Aweme) CollectionsKt___CollectionsKt.last((List) arrayList)).seriesInfo;
                if (seriesStructV22 != null && (seriesStatsStruct2 = seriesStructV22.stats) != null && seriesStatsStruct2.currentEpisode < seriesStatsStruct2.updatedToEpisode) {
                    z = true;
                } else {
                    z = false;
                }
                Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
                pl1(arrayList, z, (aweme == null || (seriesStructV2 = aweme.seriesInfo) == null || (seriesStatsStruct = seriesStructV2.stats) == null || seriesStatsStruct.currentEpisode <= 1) ? false : true);
            }
        }
    }
}
