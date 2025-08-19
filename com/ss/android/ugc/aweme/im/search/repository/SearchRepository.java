package com.ss.android.ugc.aweme.im.search.repository;

import X.C0MPB;
import X.C0MPD;
import X.C1723450uqC;
import X.C1849540y7Z;
import X.C1857240yJz;
import X.C559680LqV;
import Y.AComparatorS797S0100000_13;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Member;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.search.utils.SearchUtils;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS426S0000000_13;
import kotlin.jvm.internal.AFLambdaS475S0000000_13;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes6.dex */
public final class SearchRepository {
    /* JADX WARN: Multi-variable type inference failed */
    public static List LIZJ(String str) {
        Conversation conversationLJIILL;
        ConversationCoreInfo coreInfo;
        long jLJJLIIIJ;
        IMUser iMUser;
        List<ConversationCoreInfo> listLIZ = C0MPB.LIZ().LIZ(str);
        List listLJ = C1849540y7Z.LJ(str, true, false, true, 8);
        C0MPD c0mpdLIZ = C0MPB.LIZ();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) listLJ;
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            String str2 = ((C1857240yJz) it.next()).LJ;
            if (str2 != null) {
                arrayList.add(str2);
            }
        }
        List<Member> listLIZIZ = c0mpdLIZ.LIZIZ(arrayList);
        ArrayList arrayList3 = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJ, 10)), 16));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            C1857240yJz c1857240yJz = (C1857240yJz) it2.next();
            Pair pair = TuplesKt.to(c1857240yJz.LJ, new androidx.core.util.Pair(c1857240yJz.LJI, Integer.valueOf(c1857240yJz.LJFF)));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        HashSet hashSet = new HashSet(listLIZ.size());
        for (ConversationCoreInfo conversationCoreInfo : listLIZ) {
            Conversation conversationLJIILL2 = C1723450uqC.LIZ().LJIILL(conversationCoreInfo.getConversationId(), false);
            if (conversationLJIILL2 != null && !conversationLJIILL2.isConsultChat() && !conversationLJIILL2.isThreadChat()) {
                C559680LqV c559680LqV = new C559680LqV();
                hashSet.add(conversationCoreInfo.getConversationId());
                c559680LqV.LIZJ = conversationCoreInfo.getConversationId();
                c559680LqV.LIZLLL = conversationCoreInfo;
                c559680LqV.LJ = conversationLJIILL2;
                c559680LqV.LJFF = ConversationExtKt.LJJLIIIJ(conversationLJIILL2);
                arrayList3.add(c559680LqV);
            }
        }
        Iterator<Member> it3 = listLIZIZ.iterator();
        while (true) {
            Integer num = null;
            if (!it3.hasNext()) {
                break;
            }
            Member next = it3.next();
            if (!hashSet.contains(next.getConversationId()) && ((conversationLJIILL = C1723450uqC.LIZ().LJIILL(next.getConversationId(), false)) == null || (!conversationLJIILL.isConsultChat() && !conversationLJIILL.isThreadChat()))) {
                hashSet.add(next.getConversationId());
                C559680LqV c559680LqV2 = new C559680LqV();
                c559680LqV2.LIZJ = next.getConversationId();
                if (conversationLJIILL != null) {
                    coreInfo = conversationLJIILL.getCoreInfo();
                } else {
                    coreInfo = null;
                }
                c559680LqV2.LIZLLL = coreInfo;
                c559680LqV2.LJ = conversationLJIILL;
                if (conversationLJIILL != null) {
                    jLJJLIIIJ = ConversationExtKt.LJJLIIIJ(conversationLJIILL);
                } else {
                    jLJJLIIIJ = 0;
                }
                c559680LqV2.LJFF = jLJJLIIIJ;
                androidx.core.util.Pair pair2 = (androidx.core.util.Pair) linkedHashMap.get(String.valueOf(next.getUid()));
                if (pair2 != null) {
                    iMUser = (IMUser) pair2.first;
                } else {
                    iMUser = null;
                }
                c559680LqV2.LJII = iMUser;
                if (pair2 != null) {
                    num = (Integer) pair2.second;
                }
                c559680LqV2.LJI = num;
                arrayList3.add(c559680LqV2);
            }
        }
        Set<C559680LqV> setLJIIJ = SearchUtils.LJIIJ(str, "im_search", AFLambdaS475S0000000_13.get$arr$(9), AFLambdaS426S0000000_13.get$arr$(43));
        if (setLJIIJ != null) {
            for (C559680LqV c559680LqV3 : setLJIIJ) {
                IMModuleTag iMModuleTag = IMModuleTag.SEARCH;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("queryGroupsSplitSpace hit: ");
                sb.append(c559680LqV3);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                if (!CollectionsKt___CollectionsKt.contains(hashSet, c559680LqV3.LIZJ)) {
                    String str3 = c559680LqV3.LIZJ;
                    if (str3 != null) {
                        hashSet.add(str3);
                    }
                    arrayList3.add(c559680LqV3);
                }
            }
        }
        CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList3, new AComparatorS797S0100000_13(AFLambdaS426S0000000_13.get$arr$(42), 4));
        return arrayList3;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(java.lang.String r7, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.im.search.api.ImSearchResponse> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.im.search.repository.SearchRepository$queryFromServer$1
            if (r0 == 0) goto L20
            r5 = r8
            com.ss.android.ugc.aweme.im.search.repository.SearchRepository$queryFromServer$1 r5 = (com.ss.android.ugc.aweme.im.search.repository.SearchRepository$queryFromServer$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L20
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r4 = r5.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r2 = 1
            if (r0 == 0) goto L2e
            if (r0 != r2) goto L26
            goto L4a
        L20:
            com.ss.android.ugc.aweme.im.search.repository.SearchRepository$queryFromServer$1 r5 = new com.ss.android.ugc.aweme.im.search.repository.SearchRepository$queryFromServer$1
            r5.<init>(r6, r8)
            goto L12
        L26:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L2e:
            kotlin.ResultKt.throwOnFailure(r4)
            java.lang.Class<com.ss.android.ugc.aweme.im.search.api.ImSearchApi> r0 = com.ss.android.ugc.aweme.im.search.api.ImSearchApi.class
            java.lang.Object r1 = X.C1831510xeU.LIZ(r0)     // Catch: java.lang.Exception -> L50
            com.ss.android.ugc.aweme.im.search.api.ImSearchApi r1 = (com.ss.android.ugc.aweme.im.search.api.ImSearchApi) r1     // Catch: java.lang.Exception -> L50
            boolean r0 = X.C1849720y7r.LJIIIIZZ()     // Catch: java.lang.Exception -> L50
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)     // Catch: java.lang.Exception -> L50
            r5.label = r2     // Catch: java.lang.Exception -> L50
            java.lang.Object r4 = r1.getSearchRsp(r7, r0, r5)     // Catch: java.lang.Exception -> L50
            if (r4 != r3) goto L4d
            return r3
        L4a:
            kotlin.ResultKt.throwOnFailure(r4)     // Catch: java.lang.Exception -> L50
        L4d:
            com.ss.android.ugc.aweme.im.search.api.ImSearchResponse r4 = (com.ss.android.ugc.aweme.im.search.api.ImSearchResponse) r4     // Catch: java.lang.Exception -> L50
            goto L60
        L50:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.sea.rep.SearchRepository"
            java.lang.String r2 = "queryFromServer"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJI(r4)
            r4 = 0
        L60:
            if (r4 == 0) goto L6f
            com.ss.android.ugc.aweme.im.sdk.relations.core.reduce.ReduceRecommendInfo r2 = r4.getNotShowUser()
            java.lang.String r1 = "SearchRepository"
            com.ss.android.ugc.aweme.im.sdk.relations.core.reduce.ReduceRecommendInfo r0 = r4.getNotShowUserV2()
            X.C1849720y7r.LJIIJJI(r2, r1, r0)
        L6f:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.search.repository.SearchRepository.LIZIZ(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0118  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZ(int r13, int r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.search.repository.SearchRepository.LIZ(int, int, java.lang.String):java.util.List");
    }
}
