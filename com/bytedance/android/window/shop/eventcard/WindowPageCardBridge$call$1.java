package com.bytedance.android.window.shop.eventcard;

import X.C01ZL;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final /* synthetic */ class WindowPageCardBridge$call$1 extends FunctionReferenceImpl implements Function1<String, Boolean> {
    public WindowPageCardBridge$call$1(Object obj) {
        super(1, obj, C01ZL.class, "checkBlocked", "checkBlocked(Ljava/lang/String;)Ljava/lang/Boolean;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        C01ZL c01zl = (C01ZL) this.receiver;
        c01zl.getClass();
        Boolean bool = c01zl.LIZ.get(p0);
        if (bool != null) {
            c01zl.LIZ.put(p0, Boolean.FALSE);
        }
        return bool;
    }
}
