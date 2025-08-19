package com.bytedance.bdp.appbase.settings;

import android.content.BroadcastReceiver;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.settings.dao.BdpSettingsDao;
import com.bytedance.bdp.appbase.settings.expose.BdpABExposer;
import com.bytedance.bdp.appbase.settings.update.BdpAppSettingsUpdater;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

@Deprecated(message = "jiangling: 后续会下掉bdp层的settings")
/* loaded from: classes4.dex */
public class BdpAppSettings {
    public static final Companion Companion = new Companion();
    public static final ConcurrentHashMap<String, BdpAppSettings> mAppSettingsMap = new ConcurrentHashMap<>();
    public final String TAG;
    public BdpABExposer mABExposer;
    public IAppSettingsHandler mAppHandler;
    public final String mBdpId;
    public BdpSettingsDao mBdpSettingsDao;
    public volatile SettingsModel mCacheSettingsModel;
    public Context mContext;
    public final Lazy mSettingsUpdater$delegate;
    public final AtomicInteger optSettingsIndex;

    @JvmStatic
    public static final BdpAppSettings get(Context context, String str) {
        return Companion.get(context, str);
    }

    public final void clearMockSettings() {
        getMSettingsUpdater().LIZ();
    }

    public final void updateSettings() {
        updateSettings(false, "unknown", false);
    }

    private final BdpAppSettingsUpdater getMSettingsUpdater() {
        return (BdpAppSettingsUpdater) this.mSettingsUpdater$delegate.getValue();
    }

    public final String getCtxInfo() {
        return loadSettingsModel().getCtxInfo();
    }

    public final long getLastUpdateTime() {
        return loadSettingsModel().getLastUpdateTime();
    }

    public final long getSettingsTime() {
        return loadSettingsModel().getSettingsTime();
    }

    public final JSONObject getVidInfo() {
        return loadSettingsModel().getVidInfo();
    }

    public final SettingsModel loadSettingsModel() {
        SettingsModel settingsModel = this.mCacheSettingsModel;
        if (settingsModel == null) {
            SettingsModel settingsModelLoadSettingsModel = this.mBdpSettingsDao.loadSettingsModel();
            this.mCacheSettingsModel = settingsModelLoadSettingsModel;
            return settingsModelLoadSettingsModel;
        }
        return settingsModel;
    }

    public final void updateCacheSync() {
        this.mCacheSettingsModel = this.mBdpSettingsDao.loadSettingsModel();
    }

    public final Map<String, String> getQueryParams() {
        Map<String, String> mapOnQueryParams;
        IAppSettingsHandler iAppSettingsHandler = this.mAppHandler;
        if (iAppSettingsHandler == null || (mapOnQueryParams = iAppSettingsHandler.onQueryParams(this.mBdpId)) == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        return mapOnQueryParams;
    }

    public final void onDestroy() {
        BdpAppSettingsUpdater mSettingsUpdater = getMSettingsUpdater();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(mSettingsUpdater.LIZ, (BroadcastReceiver) mSettingsUpdater.LJI.getValue());
    }

    @Deprecated(message = "后续去除，建议使用 getSettings(key)")
    public final JSONObject getSettings() {
        JSONObject settings = loadSettingsModel().getSettings();
        updateSettings(false, "getSettings", false, BdpSdkSettingsOptV1AB.LIZ("inner_get_settings"));
        return settings;
    }

    public final void setAppSettingsHandler(IAppSettingsHandler iAppSettingsHandler) {
        this.mAppHandler = iAppSettingsHandler;
    }

    public final JSONObject getSettings(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object objOpt = opt(key);
        if (objOpt instanceof JSONObject) {
            return (JSONObject) objOpt;
        }
        return null;
    }

    public final JSONArray getSettingsArray(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object objOpt = opt(key);
        if (objOpt instanceof JSONArray) {
            return (JSONArray) objOpt;
        }
        return null;
    }

    public final Object opt(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        long jCurrentTimeMillis = System.currentTimeMillis();
        SettingsModel settingsModelLoadSettingsModel = loadSettingsModel();
        this.mABExposer.LIZ(key, settingsModelLoadSettingsModel.getVidInfo());
        Object objOpt = settingsModelLoadSettingsModel.getSettings().opt(key);
        long jLIZ = BdpSdkSettingsOptV1AB.LIZ("inner_opt_key");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("opt_");
        sb.append(key);
        updateSettings(false, StringBuilderCache.release(sb), false, jLIZ);
        mpSettingsOptResult(jCurrentTimeMillis, key, objOpt, settingsModelLoadSettingsModel);
        return objOpt;
    }

    public final void setMockSettings(String key, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(key, "key");
        getMSettingsUpdater().LIZIZ(key, jSONObject);
    }

    public static final class Companion {
        @JvmStatic
        public final BdpAppSettings get(Context context, String bdpAppId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(bdpAppId, "bdpAppId");
            ConcurrentHashMap<String, BdpAppSettings> concurrentHashMap = BdpAppSettings.mAppSettingsMap;
            BdpAppSettings bdpAppSettings = concurrentHashMap.get(bdpAppId);
            if (bdpAppSettings != null) {
                return bdpAppSettings;
            }
            synchronized (BdpAppSettings.class) {
                BdpAppSettings bdpAppSettings2 = concurrentHashMap.get(bdpAppId);
                if (bdpAppSettings2 != null) {
                    return bdpAppSettings2;
                }
                BdpAppSettings bdpAppSettings3 = new BdpAppSettings(context, bdpAppId);
                concurrentHashMap.put(bdpAppId, bdpAppSettings3);
                return bdpAppSettings3;
            }
        }
    }

    public BdpAppSettings(Context context, String str) {
        this.mBdpId = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BdpAppSettings_");
        sb.append(str);
        this.TAG = StringBuilderCache.release(sb);
        this.mContext = context.getApplicationContext();
        Context mContext = this.mContext;
        Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
        this.mBdpSettingsDao = new BdpSettingsDao(mContext, str);
        this.mABExposer = new BdpABExposer(str);
        this.mSettingsUpdater$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 257));
        this.optSettingsIndex = new AtomicInteger(0);
    }

    public final void updateSettings(boolean z, String from, boolean z2) {
        Intrinsics.checkNotNullParameter(from, "from");
        getMSettingsUpdater().LIZJ(0L, from, new ALambdaS842S0100000_11(this, 258), z, z2);
    }

    private final void mpSettingsOptResult(long j, String str, Object obj, SettingsModel settingsModel) {
        String str2;
        String string;
        int andIncrement = this.optSettingsIndex.getAndIncrement();
        if (andIncrement % 50 != 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        long jCurrentTimeMillis2 = (System.currentTimeMillis() / 1000) - settingsModel.getSettingsTime();
        if (obj != null && (string = obj.toString()) != null && string.length() > 0) {
            str2 = "nonnull";
        } else {
            str2 = "null";
        }
        BdpSettingsEventHelper.INSTANCE.mpSettingsOptResult(this.mBdpId, andIncrement, jCurrentTimeMillis, str, str2, settingsModel.getSettingsTime(), jCurrentTimeMillis2);
    }

    public final void updateSettings(boolean z, String from, boolean z2, long j) {
        Intrinsics.checkNotNullParameter(from, "from");
        getMSettingsUpdater().LIZJ(j, from, new ALambdaS842S0100000_11(this, 259), z, z2);
    }
}
