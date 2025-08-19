package kotlinx.datetime;

import X.C1F8R;
import bytedance.jvm.time.DateTimeException;
import bytedance.jvm.time.ZoneId;
import bytedance.jvm.time.ZoneOffset;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.TimeZone;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C1F8R.class)
/* loaded from: classes47.dex */
public class TimeZone {
    public static final Companion Companion = new Companion();
    public final ZoneId LIZ;

    public static final class Companion {
        public final KSerializer<TimeZone> serializer() {
            return new KSerializer<TimeZone>() { // from class: X.1F8R
                public static final SerialDescriptor LIZIZ = SerialDescriptorsKt.PrimitiveSerialDescriptor("kotlinx.datetime.TimeZone", PrimitiveKind.STRING.INSTANCE);

                @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
                public final SerialDescriptor getDescriptor() {
                    return LIZIZ;
                }

                @Override // kotlinx.serialization.DeserializationStrategy
                public final Object deserialize(Decoder decoder) {
                    Intrinsics.checkNotNullParameter(decoder, "decoder");
                    TimeZone.Companion companion = TimeZone.Companion;
                    String strDecodeString = decoder.decodeString();
                    companion.getClass();
                    return TimeZone.Companion.LIZ(strDecodeString);
                }

                @Override // kotlinx.serialization.SerializationStrategy
                public final void serialize(Encoder encoder, Object obj) {
                    TimeZone value = (TimeZone) obj;
                    Intrinsics.checkNotNullParameter(encoder, "encoder");
                    Intrinsics.checkNotNullParameter(value, "value");
                    String id = value.LIZ.getId();
                    Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                    encoder.encodeString(id);
                }
            };
        }

        public static TimeZone LIZ(String zoneId) throws Exception {
            Intrinsics.checkNotNullParameter(zoneId, "zoneId");
            try {
                ZoneId zoneIdOf = ZoneId.of(zoneId);
                Intrinsics.checkNotNullExpressionValue(zoneIdOf, "of(...)");
                return LIZIZ(zoneIdOf);
            } catch (Exception e) {
                if (e instanceof DateTimeException) {
                    throw new IllegalTimeZoneException(e);
                }
                throw e;
            }
        }

        public static TimeZone LIZIZ(ZoneId zoneId) {
            Intrinsics.checkNotNullParameter(zoneId, "zoneId");
            if (zoneId instanceof ZoneOffset) {
                return new FixedOffsetTimeZone(new UtcOffset((ZoneOffset) zoneId));
            }
            try {
                if (zoneId.getRules().isFixedOffset()) {
                    ZoneId zoneIdNormalized = zoneId.normalized();
                    Intrinsics.checkNotNull(zoneIdNormalized, "null cannot be cast to non-null type bytedance.jvm.time.ZoneOffset");
                    return new FixedOffsetTimeZone(new UtcOffset((ZoneOffset) zoneIdNormalized), zoneId);
                }
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
            return new TimeZone(zoneId);
        }
    }

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final String toString() {
        String string = this.LIZ.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    static {
        ZoneOffset UTC = ZoneOffset.UTC;
        Intrinsics.checkNotNullExpressionValue(UTC, "UTC");
        new FixedOffsetTimeZone(new UtcOffset(UTC));
    }

    public TimeZone(ZoneId zoneId) {
        Intrinsics.checkNotNullParameter(zoneId, "zoneId");
        this.LIZ = zoneId;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if ((obj instanceof TimeZone) && Intrinsics.areEqual(this.LIZ, ((TimeZone) obj).LIZ)) {
                return true;
            }
            return false;
        }
        return true;
    }
}
