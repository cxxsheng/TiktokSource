package kotlinx.datetime;

import X.C1F8J;
import bytedance.jvm.time.ZoneOffset;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.UtcOffset;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C1F8J.class)
/* loaded from: classes47.dex */
public final class UtcOffset {
    public static final Companion Companion = new Companion();
    public final ZoneOffset LIZ;

    public static final class Companion {
        public final KSerializer<UtcOffset> serializer() {
            return new KSerializer<UtcOffset>() { // from class: X.1F8J
                public static final SerialDescriptor LIZIZ = SerialDescriptorsKt.PrimitiveSerialDescriptor("kotlinx.datetime.UtcOffset", PrimitiveKind.STRING.INSTANCE);

                @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
                public final SerialDescriptor getDescriptor() {
                    return LIZIZ;
                }

                @Override // kotlinx.serialization.DeserializationStrategy
                public final Object deserialize(Decoder decoder) {
                    Intrinsics.checkNotNullParameter(decoder, "decoder");
                    UtcOffset.Companion companion = UtcOffset.Companion;
                    String input = decoder.decodeString();
                    Lazy lazy = C2305861F7l.LIZ;
                    AbstractC2305041F4h format = (AbstractC2305041F4h) lazy.getValue();
                    companion.getClass();
                    Intrinsics.checkNotNullParameter(input, "input");
                    Intrinsics.checkNotNullParameter(format, "format");
                    if (format == lazy.getValue()) {
                        C2374961HrH c2374961HrH = (C2374961HrH) C1F8N.LIZ.getValue();
                        Intrinsics.checkNotNullExpressionValue(c2374961HrH, "access$getIsoFormat(...)");
                        return C1F8N.LIZ(input, c2374961HrH);
                    }
                    if (format == C2305861F7l.LIZIZ.getValue()) {
                        C2374961HrH c2374961HrH2 = (C2374961HrH) C1F8N.LIZIZ.getValue();
                        Intrinsics.checkNotNullExpressionValue(c2374961HrH2, "access$getIsoBasicFormat(...)");
                        return C1F8N.LIZ(input, c2374961HrH2);
                    }
                    if (format == C2305861F7l.LIZJ.getValue()) {
                        C2374961HrH c2374961HrH3 = (C2374961HrH) C1F8N.LIZJ.getValue();
                        Intrinsics.checkNotNullExpressionValue(c2374961HrH3, "access$getFourDigitsFormat(...)");
                        return C1F8N.LIZ(input, c2374961HrH3);
                    }
                    return format.LIZ(input);
                }

                @Override // kotlinx.serialization.SerializationStrategy
                public final void serialize(Encoder encoder, Object obj) {
                    UtcOffset value = (UtcOffset) obj;
                    Intrinsics.checkNotNullParameter(encoder, "encoder");
                    Intrinsics.checkNotNullParameter(value, "value");
                    encoder.encodeString(value.toString());
                }
            };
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
        new UtcOffset(UTC);
    }

    public UtcOffset(ZoneOffset zoneOffset) {
        Intrinsics.checkNotNullParameter(zoneOffset, "zoneOffset");
        this.LIZ = zoneOffset;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof UtcOffset) && Intrinsics.areEqual(this.LIZ, ((UtcOffset) obj).LIZ)) {
            return true;
        }
        return false;
    }
}
