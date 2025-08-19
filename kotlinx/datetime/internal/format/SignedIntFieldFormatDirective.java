package kotlinx.datetime.internal.format;

import X.C11IG;
import X.C1F42;
import X.C1F49;
import X.C1F4A;
import X.C1F4F;
import X.C1F4G;
import X.C1F4S;
import X.C1F4V;
import X.C2304911F3u;
import X.C2304941F3x;
import X.InterfaceC2304871F3q;
import X.InterfaceC2304971F4a;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public abstract class SignedIntFieldFormatDirective<Target> implements C1F4G<Target> {
    public final C1F4S<Target, Integer> LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;

    @Override // X.C1F4G
    public final C1F4S<Target, Integer> LIZIZ() {
        return this.LIZ;
    }

    @Override // X.C1F4G
    public final C11IG<Target> LIZ() {
        final int iIntValue;
        final SignedIntFieldFormatDirective$formatter$formatter$1 signedIntFieldFormatDirective$formatter$formatter$1 = new SignedIntFieldFormatDirective$formatter$formatter$1(this.LIZ.LIZ());
        Integer num = this.LIZIZ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        C11IG<Target> c11ig = (C11IG<Target>) new C11IG<T>(iIntValue, signedIntFieldFormatDirective$formatter$formatter$1) { // from class: X.1F4D
            public final Function1<T, Integer> LIZ;

            {
                boolean z;
                Intrinsics.checkNotNullParameter(signedIntFieldFormatDirective$formatter$formatter$1, "number");
                this.LIZ = signedIntFieldFormatDirective$formatter$formatter$1;
                if (iIntValue >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (iIntValue <= 9) {
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("The minimum number of digits (");
                    sb.append(iIntValue);
                    sb.append(") exceeds the length of an Int");
                    String strRelease = StringBuilderCache.release(sb);
                    strRelease.toString();
                    throw new IllegalArgumentException(strRelease);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("The minimum number of digits (");
                sb2.append(iIntValue);
                sb2.append(") is negative");
                String strRelease2 = StringBuilderCache.release(sb2);
                strRelease2.toString();
                throw new IllegalArgumentException(strRelease2);
            }
        };
        Integer num2 = this.LIZLLL;
        if (num2 != null) {
            num2.intValue();
            return new C1F4F(c11ig);
        }
        return c11ig;
    }

    @Override // X.C1F4G
    public final C1F42<Target> parser() {
        Integer num = this.LIZIZ;
        Integer num2 = this.LIZJ;
        Integer num3 = this.LIZLLL;
        InterfaceC2304971F4a<Target, Integer> setter = this.LIZ.LIZ();
        String name = this.LIZ.getName();
        Integer num4 = this.LJ;
        Intrinsics.checkNotNullParameter(setter, "setter");
        Intrinsics.checkNotNullParameter(name, "name");
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(C1F49.LIZ(num, num2, num3, setter, name, true));
        if (num4 != null) {
            listMutableListOf.add(C1F49.LIZ(num, num4, num3, setter, name, false));
            listMutableListOf.add(new C1F42(CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC2304871F3q[]{new C2304911F3u("+"), new C2304941F3x(CollectionsKt__CollectionsJVMKt.listOf(new C1F4A(Integer.valueOf(num4.intValue() + 1), num2, setter, name, false)))}), CollectionsKt__CollectionsKt.emptyList()));
        } else {
            listMutableListOf.add(C1F49.LIZ(num, num2, num3, setter, name, false));
        }
        return new C1F42<>(CollectionsKt__CollectionsKt.emptyList(), listMutableListOf);
    }

    public SignedIntFieldFormatDirective(C1F4V field, Integer num, Integer num2, Integer num3) {
        Intrinsics.checkNotNullParameter(field, "field");
        this.LIZ = field;
        this.LIZIZ = num;
        this.LIZJ = null;
        this.LIZLLL = num2;
        this.LJ = num3;
        if (num != null && num.intValue() < 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("The minimum number of digits (");
            sb.append(num);
            sb.append(") is negative");
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalArgumentException(strRelease);
        }
    }
}
