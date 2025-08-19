package com.ss.android.ugc.aweme.shortvideo.ui.common.utils;

import X.C512200Jw7;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class NonNullMutableLiveData<T> {
    public final Function0<T> LIZ;
    public final MutableLiveData<T> LIZIZ;

    public final T LIZ() {
        if (this.LIZIZ.getValue() == null) {
            this.LIZIZ.setValue(this.LIZ.invoke());
        }
        T value = this.LIZIZ.getValue();
        Intrinsics.checkNotNull(value);
        return value;
    }

    public final void LIZJ(T t2) {
        this.LIZIZ.setValue(t2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NonNullMutableLiveData(Function0<? extends T> lazyDefaultDataBuilder) {
        Intrinsics.checkNotNullParameter(lazyDefaultDataBuilder, "lazyDefaultDataBuilder");
        this.LIZ = lazyDefaultDataBuilder;
        this.LIZIZ = new MutableLiveData<>();
    }

    public final void LIZIZ(LifecycleOwner owner, Function1<? super T, Unit> onDataChanged) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(onDataChanged, "onDataChanged");
        this.LIZIZ.observe(owner, new C512200Jw7(new ALambdaS893S0100000_9((Function1) onDataChanged, 573)));
    }
}
