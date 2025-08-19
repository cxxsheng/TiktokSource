package com.bytedance.ies.ugc.aweme.photos.color;

import X.C1659230tAc;
import X.C1663310tHC;
import X.C1663390tHK;
import X.C1664940tJp;
import X.InterfaceC1664920tJn;
import X.InterfaceC1664930tJo;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import androidx.palette.graphics.Palette;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.ColorUtils;
import com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt;
import com.bytedance.ies.ugc.aweme.category.utils.LRULinkedHashMap;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotoBgColorPerfOpt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes28.dex */
public class BaseOptColorCalculator implements InterfaceC1664920tJn {
    public final LRULinkedHashMap<String, C1659230tAc> LIZ = new LRULinkedHashMap<>(30);
    public final LRULinkedHashMap<Integer, C1659230tAc> LIZIZ = new LRULinkedHashMap<>(30);

    @Override // X.InterfaceC1664920tJn
    public final C1659230tAc LIZ(String str) {
        return this.LIZ.get(str);
    }

    @Override // X.InterfaceC1664920tJn
    public final C1659230tAc LIZIZ(Integer num) {
        return this.LIZIZ.get(num);
    }

    @Override // X.InterfaceC1664920tJn
    public final void LJFF(int i) {
        if (this.LIZIZ.containsKey(Integer.valueOf(i))) {
            this.LIZIZ.remove(Integer.valueOf(i));
        }
    }

