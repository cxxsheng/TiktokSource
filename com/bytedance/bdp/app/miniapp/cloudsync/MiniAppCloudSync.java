package com.bytedance.bdp.app.miniapp.cloudsync;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadEntity;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.uniservice.IUnisusService;
import com.bytedance.unisus.uniservice.UnisusServiceManager;
import com.bytedance.unisus.uniservice.cloud.UnisusCloudSyncService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniAppCloudSync {
    public static boolean LIZIZ;
    public static Function0<Unit> LJ;
    public static volatile UnisusCloudSyncService LJFF;
    public static final MiniAppCloudSync INSTANCE = new MiniAppCloudSync();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(74));
    public static final Object LIZJ = new Object();
    public static final AtomicBoolean LIZLLL = new AtomicBoolean(false);

    public static long LIZJ() {
        UnisusCloudSyncService unisusCloudSyncServiceLIZLLL = LIZLLL();
        if (unisusCloudSyncServiceLIZLLL != null) {
            return unisusCloudSyncServiceLIZLLL.getCloudConfigTimeStamp();
        }
        return 0L;
    }

    public final int getCloudConfigVersion() {
        UnisusCloudSyncService unisusCloudSyncServiceLIZLLL = LIZLLL();
        if (unisusCloudSyncServiceLIZLLL != null) {
            return unisusCloudSyncServiceLIZLLL.getCloudConfigVersion();
        }
        return 0;
    }

    public static UnisusCloudSyncService LIZLLL() {
        UnisusCloudSyncService unisusCloudSyncService = LJFF;
        if (unisusCloudSyncService != null) {
            return unisusCloudSyncService;
        }
        try {
            Function0<Unit> function0 = LJ;
            if (function0 != null) {
                function0.invoke();
            }
            IUnisusService iUnisusService = UnisusServiceManager.serviceInstanceMap.get(UnisusCloudSyncService.class);
            if (iUnisusService != null) {
                LJFF = (UnisusCloudSyncService) iUnisusService;
                LIZIZ(LJFF);
                return LJFF;
            }
            throw new RuntimeException(UnisusCloudSyncService.class.getName().concat(" must register service before"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.clo17.min55", "gclo2syser", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("MiniAppCloudSync", "cannot get UnisusCloudSyncService");
            return null;
        }
    }

    @JvmStatic
    public static final void LJI(List<? extends BdpAppPreloadEntity> mpList) {
        Intrinsics.checkNotNullParameter(mpList, "mpList");
        BdpPool.execute(new ALambdaS842S0100000_11(mpList, (List<? extends BdpAppPreloadEntity>) 62));
    }

    @JvmStatic
    public static final JSONObject LJ(String space) {
        Intrinsics.checkNotNullParameter(space, "space");
        UnisusCloudSyncService.RequestType requestType = UnisusCloudSyncService.RequestType.OPTIONAL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get_space_");
        sb.append(space);
        LJII(requestType, StringBuilderCache.release(sb), false, -1);
        INSTANCE.getClass();
        UnisusCloudSyncService unisusCloudSyncServiceLIZLLL = LIZLLL();
        if (unisusCloudSyncServiceLIZLLL != null) {
            return unisusCloudSyncServiceLIZLLL.getCustomSpaceConfig(space);
        }
        return null;
    }

    @JvmStatic
    public static final void LJFF(SchemaInfo schemaInfo) {
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        LIZLLL.set(true);
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.priority(BdpTask.Priority.V_LOW);
        builder.runnable(new ALambdaS842S0100000_11(schemaInfo, 61));
        builder.start();
    }

    @JvmStatic
    public static final JSONObject getMpConfig(String appid) {
        Intrinsics.checkNotNullParameter(appid, "appid");
        UnisusCloudSyncService.RequestType requestType = UnisusCloudSyncService.RequestType.OPTIONAL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get_mp_");
        sb.append(appid);
        LJII(requestType, StringBuilderCache.release(sb), false, -1);
        INSTANCE.getClass();
        UnisusCloudSyncService unisusCloudSyncServiceLIZLLL = LIZLLL();
        if (unisusCloudSyncServiceLIZLLL != null) {
            return unisusCloudSyncServiceLIZLLL.getMpConfig(appid);
        }
        return null;
    }

    @JvmStatic
    public static final JSONObject getSdkConfig(String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        UnisusCloudSyncService.RequestType requestType = UnisusCloudSyncService.RequestType.OPTIONAL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get_sdk_");
        sb.append(cid);
        LJII(requestType, StringBuilderCache.release(sb), false, -1);
        INSTANCE.getClass();
        UnisusCloudSyncService unisusCloudSyncServiceLIZLLL = LIZLLL();
        if (unisusCloudSyncServiceLIZLLL != null) {
            return unisusCloudSyncServiceLIZLLL.getSdkConfig(cid);
        }
        return null;
    }

    public static void LIZIZ(UnisusCloudSyncService unisusCloudSyncService) throws Exception {
        if (!LIZIZ && unisusCloudSyncService != null) {
            final Application application = BdpBaseApp.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
            boolean zIsMainProcess = ProcessUtil.isMainProcess(application);
            synchronized (LIZJ) {
                if (LIZIZ) {
                    return;
                }
                unisusCloudSyncService.init(zIsMainProcess);
                LIZIZ = true;
                if (zIsMainProcess) {
                    LIZ(new ALambdaS842S0100000_11(application, 58), false);
                    LIZ(new ALambdaS842S0100000_11(application, 59), true);
                    return;
                }
                BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.bytedance.bdp.app.miniapp.cloudsync.MiniAppCloudSync$baseInit$receiver$1
                    public AsyncContext _async_context;

                    @Override // android.content.BroadcastReceiver
                    public final void onReceive(Context context, Intent intent) {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            LIZ(intent);
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }

                    /* JADX WARN: Removed duplicated region for block: B:12:0x0037  */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZ(android.content.Intent r4) {
                        /*
                            r3 = this;
                            com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet.dealWithVolumeChangedActionReceive(r4)
                            com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet.dealWithLocationEnableChanged(r4)
                            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
                            boolean r0 = r0.isAppBackground()
                            if (r0 != 0) goto L42
                            if (r4 == 0) goto L45
                            java.util.List<java.lang.String> r1 = com.ss.android.ugc.aweme.lancet.JatoBoostLancet.ignoreActionList
                            java.lang.String r0 = r4.getAction()
                            boolean r0 = r1.contains(r0)
                            if (r0 != 0) goto L27
                            java.lang.String r0 = "onBroadcastReceiverReceive"
                            boolean r0 = com.ss.android.ugc.aweme.lancet.JatoBoostLancet.isEnable(r0)
                            if (r0 == 0) goto L27
                            com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper.onReceiverReceive()
                        L27:
                            java.lang.String r1 = r4.getPackage()
                            android.app.Application r0 = r1
                            java.lang.String r0 = r0.getPackageName()
                            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                            if (r0 == 0) goto L45
                            kotlin.jvm.internal.ALambdaS842S0100000_11 r1 = new kotlin.jvm.internal.ALambdaS842S0100000_11
                            r0 = 60
                            r1.<init>(r4, r0)
                            com.bytedance.bdp.appbase.base.bdptask.BdpPool.executeQuickly(r1)
                            return
                        L42:
                            if (r4 == 0) goto L45
                            goto L27
                        L45:
                            r0 = 1
                            java.lang.Object[] r2 = new java.lang.Object[r0]
                            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                            java.lang.String r0 = "cloud receive wrong package "
                            r1.append(r0)
                            if (r4 == 0) goto L67
                            java.lang.String r0 = r4.getPackage()
                        L57:
                            r1.append(r0)
                            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                            r0 = 0
                            r2[r0] = r1
                            java.lang.String r0 = "MiniAppCloudSync"
                            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r0, r2)
                            return
                        L67:
                            r0 = 0
                            goto L57
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.cloudsync.MiniAppCloudSync$baseInit$receiver$1.LIZ(android.content.Intent):void");
                    }
                };
                if (Build.VERSION.SDK_INT >= 26) {
                    GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(application, broadcastReceiver, new IntentFilter("miniapp_cloud_sync_update"), 4);
                } else {
                    GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(application, broadcastReceiver, new IntentFilter("miniapp_cloud_sync_update"));
                }
            }
        }
    }

    @JvmStatic
    public static final void LIZ(Function0<Unit> listener, boolean z) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        INSTANCE.getClass();
        UnisusCloudSyncService unisusCloudSyncServiceLIZLLL = LIZLLL();
        if (unisusCloudSyncServiceLIZLLL != null) {
            unisusCloudSyncServiceLIZLLL.registerListener(listener, z);
        }
    }

    @JvmStatic
    public static final void init(Context context, boolean z, boolean z2) throws Exception {
        Pair pair;
        Intrinsics.checkNotNullParameter(context, "context");
        INSTANCE.getClass();
        LIZIZ(LIZLLL());
        if (z) {
            pair = TuplesKt.to(UnisusCloudSyncService.RequestType.OPTIONAL, "init_main_process");
        } else {
            pair = TuplesKt.to(UnisusCloudSyncService.RequestType.OPTIONAL, "init_mini_process");
        }
        LJII((UnisusCloudSyncService.RequestType) pair.getFirst(), (String) pair.getSecond(), z2, -1);
        BdpLogger.i("MiniAppCloudSync", "MiniAppCloudSync init finish");
    }

    @JvmStatic
    public static final void LJII(UnisusCloudSyncService.RequestType requestType, String from, boolean z, int i) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(from, "from");
        if (ProcessUtil.isMainProcess(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication())) {
            BdpTask.Builder builder = new BdpTask.Builder();
            builder.runnable(new MiniAppCloudSync$requestDirectly$1(requestType, from, z, i));
            builder.start();
        } else {
            INSTANCE.getClass();
            ((MainCloudSyncProvider) LIZ.getValue()).request(requestType.getIntVal(), from, z, i);
        }
    }
}
