package com.bytedance.commerce.base.res;

import android.app.Application;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.context.ApplicationUtil;
import java.util.Arrays;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ResUtilKt {
    public static final int getColor(int i) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(ApplicationUtil.INSTANCE.getApplication(), i);
    }

    public static final Drawable getDrawable(int i) {
        return ContextCompat.getDrawable(ApplicationUtil.INSTANCE.getApplication(), i);
    }

    public static final String getString(int i) {
        String string = ApplicationUtil.INSTANCE.getApplication().getString(i);
        Intrinsics.checkExpressionValueIsNotNull(string, "ApplicationUtil.applicat…tString(\n        id\n    )");
        return string;
    }

    public static final String format(int i, List<? extends Object> list) {
        Application application = ApplicationUtil.INSTANCE.getApplication();
        Object[] array = list.toArray(new Object[0]);
        if (array != null) {
            String string = application.getString(i, Arrays.copyOf(array, array.length));
            Intrinsics.checkExpressionValueIsNotNull(string, "ApplicationUtil.applicat…id, *args.toTypedArray())");
            return string;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
    }
}
