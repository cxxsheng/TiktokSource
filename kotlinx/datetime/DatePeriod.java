package kotlinx.datetime;

import X.C1F8K;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.DatePeriod;
import kotlinx.datetime.DateTimePeriod;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C1F8K.class)
/* loaded from: classes47.dex */
public final class DatePeriod extends DateTimePeriod {
    public static final Companion Companion = new Companion();
    public final int LIZ;
    public final int LIZIZ;

    @Override // kotlinx.datetime.DateTimePeriod
    public final int LIZIZ() {
        return 0;
    }

    @Override // kotlinx.datetime.DateTimePeriod
    public final int LIZJ() {
        return 0;
    }

    @Override // kotlinx.datetime.DateTimePeriod
    public final int LIZLLL() {
        return 0;
    }

    @Override // kotlinx.datetime.DateTimePeriod
    public final int LJ() {
        return 0;
    }

    @Override // kotlinx.datetime.DateTimePeriod
    public final long LJI() {
        return 0L;
    }

    public static final class Companion {
        public final KSerializer<DatePeriod> serializer() {
            return new KSerializer<DatePeriod>() { // from class: X.1F8K
                public static final SerialDescriptor LIZIZ = SerialDescriptorsKt.PrimitiveSerialDescriptor("kotlinx.datetime.DatePeriod", PrimitiveKind.STRING.INSTANCE);

                @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
                public final SerialDescriptor getDescriptor() {
                    return LIZIZ;
                }

                @Override // kotlinx.serialization.DeserializationStrategy
                public final Object deserialize(Decoder decoder) {
                    Intrinsics.checkNotNullParameter(decoder, "decoder");
                    DateTimePeriod.Companion companion = DateTimePeriod.Companion;
                    String strDecodeString = decoder.decodeString();
                    companion.getClass();
                    DateTimePeriod dateTimePeriodLIZ = DateTimePeriod.Companion.LIZ(strDecodeString);
                    if (dateTimePeriodLIZ instanceof DatePeriod) {
                        return dateTimePeriodLIZ;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(dateTimePeriodLIZ);
                    sb.append(" is not a date-based period");
                    throw new SerializationException(StringBuilderCache.release(sb));
                }

                @Override // kotlinx.serialization.SerializationStrategy
                public final void serialize(Encoder encoder, Object obj) {
                    DateTimePeriod value = (DateTimePeriod) obj;
                    Intrinsics.checkNotNullParameter(encoder, "encoder");
                    Intrinsics.checkNotNullParameter(value, "value");
                    encoder.encodeString(value.toString());
                }
            };
        }
    }

    @Override // kotlinx.datetime.DateTimePeriod
    public final int LIZ() {
        return this.LIZIZ;
    }

    @Override // kotlinx.datetime.DateTimePeriod
    public final int LJFF() {
        return this.LIZ;
    }

    public DatePeriod(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
