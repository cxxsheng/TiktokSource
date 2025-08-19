package com.ss.android.ugc.aweme.aggregation;

import X.C21629519e6;
import X.C959770ayS;
import Y.AFunctionS465S0100000_33;
import com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ImageUrlStruct;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS133S0101000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes28.dex */
public abstract class AbsAggregatedRepo<T> extends StoryFeedRepository {
    public final C959770ayS LJFF;
    public int LJI;
    public Aweme[] LJII;
    public Integer[] LJIIIIZZ;
    public final PublishSubject<Pair<String, Integer>> LJIIIZ;
    public final PublishSubject<Integer> LJIIJ;

    public abstract void LJIILJJIL(int i);

    @Override // X.InterfaceC1658610t9c
    public final int getTotalCount() {
        return this.LJII.length;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository
    public final List<Aweme> LIZLLL() {
        return ArraysKt___ArraysKt.toList(this.LJII);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository
    public final Observable<Pair<String, Integer>> LJIIJJI() {
        Observable<Pair<String, Integer>> observableSubscribeOn = this.LJIIIZ.subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository
    public final int LJ() {
        if (this.LJFF.LIZIZ) {
            return this.LJII.length;
        }
        Aweme[] awemeArr = this.LJII;
        int length = awemeArr.length;
        int length2 = awemeArr.length;
        for (int i = 0; i < length2; i++) {
            int iLJIILIIL = LJIILIIL(i);
            if (iLJIILIIL > 0) {
                length += iLJIILIIL - 1;
            }
        }
        return length;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository
    public final Aweme LJI(int i) {
        return (Aweme) ArraysKt___ArraysKt.getOrNull(this.LJII, i);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository
    public final Observable<Aweme> LJIIIZ(final int i) {
        Observable<Aweme> observableCreate;
        LJIILJJIL(i);
        final Aweme aweme = (Aweme) ArraysKt___ArraysKt.getOrNull(this.LJII, i);
        if (aweme == null || (observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.023H
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Aweme> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                it.onNext(aweme);
            }
        })) == null) {
            PublishSubject<Integer> publishSubject = this.LJIIJ;
            final Function1<Integer, Boolean> function1 = new Function1<Integer, Boolean>() { // from class: com.ss.android.ugc.aweme.aggregation.AbsAggregatedRepo$loadStory$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                    boolean z;
                    Integer it = num;
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (it.intValue() == i) {
                        z = true;
                    } else {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
            };
            Observable observableFlatMap = publishSubject.filter(new Predicate(function1) { // from class: X.0tZ5
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function1, "function");
                    this.a = function1;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            }).flatMap(new AFunctionS465S0100000_33(new ALambdaS133S0101000_33(this, i, 3), 3));
            Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
            return observableFlatMap;
        }
        return observableCreate;
    }

    public final int LJIILIIL(int i) {
        List<ImageUrlStruct> list;
        if (this.LJFF.LIZIZ) {
            return 0;
        }
        Aweme aweme = (Aweme) ArraysKt___ArraysKt.getOrNull(this.LJII, i);
        if (aweme != null && C21629519e6.LJJJJI(aweme) && (list = aweme.images) != null) {
            return list.size();
        }
        Integer num = (Integer) ArraysKt___ArraysKt.getOrNull(this.LJIIIIZZ, i);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository
    public void LIZIZ(final String str) {
        String aid;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            List mutableList = ArraysKt___ArraysKt.toMutableList(this.LJII);
            Iterator it = mutableList.iterator();
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    Aweme aweme = (Aweme) it.next();
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    if (Intrinsics.areEqual(aid, str)) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    i = -1;
                    break;
                }
            }
            final Function1<Aweme, Boolean> function1 = new Function1<Aweme, Boolean>() { // from class: com.ss.android.ugc.aweme.aggregation.AbsAggregatedRepo$deleteItem$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(Aweme aweme2) {
                    String aid2;
                    Aweme aweme3 = aweme2;
                    if (aweme3 != null) {
                        aid2 = aweme3.getAid();
                    } else {
                        aid2 = null;
                    }
                    return Boolean.valueOf(Intrinsics.areEqual(aid2, str));
                }
            };
            mutableList.removeIf(new java.util.function.Predicate(function1) { // from class: X.0tZ4
                public final /* synthetic */ Function1 LIZ;

                {
                    Intrinsics.checkNotNullParameter(function1, "function");
                    this.LIZ = function1;
                }

                @Override // java.util.function.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.LIZ.invoke(obj)).booleanValue();
                }
            });
            this.LJI = mutableList.size();
            this.LJII = (Aweme[]) mutableList.toArray(new Aweme[0]);
            List mutableList2 = ArraysKt___ArraysKt.toMutableList(this.LJIIIIZZ);
            if (i >= 0 && i < mutableList2.size()) {
                mutableList2.remove(i);
            }
            this.LJIIIIZZ = (Integer[]) mutableList2.toArray(new Integer[0]);
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository
    public final void LJII(Aweme aweme) {
        int size;
        List<ImageUrlStruct> list;
        String aid = aweme.getAid();
        if (aid != null && !StringsKt__StringsKt.isBlank(aid)) {
            List mutableList = ArraysKt___ArraysKt.toMutableList(this.LJII);
            ArraysKt___ArraysJvmKt.fill$default(this.LJII, (Object) null, 0, 0, 6, (Object) null);
            mutableList.add(aweme);
            this.LJI = mutableList.size();
            this.LJII = (Aweme[]) mutableList.toArray(new Aweme[0]);
            List mutableList2 = ArraysKt___ArraysKt.toMutableList(this.LJIIIIZZ);
            if (C21629519e6.LJJJJI(aweme) && (list = aweme.images) != null) {
                size = list.size();
            } else {
                size = 0;
            }
            mutableList2.add(Integer.valueOf(size));
            this.LJIIIIZZ = (Integer[]) mutableList2.toArray(new Integer[0]);
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository
    public final int LJFF(int i, int i2) {
        if (this.LJFF.LIZIZ) {
            return i;
        }
        int i3 = i2 + i;
        for (int i4 = 0; i4 < i; i4++) {
            int iLJIILIIL = LJIILIIL(i4);
            if (iLJIILIIL > 0) {
                i3 += iLJIILIIL - 1;
            }
        }
        return i3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsAggregatedRepo(Aweme aweme, String enterFrom, C959770ayS config) {
        super(enterFrom, aweme, -1);
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LJFF = config;
        int i = config.LIZ;
        this.LJI = i;
        Aweme[] awemeArr = new Aweme[i];
        for (int i2 = 0; i2 < i; i2++) {
            awemeArr[i2] = null;
        }
        this.LJII = awemeArr;
        int i3 = this.LJI;
        Integer[] numArr = new Integer[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            numArr[i4] = 0;
        }
        this.LJIIIIZZ = numArr;
        PublishSubject<Pair<String, Integer>> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJIIIZ = publishSubjectCreate;
        PublishSubject<Integer> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.LJIIJ = publishSubjectCreate2;
    }
}
