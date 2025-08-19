package com.ss.android.ugc.aweme.im.utils;

import X.C1754270vdu;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class ImMainProcessProxyService extends Service {
    public static final /* synthetic */ int a = 0;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        super.attachBaseContext(context);
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        Serializable serializableExtra;
        Serializable serializableExtra2;
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        if (intent != null) {
            serializableExtra = intent.getSerializableExtra("params");
            serializableExtra2 = intent.getSerializableExtra("target");
        } else {
            serializableExtra = null;
            serializableExtra2 = null;
        }
        if (Intrinsics.areEqual(serializableExtra2, "chat")) {
            IMLog.i("ImMainProcessProxyService", "crossing Process start chat bingo!");
            if (serializableExtra instanceof EnterChatParamsV2) {
                C1754270vdu.LIZIZ().LJJLIIIJJI(null, (EnterChatParamsV2) serializableExtra, null);
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("crossing Process start ");
            sb.append(serializableExtra2);
            sb.append(" ,do nothing!");
            IMLog.i("ImMainProcessProxyService", StringBuilderCache.release(sb));
        }
        stopSelf();
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(ImMainProcessProxyService.class.getName())) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(ImMainProcessProxyService.class.getName());
            sb2.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
            return 2;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(ImMainProcessProxyService.class.getName());
        sb3.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb3));
        return 2;
    }
}
