package com.ss.android.messagebus;

import X.C435540Gvl;
import X.C435550Gvm;
import X.C435560Gvn;
import X.C435570Gvo;
import X.C435590Gvq;
import X.InterfaceC435500Gvh;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public final class BusProvider {
    public static final C435550Gvm sBUS;

    static {
        if (C435550Gvm.LJFF == null) {
            synchronized (C435550Gvm.class) {
                if (C435550Gvm.LJFF == null) {
                    C435550Gvm.LJFF = new C435550Gvm();
                }
            }
        }
        sBUS = C435550Gvm.LJFF;
    }

    public static void register(Object obj) {
        try {
            C435550Gvm c435550Gvm = sBUS;
            if (obj == null) {
                c435550Gvm.getClass();
            } else {
                synchronized (c435550Gvm) {
                    c435550Gvm.LJ.LIZ(obj);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.messagebus.BusProvider", "reg", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void unregister(Object obj) {
        try {
            C435550Gvm c435550Gvm = sBUS;
            if (obj == null) {
                c435550Gvm.getClass();
            } else {
                synchronized (c435550Gvm) {
                    c435550Gvm.LJ.LIZIZ(obj);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.messagebus.BusProvider", "unr1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, java.util.LinkedList, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.List] */
    public static void post(Object obj) {
        ?? linkedList;
        InterfaceC435500Gvh interfaceC435500Gvh;
        C435550Gvm c435550Gvm = sBUS;
        if (obj == null) {
            c435550Gvm.getClass();
            return;
        }
        c435550Gvm.LIZJ.get().offer(new C435570Gvo(obj.getClass(), "default_tag"));
        C435540Gvl c435540Gvl = c435550Gvm.LIZLLL;
        Queue<C435570Gvo> queue = c435540Gvl.LJFF.LIZJ.get();
        while (queue.size() > 0) {
            C435570Gvo c435570GvoPoll = queue.poll();
            if (((ConcurrentHashMap) c435540Gvl.LIZLLL).containsKey(c435570GvoPoll)) {
                linkedList = (List) ((ConcurrentHashMap) c435540Gvl.LIZLLL).get(c435570GvoPoll);
                if (linkedList == 0) {
                }
            } else {
                c435540Gvl.LJ.getClass();
                linkedList = new LinkedList();
                for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                    linkedList.add(new C435570Gvo(superclass, c435570GvoPoll.LIZIZ));
                    C435560Gvn.LIZ(superclass, c435570GvoPoll.LIZIZ, linkedList);
                }
                ((ConcurrentHashMap) c435540Gvl.LIZLLL).put(c435570GvoPoll, linkedList);
            }
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                List<C435590Gvq> list = (List) ((ConcurrentHashMap) c435540Gvl.LJFF.LIZ).get(it.next());
                if (list != null) {
                    for (C435590Gvq c435590Gvq : list) {
                        ThreadMode threadMode = c435590Gvq.LIZJ;
                        if (threadMode == ThreadMode.ASYNC) {
                            interfaceC435500Gvh = c435540Gvl.LIZJ;
                        } else if (threadMode == ThreadMode.CURRENT) {
                            interfaceC435500Gvh = c435540Gvl.LIZIZ;
                        } else {
                            interfaceC435500Gvh = c435540Gvl.LIZ;
                        }
                        interfaceC435500Gvh.LIZ(c435590Gvq, obj);
                    }
                }
            }
        }
    }
}
