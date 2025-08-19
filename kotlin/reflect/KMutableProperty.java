package kotlin.reflect;

import kotlin.Unit;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public interface KMutableProperty<V> extends KProperty<V> {

    public interface Setter<V> extends KProperty.Accessor<V>, KFunction<Unit> {
    }

    Setter<V> getSetter();
}
