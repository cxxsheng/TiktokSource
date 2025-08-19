package javax.jmdns.impl;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.IOException;
import java.io.PrintStream;
import java.io.Serializable;
import java.net.DatagramPacket;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketException;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.locks.ReentrantLock;
import javax.jmdns.JmDNS;
import javax.jmdns.ServiceEvent;
import javax.jmdns.ServiceInfo;
import javax.jmdns.ServiceListener;
import javax.jmdns.ServiceTypeListener;
import javax.jmdns.impl.DNSRecord;
import javax.jmdns.impl.DNSTaskStarter;
import javax.jmdns.impl.ListenerStatus;
import javax.jmdns.impl.NameRegister;
import javax.jmdns.impl.constants.DNSConstants;
import javax.jmdns.impl.constants.DNSRecordClass;
import javax.jmdns.impl.constants.DNSRecordType;
import javax.jmdns.impl.constants.DNSState;
import javax.jmdns.impl.tasks.DNSTask;
import javax.jmdns.impl.util.NamedThreadFactory;
import javax.jmdns.logger.JmdnsLogger;

/* loaded from: classes43.dex */
public class JmDNSImpl extends JmDNS implements DNSStatefulObject, DNSTaskStarter {
    public static final String TAG = "JmDNSImpl";
    public static final Random _random = new Random();
    public final DNSCache _cache;
    public volatile JmDNS.Delegate _delegate;
    public final ExecutorService _executor;
    public volatile InetAddress _group;
    public Thread _incomingListener;
    public final ReentrantLock _ioLock;
    public long _lastThrottleIncrement;
    public final List<DNSListener> _listeners;
    public HostInfo _localHost;
    public final String _name;
    public DNSIncoming _plannedAnswer;
    public final Object _recoverLock;
    public final ConcurrentMap<String, ServiceCollector> _serviceCollectors;
    public final ConcurrentMap<String, List<ListenerStatus.ServiceListenerStatus>> _serviceListeners;
    public final ConcurrentMap<String, ServiceTypeEntry> _serviceTypes;
    public final ConcurrentMap<String, ServiceInfo> _services;
    public Thread _shutdown;
    public volatile MulticastSocket _socket;
    public final long _threadSleepDurationMs;
    public int _throttle;
    public final Set<ListenerStatus.ServiceTypeListenerStatus> _typeListeners;

    public enum Operation {
        Remove,
        Update,
        Add,
        RegisterServiceType,
        Noop
    }

    /* loaded from: classes39.dex */
    public static class ServiceTypeEntry extends AbstractMap<String, String> implements Cloneable {
        public final Set<Map.Entry<String, String>> _entrySet = new HashSet();
        public final String _type;

        /* loaded from: classes3.dex */
        public static class SubTypeEntry implements Map.Entry<String, String>, Serializable, Cloneable {
            public static final long serialVersionUID = 9188503522395855322L;
            public final String _key;
            public final String _value;

            /* renamed from: clone, reason: collision with other method in class */
            public SubTypeEntry m1855clone() {
                return this;
            }

            @Override // java.util.Map.Entry
            public String getKey() {
                return this._key;
            }

            @Override // java.util.Map.Entry
            public String getValue() {
                return this._value;
            }

            public /* bridge */ /* synthetic */ Object clone() {
                m1855clone();
                return this;
            }

            @Override // java.util.Map.Entry
            public int hashCode() {
                int iHashCode;
                String str = this._key;
                int iHashCode2 = 0;
                if (str == null) {
                    iHashCode = 0;
                } else {
                    iHashCode = str.hashCode();
                }
                String str2 = this._value;
                if (str2 != null) {
                    iHashCode2 = str2.hashCode();
                }
                return iHashCode ^ iHashCode2;
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this._key);
                sb.append("=");
                sb.append(this._value);
                return StringBuilderCache.release(sb);
            }

            @Override // java.util.Map.Entry
            public String setValue(String str) {
                throw new UnsupportedOperationException();
            }

            public SubTypeEntry(String str) {
                str = str == null ? "" : str;
                this._value = str;
                this._key = str.toLowerCase(Locale.getDefault());
            }

