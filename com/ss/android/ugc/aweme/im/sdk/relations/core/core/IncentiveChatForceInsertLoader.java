package com.ss.android.ugc.aweme.im.sdk.relations.core.core;

import X.C1855070yGU;
import X.C1855640yHP;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.ABIncentiveChatCommonExp;
import com.ss.android.ugc.aweme.im.selectpanel.Loader;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class IncentiveChatForceInsertLoader extends Loader<Object, IMContact> {
    @Override // com.ss.android.ugc.aweme.im.selectpanel.Loader
    public final List<Object> LJII() {
        throw new UnsupportedOperationException("Mixed not support load more");
    }

    @Override // com.ss.android.ugc.aweme.im.selectpanel.Loader
    public final Function1<Object, IMContact> LJ() {
        return AFLambdaS394S0000000_36.get$arr$(133);
    }

    @Override // com.ss.android.ugc.aweme.im.selectpanel.Loader
    public final List<Object> LJI() {
        int length = ABIncentiveChatCommonExp.LIZ().length;
        C1855070yGU c1855070yGU = C1855070yGU.LIZIZ;
        List<ChatRelation> listLIZLLL = c1855070yGU.share().LIZLLL();
        if (listLIZLLL != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("findIncentiveChatInsertItem relations.size=");
            sb.append(listLIZLLL.size());
            IMLog.LIZ(StringBuilderCache.release(sb));
            Object objBlockingFirst = c1855070yGU.share().LIZ(length, listLIZLLL).blockingFirst();
            Intrinsics.checkNotNullExpressionValue(objBlockingFirst, "blockingFirst(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : (Iterable) objBlockingFirst) {
                if (C1855640yHP.LIZLLL((ChatRelation) ((Pair) obj).getSecond())) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("findIncentiveChatInsertItem ret=");
                sb2.append(pair);
                IMLog.LIZ(StringBuilderCache.release(sb2));
                arrayList2.add(pair.getFirst());
            }
            return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
        }
        IMLog iMLog = IMLog.LIZ;
        return new ArrayList();
    }
}
