package com.ss.android.ugc.aweme.o.c2feed.core.utils;

import X.C20293214Lv;
import X.C360301Li;
import X.C554140LhZ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.o.c2feed.core.exp.C2FeedDiskKevaCacheOpt;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedCommonCacheManager;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.FallCardStruct;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class C2VariableStore {
    public static final C2VariableStore INSTANCE = new C2VariableStore();
    public static final HashMap<String, C20293214Lv> LIZ = new HashMap<>();

    public static String LJII() {
        String curSecUserId = AccountProxyService.userService().getCurSecUserId();
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(curSecUserId);
        sb.append('_');
        sb.append(jCurrentTimeMillis);
        sb.append('_');
        sb.append(DeviceRegisterManager.getDeviceId());
        return StringBuilderCache.release(sb);
    }

    public static void LIZ(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        LJIIIZ(eventType).LJIIZILJ++;
    }

    public static void LIZIZ(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        LJIIIZ(eventType).LJJI++;
    }

    public static void LJFF(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        LJIIIZ(eventType).LJIJ++;
    }

    public static String LJIIJJI(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return LJIIIZ(eventType).LJIJJLI;
    }

    public static FixSizeExpirationLinkedList LJIILJJIL(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return LJIIIZ(eventType).LJ;
    }

    public static int LJIIZILJ(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return LJIIIZ(eventType).LJIIZILJ;
    }

    public final String getProcessId(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return LJIIIZ(eventType).LIZLLL;
    }

    public static String LJIILLIIL(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        FixSizeLinkedList<String> fixSizeLinkedList = LJIIIZ(eventType).LJIIIIZZ;
        if (!(!fixSizeLinkedList.isEmpty())) {
            return null;
        }
        return FormatExtensionKtKt.toJSONString(fixSizeLinkedList);
    }

    public static Collection LJIJ(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return LJIIIZ(eventType).LJIILIIL.snapshot().values();
    }

    public static C20293214Lv LJIIIZ(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        HashMap<String, C20293214Lv> map = LIZ;
        C20293214Lv c20293214Lv = map.get(eventType);
        if (c20293214Lv == null) {
            c20293214Lv = new C20293214Lv();
            INSTANCE.getClass();
            String strLJII = LJII();
            Intrinsics.checkNotNullParameter(strLJII, "<set-?>");
            c20293214Lv.LIZLLL = strLJII;
            map.put(eventType, c20293214Lv);
        }
        return c20293214Lv;
    }

    @JvmStatic
    public static final C2FeedCommonCacheManager LJIIJ(final String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        INSTANCE.getClass();
        C2FeedCommonCacheManager c2FeedCommonCacheManager = LJIIIZ(eventType).LJFF;
        if (c2FeedCommonCacheManager == null) {
            C360301Li c360301Li = C2FeedDiskKevaCacheOpt.LIZ;
            List<String> listLIZ = ((C360301Li) C2FeedDiskKevaCacheOpt.LIZIZ.getValue()).LIZ();
            if (listLIZ != null && listLIZ.contains(eventType)) {
                c2FeedCommonCacheManager = new C2FeedCommonCacheManager(eventType) { // from class: X.0MDD
                    public final String LJIILLIIL() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(LJIIIIZZ());
                        sb.append("_keva");
                        return StringBuilderCache.release(sb);
                    }

                    @Override // com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedCommonCacheManager
                    public final FeedItemList LIZLLL() {
                        if (super.LJ(-1L)) {
                            return super.LIZLLL();
                        }
                        this.LJI = true;
                        System.currentTimeMillis();
                        try {
                            Keva kevaLIZ = LIZ();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(LJIIIIZZ());
                            sb.append("_file");
                            return FeedItemList.ADAPTER.decode(kevaLIZ.getBytesJustDisk(StringBuilderCache.release(sb), new byte[0]));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.c2.co.ut.c2f3", "gcacpbfe", "java/lang/Exception", ProfileManager.VERSION);
                            return null;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(eventType);
                        Intrinsics.checkNotNullParameter(eventType, "eventType");
                    }

                    @Override // com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedCommonCacheManager
                    public final boolean LJ(long j) {
                        if ((LIZ().getInt(LJIILLIIL(), -1) <= 0 || LJIIZILJ(j)) && !super.LJ(j)) {
                            return false;
                        }
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedCommonCacheManager
                    public final C2FeedCommonCacheManager.CacheFailedDetail LIZIZ(long j) {
                        if (LIZ().getInt(LJIILLIIL(), -1) <= 0) {
                            return C2FeedCommonCacheManager.CacheFailedDetail.CACHE_NOT_ENOUGH;
                        }
                        if (LJIIZILJ(j)) {
                            return C2FeedCommonCacheManager.CacheFailedDetail.CACHE_EXPIRED;
                        }
                        if (!super.LJ(j)) {
                            return super.LIZIZ(j);
                        }
                        return C2FeedCommonCacheManager.CacheFailedDetail.UN_KNOWN;
                    }

                    public final boolean LJIIZILJ(long j) {
                        if (j <= 0) {
                            return false;
                        }
                        Keva kevaLIZ = LIZ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(LJIIIIZZ());
                        sb.append("_last_modified_time");
                        if (System.currentTimeMillis() - kevaLIZ.getLong(StringBuilderCache.release(sb), -1L) < j) {
                            return false;
                        }
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedCommonCacheManager
                    public final boolean LJIILJJIL(int i, FeedItemList list, boolean z) {
                        ArrayList arrayList;
                        int size;
                        FallCardStruct fallCardStruct;
                        Intrinsics.checkNotNullParameter(list, "list");
                        List<Aweme> items = list.getItems();
                        boolean z2 = true;
                        if (items == null || items.isEmpty()) {
                            return false;
                        }
                        List<Aweme> items2 = list.getItems();
                        if (items2 != null) {
                            arrayList = new ArrayList();
                            int i2 = 0;
                            for (Object obj : items2) {
                                Aweme aweme = (Aweme) obj;
                                if (!aweme.isLive() && ((fallCardStruct = aweme.fallCardStruct) == null || !fallCardStruct.isTidy)) {
                                    if (aweme.getAwemeType() != 145) {
                                        int i3 = i2 + 1;
                                        if (i2 < i) {
                                            i2 = i3;
                                            arrayList.add(obj);
                                        } else {
                                            i2 = i3;
                                        }
                                    }
                                }
                            }
                        } else {
                            arrayList = null;
                        }
                        list.setItems(arrayList);
                        List<Aweme> items3 = list.getItems();
                        if (items3 == null || items3.isEmpty()) {
                            return false;
                        }
                        this.LJII = true;
                        System.currentTimeMillis();
                        LIZ().storeInt(LJIILLIIL(), 0);
                        try {
                            Keva kevaLIZ = LIZ();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(LJIIIIZZ());
                            sb.append("_file");
                            kevaLIZ.storeBytesJustDisk(StringBuilderCache.release(sb), FeedItemList.ADAPTER.encode(list));
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.o.c2.co.ut.c2f3", "capbfebke", "java/lang/Throwable", ProfileManager.VERSION);
                            z2 = false;
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (z2) {
                            Keva kevaLIZ2 = LIZ();
                            String strLJIILLIIL = LJIILLIIL();
                            List<Aweme> items4 = list.getItems();
                            if (items4 != null) {
                                size = items4.size();
                            } else {
                                size = 0;
                            }
                            kevaLIZ2.storeInt(strLJIILLIIL, size);
                            Keva kevaLIZ3 = LIZ();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(LJIIIIZZ());
                            sb2.append("_last_modified_time");
                            kevaLIZ3.storeLong(StringBuilderCache.release(sb2), jCurrentTimeMillis);
                            Keva kevaLIZ4 = LIZ();
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(this.LIZLLL);
                            sb3.append(LJIIIZ());
                            kevaLIZ4.storeBoolean(StringBuilderCache.release(sb3), z);
                            LIZ().storeInt(LJIIIIZZ(), 0);
                        }
                        return z2;
                    }
                };
            } else {
                c2FeedCommonCacheManager = new C2FeedCommonCacheManager(eventType);
            }
            LJIIIZ(eventType).LJFF = c2FeedCommonCacheManager;
        }
        return c2FeedCommonCacheManager;
    }

    public static Map LJIIL(FixSizeExpirationLinkedList fixSizeExpirationLinkedList) {
        List<C554140LhZ> listDropOverDueElement = fixSizeExpirationLinkedList.dropOverDueElement();
        if (listDropOverDueElement.isEmpty()) {
            return null;
        }
        HashMap map = new HashMap();
        for (C554140LhZ c554140LhZ : listDropOverDueElement) {
            if (StringExtKt.isNotNullOrEmpty(c554140LhZ.LIZIZ)) {
                String str = c554140LhZ.LIZ;
                String str2 = c554140LhZ.LIZIZ;
                Intrinsics.checkNotNull(str2);
                map.put(str, str2);
            }
        }
        return map;
    }

    public static String LJIILIIL(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        FixSizeLinkedList<String> fixSizeLinkedList = LJIIIZ(eventType).LJIIJ;
        if (!(!fixSizeLinkedList.isEmpty())) {
            return null;
        }
        return CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.toSet(fixSizeLinkedList), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
    }

    public static String LJIILL(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        List<T> listDropOverDueElement = LJIIIZ(eventType).LJ.dropOverDueElement();
        if (listDropOverDueElement.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listDropOverDueElement, 10));
        Iterator it = listDropOverDueElement.iterator();
        while (it.hasNext()) {
            arrayList.add(((C554140LhZ) it.next()).LIZ);
        }
        return FormatExtensionKtKt.toJSONString(CollectionsKt___CollectionsKt.toSet(arrayList));
    }

    public static void LIZJ(int i, String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        LJIIIZ(eventType).LJIILLIIL += i;
    }

    public static void LIZLLL(int i, String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        LJIIIZ(eventType).LJJ += i;
    }

    public static void LJIJI(String eventType, boolean z) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        LJIIIZ(eventType).LIZ = z;
    }

    public static void LJIIIIZZ(String eventType, String aid) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(aid, "aid");
        C20293214Lv c20293214LvLJIIIZ = LJIIIZ(eventType);
        c20293214LvLJIIIZ.LJIIJJI.add(aid);
        c20293214LvLJIIIZ.LJIIL.remove(aid);
        c20293214LvLJIIIZ.LJIILIIL.remove(aid);
    }

    public static void LJIJJLI(String eventType, String page) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(page, "page");
        LJIIIZ(eventType).LJIJI = page;
    }

    public static void LJIL(String eventType, String gid) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(gid, "gid");
        LJIIIZ(eventType).LJIJJ = gid;
    }

    public static void LJI(String eventType, String aid) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(aid, "aid");
        C20293214Lv c20293214LvLJIIIZ = LJIIIZ(eventType);
        if (c20293214LvLJIIIZ.LJIIJJI.contains(aid)) {
            return;
        }
        c20293214LvLJIIIZ.LJIIL.put(aid, Long.valueOf(System.currentTimeMillis()));
    }

    public static void LJIJJ(Boolean bool, String eventType, String awemeId) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        LJIIIZ(eventType).LIZIZ = awemeId;
        LJIIIZ(eventType).LIZJ = bool;
    }

    public static void LJ(String eventType, String aid, String str) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(aid, "aid");
        if (str != null && StringExtKt.isNotNullOrEmpty(str)) {
            INSTANCE.getClass();
            LJIIIZ(eventType).LJI.add((FixSizeExpirationLinkedList<C554140LhZ>) new C554140LhZ(aid, str));
        }
    }
}
