package kotlin.reflect;

import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GenericArrayTypeImpl implements GenericArrayType, TypeImpl {
    public final Type elementType;

    @Override // java.lang.reflect.GenericArrayType
    public Type getGenericComponentType() {
        return this.elementType;
    }

    public String toString() {
        return getTypeName();
    }

    public int hashCode() {
        return getGenericComponentType().hashCode();
    }

    @Override // java.lang.reflect.Type, kotlin.reflect.TypeImpl
    public String getTypeName() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(TypesJVMKt.typeToString(this.elementType));
        sb.append("[]");
        return StringBuilderCache.release(sb);
    }

    public GenericArrayTypeImpl(Type elementType) {
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        this.elementType = elementType;
    }

    public boolean equals(Object obj) {
        if ((obj instanceof GenericArrayType) && Intrinsics.areEqual(getGenericComponentType(), ((GenericArrayType) obj).getGenericComponentType())) {
            return true;
        }
        return false;
    }
}
