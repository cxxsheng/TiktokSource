package com.ss.android.ugc.aweme.notice;

import O.O;
import X.AbstractC1861480yQp;
import X.AbstractC1863140yTV;
import X.AbstractC1867550yac;
import X.C157A;
import X.C157R;
import X.C157S;
import X.C158S;
import X.C1750190vXK;
import X.C1867430yaQ;
import X.C1867440yaR;
import X.C20460614v3;
import X.C205099157e;
import X.C205105157k;
import X.C205115157u;
import X.C968820bD3;
import X.InterfaceC1277040jEB;
import X.InterfaceC205119157y;
import Y.AObjectS519S0100000_41;
import android.os.Message;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.experiment.AwemenoticeDecoupleExp;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.message.redPoint.MessageTabDotIMBizManager;
import com.ss.android.ugc.aweme.message.redPoint.NoticeRedPointProcessor;
import com.ss.android.ugc.aweme.message.redPoint.RedPointManager;
import com.ss.android.ugc.aweme.notice.api.count.NoticeCountService;
import com.ss.android.ugc.aweme.notification.bridgeservice.DouYinNoticeBridgeService;
import com.ss.android.ugc.aweme.notification.bridgeservice.INoticeBridgeService;
import com.ss.android.ugc.aweme.notification.rips.GeneralNoticeSessionInteract;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class NoticeCountServiceImpl implements NoticeCountService {
    public static volatile NoticeCountServiceImpl LIZ;

    public static NoticeCountServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (NoticeCountServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new NoticeCountServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final boolean hasNewDotNotification() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final boolean isMsgTabDowngradeExpOpen() {
        return C1867440yaR.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final void loadCountArrayFromSP() {
        RedPointManager.y.LJIJI();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final void pullUnReadNotifyCountByAppResume() {
        RedPointManager.y.LJJIFFI();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final List<Integer> getDowngradeGroupList() {
        CopyOnWriteArrayList<Integer> copyOnWriteArrayList = RedPointManager.y.l.LJFF;
        Intrinsics.checkNotNullExpressionValue(copyOnWriteArrayList, "getDowngradeGroupList(...)");
        return CollectionsKt___CollectionsKt.toList(copyOnWriteArrayList);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final Integer getUnreadCountForFirstFrame() {
        IMKevaConfig.Companion.getClass();
        return C1750190vXK.LIZ().getNotificationTabUnreadCount();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final int getUnreadOnShow() {
        return RedPointManager.y.l.LJI.get();
    }

    public static NoticeCountService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(NoticeCountService.class, false);
        if (serviceFromMap != null) {
            return (NoticeCountService) serviceFromMap;
        }
        return LIZ();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final void cleanNoticeUnreadRedDot() {
        C158S.b.dispatchAction(9).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: X.05h7
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                C20461814vF c20461814vF = (C20461814vF) obj;
                if (c20461814vF != null) {
                    IMModuleTag iMModuleTag = IMModuleTag.UNREAD;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("noticeActionDispatchResponse code is ");
                    sb.append(c20461814vF.LIZJ());
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    return;
                }
                IMLog2.LJIIJ(IMModuleTag.UNREAD, "noticeActionDispatchResponse = null", null);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final C968820bD3 getDuoshanDiscoveryTabInfoStruct() {
        C157S c157sLIZIZ = RedPointManager.y.l.LIZIZ(501);
        if (c157sLIZIZ == null) {
            return null;
        }
        return c157sLIZIZ.LJIIIZ;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final Set<String> getNewMomentReducedAwemeIds() {
        ConcurrentHashSet concurrentHashSetLIZIZ;
        C157S c157sLIZIZ = RedPointManager.y.l.LIZIZ(53);
        if (c157sLIZIZ == null || (concurrentHashSetLIZIZ = c157sLIZIZ.LIZIZ()) == null) {
            return SetsKt__SetsKt.emptySet();
        }
        return concurrentHashSetLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final InterfaceC1277040jEB getOvRedPointManager() {
        INoticeBridgeService douYinNoticeBridgeService;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INoticeBridgeService.class, false);
        if (serviceFromMap != null) {
            douYinNoticeBridgeService = (INoticeBridgeService) serviceFromMap;
        } else {
            douYinNoticeBridgeService = new DouYinNoticeBridgeService();
        }
        return douYinNoticeBridgeService.getOvRedPointManager();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final boolean needShowFriendTabNotification() {
        if (PlatformAbility.LIZIZ.getSecurityCompliance().isTeenModeON()) {
            return C157R.LIZIZ(51);
        }
        return C157R.LIZIZ(50);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final void clearNoticeCountMessage() {
        RedPointManager redPointManager = RedPointManager.y;
        redPointManager.l.LIZJ.LIZ.clear();
        C205115157u.LIZ.clear();
        C205115157u.LIZIZ.clear();
        redPointManager.e.clear();
        redPointManager.r = 0;
        NoticeRedPointProcessor noticeRedPointProcessor = redPointManager.l;
        noticeRedPointProcessor.LIZLLL.clear();
        noticeRedPointProcessor.LJ.clear();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final Map<Integer, Integer> getImUnreadGroupAndCount() {
        NoticeRedPointProcessor noticeRedPointProcessor = RedPointManager.y.l;
        ConcurrentHashMap<Integer, Integer> concurrentHashMap = noticeRedPointProcessor.LIZLLL;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Integer, Integer> entry : concurrentHashMap.entrySet()) {
            if (noticeRedPointProcessor.LJIIJ.contains(entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final int getInteractiveNoticeUnreadCount() {
        NoticeRedPointProcessor noticeRedPointProcessor = RedPointManager.y.l;
        noticeRedPointProcessor.getClass();
        ArrayList arrayList = new ArrayList();
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getSocialNotice().LJL()) {
            arrayList.add(Integer.valueOf(platformAbility.getSocialNotice().LJJIIJZLJL()));
        }
        return noticeRedPointProcessor.LJIIL.invoke(noticeRedPointProcessor.LIZ(arrayList)).intValue();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final void notifyAppLaunched() {
        C205099157e c205099157e = C205099157e.LIZJ;
        int i = 1;
        if (c205099157e.LIZIZ) {
            AtomicInteger atomicInteger = c205099157e.LIZ;
            if (!C205099157e.LIZLLL) {
                i = 5;
            }
            atomicInteger.set(i);
            C205099157e.LIZLLL = false;
            return;
        }
        AtomicInteger atomicInteger2 = RedPointManager.y.p;
        if (!RedPointManager.z) {
            i = 5;
        }
        atomicInteger2.set(i);
        RedPointManager.z = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.HashMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, java.util.Map<java.lang.Integer, java.lang.Integer>] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.concurrent.ConcurrentHashMap<java.lang.Integer, java.lang.Integer>] */
    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final Map<Integer, Integer> getNoticeUnReadCountInUseArray() {
        ?? linkedHashMap;
        NoticeRedPointProcessor noticeRedPointProcessor = RedPointManager.y.l;
        if (noticeRedPointProcessor.LJFF.isEmpty()) {
            linkedHashMap = noticeRedPointProcessor.LIZLLL;
        } else {
            ConcurrentHashMap<Integer, Integer> concurrentHashMap = noticeRedPointProcessor.LIZLLL;
            linkedHashMap = new LinkedHashMap();
            for (Map.Entry<Integer, Integer> entry : concurrentHashMap.entrySet()) {
                if (!noticeRedPointProcessor.LJFF.contains(entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
        }
        Intrinsics.checkNotNullExpressionValue(linkedHashMap, "getNoticeUnreadCountInUseArray(...)");
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final void printAllUnreadInfo() {
        RedPointManager redPointManager = RedPointManager.y;
        redPointManager.getClass();
        HashMap map = new HashMap();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(redPointManager.r);
        sb.append("");
        map.put("unreadCount", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(redPointManager.l.LIZJ());
        sb2.append("");
        map.put("noticeRedPointProcessor.getNoticeUnReadCount()", StringBuilderCache.release(sb2));
        IMModuleTag iMModuleTag = IMModuleTag.UNREAD;
        IMLog2.LJIIJ(iMModuleTag, "RedPointManager_printAllUnreadInfo", map);
        NoticeRedPointProcessor noticeRedPointProcessor = redPointManager.l;
        noticeRedPointProcessor.getClass();
        IMLog2.LJIIJ(iMModuleTag, "NoticeRedPointProcessor_printAllUnreadInfo", MapsKt__MapsKt.mapOf(TuplesKt.to("notice底表", String.valueOf(noticeRedPointProcessor.LIZJ.LIZ)), TuplesKt.to("unreadCountInUseArray", String.valueOf(noticeRedPointProcessor.LIZLLL)), TuplesKt.to("tempUnreadCountInUseArray", String.valueOf(noticeRedPointProcessor.LJ)), TuplesKt.to("noticeConflictShowTypeMap", String.valueOf(noticeRedPointProcessor.LJIIIIZZ)), TuplesKt.to("hasReadVideoSet", String.valueOf(noticeRedPointProcessor.LIZ)), TuplesKt.to("couldReduceUnreadDotCountIds", String.valueOf(noticeRedPointProcessor.LIZIZ)), TuplesKt.to("downgradeGroupList", String.valueOf(noticeRedPointProcessor.LJFF)), TuplesKt.to("totalOnShow", String.valueOf(noticeRedPointProcessor.LJI)), TuplesKt.to("fixUnreadGroupList", String.valueOf(noticeRedPointProcessor.LJIIJJI)), TuplesKt.to("imGroupList", String.valueOf(noticeRedPointProcessor.LJIIJ)), TuplesKt.to("unReadGroupType", String.valueOf(noticeRedPointProcessor.LJIIIZ))));
        IMLog2.LJIIJ(iMModuleTag, "NoticeRedPointProcessor_printAllUnreadInfo", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("noticeConfigArray", String.valueOf(noticeRedPointProcessor.LJII))));
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final boolean needShowNoticeDot(int i) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final void updateNoticeSessionRips(AbstractC1861480yQp abstractC1861480yQp) {
        C20460614v3.LJII(abstractC1861480yQp);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final boolean isFollowMainTabNoticeType(int i) {
        if (i == 42) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final boolean needShowNoticeCount(int i) {
        return RedPointManager.y.LJIJJLI(i);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final void setIsOnNotificationTab(boolean z) {
        RedPointManager.y.getClass();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final void updateUnreadOnShow(int i) {
        RedPointManager.y.l.LJIIJJI(i);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final int getNoticeCountByGroup(int i) {
        int iLJIIIZ = RedPointManager.y.LJIIIZ(i);
        C157A.LIZ(i, iLJIIIZ, null);
        return iLJIIIZ;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final String getNoticeCountSourceName(int i) {
        RedPointManager.y.getClass();
        String strLJIIJ = RedPointManager.LJIIJ(i);
        Intrinsics.checkNotNullExpressionValue(strLJIIJ, "getNoticeCountSourceName(...)");
        return strLJIIJ;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final int getNoticeUnReadCount(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        return C157R.LIZ(from);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final boolean isFollowTopTabNotification(int i) {
        if (i != 51 && i != 50) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final void logNoticeCount(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        IMLog2.LJIIJ(IMModuleTag.UNREAD, msg, null);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final void logNoticeList(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        IMLog2.LJIIJ(IMModuleTag.NOTICE_LIST, msg, null);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final void clearNewMomentAwemeIds(int i) {
        RedPointManager redPointManager = RedPointManager.y;
        if (i == 53) {
            C157S c157sLIZIZ = redPointManager.l.LIZIZ(i);
            if (c157sLIZIZ != null) {
                c157sLIZIZ.LJ.clear();
                c157sLIZIZ.LJFF.clear();
                return;
            }
            return;
        }
        redPointManager.getClass();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final int getFamiliarNewFriendCount(int i) {
        RedPointManager redPointManager = RedPointManager.y;
        if (i == 53) {
            C157S c157sLIZIZ = redPointManager.l.LIZIZ(i);
            if (c157sLIZIZ == null) {
                return 0;
            }
            return Math.max(0, c157sLIZIZ.LJIIIIZZ);
        }
        redPointManager.getClass();
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final C205105157k getFamiliarTabInfoStruct(int i) {
        RedPointManager redPointManager = RedPointManager.y;
        if (i == 53) {
            C157S c157sLIZIZ = redPointManager.l.LIZIZ(i);
            if (c157sLIZIZ != null) {
                return c157sLIZIZ.LJII;
            }
            return null;
        }
        redPointManager.getClass();
        return null;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final int getInteractiveShowType(int i) {
        C157S c157s = RedPointManager.y.l.LJII.get(Integer.valueOf(i));
        if (c157s != null) {
            return c157s.LIZIZ;
        }
        return 2;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final int getNoticeShowTypeByGroup(int i) {
        C157S c157s = RedPointManager.y.l.LJII.get(Integer.valueOf(i));
        if (c157s != null) {
            return c157s.LIZ;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final Set<String> getReducedAwemeIds(int i) {
        RedPointManager redPointManager = RedPointManager.y;
        if (i == 53) {
            C157S c157sLIZIZ = redPointManager.l.LIZIZ(i);
            if (c157sLIZIZ != null) {
                return c157sLIZIZ.LIZ();
            }
            return null;
        }
        redPointManager.getClass();
        return null;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final Set<String> getUnreadAwemeIds(int i) {
        RedPointManager redPointManager = RedPointManager.y;
        if (i == 53) {
            C157S c157sLIZIZ = redPointManager.l.LIZIZ(i);
            if (c157sLIZIZ != null) {
                ConcurrentHashSet concurrentHashSet = new ConcurrentHashSet();
                concurrentHashSet.addAll(c157sLIZIZ.LIZJ);
                return concurrentHashSet;
            }
            return null;
        }
        redPointManager.getClass();
        return null;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final void saveUnreadCountForFirstFrame(int i) {
        IMKevaConfig.Companion.getClass();
        C1750190vXK.LIZ().setNotificationTabUnreadCount(Integer.valueOf(i));
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final String getLastNoticeCountSource(int i) {
        String strLJIIJ;
        RedPointManager redPointManager = RedPointManager.y;
        redPointManager.getClass();
        C205099157e c205099157e = C205099157e.LIZJ;
        if (c205099157e.LIZIZ) {
            strLJIIJ = RedPointManager.LJIIJ(c205099157e.LIZ.get());
        } else {
            strLJIIJ = RedPointManager.LJIIJ(redPointManager.p.get());
        }
        Intrinsics.checkNotNullExpressionValue(strLJIIJ, "getLastNoticeCountSource(...)");
        return strLJIIJ;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final Map<Integer, Integer> getNoticeUnReadMap(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        try {
            Map<Integer, Integer> mapLJIIJJI = RedPointManager.y.LJIIJJI(from);
            Intrinsics.checkNotNullExpressionValue(mapLJIIJJI, "getNoticeUnReadMap(...)");
            return MapsKt__MapsKt.toMap(mapLJIIJJI);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.not.NoticeCountServiceImpl", "getNoticeUnReadMap", "java/lang/Throwable", ProfileManager.VERSION);
            IMLog2.LIZJ(IMModuleTag.UNREAD, O.C("getNoticeUnReadMap error: ", th.getMessage()));
            return MapsKt__MapsKt.emptyMap();
        }
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final void initNoticeCountFromCombine(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        RedPointManager redPointManager = RedPointManager.y;
        redPointManager.getClass();
        if (PlatformAbility.LIZIZ.getPerfOpt().LJIIJ()) {
            IMLog2.LJIIJ(IMModuleTag.UNREAD, "RedPointManager_initNoticeCountFromCombine later will handleMsg by request_combine result", null);
            redPointManager.LJI().sendMessage(msg);
        } else {
            redPointManager.handleMsg(msg);
            msg.recycle();
        }
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final void updateDowngradeGroupList(List<Integer> newList) {
        Intrinsics.checkNotNullParameter(newList, "newList");
        RedPointManager redPointManager = RedPointManager.y;
        NoticeRedPointProcessor noticeRedPointProcessor = redPointManager.l;
        noticeRedPointProcessor.getClass();
        if (!Intrinsics.areEqual(newList, noticeRedPointProcessor.LJFF)) {
            noticeRedPointProcessor.LJFF.clear();
            noticeRedPointProcessor.LJFF.addAll(newList);
            List<Integer> newList2 = CollectionsKt___CollectionsKt.toList(noticeRedPointProcessor.LJFF);
            Intrinsics.checkNotNullParameter(newList2, "newList");
            IMKevaConfig.Companion.getClass();
            C1750190vXK.LIZ().setNotificationTabDowngradeList(newList2);
            redPointManager.LIZIZ("RedPointManager#updateDowngradeGroupList");
        }
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final int getDemoteCountInfo(int... groups) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(groups, "groups");
        RedPointManager redPointManager = RedPointManager.y;
        redPointManager.getClass();
        if (AwemenoticeDecoupleExp.LIZ()) {
            z = redPointManager.n.LIZJ;
        } else {
            z = redPointManager.o;
        }
        if (!z) {
            return -1;
        }
        if (groups.length == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            Collection<Integer> collectionValues = C205115157u.LIZIZ.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (iIntValue == 1 || iIntValue == 2) {
                    return 1;
                }
            }
            return 0;
        }
        ConcurrentHashMap<Integer, Integer> concurrentHashMap = C205115157u.LIZIZ;
        Integer num = concurrentHashMap.get(Integer.valueOf(groups[0]));
        if (num == null || num.intValue() != 1) {
            Integer num2 = concurrentHashMap.get(Integer.valueOf(groups[0]));
            if (num2 != null && num2.intValue() == 2) {
                return 1;
            }
            return 0;
        }
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final int getNoticeCountByGroupArray(int[] groups) {
        Intrinsics.checkNotNullParameter(groups, "groups");
        RedPointManager redPointManager = RedPointManager.y;
        redPointManager.getClass();
        int iLJIIIZ = 0;
        for (int i : groups) {
            iLJIIIZ += redPointManager.LJIIIZ(i);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Get Notice Count ByGroupArray(");
        sb.append(ArraysKt___ArraysKt.joinToString$default(groups, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
        sb.append(",sum=");
        sb.append(iLJIIIZ);
        sb.append(')');
        C157A.LIZIZ(StringBuilderCache.release(sb));
        return iLJIIIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0053  */
    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.Integer, java.lang.Integer> getNoticeUnreadMapByShowType(int r12) {
        /*
            r11 = this;
            com.ss.android.ugc.aweme.message.redPoint.RedPointManager r0 = com.ss.android.ugc.aweme.message.redPoint.RedPointManager.y
            com.ss.android.ugc.aweme.message.redPoint.NoticeRedPointProcessor r7 = r0.l
            X.0IPj r0 = r7.LIZJ
            android.util.SparseArray r6 = r0.LIZJ()
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            int r3 = r6.size()
            r10 = 0
            r2 = 0
        L15:
            r5 = 1
            if (r2 >= r3) goto L8f
            int r8 = r6.keyAt(r2)
            java.lang.Object r0 = r6.get(r8)
            java.lang.Number r0 = (java.lang.Number) r0
            int r9 = r0.intValue()
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, X.157S> r1 = r7.LJII
            java.lang.Integer r0 = java.lang.Integer.valueOf(r8)
            java.lang.Object r0 = r1.get(r0)
            X.157S r0 = (X.C157S) r0
            if (r0 == 0) goto L50
            int r0 = r0.LIZ
            if (r0 != r12) goto L50
            boolean r0 = com.ss.android.ugc.aweme.notification.sidebar.SideBarNoticeExperiment.LIZ()
            if (r0 == 0) goto L53
            X.1584 r0 = X.AnonymousClass1584.LIZ
            java.util.List r1 = X.AnonymousClass1584.LJ()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r8)
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L53
        L50:
            int r2 = r2 + 1
            goto L15
        L53:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.notice.ab.NoticeCountConflictCheckAb.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L76
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, java.lang.Integer> r1 = r7.LJIIIIZZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r8)
            java.lang.Object r0 = r1.get(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L76
            int r0 = r0.intValue()
            if (r0 == r12) goto L76
            goto L50
        L76:
            boolean r0 = com.ss.android.ugc.aweme.notice.ab.NoticeCountHideCheckAb.LIZ()
            if (r0 == 0) goto L83
            boolean r0 = com.ss.android.ugc.aweme.message.redPoint.NoticeHideManager.LIZJ(r8, r5)
            if (r0 == 0) goto L83
            goto L50
        L83:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r9)
            r4.put(r1, r0)
            goto L50
        L8f:
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r3 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.UNREAD
            r0 = 2
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            java.lang.String r1 = "showType"
            java.lang.String r0 = java.lang.String.valueOf(r12)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r2[r10] = r0
            java.lang.String r1 = java.lang.String.valueOf(r4)
            java.lang.String r0 = "result"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r2[r5] = r0
            java.util.Map r1 = kotlin.collections.MapsKt.mapOf(r2)
            java.lang.String r0 = "NoticeRedPointProcessor_getNoticeUnReadMapByShowType"
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r3, r0, r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.notice.NoticeCountServiceImpl.getNoticeUnreadMapByShowType(int):java.util.Map");
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final void registerRedPointListener(int i, InterfaceC205119157y interfaceC205119157y) {
        RedPointManager.y.d.put(i, interfaceC205119157y);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final int getUnreadSumByShowType(int i, int[] iArr) {
        NoticeRedPointProcessor noticeRedPointProcessor = RedPointManager.y.l;
        return noticeRedPointProcessor.LJFF(noticeRedPointProcessor.LIZJ.LIZJ(), i);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final Observable<NoticeResponse> markAsRead(int i, int i2) {
        Observable<NoticeResponse> observableLIZLLL = C158S.LIZLLL(i, i2);
        Intrinsics.checkNotNullExpressionValue(observableLIZLLL, "markAsRead(...)");
        return observableLIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final void observeIMDowngradeChange(LifecycleOwner lifecycleOwner, Function1<? super List<Integer>, Unit> executor) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(executor, "executor");
        MessageTabDotIMBizManager messageTabDotIMBizManager = MessageTabDotIMBizManager.LIZ;
        MessageTabDotIMBizManager.LIZIZ(lifecycleOwner, executor);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final void pullUnReadNotifyCountAuto(boolean z, int i) {
        pullUnReadNotifyCount(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.notice.NoticeCountServiceImpl.pullUnReadNotifyCountAuto.1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        }, z, i);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final void pullUnReadNotifyCountManual(boolean z, int i) {
        pullUnReadNotifyCount(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.notice.NoticeCountServiceImpl.pullUnReadNotifyCountManual.1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        }, z, i);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final void pullUnReadSocialCountAuto(boolean z, int i) {
        pullUnReadSocialCount(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.notice.NoticeCountServiceImpl.pullUnReadSocialCountAuto.1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        }, z, i);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final void unRegisterRedPointListener(int i, InterfaceC205119157y interfaceC205119157y) {
        RedPointManager redPointManager = RedPointManager.y;
        if (redPointManager.d.get(i) == interfaceC205119157y) {
            redPointManager.d.remove(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final void updateImUnreadGroupType(List<Integer> imList, boolean z) {
        Intrinsics.checkNotNullParameter(imList, "imList");
        RedPointManager redPointManager = RedPointManager.y;
        redPointManager.l.LJIIIZ(imList);
        if (z) {
            redPointManager.LIZIZ("updateImUnreadGroupType");
        }
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final void checkGeneralNoticeRealShowType(int i, int i2) {
        int i3;
        NoticeRedPointProcessor noticeRedPointProcessor = RedPointManager.y.l;
        C157S c157s = noticeRedPointProcessor.LJII.get(Integer.valueOf(i));
        boolean z = false;
        if (c157s != null) {
            i3 = c157s.LIZ;
        } else {
            i3 = 0;
        }
        IMModuleTag iMModuleTag = IMModuleTag.UNREAD;
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("group", String.valueOf(i));
        pairArr[1] = TuplesKt.to("showType", String.valueOf(i2));
        pairArr[2] = TuplesKt.to("originShowType", Integer.valueOf(i3));
        if (i3 == i2) {
            z = true;
        }
        pairArr[3] = TuplesKt.to("same", String.valueOf(z));
        IMLog2.LJIIJ(iMModuleTag, "NoticeRedPointProcessor_checkGeneralNoticeRealShowType", MapsKt__MapsKt.mapOf(pairArr));
        if (i2 != i3) {
            noticeRedPointProcessor.LJIIIIZZ.put(Integer.valueOf(i), Integer.valueOf(i2));
            return;
        }
        noticeRedPointProcessor.LJIIIIZZ.remove(Integer.valueOf(i));
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final void setCouldReduceUnreadDotCountAwemeIds(int i, Set<String> awemeIds) {
        Intrinsics.checkNotNullParameter(awemeIds, "awemeIds");
        if (AwemenoticeDecoupleExp.LIZ()) {
            PlatformAbility.LIZIZ.getSocialNotice().setCouldReduceUnreadDotCountAwemeIds(i, CollectionsKt___CollectionsKt.toMutableSet(awemeIds));
            return;
        }
        NoticeRedPointProcessor noticeRedPointProcessor = RedPointManager.y.l;
        noticeRedPointProcessor.getClass();
        if (i == 53) {
            Set set = (Set) ((LinkedHashMap) noticeRedPointProcessor.LIZIZ).get(Integer.valueOf(i));
            if (set != null && !set.isEmpty()) {
                return;
            }
            noticeRedPointProcessor.LIZIZ.put(Integer.valueOf(i), awemeIds);
            return;
        }
        noticeRedPointProcessor.LIZIZ.put(Integer.valueOf(i), awemeIds);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004a  */
    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean removeReadAwemeId(int r7, java.lang.String r8) {
        /*
            r6 = this;
            java.lang.String r0 = "awemeId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            boolean r0 = com.ss.android.ugc.aweme.experiment.AwemenoticeDecoupleExp.LIZ()
            if (r0 == 0) goto L16
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.157D r0 = r0.getSocialNotice()
            boolean r0 = r0.removeReadAwemeId(r7, r8)
            return r0
        L16:
            com.ss.android.ugc.aweme.message.redPoint.RedPointManager r5 = com.ss.android.ugc.aweme.message.redPoint.RedPointManager.y
            com.ss.android.ugc.aweme.message.redPoint.NoticeRedPointProcessor r0 = r5.l
            X.157S r2 = r0.LIZIZ(r7)
            if (r2 == 0) goto L9e
            com.ss.android.ugc.aweme.utils.ConcurrentHashSet r0 = r2.LIZLLL
            boolean r0 = r0.contains(r8)
            r3 = 53
            r4 = 1
            if (r0 == 0) goto L7d
            com.ss.android.ugc.aweme.message.redPoint.NoticeRedPointProcessor r0 = r5.l
            r0.getClass()
            if (r7 == r3) goto L4a
            java.util.Map<java.lang.Integer, java.util.Set<java.lang.String>> r1 = r0.LIZIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r0 = r1.get(r0)
            java.util.Set r0 = (java.util.Set) r0
            if (r0 == 0) goto L7d
            boolean r0 = r0.contains(r8)
            if (r0 != r4) goto L7d
            if (r7 != r3) goto L52
        L4a:
            com.ss.android.ugc.aweme.utils.ConcurrentHashSet r0 = r2.LIZLLL
            r0.remove(r8)
            r2.LIZJ(r8)
        L52:
            com.ss.android.ugc.aweme.message.redPoint.NoticeRedPointProcessor r0 = r5.l
            X.0IPj r0 = r0.LIZJ
            java.lang.Integer r1 = r0.LIZ(r7)
            if (r1 == 0) goto L7d
            int r0 = r1.intValue()
            if (r0 < 0) goto L7d
            int r3 = r1.intValue()
            int r3 = r3 - r4
            com.im.platform.PlatformAbility r2 = com.im.platform.PlatformAbility.LIZIZ
            X.157W r0 = r2.getFamiliarTab()
            java.lang.String r1 = r0.LJIILIIL()
            X.157W r0 = r2.getFamiliarTab()
            r0.LJ(r7, r3, r1)
            r5.LJJIIJZLJL(r7, r3, r4)
        L7b:
            r0 = 1
            return r0
        L7d:
            com.ss.android.ugc.aweme.utils.ConcurrentHashSet r0 = r2.LJFF
            boolean r0 = r0.contains(r8)
            if (r0 == 0) goto L88
            r2.LIZJ(r8)
        L88:
            X.0bD3 r0 = r2.LJIIIZ
            if (r0 == 0) goto La8
            long r0 = r0.LIZ()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            boolean r0 = r0.equals(r8)
            if (r0 == 0) goto La8
            r0 = 0
            r2.LJIIIZ = r0
            goto L7b
        L9e:
            com.ss.android.ugc.aweme.message.redPoint.NoticeRedPointProcessor r0 = r5.l
            r0.getClass()
            java.util.Set<java.lang.String> r0 = r0.LIZ
            r0.add(r8)
        La8:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.notice.NoticeCountServiceImpl.removeReadAwemeId(int, java.lang.String):boolean");
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final void clearUnreadCount(String from, int... groups) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(groups, "groups");
        RedPointManager redPointManager = RedPointManager.y;
        int[] iArrCopyOf = Arrays.copyOf(groups, groups.length);
        redPointManager.getClass();
        boolean z = false;
        for (final int i : iArrCopyOf) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Clear notice count(group=");
            sb.append(i);
            sb.append(')');
            C157A.LIZIZ(StringBuilderCache.release(sb));
            Task.callInBackground(new Callable() { // from class: X.157E
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    PlatformAbility.LIZIZ.getSocialNotice().LJIIIIZZ(Integer.valueOf(i));
                    return null;
                }
            });
            redPointManager.l.LIZJ.LIZ.remove(Integer.valueOf(i));
            C205115157u.LIZ.remove(Integer.valueOf(i));
            C157S c157sLIZIZ = redPointManager.l.LIZIZ(i);
            if (c157sLIZIZ != null) {
                c157sLIZIZ.LIZJ.clear();
                c157sLIZIZ.LIZLLL.clear();
                c157sLIZIZ.LJ.clear();
                c157sLIZIZ.LJFF.clear();
                c157sLIZIZ.LJI.clear();
                c157sLIZIZ.LJII = null;
            }
            redPointManager.e.storeInt(RedPointManager.LJIILIIL(i), 0);
            redPointManager.e.storeInt(RedPointManager.LJ(i), 0);
            if (redPointManager.LIZJ()) {
                AbstractC1861480yQp abstractC1861480yQpLJ = IMInternalProxy.get().getNoticeService().LJ(AbstractC1867550yac.LJJJLL(i));
                if (!PlatformAbility.LIZIZ.getSocialNotice().LJLJL(abstractC1861480yQpLJ, new AObjectS519S0100000_41(abstractC1861480yQpLJ, 4)) && (abstractC1861480yQpLJ instanceof GeneralNoticeSessionInteract)) {
                    ((AbstractC1863140yTV) abstractC1861480yQpLJ).n = 0;
                    C20460614v3.LJII(abstractC1861480yQpLJ);
                }
            }
            if (redPointManager.LIZJ()) {
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                if (platformAbility.getSocialNotice().LJLI().contains(Integer.valueOf(i))) {
                    AbstractC1861480yQp abstractC1861480yQpLJ2 = IMInternalProxy.get().getNoticeService().LJ(AbstractC1867550yac.LJJJLL(platformAbility.getSocialNotice().LJJIIJZLJL()));
                    platformAbility.getSocialNotice().LJJ(abstractC1861480yQpLJ2, new AObjectS519S0100000_41(abstractC1861480yQpLJ2, 2));
                }
            }
            if (C1867430yaQ.LIZ() && redPointManager.LJIJJLI(i)) {
                z = true;
            }
        }
        HashMap map = new HashMap();
        map.put("from", from);
        map.put("types", Arrays.toString(iArrCopyOf));
        map.put("needCalculate", Boolean.valueOf(z));
        IMLog2.LJIIJ(IMModuleTag.UNREAD_COUNT, "RedPointManager_clearNoticeCountMessage end", map);
        if (z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("RedPointManager#clearNoticeCountMessage_");
            sb2.append(Arrays.toString(iArrCopyOf));
            redPointManager.LIZIZ(StringBuilderCache.release(sb2));
        }
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final void setNoticeUnReadCount(int i, int i2, boolean z) {
        RedPointManager.y.LJJIIJZLJL(i, i2, z);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final void pullUnReadNotifyCount(IBDNetworkTagContextProvider provider, boolean z, int i) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        RedPointManager.y.LJJ(provider, z, i);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.NoticeCountService
    public final void pullUnReadSocialCount(IBDNetworkTagContextProvider provider, boolean z, int i) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (AwemenoticeDecoupleExp.LIZ()) {
            PlatformAbility.LIZIZ.getFollowFeed().LJIJJLI(i, provider, z);
        } else {
            RedPointManager.y.LJJII(provider, z, i);
        }
    }
}
