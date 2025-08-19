package com.lynx.tasm;

import X.InterfaceC2292231Eh8;
import X.InterfaceC2293081EiV;
import android.graphics.Bitmap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.ILynxUIRenderer;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;

/* loaded from: classes46.dex */
public class LynxDevToolDelegateImpl implements InterfaceC2293081EiV {
    public WeakReference<LynxTemplateRender> mRender;

    public String getActualScreenshotMode() {
        ILynxUIRenderer lynxUIRenderer = getLynxUIRenderer();
        if (lynxUIRenderer != null) {
            return lynxUIRenderer.getActualScreenshotMode();
        }
        return "fullscreen";
    }

    public Bitmap getBitmapOfView() {
        ILynxUIRenderer lynxUIRenderer = getLynxUIRenderer();
        if (lynxUIRenderer != null) {
            return lynxUIRenderer.getBitmapOfView();
        }
        return null;
    }

    private ILynxUIRenderer getLynxUIRenderer() {
        LynxTemplateRender lynxTemplateRender = this.mRender.get();
        if (lynxTemplateRender != null) {
            return lynxTemplateRender.lynxUIRenderer();
        }
        return null;
    }

    public LynxDevToolDelegateImpl(LynxTemplateRender lynxTemplateRender) {
        this.mRender = new WeakReference<>(lynxTemplateRender);
    }

    @Override // X.InterfaceC2293081EiV
    public void onDispatchMessageEvent(final ReadableMap readableMap) {
        UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: com.lynx.tasm.LynxDevToolDelegateImpl.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: com.lynx.tasm.LynxDevToolDelegateImpl.1.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        LynxTemplateRender lynxTemplateRender = LynxDevToolDelegateImpl.this.mRender.get();
                        if (lynxTemplateRender == null) {
                            return;
                        }
                        lynxTemplateRender.dispatchMessageEvent(readableMap);
                    }
                });
            }
        });
    }

    public void scrollIntoViewFromUI(int i) {
        ILynxUIRenderer lynxUIRenderer = getLynxUIRenderer();
        if (lynxUIRenderer != null) {
            lynxUIRenderer.scrollIntoViewFromUI(i);
        }
    }

    public float[] getTransformValue(int i, float[] fArr) {
        ILynxUIRenderer lynxUIRenderer = getLynxUIRenderer();
        if (lynxUIRenderer != null) {
            return lynxUIRenderer.getTransformValue(i, fArr);
        }
        return new float[0];
    }

    public void takeScreenshot(InterfaceC2292231Eh8 interfaceC2292231Eh8, String str) {
        ILynxUIRenderer lynxUIRenderer = getLynxUIRenderer();
        if (lynxUIRenderer != null) {
            lynxUIRenderer.takeScreenshot(interfaceC2292231Eh8, str);
        }
    }

    public int getNodeForLocation(float f, float f2, String str) {
        ILynxUIRenderer lynxUIRenderer = getLynxUIRenderer();
        if (lynxUIRenderer != null) {
            return lynxUIRenderer.getNodeForLocation(f, f2, str);
        }
        return 0;
    }
}
