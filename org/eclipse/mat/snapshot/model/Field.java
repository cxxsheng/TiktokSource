package org.eclipse.mat.snapshot.model;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes49.dex */
public final class Field extends FieldDescriptor {
    public static final long serialVersionUID = 2;
    public Object value;

    public Object getValue() {
        return this.value;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.type);
        sb.append(" ");
        sb.append(this.name);
        sb.append(": \t");
        sb.append(this.value);
        return StringBuilderCache.release(sb);
    }

    public void setValue(Object obj) {
        this.value = obj;
    }

    public Field(String str, int i, Object obj) {
        super(str, i);
        this.value = obj;
    }
}
