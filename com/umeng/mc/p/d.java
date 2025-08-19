package com.umeng.mc.p;

import android.content.Context;
import android.content.Intent;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.umeng.message.common.UPLog;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class d extends c {
    public static final HashMap<Class<? extends d>, Integer> jobMap = new HashMap<>();
    public static final Object mRealTimeModeLock = new Object();

    @Override // com.umeng.mc.p.c, android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_umeng_mc_p_d_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_umeng_mc_p_d__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    public int com_umeng_mc_p_d__onStartCommand$___twin___(Intent intent, int i, int i2) {
        return super.onStartCommand(intent, i, i2);
    }

    @Override // com.umeng.mc.p.c
    public void onHandleWork(Intent intent) {
    }

    @Override // com.umeng.mc.p.c, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        return com_umeng_mc_p_d_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    public static void com_umeng_mc_p_d_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(d dVar, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        dVar.com_umeng_mc_p_d__attachBaseContext$___twin___(context);
    }

    public static void enqueueWork(Context context, Class<? extends d> cls, Intent intent) {
        Integer numValueOf;
        synchronized (mRealTimeModeLock) {
            if (context != null && cls != null && intent != null) {
                HashMap<Class<? extends d>, Integer> map = jobMap;
                if (!map.containsKey(cls)) {
                    numValueOf = Integer.valueOf(map.size() + 21000);
                    map.put(cls, numValueOf);
                } else {
                    numValueOf = map.get(cls);
                    if (numValueOf == null) {
                        numValueOf = 0;
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("enqueue ");
                sb.append(cls.getSimpleName());
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" jobId:");
                sb2.append(numValueOf);
                UPLog.i("Job", StringBuilderCache.release(sb), StringBuilderCache.release(sb2));
                c.enqueueWork(context, cls, numValueOf.intValue(), intent);
            }
        }
    }

    public static int com_umeng_mc_p_d_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(d dVar, Intent intent, int i, int i2) {
        int iCom_umeng_mc_p_d__onStartCommand$___twin___ = dVar.com_umeng_mc_p_d__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(dVar.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(dVar.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(dVar.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_umeng_mc_p_d__onStartCommand$___twin___;
    }
}
