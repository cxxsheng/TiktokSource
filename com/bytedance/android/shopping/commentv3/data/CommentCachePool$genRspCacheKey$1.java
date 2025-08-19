package com.bytedance.android.shopping.commentv3.data;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final /* synthetic */ class CommentCachePool$genRspCacheKey$1 extends FunctionReferenceImpl implements Function1<Object, String> {
    public static final CommentCachePool$genRspCacheKey$1 INSTANCE = new CommentCachePool$genRspCacheKey$1();

    public CommentCachePool$genRspCacheKey$1() {
        super(1, Intrinsics.Kotlin.class, "toString", "toString(Ljava/lang/Object;)Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final String invoke(Object obj) {
        return String.valueOf(obj);
    }
}
