package kotlinx.serialization.internal;

import com.bytedance.memoryx.StringBuilderCache;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;

/* loaded from: classes17.dex */
public final class KTypeWrapper implements KType {
    public final KType origin;

    @Override // kotlin.reflect.KAnnotatedElement
    public List<Annotation> getAnnotations() {
        return this.origin.getAnnotations();
    }

    @Override // kotlin.reflect.KType
    public List<KTypeProjection> getArguments() {
        return this.origin.getArguments();
    }

    @Override // kotlin.reflect.KType
    public KClassifier getClassifier() {
        return this.origin.getClassifier();
    }

    public int hashCode() {
        return this.origin.hashCode();
    }

    @Override // kotlin.reflect.KType
    public boolean isMarkedNullable() {
        return this.origin.isMarkedNullable();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KTypeWrapper: ");
        sb.append(this.origin);
        return StringBuilderCache.release(sb);
    }

    public KTypeWrapper(KType origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.origin = origin;
    }

    public boolean equals(Object obj) {
        KType kType;
        KClassifier classifier;
        KTypeWrapper kTypeWrapper;
        if (obj == null) {
            return false;
        }
        KType kType2 = this.origin;
        KType kType3 = null;
        if ((obj instanceof KTypeWrapper) && (kTypeWrapper = (KTypeWrapper) obj) != null) {
            kType3 = kTypeWrapper.origin;
        }
        if (!Intrinsics.areEqual(kType2, kType3)) {
            return false;
        }
        KClassifier classifier2 = getClassifier();
        if (!(classifier2 instanceof KClass) || !(obj instanceof KType) || (kType = (KType) obj) == null || (classifier = kType.getClassifier()) == null || !(classifier instanceof KClass)) {
            return false;
        }
        return Intrinsics.areEqual(JvmClassMappingKt.getJavaClass((KClass) classifier2), JvmClassMappingKt.getJavaClass((KClass) classifier));
    }
}
