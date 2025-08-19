package com.bytedance.ies.ugc.aweme.photos.service;

import X.C144000a3;
import X.C1659230tAc;
import X.C1663390tHK;
import X.C1664870tJi;
import X.C1664910tJm;
import X.C1664940tJp;
import X.C21629519e6;
import X.InterfaceC1664920tJn;
import X.InterfaceC1664930tJo;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.View;
import com.bytedance.ies.ugc.aha.util.ColorUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PhotoColorServiceImpl implements IPhotoColorService {
    public static volatile PhotoColorServiceImpl LIZJ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(55));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 132));

    public static PhotoColorServiceImpl LJIIIZ() {
        if (LIZJ == null) {
            synchronized (PhotoColorServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new PhotoColorServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotoColorService
    public final boolean LJII(C1664870tJi params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!params.LIZ) {
            return false;
        }
        if (C21629519e6.LJJIFFI(params.LIZIZ)) {
            return true;
        }
        return LJIIJ(params.LIZIZ).LIZJ(params);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotoColorService
    public final boolean LJIIIIZZ(CommonHorizonParams commonHorizonParams) {
        if (commonHorizonParams == null || !C144000a3.LIZ || !commonHorizonParams.LIZIZ().LJJJJL || (LJIIJ(commonHorizonParams.getAweme()) instanceof C1664910tJm)) {
            return false;
        }
        return true;
    }

    public final InterfaceC1664920tJn LJIIJ(Aweme aweme) {
        if (C21629519e6.LJJIFFI(aweme)) {
            return (InterfaceC1664920tJn) this.LIZ.getValue();
        }
        if (C1663390tHK.LIZIZ) {
            return (InterfaceC1664920tJn) this.LIZIZ.getValue();
        }
        return (InterfaceC1664920tJn) this.LIZ.getValue();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotoColorService
    public final C1659230tAc LIZIZ(Aweme aweme, String str) {
        if (str == null) {
            return null;
        }
        return LJIIJ(aweme).LIZ(str);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotoColorService
    public final C1659230tAc LIZJ(Aweme aweme, Integer num) {
        if (num != null) {
            num.intValue();
            return LJIIJ(aweme).LIZIZ(num);
        }
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotoColorService
    public final void LJFF(Aweme aweme, Integer num) {
        if (num != null) {
            num.intValue();
            LJIIJ(aweme).LJFF(num.intValue());
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotoColorService
    public final void LIZLLL(View view, C1659230tAc c1659230tAc) {
        if (view == null || c1659230tAc == null) {
            return;
        }
        int i = c1659230tAc.LIZ;
        if (i == c1659230tAc.LIZIZ) {
            view.setBackgroundColor(i);
        } else {
            view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{c1659230tAc.LIZ, c1659230tAc.LIZIZ}));
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotoColorService
    public final int LJ(float f, int i, int i2) {
        float[] fArr = new float[3];
        ColorUtils.RGBtoHSB((int) (Color.red(i) + ((Color.red(i2) - r3) * f)), (int) (Color.green(i) + ((Color.green(i2) - r7) * f)), (int) (Color.blue(i) + ((Color.blue(i2) - r6) * f)), fArr);
        return ColorUtils.HSBtoRGB(fArr[0], fArr[1], fArr[2]);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotoColorService
    public final boolean LIZ(C1664940tJp c1664940tJp, String str, C1664870tJi params, InterfaceC1664930tJo containerGetter) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(containerGetter, "containerGetter");
        if (!LJII(params)) {
            return false;
        }
        return LJIIJ(params.LIZIZ).LJ(c1664940tJp, str, containerGetter);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotoColorService
    public final boolean LJI(Bitmap bitmap, String str, C1664870tJi params, InterfaceC1664930tJo containerGetter) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(containerGetter, "containerGetter");
        if (!LJII(params) || bitmap == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 26 && bitmap.getConfig() == Bitmap.Config.HARDWARE) {
            return false;
        }
        return LJIIJ(params.LIZIZ).LIZLLL(bitmap, str, containerGetter);
    }
}
