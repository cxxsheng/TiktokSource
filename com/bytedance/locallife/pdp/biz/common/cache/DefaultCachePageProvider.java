package com.bytedance.locallife.pdp.biz.common.cache;

import X.C1003500c6z;
import X.C1279420jI1;
import X.C16MP;
import X.C16O2;
import X.C16O8;
import X.C16W6;
import X.C20808016Nv;
import X.InterfaceC1913620zmv;
import X.InterfaceC1916910zsE;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.common.reporter.DitoCommonReporter;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.dito.data.DitoPage;
import com.bytedance.locallife.dito.data.DitoPageInfo;
import com.bytedance.locallife.pdp.container.GoodsDetailBizContainerFragment;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.poi.bean.DetailEnterPage;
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
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes38.dex */
public class DefaultCachePageProvider implements C16MP {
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
        List<String> list = C1003500c6z.LIZIZ;
        return C1003500c6z.LIZIZ;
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

    @Override // X.C16MP
    public boolean LIZIZ(DetailEnterPage detailEnterPage) {
        Intrinsics.checkNotNullParameter(detailEnterPage, "detailEnterPage");
        return !LJIIIIZZ().isEmpty();
    }

    @Override // X.C16MP
    public C16O8 LIZLLL(InterfaceC1916910zsE context) {
        C16O2 c16o2LJII;
        Intrinsics.checkNotNullParameter(context, "context");
        Map<String, String> mapLJIILIIL = LJIILIIL(context);
        if (((LinkedHashMap) mapLJIILIIL).get("activity_id") != null && (c16o2LJII = LJII(mapLJIILIIL, new ALambdaS515S0200000_42(this, context, 26))) != null) {
            DitoPage ditoPage = c16o2LJII.LIZ;
            C20808016Nv c20808016Nv = c16o2LJII.LIZIZ;
            return new C16O8(ditoPage, false, c20808016Nv.LIZIZ, c20808016Nv.LIZLLL, 2);
        }
        return null;
    }

    @Override // X.C16MP
    public boolean LJFF(InterfaceC1916910zsE context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LJIIJ() != null && (!r0.isEmpty()) && LJIIL(LJIILIIL(context))) {
            return false;
        }
        return true;
    }

    public static Map LJIILIIL(InterfaceC1916910zsE interfaceC1916910zsE) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> map = interfaceC1916910zsE.getInfo().g1;
        for (Map.Entry<String, String> entry : interfaceC1916910zsE.g1().LLLZZIL().LIZ().entrySet()) {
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

    @Override // X.C16MP
    public void LJI(GoodsDetailBizContainerFragment context, DitoPage ditoPage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Map<String, String> mapLJIILIIL = LJIILIIL(context);
        String str = (String) ((LinkedHashMap) mapLJIILIIL).get("activity_id");
        if (str != null) {
            LJ(str, DetailEnterPage.GOODSDETAIL, mapLJIILIIL, ditoPage, MapsKt__MapsKt.emptyMap());
        }
    }

    public final C16O2 LJII(Map<String, String> params, Function1<? super C16O2, Unit> function1) {
        ConcurrentHashMap<InterfaceC1913620zmv, ConcurrentLinkedQueue<C16O2>> concurrentHashMap = C16W6.LIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        C16O2 c16o2LIZJ = C16W6.LIZJ(new C1003500c6z(HostServiceUtilsKt.LJI().getUid(), LJIIJJI(), params), new C20808016Nv((Integer) 2, "any", 0L, 12), DitoCommonReporter.LIZ);
        if (c16o2LIZJ == null) {
            if (function1 != null) {
                function1.invoke(null);
            }
            return null;
        }
        if (function1 != null) {
            function1.invoke(c16o2LIZJ);
        }
        return c16o2LIZJ;
    }

    @Override // X.C16MP
    public DitoPage LIZ(String activityId, DetailEnterPage detailEnterPage, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(detailEnterPage, "detailEnterPage");
        Intrinsics.checkNotNullParameter(params, "params");
        C16O2 c16o2LJII = LJII(params, null);
        if (c16o2LJII == null) {
            return null;
        }
        return c16o2LJII.LIZ;
    }

    @Override // X.C16MP
    public final boolean LIZJ(String activityId, DetailEnterPage detailEnterPage, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(detailEnterPage, "detailEnterPage");
        Intrinsics.checkNotNullParameter(params, "params");
        return LJIIL(params);
    }

    @Override // X.C16MP
    public void LJ(String activityId, DetailEnterPage detailEnterPage, Map<String, String> params, DitoPage ditoPage, Map<String, String> map) {
        Object obj;
        Map<String, DitoNode> nodes;
        String str;
        String str2;
        Unit unit;
        JsonObject jsonObject;
        Map<String, Object> trackParams;
        Map<String, Object> data;
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(detailEnterPage, "detailEnterPage");
        Intrinsics.checkNotNullParameter(params, "params");
        C1003500c6z c1003500c6z = new C1003500c6z(HostServiceUtilsKt.LJI().getUid(), LJIIJJI(), params);
        if (ditoPage == null) {
            ConcurrentHashMap<InterfaceC1913620zmv, ConcurrentLinkedQueue<C16O2>> concurrentHashMap = C16W6.LIZ;
            C16W6.LIZ.remove(c1003500c6z);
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
                        C1279420jI1 data2 = ditoNode.getData();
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
                if (map == null || (str = map.get("from_scene")) == null) {
                    str = detailEnterPage.detailEnterPage;
                }
                if (map == null || (str2 = map.get("from_sub_scene")) == null) {
                    str2 = "";
                }
                ConcurrentHashMap<InterfaceC1913620zmv, ConcurrentLinkedQueue<C16O2>> concurrentHashMap2 = C16W6.LIZ;
                C16W6.LIZ(c1003500c6z, ditoPage2, new C20808016Nv(LJIIIZ(), str, (Integer) 2, str2));
            }
        }
    }
}
