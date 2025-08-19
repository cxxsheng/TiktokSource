package com.ss.texturerender.vsync;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.view.Choreographer;
import android.view.Display;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.texturerender.TextureRenderLog;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes46.dex */
public class VsyncHelper implements Choreographer.FrameCallback, Handler.Callback, IVsyncHelper {
    public final String TAG;
    public Choreographer choreographer;
    public ArrayList<IVsyncCallback> mCallbackList;
    public boolean mEnable;
    public int mTexType;
    public Handler mainHandler;
    public volatile long vsyncDurationNs;
    public final WindowManager windowManager;

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return com_ss_texturerender_vsync_VsyncHelper_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    @Override // com.ss.texturerender.vsync.IVsyncHelper
    public void update() {
    }

    public long getVsyncDurationNs() {
        return this.vsyncDurationNs;
    }

    public static class VsyncCallback implements IVsyncCallback {
        public Handler mHandler;

        @Override // com.ss.texturerender.vsync.IVsyncCallback
        public void notifyVsync() {
            this.mHandler.sendEmptyMessage(28);
        }

        public VsyncCallback(Handler handler) {
            this.mHandler = handler;
        }
    }

    @Override // com.ss.texturerender.vsync.IVsyncHelper
    public boolean isWorking() {
        if (this.mCallbackList.size() > 0 && this.mEnable) {
            return true;
        }
        return false;
    }

    private void updateDefaultDisplayRefreshRateParams() {
        Display defaultDisplay;
        WindowManager windowManager = this.windowManager;
        if (windowManager != null) {
            defaultDisplay = windowManager.getDefaultDisplay();
            if (defaultDisplay != null) {
                this.vsyncDurationNs = (long) (1.0E9d / defaultDisplay.getRefreshRate());
            }
            int i = this.mTexType;
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("vsyncDurationNs:");
            sb.append(this.vsyncDurationNs);
            sb.append("defaultDisplay:");
            sb.append(defaultDisplay);
            TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
        }
        defaultDisplay = null;
        this.vsyncDurationNs = 16666667L;
        int i2 = this.mTexType;
        String str2 = this.TAG;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("vsyncDurationNs:");
        sb2.append(this.vsyncDurationNs);
        sb2.append("defaultDisplay:");
        sb2.append(defaultDisplay);
        TextureRenderLog.i(i2, str2, StringBuilderCache.release(sb2));
    }

    @Override // com.ss.texturerender.vsync.IVsyncHelper
    public void setEnable(boolean z) {
        this.mEnable = z;
    }

    private void removeObserverInternal(Message message) {
        Choreographer choreographer;
        this.mCallbackList.remove(message.obj);
        if (this.mCallbackList.size() == 0 && (choreographer = this.choreographer) != null) {
            choreographer.removeFrameCallback(this);
        }
    }

    @Override // com.ss.texturerender.vsync.IVsyncHelper
    public void addObserver(IVsyncCallback iVsyncCallback) {
        TextureRenderLog.i(this.mTexType, this.TAG, "addObserver");
        if (iVsyncCallback == null) {
            return;
        }
        Message messageObtainMessage = this.mainHandler.obtainMessage(29);
        messageObtainMessage.obj = iVsyncCallback;
        messageObtainMessage.sendToTarget();
    }

    public boolean com_ss_texturerender_vsync_VsyncHelper_fork_by_async_handleMessage(Message message) {
        switch (message.what) {
            case 29:
                addObserverInternal(message);
            case 28:
                return true;
            case 30:
                removeObserverInternal(message);
                return true;
            default:
                return false;
        }
    }

    @Override // com.ss.texturerender.vsync.IVsyncHelper
    public void removeObserver(IVsyncCallback iVsyncCallback) {
        TextureRenderLog.i(this.mTexType, this.TAG, "removeObserver");
        if (iVsyncCallback == null) {
            return;
        }
        Message messageObtainMessage = this.mainHandler.obtainMessage(30);
        messageObtainMessage.obj = iVsyncCallback;
        messageObtainMessage.sendToTarget();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void addObserverInternal(Message message) {
        Choreographer choreographer;
        if (!this.mCallbackList.contains(message.obj)) {
            this.mCallbackList.add(message.obj);
            if (this.mCallbackList.size() == 1 && (choreographer = this.choreographer) != null) {
                choreographer.postFrameCallback(this);
            }
        }
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        if (this.mCallbackList.size() > 0 && this.mEnable) {
            Iterator<IVsyncCallback> it = this.mCallbackList.iterator();
            while (it.hasNext()) {
                it.next().notifyVsync();
            }
            this.choreographer.postFrameCallback(this);
        }
    }

    public VsyncHelper(Context context, int i) {
        this.mTexType = -1;
        String logTag = TextureRenderLog.getLogTag(this);
        this.TAG = logTag;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(transmitHandler, "VsyncHelper_<init>_mainHandler");
        this.mainHandler = transmitHandler;
        transmitHandler.post(new Runnable() { // from class: com.ss.texturerender.vsync.VsyncHelper.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                VsyncHelper.this.choreographer = Choreographer.getInstance();
            }
        });
        this.mCallbackList = new ArrayList<>();
        if (context != null) {
            this.windowManager = (WindowManager) context.getApplicationContext().getSystemService("window");
        } else {
            this.windowManager = null;
        }
        updateDefaultDisplayRefreshRateParams();
        this.mEnable = true;
        this.mTexType = i;
        TextureRenderLog.i(i, logTag, "new VsyncHelper");
    }
}
