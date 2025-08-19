package kotlinx.datetime;

import X.C970620bFx;
import X.C970630bFy;
import X.C970640bFz;
import X.C970650bG0;
import X.C970660bG1;
import X.C970670bG2;
import Y.AObjectS31S0000000_23;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.datetime.DateTimeUnit;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.AbstractPolymorphicSerializer;

@Serializable(with = C970660bG1.class)
/* loaded from: classes17.dex */
public abstract class DateTimeUnit {
    public static final Companion Companion = new Companion();

    @Serializable(with = C970650bG0.class)
    public static abstract class DateBased extends DateTimeUnit {
        public static final Companion Companion = new Companion();

        public static final class Companion {
            public final KSerializer<DateBased> serializer() {
                return new AbstractPolymorphicSerializer<DateBased>() { // from class: X.0bG0
                    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new AObjectS31S0000000_23(5));

                    @Override // kotlinx.serialization.internal.AbstractPolymorphicSerializer
                    public final KClass<DateTimeUnit.DateBased> getBaseClass() {
                        return Reflection.getOrCreateKotlinClass(DateTimeUnit.DateBased.class);
                    }

                    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
                    public final SerialDescriptor getDescriptor() {
                        return ((SealedClassSerializer) LIZIZ.getValue()).getDescriptor();
                    }

                    @Override // kotlinx.serialization.internal.AbstractPolymorphicSerializer
                    public final SerializationStrategy<DateTimeUnit.DateBased> findPolymorphicSerializerOrNull(Encoder encoder, DateTimeUnit.DateBased value) {
                        Intrinsics.checkNotNullParameter(encoder, "encoder");
                        Intrinsics.checkNotNullParameter(value, "value");
                        return ((AbstractPolymorphicSerializer) LIZIZ.getValue()).findPolymorphicSerializerOrNull(encoder, (Encoder) value);
                    }

                    @Override // kotlinx.serialization.internal.AbstractPolymorphicSerializer
                    public final DeserializationStrategy<DateTimeUnit.DateBased> findPolymorphicSerializerOrNull(CompositeDecoder decoder, String str) {
                        Intrinsics.checkNotNullParameter(decoder, "decoder");
                        return ((AbstractPolymorphicSerializer) LIZIZ.getValue()).findPolymorphicSerializerOrNull(decoder, str);
                    }
                };
            }
        }
    }

    @Serializable(with = C970630bFy.class)
    public static final class DayBased extends DateBased {
        public static final Companion Companion = new Companion();
        public final int LIZ;

        public static final class Companion {
            public final KSerializer<DayBased> serializer() {
                return C970630bFy.LIZ;
            }
        }

        public final int hashCode() {
            return this.LIZ ^ LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP;
        }

        public final String toString() {
            int i = this.LIZ;
            if (i % 7 == 0) {
                return DateTimeUnit.LIZ(i / 7, "WEEK");
            }
            return DateTimeUnit.LIZ(i, "DAY");
        }

        public final boolean equals(Object obj) {
            if (this != obj) {
                if ((obj instanceof DayBased) && this.LIZ == ((DayBased) obj).LIZ) {
                    return true;
                }
                return false;
            }
            return true;
        }

        public DayBased(int i) {
            this.LIZ = i;
            if (i > 0) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unit duration must be positive, but was ");
            sb.append(i);
            sb.append(" days.");
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalArgumentException(strRelease);
        }
    }

    @Serializable(with = C970640bFz.class)
    public static final class MonthBased extends DateBased {
        public static final Companion Companion = new Companion();
        public final int LIZ;

        public static final class Companion {
            public final KSerializer<MonthBased> serializer() {
                return C970640bFz.LIZ;
            }
        }

        public final int hashCode() {
            return this.LIZ ^ 131072;
        }

        public final String toString() {
            int i = this.LIZ;
            if (i % 1200 == 0) {
                return DateTimeUnit.LIZ(i / 1200, "CENTURY");
            }
            if (i % 12 == 0) {
                return DateTimeUnit.LIZ(i / 12, "YEAR");
            }
            if (i % 3 == 0) {
                return DateTimeUnit.LIZ(i / 3, "QUARTER");
            }
            return DateTimeUnit.LIZ(i, "MONTH");
        }

        public final boolean equals(Object obj) {
            if (this != obj) {
                if ((obj instanceof MonthBased) && this.LIZ == ((MonthBased) obj).LIZ) {
                    return true;
                }
                return false;
            }
            return true;
        }

        public MonthBased(int i) {
            this.LIZ = i;
            if (i > 0) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unit duration must be positive, but was ");
            sb.append(i);
            sb.append(" months.");
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalArgumentException(strRelease);
        }
    }

    @Serializable(with = C970620bFx.class)
    public static final class TimeBased extends DateTimeUnit {
        public static final Companion Companion = new Companion();
        public final long LIZ;
        public final String LIZIZ;
        public final long LIZJ;

        public static final class Companion {
            public final KSerializer<TimeBased> serializer() {
                return C970620bFx.LIZ;
            }
        }

        public final int hashCode() {
            long j = this.LIZ;
            return ((int) (j >> 32)) ^ ((int) j);
        }

        public final String toString() {
            long j = this.LIZJ;
            String unit = this.LIZIZ;
            Intrinsics.checkNotNullParameter(unit, "unit");
            if (j != 1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(j);
                sb.append('-');
                sb.append(unit);
                return StringBuilderCache.release(sb);
            }
            return unit;
        }

        public final TimeBased LIZIZ(int i) {
            return new TimeBased(C970670bG2.LIZIZ(this.LIZ, i));
        }

        public final boolean equals(Object obj) {
            if (this != obj) {
                if ((obj instanceof TimeBased) && this.LIZ == ((TimeBased) obj).LIZ) {
                    return true;
                }
                return false;
            }
            return true;
        }

        public TimeBased(long j) {
            this.LIZ = j;
            if (j > 0) {
                if (j % 3600000000000L == 0) {
                    this.LIZIZ = "HOUR";
                    this.LIZJ = j / 3600000000000L;
                    return;
                }
                if (j % 60000000000L == 0) {
                    this.LIZIZ = "MINUTE";
                    this.LIZJ = j / 60000000000L;
                    return;
                }
                long j2 = 1000000000;
                if (j % j2 == 0) {
                    this.LIZIZ = "SECOND";
                    this.LIZJ = j / j2;
                    return;
                }
                long j3 = 1000000;
                if (j % j3 == 0) {
                    this.LIZIZ = "MILLISECOND";
                    this.LIZJ = j / j3;
                    return;
                }
                long j4 = 1000;
                if (j % j4 == 0) {
                    this.LIZIZ = "MICROSECOND";
                    this.LIZJ = j / j4;
                    return;
                } else {
                    this.LIZIZ = "NANOSECOND";
                    this.LIZJ = j;
                    return;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unit duration must be positive, but was ");
            sb.append(j);
            sb.append(" ns.");
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalArgumentException(strRelease);
        }
    }

    public static final class Companion {
        public final KSerializer<DateTimeUnit> serializer() {
            return new AbstractPolymorphicSerializer<DateTimeUnit>() { // from class: X.0bG1
                public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new AObjectS31S0000000_23(6));

                @Override // kotlinx.serialization.internal.AbstractPolymorphicSerializer
                public final KClass<DateTimeUnit> getBaseClass() {
                    return Reflection.getOrCreateKotlinClass(DateTimeUnit.class);
                }

                @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
                public final SerialDescriptor getDescriptor() {
                    return ((SealedClassSerializer) LIZIZ.getValue()).getDescriptor();
                }

                @Override // kotlinx.serialization.internal.AbstractPolymorphicSerializer
                public final SerializationStrategy<DateTimeUnit> findPolymorphicSerializerOrNull(Encoder encoder, DateTimeUnit value) {
                    Intrinsics.checkNotNullParameter(encoder, "encoder");
                    Intrinsics.checkNotNullParameter(value, "value");
                    return ((AbstractPolymorphicSerializer) LIZIZ.getValue()).findPolymorphicSerializerOrNull(encoder, (Encoder) value);
                }

                @Override // kotlinx.serialization.internal.AbstractPolymorphicSerializer
                public final DeserializationStrategy<DateTimeUnit> findPolymorphicSerializerOrNull(CompositeDecoder decoder, String str) {
                    Intrinsics.checkNotNullParameter(decoder, "decoder");
                    return ((AbstractPolymorphicSerializer) LIZIZ.getValue()).findPolymorphicSerializerOrNull(decoder, str);
                }
            };
        }
    }

    static {
        new TimeBased(1L).LIZIZ(1000).LIZIZ(1000).LIZIZ(1000).LIZIZ(60).LIZIZ(60);
        long j = new DayBased(1).LIZ * 7;
        int i = (int) j;
        if (j == i) {
            new DayBased(i);
            MonthBased monthBased = new MonthBased(1);
            long j2 = monthBased.LIZ * 3;
            int i2 = (int) j2;
            if (j2 == i2) {
                new MonthBased(i2);
                long j3 = monthBased.LIZ * 12;
                if (j3 == ((int) j3)) {
                    long j4 = new MonthBased(r3).LIZ * 100;
                    int i3 = (int) j4;
                    if (j4 == i3) {
                        new MonthBased(i3);
                        return;
                    }
                    throw new ArithmeticException();
                }
                throw new ArithmeticException();
            }
            throw new ArithmeticException();
        }
        throw new ArithmeticException();
    }

    public static String LIZ(int i, String unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (i != 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append('-');
            sb.append(unit);
            return StringBuilderCache.release(sb);
        }
        return unit;
    }
}
