package kotlin.jvm.internal;

import X.C5643021u;
import X.C584250Mp2;
import X.C587890Muu;
import X.C587910Muw;
import X.C587940Muz;
import X.C588000Mv5;
import X.C589820My1;
import X.C595100NFp;
import X.C613940Nvp;
import X.C622230OLy;
import android.content.Context;
import com.bytedance.android.ec.common.api.jump.model.AbsBaseParams;
import com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetch;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.android.shopping.api.mall.model.BffBizInfo;
import com.bytedance.android.shopping.api.mall.model.HomePageBffDTO;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import com.bytedance.android.shopping.mall.feed.ECMallFeedComponent;
import com.bytedance.android.shopping.mall.homepage.pagecard.monitor.MallDeliveryMonitor;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineWrapper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS1S1220000_14;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class ALambdaS38S2200000_14 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS38S2200000_14 aLambdaS38S2200000_14) {
        ((NativePrefetch) aLambdaS38S2200000_14.l3).LJIILLIIL(aLambdaS38S2200000_14.s1, ((C613940Nvp) aLambdaS38S2200000_14.l2).LJII, aLambdaS38S2200000_14.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS38S2200000_14 aLambdaS38S2200000_14) {
        C622230OLy c622230OLy = new C622230OLy(aLambdaS38S2200000_14.s1, (AbsBaseParams) aLambdaS38S2200000_14.l2);
        Map mapEmptyMap = (Map) aLambdaS38S2200000_14.l3;
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        c622230OLy.LIZLLL(mapEmptyMap);
        c622230OLy.LJII(aLambdaS38S2200000_14.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS38S2200000_14 aLambdaS38S2200000_14) throws JSONException {
        int iIntValue;
        ((JSONObject) aLambdaS38S2200000_14.l2).putOpt("delivery_session_id", aLambdaS38S2200000_14.s1);
        String str = aLambdaS38S2200000_14.s0;
        if (str != null) {
            ((JSONObject) aLambdaS38S2200000_14.l2).putOpt("delivery_process", str);
        }
        JSONObject jSONObject = (JSONObject) aLambdaS38S2200000_14.l2;
        Integer num = (Integer) ((LinkedHashMap) ((MallDeliveryMonitor) aLambdaS38S2200000_14.l3).LIZLLL).get(aLambdaS38S2200000_14.s1);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        jSONObject.putOpt("is_leave_mall", Integer.valueOf(iIntValue));
        Map map = (Map) ((LinkedHashMap) ((MallDeliveryMonitor) aLambdaS38S2200000_14.l3).LIZIZ).get(aLambdaS38S2200000_14.s1);
        if (map != null) {
            JSONObject jSONObject2 = (JSONObject) aLambdaS38S2200000_14.l2;
            for (Map.Entry entry : map.entrySet()) {
                jSONObject2.putOpt((String) entry.getKey(), entry.getValue());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS38S2200000_14 aLambdaS38S2200000_14) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        MallDeliveryMonitor mallDeliveryMonitor = (MallDeliveryMonitor) aLambdaS38S2200000_14.l3;
        String str = aLambdaS38S2200000_14.s1;
        String str2 = aLambdaS38S2200000_14.s0;
        mallDeliveryMonitor.getClass();
        C5643021u.LIZIZ(new ALambdaS38S2200000_14(jSONObject, str, str2, mallDeliveryMonitor, 3));
        Map map = (Map) ((LinkedHashMap) ((MallDeliveryMonitor) aLambdaS38S2200000_14.l3).LIZIZ).get(aLambdaS38S2200000_14.s1);
        Set<String> setKeySet = ((Map) aLambdaS38S2200000_14.l2).keySet();
        Map map2 = (Map) aLambdaS38S2200000_14.l2;
        for (String str3 : setKeySet) {
            Object obj = map2.get(str3);
            jSONObject.putOpt(str3, obj);
            if (obj != null && map != null) {
                map.put(str3, obj);
            }
        }
        MallDeliveryMonitor mallDeliveryMonitor2 = (MallDeliveryMonitor) aLambdaS38S2200000_14.l3;
        String str4 = aLambdaS38S2200000_14.s1;
        String str5 = aLambdaS38S2200000_14.s0;
        mallDeliveryMonitor2.getClass();
        C5643021u.LIZIZ(new ALambdaS38S2200000_14(mallDeliveryMonitor2, str4, str5, jSONObject, 5));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS38S2200000_14 aLambdaS38S2200000_14) {
        C588000Mv5 c588000Mv5LIZ;
        ECHybridListDTO feed;
        BffBizInfo bizInfo;
        ECMallFeedComponent eCMallFeedComponent = (ECMallFeedComponent) aLambdaS38S2200000_14.l3;
        eCMallFeedComponent.w = true;
        Object obj = aLambdaS38S2200000_14.l2;
        if (obj instanceof HomePageDTO) {
            String result = aLambdaS38S2200000_14.s1;
            HomePageDTO dto = (HomePageDTO) obj;
            String str = eCMallFeedComponent.b.LIZIZ;
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(dto, "dto");
            if (str != null && str.length() != 0) {
                C587910Muw.LIZ(dto, str);
            }
            HomePageBffDTO bff = dto.getBff();
            String ecSceneId = null;
            if (bff != null && (feed = bff.getFeed()) != null) {
                ECHybridListDTO.Companion companion = ECHybridListDTO.Companion;
                HomePageBffDTO bff2 = dto.getBff();
                if (bff2 != null && (bizInfo = bff2.getBizInfo()) != null) {
                    ecSceneId = bizInfo.getEcSceneId();
                }
                C589820My1 c589820My1 = new C589820My1(1, ecSceneId, 62);
                companion.getClass();
                c588000Mv5LIZ = new C588000Mv5(result, dto, feed, ECHybridListDTO.Companion.LIZLLL(feed, false, c589820My1));
            } else {
                c588000Mv5LIZ = new C588000Mv5(result, dto, null, null);
            }
        } else {
            c588000Mv5LIZ = C587940Muz.LIZ(aLambdaS38S2200000_14.s1, eCMallFeedComponent.b.LIZIZ);
        }
        C587890Muu.LJIIIIZZ(((ECMallFeedComponent) aLambdaS38S2200000_14.l3).LJFF(), aLambdaS38S2200000_14.s0, c588000Mv5LIZ);
        ECMallFeedComponent eCMallFeedComponent2 = (ECMallFeedComponent) aLambdaS38S2200000_14.l3;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("page_name", eCMallFeedComponent2.b.LIZ);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("ies_ecommerce_preload_request_gyl_hit", jSONObject, "com.bytedance.android.shopping.mall.feed.ECMallFeedComponent", "com.bytedance.android.shopping.mall.feed.ECMallFeedComponent$initOrRefresh$3$prefetchBack$1$1", "invoke", "()V", "0");
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.f.ECMallFeedComponent$initOrRefresh$3$prefetchBack$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS38S2200000_14 aLambdaS38S2200000_14) throws JSONException {
        Set<String> linkedHashSet = (Set) ((LinkedHashMap) ((MallDeliveryMonitor) aLambdaS38S2200000_14.l3).LIZJ).get(aLambdaS38S2200000_14.s1);
        if (linkedHashSet == null) {
            linkedHashSet = new LinkedHashSet<>();
            ((MallDeliveryMonitor) aLambdaS38S2200000_14.l3).LIZJ.put(aLambdaS38S2200000_14.s1, linkedHashSet);
        }
        if (!linkedHashSet.contains(aLambdaS38S2200000_14.s0)) {
            linkedHashSet.add(aLambdaS38S2200000_14.s0);
            Map map = (Map) ((LinkedHashMap) ((MallDeliveryMonitor) aLambdaS38S2200000_14.l3).LIZ).get(aLambdaS38S2200000_14.s1);
            if (map != null) {
                JSONObject jSONObject = (JSONObject) aLambdaS38S2200000_14.l2;
                for (Map.Entry entry : map.entrySet()) {
                    jSONObject.putOpt((String) entry.getKey(), entry.getValue());
                }
            }
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("ec_mall_delivery_action", (JSONObject) aLambdaS38S2200000_14.l2, "com.bytedance.android.shopping.mall.homepage.pagecard.monitor.MallDeliveryMonitor", "com.bytedance.android.shopping.mall.homepage.pagecard.monitor.MallDeliveryMonitor$reportDeliveryActionEvent$1", "invoke", "()V", "0");
            Lazy lazy = ECMallLogUtil.LIZ;
            ECMallLogUtil.LIZLLL(C595100NFp.LIZIZ, "report ec_mall_delivery_action, uuid = " + aLambdaS38S2200000_14.s1 + ", process = " + aLambdaS38S2200000_14.s0 + ", json = " + ((JSONObject) aLambdaS38S2200000_14.l2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS38S2200000_14 aLambdaS38S2200000_14) {
        HomePageBffDTO bff;
        HomePageBffDTO bff2;
        ECHybridListDTO feed;
        HomePageBffDTO bff3;
        BffBizInfo bizInfo;
        final boolean z;
        Lazy lazy = ECMallLogUtil.LIZ;
        C584250Mp2 c584250Mp2 = C584250Mp2.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DataEngineWrapper#aiPrefetch()@");
        sb.append(((DataEngineWrapper) aLambdaS38S2200000_14.l3).hashCode());
        sb.append(", prefetch ");
        sb.append(aLambdaS38S2200000_14.s0);
        sb.append(" onResult start, timestamp = ");
        sb.append(System.currentTimeMillis());
        sb.append(", isChunked = ");
        sb.append(((ECHybridNetworkVO) aLambdaS38S2200000_14.l2).LJFF);
        ECMallLogUtil.LIZLLL(c584250Mp2, StringBuilderCache.release(sb));
        ((DataEngineWrapper) aLambdaS38S2200000_14.l3).LJIJ = (HomePageDTO) GsonProtectorUtils.fromJson(new Gson(), aLambdaS38S2200000_14.s1, HomePageDTO.class);
        HomePageDTO homePageDTO = ((DataEngineWrapper) aLambdaS38S2200000_14.l3).LJIJ;
        final boolean z2 = true;
        if (homePageDTO != null) {
            homePageDTO.setDataReuseStatus(1);
        }
        final Context applicationContext = HybridAppInfoService.INSTANCE.getApplicationContext();
        if (applicationContext != null) {
            String str = aLambdaS38S2200000_14.s1;
            DataEngineWrapper dataEngineWrapper = (DataEngineWrapper) aLambdaS38S2200000_14.l3;
            final Pair resultOrDTO = TuplesKt.to(str, dataEngineWrapper.LJIJ);
            if (((Number) dataEngineWrapper.LJIILIIL.getValue()).intValue() == 2) {
                z = true;
            } else {
                z = false;
            }
            final String str2 = null;
            Intrinsics.checkNotNullParameter(resultOrDTO, "resultOrDTO");
            Single.fromCallable(new Callable() { // from class: X.0MoH
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C5643021u.LIZIZ(new ALambdaS1S1220000_14(z, z2, (boolean) str2, (String) resultOrDTO, (Pair<String, HomePageDTO>) applicationContext, (Context) 1));
                    return Unit.INSTANCE;
                }
            }).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe();
        }
        HomePageDTO homePageDTO2 = ((DataEngineWrapper) aLambdaS38S2200000_14.l3).LJIJ;
        if (homePageDTO2 != null && (bff = homePageDTO2.getBff()) != null) {
            HomePageDTO homePageDTO3 = ((DataEngineWrapper) aLambdaS38S2200000_14.l3).LJIJ;
            ECHybridListVO eCHybridListVOLIZLLL = null;
            ecSceneId = null;
            ecSceneId = null;
            String ecSceneId = null;
            eCHybridListVOLIZLLL = null;
            eCHybridListVOLIZLLL = null;
            if (homePageDTO3 != null && (bff2 = homePageDTO3.getBff()) != null && (feed = bff2.getFeed()) != null) {
                DataEngineWrapper dataEngineWrapper2 = (DataEngineWrapper) aLambdaS38S2200000_14.l3;
                ECHybridListDTO.Companion companion = ECHybridListDTO.Companion;
                HomePageDTO homePageDTO4 = dataEngineWrapper2.LJIJ;
                if (homePageDTO4 != null && (bff3 = homePageDTO4.getBff()) != null && (bizInfo = bff3.getBizInfo()) != null) {
                    ecSceneId = bizInfo.getEcSceneId();
                }
                C589820My1 c589820My1 = new C589820My1(1, ecSceneId, 62);
                companion.getClass();
                eCHybridListVOLIZLLL = ECHybridListDTO.Companion.LIZLLL(feed, true, c589820My1);
            }
            bff.setFeedVO(eCHybridListVOLIZLLL);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("DataEngineWrapper#aiPrefetch()@");
        sb2.append(((DataEngineWrapper) aLambdaS38S2200000_14.l3).hashCode());
        sb2.append(", prefetch ");
        sb2.append(aLambdaS38S2200000_14.s0);
        sb2.append(" onResult end, timestamp = ");
        sb2.append(System.currentTimeMillis());
        sb2.append(", isChunked = ");
        sb2.append(((ECHybridNetworkVO) aLambdaS38S2200000_14.l2).LJFF);
        ECMallLogUtil.LIZLLL(c584250Mp2, StringBuilderCache.release(sb2));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S2200000_14(JSONObject jSONObject, String str, String str2, MallDeliveryMonitor mallDeliveryMonitor, int i) {
        super(0);
        this.$t = i;
        this.l2 = jSONObject;
        this.s1 = str;
        this.s0 = str2;
        this.l3 = mallDeliveryMonitor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S2200000_14(DataEngineWrapper dataEngineWrapper, String str, ECHybridNetworkVO eCHybridNetworkVO, String str2, int i) {
        super(0);
        this.$t = i;
        this.l3 = dataEngineWrapper;
        this.s0 = str;
        this.l2 = eCHybridNetworkVO;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S2200000_14(MallDeliveryMonitor mallDeliveryMonitor, String str, String str2, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l3 = mallDeliveryMonitor;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS38S2200000_14(String str, String str2, AbsBaseParams absBaseParams, Map<String, String> map, String str3) {
        super(0);
        this.$t = str3;
        this.s1 = str;
        this.l2 = str2;
        this.l3 = absBaseParams;
        this.s0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS38S2200000_14(MallDeliveryMonitor mallDeliveryMonitor, MallDeliveryMonitor mallDeliveryMonitor2, String str, String str2, Map<String, ? extends Object> map) {
        super(0);
        this.$t = map;
        this.l3 = mallDeliveryMonitor;
        this.s1 = mallDeliveryMonitor2;
        this.s0 = str;
        this.l2 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S2200000_14(ECMallFeedComponent eCMallFeedComponent, Object obj, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l3 = eCMallFeedComponent;
        this.l2 = obj;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S2200000_14(NativePrefetch nativePrefetch, String str, C613940Nvp c613940Nvp, String str2, int i) {
        super(0);
        this.$t = i;
        this.l3 = nativePrefetch;
        this.s1 = str;
        this.l2 = c613940Nvp;
        this.s0 = str2;
    }
}
