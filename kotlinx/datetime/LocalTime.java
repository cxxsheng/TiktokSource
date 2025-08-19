package kotlinx.datetime;

import X.C1F8I;
import bytedance.jvm.time.format.DateTimeParseException;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.DateTimeFormatException;
import kotlinx.datetime.LocalTime;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C1F8I.class)
/* loaded from: classes47.dex */
public final class LocalTime implements Comparable<LocalTime> {
    public static final Companion Companion = new Companion();
    public final bytedance.jvm.time.LocalTime a;

    public static final class Companion {
        public final KSerializer<LocalTime> serializer() {
            return new KSerializer<LocalTime>() { // from class: X.1F8I
                public static final SerialDescriptor LIZIZ = SerialDescriptorsKt.PrimitiveSerialDescriptor("kotlinx.datetime.LocalTime", PrimitiveKind.STRING.INSTANCE);

                @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
                public final SerialDescriptor getDescriptor() {
                    return LIZIZ;
                }

                @Override // kotlinx.serialization.DeserializationStrategy
                public final Object deserialize(Decoder decoder) {
                    Intrinsics.checkNotNullParameter(decoder, "decoder");
                    LocalTime.Companion companion = LocalTime.Companion;
                    String input = decoder.decodeString();
                    Lazy lazy = C2305791F7e.LIZ;
                    AbstractC2305041F4h format = (AbstractC2305041F4h) lazy.getValue();
                    companion.getClass();
                    Intrinsics.checkNotNullParameter(input, "input");
                    Intrinsics.checkNotNullParameter(format, "format");
                    if (format == lazy.getValue()) {
                        try {
                            return new LocalTime(bytedance.jvm.time.LocalTime.parse(input));
                        } catch (DateTimeParseException e) {
                            throw new DateTimeFormatException(e);
                        }
                    }
                    return format.LIZ(input);
                }

                @Override // kotlinx.serialization.SerializationStrategy
                public final void serialize(Encoder encoder, Object obj) {
                    LocalTime value = (LocalTime) obj;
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
        bytedance.jvm.time.LocalTime MIN = bytedance.jvm.time.LocalTime.MIN;
        Intrinsics.checkNotNullExpressionValue(MIN, "MIN");
        new LocalTime(MIN);
        bytedance.jvm.time.LocalTime MAX = bytedance.jvm.time.LocalTime.MAX;
        Intrinsics.checkNotNullExpressionValue(MAX, "MAX");
        new LocalTime(MAX);
    }

    public LocalTime(bytedance.jvm.time.LocalTime value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.a = value;
    }

    @Override // java.lang.Comparable
    public final int compareTo(LocalTime localTime) {
        LocalTime other = localTime;
        Intrinsics.checkNotNullParameter(other, "other");
        return this.a.compareTo(other.a);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if ((obj instanceof LocalTime) && Intrinsics.areEqual(this.a, ((LocalTime) obj).a)) {
                return true;
            }
            return false;
        }
        return true;
    }
}
