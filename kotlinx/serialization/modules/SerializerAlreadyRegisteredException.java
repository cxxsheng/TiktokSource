package kotlinx.serialization.modules;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* loaded from: classes17.dex */
public final class SerializerAlreadyRegisteredException extends IllegalArgumentException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SerializerAlreadyRegisteredException(String msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SerializerAlreadyRegisteredException(KClass<?> baseClass, KClass<?> concreteClass) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(concreteClass, "concreteClass");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Serializer for ");
        sb.append(concreteClass);
        sb.append(" already registered in the scope of ");
        sb.append(baseClass);
        this(StringBuilderCache.release(sb));
    }
}
