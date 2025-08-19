package com.bytedance.android.shopping.anchorv3.comment.data;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes8.dex */
public final /* synthetic */ class CommentCacheManagerOld$genListCacheKey$idkey$1 extends FunctionReferenceImpl implements Function1<Long, String> {
    public static final CommentCacheManagerOld$genListCacheKey$idkey$1 INSTANCE = new CommentCacheManagerOld$genListCacheKey$idkey$1();

    public CommentCacheManagerOld$genListCacheKey$idkey$1() {
        super(1, Long.TYPE, "toString", "toString()Ljava/lang/String;", 0);
    }

    public final String invoke(long j) {
        return String.valueOf(j);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ String invoke(Long l) {
        return invoke(l.longValue());
    }
}
