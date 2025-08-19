package kotlin.properties;

import kotlin.reflect.KProperty;

/* loaded from: classes52.dex */
public interface PropertyDelegateProvider<T, D> {
    D provideDelegate(T t2, KProperty<?> kProperty);
}
