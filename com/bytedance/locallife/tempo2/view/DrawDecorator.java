package com.bytedance.locallife.tempo2.view;

import X.C1872740yiz;
import X.C1872910yjG;

/* loaded from: classes32.dex */
public final class DrawDecorator {
    public final C1872910yjG LIZ = new C1872910yjG();
    public final C1872740yiz LIZIZ = new C1872740yiz();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class BorderStyle {
        public static final /* synthetic */ BorderStyle[] $VALUES;
        public static final BorderStyle SOLID;

        public static BorderStyle valueOf(String str) {
            return (BorderStyle) Enum.valueOf(BorderStyle.class, str);
        }

        public static BorderStyle[] values() {
            return (BorderStyle[]) $VALUES.clone();
        }

        static {
            BorderStyle borderStyle = new BorderStyle();
            SOLID = borderStyle;
            $VALUES = new BorderStyle[]{borderStyle};
        }
    }
}
