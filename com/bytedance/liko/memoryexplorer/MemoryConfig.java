package com.bytedance.liko.memoryexplorer;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.liko.memoryexplorer.analyse.trace.AndroidExcludeRefs;
import com.bytedance.liko.memoryexplorer.analyse.trace.ExcludedRefs;
import com.bytedance.liko.memoryexplorer.android.AndroidOS;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedList;
import java.util.List;
import org.eclipse.mat.json.JSONArray;
import org.eclipse.mat.json.JSONException;
import org.eclipse.mat.json.JSONObject;

/* loaded from: classes21.dex */
public class MemoryConfig {
    public String SERVERURL;
    public String SERVERURL_SUFFIX = "monitor/collect/c/exception";
    public final String adbPath;
    public int aid;
    public final String app_version;
    public final boolean bigObjectFilterSystem;
    public final int bigObjectLatitude;
    public final long bitmapLatitude;
    public final int bitmapMinSize;
    public final String channel;
    public final boolean deleteDumpFile;
    public final List<String> detectedClasses;
    public final String device_brand;
    public final String device_id;
    public final String device_manufacturer;
    public final String device_model;
    public final String dumpFilePath;
    public final int dumpHprofWaitTime;
    public final boolean dumpSelf;
    public final boolean enableMonkey;
    public final String env;
    public ExcludedRefs excludedRefs;
    public final String mainActivity;
    public final String mappingFilePath;
    public final String monkeyCommand;
    public final boolean objectInstanceFilterSystem;
    public final int objectInstanceLatitude;
    public final int os_api;
    public final String os_version;
    public boolean oversea;
    public final String packageName;
    public final int pullHprofWaitTime;
    public final String region;
    public final String release_build;
    public int strategy;
    public final boolean supportBigObjectAnalysis;
    public final boolean supportBitmapAnalysis;
    public final boolean supportObjectInstanceAnalysis;
    public final String update_versioncode;
    public final boolean uploadToSlardar;
    public final String versionName;
    public int versioncode;
    public static JSONObject sJsonConfig = new JSONObject();
    public static MemoryConfig sConfig = null;

    public JSONObject getJsonConfig() {
        return sJsonConfig;
    }

    public static MemoryConfig getMemoryConfig() {
        if (sConfig == null) {
            sConfig = new MemoryConfig(sJsonConfig);
        }
        return sConfig;
    }

    public boolean canRunMonkey() {
        String str = this.monkeyCommand;
        if (str != null && str.length() > 0) {
            return true;
        }
        return false;
    }

    public static MemoryConfig changeMemoryConfig(JSONObject jSONObject) {
        if (jSONObject != null) {
            sJsonConfig = jSONObject;
            sConfig = new MemoryConfig(jSONObject);
        }
        return sConfig;
    }

