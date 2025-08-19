package com.minigame.merge.miniapp.business.extra.launchapp.strategy;

import X.AbstractC1809240x4Z;
import X.C1809180x4T;
import X.InterfaceC1805020wxl;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.download.DownloadModel;
import com.bytedance.bdp.appbase.service.protocol.download.DownloadService;
import com.bytedance.minigame.merge.appbase.service.protocol.external.entity.LaunchExternalAppParam;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class ObtainAppStrategy extends AbstractC1809240x4Z {
    public final BdpAppContext LIZJ;
    public final LaunchExternalAppParam LIZLLL;
    public InterfaceC1805020wxl LJ;

    public final void LIZIZ() {
        ((DownloadService) this.LIZJ.getService(DownloadService.class)).createDownloadTask(LIZJ(false), new C1809180x4T(this));
    }

    public final DownloadModel LIZJ(boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("guid", this.LIZLLL.downloadUrl);
        jSONObject.put("app_name", this.LIZLLL.appName);
        jSONObject.put("pkg_name", this.LIZLLL.packageName);
        jSONObject.put("download_url", this.LIZLLL.downloadUrl);
        if (z) {
            jSONObject.put("operation", "cancel");
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("product_type", "launch_app");
        jSONObject2.put("key.privacy.token", "in.client");
        jSONObject.put(MiPushMessage.KEY_EXTRA, jSONObject2);
        DownloadModel downloadModelFromJson = DownloadModel.fromJson(jSONObject);
        Intrinsics.checkNotNullExpressionValue(downloadModelFromJson, "fromJson(json)");
        return downloadModelFromJson;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0080  */
    @Override // X.AbstractC1809240x4Z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.InterfaceC1805020wxl r4) {
        /*
            r3 = this;
            boolean r0 = r3.LIZ
            java.lang.String r2 = "fail"
            if (r0 == 0) goto L1b
            java.lang.String r1 = "need update"
            if (r4 == 0) goto Lf
            com.minigame.merge.miniapp.business.extra.launchapp.manager.LaunchAppStrategyManager$ResultType r0 = com.minigame.merge.miniapp.business.extra.launchapp.manager.LaunchAppStrategyManager.ResultType.NEED_UPDATE
            r4.LIZ(r0, r1)
        Lf:
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r3.LIZJ
            X.C1809200x4V.LIZLLL(r0, r2, r1)
        L14:
            com.bytedance.minigame.merge.appbase.service.protocol.external.entity.LaunchExternalAppParam r0 = r3.LIZLLL
            boolean r0 = r0.downloadIfNotInstall
            if (r0 != 0) goto L2a
            return
        L1b:
            java.lang.String r1 = "app not install"
            if (r4 == 0) goto L24
            com.minigame.merge.miniapp.business.extra.launchapp.manager.LaunchAppStrategyManager$ResultType r0 = com.minigame.merge.miniapp.business.extra.launchapp.manager.LaunchAppStrategyManager.ResultType.NOT_INSTALL
            r4.LIZ(r0, r1)
        L24:
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r3.LIZJ
            X.C1809200x4V.LIZLLL(r0, r2, r1)
            goto L14
        L2a:
            r3.LJ = r4
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r3.LIZJ
            java.lang.Class<com.bytedance.bdp.appbase.service.protocol.download.DownloadService> r0 = com.bytedance.bdp.appbase.service.protocol.download.DownloadService.class
            com.bytedance.bdp.appbase.context.service.ContextService r1 = r1.getService(r0)
            com.bytedance.bdp.appbase.service.protocol.download.DownloadService r1 = (com.bytedance.bdp.appbase.service.protocol.download.DownloadService) r1
            r2 = 0
            com.bytedance.bdp.appbase.service.protocol.download.DownloadModel r0 = r3.LIZJ(r2)
            org.json.JSONObject r1 = r1.getDownloadTaskStatus(r0)
            if (r1 != 0) goto L82
            java.lang.String r1 = "idle"
        L43:
            int r0 = r1.hashCode()
            switch(r0) {
                case -1422950650: goto L54;
                case -579210487: goto L5d;
                case -318370553: goto L66;
                case 108405416: goto L78;
                case 109757538: goto L6f;
                default: goto L4a;
            }
        L4a:
            kotlin.jvm.internal.ALambdaS146S0110000_35 r1 = new kotlin.jvm.internal.ALambdaS146S0110000_35
            r0 = 1
            r1.<init>(r2, r3, r0)
            com.bytedance.bdp.appbase.base.bdptask.BdpPool.runOnMain(r1)
            return
        L54:
            java.lang.String r0 = "active"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L80
            goto L4a
        L5d:
            java.lang.String r0 = "connected"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L80
            goto L4a
        L66:
            java.lang.String r0 = "prepare"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L80
            goto L4a
        L6f:
            java.lang.String r0 = "start"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L80
            goto L4a
        L78:
            java.lang.String r0 = "retry"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L4a
        L80:
            r2 = 1
            goto L4a
        L82:
            java.lang.String r0 = "status"
            java.lang.String r1 = r1.optString(r0)
            java.lang.String r0 = "taskStatus.optString(KEY_STATUS)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            goto L43
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.business.extra.launchapp.strategy.ObtainAppStrategy.LIZ(X.0wxl):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ObtainAppStrategy(BdpAppContext appContext, LaunchExternalAppParam param) {
        super(appContext, param, false);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZJ = appContext;
        this.LIZLLL = param;
    }
}
