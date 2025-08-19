package com.bytedance.android.shopping.mall.homepage.tools;

import X.C585850Mrc;
import X.C585890Mrg;
import X.C586480Msd;
import X.C587130Mtg;
import X.C587140Mth;
import X.C587210Mto;
import X.C587240Mtr;
import X.C587360Mu3;
import X.C587370Mu4;
import X.C588060MvB;
import android.util.LruCache;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.View;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.data.ECHybridDataEngine;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkVO;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.ECHybridListItemType;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListSectionVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListStyleVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.entity.ECSectionOperationType;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.shopping.api.mall.model.BffBizInfo;
import com.bytedance.android.shopping.api.mall.model.HomePageBffDTO;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import com.bytedance.android.shopping.mall.homepage.tools.ECMallFavoriteSectionHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS237S0300000_14;
import kotlin.jvm.internal.ALambdaS46S1300000_14;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECMallFavoriteSectionHelper {
    public static final Lazy<List<String>> LJJII = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(339));
    public static final Lazy<C585890Mrg> LJJIII = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(340));
    public final int LIZ;
    public final String LIZIZ;
    public final Long LIZJ;
    public View LJIIIZ;
    public int LJIIZILJ;
    public String LJIJ;
    public String LJIJI;
    public ECHybridDataEngine LJIJJ;
    public C588060MvB LJIJJLI;
    public int LJIL;
    public String LJJ;
    public List<C586480Msd> LJJI;
    public Boolean LJJIFFI;
    public final Map<String, C587360Mu3<String>> LIZLLL = new LinkedHashMap();
    public final Map<String, C587360Mu3<String>> LJ = new LinkedHashMap();
    public final WeakHashMap<String, C587140Mth> LJFF = new WeakHashMap<>();
    public final Map<String, Map<String, C587360Mu3<String>>> LJI = new LinkedHashMap();
    public final Map<String, LimitedCapacityMap<String, Long>> LJII = new LinkedHashMap();
    public final Map<Integer, ECHybridListSectionVO> LJIIIIZZ = new LinkedHashMap();
    public final SparseArray<List<ECHybridListSectionVO>> LJIIJ = new SparseArray<>();
    public final SparseArray<C587210Mto> LJIIJJI = new SparseArray<>();
    public final SparseBooleanArray LJIIL = new SparseBooleanArray();
    public final SparseBooleanArray LJIILIIL = new SparseBooleanArray();
    public final Lazy LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(342));
    public final Lazy LJIILL = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(341));
    public final C587370Mu4<String> LJIILLIIL = new C587370Mu4<>();

    public final C587240Mtr LJIILJJIL() {
        return (C587240Mtr) this.LJIILJJIL.getValue();
    }

    public final void LJFF() {
        this.LJIIL.clear();
        this.LJIILIIL.clear();
        this.LJIIJJI.clear();
        this.LJIIJ.clear();
        ((LinkedHashMap) this.LJIIIIZZ).clear();
        this.LJJI = null;
        this.LJIIIZ = null;
        this.LJJIFFI = null;
        this.LJIL = 0;
    }

    public final Map<String, String> LJII() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) this.LIZLLL).entrySet()) {
            linkedHashMap.put(entry.getKey(), CollectionsKt___CollectionsKt.joinToString$default(((LruCache) entry.getValue()).snapshot().keySet(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        }
        return linkedHashMap;
    }

    public final boolean LJIIIZ() {
        ECHybridListSectionVO eCHybridListSectionVO;
        ArrayList<ECHybridListItemVO> items;
        ECHybridListItemVO eCHybridListItemVO;
        JSONObject jSONObjectOrNull;
        Boolean bool;
        Boolean bool2 = this.LJJIFFI;
        if (bool2 != null) {
            return bool2.booleanValue();
        }
        Map.Entry entry = (Map.Entry) CollectionsKt___CollectionsKt.firstOrNull(((LinkedHashMap) this.LJIIIIZZ).entrySet());
        boolean zBooleanValue = false;
        if (entry != null && (eCHybridListSectionVO = (ECHybridListSectionVO) entry.getValue()) != null && (items = eCHybridListSectionVO.getItems()) != null && (eCHybridListItemVO = (ECHybridListItemVO) CollectionsKt___CollectionsKt.firstOrNull((List) items)) != null) {
            try {
                String strLJIIIIZZ = eCHybridListItemVO.LJIIIIZZ();
                if (strLJIIIIZZ == null || (jSONObjectOrNull = ECHybridGsonUtilKt.toJSONObjectOrNull(strLJIIIIZZ)) == null) {
                    return false;
                }
                Object objOpt = jSONObjectOrNull.opt("support_slide");
                if (objOpt instanceof Boolean) {
                    bool = (Boolean) objOpt;
                } else {
                    bool = null;
                }
                this.LJJIFFI = bool;
                if (bool == null) {
                    return false;
                }
                zBooleanValue = bool.booleanValue();
                return zBooleanValue;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.t.ecm8", "enasltswtab", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return zBooleanValue;
    }

    public final Map<String, String> LJI() {
        Integer numLIZLLL;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) this.LJII).entrySet()) {
            Object key = entry.getKey();
            LimitedCapacityMap limitedCapacityMap = (LimitedCapacityMap) entry.getValue();
            if (Intrinsics.areEqual(key, "product_filters")) {
                numLIZLLL = C585850Mrc.LIZ().LIZLLL();
            } else if (Intrinsics.areEqual(key, "live_filters")) {
                numLIZLLL = C585850Mrc.LIZ().LIZIZ();
            }
            if (numLIZLLL != null && numLIZLLL.intValue() > 0) {
                int iIntValue = numLIZLLL.intValue();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry2 : limitedCapacityMap.entrySet()) {
                    if (System.currentTimeMillis() - ((Number) entry2.getValue()).longValue() > iIntValue * 1000) {
                        linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                    }
                }
                ArrayList arrayList = new ArrayList(linkedHashMap2.size());
                Iterator it = linkedHashMap2.entrySet().iterator();
                while (it.hasNext()) {
                    arrayList.add(((Map.Entry) it.next()).getKey());
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    limitedCapacityMap.remove(it2.next());
                }
                Set setEntrySet = limitedCapacityMap.entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                linkedHashMap.put(key, CollectionsKt___CollectionsKt.joinToString$default(setEntrySet, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, (ECMallFavoriteSectionHelper$collectExposureFilters$1$2$2) new Function1<Map.Entry<String, Long>, CharSequence>() { // from class: com.bytedance.android.shopping.mall.homepage.tools.ECMallFavoriteSectionHelper$collectExposureFilters$1$2$2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ CharSequence invoke(Map.Entry<String, Long> entry3) {
                        Map.Entry<String, Long> it3 = entry3;
                        Intrinsics.checkNotNullParameter(it3, "it");
                        String key2 = it3.getKey();
                        Intrinsics.checkNotNullExpressionValue(key2, "<get-key>(...)");
                        return key2;
                    }
                }, 30, null));
            }
        }
        return linkedHashMap;
    }

    public final List<C586480Msd> LJIILL() {
        boolean z;
        ECHybridListSectionVO eCHybridListSectionVO;
        ArrayList<ECHybridListItemVO> items;
        ECHybridListItemVO eCHybridListItemVO;
        JSONObject jSONObjectOrNull;
        JSONArray jSONArray;
        List<Object> list;
        int iIntValue;
        boolean z2 = false;
        if (this.LJJI != null && (!r0.isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return this.LJJI;
        }
        Map.Entry entry = (Map.Entry) CollectionsKt___CollectionsKt.firstOrNull(((LinkedHashMap) this.LJIIIIZZ).entrySet());
        if (entry != null && (eCHybridListSectionVO = (ECHybridListSectionVO) entry.getValue()) != null && (items = eCHybridListSectionVO.getItems()) != null && (eCHybridListItemVO = (ECHybridListItemVO) CollectionsKt___CollectionsKt.firstOrNull((List) items)) != null) {
            try {
                String strLJIIIIZZ = eCHybridListItemVO.LJIIIIZZ();
                if (strLJIIIIZZ != null && (jSONObjectOrNull = ECHybridGsonUtilKt.toJSONObjectOrNull(strLJIIIIZZ)) != null) {
                    Object objOpt = jSONObjectOrNull.opt("mall_belt_tab_list");
                    if (objOpt instanceof JSONArray) {
                        jSONArray = (JSONArray) objOpt;
                    } else {
                        jSONArray = null;
                    }
                    this.LJJI = new ArrayList();
                    if (jSONArray != null && (list = BtmExtKt.toList(jSONArray)) != null) {
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(ECHybridGsonUtilKt.toJSONObject(it.next()));
                        }
                        Iterator it2 = arrayList.iterator();
                        int i = 0;
                        while (it2.hasNext()) {
                            Object next = it2.next();
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            JSONObject jSONObject = (JSONObject) next;
                            List<C586480Msd> list2 = this.LJJI;
                            if (list2 != null) {
                                String strOptString = jSONObject.optString("tab_id", "");
                                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strOptString);
                                if (intOrNull != null) {
                                    iIntValue = intOrNull.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                list2.add(new C586480Msd(iIntValue, i, Integer.valueOf(jSONObject.optInt("tab_type")), jSONObject.optString("name", "")));
                            }
                            i = i2;
                        }
                    }
                    if (this.LJJI != null && (!r0.isEmpty())) {
                        z2 = true;
                    }
                    if (z2) {
                        return this.LJJI;
                    }
                }
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.t.ecm8", "gtabli", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public final int LJIIJ(int i) {
        C587210Mto c587210Mto = this.LJIIJJI.get(i);
        if (c587210Mto != null) {
            return c587210Mto.LIZIZ;
        }
        return 0;
    }

    public final boolean LJIIL(int i) {
        C587210Mto c587210Mto = this.LJIIJJI.get(i);
        if (c587210Mto != null) {
            return c587210Mto.LIZJ;
        }
        return true;
    }

    public final int LJIILIIL(int i) {
        C587210Mto c587210Mto = this.LJIIJJI.get(i);
        if (c587210Mto != null) {
            return c587210Mto.LIZ;
        }
        return 0;
    }

    public static void LJJI(ECHybridListEngine eCHybridListEngine) {
        BaseViewHolder baseViewHolderFindViewHolderById;
        if (eCHybridListEngine != null && (baseViewHolderFindViewHolderById = eCHybridListEngine.findViewHolderById("category_tab_section", "category_tab_section")) != null) {
            Integer numValueOf = Integer.valueOf(baseViewHolderFindViewHolderById.getLayoutPosition());
            if (numValueOf.intValue() > 0) {
                eCHybridListEngine.getRecyclerView().scrollToPosition(numValueOf.intValue());
            }
        }
    }

    public final void LIZIZ(String filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        LJIIIIZZ("filters");
        if (filter.length() > 0) {
            C587360Mu3 c587360Mu3 = (C587360Mu3) ((LinkedHashMap) this.LIZLLL).get("filters");
            if (c587360Mu3 != null) {
                c587360Mu3.LIZ(filter);
            }
            C587360Mu3 c587360Mu32 = (C587360Mu3) ((LinkedHashMap) this.LJ).get("filters");
            if (c587360Mu32 != null) {
                c587360Mu32.LIZ(filter);
            }
        }
    }

    public final void LJIIIIZZ(String str) {
        if (!this.LIZLLL.containsKey(str)) {
            this.LIZLLL.put(str, new C587360Mu3<>(this.LIZ));
            this.LJ.put(str, new C587360Mu3<>(this.LIZ));
        }
    }

    public final void LJIJI(int i) {
        int i2;
        List<C586480Msd> listLJIILL = LJIILL();
        if (listLJIILL == null) {
            return;
        }
        Iterator<C586480Msd> it = listLJIILL.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            if (it.next().LIZ == i) {
                if (i3 >= 0 && listLJIILL.size() > (i2 = i3 + 1)) {
                    LJIJ(listLJIILL.get(i2).LIZ, null, null, true);
                    return;
                }
                return;
            }
            i3++;
        }
    }

    public final void LJIJJ(int i) {
        this.LJIIL.delete(i);
        this.LJIILIIL.delete(i);
        this.LJIIJJI.delete(i);
        this.LJIIJ.remove(i);
        this.LJIIIIZZ.remove(Integer.valueOf(i));
        if (this.LJIIIIZZ.isEmpty()) {
            this.LJIIIZ = null;
        }
    }

    public final void LJIJJLI(String filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        LruCache lruCache = (LruCache) ((LinkedHashMap) this.LIZLLL).get("filters");
        if (lruCache != null) {
            lruCache.remove(filter);
        }
        LruCache lruCache2 = (LruCache) ((LinkedHashMap) this.LJ).get("filters");
        if (lruCache2 != null) {
            lruCache2.remove(filter);
        }
    }

    public final void LJJIIJZLJL(HomePageDTO homePageDTO) {
        ECHybridListDTO feed;
        Map<String, String> extra;
        String str;
        Map<String, Object> dynamicParams;
        String str2;
        if (homePageDTO != null) {
            HomePageBffDTO bff = homePageDTO.getBff();
            if (bff != null && (dynamicParams = bff.getDynamicParams()) != null) {
                Object obj = dynamicParams.get("post_back");
                if (obj instanceof String) {
                    str2 = (String) obj;
                } else {
                    str2 = null;
                }
                this.LJIJ = str2;
            }
            HomePageBffDTO bff2 = homePageDTO.getBff();
            if (bff2 != null && (feed = bff2.getFeed()) != null && (extra = feed.getExtra()) != null && (str = extra.get("session_id")) != null) {
                this.LJJ = str;
            }
        }
    }

    public final void LIZJ(String tabId, String filter) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(filter, "filter");
        C587360Mu3<String> c587360Mu3LJIIJJI = LJIIJJI(tabId, "filters");
        if (filter.length() > 0) {
            c587360Mu3LJIIJJI.LIZ(filter);
        }
    }

    public final void LIZ(String key, String filter) {
        Integer numLIZJ;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(filter, "filter");
        if (!this.LJII.containsKey(key)) {
            if (Intrinsics.areEqual(key, "product_filters")) {
                numLIZJ = C585850Mrc.LIZ().LJ();
            } else if (Intrinsics.areEqual(key, "live_filters")) {
                numLIZJ = C585850Mrc.LIZ().LIZJ();
            }
            if (numLIZJ != null && numLIZJ.intValue() > 0) {
                this.LJII.put(key, new LimitedCapacityMap<>(numLIZJ.intValue()));
            }
        }
        LimitedCapacityMap limitedCapacityMap = (LimitedCapacityMap) ((LinkedHashMap) this.LJII).get(key);
        if (limitedCapacityMap != null && filter.length() > 0) {
            limitedCapacityMap.put(filter, Long.valueOf(System.currentTimeMillis()));
        }
    }

    public final void LJ(String key, Set<String> filters) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(filters, "filters");
        LJIIIIZZ(key);
        for (String str : filters) {
            if (str.length() > 0) {
                C587360Mu3 c587360Mu3 = (C587360Mu3) ((LinkedHashMap) this.LIZLLL).get(key);
                if (c587360Mu3 != null) {
                    c587360Mu3.LIZ(str);
                }
                C587360Mu3 c587360Mu32 = (C587360Mu3) ((LinkedHashMap) this.LJ).get(key);
                if (c587360Mu32 != null) {
                    c587360Mu32.LIZ(str);
                }
            }
        }
    }

    public final C587360Mu3<String> LJIIJJI(String str, String str2) {
        Map map;
        C587360Mu3<String> c587360Mu3;
        if (!this.LJI.containsKey(str)) {
            this.LJI.put(str, new LinkedHashMap());
        }
        Map map2 = (Map) ((LinkedHashMap) this.LJI).get(str);
        if ((map2 == null || !map2.containsKey(str2)) && (map = (Map) ((LinkedHashMap) this.LJI).get(str)) != null) {
            map.put(str2, new C587360Mu3(this.LIZ));
        }
        Map map3 = (Map) ((LinkedHashMap) this.LJI).get(str);
        if (map3 != null && (c587360Mu3 = (C587360Mu3) map3.get(str2)) != null) {
            return c587360Mu3;
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    public final void LJJIIJ(HomePageDTO homePageDTO, final int i) {
        HomePageBffDTO bff;
        final BffBizInfo bizInfo;
        int iIntValue;
        final Set<String> mutableSet;
        LJJIIJZLJL(homePageDTO);
        if (homePageDTO != null && (bff = homePageDTO.getBff()) != null && (bizInfo = bff.getBizInfo()) != null) {
            List<String> filters = bizInfo.getFilters();
            if (filters != null && (mutableSet = CollectionsKt___CollectionsKt.toMutableSet(filters)) != null) {
                LJ("filters", mutableSet);
                LIZLLL(String.valueOf(this.LJIL), "filters", mutableSet);
                if (((Boolean) this.LJIILL.getValue()).booleanValue()) {
                    ECHybrid.INSTANCE.getClass();
                    ECHybrid.LIZIZ().submit(new Runnable() { // from class: X.0Mtf
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.lang.Runnable
                        public final void run() {
                            Map mapSnapshot;
                            C587140Mth c587140Mth;
                            ECMallFavoriteSectionHelper eCMallFavoriteSectionHelper = this.a;
                            Set<String> set = mutableSet;
                            int i2 = i;
                            String requestId = bizInfo.getRequestId();
                            if (requestId == null) {
                                requestId = "";
                            }
                            LruCache lruCache = (LruCache) ((LinkedHashMap) eCMallFavoriteSectionHelper.LJ).get("filters");
                            if (lruCache != null && (mapSnapshot = lruCache.snapshot()) != null) {
                                for (Object obj : set) {
                                    if (mapSnapshot.containsKey(obj) && (c587140Mth = eCMallFavoriteSectionHelper.LJFF.get(obj)) != null) {
                                        long jCurrentTimeMillis = System.currentTimeMillis() - c587140Mth.LIZ;
                                        int i3 = i2 - c587140Mth.LIZIZ;
                                        String str = c587140Mth.LIZJ;
                                        try {
                                            JSONObject jSONObject = new JSONObject();
                                            jSONObject.putOpt("session_id", eCMallFavoriteSectionHelper.LJJ);
                                            jSONObject.putOpt("repeat_timestamp", Long.valueOf(jCurrentTimeMillis));
                                            jSONObject.putOpt("repeat_page_num_delta", Integer.valueOf(i3));
                                            jSONObject.putOpt("res_version", eCMallFavoriteSectionHelper.LIZJ);
                                            jSONObject.putOpt("page_name", eCMallFavoriteSectionHelper.LIZIZ);
                                            jSONObject.putOpt("log_id1", str);
                                            jSONObject.putOpt("log_id2", requestId);
                                            jSONObject.putOpt("filter_id", obj);
                                            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("ies_ecommerce_client_gyl_repeat_error", jSONObject, "com.bytedance.android.shopping.mall.homepage.tools.ECMallFavoriteSectionHelper", "com.bytedance.android.shopping.mall.homepage.tools.ECMallFavoriteSectionHelper", "reportFilterRepeat", "(Ljava/lang/String;JILjava/lang/String;Ljava/lang/String;)V", "0");
                                            Result.m1866constructorimpl(Unit.INSTANCE);
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.t.ecm8", "rfilrep7", "java/lang/Throwable", ProfileManager.VERSION);
                                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                                        }
                                    }
                                    eCMallFavoriteSectionHelper.LJFF.put(obj, new C587140Mth(System.currentTimeMillis(), i2, requestId));
                                }
                            }
                        }
                    });
                }
            }
            Integer offset = bizInfo.getOffset();
            if (offset != null) {
                iIntValue = offset.intValue();
            } else {
                iIntValue = 0;
            }
            this.LJIIZILJ = iIntValue;
            this.LJIJI = bizInfo.getRequestId();
        }
    }

    public final void LIZLLL(String tabId, String key, Set<String> filters) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(filters, "filters");
        C587360Mu3<String> c587360Mu3LJIIJJI = LJIIJJI(tabId, key);
        for (String str : filters) {
            if (str.length() > 0) {
                c587360Mu3LJIIJJI.LIZ(str);
            }
        }
    }

    public ECMallFavoriteSectionHelper(Long l, String str, int i) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIZILJ(int i, ECHybridListEngine eCHybridListEngine, List sections) {
        Object obj;
        boolean z;
        ArrayList<ECHybridListItemVO> items;
        Intrinsics.checkNotNullParameter(sections, "sections");
        Iterator it = sections.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((ECHybridListSectionVO) next).getSectionId(), "category_tab_section")) {
                if (next != null) {
                    this.LJIIIIZZ.put(Integer.valueOf(i), next);
                }
            }
        }
        Iterator it2 = sections.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            if (Intrinsics.areEqual(((ECHybridListSectionVO) next2).getSectionId(), "favorite_section")) {
                obj = next2;
                break;
            }
        }
        ECHybridListSectionVO eCHybridListSectionVO = (ECHybridListSectionVO) obj;
        if (eCHybridListSectionVO != null && (items = eCHybridListSectionVO.getItems()) != null && items.size() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (this.LJIIJ.get(i) == null) {
            if (z) {
                SparseArray<List<ECHybridListSectionVO>> sparseArray = this.LJIIJ;
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(sections);
                sparseArray.put(i, arrayList);
                return;
            }
        } else if (z) {
            return;
        }
        LJJII(eCHybridListEngine, 2, 0);
    }

    public static void LJJII(ECHybridListEngine eCHybridListEngine, int i, int i2) throws JSONException {
        ArrayList<ECHybridListSectionVO> sections;
        ECHybridListSectionVO next;
        ECHybridListStyleVO sectionStyle;
        LJJI(eCHybridListEngine);
        if (eCHybridListEngine != null) {
            ECHybridListSectionVO eCHybridListSectionVO = new ECHybridListSectionVO();
            eCHybridListSectionVO.setLayoutColumn(1);
            eCHybridListSectionVO.setSectionId("favorite_section");
            eCHybridListSectionVO.setOperationType(ECSectionOperationType.INSERT_SECTION);
            ArrayList<ECHybridListItemVO> arrayList = new ArrayList<>();
            ECHybridListItemVO eCHybridListItemVO = new ECHybridListItemVO();
            eCHybridListItemVO.setItemType(Integer.valueOf(ECHybridListItemType.HYBRID_TYPE_FAV_LOADING_CARD.getType()));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("loading_status", i);
            jSONObject.put("loading_view_type", i2);
            eCHybridListItemVO.setItemData(jSONObject);
            arrayList.add(eCHybridListItemVO);
            eCHybridListSectionVO.setItems(arrayList);
            ECHybridListVO data = eCHybridListEngine.getData();
            if (data != null && (sections = data.getSections()) != null) {
                Iterator<ECHybridListSectionVO> it = sections.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(next.getSectionId(), "favorite_section")) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                ECHybridListSectionVO eCHybridListSectionVO2 = next;
                if (eCHybridListSectionVO2 != null && (sectionStyle = eCHybridListSectionVO2.getSectionStyle()) != null) {
                    ECHybridListStyleVO eCHybridListStyleVO = new ECHybridListStyleVO();
                    eCHybridListStyleVO.setBackgroundColor(sectionStyle.i);
                    eCHybridListStyleVO.k = sectionStyle.k;
                    eCHybridListSectionVO.setSectionStyle(eCHybridListStyleVO);
                }
            }
            ECHybridListEngine.updateSection$default(eCHybridListEngine, eCHybridListSectionVO, null, null, 6, null);
        }
    }

    public final void LJIL(int i, Map map, Function1 function1, boolean z) {
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("cursor", 0), TuplesKt.to("page_num", 0));
        if (map != null) {
            mapMutableMapOf.putAll(map);
        }
        LJIJ(i, mapMutableMapOf, new ALambdaS487S0200000_14(function1, (Function1<? super C587130Mtg, Unit>) this, (ECMallFavoriteSectionHelper) 59), z);
    }

    public final void LJJIFFI(int i, int i2, int i3, boolean z) {
        C587210Mto c587210Mto = this.LJIIJJI.get(i);
        if (c587210Mto != null) {
            c587210Mto.LIZ = i2;
            c587210Mto.LIZIZ = i3;
            c587210Mto.LIZJ = z;
        } else {
            C587210Mto c587210Mto2 = new C587210Mto(0);
            c587210Mto2.LIZ = i2;
            c587210Mto2.LIZIZ = i3;
            c587210Mto2.LIZJ = z;
            this.LJIIJJI.put(i, c587210Mto2);
        }
    }

    public final void LJJ(ECHybridListEngine eCHybridListEngine, C587130Mtg c587130Mtg, boolean z, Function0<Unit> callback) throws JSONException {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (eCHybridListEngine != null && c587130Mtg != null && c587130Mtg.LJFF != null && !this.LJIILIIL.get(0) && this.LJIL == 0) {
            this.LJIILIIL.put(0, true);
            this.LJIIL.put(0, true);
            this.LJIIJ.clear();
            this.LJIIJJI.put(0, new C587210Mto(0));
            LJIILJJIL().LIZ.clear();
            String str = c587130Mtg.LJFF;
            if (str != null) {
                LJIILLIIL(0, eCHybridListEngine, str, z);
                callback.invoke();
                this.LJIILIIL.put(0, false);
                this.LJIIL.put(0, false);
                return;
            }
            "Required value was null.".toString();
            throw new IllegalArgumentException("Required value was null.");
        }
    }

    public final void LJIJ(int i, Map map, Function1 function1, boolean z) throws IOException {
        boolean z2;
        Job jobJob$default;
        Object completed;
        CompletableDeferred<Object> completableDeferred;
        String requestKey = ArraysKt___ArraysKt.joinToString$default(new String[]{"favorite_feed", String.valueOf(i), String.valueOf(z), ECMallFavoriteSectionHelper.class.getSimpleName()}, "_", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        C587240Mtr c587240MtrLJIILJJIL = LJIILJJIL();
        ECMallFavoriteSectionHelper$innerRequestFavoriteFeed$executeJob$1 eCMallFavoriteSectionHelper$innerRequestFavoriteFeed$executeJob$1 = new ECMallFavoriteSectionHelper$innerRequestFavoriteFeed$executeJob$1(this, i, z, map, requestKey, null);
        c587240MtrLJIILJJIL.getClass();
        Intrinsics.checkNotNullParameter(requestKey, "requestKey");
        CompletableDeferred<Object> completableDeferred2 = c587240MtrLJIILJJIL.LIZ.get(requestKey);
        if (completableDeferred2 != null && completableDeferred2.isActive()) {
            z2 = true;
        } else {
            z2 = false;
        }
        Object obj = null;
        if (z2 || ((completableDeferred = c587240MtrLJIILJJIL.LIZ.get(requestKey)) != null && completableDeferred.isCompleted())) {
            CompletableDeferred<Object> completableDeferred3 = c587240MtrLJIILJJIL.LIZ.get(requestKey);
            if (completableDeferred3 == null || (jobJob$default = (Job) completableDeferred3.get(Job.Key)) == null) {
                jobJob$default = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
            }
        } else {
            CompletableDeferred<Object> completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
            jobJob$default = BuildersKt__Builders_commonKt.launch$default(c587240MtrLJIILJJIL.LIZIZ, null, null, new ECRequestManager$executeRequest$job$1(eCMallFavoriteSectionHelper$innerRequestFavoriteFeed$executeJob$1, completableDeferredCompletableDeferred$default, null), 3, null);
            c587240MtrLJIILJJIL.LIZ.put(requestKey, completableDeferredCompletableDeferred$default);
        }
        if (!jobJob$default.isActive()) {
            C587240Mtr c587240MtrLJIILJJIL2 = LJIILJJIL();
            c587240MtrLJIILJJIL2.getClass();
            CompletableDeferred<Object> completableDeferred4 = c587240MtrLJIILJJIL2.LIZ.get(requestKey);
            if (completableDeferred4 != null && (completed = completableDeferred4.getCompleted()) != null) {
                obj = completed;
            }
            C587130Mtg c587130Mtg = (C587130Mtg) obj;
            if (c587130Mtg != null && function1 != null) {
                boolean z3 = c587130Mtg.LIZ;
                String apiKey = c587130Mtg.LIZIZ;
                ECHybridNetworkVO eCHybridNetworkVO = c587130Mtg.LIZJ;
                String requestKey2 = c587130Mtg.LIZLLL;
                String str = c587130Mtg.LJFF;
                Throwable th = c587130Mtg.LJI;
                long j = c587130Mtg.LJII;
                Intrinsics.checkNotNullParameter(apiKey, "apiKey");
                Intrinsics.checkNotNullParameter(requestKey2, "requestKey");
                function1.invoke(new C587130Mtg(z3, apiKey, eCHybridNetworkVO, requestKey2, true, str, th, j));
                return;
            }
            return;
        }
        jobJob$default.invokeOnCompletion(new ALambdaS46S1300000_14(jobJob$default, (Job) this, (ECMallFavoriteSectionHelper) requestKey, (String) function1, (Function1<? super C587130Mtg, Unit>) 1));
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL(int r13, com.bytedance.android.ec.hybrid.list.ECHybridListEngine r14, java.lang.String r15, boolean r16) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.homepage.tools.ECMallFavoriteSectionHelper.LJIILLIIL(int, com.bytedance.android.ec.hybrid.list.ECHybridListEngine, java.lang.String, boolean):void");
    }

    public final void LJJIII(int i, boolean z, int i2, ECHybridListEngine eCHybridListEngine, boolean z2, Function3<? super Boolean, ? super Boolean, ? super Boolean, Unit> function3) {
        Object next;
        this.LJIIL.put(i, true);
        this.LJIL = i;
        Boolean bool = Boolean.FALSE;
        function3.invoke(null, bool, bool);
        List<ECHybridListSectionVO> list = this.LJIIJ.get(i);
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((ECHybridListSectionVO) next).getSectionId(), "favorite_section")) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ECHybridListSectionVO eCHybridListSectionVO = (ECHybridListSectionVO) next;
            if (eCHybridListSectionVO != null) {
                LJJI(eCHybridListEngine);
                this.LJIIL.put(i, false);
                eCHybridListSectionVO.setOperationType(ECSectionOperationType.INSERT_SECTION);
                if (eCHybridListEngine != null) {
                    ECHybridListEngine.updateSection$default(eCHybridListEngine, eCHybridListSectionVO, null, null, 6, null);
                }
                Boolean bool2 = Boolean.TRUE;
                function3.invoke(bool2, bool2, Boolean.FALSE);
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
        }
        this.LJIILIIL.put(i, false);
        this.LJIIJJI.put(i, new C587210Mto(0));
        if (!this.LJIILIIL.get(i) && z) {
            this.LJIILIIL.put(i, true);
            LJJII(eCHybridListEngine, 1, i2);
            LJIJ(this.LJIL, null, new ALambdaS237S0300000_14(this, (ECMallFavoriteSectionHelper) eCHybridListEngine, (ECHybridListEngine) function3, (Function3<? super Boolean, ? super Boolean, ? super Boolean, Unit>) 37), z2);
        }
    }
}
