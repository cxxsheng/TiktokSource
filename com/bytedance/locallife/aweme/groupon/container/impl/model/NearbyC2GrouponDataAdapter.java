package com.bytedance.locallife.aweme.groupon.container.impl.model;

import X.C972460bIv;
import X.C973460bKX;
import X.C973600bKl;
import X.C973690bKu;
import X.C973760bL1;
import X.C975700bO9;
import X.C976610bPc;
import X.C978060bRx;
import X.InterfaceC973820bL7;
import com.bytedance.locallife.aweme.groupon.basic.utils.NearbyExtensionUtils;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData;
import com.bytedance.locallife.aweme.groupon.container.impl.model.ditoprotocol.GrouponNode;
import com.ss.android.ugc.aweme.feed.model.Extra;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;

/* loaded from: classes17.dex */
public final class NearbyC2GrouponDataAdapter {
    public InterfaceC973820bL7 LIZ;
    public boolean LIZIZ;
    public final Map<String, List<String>> LIZJ = new LinkedHashMap();

    public static Map LIZIZ(GrouponNode grouponNode, Map map) {
        if (grouponNode.LJIIIZ == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = grouponNode.LJIIIZ;
        if (str == null) {
            str = "root";
        }
        linkedHashMap.put(str, grouponNode);
        List<String> listLJ = grouponNode.LJ();
        if (listLJ == null || listLJ.isEmpty()) {
            return linkedHashMap;
        }
        while (!listLJ.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJ) {
                GrouponNode grouponNode2 = (GrouponNode) map.get(obj);
                if (grouponNode2 != null) {
                    linkedHashMap.put(obj, grouponNode2);
                    List<String> listLJ2 = grouponNode2.LJ();
                    if (listLJ2 != null) {
                        arrayList.addAll(listLJ2);
                    }
                }
            }
            listLJ = arrayList;
        }
        return linkedHashMap;
    }

