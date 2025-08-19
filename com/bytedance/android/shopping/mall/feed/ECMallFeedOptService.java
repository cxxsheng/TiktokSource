package com.bytedance.android.shopping.mall.feed;

import X.C284870AzK;
import X.C584300Mp7;
import X.C588010Mv6;
import X.C589350MxG;
import X.C589820My1;
import X.C591350N1e;
import X.C591760N2t;
import X.InterfaceC587780Muj;
import X.InterfaceC589760Mxv;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.data.ECHybridDataEngine;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridConfigDTO;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkDTO;
import com.bytedance.android.ec.hybrid.data.entity.MallLynxSchemaConfig;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.shopping.api.mall.feed.IECMallFeedOptService;
import com.bytedance.android.shopping.api.mall.model.BffBizInfo;
import com.bytedance.android.shopping.api.mall.model.HomePageBffDTO;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import com.bytedance.android.shopping.mall.homepage.tools.MallSchemaSetting;
import com.bytedance.android.shopping.mall.homepage.tools.NativeMallGeckoHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.internal.LinkedTreeMap;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public final class ECMallFeedOptService implements IECMallFeedOptService {
    public final ConcurrentHashMap<String, C588010Mv6> LIZ = new ConcurrentHashMap<>();
    public final Lazy LIZIZ;
    public final Map<String, String> LIZJ;
    public final Lazy LIZLLL;

    public ECMallFeedOptService() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS311S0000000_14.get$arr$(235));
        this.LIZJ = new LinkedHashMap();
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS311S0000000_14.get$arr$(236));
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedOptService
    public final HashMap<String, Object> defaultImagePreloadConfig() {
        C584300Mp7 c584300Mp7LJIIJJI;
        boolean z;
        int iIntValue;
        Integer num;
        IHybridHostABService iHybridHostABServiceAbService = ECHybrid.INSTANCE.abService();
        if (iHybridHostABServiceAbService != null) {
            c584300Mp7LJIIJJI = iHybridHostABServiceAbService.LJIIJJI();
        } else {
            c584300Mp7LJIIJJI = null;
        }
        HashMap<String, Object> map = new HashMap<>();
        boolean z2 = true;
        if (c584300Mp7LJIIJJI != null) {
            z = c584300Mp7LJIIJJI.LIZ;
        } else {
            z = true;
        }
        map.put("image_prefetch_first_screen_enable", Boolean.valueOf(z));
        int iLIZ = 4;
        map.put("image_prefetch_first_screen_count", 4);
        if (c584300Mp7LJIIJJI != null) {
            z2 = c584300Mp7LJIIJJI.LIZIZ;
        }
        map.put("image_prefetch_load_more_enable", Boolean.valueOf(z2));
        if (c584300Mp7LJIIJJI != null) {
            iLIZ = c584300Mp7LJIIJJI.LIZ();
        }
        map.put("image_prefetch_load_more_count", Integer.valueOf(iLIZ));
        if (c584300Mp7LJIIJJI != null && (num = c584300Mp7LJIIJJI.LJFF) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        map.put("image_prefetch_load_more_immediate", Integer.valueOf(iIntValue));
        return map;
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedOptService
    public final void LIZIZ(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        final String configJsonPath = NativeMallGeckoHelper.LIZ.LJ(pageName);
        String appVersionName = C591760N2t.LIZIZ.getIHybridHostAppInfo().getAppVersionName();
        if (appVersionName == null) {
            appVersionName = "";
        }
        Lazy<Boolean> lazy = ECHybridDataEngine.LJIJ;
        Intrinsics.checkNotNullParameter(configJsonPath, "configJsonPath");
        ECHybridDataEngine.Companion.LIZIZ(ECHybridDataEngine.LJJI, configJsonPath, null, appVersionName, true, new InterfaceC587780Muj() { // from class: X.0Mv2
            @Override // X.InterfaceC587780Muj
            public final void LIZ(Long l, Map<String, ECHybridNetworkDTO> apiConfigDTOMap) {
                Intrinsics.checkNotNullParameter(apiConfigDTOMap, "apiConfigDTOMap");
            }

            @Override // X.InterfaceC587780Muj
            public final void LIZJ(Long l, String str, Throwable th) {
                Lazy lazy2 = ECMallLogUtil.LIZ;
                C0NFS c0nfs = C0NFS.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkValidAndGenCache load config error ");
                sb.append(th);
                sb.append(", from: ");
                sb.append(str);
                sb.append(", version: ");
                sb.append(l);
                ECMallLogUtil.LIZIZ(c0nfs, StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC587780Muj
            public final void LIZIZ(String str, Long l, ECHybridConfigDTO eCHybridConfigDTO, Map<String, ? extends Object> map) {
                ECHybridDataEngine.LJJ.put(configJsonPath, new C587960Mv1(str, l, eCHybridConfigDTO, map));
            }
        });
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedOptService
    public final Map<String, Object> LJ(Map<String, String> map) {
        String str;
        CharSequence charSequence;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean z = false;
        if (map != null) {
            Set<Map.Entry<String, String>> setEntrySet = map.entrySet();
            if (setEntrySet != null) {
                Iterator<T> it = setEntrySet.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if ((!StringsKt__StringsKt.isBlank((CharSequence) entry.getKey())) && (charSequence = (CharSequence) entry.getValue()) != null && !StringsKt__StringsKt.isBlank(charSequence)) {
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Intrinsics.checkNotNull(value);
                        linkedHashMap.put(key, value);
                    }
                }
            }
            str = map.get("history_path");
            if (str == null || StringsKt__StringsKt.isBlank(str)) {
            }
            if (z && (map == null || (str = map.get("enter_from")) == null)) {
                str = "";
            }
            linkedHashMap.put("enter_from", str);
            return linkedHashMap;
        }
        str = null;
        z = true;
        if (z) {
            str = "";
        }
        linkedHashMap.put("enter_from", str);
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedOptService
    public final List<C589350MxG> LIZ(String pageName) {
        Double d;
        Double d2;
        int iDoubleValue;
        List<MallLynxSchemaConfig> cardConfig;
        String lynxSchema;
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        ArrayList arrayList = new ArrayList();
        try {
            ArrayList arrayList2 = (ArrayList) ((Map) this.LIZLLL.getValue()).get(pageName);
            Unit unit = null;
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    LinkedTreeMap linkedTreeMap = (LinkedTreeMap) it.next();
                    Object obj = linkedTreeMap.get("item_type");
                    if (obj instanceof Double) {
                        d = (Double) obj;
                    } else {
                        d = null;
                    }
                    if (d != null) {
                        int iDoubleValue2 = (int) d.doubleValue();
                        Map<String, String> map = this.LIZJ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(pageName);
                        sb.append('_');
                        sb.append(iDoubleValue2);
                        Object string = ((LinkedHashMap) map).get(StringBuilderCache.release(sb));
                        if (string == null && (cardConfig = ((MallSchemaSetting) this.LIZIZ.getValue()).getCardConfig()) != null) {
                            for (MallLynxSchemaConfig mallLynxSchemaConfig : cardConfig) {
                                Integer itemType = mallLynxSchemaConfig.getItemType();
                                if (itemType != null && itemType.intValue() == iDoubleValue2 && (lynxSchema = mallLynxSchemaConfig.getLynxSchema()) != null) {
                                    Uri.Builder builderBuildUpon = Uri.parse("hybrid://lynxview").buildUpon();
                                    TreeMap treeMapLJFF = LJFF(mallLynxSchemaConfig.getQueryMap(), linkedTreeMap);
                                    treeMapLJFF.put("surl", lynxSchema);
                                    Set<String> setKeySet = treeMapLJFF.keySet();
                                    Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                                    for (String str : setKeySet) {
                                        Object obj2 = treeMapLJFF.get(str);
                                        if (obj2 != null) {
                                            builderBuildUpon.appendQueryParameter(str, obj2.toString());
                                        }
                                    }
                                    string = builderBuildUpon.build().toString();
                                    Map<String, String> map2 = this.LIZJ;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(pageName);
                                    sb2.append('_');
                                    sb2.append(iDoubleValue2);
                                    map2.put(StringBuilderCache.release(sb2), string);
                                }
                            }
                        }
                        String str2 = (String) string;
                        if (str2 != null) {
                            Object obj3 = linkedTreeMap.get("preload_num");
                            if (obj3 instanceof Double) {
                                d2 = (Double) obj3;
                            } else {
                                d2 = null;
                            }
                            if (d2 == null) {
                                iDoubleValue = 1;
                            } else {
                                iDoubleValue = (int) d2.doubleValue();
                            }
                            arrayList.add(new C589350MxG(iDoubleValue, str2));
                        }
                    }
                }
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
            return arrayList;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.f.ecm21", "presc", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return arrayList;
        }
    }

    public static TreeMap LJFF(Map map, LinkedTreeMap linkedTreeMap) {
        Object obj;
        TreeMap treeMap = new TreeMap();
        if (map != null) {
            treeMap.putAll(map);
        }
        for (Object obj2 : linkedTreeMap.keySet()) {
            if (!Intrinsics.areEqual(obj2, "item_type") && !Intrinsics.areEqual(obj2, "preload_num") && (obj = linkedTreeMap.get(obj2)) != null) {
                treeMap.put(obj2, obj);
            }
        }
        return treeMap;
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedOptService
    public final C588010Mv6 LIZJ(String pageName, String key) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(key, "key");
        ConcurrentHashMap<String, C588010Mv6> concurrentHashMap = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(pageName);
        sb.append('_');
        sb.append(key);
        return concurrentHashMap.remove(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedOptService
    public final void LIZLLL(String pageName, String key) {
        InterfaceC589760Mxv iHybridHostAppInfo;
        Context applicationContext;
        ECHybridListDTO feed;
        BffBizInfo bizInfo;
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(key, "key");
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (iHybridHostAppInfo = iHybridHostServiceObtainECHostService.getIHybridHostAppInfo()) != null && (applicationContext = iHybridHostAppInfo.getApplicationContext()) != null) {
            Lazy<Integer> lazy = ECMallFeedLocalStorage.LJI;
            ECHybridListVO eCHybridListVOLIZLLL = null;
            ecSceneId = null;
            String ecSceneId = null;
            eCHybridListVOLIZLLL = null;
            if (!StringsKt__StringsKt.isBlank(key)) {
                Context applicationContext2 = applicationContext.getApplicationContext();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ec_mall_feed_local_storage_");
                sb.append(pageName);
                SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(applicationContext2, StringBuilderCache.release(sb), 0);
                long j = sharedPreferences.getLong(C284870AzK.LIZ(key), -1L);
                String string = sharedPreferences.getString(key, null);
                if (string != null) {
                    Pair pair = new Pair(string, Long.valueOf(j));
                    try {
                        HomePageDTO homePageDTO = (HomePageDTO) C591350N1e.LIZIZ((String) pair.getFirst(), HomePageDTO.class);
                        HomePageBffDTO bff = homePageDTO.getBff();
                        if (bff != null && (feed = bff.getFeed()) != null) {
                            ECHybridListDTO.Companion companion = ECHybridListDTO.Companion;
                            HomePageBffDTO bff2 = homePageDTO.getBff();
                            if (bff2 != null && (bizInfo = bff2.getBizInfo()) != null) {
                                ecSceneId = bizInfo.getEcSceneId();
                            }
                            C589820My1 c589820My1 = new C589820My1(1, ecSceneId, 62);
                            companion.getClass();
                            eCHybridListVOLIZLLL = ECHybridListDTO.Companion.LIZLLL(feed, true, c589820My1);
                            ConcurrentHashMap<String, C588010Mv6> concurrentHashMap = this.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(pageName);
                            sb2.append('_');
                            sb2.append(key);
                            concurrentHashMap.put(StringBuilderCache.release(sb2), new C588010Mv6(eCHybridListVOLIZLLL, feed.getCursor(), feed.getHasMore(), ((Number) pair.getSecond()).longValue()));
                        }
                        Result.m1866constructorimpl(eCHybridListVOLIZLLL);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.f.ecm21", "gen1str18ouca", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            }
        }
    }
}
