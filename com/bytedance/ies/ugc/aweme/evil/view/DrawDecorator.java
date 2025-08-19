package com.bytedance.ies.ugc.aweme.evil.view;

import X.C1872730yiy;
import X.C1872920yjH;

/* loaded from: classes32.dex */
public final class DrawDecorator {
    public final C1872920yjH LIZ = new C1872920yjH();
    public final C1872730yiy LIZIZ = new C1872730yiy();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class BorderStyle {
        public static final /* synthetic */ BorderStyle[] $VALUES;
        public static final BorderStyle SOLID;

        static {
            BorderStyle borderStyle = new BorderStyle();
            SOLID = borderStyle;
            $VALUES = new BorderStyle[]{borderStyle};
        }

        public static BorderStyle valueOf(String str) {
            return (BorderStyle) Enum.valueOf(BorderStyle.class, str);
        }

        public static BorderStyle[] values() {
            return (BorderStyle[]) $VALUES.clone();
        }
    }
}
