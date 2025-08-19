package kotlin.properties;

import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public interface ReadWriteProperty<T, V> extends ReadOnlyProperty<T, V> {
    @Override // kotlin.properties.ReadOnlyProperty
    V getValue(T t2, KProperty<?> kProperty);

    void setValue(T t2, KProperty<?> kProperty, V v);
}
