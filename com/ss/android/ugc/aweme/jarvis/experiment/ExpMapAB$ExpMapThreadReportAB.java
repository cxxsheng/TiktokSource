package com.ss.android.ugc.aweme.jarvis.experiment;

import X.C780210UcK;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.text.StringsKt__StringsKt;

@ABKey("expmap_thread_report_ab")
/* loaded from: classes13.dex */
public final class ExpMapAB$ExpMapThreadReportAB {

    @Group(isDefault = true, value = "default")
    public static final C780210UcK LIZ = new C780210UcK(false, 60, null, 0.0f, 5, 1.0f);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(736));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(737));

    public static C780210UcK LIZ() {
        return (C780210UcK) LIZIZ.getValue();
    }

    public static List LIZIZ() {
        List listSplit$default;
        String strLJFF = LIZ().LJFF();
        if (strLJFF != null && (!StringsKt__StringsKt.isBlank(strLJFF)) && strLJFF != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strLJFF, new char[]{','}, false, 0, 6, (Object) null)) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                arrayList.add(StringsKt__StringsKt.trim((CharSequence) it.next()).toString());
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                if (((String) next).length() > 0) {
                    arrayList2.add(next);
                }
            }
            return arrayList2;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
