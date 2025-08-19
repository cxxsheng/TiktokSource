package com.ss.android.ugc.aweme.closefriends;

import X.C381740ErB;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.relation.CommitCFStruct;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;

/* loaded from: classes17.dex */
public final class CloseFriendsRelationManager {
    public static boolean LIZ;

    public static void LIZ(List list) {
        if (list != null && !list.isEmpty()) {
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, AFLambdaS381S0000000_23.get$arr$(185), 31, null);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateGroup, ");
            sb.append(strJoinToString$default);
            RelationLog.i("cf_relation", StringBuilderCache.release(sb));
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                CommitCFStruct commitCFStruct = (CommitCFStruct) it.next();
                String uid = commitCFStruct.getUid();
                if (uid == null) {
                    uid = "";
                }
                arrayList.add(new C381740ErB(uid, commitCFStruct.getCloseFriendType()));
            }
            CloseFriendsDataService.INSTANCE.LJIIJ("onboarding", arrayList);
        }
    }
}
