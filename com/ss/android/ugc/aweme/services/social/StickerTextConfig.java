package com.ss.android.ugc.aweme.services.social;

import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class StickerTextConfig {
    public final float alpha;
    public final int colorInt;
    public final int fontSizeSp;
    public final String fontType;
    public final boolean isDisAllowAllInteraction;
    public final String text;
    public final List<TextExtraStruct> textExtraList;

    private Object[] getObjects() {
        return new Object[]{this.text, Integer.valueOf(this.fontSizeSp), Integer.valueOf(this.colorInt), this.fontType, Boolean.valueOf(this.isDisAllowAllInteraction), this.textExtraList, Float.valueOf(this.alpha)};
    }

    public final StickerTextConfig copy(String text, int i, int i2, String fontType, boolean z, List<? extends TextExtraStruct> textExtraList, float f) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(fontType, "fontType");
        Intrinsics.checkNotNullParameter(textExtraList, "textExtraList");
        return new StickerTextConfig(text, i, i2, fontType, z, textExtraList, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof StickerTextConfig) {
            return CheckNpe.checkEqual(((StickerTextConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("StickerTextConfig:%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final float getAlpha() {
        return this.alpha;
    }

    public final int getColorInt() {
        return this.colorInt;
    }

    public final int getFontSizeSp() {
        return this.fontSizeSp;
    }

    public final String getFontType() {
        return this.fontType;
    }

    public final String getText() {
        return this.text;
    }

    public final List<TextExtraStruct> getTextExtraList() {
        return this.textExtraList;
    }

    public final boolean isDisAllowAllInteraction() {
        return this.isDisAllowAllInteraction;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StickerTextConfig(String text, int i, int i2, String fontType, boolean z, List<? extends TextExtraStruct> textExtraList, float f) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(fontType, "fontType");
        Intrinsics.checkNotNullParameter(textExtraList, "textExtraList");
        this.text = text;
        this.fontSizeSp = i;
        this.colorInt = i2;
        this.fontType = fontType;
        this.isDisAllowAllInteraction = z;
        this.textExtraList = textExtraList;
        this.alpha = f;
    }
}
