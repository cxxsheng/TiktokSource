package com.lynx.tasm.behavior.shadow.text;

import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.LeadingMarginSpan;
import android.text.style.MetricAffectingSpan;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.shadow.AlignContext;
import com.lynx.tasm.behavior.shadow.AlignParam;
import com.lynx.tasm.behavior.shadow.CustomMeasureFunc;
import com.lynx.tasm.behavior.shadow.LayoutNode;
import com.lynx.tasm.behavior.shadow.MeasureContext;
import com.lynx.tasm.behavior.shadow.MeasureMode;
import com.lynx.tasm.behavior.shadow.MeasureOutput;
import com.lynx.tasm.behavior.shadow.MeasureParam;
import com.lynx.tasm.behavior.shadow.MeasureResult;
import com.lynx.tasm.behavior.shadow.MeasureUtils;
import com.lynx.tasm.behavior.shadow.NativeLayoutNodeRef;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode;
import com.lynx.tasm.behavior.shadow.text.TypefaceCache;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.fontface.FontFaceManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes46.dex */
public class TextShadowNode extends BaseTextShadowNode implements CustomMeasureFunc {
    public int mEllipsisCount;
    public boolean mEnableFullJustify;
    public boolean mEnableTailColorConvert;
    public boolean mIsCalcAscenderAndDescender;
    public boolean mIsCalcXHeight;
    public MeasureContext mMeasureContext;
    public MeasureParam mMeasureParam;
    public TextRenderer mRenderer;
    public CharSequence mSpannableString;
    public CharSequence mTruncatedSpannableString;
    public InlineTruncationShadowNode mTruncationShadowNode;
    public CharSequence mTruncationSpannableString;
    public float mMaxXHeight = Float.MIN_VALUE;
    public float mMinAscender = Float.MAX_VALUE;
    public float mMaxDescender = Float.MIN_VALUE;

    private boolean isNeedCalcAscenderAndDescender(int i) {
        return i == 5 || i == 8 || i == 4 || i == 7 || i == 11;
    }

    private boolean isNeedCalcXHeight(int i) {
        return i == 6;
    }

    public boolean isLayoutEventContainTextSize() {
        return true;
    }

    @Override // com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode
    public boolean isParagraph() {
        return true;
    }

    public TextRenderer getTextRenderer() {
        return this.mRenderer;
    }

    private SpannableStringBuilder getSpannableStringAfterMeasure() {
        CharSequence charSequence = this.mTruncatedSpannableString;
        if (charSequence == null) {
            charSequence = this.mSpannableString;
        }
        return (SpannableStringBuilder) charSequence;
    }

    private void initMeasureFunction() {
        if (!isVirtual()) {
            setCustomMeasureFunc(this);
        }
    }

    public int getEllipsisCount() {
        int i = this.mEllipsisCount;
        if (i == 0) {
            return this.mRenderer.getEllipsisCount();
        }
        return i;
    }

    public int getSpannableStringLength() {
        CharSequence charSequence = this.mSpannableString;
        if (charSequence == null) {
            return 0;
        }
        return charSequence.length();
    }

    @Override // com.lynx.tasm.behavior.shadow.LayoutNode
    public void onLayoutBefore() {
        if (!isVirtual()) {
            this.mRenderer = null;
            this.mTruncationSpannableString = null;
            prepareSpan();
        }
    }

    public TextShadowNode() {
        initMeasureFunction();
    }

    private void prepareTruncationSpan() {
        this.mTruncationShadowNode = null;
        int i = 0;
        while (true) {
            if (i >= getChildCount()) {
                break;
            }
            if (getChildAt(i) instanceof InlineTruncationShadowNode) {
                this.mTruncationShadowNode = (InlineTruncationShadowNode) getChildAt(i);
                break;
            }
            i++;
        }
        if (this.mTruncationShadowNode != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            this.mTruncationSpannableString = spannableStringBuilder;
            buildSpannableString(spannableStringBuilder, this.mTruncationShadowNode);
            getTextAttributes().setTextOverflow(0);
        }
    }

