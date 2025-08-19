package com.tt.miniapp.settings.data;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.monitor.BdpAppMonitor;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.monitor.BdpHostMonitorService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class SettingsDiffUploader {
    public static final SettingsDiffUploader INSTANCE = new SettingsDiffUploader();

    public final void mpUploadDiff(JSONObject oldSettings, JSONObject newSettings) {
        Intrinsics.checkNotNullParameter(oldSettings, "oldSettings");
        Intrinsics.checkNotNullParameter(newSettings, "newSettings");
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS560S0200000_35(newSettings, oldSettings, 85));
    }

    public final List<String> getDiffKeys(JSONObject jSONObject, JSONObject jSONObject2) {
        Object objOpt;
        Object objOpt2;
        String strValueOf;
        String strValueOf2;
        ArrayList arrayList = new ArrayList();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "newData.keys()");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                objOpt = jSONObject.opt(next);
                objOpt2 = jSONObject2.opt(next);
                strValueOf = String.valueOf(objOpt);
                strValueOf2 = String.valueOf(objOpt2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.set1.dat.set12", "gdifkey1", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("SettingsDiffUploader", "settings diff fail: ", e);
            }
            if ((objOpt instanceof JSONObject) && (objOpt2 instanceof JSONObject)) {
                try {
                    JsonElement jsonElement = new JsonParser().parse(strValueOf);
                    Intrinsics.checkNotNull(jsonElement, "null cannot be cast to non-null type com.google.gson.JsonObject");
                    JsonElement jsonElement2 = new JsonParser().parse(strValueOf2);
                    Intrinsics.checkNotNull(jsonElement2, "null cannot be cast to non-null type com.google.gson.JsonObject");
                    if (!Intrinsics.areEqual((JsonObject) jsonElement, (JsonObject) jsonElement2)) {
                        arrayList.add(next);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.tt.m.set1.dat.set12", "gdifkey1", "java/lang/Exception", ProfileManager.VERSION);
                    if (!TextUtils.equals(strValueOf, strValueOf2)) {
                        arrayList.add(next);
                    }
                }
            } else if (!TextUtils.equals(strValueOf, strValueOf2)) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public final void uploadDiffKeys(List<String> list, String str) {
        if (list != null && !list.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("iron_man_settings_diff_key_");
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            List listSorted = CollectionsKt___CollectionsKt.sorted(list);
            BdpLogger.i(strRelease, listSorted.toString());
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject.put("iron_man_settings_diff_keys", listSorted);
                jSONObject2.put("iron_man_settings_diff_count", listSorted.size());
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.set1.dat.set12", "updifkey1", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogger.i("SettingsDiffUploader", "json put error");
            }
            BdpHostMonitorService bdpHostMonitorService = (BdpHostMonitorService) BdpManager.getInst().getService(BdpHostMonitorService.class);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("monitorObject: ");
            sb2.append(jSONObject);
            BdpLogger.i("SettingsDiffUploader", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("metricObject: ");
            sb3.append(jSONObject2);
            BdpLogger.i("SettingsDiffUploader", StringBuilderCache.release(sb3));
            if (bdpHostMonitorService != null) {
                bdpHostMonitorService.monitorEvent("settings_diff_monitor", jSONObject, jSONObject2, new JSONObject());
            } else {
                BdpLogger.i("SettingsDiffUploader", "BdpHostMonitorService impl is null.");
            }
            BdpAppMonitor.event(null, "settings_diff_monitor", jSONObject, jSONObject2, new JSONObject());
            return;
        }
        BdpLogger.i("SettingsDiffUploader", "no diff keys");
    }
}
