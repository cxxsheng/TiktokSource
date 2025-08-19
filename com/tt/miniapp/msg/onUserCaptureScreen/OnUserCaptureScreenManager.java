package com.tt.miniapp.msg.onUserCaptureScreen;

import com.bytedance.bdp.appbase.service.protocol.device.manager.ICaptureScreenManager;
import com.tt.miniapp.msg.onUserCaptureScreen.TakeScreenshotManager;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes3.dex */
public class OnUserCaptureScreenManager {
    public List<ICaptureScreenManager.CaptureScreenListener> mCaptureScreenListenerList;
    public TakeScreenshotManager mTakeScreenshotManager;

    public static final class Holder {
        public static OnUserCaptureScreenManager sInstance = new OnUserCaptureScreenManager();
    }

    public static OnUserCaptureScreenManager getInstance() {
        return Holder.sInstance;
    }

    public OnUserCaptureScreenManager() {
        this.mCaptureScreenListenerList = new CopyOnWriteArrayList();
        this.mTakeScreenshotManager = new TakeScreenshotManager(new TakeScreenshotManager.TakeScreenshotObserver() { // from class: com.tt.miniapp.msg.onUserCaptureScreen.OnUserCaptureScreenManager.1
            @Override // com.tt.miniapp.msg.onUserCaptureScreen.TakeScreenshotManager.TakeScreenshotObserver
            public void onUserCaptureScreen(String str, long j) {
                Iterator<ICaptureScreenManager.CaptureScreenListener> it = OnUserCaptureScreenManager.this.mCaptureScreenListenerList.iterator();
                while (it.hasNext()) {
                    it.next().onCaptureScreen(str, j);
                }
            }
        });
    }

    public void registerOnUserCaptureScreen(ICaptureScreenManager.CaptureScreenListener captureScreenListener) {
        if (captureScreenListener == null) {
            return;
        }
        if (this.mCaptureScreenListenerList.size() == 0) {
            this.mTakeScreenshotManager.registerTakeScreenshotObserver();
        }
        this.mCaptureScreenListenerList.add(captureScreenListener);
    }

    public void unregisterOnUserCaptureScreen(ICaptureScreenManager.CaptureScreenListener captureScreenListener) {
        if (captureScreenListener == null) {
            return;
        }
        this.mCaptureScreenListenerList.remove(captureScreenListener);
        if (this.mCaptureScreenListenerList.size() == 0) {
            this.mTakeScreenshotManager.unregisterTakeScreenshotObserver();
        }
    }
}
