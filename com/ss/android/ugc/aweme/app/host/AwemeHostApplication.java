package com.ss.android.ugc.aweme.app.host;

import X.C1220930hlg;
import X.C1258700ikb;
import X.C1275970jCS;
import X.C464070I1q;
import X.C464250I2i;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.sqlite.SQLiteDatabase;
import android.view.LayoutInflater;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.ies.security.lancet.ContextLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.splash.hook.StartLaunchActivityLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;

/* loaded from: classes3.dex */
public class AwemeHostApplication extends Application {
    public C464070I1q a;
    public C1220930hlg b;

    @Override // android.content.ContextWrapper, android.content.Context
    public final Context getApplicationContext() {
        Context applicationContext = super.getApplicationContext();
        if (applicationContext != null) {
            return applicationContext;
        }
        return this;
    }

    public final Resources LIZLLL() {
        if (!C464250I2i.LIZ() && !C1258700ikb.LIZJ() && !LJ(this)) {
            C464070I1q c464070I1q = this.a;
            Resources resources = super.getResources();
            c464070I1q.LIZJ(resources);
            return resources;
        }
        return super.getResources();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        if (!C464250I2i.LIZ() && !C1258700ikb.LIZJ() && !LJ(this)) {
            Resources resourcesLIZLLL = C1220930hlg.LIZLLL(this.b);
            if (resourcesLIZLLL != null) {
                C1275970jCS.LIZIZ(this, resourcesLIZLLL);
                return resourcesLIZLLL;
            }
            return LIZLLL();
        }
        return super.getResources();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        if (!C464250I2i.LIZ() && !C1258700ikb.LIZJ() && !LJ(this)) {
            Resources.Theme themeLJ = C1220930hlg.LJ(this.b);
            if (themeLJ != null) {
                return themeLJ;
            }
            return super.getTheme();
        }
        return super.getTheme();
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public final void onLowMemory() {
        if (!C464250I2i.LIZ() && !C1258700ikb.LIZJ() && !LJ(this)) {
            this.a.getClass();
            super.onLowMemory();
            this.a.getClass();
            return;
        }
        super.onLowMemory();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01d5  */
    /* JADX WARN: Type inference failed for: r5v1, types: [X.0I1Y, java.lang.Object] */
    @Override // android.app.Application
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            Method dump skipped, instructions count: 644
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.app.host.AwemeHostApplication.onCreate():void");
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        LayoutInflater layoutInflaterLIZJ;
        if ("layout_inflater".equals(str) && C1220930hlg.LJI(this.b) && (layoutInflaterLIZJ = this.b.LIZJ(this, "app")) != null) {
            return layoutInflaterLIZJ;
        }
        return super.getSystemService(str);
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (!C464250I2i.LIZ() && !C1258700ikb.LIZJ() && !LJ(this)) {
            C1220930hlg.LJIIIIZZ(this.b);
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i) {
        super.setTheme(i);
        if (!C464250I2i.LIZ() && !C1258700ikb.LIZJ() && !LJ(this)) {
            C1220930hlg.LJIIIZ(this.b);
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void startActivity(Intent intent) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZJ(this, intent);
        } else {
            StartLaunchActivityLancet.fixLauncherIntent(intent);
            LIZJ(this, intent);
        }
    }

    public static boolean LJ(Context context) {
        try {
            String strLJIIIIZZ = ToolUtils.LJIIIIZZ(context);
            if (strLJIIIIZZ != null) {
                if (!strLJIIIIZZ.endsWith(":widgetProvider") && !strLJIIIIZZ.endsWith("light_observe")) {
                    if (!strLJIIIIZZ.endsWith("live_broadcast")) {
                        return false;
                    }
                }
                return true;
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.hos.awe30", "issklifcy", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // android.app.Application, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        if (!C464250I2i.LIZ() && !C1258700ikb.LIZJ() && !LJ(this)) {
            this.a.getClass();
            super.onTrimMemory(i);
            this.a.onTrimMemory(i);
            return;
        }
        super.onTrimMemory(i);
    }

    @Override // android.app.Application
    public final void registerActivityLifecycleCallbacks(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        if (activityLifecycleCallbacks == null) {
            RuntimeException runtimeException = new RuntimeException("cannot register null!!!!!!!!");
            if (!"local_test".equals(AppContextManager.INSTANCE.getChannel())) {
                Npth.reportError(runtimeException);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(runtimeException);
                return;
            }
            throw runtimeException;
        }
        super.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0144  */
    /* JADX WARN: Type inference failed for: r5v4, types: [X.0I23] */
    @Override // android.content.ContextWrapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void attachBaseContext(android.content.Context r11) {
        /*
            Method dump skipped, instructions count: 553
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.app.host.AwemeHostApplication.attachBaseContext(android.content.Context):void");
    }

    public static void LIZJ(AwemeHostApplication awemeHostApplication, Intent intent) {
        JatoBoostLancet.monitorFps();
        PlayerJatoHelper.onStartActivity();
        awemeHostApplication.getClass();
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        super.startActivity(intent);
                        return;
                    } else {
                        ContextLancet.startActivityDelegate(intent, awemeHostApplication, "startActivitySelf1");
                        super.startActivity(intent);
                        return;
                    }
                }
                com.ss.android.ugc.aweme.app.tea.deeplink_track.ContextLancet.startActivityDelegate(intent, awemeHostApplication, "startActivity1");
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    super.startActivity(intent);
                    return;
                } else {
                    ContextLancet.startActivityDelegate(intent, awemeHostApplication, "startActivitySelf1");
                    super.startActivity(intent);
                    return;
                }
            }
            com.ss.android.ugc.aweme.lancet.ContextLancet.checkRouteCid(intent);
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    super.startActivity(intent);
                    return;
                } else {
                    ContextLancet.startActivityDelegate(intent, awemeHostApplication, "startActivitySelf1");
                    super.startActivity(intent);
                    return;
                }
            }
            com.ss.android.ugc.aweme.app.tea.deeplink_track.ContextLancet.startActivityDelegate(intent, awemeHostApplication, "startActivity1");
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                super.startActivity(intent);
                return;
            } else {
                ContextLancet.startActivityDelegate(intent, awemeHostApplication, "startActivitySelf1");
                super.startActivity(intent);
                return;
            }
        }
        StartLaunchActivityLancet.fixLauncherIntent(intent);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    super.startActivity(intent);
                    return;
                } else {
                    ContextLancet.startActivityDelegate(intent, awemeHostApplication, "startActivitySelf1");
                    super.startActivity(intent);
                    return;
                }
            }
            com.ss.android.ugc.aweme.app.tea.deeplink_track.ContextLancet.startActivityDelegate(intent, awemeHostApplication, "startActivity1");
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                super.startActivity(intent);
                return;
            } else {
                ContextLancet.startActivityDelegate(intent, awemeHostApplication, "startActivitySelf1");
                super.startActivity(intent);
                return;
            }
        }
        com.ss.android.ugc.aweme.lancet.ContextLancet.checkRouteCid(intent);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                super.startActivity(intent);
                return;
            } else {
                ContextLancet.startActivityDelegate(intent, awemeHostApplication, "startActivitySelf1");
                super.startActivity(intent);
                return;
            }
        }
        com.ss.android.ugc.aweme.app.tea.deeplink_track.ContextLancet.startActivityDelegate(intent, awemeHostApplication, "startActivity1");
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.startActivity(intent);
        } else {
            ContextLancet.startActivityDelegate(intent, awemeHostApplication, "startActivitySelf1");
            super.startActivity(intent);
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final SQLiteDatabase openOrCreateDatabase(String str, int i, SQLiteDatabase.CursorFactory cursorFactory) {
        if (!C464250I2i.LIZ() && !C1258700ikb.LIZJ() && !LJ(this)) {
            this.a.LIZ(str);
            return super.openOrCreateDatabase(str, i, cursorFactory);
        }
        return super.openOrCreateDatabase(str, i, cursorFactory);
    }
}
