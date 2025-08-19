package com.bytedance.ies.ugc.aha.util.component;

import android.app.Activity;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;

/* loaded from: classes13.dex */
public final class ActivityUtil {
    public static final ActivityUtil INSTANCE = new ActivityUtil();

    public final synchronized Activity[] LIZ() {
        return ActivityStack.getActivityStack();
    }

    public final synchronized Activity LIZIZ() {
        return ActivityStack.getTopActivity();
    }

    public final synchronized Activity LIZJ() {
        return ActivityStack.getValidTopActivity();
    }

    public final synchronized Activity[] getStartedActivities() {
        return ActivityStack.getStartedActivitys();
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "This function can not finish a stopped but not destroyed", replaceWith = @ReplaceWith(expression = "finishAllActivitiesFromStack()", imports = {"com.bytedance.ies.ugc.aha.util.component.ActivityUtil.finishAllActivitiesFromStack"}))
    public final void finishAllActivities() {
        Activity[] startedActivities = getStartedActivities();
        if (startedActivities != null) {
            for (Activity activity : startedActivities) {
                activity.finish();
                activity.overridePendingTransition(0, 0);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0067 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.app.Activity getActivityByContext(android.content.Context r9) {
        /*
            r8 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r6 = 1
            r7 = 0
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
        Lc:
            boolean r0 = r9 instanceof android.content.ContextWrapper
            if (r0 == 0) goto L7a
            boolean r0 = r9 instanceof android.app.Activity
            if (r0 == 0) goto L29
            android.app.Activity r9 = (android.app.Activity) r9
        L16:
            if (r9 == 0) goto L27
            boolean r0 = r9.isFinishing()
            if (r0 != 0) goto L27
            boolean r0 = r9.isDestroyed()
            if (r0 != 0) goto L27
        L24:
            if (r6 == 0) goto L7c
            return r9
        L27:
            r6 = 0
            goto L24
        L29:
            java.lang.Class r0 = r9.getClass()
            java.lang.String r1 = r0.getName()
            java.lang.String r0 = "com.android.internal.policy.DecorContext"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L64
            java.lang.Class r1 = r9.getClass()     // Catch: java.lang.Exception -> L58
            java.lang.String r0 = "mActivityContext"
            java.lang.reflect.Field r0 = r1.getDeclaredField(r0)     // Catch: java.lang.Exception -> L58
            r0.setAccessible(r6)     // Catch: java.lang.Exception -> L58
            java.lang.Object r1 = r0.get(r9)     // Catch: java.lang.Exception -> L58
            java.lang.String r0 = "null cannot be cast to non-null type java.lang.ref.WeakReference<android.app.Activity?>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)     // Catch: java.lang.Exception -> L58
            java.lang.ref.WeakReference r1 = (java.lang.ref.WeakReference) r1     // Catch: java.lang.Exception -> L58
            java.lang.Object r0 = r1.get()     // Catch: java.lang.Exception -> L58
            android.app.Activity r0 = (android.app.Activity) r0     // Catch: java.lang.Exception -> L58
            goto L65
        L58:
            r4 = move-exception
            java.lang.String r3 = "c.b.ie.u.ah.uti.com3.act52"
            java.lang.String r2 = "getActivityFromDecorContext"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L64:
            r0 = r7
        L65:
            if (r0 == 0) goto L69
            r9 = r0
            goto L16
        L69:
            r5.add(r9)
            android.content.ContextWrapper r9 = (android.content.ContextWrapper) r9
            android.content.Context r9 = r9.getBaseContext()
            if (r9 == 0) goto L7a
            boolean r0 = r5.contains(r9)
            if (r0 == 0) goto Lc
        L7a:
            r9 = r7
            goto L16
        L7c:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aha.util.component.ActivityUtil.getActivityByContext(android.content.Context):android.app.Activity");
    }
}
