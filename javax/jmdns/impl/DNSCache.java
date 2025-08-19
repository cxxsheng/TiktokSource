package javax.jmdns.impl;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.jmdns.impl.constants.DNSRecordClass;
import javax.jmdns.impl.constants.DNSRecordType;
import javax.jmdns.logger.JmdnsLogger;

/* loaded from: classes43.dex */
public class DNSCache extends ConcurrentHashMap<String, List<DNSEntry>> {
    public static final String TAG = "DNSCache";
    public static final long serialVersionUID = 3024739453186759259L;

    public DNSCache() {
        this(1024);
    }

    @Override // java.util.AbstractMap
    public Object clone() {
        return new DNSCache(this);
    }

    public Collection<DNSEntry> allValues() {
        ArrayList arrayList = new ArrayList();
        for (List<DNSEntry> list : values()) {
            if (list != null) {
                arrayList.addAll(list);
            }
        }
        return arrayList;
    }

    public void logCachedContent() {
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cached DNSEntries: ");
        sb.append(this);
        JmdnsLogger.verbose(str, StringBuilderCache.release(sb));
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap
    public synchronized String toString() {
        StringBuilder sb;
        sb = new StringBuilder(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        sb.append("\n\t---- cache ----");
        for (Map.Entry<String, List<DNSEntry>> entry : entrySet()) {
            sb.append("\n\n\t\tname '");
            sb.append(entry.getKey());
            sb.append('\'');
            List<DNSEntry> value = entry.getValue();
            if (value != null && !value.isEmpty()) {
                synchronized (value) {
                    for (DNSEntry dNSEntry : value) {
                        sb.append("\n\t\t\t");
                        sb.append(dNSEntry.toString());
                    }
                }
            } else {
                sb.append(" : no entries");
            }
        }
        return sb.toString();
    }

    public DNSCache(int i) {
        super(i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DNSCache(DNSCache dNSCache) {
        int size;
        if (dNSCache != null) {
            size = dNSCache.size();
        } else {
            size = 1024;
        }
        this(size);
        if (dNSCache != null) {
            putAll(dNSCache);
        }
    }

    private Collection<? extends DNSEntry> _getDNSEntryList(String str) {
        String lowerCase;
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.getDefault());
        } else {
            lowerCase = null;
        }
        return get(lowerCase);
    }

    public Collection<? extends DNSEntry> getDNSEntryList(String str) {
        ArrayList arrayList;
        Collection<? extends DNSEntry> collection_getDNSEntryList = _getDNSEntryList(str);
        if (collection_getDNSEntryList != null) {
            synchronized (collection_getDNSEntryList) {
                arrayList = new ArrayList(collection_getDNSEntryList);
            }
            return arrayList;
        }
        return Collections.emptyList();
    }

    public boolean addDNSEntry(DNSEntry dNSEntry) {
        if (dNSEntry != null) {
            List<DNSEntry> list = get(dNSEntry.getKey());
            if (list == null) {
                putIfAbsent(dNSEntry.getKey(), new ArrayList());
                list = get(dNSEntry.getKey());
            }
            synchronized (list) {
                list.add(dNSEntry);
            }
            return true;
        }
        return false;
    }

    public DNSEntry getDNSEntry(DNSEntry dNSEntry) {
        Collection<? extends DNSEntry> collection_getDNSEntryList;
        DNSEntry dNSEntry2 = null;
        if (dNSEntry == null || (collection_getDNSEntryList = _getDNSEntryList(dNSEntry.getKey())) == null) {
            return null;
        }
        synchronized (collection_getDNSEntryList) {
            Iterator<? extends DNSEntry> it = collection_getDNSEntryList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                DNSEntry next = it.next();
                if (next.isSameEntry(dNSEntry)) {
                    dNSEntry2 = next;
                    break;
                }
            }
        }
        return dNSEntry2;
    }

    public boolean removeDNSEntry(DNSEntry dNSEntry) {
        List<DNSEntry> list;
        boolean zRemove = false;
        if (dNSEntry != null && (list = get(dNSEntry.getKey())) != null) {
            synchronized (list) {
                zRemove = list.remove(dNSEntry);
            }
            if (zRemove && list.isEmpty()) {
                remove(dNSEntry.getKey());
            }
        }
        return zRemove;
    }

    public boolean replaceDNSEntry(DNSEntry dNSEntry, DNSEntry dNSEntry2) {
        if (dNSEntry != null && dNSEntry2 != null && dNSEntry.getKey().equals(dNSEntry2.getKey())) {
            List<DNSEntry> list = get(dNSEntry.getKey());
            if (list == null) {
                putIfAbsent(dNSEntry.getKey(), new ArrayList());
                list = get(dNSEntry.getKey());
            }
            synchronized (list) {
                list.remove(dNSEntry2);
                list.add(dNSEntry);
            }
            return true;
        }
        return false;
    }

    public Collection<? extends DNSEntry> getDNSEntryList(String str, DNSRecordType dNSRecordType, DNSRecordClass dNSRecordClass) {
        ArrayList arrayList;
        Collection<? extends DNSEntry> collection_getDNSEntryList = _getDNSEntryList(str);
        if (collection_getDNSEntryList != null) {
            synchronized (collection_getDNSEntryList) {
                arrayList = new ArrayList(collection_getDNSEntryList);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    DNSEntry dNSEntry = (DNSEntry) it.next();
                    if (!dNSEntry.matchRecordType(dNSRecordType) || !dNSEntry.matchRecordClass(dNSRecordClass)) {
                        it.remove();
                    }
                }
            }
            return arrayList;
        }
        return Collections.emptyList();
    }

    public DNSEntry getDNSEntry(String str, DNSRecordType dNSRecordType, DNSRecordClass dNSRecordClass) {
        Collection<? extends DNSEntry> collection_getDNSEntryList = _getDNSEntryList(str);
        DNSEntry dNSEntry = null;
        if (collection_getDNSEntryList == null) {
            return null;
        }
        synchronized (collection_getDNSEntryList) {
            Iterator<? extends DNSEntry> it = collection_getDNSEntryList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                DNSEntry next = it.next();
                if (next.matchRecordType(dNSRecordType) && next.matchRecordClass(dNSRecordClass)) {
                    dNSEntry = next;
                    break;
                }
            }
        }
        return dNSEntry;
    }
}
