package com.lynx.tasm.behavior.ui.list.container;

import android.content.Context;
import android.view.Choreographer;
import com.lynx.tasm.utils.DeviceUtils;
import com.lynx.tasm.utils.UnitUtils;

/* loaded from: classes46.dex */
public abstract class UIListAutoScroller {
    public int mAutoRatePerFrame;
    public boolean mAutoStopOnBounds = true;
    public Choreographer.FrameCallback mFrameCallback;
    public boolean mStart;

    public abstract boolean canScroll(int i);

    public abstract void onAutoScrollEnd();

    public abstract void onAutoScrollError(String str);

    public abstract void onAutoScrollStart();

    public abstract void scrollBy(int i);

    private void autoScroll() {
        this.mFrameCallback = new Choreographer.FrameCallback() { // from class: com.lynx.tasm.behavior.ui.list.container.UIListAutoScroller.1
            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long j) {
                UIListAutoScroller uIListAutoScroller = UIListAutoScroller.this;
                boolean zCanScroll = uIListAutoScroller.canScroll(uIListAutoScroller.mAutoRatePerFrame);
                if (zCanScroll) {
                    UIListAutoScroller uIListAutoScroller2 = UIListAutoScroller.this;
                    uIListAutoScroller2.scrollBy(uIListAutoScroller2.mAutoRatePerFrame);
                }
                UIListAutoScroller uIListAutoScroller3 = UIListAutoScroller.this;
                if (uIListAutoScroller3.mStart && (zCanScroll || !uIListAutoScroller3.mAutoStopOnBounds)) {
                    if (uIListAutoScroller3.mFrameCallback != null) {
                        Choreographer.getInstance().postFrameCallback(UIListAutoScroller.this.mFrameCallback);
                    }
                } else {
                    uIListAutoScroller3.onAutoScrollEnd();
                    UIListAutoScroller.this.removeFrameCallback();
                }
            }
        };
        Choreographer.getInstance().postFrameCallback(this.mFrameCallback);
    }

    public void removeFrameCallback() {
        if (this.mFrameCallback != null) {
            Choreographer.getInstance().removeFrameCallback(this.mFrameCallback);
            this.mFrameCallback = null;
        }
    }

    public void setAutoScrollParams(boolean z, boolean z2) {
        this.mStart = z;
        this.mAutoStopOnBounds = z2;
    }

    public void execute(String str, Context context) {
        int iMin;
        if (this.mStart) {
            int px = (int) UnitUtils.toPx(str, 0.0f);
            if (px == 0) {
                onAutoScrollError("rate is not right");
                return;
            }
            int refreshRate = (int) DeviceUtils.getRefreshRate(context);
            if (refreshRate <= 0) {
                refreshRate = 60;
            }
            if (px > 0) {
                iMin = Math.max(px / refreshRate, 1);
            } else {
                iMin = Math.min(px / refreshRate, -1);
            }
            this.mAutoRatePerFrame = iMin;
            removeFrameCallback();
            onAutoScrollStart();
            autoScroll();
            return;
        }
        onAutoScrollEnd();
        removeFrameCallback();
    }
}
