package com.bytedance.bdp.bdpbase.util;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class PreloadRecordUtil {
    public static final PreloadRecordUtil INSTANCE = new PreloadRecordUtil();
    public static final PreloadRecordUtil$sPreloadRecord$1 LIZ = new PreloadRecordUtil$sPreloadRecord$1();

    public static final class RecordData {
        public final LinkedHashSet<PreloadSources> LIZ;
        public final String appId;
        public String cancelReason;
        public int preloadTimes;
        public int processId;
        public final long timestamp;

        public final String getTriggerSources() {
            String string;
            synchronized (this.LIZ) {
                StringBuilder sb = new StringBuilder();
                Iterator<PreloadSources> it = this.LIZ.iterator();
                while (it.hasNext()) {
                    PreloadSources next = it.next();
                    if (sb.length() > 0) {
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                    sb.append(next.sources);
                }
                string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
            }
            return string;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[appId=");
            sb.append(this.appId);
            sb.append(",timestamp=");
            sb.append(this.timestamp);
            sb.append(",processId=");
            sb.append(this.processId);
            sb.append(",cancelReason=");
            sb.append(this.cancelReason);
            sb.append(",triggerSources:");
            sb.append(getTriggerSources());
            sb.append(']');
            return StringBuilderCache.release(sb);
        }

        public final void addTriggerSources(PreloadSources source) {
            Intrinsics.checkNotNullParameter(source, "source");
            synchronized (this.LIZ) {
                this.LIZ.add(source);
            }
        }

        public RecordData(String appId, long j) {
            Intrinsics.checkNotNullParameter(appId, "appId");
            this.appId = appId;
            this.timestamp = j;
            this.LIZ = new LinkedHashSet<>();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String getTriggerSources(java.lang.String r2) {
        /*
            java.lang.String r0 = "appId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            com.bytedance.bdp.bdpbase.util.PreloadRecordUtil$sPreloadRecord$1 r1 = com.bytedance.bdp.bdpbase.util.PreloadRecordUtil.LIZ
            monitor-enter(r1)
            java.lang.Object r0 = r1.get(r2)     // Catch: java.lang.Throwable -> L1a
            com.bytedance.bdp.bdpbase.util.PreloadRecordUtil$RecordData r0 = (com.bytedance.bdp.bdpbase.util.PreloadRecordUtil.RecordData) r0     // Catch: java.lang.Throwable -> L1a
            if (r0 == 0) goto L16
            java.lang.String r0 = r0.getTriggerSources()     // Catch: java.lang.Throwable -> L1a
            if (r0 != 0) goto L18
        L16:
            java.lang.String r0 = ""
        L18:
            monitor-exit(r1)
            return r0
        L1a:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.bdpbase.util.PreloadRecordUtil.getTriggerSources(java.lang.String):java.lang.String");
    }

    @JvmStatic
    public static final RecordData takePreloadRecord(String appId) {
        RecordData recordData;
        Intrinsics.checkNotNullParameter(appId, "appId");
        PreloadRecordUtil$sPreloadRecord$1 preloadRecordUtil$sPreloadRecord$1 = LIZ;
        synchronized (preloadRecordUtil$sPreloadRecord$1) {
            recordData = (RecordData) preloadRecordUtil$sPreloadRecord$1.remove((Object) appId);
        }
        return recordData;
    }

    @JvmStatic
    public static final void recordPreloadApp(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        PreloadRecordUtil$sPreloadRecord$1 preloadRecordUtil$sPreloadRecord$1 = LIZ;
        synchronized (preloadRecordUtil$sPreloadRecord$1) {
            RecordData recordData = (RecordData) preloadRecordUtil$sPreloadRecord$1.get((Object) appId);
            if (recordData == null) {
                recordData = new RecordData(appId, System.currentTimeMillis());
            }
            recordData.preloadTimes++;
            preloadRecordUtil$sPreloadRecord$1.put(appId, recordData);
        }
    }

    @JvmStatic
    public static final void setCancelReason(String appId, String reason) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        PreloadRecordUtil$sPreloadRecord$1 preloadRecordUtil$sPreloadRecord$1 = LIZ;
        synchronized (preloadRecordUtil$sPreloadRecord$1) {
            RecordData recordData = (RecordData) preloadRecordUtil$sPreloadRecord$1.get((Object) appId);
            if (recordData != null) {
                recordData.cancelReason = reason;
            }
        }
    }

    @JvmStatic
    public static final void setRecordProcessId(String appId, int i) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        PreloadRecordUtil$sPreloadRecord$1 preloadRecordUtil$sPreloadRecord$1 = LIZ;
        synchronized (preloadRecordUtil$sPreloadRecord$1) {
            RecordData recordData = (RecordData) preloadRecordUtil$sPreloadRecord$1.get((Object) appId);
            if (recordData != null) {
                recordData.processId = i;
            }
        }
    }

    @JvmStatic
    public static final void triggerSourcesPreload(String appId, PreloadSources sources) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(sources, "sources");
        PreloadRecordUtil$sPreloadRecord$1 preloadRecordUtil$sPreloadRecord$1 = LIZ;
        synchronized (preloadRecordUtil$sPreloadRecord$1) {
            RecordData recordData = (RecordData) preloadRecordUtil$sPreloadRecord$1.get((Object) appId);
            if (recordData != null) {
                recordData.addTriggerSources(sources);
            }
        }
    }

    public enum PreloadSources {
        MainInit("main_init"),
        MainAsyncInit("main_async_init"),
        MiniXCreate("miniX_create"),
        PkgSuc("pkg_suc"),
        Predefine("predefine");

        public final String sources;

        PreloadSources(String str) {
            this.sources = str;
        }
    }
}
