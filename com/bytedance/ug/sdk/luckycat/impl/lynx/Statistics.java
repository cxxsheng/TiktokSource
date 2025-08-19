package com.bytedance.ug.sdk.luckycat.impl.lynx;

import X.C1156380g5Z;
import X.C1156840g6J;
import X.C1160410gC4;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class Statistics {
    public JSONObject LIZ;
    public long LJ;
    public final String LJI;
    public final Map<String, Long> LIZIZ = new LinkedHashMap();
    public final Map<String, C1156840g6J> LIZJ = new LinkedHashMap();
    public List<String> LIZLLL = new ArrayList();
    public final AtomicBoolean LJFF = new AtomicBoolean(false);

    public enum Status {
        READY,
        ERROR,
        LOADING
    }

    public enum Action {
        SUCCESS("success"),
        TIMEOUT("timeout"),
        PAGE_FINISHED("page_finished"),
        ERROR("error");

        public final String reason;

        public final String getReason() {
            return this.reason;
        }

        Action(String str) {
            this.reason = str;
        }
    }

    public Statistics(String str) {
        this.LJI = str;
    }

    public final void LIZ(Action action) {
        Status status;
        if (this.LJFF.compareAndSet(false, true)) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("finish_type", action.getReason());
            for (String str : this.LIZLLL) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("need_");
                sb.append(str);
                jSONObject.put(StringBuilderCache.release(sb), 1);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append("_status");
                String strRelease = StringBuilderCache.release(sb2);
                if (this.LIZIZ.containsKey(str)) {
                    status = Status.READY;
                } else if (this.LIZJ.containsKey(str)) {
                    status = Status.ERROR;
                } else {
                    status = Status.LOADING;
                }
                jSONObject.put(strRelease, status.name());
                for (Map.Entry entry : ((LinkedHashMap) this.LIZIZ).entrySet()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append((String) entry.getKey());
                    sb3.append("_time_consuming");
                    jSONObject.put(StringBuilderCache.release(sb3), ((Number) entry.getValue()).longValue());
                }
                for (Map.Entry entry2 : ((LinkedHashMap) this.LIZJ).entrySet()) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append((String) entry2.getKey());
                    sb4.append("_error_code");
                    jSONObject.put(StringBuilderCache.release(sb4), ((C1156840g6J) entry2.getValue()).LIZ);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append((String) entry2.getKey());
                    sb5.append("_error_reason");
                    jSONObject.put(StringBuilderCache.release(sb5), ((C1156840g6J) entry2.getValue()).LIZIZ);
                }
            }
            jSONObject.put("url", this.LJI);
            jSONObject.put("cat_sdk_version_code", 890100);
            jSONObject.put("cat_sdk_version", "8.87.0-rc.5");
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("ug_sdk_luckycat_container_env_prepare: ");
            sb6.append(jSONObject);
            C1160410gC4.LIZJ("LuckyCatLynxFragment", StringBuilderCache.release(sb6));
            C1156380g5Z.onAppLogEvent("ug_sdk_luckycat_container_env_prepare", jSONObject);
            this.LIZ = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(List list, boolean z) {
        this.LJ = System.currentTimeMillis();
        this.LIZLLL = list;
        if (z) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.LIZIZ.put(it.next(), 0L);
            }
            LIZ(Action.SUCCESS);
        }
    }
}
