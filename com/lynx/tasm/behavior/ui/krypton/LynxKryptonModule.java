package com.lynx.tasm.behavior.ui.krypton;

import X.AbstractC1804630wx8;
import com.lynx.tasm.LynxGroup;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.BehaviorRegistry;
import com.lynx.tasm.behavior.LynxContext;

/* loaded from: classes30.dex */
public class LynxKryptonModule extends AbstractC1804630wx8 {
    public LynxKryptonHelper mKryptonHelper;
    public long mNativePtr;

    private native long nativeCreate();

    private native void nativeDestroy(long j);

    private native long nativeGetExtensionDelegatePtr(long j, long j2);

    public LynxKryptonHelper getLynxKryptonHelper() {
        return this.mKryptonHelper;
    }

    @Override // X.AbstractC1804630wx8
    public void destroy() {
        this.mKryptonHelper.deInit();
        nativeDestroy(this.mNativePtr);
        this.mNativePtr = 0L;
    }

    @Override // X.AbstractC1804630wx8
    public void setUp() {
        LLog.i("LynxKryptonModule", "LynxKryptonModule setup");
        LynxGroup lynxGroup = this.mGroup;
        if (lynxGroup != null && lynxGroup.enableCanvas()) {
            this.mKryptonHelper.setupCanvasIfEnableCanvas();
        }
    }

    @Override // X.AbstractC1804630wx8
    public long getExtensionDelegatePtr() {
        if (this.mNativePtr == 0) {
            LLog.e("LynxKryptonModule", "native ptr is 0");
            return 0L;
        }
        CanvasRuntimeMediator canvasRuntimeMediator = new CanvasRuntimeMediator(this.mContext);
        this.mKryptonHelper.registerCanvasRuntimeMediator(canvasRuntimeMediator);
        long nativePtr = canvasRuntimeMediator.getNativePtr();
        if (nativePtr == 0) {
            LLog.e("LynxKryptonModule", "mediator ptr is 0");
            return 0L;
        }
        long jNativeGetExtensionDelegatePtr = nativeGetExtensionDelegatePtr(this.mNativePtr, nativePtr);
        canvasRuntimeMediator.resetNativePtr(nativePtr);
        return jNativeGetExtensionDelegatePtr;
    }

    public LynxKryptonModule(LynxContext lynxContext, LynxGroup lynxGroup, BehaviorRegistry behaviorRegistry) {
        super(lynxContext, lynxGroup, behaviorRegistry);
        this.mKryptonHelper = new LynxKryptonHelper(behaviorRegistry);
        this.mNativePtr = nativeCreate();
        LLog.i("LynxKryptonModule", "LynxKryptonModule create");
    }
}
