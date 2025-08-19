package com.bytedance.android.livesdk.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes52.dex */
public final class LiveLoadMoreOptConfig {

    @SerializedName("delay_second_list")
    public List<Long> LIZ;

    @SerializedName("retryable_codes")
    public List<Integer> LIZIZ;

    public final boolean overMaxLimit(int i) {
        List<Long> list = this.LIZ;
        if (list == null || i >= list.size()) {
            return true;
        }
        return false;
    }

    public final boolean codeIsValid(Integer num) {
        if (num != null) {
            num.intValue();
            List<Integer> listEmptyList = this.LIZIZ;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            return listEmptyList.contains(num);
        }
        return false;
    }

    public final long getDelaySecond(int i) {
        List<Long> list = this.LIZ;
        if (list == null || i >= list.size()) {
            return -1L;
        }
        return list.get(i).longValue();
    }
}
