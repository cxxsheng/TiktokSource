package com.bytedance.live.pipenode;

import android.util.AndroidRuntimeException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class VeLivePipeNode {
    public static int VeLiveStatusNull = 0;
    public static int VeLiveStatusPause = 2;
    public static int VeLiveStatusPlaying = 3;
    public static int VeLiveStatusReady = 1;
    public long mNativeNode;
    public final Object mReleaseFence;
    public volatile boolean mReleased;
    public int mStatus;
    public final String name;
    public final AtomicBoolean wrapper;

    public native void nativeChainVeLiveFrame(VeLiveFrame veLiveFrame, int i);

    public native long nativeCreate(String str);

    public native int nativeLink(VeLivePipeNode veLivePipeNode);

    public native String nativeNodeLogInfo();

    public native void nativeRelease(long j, boolean z);

    public native boolean nativeSetStatus(int i, boolean z);

    public native void nativeSetupNode(long j);

    public native int nativeUnLink(VeLivePipeNode veLivePipeNode);

    public abstract boolean onProcess(VeLiveFrame veLiveFrame, boolean z);

    public abstract boolean onSetStatus(int i);

    public String getName() {
        return this.name;
    }

    public long getNativeNode() {
        return this.mNativeNode;
    }

    public int getStatus() {
        return this.mStatus;
    }

    public JSONObject nodeLogInfo() {
        String strNativeNodeLogInfo = nativeNodeLogInfo();
        if (strNativeNodeLogInfo != null && !strNativeNodeLogInfo.isEmpty()) {
            try {
                return new JSONObject(strNativeNodeLogInfo);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.l.pipenode.VeLivePipeNode", "nodeLogInfo", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return new JSONObject();
    }

    public synchronized void release() {
        if (!this.mReleased) {
            synchronized (this.mReleaseFence) {
                if (!this.mReleased) {
                    this.mReleased = true;
                    nativeRelease(this.mNativeNode, this.wrapper.get());
                }
            }
        }
    }

    public VeLivePipeNode(String str) {
        this(str, false);
    }

    public int link(VeLivePipeNode veLivePipeNode) {
        return nativeLink(veLivePipeNode);
    }

    public int unLink(VeLivePipeNode veLivePipeNode) {
        return nativeUnLink(veLivePipeNode);
    }

    public void setStatus(int i) {
        if (this.mStatus != i && nativeSetStatus(i, this.wrapper.get())) {
            this.mStatus = i;
        }
    }

    public void setupNode(long j) {
        synchronized (this.wrapper) {
            if (this.wrapper.get()) {
                this.mNativeNode = j;
                nativeSetupNode(j);
            } else {
                throw new AndroidRuntimeException("BUG!");
            }
        }
    }

    public void chainVeLiveFrame(VeLiveFrame veLiveFrame, int i) {
        nativeChainVeLiveFrame(veLiveFrame, i);
    }

    public VeLivePipeNode(String str, boolean z) {
        this.mReleaseFence = new Object();
        this.mStatus = VeLiveStatusNull;
        this.name = str;
        this.wrapper = new AtomicBoolean(z);
        if (!z) {
            this.mNativeNode = nativeCreate(str);
        }
    }
}
