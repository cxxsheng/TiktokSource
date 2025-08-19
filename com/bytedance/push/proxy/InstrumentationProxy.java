package com.bytedance.push.proxy;

import O.O;
import X.C02ZK;
import X.C0HZA;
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
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public class InstrumentationProxy extends Instrumentation {
    public final String TAG = "InstrumentationProxy";
    public Method mCallActivityOnPause;
    public Method mCallActivityOnResume;
    public Method mCallActivityOnStop;
    public final InvocationHandler mInvocationHandler;
    public Instrumentation mOriginInstrumentation;

    public Method getCallActivityOnPause() {
        return this.mCallActivityOnPause;
    }

    public InstrumentationProxy setOriginInstrumentation(Instrumentation instrumentation) {
        this.mOriginInstrumentation = instrumentation;
        return this;
    }

    @Override // android.app.Instrumentation
    public void callActivityOnDestroy(Activity activity) {
        Instrumentation instrumentation = this.mOriginInstrumentation;
        if (instrumentation != null) {
            instrumentation.callActivityOnDestroy(activity);
        } else {
            super.callActivityOnDestroy(activity);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnRestart(Activity activity) {
        Instrumentation instrumentation = this.mOriginInstrumentation;
        if (instrumentation != null) {
            instrumentation.callActivityOnRestart(activity);
        } else {
            super.callActivityOnRestart(activity);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnStart(Activity activity) {
        Instrumentation instrumentation = this.mOriginInstrumentation;
        if (instrumentation != null) {
            instrumentation.callActivityOnStart(activity);
        } else {
            super.callActivityOnStart(activity);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnUserLeaving(Activity activity) {
        Instrumentation instrumentation = this.mOriginInstrumentation;
        if (instrumentation != null) {
            instrumentation.callActivityOnUserLeaving(activity);
        } else {
            super.callActivityOnUserLeaving(activity);
        }
    }

    @Override // android.app.Instrumentation
    public void callApplicationOnCreate(Application application) {
        Instrumentation instrumentation = this.mOriginInstrumentation;
        if (instrumentation != null) {
            instrumentation.callApplicationOnCreate(application);
        } else {
            super.callApplicationOnCreate(application);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnPause(Activity activity) {
        try {
            this.mInvocationHandler.invoke(this, this.mCallActivityOnPause, new Object[]{activity});
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.pro15.InstrumentationProxy", "callActivityOnPause", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            C0HZA.LJFF("InstrumentationProxy", "[callActivityOnPause]exception", th);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnResume(Activity activity) {
        try {
            this.mInvocationHandler.invoke(this, this.mCallActivityOnResume, new Object[]{activity});
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.pro15.InstrumentationProxy", "callActivityOnResume", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            C0HZA.LJFF("InstrumentationProxy", "[callActivityOnResume]exception", th);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnStop(Activity activity) {
        try {
            this.mInvocationHandler.invoke(this, this.mCallActivityOnStop, new Object[]{activity});
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.pro15.InstrumentationProxy", "callActivityOnStop", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            C0HZA.LJFF("InstrumentationProxy", "[callActivityOnStop]exception", th);
        }
    }

    public InstrumentationProxy(InvocationHandler invocationHandler) {
        this.mInvocationHandler = invocationHandler;
        try {
            this.mCallActivityOnPause = C02ZK.LJIIIIZZ(Instrumentation.class, "callActivityOnPause", Activity.class);
            this.mCallActivityOnResume = C02ZK.LJIIIIZZ(Instrumentation.class, "callActivityOnResume", Activity.class);
            this.mCallActivityOnStop = C02ZK.LJIIIIZZ(Instrumentation.class, "callActivityOnStop", Activity.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.pro15.InstrumentationProxy", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJFF("InstrumentationProxy", "error when init method ", th);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnCreate(Activity activity, Bundle bundle) {
        Instrumentation instrumentation = this.mOriginInstrumentation;
        if (instrumentation != null) {
            instrumentation.callActivityOnCreate(activity, bundle);
        } else {
            super.callActivityOnCreate(activity, bundle);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnNewIntent(Activity activity, Intent intent) {
        InstrumentationEntry.callActivityOnNewIntent(activity, intent);
        Instrumentation instrumentation = this.mOriginInstrumentation;
        if (instrumentation != null) {
            instrumentation.callActivityOnNewIntent(activity, intent);
        } else {
            super.callActivityOnNewIntent(activity, intent);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnPostCreate(Activity activity, Bundle bundle) {
        Instrumentation instrumentation = this.mOriginInstrumentation;
        if (instrumentation != null) {
            instrumentation.callActivityOnPostCreate(activity, bundle);
        } else {
            super.callActivityOnPostCreate(activity, bundle);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnRestoreInstanceState(Activity activity, Bundle bundle) {
        Instrumentation instrumentation = this.mOriginInstrumentation;
        if (instrumentation != null) {
            instrumentation.callActivityOnRestoreInstanceState(activity, bundle);
        } else {
            super.callActivityOnRestoreInstanceState(activity, bundle);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnSaveInstanceState(Activity activity, Bundle bundle) {
        Instrumentation instrumentation = this.mOriginInstrumentation;
        if (instrumentation != null) {
            instrumentation.callActivityOnSaveInstanceState(activity, bundle);
        } else {
            super.callActivityOnSaveInstanceState(activity, bundle);
        }
    }

    @Override // android.app.Instrumentation
    public boolean onException(Object obj, Throwable th) {
        Instrumentation instrumentation = this.mOriginInstrumentation;
        if (instrumentation != null) {
            return instrumentation.onException(obj, th);
        }
        return super.onException(obj, th);
    }

    @Override // android.app.Instrumentation
    public Activity newActivity(ClassLoader classLoader, String str, Intent intent) {
        Instrumentation instrumentation = this.mOriginInstrumentation;
        if (instrumentation != null) {
            return instrumentation.newActivity(classLoader, str, intent);
        }
        return super.newActivity(classLoader, str, intent);
    }

    @Override // android.app.Instrumentation
    public Application newApplication(ClassLoader classLoader, String str, Context context) {
        Instrumentation instrumentation = this.mOriginInstrumentation;
        if (instrumentation != null) {
            return instrumentation.newApplication(classLoader, str, context);
        }
        return super.newApplication(classLoader, str, context);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnCreate(Activity activity, Bundle bundle, PersistableBundle persistableBundle) {
        Instrumentation instrumentation = this.mOriginInstrumentation;
        if (instrumentation != null) {
            instrumentation.callActivityOnCreate(activity, bundle, persistableBundle);
        } else {
            super.callActivityOnCreate(activity, bundle, persistableBundle);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnRestoreInstanceState(Activity activity, Bundle bundle, PersistableBundle persistableBundle) {
        Instrumentation instrumentation = this.mOriginInstrumentation;
        if (instrumentation != null) {
            instrumentation.callActivityOnRestoreInstanceState(activity, bundle, persistableBundle);
        } else {
            super.callActivityOnRestoreInstanceState(activity, bundle, persistableBundle);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnSaveInstanceState(Activity activity, Bundle bundle, PersistableBundle persistableBundle) {
        Instrumentation instrumentation = this.mOriginInstrumentation;
        if (instrumentation != null) {
            instrumentation.callActivityOnSaveInstanceState(activity, bundle, persistableBundle);
        } else {
            super.callActivityOnSaveInstanceState(activity, bundle, persistableBundle);
        }
    }

    public void execStartActivities(Context context, IBinder iBinder, IBinder iBinder2, Activity activity, Intent[] intentArr, Bundle bundle) {
        if (this.mOriginInstrumentation != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C02ZK.LJ(Instrumentation.class, "execStartActivities", Context.class, IBinder.class, IBinder.class, Activity.class, Intent[].class, Bundle.class), this.mOriginInstrumentation, new Object[]{context, iBinder, iBinder2, activity, intentArr, bundle});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.pus.pro15.InstrumentationProxy", "execStartActivities", "java/lang/Exception", ProfileManager.VERSION);
                C0HZA.LJ("InstrumentationProxy", O.C("[execStartActivities]exception:", e.getLocalizedMessage()));
            }
        }
    }

    public Instrumentation.ActivityResult execStartActivity(Context context, IBinder iBinder, IBinder iBinder2, Activity activity, Intent intent, int i) {
        if (this.mOriginInstrumentation != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C02ZK.LJ(Instrumentation.class, "execStartActivity", Context.class, IBinder.class, IBinder.class, Activity.class, Intent.class, Integer.TYPE), this.mOriginInstrumentation, new Object[]{context, iBinder, iBinder2, activity, intent, Integer.valueOf(i)});
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.pus.pro15.InstrumentationProxy", "execStartActivity", "java/lang/Exception", ProfileManager.VERSION);
                C0HZA.LJ("InstrumentationProxy", O.C("[execStartActivity1]exception:", e.getLocalizedMessage()));
                return null;
            }
        }
        return null;
    }

    public Instrumentation.ActivityResult execStartActivity(Context context, IBinder iBinder, IBinder iBinder2, Fragment fragment, Intent intent, int i) {
        if (this.mOriginInstrumentation != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C02ZK.LJ(Instrumentation.class, "execStartActivity", Context.class, IBinder.class, IBinder.class, Fragment.class, Intent.class, Integer.TYPE), this.mOriginInstrumentation, new Object[]{context, iBinder, iBinder2, fragment, intent, Integer.valueOf(i)});
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.pus.pro15.InstrumentationProxy", "execStartActivity", "java/lang/Exception", ProfileManager.VERSION);
                C0HZA.LJ("InstrumentationProxy", O.C("[execStartActivity2]exception:", e.getLocalizedMessage()));
                return null;
            }
        }
        return null;
    }

    public Instrumentation.ActivityResult execStartActivity(Context context, IBinder iBinder, IBinder iBinder2, Fragment fragment, Intent intent, int i, Bundle bundle) {
        if (this.mOriginInstrumentation != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C02ZK.LJ(Instrumentation.class, "execStartActivity", Context.class, IBinder.class, IBinder.class, Fragment.class, Intent.class, Integer.TYPE, Bundle.class), this.mOriginInstrumentation, new Object[]{context, iBinder, iBinder2, fragment, intent, Integer.valueOf(i), bundle});
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.pus.pro15.InstrumentationProxy", "execStartActivity", "java/lang/Exception", ProfileManager.VERSION);
                C0HZA.LJ("InstrumentationProxy", O.C("[execStartActivity4]exception:", e.getLocalizedMessage()));
                return null;
            }
        }
        return null;
    }

    public Instrumentation.ActivityResult execStartActivity(Context context, IBinder iBinder, IBinder iBinder2, Activity activity, Intent intent, int i, Bundle bundle) {
        if (this.mOriginInstrumentation != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C02ZK.LJ(Instrumentation.class, "execStartActivity", Context.class, IBinder.class, IBinder.class, Activity.class, Intent.class, Integer.TYPE, Bundle.class), this.mOriginInstrumentation, new Object[]{context, iBinder, iBinder2, activity, intent, Integer.valueOf(i), bundle});
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.pus.pro15.InstrumentationProxy", "execStartActivity", "java/lang/Exception", ProfileManager.VERSION);
                C0HZA.LJ("InstrumentationProxy", O.C("[execStartActivity3]exception:", e.getLocalizedMessage()));
                return null;
            }
        }
        return null;
    }

    public Instrumentation.ActivityResult execStartActivity(Context context, IBinder iBinder, IBinder iBinder2, String str, Intent intent, int i, Bundle bundle) {
        if (this.mOriginInstrumentation != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C02ZK.LJ(Instrumentation.class, "execStartActivity", Context.class, IBinder.class, IBinder.class, String.class, Intent.class, Integer.TYPE, Bundle.class), this.mOriginInstrumentation, new Object[]{context, iBinder, iBinder2, str, intent, Integer.valueOf(i), bundle});
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.pus.pro15.InstrumentationProxy", "execStartActivity", "java/lang/Exception", ProfileManager.VERSION);
                C0HZA.LJ("InstrumentationProxy", O.C("[execStartActivity5]exception:", e.getLocalizedMessage()));
                return null;
            }
        }
        return null;
    }
}
