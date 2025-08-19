package kotlinx.serialization.internal;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;

/* loaded from: classes17.dex */
public interface SerializerCache<T> {

    public static final class DefaultImpls {
        public static <T> boolean isStored(SerializerCache<T> serializerCache, KClass<?> key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return false;
        }
    }

    KSerializer<T> get(KClass<Object> kClass);

    boolean isStored(KClass<?> kClass);
}
