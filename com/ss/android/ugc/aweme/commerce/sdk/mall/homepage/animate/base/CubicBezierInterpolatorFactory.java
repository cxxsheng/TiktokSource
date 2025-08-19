package com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.animate.base;

import android.view.animation.Interpolator;
import androidx.core.view.animation.PathInterpolatorCompat;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class CubicBezierInterpolatorFactory {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type EASE;
        public static final Type EASE_IN;
        public static final Type EASE_IN_BACK;
        public static final Type EASE_IN_CIRC;
        public static final Type EASE_IN_CUBIC;
        public static final Type EASE_IN_EXPO;
        public static final Type EASE_IN_OUT;
        public static final Type EASE_IN_OUT_BACK;
        public static final Type EASE_IN_OUT_CIRC;
        public static final Type EASE_IN_OUT_CUBIC;
        public static final Type EASE_IN_OUT_QUAD;
        public static final Type EASE_IN_OUT_QUART;
        public static final Type EASE_IN_OUT_QUINT;
        public static final Type EASE_IN_OUT_SINE;
        public static final Type EASE_IN_QUAD;
        public static final Type EASE_IN_QUART;
        public static final Type EASE_IN_QUINT;
        public static final Type EASE_IN_SINE;
        public static final Type EASE_OUT;
        public static final Type EASE_OUT_BACK;
        public static final Type EASE_OUT_CIRC;
        public static final Type EASE_OUT_CUBIC;
        public static final Type EASE_OUT_EXPO;
        public static final Type EASE_OUT_QUAD;
        public static final Type EASE_OUT_QUART;
        public static final Type EASE_OUT_QUINT;
        public static final Type EASE_OUT_SINE;
        public static final Type LINEAR;
        public String tName;
        public float x1;
        public float x2;
        public float y1;
        public float y2;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        public final Interpolator create() {
            Interpolator interpolatorCreate = PathInterpolatorCompat.create(this.x1, this.y1, this.x2, this.y2);
            Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
            return interpolatorCreate;
        }

        static {
            Type type = new Type("EASE", 0, "EASE", 0.25f, 0.1f, 0.25f, 1.0f);
            EASE = type;
            Type type2 = new Type("LINEAR", 1, "LINEAR", 0.0f, 0.0f, 1.0f, 1.0f);
            LINEAR = type2;
            Type type3 = new Type("EASE_IN", 2, "EASE_IN", 0.42f, 0.0f, 1.0f, 1.0f);
            EASE_IN = type3;
            Type type4 = new Type("EASE_OUT", 3, "EASE_OUT", 0.0f, 0.0f, 0.58f, 1.0f);
            EASE_OUT = type4;
            Type type5 = new Type("EASE_IN_OUT", 4, "EASE_IN_OUT", 0.42f, 0.0f, 0.58f, 1.0f);
            EASE_IN_OUT = type5;
            Type type6 = new Type("EASE_IN_SINE", 5, "EASE_IN_SINE", 0.47f, 0.0f, 0.75f, 0.72f);
            EASE_IN_SINE = type6;
            Type type7 = new Type("EASE_OUT_SINE", 6, "EASE_OUT_SINE", 0.39f, 0.57f, 0.56f, 1.0f);
            EASE_OUT_SINE = type7;
            Type type8 = new Type("EASE_IN_OUT_SINE", 7, "EASE_IN_OUT_SINE", 0.45f, 0.05f, 0.55f, 0.95f);
            EASE_IN_OUT_SINE = type8;
            Type type9 = new Type("EASE_IN_QUAD", 8, "EASE_IN_QUAD", 0.55f, 0.09f, 0.68f, 0.53f);
            EASE_IN_QUAD = type9;
            Type type10 = new Type("EASE_OUT_QUAD", 9, "EASE_OUT_QUAD", 0.25f, 0.46f, 0.45f, 0.94f);
            EASE_OUT_QUAD = type10;
            Type type11 = new Type("EASE_IN_OUT_QUAD", 10, "EASE_IN_OUT_QUAD", 0.46f, 0.03f, 0.52f, 0.96f);
            EASE_IN_OUT_QUAD = type11;
            Type type12 = new Type("EASE_IN_CUBIC", 11, "EASE_IN_CUBIC", 0.55f, 0.06f, 0.68f, 0.19f);
            EASE_IN_CUBIC = type12;
            Type type13 = new Type("EASE_OUT_CUBIC", 12, "EASE_OUT_CUBIC", 0.22f, 0.61f, 0.36f, 1.0f);
            EASE_OUT_CUBIC = type13;
            Type type14 = new Type("EASE_IN_OUT_CUBIC", 13, "EASE_IN_OUT_CUBIC", 0.65f, 0.05f, 0.36f, 1.0f);
            EASE_IN_OUT_CUBIC = type14;
            Type type15 = new Type("EASE_IN_QUART", 14, "EASE_IN_QUART", 0.9f, 0.03f, 0.69f, 0.22f);
            EASE_IN_QUART = type15;
            Type type16 = new Type("EASE_OUT_QUART", 15, "EASE_OUT_QUART", 0.17f, 0.84f, 0.44f, 1.0f);
            EASE_OUT_QUART = type16;
            Type type17 = new Type("EASE_IN_OUT_QUART", 16, "EASE_IN_OUT_QUART", 0.77f, 0.0f, 0.18f, 1.0f);
            EASE_IN_OUT_QUART = type17;
            Type type18 = new Type("EASE_IN_QUINT", 17, "EASE_IN_QUINT", 0.76f, 0.05f, 0.86f, 0.06f);
            EASE_IN_QUINT = type18;
            Type type19 = new Type("EASE_OUT_QUINT", 18, "EASE_OUT_QUINT", 0.23f, 1.0f, 0.32f, 1.0f);
            EASE_OUT_QUINT = type19;
            Type type20 = new Type("EASE_IN_OUT_QUINT", 19, "EASE_IN_OUT_QUINT", 0.86f, 0.0f, 0.07f, 1.0f);
            EASE_IN_OUT_QUINT = type20;
            Type type21 = new Type("EASE_IN_EXPO", 20, "EASE_IN_EXPO", 0.95f, 0.05f, 0.8f, 0.04f);
            EASE_IN_EXPO = type21;
            Type type22 = new Type("EASE_OUT_EXPO", 21, "EASE_OUT_EXPO", 0.19f, 1.0f, 0.22f, 1.0f);
            EASE_OUT_EXPO = type22;
            Type type23 = new Type("EASE_IN_CIRC", 22, "EASE_IN_CIRC", 0.6f, 0.04f, 0.98f, 0.34f);
            EASE_IN_CIRC = type23;
            Type type24 = new Type("EASE_OUT_CIRC", 23, "EASE_OUT_CIRC", 0.08f, 0.82f, 0.17f, 1.0f);
            EASE_OUT_CIRC = type24;
            Type type25 = new Type("EASE_IN_OUT_CIRC", 24, "EASE_IN_OUT_CIRC", 0.79f, 0.14f, 0.15f, 0.86f);
            EASE_IN_OUT_CIRC = type25;
            Type type26 = new Type("EASE_IN_BACK", 25, "EASE_IN_BACK", 0.6f, -0.28f, 0.74f, 0.05f);
            EASE_IN_BACK = type26;
            Type type27 = new Type("EASE_OUT_BACK", 26, "EASE_OUT_BACK", 0.18f, 0.89f, 0.32f, 1.27f);
            EASE_OUT_BACK = type27;
            Type type28 = new Type("EASE_IN_OUT_BACK", 27, "EASE_IN_OUT_BACK", 0.68f, -0.55f, 0.27f, 1.55f);
            EASE_IN_OUT_BACK = type28;
            Type[] typeArr = {type, type2, type3, type4, type5, type6, type7, type8, type9, type10, type11, type12, type13, type14, type15, type16, type17, type18, type19, type20, type21, type22, type23, type24, type25, type26, type27, type28};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i, String str2, float f, float f2, float f3, float f4) {
            this.tName = str2;
            this.x1 = f;
            this.y1 = f2;
            this.x2 = f3;
            this.y2 = f4;
        }
    }
}
