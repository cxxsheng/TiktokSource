package io.noties.markwon.image;

import X.C1CVJ;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes46.dex */
public class AsyncDrawable extends Drawable {
    public final AsyncDrawableLoader LIZ;
    public final ImageSizeResolver LIZIZ;
    public C1CVJ LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public int canvasWidth;
    public final String destination;
    public final ImageSize imageSize;
    public Drawable result;
    public float textSize;
    public boolean waitingForDimensions;

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    public String getDestination() {
        return this.destination;
    }

    public ImageSize getImageSize() {
        return this.imageSize;
    }

    public float getLastKnowTextSize() {
        return this.textSize;
    }

    public int getLastKnownCanvasWidth() {
        return this.canvasWidth;
    }

    public Drawable getResult() {
        return this.result;
    }

    public final boolean LIZ() {
        if (this.result != null) {
            return true;
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        if (LIZ()) {
            return this.result.getIntrinsicHeight();
        }
        return 1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        if (LIZ()) {
            return this.result.getIntrinsicWidth();
        }
        return 1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        if (LIZ()) {
            return this.result.getOpacity();
        }
        return -2;
    }

    public boolean isAttached() {
        if (getCallback() != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            r5 = this;
            int r0 = r5.canvasWidth
            r4 = 0
            if (r0 != 0) goto L2a
            r3 = 1
            r5.waitingForDimensions = r3
            android.graphics.drawable.Drawable r2 = r5.result
            if (r2 == 0) goto L24
            android.graphics.Rect r1 = r2.getBounds()
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L20
            android.graphics.Rect r1 = io.noties.markwon.image.DrawableUtils.LIZ(r2)
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L24
        L20:
            r5.setBounds(r1)
            return
        L24:
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>(r4, r4, r3, r3)
            goto L20
        L2a:
            r5.waitingForDimensions = r4
            io.noties.markwon.image.ImageSizeResolver r0 = r5.LIZIZ
            android.graphics.Rect r2 = r0.resolveImageSize(r5)
            android.graphics.drawable.Drawable r0 = r5.result
            r0.setBounds(r2)
            android.graphics.drawable.Drawable r1 = r5.result
            X.1CVJ r0 = r5.LIZJ
            r1.setCallback(r0)
            r5.setBounds(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.noties.markwon.image.AsyncDrawable.LIZIZ():void");
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AsyncDrawable{destination='");
        sb.append(this.destination);
        sb.append('\'');
        sb.append(", imageSize=");
        sb.append(this.imageSize);
        sb.append(", result=");
        sb.append(this.result);
        sb.append(", canvasWidth=");
        sb.append(this.canvasWidth);
        sb.append(", textSize=");
        sb.append(this.textSize);
        sb.append(", waitingForDimensions=");
        sb.append(this.waitingForDimensions);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Drawable drawable = this.result;
        if (drawable != null) {
            drawable.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (LIZ()) {
            this.result.draw(canvas);
        }
    }

    public void setErrorResult(Drawable drawable) {
        if (this.LJFF) {
            return;
        }
        setResult(drawable);
    }

    public void setResult(Drawable drawable) {
        if (this.LJFF && !this.LJ) {
            return;
        }
        this.LIZLLL = false;
        Drawable drawable2 = this.result;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            Object obj = this.result;
            if (obj instanceof Animatable) {
                Animatable animatable = (Animatable) obj;
                if (animatable.isRunning()) {
                    animatable.stop();
                }
            }
        }
        this.result = drawable;
        LIZIZ();
        this.LJ = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(final Drawable.Callback callback) {
        C1CVJ c1cvj;
        boolean z;
        if (callback == null) {
            c1cvj = 0;
        } else {
            c1cvj = new Drawable.Callback(callback) { // from class: X.1CVJ
                public final Drawable.Callback a;

                @Override // android.graphics.drawable.Drawable.Callback
                public final void invalidateDrawable(Drawable drawable) {
                    this.a.invalidateDrawable(this.b);
                }

                {
                    this.a = callback;
                }

                @Override // android.graphics.drawable.Drawable.Callback
                public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
                    this.a.unscheduleDrawable(this.b, runnable);
                }

                @Override // android.graphics.drawable.Drawable.Callback
                public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
                    this.a.scheduleDrawable(this.b, runnable, j);
                }
            };
        }
        this.LIZJ = c1cvj;
        super.setCallback(callback);
        if (this.LIZJ != null) {
            Drawable drawable = this.result;
            if (drawable != null && drawable.getCallback() == null) {
                this.result.setCallback(this.LIZJ);
            }
            if (!this.LJFF && (this.result == null || this.LJ)) {
                z = true;
            } else {
                z = false;
            }
            Drawable drawable2 = this.result;
            if (drawable2 != null) {
                drawable2.setCallback(this.LIZJ);
                Object obj = this.result;
                if ((obj instanceof Animatable) && this.LIZLLL) {
                    ((Animatable) obj).start();
                }
            }
            if (z) {
                this.LIZ.load(this);
                return;
            }
            return;
        }
        Drawable drawable3 = this.result;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            Object obj2 = this.result;
            if (obj2 instanceof Animatable) {
                Animatable animatable = (Animatable) obj2;
                boolean zIsRunning = animatable.isRunning();
                this.LIZLLL = zIsRunning;
                if (zIsRunning) {
                    animatable.stop();
                }
            }
        }
        this.LIZ.cancel(this);
    }

    public void setPlaceholderResult(Drawable drawable) {
        Drawable drawable2 = this.result;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.LJ = true;
        Rect bounds = drawable.getBounds();
        if (bounds.isEmpty()) {
            Rect rectLIZ = DrawableUtils.LIZ(drawable);
            if (rectLIZ.isEmpty()) {
                drawable.setBounds(0, 0, 1, 1);
            } else {
                drawable.setBounds(rectLIZ);
            }
            setBounds(drawable.getBounds());
            setResult(drawable);
        } else {
            this.result = drawable;
            drawable.setCallback(this.LIZJ);
            setBounds(bounds);
            this.waitingForDimensions = false;
        }
        this.LJ = true;
    }

    public final void LIZJ(float f, int i) {
        this.canvasWidth = i;
        this.textSize = f;
        if (this.waitingForDimensions) {
            LIZIZ();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.result;
        if (drawable != null) {
            drawable.setVisible(z, z2);
        }
        return super.setVisible(z, z2);
    }

    public AsyncDrawable(String str, AsyncDrawableLoader asyncDrawableLoader, ImageSizeResolver imageSizeResolver, ImageSize imageSize) {
        this.destination = str;
        this.LIZ = asyncDrawableLoader;
        this.LIZIZ = imageSizeResolver;
        this.imageSize = imageSize;
    }
}
