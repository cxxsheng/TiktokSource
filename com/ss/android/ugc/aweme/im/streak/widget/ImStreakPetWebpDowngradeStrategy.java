package com.ss.android.ugc.aweme.im.streak.widget;

import X.C1877610yqq;
import X.C1889860zAb;
import X.C1889890zAe;
import X.C1890190zB8;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.GlobalProxyLancet;
import com.facebook.imagepipeline.image.CloseableAnimatedImage;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ImStreakPetWebpDowngradeStrategy {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(492));

    public static Bitmap LIZ(CloseableAnimatedImage animatedImage, int i) {
        Intrinsics.checkNotNullParameter(animatedImage, "animatedImage");
        if (animatedImage.getImageResult() == null) {
            return null;
        }
        int width = animatedImage.getWidth();
        int height = animatedImage.getHeight();
        C1889890zAe c1889890zAe = new C1889890zAe(new C1877610yqq(), new C1889860zAb(new C1890190zB8(), animatedImage.getImageResult(), new Rect(0, 0, width, height)));
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        c1889890zAe.LIZ(i, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }
}
