package com.taobao.accs.net;

import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.data.Message;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.f;
import java.util.UUID;

/* loaded from: classes3.dex */
public class l implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ k a;

    @Override // java.lang.Runnable
    public void run() {
        ALog.d(this.a.c(), "sendAccsHeartbeatMessage", new Object[0]);
        try {
            f.a aVar = new f.a();
            aVar.a("dataType", "pingreq");
            aVar.a("timeInterval", Long.valueOf(this.a.o));
            ACCSManager.AccsRequest accsRequest = new ACCSManager.AccsRequest(null, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(aVar.a()).getBytes("utf-8"), UUID.randomUUID().toString());
            accsRequest.setTarget("accs-iot");
            accsRequest.setTargetServiceName("sal");
            k kVar = this.a;
            this.a.a(Message.buildRequest(kVar.d, kVar.g(), this.a.c(), this.a.i.getStoreId(), this.a.d.getPackageName(), "4|", accsRequest, true), true);
        } catch (Exception e) {
            ALog.e(this.a.c(), "send accs heartbeat message", e, new Object[0]);
        }
    }

    public l(k kVar) {
        this.a = kVar;
    }
}
