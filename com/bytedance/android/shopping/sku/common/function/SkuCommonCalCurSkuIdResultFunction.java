package com.bytedance.android.shopping.sku.common.function;

import X.C0E6Y;
import X.C349910Dgw;
import X.C349920Dgx;
import X.C352940Dlp;
import X.C352950Dlq;
import X.C353180DmD;
import X.C354620DoX;
import X.C599702Fk;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.protocol.data.NodeData;
import com.bytedance.android.shopping.sku.common.data.GlobalVO;
import com.bytedance.android.shopping.sku.common.data.SkuCommonSpecCalcHelper;
import com.bytedance.android.shopping.sku.common.data.SkuYataSpecFieldVO;
import com.bytedance.android.shopping.sku.common.monitor.error.SkuErrorMonitorType;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonLog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes53.dex */
public final class SkuCommonCalCurSkuIdResultFunction {
    public final C349920Dgx LIZ;
    public final YaTaInstance LIZIZ;

    /* JADX WARN: Removed duplicated region for block: B:22:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.sku.common.function.SkuCommonCalCurSkuIdResultFunction.LIZIZ():void");
    }

    public final C352940Dlp LIZ(C0E6Y c0e6y) {
        Map<String, Object> mapEmptyMap;
        Object objCreateFailure;
        Map map;
        Object obj;
        boolean zBooleanValue;
        Object obj2;
        String str;
        String str2;
        Map map2;
        String str3;
        Integer num;
        boolean z;
        String str4;
        Map mutableMap;
        Map map3;
        NodeData nodeData;
        Boolean bool;
        C349910Dgw c349910Dgw;
        String message;
        if (c0e6y == null || (mapEmptyMap = c0e6y.LJIILLIIL()) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        SkuYataSpecFieldVO skuYataSpecFieldVOLIZ = C352950Dlq.LIZ(mapEmptyMap);
        C349920Dgx c349920Dgx = this.LIZ;
        YaTaInstance yataInstance = this.LIZIZ;
        Intrinsics.checkNotNullParameter(yataInstance, "yataInstance");
        try {
            objCreateFailure = ((GlobalVO) GsonHelper.get().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C599702Fk.LIZIZ(yataInstance.LJIIIZ())), GlobalVO.class)).getSkuInfoMap();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sk.com.dat.sku17", "gskuima", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            if (c349920Dgx != null && (c349910Dgw = c349920Dgx.LIZLLL) != null) {
                SkuErrorMonitorType skuErrorMonitorType = SkuErrorMonitorType.SERVER_BUSINESS_ERROR;
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl == null || (message = thM1869exceptionOrNullimpl.getMessage()) == null) {
                    message = "";
                }
                c349910Dgw.LIZ(skuErrorMonitorType, message, null);
            }
            if (ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
                Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl2 == null) {
                    throw new Exception("getSkuInfoMap数据解析失败");
                }
                throw thM1869exceptionOrNullimpl2;
            }
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Map mapEmptyMap2 = (Map) objCreateFailure;
        if (mapEmptyMap2 == null) {
            mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
        }
        YaTaInstance yataInstance2 = this.LIZIZ;
        Intrinsics.checkNotNullParameter(yataInstance2, "yataInstance");
        Object objLJIIIIZZ = yataInstance2.LJIIIIZZ("default_spec_item_status");
        if (objLJIIIIZZ instanceof Map) {
            map = (Map) objLJIIIIZZ;
        } else {
            map = null;
        }
        if (map != null) {
            obj = map.get("spec_item_can_select");
        } else {
            obj = null;
        }
        if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (map != null) {
            obj2 = map.get("spec_item_status");
        } else {
            obj2 = null;
        }
        if (obj2 instanceof String) {
            str = (String) obj2;
        } else {
            str = null;
        }
        if (str == null) {
            str = "0";
        }
        C354620DoX c354620DoX = new C354620DoX(zBooleanValue, str);
        Object objLJIIIIZZ2 = this.LIZIZ.LJIIIIZZ("default_cover");
        if (objLJIIIIZZ2 instanceof String) {
            str2 = (String) objLJIIIIZZ2;
        } else {
            str2 = null;
        }
        Map<String, C353180DmD> mapLIZ = new SkuCommonSpecCalcHelper(mapEmptyMap2, skuYataSpecFieldVOLIZ, c354620DoX).LIZ();
        if (c0e6y != null && (nodeData = c0e6y.getNodeInfo().getNodeData()) != null) {
            Object objLJIIIZ = nodeData.LJIIIZ("spec_items_state", Reflection.getOrCreateKotlinClass(Map.class));
            if (!(objLJIIIZ instanceof Map)) {
                objLJIIIZ = null;
            }
            map2 = (Map) objLJIIIZ;
        } else {
            map2 = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map2 != null) {
            for (Map.Entry entry : map2.entrySet()) {
                LinkedHashMap linkedHashMap2 = (LinkedHashMap) mapLIZ;
                C353180DmD c353180DmD = (C353180DmD) linkedHashMap2.get(entry.getKey());
                if (c353180DmD != null) {
                    z = c353180DmD.LIZ;
                } else {
                    z = true;
                }
                C353180DmD c353180DmD2 = (C353180DmD) linkedHashMap2.get(entry.getKey());
                if (c353180DmD2 == null || (str4 = c353180DmD2.LIZIZ) == null) {
                    str4 = "0";
                }
                Object value = entry.getValue();
                if ((value instanceof Map) && (map3 = (Map) value) != null && (mutableMap = MapsKt__MapsKt.toMutableMap(map3)) != null) {
                    mutableMap.put("spec_item_can_select", Boolean.valueOf(z));
                    mutableMap.put("spec_item_status", str4);
                } else {
                    mutableMap = null;
                }
                linkedHashMap.put(entry.getKey(), mutableMap);
            }
        }
        Lazy lazy = SkuCommonLog.LIZ;
        SkuCommonLog.LIZ("SkuCommonSelfCalCurSkuIdToUpdate", new ALambdaS838S0100000_7(skuYataSpecFieldVOLIZ, 943));
        Object objLJIIIIZZ3 = this.LIZIZ.LJIIIIZZ("layout_optimize");
        if ((objLJIIIIZZ3 instanceof Integer) && (num = (Integer) objLJIIIIZZ3) != null && num.intValue() > 0) {
            str3 = (String) skuYataSpecFieldVOLIZ.LJFF.getValue();
        } else {
            str3 = (String) skuYataSpecFieldVOLIZ.LJ.getValue();
        }
        String str5 = (String) skuYataSpecFieldVOLIZ.LIZLLL.getValue();
        String str6 = (String) skuYataSpecFieldVOLIZ.LJII.getValue();
        if (str6 != null && !StringsKt__StringsKt.isBlank(str6) && str6 != null) {
            str2 = str6;
        } else if (str2 == null) {
            str2 = "";
        }
        return new C352940Dlp(str5, str3, (String) skuYataSpecFieldVOLIZ.LJI.getValue(), str2, linkedHashMap);
    }

    public SkuCommonCalCurSkuIdResultFunction(C349920Dgx c349920Dgx, YaTaInstance yataInstance) {
        Intrinsics.checkNotNullParameter(yataInstance, "yataInstance");
        this.LIZ = c349920Dgx;
        this.LIZIZ = yataInstance;
    }
}
