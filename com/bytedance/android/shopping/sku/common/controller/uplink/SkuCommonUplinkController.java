package com.bytedance.android.shopping.sku.common.controller.uplink;

import X.C0E68;
import X.C349910Dgw;
import X.C349920Dgx;
import X.C351390DjK;
import X.C352310Dko;
import X.C352990Dlu;
import X.C353100Dm5;
import X.C353140Dm9;
import X.C353170DmC;
import X.C353200DmF;
import X.C353250DmK;
import X.C356890DsC;
import X.C358600Dux;
import X.C358760DvD;
import X.HandlerC361120Dz1;
import com.bytedance.android.ec.local.api.IECLocalService;
import com.bytedance.android.ec.local.api.buynow.IDebugShoppingService;
import com.bytedance.android.ec.local.api.buynow.SkuUltimateBuyDebugConfig;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECLocalService;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import com.bytedance.android.shopping.buynow.cache.UltimateBuyCacheHelper;
import com.bytedance.android.shopping.buynow.cache.UltimateBuyCacheQueryHelper;
import com.bytedance.android.shopping.sku.common.monitor.error.SkuErrorMonitorType;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonLog;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonThreadUtils;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonToast;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS11S1010000_4;
import kotlin.jvm.internal.ALambdaS44S0000100_4;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class SkuCommonUplinkController {
    public static final /* synthetic */ int LJ = 0;
    public final C349920Dgx LIZ;
    public final C352990Dlu LIZIZ = new C352990Dlu();
    public final long LIZJ = System.currentTimeMillis();
    public final String LIZLLL = "";

    public final void LIZ() {
        LJFF(new ALambdaS44S0000100_4(this.LIZIZ.LIZJ.addAndGet(1L), 4));
    }

    public final long LIZJ() {
        long j = this.LIZIZ.LIZJ.get();
        LJFF(new ALambdaS44S0000100_4(j, 5));
        return j;
    }

    public final void LJFF(Function0<String> function0) {
        Lazy lazy = SkuCommonLog.LIZ;
        SkuCommonLog.LIZ("SkuCommonUplinkController", new ALambdaS532S0200000_7(this, (SkuCommonUplinkController) function0, (Function0<String>) 183));
    }

    public SkuCommonUplinkController(C349920Dgx c349920Dgx) {
        this.LIZ = c349920Dgx;
    }

    public final void LJI(C351390DjK queryResponse) {
        Intrinsics.checkNotNullParameter(queryResponse, "queryResponse");
        LJFF(AFLambdaS303S0000000_7.get$arr$(655));
        C352990Dlu c352990Dlu = this.LIZIZ;
        c352990Dlu.LIZLLL = c352990Dlu.LIZLLL;
        c352990Dlu.LJ = queryResponse;
    }

    public final boolean LIZIZ(C358600Dux model) {
        Object next;
        boolean z;
        Intrinsics.checkNotNullParameter(model, "model");
        String str = model.LIZIZ;
        if (str == null) {
            str = "";
        }
        C352990Dlu c352990Dlu = this.LIZIZ;
        c352990Dlu.getClass();
        Iterator<T> it = c352990Dlu.LIZ.LIZIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C353140Dm9) next).LIZIZ, str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next != null) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = true ^ z;
        LJFF(new ALambdaS11S1010000_4(z2, str, 2));
        return z2;
    }

    public final void LJII(final C353100Dm5 data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Lazy lazy = SkuCommonLog.LIZ;
        SkuCommonLog.LIZ("SkuCommonUplinkController", new Function0<String>() { // from class: com.bytedance.android.shopping.sku.common.controller.uplink.SkuCommonUplinkController$updateSkipTriggerInfos$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("更新SkipTrigger  globalSkipTriggers:");
                sb.append(CollectionsKt___CollectionsKt.joinToString$default(data.LIZ, null, null, null, 0, null, (AnonymousClass1) new Function1<String, CharSequence>() { // from class: com.bytedance.android.shopping.sku.common.controller.uplink.SkuCommonUplinkController$updateSkipTriggerInfos$1.1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ CharSequence invoke(String str) {
                        String it = str;
                        Intrinsics.checkNotNullParameter(it, "it");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(it);
                        sb2.append("  ");
                        return StringBuilderCache.release(sb2);
                    }
                }, 31, null));
                return StringBuilderCache.release(sb);
            }
        });
        SkuCommonLog.LIZ("SkuCommonUplinkController", new ALambdaS838S0100000_7(data, 937));
        C352990Dlu c352990Dlu = this.LIZIZ;
        c352990Dlu.getClass();
        c352990Dlu.LIZ = data;
    }

    public final C353200DmF LIZLLL(YaTaInstance yataInstance, C356890DsC info) {
        Object obj;
        Long l;
        C349910Dgw c349910Dgw;
        C349910Dgw c349910Dgw2;
        Intrinsics.checkNotNullParameter(yataInstance, "yataInstance");
        Intrinsics.checkNotNullParameter(info, "info");
        LJFF(AFLambdaS303S0000000_7.get$arr$(648));
        DownLinkDataResponse downLinkDataResponse = info.LIZJ;
        C353250DmK c353250DmK = info.LIZIZ;
        synchronized (this.LIZLLL) {
            if (downLinkDataResponse == null) {
                downLinkDataResponse = new DownLinkDataResponse(null);
                downLinkDataResponse.setStatusCode(-1);
            }
            Map<String, Object> map = c353250DmK.LIZIZ;
            if (map != null) {
                obj = map.get("uplink_version");
            } else {
                obj = null;
            }
            if (obj instanceof Long) {
                l = (Long) obj;
            } else {
                l = null;
            }
            LJFF(new ALambdaS838S0100000_7(l, 935));
            if (l != null) {
                if (l.longValue() >= this.LIZIZ.LIZLLL && downLinkDataResponse.isSuccess()) {
                    LJFF(AFLambdaS303S0000000_7.get$arr$(649));
                    C352990Dlu c352990Dlu = this.LIZIZ;
                    long jLongValue = l.longValue();
                    C351390DjK resp = C352310Dko.LIZIZ(downLinkDataResponse);
                    c352990Dlu.getClass();
                    Intrinsics.checkNotNullParameter(resp, "resp");
                    c352990Dlu.LIZLLL = jLongValue;
                    c352990Dlu.LJ = resp;
                }
                if (l.longValue() < this.LIZIZ.LIZJ.get()) {
                    LJFF(AFLambdaS303S0000000_7.get$arr$(650));
                    return new C353200DmF(false);
                }
                C353170DmC c353170DmCLIZ = this.LIZIZ.LIZ();
                if (!c353170DmCLIZ.LIZ) {
                    LJFF(AFLambdaS303S0000000_7.get$arr$(651));
                    return new C353200DmF(true);
                }
                LJFF(new ALambdaS838S0100000_7(c353170DmCLIZ, 936));
                this.LIZIZ.LIZIZ();
                if (!downLinkDataResponse.isSuccess()) {
                    String statusMsg = downLinkDataResponse.getStatusMsg();
                    if (statusMsg == null || StringsKt__StringsKt.isBlank(statusMsg)) {
                        statusMsg = "网络异常";
                    }
                    SkuCommonToast.LIZJ(statusMsg);
                    HandlerC361120Dz1 handlerC361120Dz1 = SkuCommonThreadUtils.LIZ;
                    SkuCommonThreadUtils.LIZJ(new ALambdaS532S0200000_7(this, yataInstance, 182));
                    C349920Dgx c349920Dgx = this.LIZ;
                    if (c349920Dgx != null && (c349910Dgw2 = c349920Dgx.LIZLLL) != null) {
                        SkuErrorMonitorType skuErrorMonitorType = SkuErrorMonitorType.UPLINK_ROLLBACK;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("inOperationModuleKey:");
                        sb.append(c353170DmCLIZ.LIZIZ);
                        c349910Dgw2.LIZ(skuErrorMonitorType, StringBuilderCache.release(sb), null);
                    }
                    LJFF(AFLambdaS303S0000000_7.get$arr$(652));
                    return new C353200DmF(false);
                }
                LJFF(AFLambdaS303S0000000_7.get$arr$(653));
                return new C353200DmF(true);
            }
            this.LIZIZ.LIZIZ();
            LJFF(AFLambdaS303S0000000_7.get$arr$(654));
            C349920Dgx c349920Dgx2 = this.LIZ;
            if (c349920Dgx2 != null && (c349910Dgw = c349920Dgx2.LIZLLL) != null) {
                c349910Dgw.LIZ(SkuErrorMonitorType.SERIOUS_BUSINESS_ERROR, "UplinkController 数据非法", null);
            }
            return new C353200DmF(true);
        }
    }

    public final C358760DvD LJ(C0E68 eventTriggerInfo, YaTaInstance yaTaInstance) throws JSONException {
        Object next;
        String str;
        C349910Dgw c349910Dgw;
        IECLocalService eCLocalService;
        IDebugShoppingService iDebugShoppingServiceDebugShopping;
        SkuUltimateBuyDebugConfig skuUltimateBuyDebugConfig;
        Object obj;
        Map<String, Object> mapLJIIIZ;
        Object obj2;
        Object obj3;
        Map<String, Object> mapLJIIIZ2;
        Object obj4;
        Object obj5;
        C349910Dgw c349910Dgw2;
        Object obj6;
        List list;
        Map map;
        List list2;
        Map map2;
        Intrinsics.checkNotNullParameter(eventTriggerInfo, "eventTriggerInfo");
        String str2 = eventTriggerInfo.LIZIZ.LIZLLL;
        if (str2 == null) {
            str2 = "";
        }
        Map<String, UltimateBuyCacheQueryHelper> map3 = UltimateBuyCacheHelper.LIZIZ;
        boolean zLJ = UltimateBuyCacheHelper.LJ(yaTaInstance, null);
        if (zLJ) {
            C352990Dlu c352990Dlu = this.LIZIZ;
            if (yaTaInstance != null) {
                mapLJIIIZ = yaTaInstance.LJIIIZ();
            } else {
                mapLJIIIZ = null;
            }
            c352990Dlu.getClass();
            String str3 = eventTriggerInfo.LIZIZ.LIZLLL;
            if (str3 == null) {
                str3 = "";
            }
            if (mapLJIIIZ != null) {
                obj2 = mapLJIIIZ.get("cache_trigger_list");
            } else {
                obj2 = null;
            }
            if ((obj2 instanceof Map) && (map2 = (Map) obj2) != null) {
                obj3 = map2.get("black_triggers");
            } else {
                obj3 = null;
            }
            if ((obj3 instanceof List) && (list2 = (List) obj3) != null && list2.contains(str3)) {
                SkuCommonLog.LIZJ("SkuCommonUplinkDataHelper", "isInCacheBlackTriggerList: true");
                return new C358760DvD(true);
            }
            C352990Dlu c352990Dlu2 = this.LIZIZ;
            if (yaTaInstance != null) {
                mapLJIIIZ2 = yaTaInstance.LJIIIZ();
            } else {
                mapLJIIIZ2 = null;
            }
            c352990Dlu2.getClass();
            String str4 = eventTriggerInfo.LIZIZ.LIZLLL;
            if (str4 == null) {
                str4 = "";
            }
            if (mapLJIIIZ2 != null) {
                obj4 = mapLJIIIZ2.get("cache_trigger_list");
            } else {
                obj4 = null;
            }
            if ((obj4 instanceof Map) && (map = (Map) obj4) != null) {
                obj5 = map.get("white_triggers");
            } else {
                obj5 = null;
            }
            if (!(obj5 instanceof List) || (list = (List) obj5) == null || !list.contains(str4)) {
                if (!Intrinsics.areEqual(str4, "AfterRender") && !Intrinsics.areEqual(str4, "AutoExposure")) {
                    Map<String, Object> map4 = eventTriggerInfo.LIZIZ.LJ;
                    if (map4 != null && (obj6 = map4.get("slc_exposure_ratio")) != null) {
                        Lazy lazy = SkuCommonLog.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("slc_exposure_ratio: ");
                        sb.append(obj6);
                        SkuCommonLog.LIZJ("SkuCommonUplinkDataHelper", StringBuilderCache.release(sb));
                    } else {
                        LJFF(new ALambdaS105S1000000_7(str2, 75));
                        SkuCommonToast.LIZJ("加载中，请稍等");
                        C349920Dgx c349920Dgx = this.LIZ;
                        if (c349920Dgx != null && (c349910Dgw2 = c349920Dgx.LIZLLL) != null) {
                            SkuErrorMonitorType skuErrorMonitorType = SkuErrorMonitorType.CACHE_TRIGGER_INTERCEPTED;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("trigger:");
                            sb2.append(str2);
                            sb2.append("  inOperationModule:isClientCache");
                            String strRelease = StringBuilderCache.release(sb2);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("trigger", str2);
                            jSONObject.put("in_operation_module", "isClientCache");
                            c349910Dgw2.LIZ(skuErrorMonitorType, strRelease, jSONObject);
                        }
                        return new C358760DvD(true);
                    }
                } else {
                    Lazy lazy2 = SkuCommonLog.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("AfterRender or AutoExposure : ");
                    sb3.append(str4);
                    SkuCommonLog.LIZJ("SkuCommonUplinkDataHelper", StringBuilderCache.release(sb3));
                }
            }
        } else {
            zLJ = false;
        }
        C352990Dlu c352990Dlu3 = this.LIZIZ;
        c352990Dlu3.getClass();
        String str5 = eventTriggerInfo.LIZIZ.LIZLLL;
        if (str5 == null) {
            str5 = "";
        }
        if (!c352990Dlu3.LIZ.LIZ.contains(str5)) {
            Map<String, Object> map5 = eventTriggerInfo.LIZIZ.LJ;
            if (map5 != null && (obj = map5.get("slc_exposure_ratio")) != null) {
                Lazy lazy3 = SkuCommonLog.LIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("slc_exposure_ratio: ");
                sb4.append(obj);
                SkuCommonLog.LIZJ("SkuCommonUplinkDataHelper", StringBuilderCache.release(sb4));
            } else {
                C353170DmC c353170DmCLIZ = this.LIZIZ.LIZ();
                C352990Dlu c352990Dlu4 = this.LIZIZ;
                c352990Dlu4.getClass();
                Iterator<T> it = c352990Dlu4.LIZ.LIZIZ.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((C353140Dm9) next).LIZIZ, str2)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C353140Dm9 c353140Dm9 = (C353140Dm9) next;
                if (c353140Dm9 == null || (str = c353140Dm9.LIZ) == null) {
                    str = "";
                }
                String str6 = c353170DmCLIZ.LIZIZ;
                if (c353170DmCLIZ.LIZ && !Intrinsics.areEqual(str6, str)) {
                    LJFF(new ALambdaS105S1000000_7(str2, 76));
                    if (ECAppInfoService.INSTANCE.isDebugOrLocalTest() && (eCLocalService = ECLocalService.INSTANCE.getInstance()) != null && (iDebugShoppingServiceDebugShopping = eCLocalService.debugShopping()) != null && (skuUltimateBuyDebugConfig = iDebugShoppingServiceDebugShopping.getSkuUltimateBuyDebugConfig()) != null && skuUltimateBuyDebugConfig.getEnableToastInterceptedTrigger()) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("当前执行trigger:");
                        sb5.append(str2);
                        sb5.append("   当前状态:");
                        sb5.append(str6);
                        sb5.append("加载中，请稍等");
                        SkuCommonToast.LIZJ(StringBuilderCache.release(sb5));
                    } else {
                        SkuCommonToast.LIZJ("加载中，请稍等");
                    }
                    C349920Dgx c349920Dgx2 = this.LIZ;
                    if (c349920Dgx2 != null && (c349910Dgw = c349920Dgx2.LIZLLL) != null) {
                        SkuErrorMonitorType skuErrorMonitorType2 = SkuErrorMonitorType.TRIGGER_INTERCEPTED;
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("trigger:");
                        sb6.append(str2);
                        sb6.append("  inOperationModule:");
                        sb6.append(str6);
                        String strRelease2 = StringBuilderCache.release(sb6);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("trigger", str2);
                        jSONObject2.put("in_operation_module", str6);
                        c349910Dgw.LIZ(skuErrorMonitorType2, strRelease2, jSONObject2);
                    }
                    return new C358760DvD(true);
                }
                LJFF(new ALambdaS105S1000000_7(str2, 77));
                if (!zLJ) {
                    C352990Dlu c352990Dlu5 = this.LIZIZ;
                    c352990Dlu5.getClass();
                    if (!StringsKt__StringsKt.isBlank(str)) {
                        c352990Dlu5.LIZIZ.put(str, Boolean.TRUE);
                    }
                }
                return new C358760DvD(false);
            }
        }
        return new C358760DvD(false);
    }
}
