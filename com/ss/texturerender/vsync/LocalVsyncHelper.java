package com.ss.texturerender.vsync;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.texturerender.TextureRenderLog;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes46.dex */
public class LocalVsyncHelper implements IVsyncHelper {
    public final String TAG;
    public ArrayList<IVsyncCallback> mCallbackList;
    public boolean mEnable;
    public Handler mMainHandler;
    public long mPostDelayedMS;
    public Runnable mRunnable = new Runnable() { // from class: com.ss.texturerender.vsync.LocalVsyncHelper.1
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            ArrayList<IVsyncCallback> arrayList = LocalVsyncHelper.this.mCallbackList;
            if (arrayList != null && arrayList.size() > 0) {
                LocalVsyncHelper localVsyncHelper = LocalVsyncHelper.this;
                if (localVsyncHelper.mEnable) {
                    Iterator<IVsyncCallback> it = localVsyncHelper.mCallbackList.iterator();
                    while (it.hasNext()) {
                        it.next().notifyVsync();
                    }
                    LocalVsyncHelper localVsyncHelper2 = LocalVsyncHelper.this;
                    localVsyncHelper2.mMainHandler.postDelayed(this, localVsyncHelper2.mPostDelayedMS);
                }
            }
        }
    };
    public int mTexType;

    @Override // com.ss.texturerender.vsync.IVsyncHelper
    public void update() {
    }

    @Override // com.ss.texturerender.vsync.IVsyncHelper
    public boolean isWorking() {
        if (this.mCallbackList.size() > 0 && this.mEnable) {
            return true;
        }
        return false;
    }

    @Override // com.ss.texturerender.vsync.IVsyncHelper
    public void setEnable(boolean z) {
        this.mEnable = z;
    }

    @Override // com.ss.texturerender.vsync.IVsyncHelper
    public void addObserver(IVsyncCallback iVsyncCallback) {
        ArrayList<IVsyncCallback> arrayList = this.mCallbackList;
        if (arrayList != null && !arrayList.contains(iVsyncCallback)) {
            this.mCallbackList.add(iVsyncCallback);
            if (this.mCallbackList.size() == 1) {
                this.mMainHandler.post(this.mRunnable);
            }
        }
    }

    @Override // com.ss.texturerender.vsync.IVsyncHelper
    public void removeObserver(IVsyncCallback iVsyncCallback) {
        ArrayList<IVsyncCallback> arrayList = this.mCallbackList;
        if (arrayList != null) {
            arrayList.remove(iVsyncCallback);
        }
        if (this.mCallbackList.size() == 0) {
            QmiHandler.removeCallbacks2(this.mMainHandler, this.mRunnable);
        }
    }

    public LocalVsyncHelper(int i, float f) {
        this.mTexType = -1;
        String logTag = TextureRenderLog.getLogTag(this);
        this.TAG = logTag;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LocalVsyncHelper_<init>_mMainHandler");
        this.mMainHandler = transmitHandler;
        this.mPostDelayedMS = (long) (1000.0f / f);
        this.mTexType = i;
        this.mCallbackList = new ArrayList<>();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("new LocalVsyncHelper,fps:");
        sb.append(f);
        TextureRenderLog.d(i, logTag, StringBuilderCache.release(sb));
    }
}
