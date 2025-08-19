package com.ss.android.socialbase.downloader.segment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.RandomAccessOutputStream;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.thread.IDownloadRunnableCallback;
import com.ss.android.socialbase.downloader.utils.DownloadHelper;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import java.io.IOException;

/* loaded from: classes35.dex */
public class SegmentOutput implements IOutput {
    public IDownloadRunnableCallback mCallback;
    public boolean mHandleRequest;
    public long mOffset;
    public final RandomAccessOutputStream output;
    public final Segment segment;
    public final IOutput stub;

    public Segment getSegment() {
        return this.segment;
    }

    public IOutput getStub() {
        return this.stub;
    }

    public void flush() {
        this.output.flush();
    }

    public void sync() {
        this.output.sync();
    }

    public void close() {
        DownloadUtils.safeClose(this.output);
    }

    @Override // com.ss.android.socialbase.downloader.segment.IOutput
    public void write(Buffer buffer) {
        IDownloadRunnableCallback iDownloadRunnableCallback;
        this.output.write(buffer.data, 0, buffer.size);
        if (this.mHandleRequest && (iDownloadRunnableCallback = this.mCallback) != null) {
            iDownloadRunnableCallback.onReceiveSegmentData(this.mOffset, buffer.data, buffer.size);
            this.mOffset += buffer.size;
        }
        this.segment.increaseCurrentOffset(buffer.size);
    }

    private RandomAccessOutputStream createOutStream(DownloadInfo downloadInfo, Segment segment) throws InterruptedException, IOException, BaseException {
        boolean z;
        DownloadSetting downloadSettingObtain = DownloadSetting.obtain(downloadInfo.getId());
        String tempPath = downloadInfo.getTempPath();
        String tempName = downloadInfo.getTempName();
        int iOptInt = downloadSettingObtain.optInt("flush_buffer_size_byte", -1);
        if (downloadSettingObtain.optInt("segment_nio") > 0) {
            z = true;
        } else {
            z = false;
        }
        RandomAccessOutputStream randomAccessOutputStreamCreateOutputStream = DownloadHelper.createOutputStream(downloadInfo, tempPath, tempName, iOptInt, z);
        long startOffset = downloadInfo.getStartOffset();
        if (startOffset < 0) {
            startOffset = 0;
        }
        this.mHandleRequest = downloadInfo.isHandleRequest();
        long currentOffsetRead = segment.getCurrentOffsetRead() - startOffset;
        this.mOffset = currentOffsetRead;
        try {
            randomAccessOutputStreamCreateOutputStream.seek(currentOffsetRead);
            return randomAccessOutputStreamCreateOutputStream;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.segment.SegmentOutput", "createOutStream", "java/io/IOException", ProfileManager.VERSION);
            throw new BaseException(1054, e);
        }
    }

    public SegmentOutput(DownloadInfo downloadInfo, BufferQueue bufferQueue, Segment segment, IDownloadRunnableCallback iDownloadRunnableCallback) {
        this.segment = segment;
        this.output = createOutStream(downloadInfo, segment);
        this.stub = new OutputStub(bufferQueue, this);
        this.mCallback = iDownloadRunnableCallback;
    }
}
