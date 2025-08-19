package com.taobao.accs.internal;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.IACCSManager;
import com.taobao.accs.IAgooAppReceiver;
import com.taobao.accs.IConnectionService;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.data.Message;
import com.taobao.accs.data.e;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UtilityImpl;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.net.URL;
import java.util.Map;

/* loaded from: classes3.dex */
public class ACCSManagerImpl implements IACCSManager {
    public static String b = "ACCSMgrImpl_";
    public String a;
    public IConnectionService c;

    @Override // com.taobao.accs.IACCSManager
    public String sendRequest(Context context, ACCSManager.AccsRequest accsRequest) {
        return sendRequest(context, accsRequest, null, true);
    }

    public ACCSManagerImpl(Context context, String str) {
        GlobalClientInfo.setContext(context);
        this.a = str;
        this.c = new a(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(b);
        sb.append(this.a);
        b = StringBuilderCache.release(sb);
    }

    private Intent a(Context context, int i) {
        if (i != 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getIntent null command:");
            sb.append(i);
            ALog.e(b, StringBuilderCache.release(sb), new Object[0]);
            return null;
        }
        Intent intent = new Intent();
        intent.setAction("com.taobao.accs.intent.action.COMMAND");
        intent.setClassName(context.getPackageName(), "com.taobao.accs.ChannelService");
        intent.putExtra("packageName", context.getPackageName());
        intent.putExtra(MiPushCommandMessage.KEY_COMMAND, i);
        intent.putExtra("appKey", this.c.getAppkey());
        intent.putExtra("configTag", this.a);
        return intent;
    }

    @Override // com.taobao.accs.IACCSManager
    public String sendPushResponse(Context context, ACCSManager.AccsRequest accsRequest, TaoBaseService.ExtraInfo extraInfo) {
        boolean z;
        TaoBaseService.ExtraInfo extraInfo2 = extraInfo;
        try {
            if (context != null && accsRequest != null) {
                String appkey = this.c.getAppkey();
                if (TextUtils.isEmpty(appkey)) {
                    ALog.e(b, "sendPushResponse appkey null", new Object[0]);
                    return null;
                }
                if (extraInfo2 == null) {
                    extraInfo2 = new TaoBaseService.ExtraInfo();
                }
                accsRequest.host = null;
                extraInfo2.fromPackage = context.getPackageName();
                if (extraInfo2.connType != 0 && extraInfo2.fromHost != null) {
                    z = true;
                } else {
                    extraInfo2.connType = 0;
                    ALog.w(b, "pushresponse use channel", "host", extraInfo2.fromHost);
                    z = false;
                }
                ALog.i(b, "sendPushResponse", "sendbyInapp", Boolean.valueOf(z), "host", extraInfo2.fromHost, "pkg", extraInfo2.fromPackage);
                if (z) {
                    ALog.i(b, "sendPushResponse inapp by", "app", extraInfo2.fromPackage);
                    accsRequest.host = new URL(extraInfo2.fromHost);
                    if (context.getPackageName().equals(extraInfo2.fromPackage) && UtilityImpl.isMainProcess(context)) {
                        sendRequest(context, accsRequest, context.getPackageName(), false);
                        return null;
                    }
                    Intent intent = new Intent("com.taobao.accs.intent.action.SEND");
                    intent.setClassName(extraInfo2.fromPackage, "com.taobao.accs.data.MsgDistributeService");
                    intent.putExtra("packageName", context.getPackageName());
                    intent.putExtra("reqdata", accsRequest);
                    intent.putExtra("appKey", appkey);
                    intent.putExtra("configTag", this.a);
                    com.taobao.accs.a.a.a(context, intent);
                    return null;
                }
                Intent intentA = a(context, 100);
                if (intentA == null) {
                    a(context, 100, accsRequest.serviceId, accsRequest.dataId);
                    ALog.e(b, "sendPushResponse input null", "context", context, "response", accsRequest, "extraInfo", extraInfo2);
                    return null;
                }
                ALog.i(b, "sendPushResponse channel by", "app", extraInfo2.fromPackage);
                intentA.setClassName(extraInfo2.fromPackage, "com.taobao.accs.ChannelService");
                intentA.putExtra("send_type", Message.ReqType.REQ);
                intentA.putExtra("appKey", appkey);
                intentA.putExtra("serviceId", accsRequest.serviceId);
                intentA.putExtra("data", accsRequest.data);
                intentA.putExtra("dataId", accsRequest.dataId);
                intentA.putExtra("configTag", this.a);
                if (!TextUtils.isEmpty(accsRequest.businessId)) {
                    intentA.putExtra("businessId", accsRequest.businessId);
                }
                if (!TextUtils.isEmpty(accsRequest.tag)) {
                    intentA.putExtra("extTag", accsRequest.tag);
                }
                String str = accsRequest.target;
                if (str != null) {
                    intentA.putExtra("target", str);
                }
                com.taobao.accs.a.a.a(context, intentA);
                return null;
            }
            ALog.e(b, "sendPushResponse input null", "context", context, "response", accsRequest, "extraInfo", extraInfo2);
            return null;
        } catch (Throwable th) {
            String str2 = b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendPushResponse dataid:");
            sb.append(accsRequest.dataId);
            ALog.e(str2, StringBuilderCache.release(sb), th, new Object[0]);
            return null;
        }
    }

    private void a(Context context, int i, String str, String str2) {
        int i2;
        Intent intent = new Intent("com.taobao.accs.intent.action.RECEIVE");
        intent.setPackage(context.getPackageName());
        intent.putExtra(MiPushCommandMessage.KEY_COMMAND, i);
        intent.putExtra("serviceId", str);
        intent.putExtra("dataId", str2);
        intent.putExtra("appKey", this.c.getAppkey());
        intent.putExtra("configTag", this.a);
        if (i == 2) {
            i2 = CameraPositionSearchWaitTime.DEFAULT;
        } else {
            i2 = 300;
        }
        intent.putExtra("errorCode", i2);
        e.a(context, intent);
    }

    @Override // com.taobao.accs.IACCSManager
    public String sendRequest(Context context, ACCSManager.AccsRequest accsRequest, String str, boolean z) {
        String packageName = str;
        try {
        } catch (Throwable th) {
            if (accsRequest != null) {
                ALog.e(b, "sendRequest", th, "dataId", accsRequest.dataId);
            }
        }
        if (accsRequest == null) {
            ALog.e(b, "sendRequest request null", new Object[0]);
            return null;
        }
        if (!UtilityImpl.isMainProcess(context)) {
            ALog.e(b, "sendRequest not in mainprocess", new Object[0]);
            return null;
        }
        if (TextUtils.isEmpty(this.c.getAppkey())) {
            ALog.e(b, "sendRequest appkey null", new Object[0]);
            return null;
        }
        this.c.start();
        if (packageName == null) {
            packageName = context.getPackageName();
        }
        this.c.send(Message.buildRequest(context, this.c.getHost(), this.a, "", packageName, "2|", accsRequest, z), true);
        return accsRequest.dataId;
    }

    private void a(Context context, Message message, int i, boolean z) {
        this.c.start();
        if (message == null) {
            ALog.e(b, "message is null", new Object[0]);
            this.c.onResult(Message.buildParameterError(context.getPackageName(), i), -2);
            return;
        }
        if (i != 1) {
            if (i == 2 && this.c.isAppUnbinded(message.getPackageName())) {
                String str = b;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(message.getPackageName());
                sb.append(" isAppUnbinded");
                ALog.i(str, StringBuilderCache.release(sb), new Object[0]);
                this.c.onResult(message, CameraPositionSearchWaitTime.DEFAULT);
                return;
            }
        } else {
            String packageName = message.getPackageName();
            if (this.c.isAppBinded(packageName) && !z) {
                ALog.i(b, "isAppBinded", "package", packageName);
                this.c.onResult(message, CameraPositionSearchWaitTime.DEFAULT);
                return;
            }
        }
        ALog.i(b, "sendControlMessage", MiPushCommandMessage.KEY_COMMAND, Integer.valueOf(i));
        this.c.send(message, true);
    }

    @Override // com.taobao.accs.IACCSManager
    public void bindApp(Context context, String str, String str2, String str3, IAgooAppReceiver iAgooAppReceiver) {
        boolean z;
        if (context == null) {
            return;
        }
        ALog.i(b, "bindApp", "appKey", str);
        Message messageBuildParameterError = Message.buildParameterError(context.getPackageName(), 1);
        if (TextUtils.isEmpty(str)) {
            this.c.onResult(messageBuildParameterError, -14);
            return;
        }
        this.c.setTTid(str3);
        this.c.setAppkey(str);
        UtilityImpl.b(context, str);
        if (iAgooAppReceiver != null) {
            GlobalClientInfo.getInstance(context).setAppReceiver(iAgooAppReceiver);
        }
        UtilityImpl.enableService(context);
        Intent intentA = a(context, 1);
        if (intentA == null) {
            return;
        }
        try {
            String str4 = GlobalClientInfo.getInstance(context).getPackageInfo().versionName;
            if (!UtilityImpl.a(context) && !UtilityImpl.a("ACCS_SDK", context) && !UtilityImpl.b("ACCS_SDK", context)) {
                z = false;
            } else {
                z = true;
                ALog.d(b, "bindApp", "need force bind");
                intentA.putExtra("fouce_bind", true);
            }
            intentA.putExtra("appKey", str);
            intentA.putExtra("ttid", str3);
            intentA.putExtra("appVersion", str4);
            if (TextUtils.isEmpty(str2)) {
                str2 = this.c.getAppSecret();
            }
            intentA.putExtra("app_sercet", str2);
            if (UtilityImpl.isMainProcess(context)) {
                a(context, Message.buildBindApp(this.c.getHost(), this.a, context, intentA), 1, z);
            } else {
                ALog.w(b, "bindApp only allow in main process", new Object[0]);
            }
            this.c.startChannelService();
        } catch (Throwable th) {
            ALog.e(b, "bindApp exception", th, new Object[0]);
        }
    }

    @Override // com.taobao.accs.IACCSManager
    public void sendBusinessAck(String str, String str2, String str3, short s, String str4, Map<Integer, String> map) {
        this.c.send(Message.buildPushAck(this.c.getHost(), this.a, str, str2, str3, true, s, str4, map), true);
    }
}
