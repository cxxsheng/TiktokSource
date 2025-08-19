package com.lynx.tasm.behavior.shadow.text;

import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.shadow.MeasureMode;
import com.lynx.tasm.behavior.shadow.MeasureUtils;
import com.lynx.tasm.behavior.ui.text.AbsInlineImageSpan;
import java.text.Bidi;

/* loaded from: classes46.dex */
public class TextRenderer {
    public static final BoringLayout.Metrics UNKNOWN_BORING = new BoringLayout.Metrics();
    public float mCacheMaxWidth = -1.0f;
    public int mEllipsisCount;
    public boolean mHasEllipsis;
    public final TextRendererKey mKey;
    public Layout mTextLayout;
    public float mTextTranslateOffset;
    public float mTextTranslateTopOffset;
    public Typeface mTypeface;

    public static class TextContextDescriptor {
        public float mDesiredWidth;
        public int mEllipsizedLines;
        public int mEllipsizedMode;
        public boolean mShouldBeSingleLine;
        public CharSequence mSpan;
        public TextPaint mTextPaint;
    }

    public int getEllipsisCount() {
        return this.mEllipsisCount;
    }

    public Layout getTextLayout() {
        return this.mTextLayout;
    }

    public int getTextLayoutWidth() {
        return this.mTextLayout.getWidth();
    }

    public PointF getTextTranslateOffset() {
        return new PointF(this.mTextTranslateOffset, this.mTextTranslateTopOffset);
    }

    private float getDesiredWidth() {
        TextRendererKey textRendererKey = this.mKey;
        MeasureMode measureMode = textRendererKey.widthMode;
        if (measureMode != MeasureMode.EXACTLY && measureMode != MeasureMode.AT_MOST) {
            return 32767.0f;
        }
        return textRendererKey.width;
    }

    private CharSequence getUsedSpanClippedWithMaxLength() {
        CharSequence span = this.mKey.getSpan();
        int i = this.mKey.getAttributes().mMaxTextLength;
        int length = span.length();
        if (i != -1 && i < length) {
            return getEllipsizedSpan((SpannableStringBuilder) span, i);
        }
        return span;
    }

    private boolean shouldBeSingleLine() {
        if (this.mKey.getAttributes().mWhiteSpace == 1 || this.mKey.getAttributes().mMaxLineCount == 1) {
            return true;
        }
        return false;
    }

    public int getLineCount() {
        int maxLineCount = this.mKey.getAttributes().getMaxLineCount();
        if (maxLineCount != -1 && maxLineCount <= this.mTextLayout.getLineCount()) {
            return maxLineCount;
        }
        return this.mTextLayout.getLineCount();
    }

    private void calcTextTranslateTopOffset() {
        this.mTextTranslateTopOffset = 0.0f;
        if (isNeedCalcOffsetForLineHeight()) {
            this.mTextTranslateTopOffset = TextHelper.calcTextTranslateTopOffsetAndAdjustFontMetric((int) Math.ceil(this.mKey.getAttributes().getLineHeight()), this.mTextLayout.getPaint().getFontMetricsInt(), this.mKey.getAttributes().isIncludePadding());
        }
    }

    private int getCurrentFontSize() {
        int fontSize = (int) this.mKey.getAttributes().getFontSize();
        AbsoluteSizeSpan[] absoluteSizeSpanArr = (AbsoluteSizeSpan[]) ((Spanned) this.mKey.getSpan()).getSpans(0, this.mKey.getSpan().length(), AbsoluteSizeSpan.class);
        for (int i = 0; i < absoluteSizeSpanArr.length; i++) {
            if (fontSize < absoluteSizeSpanArr[i].getSize()) {
                fontSize = absoluteSizeSpanArr[i].getSize();
            }
        }
        return fontSize;
    }

    private int getEllipsizedMode() {
        boolean z;
        int i;
        if (this.mKey.getAttributes().mTextOverflow == 1) {
            z = true;
        } else {
            z = false;
        }
        if (this.mKey.getAttributes().mWhiteSpace == 1) {
            i = 1;
        } else {
            i = this.mKey.getAttributes().mMaxLineCount;
        }
        if (z) {
            if (i != -1) {
                return 0;
            }
            return 1;
        }
        return -1;
    }

