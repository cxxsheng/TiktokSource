package com.ss.android.ugc.aweme.search.vos;

/* loaded from: classes50.dex */
public interface ISearchAsrCore {

    public interface AsrConsumer {
        void LIZ();

        void onFailed();

        void onFinished();

        void onProcess(byte[] bArr);

        void onSocketStateChange(int i);
    }

    public interface AsrProvider {
        String getAppkey();

        String getExtra();

        String getToken();
    }

    void destroyHandle(boolean z);

    void safeProcess(byte[] bArr);
}
