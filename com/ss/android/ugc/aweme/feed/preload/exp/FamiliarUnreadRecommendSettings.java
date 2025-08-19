package com.ss.android.ugc.aweme.feed.preload.exp;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

@ABKey("familiar_feed_unread_recommend_settings")
/* loaded from: classes17.dex */
public final class FamiliarUnreadRecommendSettings {
    public static final UnreadRecommendConfig LIZ;

    public static final class UnreadRecommendConfig implements Serializable {

        @SerializedName("cache_alive_time")
        public int cacheAliveTime;

        @SerializedName("cache_max_count")
        public int cacheUnreadCount;

        public final Object[] LIZ() {
            return new Object[]{Integer.valueOf(this.cacheUnreadCount), Integer.valueOf(this.cacheAliveTime)};
        }

        public final UnreadRecommendConfig copy(int i, int i2) {
            return new UnreadRecommendConfig(i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof UnreadRecommendConfig) {
                return CheckNpe.checkEqual(((UnreadRecommendConfig) obj).LIZ(), LIZ());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(LIZ());
        }

        public String toString() {
            return CheckNpe.toStringFormat("FamiliarUnreadRecommendSettings$UnreadRecommendConfig:%s,%s", LIZ());
        }

        public final int getCacheAliveTime() {
            return this.cacheAliveTime;
        }

        public final int getCacheUnreadCount() {
            return this.cacheUnreadCount;
        }

        public UnreadRecommendConfig() {
            this(6, 360);
        }

        public final void setCacheAliveTime(int i) {
            this.cacheAliveTime = i;
        }

        public final void setCacheUnreadCount(int i) {
            this.cacheUnreadCount = i;
        }

        public UnreadRecommendConfig(int i, int i2) {
            this.cacheUnreadCount = i;
            this.cacheAliveTime = i2;
        }
    }

    static {
        UnreadRecommendConfig unreadRecommendConfig = new UnreadRecommendConfig(6, 360);
        UnreadRecommendConfig unreadRecommendConfig2 = (UnreadRecommendConfig) ABManager.getInstance().getValueSafely(true, "familiar_feed_unread_recommend_settings", 31744, UnreadRecommendConfig.class, unreadRecommendConfig);
        if (unreadRecommendConfig2 != null) {
            unreadRecommendConfig = unreadRecommendConfig2;
        }
        LIZ = unreadRecommendConfig;
    }
}
