package org.bouncycastle.cert.dane.fetcher;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import javax.naming.Binding;
import javax.naming.NamingEnumeration;
import javax.naming.NamingException;
import javax.naming.directory.Attribute;
import javax.naming.directory.DirContext;
import javax.naming.directory.InitialDirContext;
import org.bouncycastle.cert.dane.DANEEntry;
import org.bouncycastle.cert.dane.DANEEntryFetcher;
import org.bouncycastle.cert.dane.DANEEntryFetcherFactory;
import org.bouncycastle.cert.dane.DANEException;

/* loaded from: classes41.dex */
public class JndiDANEFetcherFactory implements DANEEntryFetcherFactory {
    public List dnsServerList = new ArrayList();
    public boolean isAuthoritative;

    public void addEntries(List list, String str, Attribute attribute) throws DANEException {
        for (int i = 0; i != attribute.size(); i++) {
            byte[] bArr = (byte[]) attribute.get(i);
            if (DANEEntry.isValidCertificate(bArr)) {
                try {
                    list.add(new DANEEntry(str, bArr));
                } catch (IOException e) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Exception parsing entry: ");
                    sb.append(e.getMessage());
                    throw new DANEException(StringBuilderCache.release(sb), e);
                }
            }
        }
    }

    @Override // org.bouncycastle.cert.dane.DANEEntryFetcherFactory
    public DANEEntryFetcher build(final String str) {
        final Hashtable hashtable = new Hashtable();
        hashtable.put("java.naming.factory.initial", "com.sun.jndi.dns.DnsContextFactory");
        hashtable.put("java.naming.authoritative", this.isAuthoritative ? "true" : "false");
        if (this.dnsServerList.size() > 0) {
            StringBuffer stringBuffer = new StringBuffer();
            Iterator it = this.dnsServerList.iterator();
            while (it.hasNext()) {
                if (stringBuffer.length() > 0) {
                    stringBuffer.append(" ");
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("dns://");
                sb.append(it.next());
                stringBuffer.append(StringBuilderCache.release(sb));
            }
            hashtable.put("java.naming.provider.url", stringBuffer.toString());
        }
        return new DANEEntryFetcher() { // from class: org.bouncycastle.cert.dane.fetcher.JndiDANEFetcherFactory.1
            @Override // org.bouncycastle.cert.dane.DANEEntryFetcher
            public List getEntries() throws DANEException {
                ArrayList arrayList = new ArrayList();
                try {
                    InitialDirContext initialDirContext = new InitialDirContext(hashtable);
                    if (str.indexOf("_smimecert.") > 0) {
                        Attribute attribute = initialDirContext.getAttributes(str, new String[]{"53"}).get("53");
                        if (attribute != null) {
                            JndiDANEFetcherFactory.this.addEntries(arrayList, str, attribute);
                            return arrayList;
                        }
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("_smimecert.");
                        sb2.append(str);
                        NamingEnumeration namingEnumerationListBindings = initialDirContext.listBindings(StringBuilderCache.release(sb2));
                        while (namingEnumerationListBindings.hasMore()) {
                            DirContext dirContext = (DirContext) ((Binding) namingEnumerationListBindings.next()).getObject();
                            Attribute attribute2 = initialDirContext.getAttributes(dirContext.getNameInNamespace().substring(1, dirContext.getNameInNamespace().length() - 1), new String[]{"53"}).get("53");
                            if (attribute2 != null) {
                                String nameInNamespace = dirContext.getNameInNamespace();
                                JndiDANEFetcherFactory.this.addEntries(arrayList, nameInNamespace.substring(1, nameInNamespace.length() - 1), attribute2);
                            }
                        }
                    }
                    return arrayList;
                } catch (NamingException e) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Exception dealing with DNS: ");
                    sb3.append(e.getMessage());
                    throw new DANEException(StringBuilderCache.release(sb3), e);
                }
            }
        };
    }

    public JndiDANEFetcherFactory setAuthoritative(boolean z) {
        this.isAuthoritative = z;
        return this;
    }

    public JndiDANEFetcherFactory usingDNSServer(String str) {
        this.dnsServerList.add(str);
        return this;
    }
}
