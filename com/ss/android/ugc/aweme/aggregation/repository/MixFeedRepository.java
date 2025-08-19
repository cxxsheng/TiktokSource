package com.ss.android.ugc.aweme.aggregation.repository;

import X.AbstractC1674450tZA;
import X.InterfaceC1658660t9h;
import Y.AConsumerS120S0100000_33;
import Y.AFunctionS465S0100000_33;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.model.MixGroupStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS133S0101000_33;
import kotlin.jvm.internal.ALambdaS24S1101000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MixFeedRepository extends AbstractC1674450tZA {
    public int LJIILJJIL;
    public boolean LJIILL;

    @Override // X.AbstractC1674450tZA, X.InterfaceC1658610t9c
    public final void onClear() {
        super.onClear();
        this.LJIILJJIL = 0;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository
    public final Observable<Aweme> LJIIIZ(final int i) {
        Observable<Aweme> observableCreate;
        StoryGroupStruct storyGroup;
        int i2;
        int iMax = Math.max(0, i - 1);
        int iMin = Math.min(i + 1, this.LJIIIZ) + 1;
        while (true) {
            if (iMax >= iMin) {
                break;
            }
            if (ArraysKt___ArraysKt.getOrNull(this.LJIIJ, iMax) == null) {
                if (!this.LJIILL && ArraysKt___ArraysKt.filterNotNull(this.LJIIJ).size() != this.LJIIIZ) {
                    Aweme aweme = this.LIZ;
                    if (aweme != null) {
                        storyGroup = aweme.getStoryGroup();
                    } else {
                        storyGroup = null;
                    }
                    if ((storyGroup instanceof MixGroupStruct) && (i2 = this.LJIILJJIL) < 3) {
                        this.LJIILL = true;
                        this.LJIILJJIL = i2 + 1;
                        Aweme aweme2 = this.LIZ;
                        Intrinsics.checkNotNull(aweme2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.Aweme");
                        MixStruct mixInfo = aweme2.getMixInfo();
                        if (mixInfo != null) {
                            String str = mixInfo.mixId;
                            Aweme aweme3 = this.LIZ;
                            Intrinsics.checkNotNull(aweme3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.Aweme");
                            StoryGroupStruct storyGroup2 = aweme3.getStoryGroup();
                            Intrinsics.checkNotNull(storyGroup2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.familiar.feed.api.model.MixGroupStruct");
                            long startEpisode = ((MixGroupStruct) storyGroup2).getStartEpisode() - 1;
                            InterfaceC1658660t9h interfaceC1658660t9hLJIJJLI = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIJJLI();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("mixId:");
                            sb.append(str);
                            sb.append(" cursor:");
                            sb.append(startEpisode);
                            sb.append(" count:");
                            sb.append(this.LJIIIZ);
                            interfaceC1658660t9hLJIJJLI.LIZ("MixFeedRepository", StringBuilderCache.release(sb));
                            this.LJI.add(this.LJIIJJI.getMixListAweme(str, startEpisode, this.LJIIIZ, 2, false, "app").subscribeOn(Schedulers.io()).subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS24S1101000_33(this, str, iMax, 0), 23), new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, 135), 23)));
                        }
                    }
                }
            } else {
                iMax++;
            }
        }
        final Aweme aweme4 = (Aweme) ArraysKt___ArraysKt.getOrNull(this.LJIIJ, i);
        if (aweme4 == null || (observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.023J
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Aweme> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                it.onNext(aweme4);
            }
        })) == null) {
            PublishSubject<Integer> publishSubject = this.LJIIIIZZ;
            final Function1<Integer, Boolean> function1 = new Function1<Integer, Boolean>() { // from class: com.ss.android.ugc.aweme.aggregation.repository.MixFeedRepository$loadStory$2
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
            Observable observableFlatMap = publishSubject.filter(new Predicate(function1) { // from class: X.0tZC
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function1, "function");
                    this.a = function1;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            }).flatMap(new AFunctionS465S0100000_33(new ALambdaS133S0101000_33(this, i, 5), 6));
            Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
            return observableFlatMap;
        }
        return observableCreate;
    }

    public MixFeedRepository(Aweme aweme, int i) {
        super(aweme, i);
    }
}
