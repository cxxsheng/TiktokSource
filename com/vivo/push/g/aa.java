package com.vivo.push.g;

import O.O;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.vivo.push.model.NotifyArriveCallbackByUser;
import com.vivo.push.sdk.PushMessageCallback;
import java.security.PublicKey;
import java.util.HashMap;

/* loaded from: classes43.dex */
public abstract class aa extends com.vivo.push.s {
    public CallbackRunnable _d_p;
    public PushMessageCallback b;
    public int c;

    public final int c() {
        return this.c;
    }

    public final int b() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 24) {
            NotificationManager notificationManager = (NotificationManager) this.a.getSystemService("notification");
            if (notificationManager != null && !notificationManager.areNotificationsEnabled()) {
                return 2104;
            }
            if (i >= 26 && notificationManager != null) {
                try {
                    NotificationChannel notificationChannel = notificationManager.getNotificationChannel("vivo_push_channel");
                    if (notificationChannel != null) {
                        if (notificationChannel.getImportance() == 0) {
                            return 2121;
                        }
                        return 0;
                    }
                    return 0;
                } catch (Exception unused) {
                    com.vivo.push.util.t.b("OnVerifyCallBackCommand", "判断通知通道出现系统错误");
                    return 0;
                }
            }
            return 0;
        }
        return 0;
    }

    public aa(com.vivo.push.v vVar) {
        super(vVar);
    }

    public final void a(int i) {
        this.c = i;
    }

    public final void a(PushMessageCallback pushMessageCallback) {
        this.b = pushMessageCallback;
    }

    public final int a(NotifyArriveCallbackByUser notifyArriveCallbackByUser) {
        if (notifyArriveCallbackByUser == null) {
            com.vivo.push.util.t.b("OnVerifyCallBackCommand", O.C("pkg name : ", this.a.getPackageName(), " 应用到达回调返回值为空，不做处理"));
            com.vivo.push.util.t.b(this.a, "应用到达回调返回值异常，导致通知无法展示，如需打开请在onNotificationMessageArrived中返回正确的对象");
            return 2163;
        }
        if (notifyArriveCallbackByUser.isIntercept()) {
            com.vivo.push.util.t.b("OnVerifyCallBackCommand", O.C("pkg name : ", this.a.getPackageName(), " 应用主动拦截通知"));
            com.vivo.push.util.t.b(this.a, "应用主动拦截通知，导致通知无法展示，如需打开请在onNotificationMessageArrived中返回false");
            return 2120;
        }
        return 0;
    }

    public final HashMap<String, String> a(long j) {
        HashMap<String, String> map = new HashMap<>();
        map.put("messageID", String.valueOf(j));
        String strA = com.vivo.push.restructure.a.a().e().a();
        if (!TextUtils.isEmpty(strA)) {
            map.put("remoteAppId", strA);
        }
        Context context = this.a;
        map.put("clientsdkver", String.valueOf(com.vivo.push.util.ag.c(context, context.getPackageName())));
        return map;
    }

    public final boolean a(PublicKey publicKey, String str, String str2) {
        if (!com.vivo.push.m.a().d()) {
            com.vivo.push.util.t.d("OnVerifyCallBackCommand", "vertify is not support , vertify is ignore");
            return true;
        }
        if (publicKey == null) {
            com.vivo.push.util.t.d("OnVerifyCallBackCommand", "vertify key is null");
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            com.vivo.push.util.t.d("OnVerifyCallBackCommand", "contentTag is null");
            return false;
        }
        if (!TextUtils.isEmpty(str2)) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str.hashCode());
                sb.append(" = ");
                sb.append(str2);
                com.vivo.push.util.t.d("OnVerifyCallBackCommand", StringBuilderCache.release(sb));
                if (com.vivo.push.util.aa.a(str.getBytes("UTF-8"), publicKey, Base64.decode(str2, 2))) {
                    com.vivo.push.util.t.d("OnVerifyCallBackCommand", "vertify id is success");
                    return true;
                }
                com.vivo.push.util.t.d("OnVerifyCallBackCommand", "vertify fail srcDigest is ".concat(str));
                com.vivo.push.util.t.c(this.a, "vertify fail srcDigest is ".concat(str));
                return false;
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                com.vivo.push.util.t.d("OnVerifyCallBackCommand", "vertify exception");
                return false;
            }
        }
        com.vivo.push.util.t.d("OnVerifyCallBackCommand", "vertify id is null");
        return false;
    }
}
