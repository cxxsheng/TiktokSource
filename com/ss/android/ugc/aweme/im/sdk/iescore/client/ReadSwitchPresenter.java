package com.ss.android.ugc.aweme.im.sdk.iescore.client;

import X.C408190Fsk;
import X.ConcurrentMapC2213961BeB;
import X.ConcurrentMapC2213971BeC;
import Y.AConsumerS99S0100000_12;
import Y.AFunctionS445S0100000_12;
import Y.AOSubscribeS83S1100000_12;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMReadSwitchReqExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMSetReadStateSettings;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS137S1100000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ReadSwitchPresenter {
    public static Disposable LIZ;
    public static Disposable LIZJ;
    public static volatile boolean LJ;
    public static final Observable<Unit> LIZIZ = Observable.interval(IMSetReadStateSettings.LIZ().LIZLLL(), TimeUnit.MILLISECONDS).flatMap(new AFunctionS445S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(414), 19)).subscribeOn(Schedulers.io());
    public static volatile boolean LIZLLL = true;

    static {
        PlatformAbility.LIZIZ.getApplication().LIZIZ(true).subscribe(new AConsumerS99S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(413), 51));
    }

    public static void LIZJ(boolean z) {
        if (!IMReadSwitchReqExp.LIZ()) {
            return;
        }
        if (z) {
            LJ = true;
        }
        Disposable disposable = LIZJ;
        if (LJ && disposable == null) {
            LIZJ = LIZIZ.subscribe(new AConsumerS99S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(415), 51));
        }
    }

    public static List LIZIZ(Map allUser, Map realReaders) {
        int size;
        Pair pair;
        int size2;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(allUser, "allUser");
        Intrinsics.checkNotNullParameter(realReaders, "realReaders");
        if (IMSetReadStateSettings.LIZJ() == -1) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : realReaders.entrySet()) {
            int size3 = 0;
            if (IMReadSwitchReqExp.LIZ()) {
                List list = (List) ConcurrentMapC2213961BeB.b.get(entry.getKey());
                if (list != null) {
                    size2 = list.size();
                } else {
                    size2 = 0;
                }
                Integer numValueOf2 = Integer.valueOf(size2);
                List list2 = (List) ConcurrentMapC2213971BeC.b.get(entry.getKey());
                if (list2 != null) {
                    numValueOf = Integer.valueOf(list2.size());
                } else {
                    numValueOf = null;
                }
                pair = TuplesKt.to(numValueOf2, numValueOf);
            } else {
                List list3 = (List) allUser.get(entry.getKey());
                if (list3 != null) {
                    size = list3.size();
                } else {
                    size = 0;
                }
                pair = TuplesKt.to(Integer.valueOf(size), 0);
            }
            int iIntValue = ((Number) pair.getFirst()).intValue();
            Integer num = (Integer) pair.getSecond();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("msg ");
            sb.append(((Number) entry.getKey()).longValue());
            sb.append(" onSize ");
            sb.append(iIntValue);
            sb.append(" offSize ");
            sb.append(num);
            IMLog.LIZ(StringBuilderCache.release(sb));
            if (iIntValue > 0 && ((List) entry.getValue()).size() == iIntValue) {
                arrayList.add(entry.getKey());
            } else {
                List list4 = (List) allUser.get(entry.getKey());
                if (list4 != null) {
                    size3 = list4.size();
                }
                int size4 = size3 - ((List) entry.getValue()).size();
                if (num != null && size4 == num.intValue()) {
                    arrayList.add(entry.getKey());
                }
            }
        }
        return arrayList;
    }

    public static void LIZ(String source, List messages, Function1 callBack) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        LIZ = Observable.create(new AOSubscribeS83S1100000_12(messages, source, 3)).window(50L).flatMap(new AFunctionS445S0100000_12((Function1) new ALambdaS137S1100000_12(source, (String) messages, (List<String>) 34), 19)).subscribeOn(Schedulers.io()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12(callBack, (Function1<? super Long, Unit>) 436), 51), new AConsumerS99S0100000_12((Function1) new ALambdaS485S0200000_12(messages, (List<C408190Fsk>) callBack, (Function1<? super Boolean, Unit>) 130), 51), new Action() { // from class: X.0Jkj
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        });
    }
}
