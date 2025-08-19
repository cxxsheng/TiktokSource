package com.ss.android.ugc.aweme.socialrelation.utils;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class SRUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(List ids) {
        List listSubList;
        Intrinsics.checkNotNullParameter(ids, "ids");
        if (ids.size() > 20) {
            listSubList = ids.subList(0, 20);
        } else {
            listSubList = ids;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("count:");
        sb.append(ids.size());
        sb.append(", [");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(listSubList, null, null, null, 0, null, AFLambdaS360S0000000_8.get$arr$(311), 31, null));
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public static String LIZIZ(List items, Function1 transfer) {
        List listSubList;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(transfer, "transfer");
        if (items.size() > 20) {
            listSubList = items.subList(0, 20);
        } else {
            listSubList = items;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("count:");
        sb.append(items.size());
        sb.append(", [");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(listSubList, null, null, null, 0, null, new ALambdaS888S0100000_4(transfer, 705), 31, null));
        sb.append(']');
        return StringBuilderCache.release(sb);
    }
}
