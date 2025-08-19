package com.bytedance.platform.godzilla.anr.sp;

import X.C0IHR;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public class LinkedListProxyForWorks<E> extends LinkedList<E> {
    public static final Object LOCK = new Object();
    public LinkedList<Runnable> mRealList;

    @Override // java.util.LinkedList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            Handler handler = C0IHR.LIZ;
            if (handler != null && !QmiHandler.hasMessages2(handler, 1)) {
                final Message messageObtain = Message.obtain(C0IHR.LIZ);
                messageObtain.what = 1;
                TransmitHandler transmitHandler = new TransmitHandler();
                QmiHandler.setName2(transmitHandler, "QueuedWorkProxyAboveOrEqualsAndroid0_reSendMessageToQueueWork");
                transmitHandler.post(new Runnable() { // from class: X.0IHV
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        messageObtain.sendToTarget();
                    }
                });
                return;
            }
            return;
        }
        synchronized (LOCK) {
            this.mRealList.clear();
        }
    }

    @Override // java.util.LinkedList
    public Object clone() {
        LinkedList linkedList;
        super.clone();
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            return new LinkedList();
        }
        synchronized (LOCK) {
            linkedList = new LinkedList(this.mRealList);
        }
        return linkedList;
    }

    public LinkedListProxyForWorks(LinkedList<Runnable> linkedList) {
        this.mRealList = linkedList;
    }

    @Override // java.util.LinkedList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque, java.util.Queue
    public boolean add(E e) {
        boolean zAdd;
        synchronized (LOCK) {
            zAdd = this.mRealList.add((Runnable) e);
        }
        return zAdd;
    }
}
