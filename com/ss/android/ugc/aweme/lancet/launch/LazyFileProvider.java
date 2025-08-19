package com.ss.android.ugc.aweme.lancet.launch;

import android.content.ContentProvider;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.core.content.FileProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes3.dex */
public class LazyFileProvider {
    public static void securityCheck(ProviderInfo providerInfo) {
        if (!providerInfo.exported) {
            boolean z = providerInfo.grantUriPermissions;
            return;
        }
        throw new SecurityException("Provider must not be exported");
    }

    public String getType(Uri uri) {
        Object obj = This.get();
        if (obj != null && (obj instanceof FileProvider)) {
            FileProvider fileProvider = (FileProvider) obj;
            synchronized (fileProvider) {
                Object field = This.getField("mLazyProviderInfo");
                if (field != null && (field instanceof ProviderInfo)) {
                    try {
                        fileProvider.attachInfo(fileProvider.getContext(), (ProviderInfo) field);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.lau.laz1", "gty", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        throw new RuntimeException(th);
                    }
                }
            }
        }
        return (String) Origin.call();
    }

    public void attachInfo(Context context, ProviderInfo providerInfo) {
        Object obj = This.get();
        if (obj != null && (obj instanceof FileProvider)) {
            if (((ContentProvider) obj).getContext() == null) {
                securityCheck(providerInfo);
                This.putField(providerInfo, "mLazyProviderInfo");
                providerInfo.grantUriPermissions = false;
                try {
                    Origin.callVoid();
                } catch (SecurityException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.lau.laz1", "atti", "java/lang/SecurityException", ProfileManager.VERSION);
                }
                providerInfo.grantUriPermissions = true;
                return;
            }
            Origin.callVoid();
            return;
        }
        Origin.callVoid();
    }

    public ParcelFileDescriptor openFile(Uri uri, String str) {
        Object obj = This.get();
        if (obj != null && (obj instanceof FileProvider)) {
            FileProvider fileProvider = (FileProvider) obj;
            synchronized (fileProvider) {
                Object field = This.getField("mLazyProviderInfo");
                if (field != null && (field instanceof ProviderInfo)) {
                    try {
                        fileProvider.attachInfo(fileProvider.getContext(), (ProviderInfo) field);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.lau.laz1", "opfi", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        throw new RuntimeException(th);
                    }
                }
            }
        }
        return (ParcelFileDescriptor) Origin.call();
    }

    public int delete(Uri uri, String str, String[] strArr) {
        Object obj = This.get();
        if (obj != null && (obj instanceof FileProvider)) {
            FileProvider fileProvider = (FileProvider) obj;
            synchronized (fileProvider) {
                Object field = This.getField("mLazyProviderInfo");
                if (field != null && (field instanceof ProviderInfo)) {
                    try {
                        fileProvider.attachInfo(fileProvider.getContext(), (ProviderInfo) field);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.lau.laz1", "del", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        throw new RuntimeException(th);
                    }
                }
            }
        }
        return ((Integer) Origin.call()).intValue();
    }

    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Object obj = This.get();
        if (obj != null && (obj instanceof FileProvider)) {
            FileProvider fileProvider = (FileProvider) obj;
            synchronized (fileProvider) {
                Object field = This.getField("mLazyProviderInfo");
                if (field != null && (field instanceof ProviderInfo)) {
                    try {
                        fileProvider.attachInfo(fileProvider.getContext(), (ProviderInfo) field);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.lau.laz1", "q", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        throw new RuntimeException(th);
                    }
                }
            }
        }
        return (Cursor) Origin.call();
    }
}
