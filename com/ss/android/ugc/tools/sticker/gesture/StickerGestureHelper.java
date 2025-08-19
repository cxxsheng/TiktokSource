package com.ss.android.ugc.tools.sticker.gesture;

import X.AbstractC733370Siy;
import X.C737430SpW;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.sticker.ab.StickerHelpBoxBtnOpt;
import com.ss.android.ugc.tools.sticker.gesture.safearea.SafeAreaHelper;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class StickerGestureHelper {
    public final BaseSticker LIZ;
    public final Lazy LIZIZ;

    public final SafeAreaHelper LIZJ() {
        return (SafeAreaHelper) this.LIZIZ.getValue();
    }

    public float LIZ(float f) {
        return this.LIZ.LJJJJLI() - f;
    }

    public final float LIZIZ(float f) {
        if (!this.LIZ.LJJJJL()) {
            return f * this.LIZ.LJJJJZI();
        }
        return f;
    }

    public StickerGestureHelper(BaseSticker sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        this.LIZ = sticker;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1323));
    }

    public final boolean LIZLLL(float f) {
        AbstractC733370Siy abstractC733370SiyLJJJJJL = this.LIZ.LJJJJJL();
        float scale = abstractC733370SiyLJJJJJL.getScale();
        float f2 = scale * f;
        float fLJIILLIIL = abstractC733370SiyLJJJJJL.LJIILLIIL();
        float fLJIIZILJ = abstractC733370SiyLJJJJJL.LJIIZILJ();
        if (StickerHelpBoxBtnOpt.LIZ()) {
            abstractC733370SiyLJJJJJL.LIZIZ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[StickerGestureHelper:isCanScale] deltaScale: ");
        sb.append(f);
        sb.append(", curScale: ");
        sb.append(scale);
        sb.append(", minScale: ");
        sb.append(fLJIIZILJ);
        sb.append(", maxScale: ");
        sb.append(fLJIILLIIL);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        if (f <= 1.0f) {
            if (f2 <= abstractC733370SiyLJJJJJL.LJIIZILJ()) {
                return false;
            }
            return true;
        }
        if (f2 >= abstractC733370SiyLJJJJJL.LJIILLIIL()) {
            return false;
        }
        return true;
    }

    public void LJ(float f, float f2) {
        LIZJ().LIZLLL(f, f2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[StickerGestureHelper:onMove] deltaXInPixel: ");
        String str = String.format("%.6f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        sb.append(str);
        sb.append(", deltaYInPixel: ");
        String str2 = String.format("%.6f", Arrays.copyOf(new Object[]{Float.valueOf(f2)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        sb.append(str2);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        this.LIZ.LJJJJJL().LJIIIZ(f, f2);
        this.LIZ.LLFF(false);
        this.LIZ.LJJJJJL().hideBubble();
    }
}
