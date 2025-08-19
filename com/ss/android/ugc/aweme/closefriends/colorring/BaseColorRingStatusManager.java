package com.ss.android.ugc.aweme.closefriends.colorring;

import X.C1406150maQ;
import X.C1760190vnS;
import X.C1760210vnU;
import X.C1788930wXo;
import X.C1788940wXp;
import X.C784970Uk0;
import X.InterfaceC1788980wXt;
import Y.AComparatorS62S0000000_8;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.SocialLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes30.dex */
public abstract class BaseColorRingStatusManager {
    public final ConcurrentHashMap<String, C1788930wXo> LIZ = new ConcurrentHashMap<>();
    public final List<InterfaceC1788980wXt> LIZIZ = new CopyOnWriteArrayList();
    public final C1406150maQ LIZJ = new C1406150maQ();
    public boolean LIZLLL;

    public void LJ() {
        Iterator<InterfaceC1788980wXt> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onChanged();
        }
    }

    public final List<C1788930wXo> LIZJ() {
        ConcurrentHashMap<String, C1788930wXo> concurrentHashMap = this.LIZ;
        ArrayList arrayList = new ArrayList(concurrentHashMap.size());
        Iterator<Map.Entry<String, C1788930wXo>> it = concurrentHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getValue());
        }
        return arrayList;
    }

    public final int LJI() {
        List<C1760210vnU> arrayList;
        C1788930wXo c1788930wXo = this.LIZ.get(AccountProxyService.userService().getCurUserId());
        if (c1788930wXo == null || (arrayList = c1788930wXo.LIZIZ) == null) {
            arrayList = new ArrayList<>();
        }
        return LIZ(arrayList, true);
    }

    public final int LJFF(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("queryColorRingStatus, uid = ");
        sb.append(uid);
        socialLog.LIZLLL("ColorRingStatusManager", StringBuilderCache.release(sb));
        C1788930wXo c1788930wXoLIZLLL = LIZLLL(uid);
        if (c1788930wXoLIZLLL != null) {
            return c1788930wXoLIZLLL.LIZJ;
        }
        return 0;
    }

    public final C1788930wXo LIZLLL(String str) {
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getUserPostMap, uid = ");
        sb.append(str);
        socialLog.LIZLLL("ColorRingStatusManager", StringBuilderCache.release(sb));
        if (str != null && !StringsKt__StringsKt.isBlank(str) && !Intrinsics.areEqual(str, "0")) {
            return this.LIZ.get(str);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getUserPostMap, uid is ");
        sb2.append(str);
        EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb2));
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x020b, code lost:
    
        r6.add(0, new X.C1760210vnU(r0.LIZJ, -1, true, 0, null, 248));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJIIIZ(java.util.List<X.C967300bAb> r26) {
        /*
            Method dump skipped, instructions count: 822
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.closefriends.colorring.BaseColorRingStatusManager.LJIIIZ(java.util.List):void");
    }

    public static void LJII(int i, int i2) {
        int i3;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("skylight_status", i2);
        eventMapBuilderNewBuilder.appendParam("local_status", i);
        if (i == i2) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_same", i3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("moment_color_ring_diff", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.colorring.BaseColorRingStatusManager", "com.ss.android.ugc.aweme.closefriends.colorring.BaseColorRingStatusManager", "reportStatusDiff", "(II)V", "0");
    }

    public final int LIZ(List<C1760210vnU> items, boolean z) {
        int i;
        Long lValueOf;
        Object next;
        String str;
        Intrinsics.checkNotNullParameter(items, "items");
        List listLIZ = C1788940wXp.LIZ(items, this.LIZJ.LIZIZ(), z);
        Iterator it = listLIZ.iterator();
        while (true) {
            i = 1;
            lValueOf = null;
            if (it.hasNext()) {
                next = it.next();
                if (!((C1760210vnU) next).LIZIZ) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1760210vnU c1760210vnU = (C1760210vnU) next;
        if (listLIZ.isEmpty()) {
            i = 0;
        } else if (c1760210vnU != null) {
            if (z) {
                Iterator it2 = listLIZ.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next2 = it2.next();
                    C1760210vnU c1760210vnU2 = (C1760210vnU) next2;
                    if (!c1760210vnU2.LIZIZ && c1760210vnU2.LIZJ > C784970Uk0.LIZ()) {
                        if (next2 != null) {
                        }
                    }
                }
                i = 2;
            } else {
                i = 2;
            }
        }
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("calcShowStatus isSelf = ");
        sb.append(z);
        sb.append(", id = ");
        if (c1760210vnU != null) {
            str = c1760210vnU.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", createTime = ");
        if (c1760210vnU != null) {
            lValueOf = Long.valueOf(c1760210vnU.LIZJ);
        }
        sb.append(lValueOf);
        sb.append(", recentReadTime = ");
        sb.append(C784970Uk0.LIZ());
        sb.append(", resultStatus = ");
        sb.append(i);
        socialLog.LIZLLL("ColorRingStatusManager", StringBuilderCache.release(sb));
        return i;
    }

    public final int LIZIZ(List<C1760190vnS> list, boolean z) {
        Long lValueOf;
        Object next;
        String strLIZLLL;
        List<C1760190vnS> items = list;
        Intrinsics.checkNotNullParameter(items, "items");
        List<C1760210vnU> drafts = this.LIZJ.LIZIZ();
        Intrinsics.checkNotNullParameter(drafts, "drafts");
        if (z) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(drafts, 10));
            for (C1760210vnU c1760210vnU : drafts) {
                arrayList2.add(new C1760190vnS(c1760210vnU.LIZ, c1760210vnU.LIZJ, c1760210vnU.LIZIZ, 0, null, null, null, null));
            }
            arrayList.addAll(arrayList2);
            arrayList.addAll(items);
            items = CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS62S0000000_8(4));
        }
        Iterator<T> it = items.iterator();
        while (true) {
            lValueOf = null;
            if (it.hasNext()) {
                next = it.next();
                if (!((C1760190vnS) next).LJ()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1760190vnS c1760190vnS = (C1760190vnS) next;
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("calcShowStatusByItems isSelf = ");
        sb.append(z);
        sb.append(", id = ");
        if (c1760190vnS != null) {
            strLIZLLL = c1760190vnS.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        sb.append(strLIZLLL);
        sb.append(", createTime = ");
        if (c1760190vnS != null) {
            lValueOf = Long.valueOf(c1760190vnS.LIZJ());
        }
        sb.append(lValueOf);
        sb.append(", recentReadTime = ");
        sb.append(C784970Uk0.LIZ());
        socialLog.LIZLLL("ColorRingStatusManager", StringBuilderCache.release(sb));
        if (items.isEmpty()) {
            return 0;
        }
        if (c1760190vnS == null) {
            return 1;
        }
        if (z) {
            for (Object obj : items) {
                C1760190vnS c1760190vnS2 = (C1760190vnS) obj;
                if (!c1760190vnS2.LJ() && c1760190vnS2.LIZJ() > C784970Uk0.LIZ()) {
                    if (obj == null) {
                        return 1;
                    }
                    return 2;
                }
            }
            return 1;
        }
        return 2;
    }

    public final void LJIIIIZZ(String uid, String aid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(aid, "aid");
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateAuthorDelete, uid = ");
        sb.append(uid);
        sb.append(", aid = ");
        sb.append(aid);
        socialLog.LIZLLL("ColorRingStatusManager", StringBuilderCache.release(sb));
        C1788930wXo c1788930wXoLIZLLL = LIZLLL(uid);
        if (c1788930wXoLIZLLL != null) {
            List<C1760210vnU> list = c1788930wXoLIZLLL.LIZIZ;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!Intrinsics.areEqual(((C1760210vnU) obj).LIZ, aid)) {
                    arrayList.add(obj);
                }
            }
            c1788930wXoLIZLLL.LIZIZ = arrayList;
            c1788930wXoLIZLLL.LIZJ = LIZ(arrayList, Intrinsics.areEqual(uid, AccountProxyService.userService().getCurUserId()));
        }
        SocialLog socialLog2 = SocialLog.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("trigger invokeListeners as updateAuthorDelete return hashCode = ");
        sb2.append(hashCode());
        socialLog2.LIZLLL("ColorRingStatusManager", StringBuilderCache.release(sb2));
        LJ();
    }
}
