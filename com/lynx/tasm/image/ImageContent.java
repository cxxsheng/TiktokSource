package com.lynx.tasm.image;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* loaded from: classes32.dex */
public class ImageContent {
    public Rect dst;
    public float mAlpha;
    public Bitmap mBitmap;
    public int mBottom;
    public Drawable mDrawable;
    public boolean mIsBitmap;
    public int mLeft;
    public Paint mPaint;
    public int mRight;
    public int mTop;
    public Rect src;

    public Drawable getDrawable() {
        return this.mDrawable;
    }

    public final Bitmap getBitmap() {
        if (this.mIsBitmap) {
            return this.mBitmap;
        }
        Drawable drawable = this.mDrawable;
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        return null;
    }

    public int getIntrinsicHeight() {
        if (this.mIsBitmap) {
            return this.mBitmap.getHeight();
        }
        return this.mDrawable.getIntrinsicHeight();
    }

    public int getIntrinsicWidth() {
        if (this.mIsBitmap) {
            return this.mBitmap.getWidth();
        }
        return this.mDrawable.getIntrinsicWidth();
    }

    public int getOpacity() {
        if (this.mIsBitmap) {
            Bitmap bitmap = this.mBitmap;
            if (bitmap != null && !bitmap.hasAlpha() && this.mPaint.getAlpha() >= 255) {
                return -1;
            }
            return -3;
        }
        return this.mDrawable.getOpacity();
    }

    public ImageContent(Drawable drawable) {
        this.mAlpha = 1.0f;
        this.mDrawable = drawable;
    }

    public void setBounds(Rect rect) {
        setBounds(rect.left, rect.top, rect.right, rect.bottom);
    }

    public final void setCallback(Drawable.Callback callback) {
        if (!this.mIsBitmap) {
            this.mDrawable.setCallback(callback);
        }
    }

    public void setColorFilter(ColorFilter colorFilter) {
        if (this.mIsBitmap) {
            this.mPaint.setColorFilter(colorFilter);
        } else {
            this.mDrawable.setColorFilter(colorFilter);
        }
    }

    public void setFilterBitmap(boolean z) {
        if (this.mIsBitmap) {
            this.mPaint.setFilterBitmap(z);
        } else {
            this.mDrawable.setFilterBitmap(z);
        }
    }

    public void draw(Canvas canvas) {
        if (this.mIsBitmap) {
            canvas.drawBitmap(this.mBitmap, this.src, this.dst, this.mPaint);
        } else {
            this.mDrawable.draw(canvas);
        }
    }

    public void setAlpha(int i) {
        if (this.mIsBitmap) {
            float f = i;
            if (this.mAlpha != f) {
                this.mAlpha = f;
                this.mPaint.setAlpha(i);
                return;
            }
            return;
        }
        this.mDrawable.setAlpha(i);
    }

    public ImageContent(Bitmap bitmap) {
        this.mAlpha = 1.0f;
        this.mBitmap = bitmap;
        this.mIsBitmap = true;
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setAntiAlias(true);
        this.src = new Rect(0, 0, this.mBitmap.getWidth(), this.mBitmap.getHeight());
    }

    public void setBounds(int i, int i2, int i3, int i4) {
        if (this.mIsBitmap) {
            if (this.dst == null) {
                this.dst = new Rect();
            }
            if (this.mLeft != i || this.mRight != i3 || this.mTop != i2 || this.mBottom != i4) {
                this.dst.set(i, i2, i3, i4);
            }
            this.mLeft = i;
            this.mTop = i2;
            this.mRight = i3;
            this.mBottom = i4;
            return;
        }
        this.mDrawable.setBounds(i, i2, i3, i4);
    }
}
