package com.ss.android.ugc.aweme.rewarded_ad.utils;

import X.InterfaceC811520Vlj;
import Y.AConsumerS106S0100000_19;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS47S0100100_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes13.dex */
public final class RewardedAdTimerNG {
    public volatile long LIZ;
    public volatile long LIZIZ;
    public volatile float LIZJ;
    public volatile Disposable LIZLLL;
    public volatile List<InterfaceC811520Vlj> LJ = new ArrayList();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class UpdateType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ UpdateType[] $VALUES;
        public static final UpdateType BONUS;
        public static final UpdateType DEFAULT;

        public static EnumEntries<UpdateType> getEntries() {
            return $ENTRIES;
        }

        public static UpdateType[] values() {
            return (UpdateType[]) $VALUES.clone();
        }

        static {
            UpdateType updateType = new UpdateType("DEFAULT", 0);
            DEFAULT = updateType;
            UpdateType updateType2 = new UpdateType("BONUS", 1);
            BONUS = updateType2;
            UpdateType[] updateTypeArr = {updateType, updateType2};
            $VALUES = updateTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(updateTypeArr);
        }

        public static UpdateType valueOf(String str) {
            return (UpdateType) Enum.valueOf(UpdateType.class, str);
        }

        public UpdateType(String str, int i) {
        }
    }

    public final synchronized boolean LIZ() {
        boolean z;
        if (this.LIZ < this.LIZIZ) {
            z = false;
        } else {
            z = true;
        }
        return z;
    }

    public final synchronized void LIZJ() {
        if (LIZ()) {
            return;
        }
        if (this.LIZLLL == null) {
            Iterator it = ((ArrayList) this.LJ).iterator();
            while (it.hasNext()) {
                ((InterfaceC811520Vlj) it.next()).LIZ(true);
            }
            Observable<Long> observableInterval = Observable.interval(50L, TimeUnit.MILLISECONDS);
            final RewardedAdTimerNG$startTimer$1 rewardedAdTimerNG$startTimer$1 = (RewardedAdTimerNG$startTimer$1) new Function1<Long, Boolean>() { // from class: com.ss.android.ugc.aweme.rewarded_ad.utils.RewardedAdTimerNG$startTimer$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(Long l) {
                    Long it2 = l;
                    Intrinsics.checkNotNullParameter(it2, "it");
                    return Boolean.valueOf(!AppMonitor.INSTANCE.isAppBackground());
                }
            };
            this.LIZLLL = observableInterval.filter(new Predicate(rewardedAdTimerNG$startTimer$1) { // from class: X.0UgO
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(rewardedAdTimerNG$startTimer$1, "function");
                    this.a = rewardedAdTimerNG$startTimer$1;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS47S0100100_19(this, 50L, 2), 204), new AConsumerS106S0100000_19((Function1) RewardedAdTimerNG$startTimer$3.INSTANCE, 204));
        }
    }

    public RewardedAdTimerNG(long j) {
        this.LIZIZ = j;
    }

    public final synchronized void LIZIZ(InterfaceC811520Vlj interfaceC811520Vlj) {
        if (interfaceC811520Vlj == null) {
            return;
        }
        if (!((ArrayList) this.LJ).contains(interfaceC811520Vlj)) {
            ((ArrayList) this.LJ).add(interfaceC811520Vlj);
            interfaceC811520Vlj.LJIIIZ(0L, this.LIZJ, UpdateType.DEFAULT);
            if (LIZ()) {
                interfaceC811520Vlj.onComplete();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0020 A[Catch: all -> 0x0028, TryCatch #0 {, blocks: (B:4:0x0003, B:5:0x000b, B:7:0x0011, B:8:0x001c, B:10:0x0020, B:11:0x0023), top: B:17:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LIZLLL(boolean r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            if (r4 != 0) goto L1c
            java.util.List<X.0Vlj> r0 = r3.LJ     // Catch: java.lang.Throwable -> L28
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L28
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> L28
        Lb:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L28
            if (r0 == 0) goto L1c
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> L28
            X.0Vlj r1 = (X.InterfaceC811520Vlj) r1     // Catch: java.lang.Throwable -> L28
            r0 = 0
            r1.LIZ(r0)     // Catch: java.lang.Throwable -> L28
            goto Lb
        L1c:
            io.reactivex.disposables.Disposable r0 = r3.LIZLLL     // Catch: java.lang.Throwable -> L28
            if (r0 == 0) goto L23
            r0.dispose()     // Catch: java.lang.Throwable -> L28
        L23:
            r0 = 0
            r3.LIZLLL = r0     // Catch: java.lang.Throwable -> L28
            monitor-exit(r3)
            return
        L28:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.rewarded_ad.utils.RewardedAdTimerNG.LIZLLL(boolean):void");
    }

    public final synchronized void LJ(long j, UpdateType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        long jCoerceIn = RangesKt___RangesKt.coerceIn(this.LIZ + j, 0L, this.LIZIZ);
        long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(jCoerceIn - this.LIZ, 0L);
        if (jCoerceAtLeast == 0) {
            return;
        }
        this.LIZ = jCoerceIn;
        this.LIZJ = RangesKt___RangesKt.coerceAtMost(this.LIZ / this.LIZIZ, 1.0f);
        Iterator it = ((ArrayList) this.LJ).iterator();
        while (it.hasNext()) {
            InterfaceC811520Vlj interfaceC811520Vlj = (InterfaceC811520Vlj) it.next();
            interfaceC811520Vlj.LJIIIZ(jCoerceAtLeast, this.LIZJ, type);
            if (LIZ()) {
                interfaceC811520Vlj.onComplete();
            }
        }
    }
}
