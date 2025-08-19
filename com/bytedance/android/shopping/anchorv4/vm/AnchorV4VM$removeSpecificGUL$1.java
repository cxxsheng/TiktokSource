package com.bytedance.android.shopping.anchorv4.vm;

import X.C0D3Q;
import X.C332620Cu9;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes53.dex */
public final class AnchorV4VM$removeSpecificGUL$1 extends Lambda implements Function1<AnchorV4State, Unit> {
    public final /* synthetic */ int $index;
    public final /* synthetic */ AnchorV4VM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorV4VM$removeSpecificGUL$1(AnchorV4VM anchorV4VM, int i) {
        super(1);
        this.this$0 = anchorV4VM;
        this.$index = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AnchorV4State anchorV4State) {
        List mutableList;
        AnchorV4State it = anchorV4State;
        Intrinsics.checkNotNullParameter(it, "it");
        List<C332620Cu9> guessUVOS = it.getGuessUVOS();
        int size = 0;
        if (guessUVOS != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) guessUVOS)) != null) {
            int i = this.$index;
            AnchorV4VM anchorV4VM = this.this$0;
            if (i >= 0 && i < it.getGuessUVOS().size()) {
                mutableList.remove(i);
                anchorV4VM.jl1().LIZ = true;
            }
        } else {
            mutableList = null;
        }
        AnchorV4VM anchorV4VM2 = this.this$0;
        if (mutableList != null) {
            size = mutableList.size();
        }
        anchorV4VM2.g1 = size;
        this.this$0.setState(new ALambdaS891S0100000_7(mutableList, (List<C0D3Q>) 198));
        return Unit.INSTANCE;
    }
}
