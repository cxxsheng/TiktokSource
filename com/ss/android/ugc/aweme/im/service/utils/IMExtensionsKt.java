package com.ss.android.ugc.aweme.im.service.utils;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.ContextThemeWrapper;
import androidx.fragment.app.FragmentActivity;
import com.im.platform.PlatformAbility;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class IMExtensionsKt {
    public static final boolean isNonNullOrEmpty(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public static final Activity LIZ(Context context) {
        ContextWrapper contextWrapper;
        Intrinsics.checkNotNullParameter(context, "<this>");
        while (context != null) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            if ((context instanceof ContextThemeWrapper) && (contextWrapper = (ContextWrapper) context) != null) {
                context = contextWrapper.getBaseContext();
            } else {
                context = null;
            }
        }
        return null;
    }

    public static final Activity LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Activity activityLIZ = LIZ(context);
        if (activityLIZ == null) {
            return PlatformAbility.LIZIZ.getApplication().getCurrentActivity();
        }
        return activityLIZ;
    }

    public static final FragmentActivity LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        FragmentActivity fragmentActivityAsFragmentActivity = asFragmentActivity(context);
        if (fragmentActivityAsFragmentActivity == null) {
            Activity currentActivity = PlatformAbility.LIZIZ.getApplication().getCurrentActivity();
            if (currentActivity instanceof FragmentActivity) {
                return (FragmentActivity) currentActivity;
            }
            return null;
        }
        return fragmentActivityAsFragmentActivity;
    }

    public static final FragmentActivity asFragmentActivity(Context context) {
        ContextWrapper contextWrapper;
        Intrinsics.checkNotNullParameter(context, "<this>");
        while (context != null) {
            if (context instanceof Activity) {
                if (!(context instanceof FragmentActivity)) {
                    return null;
                }
                return (FragmentActivity) context;
            }
            if ((context instanceof ContextThemeWrapper) && (contextWrapper = (ContextWrapper) context) != null) {
                context = contextWrapper.getBaseContext();
            } else {
                context = null;
            }
        }
        return null;
    }
}
