package com.ss.android.ugc.tools.sticker.manager;

import X.AbstractC733370Siy;
import X.C0S4R;
import X.C726540SVd;
import X.C733290Siq;
import X.C733410Sj2;
import X.C733580SjJ;
import X.C734710Sl8;
import X.C734770SlE;
import X.C735090Slk;
import X.C737430SpW;
import X.InterfaceC734430Skg;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Handler;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.tools.sticker.ab.StickerHelpBoxBtnOpt;
import com.ss.android.ugc.tools.sticker.boundingbox.BoundingBoxAction;
import com.ss.android.ugc.tools.sticker.boundingbox.BoundingBoxScene;
import com.ss.android.ugc.tools.sticker.bubble.BubbleItemType;
import com.ss.android.ugc.tools.sticker.gesture.StickerGestureHelper;
import com.ss.android.ugc.tools.sticker.gesture.safearea.SafeAreaHelper;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.Arrays;
import java.util.UUID;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public abstract class BaseSticker implements Comparable<BaseSticker>, Cloneable {
    public static final int H;
    public static float I;

    /* renamed from: J, reason: collision with root package name */
    public static float f14093J;
    public boolean A;
    public int B;
    public int C;
    public int D;
    public boolean E;
    public boolean F;
    public boolean G;
    public final C733290Siq a;
    public final boolean b;
    public final Lazy c;
    public final boolean d;
    public final int e;
    public final boolean f;
    public C734710Sl8 g;
    public boolean h;
    public StickerMobParams i;
    public String j;
    public final String k;
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f14094m;
    public final boolean n;
    public boolean o;
    public long p;
    public final int q;
    public int r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f14095t;
    public Boolean u;
    public final boolean v;
    public boolean w;
    public int x;
    public int y;
    public Function1<? super String, Integer> z;

    public boolean LJIIIIZZ(float f, float f2) {
        return false;
    }

    public boolean LJIIIZ(float f, float f2) {
        return false;
    }

    public boolean LJIIJJI(float f, float f2) {
        return false;
    }

    public boolean LJIILIIL(float f, float f2) {
        return false;
    }

    public boolean LJIILL(float f, float f2) {
        return false;
    }

    public boolean LJJIIJ() {
        return false;
    }

    public boolean LJJIIZ() {
        return false;
    }

    public boolean LJJIJIIJIL() {
        return false;
    }

    public boolean LJJIJL() {
        return this instanceof C735090Slk;
    }

    public abstract AbstractC733370Siy LJJJJJL();

    public boolean LJJJJL() {
        return false;
    }

    public abstract int LJJLI();

    public void LJJLIIIJL(BoundingBoxAction action, BoundingBoxScene boundingBoxScene) {
        Intrinsics.checkNotNullParameter(action, "action");
    }

    @Deprecated(message = "已废弃", replaceWith = @ReplaceWith(expression = "handleActionEvent", imports = {}))
    public void LJJLIIIJLJLI() {
    }

    @Deprecated(message = "已废弃", replaceWith = @ReplaceWith(expression = "handleActionEvent", imports = {}))
    public void LJJLIIIJLLLLLLLZ(BoundingBoxScene boundingBoxScene) {
    }

    @Deprecated(message = "已废弃", replaceWith = @ReplaceWith(expression = "handleActionEvent", imports = {}))
    public void LJJLIIJ(BoundingBoxScene boundingBoxScene) {
    }

    @Deprecated(message = "已废弃", replaceWith = @ReplaceWith(expression = "handleActionEvent", imports = {}))
    public void LJJZ() {
    }

    @Deprecated(message = "已废弃", replaceWith = @ReplaceWith(expression = "handleActionEvent", imports = {}))
    public void LJJZZI() {
    }

    @Deprecated(message = "已废弃")
    public void LJLIIL() {
    }

    public boolean LJLILLLLZI() {
        return false;
    }

    public void LJLLJ() {
    }

    public void LJLZ() {
    }

    public final void LLFZ() {
        this.G = false;
    }

    @Deprecated(message = "已废弃")
    public void LLIIJI(boolean z) {
    }

    public int LJIIZILJ() {
        return this.e;
    }

    public boolean LJIJJ() {
        return this.d;
    }

    public boolean LJIJJLI() {
        return this.b;
    }

    public int LJJJ() {
        return this.q;
    }

    public final String LJJJJI() {
        return this.j;
    }

    public boolean LJJJLL() {
        return this.f;
    }

    public int LJJJLZIJ() {
        return this.B;
    }

    public int LJJLIIIIJ() {
        return this.y;
    }

    public int LJJLIIIJ() {
        return this.x;
    }

    public float LJJJJLL() {
        return LJJJJLI();
    }

    public final Object clone() {
        return super.clone();
    }

    public final View LJJI() {
        return LJJJJJL().getContentView();
    }

    public StickerGestureHelper LJJIJIL() {
        return (StickerGestureHelper) this.c.getValue();
    }

    public boolean LJLIL() {
        return LJJJJJL().LJIIIIZZ();
    }

    public final boolean LJLJI() {
        return LJJJJJL().getVisible();
    }

    static {
        int i;
        if (StickerHelpBoxBtnOpt.LIZ()) {
            i = 28;
        } else {
            i = 24;
        }
        H = i;
        I = UIUtils.dip2Px(i);
        f14093J = UIUtils.dip2Px(1.0f);
    }

    public final float LJIL() {
        float centerX = LJJJJJL().getCenterX();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[BaseSticker:getCenterX] ");
        sb.append(centerX);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        return centerX;
    }

    public final float LJJ() {
        float centerY = LJJJJJL().getCenterY();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[BaseSticker:getCenterY] ");
        sb.append(centerY);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        return centerY;
    }

    public final float LJJIL() {
        float height = LJJJJJL().getHeight();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[BaseSticker:getHeight] ");
        sb.append(height);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        return height;
    }

    public RectF LJJJJ() {
        float fLJJLIIIJJI = LJJLIIIJJI();
        float fLJJIL = LJJIL();
        float fLJIL = LJIL();
        float fLJJ = LJJ();
        float f = 2;
        float f2 = fLJJLIIIJJI / f;
        float f3 = fLJJIL / f;
        return new RectF(fLJIL - f2, fLJJ - f3, fLJIL + f2, fLJJ + f3);
    }

    public final RectF LJJJJIZL() {
        RectF region = LJJJJJL().getRegion();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[BaseSticker:getRegion] ");
        sb.append(region);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        return region;
    }

    public final float LJJJJLI() {
        float rotation = LJJJJJL().getRotation();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[BaseSticker:getRotation] ");
        sb.append(rotation);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        return rotation;
    }

    public final float LJJJJZI() {
        float scale = LJJJJJL().getScale();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[BaseSticker:getScale] ");
        sb.append(scale);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        return scale;
    }

    public final float LJJLIIIJJI() {
        float width = LJJJJJL().getWidth();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[BaseSticker:getWidth] ");
        sb.append(width);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        return width;
    }

    public final boolean LJLI() {
        int iLJJIIZI = LJJIIZI();
        if (iLJJIIZI != 0 && iLJJIIZI != -2 && this.C != -2) {
            return true;
        }
        return false;
    }

    public boolean LJLJJLL() {
        if (!C0S4R.LIZ()) {
            LLFF(true);
            LJJJJJL().LIZJ(null);
        }
        return true;
    }

    public final PointF[] LJJJJJ() {
        PointF[] pointFArrLIZIZ = C726540SVd.LIZIZ(LJJJJIZL());
        float radians = (float) Math.toRadians(LJJJJLL());
        int i = 0;
        do {
            PointF pointFLIZIZ = C733580SjJ.LIZIZ(LJJJJIZL().centerX(), LJJJJIZL().centerY(), radians, pointFArrLIZIZ[i]);
            Intrinsics.checkNotNullExpressionValue(pointFLIZIZ, "rotatePoint(...)");
            pointFArrLIZIZ[i] = pointFLIZIZ;
            i++;
        } while (i < 4);
        return pointFArrLIZIZ;
    }

    public final int LJJJJZ() {
        int iLJJJ = (LJJJ() * 10000) + this.r;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[BaseSticker:getRuntimeLayerWeight] result: ");
        sb.append(iLJJJ);
        sb.append(", sticker: ");
        sb.append(this);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        return iLJJJ;
    }

    public final C733410Sj2 LLD() {
        return new C733410Sj2(this.k, LJIL(), LJJ(), LJJJJLI(), LJJJJZI(), LJJJLZIJ(), this.C, LJJLIIIJ(), LJJLIIIIJ(), this.E, this.D);
    }

    public int LJJIIZI() {
        int iIntValue;
        Integer numInvoke;
        Function1<? super String, Integer> function1;
        int i = this.C;
        int iLJJJLZIJ = LJJJLZIJ();
        C733290Siq c733290Siq = this.a;
        if (iLJJJLZIJ == c733290Siq.LJIILIIL && ((i == c733290Siq.LJIILJJIL || i == -2 || this.C == -2) && this.A && (function1 = this.z) != null)) {
            iIntValue = function1.invoke(this.j).intValue();
        } else {
            iIntValue = this.C;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[BaseSticker:endTime] result: ");
        sb.append(iIntValue);
        sb.append(", isMatchParentTimeline: ");
        sb.append(this.A);
        sb.append(", videoLength: ");
        Function1<? super String, Integer> function12 = this.z;
        if (function12 != null) {
            numInvoke = function12.invoke(this.j);
        } else {
            numInvoke = null;
        }
        sb.append(numInvoke);
        sb.append(", endTime: ");
        sb.append(this.C);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        return iIntValue;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int LJJJIL() {
        /*
            r3 = this;
            android.view.View r0 = r3.LJJI()
            android.view.ViewParent r1 = r0.getParent()
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 == 0) goto L42
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            if (r1 == 0) goto L42
            android.view.View r0 = r3.LJJI()
            int r0 = r1.indexOfChild(r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r1.intValue()
            if (r0 < 0) goto L42
            int r2 = r1.intValue()
        L26:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[BaseSticker:getLayerWeight] result: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = ", sticker: "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C737430SpW.LIZ(r0)
            return r2
        L42:
            int r2 = r3.LJJJJZ()
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.tools.sticker.manager.BaseSticker.LJJJIL():int");
    }

    public void LLI(int i) {
        this.C = i;
    }

    public void LLIIIILZ(int i) {
        this.B = i;
    }

    public void LLIIIJ(int i) {
        this.y = i;
    }

    public void LLIIIL(int i) {
        this.x = i;
    }

    public void LJLJJL(BubbleItemType bubbleItem) {
        Intrinsics.checkNotNullParameter(bubbleItem, "bubbleItem");
    }

    public boolean LJLJL(RectF rectF) {
        LLFF(true);
        return true;
    }

    public boolean LJLJJI(int i) {
        if (LJJJLZIJ() <= i && LJJIIZI() >= i) {
            return false;
        }
        return true;
    }

    public final float LJJIZ(float f) {
        if (C0S4R.LIZ()) {
            C734710Sl8 c734710Sl8 = this.g;
            if (c734710Sl8 != null) {
                return c734710Sl8.LJIIJJI(f);
            }
            return 0.0f;
        }
        return C734770SlE.LIZ(f, null);
    }

    public final float LJJLIIIJILLIZJL(float f) {
        if (C0S4R.LIZ()) {
            C734710Sl8 c734710Sl8 = this.g;
            if (c734710Sl8 != null) {
                return c734710Sl8.LJIIIZ(f);
            }
            return 0.0f;
        }
        return C734770SlE.LIZLLL(f, null);
    }

    public void LJLJLJ(BoundingBoxScene boundingBoxScene) {
        if (LJJJJJL().LJIIJ()) {
            LJJJJJL().hideBubble();
        }
    }

    public void LJLJLLL(RectF rectF) {
        if (LJJJJJL().LJIIJ()) {
            LJJJJJL().hideBubble();
        }
    }

    public final void LLF(float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[BaseSticker:alpha] ");
        sb.append(f);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        LJJJJJL().setAlpha(f);
    }

    public void LLFF(boolean z) {
        boolean z2;
        AbstractC733370Siy abstractC733370SiyLJJJJJL = LJJJJJL();
        if (this.f14095t && z) {
            z2 = true;
        } else {
            z2 = false;
        }
        abstractC733370SiyLJJJJJL.LJI(z2);
    }

    public final void LLFFF(float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[BaseSticker:setCenterX] ");
        sb.append(f);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        LJJJJJL().LIZLLL(f);
    }

    public final void LLFII(float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[BaseSticker:setCenterY] ");
        sb.append(f);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        LJJJJJL().LJ(f);
    }

    public final void LLII(float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[BaseSticker:setRotation] ");
        sb.append(f);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        LJJJJJL().LIZ(f);
    }

    public final void LLIIII(float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[BaseSticker:setScale] ");
        sb.append(f);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        LJJJJJL().setScale(f);
    }

    public final void LLIIIZ(boolean z) {
        if (this.s) {
            LJJJJJL().setVisible(true);
        } else {
            LJJJJJL().setVisible(z);
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(BaseSticker baseSticker) {
        int iLJJJ;
        int iLJJJ2;
        BaseSticker other = baseSticker;
        Intrinsics.checkNotNullParameter(other, "other");
        if (LJJJ() == other.LJJJ()) {
            iLJJJ = this.r;
            iLJJJ2 = other.r;
        } else {
            iLJJJ = LJJJ();
            iLJJJ2 = other.LJJJ();
        }
        return iLJJJ - iLJJJ2;
    }

    public final void LL(C733410Sj2 info) {
        Intrinsics.checkNotNullParameter(info, "info");
        LLFFF(info.b);
        LLFII(info.c);
        LLIIII(info.e);
        LLII(info.d);
        LLIIIILZ(info.f);
        LLI(info.g);
        LLIIIL(info.h);
        LLIIIJ(info.i);
        this.E = info.j;
    }

    public final void LLIFFJFJJ(Boolean bool) {
        boolean z;
        if (!Intrinsics.areEqual(bool, this.u) || this.u == null) {
            AbstractC733370Siy abstractC733370SiyLJJJJJL = LJJJJJL();
            if (this.f14095t && !Intrinsics.areEqual(bool, Boolean.FALSE)) {
                z = true;
            } else {
                z = false;
            }
            abstractC733370SiyLJJJJJL.setGuideHelpBoxVisibility(z);
        }
        this.u = bool;
    }

    public boolean LJLLILLLL(float f) {
        StickerGestureHelper stickerGestureHelperLJJIJIL = LJJIJIL();
        stickerGestureHelperLJJIJIL.getClass();
        float degrees = (float) Math.toDegrees(f);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[StickerGestureHelper:onRotation] before: ");
        sb.append(f);
        sb.append(", ");
        sb.append(degrees);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        if (Math.abs(degrees) > 50.0f) {
            degrees = 0.0f;
        }
        if (!stickerGestureHelperLJJIJIL.LIZJ().LJ(degrees)) {
            return false;
        }
        float fLIZ = stickerGestureHelperLJJIJIL.LIZ(degrees);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[StickerGestureHelper:onRotation] after: ");
        sb2.append(f);
        sb2.append(", ");
        sb2.append(degrees);
        sb2.append(", ");
        sb2.append(fLIZ);
        C737430SpW.LIZ(StringBuilderCache.release(sb2));
        stickerGestureHelperLJJIJIL.LIZ.LLII(fLIZ);
        stickerGestureHelperLJJIJIL.LIZ.LLFF(false);
        stickerGestureHelperLJJIJIL.LIZ.LJJJJJL().hideBubble();
        this.F = true;
        return true;
    }

    public boolean LJLLL(float f) {
        StickerGestureHelper stickerGestureHelperLJJIJIL = LJJIJIL();
        if (!stickerGestureHelperLJJIJIL.LIZLLL(f) || !stickerGestureHelperLJJIJIL.LIZJ().LJFF(f)) {
            return false;
        }
        float fLIZIZ = stickerGestureHelperLJJIJIL.LIZIZ(f);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[StickerGestureHelper:onScale] ");
        sb.append(fLIZIZ);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        stickerGestureHelperLJJIJIL.LIZ.LLIIII(fLIZIZ);
        stickerGestureHelperLJJIJIL.LIZ.LLFF(false);
        stickerGestureHelperLJJIJIL.LIZ.LJJJJJL().hideBubble();
        this.F = true;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLLLLLL(kotlin.jvm.functions.Function1<? super java.lang.String, java.lang.Integer> r4) {
        /*
            r3 = this;
            r3.z = r4
            int r0 = r3.LJJJLZIJ()
            r2 = 0
            if (r0 != 0) goto L28
            int r1 = r3.C
            if (r1 == 0) goto L27
            r0 = -2
            if (r1 == r0) goto L27
            if (r4 == 0) goto L74
            java.lang.String r0 = r3.j
            java.lang.Object r0 = r4.invoke(r0)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
        L1e:
            int r1 = r1 - r0
            int r1 = java.lang.Math.abs(r1)
            r0 = 110(0x6e, float:1.54E-43)
            if (r1 >= r0) goto L28
        L27:
            r2 = 1
        L28:
            r3.A = r2
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[BaseSticker:onStickerAdded] isMatchParentTimeline: "
            r1.append(r0)
            boolean r0 = r3.A
            r1.append(r0)
            java.lang.String r0 = ", startTime: "
            r1.append(r0)
            int r0 = r3.LJJJLZIJ()
            r1.append(r0)
            java.lang.String r0 = ", endTime: "
            r1.append(r0)
            int r0 = r3.C
            r1.append(r0)
            java.lang.String r0 = ", videoLength: "
            r1.append(r0)
            if (r4 == 0) goto L72
            java.lang.String r0 = r3.j
            java.lang.Object r0 = r4.invoke(r0)
        L5b:
            r1.append(r0)
            java.lang.String r0 = " sticker type:"
            r1.append(r0)
            int r0 = r3.LJJLI()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C737430SpW.LIZJ(r0)
            return
        L72:
            r0 = 0
            goto L5b
        L74:
            r0 = 0
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.tools.sticker.manager.BaseSticker.LJLLLLLL(kotlin.jvm.functions.Function1):void");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof BaseSticker)) {
            return false;
        }
        BaseSticker baseSticker = (BaseSticker) obj;
        if (!Intrinsics.areEqual(this.k, baseSticker.k) || LJIL() != baseSticker.LJIL() || LJJ() != baseSticker.LJJ() || LJJJJZI() != baseSticker.LJJJJZI() || LJJJJLI() != baseSticker.LJJJJLI() || LJJJLZIJ() != baseSticker.LJJJLZIJ() || LJJIIZI() != baseSticker.LJJIIZI() || LJJLIIIJ() != baseSticker.LJJLIIIJ() || LJJLIIIIJ() != baseSticker.LJJLIIIIJ() || this.F != baseSticker.F) {
            return false;
        }
        return true;
    }

    public BaseSticker(C733290Siq config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
        this.b = true;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1332));
        this.d = true;
        this.e = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.f = true;
        this.j = "";
        StringBuilder sb = StringBuilderCache.get();
        sb.append(UUID.randomUUID());
        sb.append('-');
        sb.append(config.hashCode());
        this.k = StringBuilderCache.release(sb);
        this.l = config.LJIJI;
        this.f14094m = config.LJIL;
        this.n = config.LJJIIJ;
        this.p = System.currentTimeMillis();
        this.q = config.LJIIZILJ;
        this.r = config.LJIJ;
        this.f14095t = config.LJJI;
        this.v = config.LJJII;
        this.w = true;
        this.x = config.LJIILL;
        this.y = config.LJIILLIIL;
        this.A = true;
        this.B = config.LJIILIIL;
        this.C = config.LJIILJJIL;
        this.D = StickerTimeDurationType.FULL.getType();
    }

    public final boolean LJJLIL(float f, float f2) {
        return LJJLJLI(f, f2, LJJJJIZL());
    }

    public void LJLL(float f, float f2) {
        this.s = true;
        LJJIJIL().getClass();
    }

    public final void LLIIJLIL(int i, int i2) {
        LLIIIILZ(i);
        LLI(i2);
        LLIIIL(i);
        LLIIIJ(i2);
        LJJJJJL().LJJIFFI();
    }

    public boolean LJII(float f, float f2) {
        if (!this.l || !LJLJI() || !this.a.LJJII) {
            return false;
        }
        if (!LJIIIZ(f, f2) && !LJIILIIL(f, f2) && !LJIIJJI(f, f2) && !LJIIIIZZ(f, f2) && !LJIILL(f, f2)) {
            return false;
        }
        return true;
    }

    public final boolean LJJZZIII(float f, float f2) {
        if (!this.l || !LJLJI() || C0S4R.LIZ()) {
            return false;
        }
        C733290Siq c733290Siq = this.a;
        if (c733290Siq.LJJII || c733290Siq.LJJIJLIJ) {
            if (LJIIIZ(f, f2)) {
                LJJLIIIJLLLLLLLZ(null);
                return true;
            }
            if (LJIILIIL(f, f2)) {
                LJJZ();
                return true;
            }
            if (LJIILL(f, f2)) {
                LJJZZI();
                return true;
            }
            if (LJIIJJI(f, f2)) {
                LJJLIIJ(null);
                return true;
            }
            if (LJIIIIZZ(f, f2)) {
                LJJLIIIJLJLI();
                return true;
            }
        }
        return false;
    }

    public boolean LJLLI(float f, float f2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[BaseSticker:onMove] (");
        String str = String.format("%.6f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        sb.append(str);
        sb.append(", ");
        String str2 = String.format("%.6f", Arrays.copyOf(new Object[]{Float.valueOf(f2)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        sb.append(str2);
        sb.append(')');
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        LJJIJIL().LJ(f, f2);
        this.F = true;
        return true;
    }

    public void LJZI(float f, float f2) {
        PointF pointF;
        final ViewGroup viewGroup;
        this.s = false;
        final SafeAreaHelper safeAreaHelperLIZJ = LJJIJIL().LIZJ();
        if (safeAreaHelperLIZJ.LIZ.LJJIJL() && (pointF = safeAreaHelperLIZJ.LIZIZ) != null) {
            final float fLJIL = pointF.x - safeAreaHelperLIZJ.LIZ.LJIL();
            final float fLJJ = pointF.y - safeAreaHelperLIZJ.LIZ.LJJ();
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "SafeAreaHelper_restore_handler");
            final TransmitHandler transmitHandler2 = transmitHandler;
            ViewParent parent = safeAreaHelperLIZJ.LIZ.LJJJJJL().getContentView().getParent();
            if (parent instanceof ViewGroup) {
                viewGroup = (ViewGroup) parent;
            } else {
                viewGroup = null;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setInterpolator(new Interpolator() { // from class: X.0Sj6
                @Override // android.animation.TimeInterpolator
                public final float getInterpolation(float f3) {
                    return (float) ((Math.pow(2.0d, (-10) * f3) * Math.sin(((f3 - (1.8f / 4)) * 6.283185307179586d) / 1.8f)) + 1);
                }
            });
            valueAnimatorOfFloat.setDuration(300L);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0Sj1
                public float a;
                public float b;

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator animation) {
                    float fLIZ;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Object animatedValue = animation.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    float fFloatValue = ((Float) animatedValue).floatValue() * fLJIL;
                    Object animatedValue2 = animation.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                    float fFloatValue2 = ((Float) animatedValue2).floatValue() * fLJJ;
                    SafeAreaHelper safeAreaHelper = safeAreaHelperLIZJ;
                    BaseSticker baseSticker = safeAreaHelper.LIZ;
                    float f3 = fFloatValue - this.a;
                    ViewGroup viewGroup2 = viewGroup;
                    safeAreaHelper.getClass();
                    float fLIZLLL = 0.0f;
                    if (C0S4R.LIZ()) {
                        C734710Sl8 c734710Sl8 = safeAreaHelper.LIZ.g;
                        if (c734710Sl8 != null) {
                            fLIZ = c734710Sl8.LJIIJJI(f3);
                        } else {
                            fLIZ = 0.0f;
                        }
                    } else {
                        fLIZ = C734770SlE.LIZ(f3, viewGroup2);
                    }
                    SafeAreaHelper safeAreaHelper2 = safeAreaHelperLIZJ;
                    float f4 = fFloatValue2 - this.b;
                    ViewGroup viewGroup3 = viewGroup;
                    safeAreaHelper2.getClass();
                    if (C0S4R.LIZ()) {
                        C734710Sl8 c734710Sl82 = safeAreaHelper2.LIZ.g;
                        if (c734710Sl82 != null) {
                            fLIZLLL = c734710Sl82.LJIIIZ(f4);
                        }
                    } else {
                        fLIZLLL = C734770SlE.LIZLLL(f4, viewGroup3);
                    }
                    baseSticker.LJLLI(fLIZ, fLIZLLL);
                    this.a = fFloatValue;
                    this.b = fFloatValue2;
                }
            });
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0Sj5
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    Handler handler = transmitHandler2;
                    final SafeAreaHelper safeAreaHelper = safeAreaHelperLIZJ;
                    handler.post(new Runnable() { // from class: X.0Sj7
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            safeAreaHelper.LIZ.LJLLJ();
                        }
                    });
                }
            });
            valueAnimatorOfFloat.start();
        }
    }

    public boolean LJJLJLI(float f, float f2, RectF rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        if (this.l && LJLJI()) {
            float fLJJJJLL = LJJJJLL();
            boolean zLIZ = C733580SjJ.LIZ(f, f2, fLJJJJLL, rect);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[BaseSticker:handleEvent] ");
            sb.append(zLIZ);
            sb.append(", ");
            sb.append(LJJJJIZL());
            sb.append(", ");
            sb.append(f);
            sb.append(", ");
            sb.append(f2);
            sb.append(", ");
            sb.append(fLJJJJLL);
            C737430SpW.LIZ(StringBuilderCache.release(sb));
            return zLIZ;
        }
        return false;
    }

    public final boolean LJJLL(float f, float f2, RectF rect, InterfaceC734430Skg manager) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (LJJZZIII(f, f2)) {
            manager.LJIILJJIL(this);
            return true;
        }
        return LJJLJLI(f, f2, rect);
    }

    public boolean LJJLJ(float f, float f2, float f3, float f4, InterfaceC734430Skg manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (LJJZZIII(f, f2)) {
            manager.LJIILJJIL(this);
            return true;
        }
        return LJJLIL(f, f2);
    }

    public final void LJZ(float f, float f2, float f3, float f4, float f5, float f6, boolean z) {
        float f7 = f5;
        float f8 = f6;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[BaseSticker:onTwoFingersAction] (");
        String str = String.format("%.6f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        sb.append(str);
        sb.append(", ");
        String str2 = String.format("%.6f", Arrays.copyOf(new Object[]{Float.valueOf(f2)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        sb.append(str2);
        sb.append(')');
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        StickerGestureHelper stickerGestureHelperLJJIJIL = LJJIJIL();
        stickerGestureHelperLJJIJIL.LIZJ().LIZLLL(f3, f4);
        Float fValueOf = Float.valueOf(f);
        Float fValueOf2 = Float.valueOf(f2);
        Float fValueOf3 = Float.valueOf(f3);
        Float fValueOf4 = Float.valueOf(f4);
        float fFloatValue = fValueOf.floatValue();
        float fFloatValue2 = fValueOf2.floatValue();
        float fFloatValue3 = fValueOf3.floatValue();
        float fFloatValue4 = fValueOf4.floatValue();
        if (!stickerGestureHelperLJJIJIL.LIZLLL(f8) || !stickerGestureHelperLJJIJIL.LIZJ().LJFF(f8)) {
            f8 = 1.0f;
        }
        if (!stickerGestureHelperLJJIJIL.LIZJ().LJ(f7)) {
            f7 = 0.0f;
        }
        float fLIZIZ = stickerGestureHelperLJJIJIL.LIZIZ(f8);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[StickerGestureHelper:onMove] deltaXInPixel: ");
        String str3 = String.format("%.6f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        sb2.append(str3);
        sb2.append(", deltaYInPixel: ");
        String str4 = String.format("%.6f", Arrays.copyOf(new Object[]{Float.valueOf(f2)}, 1));
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        sb2.append(str4);
        C737430SpW.LIZ(StringBuilderCache.release(sb2));
        stickerGestureHelperLJJIJIL.LIZ.LJJJJJL().LJIJJLI(fFloatValue, fFloatValue2, fFloatValue3, fFloatValue4, f7, fLIZIZ, z);
        this.F = true;
    }

    public final void LJLLLL(int i, float f, float f2, float f3, float f4, float f5, float f6, boolean z) {
        float f7 = f5;
        float f8 = f6;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[BaseSticker:onSingleFingerAction] (");
        String str = String.format("%.6f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        sb.append(str);
        sb.append(", ");
        String str2 = String.format("%.6f", Arrays.copyOf(new Object[]{Float.valueOf(f2)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        sb.append(str2);
        sb.append(')');
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        StickerGestureHelper stickerGestureHelperLJJIJIL = LJJIJIL();
        if (i != 0) {
            if (i != 1) {
                stickerGestureHelperLJJIJIL.getClass();
            } else {
                if (!stickerGestureHelperLJJIJIL.LIZLLL(f8) || !stickerGestureHelperLJJIJIL.LIZJ().LJFF(f8)) {
                    f8 = 1.0f;
                }
                if (!stickerGestureHelperLJJIJIL.LIZJ().LJ(f7)) {
                    f7 = 0.0f;
                }
                stickerGestureHelperLJJIJIL.LIZ.LJJJJJL().LJIJJ(f, f2, f3, f4, z, false, f7, stickerGestureHelperLJJIJIL.LIZIZ(f8));
            }
        } else {
            stickerGestureHelperLJJIJIL.LIZJ().LIZLLL(f3, f4);
            stickerGestureHelperLJJIJIL.LIZ.LJJJJJL().LJIJJ(f, f2, f3, f4, z, true, 0.0f, 1.0f);
        }
        this.F = true;
    }
}
