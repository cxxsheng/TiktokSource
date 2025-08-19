package okhttp3.internal.connection;

import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;
import okhttp3.Address;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.HttpUrl;
import okhttp3.Route;
import okhttp3.internal.Util;
import okhttp3.ttnet.TTConfigManager;
import okhttp3.ttnet.TTNetDnsResult;

/* loaded from: classes41.dex */
public final class RouteSelector {
    public final Address address;
    public final Call call;
    public String dnsInfoJson;
    public final EventListener eventListener;
    public int hijackedError;
    public int nextProxyIndex;
    public final RouteDatabase routeDatabase;
    public List<Proxy> proxies = Collections.emptyList();
    public List<InetSocketAddress> inetSocketAddresses = Collections.emptyList();
    public final List<Route> postponedRoutes = new ArrayList();

    /* renamed from: okhttp3_internal_connection_RouteSelector_-1802895518_java_net_InetAddress_getHostAddress, reason: not valid java name */
    public static String m3604xbe26a2cd(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1802895518);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String hostAddress = inetAddress.getHostAddress();
        heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, hostAddress, extraInfo, true);
        return hostAddress;
    }

    public static final class Selection {
        public boolean isQuickTestPhase;
        public int nextRouteIndex;
        public final List<Route> routes;

        public boolean isQuickTestPhase() {
            return this.isQuickTestPhase;
        }

        public List<Route> getAll() {
            return new ArrayList(this.routes);
        }

        public boolean hasNext() {
            if (this.isQuickTestPhase && this.nextRouteIndex == this.routes.size()) {
                this.nextRouteIndex = 0;
                this.isQuickTestPhase = false;
            }
            if (this.nextRouteIndex >= this.routes.size()) {
                return false;
            }
            return true;
        }

        public Route next() {
            if (hasNext()) {
                List<Route> list = this.routes;
                int i = this.nextRouteIndex;
                this.nextRouteIndex = i + 1;
                return list.get(i);
            }
            throw new NoSuchElementException();
        }

        public void setIsQuickTestPhase(boolean z) {
            this.isQuickTestPhase = z;
        }

        public Selection(List<Route> list) {
            this.routes = list;
            if (list.size() < TTConfigManager.inst().getTriplicateIpNumbers()) {
                ArrayList arrayList = new ArrayList(list);
                list.addAll(arrayList);
                list.addAll(arrayList);
                this.isQuickTestPhase = true;
            }
            if (list.size() > 1) {
                this.isQuickTestPhase = true;
            }
        }
    }

    private boolean hasNextProxy() {
        if (this.nextProxyIndex < this.proxies.size()) {
            return true;
        }
        return false;
    }

    public boolean hasNext() {
        if (!hasNextProxy() && this.postponedRoutes.isEmpty()) {
            return false;
        }
        return true;
    }

    private Proxy nextProxy() throws SocketException, UnknownHostException {
        if (hasNextProxy()) {
            List<Proxy> list = this.proxies;
            int i = this.nextProxyIndex;
            this.nextProxyIndex = i + 1;
            Proxy proxy = list.get(i);
            resetNextInetSocketAddress(proxy);
            return proxy;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No route to ");
        sb.append(this.address.url().host());
        sb.append("; exhausted proxy configurations: ");
        sb.append(this.proxies);
        throw new SocketException(StringBuilderCache.release(sb));
    }

    public Selection next() throws SocketException, UnknownHostException {
        if (hasNext()) {
            ArrayList arrayList = new ArrayList();
            while (hasNextProxy()) {
                Proxy proxyNextProxy = nextProxy();
                int size = this.inetSocketAddresses.size();
                for (int i = 0; i < size; i++) {
                    Route route = new Route(this.address, proxyNextProxy, this.inetSocketAddresses.get(i), this.dnsInfoJson);
                    if (this.routeDatabase.shouldPostpone(route)) {
                        this.postponedRoutes.add(route);
                    } else {
                        arrayList.add(route);
                    }
                }
                if (!arrayList.isEmpty()) {
                    break;
                }
            }
            if (arrayList.isEmpty()) {
                arrayList.addAll(this.postponedRoutes);
                this.postponedRoutes.clear();
            }
            return new Selection(arrayList);
        }
        throw new NoSuchElementException();
    }

    public static String getHostString(InetSocketAddress inetSocketAddress) {
        InetAddress address = inetSocketAddress.getAddress();
        if (address == null) {
            return inetSocketAddress.getHostName();
        }
        return m3604xbe26a2cd(address);
    }

    public void resetNextProxy(int i) {
        resetNextProxy(this.address.url(), this.address.proxy());
        this.inetSocketAddresses.clear();
        this.postponedRoutes.clear();
        this.hijackedError = i;
        this.dnsInfoJson = null;
    }

    private void resetNextInetSocketAddress(Proxy proxy) throws SocketException, UnknownHostException {
        String strHost;
        int iPort;
        this.inetSocketAddresses = new ArrayList();
        if (proxy.type() != Proxy.Type.DIRECT && proxy.type() != Proxy.Type.SOCKS) {
            SocketAddress socketAddressAddress = proxy.address();
            if (socketAddressAddress instanceof InetSocketAddress) {
                InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                strHost = getHostString(inetSocketAddress);
                iPort = inetSocketAddress.getPort();
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Proxy.address() is not an InetSocketAddress: ");
                sb.append(socketAddressAddress.getClass());
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        } else {
            strHost = this.address.url().host();
            iPort = this.address.url().port();
        }
        if (iPort >= 1 && iPort <= 65535) {
            if (proxy.type() == Proxy.Type.SOCKS) {
                this.inetSocketAddresses.add(InetSocketAddress.createUnresolved(strHost, iPort));
                return;
            }
            this.eventListener.dnsStart(this.call, strHost);
            List<InetAddress> arrayList = new ArrayList<>();
            String dnsInfoJson = null;
            if (this.address.ttnetDns() != null) {
                TTNetDnsResult tTNetDnsResultLookup = this.address.ttnetDns().lookup(strHost, this.hijackedError);
                if (tTNetDnsResultLookup != null) {
                    arrayList = tTNetDnsResultLookup.getInetAddressList();
                    dnsInfoJson = tTNetDnsResultLookup.getDnsInfoJson();
                }
                this.eventListener.dnsEnd(this.call, strHost, arrayList, dnsInfoJson);
                this.dnsInfoJson = dnsInfoJson;
                if (arrayList.isEmpty()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(this.address.ttnetDns());
                    sb2.append(" returned no addresses for ");
                    sb2.append(strHost);
                    throw new UnknownHostException(StringBuilderCache.release(sb2));
                }
            } else {
                arrayList = this.address.dns().lookup(strHost);
                this.eventListener.dnsEnd(this.call, strHost, arrayList, null);
                if (arrayList.isEmpty()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(this.address.dns());
                    sb3.append(" returned no addresses for ");
                    sb3.append(strHost);
                    throw new UnknownHostException(StringBuilderCache.release(sb3));
                }
            }
            this.eventListener.dnsEnd(this.call, strHost, arrayList);
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.inetSocketAddresses.add(new InetSocketAddress(arrayList.get(i), iPort));
            }
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("No route to ");
        sb4.append(strHost);
        sb4.append(Constants.COLON_SEPARATOR);
        sb4.append(iPort);
        sb4.append("; port is out of range");
        throw new SocketException(StringBuilderCache.release(sb4));
    }

    private void resetNextProxy(HttpUrl httpUrl, Proxy proxy) {
        List<Proxy> listImmutableList;
        if (proxy != null) {
            this.proxies = Collections.singletonList(proxy);
        } else {
            List<Proxy> listSelect = this.address.proxySelector().select(httpUrl.uri());
            if (listSelect != null && !listSelect.isEmpty()) {
                listImmutableList = Util.immutableList(listSelect);
            } else {
                listImmutableList = Util.immutableList(Proxy.NO_PROXY);
            }
            this.proxies = listImmutableList;
        }
        this.nextProxyIndex = 0;
    }

    public void connectFailed(Route route, IOException iOException) {
        if (route.proxy().type() != Proxy.Type.DIRECT && this.address.proxySelector() != null) {
            this.address.proxySelector().connectFailed(this.address.url().uri(), route.proxy().address(), iOException);
        }
        this.routeDatabase.failed(route);
    }

    public RouteSelector(Address address, RouteDatabase routeDatabase, Call call, EventListener eventListener) {
        this.address = address;
        this.routeDatabase = routeDatabase;
        this.call = call;
        this.eventListener = eventListener;
        resetNextProxy(address.url(), address.proxy());
    }
}
