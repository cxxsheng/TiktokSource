package kotlin.jvm.internal;

import X.C10SJ;
import X.C373950Eec;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes33.dex */
public class ALambdaS9S0111000_38 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS9S0111000_38 aLambdaS9S0111000_38, Object obj) {
        C10SJ c10sjLIZ;
        C373950Eec setState = (C373950Eec) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        List list = CollectionsKt___CollectionsKt.toList(RangesKt___RangesKt.until(0, setState.a.size()));
        int i = aLambdaS9S0111000_38.i2;
        C10SJ c10sj = (C10SJ) aLambdaS9S0111000_38.l0;
        boolean z = aLambdaS9S0111000_38.z1;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (iIntValue == i) {
                c10sjLIZ = C10SJ.LIZ(c10sj, 0, null, false, z, false, null, 119);
            } else {
                c10sjLIZ = setState.a.get(iIntValue);
            }
            arrayList.add(c10sjLIZ);
        }
        return new C373950Eec(arrayList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS9S0111000_38 aLambdaS9S0111000_38, Object obj) {
        C10SJ c10sjLIZ;
        C373950Eec setState = (C373950Eec) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        List list = CollectionsKt___CollectionsKt.toList(RangesKt___RangesKt.until(0, setState.a.size()));
        int i = aLambdaS9S0111000_38.i2;
        C10SJ c10sj = (C10SJ) aLambdaS9S0111000_38.l0;
        boolean z = aLambdaS9S0111000_38.z1;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (iIntValue == i) {
                c10sjLIZ = C10SJ.LIZ(c10sj, 0, null, z, false, false, null, 123);
            } else {
                c10sjLIZ = setState.a.get(iIntValue);
            }
            arrayList.add(c10sjLIZ);
        }
        return new C373950Eec(arrayList);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S0111000_38(int i, C10SJ c10sj, boolean z, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.l0 = c10sj;
        this.z1 = z;
    }
}
