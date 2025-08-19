package com.ss.android.ugc.aweme.lancet;

import X.C822110W6s;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.miuiwidget.MiuiOptLancet;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.storage.StorageIntercepterManager;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.channels.FileChannel;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes14.dex */
public class FileLancet {
    public FileChannel getChannel() {
        if (interceptorSaveAlbumFilePath((FileOutputStream) This.get())) {
            return null;
        }
        return (FileChannel) Origin.call();
    }

    public static boolean enableToolsBusinessEnable() {
        if (C822110W6s.LIZ) {
            IExternalService.Companion companion = IExternalService.Companion;
            if (companion.getOrNull() != null && companion.getOrNull().infoService().lancetService().enableLancet()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void deleteOnExit() {
        try {
            File file = (File) This.get();
            StorageIntercepterManager.StorageIntercepterConfig config = StorageIntercepterManager.getConfig();
            if (config != null) {
                if (StorageIntercepterManager.needReportOnDelete(file.getAbsolutePath(), config)) {
                    StorageIntercepterManager.tryUploadDelete(file, new RuntimeException(), "exception_delete_log", StorageIntercepterManager.reportPath(config));
                }
                if (StorageIntercepterManager.needDowngradeOnDelete(file.getAbsolutePath(), config)) {
                    StorageIntercepterManager.tryUploadDelete(file, new RuntimeException(), "exception_handle", StorageIntercepterManager.reportPath(config));
                    return;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.fil9", "deloexi", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        Origin.callVoid();
    }

    public boolean delete() {
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.fil9", "del", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return ((Boolean) Origin.call()).booleanValue();
        }
        File file = (File) This.get();
        StorageIntercepterManager.StorageIntercepterConfig config = StorageIntercepterManager.getConfig();
        if (config == null) {
            if (interceptorFileDelete(file)) {
                return false;
            }
            return ((Boolean) Origin.call()).booleanValue();
        }
        if (StorageIntercepterManager.needReportOnDelete(file.getAbsolutePath(), config)) {
            StorageIntercepterManager.tryUploadDelete(file, new RuntimeException(), "exception_delete_log", StorageIntercepterManager.reportPath(config));
        }
        if (StorageIntercepterManager.needDowngradeOnDelete(file.getAbsolutePath(), config)) {
            StorageIntercepterManager.tryUploadDelete(file, new RuntimeException(), "exception_handle", StorageIntercepterManager.reportPath(config));
            return false;
        }
        if (interceptorFileDelete(file)) {
            return false;
        }
        return ((Boolean) Origin.call()).booleanValue();
    }

    public String extractMetadata(int i) {
        if (i == 23) {
            try {
                if (interceptorExifInterfaceLocation(true)) {
                    return null;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.fil9", "extmet4", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return (String) Origin.call();
    }

    public boolean getLatLong(float[] fArr) {
        try {
            if (interceptorExifInterfaceLocation(false)) {
                return false;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.fil9", "glat1lon", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) Origin.call()).booleanValue();
    }

    public static boolean interceptorExifInterfaceLocation(boolean z) {
        try {
            if (enableToolsBusinessEnable()) {
                return IExternalService.Companion.getOrDefault().infoService().lancetService().exifInterfaceLocationLancet(z);
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.fil9", "int5exi3int10loc1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return false;
        }
    }

    public static boolean interceptorFileDelete(File file) {
        try {
            if (enableToolsBusinessEnable()) {
                return IExternalService.Companion.getOrDefault().infoService().lancetService().fileDeleteLancetTrace(file);
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.fil9", "int5fidel", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return false;
        }
    }

    public static boolean interceptorQueryMediaFile(Uri uri) {
        try {
            if (enableToolsBusinessEnable()) {
                return IExternalService.Companion.getOrDefault().infoService().lancetService().queryMediaFileLancet(uri);
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.fil9", "int5qmedfi", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return false;
        }
    }

    public static boolean interceptorSaveAlbumFilePath(FileOutputStream fileOutputStream) {
        try {
            if (enableToolsBusinessEnable()) {
                return IExternalService.Companion.getOrDefault().infoService().lancetService().saveFileToAlbumForPathLancet(fileOutputStream);
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.fil9", "int5saalbfipat", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return false;
        }
    }

    public Uri insert(Uri uri, ContentValues contentValues) {
        if (interceptorSaveAlbumFileUri(uri, contentValues)) {
            return null;
        }
        return (Uri) Origin.call();
    }

    public static boolean interceptorExifInterface(String str, boolean z) {
        try {
            if (enableToolsBusinessEnable()) {
                return IExternalService.Companion.getOrDefault().infoService().lancetService().exifInterfaceLancet(str, z);
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.fil9", "int5exi3int10", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return false;
        }
    }

    public static boolean interceptorSaveAlbumFileUri(Uri uri, ContentValues contentValues) {
        try {
            if (enableToolsBusinessEnable()) {
                return IExternalService.Companion.getOrDefault().infoService().lancetService().saveFileToAlbumForUriLancet(uri, contentValues);
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.fil9", "int5saalbfiuri", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return false;
        }
    }

    public Cursor query(Uri uri, String[] strArr, Bundle bundle, CancellationSignal cancellationSignal) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return (Cursor) Origin.call();
        }
        if (interceptorQueryMediaFile(uri)) {
            return null;
        }
        return (Cursor) Origin.call();
    }

    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return (Cursor) Origin.call();
        }
        if (interceptorQueryMediaFile(uri)) {
            return null;
        }
        return (Cursor) Origin.call();
    }

    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return (Cursor) Origin.call();
        }
        if (interceptorQueryMediaFile(uri)) {
            return null;
        }
        return (Cursor) Origin.call();
    }
}
