package javax.jmdns.impl.tasks.resolver;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Timer;
import javax.jmdns.impl.DNSOutgoing;
import javax.jmdns.impl.JmDNSImpl;
import javax.jmdns.impl.tasks.DNSTask;
import javax.jmdns.logger.JmdnsLogger;

/* loaded from: classes43.dex */
public abstract class DNSResolverTask extends DNSTask {
    public static final String TAG = "DNSResolverTask";
    public int _count;
    public CallbackRunnable _d_p;

    public abstract DNSOutgoing addAnswers(DNSOutgoing dNSOutgoing);

    public abstract DNSOutgoing addQuestions(DNSOutgoing dNSOutgoing);

    public abstract String description();

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        try {
            StackCarrier.replay(this);
            javax_jmdns_impl_tasks_resolver_DNSResolverTask_fork_by_async_run();
        } finally {
            StackCarrier.restore(this);
        }
    }

    @Override // javax.jmdns.impl.tasks.DNSTask
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(super.toString());
        sb.append(" count: ");
        sb.append(this._count);
        return StringBuilderCache.release(sb);
    }

    public void javax_jmdns_impl_tasks_resolver_DNSResolverTask_fork_by_async_run() {
        try {
            if (!getDns().isCanceling() && !getDns().isCanceled()) {
                int i = this._count;
                this._count = i + 1;
                if (i < 3) {
                    String str = TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(getName());
                    sb.append(".run() JmDNS ");
                    sb.append(description());
                    JmdnsLogger.debug(str, StringBuilderCache.release(sb));
                    DNSOutgoing dNSOutgoingAddQuestions = addQuestions(new DNSOutgoing(0));
                    if (getDns().isAnnounced()) {
                        dNSOutgoingAddQuestions = addAnswers(dNSOutgoingAddQuestions);
                    }
                    if (!dNSOutgoingAddQuestions.isEmpty()) {
                        getDns().send(dNSOutgoingAddQuestions);
                        return;
                    }
                    return;
                }
                cancel();
                return;
            }
            cancel();
        } catch (Throwable th) {
            String str2 = TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(getName());
            sb2.append(".run() exception ");
            JmdnsLogger.warn(str2, StringBuilderCache.release(sb2), th);
            getDns().recover();
        }
    }

    public DNSResolverTask(JmDNSImpl jmDNSImpl) {
        super(jmDNSImpl);
    }

    @Override // javax.jmdns.impl.tasks.DNSTask
    public void start(Timer timer) {
        if (!getDns().isCanceling() && !getDns().isCanceled()) {
            timer.schedule(this, 225L, 225L);
        }
    }
}
