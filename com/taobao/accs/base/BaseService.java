package com.taobao.accs.base;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.internal.ServiceImpl;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.i;

/* loaded from: classes3.dex */
public abstract class BaseService extends Service {
    public static boolean isBinded;
    public IBaseService mBaseService;
    public final Messenger messenger;

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_taobao_accs_base_BaseService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_taobao_accs_base_BaseService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        return com_taobao_accs_base_BaseService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        ThreadPoolExecutorFactory.execute(new Runnable() { // from class: com.taobao.accs.base.BaseService.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    BaseService.this.mBaseService = new ServiceImpl(BaseService.this);
                    BaseService.this.mBaseService.onCreate();
                } catch (Exception e) {
                    ALog.e("BaseService", "create ServiceImpl error", e.getMessage());
                }
            }
        });
    }

    @Override // android.app.Service
    public void onDestroy() {
        ThreadPoolExecutorFactory.execute(new Runnable() { // from class: com.taobao.accs.base.BaseService.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    IBaseService iBaseService = BaseService.this.mBaseService;
                    if (iBaseService != null) {
                        iBaseService.onDestroy();
                        BaseService.this.mBaseService = null;
                    }
                } catch (Throwable unused) {
                }
            }
        });
        super.onDestroy();
    }

    public BaseService() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) { // from class: com.taobao.accs.base.BaseService.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    com_taobao_accs_base_BaseService$1_fork_by_async_handleMessage(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public void com_taobao_accs_base_BaseService$1_fork_by_async_handleMessage(Message message) {
                if (message != null) {
                    try {
                        ALog.i("BaseService", "handleMessage on receive msg", "msg", message.toString());
                        Intent intent = (Intent) message.getData().getParcelable("intent");
                        if (intent != null) {
                            ALog.i("BaseService", "handleMessage get intent success", "intent", intent.toString());
                            BaseService.this.onStartCommand(intent, 0, 0);
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "BaseService_<init>");
        this.messenger = new Messenger(transmitHandler);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        ALog.d("BaseService", "onBind", "intent", intent);
        try {
            if (i.a(this) && !isBinded) {
                isBinded = true;
                ALog.i("BaseService", "onBind bind service", new Object[0]);
                i.a((Context) getApplication(), getClass());
            }
        } catch (Throwable th) {
            ALog.i("BaseService", "onBind bind service with exception", th.toString());
        }
        return this.messenger.getBinder();
    }

    public static void com_taobao_accs_base_BaseService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(BaseService baseService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        baseService.com_taobao_accs_base_BaseService__attachBaseContext$___twin___(context);
    }

    public int com_taobao_accs_base_BaseService__onStartCommand$___twin___(final Intent intent, final int i, final int i2) {
        ThreadPoolExecutorFactory.execute(new Runnable() { // from class: com.taobao.accs.base.BaseService.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                BaseService baseService = BaseService.this;
                IBaseService iBaseService = baseService.mBaseService;
                if (iBaseService != null) {
                    iBaseService.onStartCommand(intent, i, i2);
                } else {
                    baseService.onCreate();
                    BaseService.this.onStartCommand(intent, i, i2);
                }
            }
        });
        return 2;
    }

    public static int com_taobao_accs_base_BaseService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(BaseService baseService, Intent intent, int i, int i2) {
        int iCom_taobao_accs_base_BaseService__onStartCommand$___twin___ = baseService.com_taobao_accs_base_BaseService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(baseService.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(baseService.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            com.ss.android.agilelogger.ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(baseService.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        com.ss.android.agilelogger.ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_taobao_accs_base_BaseService__onStartCommand$___twin___;
    }
}
