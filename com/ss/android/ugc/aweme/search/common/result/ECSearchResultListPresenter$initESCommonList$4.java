package com.ss.android.ugc.aweme.search.common.result;

import X.C918990Zug;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final /* synthetic */ class ECSearchResultListPresenter$initESCommonList$4 extends FunctionReferenceImpl implements Function1<String, Integer> {
    public ECSearchResultListPresenter$initESCommonList$4(Object obj) {
        super(1, obj, C918990Zug.class, "preLoadConfigFunc", "preLoadConfigFunc(Ljava/lang/String;)I", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Integer invoke(String p0) {
        int i;
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        if (Intrinsics.areEqual(p0, "double")) {
            i = 2;
        } else {
            i = 1;
        }
        return Integer.valueOf(i);
    }
}
