package com.bytedance.minigame.merge.app.minigame.basic.util;

import X.C483820IrR;
import android.app.Activity;
import com.byted.mgl.merge.service.api.ui.BdpGameHostBaseUIService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.monitor.DeviceMonitorService;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MinigameMemoryDialogManager implements DeviceMonitorService.MemoryDialogManager {
    public static final Companion Companion = new Companion();
    public final BdpAppContext appContext;
    public final Lazy deviceMemorySizeMb$delegate;
    public long lastPopUpTimeMs;
    public final Lazy minigameMemoryDialogConfig$delegate;

    public static final class Companion {
    }

    public static final class MinigameMemoryDialogConfig {
        public int dialogDeviceMemRestrictionMB;
        public int dialogMinimumIntervalMs;
        public boolean dialogStrategyEnable;
        public int dialogWarningAccLevel;
        public int dialogWarningAvailMemMB;
        public int dialogWarningTimes;
        public JSONObject gameMemoryDialogSettings;

        public final int getDialogDeviceMemRestrictionMB() {
            return this.dialogDeviceMemRestrictionMB;
        }

        public final int getDialogMinimumIntervalMs() {
            return this.dialogMinimumIntervalMs;
        }

        public final boolean getDialogStrategyEnable() {
            return this.dialogStrategyEnable;
        }

        public final int getDialogWarningAccLevel() {
            return this.dialogWarningAccLevel;
        }

        public final int getDialogWarningAvailMemMB() {
            return this.dialogWarningAvailMemMB;
        }

        public final int getDialogWarningTimes() {
            return this.dialogWarningTimes;
        }

        public MinigameMemoryDialogConfig() {
            int iOptInt;
            int iOptInt2;
            int iOptInt3;
            JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_android_minigame_memory_warning_dialog_ab");
            this.gameMemoryDialogSettings = settingJson;
            int i = UserPublishActiveness.INVALID_VALUE;
            this.dialogWarningTimes = UserPublishActiveness.INVALID_VALUE;
            this.dialogWarningAccLevel = UserPublishActiveness.INVALID_VALUE;
            this.dialogMinimumIntervalMs = UserPublishActiveness.INVALID_VALUE;
            this.dialogDeviceMemRestrictionMB = 6143;
            if (settingJson == null || settingJson.length() == 0) {
                BdpLogger.i("MinigameMemoryDialogManager", "get host settings null or empty");
                this.gameMemoryDialogSettings = MiniAppSettingsHelper.getSettings("bdp_android_minigame_memory_warning_dialog_ab");
            }
            JSONObject jSONObject = this.gameMemoryDialogSettings;
            if (jSONObject != null) {
                this.dialogStrategyEnable = jSONObject.optBoolean("dialog_strategy_enable", false);
                JSONObject jSONObject2 = this.gameMemoryDialogSettings;
                this.dialogDeviceMemRestrictionMB = jSONObject2 != null ? jSONObject2.optInt("device_memory_restriction_mb", 6143) : 6143;
                JSONObject jSONObject3 = this.gameMemoryDialogSettings;
                if (jSONObject3 != null) {
                    iOptInt = jSONObject3.optInt("warning_times", UserPublishActiveness.INVALID_VALUE);
                } else {
                    iOptInt = UserPublishActiveness.INVALID_VALUE;
                }
                this.dialogWarningTimes = iOptInt;
                JSONObject jSONObject4 = this.gameMemoryDialogSettings;
                if (jSONObject4 != null) {
                    iOptInt2 = jSONObject4.optInt("warning_acc_level", UserPublishActiveness.INVALID_VALUE);
                } else {
                    iOptInt2 = UserPublishActiveness.INVALID_VALUE;
                }
                this.dialogWarningAccLevel = iOptInt2;
                JSONObject jSONObject5 = this.gameMemoryDialogSettings;
                if (jSONObject5 != null) {
                    iOptInt3 = jSONObject5.optInt("available_memory_mb", 0);
                } else {
                    iOptInt3 = 0;
                }
                this.dialogWarningAvailMemMB = iOptInt3;
                JSONObject jSONObject6 = this.gameMemoryDialogSettings;
                this.dialogMinimumIntervalMs = jSONObject6 != null ? jSONObject6.optInt("minimum_interval_ms", UserPublishActiveness.INVALID_VALUE) : i;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("strategy enabled: ");
            sb.append(this.dialogStrategyEnable);
            sb.append(", settings warningTimes: ");
            sb.append(this.dialogWarningTimes);
            sb.append(", warningAccLevel: ");
            sb.append(this.dialogWarningAccLevel);
            sb.append(", warningAvailMemMB: ");
            sb.append(this.dialogWarningAvailMemMB);
            sb.append(", minimumIntervalMs: ");
            sb.append(this.dialogMinimumIntervalMs);
            BdpLogger.i("MinigameMemoryDialogManager", StringBuilderCache.release(sb));
        }

        public final void setDialogDeviceMemRestrictionMB(int i) {
            this.dialogDeviceMemRestrictionMB = i;
        }

        public final void setDialogMinimumIntervalMs(int i) {
            this.dialogMinimumIntervalMs = i;
        }

        public final void setDialogStrategyEnable(boolean z) {
            this.dialogStrategyEnable = z;
        }

        public final void setDialogWarningAccLevel(int i) {
            this.dialogWarningAccLevel = i;
        }

        public final void setDialogWarningAvailMemMB(int i) {
            this.dialogWarningAvailMemMB = i;
        }

        public final void setDialogWarningTimes(int i) {
            this.dialogWarningTimes = i;
        }
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    private final long getDeviceMemorySizeMb() {
        return ((Number) this.deviceMemorySizeMb$delegate.getValue()).longValue();
    }

    private final MinigameMemoryDialogConfig getMinigameMemoryDialogConfig() {
        return (MinigameMemoryDialogConfig) this.minigameMemoryDialogConfig$delegate.getValue();
    }

    public MinigameMemoryDialogManager(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        this.minigameMemoryDialogConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(271));
        this.lastPopUpTimeMs = System.currentTimeMillis();
        this.deviceMemorySizeMb$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(270));
    }

    @Override // com.tt.miniapp.monitor.DeviceMonitorService.MemoryDialogManager
    public boolean tryPopUpDialog(int i, int i2, int i3) {
        if (!canPopUpDialog(i, i2, i3)) {
            return false;
        }
        BdpPool.runOnMain(new Runnable() { // from class: com.bytedance.minigame.merge.app.minigame.basic.util.MinigameMemoryDialogManager.tryPopUpDialog.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final Activity currentActivity = MinigameMemoryDialogManager.this.getAppContext().getCurrentActivity();
                if (currentActivity == null) {
                    return;
                }
                BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
                builder.setParams(null);
                builder.setTitle(ResUtils.getString(R.string.__res_0x7f115b7a));
                builder.setContent(ResUtils.getString(R.string.__res_0x7f115b78));
                builder.showCancel(true);
                builder.setCancelText(ResUtils.getString(R.string.__res_0x7f115b77));
                builder.setCancelColor(null);
                builder.setConfirmText(ResUtils.getString(R.string.__res_0x7f115b79));
                builder.setConfirmColor(null);
                BdpModalConfig bdpModalConfigBuild = builder.build();
                BdpGameHostBaseUIService bdpGameHostBaseUIService = (BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class);
                final MinigameMemoryDialogManager minigameMemoryDialogManager = MinigameMemoryDialogManager.this;
                bdpGameHostBaseUIService.showModal(currentActivity, bdpModalConfigBuild, new BdpShowModalCallback() { // from class: com.bytedance.minigame.merge.app.minigame.basic.util.MinigameMemoryDialogManager.tryPopUpDialog.1.1
                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public final /* synthetic */ void onConfirmClickWithContent(String str) {
                        BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str);
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public final /* synthetic */ void onShow() {
                        BdpShowModalCallback.CC.$default$onShow(this);
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public void onCancelClick() {
                        dealModalCallback(false);
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public void onConfirmClick() {
                        dealModalCallback(true);
                    }

                    private final void dealModalCallback(boolean z) {
                        String schema;
                        if (z) {
                            IAppInfo appInfo = minigameMemoryDialogManager.getAppContext().getAppInfo();
                            String appId = appInfo.getAppId();
                            SchemaInfo schemeInfo = appInfo.getSchemeInfo();
                            if (schemeInfo != null) {
                                schema = schemeInfo.toSchema();
                            } else {
                                schema = null;
                            }
                            if (appId != null && schema != null) {
                                C483820IrR.LJI(currentActivity.getApplicationContext(), appId, schema);
                            } else {
                                BdpLogger.i("MinigameMemoryDialogManager", "failed to restart minigame");
                            }
                        }
                    }
                });
            }
        });
        return true;
    }

    private final boolean canPopUpDialog(int i, int i2, int i3) {
        if (getMinigameMemoryDialogConfig().getDialogStrategyEnable() && getDeviceMemorySizeMb() < getMinigameMemoryDialogConfig().getDialogDeviceMemRestrictionMB()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("curWarningTimes: ");
            sb.append(i);
            sb.append(", curWarningAccLevel: ");
            sb.append(i2);
            sb.append(", curWarningAvailMemMB: ");
            sb.append(i3);
            sb.append(", show dialog time: ");
            sb.append(jCurrentTimeMillis);
            BdpLogger.i("MinigameMemoryDialogManager", StringBuilderCache.release(sb));
            if (i >= getMinigameMemoryDialogConfig().getDialogWarningTimes() && i2 >= getMinigameMemoryDialogConfig().getDialogWarningAccLevel() && i3 <= getMinigameMemoryDialogConfig().getDialogWarningAvailMemMB() && jCurrentTimeMillis - this.lastPopUpTimeMs >= getMinigameMemoryDialogConfig().getDialogMinimumIntervalMs()) {
                this.lastPopUpTimeMs = jCurrentTimeMillis;
                BdpLogger.i("MinigameMemoryDialogManager", "can pop up a memory warning dialog to indicate restart");
                return true;
            }
        }
        return false;
    }
}
