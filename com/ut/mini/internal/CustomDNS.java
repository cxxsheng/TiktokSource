package com.ut.mini.internal;

/* loaded from: classes50.dex */
public class CustomDNS {
    public IDnsResolver a;

    public interface IDnsResolver {
        String[] resolveUrl(String str);
    }

    public static class a {
        public static final CustomDNS a = new CustomDNS();
    }

    public CustomDNS() {
    }

    public static CustomDNS instance() {
        return a.a;
    }

    public String[] resolveUrl(String str) {
        IDnsResolver iDnsResolver = this.a;
        if (iDnsResolver != null) {
            return iDnsResolver.resolveUrl(str);
        }
        return null;
    }

    public void setDnsResolver(IDnsResolver iDnsResolver) {
        this.a = iDnsResolver;
    }
}
