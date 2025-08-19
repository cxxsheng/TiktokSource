package com.lynx.tasm.core;

import com.lynx.tasm.base.LLog;
import com.lynx.tasm.common.LepusBuffer;
import com.lynx.tasm.event.LynxCustomEvent;
import com.lynx.tasm.event.LynxEvent;
import com.lynx.tasm.event.LynxTouchEvent;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.nio.ByteBuffer;

/* loaded from: classes46.dex */
public final class LynxEngineProxy {
    public long mNativePtr;

    private native long nativeCreate(long j);

    public native void nativeDestroy(long j);

    public native void nativeDispatchTaskToLynxEngine(long j, Runnable runnable);

    public native void nativeInvokeLepusApiCallback(long j, int i, String str, Object obj);

    public native void nativeOnPseudoStatusChanged(long j, int i, int i2, int i3);

    public native void nativeSendCustomEvent(long j, String str, int i, ByteBuffer byteBuffer, int i2, String str2);

    public native void nativeSendGestureEvent(long j, String str, int i, int i2, ByteBuffer byteBuffer, int i3);

    public native void nativeSendMultiTouchEvent(long j, String str, ByteBuffer byteBuffer, int i, long j2);

    public native void nativeSendTouchEvent(long j, String str, int i, float f, float f2, float f3, float f4, float f5, float f6, long j2);

    public native void nativeStartEventBubble(long j, long j2);

    public native void nativeStartEventCapture(long j, long j2);

    public native void nativeStartEventFire(long j, boolean z, long j2);

    public native void nativeStartEventGenerate(long j, ByteBuffer byteBuffer, int i);

