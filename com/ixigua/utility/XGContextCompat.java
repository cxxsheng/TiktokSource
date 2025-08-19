package com.ixigua.utility;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import androidx.appcompat.widget.AppCompatDrawableManager;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.Logger;

/* loaded from: classes32.dex */
public final class XGContextCompat {
    public static int getColor(Context context, int i) {
        if (context == null) {
            context = GlobalContext.LIZ;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i);
    }

    public static String getString(Context context, int i) {
        if (context == null) {
            context = GlobalContext.LIZ;
        }
        return context.getString(i);
    }

    public static Drawable getDrawable(Context context, int i) {
        if (i == 0) {
            return null;
        }
        if (context == null) {
            context = GlobalContext.LIZ;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            return ContextCompat.getDrawable(context, i);
        }
        try {
            return AppCompatDrawableManager.get().getDrawable(context, i);
        } catch (Throwable th) {
            if (Logger.debug()) {
                Logger.throwException(th);
            }
            return null;
        }
    }
}
