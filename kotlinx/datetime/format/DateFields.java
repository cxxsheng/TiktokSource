package kotlinx.datetime.format;

import X.C1F4U;
import X.C1F4V;
import X.C1F78;
import X.C2304981F4b;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

/* loaded from: classes47.dex */
public final class DateFields {
    public static final C1F4V<C1F78, Integer> LIZ = new C1F4V<>(new C2304981F4b(new MutablePropertyReference1Impl() { // from class: kotlinx.datetime.format.DateFields$year$1
        @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
        public Object get(Object obj) {
            return ((C1F78) obj).getYear();
        }

        @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
        public void set(Object obj, Object obj2) {
            ((C1F78) obj).LJIILIIL((Integer) obj2);
        }
    }), null, 14);
    public static final C1F4U<C1F78> LIZIZ = new C1F4U<>(new C2304981F4b(new MutablePropertyReference1Impl() { // from class: kotlinx.datetime.format.DateFields$month$1
        @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
        public Object get(Object obj) {
            return ((C1F78) obj).LJII();
        }

        @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
        public void set(Object obj, Object obj2) {
            ((C1F78) obj).LJ((Integer) obj2);
        }
    }), 1, 12, null, null, 56);
    public static final C1F4U<C1F78> LIZJ = new C1F4U<>(new C2304981F4b(new MutablePropertyReference1Impl() { // from class: kotlinx.datetime.format.DateFields$dayOfMonth$1
        @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
        public Object get(Object obj) {
            return ((C1F78) obj).LJIJJ();
        }

        @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
        public void set(Object obj, Object obj2) {
            ((C1F78) obj).LJIIJJI((Integer) obj2);
        }
    }), 1, 31, null, null, 56);
    public static final C1F4U<C1F78> LIZLLL = new C1F4U<>(new C2304981F4b(new MutablePropertyReference1Impl() { // from class: kotlinx.datetime.format.DateFields$isoDayOfWeek$1
        @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
        public Object get(Object obj) {
            return ((C1F78) obj).LIZ();
        }

        @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
        public void set(Object obj, Object obj2) {
            ((C1F78) obj).LIZLLL((Integer) obj2);
        }
    }), 1, 7, null, null, 56);
}
