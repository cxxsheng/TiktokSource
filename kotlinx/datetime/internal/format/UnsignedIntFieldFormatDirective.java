package kotlinx.datetime.internal.format;

import X.C11IG;
import X.C1F42;
import X.C1F49;
import X.C1F4F;
import X.C1F4G;
import X.C1F4S;
import X.C1F4U;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public abstract class UnsignedIntFieldFormatDirective<Target> implements C1F4G<Target> {
    public final C1F4U<Target> LIZ;
    public final int LIZIZ;
    public final Integer LIZJ;
    public final int LIZLLL;

    @Override // X.C1F4G
    public final /* bridge */ /* synthetic */ C1F4S LIZIZ() {
        return this.LIZ;
    }

    @Override // X.C1F4G
    public final C11IG<Target> LIZ() {
        final UnsignedIntFieldFormatDirective$formatter$formatter$1 unsignedIntFieldFormatDirective$formatter$formatter$1 = new UnsignedIntFieldFormatDirective$formatter$formatter$1(this.LIZ.LIZ);
        final int i = this.LIZIZ;
        C11IG<Target> c11ig = (C11IG<Target>) new C11IG<T>(unsignedIntFieldFormatDirective$formatter$formatter$1, i) { // from class: X.1F4E
            public final Function1<T, Integer> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                boolean z;
                Intrinsics.checkNotNullParameter(unsignedIntFieldFormatDirective$formatter$formatter$1, "number");
                this.LIZ = unsignedIntFieldFormatDirective$formatter$formatter$1;
                if (i >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (i <= 9) {
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("The minimum number of digits (");
                    sb.append(i);
                    sb.append(") exceeds the length of an Int");
                    String strRelease = StringBuilderCache.release(sb);
                    strRelease.toString();
                    throw new IllegalArgumentException(strRelease);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("The minimum number of digits (");
                sb2.append(i);
                sb2.append(") is negative");
                String strRelease2 = StringBuilderCache.release(sb2);
                strRelease2.toString();
                throw new IllegalArgumentException(strRelease2);
            }
        };
        Integer num = this.LIZJ;
        if (num != null) {
            num.intValue();
            return new C1F4F(c11ig);
        }
        return c11ig;
    }

    @Override // X.C1F4G
    public final C1F42<Target> parser() {
        Integer numValueOf = Integer.valueOf(this.LIZIZ);
        Integer numValueOf2 = Integer.valueOf(this.LIZLLL);
        Integer num = this.LIZJ;
        C1F4U<Target> c1f4u = this.LIZ;
        return C1F49.LIZ(numValueOf, numValueOf2, num, c1f4u.LIZ, c1f4u.LIZLLL, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UnsignedIntFieldFormatDirective(C1F4U<? super Target> field, int i, Integer num) {
        boolean z;
        Intrinsics.checkNotNullParameter(field, "field");
        this.LIZ = field;
        this.LIZIZ = i;
        this.LIZJ = num;
        int i2 = field.LJI;
        this.LIZLLL = i2;
        if (i >= 0) {
            if (i2 >= i) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (num != null && num.intValue() <= i) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("The space padding (");
                    sb.append(num);
                    sb.append(") should be more than the minimum number of digits (");
                    sb.append(i);
                    sb.append(')');
                    String strRelease = StringBuilderCache.release(sb);
                    strRelease.toString();
                    throw new IllegalArgumentException(strRelease);
                }
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("The maximum number of digits (");
            sb2.append(i2);
            sb2.append(") is less than the minimum number of digits (");
            sb2.append(i);
            sb2.append(')');
            String strRelease2 = StringBuilderCache.release(sb2);
            strRelease2.toString();
            throw new IllegalArgumentException(strRelease2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("The minimum number of digits (");
        sb3.append(i);
        sb3.append(") is negative");
        String strRelease3 = StringBuilderCache.release(sb3);
        strRelease3.toString();
        throw new IllegalArgumentException(strRelease3);
    }
}
