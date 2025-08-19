package javax.jmdns.impl.tasks;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Timer;
import javax.jmdns.impl.DNSIncoming;
import javax.jmdns.impl.DNSOutgoing;
import javax.jmdns.impl.DNSQuestion;
import javax.jmdns.impl.DNSRecord;
import javax.jmdns.impl.JmDNSImpl;
import javax.jmdns.impl.constants.DNSConstants;
import javax.jmdns.logger.JmdnsLogger;

/* loaded from: classes43.dex */
public class Responder extends DNSTask {
    public static final String TAG = "Responder";
    public final InetAddress _addr;
    public CallbackRunnable _d_p;
    public final DNSIncoming _in;
    public final int _port;
    public final boolean _unicast;

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        try {
            StackCarrier.replay(this);
            javax_jmdns_impl_tasks_Responder_fork_by_async_run();
        } finally {
            StackCarrier.restore(this);
        }
    }

    @Override // javax.jmdns.impl.tasks.DNSTask
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(super.toString());
        sb.append(" incomming: ");
        sb.append(this._in);
        return StringBuilderCache.release(sb);
    }

    @Override // javax.jmdns.impl.tasks.DNSTask
    public String getName() {
        String name;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Responder(");
        if (getDns() != null) {
            name = getDns().getName();
        } else {
            name = "";
        }
        sb.append(name);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public void javax_jmdns_impl_tasks_Responder_fork_by_async_run() throws IOException {
        boolean z;
        getDns().respondToQuery(this._in);
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        if (getDns().isAnnounced()) {
            try {
                for (DNSQuestion dNSQuestion : this._in.getQuestions()) {
                    String str = TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(getName());
                    sb.append(".run() JmDNS responding to: ");
                    sb.append(dNSQuestion);
                    JmdnsLogger.debug(str, StringBuilderCache.release(sb));
                    if (this._unicast) {
                        hashSet.add(dNSQuestion);
                    }
                    dNSQuestion.addAnswers(getDns(), hashSet2);
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                for (DNSRecord dNSRecord : this._in.getAnswers()) {
                    if (dNSRecord.isStale(jCurrentTimeMillis)) {
                        hashSet2.remove(dNSRecord);
                        String str2 = TAG;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(getName());
                        sb2.append(" - JmDNS Responder Known Answer Removed");
                        JmdnsLogger.debug(str2, StringBuilderCache.release(sb2));
                    }
                }
                if (!hashSet2.isEmpty()) {
                    String str3 = TAG;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(getName());
                    sb3.append(".run() JmDNS responding");
                    JmdnsLogger.debug(str3, StringBuilderCache.release(sb3));
                    if (!this._unicast) {
                        z = true;
                    } else {
                        z = false;
                    }
                    DNSOutgoing dNSOutgoing = new DNSOutgoing(33792, z, this._in.getSenderUDPPayload());
                    if (this._unicast) {
                        dNSOutgoing.setDestination(new InetSocketAddress(this._addr, this._port));
                    }
                    dNSOutgoing.setId(this._in.getId());
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        DNSQuestion dNSQuestion2 = (DNSQuestion) it.next();
                        if (dNSQuestion2 != null) {
                            dNSOutgoing = addQuestion(dNSOutgoing, dNSQuestion2);
                        }
                    }
                    Iterator it2 = hashSet2.iterator();
                    while (it2.hasNext()) {
                        DNSRecord dNSRecord2 = (DNSRecord) it2.next();
                        if (dNSRecord2 != null) {
                            dNSOutgoing = addAnswer(dNSOutgoing, this._in, dNSRecord2);
                        }
                    }
                    if (!dNSOutgoing.isEmpty()) {
                        getDns().send(dNSOutgoing);
                    }
                }
            } catch (Throwable th) {
                String str4 = TAG;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(getName());
                sb4.append("run() exception ");
                JmdnsLogger.warn(str4, StringBuilderCache.release(sb4), th);
                getDns().close();
            }
        }
    }

    @Override // javax.jmdns.impl.tasks.DNSTask
    public void start(Timer timer) {
        int iNextInt;
        boolean zIAmTheOnlyOne = true;
        for (DNSQuestion dNSQuestion : this._in.getQuestions()) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getName());
            sb.append(".start() question=");
            sb.append(dNSQuestion);
            JmdnsLogger.verbose(str, StringBuilderCache.release(sb));
            zIAmTheOnlyOne = dNSQuestion.iAmTheOnlyOne(getDns());
            if (!zIAmTheOnlyOne) {
                break;
            }
        }
        int i = 0;
        if (zIAmTheOnlyOne && !this._in.isTruncated()) {
            iNextInt = 0;
        } else {
            iNextInt = (JmDNSImpl.getRandom().nextInt(96) + 20) - this._in.elapseSinceArrival();
            if (iNextInt >= 0) {
            }
            String str2 = TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(getName());
            sb2.append(".start() Responder chosen delay=");
            sb2.append(i);
            JmdnsLogger.verbose(str2, StringBuilderCache.release(sb2));
            if (getDns().isCanceling() && !getDns().isCanceled()) {
                timer.schedule(this, i);
                return;
            }
        }
        i = iNextInt;
        String str22 = TAG;
        StringBuilder sb22 = StringBuilderCache.get();
        sb22.append(getName());
        sb22.append(".start() Responder chosen delay=");
        sb22.append(i);
        JmdnsLogger.verbose(str22, StringBuilderCache.release(sb22));
        if (getDns().isCanceling()) {
        }
    }

    public Responder(JmDNSImpl jmDNSImpl, DNSIncoming dNSIncoming, InetAddress inetAddress, int i) {
        boolean z;
        super(jmDNSImpl);
        this._in = dNSIncoming;
        this._addr = inetAddress;
        this._port = i;
        if (i != DNSConstants.MDNS_PORT) {
            z = true;
        } else {
            z = false;
        }
        this._unicast = z;
    }
}
