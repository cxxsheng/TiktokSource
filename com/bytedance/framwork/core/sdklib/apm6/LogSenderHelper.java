package com.bytedance.framwork.core.sdklib.apm6;

import O.O;
import X.C444010HMm;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm6.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdklib.apm6.safety.Logger;
import com.bytedance.framwork.core.sdkmonitor.MonitorHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.io.File;
import java.io.FileFilter;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes21.dex */
public class LogSenderHelper {
    public volatile boolean inited;
    public long lastCleanUpTime;
    public ConcurrentHashMap<String, RetryMessage> retryMessages;
    public SharedPreferences sharedPreferences;

    public static class InnerHolder {
        public static final LogSenderHelper instance = new LogSenderHelper();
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
                if (strArrSplit.length == 2) {
                    return new RetryMessage(Integer.parseInt(strArrSplit[0]), Long.parseLong(strArrSplit[1]));
                }
                return new RetryMessage(0, 0L);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.framwork.co.sdklib.apm6.LogSenderHelper$RetryMessage", "pa", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("parseRetryMessage ");
                sb.append(str);
                Logger.e("APM-SDK", StringBuilderCache.release(sb), e);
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

    public static LogSenderHelper getInstance() {
        return InnerHolder.instance;
    }

    public LogSenderHelper() {
        this.retryMessages = new ConcurrentHashMap<>();
    }

    private synchronized void ensureInit() {
        if (this.inited) {
            return;
        }
        Context context = SDKContext.getContext();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(MonitorHelper.getShortProcessName(SDKContext.getContext()));
        sb.append("sdk_log_report_message");
        this.sharedPreferences = KevaSpAopHook.getSharedPreferences(context, StringBuilderCache.release(sb), 0);
        this.inited = true;
    }

    public synchronized void cleanExpireLog() {
        if (System.currentTimeMillis() - this.lastCleanUpTime < 604800000) {
            return;
        }
        this.lastCleanUpTime = System.currentTimeMillis();
        ensureInit();
        File logDirectory = DiskEnvironmentHelper.getLogDirectory();
        if (logDirectory == null) {
            return;
        }
        final ArrayList arrayList = new ArrayList();
        logDirectory.listFiles(new FileFilter() { // from class: com.bytedance.framwork.core.sdklib.apm6.LogSenderHelper.2
            @Override // java.io.FileFilter
            public boolean accept(File file) {
                RetryMessage retryMessage;
                int i;
                String name = file.getName();
                String string = LogSenderHelper.this.sharedPreferences.getString(name, "");
                if (!TextUtils.isEmpty(string)) {
                    retryMessage = RetryMessage.parse(string);
                } else {
                    retryMessage = null;
                }
                if (retryMessage != null) {
                    i = retryMessage.retryCount;
                } else {
                    i = 0;
                }
                if (i > LogReportController.getInstance().getMaxRetryCount()) {
                    arrayList.add(file.getName());
                } else {
                    try {
                        String[] strArrSplit = name.split("_");
                        if (name.endsWith(".log") && strArrSplit.length == 2) {
                            if (System.currentTimeMillis() - Long.parseLong(strArrSplit[0]) >= 604800000) {
                            }
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.framwork.co.sdklib.apm6.LogSenderHelper$2", "accept", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    return false;
                }
                if (SDKContext.isDebugMode()) {
                    Logger.d("APM-SDK", O.C("cleanExpireLog:", file.getName()));
                }
                arrayList.add(file.getName());
                C444010HMm.LIZ(file);
                return false;
            }
        });
        if (arrayList.size() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cleanExpireLog:");
            sb.append(arrayList);
            Logger.e("APM-SDK", StringBuilderCache.release(sb));
        }
    }

    public synchronized File getSendFile() {
        File logDirectory = DiskEnvironmentHelper.getLogDirectory();
        File file = null;
        if (logDirectory == null) {
            return null;
        }
        String[] list = logDirectory.list();
        if (list == null || list.length == 0) {
            return null;
        }
        List listAsList = Arrays.asList(list);
        Collections.sort(listAsList, new Comparator<String>() { // from class: com.bytedance.framwork.core.sdklib.apm6.LogSenderHelper.1
            @Override // java.util.Comparator
            public int compare(String str, String str2) {
                return String.CASE_INSENSITIVE_ORDER.compare(str, str2);
            }
        });
        Iterator it = listAsList.iterator();
        RetryMessage retryMessage = null;
        while (it.hasNext()) {
            File file2 = new File(logDirectory, (String) it.next());
            RetryMessage reportMessage = getReportMessage(file2);
            if (reportMessage != null) {
                if (SDKContext.isDebugMode()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("list send file:");
                    sb.append(file2.getName());
                    sb.append(" ");
                    sb.append(reportMessage.retryCount);
                    sb.append(" ");
                    sb.append(reportMessage.nextSendTime);
                    sb.append(" ");
                    sb.append(System.currentTimeMillis());
                    Logger.d("APM-SDK", StringBuilderCache.release(sb));
                }
                if (reportMessage.retryCount > LogReportController.getInstance().getMaxRetryCount()) {
                    deleteLog(file2);
                    Logger.e("APM-SDK", "retry count reached top");
                } else if (reportMessage.retryCount != 0 && reportMessage.nextSendTime >= System.currentTimeMillis()) {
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

    public synchronized void deleteLog(File file) {
        if (file == null) {
            return;
        }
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

    public void updateRetryMessage(File file, int i, long j) {
        RetryMessage retryMessage;
        if (file == null) {
            return;
        }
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
    }

    public synchronized boolean saveFile(byte[] bArr, int i, long j) {
        ensureInit();
        if (DiskEnvironmentHelper.getLogDirectory() == null) {
            return false;
        }
        File file = new File(DiskEnvironmentHelper.getLogDirectory(), String.format("%d%s%s%s", Long.valueOf(System.currentTimeMillis()), "_", UUID.randomUUID().toString(), ".log"));
        FileChannel fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = null;
        try {
            updateRetryMessage(file, i, j);
            fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(new FileOutputStream(file));
            fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.write(ByteBuffer.wrap(bArr));
            if (SDKContext.isDebugMode()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("saveFile:");
                sb.append(file.getName());
                Logger.d("APM-SDK", StringBuilderCache.release(sb));
            }
            return true;
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.framwork.co.sdklib.apm6.LogSenderHelper", "safi", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("saveFile:");
                sb2.append(file.getName());
                Logger.e("APM-SDK", StringBuilderCache.release(sb2), th);
                return false;
            } finally {
                IOUtils.closeQuietly(fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel);
            }
        }
    }
}
