package com.ss.android.ugc.aweme.homepage.touch.freq;

import X.AbstractC1021500ca1;
import X.C1015790cQo;
import X.C376701Rq;
import X.C963850b52;
import Y.AConsumerS110S0100000_23;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachFrameConfigAB;
import com.ss.android.ugc.aweme.homepage.touch.utils.MsgReachDebugHelper;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes17.dex */
public final class MsgReachFreqManager {
    public static final /* synthetic */ int LJ = 0;
    public Disposable LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 410));
    public final Keva LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("message_reach_frequency_manager", 1);
    public final Keva LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("message_reach_scene_received_time", 1);

    public final boolean LIZ(AbstractC1021500ca1 trigger) {
        List<String> listLIZIZ;
        long jLongValue;
        Object next;
        long jLongValue2;
        long jLongValue3;
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Lazy lazy = MsgReachDebugHelper.LIZ;
        List<C963850b52> listLIZIZ2 = ((C376701Rq) MsgReachFrameConfigAB.LIZIZ.getValue()).LIZIZ();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Object obj = null;
        if (listLIZIZ2 != null) {
            Iterator<T> it = listLIZIZ2.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C963850b52) next).LIZLLL(), trigger.LIZ())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C963850b52 c963850b52 = (C963850b52) next;
            if (c963850b52 != null) {
                if (!c963850b52.LIZ()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("isOverLimit, source = ");
                    sb.append(trigger.LIZ());
                    sb.append(", enable = false");
                    ALog.i("FreqManager", StringBuilderCache.release(sb));
                    return true;
                }
                Long l = (Long) ((ConcurrentHashMap) this.LIZ.getValue()).get(c963850b52.LIZLLL());
                if (l != null) {
                    jLongValue2 = l.longValue();
                } else {
                    jLongValue2 = 0;
                }
                if (jCurrentTimeMillis - jLongValue2 < c963850b52.LIZJ() * 1000) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("frequency, source = ");
                    sb2.append(trigger.LIZ());
                    sb2.append(", interval = ");
                    Long l2 = (Long) ((ConcurrentHashMap) this.LIZ.getValue()).get(c963850b52.LIZLLL());
                    if (l2 != null) {
                        jLongValue3 = l2.longValue();
                    } else {
                        jLongValue3 = 0;
                    }
                    sb2.append(jCurrentTimeMillis - jLongValue3);
                    sb2.append(", timeLimit = ");
                    sb2.append(c963850b52.LIZJ());
                    ALog.i("FreqManager", StringBuilderCache.release(sb2));
                    return true;
                }
            }
        }
        if (listLIZIZ2 != null) {
            Iterator<T> it2 = listLIZIZ2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (Intrinsics.areEqual(((C963850b52) next2).LIZLLL(), "global")) {
                    obj = next2;
                    break;
                }
            }
            C963850b52 c963850b522 = (C963850b52) obj;
            if (c963850b522 != null && !Intrinsics.areEqual(C1015790cQo.LIZJ, trigger) && ((listLIZIZ = c963850b522.LIZIZ()) == null || !listLIZIZ.contains(trigger.LIZ()))) {
                Collection collectionValues = ((ConcurrentHashMap) this.LIZ.getValue()).values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                Long l3 = (Long) CollectionsKt___CollectionsKt.maxOrNull((Iterable) collectionValues);
                if (l3 != null) {
                    jLongValue = l3.longValue();
                } else {
                    jLongValue = 0;
                }
                LongRange longRangeUntil = RangesKt___RangesKt.until(jLongValue, jLongValue + (c963850b522.LIZJ() * 1000));
                long first = longRangeUntil.getFirst();
                if (jCurrentTimeMillis <= longRangeUntil.getLast() && first <= jCurrentTimeMillis) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("global frequency, source=");
                    sb3.append(trigger.LIZ());
                    sb3.append(", curTime=");
                    sb3.append(jCurrentTimeMillis);
                    sb3.append(", globalLimitRange=");
                    sb3.append(longRangeUntil);
                    sb3.append(", timeLimit=");
                    sb3.append(c963850b522.LIZJ());
                    ALog.i("FreqManager", StringBuilderCache.release(sb3));
                    long jLIZJ = (jLongValue + (c963850b522.LIZJ() * 1000)) - jCurrentTimeMillis;
                    if (jLIZJ > 0) {
                        Disposable disposable = this.LIZIZ;
                        if (disposable != null) {
                            disposable.dispose();
                        }
                        this.LIZIZ = Observable.timer(jLIZJ, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS110S0100000_23((Function1) AFLambdaS381S0000000_23.get$arr$(223), 59), new AConsumerS110S0100000_23((Function1) MsgReachFreqManager$isOverLimit$4$2.INSTANCE, 59));
                        return true;
                    }
                    return true;
                }
            }
        }
        ((ConcurrentHashMap) this.LIZ.getValue()).put(trigger.LIZ(), Long.valueOf(System.currentTimeMillis()));
        this.LIZJ.storeString("last_request_time", GsonProtectorUtils.toJson(Json.INSTANCE.getGson(), this.LIZ.getValue()));
        return false;
    }
}
