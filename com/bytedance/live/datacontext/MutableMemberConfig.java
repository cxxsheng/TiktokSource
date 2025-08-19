package com.bytedance.live.datacontext;

import X.C1606470rnW;
import X.InterfaceC1162304Zu;
import io.reactivex.Completable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

/* loaded from: classes27.dex */
public final class MutableMemberConfig<T> extends C1606470rnW<InterfaceC1162304Zu<T>> {
    public final T LIZLLL;

    /* JADX WARN: Illegal instructions before constructor call */
    public MutableMemberConfig(Completable onCleared, T t2) {
        Intrinsics.checkNotNullParameter(onCleared, "onCleared");
        AnonymousClass1 valueGetter = new MutablePropertyReference1Impl() { // from class: com.bytedance.live.datacontext.MutableMemberConfig.1
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((InterfaceC1162304Zu) obj).getValue();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((InterfaceC1162304Zu) obj).setValue(obj2);
            }
        };
        Intrinsics.checkNotNullParameter(valueGetter, "valueGetter");
        super(onCleared, new ALambdaS897S0100000_13(valueGetter, (Function1<Object, ? extends Object>) 57));
        this.LIZLLL = t2;
    }
}
