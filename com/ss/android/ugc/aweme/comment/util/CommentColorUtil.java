package com.ss.android.ugc.aweme.comment.util;

import X.C0X2S;
import X.C847820X7p;
import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class CommentColorUtil {
    public static final CommentColorUtil LIZ = new CommentColorUtil();

    @JvmStatic
    public static final int LIZ(Context context, int i, CommentColorMode colorMode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(colorMode, "colorMode");
        int i2 = C0X2S.LIZ[colorMode.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i);
                }
                throw new NoWhenBranchMatchedException();
            }
            return C847820X7p.LIZJ(i, context);
        }
        return C847820X7p.LIZ(i, context);
    }

    @JvmStatic
    public static final Drawable LIZIZ(Context context, int i, CommentColorMode colorMode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(colorMode, "colorMode");
        int i2 = C0X2S.LIZ[colorMode.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    return ContextCompat.getDrawable(context, i);
                }
                throw new NoWhenBranchMatchedException();
            }
            return C847820X7p.LIZLLL(context, i);
        }
        return C847820X7p.LIZIZ(context, i);
    }

    @JvmStatic
    public static final Drawable LIZJ(int i, int i2, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Drawable drawable = ContextCompat.getDrawable(context, i);
        if (drawable == null) {
            return null;
        }
        DrawableCompat.wrap(drawable);
        Drawable drawableMutate = drawable.mutate();
        Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
        DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i2));
        return drawableMutate;
    }

    public static void LJ(DuxImageView imageView, int i, CommentColorMode colorMode) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(colorMode, "colorMode");
        Drawable drawable = imageView.getDrawable();
        DrawableCompat.wrap(drawable);
        Drawable drawableMutate = drawable.mutate();
        Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
        Context context = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DrawableCompat.setTint(drawableMutate, LIZ(context, i, colorMode));
    }

    @JvmStatic
    public static final void LIZLLL(Context context, Drawable drawable, int i, CommentColorMode colorMode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        Intrinsics.checkNotNullParameter(colorMode, "colorMode");
        DrawableCompat.setTint(drawable, LIZ(context, i, colorMode));
    }

    @JvmStatic
    public static final Drawable tintDrawable(Context context, int i, int i2, CommentColorMode colorMode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(colorMode, "colorMode");
        Drawable drawable = ContextCompat.getDrawable(context, i);
        if (drawable == null) {
            return null;
        }
        DrawableCompat.wrap(drawable);
        Drawable drawableMutate = drawable.mutate();
        Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
        DrawableCompat.setTint(drawableMutate, LIZ(context, i2, colorMode));
        return drawableMutate;
    }
}
