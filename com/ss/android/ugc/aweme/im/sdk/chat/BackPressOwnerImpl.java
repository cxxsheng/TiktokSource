package com.ss.android.ugc.aweme.im.sdk.chat;

import X.InterfaceC1834930xk0;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class BackPressOwnerImpl implements IBackPressOwner {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(709));

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.IBackPressOwner
    public final void addBackPressObserver(InterfaceC1834930xk0 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        ((List) this.a.getValue()).add(observer);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.IBackPressOwner
    public final void removeBackPressObserver(InterfaceC1834930xk0 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        ((List) this.a.getValue()).remove(observer);
    }
}
