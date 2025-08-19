package com.bytedance.ies.uikit.textview;

import android.R;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.TypedValue;

/* loaded from: classes14.dex */
public class TextDrawable extends Drawable {
    public Resources mResources;
    public ColorStateList mTextColors;
    public StaticLayout mTextLayout;
    public TextPaint mTextPaint;
    public Path mTextPath;
    public static final int[] themeAttributes = {R.attr.textAppearance};
    public static final int[] appearanceAttributes = {R.attr.textSize, R.attr.typeface, R.attr.textStyle, R.attr.textColor};
    public Layout.Alignment mTextAlignment = Layout.Alignment.ALIGN_NORMAL;
    public CharSequence mText = "";
    public Rect mTextBounds = new Rect();

    public CharSequence getText() {
        return this.mText;
    }

    public Layout.Alignment getTextAlign() {
        return this.mTextAlignment;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.mTextPaint.getAlpha();
    }

    public float getTextScaleX() {
        return this.mTextPaint.getTextScaleX();
    }

    public float getTextSize() {
        return this.mTextPaint.getTextSize();
    }

    public Typeface getTypeface() {
        return this.mTextPaint.getTypeface();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.mTextColors.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.mTextBounds.isEmpty()) {
            return -1;
        }
        Rect rect = this.mTextBounds;
        return rect.bottom - rect.top;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.mTextBounds.isEmpty()) {
            return -1;
        }
        Rect rect = this.mTextBounds;
        return rect.right - rect.left;
    }

    private void measureContent() {
        if (this.mTextPath != null) {
            this.mTextLayout = null;
            this.mTextBounds.setEmpty();
        } else {
            StaticLayout staticLayout = new StaticLayout(this.mText, this.mTextPaint, (int) Math.ceil(Layout.getDesiredWidth(this.mText, this.mTextPaint)), this.mTextAlignment, 1.0f, 0.0f, true);
            this.mTextLayout = staticLayout;
            this.mTextBounds.set(0, 0, staticLayout.getWidth(), this.mTextLayout.getHeight());
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.mTextBounds.set(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        return updateTextColors(iArr);
    }

    public void setTextColor(int i) {
        setTextColor(ColorStateList.valueOf(i));
    }

    public void setTextSize(float f) {
        setTextSize(2, f);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.mTextPaint.getAlpha() != i) {
            this.mTextPaint.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.mTextPaint.getColorFilter() != colorFilter) {
            this.mTextPaint.setColorFilter(colorFilter);
        }
    }

    public void setText(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        this.mText = charSequence;
        measureContent();
    }

    public void setTextAlign(Layout.Alignment alignment) {
        if (this.mTextAlignment != alignment) {
            this.mTextAlignment = alignment;
            measureContent();
        }
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.mTextColors = colorStateList;
        updateTextColors(getState());
    }

    public void setTextPath(Path path) {
        if (this.mTextPath != path) {
            this.mTextPath = path;
            measureContent();
        }
    }

    private void setRawTextSize(float f) {
        if (f != this.mTextPaint.getTextSize()) {
            this.mTextPaint.setTextSize(f);
            measureContent();
        }
    }

    private boolean updateTextColors(int[] iArr) {
        int colorForState = this.mTextColors.getColorForState(iArr, -1);
        if (this.mTextPaint.getColor() != colorForState) {
            this.mTextPaint.setColor(colorForState);
            return true;
        }
        return false;
    }

    public void setTextScaleX(float f) {
        if (f != this.mTextPaint.getTextScaleX()) {
            this.mTextPaint.setTextScaleX(f);
            measureContent();
        }
    }

    public void setTypeface(Typeface typeface) {
        if (this.mTextPaint.getTypeface() != typeface) {
            this.mTextPaint.setTypeface(typeface);
            measureContent();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int iSave = canvas.save();
        canvas.translate(bounds.left, bounds.top);
        if (this.mTextPath == null) {
            this.mTextLayout.draw(canvas);
        } else {
            canvas.drawTextOnPath(this.mText.toString(), this.mTextPath, 0.0f, 0.0f, this.mTextPaint);
        }
        canvas.restoreToCount(iSave);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0083 A[PHI: r1 r2 r8
      0x0083: PHI (r1v4 int) = (r1v3 int), (r1v6 int) binds: [B:6:0x0051, B:21:0x0080] A[DONT_GENERATE, DONT_INLINE]
      0x0083: PHI (r2v1 int) = (r2v0 int), (r2v3 int) binds: [B:6:0x0051, B:21:0x0080] A[DONT_GENERATE, DONT_INLINE]
      0x0083: PHI (r8v1 int) = (r8v0 int), (r8v3 int) binds: [B:6:0x0051, B:21:0x0080] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public TextDrawable(android.content.Context r13) throws android.content.res.Resources.NotFoundException {
        /*
            r12 = this;
            r12.<init>()
            android.text.Layout$Alignment r0 = android.text.Layout.Alignment.ALIGN_NORMAL
            r12.mTextAlignment = r0
            java.lang.String r0 = ""
            r12.mText = r0
            android.content.res.Resources r0 = r13.getResources()
            r12.mResources = r0
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r12.mTextBounds = r0
            android.text.TextPaint r1 = new android.text.TextPaint
            r9 = 1
            r1.<init>(r9)
            r12.mTextPaint = r1
            android.content.res.Resources r0 = r12.mResources
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = r0.density
            r1.density = r0
            android.text.TextPaint r0 = r12.mTextPaint
            r0.setDither(r9)
            android.content.res.Resources$Theme r1 = r13.getTheme()
            int[] r0 = com.bytedance.ies.uikit.textview.TextDrawable.themeAttributes
            android.content.res.TypedArray r11 = r1.obtainStyledAttributes(r0)
            r10 = 0
            r8 = -1
            int r1 = r11.getResourceId(r10, r8)
            r11.recycle()
            r7 = 0
            if (r1 == r8) goto L7b
            int[] r0 = com.bytedance.ies.uikit.textview.TextDrawable.appearanceAttributes
            android.content.res.TypedArray r6 = r13.obtainStyledAttributes(r1, r0)
        L4b:
            r5 = 3
            r4 = 2
            r3 = r7
            r2 = 15
            r1 = -1
            if (r6 == 0) goto L83
        L53:
            int r0 = r6.getIndexCount()
            if (r10 >= r0) goto L7d
            int r0 = r6.getIndex(r10)
            if (r0 == 0) goto L76
            if (r0 == r9) goto L71
            if (r0 == r4) goto L6c
            if (r0 != r5) goto L69
            android.content.res.ColorStateList r3 = r11.getColorStateList(r0)
        L69:
            int r10 = r10 + 1
            goto L53
        L6c:
            int r1 = r11.getInt(r0, r1)
            goto L69
        L71:
            int r8 = r11.getInt(r0, r8)
            goto L69
        L76:
            int r2 = r11.getDimensionPixelSize(r0, r2)
            goto L69
        L7b:
            r6 = r7
            goto L4b
        L7d:
            r6.recycle()
            if (r3 == 0) goto L83
            goto L89
        L83:
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            android.content.res.ColorStateList r3 = android.content.res.ColorStateList.valueOf(r0)
        L89:
            r12.setTextColor(r3)
            float r0 = (float) r2
            r12.setRawTextSize(r0)
            if (r8 == r9) goto L9f
            if (r8 == r4) goto L9c
            if (r8 != r5) goto L98
            android.graphics.Typeface r7 = android.graphics.Typeface.MONOSPACE
        L98:
            r12.setTypeface(r7, r1)
            return
        L9c:
            android.graphics.Typeface r7 = android.graphics.Typeface.SERIF
            goto L98
        L9f:
            android.graphics.Typeface r7 = android.graphics.Typeface.SANS_SERIF
            goto L98
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.uikit.textview.TextDrawable.<init>(android.content.Context):void");
    }

    public void setTextSize(int i, float f) {
        setRawTextSize(TypedValue.applyDimension(i, f, this.mResources.getDisplayMetrics()));
    }

    public void setTypeface(Typeface typeface, int i) {
        Typeface typefaceCreate;
        int style;
        float f = 0.0f;
        boolean z = false;
        if (i > 0) {
            if (typeface == null) {
                typefaceCreate = Typeface.defaultFromStyle(i);
            } else {
                typefaceCreate = Typeface.create(typeface, i);
            }
            setTypeface(typefaceCreate);
            if (typefaceCreate != null) {
                style = typefaceCreate.getStyle();
            } else {
                style = 0;
            }
            int i2 = (~style) & i;
            TextPaint textPaint = this.mTextPaint;
            if ((i2 & 1) != 0) {
                z = true;
            }
            textPaint.setFakeBoldText(z);
            TextPaint textPaint2 = this.mTextPaint;
            if ((i2 & 2) != 0) {
                f = -0.25f;
            }
            textPaint2.setTextSkewX(f);
            return;
        }
        this.mTextPaint.setFakeBoldText(false);
        this.mTextPaint.setTextSkewX(0.0f);
        setTypeface(typeface);
    }
}
