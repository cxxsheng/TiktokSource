package com.bytedance.bdp.appbase.settings.update;

import X.C492320JCh;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.settings.BdpAppSettingsService;
import com.bytedance.bdp.appbase.settings.BdpSettingsEventHelper;
import com.bytedance.bdp.appbase.settings.SettingsModel;
import com.bytedance.bdp.appbase.settings.SettingsRequest;
import com.bytedance.bdp.appbase.settings.SettingsResponse;
import com.bytedance.bdp.appbase.settings.dao.BdpSettingsDao;
import com.bytedance.bdp.appbase.settings.dao.BdpSettingsDaoHelper;
import com.bytedance.bdp.bdpbase.core.BdpSDKInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS0S1220000_11;
import kotlin.jvm.internal.ALambdaS140S1200000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class BdpMainSettingsUpdater {
    public static final C492320JCh LJIIJ = new Object() { // from class: X.0JCh
    };
    public static final HashMap<String, BdpMainSettingsUpdater> LJIIJJI = new HashMap<>();
    public final Context LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Integer[] LIZLLL;
    public volatile int LJ;
    public volatile long LJFF;
    public volatile boolean LJI;
    public final BdpSettingsDao LJII;
    public final ConcurrentHashMap<String, JSONObject> LJIIIIZZ;
    public final AtomicInteger LJIIIZ;

    public final void LIZ() {
        BdpPool.execute(new ALambdaS842S0100000_11(this, 264));
    }

    @JvmStatic
    public static final BdpMainSettingsUpdater LIZJ(String bdpAppId) {
        C492320JCh c492320JCh = LJIIJ;
        Intrinsics.checkNotNullParameter(bdpAppId, "bdpAppId");
        HashMap<String, BdpMainSettingsUpdater> map = LJIIJJI;
        BdpMainSettingsUpdater bdpMainSettingsUpdater = map.get(bdpAppId);
        if (bdpMainSettingsUpdater == null) {
            Application context = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
            synchronized (c492320JCh) {
                bdpMainSettingsUpdater = map.get(bdpAppId);
                if (bdpMainSettingsUpdater == null) {
                    Intrinsics.checkNotNullExpressionValue(context, "context");
                    bdpMainSettingsUpdater = new BdpMainSettingsUpdater(context, bdpAppId);
                    map.put(bdpAppId, bdpMainSettingsUpdater);
                }
            }
        }
        return bdpMainSettingsUpdater;
    }

    public final long LIZIZ(int i) {
        long jCurrentTimeMillis;
        long jIntValue;
        if (i == 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
            jIntValue = 3600000;
        } else {
            int iMin = Math.min(i, this.LIZLLL.length - 1);
            jCurrentTimeMillis = System.currentTimeMillis();
            jIntValue = this.LIZLLL[iMin].intValue() * 1000;
        }
        return jCurrentTimeMillis + jIntValue;
    }

    public final void LIZLLL(String key, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(key, "key");
        BdpPool.execute(new ALambdaS140S1200000_11(jSONObject, this, key, 4));
    }

    public BdpMainSettingsUpdater(Context mContext, String mBdpAppId) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mBdpAppId, "mBdpAppId");
        this.LIZ = mContext;
        this.LIZIZ = mBdpAppId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BdpSettingsUpdater_");
        sb.append(mBdpAppId);
        this.LIZJ = StringBuilderCache.release(sb);
        this.LIZLLL = new Integer[]{0, 60, 60, 120, Integer.valueOf(ReportExperiment.MASK_REPORT), 600};
        this.LJII = new BdpSettingsDao(mContext, mBdpAppId);
        this.LJIIIIZZ = new ConcurrentHashMap<>();
        this.LJIIIZ = new AtomicInteger(0);
    }

    public static SettingsModel LJ(SettingsModel settingsModel, Map map) throws JSONException {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) map;
        if (concurrentHashMap.isEmpty()) {
            return settingsModel;
        }
        JSONObject jSONObject = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(settingsModel.getSettings()));
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            jSONObject.put((String) entry.getKey(), entry.getValue());
        }
        return new SettingsModel(settingsModel.getLastUpdateTime(), settingsModel.getCtxInfo(), jSONObject, settingsModel.getVidInfo(), settingsModel.getSettingsTime());
    }

    public final void LJFF(String str, SettingsModel settingsModel, String str2) {
        String str3 = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifySettingsChange ");
        sb.append(str);
        BdpLogger.i(str3, StringBuilderCache.release(sb));
        Intent intent = new Intent("com.bytedance.bdp.settings.update");
        intent.setPackage(this.LIZ.getPackageName());
        intent.putExtra("bdp_app_id", this.LIZIZ);
        intent.putExtra("result", str);
        intent.putExtra("request_from", str2);
        BdpSettingsDaoHelper.INSTANCE.createSettingTmpFile(this.LJII, settingsModel);
        try {
            this.LIZ.sendBroadcast(intent);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.set1.upd.bdp48", "noset1upd", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e(this.LIZJ, "sendBroadcast", e);
        }
    }

    public final void LJII(Map queryParams, String from, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(queryParams, "queryParams");
        Intrinsics.checkNotNullParameter(from, "from");
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS0S1220000_11(this, (BdpMainSettingsUpdater) z, (boolean) from, (String) queryParams, (Map<String, String>) z2, true));
    }

    public final SettingsModel LJI(Context context, SettingsModel settingsModel, Map<String, String> map, String str, boolean z) {
        String str2;
        String str3;
        JSONObject jSONObject;
        long jCurrentTimeMillis = System.currentTimeMillis();
        BdpAppSettingsService bdpAppSettingsService = (BdpAppSettingsService) BdpManager.getInst().getService(BdpAppSettingsService.class);
        BdpHostInfo hostInfo = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo();
        BdpSDKInfo sDKInfo = BdpManager.getInst().getSDKInfo();
        if (Intrinsics.areEqual(this.LIZIZ, "com.bytedance.bdp.app.minigame")) {
            str2 = "microgame";
        } else {
            str2 = "iron_man";
        }
        String str4 = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestSettingsModel for ");
        sb.append(str2);
        sb.append('!');
        BdpLogger.d(str4, StringBuilderCache.release(sb));
        SettingsRequest.Builder builder = new SettingsRequest.Builder();
        builder.setCallerName(str2);
        builder.setQueryParams(map);
        builder.setCtxInfo(settingsModel.getCtxInfo());
        builder.setSettingsTime(settingsModel.getSettingsTime());
        builder.setPluginVersion(hostInfo.getPluginVersion());
        builder.setAppId(hostInfo.getAppId());
        builder.setAppName(hostInfo.getAppName());
        builder.setVersionCode(hostInfo.getVersionCode());
        builder.setDevicePlatform(hostInfo.getDevicePlatform());
        builder.setDeviceType(Build.MODEL);
        builder.setDeviceBrand(Build.BRAND);
        builder.setBdpVersionCode(sDKInfo.getBdpSDKVersionCode());
        String str5 = "";
        builder.setDeviceId(hostInfo.getDeviceId(""));
        builder.setOsVersion(hostInfo.getOsVersion());
        builder.setOsApi(Build.VERSION.SDK_INT);
        builder.setChannel(hostInfo.getChannel());
        builder.setInstallId(hostInfo.getInstallId());
        builder.setUpdateVersionCode(hostInfo.getUpdateVersionCode());
        builder.setVersionName(hostInfo.getVersionName());
        builder.setDyeTagType(z);
        SettingsResponse settingsResponseRequestBdpSettings = bdpAppSettingsService.requestBdpSettings(context, builder.build());
        Intrinsics.checkNotNullExpressionValue(settingsResponseRequestBdpSettings, "bdpAppSettingsService.re…ettings(context, request)");
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (settingsResponseRequestBdpSettings.LIZ) {
            str3 = "success";
        } else {
            str3 = "fail";
        }
        long j = settingsResponseRequestBdpSettings.LIZLLL;
        int i = settingsResponseRequestBdpSettings.code;
        String str6 = settingsResponseRequestBdpSettings.message;
        if (str6 == null) {
            str6 = "";
        }
        BdpSettingsEventHelper bdpSettingsEventHelper = BdpSettingsEventHelper.INSTANCE;
        String str7 = this.LIZIZ;
        int andIncrement = this.LJIIIZ.getAndIncrement();
        bdpSettingsEventHelper.getClass();
        BdpSettingsEventHelper.LIZIZ(jCurrentTimeMillis2, j, i, str7, str3, str6, str, andIncrement);
        if (settingsResponseRequestBdpSettings.code != 200) {
            return null;
        }
        JSONObject jSONObject2 = settingsResponseRequestBdpSettings.LIZIZ;
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        String str8 = settingsResponseRequestBdpSettings.LIZJ;
        if (str8 != null) {
            str5 = str8;
        }
        long j2 = settingsResponseRequestBdpSettings.LIZLLL;
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        if (settingsModel.getLastUpdateTime() == 0) {
            jSONObject = settingsResponseRequestBdpSettings.settings;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
        } else {
            jSONObject = new JSONObject();
            JsonUtils.Companion companion = JsonUtils.Companion;
            companion.safePutAll(jSONObject, settingsModel.getSettings());
            JSONObject jSONObject3 = settingsResponseRequestBdpSettings.settings;
            if (jSONObject3 != null) {
                companion.safePutAll(jSONObject, jSONObject3);
            }
        }
        return new SettingsModel(jCurrentTimeMillis3, str5, jSONObject, jSONObject2, j2);
    }
}
