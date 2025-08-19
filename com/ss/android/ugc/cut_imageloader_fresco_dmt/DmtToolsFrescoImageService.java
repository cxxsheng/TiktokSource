package com.ss.android.ugc.cut_imageloader_fresco_dmt;

import X.BinderC1671640tUd;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes28.dex */
public final class DmtToolsFrescoImageService extends Service {
    public BinderC1671640tUd a;

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        BinderC1671640tUd binderC1671640tUd = this.a;
        if (binderC1671640tUd != null) {
            Iterator it = ((LinkedHashMap) binderC1671640tUd.b).entrySet().iterator();
            while (it.hasNext()) {
                Request request = (Request) ((Map.Entry) it.next()).getValue();
                CloseableReference<CloseableImage> closeableReference = request.LJ;
                if (closeableReference != null) {
                    CloseableReference.closeSafely(closeableReference);
                }
                request.LJ = null;
                request.LIZIZ.clear();
                request.LIZJ.close();
            }
            ((LinkedHashMap) binderC1671640tUd.b).clear();
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        if (this.a == null) {
            this.a = new BinderC1671640tUd(this);
        }
        return this.a;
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
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        int iOnStartCommand = super.onStartCommand(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(DmtToolsFrescoImageService.class.getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(DmtToolsFrescoImageService.class.getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(DmtToolsFrescoImageService.class.getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iOnStartCommand;
    }
}
