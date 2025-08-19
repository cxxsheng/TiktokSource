package javax.jmdns.impl.tasks.state;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.jmdns.ServiceInfo;
import javax.jmdns.impl.DNSOutgoing;
import javax.jmdns.impl.DNSStatefulObject;
import javax.jmdns.impl.JmDNSImpl;
import javax.jmdns.impl.ServiceInfoImpl;
import javax.jmdns.impl.constants.DNSConstants;
import javax.jmdns.impl.constants.DNSState;
import javax.jmdns.impl.tasks.DNSTask;
import javax.jmdns.logger.JmdnsLogger;

/* loaded from: classes43.dex */
public abstract class DNSStateTask extends DNSTask {
    public static final String TAG = "DNSStateTask";
    public static int _defaultTTL = DNSConstants.DNS_TTL;
    public CallbackRunnable _d_p;
    public DNSState _taskState;
    public final int _ttl;

    public abstract void advanceTask();

    public abstract DNSOutgoing buildOutgoingForDNS(DNSOutgoing dNSOutgoing);

    public abstract DNSOutgoing buildOutgoingForInfo(ServiceInfoImpl serviceInfoImpl, DNSOutgoing dNSOutgoing);

    public abstract boolean checkRunCondition();

    public abstract DNSOutgoing createOugoing();

    public abstract String getTaskDescription();

    public abstract void recoverTask(Throwable th);

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        try {
            StackCarrier.replay(this);
            javax_jmdns_impl_tasks_state_DNSStateTask_fork_by_async_run();
        } finally {
            StackCarrier.restore(this);
        }
    }

    public static int defaultTTL() {
        return _defaultTTL;
    }

    public int getTTL() {
        return this._ttl;
    }

    public DNSState getTaskState() {
        return this._taskState;
    }

    public void removeAssociation() {
        synchronized (getDns()) {
            getDns().removeAssociationWithTask(this);
        }
        Iterator<ServiceInfo> it = getDns().getServices().values().iterator();
        while (it.hasNext()) {
            ((ServiceInfoImpl) it.next()).removeAssociationWithTask(this);
        }
    }

    public void javax_jmdns_impl_tasks_state_DNSStateTask_fork_by_async_run() {
        DNSOutgoing dNSOutgoingCreateOugoing = createOugoing();
        try {
        } catch (Throwable th) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getName());
            sb.append(".run() exception ");
            JmdnsLogger.warn(str, StringBuilderCache.release(sb), th);
            recoverTask(th);
        }
        if (!checkRunCondition()) {
            cancel();
            return;
        }
        ArrayList arrayList = new ArrayList();
        synchronized (getDns()) {
            if (getDns().isAssociatedWithTask(this, getTaskState())) {
                String str2 = TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(getName());
                sb2.append(".run() JmDNS ");
                sb2.append(getTaskDescription());
                sb2.append(" ");
                sb2.append(getDns().getName());
                JmdnsLogger.debug(str2, StringBuilderCache.release(sb2));
                arrayList.add(getDns());
                dNSOutgoingCreateOugoing = buildOutgoingForDNS(dNSOutgoingCreateOugoing);
            }
        }
        Iterator<ServiceInfo> it = getDns().getServices().values().iterator();
        while (it.hasNext()) {
            ServiceInfoImpl serviceInfoImpl = (ServiceInfoImpl) it.next();
            synchronized (serviceInfoImpl) {
                if (serviceInfoImpl.isAssociatedWithTask(this, getTaskState())) {
                    String str3 = TAG;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(getName());
                    sb3.append(".run() JmDNS ");
                    sb3.append(getTaskDescription());
                    sb3.append(" ");
                    sb3.append(serviceInfoImpl.getQualifiedName());
                    JmdnsLogger.debug(str3, StringBuilderCache.release(sb3));
                    arrayList.add(serviceInfoImpl);
                    dNSOutgoingCreateOugoing = buildOutgoingForInfo(serviceInfoImpl, dNSOutgoingCreateOugoing);
                }
            }
        }
        if (!dNSOutgoingCreateOugoing.isEmpty()) {
            String str4 = TAG;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(getName());
            sb4.append(".run() JmDNS ");
            sb4.append(getTaskDescription());
            sb4.append(" #");
            sb4.append(getTaskState());
            JmdnsLogger.debug(str4, StringBuilderCache.release(sb4));
            getDns().send(dNSOutgoingCreateOugoing);
            advanceObjectsState(arrayList);
            advanceTask();
            return;
        }
        advanceObjectsState(arrayList);
        cancel();
    }

    public static void setDefaultTTL(int i) {
        _defaultTTL = i;
    }

    public void setTaskState(DNSState dNSState) {
        this._taskState = dNSState;
    }

    public void advanceObjectsState(List<DNSStatefulObject> list) {
        if (list != null) {
            for (DNSStatefulObject dNSStatefulObject : list) {
                synchronized (dNSStatefulObject) {
                    dNSStatefulObject.advanceState(this);
                }
            }
        }
    }

    public void associate(DNSState dNSState) {
        synchronized (getDns()) {
            getDns().associateWithTask(this, dNSState);
        }
        Iterator<ServiceInfo> it = getDns().getServices().values().iterator();
        while (it.hasNext()) {
            ((ServiceInfoImpl) it.next()).associateWithTask(this, dNSState);
        }
    }

    public DNSStateTask(JmDNSImpl jmDNSImpl, int i) {
        super(jmDNSImpl);
        this._ttl = i;
    }
}
