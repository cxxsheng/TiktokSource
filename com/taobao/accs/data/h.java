package com.taobao.accs.data;

import android.content.Intent;
import android.os.Looper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.taobao.accs.utl.ALog;

/* loaded from: classes3.dex */
public class h extends TransmitHandler {
    public final /* synthetic */ MsgDistributeService a;

    @Override // android.os.Handler
    public void handleMessage(android.os.Message message) {
        try {
            StackCarrier.replay(message);
            com_taobao_accs_data_h_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public void com_taobao_accs_data_h_fork_by_async_handleMessage(android.os.Message message) {
        if (message != null) {
            try {
                ALog.i("MsgDistributeService", "handleMessage on receive msg", "msg", message.toString());
                Intent intent = (Intent) message.getData().getParcelable("intent");
                if (intent != null) {
                    ALog.i("MsgDistributeService", "handleMessage get intent success", "intent", intent.toString());
                    this.a.onStartCommand(intent, 0, 0);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(MsgDistributeService msgDistributeService, Looper looper) {
        super(looper);
        this.a = msgDistributeService;
    }
}
