package com.ss.android.ugc.aweme.sticker.ui;

import X.C0S4R;
import X.C0XNL;
import X.C733290Siq;
import X.C734710Sl8;
import X.C735520SmR;
import X.C736350Snm;
import X.C737430SpW;
import X.InterfaceC735000Slb;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import com.ss.android.ugc.tools.sticker.ui.StickerHelpBoxView;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public abstract class InteractStickerContentView extends FrameLayout implements InterfaceC735000Slb {
    public final C733290Siq a;
    public final C734710Sl8 b;
    public boolean c;
    public final Lazy d;
    public final Lazy e;
    public int f;

    @Override // X.InterfaceC735000Slb
    public final boolean LIZIZ() {
        return false;
    }

    public abstract View getCoreView();

    public final C733290Siq getConfig() {
        return this.a;
    }

    public final C734710Sl8 getCoordinateTransformer() {
        return this.b;
    }

    public final boolean getHasLayout() {
        return this.c;
    }

    @Override // X.InterfaceC735000Slb
    public final void LIZ() {
        getHelpBoxView().LJIILIIL();
    }

    @Override // X.InterfaceC735000Slb
    public final boolean LJ() {
        return getHelpBoxView().R;
    }

    @Override // X.InterfaceC735000Slb
    public final void LJI() {
        getHelpBoxView().LJIIL();
    }

    @Override // X.InterfaceC735000Slb
    public final void LJJIJLIJ() {
        getHelpBoxView().LJ();
    }

    private final StickerHelpBoxView getHelpBoxView() {
        return (StickerHelpBoxView) this.d.getValue();
    }

    @Override // X.InterfaceC735000Slb
    public final boolean LJFF() {
        return getHelpBoxView().LJIIIIZZ();
    }

    public float getCoreAlpha() {
        return getCoreView().getAlpha();
    }

    public float getCoreRotation() {
        return getCoreView().getRotation();
    }

    public float getCoreScale() {
        return getCoreView().getScaleX();
    }

    @Override // X.InterfaceC735000Slb
    public Pair<Float, Float> getHelpBoxBtnSize() {
        return getHelpBoxView().getHelpBoxBtnSize();
    }

    @Override // X.InterfaceC735000Slb
    public float getHelpBoxDefaultPadding() {
        return getHelpBoxView().getHelpBoxOutSideDefaultPadding();
    }

    @Override // X.InterfaceC735000Slb
    public RectF getHelpBoxRectF() {
        return getHelpBoxView().getHelpBoxRectF();
    }

    public final FrameLayout getStickerContentContainer() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FrameLayout) value;
    }

    public final void LJII() {
        Rect srcViewRect = getSrcViewRect();
        getHelpBoxView().LJIL(srcViewRect);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InteractStickerContentView redrawHelpBox: ");
        sb.append(srcViewRect);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
    }

    public final float getNormalizedHeight() {
        if (C0S4R.LIZ()) {
            return this.b.LJIILIIL(getCoreView().getHeight() * getCoreScale());
        }
        float height = getCoreView().getHeight() * getCoreScale();
        C736350Snm c736350Snm = C736350Snm.LIZ;
        StickerContainer stickerContainerLIZ = C735520SmR.LIZ(this);
        c736350Snm.getClass();
        return height / C736350Snm.LJII(stickerContainerLIZ);
    }

    public final float getNormalizedWidth() {
        if (C0S4R.LIZ()) {
            return this.b.LJIILL(getCoreView().getWidth() * getCoreScale());
        }
        float width = getCoreView().getWidth() * getCoreScale();
        C736350Snm c736350Snm = C736350Snm.LIZ;
        StickerContainer stickerContainerLIZ = C735520SmR.LIZ(this);
        c736350Snm.getClass();
        return width / C736350Snm.LJIIJJI(stickerContainerLIZ);
    }

    private final Rect getSrcViewRect() {
        Rect rect = new Rect();
        rect.left = (int) getCoreView().getX();
        rect.top = (int) getCoreView().getY();
        rect.right = ((int) getCoreView().getX()) + getCoreView().getWidth();
        rect.bottom = ((int) getCoreView().getY()) + getCoreView().getHeight();
        return rect;
    }

    public void LIZLLL() {
        if (this.c) {
            return;
        }
        this.c = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InteractStickerContentView layoutViewPosition: ");
        sb.append(this.a.LIZ);
        sb.append(", ");
        sb.append(this.a.LIZIZ);
        sb.append(", ");
        sb.append(this.a.LJIIIIZZ);
        sb.append(", ");
        sb.append(this.a.LJII);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        LJIIIIZZ(this.a.LIZ);
        LJIIIZ(this.a.LIZIZ);
        LJIIL(this.a.LJIIIIZZ);
        LJIIJJI(this.a.LJII);
    }

    public float getCenterX() {
        if (C0S4R.LIZ()) {
            return this.b.LJIILL(getCoreView().getX() + (getCoreView().getWidth() / 2));
        }
        float x = getCoreView().getX() + (getCoreView().getWidth() / 2);
        C736350Snm c736350Snm = C736350Snm.LIZ;
        StickerContainer stickerContainerLIZ = C735520SmR.LIZ(this);
        c736350Snm.getClass();
        return x / C736350Snm.LJIIJJI(stickerContainerLIZ);
    }

    public float getCenterY() {
        if (C0S4R.LIZ()) {
            return this.b.LJIILIIL(getCoreView().getY() + (getCoreView().getHeight() / 2));
        }
        if (C735520SmR.LIZ(this) == null && this.f != -1) {
            return (getCoreView().getY() + (getCoreView().getHeight() / 2)) / this.f;
        }
        C736350Snm c736350Snm = C736350Snm.LIZ;
        StickerContainer stickerContainerLIZ = C735520SmR.LIZ(this);
        c736350Snm.getClass();
        this.f = C736350Snm.LJII(stickerContainerLIZ);
        return (getCoreView().getY() + (getCoreView().getHeight() / 2)) / C736350Snm.LJII(C735520SmR.LIZ(this));
    }

    public final void setHasLayout(boolean z) {
        this.c = z;
    }

    @Override // X.InterfaceC735000Slb
    public void setGuideHelpBoxVisibility(boolean z) {
        getHelpBoxView().setGuideHelpBoxVisibility(z);
    }

    @Override // X.InterfaceC735000Slb
    public void setHelpBoxPadding(float f) {
        getHelpBoxView().setHelpBoxOutSidePadding(f);
    }

    @Override // X.InterfaceC735000Slb
    public final RectF LIZJ(float f) {
        return getHelpBoxView().LIZJ(f, new RectF(getSrcViewRect()), false);
    }

    public final void LJIIJJI(float f) {
        getCoreView().setRotation(f);
        getHelpBoxView().setRotate(f);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InteractStickerContentView updateRotation: ");
        sb.append(f);
        sb.append(", ");
        sb.append(getCoreView().getRotation());
        sb.append(", ");
        sb.append(getHelpBoxView().getRotate());
        C737430SpW.LIZ(StringBuilderCache.release(sb));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.ui.InteractStickerContentView", "com_ss_android_ugc_aweme_sticker_ui_InteractStickerContentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIIIIZZ(float f) {
        float fLJIIJJI;
        if (C0S4R.LIZ()) {
            fLJIIJJI = this.b.LJIIJJI(f);
        } else {
            C736350Snm c736350Snm = C736350Snm.LIZ;
            StickerContainer stickerContainerLIZ = C735520SmR.LIZ(this);
            c736350Snm.getClass();
            fLJIIJJI = C736350Snm.LJIIJJI(stickerContainerLIZ) * f;
        }
        getCoreView().setTranslationX(fLJIIJJI - (getCoreView().getWidth() / 2));
        LJII();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InteractStickerContentView updateCenterX: ");
        sb.append(f);
        sb.append(", ");
        sb.append(fLJIIJJI);
        sb.append(", ");
        sb.append(getCoreView().getWidth() / 2);
        sb.append(", ");
        sb.append(getCoreView().getTranslationX());
        C737430SpW.LIZ(StringBuilderCache.release(sb));
    }

    public final void LJIIIZ(float f) {
        float fLJII;
        if (C0S4R.LIZ()) {
            fLJII = this.b.LJIIIZ(f);
        } else {
            C736350Snm c736350Snm = C736350Snm.LIZ;
            StickerContainer stickerContainerLIZ = C735520SmR.LIZ(this);
            c736350Snm.getClass();
            fLJII = C736350Snm.LJII(stickerContainerLIZ) * f;
        }
        getCoreView().setTranslationY(fLJII - (getCoreView().getHeight() / 2));
        LJII();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InteractStickerContentView updateCenterY: ");
        sb.append(f);
        sb.append(", ");
        sb.append(fLJII);
        sb.append(", ");
        sb.append(getCoreView().getHeight() / 2);
        sb.append(", ");
        sb.append(getCoreView().getTranslationY());
        C737430SpW.LIZ(StringBuilderCache.release(sb));
    }

    public final void LJIIL(float f) {
        getCoreView().setScaleX(f);
        getCoreView().setScaleY(f);
        getHelpBoxView().setScale(f);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InteractStickerContentView updateScale: ");
        sb.append(f);
        sb.append(", ");
        sb.append(getCoreView().getScaleX());
        sb.append(", ");
        sb.append(getCoreView().getScaleY());
        C737430SpW.LIZ(StringBuilderCache.release(sb));
    }

    public final void LJIIJ(float f, float f2) {
        View coreView = getCoreView();
        coreView.setTranslationX(coreView.getTranslationX() + f);
        View coreView2 = getCoreView();
        coreView2.setTranslationY(coreView2.getTranslationY() + f2);
        LJII();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InteractStickerContentView onMove: ");
        sb.append(getCoreView().getTranslationX());
        sb.append(", ");
        sb.append(getCoreView().getTranslationY());
        C737430SpW.LIZ(StringBuilderCache.release(sb));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        LIZLLL();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractStickerContentView(Context context, AttributeSet attributeSet, int i, C733290Siq config, C734710Sl8 coordinateTransformer) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(coordinateTransformer, "coordinateTransformer");
        this.a = config;
        this.b = coordinateTransformer;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 321));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 322));
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0fd8, this);
        this.f = -1;
    }
}
