package kotlin.jvm.internal;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import kotlin.jvm.KotlinReflectionNotSupportedError;
import kotlin.reflect.KCallable;

/* loaded from: classes39.dex */
public final class PackageReference implements ClassBasedDeclarationContainer {
    public final Class<?> jClass;
    public final String moduleName;

    @Override // kotlin.jvm.internal.ClassBasedDeclarationContainer
    public Class<?> getJClass() {
        return this.jClass;
    }

    @Override // kotlin.reflect.KDeclarationContainer
    public Collection<KCallable<?>> getMembers() {
        throw new KotlinReflectionNotSupportedError();
    }

    public int hashCode() {
        return getJClass().hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getJClass().toString());
        sb.append(" (Kotlin reflection is not available)");
        return StringBuilderCache.release(sb);
    }

    public boolean equals(Object obj) {
        if ((obj instanceof PackageReference) && Intrinsics.areEqual(getJClass(), ((PackageReference) obj).getJClass())) {
            return true;
        }
        return false;
    }

    public PackageReference(Class<?> jClass, String moduleName) {
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        this.jClass = jClass;
        this.moduleName = moduleName;
    }
}
