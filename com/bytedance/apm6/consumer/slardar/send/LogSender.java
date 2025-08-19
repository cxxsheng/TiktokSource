package com.bytedance.apm6.consumer.slardar.send;

import X.AbstractRunnableC1267520iyp;
import X.C1267510iyo;
import X.C1283360jON;
import X.C1284320jPv;
import X.C1284350jPy;
import X.C1284380jQ1;
import X.C444010HMm;
import X.InterfaceC1284330jPw;
import com.bytedance.apm6.consumer.slardar.Constants;
import com.bytedance.apm6.consumer.slardar.persistent.LogFile;
import com.bytedance.apm6.consumer.slardar.send.DiskFileHelper;
import com.bytedance.apm6.consumer.slardar.send.UploadLogInfo;
import com.bytedance.apm6.consumer.slardar.weedout.WeedOutStrategy;
import com.bytedance.apm6.foundation.context.ApmContext;
import com.bytedance.apm6.util.ListUtils;
import com.bytedance.apm6.util.timetask.AsyncTaskManagerType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.IZstdDict;
import com.bytedance.services.apm.api.QuotaHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class LogSender implements WeedOutStrategy {
    public AbstractRunnableC1267520iyp asyncTask;
    public LinkedHashMap<UploadLogInfo, ConcurrentLinkedQueue<LogModel>> cacheLog;
    public long lastSendTime;
    public List<String> reportPaths;
    public long retryCount;
    public long retryPollingInterval;

    public static class InnerHolder {
        public static final LogSender instance = new LogSender();
    }

    @Override // com.bytedance.apm6.consumer.slardar.weedout.WeedOutStrategy
    public String getName() {
        return "second_log_dir";
    }

    public static LogSender getInstance() {
        return InnerHolder.instance;
    }

    private void reset() {
        this.retryCount = 1L;
        this.retryPollingInterval = 30000L;
    }

    @Override // com.bytedance.apm6.consumer.slardar.weedout.WeedOutStrategy
    public long getSize() {
        File[] fileArrListFiles = DiskFileHelper.getInstance().listFiles();
        long length = 0;
        if (fileArrListFiles == null) {
            return 0L;
        }
        for (File file : fileArrListFiles) {
            length += file.length();
        }
        return length;
    }

    public void init() {
        this.asyncTask = new AbstractRunnableC1267520iyp(0L, 30000L) { // from class: com.bytedance.apm6.consumer.slardar.send.LogSender.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                LogSender logSender = LogSender.this;
                if (jCurrentTimeMillis - logSender.lastSendTime >= logSender.retryPollingInterval) {
                    try {
                        logSender.send();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.apm6.con37.slardar.sen4.LogSender$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        C1284320jPv.LIZJ(Constants.TAG, "send", th);
                    }
                    LogSender.this.lastSendTime = System.currentTimeMillis();
                }
            }
        };
        C1267510iyo.LIZ(AsyncTaskManagerType.IO).LJ(this.asyncTask);
    }

    public LogSender() {
        this.cacheLog = new LinkedHashMap<>();
        this.retryPollingInterval = 30000L;
        this.lastSendTime = 0L;
        this.retryCount = 1L;
        ArrayList arrayList = new ArrayList();
        this.reportPaths = arrayList;
        arrayList.add("/monitor/collect/batch/");
        this.reportPaths.add("/monitor/collect/c/trace_collect");
        this.reportPaths.add("/monitor/collect/c/exception");
    }

    public void send() throws Throwable {
        if (NetworkUtils.isNetworkAvailable(C1284350jPy.LIZIZ)) {
            if (C1284350jPy.LIZ()) {
                C1284320jPv.LIZ(Constants.TAG, "trigger send.");
            }
            boolean zSendMemory = sendMemory();
            if (ApmContext.LJIIIIZZ()) {
                zSendMemory = sendFile();
            }
            if (zSendMemory) {
                reset();
                return;
            }
            if (this.retryPollingInterval < 120000) {
                long j = this.retryCount;
                this.retryPollingInterval = (j + 1) * 30000;
                this.retryCount = j + 1;
            }
            if (this.retryPollingInterval <= 120000) {
                return;
            }
            this.retryPollingInterval = 120000L;
        }
    }

    private boolean sendMemory() {
        LogModel logModelPeek;
        if (this.cacheLog.isEmpty()) {
            return true;
        }
        boolean z = true;
        for (UploadLogInfo uploadLogInfo : this.cacheLog.keySet()) {
            if (QuotaHelper.getInstance(uploadLogInfo.getReportPath()).isInQuotaStatus()) {
                this.cacheLog.remove(uploadLogInfo);
                if (C1284350jPy.LIZ()) {
                    String str = Constants.TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(uploadLogInfo.getReportPath());
                    sb.append(" in quota status when sendMemory,drop data");
                    C1284320jPv.LIZLLL(str, StringBuilderCache.release(sb));
                }
            } else if (QuotaHelper.getInstance(uploadLogInfo.getReportPath()).isBackoffDuration()) {
                if (C1284350jPy.LIZ()) {
                    String str2 = Constants.TAG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(uploadLogInfo.getReportPath());
                    sb2.append(" hit backoff strategy when sendMemory,do not send logs");
                    C1284320jPv.LIZLLL(str2, StringBuilderCache.release(sb2));
                }
            } else {
                ConcurrentLinkedQueue<LogModel> concurrentLinkedQueue = this.cacheLog.get(uploadLogInfo);
                if (concurrentLinkedQueue != null) {
                    LogModel[] logModelArr = (LogModel[]) concurrentLinkedQueue.toArray(new LogModel[0]);
                    int length = logModelArr.length;
                    int i = 0;
                    while (true) {
                        if (i < length) {
                            logModelPeek = logModelArr[i];
                            if (logModelPeek.retryCount <= 0 || System.currentTimeMillis() - logModelPeek.nextSendTime > 0) {
                                break;
                            }
                            i++;
                        } else if (concurrentLinkedQueue.size() <= 0 || (logModelPeek = concurrentLinkedQueue.peek()) == null) {
                        }
                    }
                    if (C1284350jPy.LIZ()) {
                        C1284320jPv.LIZ(Constants.TAG, "sendMemory");
                    }
                    if (NetworkSender.getInstance(uploadLogInfo).sendLog(logModelPeek.bytes)) {
                        concurrentLinkedQueue.remove(logModelPeek);
                    } else {
                        logModelPeek.retryCount++;
                        logModelPeek.nextSendTime = LogReportController.getInstance().getRetryInterval(logModelPeek.retryCount) + System.currentTimeMillis();
                        z = false;
                    }
                }
            }
        }
        return z;
    }

    private boolean sendFile() throws Throwable {
        int retryCount;
        boolean z = true;
        for (UploadLogInfo uploadLogInfo : UploadLogManager.getUploadType()) {
            File sendFile = DiskFileHelper.getInstance().getSendFile(uploadLogInfo.getName());
            if (sendFile != null && sendFile.exists()) {
                if (QuotaHelper.getInstance(uploadLogInfo.getReportPath()).isInQuotaStatus()) {
                    DiskFileHelper.getInstance().deleteLog(sendFile);
                    if (C1284350jPy.LIZ()) {
                        String str = Constants.TAG;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(uploadLogInfo.getReportPath());
                        sb.append(" in quota status when sendFile,drop data");
                        C1284320jPv.LIZLLL(str, StringBuilderCache.release(sb));
                    }
                } else if (QuotaHelper.getInstance(uploadLogInfo.getReportPath()).isBackoffDuration()) {
                    if (C1284350jPy.LIZ()) {
                        String str2 = Constants.TAG;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(uploadLogInfo.getReportPath());
                        sb2.append(" hit backoff strategy when sendFile,do not send logs");
                        C1284320jPv.LIZLLL(str2, StringBuilderCache.release(sb2));
                    }
                } else {
                    if (NetworkSender.getInstance(uploadLogInfo).sendLog(C444010HMm.LIZJ(sendFile))) {
                        if (C1284350jPy.LIZ()) {
                            C1284320jPv.LIZ(Constants.TAG, "sendFile: success");
                        }
                        DiskFileHelper.getInstance().deleteLog(sendFile);
                    } else {
                        DiskFileHelper.RetryMessage reportMessage = DiskFileHelper.getInstance().getReportMessage(sendFile);
                        if (reportMessage != null) {
                            retryCount = reportMessage.getRetryCount() + 1;
                        } else {
                            retryCount = 0;
                        }
                        long retryInterval = LogReportController.getInstance().getRetryInterval(retryCount) + System.currentTimeMillis();
                        DiskFileHelper.getInstance().updateRetryMessage(sendFile, retryCount, retryInterval);
                        if (C1284350jPy.LIZ()) {
                            String str3 = Constants.TAG;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("sendfile error retry count:");
                            sb3.append(sendFile.getName());
                            sb3.append("  ");
                            sb3.append(retryCount);
                            sb3.append(" nextRetryTime:");
                            sb3.append(retryInterval);
                            C1284320jPv.LIZ(str3, StringBuilderCache.release(sb3));
                        }
                        z = false;
                    }
                }
            }
        }
        return z;
    }

    @Override // com.bytedance.apm6.consumer.slardar.weedout.WeedOutStrategy
    public void doWeedOut(long j) {
        File[] fileArrListFiles = DiskFileHelper.getInstance().listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (DiskFileHelper.getCreateTime(file) <= j) {
                C444010HMm.LIZ(file);
            }
        }
    }

    private void deleteFiles(List<LogFile> list) {
        for (LogFile logFile : list) {
            try {
                if (logFile.getSource() != null) {
                    C444010HMm.LIZ(logFile.getSource());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.apm6.con37.slardar.sen4.LogSender", "delfil3", "java/lang/Exception", ProfileManager.VERSION);
                String str = Constants.TAG;
                String str2 = "delete LogFile's source File failed. logFile=" + logFile.getSource();
                InterfaceC1284330jPw interfaceC1284330jPw = C1284320jPv.LIZ;
                if (interfaceC1284330jPw != null) {
                    interfaceC1284330jPw.w(str, str2);
                }
            }
        }
    }

    public void sendLog(List<LogFile> list, int i) {
        boolean zSaveFile;
        int i2;
        int i3;
        ConcurrentLinkedQueue<LogModel> concurrentLinkedQueue;
        List<JSONObject> listLIZLLL;
        try {
            ArrayList arrayList = new ArrayList();
            for (String str : this.reportPaths) {
                if (QuotaHelper.getInstance(str).isInQuotaStatus()) {
                    arrayList.add(str);
                    if (C1284350jPy.LIZ()) {
                        String str2 = Constants.TAG;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str);
                        sb.append(" is in quotaStatus,drop data");
                        C1284320jPv.LIZLLL(str2, StringBuilderCache.release(sb));
                    }
                }
            }
            Map<UploadLogInfo, byte[]> mapSerialize = UploadLogManager.serialize(list, arrayList, i, true);
            if (mapSerialize == null) {
                deleteFiles(list);
                return;
            }
            List<String> reportList = LogReportController.getInstance().getReportList();
            if (!ListUtils.LIZIZ(reportList)) {
                String str3 = reportList.get(0);
                IZstdDict iZstdDict = (IZstdDict) C1283360jON.LIZ(IZstdDict.class);
                if (iZstdDict != null) {
                    iZstdDict.setDomain(new URL(str3).getHost());
                }
            }
            boolean zIsNetworkAvailable = NetworkUtils.isNetworkAvailable(C1284350jPy.LIZIZ);
            boolean z = false;
            for (UploadLogInfo uploadLogInfo : mapSerialize.keySet()) {
                byte[] bArr = mapSerialize.get(uploadLogInfo);
                if (bArr != null) {
                    if (zIsNetworkAvailable && (uploadLogInfo instanceof UploadLogInfo.DoubleSendLogInfo)) {
                        NetworkSender.getInstance(uploadLogInfo).sendLog(bArr);
                    } else {
                        boolean zIsBackoffDuration = QuotaHelper.getInstance(uploadLogInfo.getReportPath()).isBackoffDuration();
                        if (!zIsBackoffDuration && zIsNetworkAvailable) {
                            if (C1284350jPy.LIZ() && (listLIZLLL = C1284380jQ1.LIZLLL(bArr)) != null) {
                                Iterator it = ((ArrayList) listLIZLLL).iterator();
                                while (it.hasNext()) {
                                    C1284380jQ1.LIZ("DATA_SEND_BEGIN", (JSONObject) it.next());
                                }
                            }
                            zSaveFile = NetworkSender.getInstance(uploadLogInfo).sendLog(bArr);
                            if (C1284350jPy.LIZ()) {
                                if (!zSaveFile) {
                                    Iterator it2 = ((ArrayList) C1284380jQ1.LIZLLL(bArr)).iterator();
                                    while (it2.hasNext()) {
                                        JSONObject jSONObject = (JSONObject) it2.next();
                                        C1284380jQ1.LIZ("DATA_SEND_FAIL", jSONObject);
                                        C1284380jQ1.LIZ("DATA_SEND_END", jSONObject);
                                    }
                                } else {
                                    C1284380jQ1.LIZJ(bArr);
                                }
                            }
                            this.lastSendTime = System.currentTimeMillis();
                            z |= zSaveFile;
                            i2 = 1;
                        } else {
                            zSaveFile = false;
                            i2 = 0;
                        }
                        if (C1284350jPy.LIZ()) {
                            String str4 = Constants.TAG;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("sendDirect:isBackoffDuration ");
                            sb2.append(zIsBackoffDuration);
                            sb2.append(" :sendResult ");
                            sb2.append(zSaveFile);
                            C1284320jPv.LIZ(str4, StringBuilderCache.release(sb2));
                        }
                        if (!zSaveFile) {
                            long retryInterval = LogReportController.getInstance().getRetryInterval(i2);
                            long jCurrentTimeMillis = System.currentTimeMillis() + retryInterval;
                            if (ApmContext.LJIIIIZZ()) {
                                i3 = i2;
                                zSaveFile = DiskFileHelper.getInstance().saveFile(bArr, uploadLogInfo.getName(), i2, jCurrentTimeMillis);
                            } else {
                                i3 = i2;
                            }
                            if (C1284350jPy.LIZ()) {
                                String str5 = Constants.TAG;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("saveFile:Result:");
                                sb3.append(zSaveFile);
                                sb3.append(":isMaiProcess:");
                                sb3.append(ApmContext.LJIIIIZZ());
                                sb3.append(" :");
                                sb3.append(i3);
                                sb3.append(" ");
                                sb3.append(retryInterval);
                                C1284320jPv.LIZ(str5, StringBuilderCache.release(sb3));
                            }
                            if (!zSaveFile) {
                                if (this.cacheLog.containsKey(uploadLogInfo)) {
                                    concurrentLinkedQueue = this.cacheLog.get(uploadLogInfo);
                                } else {
                                    concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
                                    concurrentLinkedQueue.add(new LogModel(bArr, i3, jCurrentTimeMillis));
                                }
                                if (concurrentLinkedQueue.size() > 10) {
                                    concurrentLinkedQueue.poll();
                                }
                            }
                        }
                    }
                }
            }
            if (z) {
                reset();
            }
            deleteFiles(list);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm6.con37.slardar.sen4.LogSender", "senl", "java/lang/Throwable", ProfileManager.VERSION);
            C1284320jPv.LIZJ(Constants.TAG, "sendLog", th);
        }
    }

    public static final class LogModel {
        public byte[] bytes;
        public long nextSendTime;
        public int retryCount;

        public LogModel(byte[] bArr, int i, long j) {
            this.bytes = bArr;
            this.retryCount = i;
            this.nextSendTime = j;
        }
    }
}
