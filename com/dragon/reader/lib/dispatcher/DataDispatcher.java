package com.dragon.reader.lib.dispatcher;

import X.C2216451BiC;
import X.InterfaceC1354440lF1;
import X.InterfaceC2216421Bi9;
import android.graphics.Rect;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Vector;

/* loaded from: classes43.dex */
public class DataDispatcher<DATA> implements InterfaceC2216421Bi9<DATA> {
    public final Handler a;
    public final InterfaceC1354440lF1<DATA> b;
    public final Vector<IReceiver<DATA>> c;

    public DataDispatcher() {
        throw null;
    }

    @Override // com.dragon.reader.lib.interfaces.IObjectDestroy
    public void onDestroy() {
        this.c.clear();
    }

    public synchronized void unregister(IReceiver iReceiver) {
        if (iReceiver == null) {
            return;
        }
        this.c.remove(iReceiver);
    }

    public DataDispatcher(boolean z) {
        TransmitHandler transmitHandler;
        if (z) {
            TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler2, "DataDispatcher_<init>");
            transmitHandler = transmitHandler2;
        } else {
            transmitHandler = null;
        }
        this(transmitHandler, null);
    }

    public synchronized void register(IReceiver<DATA> iReceiver) {
        if (iReceiver == null) {
            return;
        }
        if (!this.c.contains(iReceiver)) {
            this.c.add(iReceiver);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC2216421Bi9
    public synchronized void dispatch(final DATA data) {
        InterfaceC1354440lF1<DATA> interfaceC1354440lF1 = this.b;
        if (interfaceC1354440lF1 != null) {
            C2216451BiC c2216451BiC = (C2216451BiC) interfaceC1354440lF1;
            Rect rect = (Rect) data;
            if (rect == null || rect.height() == c2216451BiC.LIZ.layoutMetricsCache.getContent().height()) {
                return;
            }
        }
        IReceiver[] iReceiverArr = (IReceiver[]) this.c.toArray(new IReceiver[0]);
        if (iReceiverArr.length == 0) {
            return;
        }
        Handler handler = this.a;
        for (final IReceiver iReceiver : iReceiverArr) {
            if (handler == null) {
                iReceiver.onReceive(data);
            } else {
                handler.post(new Runnable() { // from class: X.1BiD
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        iReceiver.onReceive(data);
                    }
                });
            }
        }
    }

    public DataDispatcher(TransmitHandler transmitHandler, C2216451BiC c2216451BiC) {
        this.c = new Vector<>();
        this.a = transmitHandler;
        this.b = c2216451BiC;
    }
}
