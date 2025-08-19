package com.ss.android.ugc.aweme.live.feedpage;

import X.C01AT;
import X.C03AO;
import X.C1690660tzJ;
import X.C783800Ui7;
import X.InterfaceC1659530tB6;
import X.RunnableC556400LlD;
import X.RunnableC556410LlE;
import Y.AConsumerS100S0100000_13;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.feature.RoomFeatureUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.experiment.CheckLiveStatusOpt;
import com.ss.android.ugc.aweme.experiment.NewUserFirstLaunchOptAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.live.feedpage.LivePartialComponentV2;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes6.dex */
public final class LivePartialComponentV2 extends AbsFeedComponent {
    public long j;
    public int k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public final long f11032m;
    public final HashSet<String> n;
    public long o;
    public long p;
    public int q;
    public int r;
    public TransmitHandler s;

    /* renamed from: t, reason: collision with root package name */
    public Disposable f11033t;
    public LivePartialRefreshHelper u;
    public final RunnableC556410LlE v;
    public final RunnableC556400LlD w;
    public final Lazy x;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "LivePartialComponentV2";
    }

    public final void LJJZ() {
        TransmitHandler transmitHandler = this.s;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacks2(transmitHandler, this.w);
        }
        long j = this.r * this.f11032m;
        long j2 = this.o;
        if (j <= j2) {
            TransmitHandler transmitHandler2 = this.s;
            if (transmitHandler2 != null) {
                transmitHandler2.post(this.w);
                return;
            }
            return;
        }
        TransmitHandler transmitHandler3 = this.s;
        if (transmitHandler3 == null) {
            return;
        }
        transmitHandler3.postDelayed(this.w, j - j2);
    }

    public final void LJL() {
        TransmitHandler transmitHandler = this.s;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacks2(transmitHandler, this.v);
        }
        long j = this.r * this.f11032m;
        long j2 = this.l;
        if (j <= j2) {
            TransmitHandler transmitHandler2 = this.s;
            if (transmitHandler2 != null) {
                transmitHandler2.post(this.v);
                return;
            }
            return;
        }
        TransmitHandler transmitHandler3 = this.s;
        if (transmitHandler3 == null) {
            return;
        }
        transmitHandler3.postDelayed(this.v, j - j2);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        Disposable disposable;
        TransmitHandler transmitHandler = this.s;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacks2(transmitHandler, this.v);
        }
        TransmitHandler transmitHandler2 = this.s;
        if (transmitHandler2 != null) {
            QmiHandler.removeCallbacks2(transmitHandler2, this.w);
        }
        Disposable disposable2 = this.f11033t;
        if (disposable2 != null && !disposable2.isDisposed()) {
            disposable2.dispose();
        }
        this.s = null;
        LivePartialRefreshHelper livePartialRefreshHelper = this.u;
        if (livePartialRefreshHelper != null && (disposable = livePartialRefreshHelper.LIZ) != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        this.u = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0LlE] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0LlD] */
    public LivePartialComponentV2(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.f11032m = 60000L;
        this.n = new HashSet<>();
        this.r = C01AT.LIZ;
        this.v = new Runnable() { // from class: X.0LlE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (C018J.LIZ) {
                    ExecutorService normalExecutor = TTExecutors.getNormalExecutor();
                    final LivePartialComponentV2 livePartialComponentV2 = this.a;
                    normalExecutor.submit(new Runnable() { // from class: X.0LlF
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            livePartialComponentV2.LJLIL(1);
                        }
                    });
                    return;
                }
                this.a.LJLIL(1);
            }
        };
        this.w = new Runnable() { // from class: X.0LlD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (C018J.LIZ) {
                    ExecutorService normalExecutor = TTExecutors.getNormalExecutor();
                    final LivePartialComponentV2 livePartialComponentV2 = this.a;
                    normalExecutor.submit(new Runnable() { // from class: X.0LlC
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            livePartialComponentV2.LJLIL(2);
                        }
                    });
                    return;
                }
                this.a.LJLIL(2);
            }
        };
        this.x = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(340));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        TransmitHandler transmitHandler = this.s;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacks2(transmitHandler, this.v);
        }
        TransmitHandler transmitHandler2 = this.s;
        if (transmitHandler2 != null) {
            QmiHandler.removeCallbacks2(transmitHandler2, this.w);
        }
        Disposable disposable = this.f11033t;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        this.l = System.currentTimeMillis() - this.j;
        this.o = System.currentTimeMillis() - this.p;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LivePartialComponentV2_onCreate_mHandler");
        this.s = transmitHandler;
        this.u = new LivePartialRefreshHelper();
        this.k = this.a.feedDataContext().getCurrentPosition();
    }

    public final void LJLIL(int i) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new LivePartialComponentV2$reportLog$1(i, System.currentTimeMillis() - this.j, System.currentTimeMillis() - this.p, this, null), 3, null);
        this.j = System.currentTimeMillis();
        this.l = 0L;
        this.o = 0L;
        this.p = System.currentTimeMillis();
        if (CheckLiveStatusOpt.LIZ()) {
            EventBusWrapper.post(new C03AO("interval", null));
        } else {
            LivePartialRefreshHelper livePartialRefreshHelper = this.u;
            if (livePartialRefreshHelper != null) {
                livePartialRefreshHelper.LIZIZ(this.a, this.n);
            }
        }
        LJL();
        LJJZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        this.j = System.currentTimeMillis();
        this.l = 0L;
        LJL();
        Aweme item = this.a.feedDataContext().getItem(i);
        if (item != null && item.isLive()) {
            HashSet<String> hashSet = this.n;
            String aid = item.getAid();
            if (aid == null) {
                aid = "";
            }
            hashSet.add(aid);
        }
        this.k = RangesKt___RangesKt.coerceAtLeast(this.k, this.a.feedDataContext().getCurrentPosition());
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) throws NumberFormatException {
        Scheduler schedulerIo;
        IRoom liveRoom;
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        Observable<Long> observableSubscribeOn = Observable.timer(5L, TimeUnit.SECONDS).subscribeOn(Schedulers.io());
        if (!NewUserFirstLaunchOptAB.LIZIZ() && !ABManager.getInstance().getBooleanValue(true, "live_interval_bg_opt", 31744, false)) {
            schedulerIo = AndroidSchedulers.mainThread();
        } else {
            schedulerIo = Schedulers.io();
        }
        this.f11033t = observableSubscribeOn.observeOn(schedulerIo).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(this, 551), 84), new AConsumerS100S0100000_13((Function1) AFLambdaS367S0000000_13.get$arr$(170), 84));
        if (this.j == 0) {
            this.j = System.currentTimeMillis();
            this.l = 0L;
        } else {
            this.l = System.currentTimeMillis() - this.j;
        }
        if (this.p == 0) {
            this.p = System.currentTimeMillis();
            this.q = this.a.feedDataContext().v3().size();
        } else {
            this.o = System.currentTimeMillis() - this.p;
        }
        long j = this.l;
        long j2 = this.r * this.f11032m;
        if (j < j2) {
            if (this.o >= j2) {
                LJLIL(2);
            } else {
                LJL();
                LJJZ();
            }
        } else {
            LJLIL(1);
        }
        List<Aweme> listV3 = this.a.feedDataContext().v3();
        ArrayList arrayList = new ArrayList();
        if (this.k + 1 < listV3.size()) {
            for (Aweme aweme : listV3.subList(this.k + 1, listV3.size())) {
                if (aweme != null && aweme.isLive() && (liveRoom = aweme.getLiveRoom()) != null) {
                    arrayList.add(liveRoom);
                }
            }
            Lazy lazy = RoomFeatureUtils.LIZ;
            RoomFeatureUtils.LIZIZ(arrayList, (C783800Ui7) this.x.getValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJJLIIIJJI(List<? extends Aweme> list, boolean z) throws NumberFormatException {
        IRoom liveRoom;
        Intrinsics.checkNotNullParameter(list, "list");
        int currentPosition = this.a.feedDataContext().getCurrentPosition();
        List<Aweme> listV3 = this.a.feedDataContext().v3();
        ArrayList arrayList = new ArrayList();
        if (this.k + 1 < listV3.size()) {
            for (Aweme aweme : listV3.subList(this.k + 1, listV3.size())) {
                if (aweme.isLive() && (liveRoom = aweme.getLiveRoom()) != null) {
                    arrayList.add(liveRoom);
                }
            }
            Lazy lazy = RoomFeatureUtils.LIZ;
            RoomFeatureUtils.LIZIZ(arrayList, (C783800Ui7) this.x.getValue());
        }
        int i = this.q;
        if (currentPosition < i && i < listV3.size()) {
            List<Aweme> listSubList = listV3.subList(currentPosition, this.q);
            int i2 = 0;
            if (listSubList != null && !listSubList.isEmpty()) {
                int size = listSubList.size();
                while (true) {
                    if (i2 >= size) {
                        break;
                    }
                    Aweme aweme2 = listSubList.get(i2);
                    if (CollectionsKt___CollectionsKt.contains(this.n, aweme2.getAid()) || !aweme2.isLive() || aweme2.isAd()) {
                        i2++;
                    } else {
                        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new LivePartialComponentV2$reportLog$1(3, System.currentTimeMillis() - this.j, System.currentTimeMillis() - this.p, this, null), 3, null);
                        break;
                    }
                }
            }
        }
        this.p = System.currentTimeMillis();
        this.o = 0L;
        this.q = this.a.feedDataContext().v3().size();
        LJJZ();
    }
}
