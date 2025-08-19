package com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class TeenSubscribeNew extends BaseResponse {

    @SerializedName("count")
    public final int count;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.count)};
    }

    public final TeenSubscribeNew copy(int i) {
        return new TeenSubscribeNew(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TeenSubscribeNew) {
            return CheckNpe.checkEqual(((TeenSubscribeNew) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        return CheckNpe.toStringFormat("TeenSubscribeNew:%s", getObjects());
    }

    public final int getCount() {
        return this.count;
    }

    public TeenSubscribeNew() {
        this(0);
    }

    public TeenSubscribeNew(int i) {
        this.count = i;
    }
}
