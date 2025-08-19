package com.google.android.material.internal;

import X.C1289110jXe;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.TintTypedArray;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes43.dex */
public final class ThemeEnforcement {
    public static final int[] APPCOMPAT_CHECK_ATTRS = {R.attr.colorPrimary};
    public static final int[] MATERIAL_CHECK_ATTRS = {R.attr.__res_0x7f040312};

    public static void checkCompatibleTheme(Context context, AttributeSet attributeSet, int i, int i2) {
        com_google_android_material_internal_ThemeEnforcement_com_ss_android_ugc_aweme_lancet_view_AppCompatLancet_checkCompatibleTheme(context, attributeSet, i, i2);
    }

    public static void checkTextAppearance(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2, int... iArr2) {
        com_google_android_material_internal_ThemeEnforcement_com_ss_android_ugc_aweme_lancet_view_AppCompatLancet_checkTextAppearance(context, attributeSet, iArr, i, i2, iArr2);
    }

    public static void checkAppCompatTheme(Context context) {
        checkTheme(context, APPCOMPAT_CHECK_ATTRS, "Theme.AppCompat");
    }

    public static void checkMaterialTheme(Context context) {
        checkTheme(context, MATERIAL_CHECK_ATTRS, "Theme.MaterialComponents");
    }

    public static boolean isAppCompatTheme(Context context) {
        return isTheme(context, APPCOMPAT_CHECK_ATTRS);
    }

    public static boolean isMaterialTheme(Context context) {
        return isTheme(context, MATERIAL_CHECK_ATTRS);
    }

    public static boolean isTheme(Context context, int[] iArr) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(0);
        typedArrayObtainStyledAttributes.recycle();
        return zHasValue;
    }

    public static void checkTheme(Context context, int[] iArr, String str) {
        if (isTheme(context, iArr)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("The style on this component requires your app theme to be ");
        sb.append(str);
        sb.append(" (or a descendant).");
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static void com_google_android_material_internal_ThemeEnforcement_com_ss_android_ugc_aweme_lancet_view_AppCompatLancet_checkCompatibleTheme(Context context, AttributeSet attributeSet, int i, int i2) {
        if (!C1289110jXe.LIZ()) {
            com_google_android_material_internal_ThemeEnforcement__checkCompatibleTheme$___twin___(context, attributeSet, i, i2);
        }
    }

    public static void com_google_android_material_internal_ThemeEnforcement__checkCompatibleTheme$___twin___(Context context, AttributeSet attributeSet, int i, int i2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{android.R.attr.textAppearance, R.attr.__res_0x7f040599, R.attr.__res_0x7f04059a}, i, i2);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(1, false);
        typedArrayObtainStyledAttributes.recycle();
        if (z) {
            checkMaterialTheme(context);
        }
        checkAppCompatTheme(context);
    }

    public static void com_google_android_material_internal_ThemeEnforcement_com_ss_android_ugc_aweme_lancet_view_AppCompatLancet_checkTextAppearance(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2, int[] iArr2) {
        if (!C1289110jXe.LIZ()) {
            com_google_android_material_internal_ThemeEnforcement__checkTextAppearance$___twin___(context, attributeSet, iArr, i, i2, iArr2);
        }
    }

    public static TypedArray obtainStyledAttributes(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2, int... iArr2) {
        checkCompatibleTheme(context, attributeSet, i, i2);
        checkTextAppearance(context, attributeSet, iArr, i, i2, iArr2);
        return context.obtainStyledAttributes(attributeSet, iArr, i, i2);
    }

    public static TintTypedArray obtainTintedStyledAttributes(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2, int... iArr2) {
        checkCompatibleTheme(context, attributeSet, i, i2);
        checkTextAppearance(context, attributeSet, iArr, i, i2, iArr2);
        return TintTypedArray.obtainStyledAttributes(context, attributeSet, iArr, i, i2);
    }

    public static boolean isCustomTextAppearanceValid(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2, int... iArr2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, i2);
        for (int i3 : iArr2) {
            if (typedArrayObtainStyledAttributes.getResourceId(i3, -1) == -1) {
                typedArrayObtainStyledAttributes.recycle();
                return false;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return true;
    }

    public static void com_google_android_material_internal_ThemeEnforcement__checkTextAppearance$___twin___(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2, int... iArr2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{android.R.attr.textAppearance, R.attr.__res_0x7f040599, R.attr.__res_0x7f04059a}, i, i2);
        boolean zIsCustomTextAppearanceValid = false;
        if (!typedArrayObtainStyledAttributes.getBoolean(2, false)) {
            typedArrayObtainStyledAttributes.recycle();
            return;
        }
        if (iArr2 != null && iArr2.length != 0) {
            zIsCustomTextAppearanceValid = isCustomTextAppearanceValid(context, attributeSet, iArr, i, i2, iArr2);
        } else if (typedArrayObtainStyledAttributes.getResourceId(0, -1) != -1) {
            zIsCustomTextAppearanceValid = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (zIsCustomTextAppearanceValid) {
        } else {
            throw new IllegalArgumentException("This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant).");
        }
    }
}
