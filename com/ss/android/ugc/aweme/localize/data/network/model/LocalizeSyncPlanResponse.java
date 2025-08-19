package com.ss.android.ugc.aweme.localize.data.network.model;

import X.C376470Eig;
import X.C376490Eii;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;

/* loaded from: classes54.dex */
public final class LocalizeSyncPlanResponse extends C376490Eii {

    @SerializedName("table_names")
    public List<String> a;

    @SerializedName("table_metas")
    public Map<String, String> b;

    @SerializedName("report_tasks")
    public List<C376470Eig> c;

    @SerializedName("full_sync_table_names")
    public List<String> d;

    public final List<String> LIZ() {
        return this.d;
    }

    public final List<C376470Eig> LIZIZ() {
        return this.c;
    }

    public final Map<String, String> LIZJ() {
        return this.b;
    }

    public final List<String> LIZLLL() {
        return this.a;
    }

    public final String toString() {
        String strJoinToString$default;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{table_names:");
        List<String> list = this.a;
        String strJoinToString$default2 = null;
        if (list != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, AFLambdaS360S0000000_8.get$arr$(254), 31, null);
        } else {
            strJoinToString$default = null;
        }
        sb.append(strJoinToString$default);
        sb.append(", report_tasks:");
        List<C376470Eig> list2 = this.c;
        if (list2 != null) {
            strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(list2, null, null, null, 0, null, AFLambdaS360S0000000_8.get$arr$(255), 31, null);
        }
        sb.append(strJoinToString$default2);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LJ(List<C376470Eig> list) {
        this.c = list;
    }

    public final void LJFF(Map<String, String> map) {
        this.b = map;
    }

    public final void LJI(List<String> list) {
        this.a = list;
    }
}
