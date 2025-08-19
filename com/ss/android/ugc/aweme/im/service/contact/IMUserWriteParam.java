package com.ss.android.ugc.aweme.im.service.contact;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class IMUserWriteParam {
    public final String LIZ;
    public final List<IMUserColumnsV2> LIZIZ;
    public final String LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(scene:");
        sb.append(this.LIZ);
        sb.append(",columns:");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(this.LIZIZ, null, null, null, 0, null, AFLambdaS360S0000000_8.get$arr$(233), 31, null));
        sb.append(",strategy:");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public IMUserWriteParam(String scene, List<? extends IMUserColumnsV2> updateColumns, String strategy) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(updateColumns, "updateColumns");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.LIZ = scene;
        this.LIZIZ = updateColumns;
        this.LIZJ = strategy;
    }
}
