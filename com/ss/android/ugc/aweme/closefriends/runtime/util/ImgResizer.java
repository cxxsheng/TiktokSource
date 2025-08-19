package com.ss.android.ugc.aweme.closefriends.runtime.util;

import X.C1771850w6G;
import X.C1804480wwt;
import X.InterfaceC1804590wx4;
import X.InterfaceC1804600wx5;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.closefriends.runtime.util.ImgResizer;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class ImgResizer {
    public final String LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final InterfaceC1804590wx4 LIZLLL;
    public final InterfaceC1804600wx5 LJ;
    public Bitmap LJFF;
    public Bitmap LJI;
    public final BitmapFactory.Options LJII;
    public boolean LJIIIIZZ;
    public RectRatio LJIIIZ;

    public static final class Builder {
        public String LIZ = "";
        public float LIZIZ;
        public float LIZJ;
        public final Lazy LIZLLL;
        public InterfaceC1804590wx4 LJ;
        public final Lazy LJFF;
        public final InterfaceC1804600wx5 LJI;

        public Builder() {
            Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 255));
            this.LIZLLL = lazy;
            this.LJ = (InterfaceC1804590wx4) lazy.getValue();
            Lazy lazy2 = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(132));
            this.LJFF = lazy2;
            this.LJI = (InterfaceC1804600wx5) lazy2.getValue();
        }
    }

    public final void LIZ() {
        try {
            Bitmap bitmap = this.LJFF;
            if (bitmap == null) {
                Intrinsics.throwUninitializedPropertyAccessException("originBitmap");
                bitmap = null;
            }
            InterfaceC1804590wx4 interfaceC1804590wx4 = this.LIZLLL;
            RectF rectF = new RectF(0.0f, 0.0f, this.LIZIZ, this.LIZJ);
            Rect rect = new Rect();
            rectF.roundOut(rect);
            Bitmap bitmap2 = this.LJFF;
            if (bitmap2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("originBitmap");
                bitmap2 = null;
            }
            int width = bitmap2.getWidth();
            Bitmap bitmap3 = this.LJFF;
            if (bitmap3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("originBitmap");
                bitmap3 = null;
            }
            Rect rect2 = new Rect(0, 0, width, bitmap3.getHeight());
            if (this.LJIIIZ == null) {
                Intrinsics.throwUninitializedPropertyAccessException("originImgRectR");
            }
            Matrix matrixLIZ = interfaceC1804590wx4.LIZ(rect, rect2);
            if (matrixLIZ != null) {
                C1804480wwt.LIZ(matrixLIZ);
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrixLIZ, false);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                if (!Intrinsics.areEqual(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, bitmap)) {
                    bitmap.recycle();
                }
                bitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
            }
            InterfaceC1804600wx5 interfaceC1804600wx5 = this.LJ;
            Rect rect3 = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
            if (this.LJIIIZ == null) {
                Intrinsics.throwUninitializedPropertyAccessException("originImgRectR");
            }
            interfaceC1804600wx5.LIZ(rect3);
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, rect3.left, rect3.top, rect3.width(), rect3.height());
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(...)");
            if (!Intrinsics.areEqual(bitmap, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2)) {
                bitmap.recycle();
            }
            this.LJI = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2;
        } catch (OutOfMemoryError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.ru.uti.ImgResizer", "createResultBitmapByResizeStrategy", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
            C1771850w6G.LIZIZ("createResultBitmapByResizeStrategy outOfMemoryError");
        }
    }

    public ImgResizer(Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZ = builder.LIZ;
        this.LIZIZ = builder.LIZIZ;
        this.LIZJ = builder.LIZJ;
        this.LIZLLL = builder.LJ;
        this.LJ = builder.LJI;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        this.LJII = options;
    }

    public static void LIZIZ(ImgResizer imgResizer) {
        if (!imgResizer.LJIIIIZZ) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(imgResizer.LIZ, imgResizer.LJII);
            int iLJ = FileMetaInfoQueryManager.LJ(14, imgResizer.LIZ);
            imgResizer.LJIIIIZZ = true;
            BitmapFactory.Options options = imgResizer.LJII;
            imgResizer.LJIIIZ = new RectRatio(options.outWidth, options.outHeight);
            if (iLJ == 90 || iLJ == 270) {
                BitmapFactory.Options options2 = imgResizer.LJII;
                imgResizer.LJIIIZ = new RectRatio(options2.outHeight, options2.outWidth);
            }
            String str = imgResizer.LIZ;
            BitmapFactory.Options options3 = imgResizer.LJII;
            options3.inJustDecodeBounds = false;
            if (Build.VERSION.SDK_INT >= 26) {
                options3.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            }
            Bitmap origin = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options3);
            if (iLJ > 0) {
                Intrinsics.checkNotNull(origin);
                Intrinsics.checkNotNullParameter(origin, "origin");
                int width = origin.getWidth();
                int height = origin.getHeight();
                Matrix matrix = new Matrix();
                matrix.setRotate(iLJ);
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(origin, 0, 0, width, height, matrix, false);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                if (!Intrinsics.areEqual(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, origin) && !origin.isRecycled()) {
                    origin.recycle();
                }
                origin = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
            }
            Intrinsics.checkNotNullExpressionValue(origin, "let(...)");
            imgResizer.LJFF = origin;
        }
    }

    public static final class RectRatio extends RectF {
        public static final Parcelable.Creator<RectRatio> CREATOR = new Parcelable.Creator<RectRatio>() { // from class: X.0wx0
            @Override // android.os.Parcelable.Creator
            public final ImgResizer.RectRatio[] newArray(int i) {
                return new ImgResizer.RectRatio[i];
            }

            @Override // android.os.Parcelable.Creator
            public final ImgResizer.RectRatio createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new ImgResizer.RectRatio(parcel.readFloat(), parcel.readFloat());
            }
        };
        public final float a;
        public final float b;

        @Override // android.graphics.RectF, android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeFloat(this.a);
            dest.writeFloat(this.b);
        }

        public RectRatio(float f, float f2) {
            this.a = f;
            this.b = f2;
            ((RectF) this).right = f;
            ((RectF) this).bottom = f2;
        }
    }
}
