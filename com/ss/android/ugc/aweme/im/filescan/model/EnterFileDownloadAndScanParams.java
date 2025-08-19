package com.ss.android.ugc.aweme.im.filescan.model;

import X.C536350Kty;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class EnterFileDownloadAndScanParams implements Serializable {
    public final String fileName;
    public final String fileSize;
    public final String iconUrl;
    public final String suffix;
    public final String uri;
    public final String url;

    public final String getFileName() {
        return this.fileName;
    }

    public final String getFileSize() {
        return this.fileSize;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getSuffix() {
        return this.suffix;
    }

    public final String getUri() {
        return this.uri;
    }

    public final String getUrl() {
        return this.url;
    }

    public EnterFileDownloadAndScanParams() {
        this("", "", "", "", "", null);
    }

    public final String getFileType() {
        String str = this.suffix;
        if (str.length() == 0) {
            AhaUtil.Companion.getClass();
            return C536350Kty.LIZIZ(this.url);
        }
        return str;
    }

    public EnterFileDownloadAndScanParams(String uri, String url, String fileName, String suffix, String fileSize, String str) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        Intrinsics.checkNotNullParameter(fileSize, "fileSize");
        this.uri = uri;
        this.url = url;
        this.fileName = fileName;
        this.suffix = suffix;
        this.fileSize = fileSize;
        this.iconUrl = str;
    }
}
