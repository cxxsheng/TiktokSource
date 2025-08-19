package com.ss.android.ugc.aweme.trade.goods.biz.common.cache;

import X.C1003490c6y;
import X.C1279410jI0;
import X.C16MR;
import X.C16O1;
import X.C16O9;
import X.C16W5;
import X.C20808416Nz;
import X.InterfaceC1913610zmu;
import X.InterfaceC1918100zu9;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.AwemeDitoReporter;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPage;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPageInfo;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.poi.bean.DetailEnterPage;
import com.ss.android.ugc.aweme.trade.goods.container.GoodsDetailBizContainerFragment;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes38.dex */
public class DefaultCachePageProvider implements C16MR {
    public static final List<String> LIZ;

    public long LJIIIZ() {
        return Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
    }

    public List<Map<String, String>> LJIIJ() {
        return null;
    }

    public List<String> LJIIIIZZ() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public List<String> LJIIJJI() {
        List<String> list = C1003490c6y.LIZIZ;
        return C1003490c6y.LIZIZ;
    }

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add("header");
        arrayList.add("body");
        arrayList.add("footer");
        arrayList.add("float");
        arrayList.add("background");
        arrayList.add("component");
        arrayList.add("root");
        arrayList.add("page");
        arrayList.add("container");
        arrayList.add("group");
        LIZ = arrayList;
    }

    @Override // X.C16MR
    public boolean LIZIZ(DetailEnterPage detailEnterPage) {
        Intrinsics.checkNotNullParameter(detailEnterPage, "detailEnterPage");
        return !LJIIIIZZ().isEmpty();
    }

    @Override // X.C16MR
    public boolean LIZLLL(InterfaceC1918100zu9 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LJIIJ() != null && (!r0.isEmpty()) && LJIIL(LJIILIIL(context))) {
            return false;
        }
        return true;
    }

    @Override // X.C16MR
    public C16O9 LJI(InterfaceC1918100zu9 context) {
        C16O1 c16o1LJII;
        Intrinsics.checkNotNullParameter(context, "context");
        Map<String, String> mapLJIILIIL = LJIILIIL(context);
        if (((LinkedHashMap) mapLJIILIIL).get("activity_id") != null && (c16o1LJII = LJII(mapLJIILIIL, new ALambdaS515S0200000_42(this, context, 94))) != null) {
            return new C16O9(c16o1LJII.LIZ, false, c16o1LJII.LIZIZ.LIZIZ, 2);
        }
        return null;
    }

    public static Map LJIILIIL(InterfaceC1918100zu9 interfaceC1918100zu9) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> map = interfaceC1918100zu9.getInfo().b1;
        for (Map.Entry<String, String> entry : interfaceC1918100zu9.g1().LLLZZIL().LIZ().entrySet()) {
            linkedHashMap.put(entry.getKey(), entry.getValue());
        }
        if (map != null) {
            for (Map.Entry entry2 : ((LinkedHashMap) map).entrySet()) {
                Object value = entry2.getValue();
                if (value != null) {
                    linkedHashMap.put(entry2.getKey(), value);
                }
            }
        }
        return linkedHashMap;
    }

    public final boolean LJIIL(Map<String, String> map) {
        List<Map<String, String>> listLJIIJ = LJIIJ();
        if (listLJIIJ == null || !(!listLJIIJ.isEmpty())) {
            return false;
        }
        Iterator<T> it = listLJIIJ.iterator();
        while (it.hasNext()) {
            Map map2 = (Map) it.next();
            int size = map2.size();
            int i = 0;
            for (Map.Entry entry : map2.entrySet()) {
                Object value = entry.getValue();
                String str = map.get(entry.getKey());
                if (value != null && str != null && Intrinsics.areEqual(value, str)) {
                    i++;
                }
            }
            if (i == size) {
                return true;
            }
        }
        return false;
    }

    @Override // X.C16MR
    public void LJFF(GoodsDetailBizContainerFragment context, DitoPage ditoPage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Map<String, String> mapLJIILIIL = LJIILIIL(context);
        String str = (String) ((LinkedHashMap) mapLJIILIIL).get("activity_id");
        if (str != null) {
            LJ(str, DetailEnterPage.GOODSDETAIL, mapLJIILIIL, ditoPage);
        }
    }

    public final C16O1 LJII(Map<String, String> params, Function1<? super C16O1, Unit> function1) {
        ConcurrentHashMap<InterfaceC1913610zmu, ConcurrentLinkedQueue<C16O1>> concurrentHashMap = C16W5.LIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        C16O1 c16o1LIZJ = C16W5.LIZJ(new C1003490c6y(AccountProxyService.userService().getCurUserId(), LJIIJJI(), params), new C20808416Nz((Integer) 2, "any", 4), AwemeDitoReporter.LIZ);
        if (c16o1LIZJ == null) {
            if (function1 != null) {
                function1.invoke(null);
            }
            return null;
        }
        if (function1 != null) {
            function1.invoke(c16o1LIZJ);
        }
        return c16o1LIZJ;
    }

    @Override // X.C16MR
    public DitoPage LIZ(String activityId, DetailEnterPage detailEnterPage, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(detailEnterPage, "detailEnterPage");
        Intrinsics.checkNotNullParameter(params, "params");
        C16O1 c16o1LJII = LJII(params, null);
        if (c16o1LJII == null) {
            return null;
        }
        return c16o1LJII.LIZ;
    }

    @Override // X.C16MR
    public final boolean LIZJ(String activityId, DetailEnterPage detailEnterPage, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(detailEnterPage, "detailEnterPage");
        Intrinsics.checkNotNullParameter(params, "params");
        return LJIIL(params);
    }

    @Override // X.C16MR
    public void LJ(String activityId, DetailEnterPage detailEnterPage, Map<String, String> params, DitoPage ditoPage) {
        Object obj;
        Map<String, DitoNode> nodes;
        Unit unit;
        JsonObject jsonObject;
        Map<String, Object> trackParams;
        Map<String, Object> data;
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(detailEnterPage, "detailEnterPage");
        Intrinsics.checkNotNullParameter(params, "params");
        C1003490c6y c1003490c6y = new C1003490c6y(AccountProxyService.userService().getCurUserId(), LJIIJJI(), params);
        if (ditoPage == null) {
            ConcurrentHashMap<InterfaceC1913610zmu, ConcurrentLinkedQueue<C16O1>> concurrentHashMap = C16W5.LIZ;
            C16W5.LIZ.remove(c1003490c6y);
            return;
        }
        DitoPageInfo pageInfo = ditoPage.getPageInfo();
        if (pageInfo != null && (data = pageInfo.getData()) != null) {
            obj = data.get("use_cache_render");
        } else {
            obj = null;
        }
        String string = StringsKt__StringsKt.trim((CharSequence) String.valueOf(obj)).toString();
        if ((Intrinsics.areEqual(string, "1.0") || Intrinsics.areEqual(string, ProfileManager.VERSION)) && !LJIIL(params) && (nodes = ditoPage.getNodes()) != null) {
            List<String> listLJIIIIZZ = LJIIIIZZ();
            if (!listLJIIIIZZ.isEmpty()) {
                DitoPageInfo pageInfo2 = ditoPage.getPageInfo();
                if (pageInfo2 != null && (trackParams = pageInfo2.getTrackParams()) != null) {
                    trackParams.put("track_params_from_cache", ProfileManager.VERSION);
                }
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(listLJIIIIZZ);
                arrayList.addAll(LIZ);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    DitoNode ditoNode = nodes.get(next);
                    if (ditoNode != null) {
                        C1279410jI0 data2 = ditoNode.getData();
                        if (data2 != null && (jsonObject = data2.LIZ) != null) {
                            jsonObject.addProperty("render_from_cache_data", ProfileManager.VERSION);
                        }
                        linkedHashMap.put(next, ditoNode);
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    arrayList2.add(unit);
                }
                DitoPage ditoPage2 = new DitoPage(ditoPage.getPageInfo(), ditoPage.getLayout(), linkedHashMap);
                ConcurrentHashMap<InterfaceC1913610zmu, ConcurrentLinkedQueue<C16O1>> concurrentHashMap2 = C16W5.LIZ;
                C16W5.LIZ(c1003490c6y, ditoPage2, new C20808416Nz(LJIIIZ(), (Integer) 2, detailEnterPage.detailEnterPage));
            }
        }
    }
}
