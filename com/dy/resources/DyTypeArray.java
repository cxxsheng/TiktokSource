package com.dy.resources;

import X.C1276050jCa;
import X.C1276110jCg;
import X.InterfaceC1276080jCd;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import java.lang.reflect.Field;

/* loaded from: classes21.dex */
public class DyTypeArray extends TypedArray {
    public static Field mValueField;
    public TypedValue copyMValue;
    public boolean failed;

    private TypedValue getTypedValue() throws NoSuchFieldException, SecurityException {
        TypedValue typedValue = this.copyMValue;
        if (typedValue != null) {
            return typedValue;
        }
        Field declaredField = mValueField;
        if (declaredField == null) {
            declaredField = TypedArray.class.getDeclaredField("mValue");
            declaredField.setAccessible(true);
            mValueField = declaredField;
        }
        TypedValue typedValue2 = (TypedValue) declaredField.get(this);
        this.copyMValue = typedValue2;
        return typedValue2;
    }

    public DyTypeArray(Resources resources) {
        super(resources);
    }

    public Drawable getDrawableForDensity(int i, int i2) {
        InterfaceC1276080jCd interfaceC1276080jCd;
        Drawable drawableForDensity = super.getDrawableForDensity(i, i2);
        if (!this.failed) {
            try {
                TypedValue typedValue = getTypedValue();
                int i3 = typedValue.resourceId;
                int i4 = typedValue.assetCookie;
                int i5 = typedValue.data;
                int i6 = typedValue.density;
                CharSequence charSequence = typedValue.string;
                if (C1276110jCg.LIZ && (interfaceC1276080jCd = C1276110jCg.LIZLLL) != null && (drawableForDensity instanceof BitmapDrawable)) {
                    ((C1276050jCa) interfaceC1276080jCd).LIZ(i3, i4, i5, i6, charSequence);
                    return drawableForDensity;
                }
            } catch (Exception unused) {
                this.failed = true;
            }
        }
        return drawableForDensity;
    }
}
