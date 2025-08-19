package com.tt.miniapp.reader.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class RenderConfig {
    public final String backgroundColor;
    public final String contentErrorBtnText;
    public final String contentErrorDesc;
    public final String contentErrorIcon;
    public final String contentErrorTitle;
    public final boolean enableEyeProtection;
    public final String fontColor;
    public final String fontFamily;
    public final int fontSize;
    public final String freeWordsUnlockMaskBlurImage;
    public final int freeWordsUnlockMaskHorizontalMinHeight;
    public final String freeWordsUnlockMaskIcon;
    public final String freeWordsUnlockMaskText;
    public final int freeWordsUnlockMaskVerticalMinHeight;
    public final int hotZoneWidth;
    public final int lineSpace;
    public final boolean nativeBackBtn;
    public final int navHeight;
    public final int paddingBottom;
    public final int paddingLeft;
    public final int paddingRight;
    public final int paddingTop;
    public final String pageTurnMode;
    public final int paragraphSpace;
    public final String raw;
    public final int titleFontSize;
    public final int titleLineSpace;
    public final int unlockMaskHeight;
    public final String unlockMaskIcon;
    public final String unlockMaskText;
    public final int unlockMaskTextBottomOffset;

    private Object[] getObjects() {
        return new Object[]{this.fontFamily, Integer.valueOf(this.fontSize), this.fontColor, Integer.valueOf(this.titleFontSize), this.backgroundColor, Integer.valueOf(this.lineSpace), Integer.valueOf(this.paragraphSpace), Integer.valueOf(this.titleLineSpace), this.pageTurnMode, this.contentErrorIcon, this.contentErrorTitle, this.contentErrorDesc, this.contentErrorBtnText, Integer.valueOf(this.unlockMaskHeight), this.unlockMaskText, this.unlockMaskIcon, Integer.valueOf(this.unlockMaskTextBottomOffset), this.freeWordsUnlockMaskBlurImage, Integer.valueOf(this.freeWordsUnlockMaskHorizontalMinHeight), Integer.valueOf(this.freeWordsUnlockMaskVerticalMinHeight), this.freeWordsUnlockMaskText, this.freeWordsUnlockMaskIcon, Integer.valueOf(this.paddingTop), Integer.valueOf(this.paddingRight), Integer.valueOf(this.paddingBottom), Integer.valueOf(this.paddingLeft), Boolean.valueOf(this.enableEyeProtection), Integer.valueOf(this.hotZoneWidth), Integer.valueOf(this.navHeight), Boolean.valueOf(this.nativeBackBtn), this.raw};
    }

    public final RenderConfig copy(String fontFamily, int i, String fontColor, int i2, String backgroundColor, int i3, int i4, int i5, String pageTurnMode, String contentErrorIcon, String contentErrorTitle, String contentErrorDesc, String contentErrorBtnText, int i6, String unlockMaskText, String unlockMaskIcon, int i7, String freeWordsUnlockMaskBlurImage, int i8, int i9, String freeWordsUnlockMaskText, String freeWordsUnlockMaskIcon, int i10, int i11, int i12, int i13, boolean z, int i14, int i15, boolean z2, String raw) {
        Intrinsics.checkNotNullParameter(fontFamily, "fontFamily");
        Intrinsics.checkNotNullParameter(fontColor, "fontColor");
        Intrinsics.checkNotNullParameter(backgroundColor, "backgroundColor");
        Intrinsics.checkNotNullParameter(pageTurnMode, "pageTurnMode");
        Intrinsics.checkNotNullParameter(contentErrorIcon, "contentErrorIcon");
        Intrinsics.checkNotNullParameter(contentErrorTitle, "contentErrorTitle");
        Intrinsics.checkNotNullParameter(contentErrorDesc, "contentErrorDesc");
        Intrinsics.checkNotNullParameter(contentErrorBtnText, "contentErrorBtnText");
        Intrinsics.checkNotNullParameter(unlockMaskText, "unlockMaskText");
        Intrinsics.checkNotNullParameter(unlockMaskIcon, "unlockMaskIcon");
        Intrinsics.checkNotNullParameter(freeWordsUnlockMaskBlurImage, "freeWordsUnlockMaskBlurImage");
        Intrinsics.checkNotNullParameter(freeWordsUnlockMaskText, "freeWordsUnlockMaskText");
        Intrinsics.checkNotNullParameter(freeWordsUnlockMaskIcon, "freeWordsUnlockMaskIcon");
        Intrinsics.checkNotNullParameter(raw, "raw");
        return new RenderConfig(fontFamily, i, fontColor, i2, backgroundColor, i3, i4, i5, pageTurnMode, contentErrorIcon, contentErrorTitle, contentErrorDesc, contentErrorBtnText, i6, unlockMaskText, unlockMaskIcon, i7, freeWordsUnlockMaskBlurImage, i8, i9, freeWordsUnlockMaskText, freeWordsUnlockMaskIcon, i10, i11, i12, i13, z, i14, i15, z2, raw);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RenderConfig) {
            return CheckNpe.checkEqual(((RenderConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("RenderConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final String getContentErrorBtnText() {
        return this.contentErrorBtnText;
    }

    public final String getContentErrorDesc() {
        return this.contentErrorDesc;
    }

    public final String getContentErrorIcon() {
        return this.contentErrorIcon;
    }

    public final String getContentErrorTitle() {
        return this.contentErrorTitle;
    }

    public final boolean getEnableEyeProtection() {
        return this.enableEyeProtection;
    }

    public final String getFontColor() {
        return this.fontColor;
    }

    public final String getFontFamily() {
        return this.fontFamily;
    }

    public final int getFontSize() {
        return this.fontSize;
    }

    public final String getFreeWordsUnlockMaskBlurImage() {
        return this.freeWordsUnlockMaskBlurImage;
    }

    public final int getFreeWordsUnlockMaskHorizontalMinHeight() {
        return this.freeWordsUnlockMaskHorizontalMinHeight;
    }

    public final String getFreeWordsUnlockMaskIcon() {
        return this.freeWordsUnlockMaskIcon;
    }

    public final String getFreeWordsUnlockMaskText() {
        return this.freeWordsUnlockMaskText;
    }

    public final int getFreeWordsUnlockMaskVerticalMinHeight() {
        return this.freeWordsUnlockMaskVerticalMinHeight;
    }

    public final int getHotZoneWidth() {
        return this.hotZoneWidth;
    }

    public final int getLineSpace() {
        return this.lineSpace;
    }

    public final boolean getNativeBackBtn() {
        return this.nativeBackBtn;
    }

    public final int getNavHeight() {
        return this.navHeight;
    }

    public final int getPaddingBottom() {
        return this.paddingBottom;
    }

    public final int getPaddingLeft() {
        return this.paddingLeft;
    }

    public final int getPaddingRight() {
        return this.paddingRight;
    }

    public final int getPaddingTop() {
        return this.paddingTop;
    }

    public final String getPageTurnMode() {
        return this.pageTurnMode;
    }

    public final int getParagraphSpace() {
        return this.paragraphSpace;
    }

    public final String getRaw() {
        return this.raw;
    }

    public final int getTitleFontSize() {
        return this.titleFontSize;
    }

    public final int getTitleLineSpace() {
        return this.titleLineSpace;
    }

    public final int getUnlockMaskHeight() {
        return this.unlockMaskHeight;
    }

    public final String getUnlockMaskIcon() {
        return this.unlockMaskIcon;
    }

    public final String getUnlockMaskText() {
        return this.unlockMaskText;
    }

    public final int getUnlockMaskTextBottomOffset() {
        return this.unlockMaskTextBottomOffset;
    }

    public RenderConfig(String fontFamily, int i, String fontColor, int i2, String backgroundColor, int i3, int i4, int i5, String pageTurnMode, String contentErrorIcon, String contentErrorTitle, String contentErrorDesc, String contentErrorBtnText, int i6, String unlockMaskText, String unlockMaskIcon, int i7, String freeWordsUnlockMaskBlurImage, int i8, int i9, String freeWordsUnlockMaskText, String freeWordsUnlockMaskIcon, int i10, int i11, int i12, int i13, boolean z, int i14, int i15, boolean z2, String raw) {
        Intrinsics.checkNotNullParameter(fontFamily, "fontFamily");
        Intrinsics.checkNotNullParameter(fontColor, "fontColor");
        Intrinsics.checkNotNullParameter(backgroundColor, "backgroundColor");
        Intrinsics.checkNotNullParameter(pageTurnMode, "pageTurnMode");
        Intrinsics.checkNotNullParameter(contentErrorIcon, "contentErrorIcon");
        Intrinsics.checkNotNullParameter(contentErrorTitle, "contentErrorTitle");
        Intrinsics.checkNotNullParameter(contentErrorDesc, "contentErrorDesc");
        Intrinsics.checkNotNullParameter(contentErrorBtnText, "contentErrorBtnText");
        Intrinsics.checkNotNullParameter(unlockMaskText, "unlockMaskText");
        Intrinsics.checkNotNullParameter(unlockMaskIcon, "unlockMaskIcon");
        Intrinsics.checkNotNullParameter(freeWordsUnlockMaskBlurImage, "freeWordsUnlockMaskBlurImage");
        Intrinsics.checkNotNullParameter(freeWordsUnlockMaskText, "freeWordsUnlockMaskText");
        Intrinsics.checkNotNullParameter(freeWordsUnlockMaskIcon, "freeWordsUnlockMaskIcon");
        Intrinsics.checkNotNullParameter(raw, "raw");
        this.fontFamily = fontFamily;
        this.fontSize = i;
        this.fontColor = fontColor;
        this.titleFontSize = i2;
        this.backgroundColor = backgroundColor;
        this.lineSpace = i3;
        this.paragraphSpace = i4;
        this.titleLineSpace = i5;
        this.pageTurnMode = pageTurnMode;
        this.contentErrorIcon = contentErrorIcon;
        this.contentErrorTitle = contentErrorTitle;
        this.contentErrorDesc = contentErrorDesc;
        this.contentErrorBtnText = contentErrorBtnText;
        this.unlockMaskHeight = i6;
        this.unlockMaskText = unlockMaskText;
        this.unlockMaskIcon = unlockMaskIcon;
        this.unlockMaskTextBottomOffset = i7;
        this.freeWordsUnlockMaskBlurImage = freeWordsUnlockMaskBlurImage;
        this.freeWordsUnlockMaskHorizontalMinHeight = i8;
        this.freeWordsUnlockMaskVerticalMinHeight = i9;
        this.freeWordsUnlockMaskText = freeWordsUnlockMaskText;
        this.freeWordsUnlockMaskIcon = freeWordsUnlockMaskIcon;
        this.paddingTop = i10;
        this.paddingRight = i11;
        this.paddingBottom = i12;
        this.paddingLeft = i13;
        this.enableEyeProtection = z;
        this.hotZoneWidth = i14;
        this.navHeight = i15;
        this.nativeBackBtn = z2;
        this.raw = raw;
    }
}
