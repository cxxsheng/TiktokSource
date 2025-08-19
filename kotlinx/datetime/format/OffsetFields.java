package kotlinx.datetime.format;

import X.C1F4U;
import X.C1F4Z;
import X.C1F7A;
import X.C2304981F4b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

/* loaded from: classes47.dex */
public final class OffsetFields {
    public static final C1F4U<C1F7A> LIZ;
    public static final C1F4U<C1F7A> LIZIZ;
    public static final C1F4U<C1F7A> LIZJ;

    /* JADX WARN: Type inference failed for: r5v0, types: [kotlinx.datetime.format.OffsetFields$sign$1] */
    static {
        ?? r5 = new C1F4Z<C1F7A>() { // from class: kotlinx.datetime.format.OffsetFields$sign$1
            public final C2304981F4b<C1F7A, Boolean> LIZ = new C2304981F4b<>(new MutablePropertyReference1Impl() { // from class: kotlinx.datetime.format.OffsetFields$sign$1$isNegative$1
                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C1F7A) obj).isNegative();
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                public void set(Object obj, Object obj2) {
                    ((C1F7A) obj).LJIJJLI((Boolean) obj2);
                }
            });

            @Override // X.C1F4Z
            public final C2304981F4b LIZ() {
                return this.LIZ;
            }

            @Override // X.C1F4Z
            public final boolean LIZIZ(C1F7A c1f7a) {
                C1F7A obj = c1f7a;
                Intrinsics.checkNotNullParameter(obj, "obj");
                Integer numLJIIIIZZ = obj.LJIIIIZZ();
                if (numLJIIIIZZ != null && numLJIIIIZZ.intValue() != 0) {
                    return false;
                }
                Integer numLJIILLIIL = obj.LJIILLIIL();
                if (numLJIILLIIL != null && numLJIILLIIL.intValue() != 0) {
                    return false;
                }
                Integer numLJIIJ = obj.LJIIJ();
                if (numLJIIJ != null && numLJIIJ.intValue() != 0) {
                    return false;
                }
                return true;
            }
        };
        LIZ = new C1F4U<>(new C2304981F4b(new MutablePropertyReference1Impl() { // from class: kotlinx.datetime.format.OffsetFields$totalHoursAbs$1
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1F7A) obj).LJIIIIZZ();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((C1F7A) obj).LIZIZ((Integer) obj2);
            }
        }), 0, 18, 0, r5, 8);
        LIZIZ = new C1F4U<>(new C2304981F4b(new MutablePropertyReference1Impl() { // from class: kotlinx.datetime.format.OffsetFields$minutesOfHour$1
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1F7A) obj).LJIILLIIL();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((C1F7A) obj).LJIILJJIL((Integer) obj2);
            }
        }), 0, 59, 0, r5, 8);
        LIZJ = new C1F4U<>(new C2304981F4b(new MutablePropertyReference1Impl() { // from class: kotlinx.datetime.format.OffsetFields$secondsOfMinute$1
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1F7A) obj).LJIIJ();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((C1F7A) obj).LJIIL((Integer) obj2);
            }
        }), 0, 59, 0, r5, 8);
    }
}
