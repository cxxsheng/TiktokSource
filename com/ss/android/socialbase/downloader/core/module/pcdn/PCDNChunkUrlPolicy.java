package com.ss.android.socialbase.downloader.core.module.pcdn;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes35.dex */
public class PCDNChunkUrlPolicy {
    public int mType;
    public List<String> mCdnUrls = new ArrayList();
    public List<String> mPcdnUrls = new ArrayList();
    public int mCdnIndex = -1;
    public int mPcdnIndex = -1;

    public boolean isPCDN() {
        if (this.mType == 1) {
            return true;
        }
        return false;
    }

    public PCDNChunkUrlPolicy copy() {
        PCDNChunkUrlPolicy pCDNChunkUrlPolicy = new PCDNChunkUrlPolicy(this.mPcdnUrls, this.mCdnUrls);
        pCDNChunkUrlPolicy.mType = this.mType;
        pCDNChunkUrlPolicy.mPcdnIndex = this.mPcdnIndex;
        pCDNChunkUrlPolicy.mCdnIndex = this.mCdnIndex;
        return pCDNChunkUrlPolicy;
    }

    public boolean switchToCdn() {
        if (!this.mCdnUrls.isEmpty() && this.mType != 2) {
            this.mType = 2;
            return true;
        }
        return false;
    }

    public String obtainUrl() {
        int i = this.mType;
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            if (this.mCdnIndex < 0) {
                this.mCdnIndex = 0;
            }
            List<String> list = this.mCdnUrls;
            return list.get(this.mCdnIndex % list.size());
        }
        if (this.mPcdnIndex < 0) {
            this.mPcdnIndex = 0;
        }
        List<String> list2 = this.mPcdnUrls;
        return list2.get(this.mPcdnIndex % list2.size());
    }

    public void onError() {
        if (isPCDN() && !this.mPcdnUrls.isEmpty() && (this.mPcdnIndex < this.mPcdnUrls.size() - 1 || this.mCdnUrls.isEmpty())) {
            this.mPcdnIndex++;
        } else if (!this.mCdnUrls.isEmpty()) {
            this.mCdnIndex++;
            this.mType = 2;
        }
    }

    public PCDNChunkUrlPolicy(List<String> list, List<String> list2) {
        if (list != null && !list.isEmpty()) {
            this.mPcdnUrls.addAll(list);
        }
        if (list2 != null && !list2.isEmpty()) {
            this.mCdnUrls.addAll(list2);
        }
        if (!this.mPcdnUrls.isEmpty()) {
            this.mType = 1;
        } else {
            this.mType = 2;
        }
    }
}
