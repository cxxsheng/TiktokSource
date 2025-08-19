package com.ss.android.ugc.aweme.im.picker.business.migrate.datasource;

import X.C0LUF;
import X.C0MRR;
import X.C1723450uqC;
import X.C1754270vdu;
import X.C1839710xri;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.cache.LIRSCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.ALambdaS18S0000100_13;

/* loaded from: classes31.dex */
public final class RecentOneDayDataSource extends C0MRR<IMContact> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [com.ss.android.ugc.aweme.im.service.model.IMUser] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    @Override // X.C0MRR
    public final Object LJI(Continuation<? super Result<? extends List<? extends IMContact>>> continuation) {
        ?? EmptyList;
        IMConversation iMConversationLIZIZ;
        String nickname;
        long jLJI = C1754270vdu.LJIIIIZZ().LJI();
        if (jLJI <= 0) {
            List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            Result.m1866constructorimpl(listEmptyList);
            return listEmptyList;
        }
        List<Conversation> listLIZIZ = ((LIRSCache) C1723450uqC.LIZ().LJIILIIL()).LIZIZ(new ALambdaS18S0000100_13(jLJI, 1));
        if (listLIZIZ != null) {
            EmptyList = new ArrayList();
            for (Conversation conversation : listLIZIZ) {
                if (conversation.isSingleChat()) {
                    ?? LJIILIIL = ConversationExtKt.LJIILIIL(conversation, "ShareContactList-RecentDataSource");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("convert#");
                    String uid = null;
                    if (LJIILIIL != 0) {
                        nickname = LJIILIIL.getNickname();
                    } else {
                        nickname = null;
                    }
                    sb.append(nickname);
                    sb.append(",uid:");
                    if (LJIILIIL != 0) {
                        uid = LJIILIIL.getUid();
                    }
                    sb.append(uid);
                    sb.append('\n');
                    IMLog.e("RecentDataSource", StringBuilderCache.release(sb));
                    iMConversationLIZIZ = LJIILIIL;
                } else {
                    C1839710xri.LIZ.getClass();
                    iMConversationLIZIZ = C1839710xri.LIZIZ(conversation, false, false);
                }
                if (iMConversationLIZIZ != null) {
                    EmptyList.add(iMConversationLIZIZ);
                }
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        Result.m1866constructorimpl(EmptyList);
        return EmptyList;
    }

    @Override // X.C0MRR, X.C0LU6
    public final Object LJ(String str, List<? extends IMContact> list, Continuation<? super C0LUF<IMContact>> continuation) {
        List listLIZLLL = C1754270vdu.LIZJ().LIZLLL(str, list);
        if (listLIZLLL == null) {
            listLIZLLL = CollectionsKt__CollectionsKt.emptyList();
        }
        return new C0LUF(str, listLIZLLL, false, 0L);
    }
}
