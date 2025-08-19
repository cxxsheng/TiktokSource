package com.ss.android.ugc.aweme.feed.tag.component;

import X.C018X;
import X.C14F3;
import X.C14FR;
import X.C14FV;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRelationLabelCache;
import com.ss.ugc.aweme.GeneralLabelStruct;
import com.ss.ugc.aweme.LabelCandidate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class CommonTagComponentFactory {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(522));
    public static final C14FV LIZIZ = new C14FV();

    public static List LIZ() {
        Collection collectionValues = ((Map) LIZ.getValue()).values();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionValues, 10));
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayList.add(((ICommonTagBusinessComponentFactory) it.next()).LIZIZ());
        }
        return arrayList;
    }

    public static C14F3 LIZIZ(Aweme aweme, Integer num, String str) {
        int iIntValue;
        GeneralLabelStruct generalLabelStructLIZJ;
        Integer numValueOf;
        List<LabelCandidate> list;
        C14FR c14frLIZIZ;
        LabelCandidate labelCandidate;
        C14FR c14frLIZIZ2;
        if (aweme == null) {
            return null;
        }
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        if ((iIntValue == 1000 || iIntValue == 1 || iIntValue == 2000) && C018X.LIZ) {
            generalLabelStructLIZJ = AwemeRelationLabelCache.LIZJ(iIntValue, aweme);
        } else {
            generalLabelStructLIZJ = aweme.generalLabel;
        }
        if (generalLabelStructLIZJ != null && (numValueOf = Integer.valueOf(generalLabelStructLIZJ.strategy)) != null) {
            if (numValueOf.intValue() == 0) {
                List<LabelCandidate> list2 = generalLabelStructLIZJ.candidates;
                if (list2 == null || (labelCandidate = (LabelCandidate) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) == null) {
                    return null;
                }
                String str2 = labelCandidate.labelGroup;
                if ((str2 != null || (str2 = labelCandidate.businessId) != null) && str2.length() != 0) {
                    ICommonTagBusinessComponentFactory iCommonTagBusinessComponentFactory = (ICommonTagBusinessComponentFactory) ((Map) LIZ.getValue()).get(str2);
                    if (iCommonTagBusinessComponentFactory == null || (c14frLIZIZ2 = iCommonTagBusinessComponentFactory.LIZIZ()) == null) {
                        c14frLIZIZ2 = LIZIZ;
                    }
                    if (c14frLIZIZ2.LJIIL(aweme, str, labelCandidate)) {
                        return new C14F3(c14frLIZIZ2, labelCandidate);
                    }
                }
            } else {
                if (numValueOf.intValue() != 1 || (list = generalLabelStructLIZJ.candidates) == null) {
                    return null;
                }
                for (LabelCandidate labelCandidate2 : list) {
                    String str3 = labelCandidate2.labelGroup;
                    if (str3 != null || (str3 = labelCandidate2.businessId) != null) {
                        if (str3.length() == 0) {
                            continue;
                        } else {
                            ICommonTagBusinessComponentFactory iCommonTagBusinessComponentFactory2 = (ICommonTagBusinessComponentFactory) ((Map) LIZ.getValue()).get(str3);
                            if (iCommonTagBusinessComponentFactory2 == null || (c14frLIZIZ = iCommonTagBusinessComponentFactory2.LIZIZ()) == null) {
                                c14frLIZIZ = LIZIZ;
                            }
                            Intrinsics.checkNotNull(labelCandidate2);
                            if (c14frLIZIZ.LJIIL(aweme, str, labelCandidate2)) {
                                return new C14F3(c14frLIZIZ, labelCandidate2);
                            }
                        }
                    }
                }
            }
        }
        return null;
    }
}
