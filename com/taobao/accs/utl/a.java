package com.taobao.accs.utl;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.IACCSManager;
import com.taobao.accs.base.AccsDataListener;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.utl.ALog;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class a {
    public static final String TAG = "a";
    public static final Handler a;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "a_<clinit>_a");
        a = transmitHandler;
    }

    public static Map<TaoBaseService.ExtHeaderType, String> a(Map<Integer, String> map) {
        HashMap map2 = null;
        if (map == null) {
            return null;
        }
        try {
            HashMap map3 = new HashMap();
            try {
                for (TaoBaseService.ExtHeaderType extHeaderType : TaoBaseService.ExtHeaderType.values()) {
                    String str = map.get(Integer.valueOf(extHeaderType.ordinal()));
                    if (!TextUtils.isEmpty(str)) {
                        map3.put(extHeaderType, str);
                    }
                }
                return map3;
            } catch (Exception e) {
                e = e;
                map2 = map3;
                ALog.e(TAG, "getExtHeader", e, new Object[0]);
                return map2;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public static TaoBaseService.ExtraInfo b(Intent intent) {
        TaoBaseService.ExtraInfo extraInfo = new TaoBaseService.ExtraInfo();
        try {
            HashMap map = (HashMap) intent.getSerializableExtra("ext_header");
            Map<TaoBaseService.ExtHeaderType, String> mapA = a(map);
            String stringExtra = intent.getStringExtra("packageName");
            String stringExtra2 = intent.getStringExtra("host");
            extraInfo.connType = intent.getIntExtra("conn_type", 0);
            extraInfo.extHeader = mapA;
            extraInfo.oriExtHeader = map;
            extraInfo.fromPackage = stringExtra;
            extraInfo.fromHost = stringExtra2;
            return extraInfo;
        } catch (Throwable th) {
            ALog.e(TAG, "getExtraInfo", th, new Object[0]);
            return extraInfo;
        }
    }

    public static void a(String str, Runnable runnable) {
        if ("accs-impaas".equals(str)) {
            ThreadPoolExecutorFactory.executeCallback(runnable);
        } else {
            a.post(runnable);
        }
    }

    public static int a(Context context, Intent intent, AccsDataListener accsDataListener) {
        if (accsDataListener != null && context != null) {
            if (intent != null) {
                try {
                    int intExtra = intent.getIntExtra(MiPushCommandMessage.KEY_COMMAND, -1);
                    int intExtra2 = intent.getIntExtra("errorCode", 0);
                    String stringExtra = intent.getStringExtra("dataId");
                    String stringExtra2 = intent.getStringExtra("serviceId");
                    if (ALog.isPrintLog(ALog.Level.I) || "accs-impaas".equals(stringExtra2)) {
                        ALog.e(TAG, "onReceiveData", "dataId", stringExtra, "serviceId", stringExtra2, MiPushCommandMessage.KEY_COMMAND, Integer.valueOf(intExtra), "className", accsDataListener.getClass().getName());
                    }
                    if (intExtra > 0) {
                        switch (intExtra) {
                            case 100:
                                if (TextUtils.equals("res", intent.getStringExtra("send_type"))) {
                                    a(stringExtra2, new c(stringExtra2, stringExtra, accsDataListener, intExtra2, intent.getByteArrayExtra("data"), intent));
                                    return 2;
                                }
                                a(stringExtra2, new d(stringExtra2, stringExtra, accsDataListener, intExtra2, intent));
                                return 2;
                            case 101:
                                byte[] byteArrayExtra = intent.getByteArrayExtra("data");
                                boolean booleanExtra = intent.getBooleanExtra("bizAck", false);
                                if (byteArrayExtra != null) {
                                    if (ALog.isPrintLog(ALog.Level.D) || "accs-impaas".equals(stringExtra2)) {
                                        String str = TAG;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("onReceiveData COMMAND_RECEIVE_DATA onData dataId:");
                                        sb.append(stringExtra);
                                        sb.append(" serviceId:");
                                        sb.append(stringExtra2);
                                        ALog.e(str, StringBuilderCache.release(sb), new Object[0]);
                                    }
                                    TaoBaseService.ExtraInfo extraInfoB = b(intent);
                                    if (booleanExtra) {
                                        String str2 = TAG;
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("onReceiveData try to send biz ack dataId ");
                                        sb2.append(stringExtra);
                                        ALog.i(str2, StringBuilderCache.release(sb2), new Object[0]);
                                        a(context, intent, stringExtra, extraInfoB.oriExtHeader);
                                    }
                                    a(stringExtra2, new b(stringExtra2, stringExtra, intExtra, accsDataListener, byteArrayExtra, extraInfoB));
                                    return 2;
                                }
                                ALog.e(TAG, "onReceiveData COMMAND_RECEIVE_DATA msg null", new Object[0]);
                                return 2;
                            case 102:
                            default:
                                ALog.w(TAG, "onReceiveData command not handled", new Object[0]);
                                return 2;
                            case 103:
                                break;
                            case 104:
                                boolean booleanExtra2 = intent.getBooleanExtra("anti_brush_ret", false);
                                String str3 = TAG;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("onReceiveData anti brush result:");
                                sb3.append(booleanExtra2);
                                ALog.e(str3, StringBuilderCache.release(sb3), new Object[0]);
                                return 2;
                        }
                    } else {
                        ALog.w(TAG, "onReceiveData command not handled", new Object[0]);
                        return 2;
                    }
                } catch (Exception e) {
                    ALog.e(TAG, "onReceiveData", e, new Object[0]);
                    return 2;
                }
            }
            return 2;
        }
        ALog.e(TAG, "onReceiveData listener or context null", new Object[0]);
        return 2;
    }

    public static void a(Context context, Intent intent, String str, Map<Integer, String> map) {
        try {
            ALog.i(TAG, "sendBusinessAck", "dataId", str);
            if (intent != null) {
                String stringExtra = intent.getStringExtra("host");
                String stringExtra2 = intent.getStringExtra("source");
                String stringExtra3 = intent.getStringExtra("target");
                String stringExtra4 = intent.getStringExtra("configTag");
                short shortExtra = intent.getShortExtra("flags", (short) 0);
                IACCSManager accsInstance = ACCSManager.getAccsInstance(context, stringExtra4);
                if (accsInstance != null) {
                    accsInstance.sendBusinessAck(stringExtra3, stringExtra2, str, shortExtra, stringExtra, map);
                }
            }
        } catch (Throwable th) {
            ALog.e(TAG, "sendBusinessAck", th, new Object[0]);
        }
    }
}
