package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data;

import X.C404380Fmb;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiLaunchRecordInfo {
    public String enter_from;
    public String enter_method;
    public boolean has_search_keyword;
    public transient boolean send;
    public long ts_end;
    public long ts_init_page;
    public long ts_insert_default_card;
    public long ts_start;
    public boolean use_local_history;

    public final AiLaunchRecordInfo copy(long j, long j2, long j3, long j4, String str, String str2, boolean z, boolean z2, boolean z3) {
        return new AiLaunchRecordInfo(j, j2, j3, j4, str, str2, z, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AiLaunchRecordInfo)) {
            return false;
        }
        AiLaunchRecordInfo aiLaunchRecordInfo = (AiLaunchRecordInfo) obj;
        return this.ts_start == aiLaunchRecordInfo.ts_start && this.ts_init_page == aiLaunchRecordInfo.ts_init_page && this.ts_insert_default_card == aiLaunchRecordInfo.ts_insert_default_card && this.ts_end == aiLaunchRecordInfo.ts_end && Intrinsics.areEqual(this.enter_from, aiLaunchRecordInfo.enter_from) && Intrinsics.areEqual(this.enter_method, aiLaunchRecordInfo.enter_method) && this.has_search_keyword == aiLaunchRecordInfo.has_search_keyword && this.use_local_history == aiLaunchRecordInfo.use_local_history && this.send == aiLaunchRecordInfo.send;
    }

    public int hashCode() {
        long j = this.ts_start;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.ts_init_page;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.ts_insert_default_card;
        long j4 = this.ts_end;
        int i3 = (((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + ((int) ((j4 >>> 32) ^ j4))) * 31;
        String str = this.enter_from;
        int iHashCode = (i3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.enter_method;
        return ((((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.has_search_keyword ? 1231 : 1237)) * 31) + (this.use_local_history ? 1231 : 1237)) * 31) + (this.send ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiLaunchRecordInfo(ts_start=");
        sb.append(this.ts_start);
        sb.append(", ts_init_page=");
        sb.append(this.ts_init_page);
        sb.append(", ts_insert_default_card=");
        sb.append(this.ts_insert_default_card);
        sb.append(", ts_end=");
        sb.append(this.ts_end);
        sb.append(", enter_from=");
        sb.append(this.enter_from);
        sb.append(", enter_method=");
        sb.append(this.enter_method);
        sb.append(", has_search_keyword=");
        sb.append(this.has_search_keyword);
        sb.append(", use_local_history=");
        sb.append(this.use_local_history);
        sb.append(", send=");
        sb.append(this.send);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEnter_from() {
        return this.enter_from;
    }

    public final String getEnter_method() {
        return this.enter_method;
    }

    public final boolean getHas_search_keyword() {
        return this.has_search_keyword;
    }

    public final boolean getSend() {
        return this.send;
    }

    public final long getTs_end() {
        return this.ts_end;
    }

    public final long getTs_init_page() {
        return this.ts_init_page;
    }

    public final long getTs_insert_default_card() {
        return this.ts_insert_default_card;
    }

    public final long getTs_start() {
        return this.ts_start;
    }

    public final boolean getUse_local_history() {
        return this.use_local_history;
    }

    public AiLaunchRecordInfo() {
        this(0L, 0L, 0L, 0L, null, null, false, false, false);
    }

    public final void send() {
        Object objCreateFailure;
        Set<Map.Entry> setEntrySet;
        if (this.send) {
            return;
        }
        this.send = true;
        try {
            objCreateFailure = C404380Fmb.LIZIZ(this);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.dat.AiLaunchRecordInfo", "sen", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Map map = (Map) objCreateFailure;
        HashMap map2 = new HashMap();
        if (map != null && (setEntrySet = map.entrySet()) != null) {
            for (Map.Entry entry : setEntrySet) {
                if (entry.getValue() != null) {
                    map2.put(entry.getKey(), String.valueOf(entry.getValue()));
                }
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_ai_chat_launch_monitor", map2, "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiLaunchRecordInfo", "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiLaunchRecordInfo", "send", "()V", "0");
    }

    public final void setEnter_from(String str) {
        this.enter_from = str;
    }

    public final void setEnter_method(String str) {
        this.enter_method = str;
    }

    public final void setHas_search_keyword(boolean z) {
        this.has_search_keyword = z;
    }

    public final void setSend(boolean z) {
        this.send = z;
    }

    public final void setTs_end(long j) {
        this.ts_end = j;
    }

    public final void setTs_init_page(long j) {
        this.ts_init_page = j;
    }

    public final void setTs_insert_default_card(long j) {
        this.ts_insert_default_card = j;
    }

    public final void setTs_start(long j) {
        this.ts_start = j;
    }

    public final void setUse_local_history(boolean z) {
        this.use_local_history = z;
    }

    public AiLaunchRecordInfo(long j, long j2, long j3, long j4, String str, String str2, boolean z, boolean z2, boolean z3) {
        this.ts_start = j;
        this.ts_init_page = j2;
        this.ts_insert_default_card = j3;
        this.ts_end = j4;
        this.enter_from = str;
        this.enter_method = str2;
        this.has_search_keyword = z;
        this.use_local_history = z2;
        this.send = z3;
    }
}
