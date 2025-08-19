package com.edu.onetex.latex.graphic;

import X.C2220381BoX;
import android.app.Application;
import android.graphics.Typeface;
import com.edu.onetex.OneTeXInitializer;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class Font {
    public static final C2220381BoX Companion = new Object() { // from class: X.1BoX
    };
    public final boolean isItalic;
    public final float size;
    public final Typeface typeface;

    public final float getSize() {
        return this.size;
    }

    public final Typeface getTypeface() {
        return this.typeface;
    }

    public final boolean isItalic() {
        return this.isItalic;
    }

    public final Font deriveFont(int i) {
        if (this.typeface.getStyle() == i) {
            return this;
        }
        Typeface typeface = Typeface.create(this.typeface, i);
        Intrinsics.checkNotNullExpressionValue(typeface, "typeface");
        return new Font(typeface, this.size, this.isItalic);
    }

    @JvmStatic
    public static final Font create(String str, float f) {
        Companion.getClass();
        OneTeXInitializer oneTeXInitializer = OneTeXInitializer.INSTANCE;
        if (oneTeXInitializer.getApplication$onetex_release() != null) {
            Application application$onetex_release = oneTeXInitializer.getApplication$onetex_release();
            Intrinsics.checkNotNull(application$onetex_release);
            Typeface tf = Typeface.createFromAsset(application$onetex_release.getAssets(), str);
            Intrinsics.checkNotNullExpressionValue(tf, "tf");
            return new Font(tf, f, false);
        }
        throw new IllegalStateException("application 没有初始化");
    }

    public Font(Typeface typeface, float f, boolean z) {
        Intrinsics.checkNotNullParameter(typeface, "typeface");
        this.typeface = typeface;
        this.size = f;
        this.isItalic = z;
    }

    @JvmStatic
    public static final Font create(String str, int i, float f) {
        Companion.getClass();
        int i2 = 1;
        boolean z = false;
        if (i != 2 && i != 3) {
            if (i != 4 && i != 5) {
                if (i == 6) {
                    z = true;
                } else {
                    i2 = 0;
                }
            } else {
                z = true;
                i2 = 0;
            }
        }
        Typeface typeface = Typeface.create(str, i2);
        Intrinsics.checkNotNullExpressionValue(typeface, "typeface");
        return new Font(typeface, f, z);
    }
}
