package com.ss.android.ugc.aweme.im.sdk.utils;

import X.C1740710vI2;
import X.C576720Mct;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.common.utility.UIUtils;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes6.dex */
public final class MediaViewSizeHelper {
    public static final MediaViewSizeHelper LIZ = new MediaViewSizeHelper();
    public static int LIZIZ = C1740710vI2.LIZJ().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070693);
    public static int LIZJ = C1740710vI2.LIZJ().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070695);
    public static int LIZLLL = C1740710vI2.LIZJ().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070694);
    public static int LJ;
    public static float LJFF;
    public static float LJI;
    public static float LJII;
    public static float LJIIIIZZ;
    public static float LJIIIZ;
    public static int LJIIJ;
    public static int LJIIJJI;
    public static final float LJIIL;
    public static final Pair<Integer, Integer> LJIILIIL;

    public static float LJII(float f) {
        if (f == 0.0f) {
            return 1.0f;
        }
        return f;
    }

    static {
        C1740710vI2.LIZJ().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070691);
        C1740710vI2.LIZJ().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070692);
        C1740710vI2.LIZJ().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070696);
        LJ = C1740710vI2.LIZJ().getResources().getDimensionPixelSize(R.dimen.__res_0x7f07065d);
        C1740710vI2.LIZJ().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070690);
        LJFF = LIZIZ(168);
        LJI = LIZIZ(Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT));
        LJII = LIZIZ(80);
        LJIIIIZZ = LIZIZ(364);
        LJIIIZ = LIZIZ(150);
        LJIIJ = C1740710vI2.LIZJ().getResources().getDimensionPixelSize(R.dimen.__res_0x7f0706b2);
        LJIIJJI = C1740710vI2.LIZJ().getResources().getDimensionPixelSize(R.dimen.__res_0x7f0706b1);
        LJIIL = 60.0f;
        LJIILIIL = new Pair<>(Integer.valueOf((int) UExKt.LIZ(91.5f)), Integer.valueOf((int) UExKt.LIZ(122.0f)));
    }

    public static float LIZIZ(Number number) {
        return UIUtils.dip2Px(C1740710vI2.LIZJ(), number.floatValue());
    }

    public static Pair LIZ(View view) {
        if (view == null) {
            return null;
        }
        int width = view.getWidth();
        int height = view.getHeight();
        if (width > 0 && height > 0) {
            return new Pair(Integer.valueOf(width), Integer.valueOf(height));
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            int i = layoutParams.width;
            int i2 = layoutParams.height;
            if (i > 0) {
                return new Pair(Integer.valueOf(i), Integer.valueOf(i2));
            }
        }
        return null;
    }

    @JvmStatic
    public static final Pair<Integer, Integer> LJFF(RefMsgHint refMsgHint) {
        float fMax;
        float fMax2;
        Intrinsics.checkNotNullParameter(refMsgHint, "refMsgHint");
        int refMsgType = refMsgHint.getRefMsgType();
        if (refMsgType != 2 && refMsgType != 27 && refMsgType != 30) {
            if (refMsgType != 108) {
                if (refMsgType != 111 && refMsgType != 116) {
                    return LJIILIIL;
                }
            } else {
                return LJ(refMsgHint.getCoverWidth(), refMsgHint.getCoverHeight());
            }
        }
        float coverWidth = refMsgHint.getCoverWidth();
        float coverHeight = refMsgHint.getCoverHeight();
        int i = LJIIJJI;
        int i2 = LJIIJ;
        if (coverWidth > 0.0f && coverHeight > 0.0f) {
            float f = coverWidth / coverHeight;
            if (coverWidth < coverHeight) {
                fMax = i;
                fMax2 = Math.max(i2, f * fMax);
            } else if (coverWidth > coverHeight) {
                fMax2 = i;
                fMax = Math.max(i2, fMax2 / f);
            } else {
                fMax = i;
                fMax2 = fMax;
            }
            return new Pair<>(Integer.valueOf((int) (fMax2 + 0.5f)), Integer.valueOf((int) (fMax + 0.5f)));
        }
        return new Pair<>(Integer.valueOf(i), Integer.valueOf(i));
    }

    @JvmStatic
    public static final Pair<Integer, Integer> LIZJ(int i, int i2) {
        int iCoerceIn;
        int iCoerceIn2;
        MediaViewSizeHelper mediaViewSizeHelper = LIZ;
        mediaViewSizeHelper.getClass();
        if (i == 0) {
            i = 1;
        }
        mediaViewSizeHelper.getClass();
        if (i2 == 0) {
            i2 = 1;
        }
        float f = i / i2;
        if (f >= 1.0f) {
            int i3 = C576720Mct.LIZ;
            iCoerceIn2 = RangesKt___RangesKt.coerceIn(i, C576720Mct.LIZIZ, C576720Mct.LIZ);
            iCoerceIn = (int) (iCoerceIn2 / f);
        } else {
            int i4 = C576720Mct.LIZ;
            iCoerceIn = RangesKt___RangesKt.coerceIn(i2, C576720Mct.LIZIZ, C576720Mct.LIZ);
            iCoerceIn2 = (int) (iCoerceIn * f);
        }
        return new Pair<>(Integer.valueOf(iCoerceIn2), Integer.valueOf(iCoerceIn));
    }

    public static Pair LJ(float f, float f2) {
        float fMax;
        float fMax2;
        int i = LJIIJJI;
        int i2 = LJIIJ;
        if (f > 0.0f && f2 > 0.0f) {
            float f3 = f / f2;
            if (f < f2) {
                fMax = i;
                fMax2 = Math.max(i2, f3 * fMax);
            } else if (f > f2) {
                fMax2 = i;
                fMax = Math.max(i2, fMax2 / f3);
            } else {
                fMax = i;
                fMax2 = fMax;
            }
            return new Pair(Integer.valueOf((int) (fMax2 + 0.5f)), Integer.valueOf((int) (fMax + 0.5f)));
        }
        return new Pair(Integer.valueOf(i), Integer.valueOf(i));
    }

    @JvmStatic
    public static final Pair<Integer, Integer> measureV1(float f, float f2) {
        float fMin;
        int i;
        float fMin2;
        LIZ.getClass();
        float fLJII = LJII(f) / LJII(f2);
        if (fLJII <= 0.5625f) {
            fMin = LIZIZ;
            i = LIZLLL;
        } else {
            if (fLJII <= 0.75f) {
                fMin2 = LIZLLL;
                fMin = Math.min(fLJII * fMin2, LIZJ);
            } else if (fLJII <= 1.0f) {
                fMin = LIZJ;
                fMin2 = Math.min(fMin / fLJII, LIZLLL);
            } else if (fLJII < 1.3333334f) {
                fMin2 = LIZJ;
                fMin = Math.min(fLJII * fMin2, LIZLLL);
            } else if (fLJII < 1.7777778f) {
                fMin = LIZLLL;
                fMin2 = Math.min(fMin / fLJII, LIZJ);
            } else {
                fMin = LIZLLL;
                i = LIZIZ;
            }
            return new Pair<>(Integer.valueOf((int) fMin), Integer.valueOf((int) fMin2));
        }
        fMin2 = i;
        return new Pair<>(Integer.valueOf((int) fMin), Integer.valueOf((int) fMin2));
    }

    @JvmStatic
    public static final Pair<Integer, Integer> LIZLLL(int i, int i2) {
        LIZ.getClass();
        if (i == 0) {
            i = 1;
        }
        if (i2 == 0) {
            i2 = 1;
        }
        float f = i;
        float f2 = i2;
        float f3 = f / f2;
        float fLIZIZ = LIZIZ(100);
        float fLIZIZ2 = LIZIZ(132);
        if (f3 > 1.0f) {
            if (f < fLIZIZ) {
                return new Pair<>(Integer.valueOf((int) fLIZIZ), Integer.valueOf((int) (fLIZIZ / f3)));
            }
            if (f > fLIZIZ2) {
                return new Pair<>(Integer.valueOf((int) fLIZIZ2), Integer.valueOf((int) (fLIZIZ2 / f3)));
            }
            return new Pair<>(Integer.valueOf(i), Integer.valueOf(i2));
        }
        if (f2 < fLIZIZ) {
            return new Pair<>(Integer.valueOf((int) (f3 * fLIZIZ)), Integer.valueOf((int) fLIZIZ));
        }
        if (f2 > fLIZIZ2) {
            return new Pair<>(Integer.valueOf((int) (f3 * fLIZIZ2)), Integer.valueOf((int) fLIZIZ2));
        }
        return new Pair<>(Integer.valueOf(i), Integer.valueOf(i2));
    }

    @JvmStatic
    public static final Pair<Integer, Integer> LJI(float f, float f2, boolean z) {
        float f3;
        float fCoerceAtLeast;
        LIZ.getClass();
        float fLJII = LJII(f) / LJII(f2);
        if (fLJII < 1.0f) {
            f3 = LJFF;
            fCoerceAtLeast = RangesKt___RangesKt.coerceAtMost(f3 / fLJII, LJIIIIZZ);
        } else if (fLJII <= 1.2f) {
            f3 = LJFF;
            fCoerceAtLeast = f3 / fLJII;
        } else {
            f3 = LJI;
            fCoerceAtLeast = f3 / fLJII;
            if (!z || ((int) fCoerceAtLeast) <= 0) {
                fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(fCoerceAtLeast, LJII);
            }
        }
        return new Pair<>(Integer.valueOf((int) f3), Integer.valueOf((int) fCoerceAtLeast));
    }
}
