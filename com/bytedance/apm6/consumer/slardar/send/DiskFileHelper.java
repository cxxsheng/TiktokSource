package com.bytedance.apm6.consumer.slardar.send;

import X.C1284320jPv;
import X.C1284350jPy;
import X.C444010HMm;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm6.consumer.slardar.Constants;
import com.bytedance.apm6.consumer.slardar.DiskEnvironmentHelper;
import com.bytedance.apm6.util.IOUtils;
import com.bytedance.apm6.util.ListUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes21.dex */
public class DiskFileHelper {
    public File directory;
    public ArrayList<String> failedFiles;
    public volatile boolean failedFilesInited;
    public volatile boolean inited;
    public long remainSize;
    public ConcurrentHashMap<String, RetryMessage> retryMessages;
    public SharedPreferences sharedPreferences;

    public static class InnerHolder {
        public static DiskFileHelper instance = new DiskFileHelper();
    }

    public static class RetryMessage {
        public long nextSendTime;
        public int retryCount;

        public int getRetryCount() {
            return this.retryCount;
        }

        public String getString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.retryCount);
            sb.append("_");
            sb.append(this.nextSendTime);
            return StringBuilderCache.release(sb);
        }

        public static RetryMessage parse(String str) {
            try {
                String[] strArrSplit = str.split("_");
                return new RetryMessage(Integer.parseInt(strArrSplit[0]), Long.parseLong(strArrSplit[1]));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.apm6.con37.slardar.sen4.DiskFileHelper$RetryMessage", "pa", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }

        public RetryMessage(int i, long j) {
            this.retryCount = i;
            this.nextSendTime = j;
        }

        public void update(int i, long j) {
            this.retryCount = i;
            this.nextSendTime = j;
        }
    }

    public static DiskFileHelper getInstance() {
        return InnerHolder.instance;
    }

    public File getDirectory() {
        ensureInit();
        return this.directory;
    }

    public File[] listFiles() {
        ensureInit();
        File file = this.directory;
        if (file == null) {
            return null;
        }
        return file.listFiles();
    }

    public DiskFileHelper() {
        this.retryMessages = new ConcurrentHashMap<>();
        this.remainSize = 0L;
        this.failedFilesInited = false;
        this.failedFiles = new ArrayList<>();
    }

    private synchronized void ensureInit() {
        if (this.inited) {
            return;
        }
        File file = new File(DiskEnvironmentHelper.getWorkingDirectory(), "log");
        if (!file.exists()) {
            file.mkdirs();
        }
        this.directory = file;
        this.sharedPreferences = KevaSpAopHook.getSharedPreferences(C1284350jPy.LIZIZ, "log_report_message", 0);
        this.inited = true;
    }

    private synchronized void initFailedFiles() {
        int i = 0;
        if (!this.failedFilesInited) {
            String[] list = getInstance().getDirectory().list();
            int length = list.length;
            while (i < length) {
                String str = list[i];
                if (!this.failedFiles.contains(str)) {
                    add(str);
                }
                i++;
            }
            this.failedFilesInited = true;
        } else if (this.remainSize > 0 && this.failedFiles.size() == 0) {
            String[] list2 = getInstance().getDirectory().list();
            int length2 = list2.length;
            while (i < length2) {
                String str2 = list2[i];
                if (!this.failedFiles.contains(str2)) {
                    add(str2);
                }
                i++;
            }
            this.remainSize -= this.failedFiles.size();
        }
    }

    private void add(String str) {
        if (this.failedFiles.size() > 5000) {
            this.remainSize++;
        } else {
            this.failedFiles.add(str);
        }
    }

    public static long getCreateTime(File file) {
        try {
            String[] strArrSplit = file.getName().split("_");
            if (strArrSplit.length != 2) {
                return -1L;
            }
            return Long.parseLong(strArrSplit[0]);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm6.con37.slardar.sen4.DiskFileHelper", "getCreateTime", "java/lang/Throwable", ProfileManager.VERSION);
            return -1L;
        }
    }

    public synchronized void deleteLog(File file) {
        if (file == null) {
            return;
        }
        this.failedFiles.remove(file.getName());
        ensureInit();
        C444010HMm.LIZ(file);
        this.retryMessages.remove(file.getName());
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.remove(file.getName());
        editorEdit.commit();
    }

    public RetryMessage getReportMessage(File file) {
        RetryMessage retryMessage = null;
        if (file == null) {
            return null;
        }
        ensureInit();
        String name = file.getName();
        if (this.retryMessages.containsKey(name)) {
            return this.retryMessages.get(name);
        }
        if (this.sharedPreferences.contains(name)) {
            String string = this.sharedPreferences.getString(name, "");
            if (!TextUtils.isEmpty(string) && (retryMessage = RetryMessage.parse(string)) != null) {
                this.retryMessages.put(name, retryMessage);
            }
        }
        return retryMessage;
    }

    public synchronized File getSendFile(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(".");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        initFailedFiles();
        if (C1284350jPy.LIZ()) {
            String str2 = Constants.TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("failedFiles:");
            sb2.append(this.failedFiles);
            sb2.append(" ");
            sb2.append(strRelease);
            C1284320jPv.LIZ(str2, StringBuilderCache.release(sb2));
        }
        File file = null;
        if (this.failedFiles.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = this.failedFiles.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (next.endsWith(strRelease)) {
                arrayList.add(next);
            }
        }
        if (ListUtils.LIZIZ(arrayList)) {
            return null;
        }
        Collections.sort(arrayList, new Comparator<String>() { // from class: com.bytedance.apm6.consumer.slardar.send.DiskFileHelper.1
            @Override // java.util.Comparator
            public int compare(String str3, String str4) {
                return String.CASE_INSENSITIVE_ORDER.compare(str3, str4);
            }
        });
        Iterator it2 = arrayList.iterator();
        RetryMessage retryMessage = null;
        while (it2.hasNext()) {
            File file2 = new File(getInstance().getDirectory(), (String) it2.next());
            RetryMessage reportMessage = getReportMessage(file2);
            if (reportMessage != null) {
                if (C1284350jPy.LIZ()) {
                    String str3 = Constants.TAG;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("list send file:");
                    sb3.append(file2.getName());
                    sb3.append(" ");
                    sb3.append(reportMessage.retryCount);
                    sb3.append(" ");
                    sb3.append(reportMessage.nextSendTime);
                    sb3.append(" ");
                    sb3.append(System.currentTimeMillis());
                    C1284320jPv.LIZ(str3, StringBuilderCache.release(sb3));
                }
                if (reportMessage.retryCount != 0 && reportMessage.nextSendTime >= System.currentTimeMillis()) {
                    if (retryMessage == null || retryMessage.nextSendTime > reportMessage.nextSendTime) {
                        retryMessage = reportMessage;
                        file = file2;
                    }
                }
            }
            file = file2;
        }
        return file;
    }

    public void updateRetryMessage(File file, int i, long j) {
        RetryMessage retryMessage;
        if (file == null) {
            return;
        }
        try {
            ensureInit();
            SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
            String name = file.getName();
            if (this.retryMessages.containsKey(name)) {
                retryMessage = this.retryMessages.get(name);
            } else {
                retryMessage = new RetryMessage(i, j);
                this.retryMessages.put(name, retryMessage);
            }
            retryMessage.update(i, j);
            editorEdit.putString(name, retryMessage.getString());
            editorEdit.commit();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm6.con37.slardar.sen4.DiskFileHelper", "updateRetryMessage", "java/lang/Throwable", ProfileManager.VERSION);
            C1284320jPv.LIZJ(Constants.TAG, "updateRetryMessage", th);
        }
    }

    public synchronized boolean saveFile(byte[] bArr, String str, int i, long j) {
        ensureInit();
        if (this.directory == null) {
            return false;
        }
        String str2 = String.format("%d%s%s%s%s", Long.valueOf(System.currentTimeMillis()), "_", UUID.randomUUID().toString(), ".", str);
        File file = new File(this.directory, str2);
        FileChannel fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = null;
        try {
            updateRetryMessage(file, i, j);
            fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(new FileOutputStream(file));
            fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.write(ByteBuffer.wrap(bArr));
            if (!this.failedFiles.contains(str2)) {
                add(str2);
            }
            if (C1284350jPy.LIZ()) {
                String str3 = Constants.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("saveFile:");
                sb.append(file.getName());
                C1284320jPv.LIZ(str3, StringBuilderCache.release(sb));
            }
            return true;
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.apm6.con37.slardar.sen4.DiskFileHelper", "safi", "java/lang/Throwable", ProfileManager.VERSION);
                C1284320jPv.LIZJ(Constants.TAG, "saveFile", th);
                return false;
            } finally {
                IOUtils.closeQuietly(fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel);
            }
        }
    }
}
