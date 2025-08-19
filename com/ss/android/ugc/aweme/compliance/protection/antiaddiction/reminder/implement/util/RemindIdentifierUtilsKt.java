package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.util;

import X.C1317770kHs;
import com.bytedance.memoryx.StringBuilderCache;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;

/* loaded from: classes21.dex */
public final class RemindIdentifierUtilsKt {
    public static final String LIZIZ(LongRange period) {
        Intrinsics.checkNotNullParameter(period, "period");
        DateFormat dateTimeInstance = SimpleDateFormat.getDateTimeInstance(0, 0);
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Long[]{Long.valueOf(period.getFirst()), Long.valueOf(period.getLast())});
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            Date date = new Date();
            date.setTime(jLongValue);
            arrayList.add(date);
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, " => ", null, null, 0, null, new ALambdaS911S0100000_27(dateTimeInstance, 24), 30, null);
    }

    public static final C1317770kHs LIZLLL(LongRange period) {
        Intrinsics.checkNotNullParameter(period, "period");
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss 'GMT'Z", locale);
        Date date = new Date(period.getFirst());
        Date date2 = new Date(period.getLast());
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt__CollectionsKt.listOf((Object[]) new Date[]{date, date2}), " => ", null, null, 0, null, new ALambdaS911S0100000_27(simpleDateFormat, 25), 30, null);
        String str = new SimpleDateFormat("'GMT'Z", locale).format(date2);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return new C1317770kHs(strJoinToString$default, str);
    }

    public static final String LIZ(int i, int i2, long j) {
        Date date = new Date();
        date.setTime(j);
        DateFormat dateTimeInstance = SimpleDateFormat.getDateTimeInstance(0, 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(dateTimeInstance.format(date));
        sb.append(" - ");
        sb.append(i);
        sb.append(" minutes - ");
        sb.append(i2);
        return StringBuilderCache.release(sb);
    }

    public static final C1317770kHs LIZJ(int i, int i2, long j) {
        Date date = new Date(j);
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss 'GMT'Z", locale);
        String str = new SimpleDateFormat("'GMT'Z", locale).format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(simpleDateFormat.format(date));
        sb.append(" - ");
        sb.append(i);
        sb.append(" minutes - ");
        sb.append(i2);
        return new C1317770kHs(StringBuilderCache.release(sb), str);
    }
}
