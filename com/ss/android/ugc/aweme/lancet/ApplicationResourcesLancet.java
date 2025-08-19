package com.ss.android.ugc.aweme.lancet;

import X.C0IS9;
import X.C1276110jCg;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes21.dex */
public class ApplicationResourcesLancet {
    public Drawable getDrawable(int i) {
        Drawable drawable = (Drawable) Origin.callThrowOne();
        C1276110jCg.LIZ(drawable, i, (Resources) This.get());
        return drawable;
    }

    public String getString(int i) {
        String strLIZ = C0IS9.LIZ(i);
        if (strLIZ != null) {
            return strLIZ;
        }
        String str = (String) Origin.callThrowOne();
        C0IS9.LIZIZ(i, str);
        return str;
    }

    public Drawable getDrawable(int i, Resources.Theme theme) {
        Drawable drawable = (Drawable) Origin.callThrowOne();
        C1276110jCg.LIZ(drawable, i, (Resources) This.get());
        return drawable;
    }

    public Drawable getDrawableForDensity(int i, int i2) {
        Drawable drawable = (Drawable) Origin.callThrowOne();
        C1276110jCg.LIZ(drawable, i, (Resources) This.get());
        return drawable;
    }

    public Drawable getDrawableForDensity(int i, int i2, Resources.Theme theme) {
        Drawable drawable = (Drawable) Origin.call();
        C1276110jCg.LIZ(drawable, i, (Resources) This.get());
        return drawable;
    }
}
