package kotlinx.datetime.format;

import X.C2305771F7c;
import X.C2305871F7m;
import X.C2305951F7u;
import X.C2305961F7v;
import X.C2305971F7w;
import X.C2305981F7x;
import X.C970670bG2;
import bytedance.jvm.time.DateTimeException;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KMutableProperty0;
import kotlin.reflect.KProperty;
import kotlinx.datetime.DateTimeFormatException;
import kotlinx.datetime.Instant;
import kotlinx.datetime.LocalTime;
import kotlinx.datetime.UtcOffset;

/* loaded from: classes47.dex */
public final class DateTimeComponents {
    public static final C2305871F7m LIZIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZJ;
    public final C2305971F7w LIZ;

    public DateTimeComponents() {
        this(new C2305971F7w(0));
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [X.1F7m] */
    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(DateTimeComponents.class, "monthNumber", "getMonthNumber()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(DateTimeComponents.class, "dayOfMonth", "getDayOfMonth()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(DateTimeComponents.class, "hour", "getHour()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(DateTimeComponents.class, "hourOfAmPm", "getHourOfAmPm()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(DateTimeComponents.class, "minute", "getMinute()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(DateTimeComponents.class, "second", "getSecond()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl6);
        MutablePropertyReference1Impl mutablePropertyReference1Impl7 = new MutablePropertyReference1Impl(DateTimeComponents.class, "offsetHours", "getOffsetHours()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl7);
        MutablePropertyReference1Impl mutablePropertyReference1Impl8 = new MutablePropertyReference1Impl(DateTimeComponents.class, "offsetMinutesOfHour", "getOffsetMinutesOfHour()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl8);
        MutablePropertyReference1Impl mutablePropertyReference1Impl9 = new MutablePropertyReference1Impl(DateTimeComponents.class, "offsetSecondsOfMinute", "getOffsetSecondsOfMinute()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl9);
        LIZJ = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, mutablePropertyReference1Impl6, mutablePropertyReference1Impl7, mutablePropertyReference1Impl8, mutablePropertyReference1Impl9};
        LIZIZ = new Object() { // from class: X.1F7m
        };
    }

    public final Instant LIZ() throws Exception {
        int i;
        int iIntValue;
        UtcOffset utcOffsetLIZ = this.LIZ.LIZJ.LIZ();
        LocalTime localTimeLIZIZ = this.LIZ.LIZIZ.LIZIZ();
        C2305961F7v c2305961F7vCopy = this.LIZ.LIZ.copy();
        Integer num = c2305961F7vCopy.LIZ;
        C2305771F7c.LIZ(num, "year");
        c2305961F7vCopy.LIZ = Integer.valueOf(num.intValue() % 10000);
        try {
            Intrinsics.checkNotNull(this.LIZ.LIZ.LIZ);
            long jLIZIZ = C970670bG2.LIZIZ(r0.intValue() / 10000, 315569520000L);
            long epochDay = c2305961F7vCopy.LIZJ().a.toEpochDay();
            if (epochDay > 2147483647L) {
                i = UserPublishActiveness.INVALID_VALUE;
            } else if (epochDay < -2147483648L) {
                i = Integer.MIN_VALUE;
            } else {
                i = (int) epochDay;
            }
            long jLIZ = C970670bG2.LIZ(jLIZIZ, ((i * 86400) + localTimeLIZIZ.a.toSecondOfDay()) - utcOffsetLIZ.LIZ.getTotalSeconds());
            Instant.Companion.getClass();
            if (jLIZ >= Instant.b.a.getEpochSecond() && jLIZ <= Instant.c.a.getEpochSecond()) {
                Integer num2 = this.LIZ.LIZIZ.LJFF;
                if (num2 != null) {
                    iIntValue = num2.intValue();
                } else {
                    iIntValue = 0;
                }
                try {
                    bytedance.jvm.time.Instant instantOfEpochSecond = bytedance.jvm.time.Instant.ofEpochSecond(jLIZ, iIntValue);
                    Intrinsics.checkNotNullExpressionValue(instantOfEpochSecond, "ofEpochSecond(...)");
                    return new Instant(instantOfEpochSecond);
                } catch (Exception e) {
                    if (!(e instanceof ArithmeticException) && !(e instanceof DateTimeException)) {
                        throw e;
                    }
                    if (jLIZ > 0) {
                        return Instant.c;
                    }
                    return Instant.b;
                }
            }
            throw new DateTimeFormatException("The parsed date is outside the range representable by Instant");
        } catch (ArithmeticException e2) {
            throw new DateTimeFormatException("The parsed date is outside the range representable by Instant", e2);
        }
    }

    public DateTimeComponents(C2305971F7w contents) {
        Intrinsics.checkNotNullParameter(contents, "contents");
        this.LIZ = contents;
        contents.getClass();
        final C2305961F7v c2305961F7v = contents.LIZ;
        final MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(c2305961F7v) { // from class: kotlinx.datetime.format.DateTimeComponents$monthNumber$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((C2305961F7v) this.receiver).LIZIZ;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((C2305961F7v) this.receiver).LIZIZ = (Integer) obj;
            }
        };
        new Object(mutablePropertyReference0Impl) { // from class: X.183L
            public final KMutableProperty0<Integer> LIZ;

            {
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl, "reference");
                this.LIZ = mutablePropertyReference0Impl;
            }
        };
        final C2305961F7v c2305961F7v2 = contents.LIZ;
        final MutablePropertyReference0Impl mutablePropertyReference0Impl2 = new MutablePropertyReference0Impl(c2305961F7v2) { // from class: kotlinx.datetime.format.DateTimeComponents$dayOfMonth$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((C2305961F7v) this.receiver).LIZJ;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((C2305961F7v) this.receiver).LIZJ = (Integer) obj;
            }
        };
        new Object(mutablePropertyReference0Impl2) { // from class: X.183L
            public final KMutableProperty0<Integer> LIZ;

            {
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl2, "reference");
                this.LIZ = mutablePropertyReference0Impl2;
            }
        };
        final C2305951F7u c2305951F7u = contents.LIZIZ;
        final MutablePropertyReference0Impl mutablePropertyReference0Impl3 = new MutablePropertyReference0Impl(c2305951F7u) { // from class: kotlinx.datetime.format.DateTimeComponents$hour$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((C2305951F7u) this.receiver).LIZ;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((C2305951F7u) this.receiver).LIZ = (Integer) obj;
            }
        };
        new Object(mutablePropertyReference0Impl3) { // from class: X.183L
            public final KMutableProperty0<Integer> LIZ;

            {
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl3, "reference");
                this.LIZ = mutablePropertyReference0Impl3;
            }
        };
        final C2305951F7u c2305951F7u2 = contents.LIZIZ;
        final MutablePropertyReference0Impl mutablePropertyReference0Impl4 = new MutablePropertyReference0Impl(c2305951F7u2) { // from class: kotlinx.datetime.format.DateTimeComponents$hourOfAmPm$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((C2305951F7u) this.receiver).LIZIZ;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((C2305951F7u) this.receiver).LIZIZ = (Integer) obj;
            }
        };
        new Object(mutablePropertyReference0Impl4) { // from class: X.183L
            public final KMutableProperty0<Integer> LIZ;

            {
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl4, "reference");
                this.LIZ = mutablePropertyReference0Impl4;
            }
        };
        final C2305951F7u c2305951F7u3 = contents.LIZIZ;
        final MutablePropertyReference0Impl mutablePropertyReference0Impl5 = new MutablePropertyReference0Impl(c2305951F7u3) { // from class: kotlinx.datetime.format.DateTimeComponents$minute$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((C2305951F7u) this.receiver).LIZLLL;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((C2305951F7u) this.receiver).LIZLLL = (Integer) obj;
            }
        };
        new Object(mutablePropertyReference0Impl5) { // from class: X.183L
            public final KMutableProperty0<Integer> LIZ;

            {
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl5, "reference");
                this.LIZ = mutablePropertyReference0Impl5;
            }
        };
        final C2305951F7u c2305951F7u4 = contents.LIZIZ;
        final MutablePropertyReference0Impl mutablePropertyReference0Impl6 = new MutablePropertyReference0Impl(c2305951F7u4) { // from class: kotlinx.datetime.format.DateTimeComponents$second$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((C2305951F7u) this.receiver).LJ;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((C2305951F7u) this.receiver).LJ = (Integer) obj;
            }
        };
        new Object(mutablePropertyReference0Impl6) { // from class: X.183L
            public final KMutableProperty0<Integer> LIZ;

            {
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl6, "reference");
                this.LIZ = mutablePropertyReference0Impl6;
            }
        };
        final C2305981F7x c2305981F7x = contents.LIZJ;
        final MutablePropertyReference0Impl mutablePropertyReference0Impl7 = new MutablePropertyReference0Impl(c2305981F7x) { // from class: kotlinx.datetime.format.DateTimeComponents$offsetHours$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((C2305981F7x) this.receiver).LIZIZ;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((C2305981F7x) this.receiver).LIZIZ = (Integer) obj;
            }
        };
        new Object(mutablePropertyReference0Impl7) { // from class: X.183L
            public final KMutableProperty0<Integer> LIZ;

            {
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl7, "reference");
                this.LIZ = mutablePropertyReference0Impl7;
            }
        };
        final C2305981F7x c2305981F7x2 = contents.LIZJ;
        final MutablePropertyReference0Impl mutablePropertyReference0Impl8 = new MutablePropertyReference0Impl(c2305981F7x2) { // from class: kotlinx.datetime.format.DateTimeComponents$offsetMinutesOfHour$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((C2305981F7x) this.receiver).LIZJ;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((C2305981F7x) this.receiver).LIZJ = (Integer) obj;
            }
        };
        new Object(mutablePropertyReference0Impl8) { // from class: X.183L
            public final KMutableProperty0<Integer> LIZ;

            {
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl8, "reference");
                this.LIZ = mutablePropertyReference0Impl8;
            }
        };
        final C2305981F7x c2305981F7x3 = contents.LIZJ;
        final MutablePropertyReference0Impl mutablePropertyReference0Impl9 = new MutablePropertyReference0Impl(c2305981F7x3) { // from class: kotlinx.datetime.format.DateTimeComponents$offsetSecondsOfMinute$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((C2305981F7x) this.receiver).LIZLLL;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((C2305981F7x) this.receiver).LIZLLL = (Integer) obj;
            }
        };
        new Object(mutablePropertyReference0Impl9) { // from class: X.183L
            public final KMutableProperty0<Integer> LIZ;

            {
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl9, "reference");
                this.LIZ = mutablePropertyReference0Impl9;
            }
        };
    }
}
