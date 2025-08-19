package com.ss.android.ugc.aweme.playlet.cinema.middleware;

import X.C0M4N;
import X.C1700390uF0;
import X.C1B12;
import X.C1B17;
import X.C1B19;
import X.C2202161B0p;
import X.C2202171B0q;
import X.C2202181B0r;
import X.C2202191B0s;
import X.C2202201B0t;
import X.C2202221B0v;
import X.C2202231B0w;
import X.InterfaceC2202211B0u;
import X.InterfaceC23656098p;
import X.InterfaceC810202zJ;
import X.InterfaceC934050aIy;
import Y.AActionS604S0100000_46;
import Y.AConsumerS133S0100000_46;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.playlet.cinema.common.OperatorType;
import com.ss.android.ugc.aweme.playlet.cinema.common.PlayletCinemaRequestType;
import com.ss.android.ugc.aweme.playlet.cinema.preload.PlayletCinemaCardResourcePrefetcher;
import com.ss.android.ugc.aweme.playlet.cinema.preload.PlayletCinemaTabDataPreload;
import com.ss.android.ugc.aweme.playlet.cinema.preload.PrefetchSource;
import com.ss.android.ugc.aweme.playlet.cinema.repository.filter.DataFilterManager;
import com.ss.android.ugc.aweme.playlet.cinema.repository.transformer.DataTransformerManager;
import com.ss.android.ugc.aweme.playlet.model.PlayletCinemaCardFeedStruct;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS268S0300000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

/* loaded from: classes42.dex */
public final class PlayletCinemaLoadDataMiddleware implements InterfaceC934050aIy<C1B19, InterfaceC2202211B0u> {
    public final String LIZ;
    public final String LIZIZ;
    public String LIZJ;
    public Job LIZLLL;
    public Job LJ;
    public Disposable LJFF;
    public final Lazy LJI;
    public final Lazy LJII;

    @Override // X.InterfaceC934050aIy
    public final Class<InterfaceC2202211B0u> LIZ() {
        return InterfaceC2202211B0u.class;
    }

