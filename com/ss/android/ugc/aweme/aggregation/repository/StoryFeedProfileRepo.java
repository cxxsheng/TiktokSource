package com.ss.android.ugc.aweme.aggregation.repository;

import X.C1674340tYz;
import X.InterfaceC1658660t9h;
import Y.AActionS593S0100000_33;
import Y.ACallableS414S0100000_27;
import Y.ACallableS8S0001000_4;
import Y.AConsumerS120S0100000_33;
import Y.AFunctionS465S0100000_33;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aggregation.api.StoryFeedApiCall;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class StoryFeedProfileRepo extends StoryFeedRepository {
    public final int LJFF;
    public final StoryGroupStruct LJI;
    public final StoryFeedApiCall LJII;
    public StoryFeedRepository LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public boolean LJIIJJI;
    public final PublishSubject<Result<StoryGroupStruct>> LJIIL;
    public final CompositeDisposable LJIILIIL;

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository
    public final int LIZJ() {
        return this.LJIIJ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository
    public final List<Aweme> LIZLLL() {
        List<Aweme> listLIZLLL;
        StoryFeedRepository storyFeedRepository = this.LJIIIIZZ;
        if (storyFeedRepository == null || (listLIZLLL = storyFeedRepository.LIZLLL()) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return listLIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository
    public final int LJ() {
        StoryFeedRepository storyFeedRepository = this.LJIIIIZZ;
        if (storyFeedRepository != null) {
            return storyFeedRepository.LJ();
        }
        return 0;
    }

    @Override // X.InterfaceC1658610t9c
    public final int getTotalCount() {
        StoryFeedRepository storyFeedRepository = this.LJIIIIZZ;
        if (storyFeedRepository != null) {
            return storyFeedRepository.getTotalCount();
        }
        return 0;
    }

    @Override // X.InterfaceC1658610t9c
    public final void onClear() {
        this.LJIILIIL.clear();
        StoryFeedRepository storyFeedRepository = this.LJIIIIZZ;
        if (storyFeedRepository != null) {
            storyFeedRepository.onClear();
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository
    public final Observable<Pair<String, Integer>> LJIIJJI() {
        Observable<Pair<String, Integer>> observableLJIIJJI;
        StoryFeedRepository storyFeedRepository = this.LJIIIIZZ;
        if (storyFeedRepository == null || (observableLJIIJJI = storyFeedRepository.LJIIJJI()) == null) {
            Observable<Pair<String, Integer>> observableError = Observable.error(new RuntimeException("impl is null"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            return observableError;
        }
        return observableLJIIJJI;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository
    public final Observable<Triple<String, Integer, List<Aweme>>> LJIIJ() {
        Observable<Triple<String, Integer, List<Aweme>>> observableLJIIJ;
        Disposable disposableSubscribe;
        StoryFeedRepository storyFeedRepository = this.LJIIIIZZ;
        if (storyFeedRepository != null && (observableLJIIJ = storyFeedRepository.LJIIJ()) != null && (disposableSubscribe = observableLJIIJ.subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, 145), 26), new AConsumerS120S0100000_33((Function1) AFLambdaS356S0000000_4.get$arr$(174), 26))) != null) {
            this.LJIILIIL.add(disposableSubscribe);
        }
        return super.LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository
    public final Observable<Integer> LJIIIIZZ() {
        PublishSubject<Result<StoryGroupStruct>> publishSubject;
        Observable observableSubscribeOn;
        int i = this.LJIIIZ;
        if (i != -1) {
            this.LJIIJ = i;
            Observable<Integer> observableJust = Observable.just(Integer.valueOf(i));
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
            return observableJust;
        }
        if (this.LIZ == null) {
            observableSubscribeOn = Observable.empty();
            Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "empty(...)");
        } else {
            StoryFeedRepository storyFeedRepository = this.LJIIIIZZ;
            if (storyFeedRepository == null || (observableSubscribeOn = Observable.fromCallable(new ACallableS414S0100000_27(storyFeedRepository, 5))) == null) {
                if (this.LJIIJJI) {
                    publishSubject = this.LJIIL;
                } else {
                    long headCursor = this.LJI.getHeadCursor();
                    long createTime = 0;
                    if (headCursor == 0) {
                        headCursor = this.LJI.getTailCursor();
                    }
                    if (headCursor == 0) {
                        Aweme aweme = this.LIZ;
                        if (aweme != null) {
                            createTime = aweme.getCreateTime();
                        }
                        headCursor = createTime;
                    }
                    InterfaceC1658660t9h interfaceC1658660t9hLJIJJLI = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIJJLI();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("loadOriginStruct cur:");
                    sb.append(headCursor);
                    interfaceC1658660t9hLJIJJLI.log("StoryProfileRepo", StringBuilderCache.release(sb));
                    Aweme aweme2 = this.LIZ;
                    Intrinsics.checkNotNull(aweme2);
                    C1674340tYz c1674340tYz = new C1674340tYz(aweme2, this.LIZIZ, this.LIZJ, this.LJI.getMinCursor(), this.LJI.getMaxCursor(), this.LJI.getNeedNormal(), this.LJI.getHasInsertId());
                    String strValueOf = String.valueOf(headCursor);
                    Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
                    c1674340tYz.LJIILIIL = strValueOf;
                    StoryFeedApiCall storyFeedApiCall = this.LJII;
                    storyFeedApiCall.getClass();
                    Disposable disposableSubscribe = storyFeedApiCall.LIZ(c1674340tYz, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("profile_open", "true"), TuplesKt.to("cursor", c1674340tYz.LJIILIIL))).doOnNext(new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, 141), 26)).doOnSubscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, 142), 26)).doOnTerminate(new AActionS593S0100000_33(this, 0)).doOnNext(new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, 143), 26)).doOnError(new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, 144), 26)).subscribeOn(Schedulers.io()).subscribe(new AConsumerS120S0100000_33((Function1) AFLambdaS391S0000000_33.get$arr$(45), 26), new AConsumerS120S0100000_33((Function1) AFLambdaS356S0000000_4.get$arr$(173), 26));
                    if (disposableSubscribe != null) {
                        this.LJIILIIL.add(disposableSubscribe);
                    }
                    publishSubject = this.LJIIL;
                }
                Observable<Result<StoryGroupStruct>> observableTake = publishSubject.take(1L);
                Intrinsics.checkNotNullExpressionValue(observableTake, "take(...)");
                observableSubscribeOn = observableTake.map(new AFunctionS465S0100000_33(new ALambdaS917S0100000_33(this, 146), 9)).doOnSubscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO), 26)).subscribeOn(Schedulers.io());
                Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
            }
        }
        Observable<Integer> map = observableSubscribeOn.map(new AFunctionS465S0100000_33(new ALambdaS917S0100000_33(this, 140), 9));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository
    public final void LIZIZ(String str) {
        StoryFeedRepository storyFeedRepository = this.LJIIIIZZ;
        if (storyFeedRepository != null) {
            storyFeedRepository.LIZIZ(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository
    public final void LJII(Aweme aweme) {
        StoryFeedRepository storyFeedRepository = this.LJIIIIZZ;
        if (storyFeedRepository != null) {
            storyFeedRepository.LJII(aweme);
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository
    public final boolean LIZ(int i) {
        StoryFeedRepository storyFeedRepository = this.LJIIIIZZ;
        if (storyFeedRepository != null) {
            return storyFeedRepository.LIZ(i);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository
    public final Aweme LJI(int i) {
        StoryFeedRepository storyFeedRepository = this.LJIIIIZZ;
        if (storyFeedRepository != null) {
            return storyFeedRepository.LJI(i);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository
    public final Observable<Aweme> LJIIIZ(int i) {
        Observable<Aweme> observableLJIIIZ;
        StoryFeedRepository storyFeedRepository = this.LJIIIIZZ;
        if (storyFeedRepository == null || (observableLJIIIZ = storyFeedRepository.LJIIIZ(i)) == null) {
            InterfaceC1658660t9h interfaceC1658660t9hLJIJJLI = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIJJLI();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadStory ");
            sb.append(i);
            sb.append(", not prepared");
            interfaceC1658660t9hLJIJJLI.log("StoryProfileRepo", StringBuilderCache.release(sb));
            Observable<Aweme> observableError = Observable.error(new ACallableS8S0001000_4(i, 0));
            Intrinsics.checkNotNullExpressionValue(observableError, "run(...)");
            return observableError;
        }
        return observableLJIIIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository
    public final int LJFF(int i, int i2) {
        StoryFeedRepository storyFeedRepository = this.LJIIIIZZ;
        if (storyFeedRepository != null) {
            return storyFeedRepository.LJFF(i, i2);
        }
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryFeedProfileRepo(String enterFrom, int i, int i2, Aweme aweme) {
        StoryGroupStruct storyGroup;
        super(enterFrom, aweme, i);
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LJFF = i2;
        this.LJI = (aweme == null || (storyGroup = aweme.getStoryGroup()) == null) ? new StoryGroupStruct(CollectionsKt__CollectionsKt.emptyList(), 0, 0) : storyGroup;
        this.LJII = new StoryFeedApiCall();
        this.LJIIIZ = -1;
        this.LJIIJ = -1;
        PublishSubject<Result<StoryGroupStruct>> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJIIL = publishSubjectCreate;
        this.LJIILIIL = new CompositeDisposable();
    }
}
