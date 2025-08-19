package com.bytedance.ecg_engine.sdk.internal;

import X.C01SV;
import X.C187I;
import X.C1G5G;
import X.C1G5H;
import X.C1G5I;
import X.C1G5L;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes47.dex */
public final class AttributesMap extends HashMap<C1G5L<?>, Object> implements C1G5G {
    public static final long serialVersionUID = -5072696312123632376L;
    public final long capacity;
    public final int lengthLimit;
    public int totalAddedValues;

    public int getTotalAddedValues() {
        return this.totalAddedValues;
    }

    @Override // X.C1G5G
    public Map<C1G5L<?>, Object> asMap() {
        return Collections.unmodifiableMap(this);
    }

    public C1G5G immutableCopy() {
        C1G5I c1g5i = new C1G5I();
        c1g5i.LIZJ(this);
        return c1g5i.LIZ();
    }

    public C1G5H toBuilder() {
        C1G5I c1g5i = new C1G5I();
        c1g5i.LIZJ(this);
        return c1g5i;
    }

    @Override // java.util.AbstractMap
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AttributesMap{data=");
        sb.append(super.toString());
        sb.append(", capacity=");
        sb.append(this.capacity);
        sb.append(", totalAddedValues=");
        sb.append(this.totalAddedValues);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public <T> T get(C1G5L<T> c1g5l) {
        return (T) get((Object) c1g5l);
    }

    @Override // X.C1G5G
    public void forEach(C187I<? super C1G5L<?>, ? super Object> c187i) {
        for (Map.Entry<C1G5L<?>, Object> entry : asMap().entrySet()) {
            c187i.accept(entry.getKey(), entry.getValue());
        }
    }

    public AttributesMap(long j, int i) {
        this.capacity = j;
        this.lengthLimit = i;
    }

    public static AttributesMap create(long j, int i) {
        return new AttributesMap(j, i);
    }

    public <T> void put(C1G5L<T> c1g5l, T t2) {
        this.totalAddedValues++;
        if (size() >= this.capacity && !containsKey(c1g5l)) {
            return;
        }
        put((AttributesMap) c1g5l, (C1G5L<T>) C01SV.LIZ(this.lengthLimit, t2));
    }
}
