package com.ss.android.ugc.aweme.closefriends.audio.wave.util;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.NumberOperationKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt___StringsKt;

/* loaded from: classes.dex */
public final class AudioWaveHelper {
    public static final List<Float> LIZ;

    static {
        Float fValueOf = Float.valueOf(0.6f);
        Float fValueOf2 = Float.valueOf(0.8f);
        Float fValueOf3 = Float.valueOf(0.1f);
        Float fValueOf4 = Float.valueOf(0.12f);
        Float fValueOf5 = Float.valueOf(0.4f);
        Float fValueOf6 = Float.valueOf(0.2f);
        LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{fValueOf, fValueOf2, fValueOf3, fValueOf4, Float.valueOf(0.14f), fValueOf, fValueOf5, fValueOf6, fValueOf3, fValueOf2, fValueOf, fValueOf5, fValueOf4, fValueOf3, fValueOf2, fValueOf, fValueOf5, fValueOf5, fValueOf5, fValueOf, fValueOf2, fValueOf3, fValueOf6, Float.valueOf(1.0f), fValueOf2, fValueOf, fValueOf2, fValueOf3, fValueOf4, fValueOf5, fValueOf});
    }

    public static List LIZIZ(String str) {
        if (str != null && str.length() != 0) {
            List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(StringsKt___StringsKt.chunked(str, 2, (AudioWaveHelper$resolveWaveList$result$1) new Function1<CharSequence, Integer>() { // from class: com.ss.android.ugc.aweme.closefriends.audio.wave.util.AudioWaveHelper$resolveWaveList$result$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Integer invoke(CharSequence charSequence) {
                    CharSequence it = charSequence;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return NumberOperationKt.toInt(it);
                }
            }));
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull, 10));
            Iterator it = listFilterNotNull.iterator();
            while (it.hasNext()) {
                arrayList.add(Float.valueOf(((Number) it.next()).intValue() / 100));
            }
            if (arrayList.size() < 3) {
                return LIZ;
            }
            return arrayList;
        }
        return LIZ;
    }

    public static String LIZ(float f, long j) {
        float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(j * RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(f, 0.0f), 1.0f), 0.0f);
        if (fCoerceAtLeast > 0.0f && fCoerceAtLeast < 1000.0f) {
            fCoerceAtLeast = 1000.0f;
        }
        int i = (int) (fCoerceAtLeast / 1000);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append('\"');
        return StringBuilderCache.release(sb);
    }
}
