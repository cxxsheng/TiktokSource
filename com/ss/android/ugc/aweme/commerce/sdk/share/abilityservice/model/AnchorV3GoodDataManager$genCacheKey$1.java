package com.ss.android.ugc.aweme.commerce.sdk.share.abilityservice.model;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public /* synthetic */ class AnchorV3GoodDataManager$genCacheKey$1 extends FunctionReferenceImpl implements Function1<String, String> {
    public static final AnchorV3GoodDataManager$genCacheKey$1 INSTANCE = new AnchorV3GoodDataManager$genCacheKey$1();

    public AnchorV3GoodDataManager$genCacheKey$1() {
        super(1, String.class, "toString", "toString()Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ String invoke(String str) {
        String str2 = str;
        invoke2(str2);
        return str2;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final String invoke2(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        p0.toString();
        return p0;
    }
}
