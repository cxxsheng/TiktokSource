package com.ss.android.ugc.aweme.social.util;

import X.C2255171D8m;
import X.C2317371Fga;
import X.C2382801I9j;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ImageBitmapUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(454));

    public static int[] LIZJ(Bitmap bitmap) {
        if (bitmap != null) {
            Object value = LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((IFamiliarToolsServiceProxy) value).LJFF();
            return C2255171D8m.LIZ.LJII(bitmap, false);
        }
        return new int[]{ViewCompat.MEASURED_STATE_MASK, ViewCompat.MEASURED_STATE_MASK};
    }

    public static int[] LJ(Bitmap bitmap) {
        List listLIZLLL = LIZLLL(bitmap);
        if (((ArrayList) listLIZLLL).isEmpty()) {
            return new int[]{ViewCompat.MEASURED_STATE_MASK, ViewCompat.MEASURED_STATE_MASK};
        }
        return new int[]{LIZIZ((String) CollectionsKt___CollectionsKt.first(listLIZLLL), true), LIZIZ((String) CollectionsKt___CollectionsKt.last(listLIZLLL), false)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00d6  */
    /* JADX WARN: Type inference failed for: r1v14, types: [android.util.SparseBooleanArray] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZLLL(android.graphics.Bitmap r30) {
        /*
            Method dump skipped, instructions count: 821
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.util.ImageBitmapUtils.LIZLLL(android.graphics.Bitmap):java.util.List");
    }

    public static int LIZIZ(String str, boolean z) {
        float f;
        float[] fArr = new float[3];
        Color.colorToHSV(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str), fArr);
        float f2 = fArr[0];
        float f3 = fArr[1] * 100.0f;
        if (f3 >= 5.0f) {
            f3 += 20;
        }
        if (z) {
            f = 0.8f;
        } else {
            f = 0.7f;
        }
        return Color.HSVToColor(new float[]{f2, f3 / 100.0f, f});
    }

    public static Bitmap LIZ(Bitmap bitmap, int[] iArr) {
        int[] iArrLJ = LJ(bitmap);
        if (iArr != null) {
            int length = iArrLJ.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                int i3 = iArrLJ[i];
                int i4 = i2 + 1;
                if (i2 < iArr.length) {
                    iArr[i2] = i3;
                }
                i++;
                i2 = i4;
            }
        }
        C2317371Fga.LJIILJJIL.LIZ();
        int i5 = C2382801I9j.LIZ;
        C2317371Fga.LJIILJJIL.LIZ();
        int i6 = C2382801I9j.LIZIZ;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i5, i6, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Paint paint = new Paint();
        float f = i6;
        paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, iArrLJ, (float[]) null, Shader.TileMode.CLAMP));
        paint.setDither(true);
        canvas.drawRect(0.0f, 0.0f, i5, f, paint);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }
}
