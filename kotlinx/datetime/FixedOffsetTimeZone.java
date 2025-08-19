package kotlinx.datetime;

import X.C1F8Q;
import bytedance.jvm.time.ZoneId;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.FixedOffsetTimeZone;
import kotlinx.datetime.TimeZone;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C1F8Q.class)
/* loaded from: classes47.dex */
public final class FixedOffsetTimeZone extends TimeZone {
    public static final Companion Companion = new Companion();

    public static final class Companion {
        public final KSerializer<FixedOffsetTimeZone> serializer() {
            return new KSerializer<FixedOffsetTimeZone>() { // from class: X.1F8Q
                public static final SerialDescriptor LIZIZ = SerialDescriptorsKt.PrimitiveSerialDescriptor("kotlinx.datetime.FixedOffsetTimeZone", PrimitiveKind.STRING.INSTANCE);

                @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
                public final SerialDescriptor getDescriptor() {
                    return LIZIZ;
                }

                @Override // kotlinx.serialization.DeserializationStrategy
                public final Object deserialize(Decoder decoder) throws Exception {
                    Intrinsics.checkNotNullParameter(decoder, "decoder");
                    TimeZone.Companion companion = TimeZone.Companion;
                    String strDecodeString = decoder.decodeString();
                    companion.getClass();
                    TimeZone timeZoneLIZ = TimeZone.Companion.LIZ(strDecodeString);
                    if (timeZoneLIZ instanceof FixedOffsetTimeZone) {
                        return timeZoneLIZ;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Timezone identifier '");
                    sb.append(timeZoneLIZ);
                    sb.append("' does not correspond to a fixed-offset timezone");
                    throw new SerializationException(StringBuilderCache.release(sb));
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
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FixedOffsetTimeZone(UtcOffset offset) {
        this(offset, offset.LIZ);
        Intrinsics.checkNotNullParameter(offset, "offset");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FixedOffsetTimeZone(UtcOffset offset, ZoneId zoneId) {
        super(zoneId);
        Intrinsics.checkNotNullParameter(offset, "offset");
        Intrinsics.checkNotNullParameter(zoneId, "zoneId");
    }
}
