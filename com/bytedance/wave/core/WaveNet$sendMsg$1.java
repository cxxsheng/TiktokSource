package com.bytedance.wave.core;

import X.C0T5O;
import X.C1I4S;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes49.dex */
public final class WaveNet$sendMsg$1 extends Lambda implements Function1<C0T5O, Unit> {
    public final /* synthetic */ DispatchPath $dispatchPath;
    public final /* synthetic */ C0T5O $dispatchTime;
    public final /* synthetic */ Object $info;
    public final /* synthetic */ WaveNet this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WaveNet$sendMsg$1(WaveNet waveNet, Object obj, DispatchPath dispatchPath, C0T5O c0t5o) {
        super(1);
        this.this$0 = waveNet;
        this.$info = obj;
        this.$dispatchPath = dispatchPath;
        this.$dispatchTime = c0t5o;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C0T5O c0t5o) {
        C0T5O it = c0t5o;
        Intrinsics.checkNotNullParameter(it, "it");
        this.this$0.getClass();
        int i = C1I4S.LIZ[this.$dispatchPath.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 4) {
                    for (WaveNode waveNode : this.this$0.LJIIIIZZ) {
                        waveNode.LIZLLL(this.$info);
                    }
                }
            } else {
                this.this$0.LJIIIIZZ(new ALambdaS936S0100000_52(this, 93), true);
            }
        } else {
            WaveNetKt.LIZIZ(this.this$0, new ALambdaS936S0100000_52(this, 92));
        }
        return Unit.INSTANCE;
    }
}
