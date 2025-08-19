package com.bytedance.pangle.a;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pangle.d.e;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes3.dex */
public final class a {
    public final CountDownLatch a;
    public Throwable b;

    /* renamed from: com.bytedance.pangle.a.a$a, reason: collision with other inner class name */
    public interface InterfaceC0111a {
        void a();
    }

    public a(InterfaceC0111a[] interfaceC0111aArr) {
        this.a = new CountDownLatch(interfaceC0111aArr.length);
        for (final InterfaceC0111a interfaceC0111a : interfaceC0111aArr) {
            e.a(new Runnable() { // from class: com.bytedance.pangle.a.a.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        interfaceC0111a.a();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.pan24.a.a$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        a.this.b = th;
                    }
                    a.this.a.countDown();
                }
            });
        }
    }

    public static void a(InterfaceC0111a... interfaceC0111aArr) throws Throwable {
        a aVar = new a(interfaceC0111aArr);
        try {
            aVar.a.await();
            Throwable th = aVar.b;
            if (th == null) {
            } else {
                throw th;
            }
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.a.a", "a", "java/lang/InterruptedException", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }
}