    private void setTextAlignFromInlineText() {
        ShadowNode childAt = this;
        int i = 3;
        while (childAt.getChildCount() > 0) {
            childAt = childAt.getChildAt(0);
            if (!(childAt instanceof InlineTextShadowNode)) {
                break;
            }
            int textAlign = ((BaseTextShadowNode) childAt).getTextAttributes().getTextAlign();
            if (textAlign != 3) {
                i = textAlign;
            }
        }
        if (i != 3) {
            getTextAttributes().setTextAlign(i);
        }
    }

    @Override // com.lynx.tasm.behavior.shadow.ShadowNode
    public Object getExtraBundle() {
        if (this.mRenderer == null) {
            return null;
        }
        TextHelper.dispatchLayoutEvent(this);
        TextUpdateBundle textUpdateBundleCreateNewUpdateBundle = createNewUpdateBundle();
        textUpdateBundleCreateNewUpdateBundle.setTextTranslateOffset(this.mRenderer.getTextTranslateOffset());
        textUpdateBundleCreateNewUpdateBundle.setNeedDrawStroke(this.mNeedDrawStroke);
        textUpdateBundleCreateNewUpdateBundle.setOriginText(this.mSpannableString);
        this.mRenderer = null;
        return textUpdateBundleCreateNewUpdateBundle;
    }

    public boolean isBoringSpan() {
        if (((getChildCount() != 1 || !(getChildAt(0) instanceof RawTextShadowNode)) && (getChildCount() != 0 || this.mText == null)) || !MeasureUtils.isUndefined(getTextAttributes().mLineHeight)) {
            return false;
        }
        return true;
    }

    public TextUpdateBundle createNewUpdateBundle() {
        HashSet hashSet;
        boolean z;
        if (!getTextAttributes().hasInlineViewSpan() && this.mTruncationShadowNode == null) {
            hashSet = null;
        } else {
            hashSet = new HashSet();
            getNativeNodeTruncatedMap(this.mRenderer.getTextLayout().getText(), hashSet, this.mSpannableString.length() - this.mEllipsisCount);
            InlineTruncationShadowNode inlineTruncationShadowNode = this.mTruncationShadowNode;
            if (inlineTruncationShadowNode != null && this.mEllipsisCount == 0) {
                getTruncatedNativeNodeInTruncationShadowNode(inlineTruncationShadowNode, hashSet);
            }
        }
        Layout textLayout = this.mRenderer.getTextLayout();
        boolean z2 = getTextAttributes().mHasImageSpan;
        if (this.mEnableFullJustify && getTextAttributes().getTextAlign() == 5) {
            z = true;
        } else {
            z = false;
        }
        return new TextUpdateBundle(textLayout, z2, hashSet, z);
    }

