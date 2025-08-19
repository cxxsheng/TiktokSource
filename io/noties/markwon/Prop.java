package io.noties.markwon;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes46.dex */
public class Prop<T> {
    public final String LIZ;

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Prop{name='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public Prop(String str) {
        this.LIZ = str;
    }

    public T get(RenderProps renderProps) {
        return (T) renderProps.LIZIZ(this);
    }

    public T require(RenderProps renderProps) {
        T t2 = get(renderProps);
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException(this.LIZ);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return this.LIZ.equals(((Prop) obj).LIZ);
        }
        return false;
    }

    public T get(RenderProps renderProps, T t2) {
        return (T) renderProps.LIZ(this, t2);
    }
}
