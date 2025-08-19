package com.bytedance.minigame.bdp.unitycontainer.utils;

import android.app.Activity;
import android.os.Build;
import android.view.WindowManager;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class SCUIUtils {
    public static final SCUIUtils INSTANCE = new SCUIUtils();

    @JvmStatic
    public static final void initFullScreenBeforeSetContentView(Activity activity, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @JvmStatic
    public static final void checkNotchInScreen(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (DevicesUtil.hasNotchInScreen(activity)) {
            DevicesUtil.setFullScreenWindowLayoutInDisplayCutout(activity.getWindow());
        }
        if (Build.VERSION.SDK_INT >= 28) {
            WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
            Intrinsics.checkNotNullExpressionValue(attributes, "activity.window.attributes");
            attributes.layoutInDisplayCutoutMode = 1;
            activity.getWindow().setAttributes(attributes);
        }
    }
}
