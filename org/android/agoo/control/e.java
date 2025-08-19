package org.android.agoo.control;

import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.utl.ALog;

/* loaded from: classes3.dex */
public class e extends TransmitHandler {
    public final /* synthetic */ BaseIntentService a;

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            org_android_agoo_control_e_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public void org_android_agoo_control_e_fork_by_async_handleMessage(Message message) {
        if (message != null) {
            try {
                ALog.i("BaseIntentService", "handleMessage on receive msg", "msg", message.toString());
                Intent intent = (Intent) message.getData().getParcelable("intent");
                if (intent != null) {
                    ALog.i("BaseIntentService", "handleMessage get intent success", "intent", intent.toString());
                    ThreadPoolExecutorFactory.execute(new f(this, intent));
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(BaseIntentService baseIntentService, Looper looper) {
        super(looper);
        this.a = baseIntentService;
    }
}
