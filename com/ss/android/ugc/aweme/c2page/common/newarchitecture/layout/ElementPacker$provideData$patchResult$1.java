package com.ss.android.ugc.aweme.c2page.common.newarchitecture.layout;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public /* synthetic */ class ElementPacker$provideData$patchResult$1 extends FunctionReferenceImpl implements Function1<Aweme, Boolean> {
    public ElementPacker$provideData$patchResult$1(Object obj) {
        super(1, obj, ElementPacker.class, "allowRepair", "allowRepair(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(Aweme p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(((ElementPacker) this.receiver).LIZ(p0));
    }
}
