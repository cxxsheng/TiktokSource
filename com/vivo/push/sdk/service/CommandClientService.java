package com.vivo.push.sdk.service;

import X.C0HZA;
import X.C0HZB;
import X.C440770HAa;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.vivo.push.sdk.a;
import com.vivo.push.util.t;
import com.vv.VvPushAdapter;

/* loaded from: classes3.dex */
public class CommandClientService extends CommandService {
    public final String TAG = "CommandClientService";

    /* renamed from: com_vivo_push_sdk_service_CommandClientService_-385334983_com_vivo_push_sdk_service_CommandClientService_bindService, reason: not valid java name */
    public static boolean m1112xd0ce7572(CommandClientService commandClientService, Intent intent, ServiceConnection serviceConnection, int i) {
        if (HeliosOptimize.shouldSkip(101401, commandClientService)) {
            return commandClientService.bindService(intent, serviceConnection, i);
        }
        Object[] objArr = {intent, serviceConnection, Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(101401, commandClientService, objArr)) {
            return commandClientService.bindService(intent, serviceConnection, i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z");
        extraInfo.setHashTokenValue(-385334983);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101401, "com/vivo/push/sdk/service/CommandClientService", "bindService", commandClientService, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : commandClientService.bindService(intent, serviceConnection, i);
    }

    public static boolean com_vivo_push_sdk_service_CommandClientService_fork_by_transmit_bindService(CommandClientService commandClientService, Intent intent, ServiceConnection serviceConnection, int i) {
        if (serviceConnection != null) {
            CallbackContextCarrier.captureAndSet(serviceConnection);
        }
        return m1112xd0ce7572(commandClientService, intent, serviceConnection, i);
    }

    @Override // com.vivo.push.sdk.service.CommandService, android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_vivo_push_sdk_service_CommandClientService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_vivo_push_sdk_service_CommandClientService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    @Override // com.vivo.push.sdk.service.CommandService, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_vivo_push_sdk_service_CommandClientService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    @Override // com.vivo.push.sdk.service.CommandService
    public final boolean a(String str) {
        return "com.vivo.pushclient.action.RECEIVE".equals(str);
    }

    @Override // com.vivo.push.sdk.service.CommandService, android.app.Service
    public IBinder onBind(Intent intent) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommandClientService.onBind: intent is ");
        sb.append(intent.toString());
        C0HZA.LIZIZ("CommandClientService", StringBuilderCache.release(sb));
        if (ToolUtils.LJJIFFI(this)) {
            handleIntent(intent);
        }
        return super.onBind(intent);
    }

    private void handleIntent(Intent intent) {
        boolean z;
        if (intent != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CommandClientService.handleIntent: intent is ");
            sb.append(intent.toString());
            C0HZA.LIZIZ("CommandClientService", StringBuilderCache.release(sb));
            ComponentName component = intent.getComponent();
            if (component != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("CommandClientService.handleIntent: component is ");
                sb2.append(component.toString());
                C0HZA.LIZIZ("CommandClientService", StringBuilderCache.release(sb2));
            }
            if (ToolUtils.LJJIIZ(this)) {
                boolean zHasTryRegistered = VvPushAdapter.hasTryRegistered();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[CommandClientService.onStartCommand]hasTryRegistered:");
                sb3.append(zHasTryRegistered);
                C0HZA.LIZIZ("CommandClientService", StringBuilderCache.release(sb3));
                if (!zHasTryRegistered) {
                    C0HZA.LIZIZ("CommandClientService", "CommandClientService.handleIntent: redirect to main process ");
                    ComponentName componentName = new ComponentName(getPackageName(), MainCommandClientService.class.getName());
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("CommandClientService.onStartCommand: main process component is ");
                    sb4.append(componentName.toString());
                    C0HZA.LIZIZ("CommandClientService", StringBuilderCache.release(sb4));
                    intent.setComponent(componentName);
                    boolean zHasWaked = PushServiceManager.get().getIAllianceService().hasWaked();
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("hasWaked:");
                    sb5.append(zHasWaked);
                    C0HZA.LIZIZ("CommandClientService", StringBuilderCache.release(sb5));
                    try {
                        ComponentName componentNameStartService = startService(intent);
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("startService result: ");
                        if (componentNameStartService != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        sb6.append(z);
                        C0HZA.LIZIZ("CommandClientService", StringBuilderCache.release(sb6));
                    } catch (Throwable th) {
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("startService failed , try bind : ");
                        sb7.append(th.getMessage());
                        C0HZA.LIZIZ("CommandClientService", StringBuilderCache.release(sb7));
                        boolean zCom_vivo_push_sdk_service_CommandClientService_fork_by_transmit_bindService = com_vivo_push_sdk_service_CommandClientService_fork_by_transmit_bindService(this, intent, new ServiceConnection() { // from class: com.vivo.push.sdk.service.CommandClientService.1
                            public AsyncContext _async_context;

                            @Override // android.content.ServiceConnection
                            public void onServiceConnected(ComponentName componentName2, IBinder iBinder) {
                                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                                try {
                                    com_vivo_push_sdk_service_CommandClientService$1_fork_by_transmit_onServiceConnected(componentName2, iBinder);
                                } finally {
                                    CallbackContextCarrier.restore(zReplay);
                                }
                            }

                            @Override // android.content.ServiceConnection
                            public void onServiceDisconnected(ComponentName componentName2) {
                                C0HZA.LIZIZ("CommandClientService", "CommandClientService: onServiceDisconnected for MainCommandClientService ");
                            }

                            public void com_vivo_push_sdk_service_CommandClientService$1_fork_by_transmit_onServiceConnected(ComponentName componentName2, IBinder iBinder) {
                                C0HZA.LIZIZ("CommandClientService", "CommandClientService: onServiceConnected for MainCommandClientService ");
                            }
                        }, 1);
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("bindService result:");
                        sb8.append(zCom_vivo_push_sdk_service_CommandClientService_fork_by_transmit_bindService);
                        C0HZA.LIZIZ("CommandClientService", StringBuilderCache.release(sb8));
                    }
                    C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: com.vivo.push.sdk.service.CommandClientService.2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            C0HZB.LIZIZ().getClass();
                            boolean zLLIIIILZ = C0HZB.LIZLLL().LLIIIILZ();
                            StringBuilder sb9 = StringBuilderCache.get();
                            sb9.append("killSmpAfterVvPush:");
                            sb9.append(zLLIIIILZ);
                            C0HZA.LIZIZ("CommandClientService", StringBuilderCache.release(sb9));
                            if (zLLIIIILZ) {
                                C440770HAa.LIZJ().LJ(new Runnable() { // from class: com.vivo.push.sdk.service.CommandClientService.2.1
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public void run() {
                                        ToolUtils.LJJIJ();
                                    }
                                }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                            }
                        }
                    });
                    return;
                }
                C0HZA.LIZIZ("CommandClientService", "CommandClientService.onStartCommand: execute callback on smp process ");
            }
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append(getClass().getSimpleName());
            sb9.append(" -- onStartCommand ");
            sb9.append(getPackageName());
            t.c("CommandService", StringBuilderCache.release(sb9));
            if (!a(intent.getAction())) {
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append(getPackageName());
                sb10.append(" receive invalid action ");
                sb10.append(intent.getAction());
                t.a("CommandService", StringBuilderCache.release(sb10));
                return;
            }
            try {
                a.a().a(getClass().getName());
                a.a().a(intent);
            } catch (Exception e) {
                t.a("CommandService", "onStartCommand -- error", e);
            }
        }
    }

    public static void com_vivo_push_sdk_service_CommandClientService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(CommandClientService commandClientService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        commandClientService.com_vivo_push_sdk_service_CommandClientService__attachBaseContext$___twin___(context);
    }

    public int com_vivo_push_sdk_service_CommandClientService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommandClientService.onStartCommand: intent is ");
        sb.append(intent);
        C0HZA.LIZIZ("CommandClientService", StringBuilderCache.release(sb));
        handleIntent(intent);
        stopSelf();
        return 2;
    }

    public static int com_vivo_push_sdk_service_CommandClientService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(CommandClientService commandClientService, Intent intent, int i, int i2) {
        int iCom_vivo_push_sdk_service_CommandClientService__onStartCommand$___twin___ = commandClientService.com_vivo_push_sdk_service_CommandClientService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(commandClientService.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(commandClientService.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(commandClientService.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_vivo_push_sdk_service_CommandClientService__onStartCommand$___twin___;
    }
}
