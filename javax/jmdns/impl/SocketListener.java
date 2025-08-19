package javax.jmdns.impl;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.IOException;
import java.net.DatagramPacket;
import javax.jmdns.impl.constants.DNSConstants;
import javax.jmdns.logger.JmdnsLogger;

/* loaded from: classes43.dex */
public class SocketListener extends TransmitThread {
    public static final String TAG = "SocketListener";
    public CallbackRunnable _d_p;
    public final JmDNSImpl _jmDNSImpl;

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            StackCarrier.replay((IContextGetter) this);
            javax_jmdns_impl_SocketListener_fork_by_async_run();
        } finally {
            StackCarrier.restore((IContextGetter) this);
        }
    }

    public JmDNSImpl getDns() {
        return this._jmDNSImpl;
    }

    private void sleepThread() throws InterruptedException {
        long j = this._jmDNSImpl._threadSleepDurationMs;
        if (j > 0) {
            try {
                Thread.sleep(j);
            } catch (InterruptedException e) {
                String str = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(getName());
                sb.append(".run() interrupted ");
                JmdnsLogger.warn(str, StringBuilderCache.release(sb), e);
                ThreadMethodProxy.currentThread().interrupt();
            }
        }
    }

    public void javax_jmdns_impl_SocketListener_fork_by_async_run() throws InterruptedException, IOException {
        try {
            DatagramPacket datagramPacket = new DatagramPacket(new byte[8972], 8972);
            while (!this._jmDNSImpl.isCanceling() && !this._jmDNSImpl.isCanceled()) {
                sleepThread();
                datagramPacket.setLength(8972);
                this._jmDNSImpl.getSocket().receive(datagramPacket);
                if (this._jmDNSImpl.isCanceling() || this._jmDNSImpl.isCanceled() || this._jmDNSImpl.isClosing() || this._jmDNSImpl.isClosed()) {
                    break;
                }
                try {
                    if (!this._jmDNSImpl.getLocalHost().shouldIgnorePacket(datagramPacket)) {
                        DNSIncoming dNSIncoming = new DNSIncoming(datagramPacket);
                        if (dNSIncoming.isValidResponseCode()) {
                            String str = TAG;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(getName());
                            sb.append(".run() JmDNS in:");
                            sb.append(dNSIncoming.print(true));
                            JmdnsLogger.verbose(str, StringBuilderCache.release(sb));
                            if (dNSIncoming.isQuery()) {
                                int port = datagramPacket.getPort();
                                int i = DNSConstants.MDNS_PORT;
                                if (port != i) {
                                    this._jmDNSImpl.handleQuery(dNSIncoming, datagramPacket.getAddress(), datagramPacket.getPort());
                                }
                                JmDNSImpl jmDNSImpl = this._jmDNSImpl;
                                jmDNSImpl.handleQuery(dNSIncoming, jmDNSImpl.getGroup(), i);
                            } else {
                                this._jmDNSImpl.handleResponse(dNSIncoming);
                            }
                        } else {
                            String str2 = TAG;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(getName());
                            sb2.append(".run() JmDNS in message with error code: ");
                            sb2.append(dNSIncoming.print(true));
                            JmdnsLogger.debug(str2, StringBuilderCache.release(sb2));
                        }
                    }
                } catch (IOException e) {
                    String str3 = TAG;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(getName());
                    sb3.append(".run() exception ");
                    JmdnsLogger.warn(str3, StringBuilderCache.release(sb3), e);
                }
            }
        } catch (IOException e2) {
            if (!this._jmDNSImpl.isCanceling() && !this._jmDNSImpl.isCanceled() && !this._jmDNSImpl.isClosing() && !this._jmDNSImpl.isClosed()) {
                String str4 = TAG;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(getName());
                sb4.append(".run() exception ");
                JmdnsLogger.warn(str4, StringBuilderCache.release(sb4), e2);
                this._jmDNSImpl.recover();
            }
        }
        String str5 = TAG;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(getName());
        sb5.append(".run() exiting.");
        JmdnsLogger.verbose(str5, StringBuilderCache.release(sb5));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SocketListener(JmDNSImpl jmDNSImpl) {
        String name;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SocketListener(");
        if (jmDNSImpl != null) {
            name = jmDNSImpl.getName();
        } else {
            name = "";
        }
        sb.append(name);
        sb.append(")");
        super(StringBuilderCache.release(sb));
        setDaemon(true);
        this._jmDNSImpl = jmDNSImpl;
    }
}
