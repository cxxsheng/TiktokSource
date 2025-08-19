package com.ss.android.ugc.aweme.teen.common.utlis;

import android.app.Activity;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ActivityUtils {
    public static final ActivityUtils INSTANCE = new ActivityUtils();

    public final void clearActivityAboveBottom() {
        Activity[] activityStack = ActivityStack.getActivityStack();
        for (int length = activityStack.length - 1; length > 0; length--) {
            Activity activity = activityStack[length];
            if (activity != null) {
                activity.finish();
            }
        }
    }

    public final Activity getSecondTopActivity() {
        Activity[] activityStack = ActivityStack.getActivityStack();
        if (activityStack != null && activityStack.length >= 2) {
            return activityStack[activityStack.length - 2];
        }
        return null;
    }

    public final Activity getThirdTopActivity() {
        Activity[] activityStack = ActivityStack.getActivityStack();
        if (activityStack != null && activityStack.length >= 3) {
            return activityStack[activityStack.length - 3];
        }
        return null;
    }

    public final Activity getTeenMainActivityInBottom() {
        Activity activity;
        Activity[] activityStack = ActivityStack.getActivityStack();
        if (activityStack == null || activityStack.length == 0 || (activity = activityStack[0]) == null || !Intrinsics.areEqual(activity.getClass().getName(), "com.ss.android.ugc.aweme.teen.homepage.ui.TeenMainActivity")) {
            return null;
        }
        return activity;
    }
}
