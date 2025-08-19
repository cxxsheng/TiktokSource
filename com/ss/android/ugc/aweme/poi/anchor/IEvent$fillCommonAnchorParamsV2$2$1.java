package com.ss.android.ugc.aweme.poi.anchor;

import X.InterfaceC207680168l;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public /* synthetic */ class IEvent$fillCommonAnchorParamsV2$2$1 extends FunctionReferenceImpl implements Function2<String, Object, Unit> {
    public IEvent$fillCommonAnchorParamsV2$2$1(Object obj) {
        super(2, obj, InterfaceC207680168l.class, "put", "put(Ljava/lang/String;Ljava/lang/Object;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, Object obj) {
        invoke2(str, obj);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0, Object obj) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((InterfaceC207680168l) this.receiver).put(p0, obj);
    }
}
