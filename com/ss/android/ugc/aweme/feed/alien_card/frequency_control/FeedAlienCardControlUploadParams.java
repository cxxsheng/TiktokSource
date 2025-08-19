package com.ss.android.ugc.aweme.feed.alien_card.frequency_control;

import X.C1676760tct;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedAlienCardControlUploadParams {
    public static final C1676760tct LJ = new C1676760tct();
    public static final String LJFF = "FeedAlienCardControlUploadParams";

    @SerializedName("can_show_card_type_list")
    public List<String> LIZ;

    @SerializedName("current_strategy")
    public List<String> LIZIZ;

    @SerializedName("last_card_insert_timestamp")
    public long LIZJ;

    @SerializedName("frequency_control_config")
    public FrequencyControlConfig LIZLLL;

    public static final class FrequencyControlConfig {

        @SerializedName("activity")
        public FrequencyControlConfigItem activity;

        /* renamed from: default, reason: not valid java name */
        @SerializedName("default")
        public FrequencyControlConfigItem f35default;

        @SerializedName("subscribe")
        public FrequencyControlConfigItem subscribe;

        public final FrequencyControlConfig copy(FrequencyControlConfigItem frequencyControlConfigItem, FrequencyControlConfigItem frequencyControlConfigItem2, FrequencyControlConfigItem frequencyControlConfigItem3) {
            return new FrequencyControlConfig(frequencyControlConfigItem, frequencyControlConfigItem2, frequencyControlConfigItem3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FrequencyControlConfig)) {
                return false;
            }
            FrequencyControlConfig frequencyControlConfig = (FrequencyControlConfig) obj;
            return Intrinsics.areEqual(this.subscribe, frequencyControlConfig.subscribe) && Intrinsics.areEqual(this.activity, frequencyControlConfig.activity) && Intrinsics.areEqual(this.f35default, frequencyControlConfig.f35default);
        }

        public int hashCode() {
            FrequencyControlConfigItem frequencyControlConfigItem = this.subscribe;
            int iHashCode = (frequencyControlConfigItem == null ? 0 : frequencyControlConfigItem.hashCode()) * 31;
            FrequencyControlConfigItem frequencyControlConfigItem2 = this.activity;
            int iHashCode2 = (iHashCode + (frequencyControlConfigItem2 == null ? 0 : frequencyControlConfigItem2.hashCode())) * 31;
            FrequencyControlConfigItem frequencyControlConfigItem3 = this.f35default;
            return iHashCode2 + (frequencyControlConfigItem3 != null ? frequencyControlConfigItem3.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FrequencyControlConfig(subscribe=");
            sb.append(this.subscribe);
            sb.append(", activity=");
            sb.append(this.activity);
            sb.append(", default=");
            sb.append(this.f35default);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final FrequencyControlConfigItem getActivity() {
            return this.activity;
        }

        public final FrequencyControlConfigItem getDefault() {
            return this.f35default;
        }

        public final FrequencyControlConfigItem getSubscribe() {
            return this.subscribe;
        }

        public FrequencyControlConfig() {
            this(null, null, null);
        }

        public final void setActivity(FrequencyControlConfigItem frequencyControlConfigItem) {
            this.activity = frequencyControlConfigItem;
        }

        public final void setDefault(FrequencyControlConfigItem frequencyControlConfigItem) {
            this.f35default = frequencyControlConfigItem;
        }

        public final void setSubscribe(FrequencyControlConfigItem frequencyControlConfigItem) {
            this.subscribe = frequencyControlConfigItem;
        }

        public FrequencyControlConfig(FrequencyControlConfigItem frequencyControlConfigItem, FrequencyControlConfigItem frequencyControlConfigItem2, FrequencyControlConfigItem frequencyControlConfigItem3) {
            this.subscribe = frequencyControlConfigItem;
            this.activity = frequencyControlConfigItem2;
            this.f35default = frequencyControlConfigItem3;
        }
    }

    /* loaded from: classes13.dex */
    public static final class FrequencyControlConfigItem {

        @SerializedName("time_hours_limit")
        public final float timeHoursLimit;

        @SerializedName("vv_limit")
        public final int vvLimit;

        private Object[] getObjects() {
            return new Object[]{Integer.valueOf(this.vvLimit), Float.valueOf(this.timeHoursLimit)};
        }

        public final FrequencyControlConfigItem copy(int i, float f) {
            return new FrequencyControlConfigItem(i, f);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof FrequencyControlConfigItem) {
                return CheckNpe.checkEqual(((FrequencyControlConfigItem) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("FeedAlienCardControlUploadParams$FrequencyControlConfigItem:%s,%s", getObjects());
        }

        public final float getTimeHoursLimit() {
            return this.timeHoursLimit;
        }

        public final int getVvLimit() {
            return this.vvLimit;
        }

        public FrequencyControlConfigItem() {
            this(0, 0.0f);
        }

        public FrequencyControlConfigItem(int i, float f) {
            this.vvLimit = i;
            this.timeHoursLimit = f;
        }
    }
}
