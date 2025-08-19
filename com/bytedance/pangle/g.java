package com.bytedance.pangle;

import O.O;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ipc.IPCOpt;
import com.ss.android.ugc.aweme.lancet.ipc.FileDirLancet;
import com.ss.android.ugc.aweme.lancet.miuiwidget.MiuiOptLancet;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

/* loaded from: classes14.dex */
public class g extends ContextThemeWrapper {
    public File mCacheDir;
    public File mCodeCacheDir;
    public File mDataDir;
    public File mExternalCacheDir;
    public File mFilesDir;
    public File mNoBackupFilesDir;
    public File mObbDir;
    public final Object mSync;

    public String getPluginPkg() {
        return null;
    }

    public g() {
        this.mSync = new Object();
    }

    public File getHostDataDir() {
        return INVOKESPECIAL_com_bytedance_pangle_g_com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this).getParentFile();
    }

    public String getPluginDirName() {
        return O.C("pangle_", getPluginPkg());
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getCacheDir() {
        File file;
        if (getPluginDirName() == null) {
            return INVOKESPECIAL_com_bytedance_pangle_g_com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(this);
        }
        synchronized (this.mSync) {
            if (this.mCacheDir == null) {
                this.mCacheDir = new File(INVOKESPECIAL_com_bytedance_pangle_g_com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(this), getPluginDirName());
            }
            file = this.mCacheDir;
            ensurePrivateDirExists(file);
        }
        return file;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getCodeCacheDir() {
        File file;
        if (getPluginDirName() == null) {
            return super.getCodeCacheDir();
        }
        synchronized (this.mSync) {
            if (this.mCodeCacheDir == null) {
                this.mCodeCacheDir = new File(super.getCodeCacheDir(), getPluginDirName());
            }
            file = this.mCodeCacheDir;
            ensurePrivateDirExists(file);
        }
        return file;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getDataDir() {
        File file;
        if (getPluginDirName() == null) {
            return super.getDataDir();
        }
        synchronized (this.mSync) {
            if (this.mDataDir == null) {
                this.mDataDir = new File(getHostDataDir(), getPluginDirName());
            }
            file = this.mDataDir;
            ensurePrivateDirExists(file);
        }
        return file;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getExternalCacheDir() {
        File file;
        if (getPluginDirName() == null) {
            return INVOKESPECIAL_com_bytedance_pangle_g_com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(this);
        }
        synchronized (this.mSync) {
            if (this.mExternalCacheDir == null) {
                this.mExternalCacheDir = new File(INVOKESPECIAL_com_bytedance_pangle_g_com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(this), getPluginDirName());
            }
            file = this.mExternalCacheDir;
            ensurePrivateDirExists(file);
        }
        return file;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File[] getExternalCacheDirs() {
        if (getPluginDirName() == null) {
            return super.getExternalCacheDirs();
        }
        File[] externalCacheDirs = super.getExternalCacheDirs();
        File[] fileArr = new File[externalCacheDirs.length];
        for (int i = 0; i < externalCacheDirs.length; i++) {
            File file = new File(externalCacheDirs[i], getPluginDirName());
            ensurePrivateDirExists(file);
            fileArr[i] = file;
        }
        return fileArr;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File[] getExternalMediaDirs() {
        if (getPluginDirName() == null) {
            return super.getExternalMediaDirs();
        }
        File[] externalMediaDirs = super.getExternalMediaDirs();
        File[] fileArr = new File[externalMediaDirs.length];
        for (int i = 0; i < externalMediaDirs.length; i++) {
            File file = new File(externalMediaDirs[i], getPluginDirName());
            ensurePrivateDirExists(file);
            fileArr[i] = file;
        }
        return fileArr;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getFilesDir() {
        File file;
        if (getPluginDirName() == null) {
            return INVOKESPECIAL_com_bytedance_pangle_g_com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this);
        }
        synchronized (this.mSync) {
            if (this.mFilesDir == null) {
                this.mFilesDir = new File(INVOKESPECIAL_com_bytedance_pangle_g_com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this), getPluginDirName());
            }
            file = this.mFilesDir;
            ensurePrivateDirExists(file);
        }
        return file;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getNoBackupFilesDir() {
        File file;
        if (getPluginDirName() == null) {
            return super.getNoBackupFilesDir();
        }
        synchronized (this.mSync) {
            if (this.mNoBackupFilesDir == null) {
                this.mNoBackupFilesDir = new File(super.getNoBackupFilesDir(), getPluginDirName());
            }
            file = this.mNoBackupFilesDir;
            ensurePrivateDirExists(file);
        }
        return file;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getObbDir() {
        File file;
        if (getPluginDirName() == null) {
            return super.getObbDir();
        }
        synchronized (this.mSync) {
            if (this.mObbDir == null) {
                this.mObbDir = new File(super.getObbDir(), getPluginDirName());
            }
            file = this.mObbDir;
            ensurePrivateDirExists(file);
        }
        return file;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File[] getObbDirs() {
        if (getPluginDirName() == null) {
            return super.getObbDirs();
        }
        File[] obbDirs = super.getObbDirs();
        File[] fileArr = new File[obbDirs.length];
        for (int i = 0; i < obbDirs.length; i++) {
            File file = new File(obbDirs[i], getPluginDirName());
            ensurePrivateDirExists(file);
            fileArr[i] = file;
        }
        return fileArr;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public String[] databaseList() {
        if (getPluginDirName() == null) {
            return super.databaseList();
        }
        String[] strArrDatabaseList = super.databaseList();
        int length = strArrDatabaseList.length;
        boolean[] zArr = new boolean[length];
        int i = 0;
        for (int i2 = 0; i2 < strArrDatabaseList.length; i2++) {
            if (strArrDatabaseList[i2].startsWith(getPluginDirName())) {
                zArr[i2] = true;
                i++;
            } else {
                zArr[i2] = false;
            }
        }
        String[] strArr = new String[i];
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            if (zArr[i4]) {
                strArr[i3] = strArrDatabaseList[i4];
                i3++;
            }
        }
        return strArr;
    }

    public static File ensurePrivateDirExists(File file) {
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public boolean deleteFile(String str) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(makeFilename(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this), str));
    }

    private String makeSubName(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getPluginDirName());
        sb.append("_");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public boolean deleteDatabase(String str) {
        if (getPluginDirName() == null) {
            return super.deleteDatabase(str);
        }
        return super.deleteDatabase(makeSubName(str));
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public boolean deleteSharedPreferences(String str) {
        if (getPluginDirName() == null) {
            return super.deleteSharedPreferences(str);
        }
        return super.deleteSharedPreferences(makeSubName(str));
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getDatabasePath(String str) {
        if (getPluginDirName() == null) {
            return super.getDatabasePath(str);
        }
        return super.getDatabasePath(makeSubName(str));
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getExternalFilesDir(String str) {
        if (getPluginDirName() == null) {
            return INVOKESPECIAL_com_bytedance_pangle_g_com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(this, str);
        }
        File file = new File(INVOKESPECIAL_com_bytedance_pangle_g_com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(this, str), getPluginDirName());
        ensurePrivateDirExists(file);
        return file;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public FileInputStream openFileInput(String str) {
        if (getPluginDirName() == null) {
            return super.openFileInput(str);
        }
        return new FileInputStream(makeFilename(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this), str));
    }

    public static File INVOKESPECIAL_com_bytedance_pangle_g_com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(ContextThemeWrapper contextThemeWrapper) {
        String absolutePath;
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            File cacheDir = super.getCacheDir();
            FileDirLancet.cacheDir = cacheDir;
            return cacheDir;
        }
        if (FileDirLancet.cacheDir != null && IPCOpt.optDir()) {
            if (IPCOpt.needCheck()) {
                File cacheDir2 = super.getCacheDir();
                if (cacheDir2 != null) {
                    absolutePath = cacheDir2.getAbsolutePath();
                } else {
                    absolutePath = null;
                }
                IPCOpt.compareOpt("sm_dir", absolutePath, FileDirLancet.cacheDir.getAbsolutePath());
            }
            return FileDirLancet.cacheDir;
        }
        File cacheDir3 = super.getCacheDir();
        FileDirLancet.cacheDir = cacheDir3;
        return cacheDir3;
    }

    public static File INVOKESPECIAL_com_bytedance_pangle_g_com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(ContextThemeWrapper contextThemeWrapper) {
        String absolutePath;
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            File externalCacheDir = super.getExternalCacheDir();
            FileDirLancet.externalCacheDir = externalCacheDir;
            return externalCacheDir;
        }
        if (FileDirLancet.externalCacheDir != null && IPCOpt.optDir()) {
            if (IPCOpt.needCheck()) {
                File externalCacheDir2 = super.getExternalCacheDir();
                if (externalCacheDir2 != null) {
                    absolutePath = externalCacheDir2.getAbsolutePath();
                } else {
                    absolutePath = null;
                }
                IPCOpt.compareOpt("sm_dir", absolutePath, FileDirLancet.externalCacheDir.getAbsolutePath());
            }
            return FileDirLancet.externalCacheDir;
        }
        File externalCacheDir3 = super.getExternalCacheDir();
        FileDirLancet.externalCacheDir = externalCacheDir3;
        return externalCacheDir3;
    }

    public static File INVOKESPECIAL_com_bytedance_pangle_g_com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(ContextThemeWrapper contextThemeWrapper) {
        String absolutePath;
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            File filesDir = super.getFilesDir();
            FileDirLancet.filesDir = filesDir;
            return filesDir;
        }
        if (FileDirLancet.filesDir != null && IPCOpt.optDir()) {
            if (IPCOpt.needCheck()) {
                File filesDir2 = super.getFilesDir();
                if (filesDir2 != null) {
                    absolutePath = filesDir2.getAbsolutePath();
                } else {
                    absolutePath = null;
                }
                IPCOpt.compareOpt("sm_dir", absolutePath, FileDirLancet.filesDir.getAbsolutePath());
            }
            return FileDirLancet.filesDir;
        }
        File filesDir3 = super.getFilesDir();
        FileDirLancet.filesDir = filesDir3;
        return filesDir3;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File[] getExternalFilesDirs(String str) {
        if (getPluginDirName() == null) {
            return super.getExternalFilesDirs(str);
        }
        File[] externalFilesDirs = super.getExternalFilesDirs(str);
        File[] fileArr = new File[externalFilesDirs.length];
        for (int i = 0; i < externalFilesDirs.length; i++) {
            File file = new File(externalFilesDirs[i], getPluginDirName());
            ensurePrivateDirExists(file);
            fileArr[i] = file;
        }
        return fileArr;
    }

    public g(Context context, int i) {
        super(context, i);
        this.mSync = new Object();
    }

    public static File makeFilename(File file, String str) {
        if (str.indexOf(File.separatorChar) < 0) {
            return new File(file, str);
        }
        throw new IllegalArgumentException(O.C("File ", str, " contains a path separator"));
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getDir(String str, int i) {
        if (i == 0 && getPluginDirName() != null) {
            File file = new File(super.getDir(str, i), getPluginDirName());
            ensurePrivateDirExists(file);
            return file;
        }
        return super.getDir(str, i);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public SharedPreferences getSharedPreferences(String str, int i) {
        if (i == 0 && getPluginDirName() != null) {
            return super.getSharedPreferences(makeSubName(str), i);
        }
        return super.getSharedPreferences(str, i);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public boolean moveDatabaseFrom(Context context, String str) {
        if (getPluginDirName() == null) {
            return super.moveDatabaseFrom(context, str);
        }
        throw new UnsupportedOperationException("Calling moveDatabaseFrom in plugins is not supported.");
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public FileOutputStream openFileOutput(String str, int i) {
        if (i == 0 && getPluginDirName() != null) {
            return new FileOutputStream(makeFilename(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this), str), false);
        }
        return super.openFileOutput(str, i);
    }

    public g(Context context, Resources.Theme theme) {
        super(context, theme);
        this.mSync = new Object();
    }

    public static File INVOKESPECIAL_com_bytedance_pangle_g_com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(ContextThemeWrapper contextThemeWrapper, String str) {
        String absolutePath;
        if (!TextUtils.isEmpty(str)) {
            return super.getExternalFilesDir(str);
        }
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            File externalFilesDir = super.getExternalFilesDir(str);
            FileDirLancet.externalFilesDir = externalFilesDir;
            return externalFilesDir;
        }
        if (FileDirLancet.externalFilesDir != null && IPCOpt.optDir()) {
            if (IPCOpt.needCheck()) {
                File externalFilesDir2 = super.getExternalFilesDir(str);
                if (externalFilesDir2 != null) {
                    absolutePath = externalFilesDir2.getAbsolutePath();
                } else {
                    absolutePath = null;
                }
                IPCOpt.compareOpt("sm_dir", absolutePath, FileDirLancet.externalFilesDir.getAbsolutePath());
            }
            return FileDirLancet.externalFilesDir;
        }
        File externalFilesDir3 = super.getExternalFilesDir(str);
        FileDirLancet.externalFilesDir = externalFilesDir3;
        return externalFilesDir3;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public SQLiteDatabase openOrCreateDatabase(String str, int i, SQLiteDatabase.CursorFactory cursorFactory) {
        if (i == 0 && getPluginDirName() != null) {
            return super.openOrCreateDatabase(makeSubName(str), i, cursorFactory);
        }
        return super.openOrCreateDatabase(str, i, cursorFactory);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public SQLiteDatabase openOrCreateDatabase(String str, int i, SQLiteDatabase.CursorFactory cursorFactory, DatabaseErrorHandler databaseErrorHandler) {
        if (i == 0 && getPluginDirName() != null) {
            return super.openOrCreateDatabase(makeSubName(str), i, cursorFactory, databaseErrorHandler);
        }
        return super.openOrCreateDatabase(str, i, cursorFactory, databaseErrorHandler);
    }
}
