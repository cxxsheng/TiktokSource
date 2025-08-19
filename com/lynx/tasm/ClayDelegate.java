package com.lynx.tasm;

import X.InterfaceC2292231Eh8;
import android.graphics.Bitmap;
import android.view.KeyEvent;
import com.lynx.tasm.behavior.LynxContext;

/* loaded from: classes46.dex */
public interface ClayDelegate {

    public enum RenderMode {
        SURFACE,
        TEXTURE,
        SYNC,
        DELEGATE
    }

    boolean dispatchKeyEvent(KeyEvent keyEvent);

    Bitmap getBitmapOfView();

    int getNodeForLocation(int i, int i2);

    RenderMode getRenderMode();

    float[] getTransformValue(int i, float[] fArr);

    long getUIDelegatePtr();

    void onCreateTemplateRenderer(LynxContext lynxContext);

    void onDestroy();

    void onEnterBackground();

    void onEnterForeground();

    void onPageConfigDecoded(PageConfig pageConfig);

    void reloadAndInit();

    void takeScreenshot(InterfaceC2292231Eh8 interfaceC2292231Eh8);
}
