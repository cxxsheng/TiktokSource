package org.bouncycastle.crypto.prng;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* loaded from: classes41.dex */
public class ThreadedSeedGenerator {

    public class SeedGenerator implements Runnable {
        public CallbackRunnable _d_p;
        public volatile int counter;
        public volatile boolean stop;

        public SeedGenerator() {
        }

        public byte[] generateSeed(int i, boolean z) throws InterruptedException {
            TransmitThread transmitThread = new TransmitThread(this);
            byte[] bArr = new byte[i];
            this.counter = 0;
            this.stop = false;
            ThreadMethodProxy.start(transmitThread);
            if (!z) {
                i *= 8;
            }
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                while (this.counter == i2) {
                    try {
                        Thread.sleep(1L);
                    } catch (InterruptedException unused) {
                    }
                }
                i2 = this.counter;
                if (z) {
                    bArr[i3] = (byte) (i2 & 255);
                } else {
                    int i4 = i3 / 8;
                    bArr[i4] = (byte) ((bArr[i4] << 1) | (i2 & 1));
                }
            }
            this.stop = true;
            return bArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            while (!this.stop) {
                this.counter++;
            }
        }
    }

    public byte[] generateSeed(int i, boolean z) {
        return new SeedGenerator().generateSeed(i, z);
    }
}
