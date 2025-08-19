package com.ss.android.ugc.aweme.editSticker.interceptor;

import X.C0S4R;
import X.C706770RhA;
import X.C726540SVd;
import X.C733600SjL;
import X.C734710Sl8;
import X.C734800SlH;
import X.C736350Snm;
import X.C736370Sno;
import X.InterfaceC734820SlJ;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Vibrator;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.sticker.ab.StickerHelpBoxBtnOpt;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class AdsorptionInterceptor implements InterfaceC734820SlJ {
    public final Context a;
    public final Function0<RectF> b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public float h;
    public float i;
    public float j;
    public float k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9671m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f9672t;

    @Override // X.InterfaceC734820SlJ
    public final void LJ(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC734820SlJ
    public void LJIIIIZZ(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC734820SlJ
    public void LJIIZILJ(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC734820SlJ
    public final void setCoordinateTransformer(C734710Sl8 c734710Sl8) {
    }

    @Override // X.InterfaceC734820SlJ
    public final void LJI(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC734820SlJ
    public final void LJIIIZ(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC734820SlJ
    public boolean LJIIJJI(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return false;
    }

    @Override // X.InterfaceC734820SlJ
    public final void LJIILJJIL(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    public RectF LIZ(ViewGroup parent, BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(parent, "parent");
        RectF rectFLIZ = C726540SVd.LIZ(item.LJJJJJ());
        rectFLIZ.offset(parent.getLeft(), 0.0f);
        rectFLIZ.inset(UIUtils.dip2Px(this.a, 10.0f), UIUtils.dip2Px(this.a, 10.0f));
        return rectFLIZ;
    }

    public final float LIZIZ(BaseSticker baseSticker, float f) {
        float f2;
        float fLJJJJLI = baseSticker.LJJJJLI();
        if (this.f9672t) {
            float f3 = this.s + f;
            this.s = f3;
            f = 0.0f;
            if (Math.abs(f3) >= 2.0f) {
                this.f9672t = false;
                float f4 = this.s;
                this.s = 0.0f;
                return f4;
            }
        } else {
            float f5 = fLJJJJLI % 90.0f;
            if (Math.abs(f5) < 2.0f) {
                if (baseSticker instanceof C733600SjL) {
                    f2 = f5;
                } else {
                    f2 = -f5;
                }
                this.f9672t = true;
                try {
                    ((Vibrator) this.r.getValue()).vibrate(30L);
                    return f2;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.edi1.int2.AdsorptionInterceptor", "vib1", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    return f2;
                }
            }
        }
        return f;
    }

    @Override // X.InterfaceC734820SlJ
    public final boolean LJIIL(BaseSticker item, float f, float f2) {
        Intrinsics.checkNotNullParameter(item, "item");
        return false;
    }

    @Override // X.InterfaceC734820SlJ
    public final void LJFF(BaseSticker item, float f, float f2) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.c = false;
        this.d = false;
        this.e = false;
        this.f = false;
        this.g = false;
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = 0.0f;
        this.k = 0.0f;
        this.l = 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AdsorptionInterceptor(Context context, C736370Sno c736370Sno, Function0<? extends RectF> function0) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = function0;
        this.f9671m = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(32));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS542S0200000_17(this, c736370Sno, 5));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS542S0200000_17(this, c736370Sno, 7));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS542S0200000_17(this, c736370Sno, 6));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS542S0200000_17(this, c736370Sno, 4));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 76));
    }

    public final PointF LJII(BaseSticker item, float f, float f2) {
        ViewGroup viewGroup;
        Float fValueOf;
        Float fValueOf2;
        Intrinsics.checkNotNullParameter(item, "item");
        ViewParent parent = item.LJJI().getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            RectF rectFLIZ = LIZ(viewGroup, item);
            PointF pointF = new PointF();
            pointF.x = f;
            pointF.y = f2;
            C736350Snm.LIZ.getClass();
            int iLJII = C736350Snm.LJII(viewGroup);
            int iLJIIIZ = C706770RhA.LJIIIZ(item.LJJI().getContext());
            if (this.b != null) {
                ((RectF) this.f9671m.getValue()).set(((Number) this.n.getValue()).floatValue(), Math.max(this.b.invoke().top, ((Number) this.o.getValue()).floatValue()), iLJIIIZ - ((Number) this.p.getValue()).floatValue(), Math.min(this.b.invoke().bottom, iLJII - ((Number) this.q.getValue()).floatValue()));
            } else {
                ((RectF) this.f9671m.getValue()).set(((Number) this.n.getValue()).floatValue(), ((Number) this.o.getValue()).floatValue(), iLJIIIZ - ((Number) this.p.getValue()).floatValue(), iLJII - ((Number) this.q.getValue()).floatValue());
            }
            float f3 = rectFLIZ.left - ((RectF) this.f9671m.getValue()).left;
            boolean z = this.e;
            Float fValueOf3 = Float.valueOf(35.0f);
            Float fValueOf4 = Float.valueOf(-35.0f);
            Float fValueOf5 = Float.valueOf(0.0f);
            if (z) {
                float f4 = this.j + f;
                this.j = f4;
                if (f4 <= -60.0f) {
                    this.j = 0.0f;
                    this.e = false;
                    fValueOf = fValueOf4;
                } else if (f4 >= 60.0f) {
                    this.j = 0.0f;
                    this.e = false;
                    fValueOf = fValueOf3;
                } else {
                    fValueOf = fValueOf5;
                }
            } else if (Math.abs(f3) < 5.0f) {
                fValueOf = Float.valueOf(-f3);
                this.e = true;
            } else {
                this.j = 0.0f;
                fValueOf = null;
            }
            float f5 = rectFLIZ.right - ((RectF) this.f9671m.getValue()).right;
            if (this.f) {
                float f6 = this.k + f;
                this.k = f6;
                if (f6 <= -60.0f) {
                    this.k = 0.0f;
                    this.f = false;
                    fValueOf = fValueOf4;
                } else if (f6 >= 60.0f) {
                    this.k = 0.0f;
                    this.f = false;
                    fValueOf = fValueOf3;
                } else {
                    fValueOf = fValueOf5;
                }
            } else if (Math.abs(f5) < 5.0f) {
                fValueOf = Float.valueOf(-f5);
                this.f = true;
            } else {
                this.k = 0.0f;
            }
            float fCenterX = rectFLIZ.centerX() - (iLJIIIZ / 2.0f);
            if (this.d) {
                float f7 = this.h + f;
                this.h = f7;
                if (f7 <= -35.0f) {
                    this.h = 0.0f;
                    this.d = false;
                    fValueOf3 = fValueOf4;
                } else if (f7 >= 35.0f) {
                    this.h = 0.0f;
                    this.d = false;
                } else {
                    fValueOf3 = fValueOf5;
                }
            } else if (Math.abs(fCenterX) < 5.0f) {
                fValueOf3 = Float.valueOf(-fCenterX);
                this.d = true;
            } else {
                this.h = 0.0f;
                fValueOf3 = fValueOf;
            }
            if (fValueOf3 != null) {
                pointF.x = fValueOf3.floatValue();
            }
            float f8 = rectFLIZ.top - ((RectF) this.f9671m.getValue()).top;
            boolean z2 = this.g;
            Float fValueOf6 = Float.valueOf(35.0f);
            Float fValueOf7 = Float.valueOf(-35.0f);
            Float fValueOf8 = Float.valueOf(0.0f);
            if (z2) {
                float f9 = this.l + f2;
                this.l = f9;
                if (f9 <= -60.0f) {
                    this.l = 0.0f;
                    this.g = false;
                    fValueOf2 = fValueOf7;
                } else if (f9 >= 60.0f) {
                    this.l = 0.0f;
                    this.g = false;
                    fValueOf2 = fValueOf6;
                } else {
                    fValueOf2 = fValueOf8;
                }
            } else if (Math.abs(f8) < 5.0f) {
                fValueOf2 = Float.valueOf(-f8);
                this.g = true;
            } else {
                this.l = 0.0f;
                fValueOf2 = null;
            }
            float fCenterY = rectFLIZ.centerY() - (iLJII / 2.0f);
            if (this.c) {
                float f10 = this.i + f2;
                this.i = f10;
                if (f10 <= -35.0f) {
                    this.i = 0.0f;
                    this.c = false;
                    fValueOf6 = fValueOf7;
                } else if (f10 >= 35.0f) {
                    this.i = 0.0f;
                    this.c = false;
                } else {
                    fValueOf6 = fValueOf8;
                }
            } else if (Math.abs(fCenterY) < 5.0f) {
                fValueOf6 = Float.valueOf(-fCenterY);
                this.c = true;
            } else {
                this.i = 0.0f;
                fValueOf6 = fValueOf2;
            }
            if (fValueOf6 != null) {
                pointF.y = fValueOf6.floatValue();
            }
            return pointF;
        }
        return new PointF(f, f2);
    }

    @Override // X.InterfaceC734820SlJ
    public boolean LIZJ(BaseSticker item, float f, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter(item, "item");
        PointF pointFLJII = LJII(item, f, f2);
        item.LJLLI(pointFLJII.x, pointFLJII.y);
        return true;
    }

    @Override // X.InterfaceC734820SlJ
    public final C734800SlH LJIJ(BaseSticker item, int i, float f, float f2, float f3, float f4, float f5) {
        Intrinsics.checkNotNullParameter(item, "item");
        if ((i != 0 && !StickerHelpBoxBtnOpt.LIZ()) || C0S4R.LIZ()) {
            return null;
        }
        if (i == 0) {
            PointF pointFLJII = LJII(item, f, f2);
            return new C734800SlH(pointFLJII.x, pointFLJII.y, 0.0f, 12);
        }
        if (i != 1) {
            return null;
        }
        if (StickerHelpBoxBtnOpt.LIZ()) {
            f5 = LIZIZ(item, f5);
        }
        return new C734800SlH(f, f2, f5, 4);
    }

    @Override // X.InterfaceC734820SlJ
    public final C734800SlH LIZLLL(BaseSticker item, int i, float f, float f2, float f3, float f4, float f5, float f6, boolean z) {
        Intrinsics.checkNotNullParameter(item, "item");
        PointF pointFLJII = LJII(item, f, f2);
        if (StickerHelpBoxBtnOpt.LIZ()) {
            f6 = LIZIZ(item, f6);
        }
        return new C734800SlH(pointFLJII.x, pointFLJII.y, f5, f6);
    }
}
