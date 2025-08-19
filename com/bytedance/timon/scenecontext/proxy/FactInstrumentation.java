package com.bytedance.timon.scenecontext.proxy;

import X.C1254720ieB;
import X.C1254760ieF;
import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.app.Instrumentation;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.PersistableBundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.inlet.entry.InstrumentationEntry;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.bytedance.timon.scenecontext.api.SceneInfoNode;
import com.bytedance.timon.scenecontext.api.SceneInfoType;
import java.lang.reflect.Field;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class FactInstrumentation extends Instrumentation {
    public Instrumentation mOrigin;

    public final void hook$scene_context_release() {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread");
            Field activityThreadField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("sCurrentActivityThread");
            Intrinsics.checkExpressionValueIsNotNull(activityThreadField, "activityThreadField");
            activityThreadField.setAccessible(true);
            Object obj = activityThreadField.get(null);
            Field instrumentationField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("mInstrumentation");
            Intrinsics.checkExpressionValueIsNotNull(instrumentationField, "instrumentationField");
            instrumentationField.setAccessible(true);
            Object obj2 = instrumentationField.get(obj);
            if (obj2 != null) {
                this.mOrigin = (Instrumentation) obj2;
                instrumentationField.set(obj, this);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Instrumentation");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.tim.scenecontext.pro15.FactInstrumentation", "hook$scene_context_release", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    private final void removeActivityLifeInfo(boolean z) {
        SceneContextTracker.pop(z);
    }

    @Override // android.app.Instrumentation
    public void callApplicationOnCreate(Application application) {
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation != null) {
            instrumentation.callApplicationOnCreate(application);
        } else {
            super.callApplicationOnCreate(application);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnDestroy(Activity activity) {
        boolean activityLifeInfo = setActivityLifeInfo(activity, "onDestroy");
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation != null) {
            instrumentation.callActivityOnDestroy(activity);
        } else {
            super.callActivityOnDestroy(activity);
        }
        removeActivityLifeInfo(activityLifeInfo);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnPause(Activity activity) {
        boolean activityLifeInfo = setActivityLifeInfo(activity, "onPause");
        try {
            Instrumentation instrumentation = this.mOrigin;
            if (instrumentation != null) {
                instrumentation.callActivityOnPause(activity);
            } else {
                super.callActivityOnPause(activity);
            }
        } finally {
            removeActivityLifeInfo(activityLifeInfo);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnRestart(Activity activity) {
        boolean activityLifeInfo = setActivityLifeInfo(activity, "onRestart");
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation != null) {
            instrumentation.callActivityOnRestart(activity);
        } else {
            super.callActivityOnRestart(activity);
        }
        removeActivityLifeInfo(activityLifeInfo);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnResume(Activity activity) {
        boolean activityLifeInfo = setActivityLifeInfo(activity, "onResume");
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation != null) {
            instrumentation.callActivityOnResume(activity);
        } else {
            super.callActivityOnResume(activity);
        }
        removeActivityLifeInfo(activityLifeInfo);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnStart(Activity activity) {
        boolean activityLifeInfo = setActivityLifeInfo(activity, "onStart");
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation != null) {
            instrumentation.callActivityOnStart(activity);
        } else {
            super.callActivityOnStart(activity);
        }
        removeActivityLifeInfo(activityLifeInfo);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnStop(Activity activity) {
        boolean activityLifeInfo = setActivityLifeInfo(activity, "onStop");
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation != null) {
            instrumentation.callActivityOnStop(activity);
        } else {
            super.callActivityOnStop(activity);
        }
        removeActivityLifeInfo(activityLifeInfo);
    }

    private final boolean setActivityLifeInfo(Activity activity, String str) {
        return SceneContextTracker.push(activity, str, SceneInfoType.activity.name());
    }

    @Override // android.app.Instrumentation
    public boolean onException(Object obj, Throwable th) {
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation != null) {
            return instrumentation.onException(obj, th);
        }
        return super.onException(obj, th);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnCreate(Activity activity, Bundle bundle) {
        boolean activityLifeInfo = setActivityLifeInfo(activity, "onCreate");
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation != null) {
            instrumentation.callActivityOnCreate(activity, bundle);
        } else {
            super.callActivityOnCreate(activity, bundle);
        }
        removeActivityLifeInfo(activityLifeInfo);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnNewIntent(Activity activity, Intent intent) {
        InstrumentationEntry.callActivityOnNewIntent(activity, intent);
        boolean activityLifeInfo = setActivityLifeInfo(activity, "onNewIntent");
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation != null) {
            instrumentation.callActivityOnNewIntent(activity, intent);
        } else {
            super.callActivityOnNewIntent(activity, intent);
        }
        removeActivityLifeInfo(activityLifeInfo);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnPostCreate(Activity activity, Bundle bundle) {
        boolean activityLifeInfo = setActivityLifeInfo(activity, "onPostCreate");
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation != null) {
            instrumentation.callActivityOnPostCreate(activity, bundle);
        } else {
            super.callActivityOnPostCreate(activity, bundle);
        }
        removeActivityLifeInfo(activityLifeInfo);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnRestoreInstanceState(Activity activity, Bundle bundle) {
        boolean activityLifeInfo = setActivityLifeInfo(activity, "onRestoreInstanceState");
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation != null) {
            instrumentation.callActivityOnRestoreInstanceState(activity, bundle);
        } else {
            super.callActivityOnRestoreInstanceState(activity, bundle);
        }
        removeActivityLifeInfo(activityLifeInfo);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnSaveInstanceState(Activity activity, Bundle bundle) {
        boolean activityLifeInfo = setActivityLifeInfo(activity, "onSaveInstanceState");
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation != null) {
            instrumentation.callActivityOnSaveInstanceState(activity, bundle);
        } else {
            super.callActivityOnSaveInstanceState(activity, bundle);
        }
        removeActivityLifeInfo(activityLifeInfo);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnRestoreInstanceState(Activity activity, Bundle bundle, PersistableBundle persistableBundle) {
        boolean activityLifeInfo = setActivityLifeInfo(activity, "onRestoreInstanceState");
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation != null) {
            instrumentation.callActivityOnRestoreInstanceState(activity, bundle, persistableBundle);
        } else {
            super.callActivityOnRestoreInstanceState(activity, bundle, persistableBundle);
        }
        removeActivityLifeInfo(activityLifeInfo);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnSaveInstanceState(Activity activity, Bundle bundle, PersistableBundle persistableBundle) {
        boolean activityLifeInfo = setActivityLifeInfo(activity, "onSaveInstanceState");
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation != null) {
            instrumentation.callActivityOnSaveInstanceState(activity, bundle, persistableBundle);
        } else {
            super.callActivityOnSaveInstanceState(activity, bundle, persistableBundle);
        }
        removeActivityLifeInfo(activityLifeInfo);
    }

    @Override // android.app.Instrumentation
    public Activity newActivity(ClassLoader classLoader, String str, Intent intent) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        Activity act;
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation == null || (act = instrumentation.newActivity(classLoader, str, intent)) == null) {
            act = super.newActivity(classLoader, str, intent);
        }
        Intrinsics.checkExpressionValueIsNotNull(act, "act");
        return act;
    }

    @Override // android.app.Instrumentation
    public Application newApplication(ClassLoader classLoader, String str, Context context) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        Application applicationNewApplication;
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation != null && (applicationNewApplication = instrumentation.newApplication(classLoader, str, context)) != null) {
            return applicationNewApplication;
        }
        Application applicationNewApplication2 = super.newApplication(classLoader, str, context);
        Intrinsics.checkExpressionValueIsNotNull(applicationNewApplication2, "super.newApplication(cl, className, context)");
        return applicationNewApplication2;
    }

    public Instrumentation.ActivityResult execStartActivity(Context context, IBinder iBinder, IBinder iBinder2, Activity activity, Intent intent, int i) {
        Bundle bundleLIZ;
        SceneInfoNode sceneInfoNodeLIZ = C1254720ieB.LIZ();
        if (intent != null) {
            if (sceneInfoNodeLIZ != null) {
                bundleLIZ = C1254760ieF.LIZ(sceneInfoNodeLIZ, true);
            } else {
                bundleLIZ = null;
            }
            intent.putExtra("timon_producer_action_bundle", bundleLIZ);
        }
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation == null) {
            return null;
        }
        return instrumentation.execStartActivity(context, iBinder, iBinder2, activity, intent, i);
    }

    public Instrumentation.ActivityResult execStartActivity(Context context, IBinder iBinder, IBinder iBinder2, Fragment fragment, Intent intent, int i) {
        Bundle bundleLIZ;
        SceneInfoNode sceneInfoNodeLIZ = C1254720ieB.LIZ();
        if (intent != null) {
            if (sceneInfoNodeLIZ != null) {
                bundleLIZ = C1254760ieF.LIZ(sceneInfoNodeLIZ, true);
            } else {
                bundleLIZ = null;
            }
            intent.putExtra("timon_producer_action_bundle", bundleLIZ);
        }
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation == null) {
            return null;
        }
        return instrumentation.execStartActivity(context, iBinder, iBinder2, fragment, intent, i);
    }

    public Instrumentation.ActivityResult execStartActivity(Context context, IBinder iBinder, IBinder iBinder2, Activity activity, Intent intent, int i, Bundle bundle) {
        Bundle bundleLIZ;
        SceneInfoNode sceneInfoNodeLIZ = C1254720ieB.LIZ();
        if (intent != null) {
            if (sceneInfoNodeLIZ != null) {
                bundleLIZ = C1254760ieF.LIZ(sceneInfoNodeLIZ, true);
            } else {
                bundleLIZ = null;
            }
            intent.putExtra("timon_producer_action_bundle", bundleLIZ);
        }
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation == null) {
            return null;
        }
        return instrumentation.execStartActivity(context, iBinder, iBinder2, activity, intent, i, bundle);
    }

    public Instrumentation.ActivityResult execStartActivity(Context context, IBinder iBinder, IBinder iBinder2, String str, Intent intent, int i, Bundle bundle) {
        Bundle bundleLIZ;
        SceneInfoNode sceneInfoNodeLIZ = C1254720ieB.LIZ();
        if (intent != null) {
            if (sceneInfoNodeLIZ != null) {
                bundleLIZ = C1254760ieF.LIZ(sceneInfoNodeLIZ, true);
            } else {
                bundleLIZ = null;
            }
            intent.putExtra("timon_producer_action_bundle", bundleLIZ);
        }
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation == null) {
            return null;
        }
        return instrumentation.execStartActivity(context, iBinder, iBinder2, str, intent, i, bundle);
    }

    public Instrumentation.ActivityResult execStartActivity(Context context, IBinder iBinder, IBinder iBinder2, Fragment fragment, Intent intent, int i, Bundle bundle) {
        Bundle bundleLIZ;
        SceneInfoNode sceneInfoNodeLIZ = C1254720ieB.LIZ();
        if (intent != null) {
            if (sceneInfoNodeLIZ != null) {
                bundleLIZ = C1254760ieF.LIZ(sceneInfoNodeLIZ, true);
            } else {
                bundleLIZ = null;
            }
            intent.putExtra("timon_producer_action_bundle", bundleLIZ);
        }
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation == null) {
            return null;
        }
        return instrumentation.execStartActivity(context, iBinder, iBinder2, fragment, intent, i, bundle);
    }
}
