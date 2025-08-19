package com.bytedance.android.window.shop.home.presenter.plugin.eventcard;

import X.AbstractC281970Aue;
import X.C610220Npp;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public /* synthetic */ class ECWindowEventHandlePlugin$prepareLynxEventCard$1$1 extends FunctionReferenceImpl implements Function1<AbstractC281970Aue, Boolean> {
    public ECWindowEventHandlePlugin$prepareLynxEventCard$1$1(Object obj) {
        super(1, obj, C610220Npp.class, "call", "call(Lcom/bytedance/android/window/shop/eventcard/windowevent/WindowPageEvent;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(AbstractC281970Aue p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(((C610220Npp) this.receiver).LIZ(p0));
    }
}
