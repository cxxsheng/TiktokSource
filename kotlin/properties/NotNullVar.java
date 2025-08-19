package kotlin.properties;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes19.dex */
public final class NotNullVar<T> implements ReadWriteProperty<Object, T> {
    public T value;

    public String toString() {
        String strRelease;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NotNullProperty(");
        if (this.value != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("value=");
            sb2.append(this.value);
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = "value not initialized yet";
        }
        sb.append(strRelease);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    public T getValue(Object obj, KProperty<?> property) {
        Intrinsics.checkNotNullParameter(property, "property");
        T t2 = this.value;
        if (t2 != null) {
            return t2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Property ");
        sb.append(property.getName());
        sb.append(" should be initialized before get.");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    @Override // kotlin.properties.ReadWriteProperty
    public void setValue(Object obj, KProperty<?> property, T value) {
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(value, "value");
        this.value = value;
    }
}
