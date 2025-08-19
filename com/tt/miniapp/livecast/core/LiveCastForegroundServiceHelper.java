package com.tt.miniapp.livecast.core;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS423S0000000_10;
import kotlin.jvm.internal.ALambdaS229S1100000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class LiveCastForegroundServiceHelper {
    public static final LiveCastForegroundServiceHelper INSTANCE = new LiveCastForegroundServiceHelper();
    public static final ConcurrentHashMap<Integer, PuppetValue<Throwable>> sCallbackHolder = new ConcurrentHashMap<>();
    public static final AtomicInteger sInvokeId = new AtomicInteger(0);

    public final ConcurrentHashMap<Integer, PuppetValue<Throwable>> getSCallbackHolder() {
        return sCallbackHolder;
    }

    public final int nextInvokeId() {
        return sInvokeId.getAndIncrement();
    }

    public static class LiveCastForegroundService extends Service {
        public String mForegroundAppId;
        public final String CHANNEL_ID = "livecast.LiveCastForegroundService";
        public final String CHANNEL_NAME = "LiveCastForegroundService";
        public final int FOREGROUND_ID = 10011;
        public final Object mLock = new Object();

        @Override // android.app.Service, android.content.ContextWrapper
        public void attachBaseContext(Context context) {
            com_tt_miniapp_livecast_core_LiveCastForegroundServiceHelper$LiveCastForegroundService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
        }

        public void com_tt_miniapp_livecast_core_LiveCastForegroundServiceHelper$LiveCastForegroundService__attachBaseContext$___twin___(Context context) {
            super.attachBaseContext(context);
        }

        @Override // android.app.Service
        public IBinder onBind(Intent intent) {
            return null;
        }

        @Override // android.app.Service
        public int onStartCommand(Intent intent, int i, int i2) {
            return com_tt_miniapp_livecast_core_LiveCastForegroundServiceHelper$LiveCastForegroundService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
        }

        private final void startServiceForeground() {
            Object systemService = getSystemService("notification");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            NotificationManager notificationManager = (NotificationManager) systemService;
            if (Build.VERSION.SDK_INT >= 26) {
                notificationManager.createNotificationChannel(new NotificationChannel(this.CHANNEL_ID, this.CHANNEL_NAME, 1));
            }
            NotificationCompat.Builder builder = new NotificationCompat.Builder(this, this.CHANNEL_ID);
            builder.setContentTitle("屏幕录制中");
            builder.setContentText("屏幕录制中");
            Notification notificationBuild = builder.build();
            Intrinsics.checkNotNullExpressionValue(notificationBuild, "builder.build()");
            startForeground(this.FOREGROUND_ID, notificationBuild);
        }

        private final void stopServiceForeground(int i) {
            stopForeground(true);
            stopSelf(i);
        }

        public static void com_tt_miniapp_livecast_core_LiveCastForegroundServiceHelper$LiveCastForegroundService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(LiveCastForegroundService liveCastForegroundService, Context context) {
            if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
                PlayerJatoHelper.onStartService();
            }
            liveCastForegroundService.com_tt_miniapp_livecast_core_LiveCastForegroundServiceHelper$LiveCastForegroundService__attachBaseContext$___twin___(context);
        }

        /* JADX WARN: Removed duplicated region for block: B:35:0x0072  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int com_tt_miniapp_livecast_core_LiveCastForegroundServiceHelper$LiveCastForegroundService__onStartCommand$___twin___(android.content.Intent r5, int r6, int r7) {
            /*
                r4 = this;
                if (r5 == 0) goto L94
                java.lang.String r2 = r5.getAction()
                if (r2 == 0) goto L72
                int r1 = r2.hashCode()
                r0 = -148330089(0xfffffffff728a997, float:-3.420881E33)
                if (r1 == r0) goto L4f
                r0 = 1992695849(0x76c62029, float:2.0092325E33)
                if (r1 != r0) goto L72
                java.lang.String r0 = "action_start_foreground"
                boolean r0 = r2.equals(r0)
                if (r0 == 0) goto L72
                r4.startServiceForeground()
                java.lang.Object r3 = r4.mLock
                monitor-enter(r3)
                java.lang.String r1 = "KEY_INVOKE_ID"
                r0 = -1
                int r2 = r5.getIntExtra(r1, r0)     // Catch: java.lang.Throwable -> L4c
                com.tt.miniapp.livecast.core.LiveCastForegroundServiceHelper r0 = com.tt.miniapp.livecast.core.LiveCastForegroundServiceHelper.INSTANCE     // Catch: java.lang.Throwable -> L4c
                java.util.concurrent.ConcurrentHashMap r1 = r0.getSCallbackHolder()     // Catch: java.lang.Throwable -> L4c
                java.lang.Integer r0 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L4c
                java.lang.Object r1 = r1.remove(r0)     // Catch: java.lang.Throwable -> L4c
                com.bytedance.bdp.appbase.chain.PuppetValue r1 = (com.bytedance.bdp.appbase.chain.PuppetValue) r1     // Catch: java.lang.Throwable -> L4c
                if (r1 == 0) goto L41
                r0 = 0
                r1.resume(r0)     // Catch: java.lang.Throwable -> L4c
            L41:
                java.lang.String r0 = "KEY_APP_ID"
                java.lang.String r0 = r5.getStringExtra(r0)     // Catch: java.lang.Throwable -> L4c
                if (r0 == 0) goto L93
                r4.mForegroundAppId = r0     // Catch: java.lang.Throwable -> L4c
                goto L93
            L4c:
                r0 = move-exception
                monitor-exit(r3)
                throw r0
            L4f:
                java.lang.String r0 = "action_stop_foreground"
                boolean r0 = r2.equals(r0)
                if (r0 == 0) goto L72
                java.lang.Object r2 = r4.mLock
                monitor-enter(r2)
                java.lang.String r0 = "KEY_APP_ID"
                java.lang.String r1 = r5.getStringExtra(r0)     // Catch: java.lang.Throwable -> L6f
                java.lang.String r0 = r4.mForegroundAppId     // Catch: java.lang.Throwable -> L6f
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Throwable -> L6f
                if (r0 != 0) goto L6a
                monitor-exit(r2)
                goto L94
            L6a:
                monitor-exit(r2)
                r4.stopServiceForeground(r7)
                goto L94
            L6f:
                r0 = move-exception
                monitor-exit(r2)
                throw r0
            L72:
                java.lang.String r3 = "MediaProjectorServiceHelper"
                r0 = 1
                java.lang.Object[] r2 = new java.lang.Object[r0]
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "onStartCommand with supported command: "
                r1.append(r0)
                java.lang.String r0 = r5.getAction()
                r1.append(r0)
                java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                r0 = 0
                r2[r0] = r1
                com.bytedance.bdp.appbase.base.log.BdpLogger.i(r3, r2)
                goto L94
            L93:
                monitor-exit(r3)
            L94:
                int r0 = super.onStartCommand(r5, r6, r7)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.livecast.core.LiveCastForegroundServiceHelper.LiveCastForegroundService.com_tt_miniapp_livecast_core_LiveCastForegroundServiceHelper$LiveCastForegroundService__onStartCommand$___twin___(android.content.Intent, int, int):int");
        }

        public static int com_tt_miniapp_livecast_core_LiveCastForegroundServiceHelper$LiveCastForegroundService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(LiveCastForegroundService liveCastForegroundService, Intent intent, int i, int i2) {
            int iCom_tt_miniapp_livecast_core_LiveCastForegroundServiceHelper$LiveCastForegroundService__onStartCommand$___twin___ = liveCastForegroundService.com_tt_miniapp_livecast_core_LiveCastForegroundServiceHelper$LiveCastForegroundService__onStartCommand$___twin___(intent, i, i2);
            if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(liveCastForegroundService.getClass().getName())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(liveCastForegroundService.getClass().getName());
                sb.append("： hook onStartCommand, return START_NOT_STICKY");
                ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
                return 2;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(liveCastForegroundService.getClass().getName());
            sb2.append("： didn't hook onStartCommand");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
            return iCom_tt_miniapp_livecast_core_LiveCastForegroundServiceHelper$LiveCastForegroundService__onStartCommand$___twin___;
        }
    }

    public final Chain<Throwable> startForegroundService(Context context, String appId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnAsync();
        return chainCreate.map(new ALambdaS229S1100000_10(context, appId, 1));
    }

    public final void stopForegroundService(Context context, String appId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnAsync();
        Chain<N> map = chainCreate.map(new ALambdaS229S1100000_10(context, appId, 2));
        final AFLambdaS423S0000000_10 aFLambdaS423S0000000_10 = AFLambdaS423S0000000_10.get$arr$(13);
        map.catchJava(Throwable.class, new ICnCall() { // from class: com.tt.miniapp.livecast.core.LiveCastForegroundServiceHelper$stopForegroundService$$inlined$catch$1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final R call(Throwable param, Flow flow) {
                Function2 function2 = aFLambdaS423S0000000_10;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return (R) function2.invoke(flow, param);
            }
        }).start();
    }
}
