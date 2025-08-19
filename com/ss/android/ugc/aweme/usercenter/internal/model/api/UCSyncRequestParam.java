package com.ss.android.ugc.aweme.usercenter.internal.model.api;

import X.C379020Emn;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class UCSyncRequestParam extends BaseRequestParam {
    public static final C379020Emn Companion = new Object() { // from class: X.0Emn
    };

    @SerializedName("friend_rebrand_enable")
    public final boolean mateEnable;

    @SerializedName("paging_param")
    public String pagingParam;

    @SerializedName("request_source")
    public final int requestSource;

    @SerializedName("table_meta")
    public final String tableMeta;

    @SerializedName("table_name")
    public final String tableName;

    public final boolean getMateEnable() {
        return this.mateEnable;
    }

    public final String getPagingParam() {
        return this.pagingParam;
    }

    public final int getRequestSource() {
        return this.requestSource;
    }

    public final String getTableMeta() {
        return this.tableMeta;
    }

    public final String getTableName() {
        return this.tableName;
    }

    public final void setPagingParam(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pagingParam = str;
    }

    public UCSyncRequestParam(int i, String str, String str2, String str3, boolean z) {
        this.requestSource = i;
        this.tableName = str;
        this.tableMeta = str2;
        this.pagingParam = str3;
        this.mateEnable = z;
    }
}
