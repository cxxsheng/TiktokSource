package kotlinx.datetime.internal.format;

import X.C11IG;
import X.C1F42;
import X.C1F48;
import X.C1F4G;
import X.C1F4H;
import X.C1F4J;
import X.C1F4O;
import X.C1F4P;
import X.C1F4Z;
import X.C2304851F3o;
import Y.AObjectS755S0100000_50;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class SignedFormatStructure<T> implements C1F4J<T> {
    public final C1F4H<T> LIZ;
    public final boolean LIZIZ;
    public final Set<C1F4Z<T>> LIZJ;

    @Override // X.C1F4H
    public final C11IG<T> LIZ() {
        final C11IG<T> c11igLIZ = this.LIZ.LIZ();
        final SignedFormatStructure$formatter$1 signedFormatStructure$formatter$1 = new SignedFormatStructure$formatter$1(this);
        return new C11IG<T>(c11igLIZ, signedFormatStructure$formatter$1) { // from class: X.1F4Y
            public final C11IG<T> LIZ;
            public final Function1<T, Boolean> LIZIZ;

            {
                Intrinsics.checkNotNullParameter(c11igLIZ, "formatter");
                Intrinsics.checkNotNullParameter(signedFormatStructure$formatter$1, "allSubFormatsNegative");
                this.LIZ = c11igLIZ;
                this.LIZIZ = signedFormatStructure$formatter$1;
            }
        };
    }

    public final int hashCode() {
        int i;
        int iHashCode = this.LIZ.hashCode() * 31;
        if (this.LIZIZ) {
            i = 1231;
        } else {
            i = 1237;
        }
        return iHashCode + i;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SignedFormatStructure(");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C1F4H
    public final C1F42<T> parser() {
        AObjectS755S0100000_50 aObjectS755S0100000_50 = new AObjectS755S0100000_50(this, 4);
        boolean z = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sign for ");
        sb.append(this.LIZJ);
        return C1F48.LIZ(CollectionsKt__CollectionsKt.listOf((Object[]) new C1F42[]{new C1F42(CollectionsKt__CollectionsJVMKt.listOf(new C2304851F3o(z, StringBuilderCache.release(sb), aObjectS755S0100000_50)), CollectionsKt__CollectionsKt.emptyList()), this.LIZ.parser()}));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof SignedFormatStructure) {
            SignedFormatStructure signedFormatStructure = (SignedFormatStructure) obj;
            if (Intrinsics.areEqual(this.LIZ, signedFormatStructure.LIZ) && this.LIZIZ == signedFormatStructure.LIZIZ) {
                return true;
            }
            return false;
        }
        return false;
    }

    public SignedFormatStructure(C1F4P format) {
        Intrinsics.checkNotNullParameter(format, "format");
        this.LIZ = format;
        this.LIZIZ = true;
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        C1F4O.LIZ(listCreateListBuilder, format);
        List listBuild = CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listBuild.iterator();
        while (it.hasNext()) {
            C1F4Z sign = ((C1F4G) it.next()).LIZIZ().getSign();
            if (sign != null) {
                arrayList.add(sign);
            }
        }
        this.LIZJ = CollectionsKt___CollectionsKt.toSet(arrayList);
        if (!r0.isEmpty()) {
            return;
        }
        "Signed format must contain at least one field with a sign".toString();
        throw new IllegalArgumentException("Signed format must contain at least one field with a sign");
    }
}
