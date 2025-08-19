package com.ss.android.ugc.aweme.feed.utils;

import Y.AComparatorS58S0000000_4;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.CoCreatorStruct;
import com.ss.ugc.aweme.CooperationInfoStruct;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public final class CoCreatorUtils {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LJFF(Aweme aweme) {
        CooperationInfoStruct cooperationInfoStruct;
        if (aweme != null && (cooperationInfoStruct = aweme.cooperationInfo) != null && cooperationInfoStruct.coCreators != null) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final List<CoCreatorStruct> LIZJ(Aweme aweme) {
        CooperationInfoStruct cooperationInfoStruct;
        List<CoCreatorStruct> list;
        if (aweme != null && (cooperationInfoStruct = aweme.cooperationInfo) != null && (list = cooperationInfoStruct.coCreators) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((CoCreatorStruct) obj).inviteStatus == 1) {
                    arrayList.add(obj);
                }
            }
            List<CoCreatorStruct> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS58S0000000_4(3));
            if (listSortedWith != null) {
                return listSortedWith;
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @JvmStatic
    public static final boolean LJ(Aweme aweme) {
        CooperationInfoStruct cooperationInfoStruct;
        List<CoCreatorStruct> list;
        if (aweme != null && (cooperationInfoStruct = aweme.cooperationInfo) != null && (list = cooperationInfoStruct.coCreators) != null && (!(list instanceof Collection) || !list.isEmpty())) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((CoCreatorStruct) it.next()).inviteStatus == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @JvmStatic
    public static final int LJI(Aweme aweme) {
        CooperationInfoStruct cooperationInfoStruct;
        String str;
        CooperationInfoStruct cooperationInfoStruct2 = null;
        if (aweme != null) {
            cooperationInfoStruct2 = aweme.cooperationInfo;
        }
        int iOptInt = -1;
        if (cooperationInfoStruct2 != null && (cooperationInfoStruct = aweme.cooperationInfo) != null && (str = cooperationInfoStruct.extra) != null) {
            try {
                iOptInt = new JSONObject(str).optInt("is_cooperation", -1);
                return iOptInt;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ut.coc4", "iscoc", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return iOptInt;
    }

    @JvmStatic
    public static final Map<String, String> LIZ(Aweme aweme) {
        int iLJI = LJI(aweme);
        if (iLJI == -1) {
            return MapsKt__MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("is_co_publish", String.valueOf(iLJI));
        if (iLJI == 1) {
            List<CoCreatorStruct> listLIZJ = LIZJ(aweme);
            if (!listLIZJ.isEmpty()) {
                linkedHashMap.put("co_publish_author_list", CollectionsKt___CollectionsKt.joinToString$default(listLIZJ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS356S0000000_4.get$arr$(321), 30, null));
            }
        }
        return linkedHashMap;
    }

    @JvmStatic
    public static final Map<String, String> LIZIZ(Aweme aweme) {
        CooperationInfoStruct cooperationInfoStruct;
        List<CoCreatorStruct> list;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!LJ(aweme)) {
            linkedHashMap.put("is_co_publish", "0");
            return linkedHashMap;
        }
        linkedHashMap.put("is_co_publish", ProfileManager.VERSION);
        if (aweme != null && (cooperationInfoStruct = aweme.cooperationInfo) != null && (list = cooperationInfoStruct.coCreators) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((CoCreatorStruct) obj).inviteStatus == 1) {
                    arrayList.add(obj);
                }
            }
            linkedHashMap.put("co_publish_author_list", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS356S0000000_4.get$arr$(322), 30, null));
        }
        linkedHashMap.put("co_publish_enter_method", UGCMonitor.TYPE_VIDEO);
        return linkedHashMap;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x003b, code lost:
    
        if (r0 == 0) goto L23;
     */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int LIZLLL(com.ss.android.ugc.aweme.feed.model.Aweme r6) {
        /*
            r5 = 0
            if (r6 == 0) goto L3d
            com.ss.ugc.aweme.CooperationInfoStruct r0 = r6.cooperationInfo
            if (r0 == 0) goto L35
            long r1 = r0.acceptedNums
            int r0 = (int) r1
        La:
            r4 = 1
            if (r0 != 0) goto L3e
            if (r6 == 0) goto L3d
            com.ss.ugc.aweme.CooperationInfoStruct r0 = r6.cooperationInfo
            if (r0 == 0) goto L3d
            java.util.List<com.ss.ugc.aweme.CoCreatorStruct> r0 = r0.coCreators
            if (r0 == 0) goto L3d
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r0.iterator()
        L20:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L37
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.ugc.aweme.CoCreatorStruct r0 = (com.ss.ugc.aweme.CoCreatorStruct) r0
            int r0 = r0.inviteStatus
            if (r0 != r4) goto L20
            r3.add(r1)
            goto L20
        L35:
            r0 = 0
            goto La
        L37:
            int r0 = r3.size()
            if (r0 != 0) goto L3e
        L3d:
            return r5
        L3e:
            int r5 = r0 + 1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils.LIZLLL(com.ss.android.ugc.aweme.feed.model.Aweme):int");
    }
}
