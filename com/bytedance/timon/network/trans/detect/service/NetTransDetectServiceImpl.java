package com.bytedance.timon.network.trans.detect.service;

import X.C1242280iK7;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.network.api.model.TMContentDetectionItem;
import com.bytedance.timon.network.api.model.TMContentDetectionItemType;
import com.bytedance.timon.network.api.service.INetTransDetectService;
import com.bytedance.timon.network.trans.detect.config.TransDetectConfigManager;
import com.bytedance.timon.network.trans.detect.detector.TransRequestDetector;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class NetTransDetectServiceImpl implements INetTransDetectService {
    public static volatile NetTransDetectServiceImpl LIZ;

    public static NetTransDetectServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (NetTransDetectServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new NetTransDetectServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.timon.network.api.service.INetTransDetectService
    public final void LIZ(String str, JSONObject jSONObject) {
        if (!TransDetectConfigManager.LIZLLL) {
            return;
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        C1242280iK7 c1242280iK7 = new C1242280iK7("log.snssdk.com", "/service/2/app_log", null, 16371);
        try {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.tim.n.trans.detect.se.NetTransDetectServiceImpl", "detectAppLog", "java/lang/Exception", ProfileManager.VERSION);
        }
        new TransRequestDetector().LJI(new TMContentDetectionItem(c1242280iK7, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("event", str)), TMContentDetectionItemType.APPLOG));
    }

    @Override // com.bytedance.timon.network.api.service.INetTransDetectService
    public final void LIZIZ(String str, Map map, byte[] bArr) throws JSONException {
        if (!TransDetectConfigManager.LJ) {
            return;
        }
        JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(new JSONObject(new String(bArr, Charsets.UTF_8)), "list");
        Intrinsics.checkExpressionValueIsNotNull(jSONArray, "detectJS.getJSONArray(\"list\")");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object obj = jSONArray.get(i);
            if (obj != null) {
                JSONObject jSONObject = (JSONObject) obj;
                JSONArray jSONArray2 = JSONObjectProtectorUtils.getJSONArray(jSONObject, "data");
                int length2 = jSONArray2.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    arrayList.add(jSONArray2.get(i2).toString());
                }
                arrayList2.add(jSONObject.get("header").toString());
            } else {
                throw new TypeCastException("null cannot be cast to non-null type org.json.JSONObject");
            }
        }
        URL url = new URL(str);
        String host = url.getHost();
        Intrinsics.checkExpressionValueIsNotNull(host, "urlItem.host");
        String path = url.getPath();
        Intrinsics.checkExpressionValueIsNotNull(path, "urlItem.path");
        C1242280iK7 c1242280iK7 = new C1242280iK7(host, path, map, 15347);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            JSONObject jSONObject2 = new JSONObject(str2);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (jSONObject2.has("log_type")) {
                linkedHashMap.put("log_type", jSONObject2.get("log_type").toString());
            }
            if (jSONObject2.has("service")) {
                linkedHashMap.put("service", jSONObject2.get("service").toString());
            }
            new TransRequestDetector().LJI(new TMContentDetectionItem(c1242280iK7, str2, linkedHashMap, TMContentDetectionItemType.MONITOR));
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            new TransRequestDetector().LJI(new TMContentDetectionItem(c1242280iK7, (String) it2.next(), null, TMContentDetectionItemType.MONITORHEADER));
        }
    }
}
