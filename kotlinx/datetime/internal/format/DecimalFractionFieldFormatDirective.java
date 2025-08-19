package kotlinx.datetime.internal.format;

import X.C11IG;
import X.C1F40;
import X.C1F42;
import X.C1F4G;
import X.C1F4S;
import X.C1F4V;
import X.C2304941F3x;
import X.C442700HHl;
import X.InterfaceC2304971F4a;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public abstract class DecimalFractionFieldFormatDirective<Target> implements C1F4G<Target> {
    public final C1F4S<Target, C442700HHl> LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final List<Integer> LIZLLL;

    @Override // X.C1F4G
    public final C1F4S<Target, C442700HHl> LIZIZ() {
        return this.LIZ;
    }

    @Override // X.C1F4G
    public final C11IG<Target> LIZ() {
        final DecimalFractionFieldFormatDirective$formatter$1 decimalFractionFieldFormatDirective$formatter$1 = new DecimalFractionFieldFormatDirective$formatter$1(this.LIZ.LIZ());
        final int i = this.LIZIZ;
        final int i2 = this.LIZJ;
        final List<Integer> list = this.LIZLLL;
        return (C11IG<Target>) new C11IG<T>(list, i, i2, decimalFractionFieldFormatDirective$formatter$1) { // from class: X.1F4C
            public final Function1<T, C442700HHl> LIZ;
            public final List<Integer> LIZIZ;

            {
                Intrinsics.checkNotNullParameter(decimalFractionFieldFormatDirective$formatter$1, "number");
                Intrinsics.checkNotNullParameter(list, "zerosToAdd");
                this.LIZ = decimalFractionFieldFormatDirective$formatter$1;
                this.LIZIZ = list;
                if (1 <= i && i < 10) {
                    if (i <= i2 && i2 < 10) {
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("The maximum number of digits (");
                    sb.append(i2);
                    sb.append(") is not in range ");
                    sb.append(i);
                    sb.append("..9");
                    String strRelease = StringBuilderCache.release(sb);
                    strRelease.toString();
                    throw new IllegalArgumentException(strRelease);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("The minimum number of digits (");
                sb2.append(i);
                sb2.append(") is not in range 1..9");
                String strRelease2 = StringBuilderCache.release(sb2);
                strRelease2.toString();
                throw new IllegalArgumentException(strRelease2);
            }
        };
    }

    @Override // X.C1F4G
    public final C1F42<Target> parser() {
        final int i = this.LIZIZ;
        final int i2 = this.LIZJ;
        final InterfaceC2304971F4a<Target, C442700HHl> interfaceC2304971F4aLIZ = this.LIZ.LIZ();
        final String name = this.LIZ.getName();
        return new C1F42<>(CollectionsKt__CollectionsJVMKt.listOf(new C2304941F3x(CollectionsKt__CollectionsJVMKt.listOf(new C1F40<Receiver>(i, i2, interfaceC2304971F4aLIZ, name) { // from class: X.1F4B
            public final int LIZJ;
            public final int LIZLLL;
            public final C11I8<Receiver, C442700HHl> LJ;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                Integer numValueOf;
                boolean z;
                Intrinsics.checkNotNullParameter(interfaceC2304971F4aLIZ, "setter");
                Intrinsics.checkNotNullParameter(name, "name");
                if (i == i2) {
                    numValueOf = Integer.valueOf(i);
                } else {
                    numValueOf = null;
                }
                super(numValueOf, name);
                this.LIZJ = i;
                this.LIZLLL = i2;
                this.LJ = interfaceC2304971F4aLIZ;
                if (1 <= i && i < 10) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (i <= i2 && i2 < 10) {
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Invalid maximum length ");
                    sb.append(i2);
                    sb.append(" for field ");
                    sb.append(name);
                    sb.append(": expected ");
                    sb.append(i);
                    sb.append("..9");
                    String strRelease = StringBuilderCache.release(sb);
                    strRelease.toString();
                    throw new IllegalArgumentException(strRelease);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Invalid minimum length ");
                sb2.append(i);
                sb2.append(" for field ");
                sb2.append(name);
                sb2.append(": expected 1..9");
                String strRelease2 = StringBuilderCache.release(sb2);
                strRelease2.toString();
                throw new IllegalArgumentException(strRelease2);
            }

            @Override // X.C1F40
            public final InterfaceC1757080viR LIZ(CharSequence input, int i3, int i4, C1F45 c1f45) {
                Intrinsics.checkNotNullParameter(input, "input");
                int i5 = i4 - i3;
                int i6 = this.LIZJ;
                if (i5 < i6) {
                    return new C1757060viP(i6);
                }
                int i7 = this.LIZLLL;
                if (i5 > i7) {
                    return new C1757070viQ(i7);
                }
                C11I8<Receiver, C442700HHl> c11i8 = this.LJ;
                int iCharAt = 0;
                while (i3 < i4) {
                    iCharAt = (iCharAt * 10) + (((String) input).charAt(i3) - '0');
                    i3++;
                }
                C442700HHl c442700HHlLIZJ = c11i8.LIZJ(c1f45, new C442700HHl(iCharAt, i5));
                if (c442700HHlLIZJ == null) {
                    return null;
                }
                return new C1757040viN(c442700HHlLIZJ);
            }
        }))), CollectionsKt__CollectionsKt.emptyList());
    }

    public DecimalFractionFieldFormatDirective(C1F4V field, List zerosToAdd) {
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(zerosToAdd, "zerosToAdd");
        this.LIZ = field;
        this.LIZIZ = 1;
        this.LIZJ = 9;
        this.LIZLLL = zerosToAdd;
    }
}
