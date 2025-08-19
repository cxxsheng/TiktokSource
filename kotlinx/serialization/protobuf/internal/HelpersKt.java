package kotlinx.serialization.protobuf.internal;

import com.bytedance.memoryx.StringBuilderCache;
import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.ContextAwareKt;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorKt;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.modules.SerializersModule;
import kotlinx.serialization.protobuf.ProtoIntegerType;
import kotlinx.serialization.protobuf.ProtoNumber;
import kotlinx.serialization.protobuf.ProtoOneOf;
import kotlinx.serialization.protobuf.ProtoPacked;
import kotlinx.serialization.protobuf.ProtoType;

/* loaded from: classes17.dex */
public final class HelpersKt {
    public static final int getProtoId(long j) {
        return (int) (j & 2147483647L);
    }

    public static final boolean isOneOf(long j) {
        return (j & 68719476736L) != 0;
    }

    public static final boolean isPacked(long j) {
        return (j & 4294967296L) != 0;
    }

    public static final long overrideId(long j, int i) {
        return (j & 1152921500311879680L) | i;
    }

    public static final ProtoIntegerType getIntegerType(long j) {
        long j2 = j & 25769803776L;
        ProtoIntegerType protoIntegerType = ProtoIntegerType.DEFAULT;
        if (j2 != protoIntegerType.getSignature$kotlinx_serialization_protobuf()) {
            ProtoIntegerType protoIntegerType2 = ProtoIntegerType.SIGNED;
            if (j2 != protoIntegerType2.getSignature$kotlinx_serialization_protobuf()) {
                return ProtoIntegerType.FIXED;
            }
            return protoIntegerType2;
        }
        return protoIntegerType;
    }

    public static final boolean isPackable(SerialDescriptor serialDescriptor) {
        Intrinsics.checkNotNullParameter(serialDescriptor, "<this>");
        SerialKind kind = serialDescriptor.getKind();
        if (!Intrinsics.areEqual(kind, PrimitiveKind.STRING.INSTANCE) && (kind instanceof PrimitiveKind)) {
            return true;
        }
        return false;
    }

    public static final long extractParameters(SerialDescriptor serialDescriptor, int i) {
        long j;
        Intrinsics.checkNotNullParameter(serialDescriptor, "<this>");
        List<Annotation> elementAnnotations = serialDescriptor.getElementAnnotations(i);
        int i2 = i + 1;
        ProtoIntegerType protoIntegerTypeType = ProtoIntegerType.DEFAULT;
        int size = elementAnnotations.size();
        int iNumber = i2;
        boolean z = false;
        boolean z2 = false;
        for (int i3 = 0; i3 < size; i3++) {
            Annotation annotation = elementAnnotations.get(i3);
            if (annotation instanceof ProtoNumber) {
                iNumber = ((ProtoNumber) annotation).number();
            } else if (annotation instanceof ProtoType) {
                protoIntegerTypeType = ((ProtoType) annotation).type();
            } else if (annotation instanceof ProtoPacked) {
                z2 = true;
            } else if (annotation instanceof ProtoOneOf) {
                z = true;
            }
        }
        if (!z) {
            i2 = iNumber;
        }
        long j2 = 0;
        if (z2) {
            j = 4294967296L;
        } else {
            j = 0;
        }
        if (z) {
            j2 = 68719476736L;
        }
        return i2 | protoIntegerTypeType.getSignature$kotlinx_serialization_protobuf() | j2 | j;
    }

    public static final List<SerialDescriptor> getAllOneOfSerializerOfField(SerialDescriptor serialDescriptor, SerializersModule serializersModule) {
        List<SerialDescriptor> list;
        Intrinsics.checkNotNullParameter(serialDescriptor, "<this>");
        Intrinsics.checkNotNullParameter(serializersModule, "serializersModule");
        SerialKind kind = serialDescriptor.getKind();
        if (Intrinsics.areEqual(kind, PolymorphicKind.OPEN.INSTANCE)) {
            list = ContextAwareKt.getPolymorphicDescriptors(serializersModule, serialDescriptor);
        } else if (Intrinsics.areEqual(kind, PolymorphicKind.SEALED.INSTANCE)) {
            list = CollectionsKt___CollectionsKt.toList(SerialDescriptorKt.getElementDescriptors(serialDescriptor.getElementDescriptor(1)));
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Class ");
            sb.append(serialDescriptor.getSerialName());
            sb.append(" should be abstract or sealed or interface to be used as @ProtoOneOf property.");
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        for (SerialDescriptor serialDescriptor2 : list) {
            List<Annotation> elementAnnotations = serialDescriptor2.getElementAnnotations(0);
            if (!(elementAnnotations instanceof Collection) || !elementAnnotations.isEmpty()) {
                Iterator<T> it = elementAnnotations.iterator();
                while (it.hasNext()) {
                    if (it.next() instanceof ProtoNumber) {
                        break;
                    }
                }
            }
            throw new IllegalArgumentException(serialDescriptor2.getSerialName() + " implementing oneOf type " + serialDescriptor.getSerialName() + " should have @ProtoNumber annotation in its single property.");
        }
        return list;
    }

    public static final int extractProtoId(SerialDescriptor descriptor, int i, boolean z) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        List<Annotation> elementAnnotations = descriptor.getElementAnnotations(i);
        if (!z) {
            i++;
        }
        int size = elementAnnotations.size();
        for (int i2 = 0; i2 < size; i2++) {
            Annotation annotation = elementAnnotations.get(i2);
            if (annotation instanceof ProtoOneOf) {
                return -2;
            }
            if (annotation instanceof ProtoNumber) {
                i = ((ProtoNumber) annotation).number();
            }
        }
        return i;
    }

    public static final SerialDescriptor getActualOneOfSerializer(SerialDescriptor serialDescriptor, SerializersModule serializersModule, int i) {
        Object next;
        Intrinsics.checkNotNullParameter(serialDescriptor, "<this>");
        Intrinsics.checkNotNullParameter(serializersModule, "serializersModule");
        Iterator<T> it = getAllOneOfSerializerOfField(serialDescriptor, serializersModule).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((int) (extractParameters((SerialDescriptor) next, 0) & 2147483647L)) == i) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (SerialDescriptor) next;
    }

    public static final long ProtoDesc(int i, ProtoIntegerType type, boolean z, boolean z2) {
        long j;
        Intrinsics.checkNotNullParameter(type, "type");
        long j2 = 0;
        if (z) {
            j = 4294967296L;
        } else {
            j = 0;
        }
        if (z2) {
            j2 = 68719476736L;
        }
        return j | j2 | type.getSignature$kotlinx_serialization_protobuf() | i;
    }

    public static /* synthetic */ long ProtoDesc$default(int i, ProtoIntegerType type, boolean z, boolean z2, int i2, Object obj) {
        long j;
        if ((i2 & 4) != 0) {
            z = false;
        }
        if ((i2 & 8) != 0) {
            z2 = false;
        }
        Intrinsics.checkNotNullParameter(type, "type");
        long j2 = 0;
        if (z) {
            j = 4294967296L;
        } else {
            j = 0;
        }
        if (z2) {
            j2 = 68719476736L;
        }
        return j | j2 | type.getSignature$kotlinx_serialization_protobuf() | i;
    }
}
