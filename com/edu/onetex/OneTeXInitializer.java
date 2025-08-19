package com.edu.onetex;

import X.C2220331BoS;
import X.C2220361BoV;
import X.InterfaceC2220371BoW;
import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import com.GlobalProxyLancet;
import com.edu.onetex.OneTeXInitializer;
import com.edu.onetex.latex.LaTeXEngine;
import com.edu.onetex.latex.graphic.Graphics2D;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class OneTeXInitializer {
    public static final OneTeXInitializer INSTANCE = new OneTeXInitializer();
    public static Application application;

    public final Application getApplication$onetex_release() {
        return application;
    }

    public final void setApplication$onetex_release(Application application2) {
        application = application2;
    }

    @JvmStatic
    public static final void init(Application application2) {
        Intrinsics.checkNotNullParameter(application2, "application");
        application = application2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("onetex");
        LaTeXEngine.INSTANCE.init();
        OneTeXInitializer oneTeXInitializer = INSTANCE;
        oneTeXInitializer.registerAppStatusListener(application2);
        oneTeXInitializer.updateTextContrastMode(application2);
    }

    private final void registerAppStatusListener(final Application application2) {
        Intrinsics.checkNotNullParameter(application2, "application");
        application2.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.1BoU
            public int a;

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(outState, "outState");
            }

            public final void LIZ() {
                try {
                    int i = this.a - 1;
                    this.a = i;
                    if (i == 0) {
                        C2220361BoV.LIZJ = true;
                        Iterator<InterfaceC2220371BoW> it = C2220361BoV.LIZIZ.iterator();
                        while (it.hasNext()) {
                            it.next().onBackground();
                        }
                    }
                } catch (Exception unused) {
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                C2220361BoV.LIZ.remove(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPreStopped(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (Build.VERSION.SDK_INT >= 29) {
                    LIZ();
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (Build.VERSION.SDK_INT < 29) {
                    LIZ();
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                int i = this.a + 1;
                this.a = i;
                if (i == 1 && C2220361BoV.LIZJ) {
                    C2220361BoV.LIZJ = false;
                    Iterator<InterfaceC2220371BoW> it = C2220361BoV.LIZIZ.iterator();
                    while (it.hasNext()) {
                        it.next().LIZ(activity);
                    }
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                LinkedList<Activity> linkedList = C2220361BoV.LIZ;
                linkedList.remove(activity);
                linkedList.add(activity);
            }
        });
        InterfaceC2220371BoW interfaceC2220371BoW = new InterfaceC2220371BoW() { // from class: X.1BoT
            @Override // X.InterfaceC2220371BoW
            public final void onBackground() {
            }

            @Override // X.InterfaceC2220371BoW
            public final void LIZ(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                OneTeXInitializer.INSTANCE.updateTextContrastMode(application2);
            }
        };
        LinkedList<InterfaceC2220371BoW> linkedList = C2220361BoV.LIZIZ;
        if (!linkedList.contains(interfaceC2220371BoW)) {
            linkedList.add(interfaceC2220371BoW);
        }
    }

    public final void updateTextContrastMode(Application application2) {
        C2220331BoS c2220331BoS = Graphics2D.Companion;
        boolean z = false;
        if (application2 != null) {
            try {
                if (Settings.Secure.getInt(application2.getContentResolver(), "high_text_contrast_enabled", 0) == 1) {
                    z = true;
                }
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        c2220331BoS.getClass();
        Graphics2D.isTextContrastMode = z;
    }
}
