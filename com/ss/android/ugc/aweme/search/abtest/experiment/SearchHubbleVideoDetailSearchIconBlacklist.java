package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("search_hubble_video_detail_search_icon_config")
/* loaded from: classes53.dex */
public final class SearchHubbleVideoDetailSearchIconBlacklist {

    @Group(isDefault = true, value = "线上对照")
    public static final Config LIZ = new Config(CollectionsKt__CollectionsJVMKt.listOf(101), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"inside_flashback", "record_inspire_detail"}));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(755));

    public static final class Config {

        @SerializedName("aweme_type_blacklist")
        public final List<Integer> awemeTypeBlacklist;

        @SerializedName("event_type_blacklist")
        public final List<String> eventTypeBlacklist;

        public final Config copy(List<Integer> list, List<String> list2) {
            return new Config(list, list2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Config)) {
                return false;
            }
            Config config = (Config) obj;
            return Intrinsics.areEqual(this.awemeTypeBlacklist, config.awemeTypeBlacklist) && Intrinsics.areEqual(this.eventTypeBlacklist, config.eventTypeBlacklist);
        }

        public int hashCode() {
            List<Integer> list = this.awemeTypeBlacklist;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            List<String> list2 = this.eventTypeBlacklist;
            return iHashCode + (list2 != null ? list2.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Config(awemeTypeBlacklist=");
            sb.append(this.awemeTypeBlacklist);
            sb.append(", eventTypeBlacklist=");
            sb.append(this.eventTypeBlacklist);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final List<Integer> getAwemeTypeBlacklist() {
            return this.awemeTypeBlacklist;
        }

        public final List<String> getEventTypeBlacklist() {
            return this.eventTypeBlacklist;
        }

        public Config() {
            this(null, null);
        }

        public Config(List<Integer> list, List<String> list2) {
            this.awemeTypeBlacklist = list;
            this.eventTypeBlacklist = list2;
        }
    }
}
