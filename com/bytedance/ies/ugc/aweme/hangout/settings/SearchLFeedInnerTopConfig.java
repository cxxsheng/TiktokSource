package com.bytedance.ies.ugc.aweme.hangout.settings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.ies.ugc.aweme.hangout.bean.LSearchCommParam;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("AWELFeedInnerSearchConfig")
/* loaded from: classes19.dex */
public final class SearchLFeedInnerTopConfig extends SearchLEntranceMapConfig<Config> {
    public static final SearchLFeedInnerTopConfig LIZJ = new SearchLFeedInnerTopConfig();

    @Group(isDefault = true, value = "线上")
    public static final Map<String, Object> LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("homepage_hangout", new Config(true, true, true)));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(116));

    public static final class Config extends LSearchCommParam {

        @SerializedName("show_search_bar")
        public final boolean showSearchBar;

        public final boolean getShowSearchBar() {
            return this.showSearchBar;
        }

        public Config() {
            this(false, false, true);
        }

        public Config(boolean z, boolean z2, boolean z3) {
            super(z, z2);
            this.showSearchBar = z3;
        }
    }

    public final boolean LIZIZ(FeedParam feedParam) {
        if (feedParam == null) {
            return false;
        }
        String from = feedParam.getFrom();
        if (!Intrinsics.areEqual(from, "from_homepage_hangout") && !Intrinsics.areEqual(from, "from_slides_detail")) {
            return false;
        }
        return LIZ(feedParam.getEventType()).getShowSearchBar();
    }
}