    public static void initJsonConfig(String str) {
        try {
            sJsonConfig = new JSONObject(str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.lik1.mem2.MemoryConfig", "initJsonConfig", "org/eclipse/mat/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static MemoryConfig getMemoryConfigWithUpdateVersionCode(String str) {
        String strOptString = sJsonConfig.optString("update_version_code", "");
        MemoryConfig memoryConfig = null;
        try {
            sJsonConfig.put("update_version_code", str);
            MemoryConfig memoryConfig2 = new MemoryConfig(sJsonConfig);
            try {
                sJsonConfig.put("update_version_code", strOptString);
                return memoryConfig2;
            } catch (JSONException e) {
                e = e;
                memoryConfig = memoryConfig2;
                CatcherTrace.reportThrowable(e, "c.b.lik1.mem2.MemoryConfig", "getMemoryConfigWithUpdateVersionCode", "org/eclipse/mat/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                MemoryConfig memoryConfig3 = memoryConfig;
                if (memoryConfig3 == null) {
                    return getMemoryConfig();
                }
                return memoryConfig3;
            }
        } catch (JSONException e2) {
            e = e2;
        }
    }

    public void buildExcludeRefs(JSONArray jSONArray) {
        ExcludedRefs.Builder builder = new ExcludedRefs.Builder();
        builder.thread("FinalizerWatchdogDaemon");
        builder.thread("main");
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                parseExcludeRef(builder, jSONArray.optJSONObject(i));
            }
        }
        AndroidExcludeRefs.buildSystemExcludeRefs(builder);
        this.excludedRefs = builder.build();
    }

    public MemoryConfig(JSONObject jSONObject) {
        LinkedList linkedList = new LinkedList();
        this.detectedClasses = linkedList;
        this.excludedRefs = null;
        this.oversea = jSONObject.optBoolean("oversea", false);
        this.env = jSONObject.optString("env", "prod");
        String strOptString = jSONObject.optString("url");
        if (this.oversea) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strOptString);
            sb.append(this.SERVERURL_SUFFIX);
            this.SERVERURL = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strOptString);
            sb2.append(this.SERVERURL_SUFFIX);
            this.SERVERURL = StringBuilderCache.release(sb2);
        }
        this.adbPath = jSONObject.optString("adbPath");
        this.mappingFilePath = jSONObject.optString("mappingFilePath", "");
        this.strategy = jSONObject.optInt("strategy", 0);
        this.aid = jSONObject.optInt("aid", 1180);
        this.channel = jSONObject.optString("channel", "local_test");
        this.device_id = jSONObject.optString("device_id", "");
        this.app_version = jSONObject.optString(Constants.EXTRA_KEY_APP_VERSION, "");
        this.update_versioncode = jSONObject.optString("update_version_code", "");
        this.packageName = jSONObject.optString("process_name", "com.ss.android.ugc.trill");
        this.versionName = jSONObject.optString("version_name", "9.8");
        this.versioncode = jSONObject.optInt("version_code", 9700);
        this.region = jSONObject.optString("region", "feizhou");
        this.mainActivity = jSONObject.optString("mainActivity");
        this.monkeyCommand = jSONObject.optString("monkeyCommand");
        this.dumpSelf = jSONObject.optBoolean("dumpSelf", false);
        this.uploadToSlardar = jSONObject.optBoolean("uploadToSlardar", true);
        this.dumpHprofWaitTime = jSONObject.optInt("dump_hprof_wait_time", 20);
        this.pullHprofWaitTime = jSONObject.optInt("pull_hprof_wait_time", 60);
        this.enableMonkey = jSONObject.optBoolean("enableMonkey", false);
        this.dumpFilePath = jSONObject.optString("dumpFilePath", "");
        this.deleteDumpFile = jSONObject.optBoolean("delete_dump_file", false);
        this.os_version = jSONObject.optString("os_version", AndroidOS.RELEASE);
        this.os_api = jSONObject.optInt("os_api", AndroidOS.SDK_INT);
        this.device_model = jSONObject.optString("device_model", AndroidOS.MODEL);
        this.device_brand = jSONObject.optString("device_brand", AndroidOS.MANUFACTURER);
        this.device_manufacturer = jSONObject.optString("device_manufacturer", AndroidOS.MANUFACTURER);
        this.supportBigObjectAnalysis = jSONObject.optBoolean("supportBigObjectAnalysis", true);
        this.bigObjectFilterSystem = jSONObject.optBoolean("bigObjectFilterSystem", true);
        this.bigObjectLatitude = jSONObject.optInt("bigObjectLatitude", 3);
        this.supportObjectInstanceAnalysis = jSONObject.optBoolean("supportObjectInstanceAnalysis", true);
        this.objectInstanceFilterSystem = jSONObject.optBoolean("objectInstanceFilterSystem", true);
        this.objectInstanceLatitude = jSONObject.optInt("objectInstanceLatitude", 10);
        this.supportBitmapAnalysis = jSONObject.optBoolean("supportBitmapAnalysis", true);
        this.bitmapLatitude = jSONObject.optLong("bitmapLatitude", 204800L);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("detect_leak_classes");
        if (jSONArrayOptJSONArray == null) {
            linkedList.add("android.app.Activity");
            linkedList.add("android.app.Fragment");
            linkedList.add("androidx.fragment.app.Fragment");
        } else {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                this.detectedClasses.add(jSONArrayOptJSONArray.optString(i));
            }
        }
        this.bitmapMinSize = jSONObject.optInt("bitmapMinSize", LivePhotoEditExperiments.DEFAULT);
        this.release_build = jSONObject.optString("release_build", "");
        buildExcludeRefs(jSONObject.optJSONArray("excludedRefs"));
    }

    public static void parseExcludeRef(ExcludedRefs.Builder builder, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString("class");
        String strOptString2 = jSONObject.optString("type");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("fields");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                String strOptString3 = jSONArrayOptJSONArray.optString(i);
                if ("static".equalsIgnoreCase(strOptString2)) {
                    builder.staticField(strOptString, strOptString3);
                } else {
                    builder.instanceField(strOptString, strOptString3);
                }
            }
        }
    }
}
