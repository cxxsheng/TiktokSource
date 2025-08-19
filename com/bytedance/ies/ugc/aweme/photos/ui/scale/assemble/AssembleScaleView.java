package com.bytedance.ies.ugc.aweme.photos.ui.scale.assemble;

import O.O;
import X.C0XNL;
import X.C1H11;
import X.C1H12;
import X.InterfaceC1658320t99;
import X.InterfaceC1664930tJo;
import X.InterfaceC1665970tLU;
import X.ViewOnTouchListenerC2355081H0t;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.ui.scale.photodraweeview.Attacher;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class AssembleScaleView extends SmartImageView implements C1H11 {
    public Attacher a;
    public final int b;
    public ViewOnTouchListenerC2355081H0t c;
    public InterfaceC1664930tJo d;
    public int e;
    public Function0<Boolean> f;
    public boolean g;
    public InterfaceC1658320t99 h;
    public InterfaceC1665970tLU i;
    public int j;
    public int k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Integer f7807m;
    public boolean n;
    public Float o;
    public String p;
    public C1H12 q;

    public final String getAttacherScene() {
        return this.p;
    }

    public final int getMAX_BITMAP_SIZE() {
        return this.b;
    }

    public final C1H12 getScrollStateChangeInterceptor() {
        return this.q;
    }

    @Override // X.C1H11
    public final void LJIIIZ() {
        InterfaceC1665970tLU interfaceC1665970tLU = this.i;
        if (interfaceC1665970tLU != null) {
            interfaceC1665970tLU.onTap();
        }
    }

    @Override // X.C1H11
    public final void LJIIJJI() {
        InterfaceC1665970tLU interfaceC1665970tLU = this.i;
        if (interfaceC1665970tLU != null) {
            interfaceC1665970tLU.onTap();
        }
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    private final boolean getMEnableDraweeMatrix() {
        if (this.g && this.f.invoke().booleanValue() && this.i != null) {
            return true;
        }
        return false;
    }

    public final boolean LJIILIIL() {
        ViewOnTouchListenerC2355081H0t viewOnTouchListenerC2355081H0t;
        Attacher attacher = this.a;
        if ((attacher == null || !attacher.LJIILIIL()) && ((viewOnTouchListenerC2355081H0t = this.c) == null || !viewOnTouchListenerC2355081H0t.LJ())) {
            return false;
        }
        return true;
    }

    public final float getScale() {
        Attacher attacher = this.a;
        if (attacher != null) {
            Locale locale = Locale.ENGLISH;
            Intrinsics.checkNotNull(attacher);
            String str = String.format(locale, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(attacher.LJIIIZ())}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return Float.parseFloat(str);
        }
        ViewOnTouchListenerC2355081H0t viewOnTouchListenerC2355081H0t = this.c;
        if (viewOnTouchListenerC2355081H0t != null) {
            Locale locale2 = Locale.ENGLISH;
            Intrinsics.checkNotNull(viewOnTouchListenerC2355081H0t);
            String str2 = String.format(locale2, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(viewOnTouchListenerC2355081H0t.LIZLLL())}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return Float.parseFloat(str2);
        }
        return 1.0f;
    }

    public final void setAllowParentInterceptTouchEventReachVerticalEdge(boolean z) {
        this.n = z;
    }

    public final void setAttacherScene(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.p = str;
    }

    public final void setEnableBlock(Function0<Boolean> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.f = block;
    }

    public final void setImageScrollSpeed(float f) {
        Attacher attacher = this.a;
        if (attacher != null) {
            attacher.v = f;
        }
    }

    public final void setScaleMaxResetGesturePosition(boolean z) {
        Attacher attacher = this.a;
        if (attacher != null) {
            attacher.u = z;
        }
    }

    public final void setTouchEventInterceptor(InterfaceC1658320t99 interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.h = interceptor;
    }

    public final void setMaxScale(float f) {
        Attacher attacher = this.a;
        if (attacher != null) {
            attacher.f7809t = Float.valueOf(f).floatValue();
        }
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        Attacher attacher = this.a;
        if (attacher != null) {
            attacher.r = onLongClickListener;
        }
        ViewOnTouchListenerC2355081H0t viewOnTouchListenerC2355081H0t = this.c;
        if (viewOnTouchListenerC2355081H0t != null) {
            viewOnTouchListenerC2355081H0t.q = onLongClickListener;
        }
    }

    public final void setRealContainer(InterfaceC1664930tJo interfaceC1664930tJo) {
        this.d = interfaceC1664930tJo;
        Attacher attacher = this.a;
        if (attacher != null) {
            attacher.w = interfaceC1664930tJo;
        }
        ViewOnTouchListenerC2355081H0t viewOnTouchListenerC2355081H0t = this.c;
        if (viewOnTouchListenerC2355081H0t != null) {
            viewOnTouchListenerC2355081H0t.y = interfaceC1664930tJo;
        }
    }

    public final void setScrollStateChangeInterceptor(C1H12 c1h12) {
        this.q = c1h12;
        Attacher attacher = this.a;
        if (attacher != null) {
            attacher.a = c1h12;
        }
        ViewOnTouchListenerC2355081H0t viewOnTouchListenerC2355081H0t = this.c;
        if (viewOnTouchListenerC2355081H0t != null) {
            viewOnTouchListenerC2355081H0t.h = c1h12;
        }
    }

    public final void setOnScaleChangeListener(InterfaceC1665970tLU listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.i = listener;
        Attacher attacher = this.a;
        if (attacher != null) {
            attacher.s = listener;
        }
        ViewOnTouchListenerC2355081H0t viewOnTouchListenerC2355081H0t = this.c;
        if (viewOnTouchListenerC2355081H0t != null) {
            viewOnTouchListenerC2355081H0t.r = listener;
        }
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        ViewOnTouchListenerC2355081H0t viewOnTouchListenerC2355081H0t = this.c;
        if (viewOnTouchListenerC2355081H0t != null) {
            if (type != viewOnTouchListenerC2355081H0t.v) {
                viewOnTouchListenerC2355081H0t.v = type;
                viewOnTouchListenerC2355081H0t.LJI();
                return;
            }
            return;
        }
        super.setScaleType(type);
    }

    public final void LJIIL(boolean z) {
        DraweeView<GenericDraweeHierarchy> draweeViewLJ;
        if (getMEnableDraweeMatrix()) {
            Attacher attacher = this.a;
            if (attacher != null && (draweeViewLJ = attacher.LJ()) != null) {
                attacher.LJIILL(1.0f, draweeViewLJ.getRight() / 2, draweeViewLJ.getBottom() / 2, z);
            }
            ViewOnTouchListenerC2355081H0t viewOnTouchListenerC2355081H0t = this.c;
            if (viewOnTouchListenerC2355081H0t != null) {
                viewOnTouchListenerC2355081H0t.LJFF(1.0f, viewOnTouchListenerC2355081H0t.g.getRight() / 2, viewOnTouchListenerC2355081H0t.g.getBottom() / 2, z);
            }
        }
    }

    @Override // com.bytedance.lighten.loader.SmartImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.ph.ui.sca16.ass18.ass32", "com_bytedance_ies_ugc_aweme_photos_ui_scale_assemble_AssembleScaleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        Matrix matrix;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        try {
            if (getMEnableDraweeMatrix() && this.e == 1) {
                int iSave = canvas.save();
                Attacher attacher = this.a;
                if (attacher != null) {
                    matrix = attacher.f7808m;
                } else {
                    matrix = null;
                }
                canvas.concat(matrix);
                super.onDraw(canvas);
                canvas.restoreToCount(iSave);
                return;
            }
            super.onDraw(canvas);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.ph.ui.sca16.ass18.ass32", "odra", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(O.C("AssembleScaleView onDraw error,message:", th.getMessage()));
        }
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        if (drawable == null) {
            this.g = false;
            return;
        }
        BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
        if (bitmapDrawable.getBitmap() == null) {
            this.g = false;
            return;
        }
        if (bitmapDrawable.getBitmap().getByteCount() > this.b) {
            bitmapDrawable.getBitmap().setConfig(Bitmap.Config.RGB_565);
        }
        this.g = true;
        this.e = 2;
        this.a = null;
        ViewOnTouchListenerC2355081H0t viewOnTouchListenerC2355081H0t = new ViewOnTouchListenerC2355081H0t(this);
        viewOnTouchListenerC2355081H0t.p = this;
        this.c = viewOnTouchListenerC2355081H0t;
        viewOnTouchListenerC2355081H0t.r = this.i;
        viewOnTouchListenerC2355081H0t.y = this.d;
        super.setScaleType(ImageView.ScaleType.MATRIX);
        ViewOnTouchListenerC2355081H0t viewOnTouchListenerC2355081H0t2 = this.c;
        if (viewOnTouchListenerC2355081H0t2 != null) {
            viewOnTouchListenerC2355081H0t2.LJI();
        }
        ViewOnTouchListenerC2355081H0t viewOnTouchListenerC2355081H0t3 = this.c;
        if (viewOnTouchListenerC2355081H0t3 != null) {
            viewOnTouchListenerC2355081H0t3.w = this.p;
        }
    }

    public final void LJIIZILJ(ImageInfo imageInfo) {
        int height;
        int width;
        if (imageInfo != null) {
            if (imageInfo.getWidth() > 0 && imageInfo.getHeight() > 0) {
                this.g = true;
                this.e = 1;
                Attacher attacher = this.a;
                if (attacher == null) {
                    Attacher attacher2 = new Attacher(this);
                    attacher2.q = this;
                    attacher2.s = this.i;
                    attacher2.w = this.d;
                    this.a = attacher2;
                    int width2 = imageInfo.getWidth();
                    int height2 = imageInfo.getHeight();
                    attacher2.o = width2;
                    attacher2.n = height2;
                    attacher2.f7808m.reset();
                    RectF rectFLIZJ = attacher2.LIZJ(attacher2.f7808m);
                    if (rectFLIZJ != null) {
                        float fHeight = rectFLIZJ.height();
                        float fWidth = rectFLIZJ.width();
                        DraweeView<GenericDraweeHierarchy> draweeViewLJ = attacher2.LJ();
                        if (draweeViewLJ != null) {
                            height = (draweeViewLJ.getHeight() - draweeViewLJ.getPaddingTop()) - draweeViewLJ.getPaddingBottom();
                        } else {
                            height = 0;
                        }
                        int i = (fHeight > height ? 1 : (fHeight == height ? 0 : -1));
                        DraweeView<GenericDraweeHierarchy> draweeViewLJ2 = attacher2.LJ();
                        if (draweeViewLJ2 != null) {
                            width = (draweeViewLJ2.getWidth() - draweeViewLJ2.getPaddingLeft()) - draweeViewLJ2.getPaddingRight();
                        } else {
                            width = 0;
                        }
                        float f = width;
                        if (fWidth <= f) {
                            attacher2.l = 2;
                        } else if (rectFLIZJ.left > 0.0f) {
                            attacher2.l = 0;
                        } else if (rectFLIZJ.right < f) {
                            attacher2.l = 1;
                        } else {
                            attacher2.l = -1;
                        }
                        attacher2.f7808m.postTranslate(0.0f, 0.0f);
                        DraweeView<GenericDraweeHierarchy> draweeViewLJ3 = attacher2.LJ();
                        if (draweeViewLJ3 != null) {
                            draweeViewLJ3.invalidate();
                        }
                    }
                } else {
                    int width3 = imageInfo.getWidth();
                    int height3 = imageInfo.getHeight();
                    attacher.o = width3;
                    attacher.n = height3;
                    if (width3 != -1 || height3 != -1) {
                        attacher.f7808m.reset();
                        attacher.LIZIZ();
                        DraweeView<GenericDraweeHierarchy> draweeViewLJ4 = attacher.LJ();
                        if (draweeViewLJ4 != null) {
                            draweeViewLJ4.invalidate();
                        }
                    }
                }
                this.c = null;
                return;
            }
            return;
        }
        this.g = false;
    }

    @Override // X.C1H11
    public final void LJII(float f, MotionEvent motionEvent) {
        InterfaceC1665970tLU interfaceC1665970tLU = this.i;
        if (interfaceC1665970tLU != null) {
            interfaceC1665970tLU.LJII(f, motionEvent);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AssembleScaleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJI(android.view.MotionEvent r13, android.view.View r14) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.photos.ui.scale.assemble.AssembleScaleView.LJI(android.view.MotionEvent, android.view.View):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AssembleScaleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Attacher attacher = new Attacher(this);
        attacher.q = this;
        this.a = attacher;
        this.b = 104857600;
        this.e = 1;
        this.f = AFLambdaS348S0000000_50.get$arr$(262);
        this.p = "";
    }

    @Override // android.widget.ImageView
    public final boolean setFrame(int i, int i2, int i3, int i4) {
        ViewOnTouchListenerC2355081H0t viewOnTouchListenerC2355081H0t;
        boolean frame = super.setFrame(i, i2, i3, i4);
        if (frame && (viewOnTouchListenerC2355081H0t = this.c) != null) {
            viewOnTouchListenerC2355081H0t.LJI();
        }
        return frame;
    }

    public final void LJIILLIIL(float f, float f2, float f3, boolean z) {
        if (getMEnableDraweeMatrix()) {
            Attacher attacher = this.a;
            if (attacher != null) {
                attacher.LJIILL(f, f2, f3, true);
            }
            ViewOnTouchListenerC2355081H0t viewOnTouchListenerC2355081H0t = this.c;
            if (viewOnTouchListenerC2355081H0t != null) {
                viewOnTouchListenerC2355081H0t.LJFF(f, f2, f3, true);
            }
            if (z) {
                this.o = Float.valueOf(f);
            }
        }
    }
}
