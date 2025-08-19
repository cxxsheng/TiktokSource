package com.bytedance.tools.kcp.modelx.runtime;

import X.C21247917yk;
import X.InterfaceC21248117ym;
import Y.AObjectS345S0200000_43;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class CachedModelProperty<T> implements Serializable {
    public final transient FlexDataNode a;
    public final transient C21247917yk b;
    public final transient InterfaceC21248117ym<?> c;
    public transient T d;
    public final Lazy defaultValue$delegate;

    public final T getValue() {
        if (!this.a.contains(this.b)) {
            T t2 = (T) this.defaultValue$delegate.getValue();
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type T of com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty");
            this.d = t2;
            return t2;
        }
        T t3 = this.d;
        if (t3 != null) {
            return t3;
        }
        T t4 = (T) this.a.get(this.b);
        if (t4 == null) {
            T t5 = (T) this.defaultValue$delegate.getValue();
            Intrinsics.checkNotNull(t5, "null cannot be cast to non-null type T of com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty");
            this.d = t5;
            return t5;
        }
        this.d = t4;
        return t4;
    }

    public final void setValue(T value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.a.set(this.b, value);
        this.d = value;
    }

    public static Object lambda$semisugar$defaultValue_delegate$lambda$0$0(Object obj, CachedModelProperty cachedModelProperty) {
        if (obj == null) {
            return cachedModelProperty.c.LIZJ();
        }
        return obj;
    }

    public CachedModelProperty(FlexDataNode dataNode, C21247917yk fieldMeta, T t2) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        Intrinsics.checkNotNullParameter(fieldMeta, "fieldMeta");
        this.a = dataNode;
        this.b = fieldMeta;
        this.c = fieldMeta.LIZIZ();
        this.defaultValue$delegate = LazyKt__LazyJVMKt.lazy(new AObjectS345S0200000_43(t2, this, 4));
    }
}
