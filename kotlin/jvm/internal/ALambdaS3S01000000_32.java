package kotlin.jvm.internal;

import X.C1609330rs8;
import X.C1609360rsB;
import X.C1609400rsF;
import X.C1609410rsG;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes27.dex */
public class ALambdaS3S01000000_32 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;
    public Object l8;
    public Object l9;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S01000000_32 aLambdaS3S01000000_32, Object obj, Object obj2) {
        float fLIZ;
        int iLIZ;
        float fFloatValue = ((Number) obj2).floatValue();
        float fLIZ2 = 0.0f;
        if (((C1609400rsF) aLambdaS3S01000000_32.l5).LJ.contains(Float.valueOf(fFloatValue))) {
            fLIZ = ((C1609400rsF) aLambdaS3S01000000_32.l5).LIZ(fFloatValue, (AccelerateDecelerateInterpolator) aLambdaS3S01000000_32.l0);
        } else if (((C1609400rsF) aLambdaS3S01000000_32.l6).LJ.contains(Float.valueOf(fFloatValue))) {
            fLIZ = ((C1609400rsF) aLambdaS3S01000000_32.l6).LIZ(fFloatValue, (AccelerateDecelerateInterpolator) aLambdaS3S01000000_32.l0);
        } else if (((C1609400rsF) aLambdaS3S01000000_32.l7).LJ.contains(Float.valueOf(fFloatValue))) {
            fLIZ = ((C1609400rsF) aLambdaS3S01000000_32.l7).LIZ(fFloatValue, (AccelerateDecelerateInterpolator) aLambdaS3S01000000_32.l0);
        } else if (((C1609400rsF) aLambdaS3S01000000_32.l8).LJ.contains(Float.valueOf(fFloatValue))) {
            fLIZ = ((C1609400rsF) aLambdaS3S01000000_32.l8).LIZ(fFloatValue, (AccelerateDecelerateInterpolator) aLambdaS3S01000000_32.l0);
        } else {
            fLIZ = 0.0f;
        }
        C1609360rsB c1609360rsB = (C1609360rsB) aLambdaS3S01000000_32.l9;
        c1609360rsB.LIZJ = fLIZ;
        ImageView imageView = c1609360rsB.LIZLLL;
        if (imageView != null) {
            imageView.setScaleX(fLIZ);
            imageView.setScaleY(fLIZ);
        }
        if (0.0f <= fFloatValue && fFloatValue <= 0.61538464f) {
            C1609360rsB c1609360rsB2 = (C1609360rsB) aLambdaS3S01000000_32.l9;
            if (((C1609400rsF) aLambdaS3S01000000_32.l2).LJ.contains(Float.valueOf(fFloatValue))) {
                fLIZ2 = ((C1609400rsF) aLambdaS3S01000000_32.l2).LIZ(fFloatValue, null);
            } else if (((C1609400rsF) aLambdaS3S01000000_32.l3).LJ.contains(Float.valueOf(fFloatValue))) {
                fLIZ2 = ((C1609400rsF) aLambdaS3S01000000_32.l3).LIZ(fFloatValue, null);
            } else if (((C1609400rsF) aLambdaS3S01000000_32.l4).LJ.contains(Float.valueOf(fFloatValue))) {
                fLIZ2 = ((C1609400rsF) aLambdaS3S01000000_32.l4).LIZ(fFloatValue, null);
            }
            c1609360rsB2.LIZIZ = fLIZ2;
            C1609360rsB c1609360rsB3 = (C1609360rsB) aLambdaS3S01000000_32.l9;
            ImageView imageView2 = c1609360rsB3.LIZLLL;
            if (imageView2 != null) {
                imageView2.setRotation(c1609360rsB3.LIZIZ);
            }
        }
        if (0.61538464f <= fFloatValue && fFloatValue <= 1.0f) {
            C1609360rsB c1609360rsB4 = (C1609360rsB) aLambdaS3S01000000_32.l9;
            if (((C1609400rsF) aLambdaS3S01000000_32.l1).LJ.contains(Float.valueOf(fFloatValue))) {
                iLIZ = (int) ((C1609400rsF) aLambdaS3S01000000_32.l1).LIZ(fFloatValue, (AccelerateDecelerateInterpolator) aLambdaS3S01000000_32.l0);
            } else {
                iLIZ = 255;
            }
            c1609360rsB4.LIZ = iLIZ;
            ImageView imageView3 = ((C1609360rsB) aLambdaS3S01000000_32.l9).LIZLLL;
            if (imageView3 != null) {
                imageView3.setAlpha(r0.LIZ / 255.0f);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S01000000_32 aLambdaS3S01000000_32, Object obj, Object obj2) {
        boolean z;
        int iLIZ;
        float fLIZ;
        float fLIZ2;
        float fFloatValue = ((Number) obj2).floatValue();
        float fLIZ3 = 0.0f;
        if (!((C1609330rs8) aLambdaS3S01000000_32.l9).LIZ.LIZLLL) {
            if (((C1609410rsG) aLambdaS3S01000000_32.l5).LJ.contains(Float.valueOf(fFloatValue))) {
                fLIZ2 = ((C1609410rsG) aLambdaS3S01000000_32.l5).LIZ(fFloatValue, (AccelerateDecelerateInterpolator) aLambdaS3S01000000_32.l0);
            } else if (((C1609410rsG) aLambdaS3S01000000_32.l6).LJ.contains(Float.valueOf(fFloatValue))) {
                fLIZ2 = ((C1609410rsG) aLambdaS3S01000000_32.l6).LIZ(fFloatValue, (AccelerateDecelerateInterpolator) aLambdaS3S01000000_32.l0);
            } else if (((C1609410rsG) aLambdaS3S01000000_32.l7).LJ.contains(Float.valueOf(fFloatValue))) {
                fLIZ2 = ((C1609410rsG) aLambdaS3S01000000_32.l7).LIZ(fFloatValue, (AccelerateDecelerateInterpolator) aLambdaS3S01000000_32.l0);
            } else if (((C1609410rsG) aLambdaS3S01000000_32.l8).LJ.contains(Float.valueOf(fFloatValue))) {
                fLIZ2 = ((C1609410rsG) aLambdaS3S01000000_32.l8).LIZ(fFloatValue, (AccelerateDecelerateInterpolator) aLambdaS3S01000000_32.l0);
            } else {
                fLIZ2 = 0.0f;
            }
            C1609330rs8 c1609330rs8 = (C1609330rs8) aLambdaS3S01000000_32.l9;
            c1609330rs8.LIZLLL = fLIZ2;
            ImageView imageView = c1609330rs8.LJ;
            if (imageView != null) {
                imageView.setScaleX(fLIZ2);
                imageView.setScaleY(fLIZ2);
            }
        }
        C1609330rs8 c1609330rs82 = (C1609330rs8) aLambdaS3S01000000_32.l9;
        if (!c1609330rs82.LIZ.LJ) {
            if (0.0f <= fFloatValue && fFloatValue <= 0.61538464f) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (((C1609410rsG) aLambdaS3S01000000_32.l2).LJ.contains(Float.valueOf(fFloatValue))) {
                    fLIZ = ((C1609410rsG) aLambdaS3S01000000_32.l2).LIZ(fFloatValue, null);
                } else if (((C1609410rsG) aLambdaS3S01000000_32.l3).LJ.contains(Float.valueOf(fFloatValue))) {
                    fLIZ = ((C1609410rsG) aLambdaS3S01000000_32.l3).LIZ(fFloatValue, null);
                } else if (((C1609410rsG) aLambdaS3S01000000_32.l4).LJ.contains(Float.valueOf(fFloatValue))) {
                    fLIZ = ((C1609410rsG) aLambdaS3S01000000_32.l4).LIZ(fFloatValue, null);
                } else {
                    fLIZ = 0.0f;
                }
                c1609330rs82.LIZJ = fLIZ;
                C1609330rs8 c1609330rs83 = (C1609330rs8) aLambdaS3S01000000_32.l9;
                ImageView imageView2 = c1609330rs83.LJ;
                if (imageView2 != null) {
                    imageView2.setRotation(c1609330rs83.LIZJ);
                }
            }
            C1609330rs8 c1609330rs84 = (C1609330rs8) aLambdaS3S01000000_32.l9;
            if (!c1609330rs84.LIZ.LJ && 0.0f <= fFloatValue && fFloatValue <= 0.61538464f) {
                if (((C1609410rsG) aLambdaS3S01000000_32.l2).LJ.contains(Float.valueOf(fFloatValue))) {
                    fLIZ3 = ((C1609410rsG) aLambdaS3S01000000_32.l2).LIZ(fFloatValue, null);
                } else if (((C1609410rsG) aLambdaS3S01000000_32.l3).LJ.contains(Float.valueOf(fFloatValue))) {
                    fLIZ3 = ((C1609410rsG) aLambdaS3S01000000_32.l3).LIZ(fFloatValue, null);
                } else if (((C1609410rsG) aLambdaS3S01000000_32.l4).LJ.contains(Float.valueOf(fFloatValue))) {
                    fLIZ3 = ((C1609410rsG) aLambdaS3S01000000_32.l4).LIZ(fFloatValue, null);
                }
                c1609330rs84.LIZJ = fLIZ3;
            }
            C1609330rs8 c1609330rs85 = (C1609330rs8) aLambdaS3S01000000_32.l9;
            if (!c1609330rs85.LIZ.LJFF && 0.61538464f <= fFloatValue && fFloatValue <= 1.0f) {
                if (((C1609410rsG) aLambdaS3S01000000_32.l1).LJ.contains(Float.valueOf(fFloatValue))) {
                    iLIZ = (int) ((C1609410rsG) aLambdaS3S01000000_32.l1).LIZ(fFloatValue, (AccelerateDecelerateInterpolator) aLambdaS3S01000000_32.l0);
                } else {
                    iLIZ = 255;
                }
                c1609330rs85.LIZIZ = iLIZ;
                ImageView imageView3 = ((C1609330rs8) aLambdaS3S01000000_32.l9).LJ;
                if (imageView3 != null) {
                    imageView3.setAlpha(r0.LIZIZ / 255.0f);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S01000000_32(C1609330rs8 c1609330rs8, C1609410rsG c1609410rsG, AccelerateDecelerateInterpolator accelerateDecelerateInterpolator, C1609410rsG c1609410rsG2, C1609410rsG c1609410rsG3, C1609410rsG c1609410rsG4, C1609410rsG c1609410rsG5, C1609410rsG c1609410rsG6, C1609410rsG c1609410rsG7, C1609410rsG c1609410rsG8, int i) {
        super(2);
        this.$t = i;
        this.l9 = c1609330rs8;
        this.l5 = c1609410rsG;
        this.l0 = accelerateDecelerateInterpolator;
        this.l6 = c1609410rsG2;
        this.l7 = c1609410rsG3;
        this.l8 = c1609410rsG4;
        this.l2 = c1609410rsG5;
        this.l3 = c1609410rsG6;
        this.l4 = c1609410rsG7;
        this.l1 = c1609410rsG8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S01000000_32(C1609400rsF c1609400rsF, AccelerateDecelerateInterpolator accelerateDecelerateInterpolator, C1609400rsF c1609400rsF2, C1609400rsF c1609400rsF3, C1609400rsF c1609400rsF4, C1609360rsB c1609360rsB, C1609400rsF c1609400rsF5, C1609400rsF c1609400rsF6, C1609400rsF c1609400rsF7, C1609400rsF c1609400rsF8, int i) {
        super(2);
        this.$t = i;
        this.l5 = c1609400rsF;
        this.l0 = accelerateDecelerateInterpolator;
        this.l6 = c1609400rsF2;
        this.l7 = c1609400rsF3;
        this.l8 = c1609400rsF4;
        this.l9 = c1609360rsB;
        this.l2 = c1609400rsF5;
        this.l3 = c1609400rsF6;
        this.l4 = c1609400rsF7;
        this.l1 = c1609400rsF8;
    }
}
