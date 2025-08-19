package com.bytedance.push.instr.ka.service;

import X.C0HAY;
import X.C447480HZv;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.platform.ka.UnDeadLog;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;

/* loaded from: classes3.dex */
public class BaseKaService extends Service {
    public String LIZ() {
        return "BaseKaService";
    }

    public void LIZIZ() {
        C447480HZv.LJIIIZ().LJIIJJI(C0HAY.LIZ);
    }

    @Override // android.app.Service
    public final void onCreate() {
        UnDeadLog.d(LIZ(), "[onCreate]start InstrKaPushLifeAdapter");
        super.onCreate();
        LIZIZ();
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        UnDeadLog.d(LIZ(), "[onBind]start InstrKaPushLifeAdapter");
        LIZIZ();
        return null;
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        super.attachBaseContext(context);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        int iOnStartCommand = super.onStartCommand(intent, i, i2);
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
        return iOnStartCommand;
    }
}
