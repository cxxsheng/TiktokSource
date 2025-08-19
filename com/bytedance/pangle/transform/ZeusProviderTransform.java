package com.bytedance.pangle.transform;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.bytedance.pangle.provider.a;
import com.bytedance.pangle.util.MethodUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class ZeusProviderTransform {
    public static void android_content_ContentResolver_fork_by_transmit_registerContentObserver(ContentResolver contentResolver, Uri uri, boolean z, ContentObserver contentObserver) {
        if (contentObserver != null) {
            CallbackContextCarrier.captureAndSet(contentObserver);
        }
        com_bytedance_pangle_transform_ZeusProviderTransform_1491272087_android_content_ContentResolver_registerContentObserver(contentResolver, uri, z, contentObserver);
    }

    public static void com_bytedance_pangle_transform_ZeusProviderTransform_1434249879_android_content_ContentResolver_unregisterContentObserver(ContentResolver contentResolver, ContentObserver contentObserver) {
        if (HeliosOptimize.shouldSkip(100601, contentResolver)) {
            contentResolver.unregisterContentObserver(contentObserver);
            return;
        }
        Object[] objArr = {contentObserver};
        if (HeliosOptimize.shouldSkip(100601, contentResolver, objArr)) {
            contentResolver.unregisterContentObserver(contentObserver);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/database/ContentObserver;)V");
        extraInfo.setHashTokenValue(1434249879);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100601, "android/content/ContentResolver", "unregisterContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        contentResolver.unregisterContentObserver(contentObserver);
    }

    public static void com_bytedance_pangle_transform_ZeusProviderTransform_1491272087_android_content_ContentResolver_registerContentObserver(ContentResolver contentResolver, Uri uri, boolean z, ContentObserver contentObserver) {
        if (HeliosOptimize.shouldSkip(100600, contentResolver)) {
            contentResolver.registerContentObserver(uri, z, contentObserver);
            return;
        }
        Object[] objArr = {uri, Boolean.valueOf(z), contentObserver};
        if (HeliosOptimize.shouldSkip(100600, contentResolver, objArr)) {
            contentResolver.registerContentObserver(uri, z, contentObserver);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V");
        extraInfo.setHashTokenValue(1491272087);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        contentResolver.registerContentObserver(uri, z, contentObserver);
    }

    public static String getType(Object obj, Uri uri, String str) {
        if (obj instanceof ContentResolver) {
            return ContentProviderManager.getInstance().getType((ContentResolver) obj, uri, str);
        }
        try {
            return (String) MethodUtils.invokeMethod(obj, "getType", new Object[]{uri}, new Class[]{Uri.class});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.tra5.ZeusProviderTransform", "gty", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static void unregisterContentObserver(Object obj, ContentObserver contentObserver, String str) {
        if (obj instanceof ContentResolver) {
            com_bytedance_pangle_transform_ZeusProviderTransform_1434249879_android_content_ContentResolver_unregisterContentObserver((ContentResolver) obj, contentObserver);
            return;
        }
        try {
            MethodUtils.invokeMethod(obj, "unregisterContentObserver", new Object[]{contentObserver}, new Class[]{ContentObserver.class});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.tra5.ZeusProviderTransform", "unregisterContentObserver", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static Uri insert(Object obj, Uri uri, ContentValues contentValues, String str) {
        if (obj instanceof ContentResolver) {
            return ContentProviderManager.getInstance().insert((ContentResolver) obj, uri, contentValues, str);
        }
        try {
            return (Uri) MethodUtils.invokeMethod(obj, "insert", new Object[]{uri, contentValues}, new Class[]{Uri.class, ContentValues.class});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.tra5.ZeusProviderTransform", "ins", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static void notifyChange(Object obj, Uri uri, ContentObserver contentObserver, String str) {
        if (obj instanceof ContentResolver) {
            ((ContentResolver) obj).notifyChange(a.a(uri, str), contentObserver);
            return;
        }
        try {
            MethodUtils.invokeMethod(obj, "notifyChange", new Object[]{uri, contentObserver}, new Class[]{Uri.class, ContentObserver.class});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.tra5.ZeusProviderTransform", "notifyChange", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static int delete(Object obj, Uri uri, Bundle bundle, String str) {
        if (obj instanceof ContentResolver) {
            return ContentProviderManager.getInstance().delete((ContentResolver) obj, uri, bundle, str);
        }
        try {
            return ((Integer) MethodUtils.invokeMethod(obj, "delete", new Object[]{uri, bundle}, new Class[]{Uri.class, Bundle.class})).intValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.tra5.ZeusProviderTransform", "del", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static int delete(Object obj, Uri uri, String str, String[] strArr, String str2) {
        if (obj instanceof ContentResolver) {
            return ContentProviderManager.getInstance().delete((ContentResolver) obj, uri, str, strArr, str2);
        }
        try {
            return ((Integer) MethodUtils.invokeMethod(obj, "delete", new Object[]{uri, str, strArr}, new Class[]{Uri.class, String.class, String[].class})).intValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.tra5.ZeusProviderTransform", "del", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static Uri insert(Object obj, Uri uri, ContentValues contentValues, Bundle bundle, String str) {
        if (obj instanceof ContentResolver) {
            return ContentProviderManager.getInstance().insert((ContentResolver) obj, uri, contentValues, bundle, str);
        }
        try {
            return (Uri) MethodUtils.invokeMethod(obj, "insert", new Object[]{uri, contentValues, bundle}, new Class[]{Uri.class, ContentValues.class, Bundle.class});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.tra5.ZeusProviderTransform", "ins", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static void notifyChange(Object obj, Collection<Uri> collection, ContentObserver contentObserver, int i, String str) {
        if (obj instanceof ContentResolver) {
            ArrayList arrayList = new ArrayList();
            Iterator<Uri> it = collection.iterator();
            while (it.hasNext()) {
                arrayList.add(a.a(it.next(), str));
            }
            ((ContentResolver) obj).notifyChange(arrayList, contentObserver, i);
            return;
        }
        try {
            MethodUtils.invokeMethod(obj, "notifyChange", new Object[]{collection, contentObserver, Integer.valueOf(i)}, new Class[]{Collection.class, ContentObserver.class, Integer.TYPE});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.tra5.ZeusProviderTransform", "notifyChange", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static void registerContentObserver(Object obj, Uri uri, boolean z, ContentObserver contentObserver, String str) {
        if (obj instanceof ContentResolver) {
            android_content_ContentResolver_fork_by_transmit_registerContentObserver((ContentResolver) obj, a.a(uri, str), z, contentObserver);
            return;
        }
        try {
            MethodUtils.invokeMethod(obj, "registerContentObserver", new Object[]{uri, Boolean.valueOf(z), contentObserver}, new Class[]{Uri.class, Boolean.TYPE, ContentObserver.class});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.tra5.ZeusProviderTransform", "registerContentObserver", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static int update(Object obj, Uri uri, ContentValues contentValues, Bundle bundle, String str) {
        if (obj instanceof ContentResolver) {
            return ContentProviderManager.getInstance().update((ContentResolver) obj, uri, contentValues, bundle, str);
        }
        try {
            return ((Integer) MethodUtils.invokeMethod(obj, "update", new Object[]{uri, contentValues, bundle}, new Class[]{Uri.class, ContentValues.class, Bundle.class})).intValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.tra5.ZeusProviderTransform", "u", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static void notifyChange(Object obj, Uri uri, ContentObserver contentObserver, int i, String str) {
        if (obj instanceof ContentResolver) {
            ((ContentResolver) obj).notifyChange(a.a(uri, str), contentObserver, i);
            return;
        }
        try {
            MethodUtils.invokeMethod(obj, "notifyChange", new Object[]{uri, contentObserver, Integer.valueOf(i)}, new Class[]{Uri.class, ContentObserver.class, Integer.TYPE});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.tra5.ZeusProviderTransform", "notifyChange", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static void notifyChange(Object obj, Uri uri, ContentObserver contentObserver, boolean z, String str) {
        if (obj instanceof ContentResolver) {
            ((ContentResolver) obj).notifyChange(a.a(uri, str), contentObserver, z);
            return;
        }
        try {
            MethodUtils.invokeMethod(obj, "notifyChange", new Object[]{uri, contentObserver, Boolean.valueOf(z)}, new Class[]{Uri.class, ContentObserver.class, Boolean.TYPE});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.tra5.ZeusProviderTransform", "notifyChange", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static Bundle call(Object obj, String str, String str2, String str3, Bundle bundle, String str4) {
        if (obj instanceof ContentResolver) {
            return ContentProviderManager.getInstance().call((ContentResolver) obj, str, str2, str3, bundle, str4);
        }
        try {
            return (Bundle) MethodUtils.invokeMethod(obj, "call", new Object[]{str, str2, str3, bundle}, new Class[]{String.class, String.class, String.class, Bundle.class});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.tra5.ZeusProviderTransform", "cal", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static Bundle call(Object obj, Uri uri, String str, String str2, Bundle bundle, String str3) {
        if (obj instanceof ContentResolver) {
            return ContentProviderManager.getInstance().call((ContentResolver) obj, uri, str, str2, bundle, str3);
        }
        try {
            return (Bundle) MethodUtils.invokeMethod(obj, "call", new Object[]{uri, str, str2, bundle}, new Class[]{Uri.class, String.class, String.class, Bundle.class});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.tra5.ZeusProviderTransform", "cal", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static int update(Object obj, Uri uri, ContentValues contentValues, String str, String[] strArr, String str2) {
        if (obj instanceof ContentResolver) {
            return ContentProviderManager.getInstance().update((ContentResolver) obj, uri, contentValues, str, strArr, str2);
        }
        try {
            return ((Integer) MethodUtils.invokeMethod(obj, "update", new Object[]{uri, contentValues, str, strArr}, new Class[]{Uri.class, ContentValues.class, String.class, String[].class})).intValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.tra5.ZeusProviderTransform", "u", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static Cursor query(Object obj, Uri uri, String[] strArr, Bundle bundle, CancellationSignal cancellationSignal, String str) {
        if (obj instanceof ContentResolver) {
            return ContentProviderManager.getInstance().query((ContentResolver) obj, uri, strArr, bundle, cancellationSignal, str);
        }
        try {
            return (Cursor) MethodUtils.invokeMethod(obj, "query", new Object[]{uri, strArr, bundle, cancellationSignal}, new Class[]{Uri.class, String[].class, Bundle.class, CancellationSignal.class});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.tra5.ZeusProviderTransform", "q", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static Cursor query(Object obj, Uri uri, String[] strArr, String str, String[] strArr2, String str2, String str3) {
        if (obj instanceof ContentResolver) {
            return ContentProviderManager.getInstance().query((ContentResolver) obj, uri, strArr, str, strArr2, str2, str3);
        }
        try {
            return (Cursor) MethodUtils.invokeMethod(obj, "query", new Object[]{uri, strArr, str, strArr2, str2}, new Class[]{Uri.class, String[].class, String.class, String[].class, String.class});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.tra5.ZeusProviderTransform", "q", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static Cursor query(Object obj, Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal, String str3) {
        if (obj instanceof ContentResolver) {
            return ContentProviderManager.getInstance().query((ContentResolver) obj, uri, strArr, str, strArr2, str2, cancellationSignal, str3);
        }
        try {
            return (Cursor) MethodUtils.invokeMethod(obj, "query", new Object[]{uri, strArr, str, strArr2, str2, cancellationSignal}, new Class[]{Uri.class, String[].class, String.class, String[].class, String.class, CancellationSignal.class});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.tra5.ZeusProviderTransform", "q", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }
}
