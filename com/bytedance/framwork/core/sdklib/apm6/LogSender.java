package com.bytedance.framwork.core.sdklib.apm6;

import O.O;
import X.C436890Gxw;
import X.C444010HMm;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm6.util.ListUtils;
import com.bytedance.apm6.util.Tools;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdklib.apm6.LogSenderHelper;
import com.bytedance.framwork.core.sdklib.apm6.downgrade.DowngradeController;
import com.bytedance.framwork.core.sdklib.apm6.header.HeaderManager;
import com.bytedance.framwork.core.sdklib.apm6.safety.Logger;
import com.bytedance.framwork.core.sdklib.thread.AsyncEventManager;
import com.bytedance.framwork.core.sdklib.thread.IMonitorTimeTask;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.QuotaHelper;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class LogSender implements IMonitorTimeTask {
    public static AtomicInteger seqNum = new AtomicInteger(0);
    public AtomicLong directSendTime;
    public long lastSendTime;
    public ConcurrentLinkedQueue<LogModel> queue;

    public static class InnerHolder {
        public static final LogSender instance = new LogSender();
    }

    public static LogSender getInstance() {
        return InnerHolder.instance;
    }

    public void init() {
        AsyncEventManager.getInstance().addTimeTask(this);
    }

    public LogSender() {
        this.directSendTime = new AtomicLong(0L);
        this.queue = new ConcurrentLinkedQueue<>();
    }

    private void send() throws Throwable {
        File sendFile = LogSenderHelper.getInstance().getSendFile();
        if (this.queue.isEmpty() && (sendFile == null || !sendFile.exists())) {
            return;
        }
        if (QuotaHelper.getInstance("/monitor/collect/batch/").isInQuotaStatus()) {
            if (SDKContext.isDebugMode()) {
                Logger.i("APM-SDK", "in quota status,drop data");
            }
            this.queue.clear();
            LogSenderHelper.getInstance().deleteLog(sendFile);
            return;
        }
        if (C436890Gxw.LIZIZ(SDKContext.getContext())) {
            if (!QuotaHelper.getInstance("/monitor/collect/batch/").isBackoffDuration()) {
                if (SDKContext.isDebugMode()) {
                    Logger.d("APM-SDK", "trigger send.");
                }
                sendMemory();
                if (SDKContext.isReportEnableInCurProcess()) {
                    sendFile(sendFile);
                    return;
                }
                return;
            }
            if (!SDKContext.isDebugMode()) {
                return;
            }
            Logger.i("APM-SDK", "hit backoff,do not send logs");
        }
    }

    private void sendMemory() {
        LogModel logModelPeek;
        if (this.queue.isEmpty()) {
            return;
        }
        Object[] array = this.queue.toArray();
        int length = array.length;
        int i = 0;
        while (true) {
            if (i < length) {
                logModelPeek = (LogModel) array[i];
                if (logModelPeek.retryCount > LogReportController.getInstance().getMaxRetryCount()) {
                    this.queue.remove(logModelPeek);
                } else if (logModelPeek.retryCount <= 0 || System.currentTimeMillis() - logModelPeek.nextSendTime > 0) {
                    break;
                }
                i++;
            } else if (this.queue.size() <= 0 || (logModelPeek = this.queue.peek()) == null) {
                return;
            }
        }
        if (SDKContext.isDebugMode()) {
            Logger.d("APM-SDK", "sendMemory");
        }
        if (NetworkHelper.getInstance().sendLog(logModelPeek.bytes)) {
            this.queue.remove(logModelPeek);
        } else {
            logModelPeek.retryCount++;
            logModelPeek.nextSendTime = LogReportController.getInstance().getRetryInterval(logModelPeek.retryCount) + System.currentTimeMillis();
        }
    }

    private void addDebugMessage(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("_debug_self");
        if (jSONObjectOptJSONObject == null) {
            try {
                jSONObjectOptJSONObject = new JSONObject();
                jSONObject.put("_debug_self", jSONObjectOptJSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.framwork.co.sdklib.apm6.LogSender", "addDebugMessage", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        jSONObjectOptJSONObject.put("debug_sender_number", seqNum.getAndIncrement());
    }

    @Override // com.bytedance.framwork.core.sdklib.thread.IMonitorTimeTask
    public void onTimeEvent(long j) {
        if (j - this.lastSendTime >= 90000) {
            try {
                send();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.framwork.co.sdklib.apm6.LogSender", "onTimeEvent", "java/lang/Throwable", ProfileManager.VERSION);
                Logger.e("APM-SDK", "onTimeEvent", th);
            }
            this.lastSendTime = System.currentTimeMillis();
        }
    }

    private void deleteFiles(List<LogFile> list) {
        for (LogFile logFile : list) {
            try {
                if (logFile.getSource() != null) {
                    C444010HMm.LIZ(logFile.getSource());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.framwork.co.sdklib.apm6.LogSender", "delfil3", "java/lang/Exception", ProfileManager.VERSION);
                Logger.w("APM-SDK", "delete LogFile's source File failed. logFile=" + logFile.getSource());
            }
        }
    }

    private Map<String, List<LogItem>> mergeLogItems(List<LogFile> list) {
        HashMap map = new HashMap();
        Iterator<LogFile> it = list.iterator();
        while (it.hasNext()) {
            for (LogItem logItem : it.next().getLogList()) {
                long headerId = logItem.getHeaderId();
                long aid = logItem.getAid();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(headerId);
                sb.append("_");
                sb.append(aid);
                String strRelease = StringBuilderCache.release(sb);
                List arrayList = (List) map.get(strRelease);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    map.put(strRelease, arrayList);
                }
                arrayList.add(logItem);
            }
        }
        return map;
    }

    private void sendFile(File file) throws Throwable {
        int retryCount;
        if (file != null && file.exists()) {
            if (NetworkHelper.getInstance().sendLog(C444010HMm.LIZJ(file))) {
                if (SDKContext.isDebugMode()) {
                    Logger.d("APM-SDK", "sendFile: success");
                }
                LogSenderHelper.getInstance().deleteLog(file);
                return;
            }
            LogSenderHelper.RetryMessage reportMessage = LogSenderHelper.getInstance().getReportMessage(file);
            if (reportMessage != null) {
                retryCount = reportMessage.getRetryCount() + 1;
            } else {
                retryCount = 0;
            }
            long retryInterval = LogReportController.getInstance().getRetryInterval(retryCount) + System.currentTimeMillis();
            LogSenderHelper.getInstance().updateRetryMessage(file, retryCount, retryInterval);
            if (!SDKContext.isDebugMode()) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendfile error retry count:");
            sb.append(file.getName());
            sb.append("  ");
            sb.append(retryCount);
            sb.append(" nextRetryTime:");
            sb.append(retryInterval);
            Logger.d("APM-SDK", StringBuilderCache.release(sb));
        }
    }

    private void debugPrint(Map<String, List<LogItem>> map) {
        if (SDKContext.isDebugMode()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendLog: input sendList merged into ");
            sb.append(map.size());
            sb.append(" group(s)");
            Logger.d("APM-SDK", StringBuilderCache.release(sb));
            Iterator<Map.Entry<String, List<LogItem>>> it = map.entrySet().iterator();
            int i = 0;
            while (it.hasNext()) {
                List<LogItem> value = it.next().getValue();
                if (value != null) {
                    Logger.d("APM-SDK", "----------------");
                    JSONObject header = HeaderManager.getInstance().getHeader(value.get(0).getAid(), value.get(0).getHeaderId());
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("group ");
                    int i2 = i + 1;
                    sb2.append(i);
                    sb2.append(" aid ");
                    sb2.append(value.get(0).getAid());
                    sb2.append(" headerId ");
                    sb2.append(value.get(0).getHeaderId());
                    sb2.append(" header:");
                    sb2.append(header);
                    Logger.d("APM-SDK", StringBuilderCache.release(sb2));
                    for (int i3 = 0; i3 < value.size(); i3++) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("  log[");
                        sb3.append(i3);
                        sb3.append("]=");
                        sb3.append(value.get(i3).toString());
                        Logger.d("APM-SDK", StringBuilderCache.release(sb3));
                    }
                    Logger.d("APM-SDK", "----------------");
                    i = i2;
                }
            }
        }
    }

    public void sendLog(List<LogFile> list) {
        try {
            if (QuotaHelper.getInstance("/monitor/collect/batch/").isInQuotaStatus()) {
                if (SDKContext.isDebugMode()) {
                    Logger.e("APM-SDK", "is in quota status");
                }
                deleteFiles(list);
                return;
            }
            int i = 1;
            byte[] bArrSerialize = serialize(list, true);
            if (bArrSerialize == null) {
                deleteFiles(list);
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean zSendLog = false;
            if (jCurrentTimeMillis - this.directSendTime.get() >= 5000) {
                this.directSendTime.set(jCurrentTimeMillis);
                boolean zIsBackoffDuration = QuotaHelper.getInstance("/monitor/collect/batch/").isBackoffDuration();
                if (!zIsBackoffDuration && C436890Gxw.LIZIZ(SDKContext.getContext())) {
                    zSendLog = NetworkHelper.getInstance().sendLog(bArrSerialize);
                } else {
                    i = 0;
                }
                if (SDKContext.isDebugMode()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sendDirect:isBackoffDuration ");
                    sb.append(zIsBackoffDuration);
                    sb.append(" :sendResult ");
                    sb.append(zSendLog);
                    Logger.d("APM-SDK", StringBuilderCache.release(sb));
                }
                if (!zSendLog) {
                }
                deleteFiles(list);
            }
            i = 0;
            long retryInterval = LogReportController.getInstance().getRetryInterval(i);
            long jCurrentTimeMillis2 = System.currentTimeMillis() + retryInterval;
            boolean zSaveFile = LogSenderHelper.getInstance().saveFile(bArrSerialize, i, jCurrentTimeMillis2);
            if (SDKContext.isDebugMode()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("saveFile:Result:");
                sb2.append(zSaveFile);
                sb2.append(" ");
                sb2.append(i);
                sb2.append(" ");
                sb2.append(retryInterval);
                Logger.d("APM-SDK", StringBuilderCache.release(sb2));
            }
            if (!zSaveFile) {
                this.queue.add(new LogModel(bArrSerialize, i, jCurrentTimeMillis2));
                if (this.queue.size() > 10) {
                    this.queue.poll();
                }
            }
            deleteFiles(list);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.framwork.co.sdklib.apm6.LogSender", "senl", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.e("APM-SDK", "sendLog", th);
        }
    }

    private byte[] serialize(List<LogFile> list, boolean z) {
        try {
            Map<String, List<LogItem>> mapMergeLogItems = mergeLogItems(list);
            debugPrint(mapMergeLogItems);
            Object json = toJSON(mapMergeLogItems, z);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("list", json);
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry<String, SDKMonitor> entry : SDKMonitorUtils.sAidToMonitorCommon.entrySet()) {
                String key = entry.getKey();
                JSONObject jSONObjectRetrieveSettingsParams = entry.getValue().retrieveSettingsParams();
                if (!TextUtils.isEmpty(jSONObjectRetrieveSettingsParams.optString("aid")) && !TextUtils.isEmpty(jSONObjectRetrieveSettingsParams.optString("os"))) {
                    jSONObject2.put(key, jSONObjectRetrieveSettingsParams);
                }
            }
            jSONObject.put("settings_params", jSONObject2);
            if (SDKContext.isDebugMode()) {
                new StringBuilder();
                Logger.w("APM-SDK", O.C("request : ", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
            }
            return Tools.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.framwork.co.sdklib.apm6.LogSender", "ser6", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.e("APM-SDK", "LogSender serialize failed.", th);
            return null;
        }
    }

    private JSONArray toJSON(Map<String, List<LogItem>> map, boolean z) throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONArray jSONArray = new JSONArray();
        for (Map.Entry<String, List<LogItem>> entry : map.entrySet()) {
            String key = entry.getKey();
            List<LogItem> value = entry.getValue();
            if (!ListUtils.LIZIZ(value)) {
                JSONArray jSONArray2 = new JSONArray();
                for (int i = 0; i < value.size(); i++) {
                    LogItem logItem = value.get(i);
                    try {
                        jSONObject2 = new JSONObject(new String(logItem.getData()));
                    } catch (Exception e) {
                        e = e;
                    }
                    try {
                        if (!DowngradeController.getInstance().uploadEnabled(jSONObject2, (int) logItem.getAid())) {
                            if (SDKContext.isDebugMode()) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("failed to report: event is downgraded: ");
                                sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                                Logger.d("APM-SDK", StringBuilderCache.release(sb));
                            }
                        } else {
                            if (z) {
                                addDebugMessage(jSONObject2);
                            }
                            jSONArray2.put(jSONObject2);
                        }
                    } catch (Exception e2) {
                        e = e2;
                        CatcherTrace.reportThrowable(e, "c.b.framwork.co.sdklib.apm6.LogSender", "tjson", "java/lang/Exception", ProfileManager.VERSION);
                        Logger.e("APM-SDK", "toJSON", e);
                    }
                }
                JSONObject header = HeaderManager.getInstance().getHeader(value.get(0).getAid(), value.get(0).getHeaderId());
                if (header == null) {
                    if (SDKContext.isDebugMode()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("HeaderInfo null for key ");
                        sb2.append(key);
                        Logger.w("APM-SDK", StringBuilderCache.release(sb2));
                    }
                } else {
                    try {
                        jSONObject = new JSONObject();
                        jSONObject.put("data", jSONArray2);
                        jSONObject.put("header", header);
                    } catch (Exception e3) {
                        e = e3;
                    }
                    try {
                        jSONArray.put(jSONObject);
                    } catch (Exception e4) {
                        e = e4;
                        CatcherTrace.reportThrowable(e, "c.b.framwork.co.sdklib.apm6.LogSender", "tjson", "java/lang/Exception", ProfileManager.VERSION);
                        Logger.e("APM-SDK", "toJSON", e);
                    }
                }
            }
        }
        return jSONArray;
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
