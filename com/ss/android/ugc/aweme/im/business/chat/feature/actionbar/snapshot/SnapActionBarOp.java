package com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.snapshot;

import X.C1721670unK;
import X.C1721850unc;
import X.C1721920unj;
import X.C1748690vUu;
import X.C1754050vdY;
import X.C20437814rN;
import X.C20440214rl;
import X.C503630JiI;
import X.C522410KUa;
import X.InterfaceC20452714tm;
import com.bytedance.ies.im.core.api.account.AccountChangeType;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.resource.ActionbarButtonConf;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS127S1000000_34;
import kotlin.jvm.internal.ALambdaS210S1100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SnapActionBarOp implements InterfaceC20452714tm {
    public static final SnapActionBarOp a;
    public static final ConcurrentHashMap<String, List<C1721670unK>> b;

    static {
        SnapActionBarOp snapActionBarOp = new SnapActionBarOp();
        a = snapActionBarOp;
        b = new ConcurrentHashMap<>();
        C20437814rN.LIZ().LIZ(snapActionBarOp);
        new ConcurrentHashMap();
    }

    public final void LIZIZ(String convId) {
        Intrinsics.checkNotNullParameter(convId, "convId");
        C503630JiI.LIZIZ("SnapActionBarOp_prefetch", new ALambdaS127S1000000_34(convId, 0));
    }

    public final List<C1721670unK> LIZ(String convId) {
        Intrinsics.checkNotNullParameter(convId, "convId");
        ConcurrentHashMap<String, List<C1721670unK>> concurrentHashMap = b;
        if (concurrentHashMap.containsKey(convId)) {
            List<C1721670unK> list = concurrentHashMap.get(convId);
            if (list == null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            return list;
        }
        Keva keva = C1754050vdY.LJ().LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("snap_action_bar_data_");
        sb.append(convId);
        List<C1721920unj> list2 = (List) GsonUtil.LJIIIIZZ(keva.getString(StringBuilderCache.release(sb), ""), new TypeToken<List<? extends C1721920unj>>() { // from class: X.0unk
        }.getType());
        if (list2 != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            for (C1721920unj c1721920unj : list2) {
                Intrinsics.checkNotNullParameter(c1721920unj, "<this>");
                C1721670unK c1721670unK = new C1721670unK(0);
                c1721670unK.LJFF = c1721920unj.LJ();
                String strLJFF = c1721920unj.LJFF();
                if (strLJFF == null) {
                    strLJFF = "";
                }
                c1721670unK.LJI = strLJFF;
                String strLJII = c1721920unj.LJII();
                if (strLJII == null) {
                    strLJII = "";
                }
                c1721670unK.LJIIL = strLJII;
                String strLJI = c1721920unj.LJI();
                if (strLJI == null) {
                    strLJI = "";
                }
                c1721670unK.LJIIJ = strLJI;
                String strLIZIZ = c1721920unj.LIZIZ();
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                c1721670unK.LJIILIIL = strLIZIZ;
                String strLIZ = c1721920unj.LIZ();
                if (strLIZ == null) {
                    strLIZ = "";
                }
                c1721670unK.LJIIJJI = strLIZ;
                c1721670unK.LJIILJJIL = c1721920unj.LIZJ();
                c1721670unK.LJJII = new C1721850unc(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, CollectionsKt__CollectionsJVMKt.listOf(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("countdown_end", String.valueOf(c1721920unj.LIZLLL())))), null, null, new ActionbarButtonConf(), 29360126);
                arrayList.add(c1721670unK);
            }
            if (C1748690vUu.LIZIZ(arrayList)) {
                b.put(convId, arrayList);
                return arrayList;
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC20452714tm
    public final void onAccountChange(AccountChangeType type, C20440214rl c20440214rl) {
        Intrinsics.checkNotNullParameter(type, "type");
        b.clear();
    }

    public static void LIZJ(String convId, List actionBarDataList) {
        String str;
        List<Map<String, String>> list;
        Map map;
        Intrinsics.checkNotNullParameter(convId, "convId");
        Intrinsics.checkNotNullParameter(actionBarDataList, "actionBarDataList");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(actionBarDataList, 10));
        Iterator it = actionBarDataList.iterator();
        while (it.hasNext()) {
            C1721670unK c1721670unK = (C1721670unK) it.next();
            Intrinsics.checkNotNullParameter(c1721670unK, "<this>");
            UrlModel urlModel = c1721670unK.LJFF;
            String str2 = c1721670unK.LJI;
            String str3 = c1721670unK.LJIIL;
            String str4 = c1721670unK.LJIIJ;
            String str5 = c1721670unK.LJIILIIL;
            String str6 = c1721670unK.LJIIJJI;
            C1721850unc c1721850unc = c1721670unK.LJJII;
            if (c1721850unc != null && (list = c1721850unc.LJIJJLI) != null && (map = (Map) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null) {
                str = (String) map.get("countdown_end");
            } else {
                str = null;
            }
            arrayList.add(new C1721920unj(urlModel, str2, str3, str4, str5, str6, C522410KUa.LJ(str), c1721670unK.LJIILJJIL));
        }
        C503630JiI.LIZIZ("SnapActionBarOp_save", new ALambdaS210S1100000_34(convId, (String) arrayList, (List<C1721920unj>) 0));
    }
}
