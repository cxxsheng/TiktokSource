package com.ss.android.ugc.aweme.im.newshareconfig;

import X.C1748690vUu;
import X.C1839780xrp;
import X.C1840940xth;
import X.C1841200xu7;
import X.InterfaceC1752370vaq;
import android.util.Range;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.relationpanel.IMContactSelectDataConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class BaseShareConfigRepo {
    public static final BaseShareConfigRepo LIZ = new BaseShareConfigRepo();

    public static List LIZIZ(RelationFilterParams parameters) {
        final Set set;
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        ArrayList arrayList = new ArrayList();
        if (parameters.LIZIZ) {
            arrayList.add(new C1840940xth("filter_group", null));
            arrayList.add(new C1840940xth("filter_no_friend", null));
        }
        if (parameters.LJIJJ) {
            arrayList.add(new C1840940xth("filter_group", null));
        }
        if (parameters.LJIL) {
            arrayList.add(new C1840940xth("filter_single", null));
        }
        if (parameters.LJIJJLI) {
            arrayList.add(new C1840940xth("filter_mango_group", null));
        }
        if (parameters.LIZJ) {
            arrayList.add(new C1840940xth("filter_no_friend", null));
        }
        if (parameters.LJI) {
            arrayList.add(new C1840940xth("filter_block", null));
        }
        if (C1748690vUu.LIZIZ(parameters.LJIILIIL)) {
            arrayList.add(new C1840940xth("filter_BlackUid", parameters.LJIILIIL));
        }
        Map<String, String> map = parameters.LJIILJJIL;
        if (map != null && !map.isEmpty()) {
            arrayList.add(new C1840940xth("filter_WhiteUid", parameters.LJIILJJIL));
        }
        if (parameters.LJJI) {
            arrayList.add(new C1840940xth("filter_self", null));
        }
        if (parameters.LJJIFFI) {
            arrayList.add(new C1840940xth("filter_user_removed", null));
        }
        if (parameters.LJJ) {
            arrayList.add(new C1840940xth("filter_not_support_red_packet", null));
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getShare().isSharePanelFlowFollowRecent()) {
            InterfaceC1752370vaq flowBiz = platformAbility.getFlowBiz();
            Aweme aweme = parameters.LJJIJ;
            String str = parameters.LJJIJIIJI;
            if (str == null) {
                str = "";
            }
            if (!flowBiz.LJ(aweme, str)) {
                arrayList.add(new C1840940xth("filter_doubao_flow", null));
            }
        }
        Aweme aweme2 = parameters.LJJIJ;
        if (aweme2 == null || !aweme2.isNormalVideo()) {
            arrayList.add(new C1840940xth("filter_all_ai", null));
        }
        List<String> list = parameters.LJJII;
        if (list != null && (set = CollectionsKt___CollectionsKt.toSet(list)) != null && !set.isEmpty()) {
            arrayList.add(new C1840940xth("filter_group_type", new EnterRelationParams.GroupTypeFilter() { // from class: com.ss.android.ugc.aweme.im.newshareconfig.BaseShareConfigRepo$getFilterList$1
                @Override // com.ss.android.ugc.aweme.im.service.model.EnterRelationParams.GroupTypeFilter
                public boolean isSupportGroupCategory(String str2) {
                    return true;
                }

                @Override // com.ss.android.ugc.aweme.im.service.model.EnterRelationParams.GroupTypeFilter
                public boolean isCurrentTypeSupport(String str2) {
                    return !CollectionsKt___CollectionsKt.contains(set, str2);
                }
            }));
        }
        Range<Integer> range = parameters.LJJIII;
        if (range != null) {
            arrayList.add(new C1840940xth("filter_group_member_count", range));
        }
        arrayList.add(new C1840940xth("filter_common", null));
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.im.service.model.relationpanel.IMContactSelectDataConfig LIZJ(java.util.List<java.lang.String> r15, kotlin.Pair<java.lang.String, java.lang.String> r16) {
        /*
            r14 = this;
            com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams r1 = new com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams
            r8 = 0
            r0 = 3
            r1.<init>(r8, r8, r0)
            r9 = 0
            com.ss.android.ugc.aweme.im.service.model.relationpanel.IMContactSelectDataConfig r2 = LIZ(r1, r9, r9)
            X.0xrp r4 = new X.0xrp
            r4.<init>()
            java.util.List<X.0xu7> r0 = r4.LIZ
            X.0xu7 r5 = new X.0xu7
            java.lang.String r6 = "inject_user"
            r7 = 30000(0x7530, float:4.2039E-41)
            r13 = 252(0xfc, float:3.53E-43)
            r10 = r9
            r11 = r9
            r12 = r8
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13)
            r5.LJIIJJI = r15
            r0.add(r5)
            if (r16 == 0) goto La5
            java.lang.Object r0 = r16.getFirst()
            java.lang.String r0 = (java.lang.String) r0
        L2e:
            boolean r0 = X.C1748690vUu.LIZ(r0)
            if (r0 == 0) goto La1
            X.0xtG r1 = new X.0xtG
            kotlin.jvm.internal.Intrinsics.checkNotNull(r16)
            java.lang.Object r0 = r16.getFirst()
            java.lang.String r0 = (java.lang.String) r0
            r1.<init>(r0, r9)
            r4.LJFF = r1
        L44:
            java.lang.Object r0 = r16.getSecond()
            java.lang.String r0 = (java.lang.String) r0
        L4a:
            boolean r0 = X.C1748690vUu.LIZ(r0)
            if (r0 == 0) goto L7e
            java.util.List<X.0xrp> r0 = r2.LIZ
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L7e
            java.util.List<X.0xrp> r0 = r2.LIZ
            java.lang.Object r0 = r0.get(r8)
            X.0xrp r0 = (X.C1839780xrp) r0
            X.0xtG r0 = r0.LJFF
            if (r0 != 0) goto L7e
            java.util.List<X.0xrp> r0 = r2.LIZ
            java.lang.Object r3 = r0.get(r8)
            X.0xrp r3 = (X.C1839780xrp) r3
            X.0xtG r1 = new X.0xtG
            kotlin.jvm.internal.Intrinsics.checkNotNull(r16)
            java.lang.Object r0 = r16.getSecond()
            java.lang.String r0 = (java.lang.String) r0
            r1.<init>(r0, r9)
            r3.LJFF = r1
        L7e:
            java.util.List<X.0xrp> r0 = r2.LIZ
            r0.add(r8, r4)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getInjectSecUidSetTopConfig-"
            r1.append(r0)
            if (r15 == 0) goto L92
            int r8 = r15.size()
        L92:
            r1.append(r8)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r2.LIZIZ = r1
            return r2
        La1:
            if (r16 != 0) goto L44
            r0 = r9
            goto L4a
        La5:
            r0 = r9
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.newshareconfig.BaseShareConfigRepo.LIZJ(java.util.List, kotlin.Pair):com.ss.android.ugc.aweme.im.service.model.relationpanel.IMContactSelectDataConfig");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.ArrayList] */
    public static IMContactSelectDataConfig LIZ(RelationFilterParams parameters, List list, String str) {
        ?? EmptyList;
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        ArrayList arrayList = null;
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C1840940xth("filter_group", null), new C1840940xth("filter_no_friend", null), new C1840940xth("filter_block", null), new C1840940xth("filter_self", null), new C1840940xth("filter_common", null));
        C1839780xrp c1839780xrp = new C1839780xrp();
        List<C1841200xu7> list2 = c1839780xrp.LIZ;
        if (C1748690vUu.LIZIZ(list)) {
            C1841200xu7 c1841200xu7 = new C1841200xu7("inject_user", 30000, 0, null, null, null, 0, 252);
            if (str != null && str.length() != 0) {
                GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
                List listLJIIJ = GroupMemberManager.LJIIJ(str);
                if (listLJIIJ != null) {
                    EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIJ, 10));
                    Iterator it = listLJIIJ.iterator();
                    while (it.hasNext()) {
                        EmptyList.add(String.valueOf(((IMMember) it.next()).getUid()));
                    }
                } else {
                    EmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            if (list != null) {
                arrayList = new ArrayList();
                for (Object obj : list) {
                    if (!EmptyList.contains(obj)) {
                        arrayList.add(obj);
                    }
                }
            }
            c1841200xu7.LJIIIZ = arrayList;
            list2.add(c1841200xu7);
        }
        list2.add(new C1841200xu7("recommend", 3, 0, null, listMutableListOf, null, 0, 236));
        list2.add(new C1841200xu7("recent_one_day", 30000, 0, CollectionsKt__CollectionsJVMKt.listOf("sort_time"), listMutableListOf, null, 0, 228));
        list2.add(new C1841200xu7("recommend", 30000, 0, null, listMutableListOf, null, 0, 236));
        int size = 0;
        list2.add(new C1841200xu7("recent", 30000, 0, CollectionsKt__CollectionsJVMKt.listOf("sort_time"), listMutableListOf, null, 0, 228));
        c1839780xrp.LIZ(CollectionsKt__CollectionsJVMKt.listOf("placed_rear_sort"));
        c1839780xrp.LJ = 25;
        C1839780xrp c1839780xrp2 = new C1839780xrp();
        c1839780xrp2.LIZ.add(new C1841200xu7("user_friend", 30000, 0, CollectionsKt__CollectionsJVMKt.listOf("user_db_sort_weight"), listMutableListOf, null, 0, 228));
        c1839780xrp2.LJII = true;
        c1839780xrp2.LIZ(CollectionsKt__CollectionsJVMKt.listOf("placed_rear_sort"));
        c1839780xrp2.LJI = true;
        IMContactSelectDataConfig iMContactSelectDataConfig = new IMContactSelectDataConfig();
        iMContactSelectDataConfig.LIZ.add(c1839780xrp);
        iMContactSelectDataConfig.LIZ.add(c1839780xrp2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCreateGroup-");
        if (list != null) {
            size = list.size();
        }
        sb.append(size);
        String strRelease = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
        iMContactSelectDataConfig.LIZIZ = strRelease;
        return iMContactSelectDataConfig;
    }
}
