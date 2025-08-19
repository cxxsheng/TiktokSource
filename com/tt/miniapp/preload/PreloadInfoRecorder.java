package com.tt.miniapp.preload;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVService;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchTaskOptService;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadEntity;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS73S0100100_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class PreloadInfoRecorder {
    public static Boolean mRecordEnable;
    public static final PreloadInfoRecorder INSTANCE = new PreloadInfoRecorder();
    public static final AtomicBoolean recordSdkInit = new AtomicBoolean(false);

    @JvmStatic
    public static final void flushRecordWhenSdkInit(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        getFlushRecordWhenSdkInitTask(context).start();
    }

    public final void clearPreloadRecord(Context context) {
        getSp(context).edit().clear().apply();
    }

    public final SharedPreferences getSp(Context context) {
        SharedPreferences processSafeSp = ((BdpAppKVService) BdpManager.getInst().getService(BdpAppKVService.class)).getProcessSafeSp(context, "preload_info_record");
        Intrinsics.checkNotNullExpressionValue(processSafeSp, "getInst().getService(Bdp…        SP_NAME\n        )");
        return processSafeSp;
    }

    @JvmStatic
    public static final Chain<Unit> getFlushRecordWhenSdkInitTask(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!recordSdkInit.compareAndSet(false, true)) {
            return Chain.Companion.simple(Unit.INSTANCE);
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnCPU();
        return chainCreate.join(new ALambdaS948S0100000_11(context, 609));
    }

    public final boolean enableRecord(Context context) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Boolean bool = mRecordEnable;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (SettingsDAO.getInt(context, 0, Settings.BDP_CLIENT_AI_CONFIG, Settings.BdpClientAIConfig.ENABLE_PRELOAD_RECORD) == 1) {
            z = true;
        } else {
            z = false;
        }
        mRecordEnable = Boolean.valueOf(z);
        return z;
    }

    public static final class PreloadRecord {
        public final String scheme;
        public final long timestamp;

        public PreloadRecord(String scheme, long j) {
            Intrinsics.checkNotNullParameter(scheme, "scheme");
            this.scheme = scheme;
            this.timestamp = j;
        }
    }

    public final void removePreloadRecord(Context context, String str) {
        getSp(context).edit().remove(str).apply();
    }

    @JvmStatic
    public static final void recordPreloadInfo(Context context, BdpAppPreloadEntity entity) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(entity, "entity");
        if (!INSTANCE.enableRecord(context)) {
            return;
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        chainCreate.map(new ALambdaS587S0200000_11(context, entity, 252)).start();
    }

    @JvmStatic
    public static final void updatePreloadRecord(BdpAppContext appContext, long j) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (!INSTANCE.enableRecord(appContext.getApplicationContext())) {
            return;
        }
        ((LaunchTaskOptService) appContext.getService(LaunchTaskOptService.class)).delayIOTask("updatePreloadRecord", new ALambdaS73S0100100_11(appContext, j, 7));
    }

    public final PreloadRecord getPreloadRecord(Context context, String str) {
        String string = getSp(context).getString(str, "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            String scheme = jSONObject.optString("scheme");
            long jOptLong = jSONObject.optLong("timestamp");
            TextUtils.isEmpty(scheme);
            Intrinsics.checkNotNullExpressionValue(scheme, "scheme");
            return new PreloadRecord(scheme, jOptLong);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.pre1.pre115", "gprerec", "java/lang/Throwable", ProfileManager.VERSION);
            if (!DebugUtil.DEBUGLOG) {
                return null;
            }
            BdpLogger.d("PreloadInfoRecorder", th);
            return null;
        }
    }

    public final void setPreloadRecord(Context context, String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("scheme", str2);
        jSONObject.put("timestamp", System.currentTimeMillis());
        getSp(context).edit().putString(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).apply();
    }

    public final void reportPreloadRecordEvent(final BdpAppContext bdpAppContext, final long j, final PreloadRecord preloadRecord, final boolean z) {
        SchemaInfo schemeInfo;
        IAppInfo appInfo;
        final SchemaInfo schemaInfo = SchemaInfo.Companion.parse(preloadRecord.scheme);
        if (bdpAppContext == null || (appInfo = bdpAppContext.getAppInfo()) == null || (schemeInfo = appInfo.getSchemeInfo()) == null) {
            schemeInfo = schemaInfo;
        }
        Event.Builder builder = Event.builder("mp_preload_record", bdpAppContext, schemeInfo, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.preload.PreloadInfoRecorder.reportPreloadRecordEvent.1
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                Object scene;
                String location;
                String startPagePath;
                IAppInfo appInfo2;
                SchemaInfo schemeInfo2;
                String schema;
                kv("preload_duration", Long.valueOf(j - preloadRecord.timestamp));
                kv("preload_is_open", Integer.valueOf(z ? 1 : 0));
                SchemaInfo schemaInfo2 = schemaInfo;
                if (schemaInfo2 == null || (scene = schemaInfo2.getScene()) == null) {
                    scene = 0;
                }
                kv("preload_scene", scene);
                SchemaInfo schemaInfo3 = schemaInfo;
                String launchFrom = null;
                if (schemaInfo3 != null) {
                    launchFrom = schemaInfo3.getLaunchFrom();
                }
                String str = "";
                if (launchFrom == null) {
                    launchFrom = "";
                }
                kv("preload_launch_from", launchFrom);
                SchemaInfo schemaInfo4 = schemaInfo;
                if (schemaInfo4 == null || (location = schemaInfo4.getLocation()) == null) {
                    location = "";
                }
                kv("preload_location", location);
                kv("preload_scheme", preloadRecord.scheme);
                SchemaInfo schemaInfo5 = schemaInfo;
                if (schemaInfo5 == null || (startPagePath = schemaInfo5.getStartPagePath()) == null) {
                    startPagePath = "";
                }
                kv("preload_start_page_path", startPagePath);
                if (z) {
                    BdpAppContext bdpAppContext2 = bdpAppContext;
                    if (bdpAppContext2 != null && (appInfo2 = bdpAppContext2.getAppInfo()) != null && (schemeInfo2 = appInfo2.getSchemeInfo()) != null && (schema = schemeInfo2.toSchema()) != null) {
                        str = schema;
                    }
                    kv("launch_schema", str);
                }
            }
        });
        builder.flush();
    }
}