    public void prepareSpan() {
        if (!isTextRefactorEnabled()) {
            setTextAlignFromInlineText();
        }
        boolean zIsBoringSpan = isBoringSpan();
        getTextAttributes().setIsBoringSpan(zIsBoringSpan);
        if (zIsBoringSpan) {
            if (getChildCount() == 0) {
                this.mSpannableString = getCharSequence(this.mText, false);
            } else {
                RawTextShadowNode rawTextShadowNode = (RawTextShadowNode) getChildAt(0);
                this.mSpannableString = getCharSequence(rawTextShadowNode.getText(), rawTextShadowNode.isPseudo());
            }
            if (this.mSpannableString == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append(this.mSpannableString);
            buildStyledSpan(0, this.mSpannableString.length(), arrayList);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((BaseTextShadowNode.SetSpanOperation) it.next()).execute(spannableStringBuilder);
            }
            this.mSpannableString = spannableStringBuilder;
            return;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        this.mSpannableString = spannableStringBuilder2;
        buildSpannableString(spannableStringBuilder2, this);
        prepareTruncationSpan();
        setFontMetricForVerticalAlign();
    }

    public void setFontMetricForVerticalAlign() {
        float f;
        this.mMinAscender = Float.MAX_VALUE;
        this.mMaxDescender = Float.MIN_VALUE;
        this.mMaxXHeight = Float.MIN_VALUE;
        if (this.mIsCalcAscenderAndDescender || this.mIsCalcXHeight) {
            calcFontMetricForVerticalAlign(this);
        }
        if (getTextAttributes().mLineHeight == 1.0E21f) {
            f = 0.0f;
        } else {
            f = getTextAttributes().mLineHeight;
        }
        BaselineShiftCalculator baselineShiftCalculator = new BaselineShiftCalculator(Arrays.asList(Float.valueOf(this.mMinAscender), Float.valueOf(this.mMaxDescender), Float.valueOf(this.mMaxXHeight), Float.valueOf(f)));
        initBaselineShiftSpan(this.mSpannableString, baselineShiftCalculator);
        CharSequence charSequence = this.mTruncationSpannableString;
        if (charSequence != null) {
            initBaselineShiftSpan(charSequence, baselineShiftCalculator);
        }
    }

    @Override // com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode
    @LynxProp(defaultFloat = 1.0E21f, name = "line-height")
    public void setLineHeight(float f) {
        setLineHeightInternal(f);
    }

    @LynxProp(name = "-x-auto-font-size-preset-sizes")
    public void setAutoFontSizePresetSizes(ReadableArray readableArray) {
        getTextAttributes().setAutoFontSizePresetSizes(readableArray);
    }

    @LynxProp(name = "tail-color-convert")
    public void setEnableTailColorConvert(boolean z) {
        this.mEnableTailColorConvert = z;
        markDirty();
    }

    public static class WeakTypefaceListener implements TypefaceCache.TypefaceListener {
        public WeakReference<ShadowNode> mReference;

        public WeakTypefaceListener(ShadowNode shadowNode) {
            this.mReference = new WeakReference<>(shadowNode);
        }

        @Override // com.lynx.tasm.behavior.shadow.text.TypefaceCache.TypefaceListener
        public void onTypefaceUpdate(Typeface typeface, int i) {
            ShadowNode shadowNode = this.mReference.get();
            if (shadowNode != null && !shadowNode.isDestroyed()) {
                if (shadowNode instanceof TextShadowNode) {
                    ((BaseTextShadowNode) shadowNode).getTextAttributes().setHasValidTypeface(true);
                }
                shadowNode.markDirty();
            }
        }
    }

    public boolean isBindEvent(String str) {
        Map<String, EventsListener> map = this.mEvents;
        if (map != null && map.containsKey(str)) {
            return true;
        }
        return false;
    }

    @LynxProp(name = "-x-auto-font-size")
    public void setAutoFontSize(ReadableArray readableArray) {
        getTextAttributes().setAutoFontSize(readableArray);
        markDirty();
    }

    @LynxProp(name = "enable-full-justify")
    public void setEnableFullJustify(boolean z) {
        if (this.mEnableFullJustify != z) {
            markDirty();
            this.mEnableFullJustify = z;
        }
    }

    private boolean isTruncationWidthSmallerThanConstraintWidth(Layout layout) {
        if (layout.getLineCount() != 1 || layout.getLineEnd(0) != layout.getText().length()) {
            return false;
        }
        return true;
    }

    @LynxProp(name = "hyphens")
    public void setHyphen(int i) {
        boolean z;
        TextAttributes textAttributes = getTextAttributes();
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        textAttributes.setHyphen(z);
        markDirty();
    }

    private void resetNativeNodeIndex(BaseTextShadowNode baseTextShadowNode) {
        for (int i = 0; i < baseTextShadowNode.getChildCount(); i++) {
            ShadowNode childAt = baseTextShadowNode.getChildAt(i);
            if (childAt instanceof NativeLayoutNodeRef) {
                ((NativeLayoutNodeRef) childAt).resetNativeNodeIndex();
            } else if (childAt instanceof BaseTextShadowNode) {
                resetNativeNodeIndex((BaseTextShadowNode) childAt);
            }
        }
    }

    @LynxProp(defaultInt = 0, name = "text-single-line-vertical-align")
    public void setVerticalTextAlign(String str) {
        if ("center".equals(str)) {
            getTextAttributes().mTextSingleLineVerticalAlign = 11;
        } else if ("top".equals(str)) {
            getTextAttributes().mTextSingleLineVerticalAlign = 4;
        } else if ("bottom".equals(str)) {
            getTextAttributes().mTextSingleLineVerticalAlign = 7;
        } else {
            getTextAttributes().mTextSingleLineVerticalAlign = 0;
        }
        markDirty();
    }

    private void calcFontMetricForVerticalAlign(BaseTextShadowNode baseTextShadowNode) {
        TextPaint textPaintNewTextPaint = TextHelper.newTextPaint(getContext(), baseTextShadowNode.getTextAttributes(), null);
        if (this.mIsCalcAscenderAndDescender) {
            this.mMinAscender = Math.min(textPaintNewTextPaint.getFontMetrics().ascent, this.mMinAscender);
            this.mMaxDescender = Math.max(textPaintNewTextPaint.getFontMetrics().descent, this.mMaxDescender);
        }
        if (this.mIsCalcXHeight) {
            textPaintNewTextPaint.getTextBounds("x", 0, 1, new Rect());
            this.mMaxXHeight = Math.max(this.mMaxXHeight, r2.height());
        }
        for (int i = 0; i < baseTextShadowNode.getChildCount(); i++) {
            ShadowNode childAt = baseTextShadowNode.getChildAt(i);
            if ((childAt instanceof InlineTextShadowNode) || (childAt instanceof InlineTruncationShadowNode)) {
                calcFontMetricForVerticalAlign((BaseTextShadowNode) childAt);
            }
        }
    }

    public void setIsCalcMaxFontMetric(SpannableStringBuilder spannableStringBuilder) {
        int verticalAlign;
        boolean z;
        for (MetricAffectingSpan metricAffectingSpan : (MetricAffectingSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), MetricAffectingSpan.class)) {
            if (metricAffectingSpan instanceof AbsBaselineShiftCalculatorSpan) {
                verticalAlign = ((AbsBaselineShiftCalculatorSpan) metricAffectingSpan).getVerticalAlign();
            } else if (metricAffectingSpan instanceof InlineTextBaselineShiftSpan) {
                verticalAlign = ((InlineTextBaselineShiftSpan) metricAffectingSpan).getVerticalAlign();
            } else {
                verticalAlign = 0;
            }
            boolean z2 = true;
            if (!this.mIsCalcAscenderAndDescender && !isNeedCalcAscenderAndDescender(verticalAlign)) {
                z = false;
            } else {
                z = true;
            }
            this.mIsCalcAscenderAndDescender = z;
            if (!this.mIsCalcXHeight && !isNeedCalcXHeight(verticalAlign)) {
                z2 = false;
            }
            this.mIsCalcXHeight = z2;
        }
    }

