package com.bytedance.tools.kcp.modelx.runtime;

import X.C07WH;
import X.C21247917yk;
import X.InterfaceC21248317yo;
import X.InterfaceC21252217zR;
import Y.AObjectS521S0100000_43;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public abstract class SerializableObjectBase<SELF extends InterfaceC21248317yo<SELF>> implements Serializable, InterfaceC21248317yo<SELF> {
    public final transient Lazy<FlexDataNode> dataNodeLazy = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new AObjectS521S0100000_43(this, 11));

    public final FlexDataNode getDataNode() {
        return this.dataNodeLazy.getValue();
    }

    public static final FlexDataNode dataNodeLazy$lambda$0(SerializableObjectBase serializableObjectBase) {
        if (serializableObjectBase instanceof C07WH) {
            return new FlexDataNode();
        }
        boolean z = serializableObjectBase instanceof FlexModelDelegate;
        Object obj = serializableObjectBase;
        if (z) {
            obj = ((FlexModelDelegate) serializableObjectBase).actualModel;
        }
        return new ReflectiveFlexDataNode(obj);
    }

    private final <T> CachedModelProperty<T> modelPropertyDelegate(InterfaceC21252217zR fieldMeta, T t2) {
        Intrinsics.checkNotNullParameter(fieldMeta, "fieldMeta");
        return new CachedModelProperty<>(getDataNode(), (C21247917yk) fieldMeta, t2);
    }

    private final <T> NullableCachedModelProperty<T> nullableModelPropertyDelegate(InterfaceC21252217zR fieldMeta, T t2) {
        Intrinsics.checkNotNullParameter(fieldMeta, "fieldMeta");
        return new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) fieldMeta, t2);
    }
}
