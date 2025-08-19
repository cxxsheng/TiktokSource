package com.ss.android.ugc.aweme.commercialize.log;

import X.C1259500ilt;
import X.C1570200qr1;
import X.C1572920qvP;
import X.C1572940qvR;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.service.IFeedAdTraceLogService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes26.dex */
public final class FeedAdTraceLogServiceImpl implements IFeedAdTraceLogService {
    public static volatile FeedAdTraceLogServiceImpl LIZIZ;
    public final HashMap<String, String> LIZ = new HashMap<>();

    public static FeedAdTraceLogServiceImpl LJFF() {
        if (LIZIZ == null) {
            synchronized (FeedAdTraceLogServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FeedAdTraceLogServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    public static IFeedAdTraceLogService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedAdTraceLogService.class, false);
        if (serviceFromMap != null) {
            return (IFeedAdTraceLogService) serviceFromMap;
        }
        return LJFF();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedAdTraceLogService
    public final String LIZIZ(String str) {
        String str2 = this.LIZ.get(str);
        if (str2 == null) {
            return "";
        }
        return str2;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedAdTraceLogService
    public final void LIZ(List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        HashMap<String, String> map = this.LIZ;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Aweme aweme = (Aweme) obj;
            String aid = aweme.getAid();
            if (aid != null && aid.length() > 0 && aweme.isAd()) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10)), 16));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String aid2 = ((Aweme) it.next()).getAid();
            if (aid2 == null) {
                aid2 = "";
            }
            Pair pair = TuplesKt.to(aid2, UUID.randomUUID().toString());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        map.putAll(linkedHashMap);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedAdTraceLogService
    public final void LIZLLL(List<? extends Aweme> list) {
        String string;
        int i;
        Long creativeId;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                Aweme aweme = (Aweme) obj;
                if (aweme.isAd() && AwemeRawAdExtensions.LIZIZ(aweme) != null) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Aweme aweme2 = (Aweme) it.next();
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2);
                String logExtra = null;
                if (awemeRawAdLIZIZ != null && (creativeId = awemeRawAdLIZIZ.getCreativeId()) != null) {
                    string = creativeId.toString();
                } else {
                    string = null;
                }
                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2);
                if (awemeRawAdLIZIZ2 != null) {
                    logExtra = awemeRawAdLIZIZ2.getLogExtra();
                }
                C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(new C1572920qvP("draw_ad", "data_received", string, logExtra, aweme2.getGroupIdForMob(), LIZIZ(aweme2.getAid()), null, 64));
                c1570200qr1LIZ.LJ = LJI(aweme2);
                c1570200qr1LIZ.LJIIL = Integer.valueOf(C1259500ilt.LIZLLL + 1);
                AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme2);
                if (awemeRawAdLIZIZ3 == null) {
                    i = -1;
                } else if (CommonAdDataBaseUtils.LJJJJL(aweme2)) {
                    i = 3;
                } else if (awemeRawAdLIZIZ3.pricingType == 1) {
                    i = 1;
                } else {
                    i = 2;
                }
                c1570200qr1LIZ.LJFF = Integer.valueOf(i);
                c1570200qr1LIZ.LIZIZ();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LJI(com.ss.android.ugc.aweme.feed.model.Aweme r11) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.log.FeedAdTraceLogServiceImpl.LJI(com.ss.android.ugc.aweme.feed.model.Aweme):java.util.List");
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedAdTraceLogService
    public final void LIZJ(Aweme aweme, boolean z) {
        String string;
        Long creativeId;
        if (aweme != null && aweme.isAd()) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            String logExtra = null;
            if (awemeRawAdLIZIZ != null && (creativeId = awemeRawAdLIZIZ.getCreativeId()) != null) {
                string = creativeId.toString();
            } else {
                string = null;
            }
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 != null) {
                logExtra = awemeRawAdLIZIZ2.getLogExtra();
            }
            C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(new C1572920qvP("draw_ad", "adtrace_select", string, logExtra, aweme.getGroupIdForMob(), LIZIZ(aweme.getAid()), null, 64));
            c1570200qr1LIZ.LJ = LJI(aweme);
            c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(z ? 1 : 0), "re_select");
            c1570200qr1LIZ.LIZIZ();
        }
    }
}