    public PlayletCinemaLoadDataMiddleware(String mPageName, String mPreviousPage) {
        Intrinsics.checkNotNullParameter(mPageName, "mPageName");
        Intrinsics.checkNotNullParameter(mPreviousPage, "mPreviousPage");
        this.LIZ = mPageName;
        this.LIZIZ = mPreviousPage;
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(760));
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(761));
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00b0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(X.C0M4N r11, com.ss.android.ugc.aweme.playlet.cinema.common.PlayletCinemaRequestType r12, boolean r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            r10 = this;
            boolean r0 = r14 instanceof com.ss.android.ugc.aweme.playlet.cinema.middleware.PlayletCinemaLoadDataMiddleware$doRefresh$1
            if (r0 == 0) goto Lb1
            r5 = r14
            com.ss.android.ugc.aweme.playlet.cinema.middleware.PlayletCinemaLoadDataMiddleware$doRefresh$1 r5 = (com.ss.android.ugc.aweme.playlet.cinema.middleware.PlayletCinemaLoadDataMiddleware$doRefresh$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lb1
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r9 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r7 = 0
            r2 = 1
            r6 = 3
            r8 = 2
            r3 = 0
            if (r0 == 0) goto L3d
            if (r0 == r2) goto L2d
            if (r0 == r8) goto L89
            if (r0 != r6) goto Lb8
            kotlin.ResultKt.throwOnFailure(r9)
        L2a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2d:
            java.lang.Object r12 = r5.L$2
            com.ss.android.ugc.aweme.playlet.cinema.common.PlayletCinemaRequestType r12 = (com.ss.android.ugc.aweme.playlet.cinema.common.PlayletCinemaRequestType) r12
            java.lang.Object r11 = r5.L$1
            X.0M4N r11 = (X.C0M4N) r11
            java.lang.Object r1 = r5.L$0
            com.ss.android.ugc.aweme.playlet.cinema.middleware.PlayletCinemaLoadDataMiddleware r1 = (com.ss.android.ugc.aweme.playlet.cinema.middleware.PlayletCinemaLoadDataMiddleware) r1
            kotlin.ResultKt.throwOnFailure(r9)
            goto L67
        L3d:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlinx.coroutines.Job r0 = r10.LIZLLL
            if (r0 == 0) goto L64
            boolean r0 = r0.isActive()
            if (r0 != r2) goto L64
            if (r13 == 0) goto Lc0
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.playlet.cinema.middleware.PlayletCinemaLoadDataMiddleware$doRefresh$2 r0 = new com.ss.android.ugc.aweme.playlet.cinema.middleware.PlayletCinemaLoadDataMiddleware$doRefresh$2
            r0.<init>(r10, r3)
            r5.L$0 = r10
            r5.L$1 = r11
            r5.L$2 = r12
            r5.label = r2
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r5)
            if (r0 != r4) goto L66
            return r4
        L64:
            r1 = r10
            goto L67
        L66:
            r1 = r10
        L67:
            kotlinx.coroutines.Job r0 = r1.LJ
            if (r0 == 0) goto L9d
            boolean r0 = r0.isActive()
            if (r0 != r2) goto L9d
            kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.playlet.cinema.middleware.PlayletCinemaLoadDataMiddleware$doRefresh$3 r0 = new com.ss.android.ugc.aweme.playlet.cinema.middleware.PlayletCinemaLoadDataMiddleware$doRefresh$3
            r0.<init>(r1, r3)
            r5.L$0 = r1
            r5.L$1 = r11
            r5.L$2 = r12
            r5.label = r8
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r0, r5)
            if (r0 != r4) goto L98
            return r4
        L89:
            java.lang.Object r12 = r5.L$2
            com.ss.android.ugc.aweme.playlet.cinema.common.PlayletCinemaRequestType r12 = (com.ss.android.ugc.aweme.playlet.cinema.common.PlayletCinemaRequestType) r12
            java.lang.Object r11 = r5.L$1
            X.0M4N r11 = (X.C0M4N) r11
            java.lang.Object r1 = r5.L$0
            com.ss.android.ugc.aweme.playlet.cinema.middleware.PlayletCinemaLoadDataMiddleware r1 = (com.ss.android.ugc.aweme.playlet.cinema.middleware.PlayletCinemaLoadDataMiddleware) r1
            kotlin.ResultKt.throwOnFailure(r9)
        L98:
            X.1B0s r0 = X.C2202191B0s.LIZ
            r11.Ej0(r0, r7)
        L9d:
            com.ss.android.ugc.aweme.playlet.cinema.middleware.PlayletCinemaLoadDataMiddleware$doRefresh$4 r0 = new com.ss.android.ugc.aweme.playlet.cinema.middleware.PlayletCinemaLoadDataMiddleware$doRefresh$4
            r0.<init>(r1, r12, r11, r3)
            r5.L$0 = r3
            r5.L$1 = r3
            r5.L$2 = r3
            r5.label = r6
            java.lang.Object r0 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r0, r5)
            if (r0 != r4) goto L2a
            return r4
        Lb1:
            com.ss.android.ugc.aweme.playlet.cinema.middleware.PlayletCinemaLoadDataMiddleware$doRefresh$1 r5 = new com.ss.android.ugc.aweme.playlet.cinema.middleware.PlayletCinemaLoadDataMiddleware$doRefresh$1
            r5.<init>(r10, r14)
            goto L12
        Lb8:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Lc0:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.cinema.middleware.PlayletCinemaLoadDataMiddleware.LIZLLL(X.0M4N, com.ss.android.ugc.aweme.playlet.cinema.common.PlayletCinemaRequestType, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.InterfaceC934050aIy
    public final Object LIZIZ(C0M4N c0m4n, Object obj, InterfaceC23656098p interfaceC23656098p, Continuation continuation) {
        C1700390uF0 c1700390uF0;
        PlayletCinemaCardFeedStruct playletCinemaCardFeedStruct;
        Object objCoroutineScope;
        C1B19 c1b19 = (C1B19) obj;
        InterfaceC2202211B0u interfaceC2202211B0u = (InterfaceC2202211B0u) interfaceC23656098p;
        if (interfaceC2202211B0u instanceof C2202221B0v) {
            PlayletCinemaRequestType playletCinemaRequestType = PlayletCinemaRequestType.INIT;
            LIZJ(this, c0m4n, playletCinemaRequestType, false, 4);
            Object objLIZLLL = LIZLLL(c0m4n, playletCinemaRequestType, false, continuation);
            if (objLIZLLL != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return Unit.INSTANCE;
            }
            return objLIZLLL;
        }
        if (interfaceC2202211B0u instanceof C2202231B0w) {
            Job job = this.LJ;
            if (job != null && job.isActive()) {
                objCoroutineScope = Unit.INSTANCE;
            } else {
                Job job2 = this.LIZLLL;
                if (job2 != null && job2.isActive()) {
                    c0m4n.Ej0(C2202191B0s.LIZ, false);
                    objCoroutineScope = Unit.INSTANCE;
                } else {
                    objCoroutineScope = CoroutineScopeKt.coroutineScope(new PlayletCinemaLoadDataMiddleware$doLoadMore$2(this, c0m4n, null), continuation);
                    if (objCoroutineScope != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        objCoroutineScope = Unit.INSTANCE;
                    }
                }
            }
            if (objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objCoroutineScope;
            }
            return Unit.INSTANCE;
        }
        if (interfaceC2202211B0u instanceof C1B17) {
            LIZJ(this, c0m4n, null, false, 6);
            Object objLIZLLL2 = LIZLLL(c0m4n, PlayletCinemaRequestType.REFRESH, false, continuation);
            if (objLIZLLL2 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objLIZLLL2;
            }
            return Unit.INSTANCE;
        }
        if (interfaceC2202211B0u instanceof C2202201B0t) {
            this.LIZJ = ((C2202201B0t) interfaceC2202211B0u).LIZ;
            Object objLIZLLL3 = LIZLLL(c0m4n, PlayletCinemaRequestType.REFRESH, true, continuation);
            if (objLIZLLL3 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objLIZLLL3;
            }
            return Unit.INSTANCE;
        }
        if (interfaceC2202211B0u instanceof C2202171B0q) {
            LIZJ(this, c0m4n, null, ((C2202171B0q) interfaceC2202211B0u).LIZ, 2);
        } else {
            if (interfaceC2202211B0u instanceof C2202181B0r) {
                Object objLIZLLL4 = LIZLLL(c0m4n, PlayletCinemaRequestType.REFRESH, true, continuation);
                if (objLIZLLL4 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objLIZLLL4;
                }
                return Unit.INSTANCE;
            }
            if (interfaceC2202211B0u instanceof C2202161B0p) {
                C2202161B0p c2202161B0p = (C2202161B0p) interfaceC2202211B0u;
                List<PlayletCinemaCardFeedStruct> list = c2202161B0p.LIZ;
                boolean z = c2202161B0p.LIZIZ;
                if (!list.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    for (C2Model c2Model : c1b19.LIZJ.LIZ) {
                        if ((c2Model instanceof C1700390uF0) && (c1700390uF0 = (C1700390uF0) c2Model) != null && (playletCinemaCardFeedStruct = c1700390uF0.a) != null && (!z || !playletCinemaCardFeedStruct.isRecentlyWatching.booleanValue())) {
                            arrayList.add(playletCinemaCardFeedStruct);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.addAll(list);
                    arrayList2.addAll(arrayList);
                    Iterator it = ((List) ((DataFilterManager) this.LJI.getValue()).LIZ.getValue()).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC810202zJ) it.next()).refresh();
                    }
                    List<C2Model> listLIZ = ((DataTransformerManager) this.LJII.getValue()).LIZ(((DataFilterManager) this.LJI.getValue()).LIZ(arrayList2));
                    c0m4n.wM(new C1B12(listLIZ, OperatorType.REPLACE, c1b19.LIZJ.LIZIZ));
                    ConcurrentLinkedQueue<C1700390uF0> concurrentLinkedQueue = PlayletCinemaCardResourcePrefetcher.LIZ;
                    PlayletCinemaCardResourcePrefetcher.LIZIZ(listLIZ, PrefetchSource.FORCE_INSERT);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static void LIZJ(PlayletCinemaLoadDataMiddleware playletCinemaLoadDataMiddleware, C0M4N c0m4n, PlayletCinemaRequestType playletCinemaRequestType, boolean z, int i) {
        Observable observableSubscribeOn;
        Observable observableObserveOn;
        if ((i & 2) != 0) {
            playletCinemaRequestType = PlayletCinemaRequestType.REFRESH;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        Disposable disposableSubscribe = null;
        if (z) {
            Disposable disposable = playletCinemaLoadDataMiddleware.LJFF;
            if (disposable != null) {
                disposable.dispose();
            }
            playletCinemaLoadDataMiddleware.LJFF = null;
        } else {
            Disposable disposable2 = playletCinemaLoadDataMiddleware.LJFF;
            if (disposable2 != null && disposable2.isDisposed()) {
                return;
            }
        }
        boolean z2 = PlayletCinemaTabDataPreload.LIZ;
        Observable observableLIZJ = PlayletCinemaTabDataPreload.LIZJ(playletCinemaRequestType, playletCinemaLoadDataMiddleware.LIZ, playletCinemaLoadDataMiddleware.LIZIZ);
        if (observableLIZJ != null && (observableSubscribeOn = observableLIZJ.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
            disposableSubscribe = observableObserveOn.subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(c0m4n, 725), 113), new AConsumerS133S0100000_46((Function1) new ALambdaS268S0300000_46(playletCinemaLoadDataMiddleware, playletCinemaRequestType, c0m4n, 36), 113), new AActionS604S0100000_46(playletCinemaLoadDataMiddleware, 14));
        }
        playletCinemaLoadDataMiddleware.LJFF = disposableSubscribe;
    }
}
