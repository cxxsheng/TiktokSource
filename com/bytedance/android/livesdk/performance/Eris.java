package com.bytedance.android.livesdk.performance;

import X.C04YG;
import X.C0C7G;
import X.C442650HHg;
import X.C914920Zo7;
import X.C915040ZoJ;
import X.C915060ZoL;
import X.C936910aNa;
import X.InterfaceC915050ZoK;
import android.app.Application;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.eris.MemoryAnalyzer;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class Eris {
    @JvmStatic
    public static final void LIZ(final Map<String, Long> map) {
        Long l;
        Application applicationLIZ;
        long jCurrentTimeMillis;
        final RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null) {
            return;
        }
        final boolean zBooleanValue = roomContextLIZLLL.isAnchor().getValue().booleanValue();
        C915040ZoJ value = C914920Zo7.LIZ.getValue();
        if (zBooleanValue) {
            if (!value.LIZ) {
                return;
            }
        } else if (!value.LIZIZ) {
            return;
        }
        final String idStr = roomContextLIZLLL.getRoom().getValue().getIdStr();
        Intrinsics.checkNotNullExpressionValue(idStr, "<get-idStr>(...)");
        if (idStr.length() != 0 && map != null && (l = map.get("mem_java_used")) != null) {
            final long jLongValue = l.longValue();
            final long jMaxMemory = Runtime.getRuntime().maxMemory();
            if (jLongValue <= 0 || jMaxMemory <= 0 || (100 * jLongValue) / jMaxMemory < value.LIZJ || (applicationLIZ = C442650HHg.LIZ()) == null) {
                return;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (C915060ZoL.LIZ == null) {
                C915060ZoL.LIZ = KevaSpAopHook.getSharedPreferences(applicationLIZ, "live_eris_sp", 0);
            }
            SharedPreferences sharedPreferences = C915060ZoL.LIZ;
            if (sharedPreferences == null) {
                jCurrentTimeMillis = System.currentTimeMillis();
            } else {
                jCurrentTimeMillis = sharedPreferences.getLong("last_analyse_time", 0L);
            }
            if (jCurrentTimeMillis2 - jCurrentTimeMillis < value.LIZ()) {
                return;
            }
            if (C915060ZoL.LIZ == null) {
                C915060ZoL.LIZ = KevaSpAopHook.getSharedPreferences(applicationLIZ, "live_eris_sp", 0);
            }
            SharedPreferences sharedPreferences2 = C915060ZoL.LIZ;
            if (sharedPreferences2 != null) {
                sharedPreferences2.edit().putLong("last_analyse_time", jCurrentTimeMillis2).apply();
            }
            MemoryAnalyzer.analyseClassInstanceCount(applicationLIZ, value.LIZLLL, value.LJ, value.LJFF, (Executor) null, new InterfaceC915050ZoK() { // from class: com.bytedance.android.livesdk.performance.Eris$tryReportClassInstanceCount$1
                @Override // X.InterfaceC915050ZoK
                public final void LIZ(File file) throws JSONException {
                    if (file != null && file.exists()) {
                        JSONObject jSONObject = new JSONObject();
                        JSONObject jSONObject2 = new JSONObject();
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject.put("anchor", zBooleanValue);
                        jSONObject3.put("roomid", idStr);
                        Room value2 = roomContextLIZLLL.getRoom().getValue();
                        jSONObject.put("roomtype", C0C7G.LIZ(value2.getStreamType()));
                        jSONObject3.put("owneruid", value2.getOwnerUserIdString());
                        jSONObject2.put("java_used_heap", jLongValue);
                        jSONObject2.put("java_max_heap", jMaxMemory);
                        Long l2 = map.get("mem_java_total");
                        if (l2 != null) {
                            jSONObject2.put("java_total_heap", l2.longValue());
                        }
                        Long l3 = map.get("mem_pss_total");
                        if (l3 != null) {
                            jSONObject2.put("pss", l3.longValue());
                        }
                        Long l4 = map.get("mem_vmsize");
                        if (l4 != null) {
                            jSONObject2.put("vmsize", l4.longValue());
                        }
                        JSONArray jSONArray = new JSONArray();
                        try {
                            FilesKt__FileReadWriteKt.forEachLine$default(file, null, new ALambdaS893S0100000_9(jSONArray, 18), 1, null);
                            jSONObject3.put("memoryfinalsnapshot", jSONArray);
                            C936910aNa.LJI("livesdk_metrics_memory", jSONObject, jSONObject2, jSONObject3);
                        } catch (IOException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.pe.Eris$tryReportClassInstanceCount$1", "afterAnalyze", "java/io/IOException", ProfileManager.VERSION);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    }
                }
            });
        }
    }
}
