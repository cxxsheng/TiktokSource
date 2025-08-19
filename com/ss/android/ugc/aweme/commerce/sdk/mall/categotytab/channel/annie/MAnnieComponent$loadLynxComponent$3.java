package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.annie;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final /* synthetic */ class MAnnieComponent$loadLynxComponent$3 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public MAnnieComponent$loadLynxComponent$3(Object obj) {
        super(1, obj, MAnnieComponent.class, "finishRefresh", "finishRefresh(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((MAnnieComponent) this.receiver).LJI();
    }
}
