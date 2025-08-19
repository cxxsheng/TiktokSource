package com.bytedance.tools.kcp.modelx.runtime;

import X.C21247917yk;
import X.InterfaceC21248217yn;
import X.InterfaceC21248317yo;
import X.InterfaceC21252217zR;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public abstract class ModelExtensionBase<FLEX extends FlexModel<FLEX>, SELF extends InterfaceC21248217yn<FLEX>> implements InterfaceC21248217yn<FLEX>, Serializable {
    public final transient FLEX flexInstance;
    public final transient FlexModelBase<?> rootInternal;

    public static /* synthetic */ void getRootInternal$annotations() {
    }

    @Override // X.InterfaceC21248217yn
    public final FLEX getFlexInstance() {
        return this.flexInstance;
    }

    public final FlexDataNode getDataNode() {
        return this.rootInternal.getDataNode();
    }

    public int hashCode() {
        return this.flexInstance.hashCode();
    }

    public <R extends InterfaceC21248217yn<FLEX>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) this.flexInstance.castTo(type);
    }

    public <R extends InterfaceC21248217yn<FLEX>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) this.flexInstance.castToOrNull(type);
    }

    public ModelExtensionBase(FLEX flexInstance) {
        FLEX delegate;
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        this.flexInstance = flexInstance;
        if (flexInstance instanceof FlexModel.Delegated) {
            delegate = ((FlexModel.Delegated) flexInstance).getDelegate();
        } else {
            delegate = flexInstance;
        }
        Intrinsics.checkNotNull(delegate, "null cannot be cast to non-null type com.bytedance.tools.kcp.modelx.runtime.FlexModelBase<*>");
        this.rootInternal = (FlexModelBase) delegate;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ModelExtensionBase) || !Intrinsics.areEqual(obj.getClass(), getClass())) {
            return false;
        }
        return Intrinsics.areEqual(this.flexInstance, ((ModelExtensionBase) obj).flexInstance);
    }

    private final <T extends InterfaceC21248317yo<?>> CachedModelProperty<T> modelPropertyDelegate(InterfaceC21252217zR fieldMeta, T t2) {
        Intrinsics.checkNotNullParameter(fieldMeta, "fieldMeta");
        return new CachedModelProperty<>(this.rootInternal.getDataNode(), (C21247917yk) fieldMeta, t2);
    }

    private final <T extends InterfaceC21248317yo<?>> NullableCachedModelProperty<T> nullableModelPropertyDelegate(InterfaceC21252217zR fieldMeta, T t2) {
        Intrinsics.checkNotNullParameter(fieldMeta, "fieldMeta");
        return new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), (C21247917yk) fieldMeta, t2);
    }
}
