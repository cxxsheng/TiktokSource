package com.bytedance.kmp.live.commonui.uiinfo;

import X.C0FB9;
import X.C384910EwI;
import X.C385870Exq;
import X.InterfaceC384830EwA;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kmp.live.bean.Room;
import com.bytedance.kmp.live.bean.feed.FeedItem;
import com.bytedance.kmp.live.bean.live_tab.banner.OperationBanner;
import com.bytedance.kmp.live.bean.live_tab.banner.OperationCard;
import com.bytedance.kmp.live.bean.live_tab.banner.OperationSingleRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS630S0200000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes54.dex */
public final class ExtKt {
    public static final List LIZ(int i, List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((FeedItem) obj).LIZ == i) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final long LIZIZ(long j, String toColorWithAlpha) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(toColorWithAlpha, "$this$toColorWithAlpha");
        if (toColorWithAlpha.length() != 8) {
            return j;
        }
        try {
            String strSubstring = StringsKt__StringsKt.substring(toColorWithAlpha, new IntRange(0, 1));
            CharsKt.checkRadix(16);
            int i = Integer.parseInt(strSubstring, 16);
            String strSubstring2 = StringsKt__StringsKt.substring(toColorWithAlpha, new IntRange(2, 3));
            CharsKt.checkRadix(16);
            int i2 = Integer.parseInt(strSubstring2, 16);
            String strSubstring3 = StringsKt__StringsKt.substring(toColorWithAlpha, new IntRange(4, 5));
            CharsKt.checkRadix(16);
            int i3 = Integer.parseInt(strSubstring3, 16);
            String strSubstring4 = StringsKt__StringsKt.substring(toColorWithAlpha, new IntRange(6, 7));
            CharsKt.checkRadix(16);
            j = C0FB9.LIZJ(i2, i3, Integer.parseInt(strSubstring4, 16), i);
            return j;
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.b.km.l.com175.uiinfo.ExtKt", "toColorWithAlpha-4WTKRHQ", "java/lang/NumberFormatException", ProfileManager.VERSION);
            C384910EwI c384910EwI = C384910EwI.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("transform color failed! --- ");
            sb.append(e.getMessage());
            c384910EwI.LJI("toColorWithAlpha", StringBuilderCache.release(sb), false);
            return j;
        }
    }

    public static final List LIZLLL(int i, List list) {
        Long lValueOf;
        List<OperationCard> list2;
        Room room;
        Long lValueOf2;
        ArrayList arrayList = new ArrayList();
        if (!list.isEmpty()) {
            if (i == 23) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    OperationBanner operationBanner = ((FeedItem) it.next()).LJFF;
                    if (operationBanner != null && (list2 = operationBanner.LIZ) != null) {
                        ArrayList arrayList2 = new ArrayList();
                        Iterator<T> it2 = list2.iterator();
                        while (it2.hasNext()) {
                            OperationSingleRoom operationSingleRoom = ((OperationCard) it2.next()).LIZJ;
                            if (operationSingleRoom != null && (room = operationSingleRoom.LIZIZ) != null && (lValueOf2 = Long.valueOf(room.LIZ)) != null) {
                                arrayList2.add(lValueOf2);
                            }
                        }
                        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                        Iterator it3 = arrayList2.iterator();
                        while (it3.hasNext()) {
                            arrayList3.add(String.valueOf(((Number) it3.next()).longValue()));
                        }
                        arrayList.addAll(arrayList3);
                    }
                }
            } else {
                ArrayList arrayList4 = new ArrayList();
                Iterator it4 = list.iterator();
                while (it4.hasNext()) {
                    Room room2 = ((FeedItem) it4.next()).LIZJ;
                    if (room2 != null && (lValueOf = Long.valueOf(room2.LIZ)) != null) {
                        arrayList4.add(lValueOf);
                    }
                }
                ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
                Iterator it5 = arrayList4.iterator();
                while (it5.hasNext()) {
                    arrayList5.add(String.valueOf(((Number) it5.next()).longValue()));
                }
                arrayList.addAll(arrayList5);
            }
        }
        return arrayList;
    }

    public static final C385870Exq LIZJ(FeedItem feedItem, InterfaceC384830EwA interfaceC384830EwA, Function1<? super Integer, Unit> logItemShow) {
        float fLJ;
        Intrinsics.checkNotNullParameter(feedItem, "<this>");
        Intrinsics.checkNotNullParameter(logItemShow, "logItemShow");
        int i = feedItem.LIZ;
        OperationBanner operationBanner = feedItem.LJFF;
        String str = feedItem.LIZIZ;
        int iLJII = 0;
        if (interfaceC384830EwA != null) {
            fLJ = interfaceC384830EwA.LJ();
        } else {
            fLJ = 0;
        }
        if (interfaceC384830EwA != null) {
            iLJII = interfaceC384830EwA.LJII(feedItem.LJFF);
        }
        return new C385870Exq(i, operationBanner, str, iLJII, fLJ, new ALambdaS630S0200000_8(interfaceC384830EwA, feedItem, 4), logItemShow);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C0F0I LJ(com.bytedance.kmp.live.bean.feed.FeedItem r20, float r21, int r22, X.InterfaceC384830EwA r23) {
        /*
            Method dump skipped, instructions count: 514
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.live.commonui.uiinfo.ExtKt.LJ(com.bytedance.kmp.live.bean.feed.FeedItem, float, int, X.0EwA):X.0F0I");
    }
}
