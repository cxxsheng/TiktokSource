package kotlin.jvm.internal;

import com.bytedance.memoryx.StringBuilderCache;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.KVariance;

/* loaded from: classes17.dex */
public final class TypeReference implements KType {
    public static final Companion Companion = new Companion(null);
    public final List<KTypeProjection> arguments;
    public final KClassifier classifier;
    public final int flags;
    public final KType platformTypeUpperBound;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[KVariance.values().length];
            try {
                iArr[KVariance.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KVariance.IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KVariance.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ void getFlags$kotlin_stdlib$annotations() {
    }

    public static /* synthetic */ void getPlatformTypeUpperBound$kotlin_stdlib$annotations() {
    }

    @Override // kotlin.reflect.KType
    public List<KTypeProjection> getArguments() {
        return this.arguments;
    }

    @Override // kotlin.reflect.KType
    public KClassifier getClassifier() {
        return this.classifier;
    }

    public final int getFlags$kotlin_stdlib() {
        return this.flags;
    }

    public final KType getPlatformTypeUpperBound$kotlin_stdlib() {
        return this.platformTypeUpperBound;
    }

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }

    @Override // kotlin.reflect.KAnnotatedElement
    public List<Annotation> getAnnotations() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // kotlin.reflect.KType
    public boolean isMarkedNullable() {
        if ((this.flags & 1) != 0) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (((getClassifier().hashCode() * 31) + getArguments().hashCode()) * 31) + this.flags;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(asString(false));
        sb.append(" (Kotlin reflection is not available)");
        return StringBuilderCache.release(sb);
    }

    public boolean equals(Object obj) {
        if (obj instanceof TypeReference) {
            TypeReference typeReference = (TypeReference) obj;
            if (Intrinsics.areEqual(getClassifier(), typeReference.getClassifier()) && Intrinsics.areEqual(getArguments(), typeReference.getArguments()) && Intrinsics.areEqual(this.platformTypeUpperBound, typeReference.platformTypeUpperBound) && this.flags == typeReference.flags) {
                return true;
            }
            return false;
        }
        return false;
    }

    private final String getArrayClassName(Class<?> cls) {
        if (Intrinsics.areEqual(cls, boolean[].class)) {
            return "kotlin.BooleanArray";
        }
        if (Intrinsics.areEqual(cls, char[].class)) {
            return "kotlin.CharArray";
        }
        if (Intrinsics.areEqual(cls, byte[].class)) {
            return "kotlin.ByteArray";
        }
        if (Intrinsics.areEqual(cls, short[].class)) {
            return "kotlin.ShortArray";
        }
        if (Intrinsics.areEqual(cls, int[].class)) {
            return "kotlin.IntArray";
        }
        if (Intrinsics.areEqual(cls, float[].class)) {
            return "kotlin.FloatArray";
        }
        if (Intrinsics.areEqual(cls, long[].class)) {
            return "kotlin.LongArray";
        }
        if (Intrinsics.areEqual(cls, double[].class)) {
            return "kotlin.DoubleArray";
        }
        return "kotlin.Array";
    }

    public final String asString(KTypeProjection kTypeProjection) {
        TypeReference typeReference;
        String strValueOf;
        if (kTypeProjection.getVariance() == null) {
            return "*";
        }
        KType type = kTypeProjection.getType();
        if (type instanceof TypeReference) {
            typeReference = (TypeReference) type;
        } else {
            typeReference = null;
        }
        if (typeReference == null || (strValueOf = typeReference.asString(true)) == null) {
            strValueOf = String.valueOf(kTypeProjection.getType());
        }
        int i = WhenMappings.$EnumSwitchMapping$0[kTypeProjection.getVariance().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("out ");
                    sb.append(strValueOf);
                    return StringBuilderCache.release(sb);
                }
                throw new NoWhenBranchMatchedException();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("in ");
            sb2.append(strValueOf);
            return StringBuilderCache.release(sb2);
        }
        return strValueOf;
    }

    private final String asString(boolean z) {
        String string;
        String strJoinToString$default;
        KClass kClass;
        Class<?> javaClass;
        KClassifier classifier = getClassifier();
        if ((classifier instanceof KClass) && (kClass = (KClass) classifier) != null && (javaClass = JvmClassMappingKt.getJavaClass(kClass)) != null) {
            if ((this.flags & 4) != 0) {
                string = "kotlin.Nothing";
            } else if (javaClass.isArray()) {
                string = getArrayClassName(javaClass);
            } else if (z && javaClass.isPrimitive()) {
                KClassifier classifier2 = getClassifier();
                Intrinsics.checkNotNull(classifier2, "null cannot be cast to non-null type kotlin.reflect.KClass<*>");
                string = JvmClassMappingKt.getJavaObjectType((KClass) classifier2).getName();
            } else {
                string = javaClass.getName();
            }
        } else {
            string = getClassifier().toString();
        }
        String str = "";
        if (getArguments().isEmpty()) {
            strJoinToString$default = "";
        } else {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(getArguments(), ", ", "<", ">", 0, null, new ALambdaS907S0100000_23(this, 474), 24, null);
        }
        if (isMarkedNullable()) {
            str = "?";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(string);
        sb.append(strJoinToString$default);
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        KType kType = this.platformTypeUpperBound;
        if (kType instanceof TypeReference) {
            String strAsString = ((TypeReference) kType).asString(true);
            if (!Intrinsics.areEqual(strAsString, strRelease)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append('?');
                if (Intrinsics.areEqual(strAsString, StringBuilderCache.release(sb2))) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease);
                    sb3.append('!');
                    return StringBuilderCache.release(sb3);
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append('(');
                sb4.append(strRelease);
                sb4.append("..");
                sb4.append(strAsString);
                sb4.append(')');
                return StringBuilderCache.release(sb4);
            }
            return strRelease;
        }
        return strRelease;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TypeReference(KClassifier classifier, List<KTypeProjection> arguments, boolean z) {
        this(classifier, arguments, null, z ? 1 : 0);
        Intrinsics.checkNotNullParameter(classifier, "classifier");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
    }

    public TypeReference(KClassifier classifier, List<KTypeProjection> arguments, KType kType, int i) {
        Intrinsics.checkNotNullParameter(classifier, "classifier");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        this.classifier = classifier;
        this.arguments = arguments;
        this.platformTypeUpperBound = kType;
        this.flags = i;
    }
}
