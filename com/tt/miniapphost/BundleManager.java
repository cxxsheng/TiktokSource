package com.tt.miniapphost;

import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.language.LanguageUtils;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.settings.BdpInnerSettingsHelper;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.AppbrandConstant;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.util.ChannelUtil;
import com.tt.miniapphost.entity.DisableStateEntity;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class BundleManager {
    public static BundleManager iBundleManager;
    public String TAG = "BundleManager";
    public final AtomicBoolean hasInnerCheck = new AtomicBoolean(false);
    public DisableStateEntity innerCheckResult = null;

    private boolean isSDKSupport() {
        return true;
    }

    public static BundleManager getInstance() {
        if (iBundleManager == null) {
            iBundleManager = new BundleManager();
        }
        return iBundleManager;
    }

    private boolean isTMAEnable() {
        if (((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication() == null) {
            return false;
        }
        JSONObject settingsNonNull = MiniAppSettingsHelper.getSettingsNonNull(Settings.BDP_SWITCH.toString());
        if (settingsNonNull != null && settingsNonNull.optInt(Settings.BdpSwitch.DISABLE_TMA.toString(), 0) != 0) {
            return false;
        }
        return true;
    }

    private boolean isTMGEnable() {
        if (((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication() == null) {
            return false;
        }
        JSONObject miniAppSettings = BdpInnerSettingsHelper.getMiniAppSettings(Settings.BDP_SWITCH.toString());
        if (miniAppSettings != null && miniAppSettings.optInt(Settings.BdpSwitch.DISABLE_TMG.toString(), 0) != 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005f A[PHI: r3
      0x005f: PHI (r3v1 int) = (r3v0 int), (r3v3 int) binds: [B:24:0x005c, B:11:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean isCurrentDevicesSupport(int r6) {
        /*
            r5 = this;
            com.bytedance.bdp.bdpbase.manager.BdpManager r1 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()
            java.lang.Class<com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService> r0 = com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService.class
            com.bytedance.bdp.bdpbase.service.IBdpService r0 = r1.getService(r0)
            com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService r0 = (com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService) r0
            android.app.Application r0 = r0.getHostApplication()
            r4 = 0
            if (r0 != 0) goto L14
            return r4
        L14:
            com.tt.miniapp.settings.keys.Settings r0 = com.tt.miniapp.settings.keys.Settings.TT_TMA_BLOCKLIST
            java.lang.String r0 = r0.toString()
            org.json.JSONObject r2 = com.bytedance.bdp.appbase.settings.BdpInnerSettingsHelper.getMiniAppSettings(r0)
            if (r2 == 0) goto L5b
            com.tt.miniapp.settings.keys.Settings$TmaBlockList r0 = com.tt.miniapp.settings.keys.Settings.TmaBlockList.DEVICE
            java.lang.String r0 = r0.toString()
            org.json.JSONObject r1 = r2.optJSONObject(r0)
            if (r1 == 0) goto L5b
            com.tt.miniapp.settings.keys.Settings$TmaBlockList$DeviceBlockList r0 = com.tt.miniapp.settings.keys.Settings.TmaBlockList.DeviceBlockList.TMA
            java.lang.String r0 = r0.toString()
            int r3 = r1.optInt(r0, r4)
        L36:
            com.tt.miniapp.settings.keys.Settings$TmaBlockList r0 = com.tt.miniapp.settings.keys.Settings.TmaBlockList.DEVICE
            java.lang.String r0 = r0.toString()
            org.json.JSONObject r1 = r2.optJSONObject(r0)
            if (r1 == 0) goto L5f
            com.tt.miniapp.settings.keys.Settings$TmaBlockList$DeviceBlockList r0 = com.tt.miniapp.settings.keys.Settings.TmaBlockList.DeviceBlockList.TMG
            java.lang.String r0 = r0.toString()
            int r2 = r1.optInt(r0, r4)
        L4c:
            r1 = 1
            if (r6 == r1) goto L6b
            r0 = 2
            if (r6 == r0) goto L67
            r0 = 3
            if (r6 == r0) goto L61
            if (r2 != r1) goto L59
            if (r3 == r1) goto L5a
        L59:
            r4 = 1
        L5a:
            return r4
        L5b:
            r3 = 0
            if (r2 == 0) goto L5f
            goto L36
        L5f:
            r2 = 0
            goto L4c
        L61:
            if (r2 == r1) goto L66
            if (r3 == r1) goto L66
            r4 = 1
        L66:
            return r4
        L67:
            if (r2 == r1) goto L6a
            r4 = 1
        L6a:
            return r4
        L6b:
            if (r3 == r1) goto L6e
            r4 = 1
        L6e:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapphost.BundleManager.isCurrentDevicesSupport(int):boolean");
    }

    public DisableStateEntity checkMiniAppDisableState(int i) {
        if (i == 1) {
            if (!isTMAEnable()) {
                String string = ResUtils.getString(R.string.__res_0x7f1159c7);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(AppbrandConstant.OpenApi.getInst().getSYSTEMDOWN());
                sb.append("?");
                sb.append(LanguageUtils.appendLanguageQueryParam(BdpBaseApp.getApplication()));
                return new DisableStateEntity(string, StringBuilderCache.release(sb));
            }
        } else if (i == 2 && !isTMGEnable()) {
            String string2 = ResUtils.getString(R.string.__res_0x7f1159c0);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(AppbrandConstant.OpenApi.getInst().getSYSTEMDOWN());
            sb2.append("?");
            sb2.append(LanguageUtils.appendLanguageQueryParam(BdpBaseApp.getApplication()));
            return new DisableStateEntity(string2, StringBuilderCache.release(sb2));
        }
        if (!isCurrentDevicesSupport(i)) {
            String string3 = ResUtils.getString(R.string.__res_0x7f115986);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(AppbrandConstant.OpenApi.getInst().getUNSUPPORTED_MODEL());
            sb3.append("&");
            sb3.append(LanguageUtils.appendLanguageQueryParam(BdpBaseApp.getApplication()));
            return new DisableStateEntity(string3, StringBuilderCache.release(sb3));
        }
        if (!isSDKSupport()) {
            String string4 = ResUtils.getString(R.string.__res_0x7f115987);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(AppbrandConstant.OpenApi.getInst().getUNSUPPORTED_OS());
            sb4.append("&");
            sb4.append(LanguageUtils.appendLanguageQueryParam(BdpBaseApp.getApplication()));
            return new DisableStateEntity(string4, StringBuilderCache.release(sb4));
        }
        return ((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).checkExtraAppbrandDisableState(i);
    }

    public DisableStateEntity checkMiniAppDisableStateNew(int i) {
        if (DebugUtil.debug() || ChannelUtil.isLocalTest()) {
            this.innerCheckResult = null;
            this.hasInnerCheck.set(false);
        }
        if (this.hasInnerCheck.compareAndSet(false, true)) {
            if (i == 1) {
                if (!isTMAEnable()) {
                    String string = ResUtils.getString(R.string.__res_0x7f1159c7);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(AppbrandConstant.OpenApi.getInst().getSYSTEMDOWN());
                    sb.append("?");
                    sb.append(LanguageUtils.appendLanguageQueryParam(BdpBaseApp.getApplication()));
                    this.innerCheckResult = new DisableStateEntity(string, StringBuilderCache.release(sb));
                }
            } else if (i == 2 && !isTMGEnable()) {
                String string2 = ResUtils.getString(R.string.__res_0x7f1159c0);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(AppbrandConstant.OpenApi.getInst().getSYSTEMDOWN());
                sb2.append("?");
                sb2.append(LanguageUtils.appendLanguageQueryParam(BdpBaseApp.getApplication()));
                this.innerCheckResult = new DisableStateEntity(string2, StringBuilderCache.release(sb2));
            }
            if (!isCurrentDevicesSupport(i)) {
                String string3 = ResUtils.getString(R.string.__res_0x7f115986);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(AppbrandConstant.OpenApi.getInst().getUNSUPPORTED_MODEL());
                sb3.append("&");
                sb3.append(LanguageUtils.appendLanguageQueryParam(BdpBaseApp.getApplication()));
                this.innerCheckResult = new DisableStateEntity(string3, StringBuilderCache.release(sb3));
            }
            if (!isSDKSupport()) {
                String string4 = ResUtils.getString(R.string.__res_0x7f115987);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(AppbrandConstant.OpenApi.getInst().getUNSUPPORTED_OS());
                sb4.append("&");
                sb4.append(LanguageUtils.appendLanguageQueryParam(BdpBaseApp.getApplication()));
                this.innerCheckResult = new DisableStateEntity(string4, StringBuilderCache.release(sb4));
            }
        }
        DisableStateEntity disableStateEntity = this.innerCheckResult;
        if (disableStateEntity != null) {
            return disableStateEntity;
        }
        return ((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).checkExtraAppbrandDisableState(i);
    }
}
