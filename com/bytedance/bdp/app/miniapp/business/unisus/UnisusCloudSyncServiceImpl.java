package com.bytedance.bdp.app.miniapp.business.unisus;

import android.content.Context;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSyncService;
import com.bytedance.unisus.uniservice.cloud.UnisusCloudSyncData;
import com.bytedance.unisus.uniservice.cloud.UnisusCloudSyncService;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS484S0200000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class UnisusCloudSyncServiceImpl extends UnisusCloudSyncService {
    public final Context LIZ;
    public final BdpHostSyncService LIZIZ;
    public final String TAG;

    @Override // com.bytedance.unisus.uniservice.cloud.UnisusCloudSyncService
    public int getRequestIntervalFromAB() {
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_cloud_ab_config");
        if (settingJson != null) {
            return settingJson.optInt("interval");
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0063 A[Catch: Exception -> 0x00a0, TryCatch #0 {Exception -> 0x00a0, blocks: (B:3:0x0005, B:4:0x001f, B:6:0x0027, B:23:0x005a, B:27:0x0063, B:28:0x0066, B:31:0x006e, B:35:0x0077, B:36:0x007a, B:37:0x0080), top: B:42:0x0005 }] */
    @Override // com.bytedance.unisus.uniservice.cloud.UnisusCloudSyncService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.json.JSONObject getLocalAppidConfig() throws org.json.JSONException {
        /*
            r17 = this;
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            r6 = r17
            android.content.Context r0 = r6.LIZ     // Catch: java.lang.Exception -> La0
            java.util.HashSet r0 = com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileManager.LIZ(r0)     // Catch: java.lang.Exception -> La0
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> La0
            r9.<init>()     // Catch: java.lang.Exception -> La0
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> La0
            r7.<init>()     // Catch: java.lang.Exception -> La0
            java.util.Iterator r16 = r0.iterator()     // Catch: java.lang.Exception -> La0
            r15 = 0
            r10 = 0
            r8 = 0
            r4 = 0
        L1f:
            boolean r0 = r16.hasNext()     // Catch: java.lang.Exception -> La0
            r12 = 2
            r14 = 1
            if (r0 == 0) goto L80
            java.lang.Object r3 = r16.next()     // Catch: java.lang.Exception -> La0
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Exception -> La0
            android.content.Context r1 = r6.LIZ     // Catch: java.lang.Exception -> La0
            java.lang.String r0 = "appId"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)     // Catch: java.lang.Exception -> La0
            int r13 = com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileManager.LJIIL(r1, r3)     // Catch: java.lang.Exception -> La0
            r11 = 30
            r2 = 7
            if (r13 == r12) goto L3e
            goto L40
        L3e:
            r0 = 1
            goto L49
        L40:
            if (r13 == r2) goto L3e
            r0 = 17
            if (r13 == r0) goto L3e
            if (r13 == r11) goto L3e
            r0 = 0
        L49:
            java.lang.String r1 = ","
            if (r0 == 0) goto L6a
            if (r13 != r2) goto L56
            r0 = 20
            if (r4 > r0) goto L1f
            int r4 = r4 + 1
            goto L5a
        L56:
            if (r8 > r11) goto L1f
            int r8 = r8 + 1
        L5a:
            int r0 = r9.length()     // Catch: java.lang.Exception -> La0
            if (r0 > 0) goto L61
            r14 = 0
        L61:
            if (r14 == 0) goto L66
            r9.append(r1)     // Catch: java.lang.Exception -> La0
        L66:
            r9.append(r3)     // Catch: java.lang.Exception -> La0
            goto L1f
        L6a:
            r0 = 50
            if (r10 > r0) goto L1f
            int r0 = r7.length()     // Catch: java.lang.Exception -> La0
            if (r0 > 0) goto L75
            r14 = 0
        L75:
            if (r14 == 0) goto L7a
            r7.append(r1)     // Catch: java.lang.Exception -> La0
        L7a:
            r7.append(r3)     // Catch: java.lang.Exception -> La0
            int r10 = r10 + 1
            goto L1f
        L80:
            java.lang.String r1 = "mg_list"
            java.lang.String r0 = r9.toString()     // Catch: java.lang.Exception -> La0
            r5.put(r1, r0)     // Catch: java.lang.Exception -> La0
            java.lang.String r1 = "mp_list"
            java.lang.String r0 = r7.toString()     // Catch: java.lang.Exception -> La0
            r5.put(r1, r0)     // Catch: java.lang.Exception -> La0
            java.lang.String r2 = r6.TAG     // Catch: java.lang.Exception -> La0
            java.lang.Object[] r1 = new java.lang.Object[r12]     // Catch: java.lang.Exception -> La0
            java.lang.String r0 = "getLocalAppIdConfig"
            r1[r15] = r0     // Catch: java.lang.Exception -> La0
            r1[r14] = r5     // Catch: java.lang.Exception -> La0
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r2, r1)     // Catch: java.lang.Exception -> La0
            return r5
        La0:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.bd.ap.m.bu.uni3.uni34"
            java.lang.String r0 = "glocapp7con"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.business.unisus.UnisusCloudSyncServiceImpl.getLocalAppidConfig():org.json.JSONObject");
    }

    public UnisusCloudSyncServiceImpl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.TAG = "UnisusCloudSyncServiceImpl";
        this.LIZIZ = (BdpHostSyncService) BdpManager.getInst().getService(BdpHostSyncService.class);
    }

    @Override // com.bytedance.unisus.uniservice.cloud.UnisusCloudSyncService
    public void commonParamsUpdated(Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZIZ.updateCommonParams(params);
        BdpLogger.i(this.TAG, "commonParamsUpdated", params);
    }

    @Override // com.bytedance.unisus.uniservice.cloud.UnisusCloudSyncService
    public void registerSyncDataUpdate(Function1<? super UnisusCloudSyncData, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZIZ.registerListener(new ALambdaS484S0200000_11((Function1) callback, (Function1<? super UnisusCloudSyncData, Unit>) this, (UnisusCloudSyncServiceImpl) 0));
    }
}
