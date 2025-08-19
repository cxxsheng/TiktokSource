package com.bytedance.ies.ugc.aweme.commercialize.splash;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.HotSpotSplashService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.playerkit.model.EffectInfo;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class HotSpotSplashServiceImpl implements HotSpotSplashService {
    public static HotSpotSplashServiceImpl LJFF() {
        return new HotSpotSplashServiceImpl();
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.HotSpotSplashService
    public final void LIZLLL(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setLayerType(0, null);
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.HotSpotSplashService
    public final boolean LIZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeSplashInfo splashInfo;
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (splashInfo = awemeRawAdLIZIZ.getSplashInfo()) == null || splashInfo.themeStyle <= 0) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.HotSpotSplashService
    public final int LJ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeSplashInfo splashInfo;
        String backgroundColor;
        AwemeSplashInfo.ClickArea clickArea;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (splashInfo = awemeRawAdLIZIZ.getSplashInfo()) != null) {
            int i = splashInfo.themeStyle;
            AwemeSplashInfo splashInfo2 = awemeRawAdLIZIZ.getSplashInfo();
            if (splashInfo2 != null && (clickArea = splashInfo2.getClickArea()) != null) {
                backgroundColor = clickArea.getBackgroundColor();
            } else {
                backgroundColor = null;
            }
            if (i > 0 && backgroundColor != null) {
                try {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(backgroundColor);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.com1.spl.hot22", "hadbotlabcol", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        return -1;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.HotSpotSplashService
    public final EffectInfo LIZJ(String aId) {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeSplashInfo splashInfo;
        Intrinsics.checkNotNullParameter(aId, "aId");
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(aId);
        if (awemeById == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeById)) == null || (splashInfo = awemeRawAdLIZIZ.getSplashInfo()) == null || splashInfo.themeStyle != 2) {
            return null;
        }
        int[] iArr = new int[262144];
        for (int i = 0; i < 64; i++) {
            int i2 = 0;
            do {
                int i3 = 0;
                do {
                    iArr[((((i3 / 8) * 64) + i2) * 512) + ((i3 % 8) * 64) + i] = (i << 18) | ViewCompat.MEASURED_STATE_MASK | (i2 << 10) | (i3 << 2);
                    i3++;
                } while (i3 < 64);
                i2++;
            } while (i2 < 64);
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iArr, 512, 512, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(512, 512, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
        Paint paint = new Paint();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        canvas.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, 0.0f, 0.0f, paint);
        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
        ArrayList arrayList = new ArrayList();
        arrayList.add(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Float.valueOf(1.0f));
        return new EffectInfo(1, arrayList, arrayList2, true);
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.HotSpotSplashService
    public final boolean LIZIZ(View view, Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeSplashInfo splashInfo;
        Intrinsics.checkNotNullParameter(view, "view");
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (splashInfo = awemeRawAdLIZIZ.getSplashInfo()) == null || splashInfo.themeStyle <= 0) {
            return false;
        }
        Paint paint = new Paint();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        view.setLayerType(2, paint);
        return true;
    }
}
