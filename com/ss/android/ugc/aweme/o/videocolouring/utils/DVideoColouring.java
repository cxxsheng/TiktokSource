package com.ss.android.ugc.aweme.o.videocolouring.utils;

import X.C2255171D8m;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.util.LruCache;
import androidx.core.view.ViewCompat;
import androidx.palette.graphics.Palette;
import androidx.palette.graphics.Target;
import com.bytedance.ies.ugc.aha.util.ColorUtils;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy;
import com.ss.android.ugc.aweme.juggle.ab.FeedColouringExperiment;
import com.ss.android.ugc.aweme.juggle.ab.FeedHorizontalColouringColorOptAB;
import com.ss.android.ugc.aweme.serviceimpl.FamiliarToolsToolsServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class DVideoColouring {
    public static final LruCache<String, Integer> LIZ = new LruCache<>(30);
    public static final FetchColorApi LIZIZ = (FetchColorApi) RetrofitUtils.createSsRetrofit("https://p3-dy-d.byteimg.com/", null, null).create(FetchColorApi.class);

    /* loaded from: classes45.dex */
    public interface FetchColorApi {
        @GET
        Call<BitmapColoring> fetchColor(@Url String str);
    }

    public static int LIZ(int i) {
        float[] fArr = new float[3];
        ColorUtils.RGBtoHSB(Color.red(i), Color.green(i), Color.blue(i), fArr);
        int iIntValue = ((Number) FeedHorizontalColouringColorOptAB.LIZ.getValue()).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                float f = fArr[0];
                if (f > 0.1f && f < 0.56f) {
                    if (fArr[1] > 0.24f) {
                        fArr[1] = 0.24f;
                    }
                    float f2 = fArr[2];
                    if (f2 < 0.16f) {
                        fArr[2] = 0.16f;
                    } else if (f2 > 0.26f) {
                        fArr[2] = 0.26f;
                    }
                } else {
                    if (fArr[1] > 0.4f) {
                        fArr[1] = 0.4f;
                    }
                    float f3 = fArr[2];
                    if (f3 < 0.16f) {
                        fArr[2] = 0.16f;
                    } else if (f3 > 0.36f) {
                        fArr[2] = 0.36f;
                    }
                }
                return ColorUtils.HSBtoRGB(f, fArr[1], fArr[2]);
            }
            return i;
        }
        if (fArr[1] > 0.36f) {
            fArr[1] = 0.36f;
        }
        float f4 = fArr[2];
        if (f4 < 0.16f) {
            fArr[2] = 0.16f;
        } else if (f4 > 0.4f) {
            fArr[2] = 0.4f;
        }
        return ColorUtils.HSBtoRGB(fArr[0], fArr[1], fArr[2]);
    }

    public static int LIZIZ(Bitmap bitmap) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Palette.Builder builderFrom = Palette.from(bitmap);
        builderFrom.LIZIZ();
        switch (FeedColouringExperiment.LIZ().getHorizontalColorStyle()) {
            case 1:
                builderFrom.LIZ(Target.LJ);
                Palette.Swatch lightVibrantSwatch = builderFrom.generate().getLightVibrantSwatch();
                if (lightVibrantSwatch != null) {
                    numValueOf = Integer.valueOf(lightVibrantSwatch.getRgb());
                    break;
                } else {
                    return ViewCompat.MEASURED_STATE_MASK;
                }
            case 2:
                builderFrom.LIZ(Target.LJFF);
                Palette.Swatch vibrantSwatch = builderFrom.generate().getVibrantSwatch();
                if (vibrantSwatch != null) {
                    numValueOf = Integer.valueOf(vibrantSwatch.getRgb());
                    break;
                } else {
                    return ViewCompat.MEASURED_STATE_MASK;
                }
            case 3:
                builderFrom.LIZ(Target.LJI);
                Palette.Swatch darkVibrantSwatch = builderFrom.generate().getDarkVibrantSwatch();
                if (darkVibrantSwatch != null) {
                    numValueOf = Integer.valueOf(darkVibrantSwatch.getRgb());
                    break;
                } else {
                    return ViewCompat.MEASURED_STATE_MASK;
                }
            case 4:
                builderFrom.LIZ(Target.LJII);
                Palette.Swatch lightMutedSwatch = builderFrom.generate().getLightMutedSwatch();
                if (lightMutedSwatch != null) {
                    numValueOf = Integer.valueOf(lightMutedSwatch.getRgb());
                    break;
                } else {
                    return ViewCompat.MEASURED_STATE_MASK;
                }
            case 5:
                builderFrom.LIZ(Target.LJIIIIZZ);
                Palette.Swatch mutedSwatch = builderFrom.generate().getMutedSwatch();
                if (mutedSwatch != null) {
                    numValueOf = Integer.valueOf(mutedSwatch.getRgb());
                    break;
                } else {
                    return ViewCompat.MEASURED_STATE_MASK;
                }
            case 6:
                builderFrom.LIZ(Target.LJIIIZ);
                Palette.Swatch darkMutedSwatch = builderFrom.generate().getDarkMutedSwatch();
                if (darkMutedSwatch != null) {
                    numValueOf = Integer.valueOf(darkMutedSwatch.getRgb());
                    break;
                } else {
                    return ViewCompat.MEASURED_STATE_MASK;
                }
            default:
                IFamiliarToolsServiceProxy iFamiliarToolsServiceProxyLJIIIZ = FamiliarToolsToolsServiceImpl.LJIIIZ();
                if (iFamiliarToolsServiceProxyLJIIIZ != null) {
                    iFamiliarToolsServiceProxyLJIIIZ.LJFF();
                    C2255171D8m c2255171D8m = C2255171D8m.LIZ;
                    if (c2255171D8m != null) {
                        numValueOf = Integer.valueOf(c2255171D8m.LJFF(bitmap));
                        break;
                    } else {
                        return ViewCompat.MEASURED_STATE_MASK;
                    }
                } else {
                    return ViewCompat.MEASURED_STATE_MASK;
                }
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return ViewCompat.MEASURED_STATE_MASK;
    }
}
