package com.lynx.tasm.behavior.shadow.text;

import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextUtils;
import androidx.core.view.ViewCompat;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.tasm.behavior.ui.ShadowData;
import com.lynx.tasm.behavior.ui.background.BackgroundGradientLayer;

/* loaded from: classes46.dex */
public class TextAttributes {
    public float mAutoFontSizeMaxSize;
    public float mAutoFontSizeMinSize;
    public float[] mAutoFontSizePresetSizes;
    public float mBaselineShift;
    public int mDirection;
    public int mFirstCharacterRTLState;
    public Integer mFontColor;
    public String mFontFamily;
    public float mFontSize;
    public int mFontStyle;
    public int mFontWeight;
    public boolean mHasImageSpan;
    public boolean mHasInlineViewSpan;
    public boolean mHasValidTypeface;
    public boolean mHyphen;
    public boolean mIncludePadding;
    public boolean mIsAutoFontSize;
    public boolean mIsBoringSpan;
    public float mLineSpacing;
    public int mTextDecoration;
    public int mTextDecorationColor;
    public BackgroundGradientLayer mTextGradient;
    public TextIndent mTextIndent;
    public int mTextOverflow;
    public ShadowData mTextShadow;
    public int mTextSingleLineVerticalAlign;
    public int mTextStrokeColor;
    public float mTextStrokeWidth;
    public int mWhiteSpace;
    public int mMaxLineCount = -1;
    public int mMaxTextLength = -1;
    public int mTextAlign = 3;
    public int mTextVerticalAlign = -1;
    public float mLineHeight = 1.0E21f;
    public float mLetterSpacing = 1.0E21f;
    public float mAutoFontSizeStepGranularity = 1.0f;
    public int mTextDecorationStyle = 4;

    public float getAutoFontSizeMaxSize() {
        return this.mAutoFontSizeMaxSize;
    }

    public float getAutoFontSizeMinSize() {
        return this.mAutoFontSizeMinSize;
    }

    public float[] getAutoFontSizePresetSizes() {
        return this.mAutoFontSizePresetSizes;
    }

    public String getFontFamily() {
        return this.mFontFamily;
    }

    public float getFontSize() {
        return this.mFontSize;
    }

    public int getFontStyle() {
        return this.mFontStyle;
    }

    public int getFontWeight() {
        return this.mFontWeight;
    }

    public boolean getHyphen() {
        return this.mHyphen;
    }

    public boolean getIsAutoFontSize() {
        return this.mIsAutoFontSize;
    }

    public float getLetterSpacing() {
        return this.mLetterSpacing;
    }

    public float getLineHeight() {
        return this.mLineHeight;
    }

    public float getLineSpacing() {
        return this.mLineSpacing;
    }

    public int getMaxLineCount() {
        return this.mMaxLineCount;
    }

    public int getMaxTextLength() {
        return this.mMaxTextLength;
    }

    public int getTextAlign() {
        return this.mTextAlign;
    }

    public int getTextOverflow() {
        return this.mTextOverflow;
    }

    public int getTextStrokeColor() {
        return this.mTextStrokeColor;
    }

    public float getTextStrokeWidth() {
        return this.mTextStrokeWidth;
    }

    public int getWhiteSpace() {
        return this.mWhiteSpace;
    }

    public boolean hasImageSpan() {
        return this.mHasImageSpan;
    }

    public boolean hasInlineViewSpan() {
        return this.mHasInlineViewSpan;
    }

    public boolean isBoringSpan() {
        return this.mIsBoringSpan;
    }

    public boolean isIncludePadding() {
        return this.mIncludePadding;
    }

    public int getFontColor() {
        return this.mFontColor.intValue();
    }

    public Layout.Alignment getLayoutAlignment() {
        return getLayoutAlignment(false);
    }

    private boolean isFontWeightBOLD() {
        int i = this.mFontWeight;
        if (i == 1 || (i >= 6 && i <= 10)) {
            return true;
        }
        return false;
    }

    public void ensureTextShadow() {
        if (this.mTextShadow == null) {
            this.mTextShadow = new ShadowData();
        }
    }

    public float getAutoFontSizeStepGranularity() {
        float f = this.mAutoFontSizeStepGranularity;
        if (f <= 0.0f) {
            return 1.0f;
        }
        return f;
    }

    public TextDirectionHeuristic getDirectionHeuristic() {
        int i = this.mDirection;
        if (i == 0) {
            return TextDirectionHeuristics.FIRSTSTRONG_LTR;
        }
        if (i == 3) {
            return TextDirectionHeuristics.LTR;
        }
        return TextDirectionHeuristics.RTL;
    }

