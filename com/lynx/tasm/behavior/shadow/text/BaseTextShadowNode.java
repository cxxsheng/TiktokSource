package com.lynx.tasm.behavior.shadow.text;

import android.graphics.PointF;
import android.os.Build;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableType;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.shadow.AlignContext;
import com.lynx.tasm.behavior.shadow.AlignParam;
import com.lynx.tasm.behavior.shadow.MeasureContext;
import com.lynx.tasm.behavior.shadow.MeasureParam;
import com.lynx.tasm.behavior.shadow.MeasureResult;
import com.lynx.tasm.behavior.shadow.MeasureUtils;
import com.lynx.tasm.behavior.shadow.NativeLayoutNodeRef;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.ui.ShadowData;
import com.lynx.tasm.behavior.ui.background.BackgroundGradientLayer;
import com.lynx.tasm.behavior.ui.background.BackgroundLinearGradientLayer;
import com.lynx.tasm.behavior.ui.background.BackgroundRadialGradientLayer;
import com.lynx.tasm.behavior.ui.text.AbsInlineImageSpan;
import com.lynx.tasm.behavior.utils.UnicodeFontUtils;
import com.lynx.tasm.featurecount.LynxFeatureCounter;
import com.lynx.tasm.utils.PixelUtils;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Set;

/* loaded from: classes46.dex */
public class BaseTextShadowNode extends ShadowNode {
    public static Object sEmojiCompatInst = null;
    public static Method sEmojiProcess = null;
    public static boolean sSupportEmojiCompat = true;
    public boolean mEnableBitmapGradient;
    public boolean mEnableEmojiCompat;
    public boolean mEnableFontScaling;
    public boolean mEnableNewClipMode;
    public boolean mEnableTextBoringLayout;
    public boolean mEnableTextRefactor;
    public boolean mForceFakeBold;
    public boolean mNeedDrawStroke;
    public String mText;
    public boolean mUseWebLineHeight;
    public int mWordBreakStrategy;
    public int mWordBreakStyle;
    public float mOriginLineHeight = 1.0E21f;
    public TextAttributes mTextAttributes = new TextAttributes();

