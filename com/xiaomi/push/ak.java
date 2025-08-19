package com.xiaomi.push;

import android.content.Context;
import com.GlobalProxyLancet;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public class ak implements ah {
    public Context a;

    /* renamed from: a, reason: collision with other field name */
    public Class<?> f215a;

    /* renamed from: a, reason: collision with other field name */
    public Object f216a;

    /* renamed from: a, reason: collision with other field name */
    public Method f217a;
    public Method b;
    public Method c;
    public Method d;

    @Override // com.xiaomi.push.ah
    /* renamed from: a */
    public String mo1210a() {
        return a(this.a, this.b);
    }

    @Override // com.xiaomi.push.ah
    /* renamed from: a */
    public boolean mo1211a() {
        if (this.f215a != null && this.f216a != null) {
            return true;
        }
        return false;
    }

    public ak(Context context) {
        this.a = context;
        a(context);
    }

    private void a(Context context) {
        try {
            Class<?> clsA = q.a(context, "com.android.id.impl.IdProviderImpl");
            this.f215a = clsA;
            this.f216a = clsA.newInstance();
            this.b = this.f215a.getMethod("getOAID", Context.class);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a("miui load class error", e);
        }
    }

    private String a(Context context, Method method) {
        Object obj = this.f216a;
        if (obj != null && method != null) {
            try {
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{context});
                if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke != null) {
                    return (String) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                }
                return null;
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.a("miui invoke error", e);
                return null;
            }
        }
        return null;
    }
}
