package com.ss.ttvideoengine.utils;

import X.C0IOC;
import android.os.Looper;
import android.os.Message;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public class WeakHandler extends TransmitHandler {
    public final WeakReference<C0IOC> r;

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            C0IOC c0ioc = this.r.get();
            if (c0ioc != null) {
                c0ioc.handleMessage(message);
            }
        } finally {
            StackCarrier.restore();
        }
    }

    public WeakHandler(Looper looper, C0IOC c0ioc) {
        super(looper);
        this.r = new WeakReference<>(c0ioc);
    }
}
