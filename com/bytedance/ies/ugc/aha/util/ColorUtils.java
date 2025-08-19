package com.bytedance.ies.ugc.aha.util;

import android.text.TextUtils;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes45.dex */
public class ColorUtils {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    public static int rgbaStrToArgbInt(String str, int i) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        if (TextUtils.isEmpty(str)) {
            return i;
        }
        String str2 = "rgstr2targ2int3";
        if (!str.startsWith("#")) {
            try {
                str2 = Integer.parseInt(str);
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = str2;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.ah.uti.ColorUtils", str2, "java/lang/Throwable", ProfileManager.VERSION);
                return i;
            }
        } else {
            try {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ie.u.ah.uti.ColorUtils", "rgstr2targ2int3", "java/lang/Throwable", ProfileManager.VERSION);
                return i;
            }
        }
        if (str.length() == 7 && str.startsWith("#")) {
            return iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        }
        return (iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor << 24) | (iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor >>> 8);
    }

    public static int HSBtoRGB(float f, float f2, float f3) {
        int i;
        int i2;
        int i3;
        if (f2 == 0.0f) {
            i = (int) ((f3 * 255.0f) + 0.5f);
        } else {
            float fFloor = (f - ((float) Math.floor(f))) * 6.0f;
            float fFloor2 = fFloor - ((float) Math.floor(fFloor));
            float f4 = (1.0f - f2) * f3;
            float f5 = (1.0f - (f2 * fFloor2)) * f3;
            float f6 = (1.0f - (f2 * (1.0f - fFloor2))) * f3;
            int i4 = (int) fFloor;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 3) {
                            if (i4 != 4) {
                                if (i4 != 5) {
                                    i = 0;
                                } else {
                                    i = (int) ((f3 * 255.0f) + 0.5f);
                                    i2 = (int) ((f4 * 255.0f) + 0.5f);
                                    i3 = (int) ((f5 * 255.0f) + 0.5f);
                                }
                            } else {
                                i = (int) ((f6 * 255.0f) + 0.5f);
                                i2 = (int) ((f4 * 255.0f) + 0.5f);
                            }
                        } else {
                            i = (int) ((f4 * 255.0f) + 0.5f);
                            i2 = (int) ((f5 * 255.0f) + 0.5f);
                        }
                        i3 = (int) ((f3 * 255.0f) + 0.5f);
                    } else {
                        i = (int) ((f4 * 255.0f) + 0.5f);
                        i2 = (int) ((f3 * 255.0f) + 0.5f);
                        i3 = (int) ((f6 * 255.0f) + 0.5f);
                    }
                    return (i << 16) | ViewCompat.MEASURED_STATE_MASK | (i2 << 8) | (i3 << 0);
                }
                i = (int) ((f5 * 255.0f) + 0.5f);
                i2 = (int) ((f3 * 255.0f) + 0.5f);
            } else {
                i = (int) ((f3 * 255.0f) + 0.5f);
                i2 = (int) ((f6 * 255.0f) + 0.5f);
            }
            i3 = (int) ((f4 * 255.0f) + 0.5f);
            return (i << 16) | ViewCompat.MEASURED_STATE_MASK | (i2 << 8) | (i3 << 0);
        }
        i2 = i;
        i3 = i;
        return (i << 16) | ViewCompat.MEASURED_STATE_MASK | (i2 << 8) | (i3 << 0);
    }

    public static float[] RGBtoHSB(int i, int i2, int i3, float[] fArr) {
        int i4;
        int i5;
        float f;
        float f2;
        if (fArr == null) {
            fArr = new float[3];
        }
        if (i > i2) {
            i4 = i;
        } else {
            i4 = i2;
        }
        if (i3 > i4) {
            i4 = i3;
        }
        if (i < i2) {
            i5 = i;
        } else {
            i5 = i2;
        }
        if (i3 < i5) {
            i5 = i3;
        }
        float f3 = i4;
        float f4 = f3 / 255.0f;
        float f5 = 0.0f;
        if (i4 != 0) {
            f = (i4 - i5) / f3;
            if (f != 0.0f) {
                float f6 = i4 - i5;
                float f7 = (i4 - i) / f6;
                float f8 = (i4 - i2) / f6;
                float f9 = (i4 - i3) / f6;
                if (i == i4) {
                    f2 = f9 - f8;
                } else if (i2 == i4) {
                    f2 = (f7 + 2.0f) - f9;
                } else {
                    f2 = (f8 + 4.0f) - f7;
                }
                float f10 = f2 / 6.0f;
                f5 = f10 < 0.0f ? f10 + 1.0f : f10;
            }
        } else {
            f = 0.0f;
        }
        fArr[0] = f5;
        fArr[1] = f;
        fArr[2] = f4;
        return fArr;
    }
}
