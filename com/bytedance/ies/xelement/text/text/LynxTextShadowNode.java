package com.bytedance.ies.xelement.text.text;

import X.C2292211Eh6;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import com.bytedance.ies.xelement.text.emoji.ILynxEmojiAdapter;
import com.bytedance.ies.xelement.text.emoji.LynxEmojiResHelper;
import com.bytedance.ies.xelement.text.emoji.LynxEmojiSpan;
import com.bytedance.ies.xelement.text.emoji.LynxEmojiViewHelper;
import com.bytedance.ies.xelement.text.inlinetext.LynxInlineTextShadowNode;
import com.bytedance.ies.xelement.text.inlinetruncation.LynxInlineTruncationShadowNode;
import com.lynx.config.LynxLiteConfigs;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.shadow.LayoutNode;
import com.lynx.tasm.behavior.shadow.MeasureMode;
import com.lynx.tasm.behavior.shadow.MeasureUtils;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode;
import com.lynx.tasm.behavior.shadow.text.TextHelper;
import com.lynx.tasm.behavior.shadow.text.TextShadowNode;
import com.lynx.tasm.behavior.shadow.text.TypefaceCache;
import com.lynx.tasm.behavior.utils.UnicodeFontUtils;
import com.lynx.tasm.utils.DeviceUtils;
import com.lynx.tasm.utils.HuaWeiTextLayoutCompat;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS408S0000000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.Regex;

/* loaded from: classes46.dex */
public final class LynxTextShadowNode extends TextShadowNode implements TypefaceCache.TypefaceListener {
    public static final C2292211Eh6 Companion = new Object() { // from class: X.1Eh6
    };
    public static final Regex TRIM_REGEX = new Regex("^[\\s]+|[\\s]+$");
    public SpannableStringBuilder mCachedSpannableString;
    public int mTextMaxLine;
    public String mRichType = "none";
    public Function1<? super Context, ? extends ILynxEmojiAdapter> adapterProvider = AFLambdaS408S0000000_49.get$arr$(24);

    @Override // com.lynx.tasm.behavior.shadow.text.TextShadowNode
    public boolean isBoringSpan() {
        return false;
    }

    @Override // com.lynx.tasm.behavior.shadow.text.TextShadowNode
    public boolean isLayoutEventContainTextSize() {
        return false;
    }

    public final Function1<Context, ILynxEmojiAdapter> getAdapterProvider() {
        return this.adapterProvider;
    }

    @Override // com.lynx.tasm.behavior.shadow.text.TextShadowNode
    public int getSpannableStringLength() {
        SpannableStringBuilder spannableStringBuilder = this.mCachedSpannableString;
        if (spannableStringBuilder != null) {
            Intrinsics.checkNotNull(spannableStringBuilder);
            return spannableStringBuilder.length();
        }
        return 0;
    }

