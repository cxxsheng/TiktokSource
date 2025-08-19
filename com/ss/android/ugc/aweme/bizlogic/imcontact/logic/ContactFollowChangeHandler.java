package com.ss.android.ugc.aweme.bizlogic.imcontact.logic;

import X.C378460Elt;
import com.ss.android.ugc.aweme.common.utils.RelationCoroutineTools;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* loaded from: classes54.dex */
public final class ContactFollowChangeHandler {
    public static Job LIZ;

    public static void LIZ(Function1 onChange) {
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        BuildersKt__Builders_commonKt.launch$default(RelationCoroutineTools.LIZ(), null, null, new ContactFollowChangeHandler$observeFollowStatusChange$1(onChange, null), 3, null);
    }

    public static void LIZIZ(Function1 onChange) {
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        BuildersKt__Builders_commonKt.launch$default(RelationCoroutineTools.LIZ(), null, null, new ContactFollowChangeHandler$observeFollowerStatusChange$1(onChange, null), 3, null);
    }

    public static void LIZLLL(Function1 function1) {
        Job job = LIZ;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        LIZ = BuildersKt__Builders_commonKt.launch$default(RelationCoroutineTools.LIZ(), null, null, new ContactFollowChangeHandler$reloadFollowRelationAndNotify$1(function1, null), 3, null);
    }

    public static List LIZJ(List list) {
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Triple triple = (Triple) it.next();
            int iIntValue = ((Number) triple.getSecond()).intValue();
            int iIntValue2 = 1;
            if (iIntValue != 1) {
                if (iIntValue != 2) {
                    iIntValue2 = ((Number) triple.getThird()).intValue();
                }
            } else {
                iIntValue2 = 0;
            }
            arrayList.add(new C378460Elt((String) triple.getFirst(), iIntValue, iIntValue2));
        }
        return arrayList;
    }
}
