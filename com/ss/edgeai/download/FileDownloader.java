package com.ss.edgeai.download;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.ss.edgeai.utils.MD5;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;

/* loaded from: classes35.dex */
public class FileDownloader {
    public String checksum;
    public File path;
    public String url;

    private void clean() {
        if (this.path.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(this.path);
        }
    }

    public void download() throws IOException {
        try {
            RetrofitUtils.downloadFile(0, this.url, this.path.getParent(), null, this.path.getName(), null, null, null, null, null, null);
            if (MD5.isMatch(this.checksum, this.path)) {
                return;
            }
            clean();
            throw new IOException("file checksum not match");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.edg.do.fil18", "dow", "java/lang/Exception", ProfileManager.VERSION);
            clean();
            throw new IOException(e);
        }
    }

    private void close(Closeable closeable) throws IOException {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.edg.do.fil18", "clo", "java/io/IOException", ProfileManager.VERSION);
        }
    }

    public FileDownloader(String str, File file, String str2) {
        this.url = str;
        this.path = file;
        this.checksum = str2;
    }
}