    public ShadowData getTextShadow() {
        if (this.mTextShadow == null) {
            this.mTextShadow = new ShadowData();
        }
        return this.mTextShadow;
    }

    public int getTypefaceStyle() {
        if (isFontWeightBOLD() && this.mFontStyle == 2) {
            return 3;
        }
        if (isFontWeightBOLD()) {
            return 1;
        }
        int i = this.mFontStyle;
        if (i == 2) {
            return i;
        }
        return 0;
    }

    public TextAttributes copy() {
        TextAttributes textAttributes = new TextAttributes();
        textAttributes.mMaxLineCount = this.mMaxLineCount;
        textAttributes.mMaxTextLength = this.mMaxTextLength;
        textAttributes.mFontColor = this.mFontColor;
        textAttributes.mTextAlign = this.mTextAlign;
        textAttributes.mTextVerticalAlign = this.mTextVerticalAlign;
        textAttributes.mFontWeight = this.mFontWeight;
        textAttributes.mFontStyle = this.mFontStyle;
        textAttributes.mWhiteSpace = this.mWhiteSpace;
        textAttributes.mTextOverflow = this.mTextOverflow;
        textAttributes.mLineHeight = this.mLineHeight;
        textAttributes.mLetterSpacing = this.mLetterSpacing;
        textAttributes.mLineSpacing = this.mLineSpacing;
        textAttributes.mFontSize = this.mFontSize;
        textAttributes.mTextIndent = this.mTextIndent;
        textAttributes.mBaselineShift = this.mBaselineShift;
        textAttributes.mHasImageSpan = this.mHasImageSpan;
        textAttributes.mHasInlineViewSpan = this.mHasInlineViewSpan;
        textAttributes.mIsBoringSpan = this.mIsBoringSpan;
        textAttributes.mIncludePadding = this.mIncludePadding;
        textAttributes.mFontFamily = this.mFontFamily;
        textAttributes.mTextShadow = this.mTextShadow;
        textAttributes.mTextDecoration = this.mTextDecoration;
        textAttributes.mTextDecorationStyle = this.mTextDecorationStyle;
        textAttributes.mTextDecorationColor = this.mTextDecorationColor;
        textAttributes.mTextStrokeWidth = this.mTextStrokeWidth;
        textAttributes.mTextStrokeColor = this.mTextStrokeColor;
        textAttributes.mDirection = this.mDirection;
        textAttributes.mFirstCharacterRTLState = this.mFirstCharacterRTLState;
        textAttributes.mIsAutoFontSize = this.mIsAutoFontSize;
        textAttributes.mAutoFontSizeMinSize = this.mAutoFontSizeMinSize;
        textAttributes.mAutoFontSizeMaxSize = this.mAutoFontSizeMaxSize;
        textAttributes.mAutoFontSizeStepGranularity = this.mAutoFontSizeStepGranularity;
        textAttributes.mAutoFontSizePresetSizes = this.mAutoFontSizePresetSizes;
        textAttributes.mTextSingleLineVerticalAlign = this.mTextSingleLineVerticalAlign;
        textAttributes.mHasValidTypeface = this.mHasValidTypeface;
        textAttributes.mHyphen = this.mHyphen;
        return textAttributes;
    }

