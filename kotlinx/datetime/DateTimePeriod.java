package kotlinx.datetime;

import X.C1F8M;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.datetime.DateTimePeriod;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C1F8M.class)
/* loaded from: classes47.dex */
public abstract class DateTimePeriod {
    public static final Companion Companion = new Companion();

    public abstract int LIZ();

    public abstract int LJFF();

    public abstract long LJI();

    public static final class Companion {
        public final KSerializer<DateTimePeriod> serializer() {
            return new KSerializer<DateTimePeriod>() { // from class: X.1F8M
                public static final SerialDescriptor LIZIZ = SerialDescriptorsKt.PrimitiveSerialDescriptor("kotlinx.datetime.DateTimePeriod", PrimitiveKind.STRING.INSTANCE);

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
                    return DateTimePeriod.Companion.LIZ(strDecodeString);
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

        /* JADX WARN: Removed duplicated region for block: B:217:0x031c A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:70:0x010a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static kotlinx.datetime.DateTimePeriod LIZ(java.lang.String r20) {
            /*
                Method dump skipped, instructions count: 829
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.datetime.DateTimePeriod.Companion.LIZ(java.lang.String):kotlinx.datetime.DateTimePeriod");
        }

        public static final void LIZIZ(int i, String str) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Parse error at char ");
            sb.append(i);
            sb.append(": ");
            sb.append(str);
            throw new DateTimeFormatException(StringBuilderCache.release(sb));
        }

        public static final int LIZJ(long j, int i, char c) {
            if (j >= -2147483648L && j <= 2147483647L) {
                return (int) j;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Value ");
            sb.append(j);
            sb.append(" does not fit into an Int, which is required for component '");
            sb.append(c);
            sb.append('\'');
            LIZIZ(i, StringBuilderCache.release(sb));
            throw null;
        }
    }

    public int LIZIZ() {
        return (int) (LJI() / 3600000000000L);
    }

    public int LIZLLL() {
        return (int) (LJI() % 1000000000);
    }

    public int LIZJ() {
        return (int) ((LJI() % 3600000000000L) / 60000000000L);
    }

    public int LJ() {
        return (int) ((LJI() % 60000000000L) / 1000000000);
    }

    public final int hashCode() {
        int iLJFF = ((LJFF() * 31) + LIZ()) * 31;
        long jLJI = LJI();
        return iLJFF + ((int) (jLJI ^ (jLJI >>> 32)));
    }

    public final String toString() {
        int i;
        Object objValueOf;
        StringBuilder sb = new StringBuilder();
        if (LJFF() <= 0 && LIZ() <= 0 && LJI() <= 0 && ((LJFF() | LIZ()) != 0 || LJI() != 0)) {
            sb.append('-');
            i = -1;
        } else {
            i = 1;
        }
        sb.append('P');
        if (LJFF() / 12 != 0) {
            sb.append((LJFF() / 12) * i);
            sb.append('Y');
        }
        if (LJFF() % 12 != 0) {
            sb.append((LJFF() % 12) * i);
            sb.append('M');
        }
        if (LIZ() != 0) {
            sb.append(LIZ() * i);
            sb.append('D');
        }
        String str = "";
        String str2 = "T";
        if (LIZIZ() != 0) {
            sb.append("T");
            sb.append(LIZIZ() * i);
            sb.append('H');
            str2 = "";
        }
        if (LIZJ() != 0) {
            sb.append(str2);
            sb.append(LIZJ() * i);
            sb.append('M');
        } else {
            str = str2;
        }
        if ((LJ() | LIZLLL()) != 0) {
            sb.append(str);
            if (LJ() != 0) {
                objValueOf = Integer.valueOf(LJ() * i);
            } else if (LIZLLL() * i < 0) {
                objValueOf = "-0";
            } else {
                objValueOf = "0";
            }
            sb.append(objValueOf);
            if (LIZLLL() != 0) {
                sb.append('.');
                sb.append(StringsKt__StringsKt.padStart(String.valueOf(Math.abs(LIZLLL())), 9, '0'));
            }
            sb.append('S');
        }
        if (sb.length() == 1) {
            sb.append("0D");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DateTimePeriod)) {
            return false;
        }
        DateTimePeriod dateTimePeriod = (DateTimePeriod) obj;
        if (LJFF() == dateTimePeriod.LJFF() && LIZ() == dateTimePeriod.LIZ() && LJI() == dateTimePeriod.LJI()) {
            return true;
        }
        return false;
    }
}
