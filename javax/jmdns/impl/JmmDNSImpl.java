package javax.jmdns.impl;

import com.GlobalProxyLancet;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.io.IOException;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Timer;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.jmdns.JmDNS;
import javax.jmdns.JmmDNS;
import javax.jmdns.NetworkTopologyDiscovery;
import javax.jmdns.NetworkTopologyEvent;
import javax.jmdns.NetworkTopologyListener;
import javax.jmdns.ServiceInfo;
import javax.jmdns.ServiceListener;
import javax.jmdns.ServiceTypeListener;
import javax.jmdns.impl.ServiceInfoImpl;
import javax.jmdns.impl.util.NamedThreadFactory;
import javax.jmdns.logger.JmdnsLogger;

/* loaded from: classes43.dex */
public class JmmDNSImpl implements JmmDNS, NetworkTopologyListener, ServiceInfoImpl.Delegate {
    public static final String TAG = "JmmDNSImpl";
    public final AtomicBoolean _closed;
    public final AtomicBoolean _isClosing;
    public final ConcurrentMap<String, List<ServiceListener>> _serviceListeners;
    public final Set<String> _serviceTypes;
    public final Timer _timer;
    public final Set<ServiceTypeListener> _typeListeners;
    public final Set<NetworkTopologyListener> _networkListeners = Collections.synchronizedSet(new HashSet());
    public final ConcurrentMap<InetAddress, JmDNS> _knownMDNS = new ConcurrentHashMap();
    public final ConcurrentMap<String, ServiceInfo> _services = new ConcurrentHashMap(20);
    public final ExecutorService _listenerExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor(new NamedThreadFactory("JmmDNS Listeners"));
    public final ExecutorService _jmDNSExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool(new NamedThreadFactory("JmmDNS"));

    @Override // javax.jmdns.JmmDNS
    public NetworkTopologyListener[] networkListeners() {
        Set<NetworkTopologyListener> set = this._networkListeners;
        return (NetworkTopologyListener[]) set.toArray(new NetworkTopologyListener[set.size()]);
    }

    @Override // javax.jmdns.JmmDNS
    public JmDNS[] getDNS() {
        JmDNS[] jmDNSArr;
        synchronized (this._knownMDNS) {
            jmDNSArr = (JmDNS[]) this._knownMDNS.values().toArray(new JmDNS[this._knownMDNS.size()]);
        }
        return jmDNSArr;
    }

    @Override // javax.jmdns.JmmDNS
    public void unregisterAllServices() {
        JmDNS[] dns = getDNS();
        synchronized (this._services) {
            this._services.clear();
            for (JmDNS jmDNS : dns) {
                jmDNS.unregisterAllServices();
            }
        }
    }

