package kotlin.properties;

import kotlin.reflect.KProperty;

/* loaded from: classes16.dex */
public interface ReadOnlyProperty<T, V> {
    V getValue(T t2, KProperty<?> kProperty);
}
