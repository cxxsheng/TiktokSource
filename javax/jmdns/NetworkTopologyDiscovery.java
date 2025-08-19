package javax.jmdns;

import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.concurrent.atomic.AtomicReference;
import javax.jmdns.impl.NetworkTopologyDiscoveryImpl;

/* loaded from: classes43.dex */
public interface NetworkTopologyDiscovery {
    InetAddress[] getInetAddresses();

    void lockInetAddress(InetAddress inetAddress);

    void unlockInetAddress(InetAddress inetAddress);

    boolean useInetAddress(NetworkInterface networkInterface, InetAddress inetAddress);

    public static final class Factory {
        public static final AtomicReference<ClassDelegate> _databaseClassDelegate = new AtomicReference<>();
        public static volatile NetworkTopologyDiscovery _instance;

        public interface ClassDelegate {
            NetworkTopologyDiscovery newNetworkTopologyDiscovery();
        }

        public static ClassDelegate classDelegate() {
            return _databaseClassDelegate.get();
        }

        public static NetworkTopologyDiscovery getInstance() {
            if (_instance == null) {
                synchronized (Factory.class) {
                    if (_instance == null) {
                        _instance = newNetworkTopologyDiscovery();
                    }
                }
            }
            return _instance;
        }

        public static NetworkTopologyDiscovery newNetworkTopologyDiscovery() {
            NetworkTopologyDiscovery networkTopologyDiscoveryNewNetworkTopologyDiscovery;
            ClassDelegate classDelegate = _databaseClassDelegate.get();
            if (classDelegate != null && (networkTopologyDiscoveryNewNetworkTopologyDiscovery = classDelegate.newNetworkTopologyDiscovery()) != null) {
                return networkTopologyDiscoveryNewNetworkTopologyDiscovery;
            }
            return new NetworkTopologyDiscoveryImpl();
        }

        public static void setClassDelegate(ClassDelegate classDelegate) {
            _databaseClassDelegate.set(classDelegate);
        }
    }
}
