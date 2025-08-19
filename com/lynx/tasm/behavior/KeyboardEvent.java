package com.lynx.tasm.behavior;

import android.app.Activity;
import android.graphics.Rect;
import android.view.ViewTreeObserver;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.utils.ContextUtils;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes46.dex */
public class KeyboardEvent {
    public boolean isStartedInUIThread;
    public int keyboardHeightForLast;
    public int keyboardTopFromLynxView;
    public Rect mDisplayFrame;
    public float mDpi;
    public KeyboardMonitor mKeyboardMonitor;
    public ViewTreeObserver.OnGlobalLayoutListener mListener;
    public LynxContext mLynxContext;
    public int mOldViewHeight;
    public WeakHashMap<Object, ViewTreeObserver.OnGlobalLayoutListener> mOnGlobalLayoutListenerList = new WeakHashMap<>();
    public int mViewHeight;

    public Rect getDisplayFrame() {
        return this.mDisplayFrame;
    }

    public int getEventViewHeight() {
        return this.mViewHeight;
    }

    public KeyboardMonitor getKeyboardMonitor() {
        return this.mKeyboardMonitor;
    }

    public boolean isStart() {
        return this.isStartedInUIThread;
    }

    public synchronized void stop() {
        if (!this.isStartedInUIThread) {
            return;
        }
        if (!UIThreadUtils.isOnUiThread()) {
            UIThreadUtils.runOnUiThread(new Runnable() { // from class: com.lynx.tasm.behavior.KeyboardEvent.4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    KeyboardEvent.this.stopInMain();
                }
            });
        } else {
            stopInMain();
        }
    }

    private void dispatchOnGlobalLayout() {
        for (Map.Entry<Object, ViewTreeObserver.OnGlobalLayoutListener> entry : this.mOnGlobalLayoutListenerList.entrySet()) {
            if (entry.getKey() != null) {
                entry.getValue().onGlobalLayout();
            }
        }
    }

    public synchronized void start() {
        if (this.isStartedInUIThread) {
            LLog.d("Lynx", "KeyboardEvent already started");
            return;
        }
        if (!UIThreadUtils.isOnUiThread()) {
            UIThreadUtils.runOnUiThread(new Runnable() { // from class: com.lynx.tasm.behavior.KeyboardEvent.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    KeyboardEvent.this.startInMain();
                }
            });
        } else {
            startInMain();
        }
    }

    public void startInMain() {
        LLog.d("Lynx", "KeyboardEvent starting");
        Activity activity = ContextUtils.getActivity(this.mLynxContext);
        if (activity == null) {
            LLog.e("Lynx", "KeyboardEvent's context must be Activity");
            return;
        }
        if (this.mKeyboardMonitor == null) {
            this.mKeyboardMonitor = new KeyboardMonitor(activity);
        }
        this.mListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.lynx.tasm.behavior.KeyboardEvent.3
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                LLog.d("Lynx", "onGlobalLayout invoked.");
                KeyboardEvent.this.detectKeyboardChangeAndSendEvent();
            }
        };
        this.mKeyboardMonitor.addOnGlobalLayoutListener(this.mListener);
        this.mKeyboardMonitor.start();
        this.isStartedInUIThread = true;
    }

    public void stopInMain() {
        KeyboardMonitor keyboardMonitor;
        LLog.d("Lynx", "KeyboardEvent stopping");
        try {
            ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = this.mListener;
            if (onGlobalLayoutListener != null && (keyboardMonitor = this.mKeyboardMonitor) != null) {
                keyboardMonitor.removeOnGlobalLayoutListener(onGlobalLayoutListener);
                this.mKeyboardMonitor.stop();
            }
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stop KeyboardEvent failed for ");
            sb.append(e.toString());
            LLog.w("Lynx", StringBuilderCache.release(sb));
        }
        this.isStartedInUIThread = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0103 A[Catch: Exception -> 0x010e, TryCatch #0 {Exception -> 0x010e, blocks: (B:3:0x0002, B:5:0x000a, B:7:0x0010, B:10:0x0025, B:12:0x005a, B:13:0x0060, B:24:0x00a9, B:26:0x00b1, B:30:0x00bd, B:33:0x00d4, B:34:0x00d6, B:37:0x00ff, B:40:0x010a, B:39:0x0103, B:32:0x00d0, B:18:0x0092), top: B:45:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void detectKeyboardChangeAndSendEvent() {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.KeyboardEvent.detectKeyboardChangeAndSendEvent():void");
    }

    public ViewTreeObserver.OnGlobalLayoutListener getListener(Object obj) {
        return this.mOnGlobalLayoutListenerList.get(obj);
    }

    public KeyboardEvent(LynxContext lynxContext) {
        LLog.d("Lynx", "KeyboardEvent initialized.");
        this.mLynxContext = lynxContext;
        this.mDpi = lynxContext.getScreenMetrics().density;
        this.mDisplayFrame = new Rect();
    }

    public void addOnGlobalLayoutListener(Object obj, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        this.mOnGlobalLayoutListenerList.put(obj, onGlobalLayoutListener);
        start();
    }

    public void removeOnGlobalLayoutListener(Object obj, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        if (onGlobalLayoutListener != null) {
            try {
                if (this.mKeyboardMonitor != null) {
                    this.mOnGlobalLayoutListenerList.remove(obj);
                }
            } catch (Exception unused) {
            }
        }
    }

    private void sendKeyboardEvent(boolean z, int i, int i2) {
        String str;
        if (this.mLynxContext.getEventEmitter() != null) {
            JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
            if (z) {
                str = "on";
            } else {
                str = "off";
            }
            javaOnlyArray.pushString(str);
            javaOnlyArray.pushInt(i2);
            javaOnlyArray.pushInt(i2);
            this.mLynxContext.sendGlobalEvent("keyboardstatuschanged", javaOnlyArray);
        }
    }
}
