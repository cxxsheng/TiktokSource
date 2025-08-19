package com.bytedance.timonbase;

import X.C1242890iL6;
import X.C1243510iM6;
import X.C471510IUg;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.timonbase.config.TMSettingFetcher;
import com.bytedance.timonbase.report.TimonCombineLog;
import com.bytedance.timonbase.scene.PageDataManager;
import com.bytedance.timonbase.scene.ScenesDetector;
import com.bytedance.timonbase.utils.EnumUtils$Priority;
import com.bytedance.timonbase.utils.EnumUtils$WorkType;
import com.bytedance.timonbase.utils.TMThreadUtils;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS18S1200100_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class TMBaseLifecycleService implements ITMLifecycleService {
    public static volatile TMBaseLifecycleService LIZ;

    public static TMBaseLifecycleService LIZIZ() {
        if (LIZ == null) {
            synchronized (TMBaseLifecycleService.class) {
                if (LIZ == null) {
                    LIZ = new TMBaseLifecycleService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final String LIZ() {
        return "timon_base";
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJJIJIIJIL() {
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final boolean enable() {
        return true;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final EnumUtils$WorkType LJJ() {
        return EnumUtils$WorkType.MAIN;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final EnumUtils$Priority priority() {
        return EnumUtils$Priority.MIDDLE;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void onConfigUpdate() {
        boolean z = ScenesDetector.LIZ;
        ScenesDetector.LJIILL();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJJIFFI() {
        ScenesDetector scenesDetector = ScenesDetector.LJIILJJIL;
        ScenesDetector.LIZJ = true;
        ScenesDetector.LJIILIIL(ScenesDetector.LIZIZ(scenesDetector, false, false, false, false, false, 63));
        TMSettingFetcher.d.invoke();
        C471510IUg.LIZIZ();
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJIIJJI(int i, String str, Function0<String> function0, Application application, C1243510iM6 c1243510iM6) {
        PageDataManager.LJ.getClass();
        final PageDataManager pageDataManagerLIZ = C1242890iL6.LIZ();
        pageDataManagerLIZ.getClass();
        Context applicationContext = application.getApplicationContext();
        if (!(applicationContext instanceof Application)) {
            applicationContext = null;
        }
        Application application2 = (Application) applicationContext;
        if (application2 != null) {
            application2.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.0iL7
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityDestroyed(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityPaused(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStarted(Activity activity) {
                    pageDataManagerLIZ.getClass();
                    PageDataManager.LIZIZ(activity);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStopped(Activity activity) {
                    int iHashCode = activity.hashCode();
                    C1242890iL6 c1242890iL6 = PageDataManager.LJ;
                    c1242890iL6.getClass();
                    if (iHashCode == PageDataManager.LIZJ) {
                        c1242890iL6.getClass();
                        PageDataManager.LIZIZ = "null";
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityResumed(Activity activity) {
                    PageDataManager pageDataManager = pageDataManagerLIZ;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    pageDataManager.getClass();
                    Lazy lazy = TMThreadUtils.LIZ;
                    TMThreadUtils.LIZ(new ALambdaS18S1200100_27(pageDataManager, activity, jCurrentTimeMillis, "onResumed", 2));
                    Lazy lazy2 = TimonCombineLog.LIZ;
                    String activityName = activity.getClass().getName();
                    if (!Intrinsics.areEqual(activityName, TimonCombineLog.LJ)) {
                        Intrinsics.checkExpressionValueIsNotNull(activityName, "activityName");
                        TimonCombineLog.LJ = activityName;
                        TimonCombineLog.LIZ("current_page", activityName);
                    }
                    pageDataManagerLIZ.getClass();
                    PageDataManager.LIZIZ(activity);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityCreated(Activity activity, Bundle bundle) {
                    pageDataManagerLIZ.getClass();
                    PageDataManager.LIZIZ(activity);
                }
            });
        }
    }
}
