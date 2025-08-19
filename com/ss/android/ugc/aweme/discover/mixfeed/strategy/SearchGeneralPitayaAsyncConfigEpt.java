package com.ss.android.ugc.aweme.discover.mixfeed.strategy;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("search_general_pitaya_async_config")
/* loaded from: classes15.dex */
public final class SearchGeneralPitayaAsyncConfigEpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(263));
    public static final Config LIZIZ = (Config) ABManager.getInstance().getValueSafely(true, "search_general_pitaya_async_config", 31744, Config.class, null);

    public static final class Config implements Serializable {

        @SerializedName("search_general_pitaya_async_feature")
        public Integer asyncFeature;

        @SerializedName("search_general_pitaya_async_task")
        public Integer asyncTask;

        @SerializedName("search_general_pitaya_expired_duration")
        public Long expiredDuration;

        @SerializedName("search_general_pitaya_update_duration")
        public Long updateDuration;

        public final Integer getAsyncFeature() {
            return this.asyncFeature;
        }

        public final Integer getAsyncTask() {
            return this.asyncTask;
        }

        public final Long getExpiredDuration() {
            return this.expiredDuration;
        }

        public final Long getUpdateDuration() {
            return this.updateDuration;
        }

        public final void setAsyncFeature(Integer num) {
            this.asyncFeature = num;
        }

        public final void setAsyncTask(Integer num) {
            this.asyncTask = num;
        }

        public final void setExpiredDuration(Long l) {
            this.expiredDuration = l;
        }

        public final void setUpdateDuration(Long l) {
            this.updateDuration = l;
        }
    }
}