    private void buildSpannableString(SpannableStringBuilder spannableStringBuilder, BaseTextShadowNode baseTextShadowNode) {
        ArrayList arrayList = new ArrayList();
        baseTextShadowNode.generateStyleSpan(spannableStringBuilder, arrayList);
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((BaseTextShadowNode.SetSpanOperation) arrayList.get(size)).execute(spannableStringBuilder);
        }
        setIsCalcMaxFontMetric(spannableStringBuilder);
    }

    @Override // com.lynx.tasm.behavior.shadow.CustomMeasureFunc
    public void align(AlignParam alignParam, AlignContext alignContext) {
        TextRenderer textRenderer = this.mRenderer;
        if (textRenderer == null) {
            return;
        }
        alignNativeNode(textRenderer.getTextLayout(), getSpannableStringAfterMeasure(), alignParam, alignContext, this.mRenderer.getTextTranslateOffset());
    }

    private void getTruncatedNativeNodeInTruncationShadowNode(BaseTextShadowNode baseTextShadowNode, Set set) {
        for (int i = 0; i < baseTextShadowNode.getChildCount(); i++) {
            ShadowNode childAt = baseTextShadowNode.getChildAt(i);
            if (childAt instanceof NativeLayoutNodeRef) {
                set.add(Integer.valueOf(childAt.getSignature()));
            } else if (childAt instanceof BaseTextShadowNode) {
                getTruncatedNativeNodeInTruncationShadowNode((BaseTextShadowNode) childAt, set);
            }
        }
    }

    private void updateInlineTextBackgroundSpanIndex(Spanned spanned, int i) {
        for (LynxTextBackgroundSpan lynxTextBackgroundSpan : (LynxTextBackgroundSpan[]) spanned.getSpans(i, spanned.length(), LynxTextBackgroundSpan.class)) {
            lynxTextBackgroundSpan.updateBackgroundStartEndIndex(i);
        }
        for (LynxTextBackgroundSpan lynxTextBackgroundSpan2 : (LynxTextBackgroundSpan[]) spanned.getSpans(0, i, LynxTextBackgroundSpan.class)) {
            lynxTextBackgroundSpan2.updateBackgroundEndIndex(i);
        }
    }

    private void updateNativeNodeIndex(int i, BaseTextShadowNode baseTextShadowNode) {
        for (int i2 = 0; i2 < baseTextShadowNode.getChildCount(); i2++) {
            ShadowNode childAt = baseTextShadowNode.getChildAt(i2);
            if (childAt instanceof NativeLayoutNodeRef) {
                ((NativeLayoutNodeRef) childAt).updateNativeNodeIndex(i);
            } else if (childAt instanceof BaseTextShadowNode) {
                updateNativeNodeIndex(i, (BaseTextShadowNode) childAt);
            }
        }
    }

    @Override // com.lynx.tasm.behavior.shadow.CustomMeasureFunc
    public MeasureResult measure(MeasureParam measureParam, MeasureContext measureContext) {
        this.mMeasureParam = measureParam;
        this.mMeasureContext = measureContext;
        this.mEllipsisCount = 0;
        long jMeasure = measure(this, measureParam.mWidth, measureParam.mWidthMode, measureParam.mHeight, measureParam.mHeightMode);
        return new MeasureResult(MeasureOutput.getWidth(jMeasure), MeasureOutput.getHeight(jMeasure), this.mBaseline);
    }

    private void initBaselineShiftSpan(CharSequence charSequence, BaselineShiftCalculator baselineShiftCalculator) {
        AbsBaselineShiftCalculatorSpan[] absBaselineShiftCalculatorSpanArr = (AbsBaselineShiftCalculatorSpan[]) ((SpannableStringBuilder) charSequence).getSpans(0, charSequence.length(), AbsBaselineShiftCalculatorSpan.class);
        for (int i = 0; i < absBaselineShiftCalculatorSpanArr.length; i++) {
            absBaselineShiftCalculatorSpanArr[i].setBaselineShiftCalculator(baselineShiftCalculator);
            absBaselineShiftCalculatorSpanArr[i].setEnableTextRefactor(getContext().isTextRefactorEnabled());
        }
        InlineTextBaselineShiftSpan[] inlineTextBaselineShiftSpanArr = (InlineTextBaselineShiftSpan[]) ((SpannableStringBuilder) charSequence).getSpans(0, charSequence.length(), InlineTextBaselineShiftSpan.class);
        for (int i2 = 0; i2 < inlineTextBaselineShiftSpanArr.length; i2++) {
            inlineTextBaselineShiftSpanArr[i2].setBaselineShiftCalculator(baselineShiftCalculator);
            inlineTextBaselineShiftSpanArr[i2].setLineHeight(getTextAttributes().getLineHeight());
        }
    }

    private boolean isTextOverflowAfterTruncated(CharSequence charSequence, Layout layout, int i) {
        if (layout.getLineEnd(i) < charSequence.length()) {
            return true;
        }
        return false;
    }

    private int getTruncatedLastLineIndex(TextRenderer textRenderer, float f, MeasureMode measureMode) {
        if (measureMode != MeasureMode.UNDEFINED && textRenderer.getTextLayoutHeight() > f) {
            int lineCount = textRenderer.getTextLayout().getLineCount() - 1;
            while (lineCount > 0 && r2.getLineBottom(lineCount) > f) {
                lineCount--;
            }
            return lineCount;
        }
        return textRenderer.getLineCount() - 1;
    }

    @Override // com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode
    public void buildStyledSpan(int i, int i2, List<BaseTextShadowNode.SetSpanOperation> list) {
        if (getTextAttributes().mTextIndent != null) {
            list.add(new BaseTextShadowNode.SetSpanOperation(i, i2, new LeadingMarginSpan.Standard((int) getTextAttributes().mTextIndent.getValue(getStyle().getWidth()), 0)));
        }
        super.buildStyledSpan(i, i2, list);
        if (!TextUtils.isEmpty(getTextAttributes().mFontFamily)) {
            String str = getTextAttributes().mFontFamily;
            int typefaceStyle = getTypefaceStyle();
            if (TypefaceCache.getTypeface(getContext(), str, typefaceStyle) == null) {
                FontFaceManager.getInstance().getTypeface(getContext(), str, typefaceStyle, new WeakTypefaceListener(this));
            } else {
                getTextAttributes().setHasValidTypeface(true);
            }
        }
    }

    private int findTruncationPositionIndex(int i, int i2, float f, float f2) {
        int lineEnd = this.mRenderer.getTextLayout().getLineEnd(i);
        float f3 = f - f2;
        if (this.mRenderer.getTextLayout().getLineMax(i) - this.mRenderer.getTextLayout().getLineLeft(i) <= f3) {
            return lineEnd;
        }
        Map<Integer, Float> mapCalculateLastLineGlyphWidth = calculateLastLineGlyphWidth(i, i2, lineEnd, this.mRenderer.getTextLayout());
        float fFloatValue = 0.0f;
        while (i2 < lineEnd) {
            if (mapCalculateLastLineGlyphWidth.containsKey(Integer.valueOf(i2))) {
                fFloatValue += mapCalculateLastLineGlyphWidth.get(Integer.valueOf(i2)).floatValue();
                if (fFloatValue > f3) {
                    return i2;
                }
            }
            i2++;
        }
        return lineEnd;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00cf A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b4 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.util.Map<java.lang.Integer, java.lang.Float> calculateLastLineGlyphWidth(int r8, int r9, int r10, android.text.Layout r11) {
        /*
            r7 = this;
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            float r0 = r11.getLineLeft(r8)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r2.add(r0)
            float r0 = r11.getLineRight(r8)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r2.add(r0)
        L20:
            if (r9 >= r10) goto L49
            java.lang.CharSequence r0 = r11.getText()
            char r0 = r0.charAt(r9)
            boolean r0 = java.lang.Character.isHighSurrogate(r0)
            if (r0 != 0) goto L46
            float r4 = r11.getSecondaryHorizontal(r9)
            java.lang.Float r0 = java.lang.Float.valueOf(r4)
            r2.add(r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r9)
            java.lang.Float r0 = java.lang.Float.valueOf(r4)
            r3.put(r1, r0)
        L46:
            int r9 = r9 + 1
            goto L20
        L49:
            java.util.Collections.sort(r2)
            java.util.Set r0 = r3.entrySet()
            java.util.Iterator r6 = r0.iterator()
        L54:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto Ldd
            java.lang.Object r4 = r6.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r0 = r4.getKey()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r1 = r0.intValue()
            java.lang.Object r0 = r4.getValue()
            java.lang.Float r0 = (java.lang.Float) r0
            float r5 = r0.floatValue()
            java.lang.Float r0 = java.lang.Float.valueOf(r5)
            int r4 = java.util.Collections.binarySearch(r2, r0)
            boolean r0 = r11.isRtlCharAt(r1)
            if (r0 == 0) goto L95
        L82:
            if (r4 < 0) goto Lcf
            java.lang.Object r0 = r2.get(r4)
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 < 0) goto Lae
            int r4 = r4 + (-1)
            goto L82
        L95:
            int r0 = r2.size()
            if (r4 >= r0) goto Lac
            java.lang.Object r0 = r2.get(r4)
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 > 0) goto Lac
            int r4 = r4 + 1
            goto L95
        Lac:
            if (r4 < 0) goto Lcf
        Lae:
            int r0 = r2.size()
            if (r4 >= r0) goto Lcf
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object r0 = r2.get(r4)
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            float r5 = r5 - r0
            float r0 = java.lang.Math.abs(r5)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r3.put(r1, r0)
            goto L54
        Lcf:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0 = 0
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r3.put(r1, r0)
            goto L54
        Ldd:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.shadow.text.TextShadowNode.calculateLastLineGlyphWidth(int, int, int, android.text.Layout):java.util.Map");
    }

    private void handleInlineTruncation(float f, MeasureMode measureMode, float f2, MeasureMode measureMode2) {
        MeasureParam measureParam;
        InlineTruncationShadowNode inlineTruncationShadowNode = this.mTruncationShadowNode;
        if (inlineTruncationShadowNode != null) {
            resetNativeNodeIndex(inlineTruncationShadowNode);
        }
        if (this.mTruncationSpannableString != null && this.mRenderer.isTextContentOverflow() && measureMode != MeasureMode.UNDEFINED) {
            TextRendererKey textRendererKey = new TextRendererKey(this.mTruncationSpannableString, getTextAttributes().copy(), MeasureMode.AT_MOST, measureMode2, f, f2, this.mWordBreakStrategy, this.mEnableTailColorConvert, isTextRefactorEnabled(), isTextBoringLayoutEnabled());
            MeasureContext measureContext = this.mMeasureContext;
            if (measureContext != null && (measureParam = this.mMeasureParam) != null) {
                this.mTruncationShadowNode.measureNativeNode((SpannableStringBuilder) this.mTruncationSpannableString, measureParam, measureContext);
            }
            TextRenderer renderer = TextRendererCache.cache().getRenderer(getContext(), textRendererKey);
            if (isTruncationWidthSmallerThanConstraintWidth(renderer.getTextLayout())) {
                int truncatedLastLineIndex = getTruncatedLastLineIndex(this.mRenderer, f2, measureMode2);
                if (this.mRenderer.getTextLayout().getLineEnd(truncatedLastLineIndex) == this.mSpannableString.length() && this.mRenderer.getTextLayout().getWidth() <= f) {
                    return;
                }
                float layoutWidth = renderer.getLayoutWidth();
                int lineStart = this.mRenderer.getTextLayout().getLineStart(truncatedLastLineIndex);
                int iFindTruncationPositionIndex = findTruncationPositionIndex(truncatedLastLineIndex, lineStart, f, layoutWidth);
                while (iFindTruncationPositionIndex >= lineStart) {
                    while (iFindTruncationPositionIndex > lineStart && Character.isWhitespace(this.mSpannableString.charAt(iFindTruncationPositionIndex - 1))) {
                        iFindTruncationPositionIndex--;
                    }
                    buildTextLayoutForTruncatedString(iFindTruncationPositionIndex, lineStart, f, measureMode, f2, measureMode2);
                    if (!isTextOverflowAfterTruncated(this.mTruncatedSpannableString, this.mRenderer.getTextLayout(), truncatedLastLineIndex) || iFindTruncationPositionIndex <= lineStart) {
                        break;
                    }
                    iFindTruncationPositionIndex--;
                    resetNativeNodeIndex(this.mTruncationShadowNode);
                }
                this.mEllipsisCount = this.mSpannableString.length() - iFindTruncationPositionIndex;
            }
        }
    }

    public long measure(LayoutNode layoutNode, float f, MeasureMode measureMode, float f2, MeasureMode measureMode2) {
        MeasureParam measureParam;
        String strSubstring;
        if (TraceEvent.isTracingStarted()) {
            HashMap map = new HashMap();
            CharSequence charSequence = this.mSpannableString;
            if (charSequence != null) {
                strSubstring = charSequence.toString();
            } else {
                strSubstring = "";
            }
            if (strSubstring.length() > 50) {
                strSubstring = strSubstring.substring(0, 50);
            }
            map.put("preview_text", strSubstring);
            TraceEvent.beginSection("TextShadowNode.measure", map);
        }
        this.mRenderer = null;
        this.mTruncatedSpannableString = null;
        MeasureMode measureMode3 = MeasureMode.UNDEFINED;
        if (measureMode != measureMode3 && measureMode2 != measureMode3 && f == 0.0f && f2 == 0.0f) {
            TraceEvent.endSection("TextShadowNode.measure");
            return MeasureOutput.make(0, 0);
        }
        CharSequence charSequence2 = this.mSpannableString;
        if (charSequence2 == null) {
            TraceEvent.endSection("TextShadowNode.measure");
            return MeasureOutput.make(0, 0);
        }
        MeasureContext measureContext = this.mMeasureContext;
        if (measureContext != null && (measureParam = this.mMeasureParam) != null) {
            measureNativeNode((SpannableStringBuilder) charSequence2, measureParam, measureContext);
        }
        this.mRenderer = TextRendererCache.cache().getRenderer(getContext(), new TextRendererKey(charSequence2, getTextAttributes().copy(), measureMode, measureMode2, f, f2, this.mWordBreakStrategy, this.mEnableTailColorConvert, isTextRefactorEnabled(), isTextBoringLayoutEnabled()));
        handleInlineTruncation(f, measureMode, f2, measureMode2);
        float textLayoutHeight = this.mRenderer.getTextLayoutHeight();
        float layoutWidth = this.mRenderer.getLayoutWidth();
        this.mBaseline = this.mRenderer.getTextLayout().getLineBaseline(0);
        TraceEvent.endSection("TextShadowNode.measure");
        return MeasureOutput.make(layoutWidth, textLayoutHeight);
    }

    private void buildTextLayoutForTruncatedString(int i, int i2, float f, MeasureMode measureMode, float f2, MeasureMode measureMode2) {
        CharSequence charSequenceSubSequence;
        if (i <= i2) {
            charSequenceSubSequence = new SpannableStringBuilder();
        } else {
            charSequenceSubSequence = this.mSpannableString.subSequence(i2, i);
        }
        int length = charSequenceSubSequence.length() + i2;
        updateNativeNodeIndex(length, this.mTruncationShadowNode);
        SpannableStringBuilder spannableStringBuilderAppend = ((SpannableStringBuilder) this.mSpannableString.subSequence(0, i2)).append(charSequenceSubSequence).append(this.mTruncationSpannableString);
        this.mTruncatedSpannableString = spannableStringBuilderAppend;
        updateInlineTextBackgroundSpanIndex(spannableStringBuilderAppend, length);
        getTextAttributes().mHasImageSpan |= this.mTruncationShadowNode.getTextAttributes().mHasImageSpan;
        getTextAttributes().mHasInlineViewSpan |= this.mTruncationShadowNode.getTextAttributes().mHasInlineViewSpan;
        this.mRenderer = TextRendererCache.cache().getRenderer(getContext(), new TextRendererKey(this.mTruncatedSpannableString, getTextAttributes().copy(), measureMode, measureMode2, f, f2, this.mWordBreakStrategy, this.mEnableTailColorConvert, isTextRefactorEnabled(), isTextBoringLayoutEnabled()));
    }
}
