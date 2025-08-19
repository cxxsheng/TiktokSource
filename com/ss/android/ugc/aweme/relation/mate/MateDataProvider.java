package com.ss.android.ugc.aweme.relation.mate;

import X.C103L;
import X.C103M;
import X.C2396831IlS;
import X.C382040Erf;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.usercenter.model.MateModel;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes33.dex */
public final class MateDataProvider implements C103L {
    public static final MateDataProvider LIZ = new MateDataProvider();

    public static List LIZJ(List list) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("transferModelForWrite called with items: ");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, AFLambdaS396S0000000_38.get$arr$(465), 31, null));
        RelationLog.i("Social_Relation_MateDataProvider", StringBuilderCache.release(sb));
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C103M c103m = (C103M) it.next();
            MateModel mateModel = new MateModel();
            mateModel.setUid(c103m.LIZ);
            Integer num = c103m.LIZLLL;
            if (num != null) {
                mateModel.setStatus(num.intValue());
            }
            arrayList.add(mateModel);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("transferModelForWrite result: ");
        sb2.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, AFLambdaS360S0000000_8.get$arr$(287), 31, null));
        RelationLog.i("Social_Relation_MateDataProvider", StringBuilderCache.release(sb2));
        return arrayList;
    }

    @Override // X.C103L
    public final void LIZIZ(List<C103M> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateRelationMemoryCache called with items: ");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(items, null, null, null, 0, null, AFLambdaS396S0000000_38.get$arr$(469), 31, null));
        RelationLog.i("Social_Relation_MateDataProvider", StringBuilderCache.release(sb));
        if (items.isEmpty()) {
            RelationLog.i("Social_Relation_MateDataProvider", "updateRelationMemoryCache items is empty, returning");
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (C103M c103m : items) {
            Integer num = c103m.LIZLLL;
            if (num == null) {
                if (c103m.LIZIZ) {
                    arrayList.add(c103m);
                } else {
                    arrayList2.add(c103m.LIZ);
                }
            } else if (num.intValue() != 0 || !C382040Erf.LIZJ()) {
                arrayList.add(c103m);
            } else {
                arrayList2.add(c103m.LIZ);
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("updateRelationMemoryCache, [");
        sb2.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, AFLambdaS396S0000000_38.get$arr$(470), 31, null));
        sb2.append("], delete:");
        sb2.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList2, null, null, null, 0, null, AFLambdaS381S0000000_23.get$arr$(257), 31, null));
        C382040Erf.LJ(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("updateRelationMemoryCache updateItems: ");
        sb3.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, AFLambdaS396S0000000_38.get$arr$(471), 31, null));
        sb3.append(", deleteIds: ");
        sb3.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList2, null, null, null, 0, null, AFLambdaS381S0000000_23.get$arr$(258), 31, null));
        RelationLog.i("Social_Relation_MateDataProvider", StringBuilderCache.release(sb3));
        List listLIZJ = LIZJ(arrayList);
        C2396831IlS c2396831IlS = C2396831IlS.LIZIZ;
        c2396831IlS.LJII().LIZ(listLIZJ);
        c2396831IlS.LJII().delete(arrayList2);
        RelationLog.i("Social_Relation_MateDataProvider", "updateRelationMemoryCache finished");
    }

    @Override // X.C103L
    public final void LIZ(List<C103M> items, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(items, "items");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateRelationAsync called with items: ");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(items, null, null, null, 0, null, AFLambdaS396S0000000_38.get$arr$(466), 31, null));
        RelationLog.i("Social_Relation_MateDataProvider", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("updateRelationAsync, [");
        sb2.append(CollectionsKt___CollectionsKt.joinToString$default(items, null, null, null, 0, null, AFLambdaS396S0000000_38.get$arr$(467), 31, null));
        sb2.append(']');
        C382040Erf.LJ(StringBuilderCache.release(sb2));
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new MateDataProvider$updateRelationAsync$3(items, function0, null), 2, null);
    }
}
