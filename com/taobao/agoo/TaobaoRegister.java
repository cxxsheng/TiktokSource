package com.taobao.agoo;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.IACCSManager;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.agoo.a.a.c;
import com.taobao.agoo.a.b;
import com.xiaomi.mipush.sdk.MiPushClient;
import org.android.agoo.common.Config;

/* loaded from: classes3.dex */
public final class TaobaoRegister {
    public static boolean isRegisterSuccess;
    public static b mRequestListener;

    public static boolean isRegisterSuccess() {
        return isRegisterSuccess;
    }

    public TaobaoRegister() {
        throw new UnsupportedOperationException();
    }

    public static void setAgooMsgReceiveService(String str) {
        com.taobao.accs.client.a.a = str;
    }

    public static void setIsRegisterSuccess(boolean z) {
        isRegisterSuccess = z;
    }

    public static void bindAgoo(Context context, ICallback iCallback) {
        sendSwitch(context, iCallback, true);
    }

    public static void unbindAgoo(Context context, ICallback iCallback) {
        sendSwitch(context, iCallback, false);
    }

    public static synchronized void sendSwitch(Context context, ICallback iCallback, boolean z) {
        String strF;
        String strA;
        String strG;
        try {
            strF = Config.f(context);
            strA = Config.a(context);
            strG = UtilityImpl.g(context);
        } catch (Throwable th) {
            ALog.e("TaobaoRegister", "sendSwitch", th, new Object[0]);
        }
        if (!TextUtils.isEmpty(strA) && context != null && (!TextUtils.isEmpty(strF) || !TextUtils.isEmpty(strG))) {
            IACCSManager accsInstance = ACCSManager.getAccsInstance(context, Config.a());
            if (mRequestListener == null) {
                mRequestListener = new b(context.getApplicationContext());
            }
            GlobalClientInfo.getInstance(context).registerListener("AgooDeviceCmd", mRequestListener);
            String strSendRequest = accsInstance.sendRequest(context, new ACCSManager.AccsRequest("AgooDeviceCmd", c.a(strA, strF, strG, z), null));
            if (TextUtils.isEmpty(strSendRequest)) {
                if (iCallback != null) {
                    iCallback.onFailure("503.2", "accs channel disabled!");
                }
            } else if (iCallback != null) {
                mRequestListener.a.put(strSendRequest, iCallback);
            }
            return;
        }
        if (iCallback != null) {
            iCallback.onFailure("503.3", "input params null!!");
        }
        ALog.e("TaobaoRegister", "sendSwitch param null", "appkey", strA, "deviceId", strF, "context", context, "enablePush", Boolean.valueOf(z));
    }

    public static synchronized void register(Context context, String str, String str2, String str3, String str4, IRegister iRegister) {
        if (context != null) {
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                ALog.i("TaobaoRegister", MiPushClient.COMMAND_REGISTER, "appKey", str2, "configTag", str);
                Context applicationContext = context.getApplicationContext();
                Config.a = str;
                Config.setAgooAppKey(context, str2);
                Config.a(context, str3);
                if (AccsClientConfig.getConfigByTag(str) == null) {
                    AccsClientConfig.Builder builder = new AccsClientConfig.Builder();
                    builder.setAppKey(str2);
                    builder.setAppSecret(str3);
                    builder.setTag(str);
                    builder.build();
                }
                IACCSManager accsInstance = ACCSManager.getAccsInstance(context, str);
                accsInstance.bindApp(applicationContext, str2, str3, str4, new a(applicationContext, context, iRegister, str2, str4, accsInstance));
                return;
            }
        }
        ALog.e("TaobaoRegister", "register params null", "appkey", str2, "configTag", str);
    }
}
