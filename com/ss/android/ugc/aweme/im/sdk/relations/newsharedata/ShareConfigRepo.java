package com.ss.android.ugc.aweme.im.sdk.relations.newsharedata;

import X.C1740710vI2;
import X.C1748690vUu;
import X.C1839780xrp;
import X.C1840670xtG;
import X.C1840940xth;
import X.C1841200xu7;
import X.C1841730xuy;
import X.C1855070yGU;
import android.os.Bundle;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMSharePanelDeleteRecommend;
import com.ss.android.ugc.aweme.im.abtest.IMSharePanelMuteGroupSortExp;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.ABIncentiveChatCommonExp;
import com.ss.android.ugc.aweme.im.newshareconfig.BaseShareConfigRepo;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMShareContactListProtect;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABTestSelectPanelUIRefactor;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABTestSelectPanelUIRefactorOpt;
import com.ss.android.ugc.aweme.im.sdk.abtest.AbImShareCandidateReduceExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.SharePanelInsertType;
import com.ss.android.ugc.aweme.im.sdk.setting.IMIncentiveShareTaskSettings;
import com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams;
import com.ss.android.ugc.aweme.im.service.experiment.ImSharePanelTextConfigExp;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.relationpanel.IMContactSelectDataConfig;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes31.dex */
public final class ShareConfigRepo {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ() {
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f113b29);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return ImSharePanelTextConfigExp.LIZIZ(string, ImSharePanelTextConfigExp.LIZ().LJII());
    }

    public static IMContactSelectDataConfig LJ() {
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new C1840940xth[]{new C1840940xth("filter_self", null), new C1840940xth("filter_no_show_delete", null), new C1840940xth("filter_common", null), new C1840940xth("filter_reduce", null)});
        IMContactSelectDataConfig iMContactSelectDataConfig = new IMContactSelectDataConfig();
        List<C1839780xrp> list = iMContactSelectDataConfig.LIZ;
        C1839780xrp c1839780xrp = new C1839780xrp();
        c1839780xrp.LIZ.add(new C1841200xu7("recent", 25, 0, CollectionsKt__CollectionsJVMKt.listOf("sort_con_time_for_con"), listListOf, null, 0, 228));
        list.add(c1839780xrp);
        List<C1839780xrp> list2 = iMContactSelectDataConfig.LIZ;
        C1839780xrp c1839780xrp2 = new C1839780xrp();
        c1839780xrp2.LJFF = new C1840670xtG(LIZ(), null);
        c1839780xrp2.LIZ.add(new C1841200xu7("user_had_follow", 0, 0, null, listListOf, null, 0, 238));
        c1839780xrp2.LJII = true;
        list2.add(c1839780xrp2);
        return iMContactSelectDataConfig;
    }

    public static boolean LJIIIIZZ(String str, List list) {
        for (Object obj : list) {
            if (Intrinsics.areEqual(((C1840940xth) obj).LIZ, str)) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public static IMContactSelectDataConfig LJFF(RelationFilterParams parameters, int i) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        List listLIZIZ = BaseShareConfigRepo.LIZIZ(parameters);
        C1839780xrp c1839780xrp = new C1839780xrp();
        c1839780xrp.LIZ.add(new C1841200xu7("recent", i, 0, CollectionsKt__CollectionsJVMKt.listOf("sort_con_time_for_con"), listLIZIZ, null, 0, 228));
        C1839780xrp c1839780xrp2 = new C1839780xrp();
        c1839780xrp2.LIZ.add(new C1841200xu7("user_friend", i, 0, CollectionsKt__CollectionsJVMKt.listOf("sort_time"), listLIZIZ, null, 0, 228));
        IMContactSelectDataConfig iMContactSelectDataConfig = new IMContactSelectDataConfig();
        iMContactSelectDataConfig.LIZ.add(c1839780xrp);
        iMContactSelectDataConfig.LIZ.add(c1839780xrp2);
        iMContactSelectDataConfig.LIZIZ = "getRedPacketConfig";
        return iMContactSelectDataConfig;
    }

    public static IMContactSelectDataConfig LJII(RelationFilterParams parameters, int i, boolean z, String source) {
        boolean z2;
        int iLIZ;
        C1841200xu7 c1841200xu7;
        int i2 = i;
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(source, "source");
        List<C1840940xth> listLIZIZ = BaseShareConfigRepo.LIZIZ(parameters);
        List list = null;
        ((ArrayList) listLIZIZ).add(new C1840940xth("filter_reduce", null));
        C1839780xrp c1839780xrp = new C1839780xrp();
        List<C1841200xu7> list2 = c1839780xrp.LIZ;
        if (parameters.LJIIJ) {
            list2.add(new C1841200xu7("my_fans_group", 30000, 0, null, null, null, 0, 252));
        }
        if (C1748690vUu.LIZIZ(parameters.LJJIJL)) {
            C1841200xu7 c1841200xu72 = new C1841200xu7("inject_user_2", 0, 0, null, null, null, 0, 254);
            c1841200xu72.LJIIJ = parameters.LJJIJL;
            list2.add(c1841200xu72);
        }
        if (z) {
            list2.add(new C1841200xu7("top_doubao", 1, 0, null, null, null, 0, 252));
        }
        list2.add(new C1841200xu7("recent_share_mix", 30000, 0, null, null, null, 0, 252));
        if (!AbImShareCandidateReduceExp.LIZ().LIZ() && !IMSharePanelDeleteRecommend.LIZIZ) {
            C1841200xu7 c1841200xu73 = new C1841200xu7("recommend", 30000, 0, null, null, null, 0, 252);
            c1841200xu73.LJIIL = parameters.LJJIJIIJIL;
            list2.add(c1841200xu73);
        }
        if (z) {
            list2.add(new C1841200xu7("doubao", 1, 0, null, null, null, 0, 252));
        }
        Lazy lazy = ABIMShareContactListProtect.LIZ;
        if (2 == ((Number) lazy.getValue()).intValue()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            list2.add(new C1841200xu7("recent", 0, 0, CollectionsKt__CollectionsJVMKt.listOf("sort_con_time_for_con"), null, null, 0, 246));
        }
        if (!AbImShareCandidateReduceExp.LIZ().LIZ()) {
            Map<String, String> map = parameters.LJIILJJIL;
            if (map != null && !map.isEmpty()) {
                C1841200xu7 c1841200xu74 = new C1841200xu7("white_list", 0, 0, null, null, null, 0, 254);
                c1841200xu74.LJIIIIZZ = parameters.LJIILJJIL;
                list2.add(c1841200xu74);
            } else {
                list2.add(new C1841200xu7("user_friend", 0, 0, null, null, null, 0, 254));
                if (1 == ((Number) lazy.getValue()).intValue()) {
                    list2.add(new C1841200xu7("recent", 0, 0, CollectionsKt__CollectionsJVMKt.listOf("sort_con_time_for_con"), null, null, 0, 246));
                }
                if (!parameters.LIZIZ && !parameters.LIZJ) {
                    list = null;
                    list2.add(new C1841200xu7("user_following", 0, 0, null, null, null, 0, 254));
                }
            }
        }
        for (C1841200xu7 c1841200xu75 : list2) {
            c1841200xu75.getClass();
            Intrinsics.checkNotNullParameter(listLIZIZ, "<set-?>");
            c1841200xu75.LJ = listLIZIZ;
        }
        List<C1841200xu7> list3 = c1839780xrp.LIZIZ;
        if (C1748690vUu.LIZIZ(AbImShareCandidateReduceExp.LIZ().LIZJ())) {
            if (C1855070yGU.LIZIZ.share().LIZIZ() && parameters.LJJIIZ) {
                for (int i3 : ABIncentiveChatCommonExp.LIZ()) {
                    int i4 = i3 + 1;
                    if (1 <= i4 && i4 <= i2) {
                        ((ArrayList) list3).add(new C1841200xu7("IncentiveChat", 1, i4, list, listLIZIZ, list, 0, 232));
                    }
                }
            }
            int iLIZLLL = AbImShareCandidateReduceExp.LIZ().LIZLLL() + 1;
            List<C1841730xuy> listLIZJ = AbImShareCandidateReduceExp.LIZ().LIZJ();
            if (listLIZJ != null) {
                for (C1841730xuy c1841730xuy : listLIZJ) {
                    String strLIZIZ = c1841730xuy.LIZIZ();
                    if (strLIZIZ == null) {
                        strLIZIZ = "";
                    }
                    if (c1841730xuy.LIZ() < 0) {
                        iLIZ = 25;
                    } else {
                        iLIZ = c1841730xuy.LIZ();
                    }
                    if (Intrinsics.areEqual(strLIZIZ, SharePanelInsertType.INSERT_RECENT_SHARE_GROUP.getType())) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(new C1840940xth("filter_share_panel_group", list));
                        arrayList.addAll(listLIZIZ);
                        c1841200xu7 = new C1841200xu7("recent_share_group", iLIZ, iLIZLLL, list, arrayList, list, 0, 232);
                        c1841200xu7.LJIILJJIL = true;
                        c1841200xu7.LJIILL = false;
                    } else if (Intrinsics.areEqual(strLIZIZ, SharePanelInsertType.INSERT_INTIMATE_GROUP.getType())) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(new C1840940xth("filter_IntimateGroup", list));
                        arrayList2.addAll(listLIZIZ);
                        c1841200xu7 = new C1841200xu7("intimate_group", iLIZ, iLIZLLL, list, arrayList2, list, 0, 232);
                        c1841200xu7.LJIILL = false;
                    } else if (Intrinsics.areEqual(strLIZIZ, SharePanelInsertType.INSERT_THIRD_RECOMMEND.getType())) {
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.addAll(listLIZIZ);
                        c1841200xu7 = new C1841200xu7("recommend_third", iLIZ, iLIZLLL, list, arrayList3, list, 0, 232);
                        c1841200xu7.LJIILIIL = parameters.LJJIJIL;
                        c1841200xu7.LJIILJJIL = true;
                        c1841200xu7.LJIILL = false;
                    } else if (Intrinsics.areEqual(strLIZIZ, SharePanelInsertType.INSERT_FREQUENT_SHARE_GROUP.getType())) {
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(new C1840940xth("filter_share_panel_group", list));
                        arrayList4.addAll(listLIZIZ);
                        c1841200xu7 = new C1841200xu7("frequent_share_group", iLIZ, iLIZLLL, list, arrayList4, list, 0, 232);
                        c1841200xu7.LJIILL = false;
                        c1841200xu7.LJIILJJIL = true;
                    } else if (Intrinsics.areEqual(strLIZIZ, SharePanelInsertType.INSERT_SHARE_CANDIDATE_GROUP.getType())) {
                        ArrayList arrayList5 = new ArrayList();
                        arrayList5.add(new C1840940xth("filter_share_panel_group", list));
                        arrayList5.addAll(listLIZIZ);
                        c1841200xu7 = new C1841200xu7("share_model_candidate_group", iLIZ, iLIZLLL, list, arrayList5, list, 0, 232);
                        c1841200xu7.LJIILL = false;
                        c1841200xu7.LJIILJJIL = true;
                    } else if (Intrinsics.areEqual(strLIZIZ, SharePanelInsertType.INSERT_HISTORY_SHARE.getType())) {
                        ArrayList arrayList6 = new ArrayList();
                        arrayList6.addAll(listLIZIZ);
                        c1841200xu7 = new C1841200xu7("history_share", iLIZ, iLIZLLL, list, arrayList6, list, 0, 232);
                        c1841200xu7.LJIILL = false;
                    }
                    ((ArrayList) list3).add(c1841200xu7);
                }
            }
            if (AbImShareCandidateReduceExp.LIZ().LIZ()) {
                ArrayList arrayList7 = (ArrayList) list3;
                arrayList7.add(new C1841200xu7("recent_all_time", AbImShareCandidateReduceExp.LIZ().LJ(), AbImShareCandidateReduceExp.LIZ().LJ(), CollectionsKt__CollectionsJVMKt.listOf("sort_time"), listLIZIZ, list, 0, 224));
                list = list;
                arrayList7.add(new C1841200xu7("intimate_friend", AbImShareCandidateReduceExp.LIZ().LJ(), AbImShareCandidateReduceExp.LIZ().LJ(), list, listLIZIZ, list, 0, 232));
            }
        }
        if (IMIncentiveShareTaskSettings.LIZ().LIZ()) {
            list = list;
            ((ArrayList) list3).add(new C1841200xu7("IncentiveShareTask", IMIncentiveShareTaskSettings.LIZ().LIZIZ(), IMIncentiveShareTaskSettings.LIZ().LIZJ(), list, listLIZIZ, list, 0, 232));
        }
        List<C1841200xu7> list4 = c1839780xrp.LIZJ;
        if (AbImShareCandidateReduceExp.LIZ().LIZ()) {
            ArrayList arrayList8 = new ArrayList();
            arrayList8.add(new C1840940xth("filter_IntimateGroup", list));
            arrayList8.addAll(listLIZIZ);
            List list5 = list;
            ((ArrayList) list4).add(new C1841200xu7("intimate_group", 1, 0, list5, arrayList8, list5, 3, 108));
        }
        if (i2 == 30000) {
            i2 = 25;
        }
        c1839780xrp.LJ = i2;
        IMContactSelectDataConfig iMContactSelectDataConfig = new IMContactSelectDataConfig();
        iMContactSelectDataConfig.LIZ.add(c1839780xrp);
        return iMContactSelectDataConfig;
    }

    public static IMContactSelectDataConfig LJI(RelationFilterParams parameters, boolean z, boolean z2, EnterRelationParams.GroupTypeFilter groupTypeFilter, SharePackage sharePackage, int i) {
        boolean z3;
        String invokeFrom;
        List<String> listListOf;
        boolean z4;
        SharePackage sharePackage2 = sharePackage;
        EnterRelationParams.GroupTypeFilter groupTypeFilter2 = groupTypeFilter;
        boolean z5 = z2;
        boolean z6 = z;
        if ((i & 2) != 0) {
            z6 = false;
        }
        if ((i & 4) != 0) {
            z5 = false;
        }
        if ((i & 32) != 0) {
            groupTypeFilter2 = null;
        }
        if ((i & 64) != 0) {
            sharePackage2 = null;
        }
        if ((i & 128) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if ((i & 256) != 0) {
            invokeFrom = "";
        } else {
            invokeFrom = null;
        }
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(invokeFrom, "invokeFrom");
        List<C1840940xth> listLIZIZ = LIZIZ(parameters, z6, z5, false, null, groupTypeFilter2, sharePackage2);
        C1839780xrp c1839780xrp = new C1839780xrp();
        List<C1841200xu7> list = c1839780xrp.LIZ;
        list.add(new C1841200xu7("recommend", 3, 0, null, null, null, 0, 252));
        list.add(new C1841200xu7("recent_one_day", 30000, 0, CollectionsKt__CollectionsJVMKt.listOf("sort_time"), null, null, 0, 244));
        list.add(new C1841200xu7("recommend", 30000, 0, null, null, null, 0, 252));
        for (C1841200xu7 c1841200xu7 : list) {
            c1841200xu7.getClass();
            Intrinsics.checkNotNullParameter(listLIZIZ, "<set-?>");
            c1841200xu7.LJ = listLIZIZ;
        }
        if (IMSharePanelMuteGroupSortExp.LIZIZ()) {
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"placed_rear_sort", "sort_mute_open_group"});
        } else {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf("placed_rear_sort");
        }
        c1839780xrp.LIZ(listListOf);
        c1839780xrp.LJ = 25;
        C1839780xrp c1839780xrp2 = new C1839780xrp();
        List<C1841200xu7> list2 = c1839780xrp2.LIZ;
        list2.add(new C1841200xu7("recent", 30000, 0, CollectionsKt__CollectionsJVMKt.listOf("sort_time"), null, null, 0, 244));
        for (C1841200xu7 c1841200xu72 : list2) {
            c1841200xu72.getClass();
            Intrinsics.checkNotNullParameter(listLIZIZ, "<set-?>");
            c1841200xu72.LJ = listLIZIZ;
        }
        c1839780xrp2.LIZ(CollectionsKt__CollectionsJVMKt.listOf("placed_rear_sort"));
        c1839780xrp2.LJ = 25;
        C1839780xrp c1839780xrp3 = new C1839780xrp();
        c1839780xrp3.LIZ.add(new C1841200xu7("user_had_follow", 30000, 0, CollectionsKt__CollectionsJVMKt.listOf("user_db_sort_weight"), listLIZIZ, null, 0, 228));
        if (!parameters.LJIIZILJ && !parameters.LJIIIIZZ) {
            z4 = false;
        } else {
            z4 = true;
        }
        c1839780xrp3.LJII = z4;
        c1839780xrp3.LIZ(CollectionsKt__CollectionsJVMKt.listOf("placed_rear_sort"));
        if (z3) {
            c1839780xrp3.LJFF = new C1840670xtG(LIZ(), null);
        }
        IMContactSelectDataConfig iMContactSelectDataConfig = new IMContactSelectDataConfig();
        iMContactSelectDataConfig.LIZ.add(c1839780xrp);
        iMContactSelectDataConfig.LIZ.add(c1839780xrp2);
        iMContactSelectDataConfig.LIZ.add(c1839780xrp3);
        iMContactSelectDataConfig.LIZIZ = "getSearchShareConfig";
        return iMContactSelectDataConfig;
    }

    public static List LIZIZ(RelationFilterParams relationFilterParams, boolean z, boolean z2, boolean z3, List list, EnterRelationParams.GroupTypeFilter groupTypeFilter, SharePackage sharePackage) {
        final List listEmptyList;
        Bundle extras;
        List listLIZIZ = BaseShareConfigRepo.LIZIZ(relationFilterParams);
        String string = null;
        if (z && !LJIIIIZZ("filter_group", listLIZIZ)) {
            ((ArrayList) listLIZIZ).add(new C1840940xth("filter_group", null));
        }
        if (z2 && !LJIIIIZZ("filter_no_friend", listLIZIZ)) {
            ((ArrayList) listLIZIZ).add(new C1840940xth("filter_no_friend", null));
        }
        if (z3 && !LJIIIIZZ("filter_self", listLIZIZ)) {
            ((ArrayList) listLIZIZ).add(new C1840940xth("filter_self", null));
        }
        if (C1748690vUu.LIZIZ(list)) {
            ((ArrayList) listLIZIZ).add(new C1840940xth("filter_BlackUid", list));
        }
        if (groupTypeFilter != null) {
            ((ArrayList) listLIZIZ).add(new C1840940xth("filter_group_type", groupTypeFilter));
        }
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
            string = extras.getString("exclude_group_type");
        }
        if (C1748690vUu.LIZ(string)) {
            if (string == null || (listEmptyList = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            ((ArrayList) listLIZIZ).add(new C1840940xth("filter_group_type", new EnterRelationParams.GroupTypeFilter() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.ShareConfigRepo$getFilterList$1
                @Override // com.ss.android.ugc.aweme.im.service.model.EnterRelationParams.GroupTypeFilter
                public boolean isSupportGroupCategory(String str) {
                    return true;
                }

                @Override // com.ss.android.ugc.aweme.im.service.model.EnterRelationParams.GroupTypeFilter
                public boolean isCurrentTypeSupport(String str) {
                    return !CollectionsKt___CollectionsKt.contains(listEmptyList, str);
                }
            }));
        }
        return listLIZIZ;
    }

    public static IMContactSelectDataConfig LIZLLL(RelationFilterParams relationFilterParams, boolean z, boolean z2, boolean z3, List list, EnterRelationParams.GroupTypeFilter groupTypeFilter, SharePackage sharePackage, boolean z4, boolean z5, boolean z6, boolean z7, int i) {
        boolean z8 = z7;
        boolean z9 = z6;
        boolean zLIZ = z5;
        boolean z10 = z4;
        SharePackage sharePackage2 = sharePackage;
        EnterRelationParams.GroupTypeFilter groupTypeFilter2 = groupTypeFilter;
        List list2 = list;
        boolean z11 = z3;
        boolean z12 = z2;
        boolean z13 = z;
        if ((i & 2) != 0) {
            z13 = false;
        }
        if ((i & 4) != 0) {
            z12 = false;
        }
        if ((i & 8) != 0) {
            z11 = false;
        }
        String str = null;
        if ((i & 16) != 0) {
            list2 = null;
        }
        if ((i & 32) != 0) {
            groupTypeFilter2 = null;
        }
        if ((i & 64) != 0) {
            sharePackage2 = null;
        }
        if ((i & 128) != 0) {
            z10 = false;
        }
        if ((i & 256) != 0) {
            zLIZ = ABTestSelectPanelUIRefactor.LIZ();
        }
        if ((i & 512) != 0) {
            if (((Number) ABTestSelectPanelUIRefactorOpt.LIZ.getValue()).intValue() == 1 && ABTestSelectPanelUIRefactor.LIZ()) {
                z9 = true;
            } else {
                z9 = false;
            }
        }
        if ((i & 1024) != 0) {
            z8 = true;
        }
        if ((i & 2048) != 0) {
            str = "";
        }
        return LIZJ(relationFilterParams, z13, z12, z11, list2, groupTypeFilter2, sharePackage2, z10, zLIZ, z9, z8, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x016f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.im.service.model.relationpanel.IMContactSelectDataConfig LIZJ(com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams r13, boolean r14, boolean r15, boolean r16, java.util.List r17, com.ss.android.ugc.aweme.im.service.model.EnterRelationParams.GroupTypeFilter r18, com.ss.android.ugc.aweme.sharer.ui.SharePackage r19, boolean r20, boolean r21, boolean r22, boolean r23, java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.ShareConfigRepo.LIZJ(com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams, boolean, boolean, boolean, java.util.List, com.ss.android.ugc.aweme.im.service.model.EnterRelationParams$GroupTypeFilter, com.ss.android.ugc.aweme.sharer.ui.SharePackage, boolean, boolean, boolean, boolean, java.lang.String):com.ss.android.ugc.aweme.im.service.model.relationpanel.IMContactSelectDataConfig");
    }
}
