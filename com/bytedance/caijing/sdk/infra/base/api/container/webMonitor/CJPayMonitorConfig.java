package com.bytedance.caijing.sdk.infra.base.api.container.webMonitor;

import com.bytedance.caijing.sdk.infra.base.api.container.webMonitor.PageConfig;
import com.bytedance.caijing.sdk.infra.base.api.container.webMonitor.TimeConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class CJPayMonitorConfig {
    public static final Companion Companion = new Companion();
    public static final HashMap<String, TimeoutRecords> timeoutPageRecords = new HashMap<>();
    public final ArrayList<PageConfig> pageConfig;
    public final ArrayList<TimeConfig> timeConfig;

    public static final class Companion {
        public final HashMap<String, TimeoutRecords> getTimeoutPageRecords() {
            return CJPayMonitorConfig.timeoutPageRecords;
        }

        public final void load(String str) {
            TimeoutRecords timeoutRecords;
            if (str == null) {
                return;
            }
            if (getTimeoutPageRecords().containsKey(str)) {
                timeoutRecords = getTimeoutPageRecords().get(str);
            } else {
                getTimeoutPageRecords().put(str, new TimeoutRecords(str));
                timeoutRecords = getTimeoutPageRecords().get(str);
            }
            if (timeoutRecords != null) {
                timeoutRecords.load();
            }
        }

        public final CJPayMonitorConfig fromJson(JSONObject jSONObject) {
            if (jSONObject == null) {
                return new CJPayMonitorConfig(new ArrayList(), new ArrayList());
            }
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("timeout_config_list");
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = new JSONArray();
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("page_config_list");
                if (jSONArrayOptJSONArray2 == null) {
                    jSONArrayOptJSONArray2 = new JSONArray();
                }
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    TimeConfig.Companion companion = TimeConfig.Companion;
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject, "optJSONObject(...)");
                    arrayList.add(companion.fromJson(jSONObjectOptJSONObject));
                }
                int length2 = jSONArrayOptJSONArray2.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    PageConfig.Companion companion2 = PageConfig.Companion;
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i2);
                    Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject2, "optJSONObject(...)");
                    arrayList2.add(companion2.fromJson(jSONObjectOptJSONObject2));
                }
                return new CJPayMonitorConfig(arrayList, arrayList2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.api.con.web26.cjp10", "fj", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return new CJPayMonitorConfig(new ArrayList(), new ArrayList());
            }
        }
    }

    public CJPayMonitorConfig() {
        this(new ArrayList(), new ArrayList());
    }

    public final boolean isPageConfigMonitor(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Iterator<PageConfig> it = this.pageConfig.iterator();
        while (it.hasNext()) {
            if (it.next().isMonitor(url)) {
                return true;
            }
        }
        return false;
    }

    public final boolean isTimeoutConfigMonitor(String url) {
        TimeConfig next;
        Intrinsics.checkNotNullParameter(url, "url");
        TimeoutRecords timeoutRecords = timeoutPageRecords.get(url);
        if (timeoutRecords == null) {
            return false;
        }
        Iterator<TimeConfig> it = this.timeConfig.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.getUrl(), url)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        TimeConfig timeConfig = next;
        if (timeConfig == null) {
            return false;
        }
        return timeConfig.isMonitor(timeoutRecords);
    }

    public CJPayMonitorConfig(ArrayList<TimeConfig> timeConfig, ArrayList<PageConfig> pageConfig) {
        Intrinsics.checkNotNullParameter(timeConfig, "timeConfig");
        Intrinsics.checkNotNullParameter(pageConfig, "pageConfig");
        this.timeConfig = timeConfig;
        this.pageConfig = pageConfig;
    }
}