    private final int getTruncationCount() {
        int childCount = getChildCount();
        int i = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            if (getChildAt(i2) instanceof LynxInlineTruncationShadowNode) {
                i++;
            }
        }
        return i;
    }

    private final boolean stickTruncated() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            ShadowNode childAt = getChildAt(i);
            if ((childAt instanceof LynxInlineTruncationShadowNode) && ((LynxInlineTruncationShadowNode) childAt).getStick()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.lynx.tasm.behavior.shadow.text.TextShadowNode
    public void prepareSpan() {
        super.prepareSpan();
        CharSequence charSequence = this.mSpannableString;
        if (charSequence == null) {
            charSequence = "";
        }
        this.mCachedSpannableString = new SpannableStringBuilder(charSequence);
    }

    private final void appendTruncatedElements() {
        CharSequence mSpannableString = this.mSpannableString;
        Intrinsics.checkNotNullExpressionValue(mSpannableString, "mSpannableString");
        SpannableStringBuilder spannableStringBuilderCastToBuilder = castToBuilder(mSpannableString);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            ShadowNode childAt = getChildAt(i);
            if ((childAt instanceof LynxInlineTruncationShadowNode) && spannableStringBuilderCastToBuilder != null) {
                spannableStringBuilderCastToBuilder.append(((LynxInlineTruncationShadowNode) childAt).getSpannableString());
            }
        }
    }

    public final void setAdapterProvider(Function1<? super Context, ? extends ILynxEmojiAdapter> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.adapterProvider = function1;
    }

    private final SpannableStringBuilder castToBuilder(CharSequence charSequence) {
        if (!(charSequence instanceof SpannableStringBuilder) || charSequence == null) {
            return null;
        }
        return (SpannableStringBuilder) charSequence;
    }

    @LynxProp(name = "ellipsize-mode")
    public final void setEllipsizeMode(String ellipsizeMode) {
        Intrinsics.checkNotNullParameter(ellipsizeMode, "ellipsizeMode");
        setTextOverFlow(ellipsizeMode);
        markDirty();
    }

    private final void setTextOverFlow(String str) {
        if (Intrinsics.areEqual(str, "tail")) {
            setTextOverflow(1);
        } else {
            if (!Intrinsics.areEqual(str, "clip")) {
                return;
            }
            setTextOverflow(0);
        }
    }

    @Override // com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode, com.lynx.tasm.behavior.shadow.ShadowNode
    public void setContext(LynxContext lynxContext) {
        super.setContext(lynxContext);
        if (LynxLiteConfigs.LIZJ()) {
            LynxEmojiResHelper companion = LynxEmojiResHelper.Companion.getInstance();
            Function1<? super Context, ? extends ILynxEmojiAdapter> function1 = this.adapterProvider;
            Intrinsics.checkNotNull(lynxContext);
            companion.setAdapter(function1.invoke(lynxContext));
        }
    }

    @Override // com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode
    @LynxProp(name = "text-maxline")
    public void setTextMaxLine(String textMaxLine) {
        Intrinsics.checkNotNullParameter(textMaxLine, "textMaxLine");
        super.setTextMaxLine(textMaxLine);
        this.mTextMaxLine = Integer.parseInt(textMaxLine);
        markDirty();
    }

    private final float calculateTruncatedWidth(TextPaint textPaint) {
        CharSequence spannableString;
        int childCount = getChildCount();
        float desiredWidth = 0.0f;
        for (int i = 0; i < childCount; i++) {
            ShadowNode childAt = getChildAt(i);
            if ((childAt instanceof LynxInlineTruncationShadowNode) && (spannableString = ((LynxInlineTruncationShadowNode) childAt).getSpannableString()) != null) {
                desiredWidth += Layout.getDesiredWidth(spannableString, textPaint);
            }
        }
        return (float) Math.ceil(desiredWidth + 0.5f);
    }

    @LynxProp(name = "richtype")
    public final void setRichType(String type) {
        float lineHeight;
        Intrinsics.checkNotNullParameter(type, "type");
        if (LynxLiteConfigs.LIZJ()) {
            this.mRichType = type;
            if (Intrinsics.areEqual(type, "bracket")) {
                if (MeasureUtils.isUndefined(getTextAttributes().getLineHeight())) {
                    lineHeight = 40.0f;
                } else {
                    lineHeight = getTextAttributes().getLineHeight();
                }
                setLineHeight(lineHeight);
            }
            markDirty();
        }
    }

    private final List<List<Integer>> queryEmojiSpanRange(CharSequence charSequence) {
        ArrayList arrayList = new ArrayList();
        if (LynxLiteConfigs.LIZJ() && !TextUtils.isEmpty(charSequence) && (charSequence instanceof Spanned)) {
            LynxEmojiSpan[] spans = (LynxEmojiSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), LynxEmojiSpan.class);
            Intrinsics.checkNotNullExpressionValue(spans, "spans");
            for (LynxEmojiSpan lynxEmojiSpan : spans) {
                Spanned spanned = (Spanned) charSequence;
                arrayList.add(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(spanned.getSpanStart(lynxEmojiSpan)), Integer.valueOf(spanned.getSpanEnd(lynxEmojiSpan))}));
            }
        }
        return arrayList;
    }

    private final boolean ellipsizeCommonElements(float f) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        this.mEllipsisCount = 0;
        if (getTruncationCount() <= 0) {
            return false;
        }
        SpannableStringBuilder spannableStringBuilder = null;
        TextPaint textPaintNewTextPaint = TextHelper.newTextPaint(getContext(), getTextAttributes(), null);
        Intrinsics.checkNotNullExpressionValue(textPaintNewTextPaint, "newTextPaint(context, textAttributes, null)");
        int i2 = Build.VERSION.SDK_INT;
        CharSequence charSequence = this.mSpannableString;
        int i3 = (int) f;
        StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaintNewTextPaint, i3).setAlignment(Layout.Alignment.ALIGN_NORMAL).setLineSpacing(getTextAttributes().getLineSpacing(), 1.0f).setIncludePad(getTextAttributes().isIncludePadding()).setEllipsize(TextUtils.TruncateAt.END).setEllipsizedWidth(i3).setTextDirection(getTextAttributes().getDirectionHeuristic()).build();
        Intrinsics.checkNotNullExpressionValue(staticLayoutBuild, "obtain(\n                …\n                .build()");
        if (i2 == 29 && DeviceUtils.isHuaWei()) {
            HuaWeiTextLayoutCompat.fixEllipsizeIfNeeded(staticLayoutBuild, this.mSpannableString);
        }
        if ((this.mTextMaxLine <= 0 || staticLayoutBuild.getLineCount() <= this.mTextMaxLine) && !stickTruncated()) {
            z = false;
        } else {
            z = true;
        }
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(staticLayoutBuild.getLineCount(), this.mTextMaxLine);
        if (z) {
            if (stickTruncated() && iCoerceAtMost < this.mTextMaxLine - 1) {
                if (staticLayoutBuild.getLineWidth(iCoerceAtMost - 1) + calculateTruncatedWidth(textPaintNewTextPaint) > f) {
                    CharSequence mSpannableString = this.mSpannableString;
                    Intrinsics.checkNotNullExpressionValue(mSpannableString, "mSpannableString");
                    SpannableStringBuilder spannableStringBuilderCastToBuilder = castToBuilder(mSpannableString);
                    if (spannableStringBuilderCastToBuilder != null) {
                        spannableStringBuilderCastToBuilder.append("\n");
                    }
                }
            } else {
                int i4 = iCoerceAtMost - 1;
                float lineWidth = staticLayoutBuild.getLineWidth(i4);
                int lineEnd = staticLayoutBuild.getLineEnd(i4);
                int lineStart = staticLayoutBuild.getLineStart(i4);
                int i5 = lineEnd - 1;
                char cCharAt = this.mSpannableString.charAt(i5);
                if (cCharAt == '\n') {
                    if (lineEnd > 1 && this.mSpannableString.charAt(lineEnd - 2) == '\r') {
                        i = 2;
                    } else {
                        i = 1;
                    }
                    lineEnd -= i;
                    z2 = true;
                } else if (cCharAt == '\r') {
                    z2 = true;
                    lineEnd = i5;
                } else {
                    z2 = false;
                }
                float fCalculateTruncatedWidth = calculateTruncatedWidth(textPaintNewTextPaint) + lineWidth;
                int i6 = (fCalculateTruncatedWidth > f ? 1 : (fCalculateTruncatedWidth == f ? 0 : -1));
                int desiredWidth = (int) ((fCalculateTruncatedWidth - f) + 0.5f);
                if (getTextAttributes().mDirection != 0 || (fCalculateTruncatedWidth < f && z2)) {
                    CharSequence charSequence2 = this.mSpannableString;
                    if (charSequence2 != null) {
                        Object[] spans = ((Spanned) charSequence2).getSpans(lineEnd, lineEnd, Object.class);
                        if (getTextAttributes().mDirection == 3) {
                            spannableStringBuilder = new SpannableStringBuilder("\u200e…\u202c");
                        } else if (getTextAttributes().mDirection == 0) {
                            spannableStringBuilder = new SpannableStringBuilder("…");
                        } else {
                            spannableStringBuilder = new SpannableStringBuilder("\u200f…\u202c");
                        }
                        Intrinsics.checkNotNullExpressionValue(spans, "spans");
                        for (Object obj : spans) {
                            spannableStringBuilder.setSpan(obj, 0, spannableStringBuilder.length(), 33);
                        }
                        desiredWidth += (int) Layout.getDesiredWidth(spannableStringBuilder, textPaintNewTextPaint);
                        z3 = true;
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.text.Spanned");
                    }
                } else {
                    z3 = false;
                }
                List<Integer> listComputeRemovedEllipsizeEndCharterCount = computeRemovedEllipsizeEndCharterCount(desiredWidth, this.mSpannableString.subSequence(lineStart, lineEnd), textPaintNewTextPaint);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                if (iCoerceAtMost > 1) {
                    spannableStringBuilder2.append(this.mSpannableString.subSequence(0, staticLayoutBuild.getLineEnd(iCoerceAtMost - 2)));
                }
                if (z3) {
                    spannableStringBuilder2.append(this.mSpannableString.subSequence(lineStart, lineEnd - listComputeRemovedEllipsizeEndCharterCount.get(0).intValue()));
                    this.mEllipsisCount = this.mSpannableString.length() - spannableStringBuilder2.length();
                } else {
                    CharSequence charSequence3 = this.mSpannableString;
                    CharSequence truncatedLastLine = TextUtils.ellipsize(charSequence3.subSequence(lineStart, charSequence3.length()), textPaintNewTextPaint, lineWidth - listComputeRemovedEllipsizeEndCharterCount.get(1).floatValue(), TextUtils.TruncateAt.END);
                    int length = this.mSpannableString.length() - lineStart;
                    Intrinsics.checkNotNullExpressionValue(truncatedLastLine, "truncatedLastLine");
                    this.mEllipsisCount = (length - truncatedLastLine.length()) + 1;
                    spannableStringBuilder2.append(truncatedLastLine);
                }
                if (spannableStringBuilder != null) {
                    spannableStringBuilder2.append((CharSequence) spannableStringBuilder);
                }
                this.mSpannableString = spannableStringBuilder2;
                return z;
            }
        }
        return z;
    }

    @Override // com.lynx.tasm.behavior.shadow.text.TypefaceCache.TypefaceListener
    public void onTypefaceUpdate(Typeface typeface, int i) {
        markDirty();
    }

    @Override // com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode
    public void generateStyleSpan(SpannableStringBuilder spannableStringBuilder, List<BaseTextShadowNode.SetSpanOperation> list) {
        if (LynxLiteConfigs.LIZJ()) {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                ShadowNode childAt = getChildAt(i);
                if (childAt instanceof LynxInlineTextShadowNode) {
                    ((LynxInlineTextShadowNode) childAt).setMRichType(this.mRichType);
                }
            }
        }
        super.generateStyleSpan(spannableStringBuilder, list);
    }

    private final int calculateEmojiSpan(List<? extends List<Integer>> list, int i) {
        int size = list.size() - 1;
        if (size >= 0) {
            while (true) {
                int i2 = size - 1;
                List<Integer> list2 = list.get(size);
                if (list2.get(0).intValue() <= i && i <= list2.get(1).intValue()) {
                    return list2.get(1).intValue() - list2.get(0).intValue();
                }
                if (i2 < 0) {
                    break;
                }
                size = i2;
            }
        }
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0045, code lost:
    
        if (r4 <= 0) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0059 A[EDGE_INSN: B:27:0x0059->B:19:0x0059 BREAK  A[LOOP:1: B:16:0x0045->B:29:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[LOOP:1: B:16:0x0045->B:29:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.List<java.lang.Integer> computeRemovedEllipsizeEndCharterCount(int r8, java.lang.CharSequence r9, android.text.TextPaint r10) {
        /*
            r7 = this;
            r0 = 2
            java.lang.Integer[] r1 = new java.lang.Integer[r0]
            r3 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r1[r3] = r0
            r2 = 1
            r1[r2] = r0
            java.util.ArrayList r1 = kotlin.collections.CollectionsKt.arrayListOf(r1)
            boolean r0 = android.text.TextUtils.isEmpty(r9)
            if (r0 == 0) goto L18
            return r1
        L18:
            int r4 = r9.length()
            boolean r0 = com.lynx.config.LynxLiteConfigs.LIZJ()
            r6 = 0
            if (r0 == 0) goto L43
            java.util.List r5 = r7.queryEmojiSpanRange(r9)
        L27:
            if (r4 <= 0) goto L59
            float r0 = (float) r8
            int r0 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r0 <= 0) goto L45
            int r0 = r7.calculateEmojiSpan(r5, r4)
            if (r0 > 0) goto L35
            r0 = 1
        L35:
            int r4 = r4 - r0
            int r0 = r9.length()
            java.lang.CharSequence r0 = r9.subSequence(r4, r0)
            float r6 = android.text.Layout.getDesiredWidth(r0, r10)
            goto L27
        L43:
            if (r4 <= 0) goto L59
        L45:
            float r0 = (float) r8
            int r0 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r0 <= 0) goto L59
            int r4 = r4 + (-1)
            int r0 = r9.length()
            java.lang.CharSequence r0 = r9.subSequence(r4, r0)
            float r6 = android.text.Layout.getDesiredWidth(r0, r10)
            goto L43
        L59:
            int r0 = r9.length()
            int r0 = r0 - r4
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.set(r3, r0)
            int r0 = (int) r6
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.set(r2, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.text.text.LynxTextShadowNode.computeRemovedEllipsizeEndCharterCount(int, java.lang.CharSequence, android.text.TextPaint):java.util.List");
    }

    @Override // com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode
    public void appendText(SpannableStringBuilder sb, String str, boolean z) throws NumberFormatException {
        String strDecode;
        Intrinsics.checkNotNullParameter(sb, "sb");
        Companion.getClass();
        if (str != null) {
            strDecode = UnicodeFontUtils.decode(TRIM_REGEX.replace(str, ""), 0);
        } else {
            strDecode = null;
        }
        if (LynxLiteConfigs.LIZJ()) {
            if (Intrinsics.areEqual(this.mRichType, "bracket")) {
                sb.append(LynxEmojiViewHelper.INSTANCE.convertToEmojiSpan(getContext(), strDecode, (int) getTextAttributes().getLineHeight()));
                return;
            } else {
                sb.append((CharSequence) strDecode);
                return;
            }
        }
        sb.append((CharSequence) strDecode);
    }

    @Override // com.lynx.tasm.behavior.shadow.text.TextShadowNode
    public long measure(LayoutNode layoutNode, float f, MeasureMode measureMode, float f2, MeasureMode measureMode2) {
        float f3;
        if (this.mCachedSpannableString != null) {
            this.mSpannableString = new SpannableStringBuilder(this.mCachedSpannableString);
        }
        if (measureMode == MeasureMode.UNDEFINED) {
            f3 = Float.MAX_VALUE;
        } else {
            f3 = f;
        }
        if (ellipsizeCommonElements(f3)) {
            appendTruncatedElements();
        }
        return super.measure(layoutNode, f, measureMode, f2, measureMode2);
    }
}