    private boolean isTextTruncated() {
        if (this.mTextLayout.getLineCount() > getLineCount()) {
            return true;
        }
        Layout layout = this.mTextLayout;
        if (layout.getEllipsisCount(layout.getLineCount() - 1) > 0) {
            return true;
        }
        Layout layout2 = this.mTextLayout;
        if (layout2.getLineEnd(layout2.getLineCount() - 1) < this.mTextLayout.getText().length()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int getLayoutWidth() {
        /*
            r3 = this;
            com.lynx.tasm.behavior.shadow.text.TextRendererKey r0 = r3.mKey
            com.lynx.tasm.behavior.shadow.MeasureMode r1 = r0.widthMode
            com.lynx.tasm.behavior.shadow.MeasureMode r0 = com.lynx.tasm.behavior.shadow.MeasureMode.EXACTLY
            if (r1 != r0) goto L1c
            int r0 = r3.getTextLayoutWidth()
            float r2 = (float) r0
            com.lynx.tasm.behavior.shadow.text.TextRendererKey r0 = r3.mKey
            float r1 = r0.width
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 > 0) goto L1c
            double r0 = (double) r1
            double r1 = java.lang.Math.ceil(r0)
        L1a:
            int r0 = (int) r1
            return r0
        L1c:
            float r0 = r3.calculateMaxWidth()
            double r0 = (double) r0
            double r1 = java.lang.Math.ceil(r0)
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.shadow.text.TextRenderer.getLayoutWidth():int");
    }

    public boolean isEnableCache() {
        TextAttributes textAttributes = this.mKey.mBaseKey.mAttributes;
        if (textAttributes.mHasImageSpan || textAttributes.mHasInlineViewSpan) {
            return false;
        }
        Spanned spanned = (Spanned) this.mTextLayout.getText();
        EventTargetSpan[] eventTargetSpanArr = (EventTargetSpan[]) spanned.getSpans(0, spanned.length(), EventTargetSpan.class);
        LynxTextBackgroundSpan[] lynxTextBackgroundSpanArr = (LynxTextBackgroundSpan[]) spanned.getSpans(0, spanned.length(), LynxTextBackgroundSpan.class);
        if (eventTargetSpanArr != null && eventTargetSpanArr.length != 0) {
            return false;
        }
        if (lynxTextBackgroundSpanArr != null && lynxTextBackgroundSpanArr.length != 0) {
            return false;
        }
        return true;
    }

    public boolean isNeedCalcOffsetForLineHeight() {
        if (!MeasureUtils.isUndefined(this.mKey.getAttributes().getLineHeight())) {
            TextRendererKey textRendererKey = this.mKey;
            if (textRendererKey.mEnableTextBoringLayout && textRendererKey.mEnabledTextRefactor && textRendererKey.getAttributes().getWhiteSpace() == 1 && !this.mKey.getAttributes().hasImageSpan() && !this.mKey.getAttributes().hasInlineViewSpan()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean isTextContentOverflow() {
        if ((this.mKey.heightMode == MeasureMode.UNDEFINED || this.mTextLayout.getHeight() <= this.mKey.height) && calculateMaxWidth() <= this.mKey.width && !isTextTruncated()) {
            return false;
        }
        return true;
    }

    private void handleMaxWidthMode() {
        TextRendererKey textRendererKey = this.mKey;
        MeasureMode measureMode = textRendererKey.widthMode;
        MeasureMode measureMode2 = MeasureMode.EXACTLY;
        if (measureMode == measureMode2 && textRendererKey.getAttributes().getWhiteSpace() != 1) {
            return;
        }
        float fCalculateMaxWidth = calculateMaxWidth();
        if (this.mKey.getAttributes().getWhiteSpace() == 1) {
            TextRendererKey textRendererKey2 = this.mKey;
            if (textRendererKey2.widthMode == measureMode2 && textRendererKey2.width > fCalculateMaxWidth) {
                if (textRendererKey2.getAttributes().getTextOverflow() != 1) {
                    this.mTextTranslateOffset = calcTextTranslateOffset(this.mKey.width);
                    return;
                }
                return;
            }
        }
        this.mTextTranslateOffset = calcTextTranslateOffset(fCalculateMaxWidth);
    }

    private boolean isContainItalicFont() {
        if (this.mKey.getSpan().length() == 0) {
            return false;
        }
        if (this.mKey.getAttributes().getFontStyle() == 2) {
            return true;
        }
        int lineEnd = this.mTextLayout.getLineEnd(getLineCount() - 1);
        if (Build.VERSION.SDK_INT >= 28) {
            for (CustomStyleSpan customStyleSpan : (CustomStyleSpan[]) ((SpannableStringBuilder) this.mKey.getSpan()).getSpans(0, lineEnd, CustomStyleSpan.class)) {
                if (customStyleSpan.getStyle() == 2) {
                    return true;
                }
            }
        } else {
            for (StyleSpan styleSpan : (StyleSpan[]) ((SpannableStringBuilder) this.mKey.getSpan()).getSpans(0, lineEnd, StyleSpan.class)) {
                if (styleSpan.getStyle() == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    public float calculateMaxWidth() {
        float f = this.mCacheMaxWidth;
        if (f >= 0.0f) {
            return f;
        }
        this.mCacheMaxWidth = -1.0f;
        for (int i = 0; i < getLineCount(); i++) {
            this.mCacheMaxWidth = Math.max(this.mCacheMaxWidth, calculateLineWidth(i));
        }
        if (isContainItalicFont()) {
            this.mCacheMaxWidth = (float) (this.mCacheMaxWidth + ((-this.mTextLayout.getLineAscent(0)) * 0.2d));
        }
        return this.mCacheMaxWidth;
    }

    public int getTextLayoutHeight() {
        if (isNeedCalcOffsetForLineHeight()) {
            return (int) Math.ceil(this.mKey.getAttributes().getLineHeight());
        }
        int maxLineCount = this.mKey.getAttributes().getMaxLineCount();
        if (shouldBeSingleLine()) {
            maxLineCount = 1;
        } else {
            if (maxLineCount != -1) {
            }
            return this.mTextLayout.getHeight();
        }
        if (maxLineCount <= this.mTextLayout.getLineCount()) {
            return this.mTextLayout.getLineBottom(maxLineCount - 1);
        }
        return this.mTextLayout.getHeight();
    }

    private void updateSpanRectIfNeed() {
        if (this.mTextLayout.getWidth() != 0 && this.mTextLayout.getHeight() != 0) {
            Spanned spanned = (Spanned) this.mTextLayout.getText();
            for (LynxTextGradientSpan lynxTextGradientSpan : (LynxTextGradientSpan[]) spanned.getSpans(0, spanned.length(), LynxTextGradientSpan.class)) {
                int spanStart = spanned.getSpanStart(lynxTextGradientSpan);
                int spanEnd = spanned.getSpanEnd(lynxTextGradientSpan);
                if (spanStart == 0 && spanEnd == spanned.length()) {
                    float fCalculateMaxWidth = calculateMaxWidth();
                    float f = this.mTextTranslateOffset;
                    lynxTextGradientSpan.updateBounds(new Rect((int) (-f), 0, (int) ((-f) + fCalculateMaxWidth), this.mTextLayout.getHeight()));
                } else {
                    int lineForOffset = this.mTextLayout.getLineForOffset(spanStart);
                    int lineForOffset2 = this.mTextLayout.getLineForOffset(spanEnd);
                    Rect rect = new Rect();
                    for (int i = lineForOffset; i <= lineForOffset2; i++) {
                        Rect rect2 = new Rect();
                        this.mTextLayout.getLineBounds(i, rect2);
                        if (i == lineForOffset) {
                            rect2.left = Math.max(rect2.left, (int) this.mTextLayout.getPrimaryHorizontal(spanStart));
                        }
                        if (i == lineForOffset2) {
                            rect2.right = Math.min(rect2.right, (int) this.mTextLayout.getPrimaryHorizontal(spanEnd));
                        }
                        if (rect2.right != 0) {
                            rect.union(rect2);
                        }
                    }
                    lynxTextGradientSpan.updateBounds(rect);
                }
            }
            for (LynxTextBackgroundSpan lynxTextBackgroundSpan : (LynxTextBackgroundSpan[]) spanned.getSpans(0, spanned.length(), LynxTextBackgroundSpan.class)) {
                lynxTextBackgroundSpan.updateSpanPosition(this.mTextLayout);
            }
        }
    }

    private TextPaint newTextPaint(LynxContext lynxContext) {
        this.mTypeface = TextHelper.getTypeFaceFromCache(lynxContext, this.mKey.getAttributes(), null);
        return TextHelper.newTextPaint(this.mKey.getAttributes(), this.mTypeface);
    }

    private void removeAbsoluteSizeSpan(SpannableStringBuilder spannableStringBuilder) {
        for (AbsoluteSizeSpan absoluteSizeSpan : (AbsoluteSizeSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), AbsoluteSizeSpan.class)) {
            spannableStringBuilder.removeSpan(absoluteSizeSpan);
        }
    }

    private float calculateLineWidth(int i) {
        if (this.mKey.getAttributes().getLayoutAlignment() == Layout.Alignment.ALIGN_NORMAL) {
            return this.mTextLayout.getLineMax(i);
        }
        return this.mTextLayout.getLineMax(i) - this.mTextLayout.getParagraphLeft(i);
    }

    private TextContextDescriptor constructTextConstraints(LynxContext lynxContext) {
        int i;
        TextContextDescriptor textContextDescriptor = new TextContextDescriptor();
        textContextDescriptor.mTextPaint = newTextPaint(lynxContext);
        textContextDescriptor.mShouldBeSingleLine = shouldBeSingleLine();
        textContextDescriptor.mEllipsizedMode = getEllipsizedMode();
        textContextDescriptor.mSpan = getUsedSpanClippedWithMaxLength();
        textContextDescriptor.mDesiredWidth = getDesiredWidth();
        if (textContextDescriptor.mShouldBeSingleLine) {
            i = 1;
        } else {
            i = this.mKey.getAttributes().mMaxLineCount;
        }
        textContextDescriptor.mEllipsizedLines = i;
        return textContextDescriptor;
    }

    private int findLargerFontSize(int i) {
        float[] autoFontSizePresetSizes = this.mKey.getAttributes().getAutoFontSizePresetSizes();
        if (autoFontSizePresetSizes != null) {
            for (float f : autoFontSizePresetSizes) {
                if (f > i) {
                    return (int) f;
                }
            }
        } else {
            int autoFontSizeStepGranularity = (int) (i + this.mKey.getAttributes().getAutoFontSizeStepGranularity());
            if (autoFontSizeStepGranularity != i && autoFontSizeStepGranularity <= this.mKey.getAttributes().getAutoFontSizeMaxSize()) {
                return autoFontSizeStepGranularity;
            }
        }
        return -1;
    }

    private int findSmallerFontSize(int i) {
        float[] autoFontSizePresetSizes = this.mKey.getAttributes().getAutoFontSizePresetSizes();
        if (autoFontSizePresetSizes != null) {
            for (int length = autoFontSizePresetSizes.length - 1; length >= 0; length--) {
                float f = autoFontSizePresetSizes[length];
                if (f < i) {
                    return (int) f;
                }
            }
        } else {
            int autoFontSizeStepGranularity = (int) (i - this.mKey.getAttributes().getAutoFontSizeStepGranularity());
            if (autoFontSizeStepGranularity != i && autoFontSizeStepGranularity >= this.mKey.getAttributes().getAutoFontSizeMinSize()) {
                return autoFontSizeStepGranularity;
            }
        }
        return -1;
    }

    private void handleWhiteSpaceWrap(TextContextDescriptor textContextDescriptor) {
        if (this.mKey.getAttributes().mWhiteSpace != 1) {
            return;
        }
        String string = textContextDescriptor.mSpan.toString();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(textContextDescriptor.mSpan);
        int iIndexOf = string.indexOf(10);
        if (iIndexOf > 0) {
            spannableStringBuilder.delete(iIndexOf, spannableStringBuilder.length());
        }
        textContextDescriptor.mSpan = spannableStringBuilder;
        if (this.mKey.getAttributes().getTextOverflow() != 1) {
            textContextDescriptor.mDesiredWidth = 32767.0f;
        }
    }

    private void measure(LynxContext lynxContext) {
        if (this.mKey.mBaseKey.mText != null) {
            TextContextDescriptor textContextDescriptorConstructTextConstraints = constructTextConstraints(lynxContext);
            handleWhiteSpaceWrap(textContextDescriptorConstructTextConstraints);
            buildTextLayout(textContextDescriptorConstructTextConstraints, lynxContext);
            handleAutoSize(textContextDescriptorConstructTextConstraints, lynxContext);
            handleMaxWidthMode();
            handleHeightOverflowByLineCount(textContextDescriptorConstructTextConstraints, lynxContext);
            handleEllipsisBidiAndColorConvert(textContextDescriptorConstructTextConstraints, lynxContext);
            calcTextTranslateTopOffset();
            return;
        }
        throw new RuntimeException("prepareSpan() should be called!");
    }

    private float calcTextTranslateOffset(float f) {
        if (this.mTextLayout.getLineLeft(0) == 0.0f) {
            return 0.0f;
        }
        if (this.mTextLayout.getAlignment() == Layout.Alignment.ALIGN_CENTER) {
            return (-(this.mTextLayout.getWidth() - f)) / 2.0f;
        }
        if (this.mTextLayout.getAlignment() != Layout.Alignment.ALIGN_OPPOSITE && this.mTextLayout.getParagraphDirection(0) != -1 && this.mTextLayout.getParagraphAlignment(0) != Layout.Alignment.ALIGN_OPPOSITE) {
            return 0.0f;
        }
        return -(this.mTextLayout.getWidth() - f);
    }

    private boolean canUseBoringLayout(SpannableStringBuilder spannableStringBuilder) {
        TextRendererKey textRendererKey = this.mKey;
        if (!textRendererKey.mEnableTextBoringLayout || textRendererKey.getAttributes().hasInlineViewSpan() || this.mKey.getAttributes().hasImageSpan() || this.mKey.getAttributes().mDirection == 2 || this.mKey.getAttributes().mFirstCharacterRTLState == 1) {
            return false;
        }
        if (this.mKey.getAttributes().mWhiteSpace != 1 && ((this.mKey.getAttributes().getMaxLineCount() != 1 || this.mKey.getAttributes().getTextOverflow() != 1) && this.mKey.widthMode != MeasureMode.UNDEFINED)) {
            return false;
        }
        if (spannableStringBuilder.length() != 0 && ((CustomBaselineShiftSpan[]) spannableStringBuilder.getSpans(0, 1, CustomBaselineShiftSpan.class)).length != 0) {
            return false;
        }
        return true;
    }

    private void overrideTruncatedSpan(LynxContext lynxContext) {
        ForegroundColorSpan[] foregroundColorSpanArr;
        Layout layout = this.mTextLayout;
        if (layout.getEllipsisCount(layout.getLineCount() - 1) == 0 || !(this.mKey.getSpan() instanceof SpannableStringBuilder)) {
            return;
        }
        int lineCount = this.mTextLayout.getLineCount() - 1;
        int lineStart = this.mTextLayout.getLineStart(lineCount) + this.mTextLayout.getEllipsisStart(lineCount);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.mKey.getSpan());
        ForegroundColorSpan[] foregroundColorSpanArr2 = (ForegroundColorSpan[]) spannableStringBuilder.getSpans(0, 1, ForegroundColorSpan.class);
        if (foregroundColorSpanArr2 != null && foregroundColorSpanArr2.length != 0 && (foregroundColorSpanArr = (ForegroundColorSpan[]) spannableStringBuilder.getSpans(lineStart, lineStart + 1, ForegroundColorSpan.class)) != null && foregroundColorSpanArr.length != 0) {
            ForegroundColorSpan foregroundColorSpan = foregroundColorSpanArr[foregroundColorSpanArr.length - 1];
            int spanStart = spannableStringBuilder.getSpanStart(foregroundColorSpan);
            int spanEnd = spannableStringBuilder.getSpanEnd(foregroundColorSpan);
            spannableStringBuilder.removeSpan(foregroundColorSpan);
            if (spanStart < lineStart) {
                spannableStringBuilder.setSpan(foregroundColorSpan, spanStart, lineStart, 33);
            }
            spannableStringBuilder.setSpan(new ForegroundColorSpan(foregroundColorSpanArr2[0].getForegroundColor()), lineStart, spanEnd, 34);
            this.mKey.setSpan(spannableStringBuilder);
            this.mTextLayout = null;
            measure(lynxContext);
        }
    }

    public TextRenderer(LynxContext lynxContext, TextRendererKey textRendererKey) {
        this.mKey = textRendererKey;
        measure(lynxContext);
        if (textRendererKey.enableTailColorConvert && !textRendererKey.mEnabledTextRefactor) {
            overrideTruncatedSpan(lynxContext);
        }
        updateSpanRectIfNeed();
    }

    private boolean convertTailColor(SpannableStringBuilder spannableStringBuilder, int i) {
        ForegroundColorSpan[] foregroundColorSpanArr = (ForegroundColorSpan[]) spannableStringBuilder.getSpans(0, 1, ForegroundColorSpan.class);
        if (foregroundColorSpanArr == null || foregroundColorSpanArr.length == 0) {
            return false;
        }
        spannableStringBuilder.setSpan(new ForegroundColorSpan(foregroundColorSpanArr[0].getForegroundColor()), i, spannableStringBuilder.length(), 17);
        return true;
    }

    private void insertDirectionMark(SpannableStringBuilder spannableStringBuilder, int i) {
        if (i >= 0 && i <= spannableStringBuilder.length()) {
            if (this.mKey.getAttributes().getDirectionHeuristic() == TextDirectionHeuristics.LTR) {
                spannableStringBuilder.insert(i, "\u200e");
            } else {
                if (this.mKey.getAttributes().getDirectionHeuristic() != TextDirectionHeuristics.RTL) {
                    return;
                }
                spannableStringBuilder.insert(i, "\u200f");
            }
        }
    }

    private boolean isInlineElementAtChar(int i, SpannableStringBuilder spannableStringBuilder) {
        if (i >= spannableStringBuilder.length()) {
            return false;
        }
        int i2 = i + 1;
        if (((AbsInlineImageSpan[]) spannableStringBuilder.getSpans(i, i2, AbsInlineImageSpan.class)).length <= 0 && ((NativeLayoutNodeSpan[]) spannableStringBuilder.getSpans(i, i2, NativeLayoutNodeSpan.class)).length <= 0) {
            return false;
        }
        return true;
    }

    public CharSequence getEllipsizedSpan(SpannableStringBuilder spannableStringBuilder, int i) {
        SpannableStringBuilder spannableStringBuilder2 = (SpannableStringBuilder) spannableStringBuilder.subSequence(0, Math.min(spannableStringBuilder.length(), Math.max(0, i)));
        if (this.mKey.getAttributes().getDirectionHeuristic() == TextDirectionHeuristics.LTR) {
            spannableStringBuilder2.append((CharSequence) "\u200e");
        } else if (this.mKey.getAttributes().getDirectionHeuristic() == TextDirectionHeuristics.RTL) {
            spannableStringBuilder2.append((CharSequence) "\u200f");
        }
        spannableStringBuilder2.append((CharSequence) "…");
        return spannableStringBuilder2;
    }

    private void handleEllipsisBidiAndColorConvert(TextContextDescriptor textContextDescriptor, LynxContext lynxContext) {
        if (textContextDescriptor.mEllipsizedMode != -1) {
            if (this.mKey.getAttributes().getDirectionHeuristic() == TextDirectionHeuristics.FIRSTSTRONG_LTR && !this.mKey.enableTailColorConvert) {
                return;
            }
            int lineCount = this.mTextLayout.getLineCount() - 1;
            int ellipsisCount = this.mTextLayout.getEllipsisCount(lineCount);
            this.mEllipsisCount = ellipsisCount;
            if (ellipsisCount <= 0) {
                return;
            }
            int lineStart = this.mTextLayout.getLineStart(lineCount) + this.mTextLayout.getEllipsisStart(lineCount);
            boolean zConvertTailColor = false;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.mTextLayout.getText().subSequence(0, lineStart + 1));
            if (this.mKey.enableTailColorConvert) {
                zConvertTailColor = convertTailColor(spannableStringBuilder, lineStart);
            }
            if (this.mKey.getAttributes().getDirectionHeuristic() != TextDirectionHeuristics.FIRSTSTRONG_LTR) {
                insertDirectionMark(spannableStringBuilder, lineStart);
            } else if (!zConvertTailColor) {
                return;
            }
            textContextDescriptor.mSpan = spannableStringBuilder;
            textContextDescriptor.mEllipsizedMode = -1;
            int lineCount2 = this.mTextLayout.getLineCount();
            buildTextLayout(textContextDescriptor, lynxContext);
            ensureSameLineCount(textContextDescriptor, lynxContext, lineCount2);
        }
    }

    private void handleHeightOverflowByLineCount(TextContextDescriptor textContextDescriptor, LynxContext lynxContext) {
        if (textContextDescriptor.mEllipsizedMode != -1 && this.mKey.heightMode != MeasureMode.UNDEFINED && this.mTextLayout.getHeight() > this.mKey.height && !textContextDescriptor.mShouldBeSingleLine) {
            int lineCount = this.mTextLayout.getLineCount() - 1;
            while (lineCount > 0 && this.mTextLayout.getLineBottom(lineCount) > this.mKey.height) {
                lineCount--;
            }
            textContextDescriptor.mEllipsizedLines = lineCount + 1;
            textContextDescriptor.mEllipsizedMode = 0;
            buildTextLayout(textContextDescriptor, lynxContext);
        }
    }

    private void handleAutoSize(TextContextDescriptor textContextDescriptor, LynxContext lynxContext) {
        if (this.mKey.getAttributes().getIsAutoFontSize()) {
            TextRendererKey textRendererKey = this.mKey;
            MeasureMode measureMode = textRendererKey.widthMode;
            MeasureMode measureMode2 = MeasureMode.UNDEFINED;
            if (measureMode != measureMode2) {
                if (Build.VERSION.SDK_INT < 24 && !textRendererKey.getAttributes().isBoringSpan()) {
                    return;
                }
                boolean zIsTextContentOverflow = isTextContentOverflow();
                int currentFontSize = getCurrentFontSize();
                if (zIsTextContentOverflow) {
                    if (!MeasureUtils.isUndefined(this.mKey.getAttributes().getLineHeight())) {
                        TextRendererKey textRendererKey2 = this.mKey;
                        if (textRendererKey2.heightMode != measureMode2 && textRendererKey2.getAttributes().getLineHeight() > this.mKey.height && !isTextTruncated()) {
                            return;
                        }
                    }
                    do {
                        currentFontSize = findSmallerFontSize(currentFontSize);
                        if (currentFontSize >= 0) {
                            buildTextLayoutForAutoSize(currentFontSize, textContextDescriptor, lynxContext);
                        } else {
                            return;
                        }
                    } while (isTextContentOverflow());
                    return;
                }
                while (true) {
                    int iFindLargerFontSize = findLargerFontSize(currentFontSize);
                    if (iFindLargerFontSize >= 0) {
                        buildTextLayoutForAutoSize(iFindLargerFontSize, textContextDescriptor, lynxContext);
                        if (isTextContentOverflow()) {
                            buildTextLayoutForAutoSize(currentFontSize, textContextDescriptor, lynxContext);
                            return;
                        }
                        currentFontSize = iFindLargerFontSize;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    private void buildTextLayout(TextContextDescriptor textContextDescriptor, LynxContext lynxContext) {
        Layout.Alignment layoutAlignment;
        boolean z;
        BoringLayout.Metrics metricsIsBoring;
        if ((this.mKey.getAttributes().mTextAlign == 0 || this.mKey.getAttributes().mTextAlign == 2) && this.mKey.getAttributes().mDirection == 0) {
            if (this.mKey.getAttributes().mFirstCharacterRTLState != 0) {
                TextAttributes attributes = this.mKey.getAttributes();
                if (this.mKey.getAttributes().mFirstCharacterRTLState == 1) {
                    z = true;
                } else {
                    z = false;
                }
                layoutAlignment = attributes.getLayoutAlignment(z);
            } else {
                layoutAlignment = this.mKey.getAttributes().getLayoutAlignment(!new Bidi(textContextDescriptor.mSpan.toString(), -2).baseIsLeftToRight());
            }
        } else {
            layoutAlignment = this.mKey.getAttributes().getLayoutAlignment();
        }
        if (canUseBoringLayout((SpannableStringBuilder) textContextDescriptor.mSpan) && (metricsIsBoring = BoringLayout.isBoring(textContextDescriptor.mSpan, textContextDescriptor.mTextPaint)) != null) {
            this.mTextLayout = generateBoringLayout(textContextDescriptor, layoutAlignment, metricsIsBoring);
        } else {
            int i = Build.VERSION.SDK_INT;
            StaticLayout.Builder builderGenerateLayoutBuilder = generateLayoutBuilder(textContextDescriptor.mSpan, layoutAlignment, textContextDescriptor.mTextPaint, textContextDescriptor.mDesiredWidth);
            if (textContextDescriptor.mEllipsizedMode == 0) {
                builderGenerateLayoutBuilder.setEllipsize(TextUtils.TruncateAt.END).setEllipsizedWidth((int) Math.floor(textContextDescriptor.mDesiredWidth)).setMaxLines(textContextDescriptor.mEllipsizedLines);
            }
            int i2 = textContextDescriptor.mEllipsizedLines;
            if (i2 > 0) {
                builderGenerateLayoutBuilder.setMaxLines(i2);
            }
            if (textContextDescriptor.mShouldBeSingleLine) {
                builderGenerateLayoutBuilder.setMaxLines(1);
            }
            if (this.mKey.getAttributes().mTextAlign == 5 && !this.mKey.getAttributes().hasInlineViewSpan() && i >= 26) {
                builderGenerateLayoutBuilder.setJustificationMode(1);
            }
            if (this.mKey.getAttributes().getHyphen()) {
                builderGenerateLayoutBuilder.setHyphenationFrequency(2);
                builderGenerateLayoutBuilder.setBreakStrategy(1);
            }
            StaticLayout staticLayoutBuild = builderGenerateLayoutBuilder.build();
            this.mTextLayout = staticLayoutBuild;
            if (textContextDescriptor.mEllipsizedMode == 0) {
                int lineCount = staticLayoutBuild.getLineCount() - 1;
                if (i <= 28 && ((this.mKey.getAttributes().hasImageSpan() || this.mKey.getAttributes().hasInlineViewSpan()) && this.mTextLayout.getEllipsisCount(lineCount) > 0)) {
                    int lineStart = (this.mTextLayout.getLineStart(lineCount) + this.mTextLayout.getEllipsisStart(lineCount)) - 1;
                    if (isInlineElementAtChar(lineStart, (SpannableStringBuilder) textContextDescriptor.mSpan)) {
                        CharSequence ellipsizedSpan = getEllipsizedSpan((SpannableStringBuilder) textContextDescriptor.mSpan, lineStart + 1);
                        textContextDescriptor.mSpan = ellipsizedSpan;
                        this.mTextLayout = generateLayoutBuilder(ellipsizedSpan, layoutAlignment, textContextDescriptor.mTextPaint, textContextDescriptor.mDesiredWidth).build();
                    }
                }
                Layout layout = this.mTextLayout;
                if (layout.getLineWidth(layout.getLineCount() - 1) > textContextDescriptor.mDesiredWidth) {
                    Layout layout2 = this.mTextLayout;
                    if (layout2.getEllipsisCount(layout2.getLineCount() - 1) > 0) {
                        StaticLayout.Builder builderGenerateLayoutBuilder2 = generateLayoutBuilder(textContextDescriptor.mSpan, layoutAlignment, textContextDescriptor.mTextPaint, textContextDescriptor.mDesiredWidth);
                        builderGenerateLayoutBuilder2.setMaxLines(textContextDescriptor.mEllipsizedLines);
                        builderGenerateLayoutBuilder2.setEllipsize(TextUtils.TruncateAt.END);
                        double dFloor = Math.floor(textContextDescriptor.mDesiredWidth) * 2.0d;
                        Layout layout3 = this.mTextLayout;
                        builderGenerateLayoutBuilder2.setEllipsizedWidth((int) (dFloor - layout3.getLineWidth(layout3.getLineCount() - 1)));
                        this.mTextLayout = builderGenerateLayoutBuilder2.build();
                    }
                }
            }
        }
        this.mCacheMaxWidth = -1.0f;
    }

    private void buildTextLayoutForAutoSize(int i, TextContextDescriptor textContextDescriptor, LynxContext lynxContext) {
        removeAbsoluteSizeSpan((SpannableStringBuilder) textContextDescriptor.mSpan);
        textContextDescriptor.mTextPaint.setTextSize(i);
        buildTextLayout(textContextDescriptor, lynxContext);
    }

    private void ensureSameLineCount(TextContextDescriptor textContextDescriptor, LynxContext lynxContext, int i) {
        if (this.mTextLayout.getLineCount() <= i) {
            return;
        }
        while (this.mTextLayout.getLineCount() > i) {
            int i2 = 2;
            if (textContextDescriptor.mSpan.length() >= 2) {
                CharSequence charSequence = textContextDescriptor.mSpan;
                if (!Character.isLowSurrogate(charSequence.charAt(charSequence.length() - 2)) || textContextDescriptor.mSpan.length() <= 2) {
                    i2 = 1;
                }
                CharSequence charSequence2 = textContextDescriptor.mSpan;
                textContextDescriptor.mSpan = ((SpannableStringBuilder) charSequence2).delete((charSequence2.length() - 1) - i2, textContextDescriptor.mSpan.length() - 1);
                buildTextLayout(textContextDescriptor, lynxContext);
            } else {
                return;
            }
        }
    }

    private Layout generateBoringLayout(TextContextDescriptor textContextDescriptor, Layout.Alignment alignment, BoringLayout.Metrics metrics) {
        if (textContextDescriptor.mEllipsizedMode == 0) {
            return BoringLayout.make(textContextDescriptor.mSpan, textContextDescriptor.mTextPaint, (int) Math.floor(textContextDescriptor.mDesiredWidth), alignment, 1.0f, this.mKey.getAttributes().mLineSpacing, metrics, this.mKey.getAttributes().isIncludePadding(), TextUtils.TruncateAt.END, (int) Math.floor(textContextDescriptor.mDesiredWidth));
        }
        return BoringLayout.make(textContextDescriptor.mSpan, textContextDescriptor.mTextPaint, (int) Math.floor(textContextDescriptor.mDesiredWidth), alignment, 1.0f, this.mKey.getAttributes().mLineSpacing, metrics, this.mKey.getAttributes().isIncludePadding());
    }

    private StaticLayout.Builder generateLayoutBuilder(CharSequence charSequence, Layout.Alignment alignment, TextPaint textPaint, float f) {
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, (int) Math.floor(f));
        builderObtain.setAlignment(alignment);
        builderObtain.setLineSpacing(this.mKey.getAttributes().mLineSpacing, 1.0f);
        builderObtain.setIncludePad(this.mKey.getAttributes().mIncludePadding);
        builderObtain.setTextDirection(this.mKey.getAttributes().getDirectionHeuristic());
        builderObtain.setBreakStrategy(this.mKey.wordBreakStrategy);
        if (Build.VERSION.SDK_INT >= 28) {
            builderObtain.setUseLineSpacingFromFallbacks(true);
        }
        return builderObtain;
    }
}
