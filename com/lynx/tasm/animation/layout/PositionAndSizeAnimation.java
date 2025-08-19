package com.lynx.tasm.animation.layout;

import android.graphics.Rect;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import com.lynx.tasm.behavior.ui.LynxUI;

/* loaded from: classes46.dex */
public class PositionAndSizeAnimation extends Animation implements LayoutHandlingAnimation {
    public final int mBorderBottomWidth;
    public final int mBorderLeftWidth;
    public final int mBorderRightWidth;
    public final int mBorderTopWidth;
    public final Rect mBound;
    public int mDeltaHeight;
    public int mDeltaWidth;
    public float mDeltaX;
    public float mDeltaY;
    public final int mMarginBottom;
    public final int mMarginLeft;
    public final int mMarginRight;
    public final int mMarginTop;
    public final int mPaddingBottom;
    public final int mPaddingLeft;
    public final int mPaddingRight;
    public final int mPaddingTop;
    public int mStartHeight;
    public int mStartWidth;
    public float mStartX;
    public float mStartY;
    public final LynxUI mUI;
    public final View mView;

    @Override // android.view.animation.Animation
    public boolean willChangeBounds() {
        return true;
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f, Transformation transformation) {
        this.mUI.updateLayout(Math.round(this.mStartX + (this.mDeltaX * f)), Math.round(this.mStartY + (this.mDeltaY * f)), Math.round(this.mStartWidth + (this.mDeltaWidth * f)), Math.round(this.mStartHeight + (this.mDeltaHeight * f)), this.mPaddingLeft, this.mPaddingTop, this.mPaddingRight, this.mPaddingBottom, this.mMarginLeft, this.mMarginTop, this.mMarginRight, this.mMarginBottom, this.mBorderLeftWidth, this.mBorderTopWidth, this.mBorderRightWidth, this.mBorderBottomWidth, this.mBound);
    }

    @Override // com.lynx.tasm.animation.layout.LayoutHandlingAnimation
    public void onLayoutUpdate(int i, int i2, int i3, int i4) {
        calculateAnimation(i, i2, i3, i4);
    }

    private void calculateAnimation(int i, int i2, int i3, int i4) {
        this.mStartX = this.mUI.getOriginLeft() - this.mUI.getTranslationX();
        this.mStartY = this.mUI.getOriginTop() - this.mUI.getTranslationY();
        this.mStartWidth = this.mUI.getWidth();
        int height = this.mUI.getHeight();
        this.mStartHeight = height;
        this.mDeltaX = i - this.mStartX;
        this.mDeltaY = i2 - this.mStartY;
        this.mDeltaWidth = i3 - this.mStartWidth;
        this.mDeltaHeight = i4 - height;
    }

    public PositionAndSizeAnimation(LynxUI lynxUI, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Rect rect) {
        this.mUI = lynxUI;
        this.mView = lynxUI.getView();
        this.mPaddingLeft = i5;
        this.mPaddingTop = i6;
        this.mPaddingRight = i7;
        this.mPaddingBottom = i8;
        this.mMarginLeft = i9;
        this.mMarginTop = i10;
        this.mMarginRight = i11;
        this.mMarginBottom = i12;
        this.mBorderLeftWidth = i13;
        this.mBorderTopWidth = i14;
        this.mBorderRightWidth = i15;
        this.mBorderBottomWidth = i16;
        this.mBound = rect;
        calculateAnimation(i, i2, i3, i4);
    }
}
