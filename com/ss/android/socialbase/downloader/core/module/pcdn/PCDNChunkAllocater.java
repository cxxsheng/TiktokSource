package com.ss.android.socialbase.downloader.core.module.pcdn;

import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.utils.DownloadHelper;

/* loaded from: classes35.dex */
public class PCDNChunkAllocater {
    public DownloadInfo mDownloadInfo;
    public int mIndex;
    public long mMaxChunkLength;
    public long mStartOffset;

    public PCDNChunk obtainPCDNChunk() {
        synchronized (this) {
            if (this.mStartOffset >= this.mDownloadInfo.getTotalBytes()) {
                return null;
            }
            PCDNChunk pCDNChunk = new PCDNChunk();
            pCDNChunk.mIndex = this.mIndex;
            long j = this.mStartOffset;
            pCDNChunk.mStartOffset = j;
            long j2 = (j + this.mMaxChunkLength) - 1;
            if (j2 < this.mDownloadInfo.getTotalBytes()) {
                pCDNChunk.mEndOffset = j2;
            } else {
                pCDNChunk.mEndOffset = (this.mDownloadInfo.getStartOffset() + this.mDownloadInfo.getTotalBytes()) - 1;
            }
            this.mStartOffset += this.mMaxChunkLength;
            this.mIndex++;
            return pCDNChunk;
        }
    }

    public PCDNChunkAllocater(DownloadInfo downloadInfo, long j) {
        this.mDownloadInfo = downloadInfo;
        this.mMaxChunkLength = j;
        this.mStartOffset = DownloadHelper.getFirstOffset(downloadInfo) + downloadInfo.getStartOffset();
    }
}
