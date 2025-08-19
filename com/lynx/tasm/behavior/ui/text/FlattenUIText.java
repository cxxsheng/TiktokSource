package com.lynx.tasm.behavior.ui.text;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextUtils;
import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.event.EventTarget;
import com.lynx.tasm.behavior.shadow.text.TextHelper;
import com.lynx.tasm.behavior.shadow.text.TextUpdateBundle;
import com.lynx.tasm.behavior.ui.LynxFlattenUI;
import com.lynx.tasm.utils.UIThreadUtils;

/* loaded from: classes46.dex */
public class FlattenUIText extends LynxFlattenUI implements IUIText {
    public Drawable.Callback mCallback;
    public boolean mHasImage;
    public boolean mIsJustify;
    public boolean mNeedDrawStroke;
    public CharSequence mOriginText;
    public TextUpdateBundle mTextBundle;
    public Layout mTextLayout;
    public PointF mTextTranslateOffset;

    public void setColor(int i) {
    }

    public void setColor(Dynamic dynamic) {
    }

    public void setTextGradient(ReadableArray readableArray) {
    }

    public CharSequence getOriginText() {
        return this.mOriginText;
    }

    public TextUpdateBundle getTextBundle() {
        return this.mTextBundle;
    }

    @Override // com.lynx.tasm.behavior.ui.text.IUIText
    public Layout getTextLayout() {
        return this.mTextLayout;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        super.destroy();
        release();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onLayoutUpdated() {
        super.onLayoutUpdated();
        invalidate();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public CharSequence getAccessibilityLabel() {
        CharSequence accessibilityLabel = super.getAccessibilityLabel();
        if (!TextUtils.isEmpty(accessibilityLabel)) {
            return accessibilityLabel;
        }
        return getText();
    }

    public CharSequence getText() {
        Layout layout = this.mTextLayout;
        if (layout != null) {
            return layout.getText();
        }
        return null;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onNodeReady() {
        super.onNodeReady();
        TextUpdateBundle textUpdateBundle = this.mTextBundle;
        if (textUpdateBundle != null) {
            UITextUtils.HandleInlineViewTruncated(textUpdateBundle, this);
        }
    }

    private void release() {
        if (this.mHasImage && (getText() instanceof Spanned)) {
            AbsInlineImageSpan.possiblyUpdateInlineImageSpans((Spanned) getText(), null);
        }
    }

    private void dispatchDetachImageSpan() {
        if (this.mHasImage && (getText() instanceof Spanned)) {
            Spanned spanned = (Spanned) getText();
            for (AbsInlineImageSpan absInlineImageSpan : (AbsInlineImageSpan[]) spanned.getSpans(0, spanned.length(), AbsInlineImageSpan.class)) {
                absInlineImageSpan.onDetachedFromWindow();
                absInlineImageSpan.setCallback(null);
            }
        }
    }

    /* loaded from: classes32.dex */
    public class DrawableCallback implements Drawable.Callback {
        public DrawableCallback() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            if (!UIThreadUtils.isOnUiThread()) {
                return;
            }
            FlattenUIText.this.invalidate();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            UIThreadUtils.removeCallbacks(runnable, drawable);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
            UIThreadUtils.runOnUiThreadAtTime(runnable, drawable, j);
        }
    }

    public void setTextGradient(String str) {
        LLog.e("FlattenUIText", "setTextGradient(String) is deprecated");
    }

    public FlattenUIText(Context context) {
        super((LynxContext) context);
        this.mCallback = new DrawableCallback();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void updateExtraData(Object obj) {
        if (obj instanceof TextUpdateBundle) {
            setTextBundle((TextUpdateBundle) obj);
        }
    }

    public FlattenUIText(LynxContext lynxContext) {
        super(lynxContext);
        this.mCallback = new DrawableCallback();
        this.mAccessibilityElementStatus = 1;
        if (this.mContext.isTextOverflowEnabled()) {
            this.mOverflow = 3;
        }
    }

    public void setTextBundle(TextUpdateBundle textUpdateBundle) {
        this.mTextBundle = textUpdateBundle;
        dispatchDetachImageSpan();
        this.mTextLayout = textUpdateBundle.getTextLayout();
        this.mTextTranslateOffset = textUpdateBundle.getTextTranslateOffset();
        this.mHasImage = textUpdateBundle.hasImages();
        this.mNeedDrawStroke = textUpdateBundle.getNeedDrawStroke();
        this.mIsJustify = textUpdateBundle.isJustify();
        this.mOriginText = textUpdateBundle.getOriginText();
        if (this.mHasImage && (getText() instanceof Spanned)) {
            AbsInlineImageSpan.possiblyUpdateInlineImageSpans((Spanned) getText(), this.mCallback);
        }
        invalidate();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxFlattenUI
    public void onDraw(Canvas canvas) {
        TraceEvent.beginSection("text.FlattenUIText.onDraw");
        super.onDraw(canvas);
        if (this.mTextLayout == null) {
            TraceEvent.endSection("text.FlattenUIText.onDraw");
            return;
        }
        int i = this.mPaddingLeft + this.mBorderLeftWidth;
        int i2 = this.mPaddingRight + this.mBorderRightWidth;
        int i3 = this.mPaddingTop + this.mBorderTopWidth;
        int i4 = this.mPaddingBottom + this.mBorderBottomWidth;
        canvas.save();
        if (getOverflow() != 0) {
            Rect boundRectForOverflow = getBoundRectForOverflow();
            if (boundRectForOverflow != null) {
                canvas.clipRect(boundRectForOverflow);
            }
        } else if (!this.mContext.isTextOverflowEnabled()) {
            canvas.clipRect(i, i3, getWidth() - i2, getHeight() - i4);
        }
        PointF pointF = this.mTextTranslateOffset;
        canvas.translate(i + pointF.x, i3 + pointF.y);
        if (this.mIsJustify && Build.VERSION.SDK_INT < 26) {
            TextHelper.drawText(canvas, this.mTextLayout, (getWidth() - i) - i2);
        } else {
            this.mTextLayout.draw(canvas);
        }
        if (this.mNeedDrawStroke) {
            TextHelper.drawTextStroke(this.mTextLayout, canvas);
        }
        canvas.restore();
        TextHelper.drawLine(canvas, this.mTextLayout);
        TraceEvent.endSection("text.FlattenUIText.onDraw");
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.event.EventTarget
    public EventTarget hitTest(float f, float f2) {
        return hitTest(f, f2, false);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.event.EventTarget
    public EventTarget hitTest(float f, float f2, boolean z) {
        float f3 = f - (this.mPaddingLeft + this.mBorderLeftWidth);
        float f4 = f2 - (this.mPaddingTop + this.mBorderTopWidth);
        Layout layout = this.mTextLayout;
        return UITextUtils.hitTest(this, f3, f4, this, layout, UITextUtils.getSpanned(layout), this.mTextTranslateOffset, z);
    }
}
