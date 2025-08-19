package com.ss.android.ugc.aweme.dsp.musicforwarding;

import X.C02HA;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class StylePart implements C02HA {
    public final String backgroundColor;
    public final String[] colorPack3;
    public final String defaultColor;
    public final String highlightColor;
    public final String identifier;
    public final int isFromLuna;
    public int lyricsType;
    public final int musicType;

    public final StylePart copy(int i, int i2, int i3, String defaultColor, String highlightColor, String backgroundColor, String[] colorPack3, String identifier) {
        Intrinsics.checkNotNullParameter(defaultColor, "defaultColor");
        Intrinsics.checkNotNullParameter(highlightColor, "highlightColor");
        Intrinsics.checkNotNullParameter(backgroundColor, "backgroundColor");
        Intrinsics.checkNotNullParameter(colorPack3, "colorPack3");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        return new StylePart(i, i2, i3, defaultColor, highlightColor, backgroundColor, colorPack3, identifier);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StylePart(musicType=");
        sb.append(this.musicType);
        sb.append(", lyricsType=");
        sb.append(this.lyricsType);
        sb.append(", isFromLuna=");
        sb.append(this.isFromLuna);
        sb.append(", defaultColor=");
        sb.append(this.defaultColor);
        sb.append(", highlightColor=");
        sb.append(this.highlightColor);
        sb.append(", backgroundColor=");
        sb.append(this.backgroundColor);
        sb.append(", colorPack3=");
        sb.append(Arrays.toString(this.colorPack3));
        sb.append(", identifier=");
        sb.append(this.identifier);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final String[] getColorPack3() {
        return this.colorPack3;
    }

    public final String getDefaultColor() {
        return this.defaultColor;
    }

    public final String getHighlightColor() {
        return this.highlightColor;
    }

    public final String getIdentifier() {
        return this.identifier;
    }

    public final int getLyricsType() {
        return this.lyricsType;
    }

    public final int getMusicType() {
        return this.musicType;
    }

    public final int isFromLuna() {
        return this.isFromLuna;
    }

    public int hashCode() {
        return (((((((((((((this.musicType * 31) + this.lyricsType) * 31) + this.isFromLuna) * 31) + this.defaultColor.hashCode()) * 31) + this.highlightColor.hashCode()) * 31) + this.backgroundColor.hashCode()) * 31) + Arrays.hashCode(this.colorPack3)) * 31) + this.identifier.hashCode();
    }

    public final void setLyricsType(int i) {
        this.lyricsType = i;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(StylePart.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.dsp.musicforwarding.StylePart");
        StylePart stylePart = (StylePart) obj;
        if (this.musicType == stylePart.musicType && this.lyricsType == stylePart.lyricsType && this.isFromLuna == stylePart.isFromLuna && Intrinsics.areEqual(this.defaultColor, stylePart.defaultColor) && Intrinsics.areEqual(this.highlightColor, stylePart.highlightColor) && Intrinsics.areEqual(this.backgroundColor, stylePart.backgroundColor) && Arrays.equals(this.colorPack3, stylePart.colorPack3) && Intrinsics.areEqual(this.identifier, stylePart.identifier)) {
            return true;
        }
        return false;
    }

    public StylePart(int i, int i2, int i3, String defaultColor, String highlightColor, String backgroundColor, String[] colorPack3, String identifier) {
        Intrinsics.checkNotNullParameter(defaultColor, "defaultColor");
        Intrinsics.checkNotNullParameter(highlightColor, "highlightColor");
        Intrinsics.checkNotNullParameter(backgroundColor, "backgroundColor");
        Intrinsics.checkNotNullParameter(colorPack3, "colorPack3");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        this.musicType = i;
        this.lyricsType = i2;
        this.isFromLuna = i3;
        this.defaultColor = defaultColor;
        this.highlightColor = highlightColor;
        this.backgroundColor = backgroundColor;
        this.colorPack3 = colorPack3;
        this.identifier = identifier;
    }
}
