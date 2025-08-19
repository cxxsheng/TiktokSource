package com.ss.android.downloadlib.addownload.compliance;

import android.text.TextUtils;
import com.ss.android.downloadlib.addownload.compliance.ComplianceResult;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.socialbase.downloader.utils.LruCache;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

/* loaded from: classes35.dex */
public class ComplianceResultCache extends LruCache<Long, ComplianceResult> {
    public static volatile ComplianceResultCache INSTANCE;

    public ComplianceResultCache() {
        super(16, 16);
    }

    public static ComplianceResultCache getInstance() {
        if (INSTANCE == null) {
            synchronized (ComplianceResultCache.class) {
                if (INSTANCE == null) {
                    INSTANCE = new ComplianceResultCache();
                }
            }
        }
        return INSTANCE;
    }

    @Override // com.ss.android.socialbase.downloader.utils.LruCache, java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<Long, ComplianceResult> entry) {
        return super.removeEldestEntry(entry);
    }

    public ComplianceResult getComplianceResult(long j) {
        return get(Long.valueOf(j));
    }

    public static long getResultId(String str) throws NoSuchAlgorithmException {
        if (TextUtils.isEmpty(DownloadUtils.md5Hex(str))) {
            return 0L;
        }
        return r1.hashCode();
    }

    public ComplianceResult.AuthInfo getAuthInfo(long j) {
        if (getComplianceResult(j) == null) {
            return null;
        }
        return getComplianceResult(j).getAuthInfo();
    }

    public long getCId(long j) {
        if (getComplianceResult(j) == null) {
            return 0L;
        }
        return getComplianceResult(j).getId();
    }

    public ComplianceResult getComplianceResult(String str) {
        return getComplianceResult(getResultId(str));
    }

    public void removeComplianceResult(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        remove(Long.valueOf(getResultId(str)));
    }

    public void putComplianceResult(String str, ComplianceResult complianceResult) {
        if (complianceResult != null && !TextUtils.isEmpty(str)) {
            put(Long.valueOf(getResultId(str)), complianceResult);
        }
    }
}
