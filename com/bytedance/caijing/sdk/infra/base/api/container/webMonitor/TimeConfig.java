package com.bytedance.caijing.sdk.infra.base.api.container.webMonitor;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class TimeConfig {
    public static final Companion Companion = new Companion();
    public int loadTimes;
    public long timeout;
    public String url;

    public final int getLoadTimes() {
        return this.loadTimes;
    }

    public final long getTimeout() {
        return this.timeout;
    }

    public final String getUrl() {
        return this.url;
    }

    public TimeConfig() {
        this(0L, "", 10);
    }

    public final void setLoadTimes(int i) {
        this.loadTimes = i;
    }

    public final void setTimeout(long j) {
        this.timeout = j;
    }

    public final void setUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.url = str;
    }

    public static final class Companion {
        public final TimeConfig fromJson(JSONObject jsonObject) {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            try {
                long jOptLong = jsonObject.optLong("timeout", 0L);
                String strOptString = jsonObject.optString("url", "");
                int iOptInt = jsonObject.optInt("load_times", 0);
                Intrinsics.checkNotNull(strOptString);
                return new TimeConfig(jOptLong, strOptString, iOptInt);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.api.con.web26.tim30", "fj", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return new TimeConfig(0L, "", 10);
            }
        }
    }

    public final boolean isMonitor(TimeoutRecords records) {
        int size;
        Intrinsics.checkNotNullParameter(records, "records");
        if (records.getLoadTime() < this.loadTimes) {
            return false;
        }
        List<Long> loadTimestampList = records.getLoadTimestampList();
        if (loadTimestampList.size() >= this.loadTimes && (size = loadTimestampList.size() - this.loadTimes) >= 0 && (!loadTimestampList.isEmpty()) && loadTimestampList.size() > size) {
            long jLongValue = ((Number) CollectionsKt___CollectionsKt.last((List) loadTimestampList)).longValue() - loadTimestampList.get(size).longValue();
            if (jLongValue <= 0 || jLongValue >= this.timeout) {
                return false;
            }
            return true;
        }
        return false;
    }

    public TimeConfig(long j, String url, int i) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.timeout = j;
        this.url = url;
        this.loadTimes = i;
    }
}
