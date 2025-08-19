package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("video_cut_activity_entrance_url")
/* loaded from: classes17.dex */
public final class VideoCutActivityEntranceSettings {

    @Group("default")
    public static final Config LIZ = new Config(null, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(471));

    public static final class Config implements Serializable {

        @SerializedName("entrance_url")
        public final String entranceUrl;

        @SerializedName("icon_url")
        public final String iconUrl;

        public final Config copy(String str, String str2) {
            return new Config(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Config)) {
                return false;
            }
            Config config = (Config) obj;
            return Intrinsics.areEqual(this.entranceUrl, config.entranceUrl) && Intrinsics.areEqual(this.iconUrl, config.iconUrl);
        }

        public int hashCode() {
            String str = this.entranceUrl;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.iconUrl;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Config(entranceUrl=");
            sb.append(this.entranceUrl);
            sb.append(", iconUrl=");
            sb.append(this.iconUrl);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getEntranceUrl() {
            return this.entranceUrl;
        }

        public final String getIconUrl() {
            return this.iconUrl;
        }

        public Config() {
            this(null, null);
        }

        public Config(String str, String str2) {
            this.entranceUrl = str;
            this.iconUrl = str2;
        }
    }
}
