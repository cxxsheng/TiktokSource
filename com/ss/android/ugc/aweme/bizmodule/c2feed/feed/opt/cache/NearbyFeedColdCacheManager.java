package com.ss.android.ugc.aweme.bizmodule.c2feed.feed.opt.cache;

import X.C1001600c3v;
import X.C1001610c3w;
import X.C1003150c6Q;
import X.C1006140cBF;
import X.C777310UUk;
import X.C972830bJW;
import Y.AConsumerS110S0100000_23;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.google.common.util.concurrent.SettableFuture;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.basic.monitor.NearbyFeedFMPManager;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.opt.cache.NearbyCacheFailReporter;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.api.NearbyFeedItemList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS496S0200000_23;
import kotlin.jvm.internal.ALambdaS50S0100100_23;
import kotlin.jvm.internal.ALambdaS53S1300000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes17.dex */
public final class NearbyFeedColdCacheManager {
    public static final C972830bJW<NearbyFeedColdCacheManager> LJIIJJI = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(124));
    public final NearbyPageType LIZ;
    public final Lazy LIZIZ;
    public final List<C1001600c3v> LIZJ;
    public volatile boolean LIZLLL;
    public final HashMap<NearbyFeedStyle, Boolean> LJ;
    public final HashMap<NearbyFeedStyle, Boolean> LJFF;
    public final HashMap<NearbyFeedStyle, BehaviorSubject<NearbyFeedItemList>> LJI;
    public final HashMap<C1001600c3v, C1001610c3w> LJII;
    public HashMap<C1001600c3v, C1001610c3w> LJIIIIZZ;
    public volatile boolean LJIIIZ;
    public Long LJIIJ;

    public final Keva LJI() {
        return (Keva) this.LIZIZ.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0066 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0012 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.HashMap<X.C1001600c3v, X.C1001610c3w> LJFF() {
        /*
            r11 = this;
            boolean r0 = r11.LIZLLL
            if (r0 == 0) goto L7
            java.util.HashMap<X.0c3v, X.0c3w> r0 = r11.LJIIIIZZ
            return r0
        L7:
            java.util.HashMap r8 = new java.util.HashMap
            r8.<init>()
            java.util.List<X.0c3v> r0 = r11.LIZJ
            java.util.Iterator r10 = r0.iterator()
        L12:
            boolean r0 = r10.hasNext()
            r9 = 1
            if (r0 == 0) goto Lc0
            java.lang.Object r7 = r10.next()
            X.0c3v r7 = (X.C1001600c3v) r7
            com.bytedance.keva.Keva r1 = r11.LJI()
            java.lang.String r0 = r7.LIZIZ()
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L12
            com.bytedance.keva.Keva r2 = r11.LJI()
            java.lang.String r1 = r7.LIZIZ()
            java.lang.String r0 = ""
            java.lang.String r2 = r2.getString(r1, r0)
            r6 = 0
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()     // Catch: java.lang.Throwable -> L4e
            java.lang.Class<X.0c3w> r0 = X.C1001610c3w.class
            java.lang.Object r5 = r1.fromJson(r2, r0)     // Catch: java.lang.Throwable -> L4e
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L4c
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L4c
            goto L62
        L4c:
            r4 = move-exception
            goto L50
        L4e:
            r4 = move-exception
            r5 = r6
        L50:
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.bi.c2.f.op.ca.nea91"
            java.lang.String r0 = "gfecol3cama"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L62:
            X.0c3w r5 = (X.C1001610c3w) r5
            if (r5 == 0) goto L12
            com.ss.android.ugc.aweme.bizmodule.fullfeed.api.NearbyFeedItemList r4 = r5.LIZJ
            if (r4 == 0) goto L84
            java.util.List r0 = r4.getItems()
            if (r0 == 0) goto L84
            java.util.Iterator r1 = r0.iterator()
        L74:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L84
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            r0.setOfflineCacheFromDisk(r9)
            goto L74
        L84:
            if (r4 == 0) goto L89
            r4.setCurrentCity(r6)
        L89:
            if (r4 == 0) goto Lbb
            java.util.List r0 = r4.getItems()
            if (r0 == 0) goto Lb8
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r3 = r0.iterator()
        L9a:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Lb8
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            int r1 = r0.getAwemeType()
            r0 = 101(0x65, float:1.42E-43)
            if (r1 == r0) goto Lb6
            r0 = 1
        Lb0:
            if (r0 == 0) goto L9a
            r6.add(r2)
            goto L9a
        Lb6:
            r0 = 0
            goto Lb0
        Lb8:
            r4.setItems(r6)
        Lbb:
            r8.put(r7, r5)
            goto L12
        Lc0:
            r11.LIZLLL = r9
            r11.LJIIIIZZ = r8
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.c2feed.feed.opt.cache.NearbyFeedColdCacheManager.LJFF():java.util.HashMap");
    }

    public static C1001600c3v LIZ(NearbyFeedStyle nearbyFeedStyle) {
        String curUserId = AccountProxyService.userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        return new C1001600c3v(nearbyFeedStyle, curUserId);
    }

    public final SettableFuture LIZJ(NearbyFeedStyle feedStyle) {
        Intrinsics.checkNotNullParameter(feedStyle, "feedStyle");
        SettableFuture settableFuture = new SettableFuture();
        Intrinsics.checkNotNullExpressionValue(LIZLLL(feedStyle).subscribeOn(Schedulers.io()).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS907S0100000_23(settableFuture, (SettableFuture<NearbyFeedItemList>) 209), 26), new AConsumerS110S0100000_23((Function1) new ALambdaS907S0100000_23(settableFuture, (SettableFuture<NearbyFeedItemList>) 210), 26)), "subscribe(...)");
        return settableFuture;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, io.reactivex.subjects.BehaviorSubject, java.lang.Object] */
    public final Observable<NearbyFeedItemList> LIZLLL(NearbyFeedStyle feedStyle) {
        Intrinsics.checkNotNullParameter(feedStyle, "feedStyle");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? r0 = this.LJI.get(feedStyle);
        objectRef.element = r0;
        if (r0 == 0) {
            ?? Create = BehaviorSubject.create();
            objectRef.element = Create;
            this.LJI.put(feedStyle, Create);
        }
        Observable<NearbyFeedItemList> observableDoAfterNext = ((Observable) objectRef.element).doAfterNext(new AConsumerS110S0100000_23((Function1) new ALambdaS907S0100000_23(objectRef, (Ref.ObjectRef<BehaviorSubject<NearbyFeedItemList>>) 211), 26));
        Intrinsics.checkNotNullExpressionValue(observableDoAfterNext, "doAfterNext(...)");
        return observableDoAfterNext;
    }

    public final void LJIIIZ(C1001600c3v c1001600c3v) {
        Observable.just(1).subscribeOn(Schedulers.io()).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS496S0200000_23(this, c1001600c3v, 33), 26), new AConsumerS110S0100000_23((Function1) AFLambdaS381S0000000_23.get$arr$(125), 26));
    }

    public final void LJIIJ(long j) {
        Observable.just(1).subscribeOn(Schedulers.io()).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS50S0100100_23(this, j, 1), 26), new AConsumerS110S0100000_23((Function1) AFLambdaS381S0000000_23.get$arr$(126), 26));
    }

    public final void LJ(final NearbyFeedStyle feedStyle) {
        final BehaviorSubject<NearbyFeedItemList> behaviorSubject;
        final C1001610c3w c1001610c3w;
        Intrinsics.checkNotNullParameter(feedStyle, "feedStyle");
        NearbyPageType nearbyPageType = this.LIZ;
        NearbyPageType nearbyPageType2 = NearbyPageType.TAB_NEARBY;
        if (nearbyPageType != nearbyPageType2) {
            return;
        }
        String strLJII = C1006140cBF.LJII(nearbyPageType2);
        Intrinsics.checkNotNullExpressionValue(strLJII, "getNearbyCityCode(...)");
        if (LJII(feedStyle, strLJII, true) && (behaviorSubject = this.LJI.get(feedStyle)) != null && !behaviorSubject.hasComplete() && Intrinsics.areEqual(this.LJ.get(feedStyle), Boolean.FALSE)) {
            C1001600c3v c1001600c3vLIZ = LIZ(feedStyle);
            HashMap<C1001600c3v, C1001610c3w> mapLJFF = LJFF();
            if (mapLJFF != null && (c1001610c3w = mapLJFF.get(c1001600c3vLIZ)) != null) {
                this.LJ.put(feedStyle, Boolean.TRUE);
                AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0c2x
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (feedStyle.isFull()) {
                            NearbyFeedFMPManager.LJIJ = true;
                        } else {
                            C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
                            NearbyC2FmpManager nearbyC2FmpManagerLIZIZ = C973550bKg.LIZIZ(NearbyPageType.TAB_NEARBY);
                            if (nearbyC2FmpManagerLIZIZ != null) {
                                nearbyC2FmpManagerLIZIZ.LJI();
                            }
                        }
                        behaviorSubject.onNext(c1001610c3w.LIZJ);
                    }
                });
            }
            HashMap<C1001600c3v, C1001610c3w> mapLJFF2 = LJFF();
            if (mapLJFF2 != null) {
                mapLJFF2.remove(c1001600c3vLIZ);
            }
        }
    }

    public NearbyFeedColdCacheManager(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 211));
        ArrayList arrayList = new ArrayList();
        if (C777310UUk.LIZ) {
            arrayList.add(LIZ(NearbyFeedStyle.FULL));
        }
        if (C777310UUk.LIZJ) {
            arrayList.add(LIZ(NearbyFeedStyle.DUAL));
        }
        this.LIZJ = arrayList;
        NearbyFeedStyle nearbyFeedStyle = NearbyFeedStyle.FULL;
        Boolean bool = Boolean.FALSE;
        NearbyFeedStyle nearbyFeedStyle2 = NearbyFeedStyle.DUAL;
        this.LJ = MapsKt__MapsKt.hashMapOf(TuplesKt.to(nearbyFeedStyle, bool), TuplesKt.to(nearbyFeedStyle2, bool));
        this.LJFF = MapsKt__MapsKt.hashMapOf(TuplesKt.to(nearbyFeedStyle, bool), TuplesKt.to(nearbyFeedStyle2, bool));
        this.LJI = MapsKt__MapsKt.hashMapOf(TuplesKt.to(nearbyFeedStyle, BehaviorSubject.create()), TuplesKt.to(nearbyFeedStyle2, BehaviorSubject.create()));
        this.LJII = new HashMap<>();
    }

    public final void LIZIZ(NearbyFeedStyle feedStyle, Function0<Unit> doAfter) {
        boolean z;
        Boolean bool;
        Intrinsics.checkNotNullParameter(feedStyle, "feedStyle");
        Intrinsics.checkNotNullParameter(doAfter, "doAfter");
        if (this.LIZ != NearbyPageType.TAB_NEARBY) {
            return;
        }
        if (feedStyle.isFull()) {
            z = C777310UUk.LIZ;
        } else {
            z = C777310UUk.LIZJ;
        }
        if (!z) {
            return;
        }
        Boolean bool2 = this.LJ.get(feedStyle);
        Boolean bool3 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool2, bool3) && (bool = this.LJFF.get(feedStyle)) != null && (!bool.booleanValue())) {
            this.LJFF.put(feedStyle, bool3);
            doAfter.invoke();
        }
    }

    public final void LJIIIIZZ(NearbyFeedStyle nearbyFeedStyle, String str) {
        NearbyFeedItemList nearbyFeedItemList;
        C1001600c3v c1001600c3vLIZ = LIZ(nearbyFeedStyle);
        C1001610c3w c1001610c3w = this.LJII.get(c1001600c3vLIZ);
        List<Aweme> items = null;
        if (c1001610c3w != null && (nearbyFeedItemList = c1001610c3w.LIZJ) != null) {
            items = nearbyFeedItemList.getItems();
        }
        if (TypeIntrinsics.isMutableList(items) && items != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : items) {
                if (Intrinsics.areEqual(((Aweme) obj).getAid(), str)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                items.remove(it.next());
            }
            LJIIIZ(c1001600c3vLIZ);
        }
    }

    public final boolean LJII(NearbyFeedStyle nearbyFeedStyle, String cityCode, boolean z) {
        boolean z2;
        C1001610c3w c1001610c3w;
        Boolean bool;
        long j;
        List<Aweme> items;
        Set<C1001600c3v> setKeySet;
        C1001600c3v c1001600c3v;
        NearbyFeedStyle feedStyle = nearbyFeedStyle;
        Intrinsics.checkNotNullParameter(feedStyle, "feedStyle");
        Intrinsics.checkNotNullParameter(cityCode, "cityCode");
        if (feedStyle.isFull()) {
            z2 = C777310UUk.LIZ;
        } else {
            z2 = C777310UUk.LIZJ;
        }
        if (!z2) {
            return false;
        }
        HashMap<C1001600c3v, C1001610c3w> mapLJFF = LJFF();
        NearbyFeedStyle nearbyFeedStyle2 = null;
        if (mapLJFF != null) {
            c1001610c3w = mapLJFF.get(LIZ(feedStyle));
        } else {
            c1001610c3w = null;
        }
        if (z && Intrinsics.areEqual(this.LJ.get(feedStyle), Boolean.FALSE)) {
            HashMap<C1001600c3v, C1001610c3w> mapLJFF2 = LJFF();
            if (mapLJFF2 != null && mapLJFF2.size() > 0) {
                if (c1001610c3w == null) {
                    NearbyCacheFailReporter.CacheType cacheType = NearbyCacheFailReporter.CacheType.FEED;
                    NearbyCacheFailReporter.FailReason failReason = NearbyCacheFailReporter.FailReason.FEED_STYLE;
                    HashMap<C1001600c3v, C1001610c3w> mapLJFF3 = LJFF();
                    if (mapLJFF3 != null && (setKeySet = mapLJFF3.keySet()) != null && (c1001600c3v = (C1001600c3v) CollectionsKt___CollectionsKt.firstOrNull(setKeySet)) != null) {
                        nearbyFeedStyle2 = c1001600c3v.LIZ;
                    }
                    feedStyle = feedStyle;
                    NearbyCacheFailReporter.LIZ(cacheType, failReason, feedStyle, nearbyFeedStyle2, null, null, null);
                }
            } else {
                NearbyCacheFailReporter.LIZ(NearbyCacheFailReporter.CacheType.FEED, NearbyCacheFailReporter.FailReason.USER_ID, feedStyle, null, null, null, null);
            }
        }
        if (this.LIZ == NearbyPageType.TAB_NEARBY && (bool = this.LJ.get(feedStyle)) != null && (!bool.booleanValue()) && c1001610c3w != null) {
            if (!Intrinsics.areEqual(c1001610c3w.LIZ, cityCode)) {
                if (z) {
                    NearbyCacheFailReporter.LIZ(NearbyCacheFailReporter.CacheType.FEED, NearbyCacheFailReporter.FailReason.CITY_CODE, feedStyle, feedStyle, cityCode, c1001610c3w.LIZ, null);
                }
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (feedStyle.isFull()) {
                    j = C777310UUk.LIZIZ;
                } else {
                    j = C777310UUk.LIZLLL;
                }
                long j2 = jCurrentTimeMillis - c1001610c3w.LIZIZ;
                if (1 <= j2 && j2 <= j) {
                    NearbyFeedItemList nearbyFeedItemList = c1001610c3w.LIZJ;
                    if (nearbyFeedItemList != null && (items = nearbyFeedItemList.getItems()) != null && items.size() > 0) {
                        return true;
                    }
                } else if (z) {
                    NearbyFeedStyle nearbyFeedStyle3 = feedStyle;
                    NearbyCacheFailReporter.LIZ(NearbyCacheFailReporter.CacheType.FEED, NearbyCacheFailReporter.FailReason.TIMESTAMP, nearbyFeedStyle3, nearbyFeedStyle3, cityCode, c1001610c3w.LIZ, Long.valueOf(j2));
                    return false;
                }
            }
        }
        return false;
    }

    public final void LJIIJJI(NearbyFeedStyle feedStyle, String cityCode, NearbyFeedItemList nearbyFeedItemList) {
        boolean z;
        NearbyFeedItemList nearbyFeedItemList2;
        C1001610c3w c1001610c3w;
        Intrinsics.checkNotNullParameter(feedStyle, "feedStyle");
        Intrinsics.checkNotNullParameter(cityCode, "cityCode");
        NearbyPageType nearbyPageType = this.LIZ;
        NearbyPageType nearbyPageType2 = NearbyPageType.TAB_NEARBY;
        if (nearbyPageType != nearbyPageType2) {
            return;
        }
        if (feedStyle.isFull()) {
            z = C777310UUk.LIZ;
        } else {
            z = C777310UUk.LIZJ;
        }
        if (!z || C1006140cBF.LJIIJ(nearbyPageType2) != null) {
            return;
        }
        HashMap<C1001600c3v, C1001610c3w> mapLJFF = LJFF();
        if (mapLJFF != null && (c1001610c3w = mapLJFF.get(LIZ(feedStyle))) != null) {
            nearbyFeedItemList2 = c1001610c3w.LIZJ;
        } else {
            nearbyFeedItemList2 = null;
        }
        if (Intrinsics.areEqual(nearbyFeedItemList2, nearbyFeedItemList)) {
            return;
        }
        Observable.just(1).delay(C1003150c6Q.LIZIZ, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS53S1300000_23(this, feedStyle, nearbyFeedItemList, cityCode, 0), 26), new AConsumerS110S0100000_23((Function1) AFLambdaS381S0000000_23.get$arr$(NitaOptAB.OPEN_ALL), 26));
    }
}
