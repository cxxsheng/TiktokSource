package com.ss.mediakit.downloader;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.mediakit.medialoader.AVMDLLog;
import java.io.IOException;
import java.util.Locale;
import okhttp3.Call;
import okhttp3.Response;

/* loaded from: classes43.dex */
public class AVMDLResponse {
    public Call call;
    public boolean isReadErr;
    public long readOff;
    public AVMDLRequest request;
    public Response response;
    public long contentlength = -1;
    public int statusCode = -1;

    public void cancel() {
        Call call = this.call;
        if (call != null) {
            call.cancel();
        }
    }

    public boolean isReadSuccessful() {
        return !this.isReadErr;
    }

    public boolean isOpenSuccessful() {
        int i = this.statusCode;
        if (i >= 200 && i < 300) {
            return true;
        }
        return false;
    }

    public void reset() {
        this.response = null;
        this.call = null;
        this.contentlength = -1L;
        this.statusCode = -1;
        this.isReadErr = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$readData$0() {
        return String.format(Locale.US, "before read off:%d reqoff:%d req size:%d", Long.valueOf(this.readOff), Long.valueOf(this.request.reqOff), Long.valueOf(this.request.size));
    }

    public boolean isFinish() {
        final long j;
        AVMDLRequest aVMDLRequest = this.request;
        long j2 = aVMDLRequest.size;
        if (j2 >= 0) {
            j = aVMDLRequest.reqOff + j2;
        } else {
            j = this.contentlength;
        }
        long j3 = this.contentlength;
        if (j > j3) {
            j = j3;
        }
        AVMDLLog.d("AVMDLResponse", new AVMDLLog.LogMessageSupplier() { // from class: X.1C70
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return this.LIZ.lambda$isFinish$2(j);
            }
        });
        if (this.readOff >= j) {
            return true;
        }
        return false;
    }

    private void parseResponse() {
        int iLastIndexOf;
        Response response = this.response;
        if (response == null) {
            return;
        }
        int iCode = response.code();
        this.statusCode = iCode;
        if (iCode == 200) {
            this.contentlength = toInt(this.response.header("Content-Length"));
            return;
        }
        if (iCode == 206) {
            String strHeader = this.response.header("Content-Range");
            if (!TextUtils.isEmpty(strHeader) && (iLastIndexOf = strHeader.lastIndexOf("/")) >= 0 && iLastIndexOf < strHeader.length() - 1) {
                this.contentlength = toInt(strHeader.substring(iLastIndexOf + 1), -1);
            }
        }
    }

    public static int toInt(String str) {
        return toInt(str, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$isFinish$2(long j) {
        return String.format(Locale.US, "check readoff:%d reqoff:%d reqsize:%d contentlen:%d endoff:%d", Long.valueOf(this.readOff), Long.valueOf(this.request.reqOff), Long.valueOf(this.request.size), Long.valueOf(this.contentlength), Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$readData$1(int i) {
        return String.format(Locale.US, "after read,ret:%d off:%d reqoff:%d req size:%d", Integer.valueOf(i), Long.valueOf(this.readOff), Long.valueOf(this.request.reqOff), Long.valueOf(this.request.size));
    }

    public int readData(byte[] bArr) throws IOException {
        if (this.response.body() == null) {
            return 0;
        }
        try {
            final int i = this.response.body().byteStream().read(bArr);
            if (i > 0) {
                AVMDLLog.d("AVMDLResponse", new AVMDLLog.LogMessageSupplier() { // from class: X.1C71
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return this.LIZ.lambda$readData$0();
                    }
                });
                long j = i;
                this.readOff += j;
                AVMDLRequest aVMDLRequest = this.request;
                aVMDLRequest.reqOff += j;
                long j2 = aVMDLRequest.size;
                if (j2 > 0) {
                    aVMDLRequest.size = j2 - j;
                }
                AVMDLLog.d("AVMDLResponse", new AVMDLLog.LogMessageSupplier() { // from class: X.1C72
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return this.LIZ.lambda$readData$1(i);
                    }
                });
                return i;
            }
            return -1;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.mediakit.dow.AVMDLResponse", "read", "java/io/IOException", ProfileManager.VERSION);
            this.isReadErr = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("read data exception:");
            sb.append(e.getLocalizedMessage());
            AVMDLLog.e("AVMDLResponse", StringBuilderCache.release(sb));
            return -1;
        }
    }

    public static int toInt(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return i;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.mediakit.dow.AVMDLResponse", "tint3", "java/lang/NumberFormatException", ProfileManager.VERSION);
            return i;
        }
    }

    public AVMDLResponse(AVMDLRequest aVMDLRequest, Response response, Call call) {
        this.request = aVMDLRequest;
        this.response = response;
        this.call = call;
        this.readOff = aVMDLRequest.reqOff;
        parseResponse();
    }
}
