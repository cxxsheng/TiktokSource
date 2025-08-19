package com.bytedance.android.livesdkapi.enterparam;

import X.C921600Zyt;
import android.util.LruCache;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewEtData;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class PreviewEtDataManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PreviewEtDataManager$supportedKeyList$2) new Function0<List<? extends String>>() { // from class: com.bytedance.android.livesdkapi.enterparam.PreviewEtDataManager$supportedKeyList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends String> invoke() {
            return new SSettingKey<List<? extends String>>() { // from class: X.01jP
                {
                    new ArrayList();
                    new ArrayList();
                }
            }.getValue();
        }
    });
    public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"enter_method", "enter_from_merge", "enter_from", "is_other_channel", "source", "enter_from_ad_type"});
    public static final LruCache<Integer, C921600Zyt> LIZJ = new LruCache<>(20);

    public static Map LIZJ(String str) throws JSONException {
        Object obj;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                linkedHashMap.put(next, JSONObjectProtectorUtils.getString(jSONObject, next));
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv4.ent2.pre83", "tma", "org/json/JSONException", ProfileManager.VERSION);
            try {
                JSONObject jSONObject2 = new JSONObject();
                Object message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                jSONObject2.put("message", message);
                jSONObject2.put(MiPushMessage.KEY_EXTRA, e.toString());
                jSONObject2.put("value", jSONObject2);
                Result.m1866constructorimpl(jSONObject2);
                obj = jSONObject2;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.liv4.ent2.pre83", "tma", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                obj = objCreateFailure;
            }
            boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
            Object obj2 = obj;
            if (zM1872isFailureimpl) {
                obj2 = null;
            }
            JSONObject jSONObject3 = (JSONObject) obj2;
            IMiddlewareLiveService iMiddlewareLiveService = (IMiddlewareLiveService) ServiceManager.getService(IMiddlewareLiveService.class);
            if (iMiddlewareLiveService != null && iMiddlewareLiveService.getCommonMonitorService() != null) {
                LiveTracingMonitor.LJII("ttlive_preview_et_data_parse_error", jSONObject3, null, null);
            }
        }
        return linkedHashMap;
    }

    public static C921600Zyt LIZ(PreviewEtData etData) {
        Map mapEmptyMap;
        Map mapEmptyMap2;
        Map mapEmptyMap3;
        Map mapEmptyMap4;
        Map mapEmptyMap5;
        Map mapEmptyMap6;
        Intrinsics.checkNotNullParameter(etData, "etData");
        LruCache<Integer, C921600Zyt> lruCache = LIZJ;
        if (lruCache.get(Integer.valueOf(etData.hashCode())) != null) {
            return lruCache.get(Integer.valueOf(etData.hashCode()));
        }
        String enterRoom = etData.getEnterRoom();
        if (enterRoom != null) {
            mapEmptyMap = LIZJ(enterRoom);
        } else {
            mapEmptyMap = Collections.emptyMap();
            Intrinsics.checkNotNullExpressionValue(mapEmptyMap, "emptyMap(...)");
        }
        String mobParams = etData.getMobParams();
        if (mobParams != null) {
            mapEmptyMap2 = LIZJ(mobParams);
        } else {
            mapEmptyMap2 = Collections.emptyMap();
            Intrinsics.checkNotNullExpressionValue(mapEmptyMap2, "emptyMap(...)");
        }
        String params = etData.getParams();
        if (params != null) {
            mapEmptyMap3 = LIZJ(params);
        } else {
            mapEmptyMap3 = Collections.emptyMap();
            Intrinsics.checkNotNullExpressionValue(mapEmptyMap3, "emptyMap(...)");
        }
        String firstRoomParams = etData.getFirstRoomParams();
        if (firstRoomParams != null) {
            mapEmptyMap4 = LIZJ(firstRoomParams);
        } else {
            mapEmptyMap4 = Collections.emptyMap();
            Intrinsics.checkNotNullExpressionValue(mapEmptyMap4, "emptyMap(...)");
        }
        String firstRoomMobParams = etData.getFirstRoomMobParams();
        if (firstRoomMobParams != null) {
            mapEmptyMap5 = LIZJ(firstRoomMobParams);
        } else {
            mapEmptyMap5 = Collections.emptyMap();
            Intrinsics.checkNotNullExpressionValue(mapEmptyMap5, "emptyMap(...)");
        }
        String firstShowRoomParams = etData.getFirstShowRoomParams();
        if (firstShowRoomParams != null) {
            mapEmptyMap6 = LIZJ(firstShowRoomParams);
        } else {
            mapEmptyMap6 = Collections.emptyMap();
            Intrinsics.checkNotNullExpressionValue(mapEmptyMap6, "emptyMap(...)");
        }
        C921600Zyt c921600Zyt = new C921600Zyt(mapEmptyMap, mapEmptyMap2, mapEmptyMap3, mapEmptyMap4, mapEmptyMap5, mapEmptyMap6);
        lruCache.put(Integer.valueOf(etData.hashCode()), c921600Zyt);
        return c921600Zyt;
    }

    @JvmStatic
    public static final void LIZIZ(HashMap map, Map map2) {
        if (map2 != null && map != null) {
            for (Map.Entry entry : map2.entrySet()) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
    }
}
