package kotlinx.datetime;

import X.C1F8H;
import X.InterfaceC2375221Hrh;
import bytedance.jvm.time.format.DateTimeParseException;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.DateTimeFormatException;
import kotlinx.datetime.LocalDate;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C1F8H.class)
/* loaded from: classes47.dex */
public final class LocalDate implements Comparable<LocalDate> {
    public static final Companion Companion = new Companion();
    public final bytedance.jvm.time.LocalDate a;

    public static final class Companion {
        public final KSerializer<LocalDate> serializer() {
            return new KSerializer<LocalDate>() { // from class: X.1F8H
                public static final SerialDescriptor LIZIZ = SerialDescriptorsKt.PrimitiveSerialDescriptor("kotlinx.datetime.LocalDate", PrimitiveKind.STRING.INSTANCE);

                @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
                public final SerialDescriptor getDescriptor() {
                    return LIZIZ;
                }

                @Override // kotlinx.serialization.DeserializationStrategy
                public final Object deserialize(Decoder decoder) {
                    Intrinsics.checkNotNullParameter(decoder, "decoder");
                    LocalDate.Companion companion = LocalDate.Companion;
                    String input = decoder.decodeString();
                    InterfaceC1760100vnJ<LocalDate> interfaceC1760100vnJ = C2305801F7f.LIZ;
                    Lazy lazy = C2305771F7c.LIZ;
                    InterfaceC1760100vnJ format = (InterfaceC1760100vnJ) lazy.getValue();
                    companion.getClass();
                    Intrinsics.checkNotNullParameter(input, "input");
                    Intrinsics.checkNotNullParameter(format, "format");
                    if (format == lazy.getValue()) {
                        try {
                            return new LocalDate(bytedance.jvm.time.LocalDate.parse(input));
                        } catch (DateTimeParseException e) {
                            throw new DateTimeFormatException(e);
                        }
                    }
                    return format.LIZ(input);
                }

                @Override // kotlinx.serialization.SerializationStrategy
                public final void serialize(Encoder encoder, Object obj) {
                    LocalDate value = (LocalDate) obj;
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
        bytedance.jvm.time.LocalDate MIN = bytedance.jvm.time.LocalDate.MIN;
        Intrinsics.checkNotNullExpressionValue(MIN, "MIN");
        new LocalDate(MIN);
        bytedance.jvm.time.LocalDate MAX = bytedance.jvm.time.LocalDate.MAX;
        Intrinsics.checkNotNullExpressionValue(MAX, "MAX");
        new LocalDate(MAX);
    }

    public LocalDate(bytedance.jvm.time.LocalDate value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.a = value;
    }

    @Override // java.lang.Comparable
    public final int compareTo(LocalDate localDate) {
        LocalDate other = localDate;
        Intrinsics.checkNotNullParameter(other, "other");
        return this.a.compareTo((InterfaceC2375221Hrh) other.a);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if ((obj instanceof LocalDate) && Intrinsics.areEqual(this.a, ((LocalDate) obj).a)) {
                return true;
            }
            return false;
        }
        return true;
    }
}
