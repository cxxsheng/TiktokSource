package com.lynx.tasm.behavior.shadow;

import android.view.View;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes46.dex */
public class ViewLayoutTick implements LayoutTick {
    public Runnable mRunnable;
    public View mView;

    public void triggerLayout() {
        Runnable runnable = this.mRunnable;
        if (runnable != null) {
            runnable.run();
        }
        this.mRunnable = null;
    }

    public void attach(View view) {
        this.mView = view;
    }

    public ViewLayoutTick(View view) {
        this.mView = view;
    }

    @Override // com.lynx.tasm.behavior.shadow.LayoutTick
    public void request(final Runnable runnable) {
        UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: com.lynx.tasm.behavior.shadow.ViewLayoutTick.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                View view = ViewLayoutTick.this.mView;
                if (view != null) {
                    view.requestLayout();
                }
                ViewLayoutTick.this.mRunnable = runnable;
            }
        });
    }
}
