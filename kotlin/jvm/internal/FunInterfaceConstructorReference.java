package kotlin.jvm.internal;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.reflect.KCallable;
import kotlin.reflect.KFunction;

/* loaded from: classes39.dex */
public class FunInterfaceConstructorReference extends FunctionReference {
    public final Class funInterface;

    @Override // kotlin.jvm.internal.FunctionReference, kotlin.jvm.internal.CallableReference
    public KFunction getReflected() {
        throw new UnsupportedOperationException("Functional interface constructor does not support reflection");
    }

    @Override // kotlin.jvm.internal.FunctionReference
    public int hashCode() {
        return this.funInterface.hashCode();
    }

    @Override // kotlin.jvm.internal.FunctionReference, kotlin.jvm.internal.CallableReference
    public /* bridge */ /* synthetic */ KCallable getReflected() {
        return getReflected();
    }

    @Override // kotlin.jvm.internal.FunctionReference
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fun interface ");
        sb.append(this.funInterface.getName());
        return StringBuilderCache.release(sb);
    }

    public FunInterfaceConstructorReference(Class cls) {
        super(1);
        this.funInterface = cls;
    }

    @Override // kotlin.jvm.internal.FunctionReference
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FunInterfaceConstructorReference)) {
            return false;
        }
        return this.funInterface.equals(((FunInterfaceConstructorReference) obj).funInterface);
    }
}
