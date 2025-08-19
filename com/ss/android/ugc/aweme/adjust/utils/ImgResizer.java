package com.ss.android.ugc.aweme.adjust.utils;

import X.C1776250wDM;
import X.C1G59;
import X.C2182981AOv;
import X.C421910GZm;
import X.InterfaceC2182901AOn;
import X.InterfaceC2182911AOo;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.BitmapUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class ImgResizer {
    public final String LIZ;
    public final float LIZIZ;
    public final InterfaceC2182911AOo LIZJ;
    public final InterfaceC2182901AOn LIZLLL;
    public int LJ;
    public int LJFF;
    public Bitmap LJI;
    public final BitmapFactory.Options LJII;
    public boolean LJIIIIZZ;
    public int LJIIIZ;

    public static final class Builder {
        public String LIZ = "";
        public float LIZIZ;
        public final Lazy LIZJ;
        public final InterfaceC2182911AOo LIZLLL;
        public final Lazy LJ;
        public final InterfaceC2182901AOn LJFF;

        public Builder() {
            Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 155));
            this.LIZJ = lazy;
            this.LIZLLL = (InterfaceC2182911AOo) lazy.getValue();
            Lazy lazy2 = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(55));
            this.LJ = lazy2;
            this.LJFF = (InterfaceC2182901AOn) lazy2.getValue();
        }
    }

    public final void LIZ() {
        if (this.LJIIIIZZ) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(this.LIZ, this.LJII);
        this.LJIIIZ = BitmapUtils.readPictureDegree(this.LIZ);
        this.LJIIIIZZ = true;
        BitmapFactory.Options options = this.LJII;
        new RectRatio(options.outWidth, options.outHeight);
        BitmapFactory.Options options2 = this.LJII;
        this.LJ = options2.outWidth;
        this.LJFF = options2.outHeight;
        int i = this.LJIIIZ;
        if (i == 90 || i == 270) {
            BitmapFactory.Options options3 = this.LJII;
            new RectRatio(options3.outHeight, options3.outWidth);
            BitmapFactory.Options options4 = this.LJII;
            this.LJ = options4.outHeight;
            this.LJFF = options4.outWidth;
        }
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageAdjust: startDecodeBitMap, degree:");
        sb.append(this.LJIIIZ);
        C1G59.LJIILIIL(c1776250wDM, StringBuilderCache.release(sb));
        Bitmap bitmapLIZ = C421910GZm.LIZ((int) this.LIZIZ, new File(this.LIZ));
        Intrinsics.checkNotNullExpressionValue(bitmapLIZ, "decodeResizeBitmap(...)");
        if (this.LJIIIZ > 0) {
            Matrix matrix = new Matrix();
            matrix.postRotate(this.LJIIIZ);
            float[] fArrLIZ = C2182981AOv.LIZ(matrix);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ImageAdjust: scale bitmap by matrix : scaleX:");
            sb2.append(fArrLIZ[0]);
            sb2.append(", scaleY:");
            sb2.append(fArrLIZ[1]);
            C1G59.LJIILIIL(c1776250wDM, StringBuilderCache.release(sb2));
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapLIZ, 0, 0, bitmapLIZ.getWidth(), bitmapLIZ.getHeight(), matrix, false);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            if (!Intrinsics.areEqual(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, bitmapLIZ)) {
                bitmapLIZ.recycle();
            }
            this.LJI = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
            return;
        }
        this.LJI = bitmapLIZ;
    }

    public ImgResizer(Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZ = builder.LIZ;
        this.LIZIZ = builder.LIZIZ;
        this.LIZJ = builder.LIZLLL;
        this.LIZLLL = builder.LJFF;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        this.LJII = options;
    }

    /* loaded from: classes30.dex */
    public static final class RectRatio extends RectF {
        public RectRatio(float f, float f2) {
            ((RectF) this).right = f;
            ((RectF) this).bottom = f2;
        }
    }
}
