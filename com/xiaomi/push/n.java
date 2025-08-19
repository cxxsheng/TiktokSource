package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes52.dex */
public class n {
    public static volatile n a;

    /* renamed from: a, reason: collision with other field name */
    public Context f944a;

    /* renamed from: a, reason: collision with other field name */
    public Handler f945a;

    /* renamed from: a, reason: collision with other field name */
    public Map<String, Map<String, String>> f946a;

    public n(Context context) {
        this.f944a = context;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "n_<init>_a");
        this.f945a = transmitHandler;
        this.f946a = new HashMap();
    }

    public static n a(Context context) {
        if (a == null) {
            synchronized (n.class) {
                if (a == null) {
                    a = new n(context);
                }
            }
        }
        return a;
    }

    private synchronized String a(String str, String str2) {
        if (this.f946a != null && !TextUtils.isEmpty(str)) {
            if (!TextUtils.isEmpty(str2)) {
                try {
                    Map<String, String> map = this.f946a.get(str);
                    if (map != null) {
                        return map.get(str2);
                    }
                    return "";
                } catch (Throwable unused) {
                    return "";
                }
            }
        }
        return "";
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized void m1711a(final String str, final String str2, final String str3) {
        b(str, str2, str3);
        this.f945a.post(new Runnable() { // from class: com.xiaomi.push.n.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(n.this.f944a, str, 4).edit();
                editorEdit.putString(str2, str3);
                editorEdit.commit();
            }
        });
    }

    private synchronized void b(String str, String str2, String str3) {
        if (this.f946a == null) {
            this.f946a = new HashMap();
        }
        Map<String, String> map = this.f946a.get(str);
        if (map == null) {
            map = new HashMap<>();
        }
        map.put(str2, str3);
        this.f946a.put(str, map);
    }

    public synchronized String a(String str, String str2, String str3) {
        String strA = a(str, str2);
        if (!TextUtils.isEmpty(strA)) {
            return strA;
        }
        return KevaSpAopHook.getSharedPreferences(this.f944a, str, 4).getString(str2, str3);
    }
}
