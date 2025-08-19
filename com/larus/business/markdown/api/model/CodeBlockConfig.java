package com.larus.business.markdown.api.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class CodeBlockConfig {
    public final Integer backgroundColor;
    public final Integer blockBackgroundColor;
    public final Integer blockBorderColor;
    public final Integer blockBorderWidth;
    public final Integer blockMargin;
    public final Integer codeBlockTextColor;
    public final String codeCopyTitle;
    public final Integer codeTextColor;
    public final int codeTitleSize;
    public final Integer cornerRadius;
    public final boolean enableBlockBackground;
    public final boolean enableCodeCopyButton;
    public final boolean enableCodeFullScreenButton;
    public final boolean enableCodeTitle;
    public final boolean enableLineNumber;
    public final boolean enableScroll;
    public final boolean enableSyntaxHighlight;
    public final Integer lineNumberColor;
    public final Integer titleBgColor;
    public final TitleStyle titleStyle;

    public final CodeBlockConfig copy(Integer num, Integer num2, int i, boolean z, String codeCopyTitle, boolean z2, TitleStyle titleStyle, boolean z3, Integer num3, Integer num4, Integer num5, Integer num6, boolean z4, boolean z5, Integer num7, boolean z6, Integer num8, Integer num9, Integer num10, boolean z7) {
        Intrinsics.checkNotNullParameter(codeCopyTitle, "codeCopyTitle");
        Intrinsics.checkNotNullParameter(titleStyle, "titleStyle");
        return new CodeBlockConfig(num, num2, i, z, codeCopyTitle, z2, titleStyle, z3, num3, num4, num5, num6, z4, z5, num7, z6, num8, num9, num10, z7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CodeBlockConfig)) {
            return false;
        }
        CodeBlockConfig codeBlockConfig = (CodeBlockConfig) obj;
        return Intrinsics.areEqual(this.cornerRadius, codeBlockConfig.cornerRadius) && Intrinsics.areEqual(this.titleBgColor, codeBlockConfig.titleBgColor) && this.codeTitleSize == codeBlockConfig.codeTitleSize && this.enableCodeFullScreenButton == codeBlockConfig.enableCodeFullScreenButton && Intrinsics.areEqual(this.codeCopyTitle, codeBlockConfig.codeCopyTitle) && this.enableCodeCopyButton == codeBlockConfig.enableCodeCopyButton && this.titleStyle == codeBlockConfig.titleStyle && this.enableCodeTitle == codeBlockConfig.enableCodeTitle && Intrinsics.areEqual(this.backgroundColor, codeBlockConfig.backgroundColor) && Intrinsics.areEqual(this.blockBackgroundColor, codeBlockConfig.blockBackgroundColor) && Intrinsics.areEqual(this.codeTextColor, codeBlockConfig.codeTextColor) && Intrinsics.areEqual(this.blockMargin, codeBlockConfig.blockMargin) && this.enableScroll == codeBlockConfig.enableScroll && this.enableLineNumber == codeBlockConfig.enableLineNumber && Intrinsics.areEqual(this.lineNumberColor, codeBlockConfig.lineNumberColor) && this.enableBlockBackground == codeBlockConfig.enableBlockBackground && Intrinsics.areEqual(this.codeBlockTextColor, codeBlockConfig.codeBlockTextColor) && Intrinsics.areEqual(this.blockBorderColor, codeBlockConfig.blockBorderColor) && Intrinsics.areEqual(this.blockBorderWidth, codeBlockConfig.blockBorderWidth) && this.enableSyntaxHighlight == codeBlockConfig.enableSyntaxHighlight;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        Integer num = this.cornerRadius;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.titleBgColor;
        int iHashCode2 = (((iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31) + this.codeTitleSize) * 31;
        boolean z = this.enableCodeFullScreenButton;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int iHashCode3 = (((iHashCode2 + i) * 31) + this.codeCopyTitle.hashCode()) * 31;
        boolean z2 = this.enableCodeCopyButton;
        int i2 = z2;
        if (z2 != 0) {
            i2 = 1;
        }
        int iHashCode4 = (((iHashCode3 + i2) * 31) + this.titleStyle.hashCode()) * 31;
        boolean z3 = this.enableCodeTitle;
        int i3 = z3;
        if (z3 != 0) {
            i3 = 1;
        }
        int i4 = (iHashCode4 + i3) * 31;
        Integer num3 = this.backgroundColor;
        int iHashCode5 = (i4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.blockBackgroundColor;
        int iHashCode6 = (iHashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.codeTextColor;
        int iHashCode7 = (iHashCode6 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.blockMargin;
        int iHashCode8 = (iHashCode7 + (num6 == null ? 0 : num6.hashCode())) * 31;
        boolean z4 = this.enableScroll;
        int i5 = z4;
        if (z4 != 0) {
            i5 = 1;
        }
        int i6 = (iHashCode8 + i5) * 31;
        boolean z5 = this.enableLineNumber;
        int i7 = z5;
        if (z5 != 0) {
            i7 = 1;
        }
        int i8 = (i6 + i7) * 31;
        Integer num7 = this.lineNumberColor;
        int iHashCode9 = (i8 + (num7 == null ? 0 : num7.hashCode())) * 31;
        boolean z6 = this.enableBlockBackground;
        int i9 = z6;
        if (z6 != 0) {
            i9 = 1;
        }
        int i10 = (iHashCode9 + i9) * 31;
        Integer num8 = this.codeBlockTextColor;
        int iHashCode10 = (i10 + (num8 == null ? 0 : num8.hashCode())) * 31;
        Integer num9 = this.blockBorderColor;
        int iHashCode11 = (iHashCode10 + (num9 == null ? 0 : num9.hashCode())) * 31;
        Integer num10 = this.blockBorderWidth;
        return ((iHashCode11 + (num10 != null ? num10.hashCode() : 0)) * 31) + (this.enableSyntaxHighlight ? 1 : 0);
    }

    public String toString() {
        return "CodeBlockConfig(cornerRadius=" + this.cornerRadius + ", titleBgColor=" + this.titleBgColor + ", codeTitleSize=" + this.codeTitleSize + ", enableCodeFullScreenButton=" + this.enableCodeFullScreenButton + ", codeCopyTitle=" + this.codeCopyTitle + ", enableCodeCopyButton=" + this.enableCodeCopyButton + ", titleStyle=" + this.titleStyle + ", enableCodeTitle=" + this.enableCodeTitle + ", backgroundColor=" + this.backgroundColor + ", blockBackgroundColor=" + this.blockBackgroundColor + ", codeTextColor=" + this.codeTextColor + ", blockMargin=" + this.blockMargin + ", enableScroll=" + this.enableScroll + ", enableLineNumber=" + this.enableLineNumber + ", lineNumberColor=" + this.lineNumberColor + ", enableBlockBackground=" + this.enableBlockBackground + ", codeBlockTextColor=" + this.codeBlockTextColor + ", blockBorderColor=" + this.blockBorderColor + ", blockBorderWidth=" + this.blockBorderWidth + ", enableSyntaxHighlight=" + this.enableSyntaxHighlight + ')';
    }

    public final Integer getBackgroundColor() {
        return this.backgroundColor;
    }

    public final Integer getBlockBackgroundColor() {
        return this.blockBackgroundColor;
    }

    public final Integer getBlockBorderColor() {
        return this.blockBorderColor;
    }

    public final Integer getBlockBorderWidth() {
        return this.blockBorderWidth;
    }

    public final Integer getBlockMargin() {
        return this.blockMargin;
    }

    public final Integer getCodeBlockTextColor() {
        return this.codeBlockTextColor;
    }

    public final String getCodeCopyTitle() {
        return this.codeCopyTitle;
    }

    public final Integer getCodeTextColor() {
        return this.codeTextColor;
    }

    public final int getCodeTitleSize() {
        return this.codeTitleSize;
    }

    public final Integer getCornerRadius() {
        return this.cornerRadius;
    }

    public final boolean getEnableBlockBackground() {
        return this.enableBlockBackground;
    }

    public final boolean getEnableCodeCopyButton() {
        return this.enableCodeCopyButton;
    }

    public final boolean getEnableCodeFullScreenButton() {
        return this.enableCodeFullScreenButton;
    }

    public final boolean getEnableCodeTitle() {
        return this.enableCodeTitle;
    }

    public final boolean getEnableLineNumber() {
        return this.enableLineNumber;
    }

    public final boolean getEnableScroll() {
        return this.enableScroll;
    }

    public final boolean getEnableSyntaxHighlight() {
        return this.enableSyntaxHighlight;
    }

    public final Integer getLineNumberColor() {
        return this.lineNumberColor;
    }

    public final Integer getTitleBgColor() {
        return this.titleBgColor;
    }

    public final TitleStyle getTitleStyle() {
        return this.titleStyle;
    }

    public CodeBlockConfig() {
        this(null, null, 0, true, "", true, TitleStyle.NORMAL, true, null, null, null, null, false, false, null, true, null, null, null, true);
    }

    public CodeBlockConfig(Integer num, Integer num2, int i, boolean z, String codeCopyTitle, boolean z2, TitleStyle titleStyle, boolean z3, Integer num3, Integer num4, Integer num5, Integer num6, boolean z4, boolean z5, Integer num7, boolean z6, Integer num8, Integer num9, Integer num10, boolean z7) {
        Intrinsics.checkNotNullParameter(codeCopyTitle, "codeCopyTitle");
        Intrinsics.checkNotNullParameter(titleStyle, "titleStyle");
        this.cornerRadius = num;
        this.titleBgColor = num2;
        this.codeTitleSize = i;
        this.enableCodeFullScreenButton = z;
        this.codeCopyTitle = codeCopyTitle;
        this.enableCodeCopyButton = z2;
        this.titleStyle = titleStyle;
        this.enableCodeTitle = z3;
        this.backgroundColor = num3;
        this.blockBackgroundColor = num4;
        this.codeTextColor = num5;
        this.blockMargin = num6;
        this.enableScroll = z4;
        this.enableLineNumber = z5;
        this.lineNumberColor = num7;
        this.enableBlockBackground = z6;
        this.codeBlockTextColor = num8;
        this.blockBorderColor = num9;
        this.blockBorderWidth = num10;
        this.enableSyntaxHighlight = z7;
    }
}
