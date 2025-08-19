package com.bytedance.android.window.shop.router;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.entranceinfo.IEntranceInfoService;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.apt.IECAPTService;
import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.model.entranceinfo.IEntranceInfo;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS415S0000000_2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class WindowEntranceInfoExtKt {
    public static final Set<WindowEntranceInfoScene> LIZ = SetsKt__SetsKt.setOf((Object[]) new WindowEntranceInfoScene[]{WindowEntranceInfoScene.ENTER_REPLAY, WindowEntranceInfoScene.ENTER_PRODUCT_DETAIL});

    public static final JSONObject LIZ(JSONObject jSONObject, WindowEntranceInfoScene scene, String str) {
        JSONObject jSONObjectOrNull;
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(scene, "scene");
        IEntranceInfo iEntranceInfoLIZIZ = LIZIZ(jSONObject, scene, str);
        if (iEntranceInfoLIZIZ != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(iEntranceInfoLIZIZ.getEntranceInfoString())) != null) {
            return jSONObjectOrNull;
        }
        return jSONObject;
    }

    public static final String LIZJ(JSONObject jSONObject, WindowEntranceInfoScene scene, String str) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(scene, "scene");
        IEntranceInfo iEntranceInfoLIZIZ = LIZIZ(jSONObject, scene, str);
        if (iEntranceInfoLIZIZ == null) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        }
        return iEntranceInfoLIZIZ.getEntranceInfoString();
    }

    public static final IEntranceInfo LIZIZ(JSONObject jSONObject, WindowEntranceInfoScene windowEntranceInfoScene, final String str) {
        IEntranceInfo iEntranceInfoInitEntranceInfo;
        final String entranceInfoString;
        IECAPTService iECAPTService;
        String entranceInfoString2;
        if (!ECSettingKeys.getEC_WINDOW_USE_ENTRANCE_INFO_SDK()) {
            return null;
        }
        IEntranceInfoService iEntranceInfoService = (IEntranceInfoService) ECSdk.INSTANCE.getService(IEntranceInfoService.class);
        if (iEntranceInfoService != null) {
            iEntranceInfoInitEntranceInfo = iEntranceInfoService.initEntranceInfo(windowEntranceInfoScene.getEntranceInfoScene(), str);
        } else {
            iEntranceInfoInitEntranceInfo = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            linkedHashMap.put(next, jSONObject.get(next));
        }
        if (iEntranceInfoInitEntranceInfo != null) {
            iEntranceInfoInitEntranceInfo.putIf(linkedHashMap, AFLambdaS415S0000000_2.get$arr$(11));
        }
        if (ECAppInfoService.INSTANCE.isDebugOrLocalTest() && (iECAPTService = (IECAPTService) ECSdk.INSTANCE.getService(IECAPTService.class)) != null) {
            String scene = windowEntranceInfoScene.getEntranceInfoScene().getScene();
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            if (iEntranceInfoInitEntranceInfo != null) {
                entranceInfoString2 = iEntranceInfoInitEntranceInfo.getEntranceInfoString();
            } else {
                entranceInfoString2 = null;
            }
            iECAPTService.diff(scene, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, entranceInfoString2);
        }
        if (LIZ.contains(windowEntranceInfoScene)) {
            final String scene2 = windowEntranceInfoScene.getEntranceInfoScene().getScene();
            final String page = windowEntranceInfoScene.getEntranceInfoScene().getPage();
            if (iEntranceInfoInitEntranceInfo != null) {
                entranceInfoString = iEntranceInfoInitEntranceInfo.getEntranceInfoString();
            } else {
                entranceInfoString = null;
            }
            new BaseMetricsEvent(scene2, page, str, entranceInfoString) { // from class: X.0D7m
                public final String a;
                public final String b;
                public final String c;
                public final String d;

                @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
                public final void buildParams() {
                    appendParam("location", this.a);
                    appendParam("business", this.b);
                    appendParam("in_schema", this.c);
                    appendParam("out_schema", this.d);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super("schema_report");
                    Intrinsics.checkNotNullParameter(scene2, "location");
                    Intrinsics.checkNotNullParameter(page, "business");
                    this.a = scene2;
                    this.b = page;
                    this.c = str;
                    this.d = entranceInfoString;
                }
            }.post(null, null);
        }
        return iEntranceInfoInitEntranceInfo;
    }
}