    public static void LJII(InterfaceC1664930tJo interfaceC1664930tJo, C1659230tAc c1659230tAc) {
        CoroutinesUtilsKt.LIZIZ(new ALambdaS558S0200000_33(interfaceC1664930tJo, new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{c1659230tAc.LIZ, c1659230tAc.LIZIZ}), 2));
    }

    public static int LJI(int i, boolean z) {
        float fLJIIIIZZ;
        float fLJ;
        float fLJI;
        float fLIZJ;
        float[] fArr = new float[3];
        ColorUtils.RGBtoHSB(Color.red(i), Color.green(i), Color.blue(i), fArr);
        if (z) {
            fLJIIIIZZ = C1663390tHK.LIZ.LJIIIZ();
            fLJ = C1663390tHK.LIZ.LJFF();
            fLJI = C1663390tHK.LIZ.LJII();
            fLIZJ = C1663390tHK.LIZ.LIZLLL();
        } else {
            fLJIIIIZZ = C1663390tHK.LIZ.LJIIIIZZ();
            fLJ = C1663390tHK.LIZ.LJ();
            fLJI = C1663390tHK.LIZ.LJI();
            fLIZJ = C1663390tHK.LIZ.LIZJ();
        }
        float f = fArr[1];
        if (f > fLJ) {
            fArr[1] = fLJ;
        } else if (f <= fLJIIIIZZ && fLJIIIIZZ != 0.0f) {
            fArr[1] = fLJIIIIZZ;
        }
        float f2 = fArr[2];
        if (f2 > fLIZJ) {
            fArr[2] = fLIZJ;
        } else if (f2 <= fLJI && fLJI != 0.0f) {
            fArr[2] = fLJI;
        }
        return ColorUtils.HSBtoRGB(fArr[0], fArr[1], fArr[2]);
    }

    @Override // X.InterfaceC1664920tJn
    public final boolean LJ(C1664940tJp c1664940tJp, String str, InterfaceC1664930tJo container) {
        Intrinsics.checkNotNullParameter(container, "container");
        int iHashCode = 0;
        if (this.LIZ.containsKey(str)) {
            C1659230tAc c1659230tAc = this.LIZ.get(str);
            if (c1659230tAc != null) {
                LJII(container, c1659230tAc);
                LRULinkedHashMap<Integer, C1659230tAc> lRULinkedHashMap = this.LIZIZ;
                View viewT4 = container.T4();
                if (viewT4 != null) {
                    iHashCode = viewT4.hashCode();
                }
                lRULinkedHashMap.put(Integer.valueOf(iHashCode), c1659230tAc);
            }
            return true;
        }
        if (c1664940tJp == null) {
            return false;
        }
        C1659230tAc c1659230tAc2 = new C1659230tAc(LJI(c1664940tJp.getUpColor(), true), LJI(c1664940tJp.getDownColor(), false));
        LJII(container, c1659230tAc2);
        if (str != null) {
            this.LIZ.put(str, c1659230tAc2);
        }
        LRULinkedHashMap<Integer, C1659230tAc> lRULinkedHashMap2 = this.LIZIZ;
        View viewT42 = container.T4();
        if (viewT42 != null) {
            iHashCode = viewT42.hashCode();
        }
        lRULinkedHashMap2.put(Integer.valueOf(iHashCode), c1659230tAc2);
        return true;
    }

    @Override // X.InterfaceC1664920tJn
    public final boolean LIZLLL(Bitmap bitmap, String str, InterfaceC1664930tJo container) {
        Integer numValueOf;
        Integer numValueOf2;
        Intrinsics.checkNotNullParameter(container, "container");
        int iHashCode = 0;
        if (this.LIZ.containsKey(str)) {
            C1659230tAc c1659230tAc = this.LIZ.get(str);
            if (c1659230tAc != null) {
                LJII(container, c1659230tAc);
                LRULinkedHashMap<Integer, C1659230tAc> lRULinkedHashMap = this.LIZIZ;
                View viewT4 = container.T4();
                if (viewT4 != null) {
                    iHashCode = viewT4.hashCode();
                }
                lRULinkedHashMap.put(Integer.valueOf(iHashCode), c1659230tAc);
            }
            return true;
        }
        if (bitmap != null && !bitmap.isRecycled() && !bitmap.isRecycled()) {
            try {
                Palette.Builder builderFrom = Palette.from(bitmap);
                builderFrom.LIZIZ();
                ((ArrayList) builderFrom.LJFF).clear();
                int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtMost(C1663390tHK.LIZ.LIZIZ(), bitmap.getHeight()), 0);
                builderFrom.LIZLLL(0, bitmap.getWidth(), iCoerceAtLeast);
                int iLIZ = ((C1663310tHC) PhotoBgColorPerfOpt.LIZIZ.getValue()).LIZ();
                if (iLIZ > 0) {
                    builderFrom.LIZLLL = iLIZ * iLIZ;
                    builderFrom.LJ = -1;
                }
                Palette.Swatch dominantSwatch = builderFrom.generate().getDominantSwatch();
                if (dominantSwatch != null && (numValueOf = Integer.valueOf(dominantSwatch.getRgb())) != null) {
                    numValueOf.intValue();
                    int height = bitmap.getHeight();
                    builderFrom.LIZLLL(height - iCoerceAtLeast, bitmap.getWidth(), height);
                    Palette.Swatch dominantSwatch2 = builderFrom.generate().getDominantSwatch();
                    if (dominantSwatch2 != null && (numValueOf2 = Integer.valueOf(dominantSwatch2.getRgb())) != null) {
                        numValueOf2.intValue();
                        C1659230tAc c1659230tAc2 = new C1659230tAc(LJI(numValueOf.intValue(), true), LJI(numValueOf2.intValue(), false));
                        LJII(container, c1659230tAc2);
                        if (str != null) {
                            this.LIZ.put(str, c1659230tAc2);
                        }
                        LRULinkedHashMap<Integer, C1659230tAc> lRULinkedHashMap2 = this.LIZIZ;
                        View viewT42 = container.T4();
                        if (viewT42 != null) {
                            iHashCode = viewT42.hashCode();
                        }
                        lRULinkedHashMap2.put(Integer.valueOf(iHashCode), c1659230tAc2);
                        return true;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.ph.col46.col47", "gcolbalg", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }
}
