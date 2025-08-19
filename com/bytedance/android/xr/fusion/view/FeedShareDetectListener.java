package com.bytedance.android.xr.fusion.view;

import X.AbstractC1821840xOt;
import X.C1821510xOM;
import X.C1822560xQ3;
import X.InterfaceC1822120xPL;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.business.floatwindow.VideoWindowLayout;
import com.bytedance.android.xr.business.preview.VideoWindowPreviewConfig$GestureType;
import com.bytedance.android.xr.business.preview.VideoWindowPreviewConfig$VideoWindowPreviewRegion;
import com.bytedance.android.xr.group.commonpreview.FeedShareMemberInfoDisplayView;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.model.XrSceneEnum;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class FeedShareDetectListener extends AbstractC1821840xOt {
    public static final /* synthetic */ int LJIILL = 0;
    public final List<C1821510xOM> LJIIIZ;
    public VideoWindowPreviewConfig$VideoWindowPreviewRegion LJIIJ;
    public VideoWindowPreviewConfig$VideoWindowPreviewRegion LJIIJJI;
    public InterfaceC1822120xPL LJIIL;
    public volatile boolean LJIILIIL;
    public Function2<? super VideoWindowPreviewConfig$VideoWindowPreviewRegion, ? super VideoWindowPreviewConfig$VideoWindowPreviewRegion, Unit> LJIILJJIL;

    static {
        new Object() { // from class: X.0xKV
        };
    }

    public final int LJIILLIIL() {
        return (((ScreenUtils.getScreenWidth(XQContext.INSTANCE.getContextSecurity()) - 8) - 30) / 6) * this.LJIIIZ.size();
    }

    @Override // X.AbstractC1821840xOt, X.InterfaceC1823720xRv
    public final void LIZJ() {
        if (!this.LIZLLL) {
            return;
        }
        int size = this.LJIIIZ.size();
        for (int i = 0; i < size; i++) {
            View view = this.LIZ;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.xr.business.floatwindow.VideoWindowLayout");
            View childAt = ((ViewGroup) view).getChildAt(i);
            if (childAt instanceof FeedShareMemberInfoDisplayView) {
                ((FeedShareMemberInfoDisplayView) childAt).LJIILIIL(this.LIZ.getScaleX(), this.LIZ.getScaleY(), 1);
            }
        }
    }

    @Override // X.AbstractC1821840xOt
    public final float LJIIJJI() {
        float fLJIILLIIL;
        int width;
        float scaleX = this.LIZ.getScaleX() * this.LIZ.getWidth();
        XQContext xQContext = XQContext.INSTANCE;
        if (scaleX > ScreenUtils.getScreenWidth(xQContext.getContextSecurity()) - 8) {
            fLJIILLIIL = ScreenUtils.getScreenWidth(xQContext.getContextSecurity()) - 8;
            width = this.LIZ.getWidth();
        } else if (scaleX < LJIILLIIL()) {
            fLJIILLIIL = LJIILLIIL();
            width = this.LIZ.getWidth();
        } else {
            return this.LIZ.getScaleX();
        }
        return fLJIILLIIL / width;
    }

    @Override // X.AbstractC1821840xOt, X.InterfaceC1823720xRv
    public final void LIZ(boolean z) {
        InterfaceC1822120xPL interfaceC1822120xPL = this.LJIIL;
        if (interfaceC1822120xPL != null) {
            interfaceC1822120xPL.LIZ(z);
        }
    }

    @Override // X.AbstractC1821840xOt, X.InterfaceC1823720xRv
    public final void LJ(Float f) {
        if (!this.LIZJ) {
            return;
        }
        if (this.LJIILIIL) {
            this.LJIILIIL = false;
            Function2<? super VideoWindowPreviewConfig$VideoWindowPreviewRegion, ? super VideoWindowPreviewConfig$VideoWindowPreviewRegion, Unit> function2 = this.LJIILJJIL;
            if (function2 != null) {
                function2.invoke(this.LJIIJ, this.LJIIJJI);
            }
            this.LJIILJJIL = null;
        }
        super.LJ(f);
    }

    @Override // X.AbstractC1821840xOt, X.InterfaceC1823720xRv
    public final void LJFF(Function0<Unit> function0) {
        if (!this.LIZLLL) {
            return;
        }
        LJIILL(VideoWindowPreviewConfig$GestureType.SCALE);
        LJIIZILJ(new ALambdaS561S0200000_36((Function0) function0, (Function0<Unit>) this, (FeedShareDetectListener) 55));
    }

    @Override // X.AbstractC1821840xOt
    public final void LJIIIZ(Float f) {
        Boolean bool;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("backToSide, isanimating = ");
        InterfaceC1822120xPL interfaceC1822120xPL = this.LJIIL;
        if (interfaceC1822120xPL != null) {
            interfaceC1822120xPL.isAnimating();
            bool = Boolean.FALSE;
        } else {
            bool = null;
        }
        sb.append(bool);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_feed] FeedShareDetectListener", StringBuilderCache.release(sb), 1);
        this.LIZ.animate();
        InterfaceC1822120xPL interfaceC1822120xPL2 = this.LJIIL;
        if (interfaceC1822120xPL2 != null) {
            interfaceC1822120xPL2.isAnimating();
        }
        LJIIZILJ(null);
    }

    @Override // X.AbstractC1821840xOt, X.InterfaceC1823720xRv
    public final void LIZLLL(float f) {
        if (!this.LIZLLL) {
            return;
        }
        if (this.LIZ.getWidth() * f <= (ScreenUtils.getScreenWidth(XQContext.INSTANCE.getContextSecurity()) - 8) * 1.2d && this.LIZ.getWidth() * f >= LJIILLIIL() * 0.8d) {
            this.LIZ.setScaleX(f);
            this.LIZ.setScaleY(f);
        }
        int size = this.LJIIIZ.size();
        for (int i = 0; i < size; i++) {
            View view = this.LIZ;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.xr.business.floatwindow.VideoWindowLayout");
            View childAt = ((ViewGroup) view).getChildAt(i);
            if (childAt instanceof FeedShareMemberInfoDisplayView) {
                ((FeedShareMemberInfoDisplayView) childAt).LJIILIIL(this.LIZ.getScaleX(), this.LIZ.getScaleY(), 2);
            }
        }
    }

    public final void LJIILL(VideoWindowPreviewConfig$GestureType videoWindowPreviewConfig$GestureType) {
        float y = this.LIZ.getY();
        float x = this.LIZ.getX();
        VideoWindowPreviewConfig$VideoWindowPreviewRegion videoWindowPreviewConfig$VideoWindowPreviewRegion = VideoWindowPreviewConfig$VideoWindowPreviewRegion.REGION_FREE;
        this.LJIIJ = videoWindowPreviewConfig$VideoWindowPreviewRegion;
        this.LJIIJJI = videoWindowPreviewConfig$VideoWindowPreviewRegion;
        double d = x;
        if (d < LJIIL()) {
            this.LJIIJ = VideoWindowPreviewConfig$VideoWindowPreviewRegion.REGION_LEFT;
        } else if (d > LJIILIIL()) {
            this.LJIIJ = VideoWindowPreviewConfig$VideoWindowPreviewRegion.REGION_RIGHT;
        }
        double d2 = y;
        if (d2 < LJIILJJIL()) {
            this.LJIIJJI = VideoWindowPreviewConfig$VideoWindowPreviewRegion.REGION_TOP;
        } else if (d2 > LJIIJ()) {
            this.LJIIJJI = VideoWindowPreviewConfig$VideoWindowPreviewRegion.REGION_BOTTOM;
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkWhetherTouchForbiddenArea currentX = ");
        sb.append(x);
        sb.append(", currentY = ");
        sb.append(y);
        sb.append(", getLeftForbiddenX() = ");
        sb.append(LJIIL());
        sb.append(", getRightForbiddenX = ");
        sb.append(LJIILIIL());
        sb.append("getTopForbiddenY = ");
        sb.append(LJIILJJIL());
        sb.append(", getBottomForbiddenY = ");
        sb.append(LJIIJ());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_feed] FeedShareDetectListener", StringBuilderCache.release(sb), 1);
        InterfaceC1822120xPL interfaceC1822120xPL = this.LJIIL;
        if (interfaceC1822120xPL != null) {
            interfaceC1822120xPL.LIZIZ(this.LIZ, this.LJIIJ, this.LJIIJJI, x, videoWindowPreviewConfig$GestureType);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ(final kotlin.jvm.functions.Function0<kotlin.Unit> r8) {
        /*
            r7 = this;
            com.bytedance.android.xr.log.XrRtcLogger r3 = com.bytedance.android.xr.log.XrRtcLogger.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "realBackToSafe, host.x = "
            r1.append(r0)
            android.view.View r0 = r7.LIZ
            float r0 = r0.getX()
            r1.append(r0)
            java.lang.String r0 = ", host.y = "
            r1.append(r0)
            android.view.View r0 = r7.LIZ
            float r0 = r0.getY()
            r1.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r1 = 0
            java.lang.String r0 = "[xr_feed] FeedShareDetectListener"
            r6 = 1
            X.C1822560xQ3.LIZLLL(r3, r1, r0, r2, r6)
            android.view.View r0 = r7.LIZ
            android.view.ViewParent r1 = r0.getParent()
            java.lang.String r0 = "null cannot be cast to non-null type android.view.ViewGroup"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            android.view.View r0 = r7.LIZ
            android.view.ViewPropertyAnimator r3 = r0.animate()
            r4 = 1041865114(0x3e19999a, float:0.15)
            r2 = 1039516303(0x3df5c28f, float:0.12)
            r1 = 0
            r0 = 1065353216(0x3f800000, float:1.0)
            android.view.animation.Interpolator r4 = androidx.core.view.animation.PathInterpolatorCompat.create(r4, r2, r1, r0)
            java.lang.String r0 = "create(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            com.bytedance.android.xr.business.preview.VideoWindowPreviewConfig$VideoWindowPreviewRegion r0 = r7.LJIIJ
            int[] r5 = X.C1821870xOw.LIZ
            int r0 = r0.ordinal()
            r1 = r5[r0]
            if (r1 == r6) goto Lb9
            r0 = 2
            if (r1 == r0) goto Lc2
            r2 = 0
        L60:
            com.bytedance.android.xr.business.preview.VideoWindowPreviewConfig$VideoWindowPreviewRegion r0 = r7.LJIIJJI
            int r0 = r0.ordinal()
            r1 = r5[r0]
            r0 = 3
            if (r1 == r0) goto Lb0
            r0 = 4
            if (r1 != r0) goto L77
            double r1 = r7.LJIILJJIL()
            float r0 = (float) r1
            r3.y(r0)
        L76:
            r2 = 1
        L77:
            float r1 = r7.LJIIJJI()
            android.view.View r0 = r7.LIZ
            float r0 = r0.getScaleX()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L96
            if (r2 != 0) goto L9c
            if (r8 == 0) goto L8c
            r8.invoke()
        L8c:
            X.0xPL r1 = r7.LJIIL
            if (r1 == 0) goto L95
            android.view.View r0 = r7.LIZ
            r1.LJIILJJIL(r0)
        L95:
            return
        L96:
            r3.scaleX(r1)
            r3.scaleY(r1)
        L9c:
            r3.setInterpolator(r4)
            r0 = 200(0xc8, double:9.9E-322)
            r3.setDuration(r0)
            X.08G8 r0 = new X.08G8
            r0.<init>()
            r3.setUpdateListener(r0)
            r3.start()
            goto L8c
        Lb0:
            double r1 = r7.LJIIJ()
            float r0 = (float) r1
            r3.y(r0)
            goto L76
        Lb9:
            double r1 = r7.LJIIL()
            float r0 = (float) r1
            r3.x(r0)
            goto Lca
        Lc2:
            double r1 = r7.LJIILIIL()
            float r0 = (float) r1
            r3.x(r0)
        Lca:
            r2 = 1
            goto L60
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.view.FeedShareDetectListener.LJIIZILJ(kotlin.jvm.functions.Function0):void");
    }

    @Override // X.AbstractC1821840xOt, X.InterfaceC1823720xRv
    public final void LIZIZ(int i, int i2) {
        if (!this.LIZJ) {
            return;
        }
        InterfaceC1822120xPL interfaceC1822120xPL = this.LJIIL;
        if (interfaceC1822120xPL != null) {
            interfaceC1822120xPL.isAnimating();
        }
        LJIILL(VideoWindowPreviewConfig$GestureType.MOVE);
        super.LIZIZ(i, i2);
    }

    @Override // X.AbstractC1821840xOt, X.InterfaceC1823720xRv
    public final void LJI(int i, int i2) {
        if (!this.LIZJ) {
            return;
        }
        this.LJ = i;
        this.LJFF = i2;
        this.LJI = this.LIZ.getTranslationX();
        this.LJII = this.LIZ.getTranslationY();
        InterfaceC1822120xPL interfaceC1822120xPL = this.LJIIL;
        if (interfaceC1822120xPL != null) {
            interfaceC1822120xPL.LJIILIIL(this.LIZ);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FeedShareDetectListener(VideoWindowLayout host, List memberList, boolean z) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(memberList, "memberList");
        boolean z2 = !z;
        super(host, XrSceneEnum.INTERACT, z2, z2);
        this.LJIIIZ = memberList;
        VideoWindowPreviewConfig$VideoWindowPreviewRegion videoWindowPreviewConfig$VideoWindowPreviewRegion = VideoWindowPreviewConfig$VideoWindowPreviewRegion.REGION_FREE;
        this.LJIIJ = videoWindowPreviewConfig$VideoWindowPreviewRegion;
        this.LJIIJJI = videoWindowPreviewConfig$VideoWindowPreviewRegion;
    }
}
