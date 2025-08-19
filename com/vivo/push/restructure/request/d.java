package com.vivo.push.restructure.request;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.vivo.push.i;
import com.vivo.push.util.t;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;

/* loaded from: classes43.dex */
public final class d {
    public Map<Integer, b> a;
    public Integer b;
    public HandlerThread c;
    public Handler d;

    public static class a {
        public static d a = new d(0);
    }

    public static d a() {
        return a.a;
    }

    public d() {
        this.a = new ConcurrentHashMap();
        this.b = null;
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("request_timer_task——thread");
        this.c = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        e eVar = new e(this, this.c.getLooper());
        QmiHandler.setName2(eVar, "d_<init>_d");
        this.d = eVar;
    }

    private synchronized Integer b() {
        Integer numValueOf;
        if (this.b == null) {
            this.b = 0;
        }
        if (this.b.intValue() < 0 || this.b.intValue() >= Integer.MAX_VALUE) {
            this.b = 0;
        }
        numValueOf = Integer.valueOf(this.b.intValue() + 1);
        this.b = numValueOf;
        return new Integer(numValueOf.intValue());
    }

    public /* synthetic */ d(byte b) {
        this();
    }

    public final void a(com.vivo.push.restructure.a.a aVar) {
        com.vivo.push.restructure.request.a.a aVarH;
        int iB;
        if (aVar != null && aVar.g() && (iB = (aVarH = aVar.h()).b()) > 0) {
            QmiHandler.removeMessages2(this.d, iB);
            b bVarRemove = this.a.remove(Integer.valueOf(iB));
            if (bVarRemove != null && bVarRemove.b() != null && bVarRemove.a() != null) {
                if (aVarH.c() == 0) {
                    try {
                        bVarRemove.b().a((c) bVarRemove.a().a(new com.vivo.push.restructure.request.a.a.a(aVar.i())));
                        return;
                    } catch (JSONException e) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        bVarRemove.b().a(8003);
                        return;
                    }
                }
                bVarRemove.b().a(aVarH.c());
            }
        }
    }

    public static int a(Intent intent) {
        Context contextB = com.vivo.push.restructure.a.a().b();
        if (contextB == null) {
            return 8002;
        }
        i iVarA = i.a(contextB, "com.vivo.vms.aidlservice");
        if (iVarA.a() && !"com.vivo.pushservice".equals(contextB.getPackageName())) {
            if (iVarA.a(intent.getExtras())) {
                return 0;
            }
            t.b("RequestManager", "send command error by aidl");
            t.c(contextB, "send command error by aidl");
        }
        String strK = com.vivo.push.restructure.a.a().e().k();
        if (TextUtils.isEmpty(strK)) {
            return 8001;
        }
        Intent intent2 = new Intent("com.vivo.pushservice.action.METHOD");
        intent2.setPackage(strK);
        intent2.setClassName(strK, "com.vivo.push.sdk.service.PushService");
        try {
            com.vivo.push.a.a.a(contextB, intent2);
            return 0;
        } catch (Exception e) {
            t.a("RequestManager", "CommandBridge startService exception: ", e);
            return 0;
        }
    }

    public final void a(b bVar) {
        Integer numB = b();
        int iA = a(bVar.a().a(numB.intValue()));
        if (iA == 0) {
            if (bVar.c() > 0 && bVar.b() != null) {
                this.a.put(numB, bVar);
                this.d.sendEmptyMessageDelayed(numB.intValue(), bVar.c());
                return;
            }
            return;
        }
        if (bVar.b() != null) {
            bVar.b().a(iA);
        }
    }
}
