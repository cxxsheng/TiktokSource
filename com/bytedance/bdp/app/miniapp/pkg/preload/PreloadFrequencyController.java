package com.bytedance.bdp.app.miniapp.pkg.preload;

import X.C0IYW;
import X.C492301p8;
import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileManager;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVService;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class PreloadFrequencyController {
    public static final PreloadFrequencyController INSTANCE = new PreloadFrequencyController();
    public static final HashMap<String, Long> LIZ = new HashMap<>();
    public static C0IYW LIZIZ;

    public static SharedPreferences LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BdpAppKVService bdpAppKVService = (BdpAppKVService) BdpManager.getInst().getService(BdpAppKVService.class);
        if (bdpAppKVService == null) {
            return null;
        }
        return bdpAppKVService.getSharedPreferences(context, "bdp_app_preload_time");
    }

    public final synchronized C0IYW LIZIZ(Context context) {
        C0IYW c0iywLIZ;
        c0iywLIZ = LIZIZ;
        if (c0iywLIZ == null) {
            JSONObject jSONObject = SettingsDAO.getJSONObject(context, Settings.BDP_PRELOAD_FREQUENCY_CONTROL);
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            c0iywLIZ = C492301p8.LIZ(jSONObject);
            LIZIZ = c0iywLIZ;
        }
        return c0iywLIZ;
    }

    public final boolean isFrequencyControlled(Context context, SchemaInfo entity, TriggerType triggerType, MiniAppMetaInfo localMeta) {
        Long l;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        Intrinsics.checkNotNullParameter(localMeta, "localMeta");
        if (triggerType != TriggerType.preload) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("skip frequency control ");
            sb.append(triggerType.name());
            BdpLogger.i("PreloadFrequencyController", StringBuilderCache.release(sb));
            HashMap<String, Long> map = LIZ;
            synchronized (map) {
                map.put(entity.getAppId(), Long.valueOf(System.currentTimeMillis()));
            }
            return false;
        }
        C0IYW c0iywLIZIZ = LIZIZ(context);
        String appId = entity.getAppId();
        String scene = entity.getScene();
        if (!c0iywLIZIZ.LIZIZ.contains(appId) && !c0iywLIZIZ.LIZJ.contains(scene)) {
            long j = c0iywLIZIZ.LIZ * 1000;
            if (j > 0) {
                String appId2 = entity.getAppId();
                HashMap<String, Long> map2 = LIZ;
                synchronized (map2) {
                    l = map2.get(appId2);
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (l != null && jCurrentTimeMillis - l.longValue() <= j) {
                    z = false;
                } else {
                    z = true;
                }
                long j2 = 1000;
                long j3 = localMeta.currentTimeStamp * j2;
                if (jCurrentTimeMillis > j3 && jCurrentTimeMillis - j3 <= j) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z && z2) {
                    synchronized (map2) {
                        map2.put(appId2, Long.valueOf(jCurrentTimeMillis));
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("update short frequency time appId:");
                    sb2.append(appId2);
                    sb2.append(" triggerType:");
                    sb2.append(triggerType.name());
                    BdpLogger.i("PreloadFrequencyController", StringBuilderCache.release(sb2));
                    JSONObject jSONObjectOptJSONObject = localMeta.getOriginData().optJSONObject("lcp_image");
                    if (jSONObjectOptJSONObject != null && System.currentTimeMillis() / j2 > jSONObjectOptJSONObject.optLong("expiration_time")) {
                        return false;
                    }
                    JSONObject jSONObjectOptJSONObject2 = localMeta.getOriginData().optJSONObject("launch_route_path");
                    if (jSONObjectOptJSONObject2 != null && System.currentTimeMillis() / j2 > jSONObjectOptJSONObject2.optLong("expiration_time")) {
                        return false;
                    }
                    C0IYW c0iywLIZIZ2 = LIZIZ(context);
                    String appId3 = entity.getAppId();
                    String scene2 = entity.getScene();
                    if (!c0iywLIZIZ2.LJ.contains(appId3) && !c0iywLIZIZ2.LJFF.contains(scene2)) {
                        long j4 = c0iywLIZIZ2.LIZLLL * j2;
                        if (j4 > 0) {
                            if (MiniAppFileManager.getLocalLaunchCounter(context, appId2) > 0) {
                                SharedPreferences sharedPreferencesLIZ = LIZ(context);
                                if (sharedPreferencesLIZ != null) {
                                    SharedPreferences.Editor editorEdit = sharedPreferencesLIZ.edit();
                                    editorEdit.remove(appId2);
                                    editorEdit.apply();
                                    return false;
                                }
                                return false;
                            }
                            SharedPreferences sharedPreferencesLIZ2 = LIZ(context);
                            if (sharedPreferencesLIZ2 != null) {
                                long j5 = sharedPreferencesLIZ2.getLong(appId2, 0L);
                                if (j5 > 0 && jCurrentTimeMillis - j5 < j4) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("preload block by long frequency limit lastUpdateTime:");
                                    sb3.append(j5);
                                    sb3.append(" curTime:");
                                    sb3.append(jCurrentTimeMillis);
                                    BdpLogger.i("PreloadFrequencyController", StringBuilderCache.release(sb3));
                                    return true;
                                }
                            }
                            SharedPreferences sharedPreferencesLIZ3 = LIZ(context);
                            if (sharedPreferencesLIZ3 != null) {
                                SharedPreferences.Editor editorEdit2 = sharedPreferencesLIZ3.edit();
                                editorEdit2.putLong(appId2, jCurrentTimeMillis);
                                editorEdit2.apply();
                            }
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("update local long frequency limit time ");
                            sb4.append(jCurrentTimeMillis);
                            BdpLogger.i("PreloadFrequencyController", StringBuilderCache.release(sb4));
                            return false;
                        }
                    }
                    BdpLogger.i("PreloadFrequencyController", "long frequency limit closed");
                    return false;
                }
                BdpLogger.i("PreloadFrequencyController", "preload block by short frequency limit");
                return true;
            }
        }
        BdpLogger.i("PreloadFrequencyController", "short frequency limit closed");
        return false;
    }
}