    @Override // javax.jmdns.JmmDNS
    public String[] getHostNames() {
        HashSet hashSet = new HashSet();
        for (JmDNS jmDNS : getDNS()) {
            hashSet.add(jmDNS.getHostName());
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    @Override // javax.jmdns.JmmDNS
    public InetAddress[] getInetAddresses() {
        HashSet hashSet = new HashSet();
        for (JmDNS jmDNS : getDNS()) {
            hashSet.add(jmDNS.getInetAddress());
        }
        return (InetAddress[]) hashSet.toArray(new InetAddress[hashSet.size()]);
    }

    @Override // javax.jmdns.JmmDNS
    public InetAddress[] getInterfaces() {
        HashSet hashSet = new HashSet();
        for (JmDNS jmDNS : getDNS()) {
            hashSet.add(jmDNS.getInterface());
        }
        return (InetAddress[]) hashSet.toArray(new InetAddress[hashSet.size()]);
    }

    @Override // javax.jmdns.JmmDNS
    public String[] getNames() {
        HashSet hashSet = new HashSet();
        for (JmDNS jmDNS : getDNS()) {
            hashSet.add(jmDNS.getName());
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    public static class NetworkChecker extends TransmitTimerTask {
        public static final String TAG = NetworkChecker.class.getSimpleName();
        public CallbackRunnable _d_p;
        public Set<InetAddress> _knownAddresses = Collections.synchronizedSet(new HashSet());
        public final NetworkTopologyListener _mmDNS;
        public final NetworkTopologyDiscovery _topology;

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                StackCarrier.replay(this);
                javax_jmdns_impl_JmmDNSImpl$NetworkChecker_fork_by_async_run();
            } finally {
                StackCarrier.restore(this);
            }
        }

        public void javax_jmdns_impl_JmmDNSImpl$NetworkChecker_fork_by_async_run() {
            try {
                InetAddress[] inetAddresses = this._topology.getInetAddresses();
                HashSet hashSet = new HashSet(inetAddresses.length);
                for (InetAddress inetAddress : inetAddresses) {
                    hashSet.add(inetAddress);
                    if (!this._knownAddresses.contains(inetAddress)) {
                        this._mmDNS.inetAddressAdded(new NetworkTopologyEventImpl(this._mmDNS, inetAddress));
                    }
                }
                for (InetAddress inetAddress2 : this._knownAddresses) {
                    if (!hashSet.contains(inetAddress2)) {
                        this._mmDNS.inetAddressRemoved(new NetworkTopologyEventImpl(this._mmDNS, inetAddress2));
                    }
                }
                this._knownAddresses = hashSet;
            } catch (Exception e) {
                String str = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unexpected unhandled exception: ");
                sb.append(e);
                JmdnsLogger.warn(str, StringBuilderCache.release(sb));
            }
        }

        public void start(Timer timer) {
            timer.schedule(this, 0L, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        }

        public NetworkChecker(NetworkTopologyListener networkTopologyListener, NetworkTopologyDiscovery networkTopologyDiscovery) {
            this._mmDNS = networkTopologyListener;
            this._topology = networkTopologyDiscovery;
        }
    }

    public JmmDNSImpl() {
        PthreadTimer pthreadTimer = new PthreadTimer("Multihomed mDNS.Timer", true);
        this._timer = pthreadTimer;
        this._serviceListeners = new ConcurrentHashMap();
        this._typeListeners = Collections.synchronizedSet(new HashSet());
        this._serviceTypes = Collections.synchronizedSet(new HashSet());
        new NetworkChecker(this, NetworkTopologyDiscovery.Factory.getInstance()).start(pthreadTimer);
        this._isClosing = new AtomicBoolean(false);
        this._closed = new AtomicBoolean(false);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws InterruptedException {
        if (this._isClosing.compareAndSet(false, true)) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Cancelling JmmDNS: ");
            sb.append(this);
            JmdnsLogger.debug(str, StringBuilderCache.release(sb));
            this._timer.cancel();
            this._listenerExecutor.shutdown();
            this._jmDNSExecutor.shutdown();
            ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool(new NamedThreadFactory("JmmDNS.close"));
            try {
                for (final JmDNS jmDNS : getDNS()) {
                    executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool.submit(new Runnable() { // from class: javax.jmdns.impl.JmmDNSImpl.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() throws IOException {
                            try {
                                jmDNS.close();
                            } catch (IOException unused) {
                            }
                        }
                    });
                }
                try {
                    executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool.awaitTermination(5000L, TimeUnit.MILLISECONDS);
                } catch (InterruptedException e) {
                    JmdnsLogger.warn(TAG, "Exception ", e);
                }
                this._knownMDNS.clear();
                this._services.clear();
                this._serviceListeners.clear();
                this._typeListeners.clear();
                this._serviceTypes.clear();
                this._closed.set(true);
                JmmDNS.Factory.close();
            } finally {
                executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool.shutdown();
            }
        }
    }

    @Override // javax.jmdns.JmmDNS
    public void addNetworkTopologyListener(NetworkTopologyListener networkTopologyListener) {
        this._networkListeners.add(networkTopologyListener);
    }

    public JmDNS createJmDnsInstance(InetAddress inetAddress) {
        return JmDNS.create(inetAddress);
    }

    @Override // javax.jmdns.JmmDNS
    public ServiceInfo[] list(String str) {
        return list(str, 6000L);
    }

    @Override // javax.jmdns.JmmDNS
    public Map<String, ServiceInfo[]> listBySubtype(String str) {
        return listBySubtype(str, 6000L);
    }

    @Override // javax.jmdns.JmmDNS
    public void removeNetworkTopologyListener(NetworkTopologyListener networkTopologyListener) {
        this._networkListeners.remove(networkTopologyListener);
    }

    @Override // javax.jmdns.JmmDNS
    public void addServiceTypeListener(ServiceTypeListener serviceTypeListener) {
        this._typeListeners.add(serviceTypeListener);
        for (JmDNS jmDNS : getDNS()) {
            jmDNS.addServiceTypeListener(serviceTypeListener);
        }
    }

    @Override // javax.jmdns.JmmDNS
    public void registerServiceType(String str) {
        this._serviceTypes.add(str);
        for (JmDNS jmDNS : getDNS()) {
            jmDNS.registerServiceType(str);
        }
    }

    @Override // javax.jmdns.JmmDNS
    public void removeServiceTypeListener(ServiceTypeListener serviceTypeListener) {
        this._typeListeners.remove(serviceTypeListener);
        for (JmDNS jmDNS : getDNS()) {
            jmDNS.removeServiceTypeListener(serviceTypeListener);
        }
    }

    @Override // javax.jmdns.JmmDNS
    public void registerService(ServiceInfo serviceInfo) {
        JmDNS[] dns = getDNS();
        synchronized (this._services) {
            for (JmDNS jmDNS : dns) {
                jmDNS.registerService(serviceInfo.clone());
            }
            ((ServiceInfoImpl) serviceInfo).setDelegate(this);
            this._services.put(serviceInfo.getQualifiedName(), serviceInfo);
        }
    }

    @Override // javax.jmdns.JmmDNS
    public void unregisterService(ServiceInfo serviceInfo) {
        JmDNS[] dns = getDNS();
        synchronized (this._services) {
            this._services.remove(serviceInfo.getQualifiedName());
            for (JmDNS jmDNS : dns) {
                jmDNS.unregisterService(serviceInfo);
            }
            ((ServiceInfoImpl) serviceInfo).setDelegate(null);
        }
    }

    @Override // javax.jmdns.NetworkTopologyListener
    public void inetAddressAdded(NetworkTopologyEvent networkTopologyEvent) {
        InetAddress inetAddress = networkTopologyEvent.getInetAddress();
        try {
            if (!this._knownMDNS.containsKey(inetAddress)) {
                synchronized (this._knownMDNS) {
                    if (!this._knownMDNS.containsKey(inetAddress)) {
                        final JmDNS jmDNSCreateJmDnsInstance = createJmDnsInstance(inetAddress);
                        if (this._knownMDNS.putIfAbsent(inetAddress, jmDNSCreateJmDnsInstance) == null) {
                            final Set<String> set = this._serviceTypes;
                            final Collection<ServiceInfo> collectionValues = this._services.values();
                            final Set<ServiceTypeListener> set2 = this._typeListeners;
                            final ConcurrentMap<String, List<ServiceListener>> concurrentMap = this._serviceListeners;
                            this._jmDNSExecutor.submit(new Runnable() { // from class: javax.jmdns.impl.JmmDNSImpl.5
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public void run() {
                                    Iterator it = set.iterator();
                                    while (it.hasNext()) {
                                        jmDNSCreateJmDnsInstance.registerServiceType((String) it.next());
                                    }
                                    Iterator it2 = collectionValues.iterator();
                                    while (it2.hasNext()) {
                                        try {
                                            jmDNSCreateJmDnsInstance.registerService(((ServiceInfo) it2.next()).clone());
                                        } catch (IOException unused) {
                                        }
                                    }
                                    Iterator it3 = set2.iterator();
                                    while (it3.hasNext()) {
                                        try {
                                            jmDNSCreateJmDnsInstance.addServiceTypeListener((ServiceTypeListener) it3.next());
                                        } catch (IOException unused2) {
                                        }
                                    }
                                    for (Map.Entry entry : concurrentMap.entrySet()) {
                                        String str = (String) entry.getKey();
                                        List list = (List) entry.getValue();
                                        synchronized (list) {
                                            Iterator it4 = list.iterator();
                                            while (it4.hasNext()) {
                                                jmDNSCreateJmDnsInstance.addServiceListener(str, (ServiceListener) it4.next());
                                            }
                                        }
                                    }
                                }
                            });
                            final NetworkTopologyEventImpl networkTopologyEventImpl = new NetworkTopologyEventImpl(jmDNSCreateJmDnsInstance, inetAddress);
                            for (final NetworkTopologyListener networkTopologyListener : networkListeners()) {
                                this._listenerExecutor.submit(new Runnable() { // from class: javax.jmdns.impl.JmmDNSImpl.6
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public void run() {
                                        networkTopologyListener.inetAddressAdded(networkTopologyEventImpl);
                                    }
                                });
                            }
                        } else {
                            jmDNSCreateJmDnsInstance.close();
                        }
                    }
                }
            }
        } catch (Exception e) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unexpected unhandled exception: ");
            sb.append(e);
            JmdnsLogger.warn(str, StringBuilderCache.release(sb));
        }
    }

    @Override // javax.jmdns.NetworkTopologyListener
    public void inetAddressRemoved(NetworkTopologyEvent networkTopologyEvent) {
        InetAddress inetAddress = networkTopologyEvent.getInetAddress();
        try {
            if (this._knownMDNS.containsKey(inetAddress)) {
                synchronized (this._knownMDNS) {
                    if (this._knownMDNS.containsKey(inetAddress)) {
                        JmDNS jmDNSRemove = this._knownMDNS.remove(inetAddress);
                        jmDNSRemove.close();
                        final NetworkTopologyEventImpl networkTopologyEventImpl = new NetworkTopologyEventImpl(jmDNSRemove, inetAddress);
                        for (final NetworkTopologyListener networkTopologyListener : networkListeners()) {
                            this._listenerExecutor.submit(new Runnable() { // from class: javax.jmdns.impl.JmmDNSImpl.7
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public void run() {
                                    networkTopologyListener.inetAddressRemoved(networkTopologyEventImpl);
                                }
                            });
                        }
                    }
                }
            }
        } catch (Exception e) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unexpected unhandled exception: ");
            sb.append(e);
            JmdnsLogger.warn(str, StringBuilderCache.release(sb));
        }
    }

