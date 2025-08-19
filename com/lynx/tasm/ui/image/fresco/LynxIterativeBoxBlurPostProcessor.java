package com.lynx.tasm.ui.image.fresco;

import android.graphics.Bitmap;
import com.facebook.imagepipeline.postprocessors.IterativeBoxBlurPostProcessor;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;

/* loaded from: classes30.dex */
public class LynxIterativeBoxBlurPostProcessor extends IterativeBoxBlurPostProcessor {
    public WeakReference<LynxContext> mLynxContextRef;

    @Override // com.facebook.imagepipeline.postprocessors.IterativeBoxBlurPostProcessor, com.facebook.imagepipeline.request.BasePostprocessor
    public void process(Bitmap bitmap) {
        try {
            super.process(bitmap);
        } catch (UnsatisfiedLinkError unused) {
            UIThreadUtils.runOnUiThread(new Runnable() { // from class: com.lynx.tasm.ui.image.fresco.LynxIterativeBoxBlurPostProcessor.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    WeakReference<LynxContext> weakReference = LynxIterativeBoxBlurPostProcessor.this.mLynxContextRef;
                    if (weakReference != null && weakReference.get() != null) {
                        LynxIterativeBoxBlurPostProcessor.this.mLynxContextRef.get().handleLynxError(new LynxError(220301, "blur-radius/drop-shadow is not supported in this app and it will crash in lower versions", "Please remove blur-radius/drop-shadow props in image/filter-image.", "error", -3));
                    }
                }
            });
        }
    }

    public LynxIterativeBoxBlurPostProcessor(int i, LynxContext lynxContext) {
        super(i);
        this.mLynxContextRef = new WeakReference<>(lynxContext);
    }
}
