package com.ss.android.ugc.aweme.search.vision.widget.blur;

import X.C0XNL;
import X.C1EU1;
import X.C1EU2;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RSRuntimeException;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes46.dex */
public class RealtimeBlurView extends View {
    public static int p;
    public static int q;
    public static final StopException r = new StopException();
    public float a;
    public int b;
    public float c;
    public final C1EU2 d;
    public boolean e;
    public Bitmap f;
    public Bitmap g;
    public Canvas h;
    public boolean i;
    public final Paint j;
    public final Rect k;
    public final Rect l;

    /* renamed from: m, reason: collision with root package name */
    public View f12194m;
    public boolean n;
    public final C1EU1 o;

    public static class StopException extends RuntimeException {
        public StopException() {
        }
    }

    public final void LIZ() {
        Bitmap bitmap = this.f;
        if (bitmap != null) {
            bitmap.recycle();
            this.f = null;
        }
        Bitmap bitmap2 = this.g;
        if (bitmap2 != null) {
            bitmap2.recycle();
            this.g = null;
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        View view = this.f12194m;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(view.getViewTreeObserver(), this.o);
        }
        LIZ();
        this.d.release();
        super.onDetachedFromWindow();
    }

    public View getActivityDecorView() {
        Context context = getContext();
        int i = 0;
        while (context != null && !(context instanceof Activity) && (context instanceof ContextWrapper)) {
            context = ((ContextWrapper) context).getBaseContext();
            i++;
            if (i >= 4) {
                break;
            }
        }
        if (context instanceof Activity) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((Activity) context).getWindow());
        }
        return null;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        View activityDecorView = getActivityDecorView();
        this.f12194m = activityDecorView;
        boolean z = false;
        if (activityDecorView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(activityDecorView.getViewTreeObserver(), this.o);
            if (this.f12194m.getRootView() != getRootView()) {
                z = true;
            }
            this.n = z;
            if (z) {
                this.f12194m.postInvalidate();
                return;
            }
            return;
        }
        this.n = false;
    }

    public C1EU2 getBlurImpl() {
        if (q == 0) {
            try {
                C1EU2 c1eu2 = new C1EU2() { // from class: X.1EjW
                    public static Boolean LJ;
                    public RenderScript LIZ;
                    public ScriptIntrinsicBlur LIZIZ;
                    public Allocation LIZJ;
                    public Allocation LIZLLL;

                    @Override // X.C1EU2
                    public final void release() {
                        Allocation allocation = this.LIZJ;
                        if (allocation != null) {
                            allocation.destroy();
                            this.LIZJ = null;
                        }
                        Allocation allocation2 = this.LIZLLL;
                        if (allocation2 != null) {
                            allocation2.destroy();
                            this.LIZLLL = null;
                        }
                        ScriptIntrinsicBlur scriptIntrinsicBlur = this.LIZIZ;
                        if (scriptIntrinsicBlur != null) {
                            scriptIntrinsicBlur.destroy();
                            this.LIZIZ = null;
                        }
                        RenderScript renderScript = this.LIZ;
                        if (renderScript != null) {
                            renderScript.destroy();
                            this.LIZ = null;
                        }
                    }

                    @Override // X.C1EU2
                    public final void LIZIZ(Bitmap bitmap, Bitmap bitmap2) {
                        this.LIZJ.copyFrom(bitmap);
                        this.LIZIZ.setInput(this.LIZJ);
                        this.LIZIZ.forEach(this.LIZLLL);
                        this.LIZLLL.copyTo(bitmap2);
                    }

                    @Override // X.C1EU2
                    public final boolean LIZ(Context context, Bitmap bitmap, float f) {
                        boolean z;
                        if (this.LIZ == null) {
                            try {
                                RenderScript renderScriptCreate = RenderScript.create(context);
                                this.LIZ = renderScriptCreate;
                                this.LIZIZ = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
                            } catch (RSRuntimeException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.w.blu2.and5", "pre2", "android/renderscript/RSRuntimeException", ProfileManager.VERSION);
                                if (LJ == null && context != null) {
                                    if ((context.getApplicationInfo().flags & 2) != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    LJ = Boolean.valueOf(z);
                                }
                                if (LJ == Boolean.TRUE) {
                                    throw e;
                                }
                                release();
                                return false;
                            }
                        }
                        this.LIZIZ.setRadius(f);
                        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(this.LIZ, bitmap, Allocation.MipmapControl.MIPMAP_NONE, 1);
                        this.LIZJ = allocationCreateFromBitmap;
                        this.LIZLLL = Allocation.createTyped(this.LIZ, allocationCreateFromBitmap.getType());
                        return true;
                    }
                };
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(4, 4, Bitmap.Config.ARGB_8888);
                c1eu2.LIZ(getContext(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, 4.0f);
                c1eu2.release();
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                q = 3;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.vis.w.blu2.rea8", "gbluimp", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        if (q == 0) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(getClass().getClassLoader(), "androidx.renderscript.RenderScript");
                C1EU2 c1eu22 = new C1EU2() { // from class: X.1EjX
                    public static Boolean LJ;
                    public RenderScript LIZ;
                    public ScriptIntrinsicBlur LIZIZ;
                    public Allocation LIZJ;
                    public Allocation LIZLLL;

                    @Override // X.C1EU2
                    public final void release() {
                        Allocation allocation = this.LIZJ;
                        if (allocation != null) {
                            allocation.destroy();
                            this.LIZJ = null;
                        }
                        Allocation allocation2 = this.LIZLLL;
                        if (allocation2 != null) {
                            allocation2.destroy();
                            this.LIZLLL = null;
                        }
                        ScriptIntrinsicBlur scriptIntrinsicBlur = this.LIZIZ;
                        if (scriptIntrinsicBlur != null) {
                            scriptIntrinsicBlur.destroy();
                            this.LIZIZ = null;
                        }
                        RenderScript renderScript = this.LIZ;
                        if (renderScript != null) {
                            renderScript.destroy();
                            this.LIZ = null;
                        }
                    }

                    @Override // X.C1EU2
                    public final void LIZIZ(Bitmap bitmap, Bitmap bitmap2) {
                        this.LIZJ.copyFrom(bitmap);
                        this.LIZIZ.setInput(this.LIZJ);
                        this.LIZIZ.forEach(this.LIZLLL);
                        this.LIZLLL.copyTo(bitmap2);
                    }

                    @Override // X.C1EU2
                    public final boolean LIZ(Context context, Bitmap bitmap, float f) {
                        boolean z;
                        if (this.LIZ == null) {
                            try {
                                RenderScript renderScriptCreate = RenderScript.create(context);
                                this.LIZ = renderScriptCreate;
                                this.LIZIZ = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
                            } catch (RSRuntimeException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.w.blu2.and7", "pre2", "android/renderscript/RSRuntimeException", ProfileManager.VERSION);
                                if (LJ == null && context != null) {
                                    if ((context.getApplicationInfo().flags & 2) != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    LJ = Boolean.valueOf(z);
                                }
                                if (LJ == Boolean.TRUE) {
                                    throw e;
                                }
                                release();
                                return false;
                            }
                        }
                        this.LIZIZ.setRadius(f);
                        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(this.LIZ, bitmap, Allocation.MipmapControl.MIPMAP_NONE, 1);
                        this.LIZJ = allocationCreateFromBitmap;
                        this.LIZLLL = Allocation.createTyped(this.LIZ, allocationCreateFromBitmap.getType());
                        return true;
                    }
                };
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(4, 4, Bitmap.Config.ARGB_8888);
                c1eu22.LIZ(getContext(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, 4.0f);
                c1eu22.release();
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2.recycle();
                q = 1;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sea.vis.w.blu2.rea8", "gbluimp", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        if (q == 0) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(getClass().getClassLoader(), "android.support.v8.renderscript.RenderScript");
                C1EU2 c1eu23 = new C1EU2() { // from class: X.1EjY
                    public static Boolean LJ;
                    public RenderScript LIZ;
                    public ScriptIntrinsicBlur LIZIZ;
                    public Allocation LIZJ;
                    public Allocation LIZLLL;

                    @Override // X.C1EU2
                    public final void release() {
                        Allocation allocation = this.LIZJ;
                        if (allocation != null) {
                            allocation.destroy();
                            this.LIZJ = null;
                        }
                        Allocation allocation2 = this.LIZLLL;
                        if (allocation2 != null) {
                            allocation2.destroy();
                            this.LIZLLL = null;
                        }
                        ScriptIntrinsicBlur scriptIntrinsicBlur = this.LIZIZ;
                        if (scriptIntrinsicBlur != null) {
                            scriptIntrinsicBlur.destroy();
                            this.LIZIZ = null;
                        }
                        RenderScript renderScript = this.LIZ;
                        if (renderScript != null) {
                            renderScript.destroy();
                            this.LIZ = null;
                        }
                    }

                    @Override // X.C1EU2
                    public final void LIZIZ(Bitmap bitmap, Bitmap bitmap2) {
                        this.LIZJ.copyFrom(bitmap);
                        this.LIZIZ.setInput(this.LIZJ);
                        this.LIZIZ.forEach(this.LIZLLL);
                        this.LIZLLL.copyTo(bitmap2);
                    }

                    @Override // X.C1EU2
                    public final boolean LIZ(Context context, Bitmap bitmap, float f) {
                        boolean z;
                        if (this.LIZ == null) {
                            try {
                                RenderScript renderScriptCreate = RenderScript.create(context);
                                this.LIZ = renderScriptCreate;
                                this.LIZIZ = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
                            } catch (RSRuntimeException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.w.blu2.sup9", "pre2", "android/renderscript/RSRuntimeException", ProfileManager.VERSION);
                                if (LJ == null && context != null) {
                                    if ((context.getApplicationInfo().flags & 2) != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    LJ = Boolean.valueOf(z);
                                }
                                if (LJ == Boolean.TRUE) {
                                    throw e;
                                }
                                release();
                                return false;
                            }
                        }
                        this.LIZIZ.setRadius(f);
                        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(this.LIZ, bitmap, Allocation.MipmapControl.MIPMAP_NONE, 1);
                        this.LIZJ = allocationCreateFromBitmap;
                        this.LIZLLL = Allocation.createTyped(this.LIZ, allocationCreateFromBitmap.getType());
                        return true;
                    }
                };
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(4, 4, Bitmap.Config.ARGB_8888);
                c1eu23.LIZ(getContext(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap3, 4.0f);
                c1eu23.release();
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap3.recycle();
                q = 2;
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.sea.vis.w.blu2.rea8", "gbluimp", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        if (q == 0) {
            q = -1;
        }
        int i = q;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return new C1EU2() { // from class: X.1EU3
                        @Override // X.C1EU2
                        public final boolean LIZ(Context context, Bitmap bitmap, float f) {
                            return false;
                        }

                        @Override // X.C1EU2
                        public final void LIZIZ(Bitmap bitmap, Bitmap bitmap2) {
                        }

                        @Override // X.C1EU2
                        public final void release() {
                        }
                    };
                }
                return new C1EU2() { // from class: X.1EjW
                    public static Boolean LJ;
                    public RenderScript LIZ;
                    public ScriptIntrinsicBlur LIZIZ;
                    public Allocation LIZJ;
                    public Allocation LIZLLL;

                    @Override // X.C1EU2
                    public final void release() {
                        Allocation allocation = this.LIZJ;
                        if (allocation != null) {
                            allocation.destroy();
                            this.LIZJ = null;
                        }
                        Allocation allocation2 = this.LIZLLL;
                        if (allocation2 != null) {
                            allocation2.destroy();
                            this.LIZLLL = null;
                        }
                        ScriptIntrinsicBlur scriptIntrinsicBlur = this.LIZIZ;
                        if (scriptIntrinsicBlur != null) {
                            scriptIntrinsicBlur.destroy();
                            this.LIZIZ = null;
                        }
                        RenderScript renderScript = this.LIZ;
                        if (renderScript != null) {
                            renderScript.destroy();
                            this.LIZ = null;
                        }
                    }

                    @Override // X.C1EU2
                    public final void LIZIZ(Bitmap bitmap, Bitmap bitmap2) {
                        this.LIZJ.copyFrom(bitmap);
                        this.LIZIZ.setInput(this.LIZJ);
                        this.LIZIZ.forEach(this.LIZLLL);
                        this.LIZLLL.copyTo(bitmap2);
                    }

                    @Override // X.C1EU2
                    public final boolean LIZ(Context context, Bitmap bitmap, float f) {
                        boolean z;
                        if (this.LIZ == null) {
                            try {
                                RenderScript renderScriptCreate = RenderScript.create(context);
                                this.LIZ = renderScriptCreate;
                                this.LIZIZ = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
                            } catch (RSRuntimeException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.w.blu2.and5", "pre2", "android/renderscript/RSRuntimeException", ProfileManager.VERSION);
                                if (LJ == null && context != null) {
                                    if ((context.getApplicationInfo().flags & 2) != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    LJ = Boolean.valueOf(z);
                                }
                                if (LJ == Boolean.TRUE) {
                                    throw e;
                                }
                                release();
                                return false;
                            }
                        }
                        this.LIZIZ.setRadius(f);
                        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(this.LIZ, bitmap, Allocation.MipmapControl.MIPMAP_NONE, 1);
                        this.LIZJ = allocationCreateFromBitmap;
                        this.LIZLLL = Allocation.createTyped(this.LIZ, allocationCreateFromBitmap.getType());
                        return true;
                    }
                };
            }
            return new C1EU2() { // from class: X.1EjY
                public static Boolean LJ;
                public RenderScript LIZ;
                public ScriptIntrinsicBlur LIZIZ;
                public Allocation LIZJ;
                public Allocation LIZLLL;

                @Override // X.C1EU2
                public final void release() {
                    Allocation allocation = this.LIZJ;
                    if (allocation != null) {
                        allocation.destroy();
                        this.LIZJ = null;
                    }
                    Allocation allocation2 = this.LIZLLL;
                    if (allocation2 != null) {
                        allocation2.destroy();
                        this.LIZLLL = null;
                    }
                    ScriptIntrinsicBlur scriptIntrinsicBlur = this.LIZIZ;
                    if (scriptIntrinsicBlur != null) {
                        scriptIntrinsicBlur.destroy();
                        this.LIZIZ = null;
                    }
                    RenderScript renderScript = this.LIZ;
                    if (renderScript != null) {
                        renderScript.destroy();
                        this.LIZ = null;
                    }
                }

                @Override // X.C1EU2
                public final void LIZIZ(Bitmap bitmap, Bitmap bitmap2) {
                    this.LIZJ.copyFrom(bitmap);
                    this.LIZIZ.setInput(this.LIZJ);
                    this.LIZIZ.forEach(this.LIZLLL);
                    this.LIZLLL.copyTo(bitmap2);
                }

                @Override // X.C1EU2
                public final boolean LIZ(Context context, Bitmap bitmap, float f) {
                    boolean z;
                    if (this.LIZ == null) {
                        try {
                            RenderScript renderScriptCreate = RenderScript.create(context);
                            this.LIZ = renderScriptCreate;
                            this.LIZIZ = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
                        } catch (RSRuntimeException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.w.blu2.sup9", "pre2", "android/renderscript/RSRuntimeException", ProfileManager.VERSION);
                            if (LJ == null && context != null) {
                                if ((context.getApplicationInfo().flags & 2) != 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                LJ = Boolean.valueOf(z);
                            }
                            if (LJ == Boolean.TRUE) {
                                throw e;
                            }
                            release();
                            return false;
                        }
                    }
                    this.LIZIZ.setRadius(f);
                    Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(this.LIZ, bitmap, Allocation.MipmapControl.MIPMAP_NONE, 1);
                    this.LIZJ = allocationCreateFromBitmap;
                    this.LIZLLL = Allocation.createTyped(this.LIZ, allocationCreateFromBitmap.getType());
                    return true;
                }
            };
        }
        return new C1EU2() { // from class: X.1EjX
            public static Boolean LJ;
            public RenderScript LIZ;
            public ScriptIntrinsicBlur LIZIZ;
            public Allocation LIZJ;
            public Allocation LIZLLL;

            @Override // X.C1EU2
            public final void release() {
                Allocation allocation = this.LIZJ;
                if (allocation != null) {
                    allocation.destroy();
                    this.LIZJ = null;
                }
                Allocation allocation2 = this.LIZLLL;
                if (allocation2 != null) {
                    allocation2.destroy();
                    this.LIZLLL = null;
                }
                ScriptIntrinsicBlur scriptIntrinsicBlur = this.LIZIZ;
                if (scriptIntrinsicBlur != null) {
                    scriptIntrinsicBlur.destroy();
                    this.LIZIZ = null;
                }
                RenderScript renderScript = this.LIZ;
                if (renderScript != null) {
                    renderScript.destroy();
                    this.LIZ = null;
                }
            }

            @Override // X.C1EU2
            public final void LIZIZ(Bitmap bitmap, Bitmap bitmap2) {
                this.LIZJ.copyFrom(bitmap);
                this.LIZIZ.setInput(this.LIZJ);
                this.LIZIZ.forEach(this.LIZLLL);
                this.LIZLLL.copyTo(bitmap2);
            }

            @Override // X.C1EU2
            public final boolean LIZ(Context context, Bitmap bitmap, float f) {
                boolean z;
                if (this.LIZ == null) {
                    try {
                        RenderScript renderScriptCreate = RenderScript.create(context);
                        this.LIZ = renderScriptCreate;
                        this.LIZIZ = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
                    } catch (RSRuntimeException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.w.blu2.and7", "pre2", "android/renderscript/RSRuntimeException", ProfileManager.VERSION);
                        if (LJ == null && context != null) {
                            if ((context.getApplicationInfo().flags & 2) != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            LJ = Boolean.valueOf(z);
                        }
                        if (LJ == Boolean.TRUE) {
                            throw e;
                        }
                        release();
                        return false;
                    }
                }
                this.LIZIZ.setRadius(f);
                Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(this.LIZ, bitmap, Allocation.MipmapControl.MIPMAP_NONE, 1);
                this.LIZJ = allocationCreateFromBitmap;
                this.LIZLLL = Allocation.createTyped(this.LIZ, allocationCreateFromBitmap.getType());
                return true;
            }
        };
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (!this.i) {
            if (p <= 0) {
                super.draw(canvas);
                return;
            }
            return;
        }
        throw r;
    }

    public void setBlurRadius(float f) {
        if (this.c != f) {
            this.c = f;
            this.e = true;
            invalidate();
        }
    }

    public void setOverlayColor(int i) {
        if (this.b != i) {
            this.b = i;
            invalidate();
        }
    }

    public void setDownsampleFactor(float f) {
        if (f > 0.0f) {
            if (this.a != f) {
                this.a = f;
                this.e = true;
                LIZ();
                invalidate();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Downsample factor must be greater than 0.");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Bitmap bitmap = this.g;
        int i = this.b;
        if (bitmap != null) {
            this.k.right = bitmap.getWidth();
            this.k.bottom = bitmap.getHeight();
            this.l.right = getWidth();
            this.l.bottom = getHeight();
            canvas.drawBitmap(bitmap, this.k, this.l, (Paint) null);
        }
        this.j.setColor(i);
        canvas.drawRect(this.l, this.j);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.w.blu2.rea8", "com_ss_android_ugc_aweme_search_vision_widget_blur_RealtimeBlurView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1EU1] */
    public RealtimeBlurView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.k = new Rect();
        this.l = new Rect();
        this.o = new ViewTreeObserver.OnPreDrawListener() { // from class: X.1EU1
            /* JADX WARN: Removed duplicated region for block: B:28:0x007c  */
            /* JADX WARN: Removed duplicated region for block: B:30:0x00b1  */
            /* JADX WARN: Removed duplicated region for block: B:41:0x0123 A[Catch: StopException -> 0x0136, all -> 0x0168, TryCatch #3 {StopException -> 0x0136, blocks: (B:39:0x00e9, B:41:0x0123, B:42:0x012e), top: B:54:0x00e9, outer: #0 }] */
            /* JADX WARN: Removed duplicated region for block: B:49:0x0161  */
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean onPreDraw() {
                /*
                    Method dump skipped, instructions count: 376
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1EU1.onPreDraw():boolean");
            }
        };
        this.d = getBlurImpl();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040ac3, R.attr.__res_0x7f040ac4, R.attr.__res_0x7f040ac5});
        this.c = typedArrayObtainStyledAttributes.getDimension(0, TypedValue.applyDimension(1, 10.0f, context.getResources().getDisplayMetrics()));
        this.a = typedArrayObtainStyledAttributes.getFloat(1, 4.0f);
        this.b = typedArrayObtainStyledAttributes.getColor(2, -1426063361);
        typedArrayObtainStyledAttributes.recycle();
        this.j = new Paint();
    }
}
