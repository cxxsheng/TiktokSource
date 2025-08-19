package org.android.agoo.control;

import android.content.Context;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.android.agoo.message.MessageService;

/* loaded from: classes3.dex */
public class g implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ BaseIntentService a;

    @Override // java.lang.Runnable
    public void run() {
        try {
            com.taobao.accs.client.a.b.incrementAndGet();
            this.a.notifyManager = new NotifManager();
            BaseIntentService baseIntentService = this.a;
            baseIntentService.notifyManager.init(baseIntentService.getApplicationContext());
            this.a.messageService = new MessageService();
            BaseIntentService baseIntentService2 = this.a;
            baseIntentService2.messageService.a(baseIntentService2.getApplicationContext());
            this.a.agooFactory = new AgooFactory();
            BaseIntentService baseIntentService3 = this.a;
            AgooFactory agooFactory = baseIntentService3.agooFactory;
            Context applicationContext = baseIntentService3.getApplicationContext();
            BaseIntentService baseIntentService4 = this.a;
            agooFactory.init(applicationContext, baseIntentService4.notifyManager, baseIntentService4.messageService);
        } catch (Throwable unused) {
        }
    }

    public g(BaseIntentService baseIntentService) {
        this.a = baseIntentService;
    }
}
