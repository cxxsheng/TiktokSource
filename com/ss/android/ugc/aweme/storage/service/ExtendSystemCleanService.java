package com.ss.android.ugc.aweme.storage.service;

import X.BinderC2220931BpQ;
import X.C2221021BpZ;
import X.C437301gG;
import X.InterfaceC2220981BpV;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.services.IStorageManagerService;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ExtendSystemCleanService extends Service {
    public Context a;
    public InterfaceC2220981BpV b;
    public boolean c;
    public boolean d;
    public final BinderC2220931BpQ e = new BinderC2220931BpQ(this);

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        Context baseContext = getBaseContext();
        Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        this.a = baseContext;
    }

    public final boolean LIZ() {
        try {
            if (this.c) {
                return this.d;
            }
            IStorageManagerService iStorageManagerService = C2221021BpZ.LIZ;
            Context context = this.a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context = null;
            }
            boolean zLJII = C2221021BpZ.LJII(context);
            this.d = zLJII;
            this.c = true;
            return zLJII;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sto1.se.ext19", "isena", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.e;
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        super.attachBaseContext(context);
    }

    public static boolean LIZIZ(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, "verifyfail");
            eventMapBuilderNewBuilder.appendParam("package", str);
            eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, "2");
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C437301gG.LIZ(mapBuilder);
            return false;
        }
        if (Build.VERSION.SDK_INT < 28) {
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam(Scene.SCENE_SERVICE, "verifyfail");
            eventMapBuilderNewBuilder2.appendParam("package", str);
            eventMapBuilderNewBuilder2.appendParam(MiPushCommandMessage.KEY_REASON, ProfileManager.VERSION);
            Map<String, String> mapBuilder2 = eventMapBuilderNewBuilder2.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
            C437301gG.LIZ(mapBuilder2);
            return false;
        }
        if ("com.hihonor.systemmanager".equals(str) || "android.uid.system:1000".equals(str) || "com.iqoo.secure".equals(str)) {
            return true;
        }
        EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder3.appendParam(Scene.SCENE_SERVICE, "verifyfail");
        eventMapBuilderNewBuilder3.appendParam("package", str);
        eventMapBuilderNewBuilder3.appendParam(MiPushCommandMessage.KEY_REASON, "3");
        Map<String, String> mapBuilder3 = eventMapBuilderNewBuilder3.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder3, "builder(...)");
        C437301gG.LIZ(mapBuilder3);
        return false;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(ExtendSystemCleanService.class.getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(ExtendSystemCleanService.class.getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(ExtendSystemCleanService.class.getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return 2;
    }
}
