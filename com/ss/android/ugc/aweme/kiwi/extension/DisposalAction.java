package com.ss.android.ugc.aweme.kiwi.extension;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class DisposalAction {
    public Function0<Unit> LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.kiwi.extension.DisposalAction$disposalAction$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            Function0<Unit> function0 = this.this$0.LIZ;
            if (function0 != null) {
                function0.invoke();
            }
            this.this$0.LIZ = null;
            return Unit.INSTANCE;
        }
    });

    public DisposalAction(Function0<Unit> function0) {
        this.LIZ = function0;
    }
}
