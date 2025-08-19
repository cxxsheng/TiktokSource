package com.ss.android.ugc.aweme.snapshot;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.privacy.snapshot.SnapshotAction;
import java.text.DateFormat;
import java.util.Date;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;

/* loaded from: classes41.dex */
public final class Snapshot {
    public final SnapshotAction LIZ;
    public final Map<String, Object> LIZIZ;
    public final long LIZJ;

    public final String toString() {
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(this.LIZIZ.entrySet(), null, null, null, 0, null, AFLambdaS355S0000000_3.get$arr$(677), 31, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n            timeStamp:");
        Lazy lazy = DataUtil.LIZ;
        String str = ((DateFormat) DataUtil.LIZ.getValue()).format(new Date(this.LIZJ));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        sb.append(str);
        sb.append(",\n            level:");
        sb.append(this.LIZ.getLevel());
        sb.append(" type:");
        sb.append(this.LIZ.getScene().LIZ());
        sb.append(",\n            data:");
        sb.append(strJoinToString$default);
        sb.append("\n        ");
        return StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb));
    }

    public Snapshot(SnapshotAction action, Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = action;
        this.LIZIZ = data;
        this.LIZJ = System.currentTimeMillis();
    }
}
