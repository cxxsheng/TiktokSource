package okhttp3;

import com.bytedance.memoryx.StringBuilderCache;
import java.net.InetSocketAddress;
import java.net.Proxy;

/* loaded from: classes41.dex */
public final class Route {
    public final Address address;
    public final String dnsInfoJson;
    public final InetSocketAddress inetSocketAddress;
    public final Proxy proxy;

    public Address address() {
        return this.address;
    }

    public String dnsInfoJson() {
        return this.dnsInfoJson;
    }

    public Proxy proxy() {
        return this.proxy;
    }

    public InetSocketAddress socketAddress() {
        return this.inetSocketAddress;
    }

    public int hashCode() {
        return ((((527 + this.address.hashCode()) * 31) + this.proxy.hashCode()) * 31) + this.inetSocketAddress.hashCode();
    }

    public boolean requiresTunnel() {
        if (this.address.sslSocketFactory != null && this.proxy.type() == Proxy.Type.HTTP) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Route{");
        sb.append(this.inetSocketAddress);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    public boolean equals(Object obj) {
        if (obj instanceof Route) {
            Route route = (Route) obj;
            if (route.address.equals(this.address) && route.proxy.equals(this.proxy) && route.inetSocketAddress.equals(this.inetSocketAddress)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public Route(Address address, Proxy proxy, InetSocketAddress inetSocketAddress) {
        if (address != null) {
            if (proxy != null) {
                if (inetSocketAddress != null) {
                    this.address = address;
                    this.proxy = proxy;
                    this.inetSocketAddress = inetSocketAddress;
                    this.dnsInfoJson = null;
                    return;
                }
                throw new NullPointerException("inetSocketAddress == null");
            }
            throw new NullPointerException("proxy == null");
        }
        throw new NullPointerException("address == null");
    }

    public Route(Address address, Proxy proxy, InetSocketAddress inetSocketAddress, String str) {
        if (address != null) {
            if (proxy != null) {
                if (inetSocketAddress != null) {
                    this.address = address;
                    this.proxy = proxy;
                    this.inetSocketAddress = inetSocketAddress;
                    this.dnsInfoJson = str;
                    return;
                }
                throw new NullPointerException("inetSocketAddress == null");
            }
            throw new NullPointerException("proxy == null");
        }
        throw new NullPointerException("address == null");
    }
}
