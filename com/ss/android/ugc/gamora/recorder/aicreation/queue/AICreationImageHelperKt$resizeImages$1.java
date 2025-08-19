package com.ss.android.ugc.gamora.recorder.aicreation.queue;

import X.C0GHY;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final /* synthetic */ class AICreationImageHelperKt$resizeImages$1 extends FunctionReferenceImpl implements Function2<Bitmap, Integer, Bitmap> {
    public static final AICreationImageHelperKt$resizeImages$1 INSTANCE = new AICreationImageHelperKt$resizeImages$1();

    public AICreationImageHelperKt$resizeImages$1() {
        super(2, C0GHY.class, "resizeBitmap", "resizeBitmap(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;", 1);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Bitmap invoke(Bitmap bitmap, Integer num) {
        return invoke(bitmap, num.intValue());
    }

    public final Bitmap invoke(Bitmap p0, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(p0, "p0");
        int width = p0.getWidth();
        int height = p0.getHeight();
        if (width > 0 && height > 0 && width > i && height > i) {
            if (width > height) {
                int i3 = (width * i) / height;
                i2 = i;
                i = i3;
            } else {
                i2 = (height * i) / width;
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(p0, i, i2, true);
        }
        return null;
    }
}
