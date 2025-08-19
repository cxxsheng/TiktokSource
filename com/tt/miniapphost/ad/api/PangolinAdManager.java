package com.tt.miniapphost.ad.api;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.ad.model.MiniAppAdModel;
import com.bytedance.bdp.appbase.service.protocol.shortcut.ShortcutService;
import com.bytedance.bdp.appbase.service.protocol.shortcut.entity.PangolinEnabledCallback;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapphost.util.JsonBuilder;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class PangolinAdManager {
    public static boolean isShowing;
    public String adAppId;
    public String adCodeId;
    public BdpAppContext mAppContext;

    public void createVideoAd(MiniAppAdModel miniAppAdModel) {
        miniAppAdModel.onAdStateChanged("loaded", new JSONObject());
    }

    public void isEnabled(PangolinEnabledCallback pangolinEnabledCallback) {
        if (this.adAppId != null && this.adCodeId != null) {
            ((ShortcutService) this.mAppContext.getService(ShortcutService.class)).isPangolinEnabled(pangolinEnabledCallback);
        } else {
            pangolinEnabledCallback.onResult(false);
        }
    }

    public PangolinAdManager(BdpAppContext bdpAppContext) {
        this.mAppContext = bdpAppContext;
        JSONObject jSONObject = SettingsDAO.getJSONObject(bdpAppContext.getApplicationContext(), Settings.BDP_ADD_DESKTOP_ICON_WITH_APK);
        if (jSONObject != null) {
            this.adCodeId = jSONObject.optString("adCodeId");
            this.adAppId = jSONObject.optString("adAppId");
        }
    }

    private void onVideoAdClosed(MiniAppAdModel miniAppAdModel, boolean z) {
        isShowing = false;
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.put("count", Integer.valueOf(z ? 1 : 0));
        miniAppAdModel.onAdStateChanged("close", jsonBuilder.build());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000e A[RETURN] */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.0wqW] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean operateVideoAd(final android.app.Activity r9, final com.bytedance.bdp.appbase.service.protocol.ad.model.MiniAppAdModel r10) {
        /*
            r8 = this;
            java.lang.String r1 = r10.type
            r1.getClass()
            int r0 = r1.hashCode()
            r7 = 0
            r5 = 1
            switch(r0) {
                case 3327206: goto L24;
                case 3529469: goto L18;
                case 1557372922: goto Lf;
                default: goto Le;
            }
        Le:
            return r7
        Lf:
            java.lang.String r0 = "destroy"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Le
            return r5
        L18:
            java.lang.String r0 = "show"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Le
            java.lang.Class<com.tt.miniapphost.ad.api.PangolinAdManager> r6 = com.tt.miniapphost.ad.api.PangolinAdManager.class
            monitor-enter(r6)
            goto L37
        L24:
            java.lang.String r0 = "load"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Le
            java.lang.String r1 = "loaded"
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            r10.onAdStateChanged(r1, r0)
            return r7
        L37:
            boolean r0 = com.tt.miniapphost.ad.api.PangolinAdManager.isShowing     // Catch: java.lang.Exception -> L54 java.lang.Throwable -> L6f
            if (r0 != 0) goto L52
            com.bytedance.bdp.appbase.context.BdpAppContext r4 = r8.mAppContext     // Catch: java.lang.Exception -> L54 java.lang.Throwable -> L6f
            java.lang.String r3 = r8.adAppId     // Catch: java.lang.Exception -> L54 java.lang.Throwable -> L6f
            java.lang.String r2 = r8.adCodeId     // Catch: java.lang.Exception -> L54 java.lang.Throwable -> L6f
            X.0wqW r1 = new X.0wqW     // Catch: java.lang.Exception -> L54 java.lang.Throwable -> L6f
            r1.<init>()     // Catch: java.lang.Exception -> L54 java.lang.Throwable -> L6f
            X.0wqV r0 = new X.0wqV     // Catch: java.lang.Exception -> L54 java.lang.Throwable -> L6f
            r0.<init>()     // Catch: java.lang.Exception -> L54 java.lang.Throwable -> L6f
            com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ApkRequest.LIZ(r4, r0)     // Catch: java.lang.Exception -> L54 java.lang.Throwable -> L6f
            com.tt.miniapphost.ad.api.PangolinAdManager.isShowing = r5     // Catch: java.lang.Exception -> L54 java.lang.Throwable -> L6f
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L6f
            return r5
        L52:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L6f
            return r7
        L54:
            r4 = move-exception
            java.lang.String r3 = "c.tt.min1.ad.api.pan11"
            java.lang.String r2 = "opeviad"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L6f
            java.lang.String r1 = "tma_PangolinAdManager"
            java.lang.Object[] r0 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> L6f
            r0[r7] = r4     // Catch: java.lang.Throwable -> L6f
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r1, r0)     // Catch: java.lang.Throwable -> L6f
            r8.onVideoAdClosed(r10, r5)     // Catch: java.lang.Throwable -> L6f
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L6f
            return r5
        L6f:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L6f
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapphost.ad.api.PangolinAdManager.operateVideoAd(android.app.Activity, com.bytedance.bdp.appbase.service.protocol.ad.model.MiniAppAdModel):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$operateVideoAd$0(MiniAppAdModel miniAppAdModel, int i, String str, boolean z, boolean z2) {
        onVideoAdClosed(miniAppAdModel, z);
    }
}