    public void destroy() {
        UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: com.lynx.tasm.core.LynxEngineProxy.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LynxEngineProxy lynxEngineProxy = LynxEngineProxy.this;
                lynxEngineProxy.nativeDestroy(lynxEngineProxy.mNativePtr);
                LynxEngineProxy.this.mNativePtr = 0L;
            }
        });
    }

    public static void executeRunnable(Runnable runnable) {
        runnable.run();
    }

    public LynxEngineProxy(long j) {
        this.mNativePtr = nativeCreate(j);
    }

    public void dispatchTaskToLynxEngine(final Runnable runnable) {
        UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: com.lynx.tasm.core.LynxEngineProxy.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LynxEngineProxy lynxEngineProxy = LynxEngineProxy.this;
                long j = lynxEngineProxy.mNativePtr;
                if (j == 0) {
                    LLog.e("LynxEngineProxy", "DispatchTaskToLynxEngine failed since mNativePtr is null");
                } else {
                    lynxEngineProxy.nativeDispatchTaskToLynxEngine(j, runnable);
                }
            }
        });
    }

    public void sendCustomEvent(final LynxCustomEvent lynxCustomEvent) {
        UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: com.lynx.tasm.core.LynxEngineProxy.5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                int iPosition;
                if (LynxEngineProxy.this.mNativePtr == 0) {
                    LLog.e("LynxEngineProxy", "SendCustomEvent failed since mNativePtr is null");
                    return;
                }
                ByteBuffer byteBufferEncodeMessage = LepusBuffer.INSTANCE.encodeMessage(lynxCustomEvent.eventParams());
                if (byteBufferEncodeMessage == null) {
                    iPosition = 0;
                } else {
                    iPosition = byteBufferEncodeMessage.position();
                }
                String strParamsName = lynxCustomEvent.paramsName();
                LynxEngineProxy lynxEngineProxy = LynxEngineProxy.this;
                lynxEngineProxy.nativeSendCustomEvent(lynxEngineProxy.mNativePtr, lynxCustomEvent.getName(), lynxCustomEvent.getTag(), byteBufferEncodeMessage, iPosition, strParamsName);
            }
        });
    }

    public void sendMultiTouchEvent(final LynxTouchEvent lynxTouchEvent) {
        UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: com.lynx.tasm.core.LynxEngineProxy.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                int iPosition;
                if (LynxEngineProxy.this.mNativePtr == 0) {
                    LLog.e("LynxEngineProxy", "sendMultiTouchEvent failed since mNativePtr is null");
                    return;
                }
                ByteBuffer byteBufferEncodeMessage = LepusBuffer.INSTANCE.encodeMessage(lynxTouchEvent.getUITouchMap());
                if (byteBufferEncodeMessage == null) {
                    iPosition = 0;
                } else {
                    iPosition = byteBufferEncodeMessage.position();
                }
                LynxEngineProxy lynxEngineProxy = LynxEngineProxy.this;
                lynxEngineProxy.nativeSendMultiTouchEvent(lynxEngineProxy.mNativePtr, lynxTouchEvent.getName(), byteBufferEncodeMessage, iPosition, lynxTouchEvent.getTimestamp());
            }
        });
    }

    public void sendTouchEvent(final LynxTouchEvent lynxTouchEvent) {
        UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: com.lynx.tasm.core.LynxEngineProxy.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (LynxEngineProxy.this.mNativePtr == 0) {
                    LLog.e("LynxEngineProxy", "sendTouchEvent failed since mNativePtr is null");
                    return;
                }
                LynxTouchEvent.Point clientPoint = lynxTouchEvent.getClientPoint();
                LynxTouchEvent.Point pagePoint = lynxTouchEvent.getPagePoint();
                LynxTouchEvent.Point viewPoint = lynxTouchEvent.getViewPoint();
                LynxEngineProxy lynxEngineProxy = LynxEngineProxy.this;
                lynxEngineProxy.nativeSendTouchEvent(lynxEngineProxy.mNativePtr, lynxTouchEvent.getName(), lynxTouchEvent.getTag(), clientPoint.getX(), clientPoint.getY(), pagePoint.getX(), pagePoint.getY(), viewPoint.getX(), viewPoint.getY(), lynxTouchEvent.getTimestamp());
            }
        });
    }

    public void startEventBubble(final long j) {
        UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: com.lynx.tasm.core.LynxEngineProxy.11
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LynxEngineProxy lynxEngineProxy = LynxEngineProxy.this;
                long j2 = lynxEngineProxy.mNativePtr;
                if (j2 == 0) {
                    LLog.e("LynxEngineProxy", "startEventBubble failed since mNativePtr is null");
                } else {
                    lynxEngineProxy.nativeStartEventBubble(j2, j);
                }
            }
        });
    }

    public void startEventCapture(final long j) {
        UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: com.lynx.tasm.core.LynxEngineProxy.10
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LynxEngineProxy lynxEngineProxy = LynxEngineProxy.this;
                long j2 = lynxEngineProxy.mNativePtr;
                if (j2 == 0) {
                    LLog.e("LynxEngineProxy", "startEventCapture failed since mNativePtr is null");
                } else {
                    lynxEngineProxy.nativeStartEventCapture(j2, j);
                }
            }
        });
    }

    public void startEventGenerate(final LynxEvent lynxEvent) {
        UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: com.lynx.tasm.core.LynxEngineProxy.9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                int iPosition;
                if (LynxEngineProxy.this.mNativePtr == 0) {
                    LLog.e("LynxEngineProxy", "startEventGenerate failed since mNativePtr is null");
                    return;
                }
                ByteBuffer byteBufferEncodeMessage = LepusBuffer.INSTANCE.encodeMessage(lynxEvent.getEventParams());
                if (byteBufferEncodeMessage == null) {
                    iPosition = 0;
                } else {
                    iPosition = byteBufferEncodeMessage.position();
                }
                LynxEngineProxy lynxEngineProxy = LynxEngineProxy.this;
                lynxEngineProxy.nativeStartEventGenerate(lynxEngineProxy.mNativePtr, byteBufferEncodeMessage, iPosition);
            }
        });
    }

    public void startEventFire(final boolean z, final long j) {
        UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: com.lynx.tasm.core.LynxEngineProxy.12
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LynxEngineProxy lynxEngineProxy = LynxEngineProxy.this;
                long j2 = lynxEngineProxy.mNativePtr;
                if (j2 == 0) {
                    LLog.e("LynxEngineProxy", "startEventFire failed since mNativePtr is null");
                } else {
                    lynxEngineProxy.nativeStartEventFire(j2, z, j);
                }
            }
        });
    }

    public void invokeLepusApiCallback(final int i, final String str, final Object obj) {
        UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: com.lynx.tasm.core.LynxEngineProxy.8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LynxEngineProxy lynxEngineProxy = LynxEngineProxy.this;
                long j = lynxEngineProxy.mNativePtr;
                if (j == 0) {
                    LLog.e("LynxEngineProxy", "invokeLepusApiCallback failed since mNativePtr is null");
                } else {
                    lynxEngineProxy.nativeInvokeLepusApiCallback(j, i, str, obj);
                }
            }
        });
    }

    public void onPseudoStatusChanged(final int i, final int i2, final int i3) {
        UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: com.lynx.tasm.core.LynxEngineProxy.7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LynxEngineProxy lynxEngineProxy = LynxEngineProxy.this;
                long j = lynxEngineProxy.mNativePtr;
                if (j == 0) {
                    LLog.e("LynxEngineProxy", "OnPseudoStatusChanged failed since mNativePtr is null");
                } else {
                    lynxEngineProxy.nativeOnPseudoStatusChanged(j, i, i2, i3);
                }
            }
        });
    }

    public void sendGestureEvent(final String str, final int i, final int i2, final ByteBuffer byteBuffer, final int i3) {
        UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: com.lynx.tasm.core.LynxEngineProxy.6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LynxEngineProxy lynxEngineProxy = LynxEngineProxy.this;
                long j = lynxEngineProxy.mNativePtr;
                if (j == 0) {
                    LLog.e("LynxEngineProxy", "sendGestureEvent failed since mNativePtr is null");
                } else {
                    lynxEngineProxy.nativeSendGestureEvent(j, str, i, i2, byteBuffer, i3);
                }
            }
        });
    }
}
