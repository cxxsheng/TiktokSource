package org.android.spdy;

import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import org.android.spdy.ProtectedPointer;

/* loaded from: classes3.dex */
public class ProtectedPointerTest {

    public static class Data {
        public int i;

        public void destroy() {
            System.out.println("destroy");
            this.i = 1;
        }

        public void work() {
            System.out.println("work");
            if (this.i == 1) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_exit(-1);
            }
        }
    }

    public static void test_sequece(ProtectedPointer protectedPointer) {
        protectedPointer.release();
    }

    public static void main(String[] strArr) {
        ProtectedPointer protectedPointer = new ProtectedPointer(new Data());
        protectedPointer.setHow2close(new ProtectedPointer.ProtectedPointerOnClose() { // from class: org.android.spdy.ProtectedPointerTest.3
            @Override // org.android.spdy.ProtectedPointer.ProtectedPointerOnClose
            public void close(Object obj) {
                ((Data) obj).destroy();
            }
        });
        test_close_with_work(protectedPointer);
    }

    public static void test_close_anywhere1(ProtectedPointer protectedPointer) {
        if (protectedPointer.enter()) {
            Data data = (Data) protectedPointer.getData();
            protectedPointer.release();
            data.work();
            protectedPointer.exit();
        }
    }

    public static void test_close_with_work(final ProtectedPointer protectedPointer) {
        TransmitThread transmitThread = new TransmitThread(new Runnable() { // from class: org.android.spdy.ProtectedPointerTest.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                int i = 0;
                do {
                    if (protectedPointer.enter()) {
                        ((Data) protectedPointer.getData()).work();
                        protectedPointer.exit();
                    } else {
                        System.out.println("the data has been destroy");
                    }
                    i++;
                } while (i < 1000);
            }
        });
        new TransmitThread(new Runnable() { // from class: org.android.spdy.ProtectedPointerTest.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                protectedPointer.release();
            }
        }).run();
        transmitThread.run();
    }
}