    public static void LJFF(GrouponNode grouponNode, Map map) {
        List<String> listLJ;
        String str;
        List<String> mutableList;
        List<String> listLJ2;
        String str2 = grouponNode.LJIIIZ;
        if (str2 == null) {
            return;
        }
        GrouponNode grouponNode2 = (GrouponNode) map.get(str2);
        if (grouponNode2 != null && (str = ((C973760bL1) grouponNode2.LJIIJ.getValue()).LIZ) != null) {
            GrouponNode grouponNode3 = (GrouponNode) map.get(str);
            if (grouponNode3 != null && (listLJ2 = grouponNode3.LJ()) != null) {
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLJ2);
                if (mutableList != null) {
                    mutableList.remove(str2);
                }
            } else {
                mutableList = null;
            }
            GrouponNode grouponNode4 = (GrouponNode) map.get(str);
            if (grouponNode4 != null) {
                grouponNode4.LJIIJ(mutableList);
            }
        }
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(str2);
        while (!listMutableListOf.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listMutableListOf) {
                GrouponNode grouponNode5 = (GrouponNode) map.get(obj);
                if (grouponNode5 != null && (listLJ = grouponNode5.LJ()) != null) {
                    arrayList.addAll(listLJ);
                }
                map.remove(obj);
            }
            listMutableListOf = arrayList;
        }
    }

    public final NearbyC2HomepageResponse LIZLLL(C973690bKu model, C975700bO9 params, NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        NearbyC2HomepageResponse nearbyC2HomepageResponse = new NearbyC2HomepageResponse();
        BuildersKt__BuildersKt.runBlocking$default(null, new NearbyC2GrouponDataAdapter$getHomepageResponseFromModel$1(this, nearbyC2HomepageResponse, model, params, pageType, null), 1, null);
        return nearbyC2HomepageResponse;
    }

    public static NearbyC2FeedData LIZJ(C975700bO9 c975700bO9, C973460bKX c973460bKX, List list) {
        int iIntValue;
        RefreshType refreshType;
        boolean z;
        boolean z2;
        int iIntValue2;
        String serverLatency;
        RefreshType refreshType2;
        NearbyC2HomepageInfo nearbyC2HomepageInfo;
        Integer feedStartPosition;
        C978060bRx controlInfo;
        Integer feedStartPosition2;
        NearbyExtensionUtils nearbyExtensionUtils = NearbyExtensionUtils.LIZ;
        Integer pullType = c975700bO9.LIZ.getPullType();
        int iIntValue3 = 0;
        if (pullType != null) {
            iIntValue = pullType.intValue();
        } else {
            iIntValue = 0;
        }
        nearbyExtensionUtils.getClass();
        List listLJIILL = NearbyExtensionUtils.LJIILL(iIntValue, list);
        C973600bKl c973600bKl = c975700bO9.LJFF;
        C976610bPc feedConfig = null;
        if (c973600bKl != null) {
            refreshType = c973600bKl.LIZIZ;
        } else {
            refreshType = null;
        }
        if (refreshType == RefreshType.LOAD_MORE && c975700bO9.LIZ.requestFeed()) {
            z = true;
        } else {
            z = false;
        }
        NearbyC2HomepageInfo nearbyC2HomepageInfo2 = c973460bKX.s;
        if (nearbyC2HomepageInfo2 != null && nearbyC2HomepageInfo2.getHasMore() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        Extra extra = c973460bKX.u;
        Integer pullType2 = c975700bO9.LIZ.getPullType();
        if (pullType2 != null) {
            iIntValue2 = pullType2.intValue();
        } else {
            iIntValue2 = 0;
        }
        NearbyC2HomepageInfo nearbyC2HomepageInfo3 = c973460bKX.s;
        if (nearbyC2HomepageInfo3 != null) {
            serverLatency = nearbyC2HomepageInfo3.getServerLatency();
        } else {
            serverLatency = null;
        }
        C973600bKl refreshEvent = c975700bO9.LIZ.getRefreshEvent();
        if (refreshEvent != null) {
            refreshType2 = refreshEvent.LIZIZ;
        } else {
            refreshType2 = null;
        }
        NearbyC2HomepageInfo nearbyC2HomepageInfo4 = c973460bKX.s;
        if ((nearbyC2HomepageInfo4 == null || (feedStartPosition2 = nearbyC2HomepageInfo4.getFeedStartPosition()) == null || feedStartPosition2.intValue() >= 0) && (nearbyC2HomepageInfo = c973460bKX.s) != null && (feedStartPosition = nearbyC2HomepageInfo.getFeedStartPosition()) != null) {
            iIntValue3 = feedStartPosition.intValue();
        }
        NearbyC2FeedData nearbyC2FeedData = new NearbyC2FeedData(listLJIILL, z, z2, false, extra, iIntValue2, serverLatency, false, false, refreshType2, iIntValue3, true, null, null);
        NearbyC2HomepageInfo nearbyC2HomepageInfo5 = c973460bKX.s;
        if (nearbyC2HomepageInfo5 != null) {
            controlInfo = nearbyC2HomepageInfo5.getControlInfo();
        } else {
            controlInfo = null;
        }
        nearbyC2FeedData.setFeedControlInfo(controlInfo);
        NearbyC2HomepageInfo nearbyC2HomepageInfo6 = c973460bKX.s;
        if (nearbyC2HomepageInfo6 != null) {
            feedConfig = nearbyC2HomepageInfo6.getFeedConfig();
        }
        nearbyC2FeedData.setFeedConfig(feedConfig);
        return nearbyC2FeedData;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:206:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0034  */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0bL0] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.HashMap, java.util.LinkedHashMap] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(X.C973690bKu r27, X.C973690bKu r28, X.InterfaceC973820bL7 r29) {
        /*
            Method dump skipped, instructions count: 1024
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2GrouponDataAdapter.LJ(X.0bKu, X.0bKu, X.0bL7):void");
    }

    public final void LIZ(C973690bKu model, C975700bO9 params, NearbyPageType pageType, C973460bKX struct, C972460bIv c972460bIv) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(struct, "struct");
        BuildersKt__BuildersKt.runBlocking$default(null, new NearbyC2GrouponDataAdapter$buildHomepageStructFromModel$1(c972460bIv, this, struct, model, params, pageType, null), 1, null);
    }
}
