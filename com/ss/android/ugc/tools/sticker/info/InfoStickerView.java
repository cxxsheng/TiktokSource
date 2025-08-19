package com.ss.android.ugc.tools.sticker.info;

import X.C0S4R;
import X.C0XNL;
import X.C733290Siq;
import X.C735010Slc;
import X.C736350Snm;
import X.C737430SpW;
import X.InterfaceC734980SlZ;
import X.InterfaceC735000Slb;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.ui.StickerHelpBoxView;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class InfoStickerView extends FrameLayout implements InterfaceC735000Slb {
    public final C733290Siq a;
    public final BaseSticker b;
    public final int c;
    public final String d;
    public final InterfaceC734980SlZ e;
    public boolean f;
    public final Lazy g;
    public float h;
    public float i;
    public float j;
    public float k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public float f14092m;
    public float n;

    public final C733290Siq getConfig() {
        return this.a;
    }

    public float getCoreRotation() {
        return this.j;
    }

    public final InterfaceC734980SlZ getEditor() {
        return this.e;
    }

    public float getInnerAlpha() {
        return this.n;
    }

    public float getInnerCenterX() {
        return this.h;
    }

    public float getInnerCenterY() {
        return this.i;
    }

    public float getInnerHeight() {
        return this.f14092m;
    }

    public final float getInnerRotation() {
        return this.j;
    }

    public float getInnerScale() {
        return this.k;
    }

    public float getInnerWidth() {
        return this.l;
    }

    public final BaseSticker getSticker() {
        return this.b;
    }

    public final int getStickerIndex() {
        return this.c;
    }

    public final String getStickerUuid() {
        return this.d;
    }

    public float getCenterX() {
        return getInnerCenterX();
    }

    public float getCenterY() {
        return getInnerCenterY();
    }

    public float getCoreAlpha() {
        return getInnerAlpha();
    }

    public float getCoreScale() {
        return getInnerScale();
    }

    @Override // X.InterfaceC735000Slb
    public final boolean LJ() {
        if (C0S4R.LIZ()) {
            return false;
        }
        return getHelpBoxView().R;
    }

    @Override // X.InterfaceC735000Slb
    public final void LJI() {
        if (!C0S4R.LIZ()) {
            getHelpBoxView().LJIIL();
        }
    }

    @Override // X.InterfaceC735000Slb
    public final void LJJIJLIJ() {
        if (!C0S4R.LIZ()) {
            getHelpBoxView().LJ();
        }
    }

    @Override // X.InterfaceC735000Slb
    public Pair<Float, Float> getHelpBoxBtnSize() {
        return getHelpBoxView().getHelpBoxBtnSize();
    }

    @Override // X.InterfaceC735000Slb
    public float getHelpBoxDefaultPadding() {
        return getHelpBoxView().getHelpBoxOutSideDefaultPadding();
    }

    public RectF getHelpBoxRectF() {
        return getHelpBoxView().getHelpBoxRectF();
    }

    public StickerHelpBoxView getHelpBoxView() {
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (StickerHelpBoxView) value;
    }

    @Override // X.InterfaceC735000Slb
    public final void LIZ() {
        if (!C0S4R.LIZ() && this.a.LJJI) {
            getHelpBoxView().LJIILIIL();
        }
    }

    @Override // X.InterfaceC735000Slb
    public final boolean LJFF() {
        if (C0S4R.LIZ()) {
            return false;
        }
        return getHelpBoxView().LJIIIIZZ();
    }

    public void LJII() {
        if (C0S4R.LIZ()) {
            return;
        }
        getHelpBoxView().LJIL(getSrcViewRect());
    }

    public final float getNormalizedHeight() {
        return this.e.LJI().invoke(this.b, Integer.valueOf(this.c), this.d, this.b.j).height();
    }

    public final float getNormalizedWidth() {
        return this.e.LJI().invoke(this.b, Integer.valueOf(this.c), this.d, this.b.j).width();
    }

    private final Rect getSrcViewRect() {
        ViewGroup viewGroup;
        ViewParent parent = getParent();
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        } else {
            viewGroup = null;
        }
        C736350Snm.LIZ.getClass();
        int iLJ = C736350Snm.LJ(viewGroup);
        int iLIZJ = C736350Snm.LIZJ(viewGroup);
        int iLJIILIIL = C736350Snm.LJIILIIL(viewGroup);
        float f = iLJ;
        float fLJIIJJI = (C736350Snm.LJIIJJI(viewGroup) - f) / 2;
        Rect rect = new Rect();
        rect.left = (int) (((getInnerCenterX() - (getInnerWidth() * 0.5f)) * f) + fLJIIJJI);
        float f2 = iLIZJ;
        float f3 = iLJIILIIL;
        rect.top = (int) (((getInnerCenterY() - (getInnerHeight() * 0.5f)) * f2) + f3);
        rect.right = (int) (((getInnerCenterX() + (getInnerWidth() * 0.5f)) * f) + fLJIIJJI);
        rect.bottom = (int) (((getInnerCenterY() + (getInnerHeight() * 0.5f)) * f2) + f3);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[InfoStickerView:redrawHelpBox] ");
        sb.append(rect);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        return rect;
    }

    @Override // X.InterfaceC735000Slb
    public final boolean LIZIZ() {
        if (C0S4R.LIZ()) {
            return false;
        }
        StickerHelpBoxView helpBoxView = getHelpBoxView();
        if (helpBoxView.getHelpBoxRectF().width() > helpBoxView.getHelpBoxBtnSize().getFirst().floatValue() && helpBoxView.getHelpBoxRectF().height() > helpBoxView.getHelpBoxBtnSize().getSecond().floatValue()) {
            return false;
        }
        return true;
    }

    public void setInnerAlpha(float f) {
        this.n = f;
    }

    public void setInnerCenterX(float f) {
        this.h = f;
    }

    public void setInnerCenterY(float f) {
        this.i = f;
    }

    public void setInnerHeight(float f) {
        this.f14092m = f;
    }

    public final void setInnerRotation(float f) {
        this.j = f;
    }

    public void setInnerScale(float f) {
        this.k = f;
    }

    public void setInnerWidth(float f) {
        this.l = f;
    }

    @Override // X.InterfaceC735000Slb
    public void setGuideHelpBoxVisibility(boolean z) {
        if (!C0S4R.LIZ()) {
            getHelpBoxView().setGuideHelpBoxVisibility(z);
        }
    }

    @Override // X.InterfaceC735000Slb
    public void setHelpBoxPadding(float f) {
        if (!C0S4R.LIZ()) {
            getHelpBoxView().setHelpBoxOutSidePadding(f);
        }
    }

    @Override // X.InterfaceC735000Slb
    public final RectF LIZJ(float f) {
        return getHelpBoxView().LIZJ(f, new RectF(getSrcViewRect()), false);
    }

    public void LJIIIZ(float f) {
        setInnerCenterX(f);
        LJII();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[InfoStickerView:updateCenterX] ");
        sb.append(f);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
    }

    public void LJIIJ(float f) {
        setInnerCenterY(f);
        LJII();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[InfoStickerView:updateCenterY] ");
        sb.append(f);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
    }

    public final void LJIIL(float f) {
        setInnerScale(getInnerScale() * f);
        if (!C0S4R.LIZ()) {
            LJII();
            getHelpBoxView().setScale(getInnerScale());
            getHelpBoxView().F = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[InfoStickerView:updateScale] ");
        sb.append(f);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.t.st.inf7.InfoStickerView", "com_ss_android_ugc_tools_sticker_info_InfoStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setInitScale(float f) {
        setInnerScale(getInnerScale() * f);
        if (!C0S4R.LIZ()) {
            LJII();
            getHelpBoxView().setScale(getInnerScale());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[InfoStickerView:setInitScale] ");
        sb.append(f);
        sb.append(' ');
        C737430SpW.LIZ(StringBuilderCache.release(sb));
    }

    public final void LJIIIIZZ(float f, float f2) {
        float coreScale;
        float fFloatValue;
        if (getCoreScale() == 0.0f) {
            coreScale = 1.0f;
        } else {
            coreScale = getCoreScale();
        }
        setInnerWidth(f / coreScale);
        setInnerHeight(f2 / coreScale);
        Float fValueOf = Float.valueOf(this.a.LJIIJ);
        if (fValueOf.floatValue() > 0.0f) {
            fFloatValue = fValueOf.floatValue();
        } else {
            fFloatValue = 0.4f;
        }
        C735010Slc.LIZ(this, fFloatValue);
        LJII();
    }

    public void LJIIJJI(float f, float f2) {
        setInnerCenterX(getInnerCenterX() + f);
        setInnerCenterY(getInnerCenterY() + f2);
        if (!C0S4R.LIZ()) {
            LJII();
            if (Math.abs(f) > 0.005f || Math.abs(f2) > 0.005f) {
                getHelpBoxView().F = false;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[InfoStickerView:updatePosition] ");
        sb.append(f);
        sb.append(", ");
        sb.append(f2);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
    }

    public final void LIZLLL(float f, float f2, float f3, float f4) {
        setInnerCenterX(getInnerCenterX() + f);
        setInnerCenterY(getInnerCenterY() + f2);
        this.j += f3;
        setInnerScale(getInnerScale() * f4);
        if (!C0S4R.LIZ()) {
            getHelpBoxView().setRotate(getCoreRotation());
            getHelpBoxView().setScale(getInnerScale());
            getHelpBoxView().F = false;
            LJII();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!C0S4R.LIZ() && this.f) {
            this.f = false;
            LJII();
            getHelpBoxView().setScale(getCoreScale());
            getHelpBoxView().setRotate(getCoreRotation());
        }
    }

    public /* synthetic */ InfoStickerView(Context context, C733290Siq c733290Siq, BaseSticker baseSticker, int i, String str, InterfaceC734980SlZ interfaceC734980SlZ) {
        this(context, null, 0, c733290Siq, baseSticker, i, str, interfaceC734980SlZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfoStickerView(Context context, AttributeSet attributeSet, int i, C733290Siq config, BaseSticker sticker, int i2, String stickerUuid, InterfaceC734980SlZ editor) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(stickerUuid, "stickerUuid");
        Intrinsics.checkNotNullParameter(editor, "editor");
        this.a = config;
        this.b = sticker;
        this.c = i2;
        this.d = stickerUuid;
        this.e = editor;
        this.f = true;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1329));
        this.h = config.LIZ;
        this.i = config.LIZIZ;
        this.j = config.LJII;
        this.k = config.LJIIIIZZ;
        this.l = 1.0f;
        this.f14092m = 1.0f;
        this.n = config.LJIIJJI;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0fd7, this);
    }
}
