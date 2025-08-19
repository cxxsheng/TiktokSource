package com.ss.android.ugc.aweme.kiwi.util;

import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

/* loaded from: classes28.dex */
public final class ViewModelStoreOwnerDelegate implements ViewModelStoreOwner {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(460));

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public final ViewModelStore getViewModelStore() {
        return (ViewModelStore) this.a.getValue();
    }
}
