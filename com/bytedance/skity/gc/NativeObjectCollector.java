package com.bytedance.skity.gc;

import X.C1280140jJB;
import X.InterfaceC1280150jJC;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class NativeObjectCollector implements Runnable {
    public static final NativeObjectCollector INSTANCE;
    public static final ReferenceQueue<InterfaceC1280150jJC> referenceQueue;
    public static final List<C1280140jJB> weakReferences;
    public CallbackRunnable _d_p;

    private final native void nativeCollectObject(long j);

    static {
        NativeObjectCollector nativeObjectCollector = new NativeObjectCollector();
        INSTANCE = nativeObjectCollector;
        referenceQueue = new ReferenceQueue<>();
        weakReferences = new ArrayList();
        TransmitThread transmitThread = new TransmitThread(nativeObjectCollector);
        transmitThread.setDaemon(true);
        ThreadMethodProxy.start(transmitThread);
    }

    @Override // java.lang.Runnable
    public void run() throws InterruptedException {
        ArrayList arrayList;
        while (true) {
            referenceQueue.remove();
            synchronized (this) {
                List<C1280140jJB> list = weakReferences;
                arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((C1280140jJB) obj).get() == null) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    weakReferences.remove((C1280140jJB) it.next());
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                INSTANCE.nativeCollectObject(((C1280140jJB) it2.next()).LIZ);
            }
        }
    }

    public final void registerNativeObject(InterfaceC1280150jJC obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        synchronized (this) {
            weakReferences.add(new C1280140jJB(obj, referenceQueue, obj.getNativePtr()));
        }
    }
}
