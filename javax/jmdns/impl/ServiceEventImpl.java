package javax.jmdns.impl;

import javax.jmdns.JmDNS;
import javax.jmdns.ServiceEvent;
import javax.jmdns.ServiceInfo;

/* loaded from: classes43.dex */
public class ServiceEventImpl extends ServiceEvent {
    public static final long serialVersionUID = 7107973622016897488L;
    public final ServiceInfo _info;
    public final String _name;
    public final String _type;

    @Override // javax.jmdns.ServiceEvent
    public ServiceInfo getInfo() {
        return this._info;
    }

    @Override // javax.jmdns.ServiceEvent
    public String getName() {
        return this._name;
    }

    @Override // javax.jmdns.ServiceEvent
    public String getType() {
        return this._type;
    }

    @Override // javax.jmdns.ServiceEvent
    public JmDNS getDNS() {
        return (JmDNS) getSource();
    }

    @Override // javax.jmdns.ServiceEvent
    public ServiceEventImpl clone() {
        return new ServiceEventImpl((JmDNSImpl) getDNS(), getType(), getName(), new ServiceInfoImpl(getInfo()));
    }

    @Override // java.util.EventObject
    public String toString() {
        return "[" + getClass().getSimpleName() + '@' + System.identityHashCode(this) + "\n\tname: '" + getName() + "' type: '" + getType() + "' info: '" + getInfo() + "']";
    }

    public ServiceEventImpl(JmDNSImpl jmDNSImpl, String str, String str2, ServiceInfo serviceInfo) {
        super(jmDNSImpl);
        this._type = str;
        this._name = str2;
        this._info = serviceInfo;
    }
}
