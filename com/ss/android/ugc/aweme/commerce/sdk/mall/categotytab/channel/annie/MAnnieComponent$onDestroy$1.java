package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.annie;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes7.dex */
public final /* synthetic */ class MAnnieComponent$onDestroy$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public MAnnieComponent$onDestroy$1(Object obj) {
        super(1, obj, MAnnieComponent.class, "themeChangeListener", "themeChangeListener(Z)V", 0);
    }

    public final void invoke(boolean z) {
        ((MAnnieComponent) this.receiver).LJIIL(z);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }
}
