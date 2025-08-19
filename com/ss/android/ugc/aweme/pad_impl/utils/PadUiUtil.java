package com.ss.android.ugc.aweme.pad_impl.utils;

import X.C109X;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PadUiUtil {
    public static final Lazy LIZ;

    static {
        UIUtils.getStatusBarHeight(AppContextManager.INSTANCE.getApplicationContext());
        LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(802));
    }

    public static boolean LIZIZ() {
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if (validTopActivity != null) {
            return LIZJ(validTopActivity);
        }
        return LIZJ(AppContextManager.INSTANCE.getApplicationContext());
    }

    public static int[] LIZ(Activity activity) {
        Display defaultDisplay;
        Intrinsics.checkNotNullParameter(activity, "activity");
        WindowManager windowManager = activity.getWindowManager();
        if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            try {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                defaultDisplay.getRealMetrics(displayMetrics);
                return new int[]{displayMetrics.widthPixels, displayMetrics.heightPixels};
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.ut.pad18", "gcuscrsi", "java/lang/Exception", ProfileManager.VERSION);
                C109X.LIZJ("PadUiUtil", e);
            }
        } else {
            C109X.LIZIZ("PadUiUtil", "get current screen size , display is NULL!!");
        }
        return new int[]{ScreenUtils.getScreenWidth(activity), ScreenUtils.getScreenHeight(activity)};
    }

    @Deprecated(message = "直接用无参的方法判断，优先使用Activity校验横竖屏")
    public static boolean LIZJ(Context context) {
        Resources resources;
        Configuration configuration;
        Display defaultDisplay;
        Display defaultDisplay2;
        if (context instanceof Activity) {
            WindowManager windowManager = ((Activity) context).getWindowManager();
            if (windowManager != null && (defaultDisplay2 = windowManager.getDefaultDisplay()) != null) {
                int rotation = defaultDisplay2.getRotation();
                if (rotation != 1 && rotation != 3) {
                    return false;
                }
            } else {
                return false;
            }
        } else {
            Activity validTopActivity = ActivityStack.getValidTopActivity();
            if (validTopActivity != null) {
                WindowManager windowManager2 = validTopActivity.getWindowManager();
                if (windowManager2 != null && (defaultDisplay = windowManager2.getDefaultDisplay()) != null) {
                    int rotation2 = defaultDisplay.getRotation();
                    if (rotation2 == 1 || rotation2 == 3) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            if (context != null && (resources = context.getResources()) != null && (configuration = resources.getConfiguration()) != null && configuration.orientation == 2) {
                return true;
            }
            return false;
        }
        return true;
    }
}
