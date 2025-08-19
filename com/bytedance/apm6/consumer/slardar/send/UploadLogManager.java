package com.bytedance.apm6.consumer.slardar.send;

import X.C1284320jPv;
import X.C1284350jPy;
import com.bytedance.apm6.consumer.slardar.Constants;
import com.bytedance.apm6.consumer.slardar.header.HeaderInfo;
import com.bytedance.apm6.consumer.slardar.header.HeaderManager;
import com.bytedance.apm6.consumer.slardar.persistent.LogItem;
import com.bytedance.apm6.consumer.slardar.send.UploadLogInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class UploadLogManager {
    public static final UploadLogInfo.DoubleSendLogInfo doubleSendLogInfo;
    public static final UploadLogInfo.ExceptionLogInfo exceptionLogInfo;
    public static final UploadLogInfo.MonitorLogInfo monitorLogInfo;
    public static final UploadLogInfo.TraceLogInfo traceLogInfo;
    public static final List<UploadLogInfo> uploadTypes;
    public static AtomicInteger seqNum = new AtomicInteger(0);
    public static final List<String> uploadTypeListInTraceType = Arrays.asList("tracing");

    public static List<UploadLogInfo> getUploadType() {
        return uploadTypes;
    }

    static {
        UploadLogInfo.ExceptionLogInfo exceptionLogInfo2 = new UploadLogInfo.ExceptionLogInfo();
        exceptionLogInfo = exceptionLogInfo2;
        UploadLogInfo.TraceLogInfo traceLogInfo2 = new UploadLogInfo.TraceLogInfo();
        traceLogInfo = traceLogInfo2;
        UploadLogInfo.MonitorLogInfo monitorLogInfo2 = new UploadLogInfo.MonitorLogInfo();
        monitorLogInfo = monitorLogInfo2;
        UploadLogInfo.DoubleSendLogInfo doubleSendLogInfo2 = new UploadLogInfo.DoubleSendLogInfo();
        doubleSendLogInfo = doubleSendLogInfo2;
        ArrayList arrayList = new ArrayList();
        uploadTypes = arrayList;
        arrayList.add(exceptionLogInfo2);
        arrayList.add(traceLogInfo2);
        arrayList.add(monitorLogInfo2);
        arrayList.add(doubleSendLogInfo2);
    }

    public static UploadLogInfo getUploadLogInfo(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("log_type");
        if (Constants.EXCEPTION_TYPE.contains(strOptString)) {
            return exceptionLogInfo;
        }
        if (uploadTypeListInTraceType.contains(strOptString)) {
            return traceLogInfo;
        }
        if (jSONObject.optBoolean("api_double_send")) {
            return doubleSendLogInfo;
        }
        return monitorLogInfo;
    }

    public static void debugPrint(Map<Long, List<LogItem>> map) {
        if (C1284350jPy.LIZ()) {
            String str = Constants.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendLog: input sendList merged into ");
            sb.append(map.size());
            sb.append(" group(s)");
            C1284320jPv.LIZ(str, StringBuilderCache.release(sb));
            int i = 0;
            for (Map.Entry<Long, List<LogItem>> entry : map.entrySet()) {
                Long key = entry.getKey();
                List<LogItem> value = entry.getValue();
                C1284320jPv.LIZ(Constants.TAG, "----------------");
                HeaderInfo headerInfo = HeaderManager.getInstance().getHeaderInfo(String.valueOf(key));
                String str2 = Constants.TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("group ");
                int i2 = i + 1;
                sb2.append(i);
                sb2.append(" header:");
                sb2.append(headerInfo);
                C1284320jPv.LIZ(str2, StringBuilderCache.release(sb2));
                for (int i3 = 0; i3 < value.size(); i3++) {
                    String str3 = Constants.TAG;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("  log[");
                    sb3.append(i3);
                    sb3.append("]=");
                    sb3.append(value.get(i3).toString());
                    C1284320jPv.LIZ(str3, StringBuilderCache.release(sb3));
                }
                C1284320jPv.LIZ(Constants.TAG, "----------------");
                i = i2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0173 A[Catch: all -> 0x01e7, TryCatch #4 {all -> 0x01e7, blocks: (B:67:0x01a5, B:51:0x0154, B:53:0x015c, B:50:0x014d, B:54:0x016b, B:56:0x0173, B:57:0x017b, B:59:0x0183, B:60:0x018d, B:66:0x019e, B:69:0x01ac, B:70:0x01b9, B:72:0x01bf, B:75:0x01d9), top: B:92:0x015c }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0183 A[Catch: all -> 0x01e7, TryCatch #4 {all -> 0x01e7, blocks: (B:67:0x01a5, B:51:0x0154, B:53:0x015c, B:50:0x014d, B:54:0x016b, B:56:0x0173, B:57:0x017b, B:59:0x0183, B:60:0x018d, B:66:0x019e, B:69:0x01ac, B:70:0x01b9, B:72:0x01bf, B:75:0x01d9), top: B:92:0x015c }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x015c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map<com.bytedance.apm6.consumer.slardar.send.UploadLogInfo, byte[]> serialize(java.util.List<com.bytedance.apm6.consumer.slardar.persistent.LogFile> r29, java.util.List<java.lang.String> r30, int r31, boolean r32) {
        /*
            Method dump skipped, instructions count: 508
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.apm6.consumer.slardar.send.UploadLogManager.serialize(java.util.List, java.util.List, int, boolean):java.util.Map");
    }
}
