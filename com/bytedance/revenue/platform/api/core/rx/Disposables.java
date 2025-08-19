package com.bytedance.revenue.platform.api.core.rx;

import Y.AActionS579S0100000_15;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class Disposables {
    public static final Disposables INSTANCE = new Disposables();

    public final Disposable fromAction(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        Disposable disposableLIZ = io.reactivex.disposables.Disposables.LIZ(new AActionS579S0100000_15((Function0) action, 13));
        Intrinsics.checkNotNullExpressionValue(disposableLIZ, "fromAction(action)");
        return disposableLIZ;
    }
}
