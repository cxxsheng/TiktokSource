package com.ss.android.ugc.aweme.friends.friendlist.v2;

import X.AnonymousClass1137;
import X.AnonymousClass1138;
import X.C03WC;
import X.C113H;
import X.C113I;
import X.C113K;
import X.C381700Er7;
import X.InterfaceC194792112t;
import Y.AConsumerS125S0100000_38;
import Y.AFunctionS442S0100000_8;
import android.os.SystemClock;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsDataService;
import com.ss.android.ugc.aweme.closefriends.model.CloseFriendsSyncConfig;
import com.ss.android.ugc.aweme.friends.friendlist.repository.FriendListRepository;
import com.ss.android.ugc.aweme.friends.viewmodel.FriendsListMonitor;
import com.ss.android.ugc.aweme.usercenter.model.ApiTable;
import com.ss.android.ugc.aweme.utils.RelationLog;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS36S0000100_38;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FriendListRepo implements InterfaceC194792112t {
    public final AnonymousClass1138 LIZ;
    public final CompositeDisposable LIZIZ;
    public boolean LIZJ;
    public final PublishSubject<C113K> LIZLLL;
    public final Lazy LJ;

    @Override // X.InterfaceC194792112t
    public final PublishSubject LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC194792112t
    public final void onDestroy() {
        this.LIZIZ.clear();
    }

    public final void LIZJ() {
        RelationLog.i("friends_list_log", "loadByCache");
        C03WC.LIZ(CloseFriendsDataService.INSTANCE.ensureCacheLoaded().flatMap(new AFunctionS442S0100000_8(AFLambdaS387S0000000_29.get$arr$(96), 2)).subscribeOn(Schedulers.io()).flatMap(new AFunctionS442S0100000_8(new ALambdaS892S0100000_8(this, 154), 2)).map(new AFunctionS442S0100000_8(AFLambdaS396S0000000_38.get$arr$(222), 2)).doOnNext(new AConsumerS125S0100000_38((Function1) new ALambdaS36S0000100_38(SystemClock.elapsedRealtime(), 3), 90)).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 477), 90), new AConsumerS125S0100000_38((Function1) AFLambdaS365S0000000_12.get$arr$(280), 90)), this.LIZIZ);
    }

    @Override // X.InterfaceC194792112t
    public final void LIZ() {
        this.LIZIZ.clear();
        LIZJ();
        RelationLog.i("friends_list_log", "loadByApi");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Object value = this.LJ.getValue();
        AnonymousClass1137 anonymousClass1137 = new AnonymousClass1137(10, 0, Integer.valueOf(this.LIZ.LIZ), this.LIZ.LIZIZ, 0, 0, 1, false, true, 0, 1152, 0);
        value.getClass();
        Observable observableSubscribeOn = FriendsListMonitor.LJ(FriendListRepository.LJJ(anonymousClass1137)).observeOn(Schedulers.io()).doOnNext(new AConsumerS125S0100000_38((Function1) AFLambdaS396S0000000_38.get$arr$(223), 90)).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        C03WC.LIZ(observableSubscribeOn.observeOn(Schedulers.io()).doOnNext(new AConsumerS125S0100000_38((Function1) AFLambdaS360S0000000_8.get$arr$(192), 90)).flatMap(new AFunctionS442S0100000_8(new ALambdaS892S0100000_8(this, 153), 2)).doOnNext(new AConsumerS125S0100000_38((Function1) new ALambdaS36S0000100_38(jElapsedRealtime, 2), 90)).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 475), 90), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 476), 90)), this.LIZIZ);
        if (!C381700Er7.LIZIZ.LJIIJJI(ApiTable.CloseFriend)) {
            RelationLog.i("friends_list_log", "trigger uc sync for closeFriend");
            C03WC.LIZ(CloseFriendsDataService.INSTANCE.ensureDataSyncReady(new CloseFriendsSyncConfig("friends_list")).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 478), 90), new AConsumerS125S0100000_38((Function1) AFLambdaS383S0000000_25.get$arr$(352), 90)), this.LIZIZ);
        }
    }

    public final void LJ(C113K c113k) {
        C113I c113i;
        C113H c113h;
        if ((c113k instanceof C113I) && (c113i = (C113I) c113k) != null && (c113h = c113i.LIZ) != null && c113h.LIZ()) {
            this.LIZJ = true;
        }
        this.LIZLLL.onNext(c113k);
    }

    public FriendListRepo(AnonymousClass1138 param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZ = param;
        this.LIZIZ = new CompositeDisposable();
        PublishSubject<C113K> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LIZLLL = publishSubjectCreate;
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(333));
    }

    public static Observable LIZLLL(List list, boolean z) {
        if (list != null && !list.isEmpty()) {
            Observable map = C381700Er7.LIZIZ.LJIIIZ().LIZ(list, z, true, false).LIZ().map(new AFunctionS442S0100000_8((Function1) AFLambdaS360S0000000_8.get$arr$(194), 2));
            Intrinsics.checkNotNullExpressionValue(map, "map(...)");
            return map;
        }
        Observable observableJust = Observable.just(CollectionsKt__CollectionsKt.emptyList());
        Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
        return observableJust;
    }
}
