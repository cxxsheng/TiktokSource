package com.ss.avframework.engine;

import com.ss.avframework.utils.AVLog;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class AudioDecodeFrameSink extends AudioSink {
    public final String TAG = "AudioDecodeFrameSink";
    public final Object mFence = new Object();
    public List<DataListener> mListenerList = new ArrayList();

    public interface DataListener {
        void onData(ByteBuffer byteBuffer, int i, int i2, int i3, long j);
    }

    private native void nativeCreate();

    @Override // com.ss.avframework.engine.AudioSink
    public void onNoData() {
    }

    public AudioDecodeFrameSink() {
        nativeCreate();
    }

    public void registerDataListener(DataListener dataListener) {
        synchronized (this.mFence) {
            List<DataListener> list = this.mListenerList;
            if (list != null) {
                list.add(dataListener);
            }
        }
    }

    public void unRegisterDataListener(DataListener dataListener) {
        synchronized (this.mFence) {
            List<DataListener> list = this.mListenerList;
            if (list != null) {
                list.remove(dataListener);
            }
        }
    }

    @Override // com.ss.avframework.engine.AudioSink
    public void onData(Buffer buffer, int i, int i2, int i3, long j) {
        if (!buffer.isDirect()) {
            AVLog.ioe("AudioDecodeFrameSink", "onData error. buffer is not DirectBuffer");
            return;
        }
        synchronized (this.mFence) {
            for (DataListener dataListener : this.mListenerList) {
                if (dataListener != null) {
                    dataListener.onData((ByteBuffer) buffer, i, i2, i3, j);
                }
            }
        }
    }
}
