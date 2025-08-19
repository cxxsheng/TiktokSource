package javax.jmdns;

import java.io.Closeable;
import java.net.InetAddress;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import javax.jmdns.impl.JmmDNSImpl;

/* loaded from: classes43.dex */
public interface JmmDNS extends Closeable {
    void addNetworkTopologyListener(NetworkTopologyListener networkTopologyListener);

    void addServiceListener(String str, ServiceListener serviceListener);

    void addServiceTypeListener(ServiceTypeListener serviceTypeListener);

    JmDNS[] getDNS();

    String[] getHostNames();

    InetAddress[] getInetAddresses();

    InetAddress[] getInterfaces();

    String[] getNames();

    ServiceInfo[] getServiceInfos(String str, String str2);

    ServiceInfo[] getServiceInfos(String str, String str2, long j);

    ServiceInfo[] getServiceInfos(String str, String str2, boolean z);

    ServiceInfo[] getServiceInfos(String str, String str2, boolean z, long j);

    ServiceInfo[] list(String str);

    ServiceInfo[] list(String str, long j);

    Map<String, ServiceInfo[]> listBySubtype(String str);

    Map<String, ServiceInfo[]> listBySubtype(String str, long j);

    NetworkTopologyListener[] networkListeners();

    void registerService(ServiceInfo serviceInfo);

    void registerServiceType(String str);

    void removeNetworkTopologyListener(NetworkTopologyListener networkTopologyListener);

    void removeServiceListener(String str, ServiceListener serviceListener);

    void removeServiceTypeListener(ServiceTypeListener serviceTypeListener);

    void requestServiceInfo(String str, String str2);

    void requestServiceInfo(String str, String str2, long j);

    void requestServiceInfo(String str, String str2, boolean z);

    void requestServiceInfo(String str, String str2, boolean z, long j);

    void unregisterAllServices();

    void unregisterService(ServiceInfo serviceInfo);

    public static final class Factory {
        public static final AtomicReference<ClassDelegate> _databaseClassDelegate = new AtomicReference<>();
        public static volatile JmmDNS _instance;

        public interface ClassDelegate {
            JmmDNS newJmmDNS();
        }

        public static ClassDelegate classDelegate() {
            return _databaseClassDelegate.get();
        }

        public static void close() {
            synchronized (Factory.class) {
                _instance.close();
                _instance = null;
            }
        }

        public static JmmDNS getInstance() {
            JmmDNS jmmDNS;
            synchronized (Factory.class) {
                if (_instance == null) {
                    _instance = newJmmDNS();
                }
                jmmDNS = _instance;
            }
            return jmmDNS;
        }

        public static JmmDNS newJmmDNS() {
            JmmDNS jmmDNSNewJmmDNS;
            ClassDelegate classDelegate = _databaseClassDelegate.get();
            if (classDelegate != null && (jmmDNSNewJmmDNS = classDelegate.newJmmDNS()) != null) {
                return jmmDNSNewJmmDNS;
            }
            return new JmmDNSImpl();
        }

        public static void setClassDelegate(ClassDelegate classDelegate) {
            _databaseClassDelegate.set(classDelegate);
        }
    }
}
