package com.ss.android.ugc.aweme.closefriends.colorring;

import X.C1406150maQ;
import X.C1760210vnU;
import X.C1788930wXo;
import X.C1788940wXp;
import X.C1788990wXu;
import X.C1789000wXv;
import X.C1853140yDN;
import X.C1853430yDq;
import X.C1853440yDr;
import X.C1853450yDs;
import X.C194921117s;
import X.C205160159n;
import X.C784970Uk0;
import X.C967290bAa;
import X.C967300bAb;
import X.InterfaceC1406230maY;
import X.InterfaceC1759500vmL;
import X.InterfaceC1788980wXt;
import X.InterfaceC1789650wYy;
import X.InterfaceC1853100yDJ;
import android.text.TextUtils;
import android.view.ViewStub;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentReachTrackMonitor;
import com.ss.android.ugc.aweme.closefriends.service.IColorRingService;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.SocialLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class ColorRingServiceImpl implements IColorRingService {
    public static volatile ColorRingServiceImpl LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(101));

    public static ColorRingServiceImpl LJIJ() {
        if (LIZIZ == null) {
            synchronized (ColorRingServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ColorRingServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IColorRingService
    public final void LJIIJJI() {
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IColorRingService
    public final String LJIIZILJ() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IColorRingService
    public final InterfaceC1406230maY getMobService() {
        return new InterfaceC1406230maY() { // from class: X.15vA
            @Override // X.InterfaceC1406230maY
            public final String getCircleType(String uid) {
                Intrinsics.checkNotNullParameter(uid, "uid");
                if (C1853500yDx.LIZIZ.LIZ(uid) != 1) {
                    return "unread";
                }
                return "read";
            }

            @Override // X.InterfaceC1406230maY
            public final String LIZIZ(String uid) {
                Intrinsics.checkNotNullParameter(uid, "uid");
                C1853500yDx c1853500yDx = C1853500yDx.LIZIZ;
                int iLIZ = c1853500yDx.LIZ(uid);
                C1760210vnU c1760210vnULJIILIIL = c1853500yDx.LJIILIIL(uid);
                if (iLIZ == 2) {
                    if (c1760210vnULJIILIIL != null) {
                        if (c1760210vnULJIILIIL.LIZLLL == 2) {
                            return "unread_only_show_friend";
                        }
                    } else {
                        return "blank";
                    }
                } else if (iLIZ == 2) {
                    if (c1760210vnULJIILIIL == null) {
                        return "blank";
                    }
                } else {
                    if (iLIZ == 1) {
                        return "read";
                    }
                    return "blank";
                }
                if (c1760210vnULJIILIIL.LIZLLL == 1) {
                    return "unread_only_show_close_friend";
                }
                return "blank";
            }

            @Override // X.InterfaceC1406230maY
            public final String LJIIJ(String uid) {
                Intrinsics.checkNotNullParameter(uid, "uid");
                C1760210vnU c1760210vnULJIILL = C1853500yDx.LIZIZ.LJIILL(uid);
                if (c1760210vnULJIILL != null) {
                    Integer num = c1760210vnULJIILL.LJI;
                    if (num != null && num.intValue() == 2) {
                        return "story";
                    }
                    if (c1760210vnULJIILL.LIZLLL == 2) {
                        return "friend_moment";
                    }
                    return "moment";
                }
                return "moment";
            }

            @Override // X.InterfaceC1406230maY
            public final Map<String, String> LIZ(String uid) {
                String strLIZIZ;
                String str;
                Integer num;
                Boolean bool;
                Intrinsics.checkNotNullParameter(uid, "uid");
                Pair[] pairArr = new Pair[5];
                C1DCZ c1dcz = C1DCZ.LIZIZ;
                pairArr[0] = TuplesKt.to("is_friend", C800110VKc.LIZIZ(c1dcz.LIZ().LIZIZ("circle", uid)));
                pairArr[1] = TuplesKt.to("is_real_relation", C800110VKc.LIZIZ(c1dcz.LIZ().LJ("circle", uid)));
                C1853500yDx c1853500yDx = C1853500yDx.LIZIZ;
                C1760210vnU c1760210vnULJIILL = c1853500yDx.LJIILL(uid);
                if (c1760210vnULJIILL != null && (bool = c1760210vnULJIILL.LJII) != null) {
                    strLIZIZ = C800110VKc.LIZIZ(bool.booleanValue());
                } else {
                    strLIZIZ = "0";
                }
                pairArr[2] = TuplesKt.to("is_stranger_story", strLIZIZ);
                C1760210vnU c1760210vnULJIILL2 = c1853500yDx.LJIILL(uid);
                if (c1760210vnULJIILL2 != null && (num = c1760210vnULJIILL2.LJFF) != null && num.intValue() == 1) {
                    str = "text";
                } else {
                    str = "";
                }
                pairArr[3] = TuplesKt.to("story_type", str);
                pairArr[4] = TuplesKt.to("close_friends_relation_tag", C1402410mUO.LIZ(uid));
                return MapsKt__MapsKt.mapOf(pairArr);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IColorRingService
    public final PublishCallback LJI() {
        return new StoryColorRingPublishCallback();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IColorRingService
    public final List<C1788930wXo> LJIILLIIL() {
        return LJIJI().LIZJ();
    }

    public final BaseColorRingStatusManager LJIJI() {
        return (BaseColorRingStatusManager) this.LIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IColorRingService
    public final boolean LJIIIIZZ() {
        if (C205160159n.LIZIZ() && C194921117s.LIZIZ.LJIIJ() && MomentService.INSTANCE.LIZJ()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IColorRingService
    public final void LIZJ(InterfaceC1788980wXt l) {
        Intrinsics.checkNotNullParameter(l, "l");
        BaseColorRingStatusManager baseColorRingStatusManagerLJIJI = LJIJI();
        baseColorRingStatusManagerLJIJI.getClass();
        ((CopyOnWriteArrayList) baseColorRingStatusManagerLJIJI.LIZIZ).remove(l);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IColorRingService
    public final void LJIILJJIL(InterfaceC1788980wXt l) {
        Intrinsics.checkNotNullParameter(l, "l");
        BaseColorRingStatusManager baseColorRingStatusManagerLJIJI = LJIJI();
        baseColorRingStatusManagerLJIJI.getClass();
        if (!((CopyOnWriteArrayList) baseColorRingStatusManagerLJIJI.LIZIZ).contains(l)) {
            ((CopyOnWriteArrayList) baseColorRingStatusManagerLJIJI.LIZIZ).add(l);
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IColorRingService
    public final int LIZ(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (TextUtils.equals(AccountProxyService.userService().getCurUserId(), uid)) {
            return LJIJI().LJI();
        }
        return LJIJI().LJFF(uid);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IColorRingService
    public final boolean LJFF(String str) {
        if (str == null) {
            return false;
        }
        BaseColorRingStatusManager baseColorRingStatusManagerLJIJI = LJIJI();
        baseColorRingStatusManagerLJIJI.getClass();
        C1406150maQ c1406150maQ = baseColorRingStatusManagerLJIJI.LIZJ;
        c1406150maQ.getClass();
        if (!C1406150maQ.LIZJ()) {
            return false;
        }
        List<C1760210vnU> listLIZIZ = c1406150maQ.LIZIZ();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
        Iterator<T> it = listLIZIZ.iterator();
        while (it.hasNext()) {
            arrayList.add(((C1760210vnU) it.next()).LIZ);
        }
        return arrayList.contains(str);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IColorRingService
    public final void LJII(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        BaseColorRingStatusManager baseColorRingStatusManagerLJIJI = LJIJI();
        baseColorRingStatusManagerLJIJI.getClass();
        baseColorRingStatusManagerLJIJI.LIZJ.LIZ(aid);
        String curUserId = AccountProxyService.userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        baseColorRingStatusManagerLJIJI.LJIIIIZZ(curUserId, aid);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IColorRingService
    public final C1760210vnU LJIILIIL(String uid) {
        List<C1760210vnU> listEmptyList;
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(uid, "uid");
        BaseColorRingStatusManager baseColorRingStatusManagerLJIJI = LJIJI();
        baseColorRingStatusManagerLJIJI.getClass();
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getFirstUnreadItemVisibleScope, uid = ");
        sb.append(uid);
        socialLog.LIZLLL("ColorRingStatusManager", StringBuilderCache.release(sb));
        C1788930wXo c1788930wXoLIZLLL = baseColorRingStatusManagerLJIJI.LIZLLL(uid);
        if (c1788930wXoLIZLLL == null || (listEmptyList = c1788930wXoLIZLLL.LIZIZ) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        List listLIZ = C1788940wXp.LIZ(listEmptyList, baseColorRingStatusManagerLJIJI.LIZJ.LIZIZ(), Intrinsics.areEqual(uid, AccountProxyService.userService().getCurUserId()));
        Iterator it = listLIZ.iterator();
        while (true) {
            obj = null;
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
        if (c1760210vnU == null) {
            Iterator it2 = listLIZ.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (((C1760210vnU) next2).LIZIZ) {
                    obj = next2;
                    break;
                }
            }
            return (C1760210vnU) obj;
        }
        return c1760210vnU;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IColorRingService
    public final C1760210vnU LJIILL(String uid) {
        Object next;
        Intrinsics.checkNotNullParameter(uid, "uid");
        BaseColorRingStatusManager baseColorRingStatusManagerLJIJI = LJIJI();
        baseColorRingStatusManagerLJIJI.getClass();
        C1788930wXo c1788930wXoLIZLLL = baseColorRingStatusManagerLJIJI.LIZLLL(uid);
        Object obj = null;
        if (c1788930wXoLIZLLL == null) {
            return null;
        }
        Iterator<T> it = c1788930wXoLIZLLL.LIZIZ.iterator();
        while (true) {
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
        if (c1760210vnU == null) {
            Iterator<T> it2 = c1788930wXoLIZLLL.LIZIZ.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (((C1760210vnU) next2).LIZIZ) {
                    obj = next2;
                    break;
                }
            }
            return (C1760210vnU) obj;
        }
        return c1760210vnU;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IColorRingService
    public final InterfaceC1853100yDJ LJIIL(LifecycleOwner lifecycleOwner, ColorRingScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (lifecycleOwner == null) {
            return null;
        }
        return new C1853140yDN(lifecycleOwner, scene);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IColorRingService
    public final void LIZLLL(String uid, String aid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(aid, "aid");
        LJIJI().LJIIIIZZ(uid, aid);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IColorRingService
    public final int LJIIJ(ColorRingScene scene, SkylightColorRingInfo info) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(info, "info");
        List<InterfaceC1789650wYy> list = C1853140yDN.LJFF;
        InterfaceC1789650wYy interfaceC1789650wYyLIZ = C1788990wXu.LIZ(scene);
        if (interfaceC1789650wYyLIZ != null) {
            return interfaceC1789650wYyLIZ.LIZIZ(info);
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IColorRingService
    public final void LJ(List<C967300bAb> list, C967290bAa selfPostStruct) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(selfPostStruct, "selfPostStruct");
        BaseColorRingStatusManager baseColorRingStatusManagerLJIJI = LJIJI();
        baseColorRingStatusManagerLJIJI.getClass();
        baseColorRingStatusManagerLJIJI.LJIIIZ(list);
        List<C1760210vnU> list2 = selfPostStruct.LIZLLL;
        if (list2 != null) {
            String curUserId = AccountProxyService.userService().getCurUserId();
            long jLIZ = C784970Uk0.LIZ();
            for (C1760210vnU c1760210vnU : list2) {
                if (!c1760210vnU.LIZIZ && c1760210vnU.LIZJ >= jLIZ) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                c1760210vnU.LIZIZ = z2;
            }
            ConcurrentHashMap<String, C1788930wXo> concurrentHashMap = baseColorRingStatusManagerLJIJI.LIZ;
            Intrinsics.checkNotNull(curUserId);
            concurrentHashMap.put(curUserId, new C1788930wXo(curUserId, list2, baseColorRingStatusManagerLJIJI.LIZ(list2, true)));
        } else {
            if (selfPostStruct.LIZJ < C784970Uk0.LIZ()) {
                z = true;
            } else {
                z = false;
            }
            String curUserId2 = AccountProxyService.userService().getCurUserId();
            C1788930wXo c1788930wXoLIZLLL = baseColorRingStatusManagerLJIJI.LIZLLL(curUserId2);
            if (selfPostStruct.LIZ.length() == 0) {
                ConcurrentHashMap<String, C1788930wXo> concurrentHashMap2 = baseColorRingStatusManagerLJIJI.LIZ;
                Intrinsics.checkNotNull(curUserId2);
                concurrentHashMap2.put(curUserId2, new C1788930wXo(curUserId2, CollectionsKt__CollectionsKt.emptyList(), 0));
            } else if (c1788930wXoLIZLLL != null) {
                Iterator<T> it = c1788930wXoLIZLLL.LIZIZ.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (Intrinsics.areEqual(((C1760210vnU) next).LIZ, selfPostStruct.LIZ)) {
                        if (next == null) {
                            break;
                        }
                    }
                }
                List<C1760210vnU> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) c1788930wXoLIZLLL.LIZIZ);
                mutableList.add(new C1760210vnU(selfPostStruct.LIZ, selfPostStruct.LIZJ, z, 0, null, 248));
                c1788930wXoLIZLLL.LIZIZ = mutableList;
                c1788930wXoLIZLLL.LIZJ = baseColorRingStatusManagerLJIJI.LIZ(mutableList, true);
            } else {
                List<C1760210vnU> listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C1760210vnU(selfPostStruct.LIZ, selfPostStruct.LIZJ, z, 0, null, 248));
                ConcurrentHashMap<String, C1788930wXo> concurrentHashMap3 = baseColorRingStatusManagerLJIJI.LIZ;
                Intrinsics.checkNotNull(curUserId2);
                concurrentHashMap3.put(curUserId2, new C1788930wXo(curUserId2, listListOf, baseColorRingStatusManagerLJIJI.LIZ(listListOf, true)));
            }
        }
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("trigger invokeListeners as updateFromTopRecommend return hashCode = ");
        sb.append(baseColorRingStatusManagerLJIJI.hashCode());
        socialLog.LIZLLL("ColorRingStatusManager", StringBuilderCache.release(sb));
        Map<String, C1789000wXv> map = MomentReachTrackMonitor.LIZ;
        MomentReachTrackMonitor.LIZJ("color_ring");
        baseColorRingStatusManagerLJIJI.LJ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IColorRingService
    public final void LJIIIZ(String uid, String aid) {
        List<C1760210vnU> arrayList;
        Object next;
        List<C1760210vnU> list;
        Object next2;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(aid, "aid");
        BaseColorRingStatusManager baseColorRingStatusManagerLJIJI = LJIJI();
        List<String> updateList = CollectionsKt__CollectionsJVMKt.listOf(aid);
        baseColorRingStatusManagerLJIJI.getClass();
        Intrinsics.checkNotNullParameter(updateList, "updateList");
        if (Intrinsics.areEqual(uid, AccountProxyService.userService().getCurUserId())) {
            Keva keva = C784970Uk0.LIZ;
            C784970Uk0.LIZIZ(NetworkUtils.getServerTime());
            for (String itemId : updateList) {
                C1406150maQ c1406150maQ = baseColorRingStatusManagerLJIJI.LIZJ;
                c1406150maQ.getClass();
                Intrinsics.checkNotNullParameter(itemId, "itemId");
                if (C1406150maQ.LIZJ()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("updateReadStatus itemId: ");
                    sb.append(itemId);
                    sb.append(", read");
                    StringBuilderCache.release(sb);
                    Iterator<T> it = c1406150maQ.LIZIZ().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next2 = it.next();
                            if (Intrinsics.areEqual(((C1760210vnU) next2).LIZ, itemId)) {
                                break;
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                    C1760210vnU c1760210vnU = (C1760210vnU) next2;
                    if (c1760210vnU != null) {
                        c1760210vnU.LIZIZ = true;
                        c1406150maQ.LIZJ.storeString(c1760210vnU.LIZ, GsonUtil.toJson(c1760210vnU));
                    }
                }
            }
        }
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("updateReadStatus, uid = ");
        sb2.append(uid);
        sb2.append(", itemId = ");
        sb2.append(updateList);
        sb2.append(", read = ");
        sb2.append(true);
        socialLog.LIZLLL("ColorRingStatusManager", StringBuilderCache.release(sb2));
        C1788930wXo c1788930wXoLIZLLL = baseColorRingStatusManagerLJIJI.LIZLLL(uid);
        if (c1788930wXoLIZLLL == null || (list = c1788930wXoLIZLLL.LIZIZ) == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) == null) {
            arrayList = new ArrayList<>();
        }
        for (String str : updateList) {
            Iterator<T> it2 = arrayList.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (Intrinsics.areEqual(((C1760210vnU) next).LIZ, str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1760210vnU c1760210vnU2 = (C1760210vnU) next;
            if (c1760210vnU2 != null) {
                c1760210vnU2.LIZIZ = true;
            } else if (!baseColorRingStatusManagerLJIJI.LIZLLL) {
                SocialLog socialLog2 = SocialLog.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("manual add colorRing record when list is null, item: ");
                sb3.append(str);
                sb3.append(" read: ");
                sb3.append(true);
                socialLog2.LIZLLL("ColorRingStatusManager", StringBuilderCache.release(sb3));
                arrayList.add(new C1760210vnU(str, -1L, true, 0, null, 248));
            }
        }
        baseColorRingStatusManagerLJIJI.LIZ.put(uid, new C1788930wXo(uid, arrayList, baseColorRingStatusManagerLJIJI.LIZ(arrayList, Intrinsics.areEqual(uid, AccountProxyService.userService().getCurUserId()))));
        SocialLog socialLog3 = SocialLog.LIZ;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("trigger invokeListeners as updateReadStatus return hashCode = ");
        sb4.append(baseColorRingStatusManagerLJIJI.hashCode());
        socialLog3.LIZLLL("ColorRingStatusManager", StringBuilderCache.release(sb4));
        baseColorRingStatusManagerLJIJI.LJ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IColorRingService
    public final InterfaceC1759500vmL LIZIZ(ViewStub viewStub, boolean z, int i, boolean z2) {
        if (z2) {
            return new C1853440yDr(viewStub, i);
        }
        if (z) {
            return new C1853450yDs(viewStub, i);
        }
        return new C1853430yDq(viewStub, i);
    }
}
