package com.bytedance.bdp.app.miniapp.launchcache;

import android.content.Context;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.tt.miniapp.process.manager.base.ProcessManager;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SilenceUpdateManager {
    public static Long LIZ;
    public static Integer LIZIZ;
    public static final SilenceUpdateManager INSTANCE = new SilenceUpdateManager();
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((SilenceUpdateManager$silenceUpdateWithBatchMeta$2) new Function0<Boolean>() { // from class: com.bytedance.bdp.app.miniapp.launchcache.SilenceUpdateManager$silenceUpdateWithBatchMeta$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_silence_update_config");
            boolean z = false;
            if (settingJson != null && settingJson.optInt("batch_meta", 0) == 1) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    });

    public static long LIZ(Context context) {
        if (LIZ == null) {
            LIZ = Long.valueOf(SettingsDAO.getInt(context, 3, Settings.BDP_TTPKG_CONFIG, Settings.BdpTtPkgConfig.SILENCE_UPDATE_INTERVAL_HOUR) * 60 * 60 * 1000);
        }
        Long l = LIZ;
        Intrinsics.checkNotNull(l);
        return l.longValue();
    }

    public static int LIZIZ(Context context) {
        if (LIZIZ == null) {
            LIZIZ = Integer.valueOf(SettingsDAO.getInt(context, 14, Settings.BDP_TTPKG_CONFIG, Settings.BdpTtPkgConfig.SILENCE_LAST_STARTUP_N_DAY));
        }
        Integer num = LIZIZ;
        Intrinsics.checkNotNull(num);
        return num.intValue();
    }

    public final void updateForSdkLaunch(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!ProcessManager.hasGameProcessExist() && !ProcessManager.isAppXProcessExist() && !ProcessManager.hasUnityGameProcessExist()) {
            LIZJ(context).start();
        } else {
            BdpLogger.e("SilenceUpdateManager", "silenceUpdateForSdkLaunch fail: miniAppProcessExist");
        }
    }

    public static Chain LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (((Boolean) LIZLLL.getValue()).booleanValue()) {
            if (!LIZJ.compareAndSet(false, true)) {
                return Chain.Companion.simple(Boolean.FALSE);
            }
            BdpLogger.i("SilenceUpdateManager", "getUpdateForSdkLaunchTaskWithBatchMeta");
            Chain<Object> chainCreate = Chain.Companion.create();
            chainCreate.postOnCPU();
            return chainCreate.join(new ALambdaS948S0100000_11(context, 95));
        }
        if (!LIZJ.compareAndSet(false, true)) {
            return Chain.Companion.simple(Boolean.FALSE);
        }
        BdpLogger.i("SilenceUpdateManager", "updateForSdkLaunch");
        Chain<Object> chainCreate2 = Chain.Companion.create();
        chainCreate2.postOnCPU();
        return chainCreate2.join(new ALambdaS948S0100000_11(context, 93));
    }
}
