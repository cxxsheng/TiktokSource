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
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.a;
import com.taobao.accs.utl.i;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes3.dex */
public abstract class TaoBaseService extends Service implements AccsDataListener {
    public static boolean isBinded;
    public final Messenger messenger;

    public enum ExtHeaderType {
        TYPE_BUSINESS,
        TYPE_SID,
        TYPE_USERID,
        TYPE_COOKIE,
        TYPE_TAG,
        TYPE_STATUS,
        TYPE_DELAY,
        TYPE_EXPIRE,
        TYPE_LOCATION,
        TYPE_UNIT,
        TYPE_NEED_BUSINESS_ACK
    }

    public static class ExtraInfo implements Serializable {
        public int connType;
        public Map<ExtHeaderType, String> extHeader;
        public String fromHost;
        public String fromPackage;
        public Map<Integer, String> oriExtHeader;
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_taobao_accs_base_TaoBaseService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_taobao_accs_base_TaoBaseService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        return com_taobao_accs_base_TaoBaseService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    public TaoBaseService() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) { // from class: com.taobao.accs.base.TaoBaseService.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    com_taobao_accs_base_TaoBaseService$1_fork_by_async_handleMessage(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public void com_taobao_accs_base_TaoBaseService$1_fork_by_async_handleMessage(Message message) {
                if (message != null) {
                    try {
                        ALog.i("TaoBaseService", "handleMessage on receive msg", "msg", message.toString());
                        Intent intent = (Intent) message.getData().getParcelable("intent");
                        if (intent != null) {
                            ALog.i("TaoBaseService", "handleMessage get intent success", "intent", intent.toString());
                            TaoBaseService.this.onStartCommand(intent, 0, 0);
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "TaoBaseService_<init>");
        this.messenger = new Messenger(transmitHandler);
    }

    public static class ConnectInfo implements Serializable {
        public static final long serialVersionUID = 8974674111758240362L;
        public boolean connected;
        public int errorCode;
        public String errordetail;
        public String host;
        public boolean isCenterHost;
        public boolean isInapp;

        public String toString() {
            return "ConnectInfo{host='" + this.host + "', isInapp=" + this.isInapp + ", isCenterHost=" + this.isCenterHost + ", connected=" + this.connected + ", errorCode=" + this.errorCode + ", errorDetail='" + this.errordetail + "'}";
        }

        public ConnectInfo(String str, boolean z, boolean z2) {
            this.host = str;
            this.isInapp = z;
            this.isCenterHost = z2;
        }

        public ConnectInfo(String str, boolean z, boolean z2, int i, String str2) {
            this(str, z, z2);
            this.errorCode = i;
            this.errordetail = str2;
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        if (i.a(this) && !isBinded) {
            isBinded = true;
            i.a((Context) getApplication(), getClass());
        }
        return this.messenger.getBinder();
    }

    public static void com_taobao_accs_base_TaoBaseService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(TaoBaseService taoBaseService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        taoBaseService.com_taobao_accs_base_TaoBaseService__attachBaseContext$___twin___(context);
    }

    public int com_taobao_accs_base_TaoBaseService__onStartCommand$___twin___(final Intent intent, int i, int i2) {
        ThreadPoolExecutorFactory.execute(new Runnable() { // from class: com.taobao.accs.base.TaoBaseService.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                TaoBaseService taoBaseService = TaoBaseService.this;
                a.a(taoBaseService, intent, taoBaseService);
            }
        });
        return 2;
    }

    public static int com_taobao_accs_base_TaoBaseService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(TaoBaseService taoBaseService, Intent intent, int i, int i2) {
        int iCom_taobao_accs_base_TaoBaseService__onStartCommand$___twin___ = taoBaseService.com_taobao_accs_base_TaoBaseService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(taoBaseService.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(taoBaseService.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            com.ss.android.agilelogger.ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(taoBaseService.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        com.ss.android.agilelogger.ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_taobao_accs_base_TaoBaseService__onStartCommand$___twin___;
    }
}
