package com.ss.android.ugc.aweme.trends.collect;

import X.AbstractC1335980klF;
import X.C01OZ;
import X.C1332030kes;
import X.C1335550kkY;
import X.C1335560kkZ;
import X.C1336040klL;
import X.C1336050klM;
import X.C1336060klN;
import X.C1336070klO;
import X.C1336080klP;
import X.C1336090klQ;
import X.C1338920kpz;
import X.C1338970kq4;
import X.C367301Oa;
import X.C367401Ob;
import X.C367501Oc;
import X.C367601Od;
import com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.OriginalMaterial;
import com.ss.android.ugc.aweme.trends.model.TrendCollectInfoStruct;
import com.ss.android.ugc.aweme.trends.utils.TrendsDetailUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.ugc.aweme.TrendsInfo;
import com.ss.ugc.aweme.TrendsMaterial;
import com.ss.ugc.aweme.UgcTrendsGameInfo;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes22.dex */
public final class TrendsCollectEnhanceUtils {
    public static final TrendsCollectEnhanceUtils LIZ = new TrendsCollectEnhanceUtils();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(692));

    public static List LIZJ(Aweme aweme) {
        String str;
        String str2;
        if (aweme == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        List<OriginalMaterial> listLIZJ = TrendsDetailUtils.LIZJ(aweme);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = ((ArrayList) listLIZJ).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            Integer numLIZJ = ((OriginalMaterial) next).LIZJ();
            if (numLIZJ != null && (numLIZJ.intValue() == 6 || numLIZJ.intValue() == 1 || numLIZJ.intValue() == 2 || numLIZJ.intValue() == 4 || numLIZJ.intValue() == 7)) {
                arrayList2.add(next);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            OriginalMaterial originalMaterial = (OriginalMaterial) it2.next();
            arrayList.add(new C1335560kkZ(originalMaterial.LIZJ(), originalMaterial.LIZIZ(), originalMaterial.LIZLLL(), originalMaterial.LIZ(), null));
        }
        UgcTrendsGameInfo ugcTrendsGameInfo = aweme.ugcTrendsGameInfo;
        if (ugcTrendsGameInfo != null && (str = ugcTrendsGameInfo.gameId) != null && !StringsKt__StringsKt.isBlank(str) && str != null && (str2 = ugcTrendsGameInfo.mapId) != null && !StringsKt__StringsKt.isBlank(str2) && str2 != null) {
            arrayList.add(new C1335560kkZ(8, str2, null, null, str));
        }
        if (!(!arrayList.isEmpty())) {
            return null;
        }
        return arrayList;
    }

    public static List LIZLLL(TrendsInfo trendsInfo) {
        String str;
        String strLIZ;
        List<TrendsMaterial> listFilterNotNull;
        List listFilterNotNull2;
        ArrayList arrayList = new ArrayList();
        if (trendsInfo != null) {
            List<Music> list = trendsInfo.trendsMusicInfo;
            if (list != null && (listFilterNotNull2 = CollectionsKt___CollectionsKt.filterNotNull(list)) != null) {
                Iterator it = listFilterNotNull2.iterator();
                while (it.hasNext()) {
                    arrayList.add(new C1335560kkZ(6, ((Music) it.next()).getMid(), null, null, null));
                }
            }
            List<TrendsMaterial> list2 = trendsInfo.trendsMaterials;
            if (list2 != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list2)) != null) {
                for (TrendsMaterial trendsMaterial : listFilterNotNull) {
                    arrayList.add(new C1335560kkZ(Integer.valueOf(trendsMaterial.materialType), trendsMaterial.id, Integer.valueOf(trendsMaterial.mvType), null, null));
                }
            }
        }
        if (trendsInfo != null && (str = trendsInfo.gameId) != null && !StringsKt__StringsKt.isBlank(str) && str != null && trendsInfo != null && (strLIZ = TrendsDetailUtils.LIZ(trendsInfo)) != null && !StringsKt__StringsKt.isBlank(strLIZ) && strLIZ != null) {
            arrayList.add(new C1335560kkZ(8, strLIZ, null, null, str));
        }
        if (!(!arrayList.isEmpty())) {
            return null;
        }
        return arrayList;
    }

    public static void LJ(boolean z, AbstractC1335980klF abstractC1335980klF) {
        boolean z2;
        C01OZ c01ozLIZLLL;
        Integer numLIZ;
        C1336060klN c1336060klN;
        C367601Od c367601OdLIZJ;
        Integer numLIZ2;
        C1336040klL c1336040klL;
        List<Long> list;
        C367301Oa c367301OaLIZ;
        Integer numLIZ3;
        C1336090klQ c1336090klQ;
        List<String> list2;
        String strJoinToString$default;
        C1336070klO c1336070klO;
        C367401Ob c367401ObLIZIZ;
        Integer numLIZ4;
        if (!(abstractC1335980klF instanceof C1336080klP) || !z) {
            return;
        }
        C1336080klP c1336080klP = (C1336080klP) abstractC1335980klF;
        C1336050klM c1336050klM = c1336080klP.LIZ;
        TrendsCollectEnhanceResponse trendsCollectEnhanceResponse = c1336080klP.LIZJ;
        C367501Oc c367501OcLJJLIIIJLJLI = trendsCollectEnhanceResponse.LJJLIIIJLJLI();
        if (c367501OcLJJLIIIJLJLI != null && (c367401ObLIZIZ = c367501OcLJJLIIIJLJLI.LIZIZ()) != null && (numLIZ4 = c367401ObLIZIZ.LIZ()) != null && numLIZ4.intValue() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && (c1336070klO = c1336050klM.LIZ) != null) {
            c1336070klO.LIZLLL.setCollectStatus(ObjectExtKt.toInt(z));
            EventBusWrapper.post(new C1335550kkY(ObjectExtKt.toInt(z), c1336070klO.LIZLLL.convertToMusicModel()));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("post event music ");
            sb.append(z);
            sb.append(" id ");
            sb.append(c1336070klO.LIZLLL.getId());
            sb.append(" mid ");
            sb.append(c1336070klO.LIZLLL.getMid());
            StringBuilderCache.release(sb);
        }
        C367501Oc c367501OcLJJLIIIJLJLI2 = trendsCollectEnhanceResponse.LJJLIIIJLJLI();
        if (c367501OcLJJLIIIJLJLI2 != null && (c367301OaLIZ = c367501OcLJJLIIIJLJLI2.LIZ()) != null && (numLIZ3 = c367301OaLIZ.LIZ()) != null && numLIZ3.intValue() == 0 && (c1336090klQ = c1336050klM.LIZIZ) != null && (list2 = c1336090klQ.LIZ) != null && (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)) != null) {
            CoroutinesUtilsKt.LJ(strJoinToString$default, new TrendsCollectEnhanceUtils$onRequestSuccess$2(z, null));
        }
        C367501Oc c367501OcLJJLIIIJLJLI3 = trendsCollectEnhanceResponse.LJJLIIIJLJLI();
        if (c367501OcLJJLIIIJLJLI3 != null && (c367601OdLIZJ = c367501OcLJJLIIIJLJLI3.LIZJ()) != null && (numLIZ2 = c367601OdLIZJ.LIZ()) != null && numLIZ2.intValue() == 0 && (c1336040klL = c1336050klM.LIZJ) != null && (list = c1336040klL.LIZ) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                EventBusWrapper.post(new C1332030kes(String.valueOf(((Number) it.next()).longValue()), z));
            }
        }
        C367501Oc c367501OcLJJLIIIJLJLI4 = trendsCollectEnhanceResponse.LJJLIIIJLJLI();
        if (c367501OcLJJLIIIJLJLI4 != null && (c01ozLIZLLL = c367501OcLJJLIIIJLJLI4.LIZLLL()) != null && (numLIZ = c01ozLIZLLL.LIZ()) != null && numLIZ.intValue() == 0 && (c1336060klN = c1336050klM.LIZLLL) != null) {
            long j = c1336060klN.LIZ;
            EventBusWrapper.post(new C1332030kes(String.valueOf(j), z));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("post event templateUlike ");
            sb2.append(z);
            sb2.append(" id ");
            sb2.append(j);
            StringBuilderCache.release(sb2);
        }
    }

    public static void LIZ(C1338920kpz c1338920kpz, TrendCollectInfoStruct trendCollectInfoStruct, String str) {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(c1338920kpz, "<this>");
        if (trendCollectInfoStruct == null) {
            return;
        }
        String flashMobId = trendCollectInfoStruct.getFlashMobId();
        String str2 = "";
        if (flashMobId == null) {
            flashMobId = "";
        }
        C1338970kq4 c1338970kq4 = c1338920kpz.LJ;
        KProperty<?>[] kPropertyArr = C1338920kpz.LJJIJL;
        c1338970kq4.LIZJ(c1338920kpz, kPropertyArr[0], flashMobId);
        String flashMobTitle = trendCollectInfoStruct.getFlashMobTitle();
        if (flashMobTitle != null) {
            str2 = flashMobTitle;
        }
        c1338920kpz.LJFF.LIZJ(c1338920kpz, kPropertyArr[1], str2);
        c1338920kpz.LJI.LIZJ(c1338920kpz, kPropertyArr[2], trendCollectInfoStruct.getTrendsId());
        c1338920kpz.LJII.LIZJ(c1338920kpz, kPropertyArr[3], trendCollectInfoStruct.getMusicId());
        Long ugId = trendCollectInfoStruct.getUgId();
        String string3 = null;
        if (ugId != null) {
            string = ugId.toString();
        } else {
            string = null;
        }
        c1338920kpz.LJIIIIZZ.LIZJ(c1338920kpz, kPropertyArr[4], string);
        c1338920kpz.LJIIIZ.LIZJ(c1338920kpz, kPropertyArr[5], trendCollectInfoStruct.getOriginalItem());
        c1338920kpz.LJIIJ.LIZJ(c1338920kpz, kPropertyArr[6], str);
        Long majorUgId = trendCollectInfoStruct.getMajorUgId();
        if (majorUgId != null) {
            string2 = majorUgId.toString();
        } else {
            string2 = null;
        }
        c1338920kpz.LJIIJJI.LIZJ(c1338920kpz, kPropertyArr[7], string2);
        Long minorUgId = trendCollectInfoStruct.getMinorUgId();
        if (minorUgId != null) {
            string3 = minorUgId.toString();
        }
        c1338920kpz.LJIIL.LIZJ(c1338920kpz, kPropertyArr[8], string3);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x01f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(X.C1338920kpz r12, X.C1336050klM r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 511
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.trends.collect.TrendsCollectEnhanceUtils.LIZIZ(X.0kpz, X.0klM, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
