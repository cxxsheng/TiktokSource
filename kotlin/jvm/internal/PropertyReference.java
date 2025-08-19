package kotlin.jvm.internal;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.reflect.KCallable;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public abstract class PropertyReference extends CallableReference implements KProperty {
    public final boolean syntheticJavaProperty;

    public PropertyReference() {
    }

    @Override // kotlin.jvm.internal.CallableReference
    public KCallable compute() {
        if (this.syntheticJavaProperty) {
            return this;
        }
        return super.compute();
    }

    @Override // kotlin.reflect.KProperty
    public boolean isConst() {
        return getReflected().isConst();
    }

    @Override // kotlin.reflect.KProperty
    public boolean isLateinit() {
        return getReflected().isLateinit();
    }

    @Override // kotlin.jvm.internal.CallableReference
    public KProperty getReflected() {
        if (!this.syntheticJavaProperty) {
            return (KProperty) super.getReflected();
        }
        throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties");
    }

    public int hashCode() {
        return (((getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    public String toString() {
        KCallable kCallableCompute = compute();
        if (kCallableCompute != this) {
            return kCallableCompute.toString();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("property ");
        sb.append(getName());
        sb.append(" (Kotlin reflection is not available)");
        return StringBuilderCache.release(sb);
    }

    public PropertyReference(Object obj) {
        super(obj);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof PropertyReference) {
            CallableReference callableReference = (CallableReference) obj;
            if (getOwner().equals(callableReference.getOwner()) && getName().equals(callableReference.getName()) && getSignature().equals(callableReference.getSignature()) && Intrinsics.areEqual(getBoundReceiver(), callableReference.getBoundReceiver())) {
                return true;
            }
            return false;
        }
        if (!(obj instanceof KProperty)) {
            return false;
        }
        return obj.equals(compute());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PropertyReference(Object obj, Class cls, String str, String str2, int i) {
        boolean z;
        if ((i & 1) == 1) {
            z = true;
        } else {
            z = false;
        }
        super(obj, cls, str, str2, z);
        this.syntheticJavaProperty = (i & 2) == 2;
    }
}
