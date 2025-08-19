package com.lynx.tasm.behavior;

import android.util.DisplayMetrics;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.mapbuffer.ReadableMapBuffer;

/* loaded from: classes46.dex */
public abstract class LayoutContext {
    public boolean mDestroyed;
    public long mNativeLayoutContextPtr;
    public long mNativePtr;

    private native long nativeCreateLayoutContext(Object obj);

    private native void nativeTriggerLayout(long j);

    public abstract void attachLayoutNodeManager(long j);

    public abstract int createNode(int i, String str, ReadableMap readableMap, ReadableMapBuffer readableMapBuffer, ReadableArray readableArray, boolean z);

    public void destroy() {
        this.mDestroyed = true;
    }

    public abstract void destroyNodes(int[] iArr);

    public abstract void dispatchOnLayout(int i, int i2, int i3, int i4, int i5);

    public abstract void dispatchOnLayoutBefore(int i);

    public abstract Object getExtraBundle(int i);

    public abstract DisplayMetrics getScreenMetrics();

    public abstract void insertNode(int i, int i2, int i3);

    public abstract void moveNode(int i, int i2, int i3, int i4);

    public abstract void removeNode(int i, int i2, int i3);

    public abstract void scheduleLayout();

    public abstract void setFontFaces(ReadableMap readableMap);

    public abstract void updateProps(int i, ReadableMap readableMap, ReadableMapBuffer readableMapBuffer, ReadableArray readableArray);

    public long getNativeLayoutContextPtr() {
        return this.mNativeLayoutContextPtr;
    }

    public boolean isDestroyed() {
        return this.mDestroyed;
    }

    public void detachNativePtr() {
        this.mNativePtr = 0L;
    }

    public void triggerLayout() {
        long j = this.mNativePtr;
        if (j != 0) {
            nativeTriggerLayout(j);
        }
    }

    public void attachNativePtr(long j) {
        this.mNativePtr = j;
    }

    public void createNativeLayoutContext(Object obj) {
        this.mNativeLayoutContextPtr = nativeCreateLayoutContext(obj);
    }
}
