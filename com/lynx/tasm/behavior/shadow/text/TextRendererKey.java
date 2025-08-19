package com.lynx.tasm.behavior.shadow.text;

import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.behavior.shadow.MeasureMode;

/* loaded from: classes46.dex */
public class TextRendererKey {
    public final boolean enableTailColorConvert;
    public final float height;
    public final MeasureMode heightMode;
    public final BaseKey mBaseKey;
    public final boolean mEnableTextBoringLayout;
    public final boolean mEnabledTextRefactor;
    public final float width;
    public final MeasureMode widthMode;
    public final int wordBreakStrategy;

    public TextAttributes getAttributes() {
        return this.mBaseKey.mAttributes;
    }

    public CharSequence getSpan() {
        return this.mBaseKey.mText;
    }

    public static class BaseKey {
        public final TextAttributes mAttributes;
        public CharSequence mText;

        public int hashCode() {
            int iHashCode;
            CharSequence charSequence = this.mText;
            int iHashCode2 = 0;
            if (charSequence == null) {
                iHashCode = 0;
            } else {
                iHashCode = charSequence.hashCode();
            }
            int i = iHashCode * 31;
            TextAttributes textAttributes = this.mAttributes;
            if (textAttributes != null) {
                iHashCode2 = textAttributes.hashCode();
            }
            return i + iHashCode2;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof BaseKey)) {
                return false;
            }
            BaseKey baseKey = (BaseKey) obj;
            CharSequence charSequence = this.mText;
            if (charSequence == null) {
                if (baseKey.mText != null) {
                    return false;
                }
            } else if (!charSequence.equals(baseKey.mText)) {
                return false;
            }
            TextAttributes textAttributes = this.mAttributes;
            if (textAttributes == null) {
                if (baseKey.mAttributes != null) {
                    return false;
                }
            } else if (!textAttributes.equals(baseKey.mAttributes)) {
                return false;
            }
            return true;
        }

        public BaseKey(CharSequence charSequence, TextAttributes textAttributes) {
            this.mText = charSequence;
            this.mAttributes = textAttributes;
        }
    }

    public boolean isValid() {
        boolean z;
        MeasureMode measureMode = this.widthMode;
        MeasureMode measureMode2 = MeasureMode.UNDEFINED;
        if (measureMode != measureMode2 && this.heightMode != measureMode2 && this.width == 0.0f && this.height == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }

    public int hashCode() {
        return (((((((((((((((this.mBaseKey.hashCode() * 31) + this.widthMode.hashCode()) * 31) + this.heightMode.hashCode()) * 31) + Float.floatToIntBits(this.width)) * 31) + Float.floatToIntBits(this.height)) * 31) + this.wordBreakStrategy) * 31) + (this.enableTailColorConvert ? 1 : 0)) * 31) + (this.mEnabledTextRefactor ? 1 : 0)) * 31) + (this.mEnableTextBoringLayout ? 1 : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append((Object) this.mBaseKey.mText);
        sb.append(" ");
        sb.append(this.width);
        sb.append(" ");
        sb.append(this.height);
        return StringBuilderCache.release(sb);
    }

    public void setSpan(CharSequence charSequence) {
        this.mBaseKey.mText = charSequence;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof TextRendererKey)) {
            return false;
        }
        TextRendererKey textRendererKey = (TextRendererKey) obj;
        if (!this.mBaseKey.equals(textRendererKey.mBaseKey) || this.widthMode != textRendererKey.widthMode || this.heightMode != textRendererKey.heightMode || this.width != textRendererKey.width || this.height != textRendererKey.height || this.wordBreakStrategy != textRendererKey.wordBreakStrategy || this.enableTailColorConvert != textRendererKey.enableTailColorConvert || this.mEnabledTextRefactor != textRendererKey.mEnabledTextRefactor || this.mEnableTextBoringLayout != textRendererKey.mEnableTextBoringLayout) {
            return false;
        }
        return true;
    }

    public TextRendererKey(CharSequence charSequence, TextAttributes textAttributes, MeasureMode measureMode, MeasureMode measureMode2, float f, float f2, int i, boolean z, boolean z2, boolean z3) {
        this.mBaseKey = new BaseKey(charSequence, textAttributes);
        this.width = f;
        this.height = f2;
        this.widthMode = measureMode;
        this.heightMode = measureMode2;
        this.wordBreakStrategy = i;
        this.enableTailColorConvert = z;
        this.mEnabledTextRefactor = z2;
        this.mEnableTextBoringLayout = z3;
    }
}
