package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.related.adapter;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class RecycleViewParams {
    public final String LIZ;
    public final ColorStyle LIZIZ;
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecycleViewParams)) {
            return false;
        }
        RecycleViewParams recycleViewParams = (RecycleViewParams) obj;
        return Intrinsics.areEqual(this.LIZ, recycleViewParams.LIZ) && this.LIZIZ == recycleViewParams.LIZIZ && this.LIZJ == recycleViewParams.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecycleViewParams(eventType=");
        sb.append(this.LIZ);
        sb.append(", colorStyle=");
        sb.append(this.LIZIZ);
        sb.append(", trackItemShow=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ColorStyle {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ColorStyle[] $VALUES;
        public static final ColorStyle DARK;
        public static final ColorStyle LIGHT;

        public static EnumEntries<ColorStyle> getEntries() {
            return $ENTRIES;
        }

        public static ColorStyle[] values() {
            return (ColorStyle[]) $VALUES.clone();
        }

        static {
            ColorStyle colorStyle = new ColorStyle("LIGHT", 0);
            LIGHT = colorStyle;
            ColorStyle colorStyle2 = new ColorStyle("DARK", 1);
            DARK = colorStyle2;
            ColorStyle[] colorStyleArr = {colorStyle, colorStyle2};
            $VALUES = colorStyleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(colorStyleArr);
        }

        public static ColorStyle valueOf(String str) {
            return (ColorStyle) Enum.valueOf(ColorStyle.class, str);
        }

        public ColorStyle(String str, int i) {
        }
    }

    public RecycleViewParams() {
        ColorStyle colorStyle = ColorStyle.DARK;
        Intrinsics.checkNotNullParameter(colorStyle, "colorStyle");
        this.LIZ = "recommend_page";
        this.LIZIZ = colorStyle;
        this.LIZJ = true;
    }
}
