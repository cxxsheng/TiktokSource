package com.ss.android.ugc.aweme.setting.utils.csr;

import X.C20641915jC;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.unslidablevideo.resource.UnslidableGeckoHelper;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ColorEffectResManager {
    public static final ColorEffectResManager LIZ = new ColorEffectResManager();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(295));
    public static String LIZJ = "";
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(294));
    public static String LJ = "";
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(296));
    public static String LJI = "";

    public final String LIZJ() {
        if (LJ.length() == 0) {
            LJ = LIZ(this, (String) LIZLLL.getValue());
        }
        return LJ;
    }

    public static String LIZLLL() {
        if (LJI.length() == 0) {
            String channel = (String) LJFF.getValue();
            AFLambdaS340S0000000_42 aFLambdaS340S0000000_42 = AFLambdaS340S0000000_42.get$arr$(298);
            String str = "";
            if (!GeckoUtils.checkIsExists(channel)) {
                aFLambdaS340S0000000_42.invoke();
            } else {
                Lazy lazy = UnslidableGeckoHelper.LIZ;
                Intrinsics.checkNotNullParameter(channel, "channel");
                String rnResPath = GeckoUtils.getRnResPath(UnslidableGeckoHelper.LIZ(), channel);
                if (rnResPath != null) {
                    str = rnResPath;
                }
            }
            LJI = str;
        }
        return LJI;
    }

    public static boolean LJ(String fileAbsPath) {
        Intrinsics.checkNotNullParameter(fileAbsPath, "fileAbsPath");
        if (TextUtils.isEmpty(fileAbsPath)) {
            return false;
        }
        return new File(fileAbsPath).exists();
    }

    public static String LIZIZ(ColorEffectType effectType) {
        String strRelease;
        Intrinsics.checkNotNullParameter(effectType, "effectType");
        int i = C20641915jC.LIZ[effectType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        strRelease = "";
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(LIZLLL());
                        sb.append("/img_csr_color_effect_lut_blueweak.png");
                        strRelease = StringBuilderCache.release(sb);
                    }
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(LIZLLL());
                    sb2.append("/img_csr_color_effect_lut_greenweak.png");
                    strRelease = StringBuilderCache.release(sb2);
                }
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(LIZLLL());
                sb3.append("/img_csr_color_effect_lut_redweak.png");
                strRelease = StringBuilderCache.release(sb3);
            }
        } else {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(LIZLLL());
            sb4.append("/img_csr_color_effect_lut_eyeprotect.png");
            strRelease = StringBuilderCache.release(sb4);
        }
        if (LJ(strRelease)) {
            return strRelease;
        }
        String channel = (String) LJFF.getValue();
        Lazy lazy = UnslidableGeckoHelper.LIZ;
        Intrinsics.checkNotNullParameter(channel, "channel");
        String rnResPath = GeckoUtils.getRnResPath(UnslidableGeckoHelper.LIZ(), channel);
        if (rnResPath == null) {
            rnResPath = "";
        }
        LJI = rnResPath;
        return "";
    }

    public static String LIZ(ColorEffectResManager colorEffectResManager, String channel) {
        AFLambdaS340S0000000_42 aFLambdaS340S0000000_42 = AFLambdaS340S0000000_42.get$arr$(297);
        colorEffectResManager.getClass();
        if (!GeckoUtils.checkIsExists(channel)) {
            aFLambdaS340S0000000_42.invoke();
        } else {
            Lazy lazy = UnslidableGeckoHelper.LIZ;
            Intrinsics.checkNotNullParameter(channel, "channel");
            String rnResPath = GeckoUtils.getRnResPath(UnslidableGeckoHelper.LIZ(), channel);
            if (rnResPath != null) {
                return rnResPath;
            }
        }
        return "";
    }
}
