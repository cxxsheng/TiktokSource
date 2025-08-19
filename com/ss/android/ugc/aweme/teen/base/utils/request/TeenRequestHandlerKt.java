package com.ss.android.ugc.aweme.teen.base.utils.request;

import X.InterfaceC1310460k65;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenRequestHandlerKt {
    public static final <T> Disposable LIZ(Observable<T> observable, InterfaceC1310460k65<T> interfaceC1310460k65) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        if (interfaceC1310460k65 == null) {
            return null;
        }
        return UiExtKt.LJFF(observable, new ALambdaS912S0100000_28(interfaceC1310460k65, 407), new ALambdaS912S0100000_28(interfaceC1310460k65, 408));
    }
}