    @Override // javax.jmdns.JmmDNS
    public ServiceInfo[] getServiceInfos(String str, String str2) {
        return getServiceInfos(str, str2, false, 6000L);
    }

    @Override // javax.jmdns.JmmDNS
    public void requestServiceInfo(String str, String str2) {
        requestServiceInfo(str, str2, false, 6000L);
    }

    @Override // javax.jmdns.JmmDNS
    public void removeServiceListener(String str, ServiceListener serviceListener) {
        String lowerCase = str.toLowerCase(Locale.getDefault());
        List<ServiceListener> list = this._serviceListeners.get(lowerCase);
        if (list != null) {
            synchronized (list) {
                list.remove(serviceListener);
                if (list.isEmpty()) {
                    this._serviceListeners.remove(lowerCase, list);
                }
            }
        }
        for (JmDNS jmDNS : getDNS()) {
            jmDNS.removeServiceListener(str, serviceListener);
        }
    }

    @Override // javax.jmdns.impl.ServiceInfoImpl.Delegate
    public void textValueUpdated(ServiceInfo serviceInfo, byte[] bArr) {
        JmDNS[] dns = getDNS();
        synchronized (this._services) {
            for (JmDNS jmDNS : dns) {
                ServiceInfo serviceInfo2 = ((JmDNSImpl) jmDNS).getServices().get(serviceInfo.getQualifiedName());
                if (serviceInfo2 != null) {
                    serviceInfo2.setText(bArr);
                } else {
                    JmdnsLogger.warn(TAG, "We have a mDNS that does not know about the service info being updated.");
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0026 A[PHI: r1
      0x0026: PHI (r1v2 java.util.List<javax.jmdns.ServiceListener>) = (r1v1 java.util.List<javax.jmdns.ServiceListener>), (r1v8 java.util.List<javax.jmdns.ServiceListener>) binds: [B:3:0x0010, B:5:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // javax.jmdns.JmmDNS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void addServiceListener(java.lang.String r5, javax.jmdns.ServiceListener r6) {
        /*
            r4 = this;
            java.util.Locale r0 = java.util.Locale.getDefault()
            java.lang.String r2 = r5.toLowerCase(r0)
            java.util.concurrent.ConcurrentMap<java.lang.String, java.util.List<javax.jmdns.ServiceListener>> r0 = r4._serviceListeners
            java.lang.Object r1 = r0.get(r2)
            java.util.List r1 = (java.util.List) r1
            if (r1 != 0) goto L26
            java.util.concurrent.ConcurrentMap<java.lang.String, java.util.List<javax.jmdns.ServiceListener>> r1 = r4._serviceListeners
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            r1.putIfAbsent(r2, r0)
            java.util.concurrent.ConcurrentMap<java.lang.String, java.util.List<javax.jmdns.ServiceListener>> r0 = r4._serviceListeners
            java.lang.Object r1 = r0.get(r2)
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L35
        L26:
            monitor-enter(r1)
            boolean r0 = r1.contains(r6)     // Catch: java.lang.Throwable -> L32
            if (r0 != 0) goto L30
            r1.add(r6)     // Catch: java.lang.Throwable -> L32
        L30:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L32
            goto L35
        L32:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L32
            throw r0
        L35:
            javax.jmdns.JmDNS[] r3 = r4.getDNS()
            int r2 = r3.length
            r1 = 0
        L3b:
            if (r1 >= r2) goto L45
            r0 = r3[r1]
            r0.addServiceListener(r5, r6)
            int r1 = r1 + 1
            goto L3b
        L45:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: javax.jmdns.impl.JmmDNSImpl.addServiceListener(java.lang.String, javax.jmdns.ServiceListener):void");
    }

    @Override // javax.jmdns.JmmDNS
    public Map<String, ServiceInfo[]> listBySubtype(String str, long j) {
        HashMap map = new HashMap(5);
        for (ServiceInfo serviceInfo : list(str, j)) {
            String subtype = serviceInfo.getSubtype();
            if (!map.containsKey(subtype)) {
                map.put(subtype, new ArrayList(10));
            }
            ((List) map.get(subtype)).add(serviceInfo);
        }
        HashMap map2 = new HashMap(map.size());
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            List list = (List) entry.getValue();
            map2.put(key, list.toArray(new ServiceInfo[list.size()]));
        }
        return map2;
    }

    @Override // javax.jmdns.JmmDNS
    public ServiceInfo[] list(final String str, final long j) {
        JmDNS[] dns = getDNS();
        HashSet hashSet = new HashSet(dns.length * 5);
        if (dns.length > 0) {
            ArrayList arrayList = new ArrayList(dns.length);
            for (final JmDNS jmDNS : dns) {
                arrayList.add(new Callable<List<ServiceInfo>>() { // from class: javax.jmdns.impl.JmmDNSImpl.4
                    @Override // java.util.concurrent.Callable
                    public List<ServiceInfo> call() {
                        return Arrays.asList(jmDNS.list(str, j));
                    }
                });
            }
            ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(arrayList.size(), new NamedThreadFactory("JmmDNS.list"));
            try {
                List<Future> listEmptyList = Collections.emptyList();
                try {
                    listEmptyList = executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool.invokeAll(arrayList, 100 + j, TimeUnit.MILLISECONDS);
                } catch (InterruptedException e) {
                    String str2 = TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Interrupted ");
                    sb.append(e);
                    JmdnsLogger.debug(str2, StringBuilderCache.release(sb));
                    ThreadMethodProxy.currentThread().interrupt();
                }
                for (Future future : listEmptyList) {
                    if (!future.isCancelled()) {
                        try {
                            hashSet.addAll((Collection) future.get());
                        } catch (InterruptedException e2) {
                            String str3 = TAG;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("Interrupted ");
                            sb2.append(e2);
                            JmdnsLogger.debug(str3, StringBuilderCache.release(sb2));
                            ThreadMethodProxy.currentThread().interrupt();
                        } catch (ExecutionException e3) {
                            JmdnsLogger.warn(TAG, "Exception ", e3);
                        }
                    }
                }
            } finally {
                executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool.shutdown();
            }
        }
        return (ServiceInfo[]) hashSet.toArray(new ServiceInfo[hashSet.size()]);
    }

    @Override // javax.jmdns.JmmDNS
    public ServiceInfo[] getServiceInfos(String str, String str2, boolean z) {
        return getServiceInfos(str, str2, z, 6000L);
    }

    @Override // javax.jmdns.JmmDNS
    public void requestServiceInfo(String str, String str2, boolean z) {
        requestServiceInfo(str, str2, z, 6000L);
    }

    @Override // javax.jmdns.JmmDNS
    public ServiceInfo[] getServiceInfos(String str, String str2, long j) {
        return getServiceInfos(str, str2, false, j);
    }

    @Override // javax.jmdns.JmmDNS
    public void requestServiceInfo(String str, String str2, long j) {
        requestServiceInfo(str, str2, false, j);
    }

    @Override // javax.jmdns.JmmDNS
    public void requestServiceInfo(final String str, final String str2, final boolean z, final long j) {
        for (final JmDNS jmDNS : getDNS()) {
            this._jmDNSExecutor.submit(new Runnable() { // from class: javax.jmdns.impl.JmmDNSImpl.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    jmDNS.requestServiceInfo(str, str2, z, j);
                }
            });
        }
    }

    @Override // javax.jmdns.JmmDNS
    public ServiceInfo[] getServiceInfos(final String str, final String str2, final boolean z, final long j) {
        JmDNS[] dns = getDNS();
        HashSet hashSet = new HashSet(dns.length);
        if (dns.length > 0) {
            ArrayList arrayList = new ArrayList(dns.length);
            for (final JmDNS jmDNS : dns) {
                arrayList.add(new Callable<ServiceInfo>() { // from class: javax.jmdns.impl.JmmDNSImpl.2
                    @Override // java.util.concurrent.Callable
                    public ServiceInfo call() {
                        return jmDNS.getServiceInfo(str, str2, z, j);
                    }
                });
            }
            ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(arrayList.size(), new NamedThreadFactory("JmmDNS.getServiceInfos"));
            try {
                List<Future> listEmptyList = Collections.emptyList();
                try {
                    listEmptyList = executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool.invokeAll(arrayList, j + 100, TimeUnit.MILLISECONDS);
                } catch (InterruptedException e) {
                    String str3 = TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Interrupted ");
                    sb.append(e);
                    JmdnsLogger.debug(str3, StringBuilderCache.release(sb));
                    ThreadMethodProxy.currentThread().interrupt();
                }
                for (Future future : listEmptyList) {
                    if (!future.isCancelled()) {
                        try {
                            ServiceInfo serviceInfo = (ServiceInfo) future.get();
                            if (serviceInfo != null) {
                                hashSet.add(serviceInfo);
                            }
                        } catch (InterruptedException e2) {
                            String str4 = TAG;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("Interrupted ");
                            sb2.append(e2);
                            JmdnsLogger.debug(str4, StringBuilderCache.release(sb2));
                            ThreadMethodProxy.currentThread().interrupt();
                        } catch (ExecutionException e3) {
                            JmdnsLogger.warn(TAG, "Exception ", e3);
                        }
                    }
                }
            } finally {
                executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool.shutdown();
            }
        }
        return (ServiceInfo[]) hashSet.toArray(new ServiceInfo[hashSet.size()]);
    }
}
