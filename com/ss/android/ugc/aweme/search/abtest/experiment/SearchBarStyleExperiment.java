package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("inpage_search_bar_style_config")
/* loaded from: classes20.dex */
public final class SearchBarStyleExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(496));

    public static final class Config implements Serializable {

        @SerializedName("integrated")
        public final boolean integrated;

        @SerializedName("search_bar_config")
        public final SearchBarConfig searchBarConfig;

        @SerializedName("search_button_config")
        public final SearchButtonConfig searchButtonConfig;

        public final boolean getIntegrated() {
            return this.integrated;
        }

        public final SearchBarConfig getSearchBarConfig() {
            return this.searchBarConfig;
        }

        public final SearchButtonConfig getSearchButtonConfig() {
            return this.searchButtonConfig;
        }

        public Config() {
            this(false, null, null);
        }

        public Config(boolean z, SearchBarConfig searchBarConfig, SearchButtonConfig searchButtonConfig) {
            this.integrated = z;
            this.searchBarConfig = searchBarConfig;
            this.searchButtonConfig = searchButtonConfig;
        }
    }
}
