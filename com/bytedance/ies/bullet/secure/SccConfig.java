package com.bytedance.ies.bullet.secure;

import X.C1524960pg3;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class SccConfig {

    @SerializedName("scc_cs_enable")
    public Boolean LIZ;

    @SerializedName("scc_cs_debug")
    public Boolean LIZIZ;

    @SerializedName("scc_cs_allow_list")
    public List<String> LIZJ;

    @SerializedName("scc_cs_deny_list")
    public List<C1524960pg3> LIZLLL;

    @SerializedName("scc_cs_max_reload_count")
    public Integer LJ;

    @SerializedName("scc_cs_max_wait_time")
    public Integer LJFF;

    @SerializedName("scc_cs_enable_prefetch")
    public Boolean LJI;

    public enum SccLevel {
        SAFE,
        NOTICE,
        DENY
    }

    public static final class Builder {
        public final SccConfig config = new SccConfig();

        public final SccConfig build() {
            return this.config;
        }

        public final Builder allowList(List<String> allowList) {
            Intrinsics.checkNotNullParameter(allowList, "allowList");
            this.config.LIZJ(allowList);
            return this;
        }

        public final Builder debug(boolean z) {
            this.config.LIZLLL(Boolean.valueOf(z));
            return this;
        }

        public final Builder enablePrefetch(boolean z) {
            this.config.LJ(Boolean.valueOf(z));
            return this;
        }

        public final Builder enableScc(boolean z) {
            this.config.LJFF(Boolean.valueOf(z));
            return this;
        }

        public final Builder maxWaitTime(int i) {
            this.config.LJI(Integer.valueOf(i));
            return this;
        }
    }

    public SccConfig() {
        Boolean bool = Boolean.FALSE;
        this.LIZ = bool;
        this.LIZIZ = bool;
        this.LJ = 5;
        this.LJFF = 1000;
        this.LJI = bool;
    }

    public final JsonObject LJII() {
        try {
            JsonElement jsonTree = new Gson().toJsonTree(this);
            if (jsonTree instanceof JsonObject) {
                return (JsonObject) jsonTree;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.sec10.scc1", "toJsonObject$anniex_release", "java/lang/Throwable", ProfileManager.VERSION);
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("parse scc config error, e=");
            sb.append(th.getMessage());
            hybridLogger.e("Bullet_secure", StringBuilderCache.release(sb), null, null);
        }
        return null;
    }

    public final SccConfig LIZ() {
        SccConfig sccConfig = new SccConfig();
        sccConfig.LIZ = this.LIZ;
        sccConfig.LIZIZ = this.LIZIZ;
        ArrayList arrayList = new ArrayList();
        List<String> list = this.LIZJ;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        }
        sccConfig.LIZJ = arrayList;
        ArrayList arrayList2 = new ArrayList();
        List<C1524960pg3> list2 = this.LIZLLL;
        if (list2 != null) {
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(it2.next());
            }
        }
        sccConfig.LIZLLL = arrayList2;
        sccConfig.LJ = this.LJ;
        sccConfig.LJFF = this.LJFF;
        sccConfig.LJI = this.LJI;
        return sccConfig;
    }

    public final void LIZJ(List<String> list) {
        this.LIZJ = list;
    }

    public final void LIZLLL(Boolean bool) {
        this.LIZIZ = bool;
    }

    public final void LJ(Boolean bool) {
        this.LJI = bool;
    }

    public final void LJFF(Boolean bool) {
        this.LIZ = bool;
    }

    public final void LJI(Integer num) {
        this.LJFF = num;
    }

    public final void LIZIZ(SccConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Boolean bool = config.LIZ;
        if (bool != null) {
            this.LIZ = Boolean.valueOf(bool.booleanValue());
        }
        Boolean bool2 = config.LIZIZ;
        if (bool2 != null) {
            this.LIZIZ = Boolean.valueOf(bool2.booleanValue());
        }
        Integer num = config.LJ;
        if (num != null) {
            this.LJ = Integer.valueOf(num.intValue());
        }
        Integer num2 = config.LJFF;
        if (num2 != null) {
            this.LJFF = Integer.valueOf(num2.intValue());
        }
        Boolean bool3 = config.LJI;
        if (bool3 != null) {
            this.LJI = Boolean.valueOf(bool3.booleanValue());
        }
    }
}
