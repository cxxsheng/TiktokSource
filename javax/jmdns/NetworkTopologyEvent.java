package javax.jmdns;

import java.net.InetAddress;
import java.util.EventObject;

/* loaded from: classes43.dex */
public abstract class NetworkTopologyEvent extends EventObject {
    public static final long serialVersionUID = -8630033521752540987L;

    public abstract JmDNS getDNS();

    public abstract InetAddress getInetAddress();

    public NetworkTopologyEvent(Object obj) {
        super(obj);
    }
}
