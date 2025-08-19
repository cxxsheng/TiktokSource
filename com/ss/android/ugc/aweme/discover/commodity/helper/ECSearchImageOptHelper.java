package com.ss.android.ugc.aweme.discover.commodity.helper;

import X.C1185490gqW;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.core.api.IECImageXService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.ies.abmock.ABManager;
import com.facebook.imagepipeline.common.Priority;
import com.ss.android.ugc.aweme.discover.commodity.helper.ECSearchImageOptHelper;
import com.ss.android.ugc.aweme.discover.commodity.settings.ECPhotoSearchPreloadImageAB;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityDynamicPatch;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ECSearchImageOptHelper {
    public static final ECSearchImageOptHelper LIZ = new ECSearchImageOptHelper();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(154));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(152));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(153));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy((ECSearchImageOptHelper$preloadImageEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.discover.commodity.helper.ECSearchImageOptHelper$preloadImageEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = true;
            if (!ABManager.getInstance().getBooleanValue(true, "ecom_search_image_opt", 31744, false) || ABManager.getInstance().getIntValue(true, "ecom_search_image_opt_config", 31744, 1) == 2) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy((ECSearchImageOptHelper$preloadAndThreadOptEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.discover.commodity.helper.ECSearchImageOptHelper$preloadAndThreadOptEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = true;
            if (ABManager.getInstance().getIntValue(true, "ecom_search_image_opt_config", 31744, 1) != 3) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
    public static final Map<String, Boolean> LJI = new LinkedHashMap();
    public static final List<C1185490gqW> LJII = new ArrayList();
    public static volatile boolean LJIIIIZZ;

    public final void LIZIZ() {
        if (LJIIIIZZ) {
            return;
        }
        ((ArrayList) LJII).clear();
        ((LinkedHashMap) LJI).clear();
    }

    public final void LJIIIIZZ(int i) {
        if (LJIIIZ("photo_search") && i >= 0) {
            ArrayList arrayList = (ArrayList) LJII;
            if (i < arrayList.size()) {
                arrayList.remove(i);
            }
        }
    }

    public static String LIZLLL(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -258875601) {
                if (iHashCode != 509935448) {
                    if (iHashCode != 1804085333 || !str.equals("photo_search")) {
                        return "columns_goods_view";
                    }
                    return "photo_search_view";
                }
                if (!str.equals("ecom_photo_single")) {
                    return "columns_goods_view";
                }
                return "photo_search_view";
            }
            if (!str.equals("ecom_photo")) {
                return "columns_goods_view";
            }
            return "photo_search_view";
        }
        return "columns_goods_view";
    }

    public static boolean LJIIIZ(String str) {
        if (!((Boolean) LJ.getValue()).booleanValue()) {
            return false;
        }
        if (!Intrinsics.areEqual(LIZLLL(str), "photo_search_view")) {
            return true;
        }
        return ((Boolean) ECPhotoSearchPreloadImageAB.LIZ.getValue()).booleanValue();
    }

    public final int LIZ(SearchAggregateCommodity searchAggregateCommodity) {
        Object objFirstOrNull;
        SearchCommodityDynamicPatch dynamicPatch;
        List<String> preloadImage;
        if (searchAggregateCommodity != null && (dynamicPatch = searchAggregateCommodity.getDynamicPatch()) != null && (preloadImage = dynamicPatch.getPreloadImage()) != null) {
            objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) preloadImage);
        } else {
            objFirstOrNull = null;
        }
        if (objFirstOrNull == null) {
            return 0;
        }
        Lazy lazy = LIZIZ;
        Object obj = ((LruCache) lazy.getValue()).get(objFirstOrNull);
        if (obj == null) {
            ((LruCache) lazy.getValue()).put(objFirstOrNull, Boolean.TRUE);
            return 1;
        }
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((LruCache) lazy.getValue()).put(objFirstOrNull, Boolean.FALSE);
            return 0;
        }
        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
            return 0;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void LIZJ(String str, List list) {
        String str2;
        List<String> preloadImage;
        if (LJIIIZ(str) && list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                SearchAggregateCommodity searchAggregateCommodity = (SearchAggregateCommodity) it.next();
                List<C1185490gqW> list2 = LJII;
                SearchCommodityDynamicPatch dynamicPatch = searchAggregateCommodity.getDynamicPatch();
                if (dynamicPatch != null && (preloadImage = dynamicPatch.getPreloadImage()) != null) {
                    str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) preloadImage);
                } else {
                    str2 = null;
                }
                ((ArrayList) list2).add(new C1185490gqW(str2));
            }
        }
    }

    public final void LJ(int i, List list) {
        String str;
        List<String> preloadImage;
        if (!LJIIIZ("photo_search")) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                SearchCommodityDynamicPatch dynamicPatch = ((SearchAggregateCommodity) it.next()).getDynamicPatch();
                if (dynamicPatch != null && (preloadImage = dynamicPatch.getPreloadImage()) != null) {
                    str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) preloadImage);
                } else {
                    str = null;
                }
                arrayList.add(new C1185490gqW(str));
            }
        }
        ArrayList arrayList2 = (ArrayList) LJII;
        int size = arrayList2.size();
        if (i >= 0 && i <= size && arrayList.size() > 0) {
            arrayList2.addAll(i, arrayList);
        }
    }

    public final void LJI(String str, List list) {
        String str2;
        List<String> preloadImage;
        if (!LJIIIZ(str) || list == null) {
            return;
        }
        LJIIIIZZ = true;
        ((ArrayList) LJII).clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            SearchAggregateCommodity searchAggregateCommodity = (SearchAggregateCommodity) it.next();
            List<C1185490gqW> list2 = LJII;
            SearchCommodityDynamicPatch dynamicPatch = searchAggregateCommodity.getDynamicPatch();
            if (dynamicPatch != null && (preloadImage = dynamicPatch.getPreloadImage()) != null) {
                str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) preloadImage);
            } else {
                str2 = null;
            }
            ((ArrayList) list2).add(new C1185490gqW(str2));
        }
        Iterator it2 = ((ArrayList) LJII).iterator();
        int i = 0;
        while (it2.hasNext()) {
            int i2 = i + 1;
            C1185490gqW c1185490gqW = (C1185490gqW) it2.next();
            if (i >= ((Number) LIZJ.getValue()).intValue()) {
                break;
            }
            c1185490gqW.LIZIZ = true;
            LJFF(i, c1185490gqW.LIZ, str, false);
            i = i2;
        }
        LJIIIIZZ = false;
    }

    public final void LJII(int i, String str) {
        int iIntValue;
        C1185490gqW c1185490gqW;
        if (!LJIIIZ(str)) {
            return;
        }
        if ((!((Boolean) LJFF.getValue()).booleanValue() || i > 6) && !LJIIIIZZ && ((ArrayList) LJII).size() > i && 1 <= (iIntValue = ((Number) LIZLLL.getValue()).intValue())) {
            int i2 = 1;
            while (true) {
                List<C1185490gqW> list = LJII;
                int i3 = i + i2;
                if (((ArrayList) list).size() > i3 && (c1185490gqW = (C1185490gqW) CollectionsKt___CollectionsKt.getOrNull(list, i3)) != null && !c1185490gqW.LIZIZ) {
                    c1185490gqW.LIZIZ = true;
                    LJFF(i3, c1185490gqW.LIZ, str, true);
                }
                if (i2 != iIntValue) {
                    i2++;
                } else {
                    return;
                }
            }
        }
    }

    public static void LJFF(int i, final String str, final String str2, boolean z) {
        if (str != null && str.length() != 0) {
            Map<String, Boolean> map = LJI;
            Object obj = ((LinkedHashMap) map).get(str);
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(obj, bool)) {
                map.put(str, bool);
                if (z && ((Boolean) LJFF.getValue()).booleanValue()) {
                    ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: X.0gqV
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            IECImageXService iECImageXService = (IECImageXService) ECSdk.INSTANCE.getService(IECImageXService.class);
                            if (iECImageXService != null) {
                                String str3 = str;
                                Priority priority = Priority.IMMEDIATE;
                                ECSearchImageOptHelper eCSearchImageOptHelper = ECSearchImageOptHelper.LIZ;
                                iECImageXService.preloadImage(str3, priority, "ec_search", ECSearchImageOptHelper.LIZLLL(str2), new HashMap<>(), true, null, null, null, null);
                            }
                        }
                    });
                    return;
                }
                Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()));
                IECImageXService iECImageXService = (IECImageXService) ECSdk.INSTANCE.getService(IECImageXService.class);
                if (iECImageXService == null) {
                    return;
                }
                iECImageXService.preloadImage(str, Priority.IMMEDIATE, "ec_search", LIZLLL(str2), new HashMap<>(), true, null, null, null, null);
            }
        }
    }
}
