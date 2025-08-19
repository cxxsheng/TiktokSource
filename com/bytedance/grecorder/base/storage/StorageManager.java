package com.bytedance.grecorder.base.storage;

import X.C1800070wpm;
import X.InterfaceC1800170wpw;
import android.os.Environment;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.grecorder.base.GRecorderSDK;
import com.bytedance.grecorder.base.log.RecorderLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TreeSet;

/* loaded from: classes30.dex */
public final class StorageManager {
    public static volatile StorageManager sInstance;
    public String mLastVideoFilePath;
    public SimpleDateFormat mDateFormat = new SimpleDateFormat("yyyyMMddHHmmss", Locale.CHINA);
    public File[] mSaveDirs = new File[2];
    public InterfaceC1800170wpw[] mCleanStrategies = new InterfaceC1800170wpw[2];

    public String getLastVideoFilePath() {
        return this.mLastVideoFilePath;
    }

    public File newImageFile() {
        return obtainNewFile(FileType.SCREEN_SHOT, "jpg");
    }

    public File newVideoFile() {
        File fileObtainNewFile = obtainNewFile(FileType.SCREEN_RECORD, "mp4");
        this.mLastVideoFilePath = fileObtainNewFile.getAbsolutePath();
        return fileObtainNewFile;
    }

    public static StorageManager getInstance() {
        if (sInstance == null) {
            synchronized (StorageManager.class) {
                if (sInstance == null) {
                    sInstance = new StorageManager();
                }
            }
        }
        return sInstance;
    }

    public StorageManager() {
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(GRecorderSDK.LIZ, Environment.DIRECTORY_DCIM), "ByteRec");
        if (!file.exists()) {
            file.mkdirs();
        }
        if (RecorderLog.LIZJ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("recDir path = ");
            sb.append(file.getAbsolutePath());
            RecorderLog.LIZ("StorageManager", StringBuilderCache.release(sb));
        }
        this.mSaveDirs[FileType.SCREEN_RECORD.index] = new File(file, "ScreenRecord");
        File[] fileArr = this.mSaveDirs;
        FileType fileType = FileType.SCREEN_SHOT;
        fileArr[fileType.index] = new File(file, "ScreenShot");
        this.mCleanStrategies[fileType.index] = new C1800070wpm();
    }

    public void setLastVideoFilePath(String str) {
        this.mLastVideoFilePath = str;
    }

    public File getSaveDir(FileType fileType) {
        return this.mSaveDirs[fileType.index];
    }

    public void deleteAllFiles(FileType fileType) {
        Iterator<File> it = listFiles(fileType).iterator();
        while (it.hasNext()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(it.next());
        }
    }

    public File newVideoFile(String str) throws IOException {
        File fileObtainNewFileWithName = obtainNewFileWithName(FileType.SCREEN_RECORD, str);
        this.mLastVideoFilePath = fileObtainNewFileWithName.getAbsolutePath();
        return fileObtainNewFileWithName;
    }

    public List<File> listFiles(FileType fileType) {
        File file = this.mSaveDirs[fileType.index];
        String[] list = file.list();
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (String str : list) {
                if (str.startsWith(fileType.name)) {
                    arrayList.add(new File(file, str));
                }
            }
        }
        return arrayList;
    }

    public void setCleanStrategy(FileType fileType, InterfaceC1800170wpw interfaceC1800170wpw) {
        this.mCleanStrategies[fileType.index] = interfaceC1800170wpw;
    }

    public boolean deleteFile(FileType fileType, String str) {
        File file = new File(this.mSaveDirs[fileType.index], str);
        if (file.exists()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
        return false;
    }

    public void setSaveDir(FileType fileType, File file) {
        if (file == null) {
            return;
        }
        if (!file.exists() || !file.isDirectory()) {
            file.mkdirs();
        }
        this.mSaveDirs[fileType.index] = file;
    }

    private File obtainNewFile(FileType fileType, String str) {
        StringBuilder sb = new StringBuilder(fileType.name);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(this.mDateFormat.format(new Date()));
        if (!TextUtils.isEmpty(str)) {
            sb.append(".");
            sb.append(str);
        }
        return obtainNewFileWithName(fileType, sb.toString());
    }

    public void setSaveDir(FileType fileType, String str) {
        try {
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
            setSaveDir(fileType, file);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.gre3.ba.sto1.StorageManager", "setSaveDir", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            RecorderLog.LIZIZ("StorageManager", "set SaveDir error.");
        }
    }

    private File obtainNewFileWithName(FileType fileType, String str) throws IOException {
        File file = this.mSaveDirs[fileType.index];
        if (!file.exists() || !file.isDirectory()) {
            file.mkdirs();
        }
        File file2 = new File(file, str);
        try {
            file2.createNewFile();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.gre3.ba.sto1.StorageManager", "obtainNewFileWithName", "java/io/IOException", ProfileManager.VERSION);
            RecorderLog.LJFF("StorageManager", new RuntimeException(e));
        }
        InterfaceC1800170wpw interfaceC1800170wpw = this.mCleanStrategies[fileType.index];
        if (interfaceC1800170wpw != null) {
            List<File> listListFiles = listFiles(fileType);
            C1800070wpm c1800070wpm = (C1800070wpm) interfaceC1800170wpw;
            if (listListFiles.size() > c1800070wpm.LIZ) {
                TreeSet treeSet = new TreeSet(c1800070wpm.LIZIZ);
                treeSet.addAll(listListFiles);
                while (treeSet.size() > c1800070wpm.LIZ) {
                    File file3 = (File) treeSet.first();
                    treeSet.remove(file3);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file3);
                }
            }
        }
        return file2;
    }

    public enum FileType {
        SCREEN_RECORD(0, "ScreenRecord"),
        SCREEN_SHOT(1, "ScreenShot");

        public int index;
        public String name;

        FileType(int i, String str) {
            this.index = i;
            this.name = str;
        }
    }
}
