package com.bytedance.bdturing.ttnet;

import X.C461630Hwk;
import android.app.Activity;
import android.app.Application;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.bytedance.bdturing.EventReport;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.utils.RetrofitUtils;
import java.lang.ref.WeakReference;
import org.json.JSONException;

/* loaded from: classes3.dex */
public class BdTuringInitProvider extends ContentProvider {
    public int com_bytedance_bdturing_ttnet_BdTuringInitProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        return 0;
    }

    public String com_bytedance_bdturing_ttnet_BdTuringInitProvider__getType$___twin___(Uri uri) {
        return null;
    }

    public Uri com_bytedance_bdturing_ttnet_BdTuringInitProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        return null;
    }

    public Cursor com_bytedance_bdturing_ttnet_BdTuringInitProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    public int com_bytedance_bdturing_ttnet_BdTuringInitProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_bytedance_bdturing_ttnet_BdTuringInitProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_bytedance_bdturing_ttnet_BdTuringInitProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_bytedance_bdturing_ttnet_BdTuringInitProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_bytedance_bdturing_ttnet_BdTuringInitProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_bytedance_bdturing_ttnet_BdTuringInitProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        Application applicationLIZ;
        try {
            final C461630Hwk c461630HwkLIZIZ = C461630Hwk.LIZIZ();
            Context context = getContext();
            if (context == null) {
                c461630HwkLIZIZ.getClass();
            } else if (!c461630HwkLIZIZ.LIZ && (applicationLIZ = C461630Hwk.LIZ(context)) != null) {
                applicationLIZ.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.0WLN
                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityCreated(Activity activity, Bundle bundle) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityDestroyed(Activity activity) {
                        WeakReference<Activity> weakReference = c461630HwkLIZIZ.LIZIZ;
                        if (weakReference != null && weakReference.get() == activity) {
                            C461630Hwk c461630Hwk = c461630HwkLIZIZ;
                            synchronized (c461630Hwk.LIZJ) {
                                c461630Hwk.LIZIZ = null;
                                c461630Hwk.LIZJ.notifyAll();
                            }
                        }
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityPaused(Activity activity) {
                        WeakReference<Activity> weakReference = c461630HwkLIZIZ.LIZIZ;
                        if (weakReference != null && weakReference.get() == activity) {
                            C461630Hwk c461630Hwk = c461630HwkLIZIZ;
                            synchronized (c461630Hwk.LIZJ) {
                                c461630Hwk.LIZIZ = null;
                                c461630Hwk.LIZJ.notifyAll();
                            }
                        }
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityResumed(Activity activity) {
                        C461630Hwk c461630Hwk = c461630HwkLIZIZ;
                        WeakReference<Activity> weakReference = new WeakReference<>(activity);
                        synchronized (c461630Hwk.LIZJ) {
                            c461630Hwk.LIZIZ = weakReference;
                            c461630Hwk.LIZJ.notifyAll();
                        }
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityStarted(Activity activity) throws JSONException {
                        String name;
                        C826090WMa c826090WMaLIZJ = C826090WMa.LIZJ();
                        int i = c826090WMaLIZJ.LIZ + 1;
                        c826090WMaLIZJ.LIZ = i;
                        if (i == 1) {
                            c826090WMaLIZJ.LIZIZ = false;
                        }
                        if (c826090WMaLIZJ.LIZLLL) {
                            if (activity != null) {
                                name = activity.getClass().getName();
                            } else {
                                name = "";
                            }
                            C436690Gxc.LIZIZ().LIZ(new RunnableC826100WMb(name, 4));
                        }
                        if (c826090WMaLIZJ.LIZJ) {
                            c826090WMaLIZJ.LJII(activity);
                        }
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityStopped(Activity activity) {
                        String name;
                        C826090WMa c826090WMaLIZJ = C826090WMa.LIZJ();
                        int i = c826090WMaLIZJ.LIZ - 1;
                        c826090WMaLIZJ.LIZ = i;
                        if (i == 0) {
                            c826090WMaLIZJ.LIZIZ = true;
                        }
                        if (c826090WMaLIZJ.LIZLLL) {
                            if (activity != null) {
                                name = activity.getClass().getName();
                            } else {
                                name = "";
                            }
                            C436690Gxc.LIZIZ().LIZ(new RunnableC826100WMb(name, 2));
                        }
                    }
                });
                C461630Hwk.LJ = System.currentTimeMillis();
                c461630HwkLIZIZ.LIZ = true;
            }
            RetrofitUtils.addInterceptor(BdTuringInterceptor.LIZ());
            EventReport.LIZIZ = System.currentTimeMillis();
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.ttn.BdTuringInitProvider", "oc", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return true;
        }
    }

    public static String com_bytedance_bdturing_ttnet_BdTuringInitProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(BdTuringInitProvider bdTuringInitProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, bdTuringInitProvider.getClass().getCanonicalName());
        return bdTuringInitProvider.com_bytedance_bdturing_ttnet_BdTuringInitProvider__getType$___twin___(uri);
    }

    public static Uri com_bytedance_bdturing_ttnet_BdTuringInitProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(BdTuringInitProvider bdTuringInitProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, bdTuringInitProvider.getClass().getCanonicalName());
        return bdTuringInitProvider.com_bytedance_bdturing_ttnet_BdTuringInitProvider__insert$___twin___(uri, contentValues);
    }

    public static int com_bytedance_bdturing_ttnet_BdTuringInitProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(BdTuringInitProvider bdTuringInitProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, bdTuringInitProvider.getClass().getCanonicalName());
        return bdTuringInitProvider.com_bytedance_bdturing_ttnet_BdTuringInitProvider__delete$___twin___(uri, str, strArr);
    }

    public static int com_bytedance_bdturing_ttnet_BdTuringInitProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(BdTuringInitProvider bdTuringInitProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, bdTuringInitProvider.getClass().getCanonicalName());
        return bdTuringInitProvider.com_bytedance_bdturing_ttnet_BdTuringInitProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    public static Cursor com_bytedance_bdturing_ttnet_BdTuringInitProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(BdTuringInitProvider bdTuringInitProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, bdTuringInitProvider.getClass().getCanonicalName());
        return bdTuringInitProvider.com_bytedance_bdturing_ttnet_BdTuringInitProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
