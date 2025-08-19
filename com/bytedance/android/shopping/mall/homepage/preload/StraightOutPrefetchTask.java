package com.bytedance.android.shopping.mall.homepage.preload;

import X.C0NAV;
import X.C0NAW;
import X.C0NAZ;
import X.C0NB9;
import X.C582410Mm4;
import X.C583750MoE;
import X.C589700Mxp;
import X.C589820My1;
import X.InterfaceC584340MpB;
import android.content.Context;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListItemDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListSectionDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECTrackDataDTO;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.shopping.api.mall.model.BffBizInfo;
import com.bytedance.android.shopping.api.mall.model.HomePageBffDTO;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import com.bytedance.android.shopping.api.mall.model.SingleCardData;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineMap;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineWrapper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class StraightOutPrefetchTask extends C0NAW<Pair<? extends HomePageDTO, ? extends ECHybridListVO>> {
    public static final C0NAZ<String, Pair<HomePageDTO, ECHybridListVO>> LJIIL = new C0NAZ<>();
    public static final Lazy<Integer> LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(327));
    public static final Lazy<Boolean> LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(326));
    public final String LIZLLL;
    public final String LJ;
    public final Context LJFF;
    public final String LJI;
    public final boolean LJII;
    public final List<InterfaceC584340MpB> LJIIIIZZ;
    public final String LJIIIZ;
    public volatile boolean LJIIJ;
    public final List<C0NAV> LJIIJJI;

    @Override // X.C0NAW, X.C0NAF
    public final boolean LIZ() {
        return this.LJIIJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJ() {
        boolean z;
        List list;
        Object value;
        ECHybridListVO eCHybridListVOLIZ;
        HomePageBffDTO bff;
        BffBizInfo bizInfo;
        IHybridHostABService hostAB;
        Object value2;
        IHybridHostABService hostAB2;
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NB9 c0nb9 = C0NB9.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StraightOutPrefetchTask@");
        sb.append(hashCode());
        sb.append(" start, timestamp: ");
        sb.append(System.currentTimeMillis());
        ECMallLogUtil.LIZLLL(c0nb9, StringBuilderCache.release(sb));
        Integer num = 0;
        if (this.LJI.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        String ecSceneId = null;
        if (!z) {
            ECHybrid eCHybrid = ECHybrid.INSTANCE;
            IHybridHostService iHybridHostServiceObtainECHostService = eCHybrid.obtainECHostService();
            if (iHybridHostServiceObtainECHostService == null || (hostAB2 = iHybridHostServiceObtainECHostService.getHostAB()) == null || (value = hostAB2.getValue("mall_straight_out_sync_preload", num)) == null) {
                value = num;
            }
            if (((Number) value).intValue() == 2) {
                eCHybridListVOLIZ = C582410Mm4.LIZ(this.LJFF, this.LJI);
            } else {
                eCHybridListVOLIZ = null;
            }
            String strLIZ = C583750MoE.LIZ(this.LJFF, this.LJI);
            try {
                if (strLIZ.length() > 0) {
                    try {
                        HomePageDTO homePageDTO = (HomePageDTO) new Gson().fromJson(strLIZ, HomePageDTO.class);
                        HomePageBffDTO bff2 = homePageDTO.getBff();
                        if (bff2 != null && bff2.getFeed() != null) {
                            IHybridHostService iHybridHostServiceObtainECHostService2 = eCHybrid.obtainECHostService();
                            if (iHybridHostServiceObtainECHostService2 != null && (hostAB = iHybridHostServiceObtainECHostService2.getHostAB()) != null && (value2 = hostAB.getValue("ec_mall_cached_data_preload_opt", num)) != 0) {
                                num = value2;
                            }
                            if (num.intValue() == 1 && (bff = homePageDTO.getBff()) != null) {
                                ECHybridListDTO.Companion companion = ECHybridListDTO.Companion;
                                HomePageBffDTO bff3 = homePageDTO.getBff();
                                Intrinsics.checkNotNull(bff3);
                                ECHybridListDTO feed = bff3.getFeed();
                                Intrinsics.checkNotNull(feed);
                                HomePageBffDTO bff4 = homePageDTO.getBff();
                                if (bff4 != null && (bizInfo = bff4.getBizInfo()) != null) {
                                    ecSceneId = bizInfo.getEcSceneId();
                                }
                                C589820My1 c589820My1 = new C589820My1(1, ecSceneId, 62);
                                companion.getClass();
                                bff.setFeedVO(ECHybridListDTO.Companion.LIZLLL(feed, true, c589820My1));
                            }
                        }
                        Intrinsics.checkNotNull(homePageDTO);
                        LIZLLL(homePageDTO, eCHybridListVOLIZ);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.pre1.str25", "sahomcarca", "org/json/JSONException", ProfileManager.VERSION);
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.pre1.str25", "sahomcarca", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        List<InterfaceC584340MpB> list2 = this.LJIIIIZZ;
        if (list2 != null) {
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                Object objLIZ = ((InterfaceC584340MpB) it.next()).LIZ(this.LJFF, this.LIZLLL);
                if ((objLIZ instanceof List) && (list = (List) objLIZ) != null) {
                    for (Object obj : list) {
                        if (obj instanceof C0NAV) {
                            ((ArrayList) this.LJIIJJI).add(obj);
                        }
                    }
                }
            }
        }
        Lazy lazy2 = ECMallLogUtil.LIZ;
        C0NB9 c0nb92 = C0NB9.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("StraightOutPrefetchTask@");
        sb2.append(hashCode());
        sb2.append(" end, timestamp: ");
        sb2.append(System.currentTimeMillis());
        ECMallLogUtil.LIZLLL(c0nb92, StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0NAF
    public final Object LIZIZ(Map map) {
        Object obj;
        if (map == null || (obj = map.get("cache_key")) == null || !(obj instanceof String)) {
            return null;
        }
        return LJIIL.LIZIZ(obj);
    }

    public final void LIZLLL(HomePageDTO homePageDTO, ECHybridListVO eCHybridListVO) {
        ECHybridListDTO feed;
        Map<String, String> mapMapItemTypeToSchema;
        List<ECHybridListSectionDTO> sections;
        String strLJIILIIL;
        HashMap<String, Object> trackCommonData;
        SingleCardData topBar;
        String lynxSchema;
        String strLJIILIIL2;
        HomePageBffDTO bff = homePageDTO.getBff();
        if (bff != null && (topBar = bff.getTopBar()) != null && (lynxSchema = topBar.getLynxSchema()) != null && (strLJIILIIL2 = C589700Mxp.LJIILIIL(lynxSchema)) != null) {
            Context context = this.LJFF;
            String key = this.LJIIIZ;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(key, "key");
            String strLJIIIIZZ = C583750MoE.LJIIIIZZ(context, C583750MoE.LIZLLL(context, "ec_mall_lynx_cache"), key, key);
            if (strLJIIIIZZ != null) {
                ((ArrayList) this.LJIIJJI).add(new C0NAV(51004, lynxSchema, null, strLJIILIIL2, strLJIIIIZZ, null));
            }
        }
        HomePageBffDTO bff2 = homePageDTO.getBff();
        if (bff2 != null && (feed = bff2.getFeed()) != null && (mapMapItemTypeToSchema = feed.mapItemTypeToSchema()) != null && (sections = feed.getSections()) != null) {
            Iterator<T> it = sections.iterator();
            while (it.hasNext()) {
                ArrayList<ECHybridListItemDTO> items = ((ECHybridListSectionDTO) it.next()).getItems();
                if (items != null) {
                    Iterator<ECHybridListItemDTO> it2 = items.iterator();
                    while (it2.hasNext()) {
                        ECHybridListItemDTO next = it2.next();
                        Integer itemType = next.getItemType();
                        if (itemType != null) {
                            int iIntValue = itemType.intValue();
                            String str = mapMapItemTypeToSchema.get(String.valueOf(iIntValue));
                            if (str != null && (strLJIILIIL = C589700Mxp.LJIILIIL(str)) != null) {
                                List<C0NAV> list = this.LJIIJJI;
                                String itemId = next.getItemId();
                                String itemData = next.getItemData();
                                ECTrackDataDTO trackData = next.getTrackData();
                                if (trackData != null) {
                                    trackCommonData = trackData.getTrackCommonData();
                                } else {
                                    trackCommonData = null;
                                }
                                ((ArrayList) list).add(new C0NAV(iIntValue, str, itemId, strLJIILIIL, itemData, trackCommonData));
                            }
                        }
                    }
                }
            }
        }
        boolean z = true;
        this.LJIIJ = true;
        C0NAZ<String, Pair<HomePageDTO, ECHybridListVO>> cacheMap = LJIIL;
        String str2 = this.LJI;
        Pair<HomePageDTO, ECHybridListVO> pair = new Pair<>(homePageDTO, eCHybridListVO);
        boolean z2 = this.LJII;
        Intrinsics.checkNotNullParameter(cacheMap, "cacheMap");
        if (str2 != null) {
            if (z2) {
                cacheMap.LIZ(str2, pair);
            } else {
                synchronized (cacheMap) {
                    cacheMap.LIZIZ.put(str2, pair);
                }
            }
        }
        Lazy<Integer> lazy = LJIILIIL;
        if (lazy.getValue().intValue() > 0) {
            DataEngineMap dataEngineMap = DataEngineMap.LIZ;
            String str3 = this.LJ;
            dataEngineMap.getClass();
            DataEngineWrapper dataEngineWrapperLIZ = DataEngineMap.LIZ(str3);
            if (lazy.getValue().intValue() != 2) {
                z = false;
            }
            dataEngineWrapperLIZ.LJJIJL(homePageDTO, z);
        }
        if (LJIILJJIL.getValue().booleanValue()) {
            DataEngineMap dataEngineMap2 = DataEngineMap.LIZ;
            String str4 = this.LJ;
            dataEngineMap2.getClass();
            DataEngineMap.LIZ(str4).LJIJJ();
        }
    }

    public StraightOutPrefetchTask(String pageName, String dataEngineTag, Context ctx, String cacheKey, List list) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(dataEngineTag, "dataEngineTag");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        this.LIZLLL = pageName;
        this.LJ = dataEngineTag;
        this.LJFF = ctx;
        this.LJI = cacheKey;
        this.LJII = true;
        this.LJIIIIZZ = list;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(pageName);
        sb.append("_lynx_search_cache");
        this.LJIIIZ = StringBuilderCache.release(sb);
        this.LJIIJJI = new ArrayList();
    }
}
