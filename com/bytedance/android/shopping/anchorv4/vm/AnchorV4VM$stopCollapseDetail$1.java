package com.bytedance.android.shopping.anchorv4.vm;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes53.dex */
public final class AnchorV4VM$stopCollapseDetail$1 extends Lambda implements Function1<AnchorV4State, Unit> {
    public final /* synthetic */ AnchorV4VM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorV4VM$stopCollapseDetail$1(AnchorV4VM anchorV4VM) {
        super(1);
        this.this$0 = anchorV4VM;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AnchorV4State anchorV4State) {
        AnchorV4State it = anchorV4State;
        Intrinsics.checkNotNullParameter(it, "it");
        this.this$0.setState(new ALambdaS891S0100000_7(it, 201));
        return Unit.INSTANCE;
    }
}
