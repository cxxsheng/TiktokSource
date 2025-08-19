package com.bytedance.minigame.merge.bdpplatform.event;

import com.bytedance.bdp.bdpbase.core.BdpPluginConfig;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaChecker;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService;
import com.bytedance.minigame.merge.bdpplatform.event.BdpPlatformEvent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class BdpPlatformEventHelper {
    public static void mpSchemaAssess(final SchemaInfo schemaInfo, final String str) {
        ((BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class)).executeCPU(new Runnable() { // from class: com.bytedance.minigame.merge.bdpplatform.event.BdpPlatformEventHelper.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                SchemaChecker schemaChecker = SchemaChecker.INSTANCE;
                String value = schemaChecker.checkLaunchFrom(schemaInfo).getValue();
                String value2 = schemaChecker.checkTTid(schemaInfo).getValue();
                String value3 = schemaChecker.checkScene(schemaInfo).getValue();
                String value4 = schemaChecker.checkBdpSum(str).getValue();
                BdpPlatformEvent.Builder builder = BdpPlatformEvent.builder("bdp_schema_assess", schemaInfo);
                builder.kv("launch_from_check", value);
                builder.kv("ttid_check", value2);
                builder.kv("scene_check", value3);
                builder.kv("bdpsum_check", value4);
                builder.kv("schema_string", str);
                builder.flush();
            }
        });
    }

    public static void mpPluginLoad(final SchemaInfo schemaInfo, final String str, final Long l) {
        ((BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class)).executeCPU(new Runnable() { // from class: com.bytedance.minigame.merge.bdpplatform.event.BdpPlatformEventHelper.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                BdpPlatformEvent.Builder builder = BdpPlatformEvent.builder("bdp_plugin_load", schemaInfo);
                builder.kv("load_status", str);
                builder.kv("load_duration", l);
                builder.flush();
            }
        });
    }

    public static void mpLoadResult(final SchemaInfo schemaInfo, BdpPluginConfig bdpPluginConfig, final long j, final boolean z) {
        ((BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class)).executeCPU(new Runnable() { // from class: com.bytedance.minigame.merge.bdpplatform.event.BdpPlatformEventHelper.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                String str;
                String str2;
                BdpPlatformEvent.builder("mp_load_start", schemaInfo).flush();
                BdpPlatformEvent.Builder builder = BdpPlatformEvent.builder("mp_load_result", schemaInfo);
                builder.kv("load_state", "plugin_loading");
                if (z) {
                    str = "plugin load cancel";
                } else {
                    str = "plugin load fail";
                }
                builder.kv("error_msg", str);
                if (z) {
                    str2 = "cancel";
                } else {
                    str2 = "fail";
                }
                builder.kv("result_type", str2);
                builder.kv("duration", Long.valueOf(j));
                builder.flush();
            }
        });
    }
}
