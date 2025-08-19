package com.ss.android.ugc.aweme.message.redPoint;

import X.AnonymousClass0356;
import X.AnonymousClass1569;
import X.C14LD;
import X.C157A;
import X.C157S;
import X.C157W;
import X.C1750190vXK;
import X.C1867430yaQ;
import X.C1867440yaR;
import X.C205091156w;
import X.C205105157k;
import X.C470240IPj;
import X.C968820bD3;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.INoticeFlavorService;
import com.ss.android.ugc.aweme.NoticeFlavorServiceDefaultImpl;
import com.ss.android.ugc.aweme.experiment.AwemeNoticeIssueFixSetting;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.experiment.ABMessageTabUnreadOptExpr2;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.notice.ab.NoticeCountHideCheckAb;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeCount;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class NoticeRedPointProcessor {
    public static final /* synthetic */ int LJIILIIL = 0;
    public final Set<String> LIZ;
    public final Map<Integer, Set<String>> LIZIZ;
    public final C470240IPj LIZJ;
    public final ConcurrentHashMap<Integer, Integer> LIZLLL;
    public final ConcurrentHashMap<Integer, Integer> LJ;
    public final CopyOnWriteArrayList<Integer> LJFF;
    public final AtomicInteger LJI;
    public final ConcurrentHashMap<Integer, C157S> LJII;
    public final ConcurrentHashMap<Integer, Integer> LJIIIIZZ;
    public final List<Integer> LJIIIZ;
    public final CopyOnWriteArrayList<Integer> LJIIJ;
    public final CopyOnWriteArrayList<Integer> LJIIJJI;
    public final Function1<List<Integer>, Integer> LJIIL;

    public final void LJI() {
        CopyOnWriteArrayList copyOnWriteArrayList;
        INoticeFlavorService iNoticeFlavorServiceLIZ;
        List<Integer> list = this.LJIIIZ;
        if ((list instanceof CopyOnWriteArrayList) && (copyOnWriteArrayList = (CopyOnWriteArrayList) list) != null) {
            copyOnWriteArrayList.clear();
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INoticeFlavorService.class, false);
            if (serviceFromMap != null) {
                iNoticeFlavorServiceLIZ = (INoticeFlavorService) serviceFromMap;
            } else {
                iNoticeFlavorServiceLIZ = NoticeFlavorServiceDefaultImpl.LIZ();
            }
            copyOnWriteArrayList.addAll(iNoticeFlavorServiceLIZ.LJI());
            LJIIIIZZ();
        }
    }

    public final void LJIIIIZZ() {
        if (!C1867440yaR.LIZ()) {
            return;
        }
        Set setUnion = CollectionsKt___CollectionsKt.union(this.LJIIJ, this.LJIIIZ);
        ArrayList arrayList = new ArrayList();
        for (Object obj : setUnion) {
            Integer num = (Integer) obj;
            if (num == null || num.intValue() != 99) {
                arrayList.add(obj);
            }
        }
        IMModuleTag iMModuleTag = IMModuleTag.UNREAD;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NoticeRedPointProcessor_unionFixUnreadGroupList, ");
        sb.append(arrayList);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        this.LJIIJJI.clear();
        this.LJIIJJI.addAll(arrayList);
    }

    public NoticeRedPointProcessor() {
        INoticeFlavorService iNoticeFlavorServiceLIZ;
        Set<String> setSynchronizedSet = Collections.synchronizedSet(new LinkedHashSet());
        Intrinsics.checkNotNullExpressionValue(setSynchronizedSet, "synchronizedSet(...)");
        this.LIZ = setSynchronizedSet;
        this.LIZIZ = new LinkedHashMap();
        this.LIZJ = new C470240IPj();
        this.LIZLLL = new ConcurrentHashMap<>();
        this.LJ = new ConcurrentHashMap<>();
        this.LJFF = new CopyOnWriteArrayList<>();
        this.LJI = new AtomicInteger(-1);
        this.LJII = new ConcurrentHashMap<>();
        this.LJIIIIZZ = new ConcurrentHashMap<>();
        this.LJIIJ = new CopyOnWriteArrayList<>();
        CopyOnWriteArrayList<Integer> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        this.LJIIJJI = copyOnWriteArrayList;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INoticeFlavorService.class, false);
        if (serviceFromMap != null) {
            iNoticeFlavorServiceLIZ = (INoticeFlavorService) serviceFromMap;
        } else {
            iNoticeFlavorServiceLIZ = NoticeFlavorServiceDefaultImpl.LIZ();
        }
        List<Integer> listLJI = iNoticeFlavorServiceLIZ.LJI();
        this.LJIIIZ = listLJI;
        copyOnWriteArrayList.addAll(listLJI);
        new ALambdaS896S0100000_12(this, 552);
        this.LJIIL = new ALambdaS896S0100000_12(this, 553);
    }

    public final int LIZJ() {
        List<Integer> list;
        int iIntValue;
        C157S c157sLIZIZ;
        C157S c157sLIZIZ2;
        int iIntValue2;
        this.LJ.clear();
        Function1<List<Integer>, Integer> function1 = this.LJIIL;
        if (C1867440yaR.LIZ()) {
            list = this.LJIIJJI;
        } else {
            list = this.LJIIIZ;
        }
        List<Integer> listLIZ = LIZ(list);
        int iIntValue3 = function1.invoke(listLIZ).intValue();
        int iLJFF = LJFF(this.LIZJ.LIZJ(), 2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Get total general_notice unread count, noticeCount=");
        sb.append(iLJFF);
        C157A.LIZIZ(StringBuilderCache.release(sb));
        int i = iIntValue3 + iLJFF;
        boolean zLIZJ = IMInternalProxy.get().getB2CService().LIZJ();
        IMLog2.LJIIJ(IMModuleTag.UNREAD, "NoticeRedPointProcessor_calculateNoticeUnReadCount 计算未读", MapsKt__MapsKt.mapOf(TuplesKt.to("fixCount", Integer.valueOf(iIntValue3)), TuplesKt.to("unFixCount", Integer.valueOf(iLJFF)), TuplesKt.to("isB2c", Boolean.valueOf(zLIZJ)), TuplesKt.to("fixGroupList", listLIZ)));
        if (zLIZJ && (((c157sLIZIZ = LIZIZ(AnonymousClass0356.LIZ)) == null || c157sLIZIZ.LIZ != 2) && (c157sLIZIZ2 = LIZIZ(90)) != null && c157sLIZIZ2.LIZ != 2)) {
            Integer numLIZ = this.LIZJ.LIZ(90);
            if (numLIZ != null) {
                iIntValue2 = numLIZ.intValue();
            } else {
                iIntValue2 = 0;
            }
            C157A.LIZIZ("NOTIFICATION_MERCHANT_ASSISTANT SHOW_TYPE BE NUMBER");
            LJIIJ(new Pair<>(90, Integer.valueOf(iIntValue2)));
            i += iIntValue2;
        }
        this.LIZLLL.clear();
        this.LIZLLL.putAll(this.LJ);
        if (C1867440yaR.LIZ()) {
            Set<Map.Entry<Integer, Integer>> setEntrySet = this.LIZLLL.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            Iterator<T> it = setEntrySet.iterator();
            i = 0;
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (this.LJFF.contains(entry.getKey())) {
                    iIntValue = 0;
                } else {
                    Object value = entry.getValue();
                    Intrinsics.checkNotNull(value);
                    iIntValue = ((Number) value).intValue();
                }
                i += iIntValue;
            }
        }
        return i;
    }

    public final C157S LIZIZ(int i) {
        return this.LJII.get(Integer.valueOf(i));
    }

    public final void LJIIJ(Pair<Integer, Integer> pair) {
        if (pair.getFirst().intValue() >= 0 && pair.getSecond().intValue() > 0) {
            this.LJ.put(pair.getFirst(), pair.getSecond());
        }
    }

    public final void LJIIJJI(int i) {
        if (AwemeNoticeIssueFixSetting.LIZ() && i != this.LJI.get()) {
            this.LJI.set(i);
            IMKevaConfig.Companion.getClass();
            C1750190vXK.LIZ().setMsgTabUnreadOnShow(i);
        }
    }

    public final Map<Integer, Integer> LIZLLL(boolean z) {
        int iIntValue;
        if (z) {
            ConcurrentHashMap<Integer, Integer> concurrentHashMap = this.LIZLLL;
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(concurrentHashMap.size()));
            Iterator<T> it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                int iIntValue2 = ((Number) entry.getKey()).intValue();
                ((Number) entry.getValue()).intValue();
                Integer numLIZ = this.LIZJ.LIZ(iIntValue2);
                if (numLIZ != null) {
                    iIntValue = numLIZ.intValue();
                } else {
                    iIntValue = 0;
                }
                linkedHashMap.put(key, Integer.valueOf(iIntValue));
            }
            return linkedHashMap;
        }
        return this.LIZLLL;
    }

    public final void LJII(NoticeCount noticeCount) {
        C205105157k c205105157kLIZIZ;
        C968820bD3 c968820bD3LIZ;
        C205105157k c205105157kLIZIZ2;
        Intrinsics.checkNotNullParameter(noticeCount, "noticeCount");
        ConcurrentHashMap<Integer, C157S> concurrentHashMap = this.LJII;
        Integer numValueOf = Integer.valueOf(noticeCount.getGroup());
        Integer numLJI = null;
        int iLIZ = C205091156w.LIZ(noticeCount, null);
        C14LD extra = noticeCount.getExtra();
        if (extra != null) {
            c205105157kLIZIZ = extra.LIZIZ();
        } else {
            c205105157kLIZIZ = null;
        }
        C14LD extra2 = noticeCount.getExtra();
        if (extra2 != null) {
            c968820bD3LIZ = extra2.LIZ();
        } else {
            c968820bD3LIZ = null;
        }
        C157S c157s = new C157S(iLIZ, c205105157kLIZIZ, c968820bD3LIZ);
        c157s.LIZIZ = noticeCount.getInteractiveShowType();
        c157s.LJIIIIZZ = noticeCount.getFriendApplyCount();
        C14LD extra3 = noticeCount.getExtra();
        if (extra3 != null && extra3.LIZIZ() != null) {
            C157W familiarTab = PlatformAbility.LIZIZ.getFamiliarTab();
            C14LD extra4 = noticeCount.getExtra();
            if (extra4 != null && (c205105157kLIZIZ2 = extra4.LIZIZ()) != null) {
                numLJI = c205105157kLIZIZ2.LJI();
            }
            familiarTab.setHistoryType(numLJI);
        }
        concurrentHashMap.put(numValueOf, c157s);
    }

    public final void LJIIIZ(List<Integer> imList) {
        Intrinsics.checkNotNullParameter(imList, "imList");
        if (!C1867440yaR.LIZ()) {
            return;
        }
        IMModuleTag iMModuleTag = IMModuleTag.UNREAD;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NoticeRedPointProcessor_updateImUnreadGroupType imList: ");
        sb.append(imList);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        CopyOnWriteArrayList<Integer> copyOnWriteArrayList = this.LJIIJ;
        copyOnWriteArrayList.clear();
        copyOnWriteArrayList.addAll(imList);
        LJIIIIZZ();
        if (ABMessageTabUnreadOptExpr2.LIZ().LIZ()) {
            IMKevaConfig.Companion.getClass();
            C1750190vXK.LIZ().setNotificationTabIMGroupList(imList);
        }
    }

    public final List<Integer> LIZ(List<Integer> list) {
        boolean z;
        boolean z2;
        C157S c157s;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            int iIntValue = ((Number) obj).intValue();
            if (PlatformAbility.LIZIZ.getSocialNotice().LJIIZILJ(iIntValue) && (c157s = this.LJII.get(Integer.valueOf(iIntValue))) != null && c157s.LIZIZ != 2) {
                z = false;
            } else {
                z = true;
            }
            if (NoticeCountHideCheckAb.LIZ()) {
                if (z && !NoticeHideManager.LIZJ(iIntValue, false)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = z;
            }
            IMLog2.LJIIJ(IMModuleTag.UNREAD, "NoticeRedPointProcessor_filterGroupList", MapsKt__MapsKt.mapOf(TuplesKt.to("group", Integer.valueOf(iIntValue)), TuplesKt.to("isShowNumber", Boolean.valueOf(z)), TuplesKt.to("needCalUnread", Boolean.valueOf(z2))));
            if (z2) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final List<Pair<Integer, Integer>> LJ(List<Integer> list) {
        Pair pair;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            int iIntValue2 = 0;
            if (iIntValue != platformAbility.getSocialNotice().LJJIIJZLJL()) {
                Integer numValueOf = Integer.valueOf(iIntValue);
                Integer numLIZ = this.LIZJ.LIZ(iIntValue);
                if (numLIZ != null) {
                    iIntValue2 = numLIZ.intValue();
                }
                pair = new Pair(numValueOf, Integer.valueOf(iIntValue2));
            } else if (C1867430yaQ.LIZ()) {
                Integer numValueOf2 = Integer.valueOf(iIntValue);
                Integer numLIZ2 = this.LIZJ.LIZ(platformAbility.getSocialNotice().LJJIIJZLJL());
                if (numLIZ2 != null) {
                    iIntValue2 = numLIZ2.intValue();
                }
                pair = new Pair(numValueOf2, Integer.valueOf(iIntValue2));
            } else {
                pair = new Pair(Integer.valueOf(iIntValue), AnonymousClass1569.LIZ().getFirst());
            }
            arrayList.add(pair);
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJFF(android.util.SparseArray<java.lang.Integer> r11, int r12) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.message.redPoint.NoticeRedPointProcessor.LJFF(android.util.SparseArray, int):int");
    }
}