    public int hashCode() {
        int iIntValue;
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int i = ((this.mMaxLineCount * 31) + this.mMaxTextLength) * 31;
        Integer num = this.mFontColor;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = ViewCompat.MEASURED_STATE_MASK;
        }
        int iFloatToIntBits = (((((((((((((((((((i + iIntValue) * 31) + this.mTextAlign) * 31) + this.mTextVerticalAlign) * 31) + this.mFontWeight) * 31) + this.mWhiteSpace) * 31) + this.mTextOverflow) * 31) + Float.floatToIntBits(this.mLineHeight)) * 31) + Float.floatToIntBits(this.mLetterSpacing)) * 31) + Float.floatToIntBits(this.mLineSpacing)) * 31) + Float.floatToIntBits(this.mFontSize)) * 31;
        TextIndent textIndent = this.mTextIndent;
        int iHashCode5 = 0;
        if (textIndent == null) {
            iHashCode = 0;
        } else {
            iHashCode = textIndent.hashCode();
        }
        int iFloatToIntBits2 = (((((((((((iFloatToIntBits + iHashCode) * 31) + Float.floatToIntBits(this.mBaselineShift)) * 31) + (this.mHasImageSpan ? 1 : 0)) * 31) + (this.mIsBoringSpan ? 1 : 0)) * 31) + (this.mHasInlineViewSpan ? 1 : 0)) * 31) + (this.mIncludePadding ? 1 : 0)) * 31;
        String str = this.mFontFamily;
        if (str == null) {
            iHashCode2 = 0;
        } else {
            iHashCode2 = str.hashCode();
        }
        int i2 = (iFloatToIntBits2 + iHashCode2) * 31;
        ShadowData shadowData = this.mTextShadow;
        if (shadowData == null) {
            iHashCode3 = 0;
        } else {
            iHashCode3 = shadowData.hashCode();
        }
        int iFloatToIntBits3 = (((((((((((((i2 + iHashCode3) * 31) + this.mTextDecoration) * 31) + this.mTextDecorationStyle) * 31) + this.mTextDecorationColor) * 31) + Float.floatToIntBits(this.mTextStrokeWidth)) * 31) + this.mTextStrokeColor) * 31) + this.mDirection) * 31;
        BackgroundGradientLayer backgroundGradientLayer = this.mTextGradient;
        if (backgroundGradientLayer == null) {
            iHashCode4 = 0;
        } else {
            iHashCode4 = backgroundGradientLayer.hashCode();
        }
        int iFloatToIntBits4 = (((((((((((iFloatToIntBits3 + iHashCode4) * 31) + this.mFirstCharacterRTLState) * 31) + (this.mIsAutoFontSize ? 1 : 0)) * 31) + Float.floatToIntBits(this.mAutoFontSizeMinSize)) * 31) + Float.floatToIntBits(this.mAutoFontSizeMaxSize)) * 31) + Float.floatToIntBits(this.mAutoFontSizeStepGranularity)) * 31;
        float[] fArr = this.mAutoFontSizePresetSizes;
        if (fArr != null) {
            iHashCode5 = fArr.hashCode();
        }
        return (((((iFloatToIntBits4 + iHashCode5) * 31) + this.mTextSingleLineVerticalAlign) & ((this.mHasValidTypeface ? 1 : 0) + 31)) * 31) + (this.mHyphen ? 1 : 0);
    }

    public void setFontFamily(String str) {
        this.mFontFamily = str;
    }

    public void setFontSize(float f) {
        this.mFontSize = f;
    }

    public void setFontStyle(int i) {
        this.mFontStyle = i;
    }

    public void setFontWeight(int i) {
        this.mFontWeight = i;
    }

    public void setHasImageSpan(boolean z) {
        this.mHasImageSpan = z;
    }

    public void setHasInlineViewSpan(boolean z) {
        this.mHasInlineViewSpan = z;
    }

    public void setHasValidTypeface(boolean z) {
        this.mHasValidTypeface = z;
    }

    public void setHyphen(boolean z) {
        this.mHyphen = z;
    }

    public void setIncludePadding(boolean z) {
        this.mIncludePadding = z;
    }

    public void setIsBoringSpan(boolean z) {
        this.mIsBoringSpan = z;
    }

    public void setLetterSpacing(float f) {
        this.mLetterSpacing = f;
    }

    public void setLineHeight(float f) {
        this.mLineHeight = f;
    }

    public void setLineSpacing(float f) {
        this.mLineSpacing = f;
    }

    public void setMaxLineCount(int i) {
        this.mMaxLineCount = i;
    }

    public void setMaxTextLength(int i) {
        this.mMaxTextLength = i;
    }

    public void setTextAlign(int i) {
        this.mTextAlign = i;
    }

    public void setTextOverflow(int i) {
        this.mTextOverflow = i;
    }

    public void setTextShadow(ShadowData shadowData) {
        this.mTextShadow = shadowData;
    }

    public void setTextStrokeColor(int i) {
        this.mTextStrokeColor = i;
    }

    public void setTextStrokeWidth(float f) {
        this.mTextStrokeWidth = f;
    }

    public void setWhiteSpace(int i) {
        this.mWhiteSpace = i;
    }

    public void setFontColor(int i) {
        this.mFontColor = Integer.valueOf(i);
    }

    private boolean fontColorEquals(Integer num) {
        Integer num2 = this.mFontColor;
        if (num2 != null && num != null) {
            return num2.equals(num);
        }
        if (num2 != null || num != null) {
            return false;
        }
        return true;
    }

    public Layout.Alignment getLayoutAlignment(boolean z) {
        int i = this.mTextAlign;
        if (i == 0) {
            int i2 = this.mDirection;
            if (i2 == 0) {
                if (z) {
                    return Layout.Alignment.ALIGN_OPPOSITE;
                }
                return Layout.Alignment.ALIGN_NORMAL;
            }
            if (i2 == 3) {
                return Layout.Alignment.ALIGN_NORMAL;
            }
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        if (i == 2) {
            int i3 = this.mDirection;
            if (i3 == 0) {
                if (z) {
                    return Layout.Alignment.ALIGN_NORMAL;
                }
                return Layout.Alignment.ALIGN_OPPOSITE;
            }
            if (i3 == 3) {
                return Layout.Alignment.ALIGN_OPPOSITE;
            }
            return Layout.Alignment.ALIGN_NORMAL;
        }
        if (i == 1) {
            return Layout.Alignment.ALIGN_CENTER;
        }
        return Layout.Alignment.ALIGN_NORMAL;
    }

    public void setAutoFontSize(ReadableArray readableArray) {
        if (readableArray != null && readableArray.size() == 4) {
            this.mIsAutoFontSize = readableArray.getBoolean(0);
            this.mAutoFontSizeMinSize = (float) readableArray.getDouble(1);
            this.mAutoFontSizeMaxSize = (float) readableArray.getDouble(2);
            this.mAutoFontSizeStepGranularity = (float) readableArray.getDouble(3);
            return;
        }
        this.mIsAutoFontSize = false;
    }

    public void setAutoFontSizePresetSizes(ReadableArray readableArray) {
        if (readableArray != null && readableArray.size() != 0) {
            this.mAutoFontSizePresetSizes = new float[readableArray.size()];
            for (int i = 0; i < readableArray.size(); i++) {
                this.mAutoFontSizePresetSizes[i] = (float) readableArray.getDouble(i);
            }
            return;
        }
        this.mAutoFontSizePresetSizes = null;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof TextAttributes)) {
            return false;
        }
        TextAttributes textAttributes = (TextAttributes) obj;
        if (this.mMaxLineCount != textAttributes.mMaxLineCount || this.mMaxTextLength != textAttributes.mMaxTextLength || !fontColorEquals(textAttributes.mFontColor) || this.mTextAlign != textAttributes.mTextAlign || this.mTextVerticalAlign != textAttributes.mTextVerticalAlign || this.mFontWeight != textAttributes.mFontWeight || this.mFontStyle != textAttributes.mFontStyle || this.mWhiteSpace != textAttributes.mWhiteSpace || this.mTextOverflow != textAttributes.mTextOverflow || this.mLineHeight != textAttributes.mLineHeight || this.mLetterSpacing != textAttributes.mLetterSpacing || this.mLineSpacing != textAttributes.mLineSpacing || this.mFontSize != textAttributes.mFontSize || this.mTextIndent != textAttributes.mTextIndent || this.mBaselineShift != textAttributes.mBaselineShift || this.mHasImageSpan != textAttributes.mHasImageSpan || this.mIsBoringSpan != textAttributes.mIsBoringSpan || this.mHasInlineViewSpan != textAttributes.mHasInlineViewSpan || this.mIncludePadding != textAttributes.mIncludePadding || !TextUtils.equals(this.mFontFamily, textAttributes.mFontFamily) || this.mTextShadow != textAttributes.mTextShadow || this.mTextDecoration != textAttributes.mTextDecoration || this.mDirection != textAttributes.mDirection || this.mTextDecorationColor != textAttributes.mTextDecorationColor || this.mTextDecorationStyle != textAttributes.mTextDecorationStyle || this.mTextStrokeColor != textAttributes.mTextStrokeColor || this.mTextStrokeWidth != textAttributes.mTextStrokeWidth || this.mFirstCharacterRTLState != textAttributes.mFirstCharacterRTLState || this.mIsAutoFontSize != textAttributes.mIsAutoFontSize || this.mAutoFontSizeMinSize != textAttributes.mAutoFontSizeMinSize || this.mAutoFontSizeMaxSize != textAttributes.mAutoFontSizeMaxSize || this.mAutoFontSizeStepGranularity != textAttributes.mAutoFontSizeStepGranularity || this.mAutoFontSizePresetSizes != textAttributes.mAutoFontSizePresetSizes || this.mTextSingleLineVerticalAlign != textAttributes.mTextSingleLineVerticalAlign || this.mHasValidTypeface != textAttributes.mHasValidTypeface || this.mHyphen != textAttributes.mHyphen) {
            return false;
        }
        return true;
    }
}
