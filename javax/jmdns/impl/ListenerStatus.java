package javax.jmdns.impl;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.EventListener;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.jmdns.ServiceEvent;
import javax.jmdns.ServiceInfo;
import javax.jmdns.ServiceListener;
import javax.jmdns.ServiceTypeListener;
import javax.jmdns.logger.JmdnsLogger;

/* loaded from: classes43.dex */
public class ListenerStatus<T extends EventListener> {
    public final T _listener;
    public final boolean _synch;

    public T getListener() {
        return this._listener;
    }

    public boolean isSynchronous() {
        return this._synch;
    }

    public int hashCode() {
        return getListener().hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[Status for ");
        sb.append(getListener().toString());
        sb.append("]");
        return StringBuilderCache.release(sb);
    }

    public static class ServiceListenerStatus extends ListenerStatus<ServiceListener> {
        public static final String TAG = ServiceListenerStatus.class.getSimpleName();
        public final ConcurrentMap<String, ServiceInfo> _addedServices;

        @Override // javax.jmdns.impl.ListenerStatus
        public String toString() {
            StringBuilder sb = new StringBuilder(2048);
            sb.append("[Status for ");
            sb.append(getListener().toString());
            if (this._addedServices.isEmpty()) {
                sb.append(" no type event ");
            } else {
                sb.append(" (");
                for (String str : this._addedServices.keySet()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str);
                    sb2.append(", ");
                    sb.append(StringBuilderCache.release(sb2));
                }
                sb.append(") ");
            }
            sb.append("]");
            return sb.toString();
        }

        public void serviceAdded(ServiceEvent serviceEvent) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(serviceEvent.getName());
            sb.append(".");
            sb.append(serviceEvent.getType());
            if (this._addedServices.putIfAbsent(StringBuilderCache.release(sb), serviceEvent.getInfo().clone()) == null) {
                getListener().serviceAdded(serviceEvent);
                ServiceInfo info = serviceEvent.getInfo();
                if (info != null && info.hasData()) {
                    getListener().serviceResolved(serviceEvent);
                    return;
                }
                return;
            }
            String str = TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Service Added called for a service already added: ");
            sb2.append(serviceEvent);
            JmdnsLogger.debug(str, StringBuilderCache.release(sb2));
        }

        public void serviceRemoved(ServiceEvent serviceEvent) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(serviceEvent.getName());
            sb.append(".");
            sb.append(serviceEvent.getType());
            String strRelease = StringBuilderCache.release(sb);
            ConcurrentMap<String, ServiceInfo> concurrentMap = this._addedServices;
            if (concurrentMap.remove(strRelease, concurrentMap.get(strRelease))) {
                getListener().serviceRemoved(serviceEvent);
                return;
            }
            String str = TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Service Removed called for a service already removed: ");
            sb2.append(serviceEvent);
            JmdnsLogger.debug(str, StringBuilderCache.release(sb2));
        }

        public synchronized void serviceResolved(ServiceEvent serviceEvent) {
            ServiceInfo info = serviceEvent.getInfo();
            if (info != null && info.hasData()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(serviceEvent.getName());
                sb.append(".");
                sb.append(serviceEvent.getType());
                String strRelease = StringBuilderCache.release(sb);
                ServiceInfo serviceInfo = this._addedServices.get(strRelease);
                if (!_sameInfo(info, serviceInfo)) {
                    if (serviceInfo == null) {
                        if (this._addedServices.putIfAbsent(strRelease, info.clone()) == null) {
                            getListener().serviceResolved(serviceEvent);
                        }
                    } else if (this._addedServices.replace(strRelease, serviceInfo, info.clone())) {
                        getListener().serviceResolved(serviceEvent);
                    }
                } else {
                    String str = TAG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Service Resolved called for a service already resolved: ");
                    sb2.append(serviceEvent);
                    JmdnsLogger.debug(str, StringBuilderCache.release(sb2));
                }
            } else {
                String str2 = TAG;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Service Resolved called for an unresolved event: ");
                sb3.append(serviceEvent);
                JmdnsLogger.warn(str2, StringBuilderCache.release(sb3));
            }
        }

        public ServiceListenerStatus(ServiceListener serviceListener, boolean z) {
            super(serviceListener, z);
            this._addedServices = new ConcurrentHashMap(32);
        }

        public static final boolean _sameInfo(ServiceInfo serviceInfo, ServiceInfo serviceInfo2) {
            if (serviceInfo == null || serviceInfo2 == null || !serviceInfo.equals(serviceInfo2)) {
                return false;
            }
            byte[] textBytes = serviceInfo.getTextBytes();
            byte[] textBytes2 = serviceInfo2.getTextBytes();
            if (textBytes.length != textBytes2.length) {
                return false;
            }
            for (int i = 0; i < textBytes.length; i++) {
                if (textBytes[i] != textBytes2[i]) {
                    return false;
                }
            }
            if (!serviceInfo.hasSameAddresses(serviceInfo2)) {
                return false;
            }
            return true;
        }
    }

    public static class ServiceTypeListenerStatus extends ListenerStatus<ServiceTypeListener> {
        public static final String TAG = ServiceTypeListenerStatus.class.getSimpleName();
        public final ConcurrentMap<String, String> _addedTypes;

        @Override // javax.jmdns.impl.ListenerStatus
        public String toString() {
            StringBuilder sb = new StringBuilder(2048);
            sb.append("[Status for ");
            sb.append(getListener().toString());
            if (this._addedTypes.isEmpty()) {
                sb.append(" no type event ");
            } else {
                sb.append(" (");
                for (String str : this._addedTypes.keySet()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str);
                    sb2.append(", ");
                    sb.append(StringBuilderCache.release(sb2));
                }
                sb.append(") ");
            }
            sb.append("]");
            return sb.toString();
        }

        public void serviceTypeAdded(ServiceEvent serviceEvent) {
            if (this._addedTypes.putIfAbsent(serviceEvent.getType(), serviceEvent.getType()) == null) {
                getListener().serviceTypeAdded(serviceEvent);
                return;
            }
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Service Type Added called for a service type already added: ");
            sb.append(serviceEvent);
            JmdnsLogger.verbose(str, StringBuilderCache.release(sb));
        }

        public void subTypeForServiceTypeAdded(ServiceEvent serviceEvent) {
            if (this._addedTypes.putIfAbsent(serviceEvent.getType(), serviceEvent.getType()) == null) {
                getListener().subTypeForServiceTypeAdded(serviceEvent);
                return;
            }
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Service Sub Type Added called for a service sub type already added: ");
            sb.append(serviceEvent);
            JmdnsLogger.verbose(str, StringBuilderCache.release(sb));
        }

        public ServiceTypeListenerStatus(ServiceTypeListener serviceTypeListener, boolean z) {
            super(serviceTypeListener, z);
            this._addedTypes = new ConcurrentHashMap(32);
        }
    }

    public boolean equals(Object obj) {
        if ((obj instanceof ListenerStatus) && getListener().equals(((ListenerStatus) obj).getListener())) {
            return true;
        }
        return false;
    }

    public ListenerStatus(T t2, boolean z) {
        this._listener = t2;
        this._synch = z;
    }
}
