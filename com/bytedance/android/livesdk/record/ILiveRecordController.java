package com.bytedance.android.livesdk.record;

/* loaded from: classes34.dex */
public interface ILiveRecordController {

    public static class Config {
        public long audioBitrate;
        public int audioChannel;
        public int audioSample;
        public boolean havaVideo = true;
        public boolean haveAudio = true;
        public int type;
        public boolean useMediaMuxer;
        public long videoBitrate;
        public int videoFps;
        public int videoHeight;
        public boolean videoProfileHigh;
        public int videoWidth;
    }

    public interface IRecorderListener {
        void onRecorderError(int i, Exception exc);

        void onRecorderInfo(int i, int i2, int i3);

        void onRecorderInfoError(int i, int i2, Exception exc);

        void onRecorderStarted();

        void onRecorderStoped(String str);

        void onStartRecorder();
    }

    Config getDefaultConfig();

    void setConfig(Config config);

    void setRecordListener(IRecorderListener iRecorderListener);

    void startRecord(String str);

    void stopRecord();
}
