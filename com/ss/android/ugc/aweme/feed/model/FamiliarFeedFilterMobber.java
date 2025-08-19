package com.ss.android.ugc.aweme.feed.model;

import X.C1023330ccy;
import X.C1024040ce7;
import X.C1024450cem;
import X.C700290RSe;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FamiliarFeedFilterMobber {
    public static final FamiliarFeedFilterMobber INSTANCE = new FamiliarFeedFilterMobber();

    public static void LIZIZ(List tempDataList) {
        Aweme aweme;
        String aid;
        Intrinsics.checkNotNullParameter(tempDataList, "tempDataList");
        C1023330ccy.LJIIZILJ = tempDataList.size();
        List<String> list = C1023330ccy.LJIJ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(tempDataList, 10));
        Iterator it = tempDataList.iterator();
        while (it.hasNext()) {
            Aweme aweme2 = ((BaseFlowFeed) it.next()).getAweme();
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            arrayList.add(aid);
        }
        ((ArrayList) list).addAll(arrayList);
        int i = 0;
        for (Object obj : tempDataList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            BaseFlowFeed baseFlowFeed = (BaseFlowFeed) obj;
            if (baseFlowFeed.getFeedType() == 65280 && (aweme = baseFlowFeed.getAweme()) != null) {
                Integer numValueOf = Integer.valueOf(i);
                FamiliarFeedModel.Companion.getClass();
                HashMap<String, Integer> map = FamiliarFeedModel.AWEME_IMPR_ID_MAP;
                String str = aweme.aid;
                if (str == null) {
                    str = "";
                }
                map.put(str, numValueOf);
            }
            i = i2;
        }
    }

    public static void LIZ(List awemeIdListBeforeFilter, List tempDataList) {
        String str;
        Intrinsics.checkNotNullParameter(awemeIdListBeforeFilter, "awemeIdListBeforeFilter");
        Intrinsics.checkNotNullParameter(tempDataList, "tempDataList");
        int size = ((ArrayList) awemeIdListBeforeFilter).size() - tempDataList.size();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(tempDataList, 10));
        Iterator it = tempDataList.iterator();
        while (it.hasNext()) {
            Aweme aweme = ((BaseFlowFeed) it.next()).getAweme();
            if (aweme != null) {
                str = aweme.aid;
            } else {
                str = null;
            }
            arrayList.add(str);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : awemeIdListBeforeFilter) {
            if (!arrayList.contains(obj)) {
                arrayList2.add(obj);
            }
        }
        C1023330ccy.LJIIL = size;
        List<String> list = C1023330ccy.LJIILIIL;
        ((ArrayList) list).addAll(arrayList2);
        C1023330ccy.LJIILJJIL.put("ids_filtered_by_already_read", CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("alreadyReadCount = ");
        sb.append(size);
        C700290RSe.LIZ(StringBuilderCache.release(sb), "updateValidFilterCount");
        C1024450cem.LIZ(size);
    }

    public static void LIZJ(FamiliarFeedList familiarFeedList, FamiliarFeedList familiarFeedList2) {
        Integer size;
        List<FamiliarFeed> items;
        BaseFlowFeed baseFlowFeed;
        List<FamiliarFeed> items2;
        String str;
        if (familiarFeedList2 != null && (size = familiarFeedList2.size()) != null && size.intValue() == 1 && (items = familiarFeedList2.getItems()) != null && (baseFlowFeed = (BaseFlowFeed) CollectionsKt___CollectionsKt.firstOrNull((List) items)) != null) {
            Set<String> set = C1024040ce7.LIZ;
            Aweme aweme = baseFlowFeed.getAweme();
            if (aweme != null && aweme.isFromFamiliarCache() == 2 && familiarFeedList != null && (items2 = familiarFeedList.getItems()) != null) {
                if ((items2 instanceof Collection) && items2.isEmpty()) {
                    return;
                }
                for (BaseFlowFeed baseFlowFeed2 : items2) {
                    if (baseFlowFeed2.getFeedType() == baseFlowFeed.getFeedType()) {
                        FamiliarFeedModelUtils familiarFeedModelUtils = FamiliarFeedModelUtils.INSTANCE;
                        Aweme aweme2 = baseFlowFeed2.getAweme();
                        Aweme aweme3 = baseFlowFeed.getAweme();
                        List<FamiliarFeed> items3 = familiarFeedList2.getItems();
                        familiarFeedModelUtils.getClass();
                        if (FamiliarFeedModelUtils.LJIIIIZZ(aweme2, aweme3, items3)) {
                            Aweme aweme4 = baseFlowFeed.getAweme();
                            if (aweme4 == null || (str = aweme4.aid) == null) {
                                str = "";
                            }
                            C1023330ccy.LIZLLL(str);
                            return;
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.ArrayList] */
    public static void LIZLLL(FamiliarFeedList familiarFeedList, List awemeIdListBeforeFilter) {
        int size;
        ?? EmptyList;
        List<FamiliarFeed> items;
        String str;
        List<FamiliarFeed> items2;
        Intrinsics.checkNotNullParameter(awemeIdListBeforeFilter, "awemeIdListBeforeFilter");
        int size2 = awemeIdListBeforeFilter.size();
        if (familiarFeedList != null && (items2 = familiarFeedList.getItems()) != null) {
            size = items2.size();
        } else {
            size = 0;
        }
        int i = size2 - size;
        if (familiarFeedList != null && (items = familiarFeedList.getItems()) != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10));
            Iterator it = items.iterator();
            while (it.hasNext()) {
                Aweme aweme = ((BaseFlowFeed) it.next()).getAweme();
                if (aweme != null) {
                    str = aweme.aid;
                } else {
                    str = null;
                }
                EmptyList.add(str);
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : awemeIdListBeforeFilter) {
            if (!EmptyList.contains(obj)) {
                arrayList.add(obj);
            }
        }
        C1023330ccy.LIZJ = i;
        List<String> list = C1023330ccy.LIZLLL;
        ((ArrayList) list).addAll(arrayList);
        C1023330ccy.LJIILJJIL.put("ids_filtered_by_legality", CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        if (C1024450cem.LIZ) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deduplicateCount = ");
        sb.append(i);
        C700290RSe.LIZ(StringBuilderCache.release(sb), "updatePrivacyMobCount");
        C1024450cem.LIZ(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.ArrayList] */
    public static void LJ(FamiliarFeedList familiarFeedList, List awemeIdListBeforeFilter) {
        int size;
        ?? EmptyList;
        List<FamiliarFeed> items;
        String str;
        List<FamiliarFeed> items2;
        Intrinsics.checkNotNullParameter(awemeIdListBeforeFilter, "awemeIdListBeforeFilter");
        int size2 = awemeIdListBeforeFilter.size();
        if (familiarFeedList != null && (items2 = familiarFeedList.getItems()) != null) {
            size = items2.size();
        } else {
            size = 0;
        }
        int i = size2 - size;
        if (familiarFeedList != null && (items = familiarFeedList.getItems()) != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10));
            Iterator it = items.iterator();
            while (it.hasNext()) {
                Aweme aweme = ((BaseFlowFeed) it.next()).getAweme();
                if (aweme != null) {
                    str = aweme.aid;
                } else {
                    str = null;
                }
                EmptyList.add(str);
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : awemeIdListBeforeFilter) {
            if (!EmptyList.contains(obj)) {
                arrayList.add(obj);
            }
        }
        C1023330ccy.LJI = i;
        List<String> list = C1023330ccy.LJII;
        ((ArrayList) list).addAll(arrayList);
        C1023330ccy.LJIILJJIL.put("ids_filtered_by_personalize", CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        if (C1024450cem.LIZ) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deduplicateCount = ");
        sb.append(i);
        C700290RSe.LIZ(StringBuilderCache.release(sb), "updateUnfollowMobCount");
        C1024450cem.LIZ(i);
    }

    public static void LJFF(List awemeIdListBeforeFilter, List tempDataList) {
        String str;
        Intrinsics.checkNotNullParameter(awemeIdListBeforeFilter, "awemeIdListBeforeFilter");
        Intrinsics.checkNotNullParameter(tempDataList, "tempDataList");
        int size = ((ArrayList) awemeIdListBeforeFilter).size() - tempDataList.size();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(tempDataList, 10));
        Iterator it = tempDataList.iterator();
        while (it.hasNext()) {
            Aweme aweme = ((BaseFlowFeed) it.next()).getAweme();
            if (aweme != null) {
                str = aweme.aid;
            } else {
                str = null;
            }
            arrayList.add(str);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : awemeIdListBeforeFilter) {
            if (!arrayList.contains(obj)) {
                arrayList2.add(obj);
            }
        }
        C1023330ccy.LJIIIIZZ = size;
        List<String> list = C1023330ccy.LJIIIZ;
        ((ArrayList) list).addAll(arrayList2);
        C1023330ccy.LJIILJJIL.put("ids_filtered_by_type_valid", CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        if (C1024450cem.LIZ) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("validFiltered = ");
        sb.append(size);
        C700290RSe.LIZ(StringBuilderCache.release(sb), "updateValidFilterCount");
        C1024450cem.LIZ(size);
    }
}
