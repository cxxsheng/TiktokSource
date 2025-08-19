package com.taobao.agoo;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.IACCSManager;
import com.taobao.accs.IAgooAppReceiver;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.agoo.a.b;
import org.android.agoo.common.Config;

/* loaded from: classes3.dex */
public class a implements IAgooAppReceiver {
    public final /* synthetic */ Context a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ IRegister c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ IACCSManager f;

    @Override // com.taobao.accs.IAgooAppReceiver
    public String getAppkey() {
        return this.d;
    }

    @Override // com.taobao.accs.IAgooAppReceiver
    public void onBindApp(int i, String str) {
        try {
            ALog.i("TaobaoRegister", "onBindApp", "errorCode", Integer.valueOf(i));
            if (i == 200) {
                if (TaobaoRegister.mRequestListener == null) {
                    TaobaoRegister.mRequestListener = new b(this.a);
                }
                GlobalClientInfo.getInstance(this.b).registerListener("AgooDeviceCmd", TaobaoRegister.mRequestListener);
                if (b.b.b(this.a.getPackageName()) && !UtilityImpl.b("ACCS_SDK_CHANNEL", this.b)) {
                    TaobaoRegister.isRegisterSuccess = true;
                    ALog.i("TaobaoRegister", "agoo already Registered return ", new Object[0]);
                    IRegister iRegister = this.c;
                    if (iRegister != null) {
                        iRegister.onSuccess(Config.f(this.a));
                        return;
                    }
                    return;
                }
                byte[] bArrA = com.taobao.agoo.a.a.b.a(this.a, this.d, this.e);
                if (bArrA == null) {
                    IRegister iRegister2 = this.c;
                    if (iRegister2 != null) {
                        iRegister2.onFailure("503.1", "req data null");
                        return;
                    }
                    return;
                }
                String strSendRequest = this.f.sendRequest(this.a, new ACCSManager.AccsRequest("AgooDeviceCmd", bArrA, null));
                if (TextUtils.isEmpty(strSendRequest)) {
                    IRegister iRegister3 = this.c;
                    if (iRegister3 != null) {
                        iRegister3.onFailure("503.1", "accs channel disabled!");
                        return;
                    }
                    return;
                }
                IRegister iRegister4 = this.c;
                if (iRegister4 != null) {
                    TaobaoRegister.mRequestListener.a.put(strSendRequest, iRegister4);
                    return;
                }
                return;
            }
            IRegister iRegister5 = this.c;
            if (iRegister5 != null) {
                iRegister5.onFailure(String.valueOf(i), "accs bindapp error!");
            }
        } catch (Throwable th) {
            ALog.e("TaobaoRegister", "register onBindApp", th, new Object[0]);
        }
    }

    public a(Context context, Context context2, IRegister iRegister, String str, String str2, IACCSManager iACCSManager) {
        this.a = context;
        this.b = context2;
        this.c = iRegister;
        this.d = str;
        this.e = str2;
        this.f = iACCSManager;
    }
}
