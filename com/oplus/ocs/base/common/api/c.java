package com.oplus.ocs.base.common.api;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.oplus.ocs.base.common.CapabilityInfo;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;

/* loaded from: classes46.dex */
public class c extends com.oplus.ocs.base.common.a {
    public static volatile int a;
    public final String b;
    public BaseClient c;

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            com_oplus_ocs_base_common_api_c_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public static synchronized c a(BaseClient baseClient) {
        StringBuilder sb = new StringBuilder("base_client_");
        int i = a;
        a = i + 1;
        sb.append(i);
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2(sb.toString());
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        if (pthreadHandlerThreadV2.getLooper() != null) {
            c cVar = new c(pthreadHandlerThreadV2.getLooper(), baseClient);
            QmiHandler.setName2(cVar, "c_a");
            return cVar;
        }
        c cVar2 = new c(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), baseClient);
        QmiHandler.setName2(cVar2, "c_a");
        return cVar2;
    }

    public void com_oplus_ocs_base_common_api_c_fork_by_async_handleMessage(Message message) {
        int i = message.what;
        com.oplus.ocs.base.utils.a.a(this.b, "base client handler what ".concat(String.valueOf(i)));
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 5) {
                        BaseClient baseClient = this.c;
                        while (baseClient.d.size() > 0) {
                            com.oplus.ocs.base.utils.a.a(BaseClient.a, "handleQue");
                            baseClient.a(baseClient.d.poll());
                        }
                        com.oplus.ocs.base.utils.a.a(BaseClient.a, "task queue is end");
                        return;
                    }
                    return;
                }
                this.c.h.d();
                return;
            }
            BaseClient baseClient2 = this.c;
            int i2 = message.arg1;
            baseClient2.b = 4;
            baseClient2.disconnect();
            CapabilityInfo capabilityInfoB = BaseClient.b(i2);
            baseClient2.c = capabilityInfoB;
            i iVar = baseClient2.f;
            if (iVar != null) {
                iVar.a(capabilityInfoB);
            }
            com.oplus.ocs.base.utils.a.a(BaseClient.a, "connect failed , error code is ".concat(String.valueOf(i2)));
            baseClient2.a(i2);
            j jVar = baseClient2.e;
            if (jVar != null) {
                jVar.a();
                return;
            }
            return;
        }
        BaseClient baseClient3 = this.c;
        CapabilityInfo capabilityInfo = (CapabilityInfo) message.obj;
        String str = BaseClient.a;
        com.oplus.ocs.base.utils.a.b(str, "onAuthenticateSucceed");
        baseClient3.b = 1;
        baseClient3.c = capabilityInfo;
        i iVar2 = baseClient3.f;
        if (iVar2 != null) {
            iVar2.a(capabilityInfo);
        }
        com.oplus.ocs.base.utils.a.a(str, "handleAuthenticateSuccess");
        if (baseClient3.g == null) {
            baseClient3.a((Handler) null);
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 100;
        baseClient3.g.sendMessage(messageObtain);
        baseClient3.disconnect();
    }

    public c(Looper looper, BaseClient baseClient) {
        super(looper);
        this.b = "c";
        this.c = baseClient;
    }
}
