package com.bytedance.dux.theme;

import X.C1271890j5s;
import X.C1EI9;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ThemeHelperKt {
    public static final Context LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return C1271890j5s.LIZ(context, false);
    }

    public static final Context LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return C1271890j5s.LIZ(context, true);
    }

    public static final Drawable getLightDrawable(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        try {
            return ContextCompat.getDrawable(LIZ(context), i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.du.the.ThemeHelperKt", "gligdra1", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("获取浅色资源时 ResNotFound: resId=");
            sb.append(i);
            sb.append(", errorMsg=");
            sb.append(e.getMessage());
            C1EI9.LIZIZ("dux.ThemeHelper", StringBuilderCache.release(sb), e);
            C1EI9.LIZIZ("dux.ThemeHelper", "Context.getLightDrawable will return null", null);
            return null;
        }
    }

    public static final Drawable getNightDrawable(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        try {
            return ContextCompat.getDrawable(LIZIZ(context), i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.du.the.ThemeHelperKt", "gnigdra1", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("获取深色资源时 ResNotFound: resId=");
            sb.append(i);
            sb.append(", errorMsg=");
            sb.append(e.getMessage());
            C1EI9.LIZIZ("dux.ThemeHelper", StringBuilderCache.release(sb), e);
            C1EI9.LIZIZ("dux.ThemeHelper", "Context.getNightDrawable will return null", null);
            return null;
        }
    }
}
