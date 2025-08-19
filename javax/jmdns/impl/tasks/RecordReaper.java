package javax.jmdns.impl.tasks;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Timer;
import javax.jmdns.impl.JmDNSImpl;
import javax.jmdns.logger.JmdnsLogger;

/* loaded from: classes43.dex */
public class RecordReaper extends DNSTask {
    public static final String TAG = "RecordReaper";
    public CallbackRunnable _d_p;

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        try {
            StackCarrier.replay(this);
            javax_jmdns_impl_tasks_RecordReaper_fork_by_async_run();
        } finally {
            StackCarrier.restore(this);
        }
    }

    @Override // javax.jmdns.impl.tasks.DNSTask
    public String getName() {
        String name;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecordReaper(");
        if (getDns() != null) {
            name = getDns().getName();
        } else {
            name = "";
        }
        sb.append(name);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public void javax_jmdns_impl_tasks_RecordReaper_fork_by_async_run() {
        if (!getDns().isCanceling() && !getDns().isCanceled()) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getName());
            sb.append(".run() JmDNS reaping cache");
            JmdnsLogger.verbose(str, StringBuilderCache.release(sb));
            getDns().cleanCache();
        }
    }

    public RecordReaper(JmDNSImpl jmDNSImpl) {
        super(jmDNSImpl);
    }

    @Override // javax.jmdns.impl.tasks.DNSTask
    public void start(Timer timer) {
        if (!getDns().isCanceling() && !getDns().isCanceled()) {
            timer.schedule(this, ImSdkSlowDbOpCostLimitSettings.DEFAULT, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        }
    }
}
