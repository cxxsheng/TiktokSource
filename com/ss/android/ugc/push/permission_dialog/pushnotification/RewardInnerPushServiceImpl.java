package com.ss.android.ugc.push.permission_dialog.pushnotification;

import X.C01GU;
import X.C1105170eky;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.awemepushapi.IRewardInnerPushService;
import com.ss.android.ugc.push.permission_dialog.pushnotification.RewardInnerPushServiceImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class RewardInnerPushServiceImpl implements IRewardInnerPushService {
    public static volatile RewardInnerPushServiceImpl LIZ;

    public static RewardInnerPushServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (RewardInnerPushServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new RewardInnerPushServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static IRewardInnerPushService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRewardInnerPushService.class, false);
        if (serviceFromMap != null) {
            return (IRewardInnerPushService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.awemepushapi.IRewardInnerPushService
    public final void showPushNotification(final Object obj, final String taskName, final Function1<? super String, Unit> function1) {
        Application application;
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null && !currentActivity.isFinishing()) {
            LIZJ(obj, currentActivity, taskName, function1);
            return;
        }
        ALog.i("RewardInnerPushServiceImpl", "context is null， add activity resume");
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (!(applicationContext instanceof Application) || (application = (Application) applicationContext) == null) {
            return;
        }
        application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.0KH7
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(outState, "outState");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                Application application2;
                Intrinsics.checkNotNullParameter(activity, "activity");
                ALog.i("RewardInnerPushServiceImpl", "activity is ready， show notification now");
                RewardInnerPushServiceImpl rewardInnerPushServiceImpl = this.a;
                Object obj2 = obj;
                String str = taskName;
                Function1<String, Unit> function12 = function1;
                rewardInnerPushServiceImpl.getClass();
                RewardInnerPushServiceImpl.LIZJ(obj2, activity, str, function12);
                Context applicationContext2 = AppContextManager.INSTANCE.getApplicationContext();
                if ((applicationContext2 instanceof Application) && (application2 = (Application) applicationContext2) != null) {
                    application2.unregisterActivityLifecycleCallbacks(this);
                }
            }
        });
    }

    public static void LIZJ(Object obj, Context context, String str, Function1 function1) {
        if (obj instanceof C01GU) {
            new CommonPushNotification(context).showPushNotification(obj, str);
        } else if (obj instanceof C1105170eky) {
            new RewardPushNotification(context, function1).showPushNotification(obj, str);
        } else {
            ALog.i("RewardInnerPushServiceImpl", "current type not support");
        }
    }
}
