package com.lynx.tasm.ui.image;

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import com.facebook.common.internal.Objects;
import com.facebook.common.internal.Preconditions;
import com.facebook.drawee.interfaces.DraweeHierarchy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes32.dex */
public class LynxDraweeHolder<DH extends DraweeHierarchy> {
    public LynxAbstractDraweeController mController;
    public DH mHierarchy;
    public volatile boolean mIsControllerAttached;
    public boolean mIsHolderAttached;
    public boolean mIsVisible = true;

    public boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public LynxAbstractDraweeController getController() {
        return this.mController;
    }

    public DH getHierarchy() {
        DH dh = this.mHierarchy;
        Preconditions.checkNotNull(dh);
        return dh;
    }

    public boolean hasHierarchy() {
        if (this.mHierarchy != null) {
            return true;
        }
        return false;
    }

    public void onAttach() {
        this.mIsHolderAttached = true;
        this.mIsControllerAttached = true;
    }

    public void onDetach() {
        this.mIsHolderAttached = false;
        detachController();
    }

    public void doAttach() {
        LynxAbstractDraweeController lynxAbstractDraweeController = this.mController;
        if (lynxAbstractDraweeController != null && lynxAbstractDraweeController.getHierarchy() != null) {
            this.mController.onAttach();
        }
    }

    public Drawable getTopLevelDrawable() {
        DH dh = this.mHierarchy;
        if (dh == null) {
            return null;
        }
        return dh.getTopLevelDrawable();
    }

    public boolean isControllerValid() {
        LynxAbstractDraweeController lynxAbstractDraweeController = this.mController;
        if (lynxAbstractDraweeController != null && lynxAbstractDraweeController.getHierarchy() == this.mHierarchy) {
            return true;
        }
        return false;
    }

    private void attachController() {
        if (this.mIsControllerAttached) {
            return;
        }
        this.mIsControllerAttached = true;
        ImageUtils.runOnImageAsyncThread(new Runnable() { // from class: com.lynx.tasm.ui.image.LynxDraweeHolder.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LynxDraweeHolder.this.doAttach();
            }
        });
    }

    private void detachController() {
        if (!this.mIsControllerAttached) {
            return;
        }
        this.mIsControllerAttached = false;
        ImageUtils.runOnImageAsyncThread(new Runnable() { // from class: com.lynx.tasm.ui.image.LynxDraweeHolder.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (LynxDraweeHolder.this.isControllerValid()) {
                    LynxDraweeHolder.this.mController.onDetach();
                }
            }
        });
    }

    public String toString() {
        Objects.ToStringHelper stringHelper = Objects.toStringHelper(this);
        stringHelper.add("controllerAttached", this.mIsControllerAttached);
        stringHelper.add("holderAttached", this.mIsHolderAttached);
        stringHelper.add("drawableVisible", this.mIsVisible);
        return stringHelper.toString();
    }

    public void setHierarchy(DH dh) {
        this.mHierarchy = dh;
    }

    public static <DH extends DraweeHierarchy> LynxDraweeHolder<DH> create(DH dh) {
        return new LynxDraweeHolder<>(dh);
    }

    public LynxDraweeHolder(DH dh) {
        if (dh != null) {
            setHierarchy(dh);
        }
    }

    public void setController(LynxAbstractDraweeController lynxAbstractDraweeController) {
        boolean z = this.mIsControllerAttached;
        if (z) {
            detachController();
        }
        if (isControllerValid()) {
            this.mController.setHierarchy(null);
        }
        this.mController = lynxAbstractDraweeController;
        if (lynxAbstractDraweeController != null) {
            lynxAbstractDraweeController.setHierarchy(this.mHierarchy);
        }
        if (z) {
            attachController();
        }
    }
}
