package com.bytedance.bdp.appbase.service.protocol.file.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class StatFileEntity$Result extends BaseResult {
    public JSONObject LIZIZ;
    public JSONArray LIZJ;
    public boolean LIZLLL;

    public final JSONObject getStat() {
        return this.LIZIZ;
    }

    public final JSONArray getStats() {
        return this.LIZJ;
    }

    public final boolean isSingleStat() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.file.entity.BaseResult
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StatFileEntity.Result(type=");
        sb.append(this.type);
        sb.append(", stat=");
        sb.append(this.LIZIZ);
        sb.append(", stats=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setSingleStat(boolean z) {
        this.LIZLLL = z;
    }

    public final void setStat(JSONObject jSONObject) {
        this.LIZIZ = jSONObject;
    }

    public final void setStats(JSONArray jSONArray) {
        this.LIZJ = jSONArray;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatFileEntity$Result(ResultType type) {
        super(type);
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZLLL = true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StatFileEntity$Result(ResultType type, JSONObject stat) {
        this(type);
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(stat, "stat");
        this.LIZIZ = stat;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StatFileEntity$Result(ResultType type, JSONArray stats, boolean z) {
        this(type);
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(stats, "stats");
        this.LIZJ = stats;
        this.LIZLLL = z;
    }
}
