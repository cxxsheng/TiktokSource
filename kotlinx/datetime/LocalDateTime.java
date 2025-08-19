package kotlinx.datetime;

import X.C1F8L;
import X.InterfaceC2375241Hrj;
import bytedance.jvm.time.format.DateTimeParseException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.DateTimeFormatException;
import kotlinx.datetime.LocalDateTime;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C1F8L.class)
/* loaded from: classes47.dex */
public final class LocalDateTime implements Comparable<LocalDateTime> {
    public static final Companion Companion = new Companion();
    public final bytedance.jvm.time.LocalDateTime a;

    public static final class Companion {
        public final KSerializer<LocalDateTime> serializer() {
            return new KSerializer<LocalDateTime>() { // from class: X.1F8L
                public static final SerialDescriptor LIZIZ = SerialDescriptorsKt.PrimitiveSerialDescriptor("kotlinx.datetime.LocalDateTime", PrimitiveKind.STRING.INSTANCE);

                @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
                public final SerialDescriptor getDescriptor() {
                    return LIZIZ;
                }

                @Override // kotlinx.serialization.DeserializationStrategy
                public final Object deserialize(Decoder decoder) {
                    Intrinsics.checkNotNullParameter(decoder, "decoder");
                    LocalDateTime.Companion companion = LocalDateTime.Companion;
                    String input = decoder.decodeString();
                    C2305911F7q format = C2305931F7s.LIZ;
                    companion.getClass();
                    Intrinsics.checkNotNullParameter(input, "input");
                    Intrinsics.checkNotNullParameter(format, "format");
                    try {
                        return new LocalDateTime(bytedance.jvm.time.LocalDateTime.parse(input));
                    } catch (DateTimeParseException e) {
                        throw new DateTimeFormatException(e);
                    }
                }

                @Override // kotlinx.serialization.SerializationStrategy
                public final void serialize(Encoder encoder, Object obj) {
                    LocalDateTime value = (LocalDateTime) obj;
                    Intrinsics.checkNotNullParameter(encoder, "encoder");
                    Intrinsics.checkNotNullParameter(value, "value");
                    encoder.encodeString(value.toString());
                }
            };
        }
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        String string = this.a.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    static {
        bytedance.jvm.time.LocalDateTime MIN = bytedance.jvm.time.LocalDateTime.MIN;
        Intrinsics.checkNotNullExpressionValue(MIN, "MIN");
        new LocalDateTime(MIN);
        bytedance.jvm.time.LocalDateTime MAX = bytedance.jvm.time.LocalDateTime.MAX;
        Intrinsics.checkNotNullExpressionValue(MAX, "MAX");
        new LocalDateTime(MAX);
    }

    public LocalDateTime(bytedance.jvm.time.LocalDateTime value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.a = value;
    }

    @Override // java.lang.Comparable
    public final int compareTo(LocalDateTime localDateTime) {
        LocalDateTime other = localDateTime;
        Intrinsics.checkNotNullParameter(other, "other");
        return this.a.compareTo((InterfaceC2375241Hrj<?>) other.a);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if ((obj instanceof LocalDateTime) && Intrinsics.areEqual(this.a, ((LocalDateTime) obj).a)) {
                return true;
            }
            return false;
        }
        return true;
    }
}