    private int wordBreakStyleToDecodeProperty(int i) {
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                return 0;
            }
        }
        return i2;
    }

    public boolean isParagraph() {
        return false;
    }

    public TextAttributes getTextAttributes() {
        return this.mTextAttributes;
    }

    public boolean isTextBoringLayoutEnabled() {
        return this.mEnableTextBoringLayout;
    }

    public boolean isTextRefactorEnabled() {
        return this.mEnableTextRefactor;
    }

    public int getTypefaceStyle() {
        return this.mTextAttributes.getTypefaceStyle();
    }

    private boolean isEnableTextSingleLineVerticalAlignForSpan() {
        TextAttributes textAttributes = this.mTextAttributes;
        if (textAttributes.mTextSingleLineVerticalAlign != 0 && !textAttributes.mHasInlineViewSpan && !textAttributes.mHasImageSpan) {
            return true;
        }
        return false;
    }

    private boolean isSingLineAndOverflowClip() {
        if (this.mTextAttributes.getTextOverflow() == 0) {
            if (this.mTextAttributes.getMaxLineCount() == 1 || this.mTextAttributes.getWhiteSpace() == 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    private boolean isNeedSetLineHeightSpan() {
        if ((!MeasureUtils.isUndefined(this.mTextAttributes.mLineHeight) && (!isTextBoringLayoutEnabled() || !isTextRefactorEnabled() || getTextAttributes().getWhiteSpace() != 1 || getTextAttributes().hasImageSpan() || getTextAttributes().hasInlineViewSpan())) || isEnableTextSingleLineVerticalAlignForSpan()) {
            return true;
        }
        return false;
    }

    @LynxProp(defaultInt = 0, name = "direction")
    public void setDirection(int i) {
        this.mTextAttributes.mDirection = i;
        markDirty();
    }

    @LynxProp(defaultFloat = 1.0E21f, name = "letter-spacing")
    public void setLetterSpacing(float f) {
        this.mTextAttributes.mLetterSpacing = f;
        markDirty();
    }

    @LynxProp(defaultFloat = 0.0f, name = "line-spacing")
    public void setLineSpacing(float f) {
        this.mTextAttributes.mLineSpacing = f;
        markDirty();
    }

    @LynxProp(defaultInt = 3, name = "text-align")
    public void setTextAlign(int i) {
        this.mTextAttributes.mTextAlign = i;
        markDirty();
    }

    @LynxProp(name = "text-fake-bold")
    public void setTextFakeBold(boolean z) {
        this.mForceFakeBold = z;
        markDirty();
    }

    @LynxProp(defaultInt = 0, name = "text-overflow")
    public void setTextOverflow(int i) {
        this.mTextAttributes.mTextOverflow = i;
        markDirty();
    }

    @LynxProp(defaultInt = 0, name = "white-space")
    public void setWhiteSpace(int i) {
        this.mTextAttributes.mWhiteSpace = i;
        markDirty();
    }

    public void setColor(int i) {
        this.mTextAttributes.mFontColor = Integer.valueOf(i);
        markDirty();
    }

    @LynxProp(name = "bitmap-gradient")
    public void setEnableBitmapGradient(boolean z) {
        this.mEnableBitmapGradient = z;
        BackgroundGradientLayer backgroundGradientLayer = this.mTextAttributes.mTextGradient;
        if (backgroundGradientLayer != null) {
            backgroundGradientLayer.setEnableBitmapGradient(z);
        }
    }

    @LynxProp(name = "include-font-padding")
    public void setIncludeFontPadding(boolean z) {
        this.mTextAttributes.setIncludePadding(z);
        markDirty();
    }

    @LynxProp(defaultFloat = 1.0E21f, name = "line-height")
    public void setLineHeight(float f) {
        if (!isTextRefactorEnabled()) {
            setLineHeightInternal(f);
        }
    }

    @LynxProp(name = "text")
    public void setText(Dynamic dynamic) {
        this.mText = TextHelper.convertRawTextValue(dynamic);
        markDirty();
    }

    @LynxProp(defaultFloat = 0.0f, name = "text-stroke-width")
    public void setTextStrokeWidth(float f) {
        this.mTextAttributes.setTextStrokeWidth(f);
        markDirty();
    }

    public static class SetSpanOperation {
        public int end;
        public int start;
        public Object what;

        public void execute(SpannableStringBuilder spannableStringBuilder) {
            int i;
            int i2 = this.start;
            if (i2 == 0) {
                i = 18;
            } else {
                i = 34;
            }
            Object obj = this.what;
            if ((obj instanceof AbsInlineImageSpan) || (obj instanceof NativeLayoutNodeSpan)) {
                i = 33;
            }
            spannableStringBuilder.setSpan(obj, i2, this.end, i);
        }

        public SetSpanOperation(int i, int i2, Object obj) {
            this.start = i;
            this.end = i2;
            this.what = obj;
        }
    }

    @LynxProp(name = "enable-font-scaling")
    public void setEnableFontScaling(String str) {
        LynxContext lynxContext = this.mContext;
        if (lynxContext != null) {
            LynxFeatureCounter.count(77, lynxContext.getInstanceId());
        }
        setEnableFontScaling(Boolean.parseBoolean(str));
    }

    public void setLineHeightInternal(float f) {
        LynxContext lynxContext;
        this.mOriginLineHeight = f;
        if (this.mEnableFontScaling && (lynxContext = this.mContext) != null) {
            f *= lynxContext.getFontScale();
        }
        TextAttributes textAttributes = this.mTextAttributes;
        if (textAttributes.mLineHeight != f) {
            textAttributes.mLineHeight = f;
            markDirty();
        }
    }

    public void setTextDecoration(int i) {
        TextAttributes textAttributes = this.mTextAttributes;
        textAttributes.mTextDecoration = i;
        textAttributes.mTextDecorationStyle = 4;
        textAttributes.mTextDecorationColor = ViewCompat.MEASURED_STATE_MASK;
        markDirty();
        LLog.w("text-decoration", "setTextDecoration(int) is deprecated");
    }

    @LynxProp(name = "text-indent")
    public void setTextIndent(ReadableArray readableArray) {
        if (readableArray != null && readableArray.size() == 2) {
            this.mTextAttributes.mTextIndent = new TextIndent(readableArray);
        } else {
            this.mTextAttributes.mTextIndent = null;
        }
        markDirty();
    }

    @LynxProp(name = "text-shadow")
    public void setTextShadow(ReadableArray readableArray) {
        this.mTextAttributes.mTextShadow = null;
        if (readableArray == null) {
            return;
        }
        List<ShadowData> shadow = ShadowData.parseShadow(readableArray);
        if (shadow.size() == 0) {
            return;
        }
        this.mTextAttributes.mTextShadow = shadow.get(0);
    }

    @LynxProp(name = "use-web-line-height")
    public void setUseWebLineHeight(boolean z) {
        if (this.mUseWebLineHeight != z) {
            this.mUseWebLineHeight = z;
            float f = this.mOriginLineHeight;
            if (f != 1.0E21f) {
                setLineHeight(f);
            }
        }
    }

    @LynxProp(name = "word-break")
    public void setWordBreakStrategy(int i) {
        if (i != 2 && i != 1) {
            if (i == 0) {
                this.mWordBreakStrategy = 2;
            } else {
                this.mWordBreakStrategy = 0;
            }
        } else if (this.mEnableNewClipMode) {
            this.mWordBreakStyle = i;
        } else {
            this.mWordBreakStrategy = 1;
        }
        markDirty();
    }

    private void setEnableFontScaling(boolean z) {
        this.mEnableFontScaling = z;
        setFontSize(this.mTextAttributes.mFontSize);
        for (int i = 0; i < getChildCount(); i++) {
            ShadowNode childAt = getChildAt(i);
            if (childAt instanceof BaseTextShadowNode) {
                ((BaseTextShadowNode) childAt).setEnableFontScaling(this.mEnableFontScaling);
            }
        }
    }

    public void configTextStroke(ForegroundColorSpan foregroundColorSpan) {
        if (this.mTextAttributes.getTextStrokeWidth() > 0.0f && foregroundColorSpan != null && this.mTextAttributes.getTextStrokeColor() != 0) {
            foregroundColorSpan.setStrokeColor(this.mTextAttributes.getTextStrokeColor());
            foregroundColorSpan.setStrokeWidth(this.mTextAttributes.getTextStrokeWidth());
            this.mNeedDrawStroke = true;
        }
    }

    @Override // com.lynx.tasm.behavior.shadow.ShadowNode
    public void setContext(LynxContext lynxContext) {
        super.setContext(lynxContext);
        this.mEnableTextRefactor = lynxContext.isTextRefactorEnabled();
        this.mEnableNewClipMode = lynxContext.isNewClipModeEnabled();
        this.mEnableTextBoringLayout = lynxContext.isTextBoringLayoutEnabled();
        this.mTextAttributes.setIncludePadding(lynxContext.getDefaultTextIncludePadding());
        this.mTextAttributes.setFontSize(Math.round(PixelUtils.dipToPx(14.0f, lynxContext.getScreenMetrics().density)));
    }

    @LynxProp(name = "font-family")
    public void setFontFamily(String str) {
        if (str == null) {
            if (!TextUtils.isEmpty(this.mTextAttributes.mFontFamily)) {
                this.mTextAttributes.mFontFamily = null;
                markDirty();
                return;
            }
            return;
        }
        if (!str.equals(this.mTextAttributes.mFontFamily)) {
            this.mTextAttributes.mFontFamily = str;
            markDirty();
        }
    }

    @LynxProp(defaultFloat = 1.0E21f, name = "font-size")
    public void setFontSize(float f) {
        LynxContext lynxContext;
        if (f != 1.0E21f) {
            f = Math.round(f);
        }
        if (this.mEnableFontScaling && (lynxContext = this.mContext) != null) {
            f *= lynxContext.getFontScale();
        }
        TextAttributes textAttributes = this.mTextAttributes;
        float f2 = (int) f;
        if (textAttributes.mFontSize != f2) {
            textAttributes.mFontSize = f2;
        }
        markDirty();
    }

    @LynxProp(defaultInt = 0, name = "font-style")
    public void setFontStyle(int i) {
        if (i == 0) {
            TextAttributes textAttributes = this.mTextAttributes;
            if (textAttributes.mFontStyle != 0) {
                textAttributes.mFontStyle = 0;
                markDirty();
                return;
            }
            return;
        }
        if (i != 1 && i != 2) {
            return;
        }
        TextAttributes textAttributes2 = this.mTextAttributes;
        if (textAttributes2.mFontStyle == 2) {
            return;
        }
        textAttributes2.mFontStyle = 2;
        markDirty();
    }

    @LynxProp(defaultInt = 0, name = "font-weight")
    public void setFontWeight(int i) {
        int i2 = 0;
        switch (i) {
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                i2 = 1;
                break;
        }
        TextAttributes textAttributes = this.mTextAttributes;
        if (i != textAttributes.mFontWeight) {
            textAttributes.mFontWeight = i;
            textAttributes.mFontStyle = i2;
            markDirty();
        }
    }

    @LynxProp(name = "text-decoration")
    public void setTextDecoration(ReadableArray readableArray) {
        if (readableArray != null && readableArray.size() == 3) {
            int i = readableArray.getInt(0);
            int i2 = readableArray.getInt(1);
            int i3 = readableArray.getInt(2);
            TextAttributes textAttributes = this.mTextAttributes;
            textAttributes.mTextDecoration = i;
            textAttributes.mTextDecorationStyle = i2;
            textAttributes.mTextDecorationColor = i3;
            markDirty();
            return;
        }
        TextAttributes textAttributes2 = this.mTextAttributes;
        textAttributes2.mTextDecoration = 0;
        textAttributes2.mTextDecorationStyle = 4;
        textAttributes2.mTextDecorationColor = 0;
        markDirty();
    }

    @LynxProp(name = "text-stroke-color")
    public void setTextStrokeColor(Dynamic dynamic) {
        ReadableType type = dynamic.getType();
        if (type == ReadableType.Int) {
            this.mTextAttributes.setTextStrokeColor(dynamic.asInt());
        } else if (type == ReadableType.Long) {
            this.mTextAttributes.setTextStrokeColor((int) dynamic.asLong());
        } else {
            this.mTextAttributes.setTextStrokeColor(0);
        }
        markDirty();
    }

    @LynxProp(name = "text-vertical-align")
    public void setTextVerticalAlign(String str) {
        if ("top".equals(str)) {
            this.mTextAttributes.mTextVerticalAlign = 0;
        } else if ("center".equals(str)) {
            this.mTextAttributes.mTextVerticalAlign = 1;
        } else if ("bottom".equals(str)) {
            this.mTextAttributes.mTextVerticalAlign = 2;
        }
        markDirty();
    }

    private void setGradientColor(ReadableArray readableArray) {
        if (readableArray.size() >= 2 && readableArray.getType(1) == ReadableType.Array) {
            long j = readableArray.getLong(0);
            if (j == 2) {
                this.mTextAttributes.mTextGradient = new BackgroundLinearGradientLayer(readableArray.getArray(1));
                if (this.mEnableBitmapGradient) {
                    this.mTextAttributes.mTextGradient.setEnableBitmapGradient(true);
                    return;
                }
                return;
            }
            if (j == 3) {
                this.mTextAttributes.mTextGradient = new BackgroundRadialGradientLayer(readableArray.getArray(1));
                return;
            } else {
                this.mTextAttributes.mTextGradient = null;
                return;
            }
        }
        this.mTextAttributes.mTextGradient = null;
    }

    @LynxProp(name = "custom-baseline-shift")
    public void setBaselineShift(String str) {
        try {
            try {
                if (str.contains("px")) {
                    float f = Float.parseFloat(str.substring(0, str.indexOf("px")).trim());
                    this.mTextAttributes.mBaselineShift = PixelUtils.dipToPx(f);
                    this.mTextAttributes.mTextVerticalAlign = 3;
                } else if (str.contains("%")) {
                    String strTrim = str.substring(0, str.indexOf("%")).trim();
                    TextAttributes textAttributes = this.mTextAttributes;
                    float f2 = Float.parseFloat(strTrim) * 0.01f;
                    TextAttributes textAttributes2 = this.mTextAttributes;
                    textAttributes.mBaselineShift = f2 * textAttributes2.mFontSize;
                    textAttributes2.mTextVerticalAlign = 3;
                } else {
                    float f3 = Float.parseFloat(str.trim());
                    TextAttributes textAttributes3 = this.mTextAttributes;
                    textAttributes3.mBaselineShift = f3 * textAttributes3.mFontSize;
                    textAttributes3.mTextVerticalAlign = 3;
                }
            } catch (Exception e) {
                LLog.e("BaseTextShadowNode", e.toString());
                TextAttributes textAttributes4 = this.mTextAttributes;
                textAttributes4.mBaselineShift = 0.0f;
                textAttributes4.mTextVerticalAlign = -1;
            }
        } finally {
            markDirty();
        }
    }

    @LynxProp(name = "color")
    public void setColor(Dynamic dynamic) {
        ReadableType type = dynamic.getType();
        if (type == ReadableType.Array) {
            this.mTextAttributes.mFontColor = null;
            setGradientColor(dynamic.asArray());
        } else if (type == ReadableType.Int) {
            this.mTextAttributes.mFontColor = Integer.valueOf(dynamic.asInt());
            this.mTextAttributes.mTextGradient = null;
        } else if (type == ReadableType.Long) {
            this.mTextAttributes.mFontColor = Integer.valueOf((int) dynamic.asLong());
            this.mTextAttributes.mTextGradient = null;
        } else {
            TextAttributes textAttributes = this.mTextAttributes;
            textAttributes.mFontColor = null;
            textAttributes.mTextGradient = null;
        }
        markDirty();
    }

    @LynxProp(name = "android-emoji-compat")
    public void setEnableEmojiCompat(boolean z) {
        this.mEnableEmojiCompat = z;
        if (z && sSupportEmojiCompat && sEmojiProcess == null) {
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("androidx.emoji2.text.EmojiCompat");
                sEmojiCompatInst = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod(FetchV3Method.METHOD_GET, new Class[0]), null, new Object[0]);
                sEmojiProcess = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("process", CharSequence.class);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("setEmojiSpanIndicatorColor", Integer.TYPE), sEmojiCompatInst, new Object[]{0});
            } catch (Exception e) {
                sSupportEmojiCompat = false;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("enable emoji e: ");
                sb.append(e);
                LLog.e("lynx_BaseTextShadowNode", StringBuilderCache.release(sb));
            }
        }
        markDirty();
    }

    @LynxProp(name = "text-maxlength")
    public void setTextMaxLength(String str) {
        try {
            try {
                this.mTextAttributes.mMaxTextLength = Integer.valueOf(str).intValue();
                markDirty();
            } catch (Throwable unused) {
                this.mTextAttributes.mMaxTextLength = -1;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setTextMaxLength with invalid value:");
                sb.append(str);
                LLog.e("lynx_BaseTextShadowNode", StringBuilderCache.release(sb));
                TextAttributes textAttributes = this.mTextAttributes;
                if (textAttributes.mMaxTextLength >= 0) {
                }
            }
        } finally {
            TextAttributes textAttributes2 = this.mTextAttributes;
            if (textAttributes2.mMaxTextLength < 0) {
                textAttributes2.mMaxTextLength = -1;
            }
        }
    }

    @LynxProp(name = "text-maxline")
    public void setTextMaxLine(String str) {
        try {
            try {
                this.mTextAttributes.mMaxLineCount = Integer.parseInt(str);
            } finally {
                TextAttributes textAttributes = this.mTextAttributes;
                if (textAttributes.mMaxLineCount < 0) {
                    textAttributes.mMaxLineCount = -1;
                }
                markDirty();
            }
        } catch (Throwable unused) {
            this.mTextAttributes.mMaxLineCount = -1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setTextMaxLine with invalid value:");
            sb.append(str);
            LLog.e("lynx_BaseTextShadowNode", StringBuilderCache.release(sb));
            TextAttributes textAttributes2 = this.mTextAttributes;
            if (textAttributes2.mMaxLineCount < 0) {
            }
        }
    }

    @Override // com.lynx.tasm.behavior.shadow.ShadowNode
    public void addChildAt(ShadowNode shadowNode, int i) {
        super.addChildAt(shadowNode, i);
        if (shadowNode instanceof BaseTextShadowNode) {
            ((BaseTextShadowNode) shadowNode).setEnableFontScaling(this.mEnableFontScaling);
        }
    }

    private CharSequence getDecodedCharSequence(String str, boolean z) {
        if (z) {
            return UnicodeFontUtils.decodeCSSContent(str, wordBreakStyleToDecodeProperty(this.mWordBreakStyle));
        }
        return UnicodeFontUtils.decode(str, wordBreakStyleToDecodeProperty(this.mWordBreakStyle));
    }

    public CharSequence getCharSequence(String str, boolean z) {
        if (this.mEnableEmojiCompat && sSupportEmojiCompat) {
            try {
                return (CharSequence) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(sEmojiProcess, sEmojiCompatInst, new Object[]{getDecodedCharSequence(str, z)});
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("process emoji: ");
                sb.append(e);
                LLog.w("lynx_BaseTextShadowNode", StringBuilderCache.release(sb));
                return getDecodedCharSequence(str, z);
            }
        }
        return getDecodedCharSequence(str, z);
    }

    public void generateStyleSpan(SpannableStringBuilder spannableStringBuilder, List<SetSpanOperation> list) {
        String str;
        int length = spannableStringBuilder.length();
        if (getChildCount() == 0 && (str = this.mText) != null) {
            appendText(spannableStringBuilder, str, false);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            ShadowNode childAt = getChildAt(i);
            if (childAt instanceof RawTextShadowNode) {
                RawTextShadowNode rawTextShadowNode = (RawTextShadowNode) childAt;
                if (rawTextShadowNode.getText() != null) {
                    appendText(spannableStringBuilder, rawTextShadowNode.getText(), rawTextShadowNode.isPseudo());
                }
            } else if (childAt instanceof AbsInlineImageShadowNode) {
                spannableStringBuilder.append("I");
                ((AbsInlineImageShadowNode) childAt).generateStyleSpan(spannableStringBuilder.length() - 1, spannableStringBuilder.length(), list);
                this.mTextAttributes.mHasImageSpan = true;
            } else if (childAt instanceof NativeLayoutNodeRef) {
                spannableStringBuilder.append("B");
                ((NativeLayoutNodeRef) childAt).generateStyleSpan(spannableStringBuilder.length() - 1, spannableStringBuilder.length(), list);
                this.mTextAttributes.mHasInlineViewSpan = true;
            } else if (childAt instanceof BaseTextShadowNode) {
                if (!(childAt instanceof InlineTruncationShadowNode)) {
                    BaseTextShadowNode baseTextShadowNode = (BaseTextShadowNode) childAt;
                    if (baseTextShadowNode.getTextAttributes().mFontColor == null && baseTextShadowNode.getTextAttributes().mTextStrokeWidth > 0.0f) {
                        if (getTextAttributes().mFontColor != null) {
                            baseTextShadowNode.getTextAttributes().setFontColor(getTextAttributes().getFontColor());
                        } else {
                            baseTextShadowNode.getTextAttributes().setFontColor(ViewCompat.MEASURED_STATE_MASK);
                        }
                    }
                    baseTextShadowNode.generateStyleSpan(spannableStringBuilder, list);
                    TextAttributes textAttributes = this.mTextAttributes;
                    boolean z = textAttributes.mHasImageSpan;
                    TextAttributes textAttributes2 = baseTextShadowNode.mTextAttributes;
                    textAttributes.mHasImageSpan = z | textAttributes2.mHasImageSpan;
                    textAttributes.mHasInlineViewSpan |= textAttributes2.mHasInlineViewSpan;
                    this.mNeedDrawStroke = baseTextShadowNode.mNeedDrawStroke | this.mNeedDrawStroke;
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unexpected view type nested under text node: ");
                sb.append(childAt.getClass());
                throw new RuntimeException(StringBuilderCache.release(sb));
            }
        }
        int length2 = spannableStringBuilder.length();
        if (length2 > length) {
            buildStyledSpan(length, length2, list);
        }
    }

    public void appendText(SpannableStringBuilder spannableStringBuilder, String str, boolean z) {
        spannableStringBuilder.append(getCharSequence(str, z));
    }

    public void getNativeNodeTruncatedMap(CharSequence charSequence, Set set, int i) {
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            ShadowNode childAt = getChildAt(i2);
            if (childAt instanceof NativeLayoutNodeRef) {
                NativeLayoutNodeRef nativeLayoutNodeRef = (NativeLayoutNodeRef) childAt;
                if (nativeLayoutNodeRef.getSpanStart() >= charSequence.length() || nativeLayoutNodeRef.getSpanStart() >= i || charSequence.charAt(nativeLayoutNodeRef.getSpanStart()) != "B".charAt(0)) {
                    set.add(Integer.valueOf(nativeLayoutNodeRef.getSignature()));
                }
            } else if ((childAt instanceof BaseTextShadowNode) && !(childAt instanceof InlineTruncationShadowNode)) {
                ((BaseTextShadowNode) childAt).getNativeNodeTruncatedMap(charSequence, set, i);
            }
        }
    }

    public void measureNativeNode(SpannableStringBuilder spannableStringBuilder, MeasureParam measureParam, MeasureContext measureContext) {
        for (int i = 0; i < getChildCount(); i++) {
            ShadowNode childAt = getChildAt(i);
            if (childAt instanceof NativeLayoutNodeRef) {
                NativeLayoutNodeRef nativeLayoutNodeRef = (NativeLayoutNodeRef) childAt;
                MeasureResult measureResultMeasureNativeNode = nativeLayoutNodeRef.measureNativeNode(measureContext, measureParam);
                for (NativeLayoutNodeSpan nativeLayoutNodeSpan : (NativeLayoutNodeSpan[]) spannableStringBuilder.getSpans(nativeLayoutNodeRef.getSpanStart(), nativeLayoutNodeRef.getSpanEnd(), NativeLayoutNodeSpan.class)) {
                    nativeLayoutNodeSpan.updateLayoutNodeSize((int) Math.ceil(measureResultMeasureNativeNode.getWidthResult()), (int) Math.ceil(measureResultMeasureNativeNode.getHeightResult()), (int) Math.ceil(measureResultMeasureNativeNode.getBaselineResult()));
                }
            } else if ((childAt instanceof BaseTextShadowNode) && !(childAt instanceof InlineTruncationShadowNode)) {
                ((BaseTextShadowNode) childAt).measureNativeNode(spannableStringBuilder, measureParam, measureContext);
            }
        }
    }

    public void buildStyledSpan(int i, int i2, List<SetSpanOperation> list) {
        boolean z;
        int iIntValue;
        if ((!isParagraph() && getTextAttributes().mFontColor != null) || getTextAttributes().mTextStrokeWidth > 0.0f) {
            if (getTextAttributes().mFontColor == null) {
                iIntValue = ViewCompat.MEASURED_STATE_MASK;
            } else {
                iIntValue = getTextAttributes().mFontColor.intValue();
            }
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(iIntValue);
            configTextStroke(foregroundColorSpan);
            list.add(new SetSpanOperation(i, i2, foregroundColorSpan));
        }
        TextAttributes textAttributes = this.mTextAttributes;
        if (textAttributes.mTextDecorationStyle == 4 && textAttributes.mTextDecorationColor == 0) {
            if ((textAttributes.mTextDecoration & 2) != 0) {
                list.add(new SetSpanOperation(i, i2, new LynxStrikethroughSpan()));
            }
            if ((this.mTextAttributes.mTextDecoration & 1) != 0) {
                list.add(new SetSpanOperation(i, i2, new LynxUnderlineSpan()));
            }
        } else {
            int i3 = textAttributes.mTextDecoration;
            boolean z2 = false;
            if ((i3 & 1) != 0) {
                z = true;
            } else {
                z = false;
            }
            if ((i3 & 2) != 0) {
                z2 = true;
            }
            if (z || z2) {
                TextAttributes textAttributes2 = this.mTextAttributes;
                list.add(new SetSpanOperation(i, i2, new TextDecorationSpan(z, z2, textAttributes2.mTextDecorationStyle, textAttributes2.mTextDecorationColor)));
            }
        }
        if (this.mTextAttributes.mTextVerticalAlign != -1 && Build.VERSION.SDK_INT > 28) {
            TextAttributes textAttributes3 = this.mTextAttributes;
            list.add(new SetSpanOperation(i, i2, new CustomBaselineShiftSpan(i, i2, textAttributes3.mTextVerticalAlign, textAttributes3.mBaselineShift)));
        }
        if (getShadowStyle() != null && getShadowStyle().verticalAlign != 0) {
            InlineTextBaselineShiftSpan inlineTextBaselineShiftSpan = new InlineTextBaselineShiftSpan();
            inlineTextBaselineShiftSpan.setVerticalAlign(getShadowStyle().verticalAlign, getShadowStyle().verticalAlignLength);
            list.add(new SetSpanOperation(i, i2, inlineTextBaselineShiftSpan));
        }
        if (isNeedSetLineHeightSpan()) {
            list.add(new SetSpanOperation(i, i2, new CustomLineHeightSpan(this.mTextAttributes.mLineHeight, isTextRefactorEnabled(), this.mTextAttributes.mTextSingleLineVerticalAlign, isSingLineAndOverflowClip())));
        }
        if (this.mTextAttributes.mTextShadow != null) {
            list.add(new SetSpanOperation(i, i2, new ShadowStyleSpan(this.mTextAttributes.mTextShadow)));
        }
        if (getTextAttributes().mLetterSpacing != 1.0E21f) {
            list.add(new SetSpanOperation(i, i2, new CustomLetterSpacingSpan(getTextAttributes().mLetterSpacing)));
        }
        if (Build.VERSION.SDK_INT >= 28 && !this.mForceFakeBold) {
            if (!isParagraph()) {
                list.add(new SetSpanOperation(i, i2, new CustomStyleSpan(getTextAttributes().mFontStyle, getTextAttributes().mFontWeight, getTextAttributes().mFontFamily)));
            }
        } else if (getTextAttributes().mFontStyle == 1 || getTextAttributes().mFontStyle == 2 || getTypefaceStyle() == 1) {
            list.add(new SetSpanOperation(i, i2, new StyleSpan(getTypefaceStyle())));
        }
        if (getTextAttributes().mTextGradient != null) {
            list.add(new SetSpanOperation(i, i2, new LynxTextGradientSpan(getTextAttributes().mTextGradient)));
        }
    }

    public void alignNativeNode(Layout layout, SpannableStringBuilder spannableStringBuilder, AlignParam alignParam, AlignContext alignContext, PointF pointF) {
        NativeLayoutNodeSpan nativeLayoutNodeSpan;
        int width;
        for (int i = 0; i < getChildCount(); i++) {
            ShadowNode childAt = getChildAt(i);
            if (childAt instanceof NativeLayoutNodeRef) {
                NativeLayoutNodeRef nativeLayoutNodeRef = (NativeLayoutNodeRef) childAt;
                AlignParam alignParam2 = new AlignParam();
                if (nativeLayoutNodeRef.getSpanStart() >= layout.getText().length()) {
                    nativeLayoutNodeRef.alignNativeNode(alignContext, alignParam2);
                } else {
                    NativeLayoutNodeSpan[] nativeLayoutNodeSpanArr = (NativeLayoutNodeSpan[]) spannableStringBuilder.getSpans(nativeLayoutNodeRef.getSpanStart(), nativeLayoutNodeRef.getSpanEnd(), NativeLayoutNodeSpan.class);
                    if (nativeLayoutNodeSpanArr.length == 1) {
                        nativeLayoutNodeSpan = nativeLayoutNodeSpanArr[0];
                    } else {
                        nativeLayoutNodeSpan = null;
                    }
                    int lineForOffset = layout.getLineForOffset(nativeLayoutNodeRef.getSpanStart());
                    float primaryHorizontal = layout.getPrimaryHorizontal(nativeLayoutNodeRef.getSpanStart()) + pointF.x;
                    if (layout.isRtlCharAt(nativeLayoutNodeRef.getSpanStart())) {
                        if (nativeLayoutNodeSpan == null) {
                            width = 0;
                        } else {
                            width = nativeLayoutNodeSpan.getWidth();
                        }
                        primaryHorizontal -= width;
                    }
                    alignParam2.setLeftOffset(primaryHorizontal);
                    if (nativeLayoutNodeSpan != null) {
                        alignParam2.setTopOffset(nativeLayoutNodeSpan.getYOffset(layout.getLineTop(lineForOffset), layout.getLineBottom(lineForOffset), layout.getLineAscent(lineForOffset), layout.getLineDescent(lineForOffset)) + pointF.y);
                    }
                    nativeLayoutNodeRef.alignNativeNode(alignContext, alignParam2);
                }
            } else if ((childAt instanceof InlineTextShadowNode) || (childAt instanceof InlineTruncationShadowNode)) {
                ((BaseTextShadowNode) childAt).alignNativeNode(layout, spannableStringBuilder, alignParam, alignContext, pointF);
            }
        }
    }
}
