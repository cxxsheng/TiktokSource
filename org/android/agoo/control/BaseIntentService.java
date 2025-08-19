package org.android.agoo.control;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.Messenger;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.accs.utl.i;
import org.android.agoo.common.Config;
import org.android.agoo.message.MessageService;

/* loaded from: classes3.dex */
public abstract class BaseIntentService extends Service {
    public static boolean isBinded;
    public AgooFactory agooFactory;
    public Context mContext;
    public MessageService messageService;
    public final Messenger messenger;
    public NotifManager notifyManager;

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        org_android_agoo_control_BaseIntentService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public abstract void onMessage(Context context, Intent intent);

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        return org_android_agoo_control_BaseIntentService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    public void org_android_agoo_control_BaseIntentService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        ThreadPoolExecutorFactory.execute(new g(this));
    }

    public BaseIntentService() {
        e eVar = new e(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(eVar, "BaseIntentService_<init>");
        this.messenger = new Messenger(eVar);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        if (i.a(this) && !isBinded) {
            isBinded = true;
            i.a((Context) getApplication(), getClass());
        }
        return this.messenger.getBinder();
    }

    public void onHandleIntent(Intent intent) {
        this.mContext = getApplicationContext();
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onHandleIntent,action=");
        sb.append(action);
        ALog.i("BaseIntentService", StringBuilderCache.release(sb), new Object[0]);
        try {
            if (action.equals("org.agoo.android.intent.action.RECEIVE")) {
                handleRemoteMessage(this.mContext, intent);
            } else if (TextUtils.equals(action, "org.agoo.android.intent.action.REPORT") || TextUtils.equals(action, "android.net.conn.CONNECTIVITY_CHANGE") || TextUtils.equals(action, "android.intent.action.USER_PRESENT") || TextUtils.equals(action, "android.intent.action.ACTION_POWER_CONNECTED") || TextUtils.equals(action, "android.intent.action.ACTION_POWER_DISCONNECTED")) {
                try {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("is report cache msg,Config.isReportCacheMsg(mContext)=");
                    sb2.append(Config.c(this.mContext));
                    ALog.i("BaseIntentService", StringBuilderCache.release(sb2), new Object[0]);
                    if (Config.c(this.mContext) && UtilityImpl.f(this.mContext)) {
                        Config.d(this.mContext);
                        this.agooFactory.reportCacheMsg();
                        this.messageService.a();
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (ALog.isPrintLog(ALog.Level.I)) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("is clear all msg=");
                        sb3.append(Config.b(this.mContext, jCurrentTimeMillis));
                        ALog.i("BaseIntentService", StringBuilderCache.release(sb3), new Object[0]);
                    }
                    if (Config.b(this.mContext, jCurrentTimeMillis)) {
                        Config.a(this.mContext, jCurrentTimeMillis);
                        this.messageService.a();
                    }
                } catch (Throwable th) {
                    ALog.e("BaseIntentService", "reportCacheMsg", th, new Object[0]);
                }
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public static void org_android_agoo_control_BaseIntentService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(BaseIntentService baseIntentService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        baseIntentService.org_android_agoo_control_BaseIntentService__attachBaseContext$___twin___(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0090 A[Catch: all -> 0x024d, TryCatch #9 {all -> 0x024d, blocks: (B:3:0x000f, B:20:0x0084, B:22:0x0090, B:23:0x00d0, B:25:0x00fd, B:27:0x0107, B:29:0x0119, B:31:0x0123, B:34:0x0135, B:39:0x014d, B:43:0x017b, B:45:0x0183, B:47:0x018b, B:49:0x01ac, B:51:0x01b4, B:73:0x0243, B:62:0x01f9, B:64:0x0201, B:42:0x0160, B:37:0x0144, B:19:0x006e, B:40:0x0150), top: B:97:0x000f, inners: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00fd A[Catch: all -> 0x024d, TryCatch #9 {all -> 0x024d, blocks: (B:3:0x000f, B:20:0x0084, B:22:0x0090, B:23:0x00d0, B:25:0x00fd, B:27:0x0107, B:29:0x0119, B:31:0x0123, B:34:0x0135, B:39:0x014d, B:43:0x017b, B:45:0x0183, B:47:0x018b, B:49:0x01ac, B:51:0x01b4, B:73:0x0243, B:62:0x01f9, B:64:0x0201, B:42:0x0160, B:37:0x0144, B:19:0x006e, B:40:0x0150), top: B:97:0x000f, inners: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x014d A[Catch: all -> 0x024d, TRY_LEAVE, TryCatch #9 {all -> 0x024d, blocks: (B:3:0x000f, B:20:0x0084, B:22:0x0090, B:23:0x00d0, B:25:0x00fd, B:27:0x0107, B:29:0x0119, B:31:0x0123, B:34:0x0135, B:39:0x014d, B:43:0x017b, B:45:0x0183, B:47:0x018b, B:49:0x01ac, B:51:0x01b4, B:73:0x0243, B:62:0x01f9, B:64:0x0201, B:42:0x0160, B:37:0x0144, B:19:0x006e, B:40:0x0150), top: B:97:0x000f, inners: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x013b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void handleRemoteMessage(android.content.Context r26, android.content.Intent r27) {
        /*
            Method dump skipped, instructions count: 590
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.android.agoo.control.BaseIntentService.handleRemoteMessage(android.content.Context, android.content.Intent):void");
    }

    public int org_android_agoo_control_BaseIntentService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        ThreadPoolExecutorFactory.execute(new h(this, intent));
        return 2;
    }

    public static int org_android_agoo_control_BaseIntentService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(BaseIntentService baseIntentService, Intent intent, int i, int i2) {
        int iOrg_android_agoo_control_BaseIntentService__onStartCommand$___twin___ = baseIntentService.org_android_agoo_control_BaseIntentService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(baseIntentService.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(baseIntentService.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            com.ss.android.agilelogger.ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(baseIntentService.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        com.ss.android.agilelogger.ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iOrg_android_agoo_control_BaseIntentService__onStartCommand$___twin___;
    }
}
