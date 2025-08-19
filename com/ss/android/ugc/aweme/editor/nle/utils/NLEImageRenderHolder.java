package com.ss.android.ugc.aweme.editor.nle.utils;

import com.bytedance.ies.nleimage.jni.NLEImage;
import com.bytedance.ies.nleimage.jni.NLEImageRender;
import com.bytedance.ies.nleimage.jni.NLEImageSwigJNI;
import com.bytedance.ies.nleimage.jni.ResourceHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class NLEImageRenderHolder {
    public final ResourceHandler LIZ;
    public final Lazy LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;

    public final NLEImageRender LIZLLL() {
        Object value = this.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (NLEImageRender) value;
    }

    public final void LIZIZ(int[] size) {
        Intrinsics.checkNotNullParameter(size, "size");
        NLEImageRender nLEImageRenderLIZLLL = LIZLLL();
        NLEImageSwigJNI.NLEImageRender_getConstraintSize(nLEImageRenderLIZLLL.LIZ, nLEImageRenderLIZLLL, size);
    }

    public final void LIZJ(NLEImage nLEImage) {
        if (this.LIZLLL) {
            if (nLEImage != null) {
                NLEImageSwigJNI.NLEImage_detachRender(nLEImage.LIZ, nLEImage);
            }
            this.LIZLLL = false;
        }
    }

    public NLEImageRenderHolder(ResourceHandler mResourceManager) {
        Intrinsics.checkNotNullParameter(mResourceManager, "mResourceManager");
        this.LIZ = mResourceManager;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS883S0100000_52(this, 134));
    }

    public final boolean LIZ(NLEImage nLEImage) {
        if (nLEImage != null && this.LIZJ && !this.LIZLLL && nLEImage.LIZ(LIZLLL()) == 0) {
            this.LIZLLL = true;
            return true;
        }
        return false;
    }
}
