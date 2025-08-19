package io.github.alexzhirkevich.compottie.assets;

import X.C387540F1h;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class LottieFontSpec {
    public final int LIZ;
    public final C387540F1h LIZIZ;
    public final float LIZJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class FontOrigin {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FontOrigin[] $VALUES;
        public static final FontOrigin CssUrl;
        public static final FontOrigin FontUrl;
        public static final FontOrigin Local;
        public static final FontOrigin ScriptUrl;
        public static final FontOrigin Unknown;

        public static EnumEntries<FontOrigin> getEntries() {
            return $ENTRIES;
        }

        public static FontOrigin[] values() {
            return (FontOrigin[]) $VALUES.clone();
        }

        static {
            FontOrigin fontOrigin = new FontOrigin("Local", 0);
            Local = fontOrigin;
            FontOrigin fontOrigin2 = new FontOrigin("CssUrl", 1);
            CssUrl = fontOrigin2;
            FontOrigin fontOrigin3 = new FontOrigin("ScriptUrl", 2);
            ScriptUrl = fontOrigin3;
            FontOrigin fontOrigin4 = new FontOrigin("FontUrl", 3);
            FontUrl = fontOrigin4;
            FontOrigin fontOrigin5 = new FontOrigin("Unknown", 4);
            Unknown = fontOrigin5;
            FontOrigin[] fontOriginArr = {fontOrigin, fontOrigin2, fontOrigin3, fontOrigin4, fontOrigin5};
            $VALUES = fontOriginArr;
            $ENTRIES = EnumEntriesKt.enumEntries(fontOriginArr);
        }

        public static FontOrigin valueOf(String str) {
            return (FontOrigin) Enum.valueOf(FontOrigin.class, str);
        }

        public FontOrigin(String str, int i) {
        }
    }

    public LottieFontSpec(String family, String name, int i, C387540F1h weight, FontOrigin origin, float f) {
        Intrinsics.checkNotNullParameter(family, "family");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(weight, "weight");
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.LIZ = i;
        this.LIZIZ = weight;
        this.LIZJ = f;
    }
}
