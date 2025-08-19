package com.ss.android.socialbase.downloader.file;

import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* loaded from: classes35.dex */
public class MediaStoreOpImpl implements IDownloadFileOp {
    public boolean enableMediaStoreSecurityStrategy;
    public File file;
    public int type;
    public Uri uri;

    @Override // com.ss.android.socialbase.downloader.file.IDownloadFileOp
    public boolean canWrite() {
        return true;
    }

    @Override // com.ss.android.socialbase.downloader.file.IDownloadFileOp
    public String getExtraMsg() {
        return "";
    }

    @Override // com.ss.android.socialbase.downloader.file.IDownloadFileOp
    public boolean mkdirs() {
        return true;
    }

    @Override // com.ss.android.socialbase.downloader.file.IDownloadFileOp
    public boolean renameTo(DownloadFile downloadFile) {
        return false;
    }

    @Override // com.ss.android.socialbase.downloader.file.IDownloadFileOp
    public File getFile() {
        return this.file;
    }

    @Override // com.ss.android.socialbase.downloader.file.IDownloadFileOp
    public int getFileType() {
        return this.type;
    }

    @Override // com.ss.android.socialbase.downloader.file.IDownloadFileOp
    public boolean exists() {
        return DownloadFileUtils.exists(this.uri);
    }

    @Override // com.ss.android.socialbase.downloader.file.IDownloadFileOp
    public String getPath() {
        return DownloadFileUtils.getFilePathFromUri(this.uri);
    }

    @Override // com.ss.android.socialbase.downloader.file.IDownloadFileOp
    public long length() {
        return DownloadFileUtils.getLength(this.uri);
    }

    @Override // com.ss.android.socialbase.downloader.file.IDownloadFileOp
    public String getAbsolutePath() {
        File file = this.file;
        if (file != null) {
            return file.getAbsolutePath();
        }
        return "";
    }

    @Override // com.ss.android.socialbase.downloader.file.IDownloadFileOp
    public String getCanonicalPath() {
        File file = this.file;
        if (file != null) {
            return file.getCanonicalPath();
        }
        return "";
    }

    @Override // com.ss.android.socialbase.downloader.file.IDownloadFileOp
    public File getParentFile() {
        File file = this.file;
        if (file != null) {
            return file.getParentFile();
        }
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.file.IDownloadFileOp
    public boolean isDirectory() {
        File file = this.file;
        if (file != null) {
            return file.isDirectory();
        }
        return false;
    }

    @Override // com.ss.android.socialbase.downloader.file.IDownloadFileOp
    public long lastModified() {
        File file = this.file;
        if (file != null && file.exists()) {
            return this.file.lastModified();
        }
        return 0L;
    }

    @Override // com.ss.android.socialbase.downloader.file.IDownloadFileOp
    public boolean delete() {
        try {
            if (DownloadFileUtils.isExternalDownloadEnabled()) {
                if (exists()) {
                    DownloadFileUtils.deleteUri(this.uri);
                    return true;
                }
                return true;
            }
            DownloadFileUtils.emptyFile(obtainOutputStream());
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.fil.MediaStoreOpImpl", "del", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return false;
        }
    }

    @Override // com.ss.android.socialbase.downloader.file.IDownloadFileOp
    public FileInputStream obtainInputStream() throws IOException {
        if (this.uri != null) {
            if (DownloadFileUtils.isExternalDownloadEnabled()) {
                return new ParcelFileDescriptor.AutoCloseInputStream(DownloadFileUtils.getParcelFileDescriptor(this.uri, "r"));
            }
            return new FileInputStream(DownloadFileUtils.getFileDescriptor(this.uri, "r"));
        }
        throw new IOException("Fail to obtain InputStream, uri is null");
    }

    @Override // com.ss.android.socialbase.downloader.file.IDownloadFileOp
    public FileOutputStream obtainOutputStream() throws IOException {
        if (this.uri != null) {
            if (DownloadFileUtils.isExternalDownloadEnabled()) {
                return new ParcelFileDescriptor.AutoCloseOutputStream(DownloadFileUtils.getParcelFileDescriptor(this.uri, "w"));
            }
            return new FileOutputStream(DownloadFileUtils.getFileDescriptor(this.uri, "w"));
        }
        throw new IOException("Fail to obtain OutputStream, uri is null");
    }

    @Override // com.ss.android.socialbase.downloader.file.IDownloadFileOp
    public boolean setLastModified(long j) {
        File file = this.file;
        if (file != null && file.exists()) {
            return this.file.setLastModified(j);
        }
        return false;
    }

    public MediaStoreOpImpl(Uri uri, int i, boolean z) {
        this.uri = uri;
        this.type = i;
        this.enableMediaStoreSecurityStrategy = z;
        String path = getPath();
        if (!TextUtils.isEmpty(path)) {
            this.file = new File(path);
        }
    }
}
