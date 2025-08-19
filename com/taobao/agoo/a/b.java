package com.taobao.agoo.a;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.accs.base.AccsDataListener;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.accs.utl.f;
import com.taobao.agoo.ICallback;
import com.taobao.agoo.IRegister;
import com.taobao.agoo.TaobaoRegister;
import com.xiaomi.mipush.sdk.MiPushClient;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import java.util.Map;
import org.android.agoo.common.Config;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class b implements AccsDataListener {
    public static a b;
    public Map<String, ICallback> a = new HashMap();

    @Override // com.taobao.accs.base.AccsDataListener
    public void onData(String str, String str2, byte[] bArr, TaoBaseService.ExtraInfo extraInfo) {
    }

    @Override // com.taobao.accs.base.AccsDataListener
    public void onSendData(String str, String str2, int i, TaoBaseService.ExtraInfo extraInfo) {
    }

    public b(Context context) {
        if (b == null) {
            b = new a(context.getApplicationContext());
        }
    }

    @Override // com.taobao.accs.base.AccsDataListener
    public void onResponse(String str, String str2, int i, byte[] bArr, TaoBaseService.ExtraInfo extraInfo) {
        boolean zEquals;
        try {
            if ("AgooDeviceCmd".equals(str)) {
                ICallback iCallback = this.a.get(str2);
                if (i == 200) {
                    String str3 = new String(bArr, "utf-8");
                    ALog.i("RequestListener", "RequestListener onResponse", "dataId", str2, "listener", iCallback, "json", str3);
                    JSONObject jSONObject = new JSONObject(str3);
                    String strA = f.a(jSONObject, MiPushCommandMessage.KEY_RESULT_CODE, null);
                    String strA2 = f.a(jSONObject, "cmd", null);
                    if (!"success".equals(strA)) {
                        if (iCallback != null) {
                            iCallback.onFailure(String.valueOf(strA), "agoo server error");
                        }
                        if (zEquals) {
                            return;
                        } else {
                            return;
                        }
                    }
                    if (MiPushClient.COMMAND_REGISTER.equals(strA2)) {
                        String strA3 = f.a(jSONObject, "deviceId", null);
                        if (TextUtils.isEmpty(strA3)) {
                            if (iCallback != null) {
                                iCallback.onFailure("", "agoo server error deviceid null");
                            }
                        } else {
                            TaobaoRegister.setIsRegisterSuccess(true);
                            Config.b(GlobalClientInfo.getContext(), strA3);
                            b.a(GlobalClientInfo.getContext().getPackageName());
                            if (iCallback instanceof IRegister) {
                                UtilityImpl.c("Agoo_AppStore", GlobalClientInfo.getContext());
                                ((IRegister) iCallback).onSuccess(strA3);
                            }
                        }
                        if ("AgooDeviceCmd".equals(str)) {
                            this.a.remove(str2);
                            return;
                        }
                        return;
                    }
                    if (("enablePush".equals(strA2) || "disablePush".equals(strA2)) && iCallback != null) {
                        iCallback.onSuccess();
                    }
                } else if (iCallback != null) {
                    iCallback.onFailure(String.valueOf(i), "accs channel error");
                }
            }
            if (!"AgooDeviceCmd".equals(str)) {
                return;
            }
        } catch (Throwable th) {
            try {
                ALog.e("RequestListener", "onResponse", th, new Object[0]);
                if (!"AgooDeviceCmd".equals(str)) {
                    return;
                }
            } finally {
                if ("AgooDeviceCmd".equals(str)) {
                    this.a.remove(str2);
                }
            }
        }
        this.a.remove(str2);
    }
}
