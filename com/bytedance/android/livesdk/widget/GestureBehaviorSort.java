package com.bytedance.android.livesdk.widget;

import X.C06OH;
import Y.AComparatorS57S0000000_3;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class GestureBehaviorSort {
    @JvmStatic
    public static final ArrayList<WeakReference<C06OH>> LIZ(List<? extends WeakReference<C06OH>> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(list, new AComparatorS57S0000000_3(15));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("排序后的behavior：");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(listSortedWith, null, null, null, 0, null, AFLambdaS355S0000000_3.get$arr$(548), 31, null));
        ALogger.i("GestureBehaviorSort", StringBuilderCache.release(sb));
        return new ArrayList<>(listSortedWith);
    }
}
