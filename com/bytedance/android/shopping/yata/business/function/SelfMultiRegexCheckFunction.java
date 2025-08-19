package com.bytedance.android.shopping.yata.business.function;

import X.C0E62;
import X.C0E64;
import X.C0E66;
import X.C0E67;
import X.C0E6Y;
import X.C319780CYr;
import X.C353920DnP;
import X.C353970DnU;
import X.InterfaceC354070Dne;
import com.bytedance.android.shopping.yata.business.function.common.RegexCheck;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes53.dex */
public final class SelfMultiRegexCheckFunction extends C0E64 {
    public final InterfaceC354070Dne LIZ;

    public SelfMultiRegexCheckFunction(C353920DnP abilities) {
        Intrinsics.checkNotNullParameter(abilities, "abilities");
        this.LIZ = abilities;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0E64
    public final C0E66 LIZJ(C0E62 input) {
        Object obj;
        List<C0E6Y> listSortedWith;
        Intrinsics.checkNotNullParameter(input, "input");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Map<String, Object> eventFields = this.LIZ.LIZJ().getEventFields(input);
        if (eventFields != null) {
            obj = eventFields.get("filter_key");
        } else {
            obj = null;
        }
        boolean z = obj instanceof String;
        T t2 = obj;
        if (!z) {
            t2 = 0;
        }
        objectRef.element = t2;
        if (this.LIZ.LJFF().isFalsyValue(objectRef.element)) {
            objectRef.element = "__validate_conf__";
        }
        List<C0E6Y> nodeListFilterFields = this.LIZ.LIZJ().getNodeListFilterFields(new ALambdaS891S0100000_7(objectRef, (Ref.ObjectRef<C319780CYr>) 491));
        if (nodeListFilterFields != null && (listSortedWith = CollectionsKt___CollectionsKt.sortedWith(nodeListFilterFields, new Comparator() { // from class: X.0Dnb
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t3, T t4) {
                C353970DnU c353970DnULJFF = this.a.LIZ.LJFF();
                Map<String, ? extends Object> mapLJIILLIIL = ((C0E6Y) t4).LJIILLIIL();
                StringBuilder sb = StringBuilderCache.get();
                sb.append((String) objectRef.element);
                sb.append(".validate_priority");
                Integer num = (Integer) c353970DnULJFF.get(mapLJIILLIIL, StringBuilderCache.release(sb), null);
                C353970DnU c353970DnULJFF2 = this.a.LIZ.LJFF();
                Map<String, ? extends Object> mapLJIILLIIL2 = ((C0E6Y) t3).LJIILLIIL();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append((String) objectRef.element);
                sb2.append(".validate_priority");
                return ComparisonsKt__ComparisonsKt.compareValues(num, (Integer) c353970DnULJFF2.get(mapLJIILLIIL2, StringBuilderCache.release(sb2), null));
            }
        })) != null) {
            for (C0E6Y c0e6y : listSortedWith) {
                String strLJIJJ = c0e6y.LJIJJ();
                Map<String, ? extends Object> fieldsFromNode = this.LIZ.LIZJ().getFieldsFromNode(c0e6y);
                C353970DnU c353970DnULJFF = this.LIZ.LJFF();
                StringBuilder sb = StringBuilderCache.get();
                sb.append((String) objectRef.element);
                sb.append(".validate_rules");
                if (this.LIZ.LJFF().isFalsyValue(Boolean.valueOf(RegexCheck.LIZ("selfMultiRegexCheck", this.LIZ, (List) c353970DnULJFF.get(fieldsFromNode, StringBuilderCache.release(sb), CollectionsKt__CollectionsKt.emptyList()), fieldsFromNode, input, strLJIJJ)))) {
                    return C0E67.LIZ(false, true, "no match", null, null, 57);
                }
            }
        }
        return C0E67.LIZJ(false, null, null, 7);
    }
}
