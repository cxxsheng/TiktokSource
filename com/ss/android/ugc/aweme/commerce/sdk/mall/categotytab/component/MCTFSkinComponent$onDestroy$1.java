package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes7.dex */
public final /* synthetic */ class MCTFSkinComponent$onDestroy$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public MCTFSkinComponent$onDestroy$1(Object obj) {
        super(1, obj, MCTFSkinComponent.class, "themeChangeListener", "themeChangeListener(Z)V", 0);
    }

    public final void invoke(boolean z) {
        ((MCTFSkinComponent) this.receiver).LJII();
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }
}
