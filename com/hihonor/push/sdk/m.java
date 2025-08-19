package com.hihonor.push.sdk;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.hihonor.push.framework.aidl.entity.PushTokenResult;
import com.hihonor.push.sdk.common.data.ApiException;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public class m implements Callable<String> {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ s b;

    @Override // java.util.concurrent.Callable
    public String call() throws ApiException {
        this.b.b.getClass();
        try {
            e1 e1Var = new e1("up_msg_request_push_token", null);
            e1Var.e = b.a();
            String pushToken = ((PushTokenResult) b.a(z.c.a(e1Var))).getPushToken();
            if (this.a) {
                s sVar = this.b;
                sVar.getClass();
                if (!TextUtils.isEmpty(pushToken)) {
                    Bundle bundle = new Bundle();
                    bundle.putString("event_type", "down_msg_receive_token");
                    bundle.putString("push_token", pushToken);
                    g0 g0Var = new g0();
                    Context context = sVar.a;
                    try {
                        Intent intent = new Intent();
                        intent.setPackage(context.getPackageName());
                        intent.setAction("com.hihonor.push.action.MESSAGING_EVENT");
                        Context applicationContext = context.getApplicationContext();
                        g0Var.c = applicationContext;
                        g0Var.b = bundle;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(applicationContext, intent, g0Var, 1);
                        return pushToken;
                    } catch (Exception e) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("bind service failed.");
                        sb.append(e.getMessage());
                        StringBuilderCache.release(sb);
                    }
                }
            }
            return pushToken;
        } catch (Exception e2) {
            throw b.a(e2);
        }
    }

    public m(s sVar, boolean z) {
        this.b = sVar;
        this.a = z;
    }
}
