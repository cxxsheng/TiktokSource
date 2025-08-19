package com.ss.android.ugc.aweme.discover.model.history;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes20.dex */
public final class SearchHistoryResponse implements Serializable {
    public static final Companion Companion = new Companion();

    @SerializedName("code")
    public final Integer code;

    @SerializedName("data")
    public final List<SearchHistoryDTO> data;

    @SerializedName("msg")
    public final String msg;

    public static final class Companion {
    }

    public final Integer getCode() {
        return this.code;
    }

    public final List<SearchHistoryDTO> getData() {
        return this.data;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final boolean success() {
        Integer num = this.code;
        if (num != null && num.intValue() == 0) {
            return true;
        }
        return false;
    }
}
