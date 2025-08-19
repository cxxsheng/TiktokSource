package com.ss.android.socialbase.downloader.service;

import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.HttpHeader;
import com.ss.android.socialbase.downloader.network.IDownloadHttpConnection;
import java.util.List;

/* loaded from: classes35.dex */
public interface IDownloadNetworkService {

    public static class DefaultDownloadNetworkService implements IDownloadNetworkService {
        @Override // com.ss.android.socialbase.downloader.service.IDownloadNetworkService
        public IDownloadHttpConnection downloadWithConnection(boolean z, int i, String str, String str2, List<HttpHeader> list, int i2, boolean z2, DownloadInfo downloadInfo) {
            return null;
        }

        @Override // com.ss.android.socialbase.downloader.service.IDownloadNetworkService
        public IDownloadHttpConnection downloadWithConnection(boolean z, int i, String str, List<HttpHeader> list) {
            return null;
        }
    }

    IDownloadHttpConnection downloadWithConnection(boolean z, int i, String str, String str2, List<HttpHeader> list, int i2, boolean z2, DownloadInfo downloadInfo);

    IDownloadHttpConnection downloadWithConnection(boolean z, int i, String str, List<HttpHeader> list);
}
