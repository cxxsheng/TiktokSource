package com.bytedance.android.shopping.anchorv4.vm;

import X.C321040CbT;
import X.C326790Ckk;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes53.dex */
public final class AnchorV4VM$clientStorage$1 extends Lambda implements Function1<AnchorV4State, Unit> {
    public final /* synthetic */ Function1<C321040CbT, Unit> $cb;
    public final /* synthetic */ AnchorV4VM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AnchorV4VM$clientStorage$1(Function1<? super C321040CbT, Unit> function1, AnchorV4VM anchorV4VM) {
        super(1);
        this.$cb = function1;
        this.this$0 = anchorV4VM;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AnchorV4State anchorV4State) {
        AnchorV4State it = anchorV4State;
        Intrinsics.checkNotNullParameter(it, "it");
        Function1<C321040CbT, Unit> function1 = this.$cb;
        C326790Ckk collapseInfo = it.getCollapseInfo();
        boolean z = false;
        if (collapseInfo != null && collapseInfo.LIZ) {
            z = true;
        }
        function1.invoke(new C321040CbT(z, this.this$0.pl1().LJFF));
        return Unit.INSTANCE;
    }
}
