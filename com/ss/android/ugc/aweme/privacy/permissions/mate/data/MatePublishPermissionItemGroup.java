package com.ss.android.ugc.aweme.privacy.permissions.mate.data;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class MatePublishPermissionItemGroup {
    public final List<String> LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('(');
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(this.LIZ, null, null, null, 0, null, AFLambdaS381S0000000_23.get$arr$(254), 31, null));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public MatePublishPermissionItemGroup(List<String> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.LIZ = items;
    }
}
