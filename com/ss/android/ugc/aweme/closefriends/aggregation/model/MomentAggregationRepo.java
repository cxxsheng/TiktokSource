package com.ss.android.ugc.aweme.closefriends.aggregation.model;

import X.C959770ayS;
import Y.AConsumerS120S0100000_33;
import Y.AConsumerS97S0100000_9;
import Y.AFunctionS443S0100000_9;
import android.text.TextUtils;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aggregation.AbsAggregatedRepo;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.closefriends.aggregation.model.MomentLoadDirection;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.feed.model.StoryIdStruct;
import com.ss.android.ugc.aweme.feed.model.StoryStruct;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS133S0101000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes28.dex */
public final class MomentAggregationRepo extends AbsAggregatedRepo<StoryGroupStruct> {
    public List<StoryIdStruct> LJIIJJI;
    public final CompositeDisposable LJIIL;
    public final AtomicBoolean LJIILIIL;
    public final HashMap<String, Integer> LJIILJJIL;

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository
    public final boolean LIZ(int i) {
        return false;
    }

    @Override // X.InterfaceC1658610t9c
    public final void onClear() {
        this.LJIIL.clear();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository
    public final void LJIIL(int i) {
        if (ArraysKt___ArraysKt.getOrNull(this.LJII, i) == null) {
            return;
        }
        super.LJIIL(i);
    }

    @Override // com.ss.android.ugc.aweme.aggregation.AbsAggregatedRepo
    public final void LJIILJJIL(int i) {
        String storyId;
        StoryIdStruct storyIdStruct;
        String storyId2;
        StoryIdStruct storyIdStruct2;
        int iMin = Math.min(i + 3, this.LJII.length - 1);
        if (i <= iMin) {
            int i2 = i;
            while (true) {
                if (ArraysKt___ArraysKt.getOrNull(this.LJII, i2) == null) {
                    List<StoryIdStruct> list = this.LJIIJJI;
                    if (list != null && (storyIdStruct2 = (StoryIdStruct) CollectionsKt___CollectionsKt.getOrNull(list, i2)) != null) {
                        storyId2 = storyIdStruct2.getStoryId();
                    } else {
                        storyId2 = null;
                    }
                    LJIILLIIL(storyId2, i2, MomentLoadDirection.LOAD_MORE);
                }
                if (i2 == iMin) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        int iMax = Math.max(0, i - 3);
        int i3 = i - 1;
        if (iMax > i3) {
            return;
        }
        while (true) {
            if (ArraysKt___ArraysKt.getOrNull(this.LJII, i3) == null) {
                List<StoryIdStruct> list2 = this.LJIIJJI;
                if (list2 != null && (storyIdStruct = (StoryIdStruct) CollectionsKt___CollectionsKt.getOrNull(list2, i3)) != null) {
                    storyId = storyIdStruct.getStoryId();
                } else {
                    storyId = null;
                }
                LJIILLIIL(storyId, i3, MomentLoadDirection.LOAD_PRE);
            }
            if (i3 != iMax) {
                i3--;
            } else {
                return;
            }
        }
    }

    public final void LJIIZILJ(StoryGroupStruct response) {
        Aweme story;
        String requestId;
        Intrinsics.checkNotNullParameter(response, "response");
        List<StoryStruct> storyList = response.getStoryList();
        if (storyList != null) {
            int i = 0;
            for (Object obj : storyList) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                StoryStruct storyStruct = (StoryStruct) obj;
                if (storyStruct != null && (story = storyStruct.getStory()) != null) {
                    if (TextUtils.isEmpty(story.getRequestId())) {
                        Aweme aweme = this.LIZ;
                        if (aweme != null) {
                            requestId = aweme.getRequestId();
                        } else {
                            requestId = null;
                        }
                        story.setRequestId(requestId);
                    }
                    int offset = response.getOffset() + i;
                    IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(story.getAid());
                    sb.append(this.LJFF.LIZJ);
                    iRequestIdServiceLJ.LIZJ(offset, StringBuilderCache.release(sb), story.getRequestId());
                }
                i = i2;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.aggregation.AbsAggregatedRepo, com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository
    public final void LIZIZ(String str) {
        String aid;
        String aid2;
        super.LIZIZ(str);
        ArrayList arrayList = new ArrayList();
        List<StoryIdStruct> list = this.LJIIJJI;
        int i = 0;
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (!Intrinsics.areEqual(((StoryIdStruct) obj).getStoryId(), str)) {
                    arrayList2.add(obj);
                }
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                StoryIdStruct storyIdStruct = new StoryIdStruct();
                storyIdStruct.setOffset(i);
                storyIdStruct.setStoryId(((StoryIdStruct) next).getStoryId());
                arrayList.add(storyIdStruct);
                i = i2;
            }
        }
        this.LJIIJJI = arrayList;
        PublishSubject<Pair<String, Integer>> publishSubject = this.LJIIIZ;
        Aweme aweme = this.LIZ;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        publishSubject.onNext(TuplesKt.to(aid, 0));
        PublishSubject<Triple<String, Integer, List<Aweme>>> publishSubject2 = this.LIZLLL;
        Aweme aweme2 = this.LIZ;
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        } else {
            aid2 = null;
        }
        publishSubject2.onNext(new Triple<>(aid2, 0, CollectionsKt___CollectionsKt.toList(ArraysKt___ArraysKt.filterNotNull(this.LJII))));
    }

    public final void LJIILLIIL(final String str, final int i, final MomentLoadDirection momentLoadDirection) {
        if (this.LJIILIIL.get()) {
            PublishSubject<Integer> publishSubject = this.LJIIJ;
            final Function1<Integer, Boolean> function1 = new Function1<Integer, Boolean>() { // from class: com.ss.android.ugc.aweme.closefriends.aggregation.model.MomentAggregationRepo$realLoad$d$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                    boolean z;
                    Integer it = num;
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (it.intValue() != i) {
                        z = true;
                    } else {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
            };
            this.LJIIL.add(publishSubject.filter(new Predicate(function1) { // from class: X.0tZ6
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function1, "function");
                    this.a = function1;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            }).take(1L).subscribe(new AConsumerS120S0100000_33((Function1) new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.closefriends.aggregation.model.MomentAggregationRepo$realLoad$d$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                    this.this$0.LJIILL(str, i, momentLoadDirection);
                    return Unit.INSTANCE;
                }
            }, 30), new AConsumerS120S0100000_33((Function1) AFLambdaS356S0000000_4.get$arr$(CameraPositionSearchWaitTime.DEFAULT), 30)));
            return;
        }
        LJIILL(str, i, momentLoadDirection);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentAggregationRepo(Aweme aweme, String enterFrom, C959770ayS config) {
        StoryGroupStruct storyGroup;
        Object next;
        super(aweme, enterFrom, config);
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LJIIL = new CompositeDisposable();
        int offset = 0;
        this.LJIILIIL = new AtomicBoolean(false);
        this.LJIILJJIL = new HashMap<>();
        Aweme aweme2 = this.LIZ;
        StoryGroupStruct storyGroupStruct = (aweme2 == null || (storyGroupStruct = aweme2.getStoryGroup()) == null) ? new StoryGroupStruct() : storyGroupStruct;
        LJIIZILJ(storyGroupStruct);
        this.LJIIJJI = storyGroupStruct.getStoryIdList();
        List<StoryStruct> storyList = storyGroupStruct.getStoryList();
        if (storyList != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(storyList, 10));
            Iterator<T> it = storyList.iterator();
            while (it.hasNext()) {
                arrayList.add(((StoryStruct) it.next()).getStory());
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Aweme aweme3 = (Aweme) it2.next();
                List<StoryIdStruct> storyIdList = storyGroupStruct.getStoryIdList();
                if (storyIdList != null) {
                    Iterator<T> it3 = storyIdList.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            next = it3.next();
                            if (Intrinsics.areEqual(((StoryIdStruct) next).getStoryId(), aweme3 != null ? aweme3.getAid() : null)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    StoryIdStruct storyIdStruct = (StoryIdStruct) next;
                    if (storyIdStruct != null && storyIdStruct.getOffset() < this.LJI) {
                        this.LJII[storyIdStruct.getOffset()] = aweme3;
                    }
                }
            }
        }
        Aweme aweme4 = this.LIZ;
        if (aweme4 != null && (storyGroup = aweme4.getStoryGroup()) != null) {
            offset = storyGroup.getOffset();
        }
        LJIILJJIL(offset);
    }

    public final void LJIILL(final String str, int i, final MomentLoadDirection momentLoadDirection) {
        String aid;
        int iIntValue;
        final String authorUid;
        String secAuthorUid;
        String strJoinToString$default;
        long jLongValue;
        Long longOrNull;
        if (str == null) {
            return;
        }
        Aweme aweme = (Aweme) ArraysKt___ArraysKt.getOrNull(this.LJII, i);
        Integer numValueOf = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(aid, str) && StringExtKt.isNotNullOrEmpty(str)) {
            this.LJIIJ.onNext(Integer.valueOf(i));
            return;
        }
        Integer num = this.LJIILJJIL.get(str);
        if (num != null && num.intValue() >= 3) {
            return;
        }
        this.LJIILIIL.set(true);
        HashMap<String, Integer> map = this.LJIILJJIL;
        Integer num2 = map.get(str);
        if (num2 != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = 0;
        }
        map.put(str, Integer.valueOf(iIntValue + 1));
        MomentAggregationModel momentAggregationModel = new MomentAggregationModel();
        Aweme aweme2 = this.LIZ;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        Aweme aweme3 = this.LIZ;
        if (aweme3 != null) {
            secAuthorUid = aweme3.getSecAuthorUid();
        } else {
            secAuthorUid = null;
        }
        List<StoryIdStruct> list = this.LJIIJJI;
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((StoryIdStruct) it.next()).getStoryId());
            }
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        } else {
            strJoinToString$default = null;
        }
        final String str2 = secAuthorUid;
        final String str3 = strJoinToString$default;
        new Object(authorUid, str2, momentLoadDirection, str, str3) { // from class: X.0tZ3
            public final String LIZ;
            public final String LIZIZ;
            public final MomentLoadDirection LIZJ;
            public final String LIZLLL;
            public final int LJ = 0;
            public final String LJFF;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C1674380tZ3)) {
                    return false;
                }
                C1674380tZ3 c1674380tZ3 = (C1674380tZ3) obj;
                return Intrinsics.areEqual(this.LIZ, c1674380tZ3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1674380tZ3.LIZIZ) && this.LIZJ == c1674380tZ3.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1674380tZ3.LIZLLL) && this.LJ == c1674380tZ3.LJ && Intrinsics.areEqual(this.LJFF, c1674380tZ3.LJFF);
            }

            public final int hashCode() {
                String str4 = this.LIZ;
                int iHashCode = (str4 == null ? 0 : str4.hashCode()) * 31;
                String str5 = this.LIZIZ;
                int iHashCode2 = (iHashCode + (str5 == null ? 0 : str5.hashCode())) * 31;
                MomentLoadDirection momentLoadDirection2 = this.LIZJ;
                int iHashCode3 = (iHashCode2 + (momentLoadDirection2 == null ? 0 : momentLoadDirection2.hashCode())) * 31;
                String str6 = this.LIZLLL;
                int iHashCode4 = (((iHashCode3 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.LJ) * 31;
                String str7 = this.LJFF;
                return iHashCode4 + (str7 != null ? str7.hashCode() : 0);
            }

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MomentAggregationQueryParam(toUid=");
                sb.append(this.LIZ);
                sb.append(", toSecUid=");
                sb.append(this.LIZIZ);
                sb.append(", direct=");
                sb.append(this.LIZJ);
                sb.append(", awemeId=");
                sb.append(this.LIZLLL);
                sb.append(", enterFrom=");
                sb.append(this.LJ);
                sb.append(", itemIdList=");
                sb.append(this.LJFF);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            {
                this.LIZ = authorUid;
                this.LIZIZ = str2;
                this.LIZJ = momentLoadDirection;
                this.LIZLLL = str;
                this.LJFF = str3;
            }
        };
        MomentFeedGroupApi momentFeedGroupApi = (MomentFeedGroupApi) momentAggregationModel.LIZ.getValue();
        long jLongValue2 = 0;
        if (authorUid != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(authorUid)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        Long lValueOf = Long.valueOf(jLongValue);
        if (momentLoadDirection != null) {
            numValueOf = Integer.valueOf(momentLoadDirection.getValue());
        }
        Long longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(str);
        if (longOrNull2 != null) {
            jLongValue2 = longOrNull2.longValue();
        }
        Observable<R> map2 = momentFeedGroupApi.getCfFeedGroup(lValueOf, secAuthorUid, numValueOf, Long.valueOf(jLongValue2), 0, strJoinToString$default).doOnError(new AConsumerS97S0100000_9(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.closefriends.aggregation.model.MomentAggregationModel$getMomentAggregationFeed$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                int statusCode;
                Throwable th2 = th;
                if (th2 instanceof ApiServerException) {
                    statusCode = ((ApiException) th2).getErrorCode();
                } else if (th2 instanceof CronetIOException) {
                    statusCode = ((CronetIOException) th2).getStatusCode();
                } else {
                    statusCode = 0;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get close moment feed fail,errorCode: ");
                sb.append(statusCode);
                sb.append(", msg: ");
                sb.append(th2.getMessage());
                CrashlyticsWrapper.log("MomentAggregationModel", StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        }, 11)).map(new AFunctionS443S0100000_9(AFLambdaS387S0000000_29.get$arr$(38), 1));
        Intrinsics.checkNotNullExpressionValue(map2, "map(...)");
        this.LJIIL.add(map2.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS133S0101000_33(this, i, 9), 30), new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, 171), 30)));
    }
}
