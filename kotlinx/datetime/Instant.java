package kotlinx.datetime;

import X.C1F8G;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.DateTimeFormatException;
import kotlinx.datetime.Instant;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C1F8G.class)
/* loaded from: classes47.dex */
public final class Instant implements Comparable<Instant> {
    public static final Companion Companion = new Companion();
    public static final Instant b;
    public static final Instant c;
    public final bytedance.jvm.time.Instant a;

    public static final class Companion {
        public final KSerializer<Instant> serializer() {
            return new KSerializer<Instant>() { // from class: X.1F8G
                public static final SerialDescriptor LIZIZ = SerialDescriptorsKt.PrimitiveSerialDescriptor("kotlinx.datetime.Instant", PrimitiveKind.STRING.INSTANCE);

                @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
                public final SerialDescriptor getDescriptor() {
                    return LIZIZ;
                }

                @Override // kotlinx.serialization.DeserializationStrategy
                public final Object deserialize(Decoder decoder) {
                    Intrinsics.checkNotNullParameter(decoder, "decoder");
                    Instant.Companion companion = Instant.Companion;
                    String input = decoder.decodeString();
                    C1F7B format = C1F7Y.LIZ;
                    companion.getClass();
                    Intrinsics.checkNotNullParameter(input, "input");
                    Intrinsics.checkNotNullParameter(format, "format");
                    try {
                        return format.LIZ(input).LIZ();
                    } catch (IllegalArgumentException e) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Failed to parse an instant from '");
                        sb.append((Object) input);
                        sb.append('\'');
                        throw new DateTimeFormatException(StringBuilderCache.release(sb), e);
                    }
                }

                @Override // kotlinx.serialization.SerializationStrategy
                public final void serialize(Encoder encoder, Object obj) {
                    Instant value = (Instant) obj;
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

    public final long LIZIZ() {
        try {
            return this.a.toEpochMilli();
        } catch (ArithmeticException unused) {
            if (this.a.isAfter(bytedance.jvm.time.Instant.EPOCH)) {
                return Long.MAX_VALUE;
            }
            return Long.MIN_VALUE;
        }
    }

    static {
        bytedance.jvm.time.Instant instantOfEpochSecond = bytedance.jvm.time.Instant.ofEpochSecond(-3217862419201L, 999999999L);
        Intrinsics.checkNotNullExpressionValue(instantOfEpochSecond, "ofEpochSecond(...)");
        new Instant(instantOfEpochSecond);
        bytedance.jvm.time.Instant instantOfEpochSecond2 = bytedance.jvm.time.Instant.ofEpochSecond(3093527980800L, 0L);
        Intrinsics.checkNotNullExpressionValue(instantOfEpochSecond2, "ofEpochSecond(...)");
        new Instant(instantOfEpochSecond2);
        bytedance.jvm.time.Instant MIN = bytedance.jvm.time.Instant.MIN;
        Intrinsics.checkNotNullExpressionValue(MIN, "MIN");
        b = new Instant(MIN);
        bytedance.jvm.time.Instant MAX = bytedance.jvm.time.Instant.MAX;
        Intrinsics.checkNotNullExpressionValue(MAX, "MAX");
        c = new Instant(MAX);
    }

    public Instant(bytedance.jvm.time.Instant value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.a = value;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Instant instant) {
        Instant other = instant;
        Intrinsics.checkNotNullParameter(other, "other");
        return this.a.compareTo(other.a);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if ((obj instanceof Instant) && Intrinsics.areEqual(this.a, ((Instant) obj).a)) {
                return true;
            }
            return false;
        }
        return true;
    }
}
