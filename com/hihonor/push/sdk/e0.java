package com.hihonor.push.sdk;

import android.os.Handler;
import android.os.Message;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;

/* loaded from: classes3.dex */
public class e0 implements Handler.Callback {
    public final /* synthetic */ f0 a;

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return com_hihonor_push_sdk_e0_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public e0(f0 f0Var) {
        this.a = f0Var;
    }

    public boolean com_hihonor_push_sdk_e0_fork_by_async_handleMessage(Message message) {
        if (message != null && message.what == 1001) {
            this.a.a(8002003);
            return true;
        }
        return false;
    }
}
