package com.ttnet.org.chromium.net.impl;

import com.ttnet.org.chromium.base.Log;
import com.ttnet.org.chromium.net.urlconnection.MessageLoop;
import java.io.InterruptedIOException;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes49.dex */
public class URLDispatch {
    public static final String TAG = "URLDispatch";
    public String mEpoch;
    public String mEtag;
    public String mFinalUrl;
    public MessageLoop mMessageLoop = new MessageLoop();
    public String mOriginalUrl;
    public String mTTNetOriginHost;

    public String getEpoch() {
        return this.mEpoch;
    }

    public String getEtag() {
        return this.mEtag;
    }

    public String getFinalUrl() {
        return this.mFinalUrl;
    }

    public String getOriginalUrl() {
        return this.mOriginalUrl;
    }

    public String getTTNetOriginHost() {
        return this.mTTNetOriginHost;
    }

    public void done() {
        this.mMessageLoop.quit();
    }

    public URLDispatch(String str) {
        this.mOriginalUrl = str;
    }

    public void waitResult(int i) throws InterruptedIOException {
        MessageLoop messageLoop = this.mMessageLoop;
        if (i <= 0) {
            i = 300;
        }
        messageLoop.loop(i);
    }

    public void resume(Runnable runnable) throws InterruptedException {
        try {
            this.mMessageLoop.execute(runnable);
        } catch (RejectedExecutionException e) {
            Log.e(TAG, "Exception URLDispatch resume ", e);
        }
    }

    public void setResult(String str, String str2, String str3, String str4) {
        this.mFinalUrl = str;
        this.mEtag = str2;
        this.mEpoch = str3;
        this.mTTNetOriginHost = str4;
    }
}
