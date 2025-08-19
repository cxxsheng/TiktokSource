package com.ss.android.ugc.aweme.following.repository;

import X.AbstractC851310XLa;
import X.C0XLZ;
import X.C194751111e;
import X.C3192015n;
import X.C429301ey;
import Y.AConsumerS125S0100000_38;
import Y.AFunctionS470S0100000_38;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.following.model.FollowerItemList;
import com.ss.android.ugc.aweme.following.model.FollowingListFilterType;
import com.ss.android.ugc.aweme.following.repository.RelationListPreLoadData;
import com.ss.android.ugc.aweme.following.ui.viewmodel.SelfFollowingRelationViewModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.functions.Action;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS36S0000100_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RelationListPreLoadData {
    public static volatile AbstractC851310XLa LIZ;
    public static volatile Object[] LIZIZ;
    public static volatile CountDownLatch LIZJ;
    public static volatile boolean LIZLLL;
    public static volatile boolean LJ;
    public static final Observable<Object[]> LJFF;
    public static final int LJI;
    public static final FollowingRelationRepository LJII;
    public static volatile AbstractC851310XLa LJIIIIZZ;
    public static volatile FollowerItemList LJIIIZ;
    public static volatile CountDownLatch LJIIJ;
    public static final FollowerRelationRepository LJIIJJI;
    public static final Observable<FollowerItemList> LJIIL;

    static {
        int i;
        C194751111e c194751111e = C194751111e.LIZ;
        LIZ = c194751111e;
        Observable<Object[]> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.113S
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Object[]> emitter) {
                boolean zAwait;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                System.currentTimeMillis();
                try {
                    try {
                        long j = C01AZ.LIZ;
                        CountDownLatch countDownLatch = RelationListPreLoadData.LIZJ;
                        if (countDownLatch != null) {
                            zAwait = countDownLatch.await(j, TimeUnit.SECONDS);
                        } else {
                            zAwait = true;
                        }
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("time_out", Boolean.valueOf(!zAwait));
                        eventMapBuilderNewBuilder.appendParam("type", "following");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("relation_preload_status", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.repository.RelationListPreLoadData", "com.ss.android.ugc.aweme.following.repository.RelationListPreLoadData$followingObservable$1", "subscribe", "(Lio/reactivex/ObservableEmitter;)V", "0");
                    } catch (InterruptedException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.rep.RelationListPreLoadData$followingObservable$1", "sub1", "java/lang/InterruptedException", ProfileManager.VERSION);
                        CrashlyticsWrapper.log("RelationListPreLoadData", e.getMessage());
                        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder2.appendParam("time_out", Boolean.FALSE);
                        eventMapBuilderNewBuilder2.appendParam("type", "following");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("relation_preload_status", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.following.repository.RelationListPreLoadData", "com.ss.android.ugc.aweme.following.repository.RelationListPreLoadData$followingObservable$1", "subscribe", "(Lio/reactivex/ObservableEmitter;)V", "0");
                    }
                    AbstractC851310XLa abstractC851310XLa = RelationListPreLoadData.LIZ;
                    if (abstractC851310XLa instanceof C0XLX) {
                        AbstractC851310XLa abstractC851310XLa2 = RelationListPreLoadData.LIZ;
                        RelationListPreLoadData.LIZLLL = true;
                        Object[] objArr = RelationListPreLoadData.LIZIZ;
                        if (objArr != null) {
                            if (!emitter.isDisposed()) {
                                emitter.onNext(objArr);
                                emitter.onComplete();
                            }
                        } else if (!emitter.isDisposed()) {
                            emitter.onError(new Exception("success with empty list"));
                        }
                    } else if (abstractC851310XLa instanceof C0XLY) {
                        AbstractC851310XLa abstractC851310XLa3 = RelationListPreLoadData.LIZ;
                        RelationListPreLoadData.LIZLLL = false;
                        if (!emitter.isDisposed()) {
                            AbstractC851310XLa abstractC851310XLa4 = RelationListPreLoadData.LIZ;
                            Intrinsics.checkNotNull(abstractC851310XLa4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.following.model.Error");
                            emitter.onError(((C0XLY) abstractC851310XLa4).LIZ);
                        }
                    } else {
                        AbstractC851310XLa abstractC851310XLa5 = RelationListPreLoadData.LIZ;
                        RelationListPreLoadData.LIZLLL = false;
                        if (!emitter.isDisposed()) {
                            emitter.onError(new Exception("unknown state"));
                        }
                    }
                    RelationListPreLoadData.LIZ = C194751111e.LIZ;
                    RelationListPreLoadData.LIZIZ = null;
                } catch (Throwable th) {
                    EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder3.appendParam("time_out", Boolean.FALSE);
                    eventMapBuilderNewBuilder3.appendParam("type", "following");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("relation_preload_status", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.following.repository.RelationListPreLoadData", "com.ss.android.ugc.aweme.following.repository.RelationListPreLoadData$followingObservable$1", "subscribe", "(Lio/reactivex/ObservableEmitter;)V", "0");
                    throw th;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        LJFF = observableCreate;
        if (!C3192015n.LIZ) {
            i = 4;
        } else {
            i = 1;
        }
        LJI = i;
        LJII = new FollowingRelationRepository();
        LJIIIIZZ = c194751111e;
        LJIIJJI = new FollowerRelationRepository();
        Observable<FollowerItemList> observableCreate2 = Observable.create(new ObservableOnSubscribe() { // from class: X.113R
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<FollowerItemList> emitter) {
                boolean zAwait;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                System.currentTimeMillis();
                try {
                    try {
                        long j = C01AZ.LIZ;
                        CountDownLatch countDownLatch = RelationListPreLoadData.LJIIJ;
                        if (countDownLatch != null) {
                            zAwait = countDownLatch.await(j, TimeUnit.SECONDS);
                        } else {
                            zAwait = true;
                        }
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("time_out", Boolean.valueOf(!zAwait));
                        eventMapBuilderNewBuilder.appendParam("type", "fans");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("relation_preload_status", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.repository.RelationListPreLoadData", "com.ss.android.ugc.aweme.following.repository.RelationListPreLoadData$followerObservable$1", "subscribe", "(Lio/reactivex/ObservableEmitter;)V", "0");
                    } catch (InterruptedException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.rep.RelationListPreLoadData$followerObservable$1", "sub1", "java/lang/InterruptedException", ProfileManager.VERSION);
                        CrashlyticsWrapper.log("RelationListPreLoadData", e.getMessage());
                        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder2.appendParam("time_out", Boolean.FALSE);
                        eventMapBuilderNewBuilder2.appendParam("type", "fans");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("relation_preload_status", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.following.repository.RelationListPreLoadData", "com.ss.android.ugc.aweme.following.repository.RelationListPreLoadData$followerObservable$1", "subscribe", "(Lio/reactivex/ObservableEmitter;)V", "0");
                    }
                    AbstractC851310XLa abstractC851310XLa = RelationListPreLoadData.LJIIIIZZ;
                    if (abstractC851310XLa instanceof C0XLX) {
                        FollowerItemList followerItemList = RelationListPreLoadData.LJIIIZ;
                        if (followerItemList != null) {
                            if (!emitter.isDisposed()) {
                                emitter.onNext(followerItemList);
                                emitter.onComplete();
                            }
                        } else {
                            AbstractC851310XLa abstractC851310XLa2 = RelationListPreLoadData.LIZ;
                            if (!emitter.isDisposed()) {
                                emitter.onError(new Exception("success with empty list"));
                            }
                        }
                    } else if (abstractC851310XLa instanceof C0XLY) {
                        if (!emitter.isDisposed()) {
                            AbstractC851310XLa abstractC851310XLa3 = RelationListPreLoadData.LJIIIIZZ;
                            Intrinsics.checkNotNull(abstractC851310XLa3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.following.model.Error");
                            emitter.onError(((C0XLY) abstractC851310XLa3).LIZ);
                        }
                    } else if (!emitter.isDisposed()) {
                        emitter.onError(new Exception("unknown state"));
                    }
                    AbstractC851310XLa abstractC851310XLa4 = RelationListPreLoadData.LIZ;
                    RelationListPreLoadData.LJIIIIZZ = C194751111e.LIZ;
                    RelationListPreLoadData.LJIIIZ = null;
                } catch (Throwable th) {
                    EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder3.appendParam("time_out", Boolean.FALSE);
                    eventMapBuilderNewBuilder3.appendParam("type", "fans");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("relation_preload_status", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.following.repository.RelationListPreLoadData", "com.ss.android.ugc.aweme.following.repository.RelationListPreLoadData$followerObservable$1", "subscribe", "(Lio/reactivex/ObservableEmitter;)V", "0");
                    throw th;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate2, "create(...)");
        LJIIL = observableCreate2;
    }

    public static void LIZ(String uid, String secUid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        AbstractC851310XLa abstractC851310XLa = LIZ;
        C0XLZ c0xlz = C0XLZ.LIZ;
        if (Intrinsics.areEqual(abstractC851310XLa, c0xlz)) {
            return;
        }
        LIZ = c0xlz;
        LIZJ = new CountDownLatch(1);
        LIZLLL = false;
        LJ = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Keva keva = C429301ey.LIZ;
        int i = LJI;
        Object objLIZIZ = C429301ey.LIZIZ(Integer.valueOf(i), "following_order", true);
        Intrinsics.checkNotNull(objLIZIZ, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) objLIZIZ).intValue();
        if (C3192015n.LIZ) {
            iIntValue = i;
        }
        Observable.zip(SelfFollowingRelationViewModel.Companion.LIZIZ(LJII, uid, secUid, iIntValue, 0, null, "", FollowingListFilterType.Default.getId(), 0), new AFunctionS470S0100000_38(AFLambdaS356S0000000_4.get$arr$(328), 16)).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS36S0000100_38(jCurrentTimeMillis, 1), 76), new AConsumerS125S0100000_38((Function1) AFLambdaS396S0000000_38.get$arr$(201), 76), new Action() { // from class: X.1124
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        }, new AConsumerS125S0100000_38((Function1) AFLambdaS396S0000000_38.get$arr$(202), 76));
    }
}
