package com.ss.android.socialbase.downloader.segment;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes35.dex */
public class UrlRecord {
    public final AtomicLong downloadBytes;
    public int failedTimes;
    public int hashCode;
    public final String ip;
    public final String ipFamily;
    public boolean isCurrentFailed;
    public final boolean isMainUrl;
    public String key;
    public final List<SegmentReader> readers;
    public final String url;

    public synchronized boolean isCurrentFailed() {
        return this.isCurrentFailed;
    }

    public synchronized int getCurrentUsers() {
        return this.readers.size();
    }

    public synchronized void recordFailed() {
        this.failedTimes++;
        this.isCurrentFailed = true;
    }

    public synchronized void recordSucceed() {
        this.isCurrentFailed = false;
    }

    public long getDownloadBytes() {
        long readingBytes = this.downloadBytes.get();
        Iterator<SegmentReader> it = this.readers.iterator();
        while (it.hasNext()) {
            readingBytes += it.next().getReadingBytes();
        }
        return readingBytes;
    }

    public int hashCode() {
        if (this.hashCode == 0) {
            this.hashCode = getKey().hashCode();
        }
        return this.hashCode;
    }

    private String getKey() {
        if (this.key == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.url);
            sb.append("_");
            String str = this.ip;
            if (str == null) {
                str = "";
            }
            sb.append(str);
            sb.append("_");
            sb.append(this.isMainUrl);
            this.key = StringBuilderCache.release(sb);
        }
        return this.key;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UrlRecord{url='");
        sb.append(this.url);
        sb.append('\'');
        sb.append(", ip='");
        sb.append(this.ip);
        sb.append('\'');
        sb.append(", ipFamily='");
        sb.append(this.ipFamily);
        sb.append('\'');
        sb.append(", isMainUrl=");
        sb.append(this.isMainUrl);
        sb.append(", failedTimes=");
        sb.append(this.failedTimes);
        sb.append(", isCurrentFailed=");
        sb.append(this.isCurrentFailed);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void increaseDownloadBytes(long j) {
        this.downloadBytes.addAndGet(j);
    }

    public synchronized void recordUse(SegmentReader segmentReader) {
        this.readers.add(segmentReader);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UrlRecord)) {
            return false;
        }
        return getKey().equals(((UrlRecord) obj).getKey());
    }

    public synchronized void recordUnUse(SegmentReader segmentReader) {
        try {
            this.readers.remove(segmentReader);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.segment.UrlRecord", "recordUnUse", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    private String getIpFamily(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                int iLastIndexOf = str.lastIndexOf(".");
                if (iLastIndexOf > 0 && iLastIndexOf < str.length()) {
                    return str.substring(0, iLastIndexOf);
                }
                return null;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.segment.UrlRecord", "getIpFamily", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return null;
            }
        }
        return null;
    }

    public UrlRecord(String str, String str2) {
        this.readers = new ArrayList();
        this.downloadBytes = new AtomicLong();
        this.url = str;
        this.isMainUrl = false;
        this.ip = str2;
        this.ipFamily = getIpFamily(str2);
    }

    public UrlRecord(String str, boolean z) {
        this.readers = new ArrayList();
        this.downloadBytes = new AtomicLong();
        this.url = str;
        this.isMainUrl = z;
        this.ip = null;
        this.ipFamily = null;
    }
}
