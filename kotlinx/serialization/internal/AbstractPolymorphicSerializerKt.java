package kotlinx.serialization.internal;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.serialization.SerializationException;

/* loaded from: classes17.dex */
public final class AbstractPolymorphicSerializerKt {
    public static final Void throwSubtypeNotRegistered(KClass<?> subClass, KClass<?> baseClass) {
        Intrinsics.checkNotNullParameter(subClass, "subClass");
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        String simpleName = subClass.getSimpleName();
        if (simpleName == null) {
            simpleName = String.valueOf(subClass);
        }
        throwSubtypeNotRegistered(simpleName, baseClass);
        throw new KotlinNothingValueException();
    }

    public static final Void throwSubtypeNotRegistered(String str, KClass<?> baseClass) {
        String strRelease;
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("in the polymorphic scope of '");
        sb.append(baseClass.getSimpleName());
        sb.append('\'');
        String strRelease2 = StringBuilderCache.release(sb);
        if (str == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Class discriminator was missing and no default serializers were registered ");
            sb2.append(strRelease2);
            sb2.append('.');
            strRelease = StringBuilderCache.release(sb2);
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Serializer for subclass '");
            sb3.append(str);
            sb3.append("' is not found ");
            sb3.append(strRelease2);
            sb3.append(".\nCheck if class with serial name '");
            sb3.append(str);
            sb3.append("' exists and serializer is registered in a corresponding SerializersModule.\nTo be registered automatically, class '");
            sb3.append(str);
            sb3.append("' has to be '@Serializable', and the base class '");
            sb3.append(baseClass.getSimpleName());
            sb3.append("' has to be sealed and '@Serializable'.");
            strRelease = StringBuilderCache.release(sb3);
        }
        throw new SerializationException(strRelease);
    }
}
