package com.facebook.imagepipeline.filter;

import android.content.Context;
import android.graphics.Bitmap;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import com.facebook.common.internal.Preconditions;

/* loaded from: classes46.dex */
public abstract class RenderScriptBlurFilter {
    public static boolean canUseRenderScript() {
        return true;
    }

    public static void blurBitmap(Bitmap bitmap, Bitmap bitmap2, Context context, int i) {
        boolean z;
        Preconditions.checkNotNull(bitmap);
        Preconditions.checkNotNull(bitmap2);
        Preconditions.checkNotNull(context);
        if (i > 0 && i <= 25) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z);
        try {
            RenderScript renderScriptCreate = RenderScript.create(context);
            try {
                ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
                Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmap2);
                Allocation allocationCreateFromBitmap2 = Allocation.createFromBitmap(renderScriptCreate, bitmap);
                scriptIntrinsicBlurCreate.setRadius(i);
                scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
                scriptIntrinsicBlurCreate.forEach(allocationCreateFromBitmap2);
                allocationCreateFromBitmap2.copyTo(bitmap);
                if (renderScriptCreate != null) {
                    renderScriptCreate.destroy();
                }
            } finally {
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
