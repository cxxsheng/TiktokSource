package com.ss.android.ugc.aweme.storage.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes33.dex */
public final class LocalBasicUserFetchResponse extends BaseResponse {

    @SerializedName("max_time")
    public long a;

    @SerializedName("last_full_time")
    public long b;

    @SerializedName("is_full")
    public boolean c;

    @SerializedName("last_cursor")
    public long d;

    @SerializedName("has_more")
    public int e;

    @SerializedName("users")
    public List<LocalUserBasicStruct> f;

    public final long LJJLIIIJLJLI() {
        return this.d;
    }

    public final long LJJLIIIJLLLLLLLZ() {
        return this.b;
    }

    public final boolean LJJLIIJ() {
        return this.c;
    }

    public final int getHasMore() {
        return this.e;
    }

    public final long getMaxTime() {
        return this.a;
    }

    public final List<LocalUserBasicStruct> getUserList() {
        return this.f;
    }
}
