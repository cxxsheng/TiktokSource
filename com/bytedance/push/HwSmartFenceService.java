package com.bytedance.push;

import X.C0HTH;
import X.C0HW1;
import X.C443700HLh;
import X.C446540HWf;
import X.C755850Te8;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class HwSmartFenceService extends Service {
    @Override // android.app.Service, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        super.attachBaseContext(context);
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        List list;
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onBind]time_stamp:");
        sb.append(jCurrentTimeMillis);
        sb.append(" intent_bundle:");
        sb.append(ToolUtils.LJ(intent.getExtras()));
        C0HTH.LIZ("HwSmartFenceService", StringBuilderCache.release(sb));
        if (TextUtils.equals(intent.getAction(), "com.huawei.hms.location.action.common.geofence")) {
            try {
                String stringExtra = intent.getStringExtra("fenceId");
                String stringExtra2 = intent.getStringExtra("geoId");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[onBind]fenceId:");
                sb2.append(stringExtra);
                sb2.append(" geoId:");
                sb2.append(stringExtra2);
                C0HTH.LIZ("HwSmartFenceService", StringBuilderCache.release(sb2));
                int intExtra = intent.getIntExtra("policyType", 0);
                String stringExtra3 = intent.getStringExtra("policyResult");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[onBind]policyType:");
                sb3.append(intExtra);
                sb3.append(" policyResult:");
                sb3.append(stringExtra3);
                C0HTH.LIZ("HwSmartFenceService", StringBuilderCache.release(sb3));
                Gson gson = new Gson();
                if (intExtra == 1) {
                    List list2 = (List) gson.fromJson(stringExtra3, new TypeToken<List<C755850Te8>>() { // from class: X.0FfW
                    }.getType());
                    if (list2 != null && !list2.isEmpty()) {
                        C755850Te8 c755850Te8 = (C755850Te8) list2.get(0);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("[onBind]onTagAwareness,tag:");
                        sb4.append(C0HW1.LIZIZ(c755850Te8));
                        C0HTH.LIZ("HwSmartFenceService", StringBuilderCache.release(sb4));
                    }
                } else if (intExtra == 2 && (list = (List) gson.fromJson(stringExtra3, new TypeToken<List<String>>() { // from class: X.089L
                }.getType())) != null && !list.isEmpty()) {
                    String str = (String) list.get(0);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("[onBind]onWifiAwareness,wifi:");
                    sb5.append(str);
                    C0HTH.LIZ("HwSmartFenceService", StringBuilderCache.release(sb5));
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("policy_type", intExtra);
                jSONObject.put("policy_result", stringExtra3);
                ((C446540HWf) C443700HLh.LIZ.LJIILIIL()).LJIIL(getApplicationContext(), this, "hw_fence", null, jSONObject);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pus.HwSmartFenceService", "obi", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("[onBind]exception:");
                sb6.append(th.getLocalizedMessage());
                C0HTH.LIZIZ("HwSmartFenceService", StringBuilderCache.release(sb6));
            }
        }
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("[onBind]time_cost:");
        sb7.append(System.currentTimeMillis() - jCurrentTimeMillis);
        C0HTH.LIZ("HwSmartFenceService", StringBuilderCache.release(sb7));
        return new Binder();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return 2;
    }
}
