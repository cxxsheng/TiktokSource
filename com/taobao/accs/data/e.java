package com.taobao.accs.data;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.IAgooAppReceiver;
import com.taobao.accs.base.AccsDataListener;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UtilityImpl;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class e {
    public static Set<String> a;
    public static volatile e b;

    public void a(Context context, Intent intent, String str, String str2, int i) {
        ALog.Level level = ALog.Level.D;
        if (ALog.isPrintLog(level) || "accs-impaas".equals(str)) {
            ALog.e("MsgDistribute", "handleBusinessMsg start", "dataId", str2, "serviceId", str, MiPushCommandMessage.KEY_COMMAND, Integer.valueOf(i));
        }
        String service = GlobalClientInfo.getInstance(context).getService(str);
        if (!TextUtils.isEmpty(service)) {
            if (ALog.isPrintLog(level) || "accs-impaas".equals(str)) {
                ALog.e("MsgDistribute", "handleBusinessMsg to start service", "className", service);
            }
            intent.setClassName(context, service);
            com.taobao.accs.a.a.a(context, intent);
            return;
        }
        AccsDataListener listener = GlobalClientInfo.getInstance(context).getListener(str);
        if (listener != null) {
            if (ALog.isPrintLog(level) || "accs-impaas".equals(str)) {
                ALog.e("MsgDistribute", "handleBusinessMsg getListener not null", new Object[0]);
            }
            com.taobao.accs.utl.a.a(context, intent, listener);
            return;
        }
        ALog.e("MsgDistribute", "handleBusinessMsg getListener also null", new Object[0]);
    }

    public void a(Context context, Intent intent, int i, int i2) {
        TaoBaseService.ConnectInfo connectInfo;
        ALog.e("MsgDistribute", "handBroadCastMsg", MiPushCommandMessage.KEY_COMMAND, Integer.valueOf(i));
        if (i == 103) {
            boolean booleanExtra = intent.getBooleanExtra("connect_avail", false);
            String stringExtra = intent.getStringExtra("host");
            String stringExtra2 = intent.getStringExtra("errorDetail");
            boolean booleanExtra2 = intent.getBooleanExtra("type_inapp", false);
            boolean booleanExtra3 = intent.getBooleanExtra("is_center_host", false);
            if (!TextUtils.isEmpty(stringExtra)) {
                if (booleanExtra) {
                    connectInfo = new TaoBaseService.ConnectInfo(stringExtra, booleanExtra2, booleanExtra3);
                } else {
                    connectInfo = new TaoBaseService.ConnectInfo(stringExtra, booleanExtra2, booleanExtra3, i2, stringExtra2);
                }
                connectInfo.connected = booleanExtra;
                ALog.d("MsgDistribute", "handBroadCastMsg ACTION_CONNECT_INFO", connectInfo);
                Intent intent2 = new Intent("com.taobao.accs.intent.action.CONNECTINFO");
                intent2.setPackage(context.getPackageName());
                intent2.putExtra("connect_info", connectInfo);
                context.sendBroadcast(intent2);
                return;
            }
            ALog.e("MsgDistribute", "handBroadCastMsg connect info null, host empty", new Object[0]);
            return;
        }
        if (i != 104) {
            ALog.w("MsgDistribute", "handBroadCastMsg not handled command", new Object[0]);
        }
    }

    public String b() {
        return MsgDistributeService.class.getName();
    }

    public static e a() {
        if (b == null) {
            synchronized (e.class) {
                if (b == null) {
                    b = new e();
                }
            }
        }
        return b;
    }

    public boolean a(int i, String str) {
        if (i == 100 || "agooSend".equals(str)) {
            return false;
        }
        long jE = UtilityImpl.e();
        if (jE == -1 || jE > 5242880) {
            return false;
        }
        ALog.e("MsgDistribute", "user space low, don't distribute", "size", Long.valueOf(jE), "serviceId", str);
        return true;
    }

    public static void a(Context context, Intent intent) {
        try {
            String stringExtra = intent.getStringExtra("dataId");
            String stringExtra2 = intent.getStringExtra("serviceId");
            if (ALog.isPrintLog(ALog.Level.D) || "accs-impaas".equals(stringExtra2)) {
                ALog.e("MsgDistribute", "distribMessage", "dataId", stringExtra);
            }
            ThreadPoolExecutorFactory.getScheduledExecutor().execute(new f(context, intent));
        } catch (Throwable th) {
            ALog.e("MsgDistribute", "distribMessage", th, new Object[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v7 */
    public void b(Context context, Intent intent) {
        char c;
        String stringExtra;
        char c2;
        System.currentTimeMillis();
        String stringExtra2 = intent.getStringExtra("dataId");
        String stringExtra3 = intent.getStringExtra("serviceId");
        String action = intent.getAction();
        ALog.Level level = ALog.Level.D;
        int i = "accs-impaas";
        if (ALog.isPrintLog(level) || "accs-impaas".equals(stringExtra3)) {
            ALog.e("MsgDistribute", "distribute ready", "action", action, "dataId", stringExtra2, "serviceId", stringExtra3);
        }
        if (TextUtils.isEmpty(action)) {
            ALog.e("MsgDistribute", "action null", new Object[0]);
            return;
        }
        try {
            try {
                if (TextUtils.equals(action, "com.taobao.accs.intent.action.RECEIVE")) {
                    int intExtra = intent.getIntExtra(MiPushCommandMessage.KEY_COMMAND, -1);
                    int intExtra2 = intent.getIntExtra("errorCode", 0);
                    String stringExtra4 = intent.getStringExtra("appKey");
                    try {
                        stringExtra = intent.getStringExtra("configTag");
                        if (intent.getPackage() == null) {
                            intent.setPackage(context.getPackageName());
                        }
                    } catch (Throwable th) {
                        th = th;
                        i = 4;
                        c = 2;
                    }
                    try {
                        if (!"accs".equals(stringExtra3) && !"accs-impaas".equals(stringExtra3)) {
                            Object[] objArr = new Object[4];
                            c2 = 0;
                            objArr[0] = "appkey";
                            objArr[1] = stringExtra4;
                            objArr[2] = "config";
                            objArr[3] = stringExtra;
                            ALog.d("MsgDistribute", "distribute start", objArr);
                        } else {
                            Object[] objArr2 = new Object[4];
                            c2 = 0;
                            objArr2[0] = "appkey";
                            objArr2[1] = stringExtra4;
                            objArr2[2] = "config";
                            objArr2[3] = stringExtra;
                            ALog.e("MsgDistribute", "distribute start", objArr2);
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (a(context, intent, stringExtra2, stringExtra3)) {
                            return;
                        }
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                        if (intExtra < 0) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("command error:");
                            sb.append(intExtra);
                            String strRelease = StringBuilderCache.release(sb);
                            Object[] objArr3 = new Object[2];
                            objArr3[c2] = "serviceId";
                            objArr3[1] = stringExtra3;
                            ALog.e("MsgDistribute", strRelease, objArr3);
                            return;
                        }
                        long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis3;
                        long jCurrentTimeMillis5 = System.currentTimeMillis();
                        if (a(intExtra, stringExtra3)) {
                            return;
                        }
                        long jCurrentTimeMillis6 = System.currentTimeMillis() - jCurrentTimeMillis5;
                        long jCurrentTimeMillis7 = System.currentTimeMillis();
                        c = 2;
                        try {
                            if (a(context, intent, stringExtra2, stringExtra3, stringExtra)) {
                                return;
                            }
                            long jCurrentTimeMillis8 = System.currentTimeMillis() - jCurrentTimeMillis7;
                            long jCurrentTimeMillis9 = System.currentTimeMillis();
                            IAgooAppReceiver appReceiver = GlobalClientInfo.getInstance(context).getAppReceiver();
                            if (a(context, stringExtra3, stringExtra2, intent)) {
                                return;
                            }
                            long jCurrentTimeMillis10 = System.currentTimeMillis() - jCurrentTimeMillis9;
                            long jCurrentTimeMillis11 = System.currentTimeMillis();
                            a(context, stringExtra, intExtra, stringExtra3, stringExtra2, appReceiver, intExtra2);
                            long jCurrentTimeMillis12 = System.currentTimeMillis() - jCurrentTimeMillis11;
                            if (!TextUtils.isEmpty(stringExtra3)) {
                                if (ALog.isPrintLog(level) || "accs-impaas".equals(stringExtra3)) {
                                    Object[] objArr4 = new Object[18];
                                    objArr4[0] = "dataId";
                                    objArr4[1] = stringExtra2;
                                    objArr4[2] = "serviceId";
                                    objArr4[3] = stringExtra3;
                                    i = 4;
                                    try {
                                        objArr4[4] = MiPushCommandMessage.KEY_COMMAND;
                                        objArr4[5] = Integer.valueOf(intExtra);
                                        objArr4[6] = "t1";
                                        objArr4[7] = Long.valueOf(jCurrentTimeMillis2);
                                        objArr4[8] = "t2";
                                        objArr4[9] = Long.valueOf(jCurrentTimeMillis4);
                                        objArr4[10] = "t3";
                                        objArr4[11] = Long.valueOf(jCurrentTimeMillis6);
                                        objArr4[12] = "t4";
                                        objArr4[13] = Long.valueOf(jCurrentTimeMillis8);
                                        objArr4[14] = "t5";
                                        objArr4[15] = Long.valueOf(jCurrentTimeMillis10);
                                        objArr4[16] = "t6";
                                        objArr4[17] = Long.valueOf(jCurrentTimeMillis12);
                                        ALog.e("MsgDistribute", "handleBusinessMsg start", objArr4);
                                    } catch (Throwable th2) {
                                        th = th2;
                                        Object[] objArr5 = new Object[i];
                                        objArr5[0] = "dataId";
                                        objArr5[1] = stringExtra2;
                                        objArr5[c] = "serviceId";
                                        objArr5[3] = stringExtra3;
                                        ALog.e("MsgDistribute", "distribMessage", th, objArr5);
                                    }
                                }
                                a(context, intent, stringExtra3, stringExtra2, intExtra);
                                return;
                            }
                            a(context, intent, intExtra, intExtra2);
                        } catch (Throwable th3) {
                            th = th3;
                            i = 4;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        c = 2;
                        i = 4;
                        Object[] objArr52 = new Object[i];
                        objArr52[0] = "dataId";
                        objArr52[1] = stringExtra2;
                        objArr52[c] = "serviceId";
                        objArr52[3] = stringExtra3;
                        ALog.e("MsgDistribute", "distribMessage", th, objArr52);
                    }
                } else {
                    ALog.e("MsgDistribute", "distribMessage action error", new Object[0]);
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Throwable th6) {
            th = th6;
            c = 2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v2 */
    public boolean a(Context context, String str, String str2, Intent intent) {
        int i = 0;
        try {
            if (TextUtils.isEmpty(str) || !TextUtils.isEmpty(GlobalClientInfo.getInstance(context).getService(str)) || UtilityImpl.isMainProcess(context)) {
                return false;
            }
            if ("accs".equals(str)) {
                ALog.e("MsgDistribute", "start MsgDistributeService", "dataId", str2);
            } else {
                ALog.i("MsgDistribute", "start MsgDistributeService", "dataId", str2);
            }
            intent.setClassName(intent.getPackage(), b());
            com.taobao.accs.a.a.a(context, intent);
            i = 1;
            return true;
        } catch (Throwable th) {
            ALog.e("MsgDistribute", "handleMsgInChannelProcess", th, new Object[i]);
            return i;
        }
    }

    private boolean a(Context context, Intent intent, String str, String str2) {
        boolean z;
        boolean booleanExtra = intent.getBooleanExtra("routingAck", false);
        boolean booleanExtra2 = intent.getBooleanExtra("routingMsg", false);
        if (booleanExtra) {
            ALog.e("MsgDistribute", "recieve routiong ack", "dataId", str, "serviceId", str2);
            Set<String> set = a;
            if (set != null) {
                set.remove(str);
            }
            z = true;
        } else {
            z = false;
        }
        if (booleanExtra2) {
            try {
                String stringExtra = intent.getStringExtra("packageName");
                ALog.e("MsgDistribute", "send routiong ack", "dataId", str, "to pkg", stringExtra, "serviceId", str2);
                Intent intent2 = new Intent("com.taobao.accs.intent.action.COMMAND");
                intent2.putExtra(MiPushCommandMessage.KEY_COMMAND, 106);
                intent2.setClassName(stringExtra, "com.taobao.accs.ChannelService");
                intent2.putExtra("routingAck", true);
                intent2.putExtra("packageName", stringExtra);
                intent2.putExtra("dataId", str);
                com.taobao.accs.a.a.a(context, intent2);
                return z;
            } catch (Throwable th) {
                ALog.e("MsgDistribute", "send routing ack", th, "serviceId", str2);
            }
        }
        return z;
    }

    private boolean a(Context context, Intent intent, String str, String str2, String str3) {
        AccsClientConfig configByTag;
        if (!TextUtils.isEmpty(str3)) {
            configByTag = AccsClientConfig.getConfigByTag(str3);
        } else {
            configByTag = null;
        }
        if (context.getPackageName().equals(intent.getPackage())) {
            return false;
        }
        if (configByTag != null && !configByTag.isPullUpEnable()) {
            return false;
        }
        try {
            ALog.e("MsgDistribute", "start MsgDistributeService", "receive pkg", context.getPackageName(), "target pkg", intent.getPackage(), "serviceId", str2);
            intent.setClassName(intent.getPackage(), "com.taobao.accs.data.MsgDistributeService");
            intent.putExtra("routingMsg", true);
            intent.putExtra("packageName", context.getPackageName());
            com.taobao.accs.a.a.a(context, intent);
            if (a == null) {
                a = new HashSet();
            }
            a.add(str);
            ThreadPoolExecutorFactory.schedule(new g(this, str, str2), 10L, TimeUnit.SECONDS);
        } catch (Throwable th) {
            ALog.e("MsgDistribute", "routing msg error, try election", th, "serviceId", str2, "dataId", str);
        }
        return true;
    }

    private void a(Context context, String str, int i, String str2, String str3, IAgooAppReceiver iAgooAppReceiver, int i2) {
        String name;
        if (ALog.isPrintLog()) {
            Object[] objArr = new Object[12];
            objArr[0] = "configTag";
            objArr[1] = str;
            objArr[2] = "dataId";
            objArr[3] = str3;
            objArr[4] = "serviceId";
            objArr[5] = str2;
            objArr[6] = MiPushCommandMessage.KEY_COMMAND;
            objArr[7] = Integer.valueOf(i);
            objArr[8] = "errorCode";
            objArr[9] = Integer.valueOf(i2);
            objArr[10] = "appReceiver";
            if (iAgooAppReceiver == null) {
                name = null;
            } else {
                name = iAgooAppReceiver.getClass().getName();
            }
            objArr[11] = name;
            ALog.d("MsgDistribute", "handleControlMsg", objArr);
        }
        if (iAgooAppReceiver != null) {
            if (i != 1) {
                if (i == 2 && i2 == 200) {
                    UtilityImpl.disableService(context);
                    return;
                }
                return;
            }
            iAgooAppReceiver.onBindApp(i2, null);
        }
    }
}
