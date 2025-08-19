package com.bytedance.android.shopping.sku.common.utils;

import X.HandlerC361120Dz1;
import com.bytedance.android.ec.core.async.IDisposableScope;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuCommonOnceInTimeHelper {
    public final IDisposableScope LIZ;
    public final long LIZIZ;
    public Disposable LIZJ;

    public final void LIZ(Function0<Unit> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        Disposable disposable = this.LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
        HandlerC361120Dz1 handlerC361120Dz1 = SkuCommonThreadUtils.LIZ;
        this.LIZJ = SkuCommonThreadUtils.LIZ(this.LIZ, this.LIZIZ, new ALambdaS838S0100000_7((Function0) task, 954), AFLambdaS303S0000000_7.get$arr$(679));
    }

    public SkuCommonOnceInTimeHelper(IDisposableScope disposableScope, long j) {
        Intrinsics.checkNotNullParameter(disposableScope, "disposableScope");
        this.LIZ = disposableScope;
        this.LIZIZ = j;
    }
}
