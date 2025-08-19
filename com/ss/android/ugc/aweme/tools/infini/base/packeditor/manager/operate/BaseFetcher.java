package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate;

import X.AbstractC725420SQv;
import X.C725390SQs;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public abstract class BaseFetcher<T> {
    public final void LIZ(String debug) {
        Intrinsics.checkNotNullParameter(debug, "debug");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Fetcher inner | ");
        sb.append(getClass().getSimpleName());
        sb.append(" | ");
        sb.append(debug);
        C725390SQs.LIZ(new AbstractC725420SQv() { // from class: X.0SR0
        }, StringBuilderCache.release(sb));
    }
}
