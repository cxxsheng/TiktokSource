package com.ss.mediakit.net;

import android.os.Handler;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes49.dex */
public class BaseDNS {
    public boolean mCancelled;
    public Handler mHandler;
    public String mHostname;
    public String mId;
    public DNSCompletionListener mListener;
    public AVMDLNetClient mNetClient;
    public int mTaskType;

    public void cancel() {
    }

    public void close() {
    }

    public boolean isRunning() {
        return true;
    }

    public void start() {
    }

    public void notifyCancelled() {
        this.mHandler.sendEmptyMessage(0);
    }

    public void setCompletionListener(DNSCompletionListener dNSCompletionListener) {
        this.mListener = dNSCompletionListener;
    }

    public void notifyError(AVMDLDNSInfo aVMDLDNSInfo) {
        this.mHandler.sendMessage(this.mHandler.obtainMessage(2, aVMDLDNSInfo));
    }

    public void notifyRetry(Error error) {
        this.mHandler.sendMessage(this.mHandler.obtainMessage(1, error));
    }

    public void notifySuccess(AVMDLDNSInfo aVMDLDNSInfo) {
        this.mHandler.sendMessage(this.mHandler.obtainMessage(3, aVMDLDNSInfo));
    }

    public BaseDNS(String str, Handler handler, int i) {
        this.mHostname = str;
        this.mHandler = handler;
        this.mTaskType = i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Long.toString(System.nanoTime()));
        sb.append(Integer.toString(System.identityHashCode(this)));
        this.mId = StringBuilderCache.release(sb);
    }

    public BaseDNS(String str, AVMDLNetClient aVMDLNetClient, Handler handler, int i) {
        this.mHostname = str;
        this.mHandler = handler;
        this.mNetClient = aVMDLNetClient == null ? AVMDLDNSParser.getNetClient() : aVMDLNetClient;
        this.mTaskType = i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Long.toString(System.nanoTime()));
        sb.append(Integer.toString(System.identityHashCode(this)));
        this.mId = StringBuilderCache.release(sb);
    }
}
