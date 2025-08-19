package com.huawei.hms.aaid.init;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.huawei.hms.aaid.HmsInstanceId;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.opendevice.l;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.Util;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.PushMessageHelper;

/* loaded from: classes3.dex */
public class a implements Runnable {
    public CallbackRunnable _d_p;
    public Context a;

    @Override // java.lang.Runnable
    public void run() {
        try {
            int internalCode = ErrorEnum.SUCCESS.getInternalCode();
            String token = null;
            try {
                token = HmsInstanceId.getInstance(this.a).getToken(Util.getAppId(this.a), null);
                HMSLog.i("AutoInit", "Push init succeed");
                if (TextUtils.isEmpty(token)) {
                    return;
                }
            } catch (ApiException e) {
                internalCode = e.getStatusCode();
                HMSLog.e("AutoInit", "new Push init failed");
            }
            try {
                Bundle bundle = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(this.a.getPackageManager(), this.a.getPackageName(), 128).metaData;
                if (bundle != null && bundle.getString("com.huawei.hms.client.service.name:push") != null) {
                    Intent intent = new Intent("com.huawei.push.action.MESSAGING_EVENT");
                    intent.setPackage(this.a.getPackageName());
                    Bundle bundle2 = new Bundle();
                    bundle2.putString(PushMessageHelper.MESSAGE_TYPE, "new_token");
                    bundle2.putString("device_token", token);
                    bundle2.putInt("error", internalCode);
                    if (!new l().a(this.a, bundle2, intent)) {
                        HMSLog.e("AutoInit", "start service failed");
                        return;
                    }
                    return;
                }
                HMSLog.i("AutoInit", "push kit sdk not exists");
            } catch (PackageManager.NameNotFoundException unused) {
                HMSLog.i("AutoInit", "push kit sdk not exists");
            }
        } catch (Exception e2) {
            HMSLog.e("AutoInit", "Push init failed", e2);
        }
    }

    public a(Context context) {
        this.a = context;
    }
}
