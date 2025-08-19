package com.ss.android.ugc.aweme.familiar.feed.api.story.repository;

import X.InterfaceC1657860t8P;
import X.InterfaceC1658610t9c;
import Y.AConsumerS120S0100000_33;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public abstract class StoryFeedRepository implements InterfaceC1658610t9c {
    public final Aweme LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final PublishSubject<Triple<String, Integer, List<Aweme>>> LIZLLL;
    public InterfaceC1657860t8P LJ;

    public abstract boolean LIZ(int i);

    public abstract void LIZIZ(String str);

    public int LIZJ() {
        return -1;
    }

    public abstract List<Aweme> LIZLLL();

    public abstract int LJ();

    public abstract int LJFF(int i, int i2);

    public abstract Aweme LJI(int i);

    public abstract void LJII(Aweme aweme);

    public abstract Observable<Aweme> LJIIIZ(int i);

    public abstract Observable<Pair<String, Integer>> LJIIJJI();

    public Observable<Integer> LJIIIIZZ() {
        Observable<Integer> observableJust = Observable.just(0);
        Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
        return observableJust;
    }

    public Observable<Triple<String, Integer, List<Aweme>>> LJIIJ() {
        Observable<Triple<String, Integer, List<Aweme>>> observableSubscribeOn = this.LIZLLL.subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    public void LJIIL(int i) {
        LJIIIZ(i).subscribe(new AConsumerS120S0100000_33((Function1) AFLambdaS356S0000000_4.get$arr$(272), 34), new AConsumerS120S0100000_33((Function1) AFLambdaS356S0000000_4.get$arr$(273), 34));
    }

    public StoryFeedRepository(String enterFrom, Aweme aweme, int i) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = aweme;
        this.LIZIZ = enterFrom;
        this.LIZJ = i;
        PublishSubject<Triple<String, Integer, List<Aweme>>> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LIZLLL = publishSubjectCreate;
    }
}
