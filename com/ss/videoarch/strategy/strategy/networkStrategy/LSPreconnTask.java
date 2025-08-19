package com.ss.videoarch.strategy.strategy.networkStrategy;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes3.dex */
public class LSPreconnTask implements Runnable {
    public CallbackRunnable _d_p;
    public String mDomain;
    public LSPreconnTaskHandler mHandler;
    public String mHost;
    public boolean mIsQuic;
    public String mPath;
    public int mPort;

    public interface LSPreconnTaskHandler {
        void callback(String str, String str2, int i);
    }

    private native int nativeConnect(String str, String str2, int i, String str3, boolean z);

    @Override // java.lang.Runnable
    public void run() {
        int iNativeConnect = nativeConnect(this.mDomain, this.mHost, this.mPort, this.mPath, this.mIsQuic);
        LSPreconnTaskHandler lSPreconnTaskHandler = this.mHandler;
        if (lSPreconnTaskHandler != null) {
            lSPreconnTaskHandler.callback(this.mDomain, this.mHost, iNativeConnect);
        }
    }

    public LSPreconnTask(LSPreconnTaskHandler lSPreconnTaskHandler, String str, String str2, int i, String str3, boolean z) {
        this.mDomain = str;
        this.mHost = str2;
        this.mPath = str3;
        this.mPort = i;
        this.mIsQuic = z;
        this.mHandler = lSPreconnTaskHandler;
    }
}
