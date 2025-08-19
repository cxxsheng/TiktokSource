package com.ss.android.socialbase.downloader.service;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.downloader.IDownloadIdGenerator;
import com.ss.android.socialbase.downloader.file.DownloadFileUtils;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes35.dex */
public class DownloadIdGeneratorService implements IDownloadIdGeneratorService {
    public IDownloadIdGenerator mDownloadIdGenerator;

    @Override // com.ss.android.socialbase.downloader.service.IDownloadIdGeneratorService, com.ss.android.socialbase.downloader.downloader.IDownloadIdGenerator
    public boolean isDefaultIdGenerator() {
        if (this.mDownloadIdGenerator == null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.socialbase.downloader.service.IDownloadIdGeneratorService
    public void setDownloadIdGenerator(IDownloadIdGenerator iDownloadIdGenerator) {
        this.mDownloadIdGenerator = iDownloadIdGenerator;
    }

    @Override // com.ss.android.socialbase.downloader.service.IDownloadIdGeneratorService
    public int generate(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return 0;
        }
        String taskKey = downloadInfo.getTaskKey();
        if (TextUtils.isEmpty(taskKey)) {
            taskKey = downloadInfo.getUrl();
        }
        return generate(taskKey, downloadInfo.getSavePath());
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadIdGenerator
    public int generate(String str, String str2) {
        IDownloadIdGenerator iDownloadIdGenerator = this.mDownloadIdGenerator;
        if (iDownloadIdGenerator != null) {
            return iDownloadIdGenerator.generate(str, str2);
        }
        return generateImpl(str, str2);
    }

    private int generateImpl(String str, String str2) throws NoSuchAlgorithmException {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return 0;
        }
        if (DownloadFileUtils.isMediaUri(str2)) {
            str2 = DownloadFileUtils.getContentUriString(str2);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_");
        sb.append(str2);
        String strMd5Hex = DownloadUtils.md5Hex(StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(strMd5Hex)) {
            return 0;
        }
        return strMd5Hex.hashCode();
    }
}
