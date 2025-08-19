package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes17.dex */
public class UserCacheSetting {

    @SerializedName("enable_ru_cache")
    public Integer enableRuCache;

    @SerializedName("enable_ru_insert")
    public Integer enableRuInsert;

    @SerializedName("ru_cache_intervals")
    public Long ruCacheIntervals;

    public Integer getEnableRuCache() throws NullValueException {
        Integer num = this.enableRuCache;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }

    public Integer getEnableRuInsert() throws NullValueException {
        Integer num = this.enableRuInsert;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }

    public Long getRuCacheIntervals() throws NullValueException {
        Long l = this.ruCacheIntervals;
        if (l != null) {
            return l;
        }
        throw new NullValueException();
    }
}
