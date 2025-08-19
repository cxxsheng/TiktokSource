package javax.jmdns.impl;

import java.net.InetAddress;
import javax.jmdns.JmDNS;
import javax.jmdns.NetworkTopologyEvent;
import javax.jmdns.NetworkTopologyListener;

/* loaded from: classes43.dex */
public class NetworkTopologyEventImpl extends NetworkTopologyEvent implements Cloneable {
    public static final long serialVersionUID = 1445606146153550463L;
    public final InetAddress _inetAddress;

    @Override // javax.jmdns.NetworkTopologyEvent
    public InetAddress getInetAddress() {
        return this._inetAddress;
    }

    public NetworkTopologyEventImpl clone() {
        return new NetworkTopologyEventImpl(getDNS(), getInetAddress());
    }

    @Override // javax.jmdns.NetworkTopologyEvent
    public JmDNS getDNS() {
        if (getSource() instanceof JmDNS) {
            return (JmDNS) getSource();
        }
        return null;
    }

    @Override // java.util.EventObject
    public String toString() {
        return "[" + getClass().getSimpleName() + '@' + System.identityHashCode(this) + "\n\tinetAddress: '" + getInetAddress() + "']";
    }

    public NetworkTopologyEventImpl(NetworkTopologyListener networkTopologyListener, InetAddress inetAddress) {
        super(networkTopologyListener);
        this._inetAddress = inetAddress;
    }

    public NetworkTopologyEventImpl(JmDNS jmDNS, InetAddress inetAddress) {
        super(jmDNS);
        this._inetAddress = inetAddress;
    }
}
