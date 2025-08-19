package com.ss.android.ugc.aweme.commerce.sdk.events;

import X.C0O4A;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public /* synthetic */ class ProductEntranceClickEvent$buildParams$6$1 extends FunctionReferenceImpl implements Function2<String, String, Unit> {
    public ProductEntranceClickEvent$buildParams$6$1(Object obj) {
        super(2, obj, ProductEntranceClickEvent.class, "appendParam", "appendParam(Ljava/lang/String;Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
        invoke2(str, str2);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0, String str) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((C0O4A) this.receiver).LIZIZ(p0, str);
    }
}
