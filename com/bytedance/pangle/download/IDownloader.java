package com.bytedance.pangle.download;

import android.content.Context;
import java.util.List;

/* loaded from: classes3.dex */
public interface IDownloader {
    void downloader(Context context, String str, String str2, boolean z, String str3, int i, String str4, List<String> list, IZeusDownloadListener iZeusDownloadListener, IZeusDownloadInterceptor iZeusDownloadInterceptor);
}
