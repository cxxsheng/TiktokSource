package kotlinx.datetime.format;

import X.C1F4U;
import X.C1F4V;
import X.C2304981F4b;
import X.C442700HHl;
import X.InterfaceC2305051F4i;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

/* loaded from: classes47.dex */
public final class TimeFields {
    public static final C1F4U<InterfaceC2305051F4i> LIZ = new C1F4U<>(new C2304981F4b(new MutablePropertyReference1Impl() { // from class: kotlinx.datetime.format.TimeFields$hour$1
        @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
        public Object get(Object obj) {
            return ((InterfaceC2305051F4i) obj).getHour();
        }

        @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
        public void set(Object obj, Object obj2) {
            ((InterfaceC2305051F4i) obj).LJIIZILJ((Integer) obj2);
        }
    }), 0, 23, null, null, 56);
    public static final C1F4U<InterfaceC2305051F4i> LIZIZ = new C1F4U<>(new C2304981F4b(new MutablePropertyReference1Impl() { // from class: kotlinx.datetime.format.TimeFields$minute$1
        @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
        public Object get(Object obj) {
            return ((InterfaceC2305051F4i) obj).getMinute();
        }

        @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
        public void set(Object obj, Object obj2) {
            ((InterfaceC2305051F4i) obj).LJIL((Integer) obj2);
        }
    }), 0, 59, null, null, 56);
    public static final C1F4U<InterfaceC2305051F4i> LIZJ = new C1F4U<>(new C2304981F4b(new MutablePropertyReference1Impl() { // from class: kotlinx.datetime.format.TimeFields$second$1
        @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
        public Object get(Object obj) {
            return ((InterfaceC2305051F4i) obj).getSecond();
        }

        @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
        public void set(Object obj, Object obj2) {
            ((InterfaceC2305051F4i) obj).LJIIIZ((Integer) obj2);
        }
    }), 0, 59, 0, null, 40);
    public static final C1F4V<InterfaceC2305051F4i, C442700HHl> LIZLLL = new C1F4V<>(new C2304981F4b(new MutablePropertyReference1Impl() { // from class: kotlinx.datetime.format.TimeFields$fractionOfSecond$1
        @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
        public Object get(Object obj) {
            return ((InterfaceC2305051F4i) obj).LJIJI();
        }

        @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
        public void set(Object obj, Object obj2) {
            ((InterfaceC2305051F4i) obj).LIZJ((C442700HHl) obj2);
        }
    }), new C442700HHl(0, 9), 10);

    static {
        new C1F4V(new C2304981F4b(new MutablePropertyReference1Impl() { // from class: kotlinx.datetime.format.TimeFields$amPm$1
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((InterfaceC2305051F4i) obj).LJI();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((InterfaceC2305051F4i) obj).LJIJ((AmPmMarker) obj2);
            }
        }), null, 14);
        new C1F4U(new C2304981F4b(new MutablePropertyReference1Impl() { // from class: kotlinx.datetime.format.TimeFields$hourOfAmPm$1
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((InterfaceC2305051F4i) obj).LJFF();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((InterfaceC2305051F4i) obj).LJIILL((Integer) obj2);
            }
        }), 1, 12, null, null, 56);
    }
}
