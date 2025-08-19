package com.ss.android.ugc.aweme.sticker.channel.download;

import android.os.Bundle;

/* loaded from: classes5.dex */
public interface IFileDownloader {
    void download(FileUrlModel fileUrlModel, Bundle bundle, DownloadCallback downloadCallback);

    void downloadAsync(FileUrlModel fileUrlModel, Bundle bundle, DownloadCallback downloadCallback);
}
