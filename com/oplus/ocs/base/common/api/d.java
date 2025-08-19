package com.oplus.ocs.base.common.api;

import android.os.Looper;
import android.os.Message;
import com.oplus.ocs.base.common.ConnectionResult;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;

/* loaded from: classes46.dex */
public class d extends com.oplus.ocs.base.common.a {
    public OnConnectionSucceedListener a;
    public OnConnectionFailedListener b;
    public final String c;
    public c d;

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            com_oplus_ocs_base_common_api_d_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public void com_oplus_ocs_base_common_api_d_fork_by_async_handleMessage(Message message) {
        int i = message.what;
        com.oplus.ocs.base.utils.a.a(this.c, "business handler what ".concat(String.valueOf(i)));
        if (i != 100) {
            if (i == 101) {
                int i2 = message.arg1;
                OnConnectionFailedListener onConnectionFailedListener = this.b;
                if (onConnectionFailedListener != null) {
                    onConnectionFailedListener.onConnectionFailed(new ConnectionResult(i2));
                    return;
                }
                Message messageObtain = Message.obtain();
                messageObtain.what = 5;
                this.d.sendMessage(messageObtain);
                return;
            }
            return;
        }
        OnConnectionSucceedListener onConnectionSucceedListener = this.a;
        if (onConnectionSucceedListener != null) {
            onConnectionSucceedListener.onConnectionSucceed();
        }
        Message messageObtain2 = Message.obtain();
        messageObtain2.what = 5;
        this.d.sendMessage(messageObtain2);
    }

    public d(Looper looper, c cVar) {
        super(looper);
        this.c = "d";
        this.d = cVar;
    }
}
