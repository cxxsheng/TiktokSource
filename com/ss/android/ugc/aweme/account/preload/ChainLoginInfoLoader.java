package com.ss.android.ugc.aweme.account.preload;

import X.C0VE7;
import X.C0VEK;
import com.ss.android.ugc.aweme.account.shared.reader.AccountReader;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ChainLoginInfoLoader extends Preloader<C0VE7> {
    @Override // com.ss.android.ugc.aweme.account.preload.Preloader
    public final int LIZIZ() {
        return 2;
    }

    @Override // com.ss.android.ugc.aweme.account.preload.Preloader
    public final long LIZ() {
        return TimeUnit.SECONDS.toMillis(3L);
    }

    @Override // com.ss.android.ugc.aweme.account.preload.Preloader
    public final void LJ(Function1<? super C0VE7, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        AccountReader accountReader = AccountReader.LIZ;
        C0VEK c0vek = new C0VEK(new ALambdaS903S0100000_19(callback, (Function1<? super Function1<? super Boolean, Boolean>, Unit>) 383), 3);
        accountReader.getClass();
        AccountReader.LIZ(c0vek);
    }
}
