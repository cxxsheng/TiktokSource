package com.bytedance.bdp.appbase.chain;

import X.AbstractC2388711IWc;
import X.C1IWZ;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class MultiResult {

    public static final class Multi2<T1, T2> extends AbstractC2388711IWc {
        public final T1 LIZIZ;
        public final T2 LIZJ;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Multi2)) {
                return false;
            }
            Multi2 multi2 = (Multi2) obj;
            return Intrinsics.areEqual(this.LIZIZ, multi2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, multi2.LIZJ);
        }

        public final int hashCode() {
            T1 t1 = this.LIZIZ;
            int iHashCode = (t1 == null ? 0 : t1.hashCode()) * 31;
            T2 t2 = this.LIZJ;
            return iHashCode + (t2 != null ? t2.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Multi2(p1=");
            sb.append(this.LIZIZ);
            sb.append(", p2=");
            sb.append(this.LIZJ);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final T1 getP1() {
            return this.LIZIZ;
        }

        public final T2 getP2() {
            return this.LIZJ;
        }

        public Multi2(T1 t1, T2 t2) {
            super(new Object[2]);
            this.LIZIZ = t1;
            this.LIZJ = t2;
            Object[] objArr = this.LIZ;
            objArr[0] = t1;
            objArr[1] = t2;
        }
    }

    public static final class Multi3<T1, T2, T3> extends AbstractC2388711IWc {
        public final T1 LIZIZ;
        public final T2 LIZJ;
        public final T3 LIZLLL;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Multi3)) {
                return false;
            }
            Multi3 multi3 = (Multi3) obj;
            return Intrinsics.areEqual(this.LIZIZ, multi3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, multi3.LIZJ) && Intrinsics.areEqual(this.LIZLLL, multi3.LIZLLL);
        }

        public final int hashCode() {
            T1 t1 = this.LIZIZ;
            int iHashCode = (t1 == null ? 0 : t1.hashCode()) * 31;
            T2 t2 = this.LIZJ;
            int iHashCode2 = (iHashCode + (t2 == null ? 0 : t2.hashCode())) * 31;
            T3 t3 = this.LIZLLL;
            return iHashCode2 + (t3 != null ? t3.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Multi3(p1=");
            sb.append(this.LIZIZ);
            sb.append(", p2=");
            sb.append(this.LIZJ);
            sb.append(", p3=");
            sb.append(this.LIZLLL);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final T1 getP1() {
            return this.LIZIZ;
        }

        public final T2 getP2() {
            return this.LIZJ;
        }

        public final T3 getP3() {
            return this.LIZLLL;
        }

        public Multi3(T1 t1, T2 t2, T3 t3) {
            super(new Object[3]);
            this.LIZIZ = t1;
            this.LIZJ = t2;
            this.LIZLLL = t3;
            Object[] objArr = this.LIZ;
            objArr[0] = t1;
            objArr[1] = t2;
            objArr[2] = t3;
        }
    }

    public static final class Multi4<T1, T2, T3, T4> extends AbstractC2388711IWc {
        public final T1 LIZIZ;
        public final T2 LIZJ;
        public final T3 LIZLLL;
        public final T4 LJ;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Multi4)) {
                return false;
            }
            Multi4 multi4 = (Multi4) obj;
            return Intrinsics.areEqual(this.LIZIZ, multi4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, multi4.LIZJ) && Intrinsics.areEqual(this.LIZLLL, multi4.LIZLLL) && Intrinsics.areEqual(this.LJ, multi4.LJ);
        }

        public final int hashCode() {
            T1 t1 = this.LIZIZ;
            int iHashCode = (t1 == null ? 0 : t1.hashCode()) * 31;
            T2 t2 = this.LIZJ;
            int iHashCode2 = (iHashCode + (t2 == null ? 0 : t2.hashCode())) * 31;
            T3 t3 = this.LIZLLL;
            int iHashCode3 = (iHashCode2 + (t3 == null ? 0 : t3.hashCode())) * 31;
            T4 t4 = this.LJ;
            return iHashCode3 + (t4 != null ? t4.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Multi4(p1=");
            sb.append(this.LIZIZ);
            sb.append(", p2=");
            sb.append(this.LIZJ);
            sb.append(", p3=");
            sb.append(this.LIZLLL);
            sb.append(", p4=");
            sb.append(this.LJ);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final T1 getP1() {
            return this.LIZIZ;
        }

        public final T2 getP2() {
            return this.LIZJ;
        }

        public final T3 getP3() {
            return this.LIZLLL;
        }

        public Multi4(T1 t1, T2 t2, T3 t3, T4 t4) {
            super(new Object[4]);
            this.LIZIZ = t1;
            this.LIZJ = t2;
            this.LIZLLL = t3;
            this.LJ = t4;
            Object[] objArr = this.LIZ;
            objArr[0] = t1;
            objArr[1] = t2;
            objArr[2] = t3;
            objArr[3] = t4;
        }
    }

    @JvmStatic
    public static final AbstractC2388711IWc LIZ(Object[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        switch (data.length) {
            case 2:
                return new Multi2(data[0], data[1]);
            case 3:
                return new Multi3(data[0], data[1], data[2]);
            case 4:
                return new Multi4(data[0], data[1], data[2], data[3]);
            case 5:
                return new C1IWZ(data[0], data[1], data[2], data[3], data[4]);
            case 6:
                final Object obj = data[0];
                final Object obj2 = data[1];
                final Object obj3 = data[2];
                final Object obj4 = data[3];
                final Object obj5 = data[4];
                final Object obj6 = data[5];
                return new AbstractC2388711IWc(obj, obj2, obj3, obj4, obj5, obj6) { // from class: X.1IWa
                    public final T1 LIZIZ;
                    public final T2 LIZJ;
                    public final T3 LIZLLL;
                    public final T4 LJ;
                    public final T5 LJFF;
                    public final T6 LJI;

                    public final boolean equals(Object obj7) {
                        if (this == obj7) {
                            return true;
                        }
                        if (!(obj7 instanceof C2388691IWa)) {
                            return false;
                        }
                        C2388691IWa c2388691IWa = (C2388691IWa) obj7;
                        return Intrinsics.areEqual(this.LIZIZ, c2388691IWa.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2388691IWa.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2388691IWa.LIZLLL) && Intrinsics.areEqual(this.LJ, c2388691IWa.LJ) && Intrinsics.areEqual(this.LJFF, c2388691IWa.LJFF) && Intrinsics.areEqual(this.LJI, c2388691IWa.LJI);
                    }

                    public final int hashCode() {
                        T1 t1 = this.LIZIZ;
                        int iHashCode = (t1 == null ? 0 : t1.hashCode()) * 31;
                        T2 t2 = this.LIZJ;
                        int iHashCode2 = (iHashCode + (t2 == null ? 0 : t2.hashCode())) * 31;
                        T3 t3 = this.LIZLLL;
                        int iHashCode3 = (iHashCode2 + (t3 == null ? 0 : t3.hashCode())) * 31;
                        T4 t4 = this.LJ;
                        int iHashCode4 = (iHashCode3 + (t4 == null ? 0 : t4.hashCode())) * 31;
                        T5 t5 = this.LJFF;
                        int iHashCode5 = (iHashCode4 + (t5 == null ? 0 : t5.hashCode())) * 31;
                        T6 t6 = this.LJI;
                        return iHashCode5 + (t6 != null ? t6.hashCode() : 0);
                    }

                    public final String toString() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Multi6(p1=");
                        sb.append(this.LIZIZ);
                        sb.append(", p2=");
                        sb.append(this.LIZJ);
                        sb.append(", p3=");
                        sb.append(this.LIZLLL);
                        sb.append(", p4=");
                        sb.append(this.LJ);
                        sb.append(", p5=");
                        sb.append(this.LJFF);
                        sb.append(", p6=");
                        sb.append(this.LJI);
                        sb.append(')');
                        return StringBuilderCache.release(sb);
                    }

                    {
                        super(new Object[6]);
                        this.LIZIZ = obj;
                        this.LIZJ = obj2;
                        this.LIZLLL = obj3;
                        this.LJ = obj4;
                        this.LJFF = obj5;
                        this.LJI = obj6;
                        Object[] objArr = this.LIZ;
                        objArr[0] = obj;
                        objArr[1] = obj2;
                        objArr[2] = obj3;
                        objArr[3] = obj4;
                        objArr[4] = obj5;
                        objArr[5] = obj6;
                    }
                };
            case 7:
                final Object obj7 = data[0];
                final Object obj8 = data[1];
                final Object obj9 = data[2];
                final Object obj10 = data[3];
                final Object obj11 = data[4];
                final Object obj12 = data[5];
                final Object obj13 = data[6];
                return new AbstractC2388711IWc(obj7, obj8, obj9, obj10, obj11, obj12, obj13) { // from class: X.1IWb
                    public final T1 LIZIZ;
                    public final T2 LIZJ;
                    public final T3 LIZLLL;
                    public final T4 LJ;
                    public final T5 LJFF;
                    public final T6 LJI;
                    public final T7 LJII;

                    public final boolean equals(Object obj14) {
                        if (this == obj14) {
                            return true;
                        }
                        if (!(obj14 instanceof C2388701IWb)) {
                            return false;
                        }
                        C2388701IWb c2388701IWb = (C2388701IWb) obj14;
                        return Intrinsics.areEqual(this.LIZIZ, c2388701IWb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2388701IWb.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2388701IWb.LIZLLL) && Intrinsics.areEqual(this.LJ, c2388701IWb.LJ) && Intrinsics.areEqual(this.LJFF, c2388701IWb.LJFF) && Intrinsics.areEqual(this.LJI, c2388701IWb.LJI) && Intrinsics.areEqual(this.LJII, c2388701IWb.LJII);
                    }

                    public final int hashCode() {
                        T1 t1 = this.LIZIZ;
                        int iHashCode = (t1 == null ? 0 : t1.hashCode()) * 31;
                        T2 t2 = this.LIZJ;
                        int iHashCode2 = (iHashCode + (t2 == null ? 0 : t2.hashCode())) * 31;
                        T3 t3 = this.LIZLLL;
                        int iHashCode3 = (iHashCode2 + (t3 == null ? 0 : t3.hashCode())) * 31;
                        T4 t4 = this.LJ;
                        int iHashCode4 = (iHashCode3 + (t4 == null ? 0 : t4.hashCode())) * 31;
                        T5 t5 = this.LJFF;
                        int iHashCode5 = (iHashCode4 + (t5 == null ? 0 : t5.hashCode())) * 31;
                        T6 t6 = this.LJI;
                        int iHashCode6 = (iHashCode5 + (t6 == null ? 0 : t6.hashCode())) * 31;
                        T7 t7 = this.LJII;
                        return iHashCode6 + (t7 != null ? t7.hashCode() : 0);
                    }

                    public final String toString() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Multi7(p1=");
                        sb.append(this.LIZIZ);
                        sb.append(", p2=");
                        sb.append(this.LIZJ);
                        sb.append(", p3=");
                        sb.append(this.LIZLLL);
                        sb.append(", p4=");
                        sb.append(this.LJ);
                        sb.append(", p5=");
                        sb.append(this.LJFF);
                        sb.append(", p6=");
                        sb.append(this.LJI);
                        sb.append(", p7=");
                        sb.append(this.LJII);
                        sb.append(')');
                        return StringBuilderCache.release(sb);
                    }

                    {
                        super(new Object[7]);
                        this.LIZIZ = obj7;
                        this.LIZJ = obj8;
                        this.LIZLLL = obj9;
                        this.LJ = obj10;
                        this.LJFF = obj11;
                        this.LJI = obj12;
                        this.LJII = obj13;
                        Object[] objArr = this.LIZ;
                        objArr[0] = obj7;
                        objArr[1] = obj8;
                        objArr[2] = obj9;
                        objArr[3] = obj10;
                        objArr[4] = obj11;
                        objArr[5] = obj12;
                        objArr[6] = obj13;
                    }
                };
            default:
                throw new IllegalStateException("multi data size error!");
        }
    }
}
