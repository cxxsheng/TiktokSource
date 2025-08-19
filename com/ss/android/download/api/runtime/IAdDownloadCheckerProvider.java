package com.ss.android.download.api.runtime;

import com.ss.android.socialbase.downloader.model.DownloadInfo;

/* loaded from: classes35.dex */
public interface IAdDownloadCheckerProvider {
    boolean checkBasicMode();

    boolean installInterceptChecker(boolean z);

    boolean isAppBackground();

    boolean isOpenUpgradeChecker();

    boolean packageChannelNeedHandleChecker(DownloadInfo downloadInfo);
}
