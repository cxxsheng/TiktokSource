package kotlin.properties;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes19.dex */
public final class Delegates {
    public static final Delegates INSTANCE = new Delegates();

    public final <T> ReadWriteProperty<Object, T> notNull() {
        return new NotNullVar();
    }

    public final <T> ReadWriteProperty<Object, T> observable(T t2, final Function3<? super KProperty<?>, ? super T, ? super T, Unit> onChange) {
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        return new ObservableProperty<T>(t2) { // from class: kotlin.properties.Delegates.observable.1
            @Override // kotlin.properties.ObservableProperty
            public void afterChange(KProperty<?> property, T t3, T t4) {
                Intrinsics.checkNotNullParameter(property, "property");
                onChange.invoke(property, t3, t4);
            }
        };
    }

    public final <T> ReadWriteProperty<Object, T> vetoable(T t2, final Function3<? super KProperty<?>, ? super T, ? super T, Boolean> onChange) {
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        return new ObservableProperty<T>(t2) { // from class: kotlin.properties.Delegates.vetoable.1
            @Override // kotlin.properties.ObservableProperty
            public boolean beforeChange(KProperty<?> property, T t3, T t4) {
                Intrinsics.checkNotNullParameter(property, "property");
                return onChange.invoke(property, t3, t4).booleanValue();
            }
        };
    }
}
