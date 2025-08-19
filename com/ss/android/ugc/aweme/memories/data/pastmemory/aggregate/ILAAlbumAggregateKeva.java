package com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate;

import X.C23659098s;
import X.C677030QaI;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ILAAlbumAggregateKeva {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(244));
    public static final ConcurrentHashMap<String, Integer> LIZIZ = new ConcurrentHashMap<>();

    public static Keva LIZ() {
        return (Keva) LIZ.getValue();
    }

    public static boolean LIZJ(String albumKey) {
        Intrinsics.checkNotNullParameter(albumKey, "albumKey");
        LIZIZ(albumKey);
        Keva kevaLIZ = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cnt_");
        sb.append(albumKey);
        return kevaLIZ.contains(StringBuilderCache.release(sb));
    }

    public static boolean LIZLLL(String albumKey) {
        Intrinsics.checkNotNullParameter(albumKey, "albumKey");
        LIZIZ(albumKey);
        Keva kevaLIZ = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cnt_");
        sb.append(albumKey);
        if (kevaLIZ.getLong(StringBuilderCache.release(sb), 0L) > 0) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(final String str) {
        final int i;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Keva kevaLIZ = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cnt_");
        sb.append(str);
        final long j = kevaLIZ.getLong(StringBuilderCache.release(sb), -1L);
        if (j > 0) {
            i = 1;
        } else if (j < 0) {
            i = -1;
        } else {
            i = -2;
        }
        ConcurrentHashMap<String, Integer> concurrentHashMap = LIZIZ;
        Integer num = concurrentHashMap.get(str);
        if (num != null && i == num.intValue()) {
            return;
        }
        concurrentHashMap.put(str, Integer.valueOf(i));
        MemoriesPlayerMob.LIZIZ(System.currentTimeMillis() - jCurrentTimeMillis, j, "query_album_valid", str, new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAAlbumAggregateKeva$innerMobWhenQueryKeva$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder memoryAggregateTrack = eventMapBuilder;
                Intrinsics.checkNotNullParameter(memoryAggregateTrack, "$this$memoryAggregateTrack");
                memoryAggregateTrack.appendParam("count", j);
                memoryAggregateTrack.appendParam("result", i);
                String str2 = str;
                Triple<Integer, Integer, Integer> tripleLIZJ = C677030QaI.LIZJ();
                int iIntValue = tripleLIZJ.getFirst().intValue();
                int iIntValue2 = tripleLIZJ.getSecond().intValue();
                int iIntValue3 = tripleLIZJ.getThird().intValue();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(iIntValue);
                sb2.append('-');
                sb2.append(C677030QaI.LJFF(iIntValue2));
                sb2.append('-');
                sb2.append(C677030QaI.LJFF(iIntValue3));
                String strRelease = StringBuilderCache.release(sb2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("PASTYEARTODAY_");
                sb3.append(strRelease);
                Object objLIZ = C23659098s.LIZ(Boolean.valueOf(Intrinsics.areEqual(str2, StringBuilderCache.release(sb3))), 1);
                if (objLIZ == null) {
                    objLIZ = 0;
                }
                memoryAggregateTrack.appendParam("is_past_today", ((Number) objLIZ).intValue());
                return Unit.INSTANCE;
            }
        });
    }
}