            @Override // java.util.Map.Entry
            public boolean equals(Object obj) {
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (!getKey().equals(entry.getKey()) || !getValue().equals(entry.getValue())) {
                    return false;
                }
                return true;
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<String, String>> entrySet() {
            return this._entrySet;
        }

        public String getType() {
            return this._type;
        }

        public Iterator<String> iterator() {
            return keySet().iterator();
        }

        @Override // java.util.AbstractMap
        public ServiceTypeEntry clone() {
            ServiceTypeEntry serviceTypeEntry = new ServiceTypeEntry(getType());
            Iterator<Map.Entry<String, String>> it = entrySet().iterator();
            while (it.hasNext()) {
                serviceTypeEntry.add(it.next().getValue());
            }
            return serviceTypeEntry;
        }

        @Override // java.util.AbstractMap
        public String toString() {
            StringBuilder sb = new StringBuilder(CameraPositionSearchWaitTime.DEFAULT);
            if (isEmpty()) {
                sb.append("empty");
            } else {
                Iterator<String> it = values().iterator();
                while (it.hasNext()) {
                    sb.append(it.next());
                    sb.append(", ");
                }
                sb.setLength(sb.length() - 2);
            }
            return sb.toString();
        }

        public ServiceTypeEntry(String str) {
            this._type = str;
        }

        public boolean add(String str) {
            if (str != null && !contains(str)) {
                this._entrySet.add(new SubTypeEntry(str));
                return true;
            }
            return false;
        }

        public boolean contains(String str) {
            if (str != null && containsKey(str.toLowerCase(Locale.getDefault()))) {
                return true;
            }
            return false;
        }
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public JmDNSImpl getDns() {
        return this;
    }

    public static Random getRandom() {
        return _random;
    }

    public DNSCache getCache() {
        return this._cache;
    }

    @Override // javax.jmdns.JmDNS
    public JmDNS.Delegate getDelegate() {
        return this._delegate;
    }

    public InetAddress getGroup() {
        return this._group;
    }

    public long getLastThrottleIncrement() {
        return this._lastThrottleIncrement;
    }

    public HostInfo getLocalHost() {
        return this._localHost;
    }

    @Override // javax.jmdns.JmDNS
    public String getName() {
        return this._name;
    }

    public DNSIncoming getPlannedAnswer() {
        return this._plannedAnswer;
    }

    public Map<String, ServiceTypeEntry> getServiceTypes() {
        return this._serviceTypes;
    }

    public Map<String, ServiceInfo> getServices() {
        return this._services;
    }

    public MulticastSocket getSocket() {
        return this._socket;
    }

    public int getThrottle() {
        return this._throttle;
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean cancelState() {
        return this._localHost.cancelState();
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean closeState() {
        return this._localHost.closeState();
    }

    @Override // javax.jmdns.JmDNS
    public String getHostName() {
        return this._localHost.getName();
    }

    @Override // javax.jmdns.JmDNS
    public InetAddress getInetAddress() {
        return this._localHost.getInetAddress();
    }

    @Override // javax.jmdns.JmDNS
    public InetAddress getInterface() {
        return this._socket.getInterface();
    }

    public void ioLock() {
        this._ioLock.lock();
    }

    public void ioUnlock() {
        this._ioLock.unlock();
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean isAnnounced() {
        return this._localHost.isAnnounced();
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean isAnnouncing() {
        return this._localHost.isAnnouncing();
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean isCanceled() {
        return this._localHost.isCanceled();
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean isCanceling() {
        return this._localHost.isCanceling();
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean isClosed() {
        return this._localHost.isClosed();
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean isClosing() {
        return this._localHost.isClosing();
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean isProbing() {
        return this._localHost.isProbing();
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean recoverState() {
        return this._localHost.recoverState();
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean revertState() {
        return this._localHost.revertState();
    }

    @Override // javax.jmdns.impl.DNSTaskStarter
    public void cancelStateTimer() {
        DNSTaskStarter.Factory factory = DNSTaskStarter.Factory.getInstance();
        getDns();
        factory.getStarter(this).cancelStateTimer();
    }

    @Override // javax.jmdns.impl.DNSTaskStarter
    public void cancelTimer() {
        DNSTaskStarter.Factory factory = DNSTaskStarter.Factory.getInstance();
        getDns();
        factory.getStarter(this).cancelTimer();
    }

    @Override // javax.jmdns.JmDNS
    public void printServices() {
        System.err.println(toString());
    }

    @Override // javax.jmdns.impl.DNSTaskStarter
    public void purgeStateTimer() {
        DNSTaskStarter.Factory factory = DNSTaskStarter.Factory.getInstance();
        getDns();
        factory.getStarter(this).purgeStateTimer();
    }

    @Override // javax.jmdns.impl.DNSTaskStarter
    public void purgeTimer() {
        DNSTaskStarter.Factory factory = DNSTaskStarter.Factory.getInstance();
        getDns();
        factory.getStarter(this).purgeTimer();
    }

    @Override // javax.jmdns.impl.DNSTaskStarter
    public void startAnnouncer() {
        DNSTaskStarter.Factory factory = DNSTaskStarter.Factory.getInstance();
        getDns();
        factory.getStarter(this).startAnnouncer();
    }

    @Override // javax.jmdns.impl.DNSTaskStarter
    public void startCanceler() {
        DNSTaskStarter.Factory factory = DNSTaskStarter.Factory.getInstance();
        getDns();
        factory.getStarter(this).startCanceler();
    }

    @Override // javax.jmdns.impl.DNSTaskStarter
    public void startProber() {
        DNSTaskStarter.Factory factory = DNSTaskStarter.Factory.getInstance();
        getDns();
        factory.getStarter(this).startProber();
    }

    @Override // javax.jmdns.impl.DNSTaskStarter
    public void startReaper() {
        DNSTaskStarter.Factory factory = DNSTaskStarter.Factory.getInstance();
        getDns();
        factory.getStarter(this).startReaper();
    }

    @Override // javax.jmdns.impl.DNSTaskStarter
    public void startRenewer() {
        DNSTaskStarter.Factory factory = DNSTaskStarter.Factory.getInstance();
        getDns();
        factory.getStarter(this).startRenewer();
    }

    @Override // javax.jmdns.impl.DNSTaskStarter
    public void startTypeResolver() {
        DNSTaskStarter.Factory factory = DNSTaskStarter.Factory.getInstance();
        getDns();
        factory.getStarter(this).startTypeResolver();
    }

    /* renamed from: javax.jmdns.impl.JmDNSImpl$7, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass7 {
        public static final /* synthetic */ int[] $SwitchMap$javax$jmdns$impl$JmDNSImpl$Operation;

        static {
            int[] iArr = new int[Operation.values().length];
            $SwitchMap$javax$jmdns$impl$JmDNSImpl$Operation = iArr;
            try {
                iArr[Operation.Add.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$javax$jmdns$impl$JmDNSImpl$Operation[Operation.Remove.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* loaded from: classes14.dex */
    public class Shutdown implements Runnable {
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            try {
                JmDNSImpl jmDNSImpl = JmDNSImpl.this;
                jmDNSImpl._shutdown = null;
                jmDNSImpl.close();
            } catch (Throwable th) {
                PrintStream printStream = System.err;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Error while shuting down. ");
                sb.append(th);
                printStream.println(StringBuilderCache.release(sb));
            }
        }

        public Shutdown() {
        }
    }

    private void disposeServiceCollectors() {
        JmdnsLogger.debug(TAG, "disposeServiceCollectors()");
        for (Map.Entry<String, ServiceCollector> entry : this._serviceCollectors.entrySet()) {
            ServiceCollector value = entry.getValue();
            if (value != null) {
                String key = entry.getKey();
                removeServiceListener(key, value);
                this._serviceCollectors.remove(key, value);
            }
        }
    }

    private void closeMulticastSocket() throws IOException {
        JmdnsLogger.debug(TAG, "closeMulticastSocket()");
        if (this._socket != null) {
            try {
                try {
                    this._socket.leaveGroup(this._group);
                } catch (SocketException unused) {
                }
                this._socket.close();
                while (true) {
                    Thread thread = this._incomingListener;
                    if (thread == null || !ThreadMethodProxy.isAlive(thread)) {
                        break;
                    }
                    synchronized (this) {
                        try {
                            Thread thread2 = this._incomingListener;
                            if (thread2 != null && ThreadMethodProxy.isAlive(thread2)) {
                                JmdnsLogger.debug(TAG, "closeMulticastSocket(): waiting for jmDNS monitor");
                                wait(1000L);
                            }
                        } catch (InterruptedException unused2) {
                        }
                    }
                }
                this._incomingListener = null;
            } catch (Exception e) {
                JmdnsLogger.warn(TAG, "closeMulticastSocket() Close socket exception ", e);
            }
            this._socket = null;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (isClosing()) {
            return;
        }
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cancelling JmDNS: ");
        sb.append(this);
        JmdnsLogger.debug(str, StringBuilderCache.release(sb));
        if (cancelState()) {
            JmdnsLogger.debug(str, "Canceling the timer");
            cancelTimer();
            unregisterAllServices();
            disposeServiceCollectors();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Wait for JmDNS cancel: ");
            sb2.append(this);
            JmdnsLogger.debug(str, StringBuilderCache.release(sb2));
            waitForCanceled(5000L);
            JmdnsLogger.debug(str, "Canceling the state timer");
            cancelStateTimer();
            this._executor.shutdown();
            closeMulticastSocket();
            if (this._shutdown != null) {
                Runtime.getRuntime().removeShutdownHook(this._shutdown);
            }
            DNSTaskStarter.Factory factory = DNSTaskStarter.Factory.getInstance();
            getDns();
            factory.disposeStarter(this);
            JmdnsLogger.debug(str, "JmDNS closed.");
        }
        advanceState(null);
    }

    public static class ServiceCollector implements ServiceListener {
        public final String _type;
        public final ConcurrentMap<String, ServiceInfo> _infos = new ConcurrentHashMap();
        public final ConcurrentMap<String, ServiceEvent> _events = new ConcurrentHashMap();
        public volatile boolean _needToWaitForInfos = true;

        public String toString() {
            StringBuilder sb = new StringBuilder("\n\tType: ");
            sb.append(this._type);
            if (this._infos.isEmpty()) {
                sb.append("\n\tNo services collected.");
            } else {
                sb.append("\n\tServices");
                for (Map.Entry<String, ServiceInfo> entry : this._infos.entrySet()) {
                    sb.append("\n\t\tService: ");
                    sb.append(entry.getKey());
                    sb.append(": ");
                    sb.append(entry.getValue());
                }
            }
            if (this._events.isEmpty()) {
                sb.append("\n\tNo event queued.");
            } else {
                sb.append("\n\tEvents");
                for (Map.Entry<String, ServiceEvent> entry2 : this._events.entrySet()) {
                    sb.append("\n\t\tEvent: ");
                    sb.append(entry2.getKey());
                    sb.append(": ");
                    sb.append(entry2.getValue());
                }
            }
            return sb.toString();
        }

        public ServiceCollector(String str) {
            this._type = str;
        }

        @Override // javax.jmdns.ServiceListener
        public void serviceRemoved(ServiceEvent serviceEvent) {
            synchronized (this) {
                this._infos.remove(serviceEvent.getName());
                this._events.remove(serviceEvent.getName());
            }
        }

        @Override // javax.jmdns.ServiceListener
        public void serviceResolved(ServiceEvent serviceEvent) {
            synchronized (this) {
                this._infos.put(serviceEvent.getName(), serviceEvent.getInfo());
                this._events.remove(serviceEvent.getName());
            }
        }

        public ServiceInfo[] list(long j) throws InterruptedException {
            if (this._infos.isEmpty() || !this._events.isEmpty() || this._needToWaitForInfos) {
                long j2 = j / 200;
                if (j2 < 1) {
                    j2 = 1;
                }
                for (int i = 0; i < j2; i++) {
                    try {
                        Thread.sleep(200L);
                    } catch (InterruptedException unused) {
                    }
                    if (this._events.isEmpty() && !this._infos.isEmpty() && !this._needToWaitForInfos) {
                        break;
                    }
                }
            }
            this._needToWaitForInfos = false;
            return (ServiceInfo[]) this._infos.values().toArray(new ServiceInfo[this._infos.size()]);
        }

        @Override // javax.jmdns.ServiceListener
        public void serviceAdded(ServiceEvent serviceEvent) {
            String subtype;
            synchronized (this) {
                ServiceInfo info = serviceEvent.getInfo();
                if (info != null) {
                    if (info.hasData()) {
                        this._infos.put(serviceEvent.getName(), info);
                    } else {
                        subtype = info.getSubtype();
                    }
                } else {
                    subtype = "";
                }
                ServiceInfoImpl serviceInfoImplResolveServiceInfo = ((JmDNSImpl) serviceEvent.getDNS()).resolveServiceInfo(serviceEvent.getType(), serviceEvent.getName(), subtype, true);
                if (serviceInfoImplResolveServiceInfo != null) {
                    this._infos.put(serviceEvent.getName(), serviceInfoImplResolveServiceInfo);
                } else {
                    this._events.put(serviceEvent.getName(), serviceEvent);
                }
            }
        }
    }

    public void __recover() throws IOException {
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getName());
        sb.append(".recover() Cleanning up");
        JmdnsLogger.debug(str, StringBuilderCache.release(sb));
        JmdnsLogger.warn(str, "RECOVERING");
        purgeTimer();
        ArrayList arrayList = new ArrayList(getServices().values());
        unregisterAllServices();
        disposeServiceCollectors();
        waitForCanceled(5000L);
        purgeStateTimer();
        closeMulticastSocket();
        getCache().clear();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(getName());
        sb2.append(".recover() All is clean");
        JmdnsLogger.debug(str, StringBuilderCache.release(sb2));
        if (isCanceled()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((ServiceInfoImpl) ((ServiceInfo) it.next())).recoverState();
            }
            recoverState();
            try {
                openMulticastSocket(getLocalHost());
                start(arrayList);
            } catch (Exception e) {
                String str2 = TAG;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(getName());
                sb3.append(".recover() Start services exception ");
                JmdnsLogger.warn(str2, StringBuilderCache.release(sb3), e);
            }
            String str3 = TAG;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(getName());
            sb4.append(".recover() We are back!");
            JmdnsLogger.warn(str3, StringBuilderCache.release(sb4));
            return;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(getName());
        sb5.append(".recover() Could not recover we are Down!");
        JmdnsLogger.warn(str, StringBuilderCache.release(sb5));
        if (getDelegate() != null) {
            JmDNS.Delegate delegate = getDelegate();
            getDns();
            delegate.cannotRecoverFromIOError(this, arrayList);
        }
    }

    public void cleanCache() {
        getCache().logCachedContent();
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashSet hashSet = new HashSet();
        for (DNSEntry dNSEntry : getCache().allValues()) {
            try {
                DNSRecord dNSRecord = (DNSRecord) dNSEntry;
                if (dNSRecord.isExpired(jCurrentTimeMillis)) {
                    updateRecord(jCurrentTimeMillis, dNSRecord, Operation.Remove);
                    String str = TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Removing DNSEntry from cache: ");
                    sb.append(dNSEntry);
                    JmdnsLogger.verbose(str, StringBuilderCache.release(sb));
                    getCache().removeDNSEntry(dNSRecord);
                } else if (dNSRecord.isStaleAndShouldBeRefreshed(jCurrentTimeMillis)) {
                    dNSRecord.incrementRefreshPercentage();
                    String lowerCase = dNSRecord.getServiceInfo().getType().toLowerCase(Locale.getDefault());
                    if (hashSet.add(lowerCase)) {
                        renewServiceCollector(lowerCase);
                    }
                }
            } catch (Exception e) {
                String str2 = TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(getName());
                sb2.append(".Error while reaping records: ");
                sb2.append(dNSEntry);
                JmdnsLogger.warn(str2, StringBuilderCache.release(sb2), e);
                JmdnsLogger.warn(str2, toString());
            }
        }
    }

    public void recover() {
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getName());
        sb.append(".recover()");
        JmdnsLogger.debug(str, StringBuilderCache.release(sb));
        if (!isClosing() && !isClosed() && !isCanceling() && !isCanceled()) {
            synchronized (this._recoverLock) {
                if (cancelState()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(getName());
                    sb2.append(".recover()");
                    String strRelease = StringBuilderCache.release(sb2);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease);
                    sb3.append(" thread ");
                    sb3.append(ThreadMethodProxy.currentThread().getName());
                    JmdnsLogger.debug(str, StringBuilderCache.release(sb3));
                    TransmitThread transmitThread = new TransmitThread(new Runnable() { // from class: javax.jmdns.impl.JmDNSImpl.6
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() throws IOException {
                            JmDNSImpl.this.__recover();
                        }
                    });
                    ThreadMethodProxy.setName(transmitThread, strRelease);
                    ThreadMethodProxy.start(transmitThread);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.AbstractMap, javax.jmdns.impl.JmDNSImpl$ServiceTypeEntry] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.String] */
    public String toString() {
        StringBuilder sb = new StringBuilder(2048);
        sb.append("\n\t---- Local Host -----\n\t");
        sb.append(this._localHost);
        sb.append("\n\t---- Services -----");
        for (Map.Entry<String, ServiceInfo> entry : this._services.entrySet()) {
            sb.append("\n\t\tService: ");
            sb.append(entry.getKey());
            sb.append(": ");
            sb.append(entry.getValue());
        }
        sb.append("\n\t---- Types ----");
        for (ServiceTypeEntry serviceTypeEntry : this._serviceTypes.values()) {
            sb.append("\n\t\tType: ");
            sb.append(serviceTypeEntry.getType());
            sb.append(": ");
            if (serviceTypeEntry.isEmpty()) {
                serviceTypeEntry = "no subtypes";
            }
            sb.append(serviceTypeEntry);
        }
        sb.append("\n");
        sb.append(this._cache.toString());
        sb.append("\n\t---- Service Collectors ----");
        for (Map.Entry<String, ServiceCollector> entry2 : this._serviceCollectors.entrySet()) {
            sb.append("\n\t\tService Collector: ");
            sb.append(entry2.getKey());
            sb.append(": ");
            sb.append(entry2.getValue());
        }
        sb.append("\n\t---- Service Listeners ----");
        for (Map.Entry<String, List<ListenerStatus.ServiceListenerStatus>> entry3 : this._serviceListeners.entrySet()) {
            sb.append("\n\t\tService Listener: ");
            sb.append(entry3.getKey());
            sb.append(": ");
            sb.append(entry3.getValue());
        }
        return sb.toString();
    }

    @Override // javax.jmdns.JmDNS
    public void unregisterAllServices() {
        JmdnsLogger.debug(TAG, "unregisterAllServices()");
        for (ServiceInfo serviceInfo : this._services.values()) {
            if (serviceInfo != null) {
                String str = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Cancelling service info: ");
                sb.append(serviceInfo);
                JmdnsLogger.debug(str, StringBuilderCache.release(sb));
                ((ServiceInfoImpl) serviceInfo).cancelState();
            }
        }
        startCanceler();
        for (Map.Entry<String, ServiceInfo> entry : this._services.entrySet()) {
            ServiceInfo value = entry.getValue();
            if (value != null) {
                String key = entry.getKey();
                String str2 = TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Wait for service info cancel: ");
                sb2.append(value);
                JmdnsLogger.debug(str2, StringBuilderCache.release(sb2));
                ((ServiceInfoImpl) value).waitForCanceled(5000L);
                this._services.remove(key, value);
            }
        }
    }

    public void setLastThrottleIncrement(long j) {
        this._lastThrottleIncrement = j;
    }

    public void setLocalHost(HostInfo hostInfo) {
        this._localHost = hostInfo;
    }

    public void setPlannedAnswer(DNSIncoming dNSIncoming) {
        this._plannedAnswer = dNSIncoming;
    }

    public void setThrottle(int i) {
        this._throttle = i;
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean advanceState(DNSTask dNSTask) {
        return this._localHost.advanceState(dNSTask);
    }

    @Override // javax.jmdns.JmDNS
    public ServiceInfo[] list(String str) {
        return list(str, 6000L);
    }

    @Override // javax.jmdns.JmDNS
    public Map<String, ServiceInfo[]> listBySubtype(String str) {
        return listBySubtype(str, 6000L);
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public void removeAssociationWithTask(DNSTask dNSTask) {
        this._localHost.removeAssociationWithTask(dNSTask);
    }

    public void removeListener(DNSListener dNSListener) {
        this._listeners.remove(dNSListener);
    }

    @Override // javax.jmdns.JmDNS
    public JmDNS.Delegate setDelegate(JmDNS.Delegate delegate) {
        JmDNS.Delegate delegate2 = this._delegate;
        this._delegate = delegate;
        return delegate2;
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean waitForAnnounced(long j) {
        return this._localHost.waitForAnnounced(j);
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean waitForCanceled(long j) {
        return this._localHost.waitForCanceled(j);
    }

    private void removeObsoleteDnsListener(ServiceEvent serviceEvent) {
        Cloneable info = serviceEvent.getInfo();
        if (!(info instanceof DNSListener)) {
            return;
        }
        removeListener((DNSListener) info);
    }

    @Override // javax.jmdns.JmDNS
    public void removeServiceTypeListener(ServiceTypeListener serviceTypeListener) {
        this._typeListeners.remove(new ListenerStatus.ServiceTypeListenerStatus(serviceTypeListener, false));
    }

    @Override // javax.jmdns.impl.DNSTaskStarter
    public void startServiceInfoResolver(ServiceInfoImpl serviceInfoImpl) {
        DNSTaskStarter.Factory factory = DNSTaskStarter.Factory.getInstance();
        getDns();
        factory.getStarter(this).startServiceInfoResolver(serviceInfoImpl);
    }

    @Override // javax.jmdns.impl.DNSTaskStarter
    public void startServiceResolver(String str) {
        DNSTaskStarter.Factory factory = DNSTaskStarter.Factory.getInstance();
        getDns();
        factory.getStarter(this).startServiceResolver(str);
    }

    public void renewServiceCollector(String str) {
        if (this._serviceCollectors.containsKey(str.toLowerCase(Locale.getDefault()))) {
            startServiceResolver(str);
        }
    }

    public void respondToQuery(DNSIncoming dNSIncoming) {
        ioLock();
        try {
            if (this._plannedAnswer == dNSIncoming) {
                this._plannedAnswer = null;
            }
        } finally {
            ioUnlock();
        }
    }

    private void start(Collection<? extends ServiceInfo> collection) {
        if (this._incomingListener == null) {
            SocketListener socketListener = new SocketListener(this);
            this._incomingListener = socketListener;
            ThreadMethodProxy.start(socketListener);
        }
        startProber();
        Iterator<? extends ServiceInfo> it = collection.iterator();
        while (it.hasNext()) {
            try {
                registerService(new ServiceInfoImpl(it.next()));
            } catch (Exception e) {
                JmdnsLogger.warn(TAG, "start() Registration exception ", e);
            }
        }
    }

    @Override // javax.jmdns.JmDNS
    public void addServiceTypeListener(ServiceTypeListener serviceTypeListener) {
        ListenerStatus.ServiceTypeListenerStatus serviceTypeListenerStatus = new ListenerStatus.ServiceTypeListenerStatus(serviceTypeListener, false);
        this._typeListeners.add(serviceTypeListenerStatus);
        Iterator<String> it = this._serviceTypes.keySet().iterator();
        while (it.hasNext()) {
            serviceTypeListenerStatus.serviceTypeAdded(new ServiceEventImpl(this, it.next(), "", null));
        }
        startTypeResolver();
    }

    private List<DNSRecord> aRecordsLast(List<DNSRecord> list) {
        ArrayList arrayList = new ArrayList(list.size());
        ArrayList arrayList2 = new ArrayList();
        for (DNSRecord dNSRecord : list) {
            if (!dNSRecord.getRecordType().equals(DNSRecordType.TYPE_A) && !dNSRecord.getRecordType().equals(DNSRecordType.TYPE_AAAA)) {
                arrayList.add(dNSRecord);
            } else {
                arrayList2.add(dNSRecord);
            }
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    public void handleResponse(DNSIncoming dNSIncoming) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zHandleResponse = false;
        boolean zHandleResponse2 = false;
        for (DNSRecord dNSRecord : aRecordsLast(dNSIncoming.getAllAnswers())) {
            handleRecord(dNSRecord, jCurrentTimeMillis);
            if (!DNSRecordType.TYPE_A.equals(dNSRecord.getRecordType()) && !DNSRecordType.TYPE_AAAA.equals(dNSRecord.getRecordType())) {
                zHandleResponse2 |= dNSRecord.handleResponse(this);
            } else {
                zHandleResponse |= dNSRecord.handleResponse(this);
            }
        }
        if (zHandleResponse || zHandleResponse2) {
            startProber();
        }
    }

    public void handleServiceResolved(final ServiceEvent serviceEvent) {
        ArrayList arrayList;
        List<ListenerStatus.ServiceListenerStatus> list = this._serviceListeners.get(serviceEvent.getType().toLowerCase(Locale.getDefault()));
        if (list != null && !list.isEmpty() && serviceEvent.getInfo() != null && serviceEvent.getInfo().hasData()) {
            synchronized (list) {
                arrayList = new ArrayList(list);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                final ListenerStatus.ServiceListenerStatus serviceListenerStatus = (ListenerStatus.ServiceListenerStatus) it.next();
                this._executor.submit(new Runnable() { // from class: javax.jmdns.impl.JmDNSImpl.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        serviceListenerStatus.serviceResolved(serviceEvent);
                    }
                });
            }
        }
    }

    @Override // javax.jmdns.JmDNS
    public void unregisterService(ServiceInfo serviceInfo) {
        ServiceInfoImpl serviceInfoImpl = (ServiceInfoImpl) this._services.get(serviceInfo.getKey());
        if (serviceInfoImpl != null) {
            serviceInfoImpl.cancelState();
            startCanceler();
            serviceInfoImpl.waitForCanceled(5000L);
            this._services.remove(serviceInfoImpl.getKey(), serviceInfoImpl);
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unregisterService() JmDNS ");
            sb.append(getName());
            sb.append(" unregistered service as ");
            sb.append(serviceInfoImpl);
            JmdnsLogger.debug(str, StringBuilderCache.release(sb));
            return;
        }
        String str2 = TAG;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(getName());
        sb2.append(" removing unregistered service info: ");
        sb2.append(serviceInfo.getKey());
        JmdnsLogger.warn(str2, StringBuilderCache.release(sb2));
    }

    public static void main(String[] strArr) throws IOException {
        String property;
        try {
            Properties properties = new Properties();
            properties.load(JmDNSImpl.class.getResourceAsStream("/META-INF/maven/javax.jmdns/jmdns/pom.properties"));
            property = properties.getProperty("version");
        } catch (Exception unused) {
            property = "RUNNING.IN.IDE.FULL";
        }
        PrintStream printStream = System.out;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JmDNS version \"");
        sb.append(property);
        sb.append("\"");
        printStream.println(StringBuilderCache.release(sb));
        System.out.println(" ");
        PrintStream printStream2 = System.out;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Running on java version \"");
        sb2.append(System.getProperty("java.version"));
        sb2.append("\" (build ");
        sb2.append(System.getProperty("java.runtime.version"));
        sb2.append(") from ");
        sb2.append(System.getProperty("java.vendor"));
        printStream2.println(StringBuilderCache.release(sb2));
        PrintStream printStream3 = System.out;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Operating environment \"");
        sb3.append(System.getProperty("os.name"));
        sb3.append("\" version ");
        sb3.append(System.getProperty("os.version"));
        sb3.append(" on ");
        sb3.append(System.getProperty("os.arch"));
        printStream3.println(StringBuilderCache.release(sb3));
        System.out.println("For more information on JmDNS please visit http://jmdns.org");
    }

    private boolean makeServiceNameUnique(ServiceInfoImpl serviceInfoImpl) {
        boolean z;
        String key = serviceInfoImpl.getKey();
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (true) {
            for (DNSEntry dNSEntry : getCache().getDNSEntryList(serviceInfoImpl.getKey())) {
                if (DNSRecordType.TYPE_SRV.equals(dNSEntry.getRecordType()) && !dNSEntry.isExpired(jCurrentTimeMillis)) {
                    DNSRecord.Service service = (DNSRecord.Service) dNSEntry;
                    if (service.getPort() != serviceInfoImpl.getPort() || !service.getServer().equals(this._localHost.getName())) {
                        String str = TAG;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("makeServiceNameUnique() JmDNS.makeServiceNameUnique srv collision:");
                        sb.append(dNSEntry);
                        sb.append(" s.server=");
                        sb.append(service.getServer());
                        sb.append(" ");
                        sb.append(this._localHost.getName());
                        sb.append(" equals:");
                        sb.append(service.getServer().equals(this._localHost.getName()));
                        JmdnsLogger.debug(str, StringBuilderCache.release(sb));
                        serviceInfoImpl.setName(NameRegister.Factory.getRegistry().incrementName(this._localHost.getInetAddress(), serviceInfoImpl.getName(), NameRegister.NameType.SERVICE));
                        z = true;
                        break;
                    }
                }
            }
            z = false;
            ServiceInfo serviceInfo = this._services.get(serviceInfoImpl.getKey());
            if (serviceInfo != null && serviceInfo != serviceInfoImpl) {
                serviceInfoImpl.setName(NameRegister.Factory.getRegistry().incrementName(this._localHost.getInetAddress(), serviceInfoImpl.getName(), NameRegister.NameType.SERVICE));
            } else if (!z) {
                return !key.equals(serviceInfoImpl.getKey());
            }
        }
    }

    private void openMulticastSocket(HostInfo hostInfo) throws IOException {
        if (this._group == null) {
            if (hostInfo.getInetAddress() instanceof Inet6Address) {
                this._group = InetAddress.getByName(DNSConstants.MDNS_GROUP_IPV6);
            } else {
                this._group = InetAddress.getByName(DNSConstants.MDNS_GROUP);
            }
        }
        if (this._socket != null) {
            closeMulticastSocket();
        }
        int i = DNSConstants.MDNS_PORT;
        this._socket = new MulticastSocket(i);
        if (hostInfo != null && hostInfo.getInterface() != null) {
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this._group, i);
            this._socket.setNetworkInterface(hostInfo.getInterface());
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Trying to joinGroup(");
            sb.append(inetSocketAddress);
            sb.append(", ");
            sb.append(hostInfo.getInterface());
            sb.append(")");
            JmdnsLogger.verbose(str, StringBuilderCache.release(sb));
            this._socket.joinGroup(inetSocketAddress, hostInfo.getInterface());
        } else {
            String str2 = TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Trying to joinGroup(");
            sb2.append(this._group);
            sb2.append(")");
            JmdnsLogger.verbose(str2, StringBuilderCache.release(sb2));
            this._socket.joinGroup(this._group);
        }
        this._socket.setTimeToLive(255);
    }

    @Override // javax.jmdns.JmDNS
    public void registerService(ServiceInfo serviceInfo) {
        if (!isClosing() && !isClosed()) {
            ServiceInfoImpl serviceInfoImpl = (ServiceInfoImpl) serviceInfo;
            if (serviceInfoImpl.getDns() != null) {
                if (serviceInfoImpl.getDns() == this) {
                    if (this._services.get(serviceInfoImpl.getKey()) != null) {
                        throw new IllegalStateException("A service information can only be registered once.");
                    }
                } else {
                    throw new IllegalStateException("A service information can only be registered with a single instamce of JmDNS.");
                }
            }
            serviceInfoImpl.setDns(this);
            registerServiceType(serviceInfoImpl.getTypeWithSubtype());
            serviceInfoImpl.recoverState();
            serviceInfoImpl.setServer(this._localHost.getName());
            serviceInfoImpl.addAddress(this._localHost.getInet4Address());
            serviceInfoImpl.addAddress(this._localHost.getInet6Address());
            makeServiceNameUnique(serviceInfoImpl);
            while (this._services.putIfAbsent(serviceInfoImpl.getKey(), serviceInfoImpl) != null) {
                makeServiceNameUnique(serviceInfoImpl);
            }
            startProber();
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("registerService() JmDNS registered service as ");
            sb.append(serviceInfoImpl);
            JmdnsLogger.debug(str, StringBuilderCache.release(sb));
            return;
        }
        throw new IllegalStateException("This DNS is closed.");
    }

    public void send(DNSOutgoing dNSOutgoing) throws IOException {
        InetAddress address;
        int port;
        if (!dNSOutgoing.isEmpty()) {
            if (dNSOutgoing.getDestination() != null) {
                address = dNSOutgoing.getDestination().getAddress();
                port = dNSOutgoing.getDestination().getPort();
            } else {
                address = this._group;
                port = DNSConstants.MDNS_PORT;
            }
            byte[] bArrData = dNSOutgoing.data();
            DatagramPacket datagramPacket = new DatagramPacket(bArrData, bArrData.length, address, port);
            try {
                DNSIncoming dNSIncoming = new DNSIncoming(datagramPacket);
                String str = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("send(");
                sb.append(getName());
                sb.append(") JmDNS out:");
                sb.append(dNSIncoming.print(true));
                JmdnsLogger.verbose(str, StringBuilderCache.release(sb));
            } catch (IOException e) {
                String str2 = TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(".send(");
                sb2.append(getName());
                sb2.append(") - JmDNS can not parse what it sends!!!");
                sb2.append(e);
                JmdnsLogger.debug(str2, StringBuilderCache.release(sb2));
            }
            MulticastSocket multicastSocket = this._socket;
            if (multicastSocket != null && !multicastSocket.isClosed()) {
                multicastSocket.send(datagramPacket);
            }
        }
    }

    @Override // javax.jmdns.JmDNS
    public boolean registerServiceType(String str) {
        String strRelease;
        String strRelease2;
        String str2;
        String str3;
        boolean z;
        ServiceTypeEntry serviceTypeEntry;
        Map<ServiceInfo.Fields, String> mapDecodeQualifiedNameMapForType = ServiceTypeDecoder.decodeQualifiedNameMapForType(str);
        String str4 = mapDecodeQualifiedNameMapForType.get(ServiceInfo.Fields.Domain);
        String str5 = mapDecodeQualifiedNameMapForType.get(ServiceInfo.Fields.Protocol);
        String str6 = mapDecodeQualifiedNameMapForType.get(ServiceInfo.Fields.Application);
        String str7 = mapDecodeQualifiedNameMapForType.get(ServiceInfo.Fields.Subtype);
        StringBuilder sb = StringBuilderCache.get();
        if (str6.length() > 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("_");
            sb2.append(str6);
            sb2.append(".");
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = "";
        }
        sb.append(strRelease);
        if (str5.length() > 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("_");
            sb3.append(str5);
            sb3.append(".");
            strRelease2 = StringBuilderCache.release(sb3);
        } else {
            strRelease2 = "";
        }
        sb.append(strRelease2);
        sb.append(str4);
        sb.append(".");
        String strRelease3 = StringBuilderCache.release(sb);
        String lowerCase = strRelease3.toLowerCase(Locale.getDefault());
        String str8 = TAG;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(getName());
        sb4.append(" registering service type: ");
        sb4.append(str);
        sb4.append(" as: ");
        sb4.append(strRelease3);
        if (str7.length() > 0) {
            str2 = " subtype: ";
        } else {
            str2 = "";
        }
        sb4.append(str2);
        if (str7.length() > 0) {
            str3 = str7;
        } else {
            str3 = "";
        }
        sb4.append(str3);
        JmdnsLogger.debug(str8, StringBuilderCache.release(sb4));
        boolean z2 = true;
        if (!this._serviceTypes.containsKey(lowerCase) && !str6.toLowerCase(Locale.getDefault()).equals("dns-sd") && !str4.toLowerCase(Locale.getDefault()).endsWith("in-addr.arpa") && !str4.toLowerCase(Locale.getDefault()).endsWith("ip6.arpa") && this._serviceTypes.putIfAbsent(lowerCase, new ServiceTypeEntry(strRelease3)) == null) {
            z = true;
            Set<ListenerStatus.ServiceTypeListenerStatus> set = this._typeListeners;
            ListenerStatus.ServiceTypeListenerStatus[] serviceTypeListenerStatusArr = (ListenerStatus.ServiceTypeListenerStatus[]) set.toArray(new ListenerStatus.ServiceTypeListenerStatus[set.size()]);
            final ServiceEventImpl serviceEventImpl = new ServiceEventImpl(this, strRelease3, "", null);
            for (final ListenerStatus.ServiceTypeListenerStatus serviceTypeListenerStatus : serviceTypeListenerStatusArr) {
                this._executor.submit(new Runnable() { // from class: javax.jmdns.impl.JmDNSImpl.2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        serviceTypeListenerStatus.serviceTypeAdded(serviceEventImpl);
                    }
                });
            }
        } else {
            z = false;
        }
        if (str7.length() > 0 && (serviceTypeEntry = this._serviceTypes.get(lowerCase)) != null && !serviceTypeEntry.contains(str7)) {
            synchronized (serviceTypeEntry) {
                if (!serviceTypeEntry.contains(str7)) {
                    serviceTypeEntry.add(str7);
                    Set<ListenerStatus.ServiceTypeListenerStatus> set2 = this._typeListeners;
                    ListenerStatus.ServiceTypeListenerStatus[] serviceTypeListenerStatusArr2 = (ListenerStatus.ServiceTypeListenerStatus[]) set2.toArray(new ListenerStatus.ServiceTypeListenerStatus[set2.size()]);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("_");
                    sb5.append(str7);
                    sb5.append("._sub.");
                    sb5.append(strRelease3);
                    final ServiceEventImpl serviceEventImpl2 = new ServiceEventImpl(this, StringBuilderCache.release(sb5), "", null);
                    for (final ListenerStatus.ServiceTypeListenerStatus serviceTypeListenerStatus2 : serviceTypeListenerStatusArr2) {
                        this._executor.submit(new Runnable() { // from class: javax.jmdns.impl.JmDNSImpl.3
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public void run() {
                                serviceTypeListenerStatus2.subTypeForServiceTypeAdded(serviceEventImpl2);
                            }
                        });
                    }
                } else {
                    z2 = z;
                }
            }
            return z2;
        }
        return z;
    }

    public JmDNSImpl(InetAddress inetAddress, String str) {
        this(inetAddress, str, 0L);
    }

    @Override // javax.jmdns.JmDNS
    public void addServiceListener(String str, ServiceListener serviceListener) {
        addServiceListener(str, serviceListener, false);
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public void associateWithTask(DNSTask dNSTask, DNSState dNSState) {
        this._localHost.associateWithTask(dNSTask, dNSState);
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean isAssociatedWithTask(DNSTask dNSTask, DNSState dNSState) {
        return this._localHost.isAssociatedWithTask(dNSTask, dNSState);
    }

    private boolean isOlderThanOneSecond(DNSRecord dNSRecord, long j) {
        if (dNSRecord.getCreated() < j - 1000) {
            return true;
        }
        return false;
    }

    @Override // javax.jmdns.JmDNS
    public ServiceInfo getServiceInfo(String str, String str2) {
        return getServiceInfo(str, str2, false, 6000L);
    }

    public static String toUnqualifiedName(String str, String str2) {
        String lowerCase = str.toLowerCase(Locale.getDefault());
        String lowerCase2 = str2.toLowerCase(Locale.getDefault());
        if (lowerCase2.endsWith(lowerCase) && !lowerCase2.equals(lowerCase)) {
            return str2.substring(0, (str2.length() - str.length()) - 1);
        }
        return str2;
    }

    private void waitForInfoData(ServiceInfo serviceInfo, long j) {
        synchronized (serviceInfo) {
            long j2 = j / 200;
            if (j2 < 1) {
                j2 = 1;
            }
            for (int i = 0; i < j2 && !serviceInfo.hasData(); i++) {
                try {
                    serviceInfo.wait(200L);
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    @Override // javax.jmdns.JmDNS
    public void removeServiceListener(String str, ServiceListener serviceListener) {
        String lowerCase = str.toLowerCase(Locale.getDefault());
        List<ListenerStatus.ServiceListenerStatus> list = this._serviceListeners.get(lowerCase);
        if (list != null) {
            synchronized (list) {
                list.remove(new ListenerStatus.ServiceListenerStatus(serviceListener, false));
                if (list.isEmpty()) {
                    this._serviceListeners.remove(lowerCase, list);
                }
            }
        }
    }

    public void addListener(DNSListener dNSListener, DNSQuestion dNSQuestion) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this._listeners.add(dNSListener);
        if (dNSQuestion != null) {
            for (DNSEntry dNSEntry : getCache().getDNSEntryList(dNSQuestion.getName().toLowerCase(Locale.getDefault()))) {
                if (dNSQuestion.answeredBy(dNSEntry) && !dNSEntry.isExpired(jCurrentTimeMillis)) {
                    dNSListener.updateRecord(getCache(), jCurrentTimeMillis, dNSEntry);
                }
            }
        }
    }

    @Override // javax.jmdns.JmDNS
    public ServiceInfo[] list(String str, long j) {
        boolean z;
        cleanCache();
        String lowerCase = str.toLowerCase(Locale.getDefault());
        if (!isCanceling() && !isCanceled()) {
            ServiceCollector serviceCollector = this._serviceCollectors.get(lowerCase);
            if (serviceCollector == null) {
                if (this._serviceCollectors.putIfAbsent(lowerCase, new ServiceCollector(str)) == null) {
                    z = true;
                } else {
                    z = false;
                }
                serviceCollector = this._serviceCollectors.get(lowerCase);
                if (z) {
                    addServiceListener(str, serviceCollector, true);
                }
            }
            String str2 = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getName());
            sb.append("-collector: ");
            sb.append(serviceCollector);
            JmdnsLogger.debug(str2, StringBuilderCache.release(sb));
            if (serviceCollector != null) {
                return serviceCollector.list(j);
            }
            return new ServiceInfo[0];
        }
        return new ServiceInfo[0];
    }

    @Override // javax.jmdns.JmDNS
    public Map<String, ServiceInfo[]> listBySubtype(String str, long j) {
        HashMap map = new HashMap(5);
        for (ServiceInfo serviceInfo : list(str, j)) {
            String lowerCase = serviceInfo.getSubtype().toLowerCase(Locale.getDefault());
            if (!map.containsKey(lowerCase)) {
                map.put(lowerCase, new ArrayList(10));
            }
            ((List) map.get(lowerCase)).add(serviceInfo);
        }
        HashMap map2 = new HashMap(map.size());
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            List list = (List) entry.getValue();
            map2.put(key, list.toArray(new ServiceInfo[list.size()]));
        }
        return map2;
    }

    @Override // javax.jmdns.JmDNS
    public void requestServiceInfo(String str, String str2) {
        requestServiceInfo(str, str2, false, 6000L);
    }

    public void handleRecord(DNSRecord dNSRecord, long j) {
        Operation operation = Operation.Noop;
        boolean zIsExpired = dNSRecord.isExpired(j);
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getName());
        sb.append(" handle response: ");
        sb.append(dNSRecord);
        JmdnsLogger.debug(str, StringBuilderCache.release(sb));
        if (!dNSRecord.isServicesDiscoveryMetaQuery() && !dNSRecord.isDomainDiscoveryQuery()) {
            boolean zIsUnique = dNSRecord.isUnique();
            DNSRecord dNSRecord2 = (DNSRecord) getCache().getDNSEntry(dNSRecord);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(getName());
            sb2.append(" handle response cached record: ");
            sb2.append(dNSRecord2);
            JmdnsLogger.debug(str, StringBuilderCache.release(sb2));
            if (zIsUnique) {
                for (DNSEntry dNSEntry : getCache().getDNSEntryList(dNSRecord.getKey())) {
                    if (dNSRecord.getRecordType().equals(dNSEntry.getRecordType()) && dNSRecord.getRecordClass().equals(dNSEntry.getRecordClass())) {
                        DNSRecord dNSRecord3 = (DNSRecord) dNSEntry;
                        if (isOlderThanOneSecond(dNSRecord3, j)) {
                            String str2 = TAG;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("setWillExpireSoon() on: ");
                            sb3.append(dNSEntry);
                            JmdnsLogger.verbose(str2, StringBuilderCache.release(sb3));
                            dNSRecord3.setWillExpireSoon(j);
                        }
                    }
                }
            }
            if (dNSRecord2 != null) {
                if (zIsExpired) {
                    if (dNSRecord.getTTL() == 0) {
                        operation = Operation.Noop;
                        String str3 = TAG;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("Record is expired - setWillExpireSoon() on:\n\t");
                        sb4.append(dNSRecord2);
                        JmdnsLogger.verbose(str3, StringBuilderCache.release(sb4));
                        dNSRecord2.setWillExpireSoon(j);
                    } else {
                        operation = Operation.Remove;
                        String str4 = TAG;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("Record is expired - removeDNSEntry() on:\n\t");
                        sb5.append(dNSRecord2);
                        JmdnsLogger.verbose(str4, StringBuilderCache.release(sb5));
                        getCache().removeDNSEntry(dNSRecord2);
                    }
                } else if (!dNSRecord.sameValue(dNSRecord2) || (!dNSRecord.sameSubtype(dNSRecord2) && dNSRecord.getSubtype().length() > 0)) {
                    if (dNSRecord.isSingleValued()) {
                        operation = Operation.Update;
                        String str5 = TAG;
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("Record (singleValued) has changed - replaceDNSEntry() on:\n\t");
                        sb6.append(dNSRecord);
                        sb6.append("\n\t");
                        sb6.append(dNSRecord2);
                        JmdnsLogger.verbose(str5, StringBuilderCache.release(sb6));
                        getCache().replaceDNSEntry(dNSRecord, dNSRecord2);
                    } else {
                        operation = Operation.Add;
                        String str6 = TAG;
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("Record (multiValue) has changed - addDNSEntry on:\n\t");
                        sb7.append(dNSRecord);
                        JmdnsLogger.verbose(str6, StringBuilderCache.release(sb7));
                        getCache().addDNSEntry(dNSRecord);
                    }
                } else {
                    dNSRecord2.resetTTL(dNSRecord);
                    dNSRecord = dNSRecord2;
                }
            } else if (!zIsExpired) {
                operation = Operation.Add;
                String str7 = TAG;
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("Record not cached - addDNSEntry on:\n\t");
                sb8.append(dNSRecord);
                JmdnsLogger.verbose(str7, StringBuilderCache.release(sb8));
                getCache().addDNSEntry(dNSRecord);
            }
        }
        if (dNSRecord.getRecordType() == DNSRecordType.TYPE_PTR) {
            if (dNSRecord.isServicesDiscoveryMetaQuery()) {
                if (!zIsExpired) {
                    registerServiceType(((DNSRecord.Pointer) dNSRecord).getAlias());
                    return;
                }
                return;
            } else if (registerServiceType(dNSRecord.getName()) && operation == Operation.Noop) {
                operation = Operation.RegisterServiceType;
            }
        }
        if (operation != Operation.Noop) {
            updateRecord(j, dNSRecord, operation);
        }
    }

    @Override // javax.jmdns.JmDNS
    public ServiceInfo getServiceInfo(String str, String str2, boolean z) {
        return getServiceInfo(str, str2, z, 6000L);
    }

    @Override // javax.jmdns.impl.DNSTaskStarter
    public void startResponder(DNSIncoming dNSIncoming, InetAddress inetAddress, int i) {
        DNSTaskStarter.Factory factory = DNSTaskStarter.Factory.getInstance();
        getDns();
        factory.getStarter(this).startResponder(dNSIncoming, inetAddress, i);
    }

    @Override // javax.jmdns.JmDNS
    public void requestServiceInfo(String str, String str2, boolean z) {
        requestServiceInfo(str, str2, z, 6000L);
    }

    @Override // javax.jmdns.JmDNS
    public ServiceInfo getServiceInfo(String str, String str2, long j) {
        return getServiceInfo(str, str2, false, j);
    }

    @Override // javax.jmdns.JmDNS
    public void requestServiceInfo(String str, String str2, long j) {
        requestServiceInfo(str, str2, false, 6000L);
    }

    public JmDNSImpl(InetAddress inetAddress, String str, long j) throws IOException {
        this._executor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor(new NamedThreadFactory("JmDNS"));
        this._ioLock = new ReentrantLock();
        this._recoverLock = new Object();
        JmdnsLogger.debug(TAG, "JmDNS instance created");
        this._cache = new DNSCache(100);
        this._listeners = Collections.synchronizedList(new ArrayList());
        this._serviceListeners = new ConcurrentHashMap();
        this._typeListeners = Collections.synchronizedSet(new HashSet());
        this._serviceCollectors = new ConcurrentHashMap();
        this._services = new ConcurrentHashMap(20);
        this._serviceTypes = new ConcurrentHashMap(20);
        HostInfo hostInfoNewHostInfo = HostInfo.newHostInfo(inetAddress, this, str);
        this._localHost = hostInfoNewHostInfo;
        this._name = str == null ? hostInfoNewHostInfo.getName() : str;
        this._threadSleepDurationMs = j;
        openMulticastSocket(getLocalHost());
        start(getServices().values());
        startReaper();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0047 A[PHI: r1
      0x0047: PHI (r1v2 java.util.List<javax.jmdns.impl.ListenerStatus$ServiceListenerStatus>) = 
      (r1v1 java.util.List<javax.jmdns.impl.ListenerStatus$ServiceListenerStatus>)
      (r1v9 java.util.List<javax.jmdns.impl.ListenerStatus$ServiceListenerStatus>)
     binds: [B:3:0x0015, B:10:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void addServiceListener(java.lang.String r10, javax.jmdns.ServiceListener r11, boolean r12) {
        /*
            r9 = this;
            javax.jmdns.impl.ListenerStatus$ServiceListenerStatus r4 = new javax.jmdns.impl.ListenerStatus$ServiceListenerStatus
            r4.<init>(r11, r12)
            java.util.Locale r0 = java.util.Locale.getDefault()
            java.lang.String r7 = r10.toLowerCase(r0)
            java.util.concurrent.ConcurrentMap<java.lang.String, java.util.List<javax.jmdns.impl.ListenerStatus$ServiceListenerStatus>> r0 = r9._serviceListeners
            java.lang.Object r1 = r0.get(r7)
            java.util.List r1 = (java.util.List) r1
            if (r1 != 0) goto L47
            java.util.concurrent.ConcurrentMap<java.lang.String, java.util.List<javax.jmdns.impl.ListenerStatus$ServiceListenerStatus>> r1 = r9._serviceListeners
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            java.lang.Object r0 = r1.putIfAbsent(r7, r0)
            if (r0 != 0) goto L3d
            java.util.concurrent.ConcurrentMap<java.lang.String, javax.jmdns.impl.JmDNSImpl$ServiceCollector> r1 = r9._serviceCollectors
            javax.jmdns.impl.JmDNSImpl$ServiceCollector r0 = new javax.jmdns.impl.JmDNSImpl$ServiceCollector
            r0.<init>(r10)
            java.lang.Object r0 = r1.putIfAbsent(r7, r0)
            if (r0 != 0) goto L3d
            java.util.concurrent.ConcurrentMap<java.lang.String, javax.jmdns.impl.JmDNSImpl$ServiceCollector> r0 = r9._serviceCollectors
            java.lang.Object r1 = r0.get(r7)
            javax.jmdns.ServiceListener r1 = (javax.jmdns.ServiceListener) r1
            r0 = 1
            r9.addServiceListener(r7, r1, r0)
        L3d:
            java.util.concurrent.ConcurrentMap<java.lang.String, java.util.List<javax.jmdns.impl.ListenerStatus$ServiceListenerStatus>> r0 = r9._serviceListeners
            java.lang.Object r1 = r0.get(r7)
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L56
        L47:
            monitor-enter(r1)
            boolean r0 = r1.contains(r4)     // Catch: java.lang.Throwable -> L53
            if (r0 != 0) goto L51
            r1.add(r4)     // Catch: java.lang.Throwable -> L53
        L51:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L53
            goto L56
        L53:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L53
            throw r0
        L56:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            javax.jmdns.impl.DNSCache r0 = r9.getCache()
            java.util.Collection r0 = r0.allValues()
            java.util.Iterator r8 = r0.iterator()
        L67:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto La4
            java.lang.Object r5 = r8.next()
            javax.jmdns.impl.DNSEntry r5 = (javax.jmdns.impl.DNSEntry) r5
            javax.jmdns.impl.DNSRecord r5 = (javax.jmdns.impl.DNSRecord) r5
            javax.jmdns.impl.constants.DNSRecordType r1 = r5.getRecordType()
            javax.jmdns.impl.constants.DNSRecordType r0 = javax.jmdns.impl.constants.DNSRecordType.TYPE_SRV
            if (r1 != r0) goto L67
            java.lang.String r0 = r5.getKey()
            boolean r0 = r0.endsWith(r7)
            if (r0 == 0) goto L67
            javax.jmdns.impl.ServiceEventImpl r3 = new javax.jmdns.impl.ServiceEventImpl
            java.lang.String r2 = r5.getType()
            java.lang.String r1 = r5.getType()
            java.lang.String r0 = r5.getName()
            java.lang.String r1 = toUnqualifiedName(r1, r0)
            javax.jmdns.ServiceInfo r0 = r5.getServiceInfo()
            r3.<init>(r9, r2, r1, r0)
            r6.add(r3)
            goto L67
        La4:
            java.util.Iterator r1 = r6.iterator()
        La8:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lb8
            java.lang.Object r0 = r1.next()
            javax.jmdns.ServiceEvent r0 = (javax.jmdns.ServiceEvent) r0
            r4.serviceAdded(r0)
            goto La8
        Lb8:
            r9.startServiceResolver(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: javax.jmdns.impl.JmDNSImpl.addServiceListener(java.lang.String, javax.jmdns.ServiceListener, boolean):void");
    }

    public void handleQuery(DNSIncoming dNSIncoming, InetAddress inetAddress, int i) {
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getName());
        sb.append(" handle query: ");
        sb.append(dNSIncoming);
        JmdnsLogger.debug(str, StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis() + 120;
        Iterator<DNSRecord> it = dNSIncoming.getAllAnswers().iterator();
        boolean zHandleQuery = false;
        while (it.hasNext()) {
            zHandleQuery |= it.next().handleQuery(this, jCurrentTimeMillis);
        }
        ioLock();
        try {
            DNSIncoming dNSIncoming2 = this._plannedAnswer;
            if (dNSIncoming2 != null) {
                dNSIncoming2.append(dNSIncoming);
            } else {
                DNSIncoming dNSIncomingM1849clone = dNSIncoming.clone();
                if (dNSIncoming.isTruncated()) {
                    this._plannedAnswer = dNSIncomingM1849clone;
                }
                startResponder(dNSIncomingM1849clone, inetAddress, i);
            }
            ioUnlock();
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            Iterator<? extends DNSRecord> it2 = dNSIncoming.getAnswers().iterator();
            while (it2.hasNext()) {
                handleRecord(it2.next(), jCurrentTimeMillis2);
            }
            if (zHandleQuery) {
                startProber();
            }
        } catch (Throwable th) {
            ioUnlock();
            throw th;
        }
    }

    public void updateRecord(long j, DNSRecord dNSRecord, Operation operation) {
        ArrayList arrayList;
        List<ListenerStatus.ServiceListenerStatus> listEmptyList;
        final ServiceEvent serviceEvent = dNSRecord.getServiceEvent(this);
        if (operation == Operation.Remove && DNSRecordType.TYPE_SRV.equals(dNSRecord.getRecordType())) {
            removeObsoleteDnsListener(serviceEvent);
        }
        synchronized (this._listeners) {
            arrayList = new ArrayList(this._listeners);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((DNSListener) it.next()).updateRecord(getCache(), j, dNSRecord);
        }
        if (DNSRecordType.TYPE_PTR.equals(dNSRecord.getRecordType()) || (DNSRecordType.TYPE_SRV.equals(dNSRecord.getRecordType()) && Operation.Remove.equals(operation))) {
            if (serviceEvent.getInfo() == null || !serviceEvent.getInfo().hasData()) {
                ServiceInfoImpl serviceInfoFromCache = getServiceInfoFromCache(serviceEvent.getType(), serviceEvent.getName(), "", false);
                if (serviceInfoFromCache.hasData()) {
                    serviceEvent = new ServiceEventImpl(this, serviceEvent.getType(), serviceEvent.getName(), serviceInfoFromCache);
                }
            }
            List<ListenerStatus.ServiceListenerStatus> list = this._serviceListeners.get(serviceEvent.getType().toLowerCase(Locale.getDefault()));
            if (list != null) {
                synchronized (list) {
                    listEmptyList = new ArrayList(list);
                }
            } else {
                listEmptyList = Collections.emptyList();
            }
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getName());
            sb.append(".updating record for event: ");
            sb.append(serviceEvent);
            sb.append(" list ");
            sb.append(listEmptyList);
            sb.append(" operation: ");
            sb.append(operation);
            JmdnsLogger.verbose(str, StringBuilderCache.release(sb));
            if (!listEmptyList.isEmpty()) {
                int i = AnonymousClass7.$SwitchMap$javax$jmdns$impl$JmDNSImpl$Operation[operation.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        for (final ListenerStatus.ServiceListenerStatus serviceListenerStatus : listEmptyList) {
                            if (serviceListenerStatus.isSynchronous()) {
                                serviceListenerStatus.serviceRemoved(serviceEvent);
                            } else {
                                this._executor.submit(new Runnable() { // from class: javax.jmdns.impl.JmDNSImpl.5
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public void run() {
                                        serviceListenerStatus.serviceRemoved(serviceEvent);
                                    }
                                });
                            }
                        }
                        return;
                    }
                    return;
                }
                for (final ListenerStatus.ServiceListenerStatus serviceListenerStatus2 : listEmptyList) {
                    if (serviceListenerStatus2.isSynchronous()) {
                        serviceListenerStatus2.serviceAdded(serviceEvent);
                    } else {
                        this._executor.submit(new Runnable() { // from class: javax.jmdns.impl.JmDNSImpl.4
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public void run() {
                                serviceListenerStatus2.serviceAdded(serviceEvent);
                            }
                        });
                    }
                }
            }
        }
    }

    @Override // javax.jmdns.JmDNS
    public void requestServiceInfo(String str, String str2, boolean z, long j) {
        waitForInfoData(resolveServiceInfo(str, str2, "", z), j);
    }

    public ServiceInfoImpl resolveServiceInfo(String str, String str2, String str3, boolean z) {
        cleanCache();
        String lowerCase = str.toLowerCase(Locale.getDefault());
        registerServiceType(str);
        if (this._serviceCollectors.putIfAbsent(lowerCase, new ServiceCollector(str)) == null) {
            addServiceListener(lowerCase, this._serviceCollectors.get(lowerCase), true);
        }
        ServiceInfoImpl serviceInfoFromCache = getServiceInfoFromCache(str, str2, str3, z);
        startServiceInfoResolver(serviceInfoFromCache);
        return serviceInfoFromCache;
    }

    @Override // javax.jmdns.JmDNS
    public ServiceInfo getServiceInfo(String str, String str2, boolean z, long j) {
        ServiceInfoImpl serviceInfoImplResolveServiceInfo = resolveServiceInfo(str, str2, "", z);
        waitForInfoData(serviceInfoImplResolveServiceInfo, j);
        if (!serviceInfoImplResolveServiceInfo.hasData()) {
            return null;
        }
        return serviceInfoImplResolveServiceInfo;
    }

    public ServiceInfoImpl getServiceInfoFromCache(String str, String str2, String str3, boolean z) {
        ServiceInfoImpl serviceInfoImpl;
        byte[] textBytes;
        String server;
        ServiceInfo serviceInfo;
        ServiceInfo serviceInfo2;
        ServiceInfo serviceInfo3;
        ServiceInfo serviceInfo4;
        ServiceInfoImpl serviceInfoImpl2 = new ServiceInfoImpl(str, str2, str3, 0, 0, 0, z, (byte[]) null);
        DNSCache cache = getCache();
        DNSRecordClass dNSRecordClass = DNSRecordClass.CLASS_ANY;
        DNSEntry dNSEntry = cache.getDNSEntry(new DNSRecord.Pointer(str, dNSRecordClass, false, 0, serviceInfoImpl2.getQualifiedName()));
        if ((dNSEntry instanceof DNSRecord) && (serviceInfoImpl = (ServiceInfoImpl) ((DNSRecord) dNSEntry).getServiceInfo(z)) != null) {
            Map<ServiceInfo.Fields, String> qualifiedNameMap = serviceInfoImpl.getQualifiedNameMap();
            DNSEntry dNSEntry2 = getCache().getDNSEntry(serviceInfoImpl2.getQualifiedName(), DNSRecordType.TYPE_SRV, dNSRecordClass);
            if ((dNSEntry2 instanceof DNSRecord) && (serviceInfo4 = ((DNSRecord) dNSEntry2).getServiceInfo(z)) != null) {
                serviceInfoImpl = new ServiceInfoImpl(qualifiedNameMap, serviceInfo4.getPort(), serviceInfo4.getWeight(), serviceInfo4.getPriority(), z, (byte[]) null);
                textBytes = serviceInfo4.getTextBytes();
                server = serviceInfo4.getServer();
            } else {
                textBytes = null;
                server = "";
            }
            Iterator<? extends DNSEntry> it = getCache().getDNSEntryList(server, DNSRecordType.TYPE_A, dNSRecordClass).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                DNSEntry next = it.next();
                if ((next instanceof DNSRecord) && (serviceInfo3 = ((DNSRecord) next).getServiceInfo(z)) != null) {
                    for (Inet4Address inet4Address : serviceInfo3.getInet4Addresses()) {
                        serviceInfoImpl.addAddress(inet4Address);
                    }
                    serviceInfoImpl._setText(serviceInfo3.getTextBytes());
                }
            }
            for (DNSEntry dNSEntry3 : getCache().getDNSEntryList(server, DNSRecordType.TYPE_AAAA, DNSRecordClass.CLASS_ANY)) {
                if ((dNSEntry3 instanceof DNSRecord) && (serviceInfo2 = ((DNSRecord) dNSEntry3).getServiceInfo(z)) != null) {
                    for (Inet6Address inet6Address : serviceInfo2.getInet6Addresses()) {
                        serviceInfoImpl.addAddress(inet6Address);
                    }
                    serviceInfoImpl._setText(serviceInfo2.getTextBytes());
                }
            }
            DNSEntry dNSEntry4 = getCache().getDNSEntry(serviceInfoImpl.getQualifiedName(), DNSRecordType.TYPE_TXT, DNSRecordClass.CLASS_ANY);
            if ((dNSEntry4 instanceof DNSRecord) && (serviceInfo = ((DNSRecord) dNSEntry4).getServiceInfo(z)) != null) {
                serviceInfoImpl._setText(serviceInfo.getTextBytes());
            }
            if (serviceInfoImpl.getTextBytes().length == 0) {
                serviceInfoImpl._setText(textBytes);
            }
            if (serviceInfoImpl.hasData()) {
                return serviceInfoImpl;
            }
        }
        return serviceInfoImpl2;
    }

    public DNSOutgoing addAnswer(DNSIncoming dNSIncoming, InetAddress inetAddress, int i, DNSOutgoing dNSOutgoing, DNSRecord dNSRecord) throws IOException {
        if (dNSOutgoing == null) {
            dNSOutgoing = new DNSOutgoing(33792, false, dNSIncoming.getSenderUDPPayload());
        }
        try {
            dNSOutgoing.addAnswer(dNSIncoming, dNSRecord);
            return dNSOutgoing;
        } catch (IOException unused) {
            dNSOutgoing.setFlags(dNSOutgoing.getFlags() | 512);
            dNSOutgoing.setId(dNSIncoming.getId());
            send(dNSOutgoing);
            DNSOutgoing dNSOutgoing2 = new DNSOutgoing(33792, false, dNSIncoming.getSenderUDPPayload());
            dNSOutgoing2.addAnswer(dNSIncoming, dNSRecord);
            return dNSOutgoing2;
        }
    }
}
