package org.android.agoo.accs;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UtilityImpl;
import java.nio.charset.Charset;
import org.android.agoo.common.Config;
import org.android.agoo.control.AgooFactory;

/* loaded from: classes3.dex */
public class AgooService extends TaoBaseService {
    public AgooFactory a;

    @Override // com.taobao.accs.base.TaoBaseService, android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        org_android_agoo_accs_AgooService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    @Override // com.taobao.accs.base.TaoBaseService, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return org_android_agoo_accs_AgooService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    public void org_android_agoo_accs_AgooService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    public int org_android_agoo_accs_AgooService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        return super.onStartCommand(intent, i, i2);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        ALog.d("AgooService", "into--[onCreate]", new Object[0]);
        AgooFactory agooFactory = new AgooFactory();
        this.a = agooFactory;
        agooFactory.init(getApplicationContext(), null, null);
    }

    public static void org_android_agoo_accs_AgooService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(AgooService agooService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        agooService.org_android_agoo_accs_AgooService__attachBaseContext$___twin___(context);
    }

    public static int org_android_agoo_accs_AgooService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(AgooService agooService, Intent intent, int i, int i2) {
        int iOrg_android_agoo_accs_AgooService__onStartCommand$___twin___ = agooService.org_android_agoo_accs_AgooService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(agooService.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(agooService.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            com.ss.android.agilelogger.ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(agooService.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        com.ss.android.agilelogger.ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iOrg_android_agoo_accs_AgooService__onStartCommand$___twin___;
    }

    @Override // com.taobao.accs.base.AccsDataListener
    public void onData(String str, String str2, byte[] bArr, TaoBaseService.ExtraInfo extraInfo) {
        if (ALog.isPrintLog(ALog.Level.I)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("into--[onData]:serviceId:");
            sb.append(str);
            sb.append(",dataId=");
            sb.append(str2);
            ALog.i("AgooService", StringBuilderCache.release(sb), new Object[0]);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("push data:");
            sb2.append(new String(bArr, Charset.forName("UTF-8")));
            ALog.d("AgooService", StringBuilderCache.release(sb2), new Object[0]);
        }
        try {
            this.a.saveMsg(bArr);
            this.a.msgRecevie(bArr, "accs", extraInfo);
        } catch (Throwable th) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("into--[onData,dealMessage]:error:");
            sb3.append(th);
            ALog.e("AgooService", StringBuilderCache.release(sb3), new Object[0]);
        }
    }

    @Override // com.taobao.accs.base.AccsDataListener
    public void onSendData(String str, String str2, int i, TaoBaseService.ExtraInfo extraInfo) {
        try {
            ALog.Level level = ALog.Level.I;
            if (ALog.isPrintLog(level)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onSendData,dataId=");
                sb.append(str2);
                sb.append(",errorCode=");
                sb.append(i);
                sb.append(",serviceId=");
                sb.append(str);
                ALog.i("AgooService", StringBuilderCache.release(sb), new Object[0]);
            }
            if (i == 200) {
                if (!TextUtils.isEmpty(str) && TextUtils.equals(str, "agooAck") && Long.parseLong(str2) > 300000000 && Long.parseLong(str2) < 600000000) {
                    if (ALog.isPrintLog(level)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onSendData,AckData=");
                        sb2.append(str2);
                        sb2.append(",serviceId=");
                        sb2.append(str);
                        ALog.i("AgooService", StringBuilderCache.release(sb2), new Object[0]);
                        return;
                    }
                    return;
                }
                if (!TextUtils.isEmpty(str) && TextUtils.equals(str, "agooAck") && Long.parseLong(str2) > 600000000 && ALog.isPrintLog(level)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onSendData,reportData=");
                    sb3.append(str2);
                    sb3.append(",serviceId=");
                    sb3.append(str);
                    ALog.i("AgooService", StringBuilderCache.release(sb3), new Object[0]);
                    return;
                }
                return;
            }
            if (TextUtils.equals("agooAck", str)) {
                Config.a(getApplicationContext(), 1);
            }
            if (ALog.isPrintLog(level)) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("onSendData error,dataId=");
                sb4.append(str2);
                sb4.append(",serviceId=");
                sb4.append(str);
                ALog.i("AgooService", StringBuilderCache.release(sb4), new Object[0]);
                ALog.e("AgooService", "into--[parseError]", new Object[0]);
            }
        } catch (Throwable th) {
            if (ALog.isPrintLog(ALog.Level.E)) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("onSendData exception,e=");
                sb5.append(th.getMessage());
                sb5.append(",e.getStackMsg=");
                sb5.append(UtilityImpl.a(th));
                ALog.e("AgooService", StringBuilderCache.release(sb5), new Object[0]);
            }
        }
    }

    @Override // com.taobao.accs.base.AccsDataListener
    public void onResponse(String str, String str2, int i, byte[] bArr, TaoBaseService.ExtraInfo extraInfo) {
        if (ALog.isPrintLog(ALog.Level.I)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onResponse,dataId=");
            sb.append(str2);
            sb.append(",errorCode=");
            sb.append(i);
            sb.append(",data=");
            sb.append(bArr);
            sb.append(",serviceId=");
            sb.append(str);
            ALog.i("AgooService", StringBuilderCache.release(sb), new Object[0]);
        }
        String str3 = null;
        if (bArr != null) {
            try {
                if (bArr.length > 0) {
                    str3 = new String(bArr, "utf-8");
                }
            } catch (Throwable th) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onResponse get data error,e=");
                sb2.append(th);
                ALog.e("AgooService", StringBuilderCache.release(sb2), new Object[0]);
            }
        }
        if (ALog.isPrintLog(ALog.Level.D)) {
            ALog.d("AgooService", "onResponse,message=" + str3, new Object[0]);
        }
        if (i == 200) {
            if (TextUtils.equals(str, "agooAck")) {
                if (ALog.isPrintLog(ALog.Level.E)) {
                    ALog.e("AgooService", "request is success", "dataId", str2);
                }
                this.a.updateMsg(bArr, true);
                return;
            }
        } else if (i != 200 && TextUtils.equals(str, "agooAck")) {
            if (ALog.isPrintLog(ALog.Level.E)) {
                ALog.e("AgooService", "request is error", "dataId", str2, "errorid", Integer.valueOf(i));
            }
            Config.a(getApplicationContext(), 1);
            return;
        }
        if (!ALog.isPrintLog(ALog.Level.E)) {
            return;
        }
        ALog.e("AgooService", "business request is error,message=" + str3, new Object[0]);
    }
}
