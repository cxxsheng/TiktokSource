package com.ss.android.ugc.aweme.account.business.ui;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes13.dex */
public final class AccountCountDownView$notifyTick$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ int $remainingSeconds;
    public final /* synthetic */ AccountCountDownView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountCountDownView$notifyTick$1(AccountCountDownView accountCountDownView, int i) {
        super(0);
        this.this$0 = accountCountDownView;
        this.$remainingSeconds = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        Function1<? super Integer, Unit> function1 = this.this$0.i;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(this.$remainingSeconds));
        }
        return Unit.INSTANCE;
    }
}
